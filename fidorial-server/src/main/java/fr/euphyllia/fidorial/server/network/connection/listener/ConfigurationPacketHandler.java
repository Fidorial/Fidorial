package fr.euphyllia.fidorial.server.network.connection.listener;

import fr.euphyllia.fidorial.server.FidorialServer;
import fr.euphyllia.fidorial.server.adventure.ClickCallbackManager;
import fr.euphyllia.fidorial.server.command.brigadier.packet.util.PermissionlessCommandSender;
import fr.euphyllia.fidorial.server.datapack.known.KnownPack;
import fr.euphyllia.fidorial.server.datapack.known.KnownPackNegotiation;
import fr.euphyllia.fidorial.server.network.connection.ClientConnection;
import fr.euphyllia.fidorial.server.network.connection.ConnectionState;
import fr.euphyllia.fidorial.server.network.protocol.catalog.ConfigurationClientboundPackets;
import fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.common.ClientboundResourcePackPushPacket;
import fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.configuration.ClientboundBrandPacket;
import fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.configuration.ClientboundCodeOfConductPacket;
import fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.configuration.ClientboundFinishConfigurationPacket;
import fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.configuration.ClientboundRegistryDataPacket;
import fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.configuration.ClientboundSelectKnownPacksPacket;
import fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.configuration.ClientboundUpdateEnabledFeaturesPacket;
import fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.configuration.ClientboundUpdateTagsPacket;
import fr.euphyllia.fidorial.server.network.protocol.packet.listener.ConfigurationPacketListener;
import fr.euphyllia.fidorial.server.network.protocol.packet.serverbound.common.ServerboundClientInformationPacket;
import fr.euphyllia.fidorial.server.network.protocol.packet.serverbound.common.ServerboundCookieResponsePacket;
import fr.euphyllia.fidorial.server.network.protocol.packet.serverbound.common.ServerboundCustomClickActionPacket;
import fr.euphyllia.fidorial.server.network.protocol.packet.serverbound.common.ServerboundCustomPayloadPacket;
import fr.euphyllia.fidorial.server.network.protocol.packet.serverbound.common.ServerboundResourcePackPacket;
import fr.euphyllia.fidorial.server.network.protocol.packet.serverbound.configuration.ServerboundAcceptCodeOfConductPacket;
import fr.euphyllia.fidorial.server.network.protocol.packet.serverbound.configuration.ServerboundFinishConfigurationPacket;
import fr.euphyllia.fidorial.server.network.protocol.packet.serverbound.configuration.ServerboundSelectKnownPacksPacket;
import fr.euphyllia.fidorial.server.network.protocol.packet.serverbound.play.ServerboundKeepAlivePacket;
import fr.euphyllia.fidorial.server.registry.ServerRegistry;
import net.kyori.adventure.key.Key;
import net.kyori.adventure.nbt.CompoundBinaryTag;
import net.kyori.adventure.resource.ResourcePackInfo;
import net.kyori.adventure.resource.ResourcePackRequest;
import net.kyori.adventure.resource.ResourcePackStatus;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.logger.slf4j.ComponentLogger;
import org.jspecify.annotations.Nullable;

import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import java.util.UUID;

public final class ConfigurationPacketHandler implements ConfigurationPacketListener {

    private static final ComponentLogger LOGGER = ComponentLogger.logger(ConfigurationPacketHandler.class);

    private static final KnownPackNegotiation KNOWN_PACKS = KnownPackNegotiation.packs(KnownPack.core());

    private final ClientConnection connection;
    private final FidorialServer server;
    private final @Nullable ResourcePackRequest resourcePack;
    /// The packs sent to the client that it has yet to answer or, when they are required, to load.
    private final Set<UUID> awaitedPacks = new HashSet<>();
    private final Object codeOfConductLock = new Object();
    private boolean clientInformationReceived = false;
    private boolean codeOfConductPending = false;
    private volatile boolean awaitingCodeOfConduct = false;
    private volatile boolean awaitingKnownPacks = false;
    private volatile boolean awaitingFinish = false;

    public ConfigurationPacketHandler(final ClientConnection connection) {
        this(connection, connection.server().config().resourcePack());
    }

