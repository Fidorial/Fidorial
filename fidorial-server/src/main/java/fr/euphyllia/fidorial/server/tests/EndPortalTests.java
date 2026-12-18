package fr.euphyllia.fidorial.server.tests;

import fr.euphyllia.fidorial.server.entity.ai.BlockView;
import fr.euphyllia.fidorial.server.world.ServerWorld;
import fr.euphyllia.fidorial.server.world.chunk.BlockState;
import fr.euphyllia.fidorial.server.world.storage.Dimension;
import fr.fidorial.entity.Entity;
import fr.fidorial.entity.GameMode;
import fr.fidorial.entity.ItemEntity;
import fr.fidorial.entity.player.Player;
import fr.fidorial.event.Subscription;
import fr.fidorial.event.portal.EntityPortalEnterEvent;
import fr.fidorial.event.portal.EntityPortalEvent;
import fr.fidorial.event.portal.EntityPortalExitEvent;
import fr.fidorial.event.portal.EntityPortalReadyEvent;
import fr.fidorial.event.portal.EntityPortalTeleportEvent;
import fr.fidorial.event.portal.PlayerCreditsEvent;
import fr.fidorial.event.portal.PortalFrameFillEvent;
import fr.fidorial.event.portal.PortalOpenEvent;
import fr.fidorial.item.ItemStack;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.math.Location;
import fr.fidorial.math.Position;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.registry.keys.BlockTypeKeys;
import fr.fidorial.registry.keys.ItemKeys;
import fr.fidorial.testing.ScenarioTestHelper;
import fr.fidorial.testing.annotation.ScenarioTest;
import fr.fidorial.world.BlockFace;
import fr.fidorial.world.World;
import fr.fidorial.world.block.BlockProperties;
import fr.fidorial.world.block.BlockType;
import fr.fidorial.world.portal.PortalEngine;
import fr.fidorial.world.portal.PortalFrame;
import fr.fidorial.world.portal.PortalType;
import net.kyori.adventure.key.Key;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

import static fr.euphyllia.fidorial.server.tests.BlockTestSupport.Y;
import static fr.euphyllia.fidorial.server.tests.BlockTestSupport.defaults;
import static fr.euphyllia.fidorial.server.tests.BlockTestSupport.load;
import static fr.euphyllia.fidorial.server.tests.BlockTestSupport.server;
import static fr.euphyllia.fidorial.server.tests.BlockTestSupport.set;

/**
 * The built-in {@code fidorial:end} portal: rings of frames found, the items filling
 * them opening the portal, the events around them, and entities going to the End and back, the
 * credits rolling the first time.
 *
 * <p>Each test builds its rings in its own world. Those portals lead to the End, shared by every
 * test: what a test builds there stands away from the platform travellers come out on, and listeners
 * only look at their own test.</p>
 */
@SuppressWarnings("unused")
public final class EndPortalTests {

    /**
     * The key of the type under test.
     */
    private static final Key END = Key.key("fidorial", "end");

    /**
     * How many frames a ring holds.
     */
    private static final int FRAMES = 12;

    /**
     * How long an entity may take to come out on the other side: the chunks of the End around its
     * platform, or those of the spawn of the overworld, may have to be generated.
     */
    private static final int TRAVEL_TICKS = 600;

    private EndPortalTests() {
    }

    private static PortalEngine portals() {
        return server().worlds().portals();
    }

    private static PortalType endPortal() {
        return server().registries().portals().type(END).orElseThrow();
    }

    /**
     * Builds a ring of frames facing its middle, flat at {@code Y + 1}, around the portal from
     * {@code (x, z)} to {@code (x + 2, z + 2)}: the first {@code eyes} frames of the list it returns
     * hold an eye.
     */
    private static List<BlockPosition> ring(final World world, final int x, final int z, final int eyes) {
        load(world, Position.block(x, Y, z));
        final int y = Y + 1;
        final List<BlockPosition> frames = new ArrayList<>();
        final List<BlockFace> facings = new ArrayList<>();
        for (int i = 0; i < 3; i++) {
            frames.add(Position.block(x + i, y, z - 1));
            facings.add(BlockFace.SOUTH);
            frames.add(Position.block(x + i, y, z + 3));
            facings.add(BlockFace.NORTH);
            frames.add(Position.block(x - 1, y, z + i));
            facings.add(BlockFace.EAST);
            frames.add(Position.block(x + 3, y, z + i));
            facings.add(BlockFace.WEST);
        }
        for (int i = 0; i < frames.size(); i++) {
            set(world, frames.get(i), defaults(BlockTypeKeys.END_PORTAL_FRAME)
                    .with(BlockProperties.HORIZONTAL_FACING, facings.get(i))
                    .with(BlockProperties.EYE, i < eyes));
        }
        return frames;
    }

