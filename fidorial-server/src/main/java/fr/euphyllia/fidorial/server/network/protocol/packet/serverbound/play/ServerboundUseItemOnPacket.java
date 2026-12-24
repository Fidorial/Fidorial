package fr.euphyllia.fidorial.server.network.protocol.packet.serverbound.play;

import fr.euphyllia.fidorial.server.codecs.networking.CommonNetworkCodecs.PrimitiveCodecs;
import fr.euphyllia.fidorial.server.codecs.networking.NetworkDecoder;
import fr.euphyllia.fidorial.server.network.protocol.packet.listener.PlayPacketListener;
import fr.euphyllia.fidorial.server.network.serialization.PacketBuffer;
import fr.fidorial.inventory.EquipmentSlot;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.protocol.PacketListener;
import fr.fidorial.protocol.ServerboundPacket;
import fr.fidorial.world.BlockFace;

public record ServerboundUseItemOnPacket(
        EquipmentSlot hand,
        BlockPosition target,
        BlockFace face,
        float cursorX,
        float cursorY,
        float cursorZ,
        boolean insideBlock,
        int sequence)
        implements ServerboundPacket {

    public static final NetworkDecoder<PacketBuffer, ServerboundUseItemOnPacket> DECODER = NetworkDecoder.composite(
            PrimitiveCodecs.HAND,
            PacketBuffer::readPosition,
            PrimitiveCodecs.enumByOrdinal(BlockFace.class),
            PrimitiveCodecs.FLOAT,
            PrimitiveCodecs.FLOAT,
            PrimitiveCodecs.FLOAT,
            PrimitiveCodecs.BOOL,
            PrimitiveCodecs.BOOL, // world border hit
            PrimitiveCodecs.VAR_INT,
            (hand, target, face, cursorX, cursorY, cursorZ, insideBlock, _, sequence) ->
                    new ServerboundUseItemOnPacket(hand, target, face, cursorX, cursorY, cursorZ, insideBlock, sequence));

    @Override
    public void handle(final PacketListener listener) {
        ((PlayPacketListener) listener).handleUseItemOn(this);
    }
}
