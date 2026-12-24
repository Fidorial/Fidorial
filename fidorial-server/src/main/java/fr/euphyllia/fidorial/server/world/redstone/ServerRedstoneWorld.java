package fr.euphyllia.fidorial.server.world.redstone;

import com.google.common.base.Preconditions;
import fr.euphyllia.fidorial.server.FidorialServer;
import fr.euphyllia.fidorial.server.entity.ai.BlockView;
import fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.play.ClientboundBlockEventPacket;
import fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.play.ClientboundLevelEventPacket;
import fr.euphyllia.fidorial.server.schedulers.ThreadedRegionRegionizer;
import fr.euphyllia.fidorial.server.util.threading.ThreadContexts;
import fr.euphyllia.fidorial.server.world.BlockEditService;
import fr.euphyllia.fidorial.server.world.BlockStateRegistry;
import fr.euphyllia.fidorial.server.world.ServerWorld;
import fr.euphyllia.fidorial.server.world.block.BlockSupport;
import fr.euphyllia.fidorial.server.world.chunk.BlockState;
import fr.euphyllia.fidorial.server.world.farming.Harvests;
import fr.euphyllia.fidorial.server.world.fluid.FluidEngine;
import fr.euphyllia.fidorial.server.world.fluid.FluidType;
import fr.euphyllia.fidorial.server.world.tick.WaitingBlock;
import fr.fidorial.item.ItemStack;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.registry.RegistryKey;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.registry.keys.BlockTypeKeys;
import fr.fidorial.scheduler.TickPriority;
import fr.fidorial.world.BlockFace;
import fr.fidorial.world.ChunkPos;
import fr.fidorial.world.block.BlockData;
import fr.fidorial.world.block.BlockType;
import fr.fidorial.world.block.data.Waterlogged;
import fr.fidorial.world.block.data.type.Comparator;
import fr.fidorial.world.block.data.type.Repeater;
import fr.fidorial.world.redstone.RedstoneBehaviour;
import fr.fidorial.world.redstone.RedstoneWorld;
import fr.fidorial.world.redstone.SupportType;
import org.jspecify.annotations.Nullable;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.function.BiConsumer;

/// The redstone of one world, as [FidorialRedstoneEngine] gives it: reads the signals of its
/// blocks through their [behaviours][RedstoneBehaviour], and spreads the updates a change
/// causes.
///
/// Nothing is kept here but the world: what a block remembers is in its state, its block entity or its
/// scheduled ticks.
///
/// Nothing is known of a chunk that is not loaded, so that a block nothing seems to power may be powered
/// from there. A block within reach of such a chunk [waits][#waitsForSurroundings] for it, as it is:
/// a circuit half unloaded stops there, rather than going out, and goes on once it is whole again.
public final class ServerRedstoneWorld implements RedstoneWorld {

    /// The strongest signal.
    private static final int STRONGEST = 15;

    /// The order the neighbours of a block are told that something changed in.
    public static final List<BlockFace> NEIGHBOR_ORDER = List.of(
            BlockFace.WEST, BlockFace.EAST, BlockFace.DOWN, BlockFace.UP, BlockFace.NORTH, BlockFace.SOUTH);

    /// The order the shapes of the neighbours of a block follow in.
    private static final List<BlockFace> SHAPE_ORDER = List.of(
            BlockFace.WEST, BlockFace.EAST, BlockFace.NORTH, BlockFace.SOUTH, BlockFace.DOWN, BlockFace.UP);

    /// How far a block reads a signal from, two blocks away through a conductor, one pair of steps along x and z
    /// for each chunk it may be in.
    private static final int[][] SIGNAL_REACH = {{-2, 0}, {2, 0}, {0, -2}, {0, 2}, {-1, -1}, {-1, 1}, {1, -1}, {1, 1}};

    /// The block event under way on the current thread, until the players were told of it.
    private static final ThreadLocal<@Nullable Announcement> ANNOUNCEMENT = new ThreadLocal<>();

    private final ServerWorld world;
    private final ThreadedRegionRegionizer regionizer;
    private final BlockStateRegistry blockStates;
    private final FidorialRedstoneRegistry registry;
    private final BlockEditService blockEdits;
    private final BlockEventQueue blockEvents;
    private final BlockData air;
    private final BlockData water;

