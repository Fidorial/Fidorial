package fr.euphyllia.fidorial.server.codecs.networking;

import com.mojang.datafixers.util.Function10;
import com.mojang.datafixers.util.Function11;
import com.mojang.datafixers.util.Function12;
import com.mojang.datafixers.util.Function13;
import com.mojang.datafixers.util.Function14;
import com.mojang.datafixers.util.Function15;
import com.mojang.datafixers.util.Function16;
import com.mojang.datafixers.util.Function3;
import com.mojang.datafixers.util.Function4;
import com.mojang.datafixers.util.Function5;
import com.mojang.datafixers.util.Function6;
import com.mojang.datafixers.util.Function7;
import com.mojang.datafixers.util.Function8;
import com.mojang.datafixers.util.Function9;
import io.netty.handler.codec.DecoderException;
import io.netty.handler.codec.EncoderException;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BiFunction;
import java.util.function.Function;

/// A builder for record [NetworkCodec]s, with one `required` step per component, in wire order, then `build` with
/// the constructor, whose parameters must match the steps:
/// ```
/// NetworkRecordCodec.builder()
///         .required(Entry::priority, PrimitiveCodecs.VAR_INT)
///         .required(Entry::name, StringLikeCodecs.STRING)
///         .build(Entry::new);
/// ```
/// A step may take a name, which is put in front of the read and write errors of its field.
public final class NetworkRecordCodec {

    private NetworkRecordCodec() {
        throw new UnsupportedOperationException("NetworkRecordCodec cannot be instantiated.");
    }

    public static Builder0 builder() {
        return new Builder0();
    }

    private static <B, R, A extends @Nullable Object> List<Field<? super B, R, ?>> with(final List<? extends Field<? super B, R, ?>> fields, final @Nullable String name,
                                                                                         final Function<R, A> getter, final NetworkCodec<? super B, A> codec) {
        final List<Field<? super B, R, ?>> next = new ArrayList<>(fields);
        next.add(new Field<>(name != null ? name : "field " + next.size(), getter, codec));
        return List.copyOf(next);
    }

    private record Field<B, R, A extends @Nullable Object>(String name, Function<R, A> getter, NetworkCodec<? super B, A> codec) {

        A read(final B buf) {
            try {
                return codec.read(buf);
            } catch (final RuntimeException e) {
                throw new DecoderException(name + ": " + e.getMessage(), e);
            }
        }

        void write(final B buf, final R value) {
            try {
                codec.write(buf, getter.apply(value));
            } catch (final RuntimeException e) {
                throw new EncoderException(name + ": " + e.getMessage(), e);
            }
        }
    }

    private record Impl<B, R>(List<? extends Field<? super B, R, ?>> fields, Function<@Nullable Object[], R> constructor) implements NetworkCodec<B, R> {

        @Override
        public R read(final B buf) {
            final @Nullable Object[] values = new Object[fields.size()];
            for (int i = 0; i < values.length; i++) {
                values[i] = fields.get(i).read(buf);
            }
            return constructor.apply(values);
        }

        @Override
        public void write(final B buf, final R value) {
            for (final Field<? super B, R, ?> field : fields) {
                field.write(buf, value);
            }
        }
    }

    private abstract static class Fields<B, R> {

        private final List<Field<? super B, R, ?>> fields;

        Fields(final List<Field<? super B, R, ?>> fields) {
            this.fields = fields;
        }

        final <S extends B, A extends @Nullable Object> List<Field<? super S, R, ?>> with(final @Nullable String name, final Function<R, A> getter, final NetworkCodec<? super S, A> codec) {
            return NetworkRecordCodec.with(fields, name, getter, codec);
        }

        final <S extends B> NetworkCodec<S, R> codec(final Function<@Nullable Object[], R> constructor) {
            return new Impl<>(fields, constructor);
        }
    }

    public static final class Builder0 {

        private Builder0() {
        }

        /// A field, read and written in the order of the steps.
        public <B, R, A extends @Nullable Object> Builder1<B, R, A> required(final Function<R, A> getter, final NetworkCodec<? super B, A> codec) {
            return new Builder1<>(with(List.of(), null, getter, codec));
        }

        /// Like `required`, with `name` in front of its read and write errors.
        public <B, R, A extends @Nullable Object> Builder1<B, R, A> required(final String name, final Function<R, A> getter, final NetworkCodec<? super B, A> codec) {
            return new Builder1<>(with(List.of(), name, getter, codec));
        }
    }

