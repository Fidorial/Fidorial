package fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.play;

import fr.euphyllia.fidorial.server.codecs.networking.CommonNetworkCodecs.PrimitiveCodecs;
import fr.euphyllia.fidorial.server.codecs.networking.NetworkEncoder;
import fr.euphyllia.fidorial.server.network.protocol.catalog.PlayClientboundPackets;
import fr.euphyllia.fidorial.server.network.protocol.packet.ClientboundPacket;
import fr.euphyllia.fidorial.server.network.serialization.CodecAwarePacketBuffer;
import net.kyori.adventure.key.Key;

/**
 * Makes the border the client sees grow or shrink from {@code oldSize} to {@code newSize} over
 * {@code lerpTicks} game ticks.
 */
public record ClientboundSetBorderLerpSizePacket(double oldSize, double newSize, long lerpTicks) implements ClientboundPacket<ClientboundSetBorderLerpSizePacket> {

    public static final NetworkEncoder<CodecAwarePacketBuffer, ClientboundSetBorderLerpSizePacket> CODEC = NetworkEncoder
            .field(PrimitiveCodecs.DOUBLE, ClientboundSetBorderLerpSizePacket::oldSize)
            .then(PrimitiveCodecs.DOUBLE, ClientboundSetBorderLerpSizePacket::newSize)
            .then(PrimitiveCodecs.VAR_LONG, ClientboundSetBorderLerpSizePacket::lerpTicks);

    @Override
    public Key name() {
        return PlayClientboundPackets.SET_BORDER_LERP_SIZE;
    }

    @Override
    public NetworkEncoder<CodecAwarePacketBuffer, ClientboundSetBorderLerpSizePacket> codec() {
        return CODEC;
    }
}