    ServerRedstoneWorld(
            final ServerWorld world,
            final ThreadedRegionRegionizer regionizer,
            final BlockStateRegistry blockStates,
            final FidorialRedstoneRegistry registry,
            final BlockEditService blockEdits,
            final BlockEventQueue blockEvents
    ) {
        this.world = world;
        this.regionizer = regionizer;
        this.blockStates = blockStates;
        this.registry = registry;
        this.blockEdits = blockEdits;
        this.blockEvents = blockEvents;
        this.air = BlockState.defaultOf(BlockTypeKeys.AIR).data();
        this.water = BlockState.defaultOf(BlockTypeKeys.WATER).data();
    }

    @Override
    public ServerWorld world() {
        return world;
    }

    @Override
    public @Nullable BlockData blockAt(final BlockPosition position) {
        return BlockView.dataAt(world, position);
    }

    @Override
    public int signal(final BlockPosition position, final BlockFace direction) {
        return signal(position, direction, true);
    }

    @Override
    public int signalToDust(final BlockPosition position, final BlockFace direction) {
        return signal(position, direction, false);
    }

    /// @param weakly whether what powers weakly counts, as it does for everything but redstone dust
    private int signal(final BlockPosition position, final BlockFace direction, final boolean weakly) {
        final BlockData state = blockAt(position);
        if (state == null) {
            return 0;
        }
        final RedstoneBehaviour behaviour = behaviourOf(state);
        final int emitted = behaviour == null || (!weakly && behaviour.powersWeakly(state))
                ? 0
                : bounded(behaviour.signal(this, position, state, direction));
        if (emitted == STRONGEST || !BlockSupport.isConductor(state)) {
            return emitted;
        }
        return Math.max(emitted, powerInto(position, weakly));
    }

    @Override
    public int directSignal(final BlockPosition position, final BlockFace direction) {
        final BlockData state = blockAt(position);
        final RedstoneBehaviour behaviour = behaviourOf(state);
        return state == null || behaviour == null ? 0 : bounded(behaviour.directSignal(this, position, state, direction));
    }

    @Override
    public int directSignalTo(final BlockPosition position) {
        return powerInto(position, true);
    }

    /// {@return the strongest signal the six neighbours of a block power it through with}
    ///
    /// @param weakly whether what powers weakly counts
    private int powerInto(final BlockPosition position, final boolean weakly) {
        int strongest = 0;
        for (final BlockFace face : NEIGHBOR_ORDER) {
            final BlockPosition source = position.relative(face);
            final BlockData state = blockAt(source);
            final RedstoneBehaviour behaviour = behaviourOf(state);
            if (state == null || behaviour == null || (!weakly && behaviour.powersWeakly(state))) {
                continue;
            }
            strongest = Math.max(strongest, bounded(behaviour.directSignal(this, source, state, face)));
            if (strongest == STRONGEST) {
                break;
            }
        }
        return strongest;
    }

    @Override
    public int bestNeighborSignal(final BlockPosition position) {
        int strongest = 0;
        for (final BlockFace face : NEIGHBOR_ORDER) {
            strongest = Math.max(strongest, signal(position.relative(face), face));
            if (strongest == STRONGEST) {
                break;
            }
        }
        return strongest;
    }

    @Override
    public boolean hasNeighborSignal(final BlockPosition position) {
        for (final BlockFace face : NEIGHBOR_ORDER) {
            if (signal(position.relative(face), face) > 0) {
                return true;
            }
        }
        return false;
    }

    @Override
    public int controlInputSignal(final BlockPosition position, final BlockFace direction, final boolean diodesOnly) {
        final BlockData state = blockAt(position);
        if (state == null || (diodesOnly && !(state instanceof Repeater || state instanceof Comparator))) {
            return 0;
        }
        return state.key().equals(BlockTypeKeys.REDSTONE_BLOCK)
                ? signal(position, direction)
                : directSignal(position, direction);
    }

    @Override
    public boolean hasAnalogOutput(final BlockPosition position) {
        return isRead(blockAt(position));
    }

    private boolean isRead(final @Nullable BlockData state) {
        final RedstoneBehaviour behaviour = behaviourOf(state);
        return state != null && behaviour != null && behaviour.hasAnalogOutput(state);
    }

    @Override
    public int analogOutput(final BlockPosition position, final BlockFace direction) {
        final BlockData state = blockAt(position);
        final RedstoneBehaviour behaviour = behaviourOf(state);
        return state == null || behaviour == null || !behaviour.hasAnalogOutput(state)
                ? 0
                : bounded(behaviour.analogOutput(this, position, state, direction));
    }

    @Override
    public boolean isConductor(final BlockPosition position) {
        return BlockSupport.isConductor(blockAt(position));
    }

