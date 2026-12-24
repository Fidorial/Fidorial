package fr.fidorial.world.redstone;

import fr.fidorial.math.BlockPosition;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.scheduler.TickPriority;
import fr.fidorial.world.BlockFace;
import fr.fidorial.world.World;
import fr.fidorial.world.block.BlockData;
import fr.fidorial.world.block.BlockType;
import fr.fidorial.world.tick.ScheduledTicks;

/// A world as the redstone engine drives it: the signals of [SignalGetter], plus changing
/// blocks, telling their neighbours, and scheduling ticks.
///
/// A change spreads in this order: the block that went tells the blocks it powered, the one in place
/// tells those it powers, then the six neighbours are told that
/// [something changed][RedstoneBehaviour#neighborChanged], then the comparators reading the block,
/// and last the [shape][RedstoneBehaviour#updateShape] of the neighbours follows.
///
/// Updates chain depth first, one at a time: what an update causes waits for that update to end,
/// then runs, with all it causes in turn, before what was already waiting. When `A` tells `B` then
/// `C`, and `B` tells `D`, they are told in the order `B`, `D`, `C`. Updates reaching a block of
/// another region are handed over to the thread of that region.
///
/// A block too close to a chunk that is not loaded [waits for it][#waitsForSurroundings]: it stays as it
/// is, its ticks included, and catches up once that chunk is loaded.
///
/// @see RedstoneEngine#world(World)
/// @since 0.1.0
public interface RedstoneWorld extends SignalGetter {

    /// Replaces a block, and lets the redstone around it react as `update` says. Players see
    /// the change and the light follows in every case.
    ///
    /// Like any block write, it must be called on the thread of the region owning
    /// `position`.
    ///
    /// @param position where the block is
    /// @param data     the new state
    /// @param update   how far the change spreads
    /// @return `false` if the block already held that state, or its chunk is not loaded
    /// @throws IllegalStateException if the calling thread does not own `position`
    /// @since 0.1.0
    boolean setBlock(BlockPosition position, BlockData data, Update update);

    /// Removes a block that can no longer stand, such as redstone dust whose support was removed,
    /// telling its neighbours. The block drops what it gives when broken by hand, unless the
    /// `block_drops` game rule forbids it. A waterlogged block leaves its water behind.
    ///
    /// @param position where the block is
    /// @return `false` if there was nothing to remove, or its chunk is not loaded
    /// @throws IllegalStateException if the calling thread does not own `position`
    /// @since 0.1.0
    boolean destroyBlock(BlockPosition position);

    /// Tells the six neighbours of a block that something changed there, in this order: west, east,
    /// down, up, north, south.
    ///
    /// @param position the block that changed
    /// @param source   the block type that caused the update
    /// @since 0.1.0
    void updateNeighbors(BlockPosition position, TypedKey<BlockType> source);

    /// Tells the neighbours of a block that something changed there, except the one on one side.
    ///
    /// @param position the block that changed
    /// @param source   the block type that caused the update
    /// @param skipped  the side not to tell, usually where the change comes from
    /// @since 0.1.0
    void updateNeighborsExcept(BlockPosition position, TypedKey<BlockType> source, BlockFace skipped);

    /// Tells one block that one of its neighbours changed.
    ///
    /// @param position the block to tell
    /// @param source   the block type that caused the update
    /// @see RedstoneBehaviour#neighborChanged(RedstoneWorld, BlockPosition, BlockData, TypedKey)
    /// @since 0.1.0
    void neighborChanged(BlockPosition position, TypedKey<BlockType> source);

    /// Tells one block that the block next to it on one side changed shape, so that it can follow:
    /// redstone dust reconnecting, an observer firing.
    ///
    /// @param position  the block to tell
    /// @param direction the side of `position` the changed block is on
    /// @see RedstoneBehaviour#updateShape(RedstoneWorld, BlockPosition, BlockData, BlockFace, BlockData)
    /// @since 0.1.0
    void neighborShapeChanged(BlockPosition position, BlockFace direction);

    /// Tells the comparators reading a block, next to it or behind a conductor, that its
    /// [analog output][SignalGetter#analogOutput(BlockPosition, BlockFace)] changed, north first,
    /// then east, south and west. Changing the state of a block already tells them; call it
    /// when what a comparator reads changes without the block state changing, such as the
    /// contents of a container.
    ///
    /// @param position the block whose analog output changed
    /// @since 0.1.0
    void analogOutputChanged(BlockPosition position);

    /// Schedules a call to [RedstoneBehaviour#tick(RedstoneWorld, BlockPosition, BlockData)],
    /// once `delay` game ticks have elapsed. The tick only runs if the block is still of type
    /// `block` by then.
    ///
    /// Whatever the engine, the tick goes through the [ticks of the world][World#ticks()], which saves it with its chunk: an engine of a plugin hands it to
    /// [ScheduledTicks#scheduleBlockTick(BlockPosition, TypedKey, int, TickPriority)].
    ///
    /// A block holds at most one pending tick per block type: scheduling another one before the
    /// first ran does nothing.
    ///
    /// @param position the block to tick
    /// @param block    the block type the tick is for
    /// @param delay    the number of game ticks to wait, `1` for the next tick
    /// @param priority the order among the ticks due on the same game tick
    /// @since 0.1.0
    void scheduleTick(BlockPosition position, TypedKey<BlockType> block, int delay, TickPriority priority);

