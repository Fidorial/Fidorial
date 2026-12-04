package fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.play;

import fr.euphyllia.fidorial.server.codecs.networking.CommonNetworkCodecs.PrimitiveCodecs;
import fr.euphyllia.fidorial.server.codecs.networking.NetworkEncoder;
import fr.euphyllia.fidorial.server.network.protocol.catalog.PlayClientboundPackets;
import fr.euphyllia.fidorial.server.network.protocol.packet.ClientboundPacket;
import fr.euphyllia.fidorial.server.network.protocol.packet.util.LightData;
import fr.euphyllia.fidorial.server.network.serialization.CodecAwarePacketBuffer;
import fr.euphyllia.fidorial.server.world.ChunkNetworkSerializer;
import fr.euphyllia.fidorial.server.world.chunk.ChunkColumn;
import net.kyori.adventure.key.Key;

public record ClientboundLightUpdatePacket(int chunkX, int chunkZ, LightData light) implements ClientboundPacket<ClientboundLightUpdatePacket> {

    public static final NetworkEncoder<CodecAwarePacketBuffer, ClientboundLightUpdatePacket> CODEC = NetworkEncoder
            .field(PrimitiveCodecs.VAR_INT, ClientboundLightUpdatePacket::chunkX)
            .then(PrimitiveCodecs.VAR_INT, ClientboundLightUpdatePacket::chunkZ)
            .then(LightData.CODEC, ClientboundLightUpdatePacket::light);

    public ClientboundLightUpdatePacket(final ChunkNetworkSerializer serializer, final ChunkColumn column, final boolean hasSkylight) {
        this(column.chunkX(), column.chunkZ(), serializer.lightData(column, hasSkylight));
    }

    @Override
    public Key name() {
        return PlayClientboundPackets.LIGHT_UPDATE;
    }

    @Override
    public NetworkEncoder<CodecAwarePacketBuffer, ClientboundLightUpdatePacket> codec() {
        return CODEC;
    }
}
