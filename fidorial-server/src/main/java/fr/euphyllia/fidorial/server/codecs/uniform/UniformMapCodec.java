package fr.euphyllia.fidorial.server.codecs.uniform;

import com.mojang.serialization.MapCodec;
import fr.euphyllia.fidorial.server.codecs.networking.NetworkCodec;
import fr.euphyllia.fidorial.server.network.serialization.CodecAwarePacketBuffer;
import org.jspecify.annotations.Nullable;

import java.util.function.Function;

/// A field of a record, or a whole record stored among the keys of an enclosing map, in both its data and network form.
///
/// @param data    how the value is stored, among the other keys of a map
/// @param network how the value is sent
public record UniformMapCodec<A extends @Nullable Object>(MapCodec<A> data,
                                                          NetworkCodec<CodecAwarePacketBuffer, A> network) {

    /// A field that is stored but not sent; reading from the network gives `networkValue`.
    public static <A extends @Nullable Object> UniformMapCodec<A> dataOnly(final MapCodec<A> data, final A networkValue) {
        return new UniformMapCodec<>(data, NetworkCodec.unit(networkValue));
    }

    /// A field that is sent but not stored; decoding data gives `dataValue`.
    public static <A extends @Nullable Object> UniformMapCodec<A> networkOnly(final NetworkCodec<? super CodecAwarePacketBuffer, A> network, final A dataValue) {
        return new UniformMapCodec<>(MapCodec.unit(dataValue), network.narrow());
    }

    <O> UniformRecordCodecBuilder<O, A> forGetter(final Function<O, A> getter) {
        return UniformRecordCodecBuilder.of(getter, this);
    }

    public UniformCodec<A> codec() {
        return new UniformCodec<>(data.codec(), network);
    }
}
