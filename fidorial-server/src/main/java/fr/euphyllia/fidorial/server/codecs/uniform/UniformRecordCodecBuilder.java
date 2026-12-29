package fr.euphyllia.fidorial.server.codecs.uniform;

import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.datafixers.kinds.K1;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import fr.euphyllia.fidorial.server.codecs.CommonCodecs;
import fr.euphyllia.fidorial.server.codecs.networking.NetworkCodec;
import fr.euphyllia.fidorial.server.network.serialization.CodecAwarePacketBuffer;
import io.netty.handler.codec.DecoderException;

import java.util.function.BiConsumer;
import java.util.function.Function;

/// The [UniformCodec] counterpart of [RecordCodecBuilder], used by [UniformRecordCodec].
final class UniformRecordCodecBuilder<O, F> implements App<UniformRecordCodecBuilder.Mu<O>, F> {

    public static final class Mu<O> implements K1 {
    }

    private final RecordCodecBuilder<O, F> data;
    private final Function<CodecAwarePacketBuffer, F> reader;
    private final BiConsumer<CodecAwarePacketBuffer, O> writer;

    private UniformRecordCodecBuilder(final RecordCodecBuilder<O, F> data, final Function<CodecAwarePacketBuffer, F> reader,
                                      final BiConsumer<CodecAwarePacketBuffer, O> writer) {
        this.data = data;
        this.reader = reader;
        this.writer = writer;
    }

    private static <O> Instance<O> instance() {
        return new Instance<>();
    }

    /// A record whose fields are stored among the keys of an enclosing map, as [UniformCodec#dispatch] needs.
    public static <O> UniformMapCodec<O> mapCodec(final Function<Instance<O>, ? extends App<Mu<O>, O>> builder) {
        final UniformRecordCodecBuilder<O, O> record = unbox(builder.apply(instance()));
        return new UniformMapCodec<>(CommonCodecs.constructing(RecordCodecBuilder.build(record.data)), NetworkCodec.of(
                buf -> {
                    try {
                        return record.reader.apply(buf);
                    } catch (final DecoderException e) {
                        throw e;
                    } catch (final RuntimeException e) {
                        throw new DecoderException("Invalid value: " + e.getMessage(), e);
                    }
                }, record.writer));
    }

    static <O, F> UniformRecordCodecBuilder<O, F> of(final Function<O, F> getter, final UniformMapCodec<F> component) {
        final NetworkCodec<CodecAwarePacketBuffer, F> network = component.network();
        return new UniformRecordCodecBuilder<>(component.data().forGetter(getter), network::read, (buf, value) -> network.write(buf, getter.apply(value)));
    }

    private static <O, F> UniformRecordCodecBuilder<O, F> unbox(final App<Mu<O>, F> box) {
        return (UniformRecordCodecBuilder<O, F>) box;
    }

    public static final class Instance<O> implements Applicative<UniformRecordCodecBuilder.Mu<O>, Instance.Mu<O>> {

        private static final class Mu<O> implements Applicative.Mu {
        }

        private Instance() {
        }

        @Override
        public <A> App<UniformRecordCodecBuilder.Mu<O>, A> point(final A a) {
            return new UniformRecordCodecBuilder<>(RecordCodecBuilder.point(a), _ -> a, (_, _) -> {
            });
        }

        @Override
        public <A, R> Function<App<UniformRecordCodecBuilder.Mu<O>, A>, App<UniformRecordCodecBuilder.Mu<O>, R>> lift1(
                final App<UniformRecordCodecBuilder.Mu<O>, Function<A, R>> function) {
            return argument -> ap(function, argument);
        }

        @Override
        public <A, R> App<UniformRecordCodecBuilder.Mu<O>, R> ap(final App<UniformRecordCodecBuilder.Mu<O>, Function<A, R>> func,
                                                                 final App<UniformRecordCodecBuilder.Mu<O>, A> arg) {
            final UniformRecordCodecBuilder<O, Function<A, R>> function = unbox(func);
            final UniformRecordCodecBuilder<O, A> argument = unbox(arg);
            return new UniformRecordCodecBuilder<>(
                    RecordCodecBuilder.unbox(RecordCodecBuilder.<O>instance().ap(function.data, argument.data)),
                    buf -> {
                        final Function<A, R> applied = function.reader.apply(buf);
                        return applied.apply(argument.reader.apply(buf));
                    },
                    (buf, value) -> {
                        function.writer.accept(buf, value);
                        argument.writer.accept(buf, value);
                    });
        }

        @Override
        public <T, R> App<UniformRecordCodecBuilder.Mu<O>, R> map(final Function<? super T, ? extends R> func, final App<UniformRecordCodecBuilder.Mu<O>, T> ts) {
            final UniformRecordCodecBuilder<O, T> builder = unbox(ts);
            return new UniformRecordCodecBuilder<>(
                    RecordCodecBuilder.unbox(RecordCodecBuilder.<O>instance().map(func, builder.data)),
                    buf -> func.apply(builder.reader.apply(buf)),
                    builder.writer);
        }
    }
}