    /// Sends another resource pack than the one of the server; used by scenario tests
    /// @param connection   the connection of the client
    /// @param resourcePack the pack to send, `null` for none
    public ConfigurationPacketHandler(final ClientConnection connection, final @Nullable ResourcePackRequest resourcePack) {
        this.connection = connection;
        this.server = connection.server();
        this.resourcePack = resourcePack;
    }

    @Override
    public void onEnter() {
        LOGGER.debug("{} enters the Configuration phase", connection.username());
        if (!server.network().protocolMap().isAvailable()) {
            LOGGER.error(
                    "Protocol table missing: unable to configure {}.",
                    connection.username());
            connection.close();
            return;
        }
        connection.send(new ClientboundBrandPacket(server.brandName()));
        proceedToCommands();
        sendResourcePackIfConfigured();
        if (awaitedPacks.isEmpty()) {
            proceedToCodeOfConduct();
        }
    }

    /// not used by the vanilla server yet; seems to be a groundwork for `run_command` dialogs in the config phase,
    /// but we send it anyway as it's harmless
    private void proceedToCommands() {
        // we only send the commands that require no permission as they aren't known yet
        connection.sendCommands(PermissionlessCommandSender.INSTANCE.commandSource());
    }

    private void proceedToKnownPacks() {
        connection.send(new ClientboundUpdateEnabledFeaturesPacket(
                server.worlds().manager().levelData().enabledFeatures.toArray(Key[]::new)));
        awaitingKnownPacks = true;
        connection.send(new ClientboundSelectKnownPacksPacket(KNOWN_PACKS.packs()));
    }

    private void proceedToCodeOfConduct() {
        if (!server.moderation().codeOfConduct().enabled()) {
            proceedToKnownPacks();
            return;
        }
        synchronized (codeOfConductLock) {
            codeOfConductPending = true;
        }
        sendCodeOfConductIfReady();
    }

    private void sendCodeOfConductIfReady() {
        final String contents;
        synchronized (codeOfConductLock) {
            if (!codeOfConductPending || !clientInformationReceived) {
                return;
            }
            contents = server.moderation().codeOfConduct().contentFor(connection.locale());
            codeOfConductPending = false;
            if (contents != null) {
                awaitingCodeOfConduct = true;
            }
        }
        if (contents == null) {
            LOGGER.warn(
                    "No Code of Conduct available for {} ({}); skipping the screen.",
                    connection.username(),
                    connection.locale());
            proceedToKnownPacks();
            return;
        }
        LOGGER.debug("Sending the Code of Conduct to {} ({})", connection.username(), connection.locale());
        connection.send(new ClientboundCodeOfConductPacket(contents));
    }

    @Override
    public void handleAcceptCodeOfConduct(final ServerboundAcceptCodeOfConductPacket packet) {
        if (!awaitingCodeOfConduct) {
            LOGGER.debug("{} accepted a Code of Conduct that was never sent; ignored.", connection.username());
            return;
        }
        awaitingCodeOfConduct = false;
        LOGGER.info("{} acknowledged the Code of Conduct", connection.username());
        proceedToKnownPacks();
    }

    @Override
    public void handleCookieResponse(final ServerboundCookieResponsePacket packet) {
        connection.handleCookieResponse(packet);
    }

    @Override
    public void handleCustomPayload(final ServerboundCustomPayloadPacket packet) {
        connection.handlePluginMessage(packet);
    }

    @Override
    public void handleResourcePackResponse(final ServerboundResourcePackPacket packet) {
        connection.notifyResourcePackResponse(packet.id(), packet.status());
        if (!awaitedPacks.contains(packet.id())) {
            return; // sent by a plugin, or already answered
        }
        if (resourcePack != null && resourcePack.required()) {
            if (packet.status().intermediate()) {
                return; // accepted, but the client has yet to download and load it
            }
            if (packet.status() != ResourcePackStatus.SUCCESSFULLY_LOADED) {
                connection.disconnect(Component.translatable("multiplayer.requiredTexturePrompt.disconnect"));
                return;
            }
            connection.setRequiredPackLoaded(packet.id());
        }
        awaitedPacks.remove(packet.id());
        if (awaitedPacks.isEmpty()) {
            proceedToCodeOfConduct();
        }
    }

