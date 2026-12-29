package fr.euphyllia.fidorial.server.codecs;

import com.google.common.base.Preconditions;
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
import com.mojang.datafixers.util.Unit;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import org.jspecify.annotations.Nullable;

import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.stream.Gatherers;
import java.util.stream.IntStream;

/// A builder for record codecs, with one step per component, in component order, then `build` with the
/// constructor, whose parameters must match the steps:
/// ```
/// RecordCodec.builder()
///         .nullable("exit", GatewayConfig::exit, CommonCodecs.BLOCK_POSITION)
///         .required("exact", GatewayConfig::exact, Codec.BOOL)
///         .buildMap(GatewayConfig::new);
/// ```
/// Past 16 steps, `build` takes the record class and calls its canonical constructor. The fields are grouped with
/// a [RecordCodecBuilder].
public final class RecordCodec {

    private RecordCodec() {
        throw new UnsupportedOperationException("RecordCodec cannot be instantiated.");
    }

    public static Builder0 builder() {
        return new Builder0(new Settings(null, false));
    }

    /// A builder whose `defaulted` steps take their default from `defaults`.
    ///
    /// @param writeDefaults whether values equal to their default are written
    public static Builder0 builder(final Record defaults, final boolean writeDefaults) {
        return new Builder0(new Settings(defaults, writeDefaults));
    }

    private static <R> List<Field<R>> with(final List<Field<R>> fields, final Field<R> field) {
        final List<Field<R>> next = new ArrayList<>(fields);
        next.add(field);
        return List.copyOf(next);
    }

    /// @param nullable whether the field holds an [Optional] that the constructor gets as a nullable value
    private record Field<R>(RecordCodecBuilder<R, ?> codec, boolean nullable) {

        static <R, A> Field<R> of(final Function<R, A> getter, final MapCodec<A> codec) {
            return new Field<>(codec.forGetter(getter), false);
        }

        static <R, A> Field<R> nullable(final Function<R, @Nullable A> getter, final MapCodec<Optional<A>> codec) {
            return new Field<>(codec.forGetter(record -> Optional.ofNullable(getter.apply(record))), true);
        }

        @Nullable Object argument(final Object value) {
            return nullable ? ((Optional<?>) value).orElse(null) : value;
        }
    }

    private record Settings(@Nullable Record defaults, boolean writeDefaults) {

        <A> MapCodec<A> required(final String name, final Codec<A> codec) {
            return CommonCodecs.named(name, codec.fieldOf(name));
        }

        <A> MapCodec<A> optional(final String name, final Codec<A> codec, final A defaultValue, final boolean lenient) {
            if (writeDefaults) {
                return CommonCodecs.named(name, (lenient ? codec.lenientOptionalFieldOf(name) : codec.optionalFieldOf(name))
                        .xmap(value -> value.orElse(defaultValue), Optional::of));
            }
            return CommonCodecs.named(name, lenient ? codec.lenientOptionalFieldOf(name, defaultValue) : codec.optionalFieldOf(name, defaultValue));
        }

        <A> MapCodec<Optional<A>> optional(final String name, final Codec<A> codec) {
            return CommonCodecs.named(name, codec.optionalFieldOf(name));
        }

        @SuppressWarnings("unchecked")
        <R, A> MapCodec<Optional<A>> nullableInline(final String name, final Codec<Optional<A>> codec, final Function<R, @Nullable A> getter) {
            final Record source = defaults;
            final Optional<A> fallback = source == null ? Optional.empty() : Optional.ofNullable(getter.apply((R) source));
            return optional(name, codec, fallback, false);
        }

        @SuppressWarnings("unchecked")
        <R, A> A defaultOf(final String name, final Function<R, A> getter) {
            final Record source = defaults;
            if (source == null) {
                throw new IllegalStateException(name + " has no default; pass one or use RecordCodec.builder(defaults, ...)");
            }
            final A fallback = getter.apply((R) source);
            if (fallback == null) {
                throw new IllegalStateException(name + " has a null default; use nullable() or optional()");
            }
            return fallback;
        }
    }

    private abstract static class Fields<R> {

        final Settings settings;
        private final List<Field<R>> fields;

        Fields(final Settings settings, final List<Field<R>> fields) {
            this.settings = settings;
            this.fields = fields;
        }

        final List<Field<R>> with(final Field<R> field) {
            return RecordCodec.with(fields, field);
        }

        @SuppressWarnings("unchecked")
        final RecordCodecBuilder<R, Object> at(final int index) {
            return (RecordCodecBuilder<R, Object>) fields.get(index).codec();
        }

        @SuppressWarnings("unchecked")
        final <A> @Nullable A argument(final int index, final Object value) {
            return (A) fields.get(index).argument(value);
        }

        final int size() {
            return fields.size();
        }

        final MapCodec<R> create(final Function<RecordCodecBuilder.Instance<R>, ? extends App<RecordCodecBuilder.Mu<R>, R>> builder) {
            return CommonCodecs.constructing(RecordCodecBuilder.mapCodec(builder));
        }
    }

    public static final class Builder0 {

        private final Settings settings;

        private Builder0(final Settings settings) {
            this.settings = settings;
        }

        /// Writes values even when they equal their default.
        public Builder0 writeDefaults() {
            return new Builder0(new Settings(settings.defaults(), true));
        }

        /// A required field stored under `name`.
        public <R, A> Builder1<R, A> required(final String name, final Function<R, A> getter, final Codec<A> codec) {
            return field(getter, settings.required(name, codec));
        }

        /// A field left out while it equals `defaultValue`, unless the builder writes defaults.
        public <R, A> Builder1<R, A> optional(final String name, final Function<R, A> getter, final Codec<A> codec, final A defaultValue) {
            return field(getter, settings.optional(name, codec, defaultValue, false));
        }

        /// A field that may be absent.
        public <R, A> Builder1<R, Optional<A>> optional(final String name, final Function<R, Optional<A>> getter, final Codec<A> codec) {
            return field(getter, settings.optional(name, codec));
        }

        /// Like `optional`, but an invalid value also falls back to `defaultValue`.
        public <R, A> Builder1<R, A> lenientOptional(final String name, final Function<R, A> getter, final Codec<A> codec, final A defaultValue) {
            return field(getter, settings.optional(name, codec, defaultValue, true));
        }

        /// Like `optional`, with the default taken from the record given to [RecordCodec#builder(Record, boolean)].
        public <R, A> Builder1<R, A> defaulted(final String name, final Function<R, A> getter, final Codec<A> codec) {
            return field(getter, settings.optional(name, codec, settings.defaultOf(name, getter), false));
        }

        /// A field that may be absent, read as `null`.
        public <R, A> Builder1<R, @Nullable A> nullable(final String name, final Function<R, @Nullable A> getter, final Codec<A> codec) {
            return nullableField(getter, settings.optional(name, codec));
        }

        /// A nullable field whose codec stores absence itself, such as an empty string.
        public <R, A> Builder1<R, @Nullable A> nullableInline(final String name, final Function<R, @Nullable A> getter, final Codec<Optional<A>> codec) {
            return nullableField(getter, settings.nullableInline(name, codec, getter));
        }

        /// A component that is not stored, and is `value` when read.
        public <R, A> Builder1<R, A> given(final A value) {
            return field(_ -> value, MapCodec.unit(value));
        }

        /// A field given by its map codec, for those the other steps do not cover.
        public <R, A> Builder1<R, A> field(final Function<R, A> getter, final MapCodec<A> codec) {
            return new Builder1<>(settings, with(List.of(), Field.of(getter, codec)));
        }

        private <R, A> Builder1<R, @Nullable A> nullableField(final Function<R, @Nullable A> getter, final MapCodec<Optional<A>> codec) {
            return new Builder1<>(settings, with(List.of(), Field.nullable(getter, codec)));
        }
    }

    public static final class Builder1<R, A1> extends Fields<R> {

        private Builder1(final Settings settings, final List<Field<R>> fields) {
            super(settings, fields);
        }

        /// A required field stored under `name`.
        public <A> Builder2<R, A1, A> required(final String name, final Function<R, A> getter, final Codec<A> codec) {
            return field(getter, settings.required(name, codec));
        }

        /// A field left out while it equals `defaultValue`, unless the builder writes defaults.
        public <A> Builder2<R, A1, A> optional(final String name, final Function<R, A> getter, final Codec<A> codec, final A defaultValue) {
            return field(getter, settings.optional(name, codec, defaultValue, false));
        }

        /// A field that may be absent.
        public <A> Builder2<R, A1, Optional<A>> optional(final String name, final Function<R, Optional<A>> getter, final Codec<A> codec) {
            return field(getter, settings.optional(name, codec));
        }

        /// Like `optional`, but an invalid value also falls back to `defaultValue`.
        public <A> Builder2<R, A1, A> lenientOptional(final String name, final Function<R, A> getter, final Codec<A> codec, final A defaultValue) {
            return field(getter, settings.optional(name, codec, defaultValue, true));
        }

