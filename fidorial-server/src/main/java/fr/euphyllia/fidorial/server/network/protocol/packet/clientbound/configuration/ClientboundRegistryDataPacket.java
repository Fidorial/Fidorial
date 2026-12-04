package fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.configuration;

import fr.euphyllia.fidorial.server.codecs.networking.CommonNetworkCodecs.PrimitiveCodecs;
import fr.euphyllia.fidorial.server.codecs.networking.CommonNetworkCodecs.StringLikeCodecs;
import fr.euphyllia.fidorial.server.codecs.networking.NetworkEncoder;
import fr.euphyllia.fidorial.server.network.protocol.catalog.ConfigurationClientboundPackets;
import fr.euphyllia.fidorial.server.network.protocol.packet.ClientboundPacket;
import fr.euphyllia.fidorial.server.network.serialization.CodecAwarePacketBuffer;
import fr.euphyllia.fidorial.server.network.serialization.PacketBuffer;
import fr.euphyllia.fidorial.server.registry.RegistryEntry;
import net.kyori.adventure.key.Key;

import java.util.List;

public record ClientboundRegistryDataPacket(Key registryId, List<RegistryEntry> entries)
        implements ClientboundPacket<ClientboundRegistryDataPacket> {

    private static final NetworkEncoder<PacketBuffer, RegistryEntry> ENTRY = NetworkEncoder
            .field(StringLikeCodecs.KEY, RegistryEntry::key)
            .then(PrimitiveCodecs.prefixedNullable(PrimitiveCodecs.NBT), RegistryEntry::data);

    public static final NetworkEncoder<CodecAwarePacketBuffer, ClientboundRegistryDataPacket> CODEC = NetworkEncoder
            .field(StringLikeCodecs.KEY, ClientboundRegistryDataPacket::registryId)
            .then(ENTRY.listOf(PacketBuffer::writeVarInt), ClientboundRegistryDataPacket::entries);

    @Override
    public Key name() {
        return ConfigurationClientboundPackets.REGISTRY_DATA;
    }

    @Override
    public NetworkEncoder<CodecAwarePacketBuffer, ClientboundRegistryDataPacket> codec() {
        return CODEC;
    }
}
