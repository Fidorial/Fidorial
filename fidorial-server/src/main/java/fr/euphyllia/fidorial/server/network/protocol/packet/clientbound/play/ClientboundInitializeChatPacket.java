package fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.play;

import fr.euphyllia.fidorial.server.chat.SignedChatSession;
import fr.euphyllia.fidorial.server.codecs.networking.CommonNetworkCodecs.PrimitiveCodecs;
import fr.euphyllia.fidorial.server.codecs.networking.NetworkEncoder;
import fr.euphyllia.fidorial.server.network.protocol.catalog.PlayClientboundPackets;
import fr.euphyllia.fidorial.server.network.protocol.packet.ClientboundPacket;
import fr.euphyllia.fidorial.server.network.serialization.CodecAwarePacketBuffer;
import net.kyori.adventure.key.Key;

import java.util.UUID;

public record ClientboundInitializeChatPacket(UUID profileId,
                                              SignedChatSession chatSession) implements ClientboundPacket<ClientboundInitializeChatPacket> {

    private static final int INITIALIZE_CHAT = 0x02;

    public static final NetworkEncoder<CodecAwarePacketBuffer, ClientboundInitializeChatPacket> CODEC = NetworkEncoder
            .constant(PrimitiveCodecs.UNSIGNED_BYTE, INITIALIZE_CHAT)
            .thenConstant(PrimitiveCodecs.VAR_INT, 1)
            .then(PrimitiveCodecs.UUID, ClientboundInitializeChatPacket::profileId)
            .thenConstant(PrimitiveCodecs.BOOL, true)
            .then(SignedChatSession.CODEC, ClientboundInitializeChatPacket::chatSession);

    @Override
    public Key name() {
        return PlayClientboundPackets.PLAYER_INFO_UPDATE;
    }

    @Override
    public NetworkEncoder<CodecAwarePacketBuffer, ClientboundInitializeChatPacket> codec() {
        return CODEC;
    }
}