    private static boolean is(final World world, final BlockPosition position, final TypedKey<BlockType> block) {
        return world.blockKeyAt(position).filter(block::equals).isPresent();
    }

    private static boolean hasEye(final World world, final BlockPosition frame) {
        final BlockState state = BlockView.blockAt((ServerWorld) world, frame.blockX(), frame.blockY(), frame.blockZ());
        return state != null && BlockTypeKeys.END_PORTAL_FRAME.equals(state.name()) && state.get(BlockProperties.EYE);
    }

    private static boolean allPortal(final World world, final PortalFrame frame) {
        return frame.interior().stream().allMatch(block -> is(world, block, BlockTypeKeys.END_PORTAL));
    }

    private static boolean noPortal(final World world, final PortalFrame frame) {
        return frame.interior().stream().noneMatch(block -> is(world, block, BlockTypeKeys.END_PORTAL));
    }

    private static PortalFrame openRing(final ScenarioTestHelper helper, final World world, final int x, final int z) {
        final List<BlockPosition> frames = ring(world, x, z, FRAMES);
        final PortalFrame complete = portals().findFrame(world, frames.getFirst()).orElse(null);
        helper.assertTrue(complete != null && complete.isComplete(), "A ring of frames holding eyes should be complete, got " + complete);
        helper.assertTrue(portals().open(complete, null), "The engine should open the portal");
        final PortalFrame frame = portals().findFrame(world, frames.getFirst()).orElse(null);
        helper.assertTrue(frame != null && frame.isOpen(), "The portal should be open, got " + frame);
        return frame;
    }

    /**
     * Gives a player eyes to fill frames with, in the slot they hold.
     */
    private static int eyes(final Player player, final int count) {
        final int slot = player.selectedSlot();
        player.inventory().set(slot, ItemStack.of(ItemKeys.ENDER_EYE, count));
        return slot;
    }

    private static World end() {
        final World end = server().worlds().manager().world(Dimension.THE_END.id());
        if (end == null) {
            throw new IllegalStateException("The End is not loaded");
        }
        return end;
    }

    private static ServerWorld respawnWorld() {
        return server().worlds().manager().defaultWorld().orElseThrow();
    }

    private static int stateId(final TypedKey<BlockType> block) {
        return defaults(block).networkId();
    }

    /**
     * Keeps the cooldown an entity waits as it sets off through a portal: once it came out, the
     * chunks it waited for may have worn it down already.
     */
    private static Subscription cooldownOnDeparture(final AtomicReference<? extends Entity> traveller, final AtomicInteger cooldown) {
        return server().events().subscribe(EntityPortalReadyEvent.class, event -> {
            if (event.entity() == traveller.get()) {
                cooldown.set(event.entity().portalCooldown());
            }
        });
    }

