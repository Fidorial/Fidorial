package fr.euphyllia.fidorial.server.codecs;

import com.google.common.base.Preconditions;
import com.mojang.datafixers.util.Pair;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.MapLike;
import com.mojang.serialization.RecordBuilder;
import fr.fidorial.registry.RegistryKey;
import fr.fidorial.registry.TypedKey;
import net.kyori.adventure.key.Key;
import org.jspecify.annotations.Nullable;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Predicate;
import java.util.stream.Stream;

public final class DispatchCodecs {
    private DispatchCodecs() {
    }

    public record Variant<T>(
            String id,
            @Nullable String key,
            boolean explicit,
            Predicate<? super T> test,
            MapCodec<T> codec
    ) {
        @SuppressWarnings("unchecked")
        public static <T, C extends T> Variant<T> of(final String id, final @Nullable String key, final boolean explicit, final Class<C> type, final MapCodec<C> codec) {
            return new Variant<>(id, key, explicit, type::isInstance, (MapCodec<T>) codec);
        }

        @SuppressWarnings("unchecked")
        public static <T, C extends T> Variant<T> of(final String id, final @Nullable String key, final boolean explicit, final Predicate<? super T> test, final MapCodec<C> codec) {
            return new Variant<>(id, key, explicit, test, (MapCodec<T>) codec);
        }
    }

    public record Typed<K, T>(TypedKey<K> type, Predicate<? super T> test, MapCodec<? extends T> codec) {
        public static <K, T, C extends T> Typed<K, T> of(final TypedKey<K> type, final Class<C> valueType, final MapCodec<C> codec) {
            return of(type, valueType, _ -> true, codec);
        }

        public static <K, T, C extends T> Typed<K, T> of(final TypedKey<K> type, final Class<C> valueType, final Predicate<? super C> test,
                                                       final MapCodec<C> codec) {
            Preconditions.checkArgument(codec != null, "No codec for %s. Has it not been initialized yet?", type);
            return new Typed<>(type, value -> valueType.isInstance(value) && test.test(valueType.cast(value)), codec);
        }
    }

    public static <K, T> Codec<T> byType(final RegistryKey<K> registry, final List<Typed<K, T>> variants) {
        return byType(registry, "type", variants);
    }

    public static <K, T> Codec<T> byType(final RegistryKey<K> registry, final String typeKey, final List<Typed<K, T>> variants) {
        final Map<TypedKey<K>, MapCodec<? extends T>> codecs = new HashMap<>();
        for (final Typed<K, T> variant : variants) {
            Preconditions.checkArgument(codecs.put(variant.type(), variant.codec()) == null, "Two variants have the type %s", variant.type());
        }
        return ReferenceCodecs.key(registry).partialDispatch(typeKey,
                value -> {
                    for (final Typed<K, T> variant : variants) {
                        if (variant.test().test(value)) {
                            return DataResult.success(variant.type());
                        }
                    }
                    return DataResult.error(() -> "No type writes " + value);
                },
                type -> {
                    final MapCodec<? extends T> codec = codecs.get(type);
                    return codec != null
                            ? DataResult.success(codec)
                            : DataResult.error(() -> "Unknown type " + type.key().asString());
                });
    }

    public record SingleKey<T>(String key, Predicate<? super T> test, Codec<T> codec) {
        @SuppressWarnings("unchecked")
        public static <T, C extends T> SingleKey<T> of(final String key, final Class<C> type, final Codec<C> codec) {
            return new SingleKey<>(key, type::isInstance, (Codec<T>) codec);
        }
    }

    public static <T> Codec<T> singleKey(final List<SingleKey<T>> variants) {
        return new Codec<>() {
            @Override
            public <O> DataResult<Pair<T, O>> decode(final DynamicOps<O> ops, final O input) {
                return ops.getMap(input).flatMap(map -> {
                    final List<Pair<O, O>> entries = map.entries().toList();
                    if (entries.size() != 1) {
                        return DataResult.error(() -> "Expected a single field, got " + entries.size());
                    }
                    final Pair<O, O> entry = entries.getFirst();
                    return ops.getStringValue(entry.getFirst()).flatMap(key -> {
                        for (final SingleKey<T> variant : variants) {
                            if (variant.key().equals(key)) {
                                return variant.codec().parse(ops, entry.getSecond()).map(value -> Pair.of(value, input));
                            }
                        }
                        return DataResult.error(() -> "Unknown field '" + key + "'");
                    });
                });
            }

            @Override
            public <O> DataResult<O> encode(final T input, final DynamicOps<O> ops, final O prefix) {
                for (final SingleKey<T> variant : variants) {
                    if (variant.test().test(input)) {
                        return variant.codec().encodeStart(ops, input)
                                .flatMap(value -> ops.mergeToMap(prefix, ops.createString(variant.key()), value));
                    }
                }
                return DataResult.error(() -> "Unsupported value: " + input);
            }
        };
    }

    public static <T> MapCodec<T> matcher(final String typeField, final List<Variant<T>> variants) {
        return new MapCodec<>() {
            @Override
            public <O> Stream<O> keys(final DynamicOps<O> ops) {
                return Stream.concat(
                        Stream.of(ops.createString(typeField)),
                        variants.stream().flatMap(v -> v.codec().keys(ops)));
            }

            @Override
            public <O> DataResult<T> decode(final DynamicOps<O> ops, final MapLike<O> input) {
                final O type = input.get(typeField);
                if (type != null) {
                    final Optional<String> id = ops.getStringValue(type).result();
                    if (id.isPresent()) {
                        final Key key = Key.parseable(id.get()) ? Key.key(id.get()) : null;
                        final String name = key != null && key.namespace().equals(Key.MINECRAFT_NAMESPACE) ? key.value() : id.get();
                        for (final Variant<T> v : variants) {
                            if (v.id().equals(id.get()) || v.id().equals(name)) {
                                return v.codec().decode(ops, input);
                            }
                        }
                        return DataResult.error(() -> "Unknown '" + typeField + "': " + id.get());
                    }
                }
                for (final Variant<T> v : variants) {
                    if (v.key() != null && input.get(v.key()) != null) {
                        return v.codec().decode(ops, input);
                    }
                }
                return DataResult.error(() -> "Could not infer type from fields");
            }

            @Override
            public <O> RecordBuilder<O> encode(final T input, final DynamicOps<O> ops, final RecordBuilder<O> prefix) {
                for (final Variant<T> v : variants) {
                    if (v.test().test(input)) {
                        final RecordBuilder<O> builder = v.codec().encode(input, ops, prefix);
                        return v.explicit()
                                ? builder.add(typeField, ops.createString(v.id()))
                                : builder;
                    }
                }
                return prefix.withErrorsFrom(DataResult.error(() -> "Unsupported value: " + input));
            }
        };
    }
}