    public static final class Builder1<B, R, A1 extends @Nullable Object> extends Fields<B, R> {

        private Builder1(final List<Field<? super B, R, ?>> fields) {
            super(fields);
        }

        /// A field, read and written in the order of the steps.
        public <S extends B, A extends @Nullable Object> Builder2<S, R, A1, A> required(final Function<R, A> getter, final NetworkCodec<? super S, A> codec) {
            return new Builder2<>(with(null, getter, codec));
        }

        /// Like `required`, with `name` in front of its read and write errors.
        public <S extends B, A extends @Nullable Object> Builder2<S, R, A1, A> required(final String name, final Function<R, A> getter, final NetworkCodec<? super S, A> codec) {
            return new Builder2<>(with(name, getter, codec));
        }

        @SuppressWarnings("unchecked")
        public <S extends B> NetworkCodec<S, R> build(final Function<A1, R> constructor) {
            return codec(values -> constructor.apply((A1) values[0]));
        }
    }

    public static final class Builder2<B, R, A1 extends @Nullable Object, A2 extends @Nullable Object> extends Fields<B, R> {

        private Builder2(final List<Field<? super B, R, ?>> fields) {
            super(fields);
        }

        /// A field, read and written in the order of the steps.
        public <S extends B, A extends @Nullable Object> Builder3<S, R, A1, A2, A> required(final Function<R, A> getter, final NetworkCodec<? super S, A> codec) {
            return new Builder3<>(with(null, getter, codec));
        }

        /// Like `required`, with `name` in front of its read and write errors.
        public <S extends B, A extends @Nullable Object> Builder3<S, R, A1, A2, A> required(final String name, final Function<R, A> getter, final NetworkCodec<? super S, A> codec) {
            return new Builder3<>(with(name, getter, codec));
        }

        @SuppressWarnings("unchecked")
        public <S extends B> NetworkCodec<S, R> build(final BiFunction<A1, A2, R> constructor) {
            return codec(values -> constructor.apply((A1) values[0], (A2) values[1]));
        }
    }

    public static final class Builder3<B, R, A1 extends @Nullable Object, A2 extends @Nullable Object, A3 extends @Nullable Object> extends Fields<B, R> {

        private Builder3(final List<Field<? super B, R, ?>> fields) {
            super(fields);
        }

        /// A field, read and written in the order of the steps.
        public <S extends B, A extends @Nullable Object> Builder4<S, R, A1, A2, A3, A> required(final Function<R, A> getter, final NetworkCodec<? super S, A> codec) {
            return new Builder4<>(with(null, getter, codec));
        }

        /// Like `required`, with `name` in front of its read and write errors.
        public <S extends B, A extends @Nullable Object> Builder4<S, R, A1, A2, A3, A> required(final String name, final Function<R, A> getter, final NetworkCodec<? super S, A> codec) {
            return new Builder4<>(with(name, getter, codec));
        }

        @SuppressWarnings("unchecked")
        public <S extends B> NetworkCodec<S, R> build(final Function3<A1, A2, A3, R> constructor) {
            return codec(values -> constructor.apply((A1) values[0], (A2) values[1], (A3) values[2]));
        }
    }

    public static final class Builder4<B, R, A1 extends @Nullable Object, A2 extends @Nullable Object, A3 extends @Nullable Object, A4 extends @Nullable Object> extends Fields<B, R> {

        private Builder4(final List<Field<? super B, R, ?>> fields) {
            super(fields);
        }

        /// A field, read and written in the order of the steps.
        public <S extends B, A extends @Nullable Object> Builder5<S, R, A1, A2, A3, A4, A> required(final Function<R, A> getter, final NetworkCodec<? super S, A> codec) {
            return new Builder5<>(with(null, getter, codec));
        }

        /// Like `required`, with `name` in front of its read and write errors.
        public <S extends B, A extends @Nullable Object> Builder5<S, R, A1, A2, A3, A4, A> required(final String name, final Function<R, A> getter, final NetworkCodec<? super S, A> codec) {
            return new Builder5<>(with(name, getter, codec));
        }

        @SuppressWarnings("unchecked")
        public <S extends B> NetworkCodec<S, R> build(final Function4<A1, A2, A3, A4, R> constructor) {
            return codec(values -> constructor.apply((A1) values[0], (A2) values[1], (A3) values[2], (A4) values[3]));
        }
    }