    @ScenarioTest(timeoutTicks = 20)
    public static void findsRingsOfFramesFacingTheirMiddle(final ScenarioTestHelper helper) {
        final World world = helper.world();
        helper.sequence()
                .execute(() -> {
                    final List<BlockPosition> frames = ring(world, 2, 2, 3);
                    final Optional<PortalFrame> found = portals().findFrame(world, frames.getFirst());
                    helper.assertTrue(found.isPresent(), "A ring of frames facing its middle should be found from a frame");
                    final PortalFrame frame = found.get();
                    helper.assertTrue(frame.type().key().equals(END), "The ring should be of " + END + ", not " + frame.type().key());
                    helper.assertTrue(frame.interior().size() == 9 && frame.contains(Position.block(3, Y + 1, 3)),
                            "The portal should fill the three by three inside of the ring, got " + frame.interior());
                    helper.assertTrue(frame.frame().size() == FRAMES && Set.copyOf(frame.frame()).equals(Set.copyOf(frames)),
                            "The ring should hold its twelve frames, got " + frame.frame());
                    helper.assertTrue(!frame.isComplete() && !frame.isOpen(), "A ring holding three eyes is not complete, got " + frame);
                    helper.assertTrue(frame.contains(Position.block(2, Y + 1, 4)) && !frame.contains(frames.getFirst()),
                            "The portal should contain the inside of the ring only");
                    helper.assertTrue(portals().findFrame(world, Position.block(4, Y + 1, 4))
                                    .map(PortalFrame::interior).filter(frame.interior()::equals).isPresent(),
                            "The ring should be found from its inside too");

                    final List<BlockPosition> turned = ring(world, 12, 2, 0);
                    set(world, turned.getFirst(), defaults(BlockTypeKeys.END_PORTAL_FRAME)
                            .with(BlockProperties.HORIZONTAL_FACING, BlockFace.NORTH));
                    helper.assertTrue(portals().findFrame(world, turned.get(1)).isEmpty(),
                            "A ring with a frame turned away from its middle should not be found");
                })
                .build();
    }

    @ScenarioTest(timeoutTicks = 20)
    public static void lastEyeOpensThePortal(final ScenarioTestHelper helper) {
        final World world = helper.world();
        final Player player = helper.summonPlayer("EndPortalOpener", Location.of(world, 0.5, Y, 0.5), GameMode.SURVIVAL);
        final Set<String> fired = ConcurrentHashMap.newKeySet();
        helper.sequence()
                .waitUntil(() -> world.entity(player.entityId()).isPresent(), "Expected the player in the world")
                .execute(() -> {
                    final List<BlockPosition> frames = ring(world, 2, 2, FRAMES - 1);
                    final BlockPosition last = frames.getLast();
                    set(world, Position.block(3, Y + 1, 3), defaults(BlockTypeKeys.STONE));
                    final int slot = eyes(player, 2);
                    try (final Subscription fill = server().events().subscribe(PortalFrameFillEvent.class, event -> {
                        if (event.world() == world && event.type().key().equals(END)) {
                            fired.add("fill");
                        }
                    }); final Subscription open = server().events().subscribe(PortalOpenEvent.class, event -> {
                        if (event.world() == world && event.opener() == player && event.blocks().size() == 9) {
                            fired.add("open");
                        }
                    })) {
                        helper.assertFalse(portals().useItem(player, slot, Position.block(3, Y + 1, 3), BlockFace.UP),
                                "An eye used on stone should do nothing");
                        helper.assertTrue(portals().useItem(player, slot, last, BlockFace.UP), "The eye should go into the last frame");
                    }
                    helper.assertTrue(hasEye(world, last), "The last frame should hold an eye");
                    helper.assertTrue(player.inventory().get(slot).count() == 1, "One eye should be used up");
                    helper.assertTrue(fired.contains("fill") && fired.contains("open"), "The fill and open events should fire, got " + fired);
                    final PortalFrame frame = portals().findFrame(world, last).orElseThrow();
                    helper.assertTrue(frame.isComplete() && frame.isOpen() && allPortal(world, frame),
                            "Every block inside the ring should be an End portal block");
                    helper.assertTrue(portals().portalAt(world, Position.block(3, Y + 1, 3)).isPresent(),
                            "The open portal should be found from one of its blocks");

                    helper.assertFalse(portals().useItem(player, slot, last, BlockFace.UP), "A frame holding an eye should take no other");
                    helper.assertTrue(player.inventory().get(slot).count() == 1, "No eye should be used up on a full frame");
                })
                .build();
    }