    @Override
    public void handleSelectKnownPacks(final ServerboundSelectKnownPacksPacket packet) {
        if (!awaitingKnownPacks) {
            LOGGER.debug("{} sent an out-of-place Known Packs response; ignored.", connection.username());
            return;
        }
        awaitingKnownPacks = false;
        LOGGER.debug("Known packs for {}: offered by server {}, returned by client {}", connection.username(), KNOWN_PACKS.packs(), packet.knownPacks());

        switch (KNOWN_PACKS.negotiate(packet.knownPacks())) {
            case KnownPackNegotiation.Result.Accepted(final Set<KnownPack> negotiated) -> {
                LOGGER.debug("Known Packs negotiated with {}: {}", connection.username(), negotiated);
                sendRegistries(negotiated);
            }
            case KnownPackNegotiation.Result.Rejected(final Set<KnownPack> empty) -> {
                LOGGER.debug("Known Packs negotiation with {} did not match; sending full registries.", connection.username());
                sendRegistries(empty);
            }
        }
        sendTags();
        /* not allowed by the vanilla client in CONFIG phase even though a packet exists for it
        if (!connection.activePostEffects().isEmpty()) {
            connection.sendPostEffects(connection.activePostEffects());
        }
         */
        awaitingFinish = true;
        connection.awaitPhaseChange();
        connection.send(new ClientboundFinishConfigurationPacket());
    }

    /**
     * Vanilla entries are sent without data to a client that has the vanilla data pack; entries added
     * or replaced by plugins are always sent with theirs.
     */
    private void sendRegistries(final Set<KnownPack> negotiatedPacks) {
        final boolean hasKnownPacks = !negotiatedPacks.isEmpty();
        for (final ServerRegistry<?> registry : server.registries().serverRegistries().synced()) {
            connection.send(new ClientboundRegistryDataPacket(registry.name(), registry.networkEntries(hasKnownPacks)));
        }
    }

    private void sendTags() {
        connection.send(new ClientboundUpdateTagsPacket(server.registries().serverRegistries().all()));
    }

    private void sendResourcePackIfConfigured() {
        if (resourcePack == null) {
            return;
        }
        for (final ResourcePackInfo pack : resourcePack.packs()) {
            if (connection.hasLoadedRequiredPack(pack.id())) {
                continue; // the client kept it when it came back from the game
            }
            awaitedPacks.add(pack.id());
            connection.send(new ClientboundResourcePackPushPacket(
                    pack.id(),
                    pack.uri().toString(),
                    pack.hash(),
                    resourcePack.required(),
                    resourcePack.prompt(),
                    ConfigurationClientboundPackets.RESOURCE_PACK_PUSH));
        }
    }

    @Override
    public void handleKeepAlive(final ServerboundKeepAlivePacket packet) {
        connection.acknowledgeKeepAlive(packet.id());
    }

    @Override
    public void handleFinishConfiguration(final ServerboundFinishConfigurationPacket packet) {
        if (!awaitingFinish) {
            // the code of conduct, a required resource pack or the registries are still to come
            LOGGER.debug("{} finished its configuration before the server did; ignored.", connection.username());
            return;
        }
        awaitingFinish = false;
        connection.setState(ConnectionState.PLAY);
    }

    @Override
    public void handleCustomClickAction(final ServerboundCustomClickActionPacket packet) {
        if (!(packet.payload() instanceof final CompoundBinaryTag nbt)) {
            LOGGER.debug("{} sent a non-compound click callback payload for {}: {}",
                    connection.username(), packet.id(), packet.payload());
            return;
        }
        final UUID uuid;
        try {
            uuid = ClickCallbackManager.uuidFromPayload(nbt);
        } catch (final IllegalArgumentException e) {
            LOGGER.debug("{} sent an invalid click callback payload for {}", connection.username(), packet.id(), e);
            return;
        }
        server.commands().clickCallbacks().handleClick(connection, packet.id(), uuid);
    }

    @Override
    public void handleClientInformation(final ServerboundClientInformationPacket packet) {
        connection.setLocale(Locale.forLanguageTag(packet.language().replace('_', '-')));
        connection.setDisplayedSkinParts(packet.displayedSkinParts());
        connection.setViewDistance(packet.viewDistance());
        synchronized (codeOfConductLock) {
            clientInformationReceived = true;
        }
        sendCodeOfConductIfReady();
    }
}
