package fr.euphyllia.fidorial.server.codecs.networking;

import io.netty.handler.codec.DecoderException;
import io.netty.handler.codec.EncoderException;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.BiConsumer;
import java.util.function.Function;
import java.util.function.ObjIntConsumer;
import java.util.function.Predicate;
import java.util.function.ToIntFunction;

/**
 * Reads and writes values of type {@code T} from and to a buffer of type {@code B}.
 */
// NullAway loses the nullness of type arguments through wildcards and lambdas
@SuppressWarnings("NullAway")
public interface NetworkCodec<B, T extends @Nullable Object> extends NetworkEncoder<B, T>, NetworkDecoder<B, T> {

    static <B, T extends @Nullable Object> NetworkCodec<B, T> of(final Function<B, T> reader, final BiConsumer<B, T> writer) {
        return new NetworkCodec<>() {
            @Override
            public T read(final B buf) {
                return reader.apply(buf);
            }

            @Override
            public void write(final B buf, final T value) {
                writer.accept(buf, value);
            }
        };
    }

    /// This codec writes nothing and always reads {@code value}.
    static <B, T extends @Nullable Object> NetworkCodec<B, T> unit(final T value) {
        return of(_ -> value, (_, _) -> {
        });
    }

    /**
     * This codec on a more specific buffer, e.g. a {@code PacketBuffer} codec inside a
     * {@code CodecAwarePacketBuffer} one.
     */
    default <S extends B> NetworkCodec<S, T> narrow() {
        return of(this::read, this::write);
    }

    default <U extends @Nullable Object> NetworkCodec<B, U> xmap(final Function<? super T, ? extends U> to, final Function<? super U, ? extends T> from) {
        return of(buf -> to.apply(read(buf)), (buf, value) -> write(buf, from.apply(value)));
    }

    /// Reads fail when {@code test} rejects the value.
    default NetworkCodec<B, T> validate(final Predicate<? super T> test, final Function<? super T, String> message) {
        return of(buf -> {
            final T value = read(buf);
            if (!test.test(value)) {
                throw new DecoderException(message.apply(value));
            }
            return value;
        }, this::write);
    }

    /**
     * A size followed by the elements.
     */
    default NetworkCodec<B, List<T>> listOf(final ToIntFunction<B> readSize, final ObjIntConsumer<B> writeSize, final int maxSize) {
        return of(
                buf -> {
                    final int size = readSize.applyAsInt(buf);
                    if (size < 0 || size > maxSize) {
                        throw new IllegalArgumentException("list size " + size + " out of range [0, " + maxSize + "]");
                    }
                    final List<T> values = new ArrayList<>(Math.min(size, 256));
                    for (int i = 0; i < size; i++) {
                        values.add(read(buf));
                    }
                    return List.copyOf(values);
                },
                (buf, values) -> {
                    if (values.size() > maxSize) {
                        throw new EncoderException("list size " + values.size() + " above " + maxSize);
                    }
                    writeSize.accept(buf, values.size());
                    for (final T value : values) {
                        write(buf, value);
                    }
                });
    }

    /**
     * A presence flag followed by the value when present.
     */
    default NetworkCodec<B, Optional<T>> optional(final Predicate<B> readPresent, final BiConsumer<B, Boolean> writePresent) {
        return of(
                buf -> readPresent.test(buf) ? Optional.of(read(buf)) : Optional.empty(),
                (buf, value) -> {
                    writePresent.accept(buf, value.isPresent());
                    value.ifPresent(present -> write(buf, present));
                });
    }
}
