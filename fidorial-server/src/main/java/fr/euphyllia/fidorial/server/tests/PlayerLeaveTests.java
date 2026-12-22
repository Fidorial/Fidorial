package fr.euphyllia.fidorial.server.tests;

import fr.euphyllia.fidorial.server.FidorialServer;
import fr.euphyllia.fidorial.server.entity.player.ServerPlayer;
import fr.euphyllia.fidorial.server.network.connection.ClientConnection;
import fr.euphyllia.fidorial.server.network.connection.ConnectionState;
import fr.euphyllia.fidorial.server.schedulers.ThreadedRegionRegionizer;
import fr.euphyllia.fidorial.server.world.ServerWorld;
import fr.fidorial.entity.GameMode;
import fr.fidorial.entity.player.PlayerAbilities;
import fr.fidorial.entity.player.profile.PlayerProfile;
import fr.fidorial.event.Subscription;
import fr.fidorial.event.player.PlayerJoinEvent;
import fr.fidorial.event.player.PlayerQuitEvent;
import fr.fidorial.math.Location;
import fr.fidorial.storage.player.PlayerDataStorage;
import fr.fidorial.testing.ScenarioTestHelper;
import fr.fidorial.testing.annotation.ScenarioTest;
import fr.fidorial.world.ChunkPos;
import fr.fidorial.world.World;
import fr.fidorial.world.WorldSpec;
import io.netty.channel.embedded.EmbeddedChannel;
import net.kyori.adventure.key.Key;
import org.jspecify.annotations.Nullable;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

import static fr.euphyllia.fidorial.server.tests.BlockMenuTests.player;
import static fr.euphyllia.fidorial.server.tests.PlayerTests.tickets;

/// Players leaving the game.
@SuppressWarnings("unused")
public final class PlayerLeaveTests {

    private PlayerLeaveTests() {
    }

    @ScenarioTest(timeoutTicks = 100)
    public static void aPlayerLeavesOnItsOwnThread(final ScenarioTestHelper helper) {
        final FidorialServer server = FidorialServer.getInstance();
        final ServerPlayer player = player(helper, "Leaver");
        final AtomicReference<@Nullable String> quit = new AtomicReference<>();
        final Subscription subscription = server.events().subscribe(PlayerQuitEvent.class, event -> {
            if (event.player() != player) {
                return;
            }
            final String seen = "owned=" + player.isOwnedByCurrentThread() + ", removed=" + player.isRemoved()
                    + ", online=" + server.players().online().contains(player);
            try {
                player.setGameMode(GameMode.CREATIVE);
                quit.set(seen);
            } catch (final RuntimeException exception) {
                quit.set(seen + ", threw " + exception);
            }
        });
        helper.sequence()
                // as the network thread does when the connection closes
                .execute(() -> Thread.ofPlatform().start(player.connection()::mockDisconnect))
                .waitUntil(() -> quit.get() != null, "The player should have quit")
                .execute(() -> {
                    subscription.unsubscribe();
                    helper.assertTrue("owned=true, removed=false, online=true".equals(quit.get()),
                            "The player should quit on its own thread, still in its world and online, got " + quit.get());
                })
                .waitUntil(() -> player.isRemoved() && savedGameMode(server, player) == GameMode.CREATIVE,
                        "The player should be gone and saved with what the quit changed")
                .build();
    }

    /// A client may leave before the region of its player lets it in: what the entry opens then has to be
    /// closed, or the region would tick for nobody until the server stops.
    @ScenarioTest(timeoutTicks = 200)
    public static void aPlayerLeavingAsItEntersLeavesNothingBehind(final ScenarioTestHelper helper) {
        final FidorialServer server = FidorialServer.getInstance();
        final Location entry = Location.of(helper.world(), 0.5, 65, 0.5, 0f, 0f);
        final PlayerProfile profile = new PlayerProfile(UUID.randomUUID(), "Hurried");
        final ClientConnection connection = new ClientConnection(server);
        final EmbeddedChannel channel = new EmbeddedChannel(connection);
        final AtomicInteger joins = new AtomicInteger();
        final Subscription subscription = server.events().subscribe(PlayerJoinEvent.class, event -> {
            if (event.player().uuid().equals(profile.uuid())) {
                joins.incrementAndGet();
            }
        });
        helper.sequence()
                .execute(() -> {
                    leftAt(server, profile, entry);
                    connection.setProfile(profile);
                    connection.setState(ConnectionState.PLAY);
                })
                .waitUntil(channel::hasPendingTasks, "The files of the player should be read")
                // the region is busy with this step: it can only let the player in once the client left
                .execute(() -> onNetworkThread(() -> {
                    channel.runPendingTasks();
                    channel.finishAndReleaseAll();
                }))
                .waitUntil(() -> connection.player() == null, "The player should have left")
                .execute(() -> {
                    subscription.unsubscribe();
                    helper.assertTrue(joins.get() == 1, "The player should have been let in, it was " + joins.get() + " times");
                    helper.assertFalse(isViewed(entry), "The chunk view of the player should be closed");
                })
                .waitUntil(() -> tickets(entry) == 1, "Only the ticket of the test should be left")
                .build();
    }

