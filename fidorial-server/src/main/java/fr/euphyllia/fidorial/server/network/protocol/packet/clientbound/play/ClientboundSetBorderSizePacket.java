package fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.play;

import fr.euphyllia.fidorial.server.codecs.networking.CommonNetworkCodecs.PrimitiveCodecs;
import fr.euphyllia.fidorial.server.codecs.networking.NetworkEncoder;
import fr.euphyllia.fidorial.server.network.protocol.catalog.PlayClientboundPackets;
import fr.euphyllia.fidorial.server.network.protocol.packet.ClientboundPacket;
import fr.euphyllia.fidorial.server.network.serialization.CodecAwarePacketBuffer;
import net.kyori.adventure.key.Key;

/**
 * Gives the border the client sees a new size at once.
 */
public record ClientboundSetBorderSizePacket(double size) implements ClientboundPacket<ClientboundSetBorderSizePacket> {

    public static final NetworkEncoder<CodecAwarePacketBuffer, ClientboundSetBorderSizePacket> CODEC = NetworkEncoder
            .field(PrimitiveCodecs.DOUBLE, ClientboundSetBorderSizePacket::size);

    @Override
    public Key name() {
        return PlayClientboundPackets.SET_BORDER_SIZE;
    }

    @Override
    public NetworkEncoder<CodecAwarePacketBuffer, ClientboundSetBorderSizePacket> codec() {
        return CODEC;
    }
}
