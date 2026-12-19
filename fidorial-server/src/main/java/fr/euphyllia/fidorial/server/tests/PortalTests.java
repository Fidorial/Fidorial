package fr.euphyllia.fidorial.server.tests;

import fr.euphyllia.fidorial.server.world.ServerWorld;
import fr.euphyllia.fidorial.server.world.storage.Dimension;
import fr.fidorial.entity.Entity;
import fr.fidorial.entity.GameMode;
import fr.fidorial.entity.ItemEntity;
import fr.fidorial.entity.TeleportCause;
import fr.fidorial.entity.player.Player;
import fr.fidorial.event.Subscription;
import fr.fidorial.event.portal.EntityPortalEnterEvent;
import fr.fidorial.event.portal.EntityPortalEvent;
import fr.fidorial.event.portal.EntityPortalExitEvent;
import fr.fidorial.event.portal.EntityPortalReadyEvent;
import fr.fidorial.event.portal.EntityPortalTeleportEvent;
import fr.fidorial.event.portal.PortalCloseEvent;
import fr.fidorial.event.portal.PortalOpenEvent;
import fr.fidorial.item.ItemStack;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.math.Location;
import fr.fidorial.math.Position;
import fr.fidorial.registry.keys.BlockTypeKeys;
import fr.fidorial.registry.keys.GameRuleKeys;
import fr.fidorial.registry.keys.ItemKeys;
import fr.fidorial.testing.ScenarioTestHelper;
import fr.fidorial.testing.annotation.ScenarioTest;
import fr.fidorial.world.BlockFace;
import fr.fidorial.world.World;
import fr.fidorial.world.block.BlockData;
import fr.fidorial.world.block.data.Orientable;
import fr.fidorial.world.portal.PortalEngine;
import fr.fidorial.world.portal.PortalFrame;
import fr.fidorial.world.portal.PortalType;
import net.kyori.adventure.key.Key;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicReference;

import static fr.euphyllia.fidorial.server.tests.BlockTestSupport.Y;
import static fr.euphyllia.fidorial.server.tests.BlockTestSupport.defaults;
import static fr.euphyllia.fidorial.server.tests.BlockTestSupport.load;
import static fr.euphyllia.fidorial.server.tests.BlockTestSupport.server;
import static fr.euphyllia.fidorial.server.tests.BlockTestSupport.set;

/**
 * The built-in {@code fidorial:nether} portal: frames found, opened and closed, the
 * events around them, the game rules it reads, and entities going through to the Nether and back.
 *
 * <p>Each test builds its portals in its own world, where the ignition of the type opens no frame:
 * they are opened through the engine. Those portals lead to the Nether, shared by every test, so
 * listeners only look at their own test.</p>
 */
@SuppressWarnings("unused")
public final class PortalTests {

    /**
     * The key of the type under test.
     */
    static final Key NETHER = Key.key("fidorial", "nether");

    /**
     * The name its portal blocks are recorded under.
     */
    private static final String POI = "minecraft:nether_portal";

    /**
     * Where the round trip goes in, along Z: the frames of the other tests lead to the same corner
     * of the Nether, which they all share, and the traveller is to come out in a portal of its own.
     */
    private static final int ROUND_TRIP_Z = 450;

    /**
     * The height of the lowest block inside the portal waiting in the Nether for the round trip.
     */
    private static final int ROUND_TRIP_NETHER_BOTTOM = 70;

    /**
     * How long an entity may take to come out on the other side: the chunks of the Nether around its
     * exit may have to be generated.
     */
    private static final int TRAVEL_TICKS = 600;

    private PortalTests() {
    }

    static PortalEngine portals() {
        return server().worlds().portals();
    }

    private static PortalType nether() {
        return server().registries().portals().type(NETHER).orElseThrow();
    }

    /**
     * Builds an obsidian frame, its corners left out, the lowest block of its inside at {@code (x, Y + 1, z)}.
     */
    private static void frame(final World world, final Orientable.Axis axis, final int x, final int z, final int width,
                              final int height) {
        frame(world, axis, x, Y + 1, z, width, height);
    }

