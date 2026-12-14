package fr.fidorial.event.connection;

import fr.fidorial.event.Cancellable;
import fr.fidorial.event.Event;
import fr.fidorial.network.Connection;
import net.kyori.adventure.text.Component;

import java.net.InetSocketAddress;
import java.util.Optional;
import java.util.concurrent.CompletionStage;

/**
 * Called when a client opens a connection with its handshake, before anything else it sends is read.
 *
 * <p>The handshake carries the host name the client typed, which proxies and bridges use to pass data
 * along: listeners can read it, {@linkplain #setHostname(String) rewrite} it, and
 * {@linkplain #setAddress(InetSocketAddress) forward} the real address of the client. Listeners run on
 * the network thread of the connection and must not block it: to decide later, for instance once data
 * read from the host name was checked on another thread, hand the work to
 * {@link #delayUntil(CompletionStage)}, and change the event before that work completes.</p>
 *
 * <p>A refused status request is closed without an answer; a refused login is disconnected with the
 * {@linkplain #refuse(Component) reason}.</p>
 *
 * @since 0.1.0
 */
public interface ConnectionHandshakeEvent extends Event, Cancellable {

    /**
     * Gets the connection that sent the handshake.
     *
     * @return the connection
     * @since 0.1.0
     */
    Connection connection();

    /**
     * Gets what the client intends to do on this connection.
     *
     * @return the intent
     * @since 0.1.0
     */
    Intent intent();

    /**
     * Gets the protocol version the client announced.
     *
     * @return the protocol version
     * @since 0.1.0
     */
    int protocolVersion();

    /**
     * Gets the host name the client says it connected to, including any data a proxy appended to it.
     *
     * @return the host name, as rewritten by the listeners so far
     * @since 0.1.0
     */
    String hostname();

    /**
     * Rewrites the host name the server and the next listeners see, typically to strip data appended to it.
     *
     * @param hostname the new host name
     * @throws IllegalArgumentException if {@code hostname} is null
     * @since 0.1.0
     */
    void setHostname(String hostname);

    /**
     * Gets the port the client says it connected to.
     *
     * @return the port
     * @since 0.1.0
     */
    int port();

    /**
     * Gets the address the connection will be known by.
     *
     * @return the address of the socket, or the one the PROXY protocol header announced in its place, or
     * the one a listener {@linkplain #setAddress(InetSocketAddress) set}
     * @since 0.1.0
     */
    InetSocketAddress address();

    /**
     * Replaces the address of the client, for a bridge or a proxy that knows the real one.
     *
     * <p>Bans, logs and {@link Connection#address()} use this address from then on.</p>
     *
     * @param address the real address of the client
     * @throws IllegalArgumentException if {@code address} is null
     * @since 0.1.0
     */
    void setAddress(InetSocketAddress address);

    /**
     * Holds the connection until {@code stage} completes: nothing else the client sends is read meanwhile.
     *
     * <p>Once every stage passed to this method has completed, the server reads the event again, with the
     * changes made to it in the meantime. A stage that completes exceptionally refuses the connection. Call
     * this while handling the event: the server stops accepting stages once every listener has run. The
     * client is disconnected if the stages have not completed before its login times out.</p>
     *
     * @param stage the work to wait for
     * @throws IllegalArgumentException if {@code stage} is null
     * @throws IllegalStateException    if every listener has already run
     * @since 0.1.0
     */
    void delayUntil(CompletionStage<?> stage);

    /**
     * Refuses the connection, giving a reason to a client that intends to log in.
     *
     * @param reason the message shown to the client
     * @throws IllegalArgumentException if {@code reason} is null
     * @since 0.1.0
     */
    void refuse(Component reason);

    /**
     * Gets the reason the connection was refused.
     *
     * @return the reason, or empty when none was given - including when the event was cancelled
     * through {@link #setCancelled(boolean)}
     * @since 0.1.0
     */
    Optional<Component> refusal();

    /**
     * What a client intends to do on a connection, as stated in its handshake.
     *
     * @since 0.1.0
     */
    enum Intent {
        /**
         * Asking for the status shown in the server list.
         *
         * @since 0.1.0
         */
        STATUS,
        /**
         * Logging in to play.
         *
         * @since 0.1.0
         */
        LOGIN,
        /**
         * Logging in to play, sent here by another server with a transfer.
         *
         * @since 0.1.0
         */
        TRANSFER
    }
}
