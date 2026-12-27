package fr.euphyllia.fidorial.server.network.protocol.packet.serverbound.play;

import fr.euphyllia.fidorial.server.codecs.networking.CommonNetworkCodecs.PrimitiveCodecs;
import fr.euphyllia.fidorial.server.codecs.networking.NetworkDecoder;
import fr.euphyllia.fidorial.server.network.protocol.packet.listener.PlayPacketListener;
import fr.euphyllia.fidorial.server.network.serialization.PacketBuffer;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.protocol.PacketListener;
import fr.fidorial.protocol.ServerboundPacket;
import fr.fidorial.world.BlockFace;

public record ServerboundPlayerActionPacket(int status, BlockPosition position, BlockFace face, int sequence)
        implements ServerboundPacket {

    public static final int START_DESTROY_BLOCK = 0;
    public static final int CHANGE_DESTROY_DIRECTION = 1;
    public static final int ABORT_DESTROY_BLOCK = 2;
    public static final int FINISH_DESTROY_BLOCK = 3;
    public static final int DROP_ALL_ITEMS = 4;
    public static final int DROP_ITEM = 5;
    public static final int RELEASE_USE_ITEM = 6;
    /// Stops using an item without its effect, e.g. pausing while drawing a bow. Since 26.4-pre-1.
    public static final int CANCEL_USE_ITEM = 7;
    public static final int SWAP_ITEM_WITH_OFFHAND = 8;
    public static final int STAB = 9;

    private static final NetworkDecoder<PacketBuffer, BlockPosition> POSITION = PacketBuffer::readPosition;

    public static final NetworkDecoder<PacketBuffer, ServerboundPlayerActionPacket> DECODER = NetworkDecoder.composite(
            PrimitiveCodecs.VAR_INT,
            POSITION,
            PrimitiveCodecs.enumByOrdinal(BlockFace.class),
            PrimitiveCodecs.VAR_INT,
            ServerboundPlayerActionPacket::new);

    @Override
    public void handle(final PacketListener listener) {
        ((PlayPacketListener) listener).handlePlayerAction(this);
    }
}
