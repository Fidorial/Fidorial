package fr.euphyllia.fidorial.server.command.brigadier.packet.registry;

import fr.euphyllia.fidorial.server.codecs.networking.CommonNetworkCodecs.PrimitiveCodecs;
import fr.euphyllia.fidorial.server.codecs.networking.NetworkCodec;
import fr.euphyllia.fidorial.server.network.serialization.PacketBuffer;

import java.util.function.BiFunction;
import java.util.function.Function;

/// Codecs for sending number argument properties as a {@link NumberFlags} byte, then each bound that differs from the limit of its type.
public final class BoundedNumberCodecs {

    private BoundedNumberCodecs() {
    }

    public static <R> NetworkCodec<PacketBuffer, R> ints(final Function<R, Integer> min, final Function<R, Integer> max, final BiFunction<Integer, Integer, R> create) {
        return bounded(PrimitiveCodecs.INT, Integer.MIN_VALUE, Integer.MAX_VALUE, min, max, create);
    }

    public static <R> NetworkCodec<PacketBuffer, R> longs(final Function<R, Long> min, final Function<R, Long> max, final BiFunction<Long, Long, R> create) {
        return bounded(PrimitiveCodecs.LONG, Long.MIN_VALUE, Long.MAX_VALUE, min, max, create);
    }

    public static <R> NetworkCodec<PacketBuffer, R> floats(final Function<R, Float> min, final Function<R, Float> max, final BiFunction<Float, Float, R> create) {
        return bounded(PrimitiveCodecs.FLOAT, -Float.MAX_VALUE, Float.MAX_VALUE, min, max, create);
    }

    public static <R> NetworkCodec<PacketBuffer, R> doubles(final Function<R, Double> min, final Function<R, Double> max, final BiFunction<Double, Double, R> create) {
        return bounded(PrimitiveCodecs.DOUBLE, -Double.MAX_VALUE, Double.MAX_VALUE, min, max, create);
    }

    private static <R, N> NetworkCodec<PacketBuffer, R> bounded(final NetworkCodec<PacketBuffer, N> number,
                                                                final N lowest, final N highest,
                                                                final Function<R, N> min, final Function<R, N> max,
                                                                final BiFunction<N, N, R> create) {
        return NetworkCodec.of(
                buf -> {
                    final byte flags = buf.readByte();
                    final N lower = NumberFlags.hasMin(flags) ? number.read(buf) : lowest;
                    final N upper = NumberFlags.hasMax(flags) ? number.read(buf) : highest;
                    return create.apply(lower, upper);
                },
                (buf, value) -> {
                    final N lower = min.apply(value);
                    final N upper = max.apply(value);
                    final boolean hasMin = !lower.equals(lowest);
                    final boolean hasMax = !upper.equals(highest);
                    buf.writeByte(NumberFlags.create(hasMin, hasMax));
                    if (hasMin) number.write(buf, lower);
                    if (hasMax) number.write(buf, upper);
                });
    }
}
