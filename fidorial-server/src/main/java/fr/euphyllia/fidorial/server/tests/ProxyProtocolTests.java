package fr.euphyllia.fidorial.server.tests;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.JsonOps;
import fr.euphyllia.fidorial.server.FidorialServer;
import fr.euphyllia.fidorial.server.codecs.configuration.ConfigurationCodecs;
import fr.euphyllia.fidorial.server.configuration.ServerConfiguration;
import fr.euphyllia.fidorial.server.network.connection.ClientConnection;
import fr.euphyllia.fidorial.server.network.protocol.proxy.AddressRange;
import fr.euphyllia.fidorial.server.network.protocol.proxy.ProxyProtocolHandler;
import fr.euphyllia.fidorial.server.network.serialization.PacketBuffer;
import fr.fidorial.event.Subscription;
import fr.fidorial.event.connection.ConnectionHandshakeEvent;
import fr.fidorial.event.player.PlayerPreLoginEvent;
import fr.fidorial.testing.ScenarioTestHelper;
import fr.fidorial.testing.annotation.ScenarioTest;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.embedded.EmbeddedChannel;
import io.netty.handler.codec.haproxy.HAProxyCommand;
import io.netty.handler.codec.haproxy.HAProxyMessage;
import io.netty.handler.codec.haproxy.HAProxyMessageEncoder;
import io.netty.handler.codec.haproxy.HAProxyProtocolVersion;
import io.netty.handler.codec.haproxy.HAProxyProxiedProtocol;
import net.kyori.adventure.text.Component;

import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/**
 * The PROXY protocol header a load balancer such as HAProxy sends ahead of each connection, and the
 * address of the client it announces.
 */
@SuppressWarnings("unused")
public final class ProxyProtocolTests {

    private static final int PROTOCOL_VERSION = FidorialServer.getInstance().buildSpecification().protocolVersion();
    private static final int INTENT_LOGIN = 2;

    private ProxyProtocolTests() {
    }

    private static FidorialServer server() {
        return FidorialServer.getInstance();
    }

    private record ProxiedConnection(EmbeddedChannel channel, ClientConnection connection) {
    }

    /**
     * A connection as the network creates it when the PROXY protocol is on, without the framing: the
     * header, then whole packets, go in.
     */
    private static ProxiedConnection connect() {
        final ClientConnection connection = new ClientConnection(server());
        final EmbeddedChannel channel = new EmbeddedChannel(connection);
        ProxyProtocolHandler.addTo(channel.pipeline(), connection::setProxiedAddress);
        return new ProxiedConnection(channel, connection);
    }

    private static ByteBuf v1Header(final String source, final int port) {
        return Unpooled.copiedBuffer("PROXY TCP4 " + source + " 192.0.2.1 " + port + " 25565\r\n", StandardCharsets.US_ASCII);
    }