    /**
     * Builds an obsidian frame, its corners left out, the lowest block of its inside at {@code (x, bottom, z)}.
     */
    private static void frame(final World world, final Orientable.Axis axis, final int x, final int bottom, final int z,
                              final int width, final int height) {
        load(world, Position.block(x, bottom - 1, z));
        final BlockData obsidian = defaults(BlockTypeKeys.OBSIDIAN);
        for (int along = -1; along <= width; along++) {
            for (int up = -1; up <= height; up++) {
                final boolean side = along == -1 || along == width;
                final boolean end = up == -1 || up == height;
                // the edges, not the corners, which a frame does without
                if (side != end) {
                    set(world, at(axis, x, bottom, z, along, up), obsidian);
                }
            }
        }
    }

    private static BlockPosition at(final Orientable.Axis axis, final int x, final int z, final int along, final int up) {
        return at(axis, x, Y + 1, z, along, up);
    }

    private static BlockPosition at(final Orientable.Axis axis, final int x, final int bottom, final int z, final int along,
                                    final int up) {
        return axis == Orientable.Axis.X
                ? Position.block(x + along, bottom + up, z)
                : Position.block(x, bottom + up, z + along);
    }

    /**
     * Opens a portal of 2 by 3 in the Nether along X, the lowest block of its inside at
     * {@code (x, ROUND_TRIP_NETHER_BOTTOM, z)}, what stands there cleared first: on the thread owning it.
     *
     * @return when it is open, or could not be
     */
    private static CompletableFuture<Boolean> openNetherFrame(final World nether, final int x, final int z) {
        final CompletableFuture<Boolean> opened = new CompletableFuture<>();
        final BlockPosition bottom = Position.block(x, ROUND_TRIP_NETHER_BOTTOM, z);
        final boolean scheduled = nether.scheduler().execute(nether.key(), bottom.chunk(), () -> {
            try {
                load(nether, bottom);
                for (int along = -1; along <= 2; along++) {
                    for (int up = -1; up <= 3; up++) {
                        set(nether, at(Orientable.Axis.X, x, ROUND_TRIP_NETHER_BOTTOM, z, along, up), defaults(BlockTypeKeys.AIR));
                    }
                }
                frame(nether, Orientable.Axis.X, x, ROUND_TRIP_NETHER_BOTTOM, z, 2, 3);
                opened.complete(portals().findFrame(nether, bottom).map(frame -> portals().open(frame, null)).orElse(false));
            } catch (final RuntimeException exception) {
                opened.completeExceptionally(exception);
            }
        });
        if (!scheduled) {
            opened.complete(false);
        }
        return opened;
    }

    private static boolean isPortal(final World world, final BlockPosition position) {
        return world.blockKeyAt(position).filter(BlockTypeKeys.NETHER_PORTAL::equals).isPresent();
    }

    private static boolean allPortal(final World world, final PortalFrame frame) {
        return frame.interior().stream().allMatch(block -> isPortal(world, block));
    }

    private static boolean noPortal(final World world, final PortalFrame frame) {
        return frame.interior().stream().noneMatch(block -> isPortal(world, block));
    }

    private static PortalFrame openFrame(final ScenarioTestHelper helper, final World world, final int x, final int z) {
        frame(world, Orientable.Axis.X, x, z, 2, 3);
        final PortalFrame frame = portals().findFrame(world, Position.block(x, Y + 1, z)).orElse(null);
        helper.assertTrue(frame != null, "A 2 by 3 frame of obsidian should be found");
        helper.assertTrue(portals().open(frame, null), "The engine should open the frame");
        return frame;
    }

    private static World theNether() {
        final World world = server().worlds().manager().world(Dimension.THE_NETHER.id());
        if (world == null) {
            throw new IllegalStateException("The Nether is not loaded");
        }
        return world;
    }

    private static int recorded(final World world, final BlockPosition around) {
        try {
            return ((ServerWorld) world).portalIndex().portalsAround(around, 16, POI).size();
        } catch (final IOException exception) {
            throw new UncheckedIOException(exception);
        }
    }