    @ScenarioTest(timeoutTicks = 20)
    public static void cancelledEventsKeepTheFrames(final ScenarioTestHelper helper) {
        final World world = helper.world();
        final Player player = helper.summonPlayer("EndPortalCanceller", Location.of(world, 0.5, Y, 0.5), GameMode.SURVIVAL);
        helper.sequence()
                .waitUntil(() -> world.entity(player.entityId()).isPresent(), "Expected the player in the world")
                .execute(() -> {
                    final List<BlockPosition> frames = ring(world, 2, 2, FRAMES - 1);
                    final BlockPosition last = frames.getLast();
                    final int slot = eyes(player, 2);
                    try (final Subscription fill = server().events().subscribe(PortalFrameFillEvent.class, event -> {
                        if (event.world() == world) {
                            event.setCancelled(true);
                        }
                    })) {
                        helper.assertFalse(portals().useItem(player, slot, last, BlockFace.UP), "A cancelled fill event should keep the frame empty");
                        helper.assertFalse(hasEye(world, last), "No eye should go in");
                        helper.assertTrue(player.inventory().get(slot).count() == 2, "No eye should be used up");
                    }
                    try (final Subscription open = server().events().subscribe(PortalOpenEvent.class, event -> {
                        if (event.world() == world) {
                            event.setCancelled(true);
                        }
                    })) {
                        helper.assertTrue(portals().useItem(player, slot, last, BlockFace.UP), "The eye should go in once nobody cancels it");
                        helper.assertTrue(hasEye(world, last), "The last frame should hold its eye");
                    }
                    final PortalFrame frame = portals().findFrame(world, last).orElseThrow();
                    helper.assertTrue(frame.isComplete() && noPortal(world, frame), "A cancelled open event should keep the portal closed");
                    helper.assertTrue(portals().open(frame, null), "The engine should open the portal");
                    helper.assertTrue(allPortal(world, frame), "Every block inside the ring should be an End portal block");
                    helper.assertTrue(portals().close(world, Position.block(3, Y + 1, 3), null), "The engine should close the portal");
                    helper.assertTrue(noPortal(world, frame), "A closed portal should leave no portal block");
                })
                .build();
    }

    /**
     * A block inside a ring drops once when the portal takes its place, and never while it stands:
     * a cancelled open event leaves it with nothing dropped. The drops are counted as soon as the
     * portal opens, before they could fall through it.
     */
    @ScenarioTest(timeoutTicks = 20)
    public static void blockInsideDropsOnceItIsReplaced(final ScenarioTestHelper helper) {
        final World world = helper.world();
        helper.sequence()
                .execute(() -> {
                    final List<BlockPosition> frames = ring(world, 2, 2, FRAMES);
                    final BlockPosition inside = Position.block(3, Y + 1, 3);
                    set(world, inside, defaults(BlockTypeKeys.OAK_PLANKS));
                    final PortalFrame complete = portals().findFrame(world, frames.getFirst()).orElseThrow();
                    try (final Subscription open = server().events().subscribe(PortalOpenEvent.class, event -> {
                        if (event.world() == world) {
                            event.setCancelled(true);
                        }
                    })) {
                        helper.assertFalse(portals().open(complete, null), "A cancelled open event should keep the portal closed");
                    }
                    helper.assertTrue(is(world, inside, BlockTypeKeys.OAK_PLANKS), "A cancelled open event should leave the block inside");
                    final int kept = BlockDropTests.dropped(world, ItemKeys.OAK_PLANKS);
                    helper.assertTrue(kept == 0, "A block left standing should drop nothing, dropped " + kept);

                    helper.assertTrue(portals().open(complete, null), "The engine should open the portal");
                    helper.assertTrue(allPortal(world, complete), "Every block inside the ring should be an End portal block");
                    final int broken = BlockDropTests.dropped(world, ItemKeys.OAK_PLANKS);
                    helper.assertTrue(broken == 1, "The block the portal replaced should drop once, dropped " + broken);
                })
                .build();
    }

    @ScenarioTest(timeoutTicks = 2 * TRAVEL_TICKS)
    public static void itemTravelsToTheEnd(final ScenarioTestHelper helper) {
        final World world = helper.world();
        final World end = end();
        final AtomicReference<Entity> item = new AtomicReference<>();
        final AtomicInteger cooldown = new AtomicInteger(-1);
        final AtomicReference<Subscription> listener = new AtomicReference<>();
        helper.sequence()
                .execute(() -> {
                    listener.set(cooldownOnDeparture(item, cooldown));
                    openRing(helper, world, 2, 2);
                    // laid still in the slab of the portal, where a natural drop may fall past it before it
                    // is looked at; nobody picks it up, nor does it merge: the End is shared with the players
                    // and the items of the other tests
                    final ItemEntity dropped = server().entities().dropItem((ServerWorld) world, 3.5, Y + 1.5, 3.5,
                            ItemStack.of(ItemKeys.CLAY_BALL, 1), 0.0, 0.0, 0.0, ItemEntity.INFINITE_PICKUP_DELAY, null);
                    item.set(dropped);
                })
                .waitUntil(() -> end.entity(item.get().uuid()).isPresent(), "Expected the item to come out in the End")
                .execute(() -> {
                    listener.get().unsubscribe();
                    final Location at = item.get().location();
                    helper.assertTrue(Math.abs(at.x() - 100.5) < 1.0 && Math.abs(at.z() - 0.5) < 1.0,
                            "The item should come out above the platform, at " + at);
                    helper.assertTrue(is(end, Position.block(100, 48, 0), BlockTypeKeys.OBSIDIAN)
                                    && is(end, Position.block(98, 48, -2), BlockTypeKeys.OBSIDIAN),
                            "A platform of obsidian should stand under the point it comes out at");
                    helper.assertTrue(cooldown.get() == endPortal().cooldown(item.get()),
                            "The item should set off waiting 300 ticks before a portal takes it again, waited " + cooldown.get());
                })
                .build();
    }

