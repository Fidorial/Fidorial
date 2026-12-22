package fr.euphyllia.fidorial.server.tests;

import fr.euphyllia.fidorial.server.FidorialServer;
import fr.euphyllia.fidorial.server.network.connection.ClientConnection;
import fr.euphyllia.fidorial.server.network.connection.ConnectionState;
import fr.euphyllia.fidorial.server.network.connection.listener.ConfigurationPacketHandler;
import fr.euphyllia.fidorial.server.network.protocol.catalog.ConfigurationClientboundPacketIds;
import fr.euphyllia.fidorial.server.network.protocol.catalog.ConfigurationServerboundPacketIds;
import fr.euphyllia.fidorial.server.network.protocol.packet.serverbound.common.ServerboundResourcePackPacket;
import fr.euphyllia.fidorial.server.network.serialization.PacketBuffer;
import fr.fidorial.testing.ScenarioTestHelper;
import fr.fidorial.testing.annotation.ScenarioTest;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.embedded.EmbeddedChannel;
import net.kyori.adventure.resource.ResourcePackInfo;
import net.kyori.adventure.resource.ResourcePackRequest;
import net.kyori.adventure.resource.ResourcePackStatus;

import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

/// How long a client may stay in the configuration phase, and what it has to do there before it plays. The
/// clock of its connection is moved forward by hand, so that minutes go by in no time.
@SuppressWarnings("unused")
public final class ConfigurationPhaseTests {

    private static final int KEEP_ALIVE_INTERVAL_SECONDS = 10;

    private ConfigurationPhaseTests() {
    }

    /// Reading the code of conduct or downloading a resource pack takes minutes, during which the only sign of
    /// life of a client is its answers to the keep-alives.
    @ScenarioTest
    public static void aPlayerMayTakeMinutesAsLongAsTheirClientAnswers(final ScenarioTestHelper helper) {
        final EmbeddedChannel channel = enterConfiguration();
        try {
            for (int elapsed = KEEP_ALIVE_INTERVAL_SECONDS; elapsed <= 300; elapsed += KEEP_ALIVE_INTERVAL_SECONDS) {
                passTime(channel, KEEP_ALIVE_INTERVAL_SECONDS);
                helper.assertTrue(channel.isOpen(), "A client that answers was dropped after " + elapsed + "s");
                helper.assertTrue(readAndAnswer(channel).contains(ConfigurationClientboundPacketIds.KEEP_ALIVE_ID),
                        "The client should get a sign of life from the server, it got none after " + elapsed + "s");
            }

            for (int elapsed = 0; elapsed < 40; elapsed += KEEP_ALIVE_INTERVAL_SECONDS) {
                passTime(channel, KEEP_ALIVE_INTERVAL_SECONDS);
            }
            helper.assertFalse(channel.isOpen(), "A client silent for 40s should be dropped");
        } finally {
            channel.finishAndReleaseAll();
        }
    }

    @ScenarioTest
    public static void aConfigurationDoesNotLastForever(final ScenarioTestHelper helper) {
        final EmbeddedChannel channel = enterConfiguration();
        try {
            final List<Integer> sent = new ArrayList<>();
            for (int elapsed = 0; elapsed < 900 && channel.isOpen(); elapsed += KEEP_ALIVE_INTERVAL_SECONDS) {
                passTime(channel, KEEP_ALIVE_INTERVAL_SECONDS);
                sent.addAll(readAndAnswer(channel));
            }
            helper.assertFalse(channel.isOpen(), "A client should not hold its slot by staying in the configuration");
            helper.assertTrue(sent.contains(ConfigurationClientboundPacketIds.DISCONNECT_ID),
                    "The player should be told why they are dropped, the server sent " + sent);
        } finally {
            channel.finishAndReleaseAll();
        }
    }

    /// Once told that the configuration is over, a client reads what comes next as packets of the game.
    @ScenarioTest
    public static void aFinishedConfigurationOnlyWaitsForItsConfirmation(final ScenarioTestHelper helper) {
        final EmbeddedChannel channel = enterConfiguration();
        try {
            channel.writeInbound(packet(ConfigurationServerboundPacketIds.SELECT_KNOWN_PACKS_ID).writeByte(0));
            channel.runPendingTasks();
            final List<Integer> configuration = readAndAnswer(channel);
            helper.assertTrue(configuration.getLast() == ConfigurationClientboundPacketIds.FINISH_CONFIGURATION_ID,
                    "The configuration should be finished, the server sent " + configuration);

            for (int elapsed = 0; elapsed < 30; elapsed += KEEP_ALIVE_INTERVAL_SECONDS) {
                passTime(channel, KEEP_ALIVE_INTERVAL_SECONDS);
            }
            final List<Integer> after = readAndAnswer(channel);
            helper.assertTrue(after.isEmpty(), "Nothing of the configuration should be sent once it is over, the server sent " + after);
            helper.assertFalse(channel.isOpen(), "A client that never confirms should be dropped");
        } finally {
            channel.finishAndReleaseAll();
        }
    }

    /// The last keep-alive of a phase may stay unanswered: the client was changing phase as it came.
    @ScenarioTest
    public static void aPhaseForgetsTheKeepAlivesOfThePreviousOne(final ScenarioTestHelper helper) {
        final EmbeddedChannel channel = enterConfiguration();
        try {
            for (int missed = 0; missed < 3; missed++) {
                passTime(channel, KEEP_ALIVE_INTERVAL_SECONDS);
            }
            channel.releaseOutbound();
            channel.pipeline().get(ClientConnection.class).setState(ConnectionState.CONFIGURATION);
            passTime(channel, KEEP_ALIVE_INTERVAL_SECONDS);
            helper.assertTrue(channel.isOpen(), "A client should not be dropped for a keep-alive of a phase it left");
        } finally {
            channel.finishAndReleaseAll();
        }
    }

