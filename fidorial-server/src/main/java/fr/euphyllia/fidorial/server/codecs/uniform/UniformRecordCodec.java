package fr.euphyllia.fidorial.server.codecs.uniform;

import com.mojang.datafixers.kinds.App;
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
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import fr.euphyllia.fidorial.server.codecs.networking.NetworkCodec;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.BiFunction;
import java.util.function.Function;

/// A builder for [UniformCodec]s of records, with one step per component, in wire order, then `build` with the
/// constructor, whose parameters must match the steps:
/// ```
/// UniformRecordCodec.builder()
///         .required("id", Entry::effect, UniformCodec.reference(RegistryKey.MOB_EFFECT))
///         .optional("duration", Entry::duration, UniformCodec.VAR_INT, DEFAULT_DURATION)
///         .build(Entry::new);
/// ```
/// The data side is a [RecordCodecBuilder]; the network side reads and writes the fields in
/// the order given.
public final class UniformRecordCodec {

    private UniformRecordCodec() {
        throw new UnsupportedOperationException("UniformRecordCodec cannot be instantiated.");
    }

    public static Builder0 builder() {
        return new Builder0();
    }

    private static <R, A> List<Object> with(final List<Object> fields, final Function<R, A> getter, final UniformMapCodec<A> codec) {
        final List<Object> next = new ArrayList<>(fields);
        next.add(codec.forGetter(getter));
        return List.copyOf(next);
    }

    private static <A> UniformMapCodec<A> constant(final A value) {
        return new UniformMapCodec<>(MapCodec.unit(value), NetworkCodec.unit(value));
    }

    private abstract static class Fields<R> {

        private final List<Object> fields;

        Fields(final List<Object> fields) {
            this.fields = fields;
        }

        final <A> List<Object> with(final Function<R, A> getter, final UniformMapCodec<A> codec) {
            return UniformRecordCodec.with(fields, getter, codec);
        }

        @SuppressWarnings("unchecked")
        final <A> App<UniformRecordCodecBuilder.Mu<R>, A> at(final int index) {
            return (App<UniformRecordCodecBuilder.Mu<R>, A>) fields.get(index);
        }
    }

    public static final class Builder0 {

        private Builder0() {
        }

        /// A required field stored under `name`.
        public <R, A> Builder1<R, A> required(final String name, final Function<R, A> getter, final UniformCodec<A> codec) {
            return field(getter, codec.fieldOf(name));
        }

        /// A field left out of the stored form while it equals `defaultValue`, and always sent.
        public <R, A> Builder1<R, A> optional(final String name, final Function<R, A> getter, final UniformCodec<A> codec, final A defaultValue) {
            return field(getter, codec.optionalFieldOf(name, defaultValue));
        }

        /// A field that may be absent; on the network, a presence boolean followed by the value.
        public <R, A> Builder1<R, Optional<A>> optional(final String name, final Function<R, Optional<A>> getter, final UniformCodec<A> codec) {
            return field(getter, codec.optionalFieldOf(name));
        }

        /// Like `optional`, but an invalid stored value also falls back to `defaultValue`.
        public <R, A> Builder1<R, A> lenientOptional(final String name, final Function<R, A> getter, final UniformCodec<A> codec, final A defaultValue) {
            return field(getter, codec.lenientOptionalFieldOf(name, defaultValue));
        }

        /// A component that is neither stored nor sent, and is `value` when read.
        public <R, A> Builder1<R, A> given(final A value) {
            return field(_ -> value, constant(value));
        }

        /// A field given by its map codec, for those the other steps do not cover.
        public <R, A> Builder1<R, A> field(final Function<R, A> getter, final UniformMapCodec<A> codec) {
            return new Builder1<>(with(List.of(), getter, codec));
        }
    }

    public static final class Builder1<R, A1> extends Fields<R> {

        private Builder1(final List<Object> fields) {
            super(fields);
        }

        /// A required field stored under `name`.
        public <A> Builder2<R, A1, A> required(final String name, final Function<R, A> getter, final UniformCodec<A> codec) {
            return field(getter, codec.fieldOf(name));
        }

        /// A field left out of the stored form while it equals `defaultValue`, and always sent.
        public <A> Builder2<R, A1, A> optional(final String name, final Function<R, A> getter, final UniformCodec<A> codec, final A defaultValue) {
            return field(getter, codec.optionalFieldOf(name, defaultValue));
        }

        /// A field that may be absent; on the network, a presence boolean followed by the value.
        public <A> Builder2<R, A1, Optional<A>> optional(final String name, final Function<R, Optional<A>> getter, final UniformCodec<A> codec) {
            return field(getter, codec.optionalFieldOf(name));
        }

        /// Like `optional`, but an invalid stored value also falls back to `defaultValue`.
        public <A> Builder2<R, A1, A> lenientOptional(final String name, final Function<R, A> getter, final UniformCodec<A> codec, final A defaultValue) {
            return field(getter, codec.lenientOptionalFieldOf(name, defaultValue));
        }

        /// A component that is neither stored nor sent, and is `value` when read.
        public <A> Builder2<R, A1, A> given(final A value) {
            return field(_ -> value, constant(value));
        }

