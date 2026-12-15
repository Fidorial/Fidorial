package fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.play;

import fr.euphyllia.fidorial.server.codecs.networking.CommonNetworkCodecs.PrimitiveCodecs;
import fr.euphyllia.fidorial.server.codecs.networking.NetworkEncoder;
import fr.euphyllia.fidorial.server.network.protocol.catalog.PlayClientboundPackets;
import fr.euphyllia.fidorial.server.network.protocol.packet.ClientboundPacket;
import fr.euphyllia.fidorial.server.network.serialization.CodecAwarePacketBuffer;
import net.kyori.adventure.key.Key;

/**
 * Sets how close to the border the screen of the client turns red, in blocks.
 */
public record ClientboundSetBorderWarningDistancePacket(int warningBlocks) implements ClientboundPacket<ClientboundSetBorderWarningDistancePacket> {

    public static final NetworkEncoder<CodecAwarePacketBuffer, ClientboundSetBorderWarningDistancePacket> CODEC = NetworkEncoder
            .field(PrimitiveCodecs.VAR_INT, ClientboundSetBorderWarningDistancePacket::warningBlocks);

    @Override
    public Key name() {
        return PlayClientboundPackets.SET_BORDER_WARNING_DISTANCE;
    }

    @Override
    public NetworkEncoder<CodecAwarePacketBuffer, ClientboundSetBorderWarningDistancePacket> codec() {
        return CODEC;
    }
}
