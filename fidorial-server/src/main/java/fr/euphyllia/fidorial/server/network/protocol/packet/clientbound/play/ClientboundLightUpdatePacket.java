package fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.play;

import fr.euphyllia.fidorial.server.codecs.networking.NetworkEncoder;
import fr.euphyllia.fidorial.server.network.protocol.catalog.PlayClientboundPackets;
import fr.euphyllia.fidorial.server.network.protocol.packet.ClientboundPacket;
import fr.euphyllia.fidorial.server.network.serialization.CodecAwarePacketBuffer;
import fr.euphyllia.fidorial.server.network.serialization.PacketBuffer;
import fr.euphyllia.fidorial.server.world.ChunkNetworkSerializer;
import fr.euphyllia.fidorial.server.world.chunk.ChunkColumn;
import fr.euphyllia.fidorial.server.world.light.LightChanges;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import net.kyori.adventure.key.Key;

/**
 * The light of the sections of a chunk that changed. Encoded once, then sent as is to every viewer
 * of the chunk.
 */
public final class ClientboundLightUpdatePacket implements ClientboundPacket<ClientboundLightUpdatePacket> {

    public static final NetworkEncoder<CodecAwarePacketBuffer, ClientboundLightUpdatePacket> CODEC = NetworkEncoder.member(ClientboundLightUpdatePacket::encode);

    private final byte[] payload;

    /**
     * Encodes the light update of a chunk.
     *
     * @param serializer  the chunk serializer
     * @param column      the chunk
     * @param hasSkylight whether the dimension has sky light
     * @param changes     the sections whose light changed
     */
    public ClientboundLightUpdatePacket(
            final ChunkNetworkSerializer serializer,
            final ChunkColumn column,
            final boolean hasSkylight,
            final LightChanges changes) {

        final ByteBuf scratch = ByteBufAllocator.DEFAULT.buffer();
        try {
            final PacketBuffer out = new PacketBuffer(scratch);
            out.writeVarInt(column.chunkX());
            out.writeVarInt(column.chunkZ());
            serializer.writeLightData(out, column, hasSkylight, changes);
            this.payload = new byte[scratch.readableBytes()];
            scratch.readBytes(this.payload);
        } finally {
            scratch.release();
        }
    }

    @Override
    public Key name() {
        return PlayClientboundPackets.LIGHT_UPDATE;
    }

    @Override
    public NetworkEncoder<CodecAwarePacketBuffer, ClientboundLightUpdatePacket> codec() {
        return CODEC;
    }

    private void encode(final CodecAwarePacketBuffer buf) {
        buf.writeRawBytes(payload);
    }
}