        /// Like `optional`, with the default taken from the record given to [RecordCodec#builder(Record, boolean)].
        public <A> Builder2<R, A1, A> defaulted(final String name, final Function<R, A> getter, final Codec<A> codec) {
            return field(getter, settings.optional(name, codec, settings.defaultOf(name, getter), false));
        }

        /// A field that may be absent, read as `null`.
        public <A> Builder2<R, A1, @Nullable A> nullable(final String name, final Function<R, @Nullable A> getter, final Codec<A> codec) {
            return nullableField(getter, settings.optional(name, codec));
        }

        /// A nullable field whose codec stores absence itself, such as an empty string.
        public <A> Builder2<R, A1, @Nullable A> nullableInline(final String name, final Function<R, @Nullable A> getter, final Codec<Optional<A>> codec) {
            return nullableField(getter, settings.nullableInline(name, codec, getter));
        }

        /// A component that is not stored, and is `value` when read.
        public <A> Builder2<R, A1, A> given(final A value) {
            return field(_ -> value, MapCodec.unit(value));
        }

        /// A field given by its map codec, for those the other steps do not cover.
        public <A> Builder2<R, A1, A> field(final Function<R, A> getter, final MapCodec<A> codec) {
            return new Builder2<>(settings, with(Field.of(getter, codec)));
        }

        private <A> Builder2<R, A1, @Nullable A> nullableField(final Function<R, @Nullable A> getter, final MapCodec<Optional<A>> codec) {
            return new Builder2<>(settings, with(Field.nullable(getter, codec)));
        }

        public Codec<R> build(final Function<A1, R> constructor) {
            return buildMap(constructor).codec();
        }

        /// Like `build`, with the fields stored among the keys of an enclosing map.
        public MapCodec<R> buildMap(final Function<A1, R> constructor) {
            return create(instance -> instance.group(at(0)).apply(instance, (a1) -> constructor.apply(this.<A1>argument(0, a1))));
        }
    }

    public static final class Builder2<R, A1, A2> extends Fields<R> {

        private Builder2(final Settings settings, final List<Field<R>> fields) {
            super(settings, fields);
        }

        /// A required field stored under `name`.
        public <A> Builder3<R, A1, A2, A> required(final String name, final Function<R, A> getter, final Codec<A> codec) {
            return field(getter, settings.required(name, codec));
        }

        /// A field left out while it equals `defaultValue`, unless the builder writes defaults.
        public <A> Builder3<R, A1, A2, A> optional(final String name, final Function<R, A> getter, final Codec<A> codec, final A defaultValue) {
            return field(getter, settings.optional(name, codec, defaultValue, false));
        }

        /// A field that may be absent.
        public <A> Builder3<R, A1, A2, Optional<A>> optional(final String name, final Function<R, Optional<A>> getter, final Codec<A> codec) {
            return field(getter, settings.optional(name, codec));
        }

        /// Like `optional`, but an invalid value also falls back to `defaultValue`.
        public <A> Builder3<R, A1, A2, A> lenientOptional(final String name, final Function<R, A> getter, final Codec<A> codec, final A defaultValue) {
            return field(getter, settings.optional(name, codec, defaultValue, true));
        }

        /// Like `optional`, with the default taken from the record given to [RecordCodec#builder(Record, boolean)].
        public <A> Builder3<R, A1, A2, A> defaulted(final String name, final Function<R, A> getter, final Codec<A> codec) {
            return field(getter, settings.optional(name, codec, settings.defaultOf(name, getter), false));
        }

        /// A field that may be absent, read as `null`.
        public <A> Builder3<R, A1, A2, @Nullable A> nullable(final String name, final Function<R, @Nullable A> getter, final Codec<A> codec) {
            return nullableField(getter, settings.optional(name, codec));
        }

        /// A nullable field whose codec stores absence itself, such as an empty string.
        public <A> Builder3<R, A1, A2, @Nullable A> nullableInline(final String name, final Function<R, @Nullable A> getter, final Codec<Optional<A>> codec) {
            return nullableField(getter, settings.nullableInline(name, codec, getter));
        }

        /// A component that is not stored, and is `value` when read.
        public <A> Builder3<R, A1, A2, A> given(final A value) {
            return field(_ -> value, MapCodec.unit(value));
        }

        /// A field given by its map codec, for those the other steps do not cover.
        public <A> Builder3<R, A1, A2, A> field(final Function<R, A> getter, final MapCodec<A> codec) {
            return new Builder3<>(settings, with(Field.of(getter, codec)));
        }

        private <A> Builder3<R, A1, A2, @Nullable A> nullableField(final Function<R, @Nullable A> getter, final MapCodec<Optional<A>> codec) {
            return new Builder3<>(settings, with(Field.nullable(getter, codec)));
        }

        public Codec<R> build(final BiFunction<A1, A2, R> constructor) {
            return buildMap(constructor).codec();
        }

        /// Like `build`, with the fields stored among the keys of an enclosing map.
        public MapCodec<R> buildMap(final BiFunction<A1, A2, R> constructor) {
            return create(instance -> instance.group(at(0), at(1)).apply(instance, (a1, a2) -> constructor.apply(this.<A1>argument(0, a1), this.<A2>argument(1, a2))));
        }
    }

    public static final class Builder3<R, A1, A2, A3> extends Fields<R> {

        private Builder3(final Settings settings, final List<Field<R>> fields) {
            super(settings, fields);
        }

        /// A required field stored under `name`.
        public <A> Builder4<R, A1, A2, A3, A> required(final String name, final Function<R, A> getter, final Codec<A> codec) {
            return field(getter, settings.required(name, codec));
        }

        /// A field left out while it equals `defaultValue`, unless the builder writes defaults.
        public <A> Builder4<R, A1, A2, A3, A> optional(final String name, final Function<R, A> getter, final Codec<A> codec, final A defaultValue) {
            return field(getter, settings.optional(name, codec, defaultValue, false));
        }

        /// A field that may be absent.
        public <A> Builder4<R, A1, A2, A3, Optional<A>> optional(final String name, final Function<R, Optional<A>> getter, final Codec<A> codec) {
            return field(getter, settings.optional(name, codec));
        }

        /// Like `optional`, but an invalid value also falls back to `defaultValue`.
        public <A> Builder4<R, A1, A2, A3, A> lenientOptional(final String name, final Function<R, A> getter, final Codec<A> codec, final A defaultValue) {
            return field(getter, settings.optional(name, codec, defaultValue, true));
        }

        /// Like `optional`, with the default taken from the record given to [RecordCodec#builder(Record, boolean)].
        public <A> Builder4<R, A1, A2, A3, A> defaulted(final String name, final Function<R, A> getter, final Codec<A> codec) {
            return field(getter, settings.optional(name, codec, settings.defaultOf(name, getter), false));
        }

        /// A field that may be absent, read as `null`.
        public <A> Builder4<R, A1, A2, A3, @Nullable A> nullable(final String name, final Function<R, @Nullable A> getter, final Codec<A> codec) {
            return nullableField(getter, settings.optional(name, codec));
        }

        /// A nullable field whose codec stores absence itself, such as an empty string.
        public <A> Builder4<R, A1, A2, A3, @Nullable A> nullableInline(final String name, final Function<R, @Nullable A> getter, final Codec<Optional<A>> codec) {
            return nullableField(getter, settings.nullableInline(name, codec, getter));
        }

        /// A component that is not stored, and is `value` when read.
        public <A> Builder4<R, A1, A2, A3, A> given(final A value) {
            return field(_ -> value, MapCodec.unit(value));
        }

        /// A field given by its map codec, for those the other steps do not cover.
        public <A> Builder4<R, A1, A2, A3, A> field(final Function<R, A> getter, final MapCodec<A> codec) {
            return new Builder4<>(settings, with(Field.of(getter, codec)));
        }

        private <A> Builder4<R, A1, A2, A3, @Nullable A> nullableField(final Function<R, @Nullable A> getter, final MapCodec<Optional<A>> codec) {
            return new Builder4<>(settings, with(Field.nullable(getter, codec)));
        }

        public Codec<R> build(final Function3<A1, A2, A3, R> constructor) {
            return buildMap(constructor).codec();
        }

        /// Like `build`, with the fields stored among the keys of an enclosing map.
        public MapCodec<R> buildMap(final Function3<A1, A2, A3, R> constructor) {
            return create(instance -> instance.group(at(0), at(1), at(2)).apply(instance, (a1, a2, a3) -> constructor.apply(this.<A1>argument(0, a1), this.<A2>argument(1, a2), this.<A3>argument(2, a3))));
        }
    }

    public static final class Builder4<R, A1, A2, A3, A4> extends Fields<R> {

        private Builder4(final Settings settings, final List<Field<R>> fields) {
            super(settings, fields);
        }

        /// A required field stored under `name`.
        public <A> Builder5<R, A1, A2, A3, A4, A> required(final String name, final Function<R, A> getter, final Codec<A> codec) {
            return field(getter, settings.required(name, codec));
        }

        /// A field left out while it equals `defaultValue`, unless the builder writes defaults.
        public <A> Builder5<R, A1, A2, A3, A4, A> optional(final String name, final Function<R, A> getter, final Codec<A> codec, final A defaultValue) {
            return field(getter, settings.optional(name, codec, defaultValue, false));
        }

