package fr.euphyllia.fidorial.server.world.redstone;

import fr.euphyllia.fidorial.server.schedulers.ThreadedRegionRegionizer;
import fr.euphyllia.fidorial.server.world.BlockEditService;
import fr.euphyllia.fidorial.server.world.BlockStateRegistry;
import fr.euphyllia.fidorial.server.world.ServerWorld;
import fr.fidorial.world.World;
import fr.fidorial.world.redstone.RedstoneEngine;
import fr.fidorial.world.redstone.RedstoneWorld;
import net.kyori.adventure.key.Key;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * The server's {@link RedstoneEngine}, which carries no signal: redstone blocks exist but do nothing.
 *
 * <p>It only tells the blocks around a change that something changed, for those that follow their
 * neighbours without redstone. A plugin wanting redstone provides its own engine.</p>
 */
public final class InertRedstoneEngine implements RedstoneEngine {

    private final ThreadedRegionRegionizer regionizer;
    private final BlockStateRegistry blockStates;
    private final FidorialRedstoneRegistry registry;
    private final BlockEditService blockEdits;
    private final Map<Key, InertRedstoneWorld> worlds = new ConcurrentHashMap<>();

    public InertRedstoneEngine(
            final ThreadedRegionRegionizer regionizer,
            final BlockStateRegistry blockStates,
            final FidorialRedstoneRegistry registry,
            final BlockEditService blockEdits
    ) {
        this.regionizer = regionizer;
        this.blockStates = blockStates;
        this.registry = registry;
        this.blockEdits = blockEdits;
    }

    @Override
    public RedstoneWorld world(final World world) {
        if (!(world instanceof final ServerWorld serverWorld)) {
            throw new IllegalArgumentException("Not a world of this server: " + world);
        }
        // a world unloaded then loaded again keeps its key, but is another world
        return worlds.compute(world.key(), (_, known) -> known != null && known.world() == world
                ? known
                : new InertRedstoneWorld(serverWorld, regionizer, blockStates, registry, blockEdits));
    }
}
