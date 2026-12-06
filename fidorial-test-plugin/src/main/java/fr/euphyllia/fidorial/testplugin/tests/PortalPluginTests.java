package fr.euphyllia.fidorial.testplugin.tests;

import fr.euphyllia.fidorial.testplugin.portal.AetherPortal;
import fr.euphyllia.fidorial.testplugin.portal.TestPortals;
import fr.fidorial.entity.Entity;
import fr.fidorial.entity.GameMode;
import fr.fidorial.entity.ItemEntity;
import fr.fidorial.entity.player.Player;
import fr.fidorial.item.ItemStack;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.math.Location;
import fr.fidorial.math.Position;
import fr.fidorial.registry.keys.BlockTypeKeys;
import fr.fidorial.registry.keys.ItemKeys;
import fr.fidorial.testing.ScenarioTestHelper;
import fr.fidorial.testing.annotation.ScenarioTest;
import fr.fidorial.world.BlockFace;
import fr.fidorial.world.World;
import fr.fidorial.world.block.BlockData;
import fr.fidorial.world.block.Blocks;
import fr.fidorial.world.portal.PortalEngine;
import fr.fidorial.world.portal.PortalFrame;
import fr.fidorial.world.portal.PortalRegistry;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.atomic.AtomicReference;

/**
 * The portals the plugin puts together with the builder of the API, driven through the API alone: the
 * home portal, its frame found, opened with the item the plugin chose, an item going through it to
 * the overworld, and the portal closed by the engine; the Aether portal, opened by water, standing in
 * the tripwires set aside for it, and an item going through it to the Aether, where a portal is built
 * for it.
 */
public final class PortalPluginTests {

    /**
     * The top layer of the floor of the test worlds.
     */
    private static final int FLOOR = -49;

    /**
     * How long the item may take to come out: the chunk of the spawn of the overworld may have to be
     * loaded.
     */
    private static final int TRAVEL_TICKS = 600;

    private static int stateId(final String block) {
        return Objects.requireNonNull(Blocks.data(block), () -> "unknown block " + block).networkId();
    }

    private static BlockData block(final String state) {
        return Objects.requireNonNull(Blocks.data(state), () -> "unknown block " + state);
    }

    private static boolean isGateway(final World world, final BlockPosition position) {
        return world.blockKeyAt(position).filter(BlockTypeKeys.END_GATEWAY::equals).isPresent();
    }

    @ScenarioTest(group = "testplugin.portals", timeoutTicks = TRAVEL_TICKS)
    public static void homePortalSendsItemsToTheOverworld(final ScenarioTestHelper helper) {
        final World world = helper.world();
        final Player player = helper.summonPlayer("HomeOpener", Location.of(world, 0.5, FLOOR + 1, 0.5, 0f, 0f), GameMode.SURVIVAL);
        final PortalEngine portals = player.server().services().find(PortalEngine.class).orElseThrow();
        final World overworld = player.server().worlds().get(TestPortals.OVERWORLD).orElseThrow();
        // a frame one block wide and two high, along X
        final BlockPosition bottom = Position.block(4, FLOOR + 1, 4);
        final BlockPosition lower = Position.block(4, FLOOR + 2, 4);
        final BlockPosition upper = Position.block(4, FLOOR + 3, 4);
        final List<CompletableFuture<Boolean>> laid = new ArrayList<>();
        final AtomicReference<Entity> item = new AtomicReference<>();
        helper.sequence()
                .waitUntil(() -> world.entity(player.entityId()).isPresent(), "Expected the player in the world")
                .execute(() -> {
                    final int frame = stateId("minecraft:crying_obsidian");
                    for (final BlockPosition block : List.of(bottom, Position.block(4, FLOOR + 4, 4),
                            Position.block(3, FLOOR + 2, 4), Position.block(3, FLOOR + 3, 4),
                            Position.block(5, FLOOR + 2, 4), Position.block(5, FLOOR + 3, 4))) {
                        laid.add(world.setBlockStateId(block, frame));
                    }
                })
                .waitUntil(() -> laid.stream().allMatch(CompletableFuture::isDone), "Expected the frame to be laid")
                .execute(() -> {
                    final PortalFrame frame = portals.findFrame(world, lower).orElse(null);
                    helper.assertTrue(frame != null && frame.type().key().equals(TestPortals.HOME)
                                    && frame.interior().equals(List.of(lower, upper)) && !frame.isOpen(),
                            "The crying obsidian should make a closed frame of the home portal, got " + frame);
                    final int slot = player.selectedSlot();
                    player.inventory().set(slot, ItemStack.of(ItemKeys.AMETHYST_SHARD, 2));
                    helper.assertTrue(portals.useItem(player, slot, bottom, BlockFace.UP), "The amethyst shard should open the frame");
                    helper.assertTrue(isGateway(world, lower) && isGateway(world, upper), "The frame should hold its portal blocks");
                    helper.assertTrue(player.inventory().get(slot).count() == 1, "One shard should be used up");

                    // a drop lands a little off the point: in the middle of the lower block, it stays in it
                    final ItemEntity dropped = world.dropItem(Location.of(world, 4.5, FLOOR + 2.5, 4.5), ItemStack.of(ItemKeys.PRISMARINE_SHARD, 1));
                    // nobody picks it up, nor does it merge, in the overworld shared with the other tests
                    dropped.setPickupDelay(ItemEntity.INFINITE_PICKUP_DELAY);
                    dropped.setVelocity(0.0, 0.0, 0.0);
                    item.set(dropped);
                })
                .waitUntil(() -> overworld.entity(item.get().uuid()).isPresent(), "Expected the item to come out in the overworld")
                .execute(() -> {
                    helper.assertTrue(item.get().portalCooldown() > 0, "The item should wait before a portal takes it again");
                    helper.assertTrue(portals.close(world, lower, null), "The engine should close the home portal");
                    helper.assertFalse(isGateway(world, lower) || isGateway(world, upper), "No portal block should stay");
                })
                .build();
    }

