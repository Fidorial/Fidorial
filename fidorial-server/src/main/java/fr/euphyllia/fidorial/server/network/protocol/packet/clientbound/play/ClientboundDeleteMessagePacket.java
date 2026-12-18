package fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.play;

import fr.euphyllia.fidorial.server.codecs.networking.NetworkEncoder;
import fr.euphyllia.fidorial.server.network.protocol.catalog.PlayClientboundPackets;
import fr.euphyllia.fidorial.server.network.protocol.packet.ClientboundPacket;
import fr.euphyllia.fidorial.server.network.serialization.CodecAwarePacketBuffer;
import net.kyori.adventure.key.Key;

// https://minecraft.wiki/w/Java_Edition_protocol/Packets#Delete_Message
public record ClientboundDeleteMessagePacket(
        ClientboundPlayerChatPacket.PackedSignature message) implements ClientboundPacket<ClientboundDeleteMessagePacket> {

    public static final NetworkEncoder<CodecAwarePacketBuffer, ClientboundDeleteMessagePacket> CODEC = NetworkEncoder
            .field(ClientboundPlayerChatPacket.PackedSignature.CODEC, ClientboundDeleteMessagePacket::message);

    public static ClientboundDeleteMessagePacket cached(final int cacheId) {
        return new ClientboundDeleteMessagePacket(ClientboundPlayerChatPacket.PackedSignature.cached(cacheId));
    }

    public static ClientboundDeleteMessagePacket full(final byte[] signature) {
        return new ClientboundDeleteMessagePacket(ClientboundPlayerChatPacket.PackedSignature.full(signature));
    }

    @Override
    public Key name() {
        return PlayClientboundPackets.DELETE_CHAT;
    }

    @Override
    public NetworkEncoder<CodecAwarePacketBuffer, ClientboundDeleteMessagePacket> codec() {
        return CODEC;
    }
}