    @Override
    public boolean isFaceSturdy(final BlockPosition position, final BlockFace face, final SupportType support) {
        return BlockSupport.isFaceSturdy(blockAt(position), face, support);
    }

    @Override
    public boolean setBlock(final BlockPosition position, final BlockData data, final Update update) {
        announce();
        return setBlock(position, data, update, true);
    }

    /// Replaces a block without telling the players, whose client works the change out by itself, as it does
    /// for the blocks a piston moves. Everything else follows as [#setBlock] makes it.
    ///
    /// @return `false` if the block already held that state, or its chunk is not loaded
    public boolean setBlockUnseen(final BlockPosition position, final BlockData data, final Update update) {
        announce();
        return setBlock(position, data, update, false);
    }

    private boolean setBlock(final BlockPosition position, final BlockData data, final Update update, final boolean seen) {
        ThreadContexts.checkOwnedByCurrentThread(world, position, "setBlock");
        final BlockData previous = blockAt(position);
        if (previous == null || previous.equals(data) || !blockEdits.set(world, position, blockStates.toBlockState(data), false, seen)) {
            return false;
        }
        react(() -> followUp(position, previous, data, update));
        return true;
    }

    @Override
    public boolean destroyBlock(final BlockPosition position) {
        announce();
        return destroy(position);
    }

    /// Destroys a block in the way of those a piston is about to move. The players are told of it before the
    /// block event under way, so that their client plays it out with the way clear, rather than having the
    /// block that goes there wiped out by the news.
    ///
    /// @return `false` if there was nothing to remove, or its chunk is not loaded
    public boolean destroyBlockFirst(final BlockPosition position) {
        return destroy(position);
    }

    private boolean destroy(final BlockPosition position) {
        final BlockData state = blockAt(position);
        if (state == null || state.isAir()) {
            return false;
        }
        final List<ItemStack> drops = Harvests.rollDrops(world, position);
        final boolean flooded = state instanceof final Waterlogged block && block.isWaterlogged();
        if (!setBlock(position, flooded ? water : air, Update.NEIGHBORS, true)) {
            return false;
        }
        Harvests.dropAll(world, position, drops);
        world.sendToChunkViewers(position.chunkX(), position.chunkZ(),
                new ClientboundLevelEventPacket(ClientboundLevelEventPacket.BLOCK_BREAK, position, state.networkId(), false));
        return true;
    }

    @Override
    public void blockChanged(final BlockPosition position, final BlockData previous, final BlockData current) {
        if (!previous.equals(current)) {
            onOwner(position, () -> followUp(position, previous, current, Update.NEIGHBORS));
        }
    }

    @Override
    public void updateNeighbors(final BlockPosition position, final TypedKey<BlockType> source) {
        for (final BlockFace face : NEIGHBOR_ORDER) {
            neighborChanged(position.relative(face), source);
        }
    }

    @Override
    public void updateNeighborsExcept(final BlockPosition position, final TypedKey<BlockType> source, final BlockFace skipped) {
        for (final BlockFace face : NEIGHBOR_ORDER) {
            if (face != skipped) {
                neighborChanged(position.relative(face), source);
            }
        }
    }

    @Override
    public void neighborChanged(final BlockPosition position, final TypedKey<BlockType> source) {
        letReact(position, (behaviour, state) -> {
            if (RedstoneEvents.update(world, position, state, source)) {
                behaviour.neighborChanged(this, position, state, source);
            }
        });
    }

    @Override
    public void neighborShapeChanged(final BlockPosition position, final BlockFace direction) {
        onOwner(position, () -> followShape(position, direction));
    }

    @Override
    public boolean waitsForSurroundings(final BlockPosition position) {
        return noteForMissingChunks(position, WaitingBlock.Missed.NOTHING) && !isKeptLoaded(position);
    }

    @Override
    public boolean waitsFor(final BlockPosition position, final BlockPosition beyond) {
        world.ticks().ticks().await(world, new WaitingBlock(position, beyond.chunk(), WaitingBlock.Missed.NOTHING));
        return !isKeptLoaded(position);
    }

    private boolean isKeptLoaded(final BlockPosition position) {
        return world.isChunkForceLoaded(position.chunkX(), position.chunkZ());
    }