    @ScenarioTest(timeoutTicks = 20)
    public static void findsEmptyFrames(final ScenarioTestHelper helper) {
        final World world = helper.world();
        helper.sequence()
                .execute(() -> {
                    frame(world, Orientable.Axis.X, 2, 2, 2, 3);
                    final Optional<PortalFrame> small = portals().findFrame(world, Position.block(3, Y + 3, 2));
                    helper.assertTrue(small.isPresent(), "The smallest frame should be found from its top corner");
                    final PortalFrame frame = small.get();
                    helper.assertTrue(frame.type().key().equals(NETHER), "The frame should be of " + NETHER + ", not " + frame.type().key());
                    helper.assertTrue(frame.interior().size() == 6 && frame.frame().size() == 10,
                            "The frame should be 2 by 3 inside, edged by 10 blocks, got " + frame.interior() + " in " + frame.frame());
                    helper.assertTrue(frame.isComplete() && !frame.isOpen(), "An empty frame may open, and is not open yet");
                    helper.assertTrue(frame.contains(Position.block(2, Y + 1, 2)) && frame.contains(Position.block(3, Y + 3, 2))
                                    && !frame.contains(Position.block(4, Y + 2, 2)),
                            "The frame should contain its inside only");
                    helper.assertTrue(frame.frame().contains(Position.block(1, Y + 2, 2)) && frame.frame().contains(Position.block(3, Y + 4, 2)),
                            "The frame should list its edges");

                    frame(world, Orientable.Axis.Z, 10, 2, 4, 5);
                    final Optional<PortalFrame> wide = portals().findFrame(world, Position.block(10, Y + 1, 4));
                    helper.assertTrue(wide.isPresent() && wide.get().interior().size() == 20
                                    && wide.get().contains(Position.block(10, Y + 5, 5)) && !wide.get().contains(Position.block(11, Y + 1, 4)),
                            "A 4 by 5 frame along Z should be found, got " + wide);

                    frame(world, Orientable.Axis.X, 20, 2, 2, 3);
                    set(world, at(Orientable.Axis.X, 20, 2, 2, 1), defaults(BlockTypeKeys.AIR));
                    helper.assertTrue(portals().findFrame(world, Position.block(20, Y + 1, 2)).isEmpty(),
                            "A frame missing a block of its side should not be found");

                    frame(world, Orientable.Axis.X, 30, 2, 2, 3);
                    set(world, Position.block(30, Y + 2, 2), defaults(BlockTypeKeys.STONE));
                    helper.assertTrue(portals().findFrame(world, Position.block(31, Y + 1, 2)).isEmpty(),
                            "A frame with a block inside should not be found");
                })
                .build();
    }

    @ScenarioTest(timeoutTicks = 20)
    public static void portalClosesWithItsFrame(final ScenarioTestHelper helper) {
        final World world = helper.world();
        helper.sequence()
                .execute(() -> {
                    final PortalFrame frame = openFrame(helper, world, 2, 2);
                    helper.assertTrue(allPortal(world, frame), "Every block inside the frame should be a portal block");
                    helper.assertTrue(server().registries().portals().typeOf(defaults(BlockTypeKeys.NETHER_PORTAL))
                                    .map(type -> type.key().equals(NETHER)).orElse(false),
                            "The portal block should belong to " + NETHER);
                    final Optional<PortalFrame> open = portals().portalAt(world, Position.block(3, Y + 2, 2));
                    helper.assertTrue(open.isPresent() && open.get().isOpen() && open.get().interior().equals(frame.interior()),
                            "The portal should be found from any of its blocks, got " + open);
                    helper.assertTrue(recorded(world, Position.block(2, Y, 2)) == 6, "The six portal blocks should be recorded");

                    // a block in front of the portal does not touch its frame
                    set(world, Position.block(2, Y + 2, 3), defaults(BlockTypeKeys.STONE));
                    set(world, Position.block(2, Y + 2, 3), defaults(BlockTypeKeys.AIR));
                    helper.assertTrue(allPortal(world, frame), "A block changing in front of the portal should not close it");

                    set(world, at(Orientable.Axis.X, 2, 2, 2, 1), defaults(BlockTypeKeys.AIR));
                    helper.assertTrue(noPortal(world, frame), "Breaking a block of the frame should close the whole portal");
                    helper.assertTrue(recorded(world, Position.block(2, Y, 2)) == 0, "No portal block should be recorded once the portal closed");
                })
                .build();
    }

