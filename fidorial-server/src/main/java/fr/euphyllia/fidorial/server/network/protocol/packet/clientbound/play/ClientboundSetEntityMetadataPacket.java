package fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.play;

import fr.euphyllia.fidorial.server.codecs.networking.CommonNetworkCodecs.PrimitiveCodecs;
import fr.euphyllia.fidorial.server.codecs.networking.NetworkEncoder;
import fr.euphyllia.fidorial.server.network.protocol.catalog.PlayClientboundPackets;
import fr.euphyllia.fidorial.server.network.protocol.packet.ClientboundPacket;
import fr.euphyllia.fidorial.server.network.serialization.CodecAwarePacketBuffer;
import net.kyori.adventure.key.Key;

import java.util.List;
import java.util.function.Function;

// https://minecraft.wiki/w/Java_Edition_protocol/Packets#Set_Entity_Metadata
public record ClientboundSetEntityMetadataPacket(int entityId, List<Entry<?>> metadata) implements ClientboundPacket<ClientboundSetEntityMetadataPacket> {

    private static final int METADATA_END = 0xFF;

    public static final NetworkEncoder<CodecAwarePacketBuffer, ClientboundSetEntityMetadataPacket> CODEC = NetworkEncoder
            .field(PrimitiveCodecs.VAR_INT, ClientboundSetEntityMetadataPacket::entityId)
            .then(Entry.CODEC.listOf((_, _) -> {
            }), ClientboundSetEntityMetadataPacket::metadata)
            .thenConstant(PrimitiveCodecs.UNSIGNED_BYTE, METADATA_END);

    public static ClientboundSetEntityMetadataPacket of(final int entityId, final Entry<?>... entries) {
        return new ClientboundSetEntityMetadataPacket(entityId, List.of(entries));
    }

    @Override
    public Key name() {
        return PlayClientboundPackets.SET_ENTITY_DATA;
    }

    @Override
    public NetworkEncoder<CodecAwarePacketBuffer, ClientboundSetEntityMetadataPacket> codec() {
        return CODEC;
    }

    public record Entry<T>(int index, int typeId, T value, NetworkEncoder<? super CodecAwarePacketBuffer, T> encoder) {
        private static final int TYPE_BYTE = 0;
        private static final int TYPE_VARINT = 1;
        private static final int TYPE_FLOAT = 3;
        private static final int TYPE_BOOLEAN = 8;
        private static final int TYPE_VECTOR3 = 39;

        private static final NetworkEncoder<CodecAwarePacketBuffer, Entry<?>> VALUE = NetworkEncoder.member(Entry::writeValue);

        static final NetworkEncoder<CodecAwarePacketBuffer, Entry<?>> CODEC = NetworkEncoder
                .field(PrimitiveCodecs.UNSIGNED_BYTE, Entry<?>::index)
                .then(PrimitiveCodecs.VAR_INT, Entry<?>::typeId)
                .then(VALUE, Function.identity());

        public static Entry<Integer> ofByte(final int index, final int value) {
            return new Entry<>(index, TYPE_BYTE, value & 0xFF, PrimitiveCodecs.UNSIGNED_BYTE);
        }

        public static Entry<Integer> varInt(final int index, final int value) {
            return new Entry<>(index, TYPE_VARINT, value, PrimitiveCodecs.VAR_INT);
        }

        public static Entry<Float> ofFloat(final int index, final float value) {
            return new Entry<>(index, TYPE_FLOAT, value, PrimitiveCodecs.FLOAT);
        }

        public static Entry<Boolean> ofBoolean(final int index, final boolean value) {
            return new Entry<>(index, TYPE_BOOLEAN, value, PrimitiveCodecs.BOOL);
        }

        public static Entry<float[]> ofVector3(final int index, final float x, final float y, final float z) {
            return new Entry<>(index, TYPE_VECTOR3, new float[]{x, y, z}, (buf, value) -> {
                buf.writeFloat(value[0]);
                buf.writeFloat(value[1]);
                buf.writeFloat(value[2]);
            });
        }

        public static <T> Entry<T> raw(final int index, final int typeId, final NetworkEncoder<? super CodecAwarePacketBuffer, T> encoder, final T value) {
            return new Entry<>(index, typeId, value, encoder);
        }

        private void writeValue(final CodecAwarePacketBuffer buf) {
            encoder.write(buf, value);
        }
    }
}
