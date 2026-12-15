package fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.play;

import fr.euphyllia.fidorial.server.codecs.networking.CommonNetworkCodecs.PrimitiveCodecs;
import fr.euphyllia.fidorial.server.codecs.networking.NetworkEncoder;
import fr.euphyllia.fidorial.server.network.protocol.catalog.PlayClientboundPackets;
import fr.euphyllia.fidorial.server.network.protocol.packet.ClientboundPacket;
import fr.euphyllia.fidorial.server.network.serialization.CodecAwarePacketBuffer;
import net.kyori.adventure.key.Key;

/**
 * Sets how long before a shrinking border reaches the client its screen turns red, in game ticks.
 */
public record ClientboundSetBorderWarningDelayPacket(int warningTicks) implements ClientboundPacket<ClientboundSetBorderWarningDelayPacket> {

    public static final NetworkEncoder<CodecAwarePacketBuffer, ClientboundSetBorderWarningDelayPacket> CODEC = NetworkEncoder
            .field(PrimitiveCodecs.VAR_INT, ClientboundSetBorderWarningDelayPacket::warningTicks);

    @Override
    public Key name() {
        return PlayClientboundPackets.SET_BORDER_WARNING_DELAY;
    }

    @Override
    public NetworkEncoder<CodecAwarePacketBuffer, ClientboundSetBorderWarningDelayPacket> codec() {
        return CODEC;
    }
}