        /// A field given by its map codec, for those the other steps do not cover.
        public <A> Builder2<R, A1, A> field(final Function<R, A> getter, final UniformMapCodec<A> codec) {
            return new Builder2<>(with(getter, codec));
        }

        public UniformCodec<R> build(final Function<A1, R> constructor) {
            return buildMap(constructor).codec();
        }

        /// Like `build`, with the fields stored among the keys of an enclosing map.
        public UniformMapCodec<R> buildMap(final Function<A1, R> constructor) {
            return UniformRecordCodecBuilder.mapCodec(instance -> instance.group(this.<A1>at(0)).apply(instance, constructor));
        }
    }

    public static final class Builder2<R, A1, A2> extends Fields<R> {

        private Builder2(final List<Object> fields) {
            super(fields);
        }

        /// A required field stored under `name`.
        public <A> Builder3<R, A1, A2, A> required(final String name, final Function<R, A> getter, final UniformCodec<A> codec) {
            return field(getter, codec.fieldOf(name));
        }

        /// A field left out of the stored form while it equals `defaultValue`, and always sent.
        public <A> Builder3<R, A1, A2, A> optional(final String name, final Function<R, A> getter, final UniformCodec<A> codec, final A defaultValue) {
            return field(getter, codec.optionalFieldOf(name, defaultValue));
        }

        /// A field that may be absent; on the network, a presence boolean followed by the value.
        public <A> Builder3<R, A1, A2, Optional<A>> optional(final String name, final Function<R, Optional<A>> getter, final UniformCodec<A> codec) {
            return field(getter, codec.optionalFieldOf(name));
        }

        /// Like `optional`, but an invalid stored value also falls back to `defaultValue`.
        public <A> Builder3<R, A1, A2, A> lenientOptional(final String name, final Function<R, A> getter, final UniformCodec<A> codec, final A defaultValue) {
            return field(getter, codec.lenientOptionalFieldOf(name, defaultValue));
        }

        /// A component that is neither stored nor sent, and is `value` when read.
        public <A> Builder3<R, A1, A2, A> given(final A value) {
            return field(_ -> value, constant(value));
        }

        /// A field given by its map codec, for those the other steps do not cover.
        public <A> Builder3<R, A1, A2, A> field(final Function<R, A> getter, final UniformMapCodec<A> codec) {
            return new Builder3<>(with(getter, codec));
        }

        public UniformCodec<R> build(final BiFunction<A1, A2, R> constructor) {
            return buildMap(constructor).codec();
        }

        /// Like `build`, with the fields stored among the keys of an enclosing map.
        public UniformMapCodec<R> buildMap(final BiFunction<A1, A2, R> constructor) {
            return UniformRecordCodecBuilder.mapCodec(instance -> instance.group(this.<A1>at(0), this.<A2>at(1)).apply(instance, constructor));
        }
    }

    public static final class Builder3<R, A1, A2, A3> extends Fields<R> {

        private Builder3(final List<Object> fields) {
            super(fields);
        }

        /// A required field stored under `name`.
        public <A> Builder4<R, A1, A2, A3, A> required(final String name, final Function<R, A> getter, final UniformCodec<A> codec) {
            return field(getter, codec.fieldOf(name));
        }

        /// A field left out of the stored form while it equals `defaultValue`, and always sent.
        public <A> Builder4<R, A1, A2, A3, A> optional(final String name, final Function<R, A> getter, final UniformCodec<A> codec, final A defaultValue) {
            return field(getter, codec.optionalFieldOf(name, defaultValue));
        }

        /// A field that may be absent; on the network, a presence boolean followed by the value.
        public <A> Builder4<R, A1, A2, A3, Optional<A>> optional(final String name, final Function<R, Optional<A>> getter, final UniformCodec<A> codec) {
            return field(getter, codec.optionalFieldOf(name));
        }

        /// Like `optional`, but an invalid stored value also falls back to `defaultValue`.
        public <A> Builder4<R, A1, A2, A3, A> lenientOptional(final String name, final Function<R, A> getter, final UniformCodec<A> codec, final A defaultValue) {
            return field(getter, codec.lenientOptionalFieldOf(name, defaultValue));
        }

        /// A component that is neither stored nor sent, and is `value` when read.
        public <A> Builder4<R, A1, A2, A3, A> given(final A value) {
            return field(_ -> value, constant(value));
        }

        /// A field given by its map codec, for those the other steps do not cover.
        public <A> Builder4<R, A1, A2, A3, A> field(final Function<R, A> getter, final UniformMapCodec<A> codec) {
            return new Builder4<>(with(getter, codec));
        }

        public UniformCodec<R> build(final Function3<A1, A2, A3, R> constructor) {
            return buildMap(constructor).codec();
        }

        /// Like `build`, with the fields stored among the keys of an enclosing map.
        public UniformMapCodec<R> buildMap(final Function3<A1, A2, A3, R> constructor) {
            return UniformRecordCodecBuilder.mapCodec(instance -> instance.group(this.<A1>at(0), this.<A2>at(1), this.<A3>at(2)).apply(instance, constructor));
        }
    }

