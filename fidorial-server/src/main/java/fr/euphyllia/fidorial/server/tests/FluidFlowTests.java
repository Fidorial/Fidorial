package fr.euphyllia.fidorial.server.tests;

import fr.euphyllia.fidorial.server.world.fluid.FluidType;
import fr.fidorial.event.Subscription;
import fr.fidorial.event.fluid.FluidFlowEvent;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.math.Position;
import fr.fidorial.registry.keys.BlockTypeKeys;
import fr.fidorial.registry.keys.FluidKeys;
import fr.fidorial.testing.ScenarioTestHelper;
import fr.fidorial.testing.annotation.ScenarioTest;
import fr.fidorial.world.BlockFace;
import fr.fidorial.world.World;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;

import static fr.euphyllia.fidorial.server.tests.BlockTestSupport.Y;
import static fr.euphyllia.fidorial.server.tests.BlockTestSupport.load;
import static fr.euphyllia.fidorial.server.tests.BlockTestSupport.server;

/**
 * The flow of water and lava from one block to the next, which plugins may refuse block by block.
 */
@SuppressWarnings("unused")
public final class FluidFlowTests {

    private FluidFlowTests() {
    }

    /**
     * Water spreads on the floor around its source, except into the one block a listener keeps dry,
     * whichever side it comes from.
     */
    @ScenarioTest(timeoutTicks = 200)
    public static void aRefusedFlowLeavesTheBlockAsItIs(final ScenarioTestHelper helper) {
        final World world = helper.world();
        final BlockPosition source = Position.block(4, Y, 4);
        final BlockPosition dry = source.relative(BlockFace.EAST);
        final BlockPosition far = source.relative(BlockFace.WEST, 3);
        load(world, source);
        final List<FluidFlowEvent> seen = new CopyOnWriteArrayList<>();
        final AtomicReference<Subscription> subscription = new AtomicReference<>();
        helper.sequence()
                .execute(() -> {
                    subscription.set(listen(world, event -> {
                        seen.add(event);
                        event.setCancelled(event.to().equals(dry));
                    }));
                    helper.assertTrue(server().worlds().fluids().placeSource(world, source, FluidType.WATER),
                            "The source of water should be placed");
                })
                // three blocks away, the water flowed three times: around the dry block too
                .waitUntil(() -> isWater(world, far), "Expected the water to spread three blocks west")
                .execute(() -> {
                    subscription.get().unsubscribe();
                    helper.assertBlockAt(dry, BlockTypeKeys.AIR);
                    helper.assertTrue(seen.stream().allMatch(event -> event.from().equals(event.to().relative(event.direction().opposite()))),
                            "Every flow should come from the block behind it");
                    final FluidFlowEvent east = seen.stream().filter(event -> event.to().equals(dry) && event.from().equals(source))
                            .findFirst().orElse(null);
                    helper.assertTrue(east != null, "The water should have tried to flow from its source into the dry block");
                    helper.assertTrue(east.direction() == BlockFace.EAST && east.fluid().fluid().equals(FluidKeys.WATER)
                                    && !east.fluid().isSource() && !east.fluid().isFalling() && east.fluid().amount() == 7,
                            "The flow east should carry flowing water one level lower than its source, not " + east.fluid());
                    helper.assertTrue(seen.stream().anyMatch(event -> event.to().equals(dry) && !event.from().equals(source)),
                            "The water spreading around should have tried the dry block from another side too");
                })
                .build();
    }

    /**
     * A source of water in the air falls; a listener refusing the fall keeps the block under it empty.
     */
    @ScenarioTest(timeoutTicks = 100)
    public static void aRefusedFallKeepsTheBlockUnderTheSourceEmpty(final ScenarioTestHelper helper) {
        final World world = helper.world();
        final BlockPosition source = Position.block(-6, Y + 4, 5);
        final BlockPosition below = source.relative(BlockFace.DOWN);
        load(world, source);
        final List<FluidFlowEvent> falls = new CopyOnWriteArrayList<>();
        final AtomicReference<Subscription> subscription = new AtomicReference<>();
        helper.sequence()
                .execute(() -> {
                    subscription.set(listen(world, event -> {
                        if (event.direction() == BlockFace.DOWN) {
                            falls.add(event);
                            event.setCancelled(true);
                        }
                    }));
                    helper.assertTrue(server().worlds().fluids().placeSource(world, source, FluidType.WATER),
                            "The source of water should be placed");
                })
                .waitUntil(() -> !falls.isEmpty(), "Expected the water to try to fall")
                .execute(() -> {
                    subscription.get().unsubscribe();
                    helper.assertBlockAt(below, BlockTypeKeys.AIR);
                    final FluidFlowEvent fall = falls.getFirst();
                    helper.assertTrue(fall.from().equals(source) && fall.to().equals(below),
                            "The fall should go from the source to the block under it, not " + fall.from() + " to " + fall.to());
                    helper.assertTrue(fall.fluid().isFalling() && fall.fluid().amount() == 8,
                            "Water falls as a full block, not " + fall.fluid());
                })
                .build();
    }

    /**
     * Hears the flows of one world only: the bus is shared by every test.
     */
    private static Subscription listen(final World world, final Consumer<FluidFlowEvent> listener) {
        return server().events().subscribe(FluidFlowEvent.class, event -> {
            if (event.world() == world) {
                listener.accept(event);
            }
        });
    }

    private static boolean isWater(final World world, final BlockPosition position) {
        return world.blockKeyAt(position).filter(BlockTypeKeys.WATER::equals).isPresent();
    }
}
