package fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.play;

import fr.euphyllia.fidorial.server.codecs.networking.CommonNetworkCodecs.PrimitiveCodecs;
import fr.euphyllia.fidorial.server.codecs.networking.NetworkEncoder;
import fr.euphyllia.fidorial.server.debug.DebugChannel;
import fr.euphyllia.fidorial.server.network.protocol.catalog.PlayClientboundPackets;
import fr.euphyllia.fidorial.server.network.protocol.packet.ClientboundPacket;
import fr.euphyllia.fidorial.server.network.serialization.CodecAwarePacketBuffer;
import fr.euphyllia.fidorial.server.network.serialization.PacketBuffer;
import fr.fidorial.math.BlockPosition;
import net.kyori.adventure.key.Key;
import org.jspecify.annotations.Nullable;

import java.util.function.Function;

public record ClientboundDebugValuePacket<T>(Target target, DebugChannel<T> channel, @Nullable T value) implements ClientboundPacket<ClientboundDebugValuePacket<?>> {

    private static final NetworkEncoder<PacketBuffer, ClientboundDebugValuePacket<?>> VALUE =
            NetworkEncoder.member(ClientboundDebugValuePacket::writeValue);

    public static final NetworkEncoder<CodecAwarePacketBuffer, ClientboundDebugValuePacket<?>> CODEC = NetworkEncoder
            .field(Target.CODEC, ClientboundDebugValuePacket<?>::target)
            .then(DebugChannel.CODEC, ClientboundDebugValuePacket<?>::channel)
            .then(VALUE, Function.identity());

    public sealed interface Target {
        NetworkEncoder<PacketBuffer, Target> CODEC = NetworkEncoder.dispatch((final Target target) -> switch (target) {
            case final Entity _ -> Entity.CODEC;
            case final Chunk _ -> Chunk.CODEC;
            case final Block _ -> Block.CODEC;
        });

        record Entity(int id) implements Target {
            static final NetworkEncoder<PacketBuffer, Entity> CODEC = NetworkEncoder.field(PrimitiveCodecs.VAR_INT, Entity::id);
        }

        record Chunk(int z, int x) implements Target {
            static final NetworkEncoder<PacketBuffer, Chunk> CODEC = NetworkEncoder
                    .field(PrimitiveCodecs.INT, Chunk::z)
                    .then(PrimitiveCodecs.INT, Chunk::x);
        }

        record Block(BlockPosition pos) implements Target {
            static final NetworkEncoder<PacketBuffer, Block> CODEC = NetworkEncoder.field(PrimitiveCodecs.BLOCK_POS, Block::pos);
        }
    }

    public ClientboundDebugValuePacket {
        final DebugChannel.Scope expected = switch (target) {
            case final Target.Entity _ -> DebugChannel.Scope.ENTITY;
            case final Target.Chunk _ -> DebugChannel.Scope.CHUNK;
            case final Target.Block _ -> DebugChannel.Scope.BLOCK;
        };
        if (channel.scope() != expected) {
            throw new IllegalArgumentException(channel.key().key().asString() + " is a " + channel.scope() + " channel, not " + expected);
        }
    }

    public static <T> ClientboundDebugValuePacket<T> entity(final int entityId, final DebugChannel<T> channel, final @Nullable T value) {
        return new ClientboundDebugValuePacket<>(new Target.Entity(entityId), channel, value);
    }

    public static <T> ClientboundDebugValuePacket<T> chunk(final int chunkX, final int chunkZ, final DebugChannel<T> channel, final @Nullable T value) {
        return new ClientboundDebugValuePacket<>(new Target.Chunk(chunkZ, chunkX), channel, value);
    }

    public static <T> ClientboundDebugValuePacket<T> block(final BlockPosition pos, final DebugChannel<T> channel, final @Nullable T value) {
        return new ClientboundDebugValuePacket<>(new Target.Block(pos), channel, value);
    }

    @Override
    public Key name() {
        return switch (target) {
            case final Target.Entity _ -> PlayClientboundPackets.DEBUG_ENTITY_VALUE;
            case final Target.Chunk _ -> PlayClientboundPackets.DEBUG_CHUNK_VALUE;
            case final Target.Block _ -> PlayClientboundPackets.DEBUG_BLOCK_VALUE;
        };
    }

    @Override
    public NetworkEncoder<CodecAwarePacketBuffer, ClientboundDebugValuePacket<?>> codec() {
        return CODEC;
    }

    private void writeValue(final PacketBuffer buf) {
        buf.writeBoolean(value != null);
        if (value != null) {
            channel.valueCodec().write(buf, value);
        }
    }
}
