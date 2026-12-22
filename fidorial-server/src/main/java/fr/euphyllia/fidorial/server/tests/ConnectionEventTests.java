package fr.euphyllia.fidorial.server.tests;

import fr.euphyllia.fidorial.server.FidorialServer;
import fr.euphyllia.fidorial.server.entity.player.PlayerSlots;
import fr.euphyllia.fidorial.server.network.connection.ClientConnection;
import fr.euphyllia.fidorial.server.network.connection.ConnectionState;
import fr.euphyllia.fidorial.server.network.protocol.catalog.ConfigurationClientboundPacketIds;
import fr.euphyllia.fidorial.server.network.protocol.catalog.ConfigurationServerboundPacketIds;
import fr.euphyllia.fidorial.server.network.protocol.catalog.LoginClientboundPacketIds;
import fr.euphyllia.fidorial.server.network.serialization.PacketBuffer;
import fr.fidorial.entity.player.profile.PlayerProfile;
import fr.fidorial.event.Subscription;
import fr.fidorial.event.connection.ConnectionCloseEvent;
import fr.fidorial.event.connection.ConnectionHandshakeEvent;
import fr.fidorial.event.connection.ConnectionLoginAttemptEvent;
import fr.fidorial.event.connection.ConnectionPreLoginEvent;
import fr.fidorial.network.ConnectionAttribute;
import fr.fidorial.testing.ScenarioTestHelper;
import fr.fidorial.testing.annotation.ScenarioTest;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.embedded.EmbeddedChannel;
import net.kyori.adventure.key.Key;
import net.kyori.adventure.text.Component;

import java.net.InetSocketAddress;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/// The events plugins use to take part in the handshake and the login of a connection, as bridges for
/// other editions of the game (Geyser, Floodgate) do: data read from the host name, a real address
/// forwarded, an identity vouched for.
@SuppressWarnings("unused")
public final class ConnectionEventTests {

    private static final int PROTOCOL_VERSION = FidorialServer.getInstance().buildSpecification().protocolVersion();
    private static final int INTENT_LOGIN = 2;
    private static final ConnectionAttribute<String> TAG =
            ConnectionAttribute.of(Key.key("fidorial-tests", "tag"), String.class);

    private ConnectionEventTests() {
    }

    /// The failure of a plugin checking a connection, as a test simulates it. The server logs it as it
    /// would log a real one: it has no stack trace, so that the log reads as what it is.
    private static final class SimulatedPluginFailure extends RuntimeException {

        SimulatedPluginFailure() {
            super("Simulated plugin failure: expected by ConnectionEventTests, not a bug", null, false, false);
        }
    }

    private static FidorialServer server() {
        return FidorialServer.getInstance();
    }

    /// A connection as the network creates it, without the framing: whole packets go in and come out.
    private static EmbeddedChannel connect() {
        return new EmbeddedChannel(new ClientConnection(server()));
    }

    private static ByteBuf handshake(final String hostname) {
        final PacketBuffer buf = new PacketBuffer(Unpooled.buffer());
        buf.writeVarInt(0x00);
        buf.writeVarInt(PROTOCOL_VERSION);
        buf.writeString(hostname);
        buf.nettyBuf().writeShort(25565);
        buf.writeVarInt(INTENT_LOGIN);
        return buf.nettyBuf();
    }

    private static ByteBuf hello(final String username) {
        final PacketBuffer buf = new PacketBuffer(Unpooled.buffer());
        buf.writeVarInt(0x00);
        buf.writeString(username);
        buf.writeUuid(UUID.randomUUID());
        return buf.nettyBuf();
    }

    /// Runs what the connection scheduled on its event loop, until nothing is left.
    private static void settle(final EmbeddedChannel channel) {
        for (int i = 0; i < 10; i++) {
            channel.runPendingTasks();
        }
    }

    /// Reads the identifiers of the packets the server sent, and releases them.
    private static List<Integer> sentPacketIds(final EmbeddedChannel channel) {
        final List<Integer> ids = new ArrayList<>();
        ByteBuf out;
        while ((out = channel.readOutbound()) != null) {
            try {
                ids.add(new PacketBuffer(out).readVarInt());
            } finally {
                out.release();
            }
        }
        return ids;
    }