        /// A field that may be absent.
        public <A> Builder5<R, A1, A2, A3, A4, Optional<A>> optional(final String name, final Function<R, Optional<A>> getter, final Codec<A> codec) {
            return field(getter, settings.optional(name, codec));
        }

        /// Like `optional`, but an invalid value also falls back to `defaultValue`.
        public <A> Builder5<R, A1, A2, A3, A4, A> lenientOptional(final String name, final Function<R, A> getter, final Codec<A> codec, final A defaultValue) {
            return field(getter, settings.optional(name, codec, defaultValue, true));
        }

        /// Like `optional`, with the default taken from the record given to [RecordCodec#builder(Record, boolean)].
        public <A> Builder5<R, A1, A2, A3, A4, A> defaulted(final String name, final Function<R, A> getter, final Codec<A> codec) {
            return field(getter, settings.optional(name, codec, settings.defaultOf(name, getter), false));
        }

        /// A field that may be absent, read as `null`.
        public <A> Builder5<R, A1, A2, A3, A4, @Nullable A> nullable(final String name, final Function<R, @Nullable A> getter, final Codec<A> codec) {
            return nullableField(getter, settings.optional(name, codec));
        }

        /// A nullable field whose codec stores absence itself, such as an empty string.
        public <A> Builder5<R, A1, A2, A3, A4, @Nullable A> nullableInline(final String name, final Function<R, @Nullable A> getter, final Codec<Optional<A>> codec) {
            return nullableField(getter, settings.nullableInline(name, codec, getter));
        }

        /// A component that is not stored, and is `value` when read.
        public <A> Builder5<R, A1, A2, A3, A4, A> given(final A value) {
            return field(_ -> value, MapCodec.unit(value));
        }

        /// A field given by its map codec, for those the other steps do not cover.
        public <A> Builder5<R, A1, A2, A3, A4, A> field(final Function<R, A> getter, final MapCodec<A> codec) {
            return new Builder5<>(settings, with(Field.of(getter, codec)));
        }

        private <A> Builder5<R, A1, A2, A3, A4, @Nullable A> nullableField(final Function<R, @Nullable A> getter, final MapCodec<Optional<A>> codec) {
            return new Builder5<>(settings, with(Field.nullable(getter, codec)));
        }

        public Codec<R> build(final Function4<A1, A2, A3, A4, R> constructor) {
            return buildMap(constructor).codec();
        }

        /// Like `build`, with the fields stored among the keys of an enclosing map.
        public MapCodec<R> buildMap(final Function4<A1, A2, A3, A4, R> constructor) {
            return create(instance -> instance.group(at(0), at(1), at(2), at(3)).apply(instance, (a1, a2, a3, a4) -> constructor.apply(this.<A1>argument(0, a1), this.<A2>argument(1, a2), this.<A3>argument(2, a3), this.<A4>argument(3, a4))));
        }
    }

    public static final class Builder5<R, A1, A2, A3, A4, A5> extends Fields<R> {

        private Builder5(final Settings settings, final List<Field<R>> fields) {
            super(settings, fields);
        }

        /// A required field stored under `name`.
        public <A> Builder6<R, A1, A2, A3, A4, A5, A> required(final String name, final Function<R, A> getter, final Codec<A> codec) {
            return field(getter, settings.required(name, codec));
        }

        /// A field left out while it equals `defaultValue`, unless the builder writes defaults.
        public <A> Builder6<R, A1, A2, A3, A4, A5, A> optional(final String name, final Function<R, A> getter, final Codec<A> codec, final A defaultValue) {
            return field(getter, settings.optional(name, codec, defaultValue, false));
        }

        /// A field that may be absent.
        public <A> Builder6<R, A1, A2, A3, A4, A5, Optional<A>> optional(final String name, final Function<R, Optional<A>> getter, final Codec<A> codec) {
            return field(getter, settings.optional(name, codec));
        }

        /// Like `optional`, but an invalid value also falls back to `defaultValue`.
        public <A> Builder6<R, A1, A2, A3, A4, A5, A> lenientOptional(final String name, final Function<R, A> getter, final Codec<A> codec, final A defaultValue) {
            return field(getter, settings.optional(name, codec, defaultValue, true));
        }

        /// Like `optional`, with the default taken from the record given to [RecordCodec#builder(Record, boolean)].
        public <A> Builder6<R, A1, A2, A3, A4, A5, A> defaulted(final String name, final Function<R, A> getter, final Codec<A> codec) {
            return field(getter, settings.optional(name, codec, settings.defaultOf(name, getter), false));
        }

        /// A field that may be absent, read as `null`.
        public <A> Builder6<R, A1, A2, A3, A4, A5, @Nullable A> nullable(final String name, final Function<R, @Nullable A> getter, final Codec<A> codec) {
            return nullableField(getter, settings.optional(name, codec));
        }

        /// A nullable field whose codec stores absence itself, such as an empty string.
        public <A> Builder6<R, A1, A2, A3, A4, A5, @Nullable A> nullableInline(final String name, final Function<R, @Nullable A> getter, final Codec<Optional<A>> codec) {
            return nullableField(getter, settings.nullableInline(name, codec, getter));
        }

        /// A component that is not stored, and is `value` when read.
        public <A> Builder6<R, A1, A2, A3, A4, A5, A> given(final A value) {
            return field(_ -> value, MapCodec.unit(value));
        }

        /// A field given by its map codec, for those the other steps do not cover.
        public <A> Builder6<R, A1, A2, A3, A4, A5, A> field(final Function<R, A> getter, final MapCodec<A> codec) {
            return new Builder6<>(settings, with(Field.of(getter, codec)));
        }

        private <A> Builder6<R, A1, A2, A3, A4, A5, @Nullable A> nullableField(final Function<R, @Nullable A> getter, final MapCodec<Optional<A>> codec) {
            return new Builder6<>(settings, with(Field.nullable(getter, codec)));
        }

        public Codec<R> build(final Function5<A1, A2, A3, A4, A5, R> constructor) {
            return buildMap(constructor).codec();
        }

        /// Like `build`, with the fields stored among the keys of an enclosing map.
        public MapCodec<R> buildMap(final Function5<A1, A2, A3, A4, A5, R> constructor) {
            return create(instance -> instance.group(at(0), at(1), at(2), at(3), at(4)).apply(instance, (a1, a2, a3, a4, a5) -> constructor.apply(this.<A1>argument(0, a1), this.<A2>argument(1, a2), this.<A3>argument(2, a3), this.<A4>argument(3, a4), this.<A5>argument(4, a5))));
        }
    }

    public static final class Builder6<R, A1, A2, A3, A4, A5, A6> extends Fields<R> {

        private Builder6(final Settings settings, final List<Field<R>> fields) {
            super(settings, fields);
        }

        /// A required field stored under `name`.
        public <A> Builder7<R, A1, A2, A3, A4, A5, A6, A> required(final String name, final Function<R, A> getter, final Codec<A> codec) {
            return field(getter, settings.required(name, codec));
        }

        /// A field left out while it equals `defaultValue`, unless the builder writes defaults.
        public <A> Builder7<R, A1, A2, A3, A4, A5, A6, A> optional(final String name, final Function<R, A> getter, final Codec<A> codec, final A defaultValue) {
            return field(getter, settings.optional(name, codec, defaultValue, false));
        }

        /// A field that may be absent.
        public <A> Builder7<R, A1, A2, A3, A4, A5, A6, Optional<A>> optional(final String name, final Function<R, Optional<A>> getter, final Codec<A> codec) {
            return field(getter, settings.optional(name, codec));
        }

        /// Like `optional`, but an invalid value also falls back to `defaultValue`.
        public <A> Builder7<R, A1, A2, A3, A4, A5, A6, A> lenientOptional(final String name, final Function<R, A> getter, final Codec<A> codec, final A defaultValue) {
            return field(getter, settings.optional(name, codec, defaultValue, true));
        }

        /// Like `optional`, with the default taken from the record given to [RecordCodec#builder(Record, boolean)].
        public <A> Builder7<R, A1, A2, A3, A4, A5, A6, A> defaulted(final String name, final Function<R, A> getter, final Codec<A> codec) {
            return field(getter, settings.optional(name, codec, settings.defaultOf(name, getter), false));
        }

        /// A field that may be absent, read as `null`.
        public <A> Builder7<R, A1, A2, A3, A4, A5, A6, @Nullable A> nullable(final String name, final Function<R, @Nullable A> getter, final Codec<A> codec) {
            return nullableField(getter, settings.optional(name, codec));
        }

        /// A nullable field whose codec stores absence itself, such as an empty string.
        public <A> Builder7<R, A1, A2, A3, A4, A5, A6, @Nullable A> nullableInline(final String name, final Function<R, @Nullable A> getter, final Codec<Optional<A>> codec) {
            return nullableField(getter, settings.nullableInline(name, codec, getter));
        }