    public static final class Builder5<B, R, A1 extends @Nullable Object, A2 extends @Nullable Object, A3 extends @Nullable Object, A4 extends @Nullable Object, A5 extends @Nullable Object> extends Fields<B, R> {

        private Builder5(final List<Field<? super B, R, ?>> fields) {
            super(fields);
        }

        /// A field, read and written in the order of the steps.
        public <S extends B, A extends @Nullable Object> Builder6<S, R, A1, A2, A3, A4, A5, A> required(final Function<R, A> getter, final NetworkCodec<? super S, A> codec) {
            return new Builder6<>(with(null, getter, codec));
        }

        /// Like `required`, with `name` in front of its read and write errors.
        public <S extends B, A extends @Nullable Object> Builder6<S, R, A1, A2, A3, A4, A5, A> required(final String name, final Function<R, A> getter, final NetworkCodec<? super S, A> codec) {
            return new Builder6<>(with(name, getter, codec));
        }

        @SuppressWarnings("unchecked")
        public <S extends B> NetworkCodec<S, R> build(final Function5<A1, A2, A3, A4, A5, R> constructor) {
            return codec(values -> constructor.apply((A1) values[0], (A2) values[1], (A3) values[2], (A4) values[3], (A5) values[4]));
        }
    }

    public static final class Builder6<B, R, A1 extends @Nullable Object, A2 extends @Nullable Object, A3 extends @Nullable Object, A4 extends @Nullable Object, A5 extends @Nullable Object, A6 extends @Nullable Object> extends Fields<B, R> {

        private Builder6(final List<Field<? super B, R, ?>> fields) {
            super(fields);
        }

        /// A field, read and written in the order of the steps.
        public <S extends B, A extends @Nullable Object> Builder7<S, R, A1, A2, A3, A4, A5, A6, A> required(final Function<R, A> getter, final NetworkCodec<? super S, A> codec) {
            return new Builder7<>(with(null, getter, codec));
        }

        /// Like `required`, with `name` in front of its read and write errors.
        public <S extends B, A extends @Nullable Object> Builder7<S, R, A1, A2, A3, A4, A5, A6, A> required(final String name, final Function<R, A> getter, final NetworkCodec<? super S, A> codec) {
            return new Builder7<>(with(name, getter, codec));
        }

        @SuppressWarnings("unchecked")
        public <S extends B> NetworkCodec<S, R> build(final Function6<A1, A2, A3, A4, A5, A6, R> constructor) {
            return codec(values -> constructor.apply((A1) values[0], (A2) values[1], (A3) values[2], (A4) values[3], (A5) values[4], (A6) values[5]));
        }
    }

    public static final class Builder7<B, R, A1 extends @Nullable Object, A2 extends @Nullable Object, A3 extends @Nullable Object, A4 extends @Nullable Object, A5 extends @Nullable Object, A6 extends @Nullable Object, A7 extends @Nullable Object> extends Fields<B, R> {

        private Builder7(final List<Field<? super B, R, ?>> fields) {
            super(fields);
        }

        /// A field, read and written in the order of the steps.
        public <S extends B, A extends @Nullable Object> Builder8<S, R, A1, A2, A3, A4, A5, A6, A7, A> required(final Function<R, A> getter, final NetworkCodec<? super S, A> codec) {
            return new Builder8<>(with(null, getter, codec));
        }

        /// Like `required`, with `name` in front of its read and write errors.
        public <S extends B, A extends @Nullable Object> Builder8<S, R, A1, A2, A3, A4, A5, A6, A7, A> required(final String name, final Function<R, A> getter, final NetworkCodec<? super S, A> codec) {
            return new Builder8<>(with(name, getter, codec));
        }

        @SuppressWarnings("unchecked")
        public <S extends B> NetworkCodec<S, R> build(final Function7<A1, A2, A3, A4, A5, A6, A7, R> constructor) {
            return codec(values -> constructor.apply((A1) values[0], (A2) values[1], (A3) values[2], (A4) values[3], (A5) values[4], (A6) values[5], (A7) values[6]));
        }
    }

    public static final class Builder8<B, R, A1 extends @Nullable Object, A2 extends @Nullable Object, A3 extends @Nullable Object, A4 extends @Nullable Object, A5 extends @Nullable Object, A6 extends @Nullable Object, A7 extends @Nullable Object, A8 extends @Nullable Object> extends Fields<B, R> {

        private Builder8(final List<Field<? super B, R, ?>> fields) {
            super(fields);
        }