    // one at a time with the test filling the server, which would refuse this login
    @ScenarioTest
    public static synchronized void aDelayedHandshakeHoldsTheLoginAndAppliesWhatChangedMeanwhile(final ScenarioTestHelper helper) {
        final CompletableFuture<Void> check = new CompletableFuture<>();
        final AtomicReference<InetSocketAddress> preLoginAddress = new AtomicReference<>();
        final AtomicReference<String> attemptHost = new AtomicReference<>();
        final AtomicBoolean attemptAuthenticated = new AtomicBoolean();
        final UUID vouchedId = UUID.randomUUID();

        final Subscription handshakes = server().events().subscribe(ConnectionHandshakeEvent.class, event -> {
            if (!event.hostname().startsWith("bridge.test\0")) {
                return;
            }
            event.connection().setAttribute(TAG, "bridged");
            event.delayUntil(check.thenRun(() -> {
                event.setHostname("bridge.test");
                event.setAddress(new InetSocketAddress("203.0.113.9", 4242));
            }));
        });
        final Subscription preLogins = server().events().subscribe(ConnectionPreLoginEvent.class, event -> {
            if (!event.username().equals("HeldClient")) {
                return;
            }
            preLoginAddress.set(event.connection().address());
            if (event.connection().attribute(TAG).isPresent()) {
                event.authenticate(new PlayerProfile(vouchedId, "Vouched"));
            }
        });
        final Subscription attempts = server().events().subscribe(ConnectionLoginAttemptEvent.class, event -> {
            if (event.profile().uuid().equals(vouchedId)) {
                attemptHost.set(event.connection().virtualHost().map(InetSocketAddress::getHostString).orElse(null));
                attemptAuthenticated.set(event.authenticated());
            }
        });
        final EmbeddedChannel channel = connect();
        try {
            channel.writeInbound(handshake("bridge.test\0some data"), hello("HeldClient"));
            settle(channel);
            helper.assertTrue(preLoginAddress.get() == null, "The hello must wait for the delayed handshake");

            check.complete(null);
            settle(channel);

            helper.assertTrue(preLoginAddress.get() != null, "The hello should be read once the handshake is released");
            helper.assertTrue("203.0.113.9".equals(preLoginAddress.get().getHostString()),
                    "The address a listener set should be the address of the connection, got " + preLoginAddress.get());
            helper.assertTrue("bridge.test".equals(attemptHost.get()),
                    "The host name rewritten by a listener should be the virtual host, got " + attemptHost.get());
            helper.assertTrue(attemptAuthenticated.get(), "An identity a plugin vouched for should count as authenticated");
            final List<Integer> sent = sentPacketIds(channel);
            helper.assertTrue(sent.contains(LoginClientboundPacketIds.LOGIN_FINISHED_ID),
                    "The vouched client should log in without a key exchange, the server sent " + sent);
            helper.assertFalse(sent.contains(LoginClientboundPacketIds.KEY_ID),
                    "No key exchange should be asked of a client a plugin vouched for");
        } finally {
            handshakes.unsubscribe();
            preLogins.unsubscribe();
            attempts.unsubscribe();
            channel.finishAndReleaseAll();
        }
    }

    @ScenarioTest
    public static void aFailedDelayRefusesTheConnection(final ScenarioTestHelper helper) {
        final AtomicBoolean preLoginSeen = new AtomicBoolean();
        final AtomicBoolean closeSeen = new AtomicBoolean();
        final Subscription handshakes = server().events().subscribe(ConnectionHandshakeEvent.class, event -> {
            if (event.hostname().equals("failing.test")) {
                event.delayUntil(CompletableFuture.failedFuture(new SimulatedPluginFailure()));
            }
        });
        final Subscription preLogins = server().events().subscribe(ConnectionPreLoginEvent.class, event -> {
            if (event.username().equals("FailingClient")) {
                preLoginSeen.set(true);
            }
        });
        final Subscription closes = server().events().subscribe(ConnectionCloseEvent.class, event -> {
            if (event.connection().virtualHost().map(InetSocketAddress::getHostString).filter("failing.test"::equals).isPresent()) {
                closeSeen.set(true);
            }
        });
        final EmbeddedChannel channel = connect();
        try {
            channel.writeInbound(handshake("failing.test"), hello("FailingClient"));
            settle(channel);
            final List<Integer> sent = sentPacketIds(channel);
            helper.assertTrue(sent.contains(LoginClientboundPacketIds.LOGIN_DISCONNECT_ID),
                    "A handshake whose check failed should be disconnected, the server sent " + sent);
            helper.assertFalse(preLoginSeen.get(), "The login of a refused handshake must not go on");
            channel.close();
            settle(channel);
            helper.assertTrue(closeSeen.get(), "Closing a connection that came to log in should be announced");
        } finally {
            handshakes.unsubscribe();
            preLogins.unsubscribe();
            closes.unsubscribe();
            channel.finishAndReleaseAll();
        }
    }

