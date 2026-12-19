package fr.euphyllia.fidorial.server.tests;

import fr.euphyllia.fidorial.server.FidorialServer;
import fr.euphyllia.fidorial.server.adventure.ClickCallbackManager;
import fr.euphyllia.fidorial.server.entity.player.ServerPlayer;
import fr.euphyllia.fidorial.server.network.connection.ClientConnection;
import fr.euphyllia.fidorial.server.network.protocol.packet.serverbound.common.ServerboundCustomClickActionPacket;
import fr.fidorial.event.Subscription;
import fr.fidorial.event.player.PlayerDialogActionEvent;
import fr.fidorial.testing.ScenarioTestHelper;
import fr.fidorial.testing.annotation.ScenarioTest;
import net.kyori.adventure.key.Key;
import net.kyori.adventure.nbt.CompoundBinaryTag;
import net.kyori.adventure.nbt.IntArrayBinaryTag;
import net.kyori.adventure.nbt.TagStringIO;
import net.kyori.adventure.text.event.ClickCallback;
import net.kyori.adventure.text.event.ClickEvent;
import org.jspecify.annotations.Nullable;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.concurrent.atomic.AtomicReference;

import static fr.euphyllia.fidorial.server.tests.BlockMenuTests.player;

/**
 * What a player does with the buttons of a dialog.
 */
@SuppressWarnings("unused")
public final class DialogActionTests {

    private DialogActionTests() {
    }

    @ScenarioTest(timeoutTicks = 100)
    public static void actionsRunOnTheThreadOfThePlayer(final ScenarioTestHelper helper) {
        final FidorialServer server = FidorialServer.getInstance();
        final ServerPlayer player = player(helper, "Clicker");
        final AtomicReference<@Nullable Boolean> event = new AtomicReference<>();
        final AtomicReference<@Nullable Boolean> callback = new AtomicReference<>();
        final Subscription subscription = server.events().subscribe(PlayerDialogActionEvent.class, fired -> {
            if (fired.player() == player) {
                event.set(player.isOwnedByCurrentThread());
            }
        });
        final ClickEvent<?> click = server.commands().clickCallbacks().addClickEvent(
                _ -> callback.set(player.isOwnedByCurrentThread()), ClickCallback.Options.builder().uses(1).build());
        final ClientConnection connection = player.connection();
        helper.sequence()
                // as the network thread does when the packets come in
                .execute(() -> Thread.ofPlatform().start(() -> {
                    connection.mockReceive(new ServerboundCustomClickActionPacket(
                            Key.key("fidorial", "test_action"), CompoundBinaryTag.empty()));
                    connection.mockReceive(new ServerboundCustomClickActionPacket(ClickCallbackManager.KEY, payload(click)));
                }))
                .waitUntil(() -> event.get() != null && callback.get() != null, "The action and the callback should run")
                .execute(() -> {
                    subscription.unsubscribe();
                    helper.assertTrue(Boolean.TRUE.equals(event.get()), "The action event should fire on the thread of the player");
                    helper.assertTrue(Boolean.TRUE.equals(callback.get()), "The callback should run on the thread of the player");
                })
                .build();
    }

    private static CompoundBinaryTag payload(final ClickEvent<?> click) {
        if (!(click.payload() instanceof final ClickEvent.Payload.Custom custom)) {
            throw new IllegalStateException("A click callback should carry a custom payload, got " + click.payload());
        }
        try {
            final CompoundBinaryTag payload = TagStringIO.tagStringIO().asCompound(custom.nbt().string());
            if (!(payload.get("UUID") instanceof IntArrayBinaryTag)) {
                throw new IllegalStateException("A click callback should name its UUID, got " + payload);
            }
            return payload;
        } catch (final IOException exception) {
            throw new UncheckedIOException(exception);
        }
    }
}
