package fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.play;

import fr.euphyllia.fidorial.server.codecs.networking.NetworkEncoder;
import fr.euphyllia.fidorial.server.debug.DebugChannel;
import fr.euphyllia.fidorial.server.network.protocol.catalog.PlayClientboundPackets;
import fr.euphyllia.fidorial.server.network.protocol.packet.ClientboundPacket;
import fr.euphyllia.fidorial.server.network.serialization.CodecAwarePacketBuffer;
import fr.euphyllia.fidorial.server.network.serialization.PacketBuffer;
import net.kyori.adventure.key.Key;

import java.util.Objects;
import java.util.function.Function;

// https://minecraft.wiki/w/Java_Edition_protocol/Packets#Debug_Event
public record ClientboundDebugEventPacket<T>(DebugChannel<T> channel,
                                             T value) implements ClientboundPacket<ClientboundDebugEventPacket<?>> {

    private static final NetworkEncoder<PacketBuffer, ClientboundDebugEventPacket<?>> VALUE =
            NetworkEncoder.member(ClientboundDebugEventPacket::writeValue);

    public static final NetworkEncoder<CodecAwarePacketBuffer, ClientboundDebugEventPacket<?>> CODEC = NetworkEncoder
            .field(DebugChannel.CODEC, ClientboundDebugEventPacket<?>::channel)
            .then(VALUE, Function.identity());

    public ClientboundDebugEventPacket {
        if (channel.scope() != DebugChannel.Scope.EVENT) {
            throw new IllegalArgumentException(channel.key().key().asString() + " is not an event channel");
        }
        Objects.requireNonNull(value, "value");
    }

    @Override
    public Key name() {
        return PlayClientboundPackets.DEBUG_EVENT;
    }

    @Override
    public NetworkEncoder<CodecAwarePacketBuffer, ClientboundDebugEventPacket<?>> codec() {
        return CODEC;
    }

    private void writeValue(final PacketBuffer buf) {
        channel.valueCodec().write(buf, value);
    }
}
