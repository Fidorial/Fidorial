package fr.euphyllia.fidorial.server.tests;

import fr.euphyllia.fidorial.server.FidorialServer;
import fr.fidorial.command.CommandRegistry;
import fr.fidorial.command.CommandSource;
import fr.fidorial.entity.GameMode;
import fr.fidorial.entity.TeleportCause;
import fr.fidorial.entity.player.Player;
import fr.fidorial.event.Subscription;
import fr.fidorial.event.player.PlayerTeleportEvent;
import fr.fidorial.math.Location;
import fr.fidorial.testing.ScenarioTestHelper;
import fr.fidorial.testing.annotation.ScenarioTest;
import fr.fidorial.world.World;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;

import static fr.euphyllia.fidorial.server.tests.PlayerTests.crossWorldDestination;

/**
 * The teleports of players, which plugins hear of with their cause before the player leaves, and may
 * refuse or send elsewhere.
 */
@SuppressWarnings("unused")
public final class PlayerTeleportTests {

    private PlayerTeleportTests() {
    }

    @ScenarioTest(timeoutTicks = 60)
    public static void aPluginTeleportTellsWhereFromWhereToAndWhy(final ScenarioTestHelper helper) {
        final Location start = Location.of(helper.world(), 0.5, 65, 0.5, 0f, 0f);
        final Player player = helper.summonPlayer("teleport_told", start, GameMode.SURVIVAL);
        final Location destination = Location.of(helper.world(), 12.5, 70, -7.5, 90f, 10f);
        final List<PlayerTeleportEvent> seen = new CopyOnWriteArrayList<>();
        final AtomicReference<Subscription> subscription = new AtomicReference<>();
        final AtomicReference<CompletableFuture<Boolean>> teleport = new AtomicReference<>();
        helper.sequence()
                .execute(() -> {
                    subscription.set(listen(player, seen::add));
                    teleport.set(player.teleport(destination));
                })
                .waitUntil(() -> teleport.get().isDone(), "Expected the teleport to complete")
                .execute(() -> {
                    subscription.get().unsubscribe();
                    helper.assertTrue(teleport.get().join(), "Nobody refused the teleport, it should happen");
                    helper.assertTrue(seen.size() == 1, "One teleport should fire the event once, not " + seen.size());
                    final PlayerTeleportEvent event = seen.getFirst();
                    helper.assertTrue(event.cause() == TeleportCause.PLUGIN,
                            "A teleport asked without a cause comes from a plugin, not " + event.cause());
                    helper.assertTrue(event.from().world() == start.world() && event.from().x() == start.x()
                                    && event.from().y() == start.y() && event.from().z() == start.z(),
                            "The event should tell where the player stood, not " + event.from());
                    helper.assertTrue(event.to().equals(destination), "The event should tell where the player lands, not " + event.to());
                    helper.assertTrue(player.location().equals(destination), "The player should be at " + destination
                            + ", not " + player.location());
                })
                .build();
    }

    @ScenarioTest(timeoutTicks = 60)
    public static void aCancelledTeleportLeavesThePlayerWhereItStands(final ScenarioTestHelper helper) {
        final Location start = Location.of(helper.world(), 0.5, 65, 0.5, 0f, 0f);
        final Player player = helper.summonPlayer("teleport_refused", start, GameMode.SURVIVAL);
        final World elsewhere = crossWorldDestination();
        final AtomicReference<Subscription> subscription = new AtomicReference<>();
        final AtomicReference<CompletableFuture<Boolean>> within = new AtomicReference<>();
        final AtomicReference<CompletableFuture<Boolean>> across = new AtomicReference<>();
        helper.sequence()
                .execute(() -> {
                    subscription.set(listen(player, event -> event.setCancelled(true)));
                    within.set(player.teleport(Location.of(helper.world(), 20.5, 70, 20.5, 0f, 0f)));
                    across.set(player.teleport(Location.of(elsewhere, 3.5, 70, 3.5, 0f, 0f)));
                })
                .waitUntil(() -> within.get().isDone() && across.get().isDone(), "Expected both teleports to complete")
                .execute(() -> {
                    subscription.get().unsubscribe();
                    helper.assertFalse(within.get().join(), "A refused teleport within the world should not happen");
                    helper.assertFalse(across.get().join(), "A refused teleport to another world should not happen");
                    helper.assertTrue(player.world() == helper.world(), "The player should stay in its world");
                    helper.assertTrue(player.location().x() == start.x() && player.location().y() == start.y()
                            && player.location().z() == start.z(), "The player should stay where it stood, not at " + player.location());
                })
                .build();
    }