    /**
     * A player in creative mode walks into an End portal and comes out in the End, on the platform,
     * facing west.
     */
    @ScenarioTest(timeoutTicks = TRAVEL_TICKS)
    public static void playerTravelsToTheEnd(final ScenarioTestHelper helper) {
        final World world = helper.world();
        final World end = end();
        final Player player = helper.summonPlayer("EndTraveller", Location.of(world, 30.5, Y + 10, 0.5), GameMode.CREATIVE);
        final Set<String> fired = ConcurrentHashMap.newKeySet();
        final AtomicReference<Subscription> listener = new AtomicReference<>();
        final AtomicInteger cooldown = new AtomicInteger(-1);
        final AtomicReference<Subscription> cooldownListener = new AtomicReference<>();
        helper.sequence()
                .waitUntil(() -> world.entity(player.entityId()).isPresent(), "Expected the player in the world")
                .execute(() -> {
                    cooldownListener.set(cooldownOnDeparture(new AtomicReference<>(player), cooldown));
                    listener.set(server().events().subscribe(EntityPortalEvent.class, event -> {
                        if (event.entity() == player && event.type().key().equals(END)) {
                            fired.add(event.getClass().getInterfaces()[0].getSimpleName());
                        }
                    }));
                    openRing(helper, world, 2, 2);
                    player.teleport(Location.of(world, 3.5, Y + 1, 3.5, 0f, 0f));
                })
                .waitUntil(() -> player.world() == end, "Expected the player to come out in the End")
                .waitUntil(() -> fired.contains(EntityPortalExitEvent.class.getSimpleName()), "Expected the exit event")
                .execute(() -> {
                    listener.get().unsubscribe();
                    cooldownListener.get().unsubscribe();
                    final Location at = player.location();
                    helper.assertTrue(Math.abs(at.x() - 100.5) < 1.0E-6 && Math.abs(at.y() - 49.0) < 1.0E-6 && Math.abs(at.z() - 0.5) < 1.0E-6,
                            "The player should stand on the platform, at " + at);
                    helper.assertTrue(Math.abs(at.yaw() - 90f) < 1.0E-3, "The player should face west, faces " + at.yaw());
                    helper.assertTrue(is(end, Position.block(100, 48, 0), BlockTypeKeys.OBSIDIAN),
                            "A platform of obsidian should stand under the player");
                    helper.assertTrue(cooldown.get() == endPortal().cooldown(player),
                            "The player should set off waiting 10 ticks before a portal takes them again, waited " + cooldown.get());
                    helper.assertTrue(end.blockKeyAt(Position.block(100, 50, 0)).isEmpty(),
                            "The platform should leave room above, holds " + end.blockKeyAt(Position.block(100, 50, 0)));
                    for (final Class<?> type : List.of(EntityPortalEnterEvent.class, EntityPortalReadyEvent.class, EntityPortalTeleportEvent.class)) {
                        helper.assertTrue(fired.contains(type.getSimpleName()), "The " + type.getSimpleName() + " should fire, got " + fired);
                    }
                    helper.assertFalse(player.isWatchingCredits(), "No credits roll on the way to the End");
                })
                .build();
    }

