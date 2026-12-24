package fr.euphyllia.fidorial.server.tests;

import fr.euphyllia.fidorial.server.entity.player.ServerPlayer;
import fr.euphyllia.fidorial.server.network.protocol.packet.serverbound.play.ServerboundUseItemOnPacket;
import fr.fidorial.entity.GameMode;
import fr.fidorial.inventory.EquipmentSlot;
import fr.fidorial.item.ItemStack;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.math.Position;
import fr.fidorial.plugin.Plugin;
import fr.fidorial.plugin.PluginContext;
import fr.fidorial.registry.keys.BlockTypeKeys;
import fr.fidorial.registry.keys.BlockTypeTagKeys;
import fr.fidorial.registry.keys.ItemKeys;
import fr.fidorial.testing.ScenarioTestHelper;
import fr.fidorial.testing.annotation.ScenarioTest;
import fr.fidorial.world.BlockFace;
import fr.fidorial.world.World;
import fr.fidorial.world.block.BlockData;
import fr.fidorial.world.block.Blocks;
import fr.fidorial.world.block.PropertyValue;
import fr.fidorial.world.portal.PortalRegistry;
import fr.fidorial.world.portal.PortalType;
import net.kyori.adventure.key.Key;

import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

import static fr.euphyllia.fidorial.server.tests.BlockDropTests.Y;
import static fr.euphyllia.fidorial.server.tests.BlockDropTests.player;
import static fr.euphyllia.fidorial.server.tests.BlockDropTests.set;
import static fr.euphyllia.fidorial.server.tests.BlockTestSupport.defaults;
import static fr.euphyllia.fidorial.server.tests.BlockTestSupport.server;
import static fr.fidorial.world.block.BlockProperties.LEVEL_0_15;
import static fr.fidorial.world.block.BlockProperties.WATERLOGGED;

/// Portal types put together with the builder of the API: the pieces it checks, the states of a block
/// set aside as portal blocks, a frame opened by the water a player pours from a bucket, and the
/// registrations of plugins stacking on top of the types of the server and going away with their owner.
///
/// The types are made of blocks given one at a time: a tag changing once the server started sends
/// every player back to the configuration phase. The types of the test plugin are driven through its
/// own tests.
@SuppressWarnings("unused")
public final class CustomPortalTests {

    private static final Key GATE = Key.key("fidorial_tests", "gate");

    /// A frame opened by water, as a plugin may build one, for the test pouring a bucket into it.
    private static final Key POOL = Key.key("fidorial_tests", "pool");

    private CustomPortalTests() {
    }

    private static Plugin owner() {
        return new Plugin() {
            @Override
            public void onLoad(final PluginContext context) {
                Plugin.super.onLoad(context);
            }
        };
    }

    private static PortalRegistry registry() {
        return server().registries().portals();
    }

    /// {@return a builder of a complete type}: a square of bookshelves around a block of the portal,
    /// leading nowhere. No test lays bookshelves, so that the type standing in effect for a moment
    /// changes nothing elsewhere.
    private static PortalType.Builder gate() {
        final BlockData air = defaults(BlockTypeKeys.AIR);
        return registry().builder(GATE)
                .portalBlocks(BlockTypeTagKeys.ENCHANTMENT_POWER_PROVIDER)
                .closedBlock(air)
                .pattern(pattern -> pattern
                        .rows("GGG", "G.G", "GGG")
                        .upright(true)
                        .frameCell('G', BlockTypeTagKeys.ENCHANTMENT_POWER_PROVIDER, List.of(), List.of())
                        .portalCell('.')
                        .portal(defaults(BlockTypeKeys.BOOKSHELF)));
    }

    /// {@return {@code true} if building throws an exception of a kind}
    private static boolean throwsOn(final Class<? extends RuntimeException> kind, final Runnable building) {
        try {
            building.run();
            return false;
        } catch (final RuntimeException thrown) {
            return kind.isInstance(thrown);
        }
    }

