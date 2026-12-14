package fr.euphyllia.fidorial.server.network.connection.listener;

import fr.euphyllia.fidorial.server.events.connection.ConnectionHandshakeEventImpl;
import fr.euphyllia.fidorial.server.events.connection.EventDelays;
import fr.euphyllia.fidorial.server.network.connection.ClientConnection;
import fr.euphyllia.fidorial.server.network.connection.ConnectionState;
import fr.euphyllia.fidorial.server.network.protocol.packet.listener.HandshakePacketListener;
import fr.euphyllia.fidorial.server.network.protocol.packet.serverbound.handshake.ServerboundIntentionPacket;
import fr.fidorial.event.connection.ConnectionHandshakeEvent;
import fr.fidorial.event.connection.ConnectionHandshakeEvent.Intent;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.logger.slf4j.ComponentLogger;
import org.jspecify.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public final class HandshakePacketHandler implements HandshakePacketListener {

    private static final ComponentLogger LOGGER = ComponentLogger.logger(HandshakePacketHandler.class);

    private static final int INTENT_STATUS = 1;
    private static final int INTENT_LOGIN = 2;
    private static final int INTENT_TRANSFER = 3;

    private final ClientConnection connection;
    private boolean handled;

    public HandshakePacketHandler(final ClientConnection connection) {
        this.connection = connection;
    }

    @Override
    public void handleIntention(final ServerboundIntentionPacket packet) {
        if (handled) {
            // the connection is held while the plugins look at the first handshake: a second one is abuse
            connection.close();
            return;
        }
        handled = true;
        connection.setClientProtocol(packet.protocolVersion());
        final Intent intent = switch (packet.nextState()) {
            case INTENT_STATUS -> Intent.STATUS;
            case INTENT_LOGIN -> Intent.LOGIN;
            case INTENT_TRANSFER -> Intent.TRANSFER;
            default -> null;
        };
        if (intent == null) {
            connection.close();
            return;
        }
        if (intent != Intent.STATUS) {
            connection.markLoginIntent();
        }

        final ConnectionHandshakeEventImpl event = new ConnectionHandshakeEventImpl(
                connection, intent, packet.protocolVersion(), packet.hostname(), packet.port());
        try {
            connection.server().events().post(event);
        } catch (final Throwable t) {
            LOGGER.error("The handshake of {} failed, connection closed", connection.remoteAddress(), t);
            connection.close();
            return;
        }
        final CompletableFuture<?> delays = event.delays().seal();
        if (delays == null) {
            proceed(event, null);
        } else {
            connection.holdUntil(delays, failure -> proceed(event, failure));
        }
    }

    /**
     * Acts on the handshake once its listeners are done with it.
     *
     * @param failure why the work a listener waited for failed, or {@code null}
     */
    private void proceed(final ConnectionHandshakeEventImpl event, final @Nullable Throwable failure) {
        connection.setVirtualHost(event.hostname(), event.port());
        event.changedAddress().ifPresent(connection::setForwardedAddress);

        if (failure != null || event.isCancelled()) {
            if (failure != null) {
                LOGGER.warn("The handshake of {} was refused: a plugin failed to check it",
                        connection.remoteAddress(), EventDelays.cause(failure));
            }
            refuse(event.intent(), event.refusal().orElseGet(() -> Component.translatable("multiplayer.disconnect.generic")));
            return;
        }
        switch (event.intent()) {
            case STATUS -> connection.setState(ConnectionState.STATUS);
            case LOGIN -> connection.setState(ConnectionState.LOGIN);
            case TRANSFER -> beginTransferredLogin();
        }
    }

    private void refuse(final ConnectionHandshakeEvent.Intent intent, final Component reason) {
        if (intent == Intent.STATUS) {
            connection.close();
            return;
        }
        connection.setState(ConnectionState.LOGIN);
        connection.disconnect(reason);
        // The client sends its hello right behind the handshake: ignore it while the channel closes.
        connection.setRejectedState(ConnectionState.LOGIN);
    }

    /**
     * A client sent here by another server, with a transfer packet. It logs in like any other client when
     * the server accepts transfers, and is turned away during the login otherwise.
     */
    private void beginTransferredLogin() {
        connection.setTransferred(true);
        connection.setState(ConnectionState.LOGIN);
        if (!connection.server().config().network().acceptsTransfers()) {
            connection.disconnect(Component.translatable("multiplayer.disconnect.transfers_disabled"));
            // The client sends its hello right behind the handshake: ignore it while the channel closes.
            connection.setRejectedState(ConnectionState.LOGIN);
        }
    }
}