    public static final class Builder4<R, A1, A2, A3, A4> extends Fields<R> {

        private Builder4(final List<Object> fields) {
            super(fields);
        }

        /// A required field stored under `name`.
        public <A> Builder5<R, A1, A2, A3, A4, A> required(final String name, final Function<R, A> getter, final UniformCodec<A> codec) {
            return field(getter, codec.fieldOf(name));
        }

        /// A field left out of the stored form while it equals `defaultValue`, and always sent.
        public <A> Builder5<R, A1, A2, A3, A4, A> optional(final String name, final Function<R, A> getter, final UniformCodec<A> codec, final A defaultValue) {
            return field(getter, codec.optionalFieldOf(name, defaultValue));
        }

        /// A field that may be absent; on the network, a presence boolean followed by the value.
        public <A> Builder5<R, A1, A2, A3, A4, Optional<A>> optional(final String name, final Function<R, Optional<A>> getter, final UniformCodec<A> codec) {
            return field(getter, codec.optionalFieldOf(name));
        }

        /// Like `optional`, but an invalid stored value also falls back to `defaultValue`.
        public <A> Builder5<R, A1, A2, A3, A4, A> lenientOptional(final String name, final Function<R, A> getter, final UniformCodec<A> codec, final A defaultValue) {
            return field(getter, codec.lenientOptionalFieldOf(name, defaultValue));
        }

        /// A component that is neither stored nor sent, and is `value` when read.
        public <A> Builder5<R, A1, A2, A3, A4, A> given(final A value) {
            return field(_ -> value, constant(value));
        }

        /// A field given by its map codec, for those the other steps do not cover.
        public <A> Builder5<R, A1, A2, A3, A4, A> field(final Function<R, A> getter, final UniformMapCodec<A> codec) {
            return new Builder5<>(with(getter, codec));
        }

        public UniformCodec<R> build(final Function4<A1, A2, A3, A4, R> constructor) {
            return buildMap(constructor).codec();
        }

        /// Like `build`, with the fields stored among the keys of an enclosing map.
        public UniformMapCodec<R> buildMap(final Function4<A1, A2, A3, A4, R> constructor) {
            return UniformRecordCodecBuilder.mapCodec(instance -> instance.group(this.<A1>at(0), this.<A2>at(1), this.<A3>at(2), this.<A4>at(3)).apply(instance, constructor));
        }
    }

    public static final class Builder5<R, A1, A2, A3, A4, A5> extends Fields<R> {

        private Builder5(final List<Object> fields) {
            super(fields);
        }

        /// A required field stored under `name`.
        public <A> Builder6<R, A1, A2, A3, A4, A5, A> required(final String name, final Function<R, A> getter, final UniformCodec<A> codec) {
            return field(getter, codec.fieldOf(name));
        }

        /// A field left out of the stored form while it equals `defaultValue`, and always sent.
        public <A> Builder6<R, A1, A2, A3, A4, A5, A> optional(final String name, final Function<R, A> getter, final UniformCodec<A> codec, final A defaultValue) {
            return field(getter, codec.optionalFieldOf(name, defaultValue));
        }

        /// A field that may be absent; on the network, a presence boolean followed by the value.
        public <A> Builder6<R, A1, A2, A3, A4, A5, Optional<A>> optional(final String name, final Function<R, Optional<A>> getter, final UniformCodec<A> codec) {
            return field(getter, codec.optionalFieldOf(name));
        }

        /// Like `optional`, but an invalid stored value also falls back to `defaultValue`.
        public <A> Builder6<R, A1, A2, A3, A4, A5, A> lenientOptional(final String name, final Function<R, A> getter, final UniformCodec<A> codec, final A defaultValue) {
            return field(getter, codec.lenientOptionalFieldOf(name, defaultValue));
        }

        /// A component that is neither stored nor sent, and is `value` when read.
        public <A> Builder6<R, A1, A2, A3, A4, A5, A> given(final A value) {
            return field(_ -> value, constant(value));
        }

        /// A field given by its map codec, for those the other steps do not cover.
        public <A> Builder6<R, A1, A2, A3, A4, A5, A> field(final Function<R, A> getter, final UniformMapCodec<A> codec) {
            return new Builder6<>(with(getter, codec));
        }

        public UniformCodec<R> build(final Function5<A1, A2, A3, A4, A5, R> constructor) {
            return buildMap(constructor).codec();
        }

        /// Like `build`, with the fields stored among the keys of an enclosing map.
        public UniformMapCodec<R> buildMap(final Function5<A1, A2, A3, A4, A5, R> constructor) {
            return UniformRecordCodecBuilder.mapCodec(instance -> instance.group(this.<A1>at(0), this.<A2>at(1), this.<A3>at(2), this.<A4>at(3), this.<A5>at(4)).apply(instance, constructor));
        }
    }

    public static final class Builder6<R, A1, A2, A3, A4, A5, A6> extends Fields<R> {

        private Builder6(final List<Object> fields) {
            super(fields);
        }