        /// A component that is not stored, and is `value` when read.
        public <A> Builder7<R, A1, A2, A3, A4, A5, A6, A> given(final A value) {
            return field(_ -> value, MapCodec.unit(value));
        }

        /// A field given by its map codec, for those the other steps do not cover.
        public <A> Builder7<R, A1, A2, A3, A4, A5, A6, A> field(final Function<R, A> getter, final MapCodec<A> codec) {
            return new Builder7<>(settings, with(Field.of(getter, codec)));
        }

        private <A> Builder7<R, A1, A2, A3, A4, A5, A6, @Nullable A> nullableField(final Function<R, @Nullable A> getter, final MapCodec<Optional<A>> codec) {
            return new Builder7<>(settings, with(Field.nullable(getter, codec)));
        }

        public Codec<R> build(final Function6<A1, A2, A3, A4, A5, A6, R> constructor) {
            return buildMap(constructor).codec();
        }

        /// Like `build`, with the fields stored among the keys of an enclosing map.
        public MapCodec<R> buildMap(final Function6<A1, A2, A3, A4, A5, A6, R> constructor) {
            return create(instance -> instance.group(at(0), at(1), at(2), at(3), at(4), at(5)).apply(instance, (a1, a2, a3, a4, a5, a6) -> constructor.apply(this.<A1>argument(0, a1), this.<A2>argument(1, a2), this.<A3>argument(2, a3), this.<A4>argument(3, a4), this.<A5>argument(4, a5), this.<A6>argument(5, a6))));
        }
    }

    public static final class Builder7<R, A1, A2, A3, A4, A5, A6, A7> extends Fields<R> {

        private Builder7(final Settings settings, final List<Field<R>> fields) {
            super(settings, fields);
        }

        /// A required field stored under `name`.
        public <A> Builder8<R, A1, A2, A3, A4, A5, A6, A7, A> required(final String name, final Function<R, A> getter, final Codec<A> codec) {
            return field(getter, settings.required(name, codec));
        }

        /// A field left out while it equals `defaultValue`, unless the builder writes defaults.
        public <A> Builder8<R, A1, A2, A3, A4, A5, A6, A7, A> optional(final String name, final Function<R, A> getter, final Codec<A> codec, final A defaultValue) {
            return field(getter, settings.optional(name, codec, defaultValue, false));
        }

        /// A field that may be absent.
        public <A> Builder8<R, A1, A2, A3, A4, A5, A6, A7, Optional<A>> optional(final String name, final Function<R, Optional<A>> getter, final Codec<A> codec) {
            return field(getter, settings.optional(name, codec));
        }

        /// Like `optional`, but an invalid value also falls back to `defaultValue`.
        public <A> Builder8<R, A1, A2, A3, A4, A5, A6, A7, A> lenientOptional(final String name, final Function<R, A> getter, final Codec<A> codec, final A defaultValue) {
            return field(getter, settings.optional(name, codec, defaultValue, true));
        }

        /// Like `optional`, with the default taken from the record given to [RecordCodec#builder(Record, boolean)].
        public <A> Builder8<R, A1, A2, A3, A4, A5, A6, A7, A> defaulted(final String name, final Function<R, A> getter, final Codec<A> codec) {
            return field(getter, settings.optional(name, codec, settings.defaultOf(name, getter), false));
        }

        /// A field that may be absent, read as `null`.
        public <A> Builder8<R, A1, A2, A3, A4, A5, A6, A7, @Nullable A> nullable(final String name, final Function<R, @Nullable A> getter, final Codec<A> codec) {
            return nullableField(getter, settings.optional(name, codec));
        }

        /// A nullable field whose codec stores absence itself, such as an empty string.
        public <A> Builder8<R, A1, A2, A3, A4, A5, A6, A7, @Nullable A> nullableInline(final String name, final Function<R, @Nullable A> getter, final Codec<Optional<A>> codec) {
            return nullableField(getter, settings.nullableInline(name, codec, getter));
        }

        /// A component that is not stored, and is `value` when read.
        public <A> Builder8<R, A1, A2, A3, A4, A5, A6, A7, A> given(final A value) {
            return field(_ -> value, MapCodec.unit(value));
        }

        /// A field given by its map codec, for those the other steps do not cover.
        public <A> Builder8<R, A1, A2, A3, A4, A5, A6, A7, A> field(final Function<R, A> getter, final MapCodec<A> codec) {
            return new Builder8<>(settings, with(Field.of(getter, codec)));
        }

        private <A> Builder8<R, A1, A2, A3, A4, A5, A6, A7, @Nullable A> nullableField(final Function<R, @Nullable A> getter, final MapCodec<Optional<A>> codec) {
            return new Builder8<>(settings, with(Field.nullable(getter, codec)));
        }

        public Codec<R> build(final Function7<A1, A2, A3, A4, A5, A6, A7, R> constructor) {
            return buildMap(constructor).codec();
        }

        /// Like `build`, with the fields stored among the keys of an enclosing map.
        public MapCodec<R> buildMap(final Function7<A1, A2, A3, A4, A5, A6, A7, R> constructor) {
            return create(instance -> instance.group(at(0), at(1), at(2), at(3), at(4), at(5), at(6)).apply(instance, (a1, a2, a3, a4, a5, a6, a7) -> constructor.apply(this.<A1>argument(0, a1), this.<A2>argument(1, a2), this.<A3>argument(2, a3), this.<A4>argument(3, a4), this.<A5>argument(4, a5), this.<A6>argument(5, a6), this.<A7>argument(6, a7))));
        }
    }

    public static final class Builder8<R, A1, A2, A3, A4, A5, A6, A7, A8> extends Fields<R> {

        private Builder8(final Settings settings, final List<Field<R>> fields) {
            super(settings, fields);
        }

        /// A required field stored under `name`.
        public <A> Builder9<R, A1, A2, A3, A4, A5, A6, A7, A8, A> required(final String name, final Function<R, A> getter, final Codec<A> codec) {
            return field(getter, settings.required(name, codec));
        }

        /// A field left out while it equals `defaultValue`, unless the builder writes defaults.
        public <A> Builder9<R, A1, A2, A3, A4, A5, A6, A7, A8, A> optional(final String name, final Function<R, A> getter, final Codec<A> codec, final A defaultValue) {
            return field(getter, settings.optional(name, codec, defaultValue, false));
        }

        /// A field that may be absent.
        public <A> Builder9<R, A1, A2, A3, A4, A5, A6, A7, A8, Optional<A>> optional(final String name, final Function<R, Optional<A>> getter, final Codec<A> codec) {
            return field(getter, settings.optional(name, codec));
        }

        /// Like `optional`, but an invalid value also falls back to `defaultValue`.
        public <A> Builder9<R, A1, A2, A3, A4, A5, A6, A7, A8, A> lenientOptional(final String name, final Function<R, A> getter, final Codec<A> codec, final A defaultValue) {
            return field(getter, settings.optional(name, codec, defaultValue, true));
        }

        /// Like `optional`, with the default taken from the record given to [RecordCodec#builder(Record, boolean)].
        public <A> Builder9<R, A1, A2, A3, A4, A5, A6, A7, A8, A> defaulted(final String name, final Function<R, A> getter, final Codec<A> codec) {
            return field(getter, settings.optional(name, codec, settings.defaultOf(name, getter), false));
        }

        /// A field that may be absent, read as `null`.
        public <A> Builder9<R, A1, A2, A3, A4, A5, A6, A7, A8, @Nullable A> nullable(final String name, final Function<R, @Nullable A> getter, final Codec<A> codec) {
            return nullableField(getter, settings.optional(name, codec));
        }

        /// A nullable field whose codec stores absence itself, such as an empty string.
        public <A> Builder9<R, A1, A2, A3, A4, A5, A6, A7, A8, @Nullable A> nullableInline(final String name, final Function<R, @Nullable A> getter, final Codec<Optional<A>> codec) {
            return nullableField(getter, settings.nullableInline(name, codec, getter));
        }

        /// A component that is not stored, and is `value` when read.
        public <A> Builder9<R, A1, A2, A3, A4, A5, A6, A7, A8, A> given(final A value) {
            return field(_ -> value, MapCodec.unit(value));
        }

        /// A field given by its map codec, for those the other steps do not cover.
        public <A> Builder9<R, A1, A2, A3, A4, A5, A6, A7, A8, A> field(final Function<R, A> getter, final MapCodec<A> codec) {
            return new Builder9<>(settings, with(Field.of(getter, codec)));
        }

        private <A> Builder9<R, A1, A2, A3, A4, A5, A6, A7, A8, @Nullable A> nullableField(final Function<R, @Nullable A> getter, final MapCodec<Optional<A>> codec) {
            return new Builder9<>(settings, with(Field.nullable(getter, codec)));
        }

        public Codec<R> build(final Function8<A1, A2, A3, A4, A5, A6, A7, A8, R> constructor) {
            return buildMap(constructor).codec();
        }