        /// A field, read and written in the order of the steps.
        public <S extends B, A extends @Nullable Object> Builder9<S, R, A1, A2, A3, A4, A5, A6, A7, A8, A> required(final Function<R, A> getter, final NetworkCodec<? super S, A> codec) {
            return new Builder9<>(with(null, getter, codec));
        }

        /// Like `required`, with `name` in front of its read and write errors.
        public <S extends B, A extends @Nullable Object> Builder9<S, R, A1, A2, A3, A4, A5, A6, A7, A8, A> required(final String name, final Function<R, A> getter, final NetworkCodec<? super S, A> codec) {
            return new Builder9<>(with(name, getter, codec));
        }

        @SuppressWarnings("unchecked")
        public <S extends B> NetworkCodec<S, R> build(final Function8<A1, A2, A3, A4, A5, A6, A7, A8, R> constructor) {
            return codec(values -> constructor.apply((A1) values[0], (A2) values[1], (A3) values[2], (A4) values[3], (A5) values[4], (A6) values[5], (A7) values[6], (A8) values[7]));
        }
    }

    public static final class Builder9<B, R, A1 extends @Nullable Object, A2 extends @Nullable Object, A3 extends @Nullable Object, A4 extends @Nullable Object, A5 extends @Nullable Object, A6 extends @Nullable Object, A7 extends @Nullable Object, A8 extends @Nullable Object, A9 extends @Nullable Object> extends Fields<B, R> {

        private Builder9(final List<Field<? super B, R, ?>> fields) {
            super(fields);
        }

        /// A field, read and written in the order of the steps.
        public <S extends B, A extends @Nullable Object> Builder10<S, R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A> required(final Function<R, A> getter, final NetworkCodec<? super S, A> codec) {
            return new Builder10<>(with(null, getter, codec));
        }

        /// Like `required`, with `name` in front of its read and write errors.
        public <S extends B, A extends @Nullable Object> Builder10<S, R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A> required(final String name, final Function<R, A> getter, final NetworkCodec<? super S, A> codec) {
            return new Builder10<>(with(name, getter, codec));
        }

        @SuppressWarnings("unchecked")
        public <S extends B> NetworkCodec<S, R> build(final Function9<A1, A2, A3, A4, A5, A6, A7, A8, A9, R> constructor) {
            return codec(values -> constructor.apply((A1) values[0], (A2) values[1], (A3) values[2], (A4) values[3], (A5) values[4], (A6) values[5], (A7) values[6], (A8) values[7], (A9) values[8]));
        }
    }

    public static final class Builder10<B, R, A1 extends @Nullable Object, A2 extends @Nullable Object, A3 extends @Nullable Object, A4 extends @Nullable Object, A5 extends @Nullable Object, A6 extends @Nullable Object, A7 extends @Nullable Object, A8 extends @Nullable Object, A9 extends @Nullable Object, A10 extends @Nullable Object> extends Fields<B, R> {

        private Builder10(final List<Field<? super B, R, ?>> fields) {
            super(fields);
        }

        /// A field, read and written in the order of the steps.
        public <S extends B, A extends @Nullable Object> Builder11<S, R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A> required(final Function<R, A> getter, final NetworkCodec<? super S, A> codec) {
            return new Builder11<>(with(null, getter, codec));
        }

        /// Like `required`, with `name` in front of its read and write errors.
        public <S extends B, A extends @Nullable Object> Builder11<S, R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A> required(final String name, final Function<R, A> getter, final NetworkCodec<? super S, A> codec) {
            return new Builder11<>(with(name, getter, codec));
        }

        @SuppressWarnings("unchecked")
        public <S extends B> NetworkCodec<S, R> build(final Function10<A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, R> constructor) {
            return codec(values -> constructor.apply((A1) values[0], (A2) values[1], (A3) values[2], (A4) values[3], (A5) values[4], (A6) values[5], (A7) values[6], (A8) values[7], (A9) values[8], (A10) values[9]));
        }
    }

    public static final class Builder11<B, R, A1 extends @Nullable Object, A2 extends @Nullable Object, A3 extends @Nullable Object, A4 extends @Nullable Object, A5 extends @Nullable Object, A6 extends @Nullable Object, A7 extends @Nullable Object, A8 extends @Nullable Object, A9 extends @Nullable Object, A10 extends @Nullable Object, A11 extends @Nullable Object> extends Fields<B, R> {

        private Builder11(final List<Field<? super B, R, ?>> fields) {
            super(fields);
        }