        /// A required field stored under `name`.
        public <A> Builder7<R, A1, A2, A3, A4, A5, A6, A> required(final String name, final Function<R, A> getter, final UniformCodec<A> codec) {
            return field(getter, codec.fieldOf(name));
        }

        /// A field left out of the stored form while it equals `defaultValue`, and always sent.
        public <A> Builder7<R, A1, A2, A3, A4, A5, A6, A> optional(final String name, final Function<R, A> getter, final UniformCodec<A> codec, final A defaultValue) {
            return field(getter, codec.optionalFieldOf(name, defaultValue));
        }

        /// A field that may be absent; on the network, a presence boolean followed by the value.
        public <A> Builder7<R, A1, A2, A3, A4, A5, A6, Optional<A>> optional(final String name, final Function<R, Optional<A>> getter, final UniformCodec<A> codec) {
            return field(getter, codec.optionalFieldOf(name));
        }

        /// Like `optional`, but an invalid stored value also falls back to `defaultValue`.
        public <A> Builder7<R, A1, A2, A3, A4, A5, A6, A> lenientOptional(final String name, final Function<R, A> getter, final UniformCodec<A> codec, final A defaultValue) {
            return field(getter, codec.lenientOptionalFieldOf(name, defaultValue));
        }

        /// A component that is neither stored nor sent, and is `value` when read.
        public <A> Builder7<R, A1, A2, A3, A4, A5, A6, A> given(final A value) {
            return field(_ -> value, constant(value));
        }

        /// A field given by its map codec, for those the other steps do not cover.
        public <A> Builder7<R, A1, A2, A3, A4, A5, A6, A> field(final Function<R, A> getter, final UniformMapCodec<A> codec) {
            return new Builder7<>(with(getter, codec));
        }

        public UniformCodec<R> build(final Function6<A1, A2, A3, A4, A5, A6, R> constructor) {
            return buildMap(constructor).codec();
        }

        /// Like `build`, with the fields stored among the keys of an enclosing map.
        public UniformMapCodec<R> buildMap(final Function6<A1, A2, A3, A4, A5, A6, R> constructor) {
            return UniformRecordCodecBuilder.mapCodec(instance -> instance.group(this.<A1>at(0), this.<A2>at(1), this.<A3>at(2), this.<A4>at(3), this.<A5>at(4), this.<A6>at(5)).apply(instance, constructor));
        }
    }

    public static final class Builder7<R, A1, A2, A3, A4, A5, A6, A7> extends Fields<R> {

        private Builder7(final List<Object> fields) {
            super(fields);
        }

        /// A required field stored under `name`.
        public <A> Builder8<R, A1, A2, A3, A4, A5, A6, A7, A> required(final String name, final Function<R, A> getter, final UniformCodec<A> codec) {
            return field(getter, codec.fieldOf(name));
        }

        /// A field left out of the stored form while it equals `defaultValue`, and always sent.
        public <A> Builder8<R, A1, A2, A3, A4, A5, A6, A7, A> optional(final String name, final Function<R, A> getter, final UniformCodec<A> codec, final A defaultValue) {
            return field(getter, codec.optionalFieldOf(name, defaultValue));
        }

        /// A field that may be absent; on the network, a presence boolean followed by the value.
        public <A> Builder8<R, A1, A2, A3, A4, A5, A6, A7, Optional<A>> optional(final String name, final Function<R, Optional<A>> getter, final UniformCodec<A> codec) {
            return field(getter, codec.optionalFieldOf(name));
        }

        /// Like `optional`, but an invalid stored value also falls back to `defaultValue`.
        public <A> Builder8<R, A1, A2, A3, A4, A5, A6, A7, A> lenientOptional(final String name, final Function<R, A> getter, final UniformCodec<A> codec, final A defaultValue) {
            return field(getter, codec.lenientOptionalFieldOf(name, defaultValue));
        }

        /// A component that is neither stored nor sent, and is `value` when read.
        public <A> Builder8<R, A1, A2, A3, A4, A5, A6, A7, A> given(final A value) {
            return field(_ -> value, constant(value));
        }

        /// A field given by its map codec, for those the other steps do not cover.
        public <A> Builder8<R, A1, A2, A3, A4, A5, A6, A7, A> field(final Function<R, A> getter, final UniformMapCodec<A> codec) {
            return new Builder8<>(with(getter, codec));
        }

        public UniformCodec<R> build(final Function7<A1, A2, A3, A4, A5, A6, A7, R> constructor) {
            return buildMap(constructor).codec();
        }

        /// Like `build`, with the fields stored among the keys of an enclosing map.
        public UniformMapCodec<R> buildMap(final Function7<A1, A2, A3, A4, A5, A6, A7, R> constructor) {
            return UniformRecordCodecBuilder.mapCodec(instance -> instance.group(this.<A1>at(0), this.<A2>at(1), this.<A3>at(2), this.<A4>at(3), this.<A5>at(4), this.<A6>at(5), this.<A7>at(6)).apply(instance, constructor));
        }
    }

    public static final class Builder8<R, A1, A2, A3, A4, A5, A6, A7, A8> extends Fields<R> {

        private Builder8(final List<Object> fields) {
            super(fields);
        }