    @ScenarioTest(timeoutTicks = 60)
    public static void aListenerMaySendThePlayerToAnotherWorld(final ScenarioTestHelper helper) {
        final Player player = helper.summonPlayer("tp_redirected", Location.of(helper.world(), 0.5, 65, 0.5, 0f, 0f),
                GameMode.SURVIVAL);
        final Location instead = Location.of(crossWorldDestination(), -4.5, 72, 6.5, 0f, 0f);
        final AtomicReference<Subscription> subscription = new AtomicReference<>();
        final AtomicReference<CompletableFuture<Boolean>> teleport = new AtomicReference<>();
        helper.sequence()
                .execute(() -> {
                    subscription.set(listen(player, event -> event.setTo(instead)));
                    teleport.set(player.teleport(Location.of(helper.world(), 8.5, 70, 8.5, 0f, 0f)));
                })
                .waitUntil(() -> teleport.get().isDone(), "Expected the teleport to complete")
                .execute(() -> {
                    subscription.get().unsubscribe();
                    helper.assertTrue(teleport.get().join(), "The teleport sent elsewhere should still happen");
                })
                .waitUntil(() -> player.world() == instead.world() && player.location().equals(instead),
                        "Expected the player where the listener sent it, at " + instead)
                .build();
    }

    @ScenarioTest(timeoutTicks = 60)
    public static void theTeleportCommandTellsItIsACommand(final ScenarioTestHelper helper) {
        final FidorialServer server = FidorialServer.getInstance();
        final Player player = helper.summonPlayer("tp_commanded", Location.of(helper.world(), 0.5, 65, 0.5, 0f, 0f),
                GameMode.SURVIVAL);
        final CommandSource source = CommandSource.of(server.console()).at(Location.of(helper.world(), 0.5, 65, 0.5, 0f, 0f));
        final List<PlayerTeleportEvent> seen = new CopyOnWriteArrayList<>();
        final AtomicReference<Subscription> subscription = new AtomicReference<>();
        final AtomicReference<CompletableFuture<CommandRegistry.CommandResult>> run = new AtomicReference<>();
        helper.sequence()
                .execute(() -> {
                    subscription.set(listen(player, seen::add));
                    run.set(server.commands().dispatchAsyncResult(source, "tp tp_commanded 6.5 70 -3.5"));
                })
                .waitUntil(() -> run.get().isDone() && !seen.isEmpty(), "Expected the command to teleport the player")
                .waitUntil(() -> player.location().x() == 6.5 && player.location().z() == -3.5,
                        "Expected the player at the coordinates of the command")
                .execute(() -> {
                    subscription.get().unsubscribe();
                    helper.assertTrue(seen.size() == 1 && seen.getFirst().cause() == TeleportCause.COMMAND,
                            "The command should fire the event once, as a command, not " + seen);
                })
                .build();
    }

    /**
     * Hears the teleports of one player only: the bus is shared by every test.
     */
    static Subscription listen(final Player player, final Consumer<PlayerTeleportEvent> listener) {
        return BlockTestSupport.server().events().subscribe(PlayerTeleportEvent.class, event -> {
            if (event.player() == player) {
                listener.accept(event);
            }
        });
    }
}