    @ScenarioTest(timeoutTicks = 20)
    public static void builderChecksItsPieces(final ScenarioTestHelper helper) {
        helper.sequence()
                .execute(() -> {
                    final BlockData air = defaults(BlockTypeKeys.AIR);
                    helper.assertTrue(gate().build().key().equals(GATE), "A complete gate should be built");
                    helper.assertTrue(throwsOn(IllegalStateException.class, () -> registry().builder(GATE)
                                    .closedBlock(air)
                                    .pattern(pattern -> pattern.rows("G.G").frameCell('G', BlockTypeTagKeys.ENCHANTMENT_POWER_PROVIDER,
                                            List.of(), List.of()).portalCell('.').portal(air))
                                    .build()),
                            "A type without portal blocks should be refused");
                    helper.assertTrue(throwsOn(IllegalStateException.class, () -> registry().builder(GATE)
                                    .portalBlocks(BlockTypeTagKeys.ENCHANTMENT_POWER_PROVIDER)
                                    .closedBlock(air)
                                    .build()),
                            "A type without frame should be refused");
                    helper.assertTrue(throwsOn(IllegalStateException.class, () -> gate()
                                    .pattern(pattern -> pattern.rows("GXG").frameCell('G', BlockTypeTagKeys.ENCHANTMENT_POWER_PROVIDER,
                                            List.of(), List.of()).portalCell('.').portal(air))
                                    .build()),
                            "A character of the pattern standing for nothing should be refused");
                    helper.assertTrue(throwsOn(IllegalStateException.class, () -> gate()
                                    .exit(exit -> exit.linkedPortal(portal -> portal.poi(GATE).searchRadius(16)))
                                    .build()),
                            "An exit out of a linked portal should be refused for a pattern");
                    helper.assertTrue(throwsOn(IllegalStateException.class, () -> gate().link(link -> link.rollsCredits(true)).build()),
                            "A link leading nowhere should be refused");
                    helper.assertTrue(throwsOn(IllegalArgumentException.class, () -> gate().frame(frame -> frame.width(0, 3))),
                            "A frame narrower than a block should be refused");
                    helper.assertTrue(throwsOn(IllegalArgumentException.class,
                                    () -> gate().frame(frame -> frame.portal(defaults(BlockTypeKeys.NETHER_PORTAL), null))),
                            "A frame without portal block along Z should be refused");
                    helper.assertTrue(throwsOn(IllegalArgumentException.class, () -> gate().portalBlocks(BlockTypeKeys.LIGHT, (PropertyValue<?>[]) null)),
                            "Portal blocks without properties should be refused");
                    helper.assertTrue(throwsOn(IllegalArgumentException.class,
                                    () -> gate().portalBlocks(BlockTypeKeys.LIGHT, LEVEL_0_15.is(7), LEVEL_0_15.is(3))),
                            "Portal blocks given two values of one property should be refused");
                    helper.assertTrue(throwsOn(IllegalArgumentException.class, () -> gate().exit(exit -> {
                            })),
                            "An exit picking nothing should be refused");
                })
                .build();
    }

    @ScenarioTest(timeoutTicks = 20)
    public static void portalBlocksMayBeSomeStatesOnly(final ScenarioTestHelper helper) {
        helper.sequence()
                .execute(() -> {
                    final Plugin owner = owner();
                    final PortalType lights = gate()
                            .portalBlocks(BlockTypeKeys.LIGHT, LEVEL_0_15.is(7), WATERLOGGED.is(false))
                            .build();
                    final BlockData light = defaults(BlockTypeKeys.LIGHT);
                    final BlockData set = Objects.requireNonNull(Blocks.data("minecraft:light[level=7,waterlogged=false]"));
                    final BlockData wet = Objects.requireNonNull(Blocks.data("minecraft:light[level=7,waterlogged=true]"));
                    try {
                        registry().register(lights, owner);
                        helper.assertTrue(lights.isPortalBlock(set) && registry().typeOf(set).orElse(null) == lights,
                                "The light having every property should be a portal block");
                        helper.assertFalse(lights.isPortalBlock(light) || lights.isPortalBlock(wet),
                                "A light lacking a property should not be a portal block");
                        helper.assertTrue(lights.isPortalBlock(defaults(BlockTypeKeys.BOOKSHELF)),
                                "The blocks given in any state should stay portal blocks");
                    } finally {
                        registry().unregisterAll(owner);
                    }
                    helper.assertTrue(registry().typeOf(set).isEmpty(), "No light should be a portal block once the type went away");
                })
                .build();
    }

