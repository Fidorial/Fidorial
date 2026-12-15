package fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.play;

import fr.euphyllia.fidorial.server.codecs.networking.CommonNetworkCodecs.PrimitiveCodecs;
import fr.euphyllia.fidorial.server.codecs.networking.NetworkEncoder;
import fr.euphyllia.fidorial.server.network.protocol.catalog.PlayClientboundPackets;
import fr.euphyllia.fidorial.server.network.protocol.packet.ClientboundPacket;
import fr.euphyllia.fidorial.server.network.serialization.CodecAwarePacketBuffer;
import net.kyori.adventure.key.Key;

public record ClientboundInitializeBorderPacket(double centerX, double centerZ, double oldSize, double newSize, long lerpTicks, int absoluteMaxSize, int warningBlocks, int warningTicks) implements ClientboundPacket<ClientboundInitializeBorderPacket> {

    public static final NetworkEncoder<CodecAwarePacketBuffer, ClientboundInitializeBorderPacket> CODEC = NetworkEncoder
            .field(PrimitiveCodecs.DOUBLE, ClientboundInitializeBorderPacket::centerX)
            .then(PrimitiveCodecs.DOUBLE, ClientboundInitializeBorderPacket::centerZ)
            .then(PrimitiveCodecs.DOUBLE, ClientboundInitializeBorderPacket::oldSize)
            .then(PrimitiveCodecs.DOUBLE, ClientboundInitializeBorderPacket::newSize)
            .then(PrimitiveCodecs.VAR_LONG, ClientboundInitializeBorderPacket::lerpTicks)
            .then(PrimitiveCodecs.VAR_INT, ClientboundInitializeBorderPacket::absoluteMaxSize)
            .then(PrimitiveCodecs.VAR_INT, ClientboundInitializeBorderPacket::warningBlocks)
            .then(PrimitiveCodecs.VAR_INT, ClientboundInitializeBorderPacket::warningTicks);

    @Override
    public Key name() {
        return PlayClientboundPackets.INITIALIZE_BORDER;
    }

    @Override
    public NetworkEncoder<CodecAwarePacketBuffer, ClientboundInitializeBorderPacket> codec() {
        return CODEC;
    }
}