    @ScenarioTest
    public static synchronized void aFullServerOnlyLetsInThoseAListenerAllows(final ScenarioTestHelper helper) {
        final PlayerSlots slots = server().players().slots();
        final List<UUID> others = new ArrayList<>();
        // bans look at the address of a player, which a connection without a network has not
        final Subscription handshakes = server().events().subscribe(ConnectionHandshakeEvent.class, event -> {
            if (event.hostname().equals("full.test")) {
                event.setAddress(new InetSocketAddress("203.0.113.20", 4242));
            }
        });
        final Subscription preLogins = server().events().subscribe(ConnectionPreLoginEvent.class, event -> {
            if (event.username().equals("OneTooMany") || event.username().equals("StaffOfFull")) {
                event.authenticate(new PlayerProfile(UUID.randomUUID(), event.username()));
            }
        });
        final Subscription attempts = server().events().subscribe(ConnectionLoginAttemptEvent.class, event -> {
            if (event.profile().name().equals("StaffOfFull")) {
                event.setCancelled(false);
            }
        });
        try {
            for (UUID other = UUID.randomUUID(); slots.take(other, false) == PlayerSlots.Result.HELD; other = UUID.randomUUID()) {
                others.add(other);
            }
            final List<Integer> refused = logIn("OneTooMany");
            helper.assertTrue(refused.contains(LoginClientboundPacketIds.LOGIN_DISCONNECT_ID)
                            && !refused.contains(LoginClientboundPacketIds.LOGIN_FINISHED_ID),
                    "A player should be turned away from a full server, which sent " + refused);
            final List<Integer> allowed = logIn("StaffOfFull");
            helper.assertTrue(allowed.contains(LoginClientboundPacketIds.LOGIN_FINISHED_ID),
                    "A player a listener allows should enter a full server, which sent " + allowed);

            slots.release(others.removeLast());
            final List<Integer> accepted = logIn("OneTooMany");
            helper.assertTrue(accepted.contains(LoginClientboundPacketIds.LOGIN_FINISHED_ID),
                    "A player should enter once someone left, the server sent " + accepted);
        } finally {
            handshakes.unsubscribe();
            preLogins.unsubscribe();
            attempts.unsubscribe();
            others.forEach(slots::release);
        }
    }

    /// Logs a client in, then closes its connection.
    ///
    /// @return the identifiers of the packets the server sent
    private static List<Integer> logIn(final String username) {
        final EmbeddedChannel channel = connect();
        try {
            channel.writeInbound(handshake("full.test"), hello(username));
            settle(channel);
            return sentPacketIds(channel);
        } finally {
            channel.finishAndReleaseAll();
        }
    }

    /// A client says that its configuration is finished in answer to the server saying so. Were it taken at
    /// its word before that, it would enter the game past the code of conduct or a required resource pack.
    @ScenarioTest
    public static void aClientOnlyFinishesItsConfigurationAfterTheServer(final ScenarioTestHelper helper) {
        final ClientConnection connection = new ClientConnection(server());
        final EmbeddedChannel channel = new EmbeddedChannel(connection);
        try {
            connection.setState(ConnectionState.CONFIGURATION);
            settle(channel);
            channel.writeInbound(configurationPacket(ConfigurationServerboundPacketIds.FINISH_CONFIGURATION_ID));
            settle(channel);
            helper.assertTrue(connection.state() == ConnectionState.CONFIGURATION,
                    "A client should not leave its configuration before the server finished it, it is in " + connection.state());
            final List<Integer> before = sentPacketIds(channel);
            helper.assertFalse(before.contains(ConfigurationClientboundPacketIds.FINISH_CONFIGURATION_ID),
                    "The server should wait for the known packs of the client, it sent " + before);

            final ByteBuf noKnownPack = configurationPacket(ConfigurationServerboundPacketIds.SELECT_KNOWN_PACKS_ID).writeByte(0);
            channel.writeInbound(noKnownPack);
            settle(channel);
            final List<Integer> after = sentPacketIds(channel);
            helper.assertTrue(after.contains(ConfigurationClientboundPacketIds.FINISH_CONFIGURATION_ID),
                    "The configuration should go on as if nothing happened, the server sent " + after);
        } finally {
            channel.finishAndReleaseAll();
        }
    }

    private static ByteBuf configurationPacket(final int id) {
        final PacketBuffer buf = new PacketBuffer(Unpooled.buffer());
        buf.writeVarInt(id);
        return buf.nettyBuf();
    }

    @ScenarioTest
    public static void aRefusedPreLoginDisconnectsWithItsReason(final ScenarioTestHelper helper) {
        final Subscription preLogins = server().events().subscribe(ConnectionPreLoginEvent.class, event -> {
            if (event.username().equals("RefusedClient")) {
                event.refuse(Component.text("Not today"));
            }
        });
        final EmbeddedChannel channel = connect();
        try {
            channel.writeInbound(handshake("refused.test"), hello("RefusedClient"));
            settle(channel);
            final List<Integer> sent = sentPacketIds(channel);
            helper.assertTrue(sent.equals(List.of(LoginClientboundPacketIds.LOGIN_DISCONNECT_ID)),
                    "A refused pre-login should only get a disconnection, the server sent " + sent);
        } finally {
            preLogins.unsubscribe();
            channel.finishAndReleaseAll();
        }
    }
}
