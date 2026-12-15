package fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.play;

import fr.euphyllia.fidorial.server.codecs.networking.CommonNetworkCodecs.PrimitiveCodecs;
import fr.euphyllia.fidorial.server.codecs.networking.NetworkEncoder;
import fr.euphyllia.fidorial.server.network.protocol.catalog.PlayClientboundPackets;
import fr.euphyllia.fidorial.server.network.protocol.packet.ClientboundPacket;
import fr.euphyllia.fidorial.server.network.serialization.CodecAwarePacketBuffer;
import net.kyori.adventure.key.Key;

/**
 * Moves the centre of the border the client sees.
 */
public record ClientboundSetBorderCenterPacket(double centerX, double centerZ) implements ClientboundPacket<ClientboundSetBorderCenterPacket> {

    public static final NetworkEncoder<CodecAwarePacketBuffer, ClientboundSetBorderCenterPacket> CODEC = NetworkEncoder
            .field(PrimitiveCodecs.DOUBLE, ClientboundSetBorderCenterPacket::centerX)
            .then(PrimitiveCodecs.DOUBLE, ClientboundSetBorderCenterPacket::centerZ);

    @Override
    public Key name() {
        return PlayClientboundPackets.SET_BORDER_CENTER;
    }

    @Override
    public NetworkEncoder<CodecAwarePacketBuffer, ClientboundSetBorderCenterPacket> codec() {
        return CODEC;
    }
}