    /// Schedules a tick at [TickPriority#NORMAL] priority.
    ///
    /// @param position the block to tick
    /// @param block    the block type the tick is for
    /// @param delay    the number of game ticks to wait, `1` for the next tick
    /// @see #scheduleTick(BlockPosition, TypedKey, int, TickPriority)
    /// @since 0.1.0
    default void scheduleTick(final BlockPosition position, final TypedKey<BlockType> block, final int delay) {
        scheduleTick(position, block, delay, TickPriority.NORMAL);
    }

    /// {@return `true` if a tick is pending for a block, not counting the ticks running this game tick}
    ///
    /// Only reliable on the thread of the region owning `position`.
    ///
    /// @param position the block
    /// @param block    the block type the tick is for
    /// @since 0.1.0
    boolean hasScheduledTick(BlockPosition position, TypedKey<BlockType> block);

    /// {@return `true` if a tick of a block is due on the current game tick and has not run yet}
    ///
    /// Only reliable on the thread of the region owning `position`.
    ///
    /// @param position the block
    /// @param block    the block type the tick is for
    /// @since 0.1.0
    boolean willTickThisTick(BlockPosition position, TypedKey<BlockType> block);

    /// Queues a block event: a call to
    /// [RedstoneBehaviour#triggerEvent(RedstoneWorld, BlockPosition, BlockData, int, int)], later
    /// in the same game tick. What a piston moves on, rather than on the update that powered it.
    ///
    /// Block events run once the scheduled ticks due on that game tick have run, in the order they
    /// were queued. One queued while block events run still runs on that game tick, after those
    /// already queued. The event only runs if the block is still of type `block` by then, and
    /// queuing an event equal to one that is waiting does nothing. One still waiting as its chunk is
    /// unloaded does not run: the block [catches up][RedstoneBehaviour#surroundingsLoaded] once that
    /// chunk is loaded again.
    ///
    /// The players seeing the block are told of every event its behaviour accepts, before they are
    /// told of the blocks that event changed: their client plays the event out from the world as it
    /// was, the way a piston is drawn moving.
    ///
    /// @param position the block the event is for
    /// @param block    the block type the event is for
    /// @param type     what the event is, from `0` to `255`, as the block type defines it
    /// @param data     a value going with it, from `0` to `255`
    /// @throws IllegalArgumentException if `type` or `data` is out of range
    /// @since 0.1.0
    void blockEvent(BlockPosition position, TypedKey<BlockType> block, int type, int data);

    /// Tells the engine a block was replaced by something else than [#setBlock], so that the
    /// redstone around it reacts as if `setBlock` had been called with [Update#NEIGHBORS].
    ///
    /// The server calls it for every block placed, broken or blown up; a plugin only needs it when
    /// it writes blocks by other means.
    ///
    /// @param position where the block is
    /// @param previous the state that was replaced
    /// @param current  the state now in place
    /// @since 0.1.0
    void blockChanged(BlockPosition position, BlockData previous, BlockData current);

    /// Tells whether a block is to stay as it is for now, as a chunk within two blocks of it, as far as a
    /// signal is read from, is not loaded: what stands there may power it.
    ///
    /// The engine asks it before it tells a block of a change around it, and before it runs its ticks and its
    /// block events. A behaviour only has to when it looks around on another occasion.
    ///
    /// The block is noted with its chunk, and [looked at again][RedstoneBehaviour#surroundingsLoaded] once what it
    /// waits for is loaded. In a [force-loaded chunk][World#isChunkForceLoaded(int, int)], whose neighbours may
    /// never be, a block is noted as well but does not wait: it goes on as if nothing stood there.
    ///
    /// @param position the block
    /// @return `true` if the block has to wait; always `false` for an engine that knows of no such thing
    /// @since 0.1.0
    default boolean waitsForSurroundings(final BlockPosition position) {
        return false;
    }

    /// Tells the same of a block that looks farther than two blocks away, such as a piston or a rail, once
    /// it found a block it has to know in a chunk that is not loaded.
    ///
    /// @param position the block
    /// @param beyond   the block it looks at, in a chunk that is not loaded
    /// @return `true` if the block has to wait for that chunk
    /// @see #waitsForSurroundings(BlockPosition)
    /// @since 0.1.0
    default boolean waitsFor(final BlockPosition position, final BlockPosition beyond) {
        return false;
    }

    /// How far a block change made through [#setBlock(BlockPosition, BlockData, Update)]
    /// spreads. Whatever it is, the [RedstoneBehaviour#onPlace] of the new state runs, and the
    /// comparators reading the block are told.
    ///
    /// @since 0.1.0
    enum Update {
        /// The neighbours are told the block changed, and their shapes follow: what placing or
        /// breaking a block does.
        NEIGHBORS,
        /// Only the shapes of the neighbours follow, which is enough for redstone dust or an
        /// observer next to it: what a repeater or a lamp changing state does.
        SHAPES,
        /// Neither the neighbours nor their shapes react.
        QUIET
    }
}
