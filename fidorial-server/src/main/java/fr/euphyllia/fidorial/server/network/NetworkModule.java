package fr.euphyllia.fidorial.server.network;

import fr.euphyllia.fidorial.auth.MojangChatSigningKeys;
import fr.euphyllia.fidorial.auth.MojangSessionService;
import fr.euphyllia.fidorial.auth.SessionKeyExchange;
import fr.euphyllia.fidorial.server.FidorialServer;
import fr.euphyllia.fidorial.server.configuration.ServerConfiguration;
import fr.euphyllia.fidorial.server.lifecycle.ServerModule;
import fr.euphyllia.fidorial.server.network.messaging.PluginChannelRegistry;
import fr.euphyllia.fidorial.server.network.protocol.ProtocolMap;
import fr.euphyllia.fidorial.server.registry.RegistryModule;
import fr.fidorial.network.ServerNetwork;
import net.kyori.adventure.text.logger.slf4j.ComponentLogger;

import java.time.Duration;

/**
 * The network listener, the protocol and the authentication of players.
 *
 * <p>Started after the worlds, so that players can only connect once there is somewhere to
 * spawn.</p>
 */
public final class NetworkModule implements ServerModule, ServerNetwork {

    private static final ComponentLogger LOGGER = ComponentLogger.logger(NetworkModule.class);

    private final ServerConfiguration config;
    private final boolean headless;
    private final RegistryModule registries;
    private final ProtocolMap protocolMap = ProtocolMap.load();
    private final SessionKeyExchange.ServerSideFactory keyExchanges;
    private final MojangSessionService sessionService = new MojangSessionService();
    private final MojangChatSigningKeys chatSigningKeys = new MojangChatSigningKeys();
    private final NettyServer listener;
    private final PluginChannelRegistry messaging;

    /**
     * @param headless whether the port must not be bound
     */
    public NetworkModule(
            final FidorialServer server, final ServerConfiguration config, final boolean headless,
            final RegistryModule registries) {
        this.config = config;
        this.headless = headless;
        this.registries = registries;
        this.keyExchanges = new SessionKeyExchange.ServerSideFactory(
                Duration.ofSeconds(config.network().keyRotationPeriodSeconds()));
        this.listener = new NettyServer(server, config.network().port());
        this.messaging = new PluginChannelRegistry(server);
    }

    @Override
    public void start() throws Exception {
        // From now on players may be connected: registry changes need to resync them.
        registries.setStarted(true);
        if (!headless) {
            listener.bind();
            LOGGER.info("Listening on port {} ({}, {} I/O threads)",
                    config.network().port(), listener.transport(), listener.ioThreads());
            logProxyProtocol(config.network().proxyProtocol());
        }
    }

    private static void logProxyProtocol(final ServerConfiguration.ProxyProtocol proxyProtocol) {
        if (!proxyProtocol.enabled()) {
            return;
        }
        if (proxyProtocol.trustedProxies().isEmpty()) {
            LOGGER.warn("Every connection must start with a PROXY protocol header, accepted from any address: "
                    + "make sure only your proxies can reach this port, or list them in "
                    + "network.proxy-protocol.trusted-proxies, else anyone could claim any address");
        } else {
            LOGGER.info("Every connection must start with a PROXY protocol header, accepted from {}",
                    proxyProtocol.trustedProxies());
        }
    }

    @Override
    public void stop() {
        listener.shutdown();
    }

    @Override
    public int port() {
        return config.network().port();
    }

    @Override
    public boolean onlineMode() {
        return config.network().onlineMode();
    }

    @Override
    public ProxyMode proxyMode() {
        return switch (config.network().proxy()) {
            case ServerConfiguration.ProxyForwarding.None _ -> ProxyMode.NONE;
            case ServerConfiguration.ProxyForwarding.Velocity _ -> ProxyMode.VELOCITY;
        };
    }

    @Override
    public boolean proxyProtocol() {
        return config.network().proxyProtocol().enabled();
    }

    public NettyServer listener() {
        return listener;
    }

    public ProtocolMap protocolMap() {
        return protocolMap;
    }

    /**
     * The server side of the login key exchanges, holding the server's X25519 key pair.
     */
    public SessionKeyExchange.ServerSideFactory keyExchanges() {
        return keyExchanges;
    }

    public MojangSessionService sessionService() {
        return sessionService;
    }

    public MojangChatSigningKeys chatSigningKeys() {
        return chatSigningKeys;
    }

    /**
     * The plugin message channels the server listens to.
     */
    public PluginChannelRegistry messaging() {
        return messaging;
    }
}
