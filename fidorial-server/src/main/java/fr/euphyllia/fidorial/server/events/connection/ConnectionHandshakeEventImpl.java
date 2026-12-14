package fr.euphyllia.fidorial.server.events.connection;

import com.google.common.base.Preconditions;
import fr.fidorial.event.connection.ConnectionHandshakeEvent;
import fr.fidorial.network.Connection;
import net.kyori.adventure.text.Component;
import org.jspecify.annotations.Nullable;

import java.net.InetSocketAddress;
import java.util.Optional;
import java.util.concurrent.CompletionStage;

/**
 * The handshake of a connection, as its listeners see it.
 *
 * <p>Listeners that {@linkplain #delayUntil(CompletionStage) delay} the handshake change it from other
 * threads: every field is volatile.</p>
 */
public final class ConnectionHandshakeEventImpl implements ConnectionHandshakeEvent {

    private final Connection connection;
    private final Intent intent;
    private final int protocolVersion;
    private final int port;
    private final EventDelays delays = new EventDelays("ConnectionHandshakeEvent");

    private volatile String hostname;
    private volatile InetSocketAddress address;
    private volatile boolean addressChanged;
    private volatile boolean cancelled;
    private volatile @Nullable Component refusal;

    /**
     * Creates an event.
     *
     * @param connection      the connection that sent the handshake
     * @param intent          what the client intends to do
     * @param protocolVersion the protocol version the client announced
     * @param hostname        the host name the client announced
     * @param port            the port the client announced
     */
    public ConnectionHandshakeEventImpl(
            final Connection connection,
            final Intent intent,
            final int protocolVersion,
            final String hostname,
            final int port) {
        Preconditions.checkArgument(connection != null, "The connection of a handshake event must not be null");
        Preconditions.checkArgument(intent != null, "The intent of a handshake event must not be null");
        Preconditions.checkArgument(hostname != null, "The host name of a handshake event must not be null");
        this.connection = connection;
        this.intent = intent;
        this.protocolVersion = protocolVersion;
        this.hostname = hostname;
        this.port = port;
        this.address = connection.address();
    }

    @Override
    public Connection connection() {
        return connection;
    }

    @Override
    public Intent intent() {
        return intent;
    }

    @Override
    public int protocolVersion() {
        return protocolVersion;
    }

    @Override
    public String hostname() {
        return hostname;
    }

    @Override
    public void setHostname(final String hostname) {
        Preconditions.checkArgument(hostname != null, "The host name passed to ConnectionHandshakeEvent.setHostname() must not be null");
        this.hostname = hostname;
    }

    @Override
    public int port() {
        return port;
    }

    @Override
    public InetSocketAddress address() {
        return address;
    }

    @Override
    public void setAddress(final InetSocketAddress address) {
        Preconditions.checkArgument(address != null, "The address passed to ConnectionHandshakeEvent.setAddress() must not be null");
        this.address = address;
        this.addressChanged = true;
    }

    /**
     * {@return the address a listener set, or empty if none did}
     */
    public Optional<InetSocketAddress> changedAddress() {
        return addressChanged ? Optional.of(address) : Optional.empty();
    }

    @Override
    public void delayUntil(final CompletionStage<?> stage) {
        delays.add(stage);
    }

    /**
     * {@return what the listeners asked to wait for}
     */
    public EventDelays delays() {
        return delays;
    }

    @Override
    public void refuse(final Component reason) {
        Preconditions.checkArgument(reason != null, "The reason passed to ConnectionHandshakeEvent.refuse() must not be null");
        this.refusal = reason;
        this.cancelled = true;
    }

    @Override
    public Optional<Component> refusal() {
        return Optional.ofNullable(refusal);
    }

    @Override
    public boolean isCancelled() {
        return cancelled;
    }

    @Override
    public void setCancelled(final boolean cancelled) {
        this.cancelled = cancelled;
        if (!cancelled) {
            this.refusal = null;
        }
    }
}
