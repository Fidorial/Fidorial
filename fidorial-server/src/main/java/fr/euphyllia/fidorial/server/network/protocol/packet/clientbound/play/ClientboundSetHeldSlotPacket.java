package fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.play;

import fr.euphyllia.fidorial.server.codecs.networking.CommonNetworkCodecs.PrimitiveCodecs;
import fr.euphyllia.fidorial.server.codecs.networking.NetworkEncoder;
import fr.euphyllia.fidorial.server.network.protocol.catalog.PlayClientboundPackets;
import fr.euphyllia.fidorial.server.network.protocol.packet.ClientboundPacket;
import fr.euphyllia.fidorial.server.network.serialization.CodecAwarePacketBuffer;
import net.kyori.adventure.key.Key;

/// Selects a hotbar slot on the client.
///
/// [Set Held Item](https://minecraft.wiki/w/Java_Edition_protocol/Packets#Set_Held_Item_(clientbound))
///
/// @param slot the hotbar slot, `0`-`8`
public record ClientboundSetHeldSlotPacket(int slot) implements ClientboundPacket<ClientboundSetHeldSlotPacket> {

    public static final NetworkEncoder<CodecAwarePacketBuffer, ClientboundSetHeldSlotPacket> CODEC =
            NetworkEncoder.field(PrimitiveCodecs.VAR_INT, ClientboundSetHeldSlotPacket::slot);

    @Override
    public Key name() {
        return PlayClientboundPackets.SET_HELD_SLOT;
    }

    @Override
    public NetworkEncoder<CodecAwarePacketBuffer, ClientboundSetHeldSlotPacket> codec() {
        return CODEC;
    }
}