        /// A required field stored under `name`.
        public <A> Builder9<R, A1, A2, A3, A4, A5, A6, A7, A8, A> required(final String name, final Function<R, A> getter, final UniformCodec<A> codec) {
            return field(getter, codec.fieldOf(name));
        }

        /// A field left out of the stored form while it equals `defaultValue`, and always sent.
        public <A> Builder9<R, A1, A2, A3, A4, A5, A6, A7, A8, A> optional(final String name, final Function<R, A> getter, final UniformCodec<A> codec, final A defaultValue) {
            return field(getter, codec.optionalFieldOf(name, defaultValue));
        }

        /// A field that may be absent; on the network, a presence boolean followed by the value.
        public <A> Builder9<R, A1, A2, A3, A4, A5, A6, A7, A8, Optional<A>> optional(final String name, final Function<R, Optional<A>> getter, final UniformCodec<A> codec) {
            return field(getter, codec.optionalFieldOf(name));
        }

        /// Like `optional`, but an invalid stored value also falls back to `defaultValue`.
        public <A> Builder9<R, A1, A2, A3, A4, A5, A6, A7, A8, A> lenientOptional(final String name, final Function<R, A> getter, final UniformCodec<A> codec, final A defaultValue) {
            return field(getter, codec.lenientOptionalFieldOf(name, defaultValue));
        }

        /// A component that is neither stored nor sent, and is `value` when read.
        public <A> Builder9<R, A1, A2, A3, A4, A5, A6, A7, A8, A> given(final A value) {
            return field(_ -> value, constant(value));
        }

        /// A field given by its map codec, for those the other steps do not cover.
        public <A> Builder9<R, A1, A2, A3, A4, A5, A6, A7, A8, A> field(final Function<R, A> getter, final UniformMapCodec<A> codec) {
            return new Builder9<>(with(getter, codec));
        }

        public UniformCodec<R> build(final Function8<A1, A2, A3, A4, A5, A6, A7, A8, R> constructor) {
            return buildMap(constructor).codec();
        }

        /// Like `build`, with the fields stored among the keys of an enclosing map.
        public UniformMapCodec<R> buildMap(final Function8<A1, A2, A3, A4, A5, A6, A7, A8, R> constructor) {
            return UniformRecordCodecBuilder.mapCodec(instance -> instance.group(this.<A1>at(0), this.<A2>at(1), this.<A3>at(2), this.<A4>at(3), this.<A5>at(4), this.<A6>at(5), this.<A7>at(6), this.<A8>at(7)).apply(instance, constructor));
        }
    }

    public static final class Builder9<R, A1, A2, A3, A4, A5, A6, A7, A8, A9> extends Fields<R> {

        private Builder9(final List<Object> fields) {
            super(fields);
        }

        /// A required field stored under `name`.
        public <A> Builder10<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A> required(final String name, final Function<R, A> getter, final UniformCodec<A> codec) {
            return field(getter, codec.fieldOf(name));
        }

        /// A field left out of the stored form while it equals `defaultValue`, and always sent.
        public <A> Builder10<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A> optional(final String name, final Function<R, A> getter, final UniformCodec<A> codec, final A defaultValue) {
            return field(getter, codec.optionalFieldOf(name, defaultValue));
        }

        /// A field that may be absent; on the network, a presence boolean followed by the value.
        public <A> Builder10<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, Optional<A>> optional(final String name, final Function<R, Optional<A>> getter, final UniformCodec<A> codec) {
            return field(getter, codec.optionalFieldOf(name));
        }

        /// Like `optional`, but an invalid stored value also falls back to `defaultValue`.
        public <A> Builder10<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A> lenientOptional(final String name, final Function<R, A> getter, final UniformCodec<A> codec, final A defaultValue) {
            return field(getter, codec.lenientOptionalFieldOf(name, defaultValue));
        }

        /// A component that is neither stored nor sent, and is `value` when read.
        public <A> Builder10<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A> given(final A value) {
            return field(_ -> value, constant(value));
        }

        /// A field given by its map codec, for those the other steps do not cover.
        public <A> Builder10<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A> field(final Function<R, A> getter, final UniformMapCodec<A> codec) {
            return new Builder10<>(with(getter, codec));
        }

        public UniformCodec<R> build(final Function9<A1, A2, A3, A4, A5, A6, A7, A8, A9, R> constructor) {
            return buildMap(constructor).codec();
        }

        /// Like `build`, with the fields stored among the keys of an enclosing map.
        public UniformMapCodec<R> buildMap(final Function9<A1, A2, A3, A4, A5, A6, A7, A8, A9, R> constructor) {
            return UniformRecordCodecBuilder.mapCodec(instance -> instance.group(this.<A1>at(0), this.<A2>at(1), this.<A3>at(2), this.<A4>at(3), this.<A5>at(4), this.<A6>at(5), this.<A7>at(6), this.<A8>at(7), this.<A9>at(8)).apply(instance, constructor));
        }
    }

    public static final class Builder10<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10> extends Fields<R> {

        private Builder10(final List<Object> fields) {
            super(fields);
        }