        /// A field, read and written in the order of the steps.
        public <S extends B, A extends @Nullable Object> Builder12<S, R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A> required(final Function<R, A> getter, final NetworkCodec<? super S, A> codec) {
            return new Builder12<>(with(null, getter, codec));
        }

        /// Like `required`, with `name` in front of its read and write errors.
        public <S extends B, A extends @Nullable Object> Builder12<S, R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A> required(final String name, final Function<R, A> getter, final NetworkCodec<? super S, A> codec) {
            return new Builder12<>(with(name, getter, codec));
        }

        @SuppressWarnings("unchecked")
        public <S extends B> NetworkCodec<S, R> build(final Function11<A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, R> constructor) {
            return codec(values -> constructor.apply((A1) values[0], (A2) values[1], (A3) values[2], (A4) values[3], (A5) values[4], (A6) values[5], (A7) values[6], (A8) values[7], (A9) values[8], (A10) values[9], (A11) values[10]));
        }
    }

    public static final class Builder12<B, R, A1 extends @Nullable Object, A2 extends @Nullable Object, A3 extends @Nullable Object, A4 extends @Nullable Object, A5 extends @Nullable Object, A6 extends @Nullable Object, A7 extends @Nullable Object, A8 extends @Nullable Object, A9 extends @Nullable Object, A10 extends @Nullable Object, A11 extends @Nullable Object, A12 extends @Nullable Object> extends Fields<B, R> {

        private Builder12(final List<Field<? super B, R, ?>> fields) {
            super(fields);
        }

        /// A field, read and written in the order of the steps.
        public <S extends B, A extends @Nullable Object> Builder13<S, R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A12, A> required(final Function<R, A> getter, final NetworkCodec<? super S, A> codec) {
            return new Builder13<>(with(null, getter, codec));
        }

        /// Like `required`, with `name` in front of its read and write errors.
        public <S extends B, A extends @Nullable Object> Builder13<S, R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A12, A> required(final String name, final Function<R, A> getter, final NetworkCodec<? super S, A> codec) {
            return new Builder13<>(with(name, getter, codec));
        }

        @SuppressWarnings("unchecked")
        public <S extends B> NetworkCodec<S, R> build(final Function12<A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A12, R> constructor) {
            return codec(values -> constructor.apply((A1) values[0], (A2) values[1], (A3) values[2], (A4) values[3], (A5) values[4], (A6) values[5], (A7) values[6], (A8) values[7], (A9) values[8], (A10) values[9], (A11) values[10], (A12) values[11]));
        }
    }

    public static final class Builder13<B, R, A1 extends @Nullable Object, A2 extends @Nullable Object, A3 extends @Nullable Object, A4 extends @Nullable Object, A5 extends @Nullable Object, A6 extends @Nullable Object, A7 extends @Nullable Object, A8 extends @Nullable Object, A9 extends @Nullable Object, A10 extends @Nullable Object, A11 extends @Nullable Object, A12 extends @Nullable Object, A13 extends @Nullable Object> extends Fields<B, R> {

        private Builder13(final List<Field<? super B, R, ?>> fields) {
            super(fields);
        }

        /// A field, read and written in the order of the steps.
        public <S extends B, A extends @Nullable Object> Builder14<S, R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A12, A13, A> required(final Function<R, A> getter, final NetworkCodec<? super S, A> codec) {
            return new Builder14<>(with(null, getter, codec));
        }

        /// Like `required`, with `name` in front of its read and write errors.
        public <S extends B, A extends @Nullable Object> Builder14<S, R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A12, A13, A> required(final String name, final Function<R, A> getter, final NetworkCodec<? super S, A> codec) {
            return new Builder14<>(with(name, getter, codec));
        }

        @SuppressWarnings("unchecked")
        public <S extends B> NetworkCodec<S, R> build(final Function13<A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A12, A13, R> constructor) {
            return codec(values -> constructor.apply((A1) values[0], (A2) values[1], (A3) values[2], (A4) values[3], (A5) values[4], (A6) values[5], (A7) values[6], (A8) values[7], (A9) values[8], (A10) values[9], (A11) values[10], (A12) values[11], (A13) values[12]));
        }
    }

    public static final class Builder14<B, R, A1 extends @Nullable Object, A2 extends @Nullable Object, A3 extends @Nullable Object, A4 extends @Nullable Object, A5 extends @Nullable Object, A6 extends @Nullable Object, A7 extends @Nullable Object, A8 extends @Nullable Object, A9 extends @Nullable Object, A10 extends @Nullable Object, A11 extends @Nullable Object, A12 extends @Nullable Object, A13 extends @Nullable Object, A14 extends @Nullable Object> extends Fields<B, R> {

