package fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.play;

import fr.euphyllia.fidorial.server.codecs.networking.CommonNetworkCodecs.PrimitiveCodecs;
import fr.euphyllia.fidorial.server.codecs.networking.NetworkEncoder;
import fr.euphyllia.fidorial.server.network.protocol.catalog.PlayClientboundPackets;
import fr.euphyllia.fidorial.server.network.protocol.packet.ClientboundPacket;
import fr.euphyllia.fidorial.server.network.serialization.CodecAwarePacketBuffer;
import fr.euphyllia.fidorial.server.network.serialization.PacketBuffer;
import fr.euphyllia.fidorial.server.world.ChunkNetworkSerializer;
import fr.euphyllia.fidorial.server.world.chunk.ChunkColumn;
import io.netty.buffer.ByteBufAllocator;
import net.kyori.adventure.key.Key;

import java.util.ArrayList;
import java.util.List;

public record ClientboundChunksBiomesPacket(
        List<ChunkBiomes> chunks) implements ClientboundPacket<ClientboundChunksBiomesPacket> {

    public static final NetworkEncoder<CodecAwarePacketBuffer, ClientboundChunksBiomesPacket> CODEC = NetworkEncoder
            .field(ChunkBiomes.CODEC.listOf(PacketBuffer::writeVarInt), ClientboundChunksBiomesPacket::chunks);

    public ClientboundChunksBiomesPacket(final ChunkNetworkSerializer serializer, final List<ChunkColumn> columns) {
        this(biomes(serializer, columns));
    }

    private static List<ChunkBiomes> biomes(final ChunkNetworkSerializer serializer, final List<ChunkColumn> columns) {
        final List<ChunkBiomes> chunks = new ArrayList<>(columns.size());
        for (final ChunkColumn column : columns) {
            chunks.add(new ChunkBiomes(column.chunkZ(), column.chunkX(), serializer.buildBiomes(ByteBufAllocator.DEFAULT, column)));
        }
        return chunks;
    }

    @Override
    public Key name() {
        return PlayClientboundPackets.CHUNKS_BIOMES;
    }

    @Override
    public NetworkEncoder<CodecAwarePacketBuffer, ClientboundChunksBiomesPacket> codec() {
        return CODEC;
    }

    public record ChunkBiomes(int chunkZ, int chunkX, byte[] biomes) {
        static final NetworkEncoder<PacketBuffer, ChunkBiomes> CODEC = NetworkEncoder
                .field(PrimitiveCodecs.INT, ChunkBiomes::chunkZ)
                .then(PrimitiveCodecs.INT, ChunkBiomes::chunkX)
                .then(PrimitiveCodecs.BYTE_ARRAY, ChunkBiomes::biomes);
    }
}
