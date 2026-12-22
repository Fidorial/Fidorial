package fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.play;

import fr.euphyllia.fidorial.server.codecs.networking.CommonNetworkCodecs.PrimitiveCodecs;
import fr.euphyllia.fidorial.server.codecs.networking.NetworkEncoder;
import fr.euphyllia.fidorial.server.item.data.ItemStackData;
import fr.euphyllia.fidorial.server.network.protocol.catalog.PlayClientboundPackets;
import fr.euphyllia.fidorial.server.network.protocol.packet.ClientboundPacket;
import fr.euphyllia.fidorial.server.network.serialization.CodecAwarePacketBuffer;
import fr.fidorial.item.ItemStack;
import net.kyori.adventure.key.Key;

/// Updates a single slot of a window.
///
/// Format:
///
/// <pre>
///   Window ID   VarInt
///   State ID    VarInt
///   Slot        Short
///   Slot Data   Slot
/// </pre>
///
/// https://minecraft.wiki/w/Java\_Edition\_protocol/Packets#Set\_Container\_Slot
public record ClientboundContainerSetSlotPacket(
        int windowId, int stateId, int slot, ItemStack stack)
        implements ClientboundPacket<ClientboundContainerSetSlotPacket> {

    public static final NetworkEncoder<CodecAwarePacketBuffer, ClientboundContainerSetSlotPacket> CODEC = NetworkEncoder
            .field(PrimitiveCodecs.VAR_INT, ClientboundContainerSetSlotPacket::windowId)
            .then(PrimitiveCodecs.VAR_INT, ClientboundContainerSetSlotPacket::stateId)
            .then(PrimitiveCodecs.SHORT_INT, ClientboundContainerSetSlotPacket::slot)
            .then(ItemStackData.SLOT, ClientboundContainerSetSlotPacket::stack);

    @Override
    public Key name() {
        return PlayClientboundPackets.CONTAINER_SET_SLOT;
    }

    @Override
    public NetworkEncoder<CodecAwarePacketBuffer, ClientboundContainerSetSlotPacket> codec() {
        return CODEC;
    }
}
