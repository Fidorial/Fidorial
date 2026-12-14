package fr.fidorial.network;

import fr.fidorial.entity.player.Player;
import fr.fidorial.event.connection.ConnectionCloseEvent;
import fr.fidorial.event.connection.ConnectionHandshakeEvent;
import net.kyori.adventure.text.Component;
import org.jspecify.annotations.Nullable;

import java.net.InetSocketAddress;
import java.util.Optional;

/**
 * A client connected to the server, from its handshake until it closes.
 *
 * <p>The same connection carries a client through the handshake, the login, the configuration and the
 * game: it is the one {@link ConnectionHandshakeEvent} hands over, and the one
 * {@link Player#connection()} returns once the client plays. Plugins can attach their own data to it
 * with {@linkplain #setAttribute(ConnectionAttribute, Object) attributes}, which go away with the
 * connection.</p>
 *
 * @since 0.1.0
 */
public interface Connection {

    /**
     * Gets the address the client is connecting from.
     *
     * <p>When a proxy forwarded the address of the client, this is that address rather than the socket's
     * own: the address Velocity, or a plugin through
     * {@link ConnectionHandshakeEvent#setAddress(InetSocketAddress)}, forwarded first, then the one the
     * PROXY protocol header announced (see {@link ServerNetwork#proxyProtocol()}).</p>
     *
     * @return the client address
     * @since 0.1.0
     */
    InetSocketAddress address();

    /**
     * Gets the host name and port the client says it connected to, as announced in its handshake.
     *
     * <p>This is the value left by the listeners of {@link ConnectionHandshakeEvent}, which may have
     * rewritten it.</p>
     *
     * @return the virtual host, unresolved, or empty before the handshake
     * @since 0.1.0
     */
    Optional<InetSocketAddress> virtualHost();

    /**
     * Gets the protocol version the client announced in its handshake.
     *
     * @return the protocol version, or {@code 0} before the handshake
     * @since 0.1.0
     */
    int protocolVersion();

    /**
     * Checks whether the connection is still open.
     *
     * @return {@code true} if the client is still connected
     * @since 0.1.0
     */
    boolean isActive();

    /**
     * Disconnects the client, showing it the given reason.
     *
     * @param reason the message shown to the client
     * @throws IllegalArgumentException if {@code reason} is null
     * @since 0.1.0
     */
    void disconnect(Component reason);

    /**
     * Gets the value attached to this connection under an attribute.
     *
     * @param attribute the attribute
     * @param <T>       the type of the value
     * @return the value, or empty if none is attached
     * @throws IllegalArgumentException if {@code attribute} is null
     * @since 0.1.0
     */
    <T> Optional<T> attribute(ConnectionAttribute<T> attribute);

    /**
     * Attaches a value to this connection, or removes it.
     *
     * <p>Attributes live as long as the connection: they are still readable from
     * {@link ConnectionCloseEvent}, and dropped afterwards. They can be read and written from any
     * thread.</p>
     *
     * @param attribute the attribute
     * @param value     the value, or {@code null} to remove it
     * @param <T>       the type of the value
     * @return the value attached before, if any
     * @throws IllegalArgumentException if {@code attribute} is null, or {@code value} is not of its type
     * @since 0.1.0
     */
    <T> Optional<T> setAttribute(ConnectionAttribute<T> attribute, @Nullable T value);
}
