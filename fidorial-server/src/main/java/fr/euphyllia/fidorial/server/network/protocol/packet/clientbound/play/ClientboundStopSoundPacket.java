package fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.play;

import fr.euphyllia.fidorial.server.codecs.networking.CommonNetworkCodecs.PrimitiveCodecs;
import fr.euphyllia.fidorial.server.codecs.networking.CommonNetworkCodecs.StringLikeCodecs;
import fr.euphyllia.fidorial.server.codecs.networking.NetworkEncoder;
import fr.euphyllia.fidorial.server.network.protocol.catalog.PlayClientboundPackets;
import fr.euphyllia.fidorial.server.network.protocol.packet.ClientboundPacket;
import fr.euphyllia.fidorial.server.network.serialization.CodecAwarePacketBuffer;
import net.kyori.adventure.key.Key;
import net.kyori.adventure.sound.Sound;
import org.jetbrains.annotations.Nullable;

public record ClientboundStopSoundPacket(
        @Nullable Sound.Source source,
        @Nullable Key sound
) implements ClientboundPacket<ClientboundStopSoundPacket> {

    public static final NetworkEncoder<CodecAwarePacketBuffer, ClientboundStopSoundPacket> CODEC = NetworkEncoder
            .field(PrimitiveCodecs.UNSIGNED_BYTE, ClientboundStopSoundPacket::flags)
            .then(PrimitiveCodecs.unprefixedNullable(PrimitiveCodecs.enumByOrdinal(Sound.Source.class)), ClientboundStopSoundPacket::source)
            .then(PrimitiveCodecs.unprefixedNullable(StringLikeCodecs.KEY), ClientboundStopSoundPacket::sound);

    @Override
    public Key name() {
        return PlayClientboundPackets.STOP_SOUND;
    }

    @Override
    public NetworkEncoder<CodecAwarePacketBuffer, ClientboundStopSoundPacket> codec() {
        return CODEC;
    }

    private int flags() {
        return (source != null ? 0x01 : 0) | (sound != null ? 0x02 : 0);
    }
}
