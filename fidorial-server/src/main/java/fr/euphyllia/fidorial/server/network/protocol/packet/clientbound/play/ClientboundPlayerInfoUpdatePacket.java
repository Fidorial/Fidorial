package fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.play;

import fr.euphyllia.fidorial.server.chat.SignedChatSession;
import fr.euphyllia.fidorial.server.codecs.networking.CommonNetworkCodecs.PrimitiveCodecs;
import fr.euphyllia.fidorial.server.codecs.networking.CommonNetworkCodecs.StringLikeCodecs;
import fr.euphyllia.fidorial.server.codecs.networking.NetworkEncoder;
import fr.euphyllia.fidorial.server.network.protocol.catalog.PlayClientboundPackets;
import fr.euphyllia.fidorial.server.network.protocol.packet.ClientboundPacket;
import fr.euphyllia.fidorial.server.network.serialization.CodecAwarePacketBuffer;
import fr.euphyllia.fidorial.server.network.serialization.PacketBuffer;
import fr.fidorial.entity.player.profile.PlayerProfile;
import net.kyori.adventure.key.Key;
import org.jspecify.annotations.Nullable;

public record ClientboundPlayerInfoUpdatePacket(PlayerProfile profile, @Nullable SignedChatSession chatSession,
                                                int gameMode, int ping)
        implements ClientboundPacket<ClientboundPlayerInfoUpdatePacket> {

    private static final int ADD_PLAYER = 0x01;
    private static final int INITIALIZE_CHAT = 0x02;
    private static final int UPDATE_GAME_MODE = 0x04;
    private static final int UPDATE_LISTED = 0x08;
    private static final int UPDATE_LATENCY = 0x10;
    private static final int ACTIONS = ADD_PLAYER | UPDATE_GAME_MODE | UPDATE_LISTED | UPDATE_LATENCY;

    private static final NetworkEncoder<PacketBuffer, PlayerProfile.Property> PROPERTY = NetworkEncoder
            .field(StringLikeCodecs.STRING, PlayerProfile.Property::name)
            .then(StringLikeCodecs.STRING, PlayerProfile.Property::value)
            .then(PrimitiveCodecs.prefixedNullable(StringLikeCodecs.STRING), PlayerProfile.Property::signature);

    private static final NetworkEncoder<PacketBuffer, PlayerProfile> PROFILE = NetworkEncoder
            .field(PrimitiveCodecs.UUID, PlayerProfile::uuid)
            .then(StringLikeCodecs.STRING, PlayerProfile::name)
            .then(PROPERTY.listOf(PacketBuffer::writeVarInt), PlayerProfile::properties);

    private static final NetworkEncoder<PacketBuffer, @Nullable SignedChatSession> CHAT_SESSION =
            PrimitiveCodecs.unprefixedNullable(PrimitiveCodecs.prefixedNullable(SignedChatSession.CODEC));

    public static final NetworkEncoder<CodecAwarePacketBuffer, ClientboundPlayerInfoUpdatePacket> CODEC = NetworkEncoder
            .field(PrimitiveCodecs.UNSIGNED_BYTE, ClientboundPlayerInfoUpdatePacket::actions)
            .thenConstant(PrimitiveCodecs.VAR_INT, 1)
            .then(PROFILE, ClientboundPlayerInfoUpdatePacket::profile)
            .then(CHAT_SESSION, ClientboundPlayerInfoUpdatePacket::chatSession)
            .then(PrimitiveCodecs.VAR_INT, ClientboundPlayerInfoUpdatePacket::gameMode)
            .thenConstant(PrimitiveCodecs.BOOL, true)
            .then(PrimitiveCodecs.VAR_INT, ClientboundPlayerInfoUpdatePacket::ping);

    public ClientboundPlayerInfoUpdatePacket(final PlayerProfile profile, final int gameMode, final int ping) {
        this(profile, null, gameMode, ping);
    }

    @Override
    public Key name() {
        return PlayClientboundPackets.PLAYER_INFO_UPDATE;
    }

    @Override
    public NetworkEncoder<CodecAwarePacketBuffer, ClientboundPlayerInfoUpdatePacket> codec() {
        return CODEC;
    }

    private int actions() {
        return chatSession != null ? ACTIONS | INITIALIZE_CHAT : ACTIONS;
    }
}