    /// Has a block looked at again once each of the chunks within its reach that are not loaded is.
    ///
    /// @param missed what these chunks do not know of it until then
    /// @return `true` if there is any
    private boolean noteForMissingChunks(final BlockPosition position, final WaitingBlock.Missed missed) {
        final int chunkX = position.chunkX();
        final int chunkZ = position.chunkZ();
        boolean noted = false;
        for (final int[] step : SIGNAL_REACH) {
            final int x = position.blockX() + step[0] >> 4;
            final int z = position.blockZ() + step[1] >> 4;
            if ((x != chunkX || z != chunkZ) && world.loadedColumn(x, z) == null) {
                world.ticks().ticks().await(world, new WaitingBlock(position, new ChunkPos(x, z), missed));
                noted = true;
            }
        }
        return noted;
    }

    /// Looks at a block again, a chunk nearby being loaded: it catches up, then so do the blocks of that chunk within
    /// its reach, if they missed something of it.
    public void lookAgain(final WaitingBlock block) {
        final BlockPosition position = block.position();
        onOwner(position, () -> {
            catchUp(position);
            if (block.missed() == WaitingBlock.Missed.NOTHING) {
                return;
            }
            final Set<BlockPosition> reached = new LinkedHashSet<>();
            for (final BlockFace face : SHAPE_ORDER) {
                final BlockPosition beside = position.relative(face);
                if (block.missed() == WaitingBlock.Missed.CHANGE && beside.chunk().equals(block.chunk())) {
                    neighborShapeChanged(beside, face.opposite());
                }
                reached.add(beside);
                for (final BlockFace further : NEIGHBOR_ORDER) {
                    reached.add(beside.relative(further));
                }
            }
            for (final BlockPosition other : reached) {
                if (other.chunk().equals(block.chunk())) {
                    catchUp(other);
                }
            }
        });
    }

    /// Lets a block follow all that changed around it, if it has no chunk left to wait for.
    private void catchUp(final BlockPosition position) {
        letReact(position, (behaviour, state) -> behaviour.surroundingsLoaded(this, position, state));
    }

    /// Lets a block react on the thread owning it, unless it takes no part in redstone or has to wait for a chunk
    /// nearby.
    ///
    /// @param reaction given what the block does, and its state
    private void letReact(final BlockPosition position, final BiConsumer<RedstoneBehaviour, BlockData> reaction) {
        if (behaviourOf(blockAt(position)) == null) {
            return; // stone and the like: nothing would come of it
        }
        onOwner(position, () -> {
            // read again: it may have changed since the reaction was queued
            final BlockData state = blockAt(position);
            final RedstoneBehaviour behaviour = behaviourOf(state);
            if (state != null && behaviour != null && !waitsForSurroundings(position)) {
                reaction.accept(behaviour, state);
            }
        });
    }

    @Override
    public void analogOutputChanged(final BlockPosition position) {
        final BlockData state = blockAt(position);
        if (state == null) {
            return;
        }
        noteForMissingChunks(position, WaitingBlock.Missed.CONTENT);
        for (final BlockFace face : BlockFace.HORIZONTAL) {
            final BlockPosition beside = position.relative(face);
            if (blockAt(beside) instanceof Comparator) {
                neighborChanged(beside, state.key());
            } else if (isConductor(beside) && blockAt(beside.relative(face)) instanceof Comparator) {
                neighborChanged(beside.relative(face), state.key());
            }
        }
    }

    @Override
    public void scheduleTick(final BlockPosition position, final TypedKey<BlockType> block, final int delay, final TickPriority priority) {
        world.ticks().scheduleBlockTick(position, block, delay, priority);
    }

    @Override
    public boolean hasScheduledTick(final BlockPosition position, final TypedKey<BlockType> block) {
        return world.ticks().hasBlockTick(position, block);
    }

    @Override
    public boolean willTickThisTick(final BlockPosition position, final TypedKey<BlockType> block) {
        return world.ticks().willBlockTickThisTick(position, block);
    }

    @Override
    public void blockEvent(final BlockPosition position, final TypedKey<BlockType> block, final int type, final int data) {
        Preconditions.checkArgument(type >= 0 && type <= 255, "The type of a block event is between 0 and 255, not %s", type);
        Preconditions.checkArgument(data >= 0 && data <= 255, "The data of a block event is between 0 and 255, not %s", data);
        final BlockEventQueue.BlockEvent event = new BlockEventQueue.BlockEvent(world.key(), position, block, type, data);
        handOver(position, () -> blockEvents.add(event));
    }