    /// A player enters the game on the thread of its region, which starts the keep-alives: the client may
    /// have left by then.
    @ScenarioTest
    public static void aClosedConnectionKeepsNothingRunning(final ScenarioTestHelper helper) {
        final EmbeddedChannel channel = enterConfiguration();
        final ClientConnection connection = channel.pipeline().get(ClientConnection.class);
        channel.finishAndReleaseAll();
        connection.startKeepAlive();
        helper.assertTrue(channel.runScheduledPendingTasks() == -1, "Nothing should be scheduled for a closed connection");
    }

    /// Accepting a required pack is not enough: its download may still fail, and the player would play without it.
    @ScenarioTest
    public static void aRequiredPackIsLoadedBeforeThePlayerGoesOn(final ScenarioTestHelper helper) {
        final UUID pack = UUID.randomUUID();
        final ResourcePackRequest required = ResourcePackRequest.resourcePackRequest()
                .packs(ResourcePackInfo.resourcePackInfo(pack, URI.create("http://localhost/pack.zip"), ""))
                .required(true)
                .build();
        final EmbeddedChannel loading = enterConfiguration();
        final EmbeddedChannel failing = enterConfiguration();
        try {
            final ConfigurationPacketHandler client = enterConfiguration(loading, required);
            helper.assertTrue(readAndAnswer(loading).contains(ConfigurationClientboundPacketIds.RESOURCE_PACK_PUSH_ID),
                    "The client should be sent the pack");
            client.handleResourcePackResponse(new ServerboundResourcePackPacket(pack, ResourcePackStatus.ACCEPTED));
            client.handleResourcePackResponse(new ServerboundResourcePackPacket(pack, ResourcePackStatus.DOWNLOADED));
            final List<Integer> early = readAndAnswer(loading);
            helper.assertTrue(early.isEmpty(), "The server should wait for the pack to be loaded, it sent " + early);
            client.handleResourcePackResponse(new ServerboundResourcePackPacket(pack, ResourcePackStatus.SUCCESSFULLY_LOADED));
            helper.assertTrue(readAndAnswer(loading).contains(ConfigurationClientboundPacketIds.SELECT_KNOWN_PACKS_ID),
                    "The configuration should go on once the pack is loaded");

            enterConfiguration(loading, required);
            helper.assertFalse(readAndAnswer(loading).contains(ConfigurationClientboundPacketIds.RESOURCE_PACK_PUSH_ID),
                    "A client keeps its pack when it goes back to the configuration, it should not load it again");

            final ConfigurationPacketHandler unlucky = enterConfiguration(failing, required);
            unlucky.handleResourcePackResponse(new ServerboundResourcePackPacket(pack, ResourcePackStatus.ACCEPTED));
            unlucky.handleResourcePackResponse(new ServerboundResourcePackPacket(pack, ResourcePackStatus.FAILED_DOWNLOAD));
            helper.assertTrue(readAndAnswer(failing).contains(ConfigurationClientboundPacketIds.DISCONNECT_ID),
                    "A client whose required pack cannot be downloaded should be turned away");
        } finally {
            loading.finishAndReleaseAll();
            failing.finishAndReleaseAll();
        }
    }

    /// Enters the configuration of a server that sends `resourcePack`, which the server under test does not.
    private static ConfigurationPacketHandler enterConfiguration(final EmbeddedChannel channel, final ResourcePackRequest resourcePack) {
        final ConfigurationPacketHandler handler =
                new ConfigurationPacketHandler(channel.pipeline().get(ClientConnection.class), resourcePack);
        handler.onEnter();
        return handler;
    }

    /// A connection that has just entered the configuration, the first packets of which are already read.
    private static EmbeddedChannel enterConfiguration() {
        final ClientConnection connection = new ClientConnection(FidorialServer.getInstance());
        final EmbeddedChannel channel = new EmbeddedChannel(connection);
        connection.setState(ConnectionState.CONFIGURATION);
        channel.runPendingTasks();
        readAndAnswer(channel);
        return channel;
    }

    private static void passTime(final EmbeddedChannel channel, final int seconds) {
        channel.advanceTimeBy(seconds, TimeUnit.SECONDS);
        channel.runScheduledPendingTasks();
        channel.runPendingTasks();
    }

    /// Reads what the server sent, answering the keep-alives as a client does.
    ///
    /// @return the identifiers of the packets read
    private static List<Integer> readAndAnswer(final EmbeddedChannel channel) {
        final List<Integer> ids = new ArrayList<>();
        ByteBuf out;
        while ((out = channel.readOutbound()) != null) {
            try {
                final int id = new PacketBuffer(out).readVarInt();
                ids.add(id);
                if (id == ConfigurationClientboundPacketIds.KEEP_ALIVE_ID && channel.isOpen()) {
                    channel.writeInbound(packet(ConfigurationServerboundPacketIds.KEEP_ALIVE_ID).writeLong(out.readLong()));
                }
            } finally {
                out.release();
            }
        }
        return ids;
    }

    private static ByteBuf packet(final int id) {
        final PacketBuffer buf = new PacketBuffer(Unpooled.buffer());
        buf.writeVarInt(id);
        return buf.nettyBuf();
    }
}