    @ScenarioTest(timeoutTicks = 20)
    public static void ignitionOnlyOpensFramesOfItsWorlds(final ScenarioTestHelper helper) {
        final World world = helper.world();
        final Player player = helper.summonPlayer("PortalIgniter", Location.of(world, 0.5, Y, 0.5), GameMode.SURVIVAL);
        helper.sequence()
                .waitUntil(() -> world.entity(player.entityId()).isPresent(), "Expected the player in the world")
                .execute(() -> {
                    frame(world, Orientable.Axis.X, 2, 2, 2, 3);
                    final int slot = player.selectedSlot();
                    player.inventory().set(slot, ItemStack.of(ItemKeys.FLINT_AND_STEEL, 1));
                    helper.assertFalse(portals().useItem(player, slot, Position.block(2, Y, 2), BlockFace.UP),
                            "Flint and steel should open no frame in a world the ignition does not list");
                    set(world, Position.block(2, Y + 1, 2), defaults(BlockTypeKeys.FIRE));
                    helper.assertFalse(isPortal(world, Position.block(3, Y + 1, 2)), "Fire placed there should stay fire");
                })
                .build();
    }

    @ScenarioTest(timeoutTicks = 20)
    public static void recordedPortalsSurviveASave(final ScenarioTestHelper helper) {
        final World world = helper.world();
        helper.sequence()
                .execute(() -> {
                    openFrame(helper, world, 2, 2);
                    // written to the disk, then forgotten: the next look reads them back
                    ((ServerWorld) world).portalIndex().save(_ -> false);
                    helper.assertTrue(recorded(world, Position.block(2, Y, 2)) == 6,
                            "The six portal blocks should be read back from the region file");
                    helper.assertTrue(portals().close(world, Position.block(2, Y + 1, 2), null), "The engine should close the portal");
                    ((ServerWorld) world).portalIndex().save(_ -> false);
                    helper.assertTrue(recorded(world, Position.block(2, Y, 2)) == 0,
                            "No portal block should be read back once the portal closed");
                })
                .build();
    }

    @ScenarioTest(timeoutTicks = 20)
    public static void cancelledEventsKeepTheBlocks(final ScenarioTestHelper helper) {
        final World world = helper.world();
        helper.sequence()
                .execute(() -> {
                    frame(world, Orientable.Axis.X, 2, 2, 2, 3);
                    final PortalFrame frame = portals().findFrame(world, Position.block(2, Y + 1, 2)).orElseThrow();
                    try (final Subscription open = server().events().subscribe(PortalOpenEvent.class, event -> {
                        if (event.world() == world) {
                            event.setCancelled(true);
                        }
                    })) {
                        helper.assertFalse(portals().open(frame, null), "A cancelled open event should keep the frame empty");
                        helper.assertTrue(noPortal(world, frame), "No portal block should appear");
                    }
                    helper.assertTrue(portals().open(frame, null), "The frame should open once nobody cancels it");
                    helper.assertFalse(portals().open(frame, null), "An open frame does not open again");

                    try (final Subscription close = server().events().subscribe(PortalCloseEvent.class, event -> {
                        if (event.world() == world) {
                            event.setCancelled(true);
                        }
                    })) {
                        set(world, at(Orientable.Axis.X, 2, 2, -1, 0), defaults(BlockTypeKeys.AIR));
                        helper.assertTrue(allPortal(world, frame), "A cancelled close event should keep the portal blocks");
                    }
                    helper.assertTrue(portals().close(world, Position.block(2, Y + 1, 2), null), "The engine should close the portal");
                    helper.assertTrue(noPortal(world, frame), "Every portal block should go");
                })
                .build();
    }

    @ScenarioTest(timeoutTicks = 20)
    public static void transitionTimeFollowsTheGameRules(final ScenarioTestHelper helper) {
        final World world = helper.world();
        final Player survival = helper.summonPlayer("PortalSurvival", Location.of(world, 0.5, Y, 0.5), GameMode.SURVIVAL);
        final Player creative = helper.summonPlayer("PortalCreative", Location.of(world, 1.5, Y, 0.5), GameMode.CREATIVE);
        helper.sequence()
                .waitUntil(() -> world.entity(survival.entityId()).isPresent() && world.entity(creative.entityId()).isPresent(),
                        "Expected both players in the world")
                .execute(() -> {
                    final PortalType type = nether();
                    helper.assertTrue(type.transitionTime(survival) == 80, "A player should wait 80 ticks by default");
                    helper.assertTrue(type.transitionTime(creative) == 0, "A player in creative mode should not wait");
                    world.gameRules().setInt(GameRuleKeys.PLAYERS_NETHER_PORTAL_DEFAULT_DELAY, 5);
                    world.gameRules().setInt(GameRuleKeys.PLAYERS_NETHER_PORTAL_CREATIVE_DELAY, 3);
                    helper.assertTrue(type.transitionTime(survival) == 5, "The default delay of the world should apply");
                    helper.assertTrue(type.transitionTime(creative) == 3, "The creative delay of the world should apply");
                    helper.assertTrue(type.cooldown(survival) == 10, "A player should wait 10 ticks after travelling");
                })
                .build();
    }

