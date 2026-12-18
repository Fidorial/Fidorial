package fr.euphyllia.fidorial.server.network.protocol.packet.util;

import fr.euphyllia.fidorial.server.codecs.networking.CommonNetworkCodecs.PrimitiveCodecs;
import fr.euphyllia.fidorial.server.codecs.networking.NetworkEncoder;
import fr.euphyllia.fidorial.server.codecs.networking.RegistryNetworkCodecs;
import fr.euphyllia.fidorial.server.network.serialization.CodecAwarePacketBuffer;
import fr.euphyllia.fidorial.server.network.serialization.PacketBuffer;
import fr.euphyllia.fidorial.server.world.chunk.Heightmap;
import fr.fidorial.registry.RegistryKey;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.registry.data.BlockEntityType;
import net.kyori.adventure.nbt.CompoundBinaryTag;
import org.jspecify.annotations.Nullable;

import java.util.List;
import java.util.Map;

public record ChunkData(Map<Heightmap, long[]> heightmaps, byte[] sections, List<BlockEntityInfo> blockEntities) {

    private static final NetworkEncoder<PacketBuffer, Heightmap> HEIGHTMAP = PrimitiveCodecs.VAR_INT.comap(Heightmap::networkId);

    public static final NetworkEncoder<CodecAwarePacketBuffer, ChunkData> CODEC = NetworkEncoder
            .field(PrimitiveCodecs.prefixedMap(HEIGHTMAP, PrimitiveCodecs.LONG_ARRAY), ChunkData::heightmaps)
            .then(PrimitiveCodecs.BYTE_ARRAY, ChunkData::sections)
            .then(BlockEntityInfo.CODEC.listOf(PacketBuffer::writeVarInt), ChunkData::blockEntities);

    public record BlockEntityInfo(int packedXz, int y, TypedKey<BlockEntityType> type,
                                  @Nullable CompoundBinaryTag data) {
        static final NetworkEncoder<CodecAwarePacketBuffer, BlockEntityInfo> CODEC = NetworkEncoder
                .field(PrimitiveCodecs.UNSIGNED_BYTE, BlockEntityInfo::packedXz)
                .then(PrimitiveCodecs.SHORT_INT, BlockEntityInfo::y)
                .then(RegistryNetworkCodecs.id(RegistryKey.BLOCK_ENTITY_TYPE), BlockEntityInfo::type)
                .then(PrimitiveCodecs.OPTIONAL_NBT, BlockEntityInfo::data);
    }
}