        /// A required field stored under `name`.
        public <A> Builder11<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A> required(final String name, final Function<R, A> getter, final UniformCodec<A> codec) {
            return field(getter, codec.fieldOf(name));
        }

        /// A field left out of the stored form while it equals `defaultValue`, and always sent.
        public <A> Builder11<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A> optional(final String name, final Function<R, A> getter, final UniformCodec<A> codec, final A defaultValue) {
            return field(getter, codec.optionalFieldOf(name, defaultValue));
        }

        /// A field that may be absent; on the network, a presence boolean followed by the value.
        public <A> Builder11<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, Optional<A>> optional(final String name, final Function<R, Optional<A>> getter, final UniformCodec<A> codec) {
            return field(getter, codec.optionalFieldOf(name));
        }

        /// Like `optional`, but an invalid stored value also falls back to `defaultValue`.
        public <A> Builder11<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A> lenientOptional(final String name, final Function<R, A> getter, final UniformCodec<A> codec, final A defaultValue) {
            return field(getter, codec.lenientOptionalFieldOf(name, defaultValue));
        }

        /// A component that is neither stored nor sent, and is `value` when read.
        public <A> Builder11<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A> given(final A value) {
            return field(_ -> value, constant(value));
        }

        /// A field given by its map codec, for those the other steps do not cover.
        public <A> Builder11<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A> field(final Function<R, A> getter, final UniformMapCodec<A> codec) {
            return new Builder11<>(with(getter, codec));
        }

        public UniformCodec<R> build(final Function10<A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, R> constructor) {
            return buildMap(constructor).codec();
        }

        /// Like `build`, with the fields stored among the keys of an enclosing map.
        public UniformMapCodec<R> buildMap(final Function10<A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, R> constructor) {
            return UniformRecordCodecBuilder.mapCodec(instance -> instance.group(this.<A1>at(0), this.<A2>at(1), this.<A3>at(2), this.<A4>at(3), this.<A5>at(4), this.<A6>at(5), this.<A7>at(6), this.<A8>at(7), this.<A9>at(8), this.<A10>at(9)).apply(instance, constructor));
        }
    }

    public static final class Builder11<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11> extends Fields<R> {

        private Builder11(final List<Object> fields) {
            super(fields);
        }

        /// A required field stored under `name`.
        public <A> Builder12<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A> required(final String name, final Function<R, A> getter, final UniformCodec<A> codec) {
            return field(getter, codec.fieldOf(name));
        }

        /// A field left out of the stored form while it equals `defaultValue`, and always sent.
        public <A> Builder12<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A> optional(final String name, final Function<R, A> getter, final UniformCodec<A> codec, final A defaultValue) {
            return field(getter, codec.optionalFieldOf(name, defaultValue));
        }

        /// A field that may be absent; on the network, a presence boolean followed by the value.
        public <A> Builder12<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, Optional<A>> optional(final String name, final Function<R, Optional<A>> getter, final UniformCodec<A> codec) {
            return field(getter, codec.optionalFieldOf(name));
        }

        /// Like `optional`, but an invalid stored value also falls back to `defaultValue`.
        public <A> Builder12<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A> lenientOptional(final String name, final Function<R, A> getter, final UniformCodec<A> codec, final A defaultValue) {
            return field(getter, codec.lenientOptionalFieldOf(name, defaultValue));
        }

        /// A component that is neither stored nor sent, and is `value` when read.
        public <A> Builder12<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A> given(final A value) {
            return field(_ -> value, constant(value));
        }

        /// A field given by its map codec, for those the other steps do not cover.
        public <A> Builder12<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A> field(final Function<R, A> getter, final UniformMapCodec<A> codec) {
            return new Builder12<>(with(getter, codec));
        }

        public UniformCodec<R> build(final Function11<A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, R> constructor) {
            return buildMap(constructor).codec();
        }

        /// Like `build`, with the fields stored among the keys of an enclosing map.
        public UniformMapCodec<R> buildMap(final Function11<A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, R> constructor) {
            return UniformRecordCodecBuilder.mapCodec(instance -> instance.group(this.<A1>at(0), this.<A2>at(1), this.<A3>at(2), this.<A4>at(3), this.<A5>at(4), this.<A6>at(5), this.<A7>at(6), this.<A8>at(7), this.<A9>at(8), this.<A10>at(9), this.<A11>at(10)).apply(instance, constructor));
        }
    }

    public static final class Builder12<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A12> extends Fields<R> {

        private Builder12(final List<Object> fields) {
            super(fields);
        }

        /// A required field stored under `name`.
        public <A> Builder13<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A12, A> required(final String name, final Function<R, A> getter, final UniformCodec<A> codec) {
            return field(getter, codec.fieldOf(name));
        }

        /// A field left out of the stored form while it equals `defaultValue`, and always sent.
        public <A> Builder13<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A12, A> optional(final String name, final Function<R, A> getter, final UniformCodec<A> codec, final A defaultValue) {
            return field(getter, codec.optionalFieldOf(name, defaultValue));
        }