    @ScenarioTest(timeoutTicks = 60)
    public static void gameRuleKeepsPlayersOutOfTheNether(final ScenarioTestHelper helper) {
        final World world = helper.world();
        final Player player = helper.summonPlayer("PortalForbidden", Location.of(world, 0.5, Y, 6.5), GameMode.SURVIVAL);
        final AtomicReference<CompletableFuture<Boolean>> travel = new AtomicReference<>();
        helper.sequence()
                .waitUntil(() -> world.entity(player.entityId()).isPresent(), "Expected the player in the world")
                .execute(() -> {
                    world.gameRules().setBoolean(GameRuleKeys.ALLOW_ENTERING_NETHER_USING_PORTALS, false);
                    openFrame(helper, world, 2, 2);
                    helper.assertTrue(nether().destination(player, world).isEmpty(), "The game rule should leave the portal leading nowhere");
                    travel.set(portals().travel(player, Position.block(2, Y + 1, 2)));
                })
                .waitUntil(() -> travel.get().isDone(), "Expected the travel to be refused")
                .execute(() -> {
                    helper.assertFalse(travel.get().join(), "The game rule should keep the player out of the Nether");
                    helper.assertTrue(player.world() == world, "The player should stay in their world");
                    helper.assertTrue(player.portalCooldown() > 0, "The player should still wait their cooldown");
                })
                .build();
    }

    /**
     * A portal tells plugins it teleports a player: refusing the teleport keeps the player on this side.
     */
    @ScenarioTest(timeoutTicks = TRAVEL_TICKS)
    public static void refusedTeleportKeepsPlayersOnThisSideOfThePortal(final ScenarioTestHelper helper) {
        final World world = helper.world();
        final Player player = helper.summonPlayer("PortalRefusedTp", Location.of(world, 0.5, Y, 6.5), GameMode.SURVIVAL);
        final List<TeleportCause> causes = new CopyOnWriteArrayList<>();
        final AtomicReference<Subscription> listener = new AtomicReference<>();
        final AtomicReference<CompletableFuture<Boolean>> travel = new AtomicReference<>();
        helper.sequence()
                .waitUntil(() -> world.entity(player.entityId()).isPresent(), "Expected the player in the world")
                .execute(() -> {
                    listener.set(PlayerTeleportTests.listen(player, event -> {
                        causes.add(event.cause());
                        event.setCancelled(true);
                    }));
                    openFrame(helper, world, 2, 2);
                    travel.set(portals().travel(player, Position.block(2, Y + 1, 2)));
                })
                .waitUntil(() -> travel.get().isDone(), "Expected the travel to be refused")
                .execute(() -> {
                    listener.get().unsubscribe();
                    helper.assertFalse(travel.get().join(), "A refused teleport should end the travel");
                    helper.assertTrue(player.world() == world, "The player should stay in their world");
                    helper.assertTrue(causes.equals(List.of(TeleportCause.PORTAL)),
                            "The portal should tell it teleports the player, once, got " + causes);
                })
                .build();
    }

