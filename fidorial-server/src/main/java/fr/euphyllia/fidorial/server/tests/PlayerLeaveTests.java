package fr.euphyllia.fidorial.server.tests;

import fr.euphyllia.fidorial.server.FidorialServer;
import fr.euphyllia.fidorial.server.entity.player.ServerPlayer;
import fr.fidorial.entity.GameMode;
import fr.fidorial.event.Subscription;
import fr.fidorial.event.player.PlayerQuitEvent;
import fr.fidorial.testing.ScenarioTestHelper;
import fr.fidorial.testing.annotation.ScenarioTest;
import org.jspecify.annotations.Nullable;

import java.io.IOException;
import java.util.concurrent.atomic.AtomicReference;

import static fr.euphyllia.fidorial.server.tests.BlockMenuTests.player;

/**
 * Players leaving the game.
 */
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

    private static @Nullable GameMode savedGameMode(final FidorialServer server, final ServerPlayer player) {
        try {
            return server.players().dataStorage().load(player.uuid()).gameMode();
        } catch (final IOException exception) {
            return null;
        }
    }
}
