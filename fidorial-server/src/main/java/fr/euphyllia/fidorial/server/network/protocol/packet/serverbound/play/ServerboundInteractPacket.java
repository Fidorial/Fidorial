package fr.euphyllia.fidorial.server.network.protocol.packet.serverbound.play;

import fr.euphyllia.fidorial.server.codecs.networking.CommonNetworkCodecs.PrimitiveCodecs;
import fr.euphyllia.fidorial.server.codecs.networking.NetworkDecoder;
import fr.euphyllia.fidorial.server.network.protocol.packet.listener.PlayPacketListener;
import fr.euphyllia.fidorial.server.network.protocol.packet.util.PositionData;
import fr.euphyllia.fidorial.server.network.serialization.PacketBuffer;
import fr.fidorial.inventory.EquipmentSlot;
import fr.fidorial.protocol.PacketListener;
import fr.fidorial.protocol.ServerboundPacket;

/// Sent when the player right-clicks an entity.
///
/// [Interact](https://minecraft.wiki/w/Java_Edition_protocol/Packets#Interact)
///
/// @param entityId the entity being used
/// @param hand     the hand used on the entity
/// @param relativePosition   the hit position relative to the target
/// @param sneaking whether the player was holding the sneak key, which suppresses most interactions
public record ServerboundInteractPacket(
        int entityId, EquipmentSlot hand, PositionData.VelocityVec3D relativePosition, boolean sneaking)
        implements ServerboundPacket {

    public static final NetworkDecoder<PacketBuffer, ServerboundInteractPacket> DECODER = NetworkDecoder.composite(
            PrimitiveCodecs.VAR_INT,
            PrimitiveCodecs.HAND,
            PositionData.VelocityVec3D.CODEC,
            PrimitiveCodecs.BOOL,
            ServerboundInteractPacket::new);

    @Override
    public void handle(final PacketListener listener) {
        ((PlayPacketListener) listener).handleInteract(this);
    }
}
