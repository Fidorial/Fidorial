package fr.euphyllia.fidorial.server.tests;

import fr.euphyllia.fidorial.server.world.fluid.FluidBlockCodec;
import fr.euphyllia.fidorial.server.world.fluid.FluidStateImpl;
import fr.euphyllia.fidorial.server.world.fluid.FluidType;
import fr.fidorial.event.Subscription;
import fr.fidorial.event.fluid.FluidHardenEvent;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.math.Position;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.registry.keys.BlockTypeKeys;
import fr.fidorial.registry.keys.FluidKeys;
import fr.fidorial.testing.ScenarioTestHelper;
import fr.fidorial.testing.annotation.ScenarioTest;
import fr.fidorial.world.BlockFace;
import fr.fidorial.world.World;
import fr.fidorial.world.block.BlockType;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;

import static fr.euphyllia.fidorial.server.tests.BlockTestSupport.Y;
import static fr.euphyllia.fidorial.server.tests.BlockTestSupport.defaults;
import static fr.euphyllia.fidorial.server.tests.BlockTestSupport.load;
import static fr.euphyllia.fidorial.server.tests.BlockTestSupport.server;
import static fr.euphyllia.fidorial.server.tests.BlockTestSupport.set;

/**
 * Water and lava hardening into blocks where they meet, which plugins may refuse or turn into
 * another block, as the ore generators of skyblock servers do.
 */
@SuppressWarnings("unused")
public final class FluidHardenTests {

    private FluidHardenTests() {
    }

    /**
     * Flowing lava touching water hardens into cobblestone, which a listener turns into an ore.
     */
    @ScenarioTest(timeoutTicks = 100)
    public static void aListenerTurnsTheCobblestoneOfAGeneratorIntoAnOre(final ScenarioTestHelper helper) {
        final World world = helper.world();
        final BlockPosition water = Position.block(2, Y, 2);
        final BlockPosition lava = water.relative(BlockFace.EAST);
        load(world, water);
        final List<TypedKey<BlockType>> hardened = new CopyOnWriteArrayList<>();
        final List<FluidHardenEvent> seen = new CopyOnWriteArrayList<>();
        final AtomicReference<Subscription> subscription = new AtomicReference<>();
        helper.sequence()
                .execute(() -> {
                    subscription.set(listen(world, event -> {
                        seen.add(event);
                        hardened.add(event.block().key());
                        if (event.block().key().equals(BlockTypeKeys.COBBLESTONE)) {
                            event.setBlock(defaults(BlockTypeKeys.DIAMOND_ORE));
                        }
                    }));
                    helper.assertTrue(server().worlds().fluids().placeSource(world, water, FluidType.WATER),
                            "The source of water should be placed");
                    placeFlowingLava(world, lava);
                })
                .waitUntil(() -> helper.assertBlockAt(lava, BlockTypeKeys.DIAMOND_ORE))
                .execute(() -> {
                    subscription.get().unsubscribe();
                    final FluidHardenEvent event = seen.stream().filter(seenEvent -> seenEvent.position().equals(lava))
                            .findFirst().orElse(null);
                    helper.assertTrue(event != null, "The lava should have hardened through the event");
                    helper.assertTrue(event.fluid().fluid().equals(FluidKeys.LAVA) && !event.fluid().isSource(),
                            "The fluid hardening should be the flowing lava, not " + event.fluid());
                    helper.assertTrue(hardened.getFirst().equals(BlockTypeKeys.COBBLESTONE),
                            "Flowing lava hardens into cobblestone, not " + hardened.getFirst());
                    helper.assertBlockAt(water, BlockTypeKeys.WATER);
                })
                .build();
    }

    /**
     * A listener refusing the hardening leaves the lava as it is.
     */
    @ScenarioTest(timeoutTicks = 100)
    public static void aRefusedHardeningLeavesTheLava(final ScenarioTestHelper helper) {
        final World world = helper.world();
        final BlockPosition water = Position.block(2, Y, 6);
        final BlockPosition lava = water.relative(BlockFace.EAST);
        load(world, water);
        final List<FluidHardenEvent> seen = new CopyOnWriteArrayList<>();
        final AtomicReference<Subscription> subscription = new AtomicReference<>();
        helper.sequence()
                .execute(() -> {
                    subscription.set(listen(world, event -> {
                        seen.add(event);
                        event.setCancelled(true);
                    }));
                    helper.assertTrue(server().worlds().fluids().placeSource(world, water, FluidType.WATER),
                            "The source of water should be placed");
                    placeFlowingLava(world, lava);
                })
                .waitUntil(() -> !seen.isEmpty(), "Expected the lava to try to harden")
                .execute(() -> {
                    subscription.get().unsubscribe();
                    helper.assertBlockAt(lava, BlockTypeKeys.LAVA);
                    helper.assertBlockAt(water, BlockTypeKeys.WATER);
                })
                .build();
    }

    /**
     * Lava falling onto a source of water hardens the water into stone.
     */
    @ScenarioTest(timeoutTicks = 200)
    public static void waterUnderFallingLavaHardensIntoStone(final ScenarioTestHelper helper) {
        final World world = helper.world();
        final BlockPosition water = Position.block(8, Y, 8);
        final BlockPosition lava = water.relative(BlockFace.UP);
        load(world, water);
        final List<FluidHardenEvent> seen = new CopyOnWriteArrayList<>();
        final AtomicReference<Subscription> subscription = new AtomicReference<>();
        helper.sequence()
                .execute(() -> {
                    subscription.set(listen(world, seen::add));
                    helper.assertTrue(server().worlds().fluids().placeSource(world, water, FluidType.WATER),
                            "The source of water should be placed");
                    helper.assertTrue(server().worlds().fluids().placeSource(world, lava, FluidType.LAVA),
                            "The source of lava should be placed");
                })
                .waitUntil(() -> helper.assertBlockAt(water, BlockTypeKeys.STONE))
                .execute(() -> {
                    subscription.get().unsubscribe();
                    final FluidHardenEvent event = seen.stream().filter(seenEvent -> seenEvent.position().equals(water))
                            .findFirst().orElse(null);
                    helper.assertTrue(event != null, "The water should have hardened through the event");
                    helper.assertTrue(event.fluid().fluid().equals(FluidKeys.WATER) && event.fluid().isSource()
                                    && event.block().key().equals(BlockTypeKeys.STONE),
                            "A source of water should harden into stone, not " + event.fluid() + " into " + event.block().key());
                })
                .build();
    }

    private static void placeFlowingLava(final World world, final BlockPosition position) {
        set(world, position, FluidBlockCodec.toBlock(FluidStateImpl.flowing(FluidType.LAVA, 6)).data());
    }

    /**
     * Hears the fluids of one world only: the bus is shared by every test.
     */
    private static Subscription listen(final World world, final Consumer<FluidHardenEvent> listener) {
        return server().events().subscribe(FluidHardenEvent.class, event -> {
            if (event.world() == world) {
                listener.accept(event);
            }
        });
    }
}