        /// Like `build`, with the fields stored among the keys of an enclosing map.
        public MapCodec<R> buildMap(final Function8<A1, A2, A3, A4, A5, A6, A7, A8, R> constructor) {
            return create(instance -> instance.group(at(0), at(1), at(2), at(3), at(4), at(5), at(6), at(7)).apply(instance, (a1, a2, a3, a4, a5, a6, a7, a8) -> constructor.apply(this.<A1>argument(0, a1), this.<A2>argument(1, a2), this.<A3>argument(2, a3), this.<A4>argument(3, a4), this.<A5>argument(4, a5), this.<A6>argument(5, a6), this.<A7>argument(6, a7), this.<A8>argument(7, a8))));
        }
    }

    public static final class Builder9<R, A1, A2, A3, A4, A5, A6, A7, A8, A9> extends Fields<R> {

        private Builder9(final Settings settings, final List<Field<R>> fields) {
            super(settings, fields);
        }

        /// A required field stored under `name`.
        public <A> Builder10<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A> required(final String name, final Function<R, A> getter, final Codec<A> codec) {
            return field(getter, settings.required(name, codec));
        }

        /// A field left out while it equals `defaultValue`, unless the builder writes defaults.
        public <A> Builder10<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A> optional(final String name, final Function<R, A> getter, final Codec<A> codec, final A defaultValue) {
            return field(getter, settings.optional(name, codec, defaultValue, false));
        }

        /// A field that may be absent.
        public <A> Builder10<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, Optional<A>> optional(final String name, final Function<R, Optional<A>> getter, final Codec<A> codec) {
            return field(getter, settings.optional(name, codec));
        }

        /// Like `optional`, but an invalid value also falls back to `defaultValue`.
        public <A> Builder10<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A> lenientOptional(final String name, final Function<R, A> getter, final Codec<A> codec, final A defaultValue) {
            return field(getter, settings.optional(name, codec, defaultValue, true));
        }

        /// Like `optional`, with the default taken from the record given to [RecordCodec#builder(Record, boolean)].
        public <A> Builder10<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A> defaulted(final String name, final Function<R, A> getter, final Codec<A> codec) {
            return field(getter, settings.optional(name, codec, settings.defaultOf(name, getter), false));
        }

        /// A field that may be absent, read as `null`.
        public <A> Builder10<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, @Nullable A> nullable(final String name, final Function<R, @Nullable A> getter, final Codec<A> codec) {
            return nullableField(getter, settings.optional(name, codec));
        }

        /// A nullable field whose codec stores absence itself, such as an empty string.
        public <A> Builder10<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, @Nullable A> nullableInline(final String name, final Function<R, @Nullable A> getter, final Codec<Optional<A>> codec) {
            return nullableField(getter, settings.nullableInline(name, codec, getter));
        }

        /// A component that is not stored, and is `value` when read.
        public <A> Builder10<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A> given(final A value) {
            return field(_ -> value, MapCodec.unit(value));
        }

        /// A field given by its map codec, for those the other steps do not cover.
        public <A> Builder10<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A> field(final Function<R, A> getter, final MapCodec<A> codec) {
            return new Builder10<>(settings, with(Field.of(getter, codec)));
        }

        private <A> Builder10<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, @Nullable A> nullableField(final Function<R, @Nullable A> getter, final MapCodec<Optional<A>> codec) {
            return new Builder10<>(settings, with(Field.nullable(getter, codec)));
        }

        public Codec<R> build(final Function9<A1, A2, A3, A4, A5, A6, A7, A8, A9, R> constructor) {
            return buildMap(constructor).codec();
        }

        /// Like `build`, with the fields stored among the keys of an enclosing map.
        public MapCodec<R> buildMap(final Function9<A1, A2, A3, A4, A5, A6, A7, A8, A9, R> constructor) {
            return create(instance -> instance.group(at(0), at(1), at(2), at(3), at(4), at(5), at(6), at(7), at(8)).apply(instance, (a1, a2, a3, a4, a5, a6, a7, a8, a9) -> constructor.apply(this.<A1>argument(0, a1), this.<A2>argument(1, a2), this.<A3>argument(2, a3), this.<A4>argument(3, a4), this.<A5>argument(4, a5), this.<A6>argument(5, a6), this.<A7>argument(6, a7), this.<A8>argument(7, a8), this.<A9>argument(8, a9))));
        }
    }

    public static final class Builder10<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10> extends Fields<R> {

        private Builder10(final Settings settings, final List<Field<R>> fields) {
            super(settings, fields);
        }

        /// A required field stored under `name`.
        public <A> Builder11<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A> required(final String name, final Function<R, A> getter, final Codec<A> codec) {
            return field(getter, settings.required(name, codec));
        }

        /// A field left out while it equals `defaultValue`, unless the builder writes defaults.
        public <A> Builder11<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A> optional(final String name, final Function<R, A> getter, final Codec<A> codec, final A defaultValue) {
            return field(getter, settings.optional(name, codec, defaultValue, false));
        }

        /// A field that may be absent.
        public <A> Builder11<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, Optional<A>> optional(final String name, final Function<R, Optional<A>> getter, final Codec<A> codec) {
            return field(getter, settings.optional(name, codec));
        }

        /// Like `optional`, but an invalid value also falls back to `defaultValue`.
        public <A> Builder11<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A> lenientOptional(final String name, final Function<R, A> getter, final Codec<A> codec, final A defaultValue) {
            return field(getter, settings.optional(name, codec, defaultValue, true));
        }

        /// Like `optional`, with the default taken from the record given to [RecordCodec#builder(Record, boolean)].
        public <A> Builder11<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A> defaulted(final String name, final Function<R, A> getter, final Codec<A> codec) {
            return field(getter, settings.optional(name, codec, settings.defaultOf(name, getter), false));
        }

        /// A field that may be absent, read as `null`.
        public <A> Builder11<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, @Nullable A> nullable(final String name, final Function<R, @Nullable A> getter, final Codec<A> codec) {
            return nullableField(getter, settings.optional(name, codec));
        }

        /// A nullable field whose codec stores absence itself, such as an empty string.
        public <A> Builder11<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, @Nullable A> nullableInline(final String name, final Function<R, @Nullable A> getter, final Codec<Optional<A>> codec) {
            return nullableField(getter, settings.nullableInline(name, codec, getter));
        }

        /// A component that is not stored, and is `value` when read.
        public <A> Builder11<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A> given(final A value) {
            return field(_ -> value, MapCodec.unit(value));
        }

        /// A field given by its map codec, for those the other steps do not cover.
        public <A> Builder11<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A> field(final Function<R, A> getter, final MapCodec<A> codec) {
            return new Builder11<>(settings, with(Field.of(getter, codec)));
        }

        private <A> Builder11<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, @Nullable A> nullableField(final Function<R, @Nullable A> getter, final MapCodec<Optional<A>> codec) {
            return new Builder11<>(settings, with(Field.nullable(getter, codec)));
        }

        public Codec<R> build(final Function10<A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, R> constructor) {
            return buildMap(constructor).codec();
        }

        /// Like `build`, with the fields stored among the keys of an enclosing map.
        public MapCodec<R> buildMap(final Function10<A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, R> constructor) {
            return create(instance -> instance.group(at(0), at(1), at(2), at(3), at(4), at(5), at(6), at(7), at(8), at(9)).apply(instance, (a1, a2, a3, a4, a5, a6, a7, a8, a9, a10) -> constructor.apply(this.<A1>argument(0, a1), this.<A2>argument(1, a2), this.<A3>argument(2, a3), this.<A4>argument(3, a4), this.<A5>argument(4, a5), this.<A6>argument(5, a6), this.<A7>argument(6, a7), this.<A8>argument(7, a8), this.<A9>argument(8, a9), this.<A10>argument(9, a10))));
        }
    }

    public static final class Builder11<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11> extends Fields<R> {

        private Builder11(final Settings settings, final List<Field<R>> fields) {
            super(settings, fields);
        }

        /// A required field stored under `name`.
        public <A> Builder12<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A> required(final String name, final Function<R, A> getter, final Codec<A> codec) {
            return field(getter, settings.required(name, codec));
        }

        /// A field left out while it equals `defaultValue`, unless the builder writes defaults.
        public <A> Builder12<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A> optional(final String name, final Function<R, A> getter, final Codec<A> codec, final A defaultValue) {
            return field(getter, settings.optional(name, codec, defaultValue, false));
        }

        /// A field that may be absent.
        public <A> Builder12<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, Optional<A>> optional(final String name, final Function<R, Optional<A>> getter, final Codec<A> codec) {
            return field(getter, settings.optional(name, codec));
        }

        /// Like `optional`, but an invalid value also falls back to `defaultValue`.
        public <A> Builder12<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A> lenientOptional(final String name, final Function<R, A> getter, final Codec<A> codec, final A defaultValue) {
            return field(getter, settings.optional(name, codec, defaultValue, true));
        }

        /// Like `optional`, with the default taken from the record given to [RecordCodec#builder(Record, boolean)].
        public <A> Builder12<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A> defaulted(final String name, final Function<R, A> getter, final Codec<A> codec) {
            return field(getter, settings.optional(name, codec, settings.defaultOf(name, getter), false));
        }

