package fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.play;

import fr.euphyllia.fidorial.server.chat.FilterType;
import fr.euphyllia.fidorial.server.codecs.networking.CommonNetworkCodecs.PrimitiveCodecs;
import fr.euphyllia.fidorial.server.codecs.networking.CommonNetworkCodecs.StringLikeCodecs;
import fr.euphyllia.fidorial.server.codecs.networking.CommonNetworkCodecs.TextCodecs;
import fr.euphyllia.fidorial.server.codecs.networking.NetworkCodec;
import fr.euphyllia.fidorial.server.codecs.networking.NetworkEncoder;
import fr.euphyllia.fidorial.server.entity.player.ServerPlayer;
import fr.euphyllia.fidorial.server.network.protocol.catalog.PlayClientboundPackets;
import fr.euphyllia.fidorial.server.network.protocol.packet.ClientboundPacket;
import fr.euphyllia.fidorial.server.network.protocol.packet.util.ChatTypeNetworkCodecs;
import fr.euphyllia.fidorial.server.network.serialization.CodecAwarePacketBuffer;
import fr.euphyllia.fidorial.server.network.serialization.PacketBuffer;
import net.kyori.adventure.chat.ChatType;
import net.kyori.adventure.key.Key;
import net.kyori.adventure.text.Component;
import org.jspecify.annotations.Nullable;

import java.time.Instant;
import java.util.BitSet;
import java.util.List;
import java.util.UUID;
import java.util.function.Function;

// https://minecraft.wiki/w/Java_Edition_protocol/Packets#Player_Chat_Message
public record ClientboundPlayerChatPacket(
        int globalIndex,
        UUID sender,
        int index,
        byte @Nullable [] signature,
        String content,
        Instant timestamp,
        long salt,
        List<PackedSignature> lastSeen,
        @Nullable Component unsignedContent,
        FilterType filterType,
        ChatType.Bound chatType,
        ServerPlayer player
) implements ClientboundPacket<ClientboundPlayerChatPacket> {

    private static final NetworkEncoder<PacketBuffer, FilterType> FILTER_TYPE = NetworkEncoder
            .field(PrimitiveCodecs.VAR_INT, (final FilterType type) -> switch (type) {
                case FilterType.PassThrough _ -> 0;
                case FilterType.FullyFiltered _ -> 1;
                case FilterType.PartiallyFiltered _ -> 2;
            })
            .then(PrimitiveCodecs.unprefixedNullable(PrimitiveCodecs.BIT_SET), ClientboundPlayerChatPacket::mask);

    public static final NetworkEncoder<CodecAwarePacketBuffer, ClientboundPlayerChatPacket> CODEC = NetworkEncoder
            .field(PrimitiveCodecs.VAR_INT, ClientboundPlayerChatPacket::globalIndex)
            .then(PrimitiveCodecs.UUID, ClientboundPlayerChatPacket::sender)
            .then(PrimitiveCodecs.VAR_INT, ClientboundPlayerChatPacket::index)
            .then(PrimitiveCodecs.prefixedNullable(PackedSignature.SIGNATURE), ClientboundPlayerChatPacket::signature)
            .then(StringLikeCodecs.STRING, ClientboundPlayerChatPacket::content)
            .then(PrimitiveCodecs.LONG.comap(Instant::toEpochMilli), ClientboundPlayerChatPacket::timestamp)
            .then(PrimitiveCodecs.LONG, ClientboundPlayerChatPacket::salt)
            .then(PackedSignature.CODEC.listOf(PacketBuffer::writeVarInt), ClientboundPlayerChatPacket::lastSeen)
            .then(PrimitiveCodecs.prefixedNullable(TextCodecs.COMPONENT), ClientboundPlayerChatPacket::unsignedContent)
            .then(FILTER_TYPE, ClientboundPlayerChatPacket::filterType)
            .then(ChatTypeNetworkCodecs.bound(ClientboundPlayerChatPacket::chatType, ClientboundPlayerChatPacket::player), Function.identity());

    public record PackedSignature(byte @Nullable [] signature, int cacheId) {
        static final NetworkCodec<PacketBuffer, byte[]> SIGNATURE = PrimitiveCodecs.fixedByteArray(256);

        public static final NetworkEncoder<PacketBuffer, PackedSignature> CODEC = NetworkEncoder
                .field(PrimitiveCodecs.VAR_INT, PackedSignature::id)
                .then(PrimitiveCodecs.unprefixedNullable(SIGNATURE), PackedSignature::signature);

        public static PackedSignature cached(final int cacheId) {
            return new PackedSignature(null, cacheId);
        }

        public static PackedSignature full(final byte[] signature) {
            return new PackedSignature(signature, -1);
        }

        private int id() {
            return signature != null ? 0 : cacheId + 1;
        }
    }

    @Override
    public Key name() {
        return PlayClientboundPackets.PLAYER_CHAT;
    }

    @Override
    public NetworkEncoder<CodecAwarePacketBuffer, ClientboundPlayerChatPacket> codec() {
        return CODEC;
    }

    private static @Nullable BitSet mask(final FilterType type) {
        return type instanceof FilterType.PartiallyFiltered(final BitSet mask) ? mask : null;
    }
}
