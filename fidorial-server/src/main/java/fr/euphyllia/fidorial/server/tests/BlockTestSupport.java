package fr.euphyllia.fidorial.server.tests;

import fr.euphyllia.fidorial.server.FidorialServer;
import fr.euphyllia.fidorial.server.world.BlockStateRegistry;
import fr.euphyllia.fidorial.server.world.ServerWorld;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.world.World;
import fr.fidorial.world.block.BlockData;
import fr.fidorial.world.block.BlockType;
import fr.fidorial.world.block.Blocks;
import fr.fidorial.world.redstone.RedstoneWorld;

import java.util.Objects;

/**
 * What the tests handling blocks share: setting, placing and reading them.
 *
 * <p>Blocks stand on the cobblestone floor of the test world, near its origin, so that the thread
 * running the test owns them.</p>
 */
@SuppressWarnings("unused")
final class BlockTestSupport {

    /**
     * The first layer of air above the floor of the test worlds.
     */
    static final int Y = -48;

    private BlockTestSupport() {
    }

    static FidorialServer server() {
        return FidorialServer.getInstance();
    }

    static RedstoneWorld redstone(final World world) {
        return server().worlds().redstone().world(world);
    }

    static BlockData defaults(final TypedKey<BlockType> block) {
        return Objects.requireNonNull(Objects.requireNonNull(Blocks.type(block), "unknown block").defaultData());
    }

    /**
     * Sets a block the way the server does for a player or a command.
     */
    static void set(final World world, final BlockPosition position, final BlockData state) {
        final BlockStateRegistry states = server().registries().blockStates();
        server().worlds().blockEdits().set((ServerWorld) world, position, states.toBlockState(state), true);
    }

    static BlockData at(final World world, final BlockPosition position) {
        return Objects.requireNonNull(redstone(world).blockAt(position), () -> position + " is not loaded");
    }

    /**
     * Loads the chunk of a position.
     */
    static void load(final World world, final BlockPosition position) {
        world.blockStateId(position);
    }
}
