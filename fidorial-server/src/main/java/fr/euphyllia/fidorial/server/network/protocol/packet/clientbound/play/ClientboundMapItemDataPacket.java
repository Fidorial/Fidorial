package fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.play;

import fr.euphyllia.fidorial.server.codecs.networking.CommonNetworkCodecs.PrimitiveCodecs;
import fr.euphyllia.fidorial.server.codecs.networking.CommonNetworkCodecs.TextCodecs;
import fr.euphyllia.fidorial.server.codecs.networking.NetworkEncoder;
import fr.euphyllia.fidorial.server.map.MapPatch;
import fr.euphyllia.fidorial.server.network.protocol.catalog.PlayClientboundPackets;
import fr.euphyllia.fidorial.server.network.protocol.packet.ClientboundPacket;
import fr.euphyllia.fidorial.server.network.serialization.CodecAwarePacketBuffer;
import fr.euphyllia.fidorial.server.network.serialization.PacketBuffer;
import net.kyori.adventure.key.Key;
import net.kyori.adventure.text.Component;
import org.jspecify.annotations.Nullable;

import java.util.List;

/**
 * Paints a map canvas and replaces its icons.
 *
 * <p><a href="https://minecraft.wiki/w/Java_Edition_protocol/Packets#Map_Data">Map Data</a></p>
 *
 * @param mapId       the map id
 * @param scale       the zoom level, {@code 0}-{@code 4}
 * @param locked      whether the map is locked in a cartography table
 * @param decorations the icons replacing the previous ones, or {@code null} to keep them
 * @param patch       the pixels to paint, or {@code null} to only update the other fields
 */
public record ClientboundMapItemDataPacket(int mapId, int scale, boolean locked,
                                           @Nullable List<Decoration> decorations, @Nullable MapPatch patch)
        implements ClientboundPacket<ClientboundMapItemDataPacket> {

    private static final NetworkEncoder<PacketBuffer, @Nullable MapPatch> PATCH = NetworkEncoder
            .field(PrimitiveCodecs.UNSIGNED_BYTE, MapPatch::width)
            .then(PrimitiveCodecs.UNSIGNED_BYTE, MapPatch::height)
            .then(PrimitiveCodecs.UNSIGNED_BYTE, MapPatch::x)
            .then(PrimitiveCodecs.UNSIGNED_BYTE, MapPatch::y)
            .then(PrimitiveCodecs.BYTE_ARRAY, MapPatch::colors)
            .nullable((buf, present) -> {
                if (!present) {
                    buf.writeByte(0);
                }
            });

    public static final NetworkEncoder<CodecAwarePacketBuffer, ClientboundMapItemDataPacket> CODEC = NetworkEncoder
            .field(PrimitiveCodecs.VAR_INT, ClientboundMapItemDataPacket::mapId)
            .then(PrimitiveCodecs.UNSIGNED_BYTE, ClientboundMapItemDataPacket::scale)
            .then(PrimitiveCodecs.BOOL, ClientboundMapItemDataPacket::locked)
            .then(PrimitiveCodecs.prefixedNullable(Decoration.CODEC.listOf(PacketBuffer::writeVarInt)), ClientboundMapItemDataPacket::decorations)
            .then(PATCH, ClientboundMapItemDataPacket::patch);

    /**
     * Paints pixels, keeping the icons.
     *
     * @param mapId  the map id
     * @param scale  the zoom level
     * @param locked whether the map is locked
     * @param patch  the pixels, or {@code null}
     */
    public ClientboundMapItemDataPacket(final int mapId, final int scale, final boolean locked,
                                        final @Nullable MapPatch patch) {
        this(mapId, scale, locked, null, patch);
    }

    @Override
    public Key name() {
        return PlayClientboundPackets.MAP_ITEM_DATA;
    }

    @Override
    public NetworkEncoder<CodecAwarePacketBuffer, ClientboundMapItemDataPacket> codec() {
        return CODEC;
    }

    /**
     * An icon as the client receives it.
     *
     * @param type     the network id of the {@code minecraft:map_decoration_type}
     * @param x        the column, in half pixels from the center, {@code -128}-{@code 127}
     * @param y        the row, in half pixels from the center, {@code -128}-{@code 127}
     * @param rotation the rotation, {@code 0}-{@code 15}
     * @param label    the label, or {@code null}
     */
    public record Decoration(int type, int x, int y, int rotation, @Nullable Component label) {
        static final NetworkEncoder<PacketBuffer, Decoration> CODEC = NetworkEncoder
                .field(PrimitiveCodecs.VAR_INT, Decoration::type)
                .then(PrimitiveCodecs.UNSIGNED_BYTE, Decoration::x)
                .then(PrimitiveCodecs.UNSIGNED_BYTE, Decoration::y)
                .then(PrimitiveCodecs.UNSIGNED_BYTE, (final Decoration decoration) -> decoration.rotation & 15)
                .then(PrimitiveCodecs.prefixedNullable(TextCodecs.COMPONENT), Decoration::label);
    }
}
