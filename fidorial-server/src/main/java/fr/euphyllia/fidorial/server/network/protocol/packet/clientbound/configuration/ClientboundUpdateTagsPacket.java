package fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.configuration;

import fr.euphyllia.fidorial.server.codecs.networking.CommonNetworkCodecs.PrimitiveCodecs;
import fr.euphyllia.fidorial.server.codecs.networking.CommonNetworkCodecs.StringLikeCodecs;
import fr.euphyllia.fidorial.server.codecs.networking.NetworkEncoder;
import fr.euphyllia.fidorial.server.network.protocol.catalog.ConfigurationClientboundPackets;
import fr.euphyllia.fidorial.server.network.protocol.packet.ClientboundPacket;
import fr.euphyllia.fidorial.server.network.serialization.CodecAwarePacketBuffer;
import fr.euphyllia.fidorial.server.network.serialization.PacketBuffer;
import fr.euphyllia.fidorial.server.registry.ServerRegistry;
import it.unimi.dsi.fastutil.ints.IntList;
import net.kyori.adventure.key.Key;

import java.util.Collection;
import java.util.List;

/**
 * The tags of every registry, their members by network ID.
 */
public record ClientboundUpdateTagsPacket(
        Collection<ServerRegistry<?>> registries) implements ClientboundPacket<ClientboundUpdateTagsPacket> {

    private static final NetworkEncoder<PacketBuffer, IntList> IDS = NetworkEncoder.member(ClientboundUpdateTagsPacket::encodeTags);

    private static final NetworkEncoder<PacketBuffer, ServerRegistry<?>> REGISTRY = NetworkEncoder
            .field(StringLikeCodecs.KEY, ServerRegistry<?>::name)
            .then(PrimitiveCodecs.prefixedMap(StringLikeCodecs.KEY, IDS), ServerRegistry<?>::networkTags);

    public static final NetworkEncoder<CodecAwarePacketBuffer, ClientboundUpdateTagsPacket> CODEC = NetworkEncoder
            .field(REGISTRY.listOf(PacketBuffer::writeVarInt).comap(List::copyOf), ClientboundUpdateTagsPacket::registries);

    @Override
    public Key name() {
        return ConfigurationClientboundPackets.UPDATE_TAGS;
    }

    @Override
    public NetworkEncoder<CodecAwarePacketBuffer, ClientboundUpdateTagsPacket> codec() {
        return CODEC;
    }

    private static void encodeTags(final IntList ids, final PacketBuffer buf) {
        buf.writeVarInt(ids.size());
        for (int i = 0; i < ids.size(); i++) {
            buf.writeVarInt(ids.getInt(i));
        }
    }
}