    /**
     * A player who has not seen the credits steps into an End portal of the End: the credits roll,
     * and once they close them they go back to the spawn.
     */
    @ScenarioTest(timeoutTicks = 2 * TRAVEL_TICKS)
    public static void creditsRollTheFirstTime(final ScenarioTestHelper helper) {
        final World end = end();
        final BlockPosition portal = Position.block(130, 60, 30);
        final Player player = helper.summonPlayer("EndCreditsWatcher", end, Location.of(end, 130.5, 60, 30.5, 0f, 0f), GameMode.CREATIVE);
        final AtomicReference<CompletableFuture<Boolean>> placed = new AtomicReference<>();
        final AtomicReference<CompletableFuture<Boolean>> closed = new AtomicReference<>();
        final Set<String> fired = ConcurrentHashMap.newKeySet();
        final AtomicReference<Subscription> listener = new AtomicReference<>();
        helper.sequence()
                .waitUntil(() -> end.entity(player.entityId()).isPresent(), "Expected the player in the End")
                .execute(() -> {
                    helper.assertFalse(player.hasSeenCredits(), "A new player has not seen the credits");
                    listener.set(server().events().subscribe(PlayerCreditsEvent.class, event -> {
                        if (event.player() == player) {
                            fired.add("credits");
                        }
                    }));
                    placed.set(end.setBlockStateId(portal, stateId(BlockTypeKeys.END_PORTAL)));
                })
                .waitUntil(() -> player.isWatchingCredits(), "Expected the credits to roll")
                .execute(() -> {
                    listener.get().unsubscribe();
                    helper.assertTrue(fired.contains("credits"), "The credits event should fire");
                    helper.assertTrue(player.hasSeenCredits(), "The player should have seen the credits");
                    helper.assertTrue(player.world() == end, "The player should stay in the End while the credits roll");
                    closed.set(portals().closeCredits(player));
                })
                .waitUntil(() -> closed.get().isDone(), "Expected the player to come back from the credits")
                .execute(() -> {
                    end.setBlockStateId(portal, stateId(BlockTypeKeys.AIR));
                    helper.assertTrue(closed.get().join(), "The player should go through the portal once the credits close");
                    helper.assertTrue(player.world() == respawnWorld(), "The player should come back where players respawn, is in "
                            + player.world().key());
                    helper.assertFalse(player.isWatchingCredits(), "The credits should be over");
                })
                .build();
    }

    /**
     * A player who saw the credits steps into an End portal of the End and goes straight back to the
     * spawn.
     */
    @ScenarioTest(timeoutTicks = 2 * TRAVEL_TICKS)
    public static void playerWhoSawTheCreditsGoesHome(final ScenarioTestHelper helper) {
        final World end = end();
        final BlockPosition portal = Position.block(140, 60, 40);
        final Player player = helper.summonPlayer("EndHomecomer", end, Location.of(end, 140.5, 60, 40.5, 0f, 0f), GameMode.CREATIVE);
        final AtomicInteger cooldown = new AtomicInteger(-1);
        final AtomicReference<Subscription> listener = new AtomicReference<>();
        helper.sequence()
                .waitUntil(() -> end.entity(player.entityId()).isPresent(), "Expected the player in the End")
                .execute(() -> player.execute(() -> player.setSeenCredits(true)))
                .waitUntil(player::hasSeenCredits, "Expected the player to have seen the credits")
                .execute(() -> {
                    listener.set(cooldownOnDeparture(new AtomicReference<>(player), cooldown));
                    end.setBlockStateId(portal, stateId(BlockTypeKeys.END_PORTAL));
                })
                .waitUntil(() -> player.world() == respawnWorld(), "Expected the player to come back where players respawn")
                .execute(() -> {
                    listener.get().unsubscribe();
                    end.setBlockStateId(portal, stateId(BlockTypeKeys.AIR));
                    helper.assertFalse(player.isWatchingCredits(), "No credits should roll for a player who saw them");
                    final Location spawn = respawnWorld().spawnLocation();
                    final Location at = player.location();
                    helper.assertTrue(Math.abs(at.x() - spawn.x()) < 1.0E-6 && Math.abs(at.z() - spawn.z()) < 1.0E-6,
                            "The player should come back at the spawn " + spawn + ", is at " + at);
                    helper.assertTrue(cooldown.get() == endPortal().cooldown(player),
                            "The player should set off waiting 10 ticks before a portal takes them again, waited " + cooldown.get());
                })
                .build();
    }
}
