package fr.euphyllia.fidorial.server.tests;

import fr.euphyllia.fidorial.server.FidorialServer;
import fr.euphyllia.fidorial.server.world.BlockStateRegistry;
import fr.euphyllia.fidorial.server.world.ServerWorld;
import fr.euphyllia.fidorial.server.world.block.ServerBlockPlaceContext;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.math.Location;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.testing.ScenarioTestHelper;
import fr.fidorial.world.BlockFace;
import fr.fidorial.world.World;
import fr.fidorial.world.block.BlockData;
import fr.fidorial.world.block.BlockPlaceContext;
import fr.fidorial.world.block.BlockType;
import fr.fidorial.world.block.Blocks;
import fr.fidorial.world.redstone.RedstoneWorld;
import org.jspecify.annotations.Nullable;

import java.util.Objects;
import java.util.function.BooleanSupplier;

/// What the tests handling blocks share: setting, placing and reading them.
///
/// Blocks stand on the cobblestone floor of the test world, near its origin, so that the thread
/// running the test owns them.
@SuppressWarnings("unused")
public final class BlockTestSupport {

    /// The first layer of air above the floor of the test worlds.
    public static final int Y = -48;

    private BlockTestSupport() {
    }

    public static FidorialServer server() {
        return FidorialServer.getInstance();
    }

    public static RedstoneWorld redstone(final World world) {
        return server().worlds().redstone().world(world);
    }

    static BlockData defaults(final TypedKey<BlockType> block) {
        return Objects.requireNonNull(Objects.requireNonNull(Blocks.type(block), "unknown block").defaultData());
    }

    /// Sets a block the way the server does for a player or a command.
    public static void set(final World world, final BlockPosition position, final BlockData state) {
        final BlockStateRegistry states = server().registries().blockStates();
        server().worlds().blockEdits().set((ServerWorld) world, position, states.toBlockState(state), true);
    }

    /// Places a block the way a player clicking `clickedFace` of its neighbour does.
    public static BlockData place(final World world, final BlockPosition position, final TypedKey<BlockType> block,
                                  final BlockFace clickedFace, final float yaw, final float pitch) {
        final BlockData placed = placement(world, position, block, clickedFace, yaw, pitch);
        Objects.requireNonNull(placed, () -> block + " cannot be placed at " + position);
        set(world, position, placed);
        return placed;
    }

    /// {@return the state a block takes when a player places it so, `null` when it cannot be there}
    public static @Nullable BlockData placement(final World world, final BlockPosition position, final TypedKey<BlockType> block,
                                                final BlockFace clickedFace, final float yaw, final float pitch) {
        final BlockPlaceContext context = new ServerBlockPlaceContext(position, clickedFace,
                Location.of(world, position.blockX() + 0.5, position.blockY() + 1.6, position.blockZ() + 0.5, yaw, pitch),
                server().registries().blockStates().view((ServerWorld) world), 0.5f, false);
        return server().registries().blocks().behaviour(block).orElseThrow().placementState(context);
    }

    public static BlockData at(final World world, final BlockPosition position) {
        return Objects.requireNonNull(redstone(world).blockAt(position), () -> position + " is not loaded");
    }

    /// Loads the chunk of a position.
    public static void load(final World world, final BlockPosition position) {
        world.blockStateId(position);
    }

    /// A wait counting the game ticks it took: its first try runs in the game tick of the step before.
    static Runnable waitFor(final ScenarioTestHelper helper, final int[] tries, final BooleanSupplier condition,
                            final String message) {
        return () -> {
            tries[0]++;
            helper.assertTrue(condition.getAsBoolean(), message);
        };
    }

    static Runnable tookTicks(final ScenarioTestHelper helper, final int[] tries, final int expected, final String what) {
        return () -> {
            final int ticks = tries[0] - 1;
            tries[0] = 0;
            helper.assertTrue(ticks == expected, what + " took " + ticks + " game ticks, vanilla takes " + expected);
        };
    }
}