        /// A field that may be absent; on the network, a presence boolean followed by the value.
        public <A> Builder13<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A12, Optional<A>> optional(final String name, final Function<R, Optional<A>> getter, final UniformCodec<A> codec) {
            return field(getter, codec.optionalFieldOf(name));
        }

        /// Like `optional`, but an invalid stored value also falls back to `defaultValue`.
        public <A> Builder13<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A12, A> lenientOptional(final String name, final Function<R, A> getter, final UniformCodec<A> codec, final A defaultValue) {
            return field(getter, codec.lenientOptionalFieldOf(name, defaultValue));
        }

        /// A component that is neither stored nor sent, and is `value` when read.
        public <A> Builder13<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A12, A> given(final A value) {
            return field(_ -> value, constant(value));
        }

        /// A field given by its map codec, for those the other steps do not cover.
        public <A> Builder13<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A12, A> field(final Function<R, A> getter, final UniformMapCodec<A> codec) {
            return new Builder13<>(with(getter, codec));
        }

        public UniformCodec<R> build(final Function12<A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A12, R> constructor) {
            return buildMap(constructor).codec();
        }

        /// Like `build`, with the fields stored among the keys of an enclosing map.
        public UniformMapCodec<R> buildMap(final Function12<A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A12, R> constructor) {
            return UniformRecordCodecBuilder.mapCodec(instance -> instance.group(this.<A1>at(0), this.<A2>at(1), this.<A3>at(2), this.<A4>at(3), this.<A5>at(4), this.<A6>at(5), this.<A7>at(6), this.<A8>at(7), this.<A9>at(8), this.<A10>at(9), this.<A11>at(10), this.<A12>at(11)).apply(instance, constructor));
        }
    }

    public static final class Builder13<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A12, A13> extends Fields<R> {

        private Builder13(final List<Object> fields) {
            super(fields);
        }

        /// A required field stored under `name`.
        public <A> Builder14<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A12, A13, A> required(final String name, final Function<R, A> getter, final UniformCodec<A> codec) {
            return field(getter, codec.fieldOf(name));
        }

        /// A field left out of the stored form while it equals `defaultValue`, and always sent.
        public <A> Builder14<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A12, A13, A> optional(final String name, final Function<R, A> getter, final UniformCodec<A> codec, final A defaultValue) {
            return field(getter, codec.optionalFieldOf(name, defaultValue));
        }

        /// A field that may be absent; on the network, a presence boolean followed by the value.
        public <A> Builder14<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A12, A13, Optional<A>> optional(final String name, final Function<R, Optional<A>> getter, final UniformCodec<A> codec) {
            return field(getter, codec.optionalFieldOf(name));
        }

        /// Like `optional`, but an invalid stored value also falls back to `defaultValue`.
        public <A> Builder14<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A12, A13, A> lenientOptional(final String name, final Function<R, A> getter, final UniformCodec<A> codec, final A defaultValue) {
            return field(getter, codec.lenientOptionalFieldOf(name, defaultValue));
        }

        /// A component that is neither stored nor sent, and is `value` when read.
        public <A> Builder14<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A12, A13, A> given(final A value) {
            return field(_ -> value, constant(value));
        }

        /// A field given by its map codec, for those the other steps do not cover.
        public <A> Builder14<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A12, A13, A> field(final Function<R, A> getter, final UniformMapCodec<A> codec) {
            return new Builder14<>(with(getter, codec));
        }

        public UniformCodec<R> build(final Function13<A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A12, A13, R> constructor) {
            return buildMap(constructor).codec();
        }

        /// Like `build`, with the fields stored among the keys of an enclosing map.
        public UniformMapCodec<R> buildMap(final Function13<A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A12, A13, R> constructor) {
            return UniformRecordCodecBuilder.mapCodec(instance -> instance.group(this.<A1>at(0), this.<A2>at(1), this.<A3>at(2), this.<A4>at(3), this.<A5>at(4), this.<A6>at(5), this.<A7>at(6), this.<A8>at(7), this.<A9>at(8), this.<A10>at(9), this.<A11>at(10), this.<A12>at(11), this.<A13>at(12)).apply(instance, constructor));
        }
    }

    public static final class Builder14<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A12, A13, A14> extends Fields<R> {

        private Builder14(final List<Object> fields) {
            super(fields);
        }

        /// A required field stored under `name`.
        public <A> Builder15<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A12, A13, A14, A> required(final String name, final Function<R, A> getter, final UniformCodec<A> codec) {
            return field(getter, codec.fieldOf(name));
        }

        /// A field left out of the stored form while it equals `defaultValue`, and always sent.
        public <A> Builder15<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A12, A13, A14, A> optional(final String name, final Function<R, A> getter, final UniformCodec<A> codec, final A defaultValue) {
            return field(getter, codec.optionalFieldOf(name, defaultValue));
        }

        /// A field that may be absent; on the network, a presence boolean followed by the value.
        public <A> Builder15<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A12, A13, A14, Optional<A>> optional(final String name, final Function<R, Optional<A>> getter, final UniformCodec<A> codec) {
            return field(getter, codec.optionalFieldOf(name));
        }