        /// A field that may be absent, read as `null`.
        public <A> Builder12<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, @Nullable A> nullable(final String name, final Function<R, @Nullable A> getter, final Codec<A> codec) {
            return nullableField(getter, settings.optional(name, codec));
        }

        /// A nullable field whose codec stores absence itself, such as an empty string.
        public <A> Builder12<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, @Nullable A> nullableInline(final String name, final Function<R, @Nullable A> getter, final Codec<Optional<A>> codec) {
            return nullableField(getter, settings.nullableInline(name, codec, getter));
        }

        /// A component that is not stored, and is `value` when read.
        public <A> Builder12<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A> given(final A value) {
            return field(_ -> value, MapCodec.unit(value));
        }

        /// A field given by its map codec, for those the other steps do not cover.
        public <A> Builder12<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A> field(final Function<R, A> getter, final MapCodec<A> codec) {
            return new Builder12<>(settings, with(Field.of(getter, codec)));
        }

        private <A> Builder12<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, @Nullable A> nullableField(final Function<R, @Nullable A> getter, final MapCodec<Optional<A>> codec) {
            return new Builder12<>(settings, with(Field.nullable(getter, codec)));
        }

        public Codec<R> build(final Function11<A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, R> constructor) {
            return buildMap(constructor).codec();
        }

        /// Like `build`, with the fields stored among the keys of an enclosing map.
        public MapCodec<R> buildMap(final Function11<A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, R> constructor) {
            return create(instance -> instance.group(at(0), at(1), at(2), at(3), at(4), at(5), at(6), at(7), at(8), at(9), at(10)).apply(instance, (a1, a2, a3, a4, a5, a6, a7, a8, a9, a10, a11) -> constructor.apply(this.<A1>argument(0, a1), this.<A2>argument(1, a2), this.<A3>argument(2, a3), this.<A4>argument(3, a4), this.<A5>argument(4, a5), this.<A6>argument(5, a6), this.<A7>argument(6, a7), this.<A8>argument(7, a8), this.<A9>argument(8, a9), this.<A10>argument(9, a10), this.<A11>argument(10, a11))));
        }
    }

    public static final class Builder12<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A12> extends Fields<R> {

        private Builder12(final Settings settings, final List<Field<R>> fields) {
            super(settings, fields);
        }

        /// A required field stored under `name`.
        public <A> Builder13<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A12, A> required(final String name, final Function<R, A> getter, final Codec<A> codec) {
            return field(getter, settings.required(name, codec));
        }

        /// A field left out while it equals `defaultValue`, unless the builder writes defaults.
        public <A> Builder13<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A12, A> optional(final String name, final Function<R, A> getter, final Codec<A> codec, final A defaultValue) {
            return field(getter, settings.optional(name, codec, defaultValue, false));
        }

        /// A field that may be absent.
        public <A> Builder13<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A12, Optional<A>> optional(final String name, final Function<R, Optional<A>> getter, final Codec<A> codec) {
            return field(getter, settings.optional(name, codec));
        }

        /// Like `optional`, but an invalid value also falls back to `defaultValue`.
        public <A> Builder13<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A12, A> lenientOptional(final String name, final Function<R, A> getter, final Codec<A> codec, final A defaultValue) {
            return field(getter, settings.optional(name, codec, defaultValue, true));
        }

        /// Like `optional`, with the default taken from the record given to [RecordCodec#builder(Record, boolean)].
        public <A> Builder13<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A12, A> defaulted(final String name, final Function<R, A> getter, final Codec<A> codec) {
            return field(getter, settings.optional(name, codec, settings.defaultOf(name, getter), false));
        }

        /// A field that may be absent, read as `null`.
        public <A> Builder13<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A12, @Nullable A> nullable(final String name, final Function<R, @Nullable A> getter, final Codec<A> codec) {
            return nullableField(getter, settings.optional(name, codec));
        }

        /// A nullable field whose codec stores absence itself, such as an empty string.
        public <A> Builder13<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A12, @Nullable A> nullableInline(final String name, final Function<R, @Nullable A> getter, final Codec<Optional<A>> codec) {
            return nullableField(getter, settings.nullableInline(name, codec, getter));
        }

        /// A component that is not stored, and is `value` when read.
        public <A> Builder13<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A12, A> given(final A value) {
            return field(_ -> value, MapCodec.unit(value));
        }

        /// A field given by its map codec, for those the other steps do not cover.
        public <A> Builder13<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A12, A> field(final Function<R, A> getter, final MapCodec<A> codec) {
            return new Builder13<>(settings, with(Field.of(getter, codec)));
        }

        private <A> Builder13<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A12, @Nullable A> nullableField(final Function<R, @Nullable A> getter, final MapCodec<Optional<A>> codec) {
            return new Builder13<>(settings, with(Field.nullable(getter, codec)));
        }

        public Codec<R> build(final Function12<A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A12, R> constructor) {
            return buildMap(constructor).codec();
        }

        /// Like `build`, with the fields stored among the keys of an enclosing map.
        public MapCodec<R> buildMap(final Function12<A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A12, R> constructor) {
            return create(instance -> instance.group(at(0), at(1), at(2), at(3), at(4), at(5), at(6), at(7), at(8), at(9), at(10), at(11)).apply(instance, (a1, a2, a3, a4, a5, a6, a7, a8, a9, a10, a11, a12) -> constructor.apply(this.<A1>argument(0, a1), this.<A2>argument(1, a2), this.<A3>argument(2, a3), this.<A4>argument(3, a4), this.<A5>argument(4, a5), this.<A6>argument(5, a6), this.<A7>argument(6, a7), this.<A8>argument(7, a8), this.<A9>argument(8, a9), this.<A10>argument(9, a10), this.<A11>argument(10, a11), this.<A12>argument(11, a12))));
        }
    }

    public static final class Builder13<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A12, A13> extends Fields<R> {

        private Builder13(final Settings settings, final List<Field<R>> fields) {
            super(settings, fields);
        }

        /// A required field stored under `name`.
        public <A> Builder14<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A12, A13, A> required(final String name, final Function<R, A> getter, final Codec<A> codec) {
            return field(getter, settings.required(name, codec));
        }

        /// A field left out while it equals `defaultValue`, unless the builder writes defaults.
        public <A> Builder14<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A12, A13, A> optional(final String name, final Function<R, A> getter, final Codec<A> codec, final A defaultValue) {
            return field(getter, settings.optional(name, codec, defaultValue, false));
        }

        /// A field that may be absent.
        public <A> Builder14<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A12, A13, Optional<A>> optional(final String name, final Function<R, Optional<A>> getter, final Codec<A> codec) {
            return field(getter, settings.optional(name, codec));
        }

        /// Like `optional`, but an invalid value also falls back to `defaultValue`.
        public <A> Builder14<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A12, A13, A> lenientOptional(final String name, final Function<R, A> getter, final Codec<A> codec, final A defaultValue) {
            return field(getter, settings.optional(name, codec, defaultValue, true));
        }

        /// Like `optional`, with the default taken from the record given to [RecordCodec#builder(Record, boolean)].
        public <A> Builder14<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A12, A13, A> defaulted(final String name, final Function<R, A> getter, final Codec<A> codec) {
            return field(getter, settings.optional(name, codec, settings.defaultOf(name, getter), false));
        }

        /// A field that may be absent, read as `null`.
        public <A> Builder14<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A12, A13, @Nullable A> nullable(final String name, final Function<R, @Nullable A> getter, final Codec<A> codec) {
            return nullableField(getter, settings.optional(name, codec));
        }

        /// A nullable field whose codec stores absence itself, such as an empty string.
        public <A> Builder14<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A12, A13, @Nullable A> nullableInline(final String name, final Function<R, @Nullable A> getter, final Codec<Optional<A>> codec) {
            return nullableField(getter, settings.nullableInline(name, codec, getter));
        }

        /// A component that is not stored, and is `value` when read.
        public <A> Builder14<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A12, A13, A> given(final A value) {
            return field(_ -> value, MapCodec.unit(value));
        }

        /// A field given by its map codec, for those the other steps do not cover.
        public <A> Builder14<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A12, A13, A> field(final Function<R, A> getter, final MapCodec<A> codec) {
            return new Builder14<>(settings, with(Field.of(getter, codec)));
        }

        private <A> Builder14<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A12, A13, @Nullable A> nullableField(final Function<R, @Nullable A> getter, final MapCodec<Optional<A>> codec) {
            return new Builder14<>(settings, with(Field.nullable(getter, codec)));
        }

        public Codec<R> build(final Function13<A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A12, A13, R> constructor) {
            return buildMap(constructor).codec();
        }

        /// Like `build`, with the fields stored among the keys of an enclosing map.
        public MapCodec<R> buildMap(final Function13<A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A12, A13, R> constructor) {
            return create(instance -> instance.group(at(0), at(1), at(2), at(3), at(4), at(5), at(6), at(7), at(8), at(9), at(10), at(11), at(12)).apply(instance, (a1, a2, a3, a4, a5, a6, a7, a8, a9, a10, a11, a12, a13) -> constructor.apply(this.<A1>argument(0, a1), this.<A2>argument(1, a2), this.<A3>argument(2, a3), this.<A4>argument(3, a4), this.<A5>argument(4, a5), this.<A6>argument(5, a6), this.<A7>argument(6, a7), this.<A8>argument(7, a8), this.<A9>argument(8, a9), this.<A10>argument(9, a10), this.<A11>argument(10, a11), this.<A12>argument(11, a12), this.<A13>argument(12, a13))));
        }
    }

