package fr.euphyllia.fidorial.server.world.redstone;

import fr.euphyllia.fidorial.server.schedulers.RegionWideTickHandler;
import fr.euphyllia.fidorial.server.schedulers.SectionKey;
import fr.euphyllia.fidorial.server.schedulers.ThreadedRegionRegionizer;
import fr.euphyllia.fidorial.server.world.BlockEditService;
import fr.euphyllia.fidorial.server.world.BlockStateRegistry;
import fr.euphyllia.fidorial.server.world.ServerWorld;
import fr.euphyllia.fidorial.server.world.tick.WaitingBlock;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.world.ChunkPos;
import fr.fidorial.world.World;
import fr.fidorial.world.redstone.RedstoneEngine;
import net.kyori.adventure.key.Key;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/// The server's [RedstoneEngine]: signals, the order block updates spread in, and block events.
///
/// Registered as a tick handler right after the scheduled ticks, it runs the block events there. What
/// each block does with a signal is its [fr.fidorial.world.redstone.RedstoneBehaviour], attached by
/// [`BuiltinRedstone`][fr.euphyllia.fidorial.server.world.block.redstone.BuiltinRedstone]. The
/// [package][fr.euphyllia.fidorial.server.world.redstone] tells which pages the rules come
/// from.
public final class FidorialRedstoneEngine implements RedstoneEngine, RegionWideTickHandler {

    private final ThreadedRegionRegionizer regionizer;
    private final BlockStateRegistry blockStates;
    private final FidorialRedstoneRegistry registry;
    private final BlockEditService blockEdits;
    private final BlockEventQueue blockEvents;
    private final Map<Key, ServerRedstoneWorld> worlds = new ConcurrentHashMap<>();

    public FidorialRedstoneEngine(
            final ThreadedRegionRegionizer regionizer,
            final BlockStateRegistry blockStates,
            final FidorialRedstoneRegistry registry,
            final BlockEditService blockEdits
    ) {
        this.regionizer = regionizer;
        this.blockStates = blockStates;
        this.registry = registry;
        this.blockEdits = blockEdits;
        this.blockEvents = new BlockEventQueue(regionizer);
    }

    @Override
    public ServerRedstoneWorld world(final World world) {
        if (!(world instanceof final ServerWorld serverWorld)) {
            throw new IllegalArgumentException("Not a world of this server: " + world);
        }
        final ServerRedstoneWorld current = worlds.get(world.key());
        if (current != null && current.world() == world) {
            return current;
        }
        // a world unloaded then loaded again keeps its key, but is another world
        return worlds.compute(world.key(), (_, known) -> known != null && known.world() == world
                ? known
                : new ServerRedstoneWorld(serverWorld, regionizer, blockStates, registry, blockEdits, blockEvents));
    }

    /// Runs the block events of the region.
    @Override
    public void tickRegion(final Key world, final List<SectionKey> sections, final long currentTick) {
        if (!ThreadedRegionRegionizer.isGameTick()) {
            return; // frozen: block events wait
        }
        final ServerRedstoneWorld redstone = worlds.get(world);
        if (redstone != null) {
            blockEvents.runOwned(world, redstone::runBlockEvent);
        }
    }

    /// Has the blocks of a chunk being unloaded that wait for a block event, a piston about to move, look at the
    /// signal they get once it is loaded again: the event itself does not wait that long.
    ///
    /// @param world the world of the chunk
    /// @param chunk the chunk, still scheduling ticks
    public void chunkUnloading(final ServerWorld world, final ChunkPos chunk) {
        for (final BlockPosition position : blockEvents.takeOut(world.key(), chunk)) {
            world.ticks().ticks().await(world, new WaitingBlock(position, chunk, WaitingBlock.Missed.NOTHING));
        }
    }

    /// Forgets a world the server unloaded, once it is saved.
    ///
    /// @param world the key of the world
    public void forget(final Key world) {
        worlds.remove(world);
        blockEvents.forget(world);
    }
}