        /// Like `optional`, but an invalid stored value also falls back to `defaultValue`.
        public <A> Builder15<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A12, A13, A14, A> lenientOptional(final String name, final Function<R, A> getter, final UniformCodec<A> codec, final A defaultValue) {
            return field(getter, codec.lenientOptionalFieldOf(name, defaultValue));
        }

        /// A component that is neither stored nor sent, and is `value` when read.
        public <A> Builder15<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A12, A13, A14, A> given(final A value) {
            return field(_ -> value, constant(value));
        }

        /// A field given by its map codec, for those the other steps do not cover.
        public <A> Builder15<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A12, A13, A14, A> field(final Function<R, A> getter, final UniformMapCodec<A> codec) {
            return new Builder15<>(with(getter, codec));
        }

        public UniformCodec<R> build(final Function14<A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A12, A13, A14, R> constructor) {
            return buildMap(constructor).codec();
        }

        /// Like `build`, with the fields stored among the keys of an enclosing map.
        public UniformMapCodec<R> buildMap(final Function14<A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A12, A13, A14, R> constructor) {
            return UniformRecordCodecBuilder.mapCodec(instance -> instance.group(this.<A1>at(0), this.<A2>at(1), this.<A3>at(2), this.<A4>at(3), this.<A5>at(4), this.<A6>at(5), this.<A7>at(6), this.<A8>at(7), this.<A9>at(8), this.<A10>at(9), this.<A11>at(10), this.<A12>at(11), this.<A13>at(12), this.<A14>at(13)).apply(instance, constructor));
        }
    }

    public static final class Builder15<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A12, A13, A14, A15> extends Fields<R> {

        private Builder15(final List<Object> fields) {
            super(fields);
        }

        /// A required field stored under `name`.
        public <A> Builder16<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A12, A13, A14, A15, A> required(final String name, final Function<R, A> getter, final UniformCodec<A> codec) {
            return field(getter, codec.fieldOf(name));
        }

        /// A field left out of the stored form while it equals `defaultValue`, and always sent.
        public <A> Builder16<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A12, A13, A14, A15, A> optional(final String name, final Function<R, A> getter, final UniformCodec<A> codec, final A defaultValue) {
            return field(getter, codec.optionalFieldOf(name, defaultValue));
        }

        /// A field that may be absent; on the network, a presence boolean followed by the value.
        public <A> Builder16<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A12, A13, A14, A15, Optional<A>> optional(final String name, final Function<R, Optional<A>> getter, final UniformCodec<A> codec) {
            return field(getter, codec.optionalFieldOf(name));
        }

        /// Like `optional`, but an invalid stored value also falls back to `defaultValue`.
        public <A> Builder16<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A12, A13, A14, A15, A> lenientOptional(final String name, final Function<R, A> getter, final UniformCodec<A> codec, final A defaultValue) {
            return field(getter, codec.lenientOptionalFieldOf(name, defaultValue));
        }

        /// A component that is neither stored nor sent, and is `value` when read.
        public <A> Builder16<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A12, A13, A14, A15, A> given(final A value) {
            return field(_ -> value, constant(value));
        }

        /// A field given by its map codec, for those the other steps do not cover.
        public <A> Builder16<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A12, A13, A14, A15, A> field(final Function<R, A> getter, final UniformMapCodec<A> codec) {
            return new Builder16<>(with(getter, codec));
        }

        public UniformCodec<R> build(final Function15<A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A12, A13, A14, A15, R> constructor) {
            return buildMap(constructor).codec();
        }

        /// Like `build`, with the fields stored among the keys of an enclosing map.
        public UniformMapCodec<R> buildMap(final Function15<A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A12, A13, A14, A15, R> constructor) {
            return UniformRecordCodecBuilder.mapCodec(instance -> instance.group(this.<A1>at(0), this.<A2>at(1), this.<A3>at(2), this.<A4>at(3), this.<A5>at(4), this.<A6>at(5), this.<A7>at(6), this.<A8>at(7), this.<A9>at(8), this.<A10>at(9), this.<A11>at(10), this.<A12>at(11), this.<A13>at(12), this.<A14>at(13), this.<A15>at(14)).apply(instance, constructor));
        }
    }

    public static final class Builder16<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A12, A13, A14, A15, A16> extends Fields<R> {

        private Builder16(final List<Object> fields) {
            super(fields);
        }

        public UniformCodec<R> build(final Function16<A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A12, A13, A14, A15, A16, R> constructor) {
            return buildMap(constructor).codec();
        }

        /// Like `build`, with the fields stored among the keys of an enclosing map.
        public UniformMapCodec<R> buildMap(final Function16<A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A12, A13, A14, A15, A16, R> constructor) {
            return UniformRecordCodecBuilder.mapCodec(instance -> instance.group(this.<A1>at(0), this.<A2>at(1), this.<A3>at(2), this.<A4>at(3), this.<A5>at(4), this.<A6>at(5), this.<A7>at(6), this.<A8>at(7), this.<A9>at(8), this.<A10>at(9), this.<A11>at(10), this.<A12>at(11), this.<A13>at(12), this.<A14>at(13), this.<A15>at(14), this.<A16>at(15)).apply(instance, constructor));
        }
    }
}