    public static final class Builder14<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A12, A13, A14> extends Fields<R> {

        private Builder14(final Settings settings, final List<Field<R>> fields) {
            super(settings, fields);
        }

        /// A required field stored under `name`.
        public <A> Builder15<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A12, A13, A14, A> required(final String name, final Function<R, A> getter, final Codec<A> codec) {
            return field(getter, settings.required(name, codec));
        }

        /// A field left out while it equals `defaultValue`, unless the builder writes defaults.
        public <A> Builder15<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A12, A13, A14, A> optional(final String name, final Function<R, A> getter, final Codec<A> codec, final A defaultValue) {
            return field(getter, settings.optional(name, codec, defaultValue, false));
        }

        /// A field that may be absent.
        public <A> Builder15<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A12, A13, A14, Optional<A>> optional(final String name, final Function<R, Optional<A>> getter, final Codec<A> codec) {
            return field(getter, settings.optional(name, codec));
        }

        /// Like `optional`, but an invalid value also falls back to `defaultValue`.
        public <A> Builder15<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A12, A13, A14, A> lenientOptional(final String name, final Function<R, A> getter, final Codec<A> codec, final A defaultValue) {
            return field(getter, settings.optional(name, codec, defaultValue, true));
        }

        /// Like `optional`, with the default taken from the record given to [RecordCodec#builder(Record, boolean)].
        public <A> Builder15<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A12, A13, A14, A> defaulted(final String name, final Function<R, A> getter, final Codec<A> codec) {
            return field(getter, settings.optional(name, codec, settings.defaultOf(name, getter), false));
        }

        /// A field that may be absent, read as `null`.
        public <A> Builder15<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A12, A13, A14, @Nullable A> nullable(final String name, final Function<R, @Nullable A> getter, final Codec<A> codec) {
            return nullableField(getter, settings.optional(name, codec));
        }

        /// A nullable field whose codec stores absence itself, such as an empty string.
        public <A> Builder15<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A12, A13, A14, @Nullable A> nullableInline(final String name, final Function<R, @Nullable A> getter, final Codec<Optional<A>> codec) {
            return nullableField(getter, settings.nullableInline(name, codec, getter));
        }

        /// A component that is not stored, and is `value` when read.
        public <A> Builder15<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A12, A13, A14, A> given(final A value) {
            return field(_ -> value, MapCodec.unit(value));
        }

        /// A field given by its map codec, for those the other steps do not cover.
        public <A> Builder15<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A12, A13, A14, A> field(final Function<R, A> getter, final MapCodec<A> codec) {
            return new Builder15<>(settings, with(Field.of(getter, codec)));
        }

        private <A> Builder15<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A12, A13, A14, @Nullable A> nullableField(final Function<R, @Nullable A> getter, final MapCodec<Optional<A>> codec) {
            return new Builder15<>(settings, with(Field.nullable(getter, codec)));
        }

        public Codec<R> build(final Function14<A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A12, A13, A14, R> constructor) {
            return buildMap(constructor).codec();
        }

        /// Like `build`, with the fields stored among the keys of an enclosing map.
        public MapCodec<R> buildMap(final Function14<A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A12, A13, A14, R> constructor) {
            return create(instance -> instance.group(at(0), at(1), at(2), at(3), at(4), at(5), at(6), at(7), at(8), at(9), at(10), at(11), at(12), at(13)).apply(instance, (a1, a2, a3, a4, a5, a6, a7, a8, a9, a10, a11, a12, a13, a14) -> constructor.apply(this.<A1>argument(0, a1), this.<A2>argument(1, a2), this.<A3>argument(2, a3), this.<A4>argument(3, a4), this.<A5>argument(4, a5), this.<A6>argument(5, a6), this.<A7>argument(6, a7), this.<A8>argument(7, a8), this.<A9>argument(8, a9), this.<A10>argument(9, a10), this.<A11>argument(10, a11), this.<A12>argument(11, a12), this.<A13>argument(12, a13), this.<A14>argument(13, a14))));
        }
    }

    public static final class Builder15<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A12, A13, A14, A15> extends Fields<R> {

        private Builder15(final Settings settings, final List<Field<R>> fields) {
            super(settings, fields);
        }

        /// A required field stored under `name`.
        public <A> Builder16<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A12, A13, A14, A15, A> required(final String name, final Function<R, A> getter, final Codec<A> codec) {
            return field(getter, settings.required(name, codec));
        }

        /// A field left out while it equals `defaultValue`, unless the builder writes defaults.
        public <A> Builder16<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A12, A13, A14, A15, A> optional(final String name, final Function<R, A> getter, final Codec<A> codec, final A defaultValue) {
            return field(getter, settings.optional(name, codec, defaultValue, false));
        }

        /// A field that may be absent.
        public <A> Builder16<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A12, A13, A14, A15, Optional<A>> optional(final String name, final Function<R, Optional<A>> getter, final Codec<A> codec) {
            return field(getter, settings.optional(name, codec));
        }

        /// Like `optional`, but an invalid value also falls back to `defaultValue`.
        public <A> Builder16<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A12, A13, A14, A15, A> lenientOptional(final String name, final Function<R, A> getter, final Codec<A> codec, final A defaultValue) {
            return field(getter, settings.optional(name, codec, defaultValue, true));
        }

        /// Like `optional`, with the default taken from the record given to [RecordCodec#builder(Record, boolean)].
        public <A> Builder16<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A12, A13, A14, A15, A> defaulted(final String name, final Function<R, A> getter, final Codec<A> codec) {
            return field(getter, settings.optional(name, codec, settings.defaultOf(name, getter), false));
        }

        /// A field that may be absent, read as `null`.
        public <A> Builder16<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A12, A13, A14, A15, @Nullable A> nullable(final String name, final Function<R, @Nullable A> getter, final Codec<A> codec) {
            return nullableField(getter, settings.optional(name, codec));
        }

        /// A nullable field whose codec stores absence itself, such as an empty string.
        public <A> Builder16<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A12, A13, A14, A15, @Nullable A> nullableInline(final String name, final Function<R, @Nullable A> getter, final Codec<Optional<A>> codec) {
            return nullableField(getter, settings.nullableInline(name, codec, getter));
        }

        /// A component that is not stored, and is `value` when read.
        public <A> Builder16<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A12, A13, A14, A15, A> given(final A value) {
            return field(_ -> value, MapCodec.unit(value));
        }

        /// A field given by its map codec, for those the other steps do not cover.
        public <A> Builder16<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A12, A13, A14, A15, A> field(final Function<R, A> getter, final MapCodec<A> codec) {
            return new Builder16<>(settings, with(Field.of(getter, codec)));
        }

        private <A> Builder16<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A12, A13, A14, A15, @Nullable A> nullableField(final Function<R, @Nullable A> getter, final MapCodec<Optional<A>> codec) {
            return new Builder16<>(settings, with(Field.nullable(getter, codec)));
        }

        public Codec<R> build(final Function15<A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A12, A13, A14, A15, R> constructor) {
            return buildMap(constructor).codec();
        }

        /// Like `build`, with the fields stored among the keys of an enclosing map.
        public MapCodec<R> buildMap(final Function15<A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A12, A13, A14, A15, R> constructor) {
            return create(instance -> instance.group(at(0), at(1), at(2), at(3), at(4), at(5), at(6), at(7), at(8), at(9), at(10), at(11), at(12), at(13), at(14)).apply(instance, (a1, a2, a3, a4, a5, a6, a7, a8, a9, a10, a11, a12, a13, a14, a15) -> constructor.apply(this.<A1>argument(0, a1), this.<A2>argument(1, a2), this.<A3>argument(2, a3), this.<A4>argument(3, a4), this.<A5>argument(4, a5), this.<A6>argument(5, a6), this.<A7>argument(6, a7), this.<A8>argument(7, a8), this.<A9>argument(8, a9), this.<A10>argument(9, a10), this.<A11>argument(10, a11), this.<A12>argument(11, a12), this.<A13>argument(12, a13), this.<A14>argument(13, a14), this.<A15>argument(14, a15))));
        }
    }

    public static final class Builder16<R, A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A12, A13, A14, A15, A16> extends Fields<R> {

        private Builder16(final Settings settings, final List<Field<R>> fields) {
            super(settings, fields);
        }

        /// A required field stored under `name`.
        public <A> BuilderN<R> required(final String name, final Function<R, A> getter, final Codec<A> codec) {
            return field(getter, settings.required(name, codec));
        }

        /// A field left out while it equals `defaultValue`, unless the builder writes defaults.
        public <A> BuilderN<R> optional(final String name, final Function<R, A> getter, final Codec<A> codec, final A defaultValue) {
            return field(getter, settings.optional(name, codec, defaultValue, false));
        }