    /// Runs a block event that is due, unless another block stands there by now. The players seeing the
    /// block are told of it if the block acts, before they are told of the blocks it changes: their client
    /// plays it out from the world as it was.
    void runBlockEvent(final BlockEventQueue.BlockEvent event) {
        final BlockPosition position = event.position();
        react(() -> {
            final BlockData state = blockAt(position);
            final RedstoneBehaviour behaviour = behaviourOf(state);
            if (state == null || behaviour == null || !state.key().equals(event.block()) || waitsForSurroundings(position)) {
                return;
            }
            ANNOUNCEMENT.set(new Announcement(world, position, new ClientboundBlockEventPacket(
                    position, event.type(), event.data(), blockTypeId(event.block()))));
            try {
                if (behaviour.triggerEvent(this, position, state, event.type(), event.data())) {
                    announce();
                }
            } finally {
                ANNOUNCEMENT.remove();
            }
        });
    }

    /// Tells the players of the block event under way, if there is one they were not told of yet.
    private static void announce() {
        final Announcement pending = ANNOUNCEMENT.get();
        if (pending != null) {
            ANNOUNCEMENT.remove();
            pending.world().sendToChunkViewers(pending.position().chunkX(), pending.position().chunkZ(), pending.packet());
        }
    }

    private static int blockTypeId(final TypedKey<BlockType> block) {
        return FidorialServer.getInstance().registries().registry(RegistryKey.BLOCK).networkId(block);
    }

    /// Lets everything follow a change: the block that went and the one in place tell those they power,
    /// then the neighbours are told, then the comparators, and last the shapes follow.
    private void followUp(final BlockPosition position, final BlockData previous, final BlockData current, final Update update) {
        final RedstoneBehaviour gone = behaviourOf(previous);
        final RedstoneBehaviour placed = behaviourOf(current);
        final boolean replaced = !previous.key().equals(current.key());
        noteForMissingChunks(position, WaitingBlock.Missed.CHANGE);
        if (gone != null && replaced && update == Update.NEIGHBORS) {
            gone.onRemoved(this, position, previous);
        }
        if (placed != null && current.equals(blockAt(position))) {
            placed.onPlace(this, position, current, previous);
        }
        if (update == Update.NEIGHBORS) {
            updateNeighbors(position, current.isAir() ? previous.key() : current.key());
        }
        if (isRead(previous) || isRead(current)) {
            analogOutputChanged(position);
        }
        if (update == Update.QUIET) {
            return;
        }
        for (final BlockFace face : SHAPE_ORDER) {
            neighborShapeChanged(position.relative(face), face.opposite());
        }
        if (gone != null && replaced) {
            gone.updateIndirectNeighborShapes(this, position, previous);
        }
        if (placed != null) {
            placed.updateIndirectNeighborShapes(this, position, current);
        }
    }

    private void followShape(final BlockPosition position, final BlockFace direction) {
        final BlockData state = blockAt(position);
        final BlockData neighbor = blockAt(position.relative(direction));
        if (state == null || neighbor == null) {
            return;
        }
        if (FluidEngine.holdsOwnWater(blockStates.toBlockState(state))) {
            world.ticks().scheduleFluidTick(position, FluidType.WATER.fluidKey(), FluidEngine.tickDelay(world, FluidType.WATER));
        }
        final RedstoneBehaviour behaviour = behaviourOf(state);
        if (behaviour == null) {
            return;
        }
        final BlockData updated = behaviour.updateShape(this, position, state, direction, neighbor);
        if (updated.isAir()) {
            destroyBlock(position);
        } else {
            setBlock(position, updated, Update.SHAPES);
        }
    }

    private static int bounded(final int signal) {
        return Math.clamp(signal, 0, STRONGEST);
    }

    private @Nullable RedstoneBehaviour behaviourOf(final @Nullable BlockData state) {
        return state == null ? null : registry.behaviourOrNull(state.key());
    }

    /// Runs a reaction on the thread owning a block, or not at all when its chunk is not loaded.
    private void onOwner(final BlockPosition position, final Runnable reaction) {
        handOver(position, () -> react(reaction));
    }

    /// Hands a task over to the thread owning a block, which runs it at once if it is the current one, or drops it
    /// when the chunk of the block is not loaded: there is nothing to do there.
    private void handOver(final BlockPosition position, final Runnable task) {
        if (world.loadedColumn(position.chunkX(), position.chunkZ()) != null) {
            regionizer.runOrExecute(world.key(), position.chunk(), task);
        }
    }

    private void react(final Runnable reaction) {
        UpdateChain.run(world.key(), reaction);
    }

    /// A block event the players are to be told of as soon as it changes something.
    private record Announcement(ServerWorld world, BlockPosition position, ClientboundBlockEventPacket packet) {
    }
}