        private Builder14(final List<Field<? super B, R, ?>> fields) {
            super(fields);
        }

        /// A field, read and written in the order of the steps.
        public <S extends B, A extends @Nullable Object> Builder15<S, R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A12, A13, A14, A> required(final Function<R, A> getter, final NetworkCodec<? super S, A> codec) {
            return new Builder15<>(with(null, getter, codec));
        }

        /// Like `required`, with `name` in front of its read and write errors.
        public <S extends B, A extends @Nullable Object> Builder15<S, R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A12, A13, A14, A> required(final String name, final Function<R, A> getter, final NetworkCodec<? super S, A> codec) {
            return new Builder15<>(with(name, getter, codec));
        }

        @SuppressWarnings("unchecked")
        public <S extends B> NetworkCodec<S, R> build(final Function14<A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A12, A13, A14, R> constructor) {
            return codec(values -> constructor.apply((A1) values[0], (A2) values[1], (A3) values[2], (A4) values[3], (A5) values[4], (A6) values[5], (A7) values[6], (A8) values[7], (A9) values[8], (A10) values[9], (A11) values[10], (A12) values[11], (A13) values[12], (A14) values[13]));
        }
    }

    public static final class Builder15<B, R, A1 extends @Nullable Object, A2 extends @Nullable Object, A3 extends @Nullable Object, A4 extends @Nullable Object, A5 extends @Nullable Object, A6 extends @Nullable Object, A7 extends @Nullable Object, A8 extends @Nullable Object, A9 extends @Nullable Object, A10 extends @Nullable Object, A11 extends @Nullable Object, A12 extends @Nullable Object, A13 extends @Nullable Object, A14 extends @Nullable Object, A15 extends @Nullable Object> extends Fields<B, R> {

        private Builder15(final List<Field<? super B, R, ?>> fields) {
            super(fields);
        }

        /// A field, read and written in the order of the steps.
        public <S extends B, A extends @Nullable Object> Builder16<S, R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A12, A13, A14, A15, A> required(final Function<R, A> getter, final NetworkCodec<? super S, A> codec) {
            return new Builder16<>(with(null, getter, codec));
        }

        /// Like `required`, with `name` in front of its read and write errors.
        public <S extends B, A extends @Nullable Object> Builder16<S, R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A12, A13, A14, A15, A> required(final String name, final Function<R, A> getter, final NetworkCodec<? super S, A> codec) {
            return new Builder16<>(with(name, getter, codec));
        }

        @SuppressWarnings("unchecked")
        public <S extends B> NetworkCodec<S, R> build(final Function15<A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A12, A13, A14, A15, R> constructor) {
            return codec(values -> constructor.apply((A1) values[0], (A2) values[1], (A3) values[2], (A4) values[3], (A5) values[4], (A6) values[5], (A7) values[6], (A8) values[7], (A9) values[8], (A10) values[9], (A11) values[10], (A12) values[11], (A13) values[12], (A14) values[13], (A15) values[14]));
        }
    }

    public static final class Builder16<B, R, A1 extends @Nullable Object, A2 extends @Nullable Object, A3 extends @Nullable Object, A4 extends @Nullable Object, A5 extends @Nullable Object, A6 extends @Nullable Object, A7 extends @Nullable Object, A8 extends @Nullable Object, A9 extends @Nullable Object, A10 extends @Nullable Object, A11 extends @Nullable Object, A12 extends @Nullable Object, A13 extends @Nullable Object, A14 extends @Nullable Object, A15 extends @Nullable Object, A16 extends @Nullable Object> extends Fields<B, R> {

        private Builder16(final List<Field<? super B, R, ?>> fields) {
            super(fields);
        }

        @SuppressWarnings("unchecked")
        public <S extends B> NetworkCodec<S, R> build(final Function16<A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A12, A13, A14, A15, A16, R> constructor) {
            return codec(values -> constructor.apply((A1) values[0], (A2) values[1], (A3) values[2], (A4) values[3], (A5) values[4], (A6) values[5], (A7) values[6], (A8) values[7], (A9) values[8], (A10) values[9], (A11) values[10], (A12) values[11], (A13) values[12], (A14) values[13], (A15) values[14], (A16) values[15]));
        }
    }
}