    @ScenarioTest(timeoutTicks = 200)
    public static void aPlayerLeavingAsItChangesWorldLeavesNothingBehind(final ScenarioTestHelper helper) {
        final World visited = FidorialServer.getInstance().worlds().createWorldSilent(
                WorldSpec.builder(Key.key("scenario_test", "left_on_arrival")).build());
        // the middle of a section: farming holds tickets around a player close to a border
        final double middle = ThreadedRegionRegionizer.sectionSize() * 8.0;
        final Location arrival = Location.of(visited, middle, 70, middle, 0f, 0f);
        final ServerPlayer player = player(helper, "Passing");
        helper.sequence()
                // the region is busy with this step: the player has yet to go when the client leaves
                .execute(() -> onNetworkThread(() -> {
                    player.teleport(arrival);
                    player.connection().mockDisconnect();
                }))
                .waitUntil(player::isRemoved, "The player should have left")
                .execute(() -> {
                    helper.assertTrue(player.world().equals(visited), "The player should have left from " + visited.key());
                    helper.assertFalse(isViewed(arrival), "The chunk view of the player should be closed");
                })
                .waitUntil(() -> tickets(arrival) == 0, "A player should leave no ticket behind")
                .build();
    }

    /// A player going back to the configuration leaves the game. Its connection may close before the client
    /// confirms: the player is gone by then.
    @ScenarioTest(timeoutTicks = 100)
    public static void aPlayerLeavesOnce(final ScenarioTestHelper helper) {
        final FidorialServer server = FidorialServer.getInstance();
        final ServerPlayer player = player(helper, "Hesitant");
        final AtomicInteger quits = new AtomicInteger();
        final Subscription subscription = server.events().subscribe(PlayerQuitEvent.class, event -> {
            if (event.player() == player) {
                quits.incrementAndGet();
            }
        });
        helper.sequence()
                .execute(() -> onNetworkThread(() -> {
                    player.connection().mockDisconnect();
                    player.connection().mockDisconnect();
                }))
                .waitUntil(player::isRemoved, "The player should have left")
                .execute(() -> {
                    subscription.unsubscribe();
                    helper.assertTrue(quits.get() == 1, "The player should quit once, it did " + quits.get() + " times");
                    helper.assertFalse(server.players().online().contains(player), "The player should not be online any more");
                })
                .build();
    }

    /// Runs `task` as the network would, which no region waits for, until it is done.
    private static void onNetworkThread(final Runnable task) {
        CompletableFuture.runAsync(task).join();
    }

    private static void leftAt(final FidorialServer server, final PlayerProfile profile, final Location location) {
        try {
            server.players().dataStorage().save(profile.uuid(), new PlayerDataStorage.PlayerData(
                    GameMode.SURVIVAL, PlayerAbilities.DEFAULT, null, location, PlayerDataStorage.Experience.NONE, false));
        } catch (final IOException exception) {
            throw new UncheckedIOException(exception);
        }
    }

    private static boolean isViewed(final Location location) {
        final ChunkPos chunk = location.chunk();
        return ((ServerWorld) location.world()).isViewed(ChunkPos.chunkKey(chunk.x(), chunk.z()));
    }

    private static @Nullable GameMode savedGameMode(final FidorialServer server, final ServerPlayer player) {
        try {
            return server.players().dataStorage().load(player.uuid()).gameMode();
        } catch (final IOException exception) {
            return null;
        }
    }
}