        /// A field that may be absent.
        public <A> BuilderN<R> optional(final String name, final Function<R, Optional<A>> getter, final Codec<A> codec) {
            return field(getter, settings.optional(name, codec));
        }

        /// Like `optional`, but an invalid value also falls back to `defaultValue`.
        public <A> BuilderN<R> lenientOptional(final String name, final Function<R, A> getter, final Codec<A> codec, final A defaultValue) {
            return field(getter, settings.optional(name, codec, defaultValue, true));
        }

        /// Like `optional`, with the default taken from the record given to [RecordCodec#builder(Record, boolean)].
        public <A> BuilderN<R> defaulted(final String name, final Function<R, A> getter, final Codec<A> codec) {
            return field(getter, settings.optional(name, codec, settings.defaultOf(name, getter), false));
        }

        /// A field that may be absent, read as `null`.
        public <A> BuilderN<R> nullable(final String name, final Function<R, @Nullable A> getter, final Codec<A> codec) {
            return nullableField(getter, settings.optional(name, codec));
        }

        /// A nullable field whose codec stores absence itself, such as an empty string.
        public <A> BuilderN<R> nullableInline(final String name, final Function<R, @Nullable A> getter, final Codec<Optional<A>> codec) {
            return nullableField(getter, settings.nullableInline(name, codec, getter));
        }

        /// A component that is not stored, and is `value` when read.
        public <A> BuilderN<R> given(final A value) {
            return field(_ -> value, MapCodec.unit(value));
        }

        /// A field given by its map codec, for those the other steps do not cover.
        public <A> BuilderN<R> field(final Function<R, A> getter, final MapCodec<A> codec) {
            return new BuilderN<>(settings, with(Field.of(getter, codec)));
        }

        private <A> BuilderN<R> nullableField(final Function<R, @Nullable A> getter, final MapCodec<Optional<A>> codec) {
            return new BuilderN<>(settings, with(Field.nullable(getter, codec)));
        }

        public Codec<R> build(final Function16<A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A12, A13, A14, A15, A16, R> constructor) {
            return buildMap(constructor).codec();
        }

        /// Like `build`, with the fields stored among the keys of an enclosing map.
        public MapCodec<R> buildMap(final Function16<A1, A2, A3, A4, A5, A6, A7, A8, A9, A10, A11, A12, A13, A14, A15, A16, R> constructor) {
            return create(instance -> instance.group(at(0), at(1), at(2), at(3), at(4), at(5), at(6), at(7), at(8), at(9), at(10), at(11), at(12), at(13), at(14), at(15)).apply(instance, (a1, a2, a3, a4, a5, a6, a7, a8, a9, a10, a11, a12, a13, a14, a15, a16) -> constructor.apply(this.<A1>argument(0, a1), this.<A2>argument(1, a2), this.<A3>argument(2, a3), this.<A4>argument(3, a4), this.<A5>argument(4, a5), this.<A6>argument(5, a6), this.<A7>argument(6, a7), this.<A8>argument(7, a8), this.<A9>argument(8, a9), this.<A10>argument(9, a10), this.<A11>argument(10, a11), this.<A12>argument(11, a12), this.<A13>argument(12, a13), this.<A14>argument(13, a14), this.<A15>argument(14, a15), this.<A16>argument(15, a16))));
        }
    }

    public static final class BuilderN<R> extends Fields<R> {

        private static final int GROUP_SIZE = 16;

        private BuilderN(final Settings settings, final List<Field<R>> fields) {
            super(settings, fields);
        }

        /// A required field stored under `name`.
        public <A> BuilderN<R> required(final String name, final Function<R, A> getter, final Codec<A> codec) {
            return field(getter, settings.required(name, codec));
        }

        /// A field left out while it equals `defaultValue`, unless the builder writes defaults.
        public <A> BuilderN<R> optional(final String name, final Function<R, A> getter, final Codec<A> codec, final A defaultValue) {
            return field(getter, settings.optional(name, codec, defaultValue, false));
        }

        /// A field that may be absent.
        public <A> BuilderN<R> optional(final String name, final Function<R, Optional<A>> getter, final Codec<A> codec) {
            return field(getter, settings.optional(name, codec));
        }

        /// Like `optional`, but an invalid value also falls back to `defaultValue`.
        public <A> BuilderN<R> lenientOptional(final String name, final Function<R, A> getter, final Codec<A> codec, final A defaultValue) {
            return field(getter, settings.optional(name, codec, defaultValue, true));
        }

        /// Like `optional`, with the default taken from the record given to [RecordCodec#builder(Record, boolean)].
        public <A> BuilderN<R> defaulted(final String name, final Function<R, A> getter, final Codec<A> codec) {
            return field(getter, settings.optional(name, codec, settings.defaultOf(name, getter), false));
        }

        /// A field that may be absent, read as `null`.
        public <A> BuilderN<R> nullable(final String name, final Function<R, @Nullable A> getter, final Codec<A> codec) {
            return nullableField(getter, settings.optional(name, codec));
        }

        /// A nullable field whose codec stores absence itself, such as an empty string.
        public <A> BuilderN<R> nullableInline(final String name, final Function<R, @Nullable A> getter, final Codec<Optional<A>> codec) {
            return nullableField(getter, settings.nullableInline(name, codec, getter));
        }

        /// A component that is not stored, and is `value` when read.
        public <A> BuilderN<R> given(final A value) {
            return field(_ -> value, MapCodec.unit(value));
        }

        /// A field given by its map codec, for those the other steps do not cover.
        public <A> BuilderN<R> field(final Function<R, A> getter, final MapCodec<A> codec) {
            return new BuilderN<>(settings, with(Field.of(getter, codec)));
        }

        private <A> BuilderN<R> nullableField(final Function<R, @Nullable A> getter, final MapCodec<Optional<A>> codec) {
            return new BuilderN<>(settings, with(Field.nullable(getter, codec)));
        }

        /// Builds with the canonical constructor of `type`, whose components must match the steps.
        public <T extends Record> Codec<T> build(final Class<T> type) {
            return buildMap(type).codec();
        }

        /// Like `build`, with the fields stored among the keys of an enclosing map.
        @SuppressWarnings("unchecked")
        public <T extends Record> MapCodec<T> buildMap(final Class<T> type) {
            final MethodHandle constructor = RecordShapes.canonicalConstructor(type, size()).asFixedArity()
                    .asSpreader(Object[].class, size())
                    .asType(MethodType.methodType(Object.class, Object[].class));
            final Fields<T> fields = (Fields<T>) (Fields<?>) this;
            return fields.create(instance -> {
                final List<App<RecordCodecBuilder.Mu<T>, Object[]>> chunks = IntStream.range(0, fields.size())
                        .mapToObj(fields::at)
                        .gather(Gatherers.windowFixed(GROUP_SIZE))
                        .map(chunk -> group(instance, chunk))
                        .toList();
                return instance.map(decoded -> {
                    final @Nullable Object[] arguments = new Object[fields.size()];
                    for (int i = 0; i < arguments.length; i++) {
                        arguments[i] = fields.argument(i, ((Object[]) decoded[i / GROUP_SIZE])[i % GROUP_SIZE]);
                    }
                    return construct(constructor, arguments);
                }, group(instance, chunks));
            });
        }

        /// Groups up to 16 fields into an array of their values, so that larger records nest groups.
        private static <T> App<RecordCodecBuilder.Mu<T>, Object[]> group(final RecordCodecBuilder.Instance<T> instance, final List<? extends App<RecordCodecBuilder.Mu<T>, ?>> parts) {
            Preconditions.checkArgument(parts.size() <= GROUP_SIZE, "A record codec holds at most %s fields", GROUP_SIZE * GROUP_SIZE);
            final List<App<RecordCodecBuilder.Mu<T>, ?>> padded = new ArrayList<>(parts);
            padded.addAll(Collections.nCopies(GROUP_SIZE - parts.size(), instance.point(Unit.INSTANCE)));
            final int size = parts.size();
            return instance.group(padded.get(0), padded.get(1), padded.get(2), padded.get(3), padded.get(4), padded.get(5), padded.get(6), padded.get(7), padded.get(8), padded.get(9), padded.get(10), padded.get(11), padded.get(12), padded.get(13), padded.get(14), padded.get(15))
                    .apply(instance, (a1, a2, a3, a4, a5, a6, a7, a8, a9, a10, a11, a12, a13, a14, a15, a16) -> Arrays.copyOf(new Object[] {a1, a2, a3, a4, a5, a6, a7, a8, a9, a10, a11, a12, a13, a14, a15, a16}, size));
        }

        @SuppressWarnings("unchecked")
        private static <T> T construct(final MethodHandle constructor, final @Nullable Object[] arguments) {
            try {
                return (T) constructor.invokeExact(arguments);
            } catch (final RuntimeException | Error failure) {
                throw failure;
            } catch (final Throwable failure) {
                throw new IllegalStateException(failure);
            }
        }
    }
}