    @ScenarioTest(timeoutTicks = 100)
    public static void waterFromABucketOpensAFrame(final ScenarioTestHelper helper) {
        final World world = helper.world();
        final Plugin owner = owner();
        final BlockData pool = Objects.requireNonNull(Blocks.data("minecraft:light[level=3,waterlogged=false]"));
        // a frame of lodestone two blocks wide and three high, along X, standing on the floor
        final List<BlockPosition> inside = List.of(
                Position.block(8, Y + 1, 8), Position.block(9, Y + 1, 8), Position.block(8, Y + 2, 8),
                Position.block(9, Y + 2, 8), Position.block(8, Y + 3, 8), Position.block(9, Y + 3, 8));
        final AtomicReference<ServerPlayer> player = new AtomicReference<>();
        helper.sequence()
                .execute(() -> {
                    registry().register(registry().builder(POOL)
                            .portalBlocks(BlockTypeKeys.LIGHT, LEVEL_0_15.is(3))
                            .closedBlock(defaults(BlockTypeKeys.AIR))
                            .frame(frame -> frame
                                    .blocks(BlockTypeKeys.LODESTONE)
                                    .replaceable(BlockTypeTagKeys.AIR)
                                    .replaceable(BlockTypeKeys.WATER)
                                    .width(2, 2)
                                    .height(3, 3)
                                    .portal(pool))
                            .ignition(ignition -> ignition.blocks(BlockTypeKeys.WATER))
                            .build(), owner);
                    for (int x = 8; x <= 9; x++) {
                        set(world, Position.block(x, Y, 8), "minecraft:lodestone");
                        set(world, Position.block(x, Y + 4, 8), "minecraft:lodestone");
                    }
                    for (int y = Y + 1; y <= Y + 3; y++) {
                        set(world, Position.block(7, y, 8), "minecraft:lodestone");
                        set(world, Position.block(10, y, 8), "minecraft:lodestone");
                    }
                    player.set(player(helper, "pool_opener", GameMode.SURVIVAL, ItemStack.of(ItemKeys.WATER_BUCKET)));
                    // poured on the bottom of the frame, the way a client does
                    player.get().connection().mockReceive(new ServerboundUseItemOnPacket(EquipmentSlot.MAIN_HAND, Position.block(8, Y, 8), BlockFace.UP,
                            0.5f, 1.0f, 0.5f, false, 0));
                })
                .waitUntil(() -> inside.stream().allMatch(block -> world.blockStateId(block) == pool.networkId()),
                        "Expected the water poured from the bucket to open the frame")
                .execute(() -> {
                    registry().unregisterAll(owner);
                    final ItemStack held = player.get().inventory().get(player.get().selectedSlot());
                    helper.assertTrue(held.id().equals(ItemKeys.BUCKET), "The bucket should be left empty, holding " + held);
                })
                .build();
    }

    @ScenarioTest(timeoutTicks = 20)
    public static void registrationsStackAndGoAway(final ScenarioTestHelper helper) {
        helper.sequence()
                .execute(() -> {
                    final Plugin first = owner();
                    final Plugin second = owner();
                    final PortalType older = gate().build();
                    final PortalType newer = gate().build();
                    final BlockData shelf = defaults(BlockTypeKeys.BOOKSHELF);
                    try {
                        registry().register(older, first);
                        registry().register(newer, second);
                        helper.assertTrue(registry().type(GATE).orElse(null) == newer, "The latest registration should be in effect");
                        helper.assertTrue(registry().types().getFirst() == newer, "The latest registration should come first");
                        helper.assertTrue(registry().typeOf(shelf).orElse(null) == newer, "Its portal blocks should belong to it");
                        helper.assertTrue(registry().unregister(GATE, second), "The second owner should take its type back");
                        helper.assertTrue(registry().type(GATE).orElse(null) == older, "The older registration should be in effect again");
                    } finally {
                        registry().unregisterAll(first);
                        registry().unregisterAll(second);
                    }
                    helper.assertTrue(registry().type(GATE).isEmpty(), "No type should stay once its owners took it back");
                    helper.assertTrue(registry().typeOf(shelf).isEmpty(), "Its portal blocks should belong to no type any more");
                    helper.assertTrue(registry().type(PortalTests.NETHER).isPresent(), "The types of the server should stay");
                })
                .build();
    }
}