    @ScenarioTest(group = "testplugin.portals", timeoutTicks = TRAVEL_TICKS)
    public static void waterOpensTheAetherPortal(final ScenarioTestHelper helper) {
        final World world = helper.world();
        final Player player = helper.summonPlayer("AetherOpener", Location.of(world, 8.5, FLOOR + 1, 4.5, 0f, 0f), GameMode.SURVIVAL);
        final PortalEngine portals = player.server().services().find(PortalEngine.class).orElseThrow();
        final PortalRegistry types = player.server().registries().portals();
        final World aether = AetherPortal.world(player.server());
        // a frame two blocks wide and three high, along Z
        final List<BlockPosition> inside = new ArrayList<>();
        for (int y = FLOOR + 2; y <= FLOOR + 4; y++) {
            inside.add(Position.block(12, y, 12));
            inside.add(Position.block(12, y, 13));
        }
        final BlockPosition poured = Position.block(12, FLOOR + 2, 12);
        final int alongZ = stateId(AetherPortal.ALONG_Z);
        final List<CompletableFuture<Boolean>> laid = new ArrayList<>();
        final AtomicReference<Entity> item = new AtomicReference<>();
        final BlockData water = block("minecraft:water");
        final AtomicReference<CompletableFuture<Boolean>> pouring = new AtomicReference<>();
        final AtomicReference<CompletableFuture<Boolean>> moved = new AtomicReference<>();
        helper.sequence()
                .waitUntil(() -> world.entity(player.entityId()).isPresent(), "Expected the player in the world")
                .execute(() -> {
                    final int frame = stateId("minecraft:glowstone");
                    for (int z = 12; z <= 13; z++) {
                        laid.add(world.setBlockStateId(Position.block(12, FLOOR + 1, z), frame));
                        laid.add(world.setBlockStateId(Position.block(12, FLOOR + 5, z), frame));
                    }
                    for (int y = FLOOR + 2; y <= FLOOR + 4; y++) {
                        laid.add(world.setBlockStateId(Position.block(12, y, 11), frame));
                        laid.add(world.setBlockStateId(Position.block(12, y, 14), frame));
                    }
                })
                .waitUntil(() -> laid.stream().allMatch(CompletableFuture::isDone), "Expected the frame to be laid")
                .execute(() -> {
                    final PortalFrame frame = portals.findFrame(world, poured).orElse(null);
                    helper.assertTrue(frame != null && frame.type().key().equals(AetherPortal.KEY)
                                    && frame.interior().size() == inside.size() && !frame.isOpen(),
                            "The glowstone should make a closed frame of the Aether portal, got " + frame);
                    helper.assertTrue(types.typeOf(block("minecraft:tripwire")).isEmpty(),
                            "A tripwire outside the states set aside for the portal should stay a tripwire");
                    helper.assertTrue(types.typeOf(block(AetherPortal.ALONG_Z)).map(type -> type.key().equals(AetherPortal.KEY))
                            .orElse(false), "The tripwire set aside for the portal should be one of its blocks");
                    pouring.set(world.setBlockStateId(poured, water.networkId()));
                })
                .waitUntil(() -> pouring.get().isDone(), "Expected the water to be poured")
                .execute(() -> {
                    // a block written through the API tells no engine: the portals are told, as the server
                    // tells them of the water a bucket pours
                    portals.blockChanged(world, poured, block("minecraft:air"), water);
                    helper.assertTrue(inside.stream().allMatch(block -> world.blockStateId(block) == alongZ),
                            "The water should open the frame, its portal blocks standing along Z");

                    // dropped aside, then moved into the middle of the portal: a drop lands a little off the point
                    final ItemEntity dropped = world.dropItem(Location.of(world, 8.5, FLOOR + 1.5, 10.5), ItemStack.of(ItemKeys.FEATHER, 1));
                    dropped.setPickupDelay(ItemEntity.INFINITE_PICKUP_DELAY);
                    dropped.setVelocity(0.0, 0.0, 0.0);
                    item.set(dropped);
                    moved.set(dropped.teleport(12.5, FLOOR + 2.0, 12.5));
                })
                .waitUntil(() -> aether.entity(item.get().uuid()).isPresent(), "Expected the item to come out in the Aether")
                .execute(() -> {
                    helper.assertTrue(moved.get().getNow(false), "The item should have been moved into the portal");
                    final Location out = aether.entity(item.get().uuid()).orElseThrow().location();
                    helper.assertTrue(portalAround(portals, aether, out), "A portal of the Aether should stand where the item came out, at " + out);
                    helper.assertTrue(portals.close(world, poured, null), "The engine should close the Aether portal");
                    helper.assertTrue(inside.stream().noneMatch(block -> world.blockKeyAt(block).isPresent()), "Only air should stay inside");
                })
                .build();
    }

    /**
     * {@return {@code true} if an open portal of the Aether stands within two blocks of a point}
     */
    private static boolean portalAround(final PortalEngine portals, final World world, final Location at) {
        final int x = (int) Math.floor(at.x());
        final int y = (int) Math.floor(at.y());
        final int z = (int) Math.floor(at.z());
        for (int dx = -2; dx <= 2; dx++) {
            for (int dy = -2; dy <= 2; dy++) {
                for (int dz = -2; dz <= 2; dz++) {
                    final boolean aether = portals.portalAt(world, Position.block(x + dx, y + dy, z + dz))
                            .map(frame -> frame.type().key().equals(AetherPortal.KEY))
                            .orElse(false);
                    if (aether) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
