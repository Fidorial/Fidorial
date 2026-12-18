package fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.play;

import fr.euphyllia.fidorial.server.codecs.networking.CommonNetworkCodecs.PrimitiveCodecs;
import fr.euphyllia.fidorial.server.codecs.networking.NetworkEncoder;
import fr.euphyllia.fidorial.server.network.protocol.catalog.PlayClientboundPackets;
import fr.euphyllia.fidorial.server.network.protocol.packet.ClientboundPacket;
import fr.euphyllia.fidorial.server.network.protocol.packet.util.LightData;
import fr.euphyllia.fidorial.server.network.serialization.CodecAwarePacketBuffer;
import fr.euphyllia.fidorial.server.world.ChunkNetworkSerializer;
import fr.euphyllia.fidorial.server.world.chunk.ChunkColumn;
import fr.euphyllia.fidorial.server.world.light.LightChanges;
import net.kyori.adventure.key.Key;

/**
 * The light of the sections of a chunk that changed. Built once, then sent as is to every viewer
 * of the chunk.
 */
public record ClientboundLightUpdatePacket(int chunkX, int chunkZ,
                                           LightData light) implements ClientboundPacket<ClientboundLightUpdatePacket> {

    public static final NetworkEncoder<CodecAwarePacketBuffer, ClientboundLightUpdatePacket> CODEC = NetworkEncoder
            .field(PrimitiveCodecs.VAR_INT, ClientboundLightUpdatePacket::chunkX)
            .then(PrimitiveCodecs.VAR_INT, ClientboundLightUpdatePacket::chunkZ)
            .then(LightData.CODEC, ClientboundLightUpdatePacket::light);

    /**
     * Snapshots the light update of a chunk.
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
        this(column.chunkX(), column.chunkZ(), serializer.lightData(column, hasSkylight, changes));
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