    /**
     * A player in creative mode walks into a portal and comes out in the Nether, out of a portal built
     * for them; sent back, they come out of the portal they went in through.
     */
    @ScenarioTest(timeoutTicks = 2 * TRAVEL_TICKS)
    public static void playerTravelsToTheNetherAndBack(final ScenarioTestHelper helper) {
        final World world = helper.world();
        final World nether = theNether();
        final Player player = helper.summonPlayer("PortalTraveller", Location.of(world, 30.5, Y + 10, 0.5), GameMode.CREATIVE);
        final Set<String> fired = ConcurrentHashMap.newKeySet();
        final AtomicReference<PortalFrame> entry = new AtomicReference<>();
        final AtomicReference<Subscription> listener = new AtomicReference<>();
        final AtomicReference<Subscription> redirect = new AtomicReference<>();
        final AtomicReference<CompletableFuture<Boolean>> back = new AtomicReference<>();
        final AtomicReference<CompletableFuture<Boolean>> exit = new AtomicReference<>();
        helper.sequence()
                .waitUntil(() -> world.entity(player.entityId()).isPresent(), "Expected the player in the world")
                // right where the frame leads: a portal the trip builds may stand up to 16 blocks aside,
                // and lead back beyond the reach of the search for the frame
                .execute(() -> exit.set(openNetherFrame(nether, 0, ROUND_TRIP_Z / 8)))
                .waitUntil(() -> exit.get().isDone(), "Expected a portal in the Nether where the frame leads")
                .execute(() -> {
                    helper.assertTrue(exit.get().join(), "The portal waiting in the Nether should open");
                    listener.set(server().events().subscribe(EntityPortalEvent.class, event -> {
                        if (event.entity() == player && event.type().key().equals(NETHER)) {
                            fired.add(event.getClass().getInterfaces()[0].getSimpleName());
                        }
                    }));
                    entry.set(openFrame(helper, world, 2, ROUND_TRIP_Z));
                    player.teleport(Location.of(world, 3.0, Y + 1, ROUND_TRIP_Z + 0.5, 0f, 0f));
                })
                .waitUntil(() -> player.world() == nether, "Expected the player to come out in the Nether")
                // the travel is over once its exit event fired: a portal may take the player again
                .waitUntil(() -> fired.contains(EntityPortalExitEvent.class.getSimpleName()), "Expected the exit event")
                .waitUntil(() -> isPortal(nether, Position.block(
                                (int) Math.floor(player.location().x()), (int) Math.floor(player.location().y()),
                                (int) Math.floor(player.location().z()))),
                        "Expected the player to stand in a portal of the Nether")
                .execute(() -> {
                    helper.assertTrue(player.portalCooldown() > 0, "The player should wait before going back");
                    helper.assertTrue(fired.contains(EntityPortalEnterEvent.class.getSimpleName()), "The enter event should fire, got " + fired);
                    helper.assertTrue(fired.contains(EntityPortalReadyEvent.class.getSimpleName()), "The ready event should fire, got " + fired);
                    helper.assertTrue(fired.contains(EntityPortalTeleportEvent.class.getSimpleName()), "The teleport event should fire, got " + fired);
                    fired.remove(EntityPortalExitEvent.class.getSimpleName());
                    redirect.set(server().events().subscribe(EntityPortalReadyEvent.class, event -> {
                        if (event.entity() == player) {
                            event.setDestination(world);
                            event.setCanCreateExit(false);
                        }
                    }));
                    final Location at = player.location();
                    back.set(portals().travel(player, Position.block(
                            (int) Math.floor(at.x()), (int) Math.floor(at.y()), (int) Math.floor(at.z()))));
                })
                .waitUntil(() -> back.get().isDone(), "Expected the travel back to end")
                .execute(() -> {
                    redirect.get().unsubscribe();
                    listener.get().unsubscribe();
                    helper.assertTrue(back.get().join(), "The player should travel back through the portal they came by");
                    helper.assertTrue(player.world() == world, "The player should be back in their world");
                    helper.assertTrue(entry.get().contains(player.location()),
                            "The player should come out of the portal they went in through, at " + player.location());
                    helper.assertTrue(fired.contains(EntityPortalExitEvent.class.getSimpleName()), "The exit event should fire, got " + fired);
                })
                .build();
    }

    @ScenarioTest(timeoutTicks = 2 * TRAVEL_TICKS)
    public static void itemTravelsThroughAPortal(final ScenarioTestHelper helper) {
        final World world = helper.world();
        final World nether = theNether();
        final AtomicReference<Entity> item = new AtomicReference<>();
        helper.sequence()
                .execute(() -> {
                    openFrame(helper, world, 2, 2);
                    // laid still in the slab of the portal, where a natural drop may miss it; nobody picks it
                    // up, nor does it merge: the Nether is shared with the players and the items of the
                    // other tests
                    final ItemEntity dropped = server().entities().dropItem((ServerWorld) world, 3.0, Y + 1.2, 2.5,
                            ItemStack.of(ItemKeys.FLINT, 1), 0.0, 0.0, 0.0, ItemEntity.INFINITE_PICKUP_DELAY, null);
                    item.set(dropped);
                })
                .waitUntil(() -> nether.entity(item.get().uuid()).isPresent(), "Expected the item to come out in the Nether")
                .execute(() -> helper.assertTrue(item.get().portalCooldown() > nether().cooldown(item.get()) - 20,
                        "The item should wait 300 ticks before a portal takes it again, waits " + item.get().portalCooldown()))
                .build();
    }
}
