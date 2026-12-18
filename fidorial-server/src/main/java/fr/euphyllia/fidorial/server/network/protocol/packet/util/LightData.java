package fr.euphyllia.fidorial.server.network.protocol.packet.util;

import fr.euphyllia.fidorial.server.codecs.networking.CommonNetworkCodecs.PrimitiveCodecs;
import fr.euphyllia.fidorial.server.codecs.networking.NetworkEncoder;
import fr.euphyllia.fidorial.server.network.serialization.PacketBuffer;

import java.util.List;

public record LightData(long[] skyMask, long[] blockMask, long[] emptySkyMask, long[] emptyBlockMask,
                        List<byte[]> skyLight, List<byte[]> blockLight) {
    public static final NetworkEncoder<PacketBuffer, LightData> CODEC = NetworkEncoder
            .field(PrimitiveCodecs.BIT_SET_WORDS, LightData::skyMask)
            .then(PrimitiveCodecs.BIT_SET_WORDS, LightData::blockMask)
            .then(PrimitiveCodecs.BIT_SET_WORDS, LightData::emptySkyMask)
            .then(PrimitiveCodecs.BIT_SET_WORDS, LightData::emptyBlockMask)
            .then(PrimitiveCodecs.BYTE_ARRAY.listOf(PacketBuffer::writeVarInt), LightData::skyLight)
            .then(PrimitiveCodecs.BYTE_ARRAY.listOf(PacketBuffer::writeVarInt), LightData::blockLight);
}