    private static ByteBuf v2Header(final HAProxyMessage message) {
        final EmbeddedChannel encoder = new EmbeddedChannel(HAProxyMessageEncoder.INSTANCE);
        try {
            encoder.writeOutbound(message);
            return encoder.readOutbound();
        } finally {
            encoder.finishAndReleaseAll();
        }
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

    private static void settle(final EmbeddedChannel channel) {
        for (int i = 0; i < 10; i++) {
            channel.runPendingTasks();
        }
    }

    @ScenarioTest
    public static void theHeaderGivesTheAddressOfTheClient(final ScenarioTestHelper helper) {
        final AtomicReference<InetSocketAddress> handshakeAddress = new AtomicReference<>();
        final AtomicReference<InetSocketAddress> preLoginAddress = new AtomicReference<>();
        final Subscription handshakes = server().events().subscribe(ConnectionHandshakeEvent.class, event -> {
            if (event.hostname().equals("proxied.test")) {
                handshakeAddress.set(event.address());
            }
        });
        final Subscription preLogins = server().events().subscribe(PlayerPreLoginEvent.class, event -> {
            if (event.username().equals("ProxiedClient")) {
                preLoginAddress.set(event.connection().address());
                event.refuse(Component.text("Seen"));
            }
        });
        final ProxiedConnection proxied = connect();
        try {
            // the header and the first packet in the same segment, as a proxy may send them
            final ByteBuf first = v1Header("203.0.113.50", 40000);
            final ByteBuf packet = handshake("proxied.test");
            first.writeBytes(packet);
            packet.release();
            proxied.channel().writeInbound(first, hello("ProxiedClient"));
            settle(proxied.channel());

            final InetSocketAddress expected = new InetSocketAddress("203.0.113.50", 40000);
            helper.assertTrue(expected.equals(handshakeAddress.get()),
                    "The handshake should see the address of the header, got " + handshakeAddress.get());
            helper.assertTrue(expected.equals(preLoginAddress.get()),
                    "The connection should be known by the address of the header, got " + preLoginAddress.get());
            helper.assertTrue("203.0.113.50".equals(proxied.connection().remoteAddress()),
                    "Logs should show the address of the header, got " + proxied.connection().remoteAddress());
            helper.assertTrue(proxied.channel().pipeline().get(ProxyProtocolHandler.DECODER_NAME) == null
                            && proxied.channel().pipeline().get(ProxyProtocolHandler.HANDLER_NAME) == null,
                    "The header handlers should leave the pipeline once the header is read");
        } finally {
            handshakes.unsubscribe();
            preLogins.unsubscribe();
            proxied.channel().finishAndReleaseAll();
        }
    }

    @ScenarioTest
    public static void anAddressAPluginForwardsTakesPrecedenceOverTheHeader(final ScenarioTestHelper helper) {
        final AtomicReference<InetSocketAddress> preLoginAddress = new AtomicReference<>();
        final Subscription handshakes = server().events().subscribe(ConnectionHandshakeEvent.class, event -> {
            if (event.hostname().equals("bridged-proxy.test")) {
                event.setAddress(new InetSocketAddress("198.51.100.7", 1234));
            }
        });
        final Subscription preLogins = server().events().subscribe(PlayerPreLoginEvent.class, event -> {
            if (event.username().equals("BridgedProxied")) {
                preLoginAddress.set(event.connection().address());
                event.refuse(Component.text("Seen"));
            }
        });
        final ProxiedConnection proxied = connect();
        try {
            proxied.channel().writeInbound(
                    v2Header(new HAProxyMessage(HAProxyProtocolVersion.V2, HAProxyCommand.PROXY,
                            HAProxyProxiedProtocol.TCP6, "2001:db8::50", "2001:db8::1", 40000, 25565)),
                    handshake("bridged-proxy.test"),
                    hello("BridgedProxied"));
            settle(proxied.channel());
            helper.assertTrue(new InetSocketAddress("198.51.100.7", 1234).equals(preLoginAddress.get()),
                    "The address a plugin forwarded should win over the header, got " + preLoginAddress.get());
        } finally {
            handshakes.unsubscribe();
            preLogins.unsubscribe();
            proxied.channel().finishAndReleaseAll();
        }
    }

    @ScenarioTest
    public static void aHealthCheckKeepsTheAddressOfTheSocket(final ScenarioTestHelper helper) {
        final ProxiedConnection proxied = connect();
        try {
            proxied.channel().writeInbound(v2Header(new HAProxyMessage(HAProxyProtocolVersion.V2,
                    HAProxyCommand.LOCAL, HAProxyProxiedProtocol.UNKNOWN, null, null, 0, 0)));
            settle(proxied.channel());
            helper.assertTrue(proxied.channel().isActive(), "A LOCAL header should be accepted");
            helper.assertTrue(proxied.connection().address().getAddress() == null,
                    "A LOCAL header should leave the address of the socket, got " + proxied.connection().address());
        } finally {
            proxied.channel().finishAndReleaseAll();
        }
    }

    @ScenarioTest
    public static void aClientConnectingDirectlyIsTurnedAwayAtOnce(final ScenarioTestHelper helper) {
        final AtomicBoolean handshakeSeen = new AtomicBoolean();
        final Subscription handshakes = server().events().subscribe(ConnectionHandshakeEvent.class, event -> {
            if (event.hostname().equals("direct.test")) {
                handshakeSeen.set(true);
            }
        });
        final ProxiedConnection proxied = connect();
        try {
            try {
                proxied.channel().writeInbound(handshake("direct.test"));
                proxied.channel().checkException();
            } catch (final Exception expected) {
                // the decoder reports the missing header as it closes the connection
            }
            settle(proxied.channel());
            helper.assertFalse(proxied.channel().isActive(), "A connection without a header should be closed");
            helper.assertFalse(handshakeSeen.get(), "Nothing sent without a header should be read");
        } finally {
            handshakes.unsubscribe();
            proxied.channel().finishAndReleaseAll();
        }
    }

    @ScenarioTest
    public static void onlyTheTrustedProxiesMaySendTheHeader(final ScenarioTestHelper helper) throws Exception {
        final ServerConfiguration.ProxyProtocol anyone = new ServerConfiguration.ProxyProtocol(true, List.of());
        helper.assertTrue(anyone.trusts(InetAddress.getByName("192.0.2.1")), "No trusted proxy listed should trust any address");

        final ServerConfiguration.ProxyProtocol listed = new ServerConfiguration.ProxyProtocol(true,
                List.of(AddressRange.parse("10.0.0.0/8"), AddressRange.parse("2001:db8::/32"), AddressRange.parse("192.0.2.10")));
        helper.assertTrue(listed.trusts(InetAddress.getByName("10.20.30.40")), "10.20.30.40 is in 10.0.0.0/8");
        helper.assertTrue(listed.trusts(InetAddress.getByName("2001:db8:1::2")), "2001:db8:1::2 is in 2001:db8::/32");
        helper.assertTrue(listed.trusts(InetAddress.getByName("192.0.2.10")), "A bare address trusts itself");
        helper.assertFalse(listed.trusts(InetAddress.getByName("192.0.2.11")), "A bare address trusts no other");
        helper.assertFalse(listed.trusts(InetAddress.getByName("11.0.0.1")), "11.0.0.1 is in no listed block");

        final DataResult<AddressRange> block = ConfigurationCodecs.ADDRESS_RANGE.parse(JsonOps.INSTANCE, new JsonPrimitive("172.16.0.0/12"));
        helper.assertTrue(block.result().map(AddressRange::toString).filter("172.16.0.0/12"::equals).isPresent(),
                "A CIDR block should read back as written, got " + block);
        for (final String invalid : List.of("haproxy.internal", "10.0.0.0/33", "10.0.0.0/", "::/129")) {
            helper.assertTrue(ConfigurationCodecs.ADDRESS_RANGE.parse(JsonOps.INSTANCE, new JsonPrimitive(invalid)).isError(),
                    "'" + invalid + "' should be refused");
        }

        // the setting itself: a list, one block, several separated by commas, or none
        final JsonArray array = new JsonArray();
        array.add("10.0.0.0/8");
        array.add("::1");
        helper.assertTrue(rangesOf(array).equals(List.of("10.0.0.0/8", "::1")), "A list of blocks should be read, got " + rangesOf(array));
        helper.assertTrue(rangesOf(new JsonPrimitive("192.0.2.0/24")).equals(List.of("192.0.2.0/24")), "A single block should be read");
        helper.assertTrue(rangesOf(new JsonPrimitive("192.0.2.1, 198.51.100.0/24")).equals(List.of("192.0.2.1", "198.51.100.0/24")),
                "Blocks separated by commas should be read");
        helper.assertTrue(rangesOf(new JsonPrimitive("")).isEmpty(), "An empty string should be no block");
        helper.assertTrue(ConfigurationCodecs.ADDRESS_RANGES.parse(JsonOps.INSTANCE, new JsonPrimitive("192.0.2.1, nope")).isError(),
                "A list with an invalid block should be refused");
        helper.assertTrue(ConfigurationCodecs.ADDRESS_RANGES.encodeStart(JsonOps.INSTANCE, List.of()).result()
                        .filter(new JsonPrimitive("")::equals).isPresent(),
                "No block should be written as an empty string, which the configuration keeps");
    }

    private static List<String> rangesOf(final JsonElement json) {
        return ConfigurationCodecs.ADDRESS_RANGES.parse(JsonOps.INSTANCE, json).result().orElseThrow()
                .stream().map(AddressRange::toString).toList();
    }
}
