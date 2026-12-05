package fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.play;

import fr.euphyllia.fidorial.server.codecs.networking.CommonNetworkCodecs.PrimitiveCodecs;
import fr.euphyllia.fidorial.server.codecs.networking.NetworkEncoder;
import fr.euphyllia.fidorial.server.network.protocol.catalog.PlayClientboundPackets;
import fr.euphyllia.fidorial.server.network.protocol.packet.ClientboundPacket;
import fr.euphyllia.fidorial.server.network.protocol.packet.util.ChunkData;
import fr.euphyllia.fidorial.server.network.protocol.packet.util.LightData;
import fr.euphyllia.fidorial.server.network.serialization.CodecAwarePacketBuffer;
import fr.euphyllia.fidorial.server.world.ChunkNetworkSerializer;
import fr.euphyllia.fidorial.server.world.chunk.ChunkColumn;
import net.kyori.adventure.key.Key;

// https://minecraft.wiki/w/Java_Edition_protocol/Packets#Chunk_Data_and_Update_Light
public record ClientboundLevelChunkWithLightPacket(int chunkX, int chunkZ, ChunkData chunk, LightData light)
        implements ClientboundPacket<ClientboundLevelChunkWithLightPacket> {

    public static final NetworkEncoder<CodecAwarePacketBuffer, ClientboundLevelChunkWithLightPacket> CODEC = NetworkEncoder
            .field(PrimitiveCodecs.INT, ClientboundLevelChunkWithLightPacket::chunkX)
            .then(PrimitiveCodecs.INT, ClientboundLevelChunkWithLightPacket::chunkZ)
            .then(ChunkData.CODEC, ClientboundLevelChunkWithLightPacket::chunk)
            .then(LightData.CODEC, ClientboundLevelChunkWithLightPacket::light);

    public ClientboundLevelChunkWithLightPacket(final ChunkNetworkSerializer serializer, final ChunkColumn column, final boolean hasSkylight) {
        this(column.chunkX(), column.chunkZ(), serializer.chunkData(column), serializer.lightData(column, hasSkylight));
    }

    @Override
    public Key name() {
        return PlayClientboundPackets.LEVEL_CHUNK_WITH_LIGHT;
    }

    @Override
    public NetworkEncoder<CodecAwarePacketBuffer, ClientboundLevelChunkWithLightPacket> codec() {
        return CODEC;
    }
}
