package fr.euphyllia.fidorial.server.network.protocol.packet.serverbound.play;

import fr.euphyllia.fidorial.server.codecs.networking.CommonNetworkCodecs.PrimitiveCodecs;
import fr.euphyllia.fidorial.server.codecs.networking.NetworkDecoder;
import fr.euphyllia.fidorial.server.network.protocol.packet.listener.PlayPacketListener;
import fr.euphyllia.fidorial.server.network.serialization.PacketBuffer;
import fr.fidorial.protocol.PacketListener;
import fr.fidorial.protocol.ServerboundPacket;

/// Sent by the client when it closes a window.
///
/// Format:
///
/// <pre>
///   Window ID     VarInt
/// </pre>
///
/// Also sent with Window ID 0 when the client closes its own inventory, even though no
/// `open_screen` was ever sent for it.
///
/// https://minecraft.wiki/w/Java\_Edition\_protocol/Packets#Close\_Container\_2
public record ServerboundContainerClosePacket(int windowId) implements ServerboundPacket {

    public static final NetworkDecoder<PacketBuffer, ServerboundContainerClosePacket> DECODER = NetworkDecoder.composite(
            PrimitiveCodecs.VAR_INT,
            ServerboundContainerClosePacket::new);

    @Override
    public void handle(final PacketListener listener) {
        ((PlayPacketListener) listener).handleContainerClose(this);
    }
}
