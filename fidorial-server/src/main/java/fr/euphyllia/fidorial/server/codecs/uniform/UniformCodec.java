package fr.euphyllia.fidorial.server.codecs.uniform;

import com.google.common.base.Suppliers;
import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import fr.euphyllia.fidorial.server.codecs.CommonCodecs;
import fr.euphyllia.fidorial.server.codecs.ReferenceCodecs;
import fr.euphyllia.fidorial.server.codecs.adventure.NbtCodecs;
import fr.euphyllia.fidorial.server.codecs.networking.CommonNetworkCodecs.PrimitiveCodecs;
import fr.euphyllia.fidorial.server.codecs.networking.CommonNetworkCodecs.StringLikeCodecs;
import fr.euphyllia.fidorial.server.codecs.networking.NetworkCodec;
import fr.euphyllia.fidorial.server.codecs.networking.RegistryNetworkCodecs;
import fr.euphyllia.fidorial.server.network.serialization.CodecAwarePacketBuffer;
import fr.fidorial.registry.RegistryKey;
import fr.fidorial.registry.TypedKey;
import io.netty.handler.codec.DecoderException;
import io.netty.handler.codec.EncoderException;
import io.papermc.adventurex.nbt.dfu.BinaryTagOps;
import net.kyori.adventure.key.Key;
import net.kyori.adventure.nbt.BinaryTag;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.function.BiPredicate;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.function.ToIntFunction;
import java.util.function.UnaryOperator;
import java.util.stream.Collectors;

/// A value that is serialized both as data, through any [com.mojang.serialization.DynamicOps], and on the network.
///
/// @param data    the codec for saves, data packs and commands
/// @param network the codec for the wire
public record UniformCodec<T extends @Nullable Object>(Codec<T> data, NetworkCodec<CodecAwarePacketBuffer, T> network) {

    public static final UniformCodec<Boolean> BOOL = of(Codec.BOOL, PrimitiveCodecs.BOOL);
    public static final UniformCodec<Integer> INT = of(Codec.INT, PrimitiveCodecs.INT);
    public static final UniformCodec<Integer> VAR_INT = of(Codec.INT, PrimitiveCodecs.VAR_INT);
    public static final UniformCodec<Integer> POSITIVE_VAR_INT = of(CommonCodecs.POSITIVE_INT, PrimitiveCodecs.VAR_INT);
    public static final UniformCodec<Integer> NON_NEGATIVE_VAR_INT = of(CommonCodecs.NON_NEGATIVE_INT, PrimitiveCodecs.VAR_INT);
    public static final UniformCodec<Long> LONG = of(Codec.LONG, PrimitiveCodecs.LONG);
    public static final UniformCodec<Long> VAR_LONG = of(Codec.LONG, PrimitiveCodecs.VAR_LONG);
    public static final UniformCodec<Float> FLOAT = of(Codec.FLOAT, PrimitiveCodecs.FLOAT);
    public static final UniformCodec<Double> DOUBLE = of(Codec.DOUBLE, PrimitiveCodecs.DOUBLE);
    public static final UniformCodec<String> STRING = string(StringLikeCodecs.MAX_STRING_LENGTH);
    public static final UniformCodec<Key> KEY = of(CommonCodecs.KEY_CODEC, StringLikeCodecs.KEY);
    public static final UniformCodec<UUID> UUID = of(CommonCodecs.UUID_CODEC, PrimitiveCodecs.UUID);
    public static final UniformCodec<BinaryTag> NBT = of(NbtCodecs.BINARY_TAG_CODEC, PrimitiveCodecs.NBT);

    public static <T extends @Nullable Object> UniformCodec<T> of(final Codec<T> data, final NetworkCodec<? super CodecAwarePacketBuffer, T> network) {
        return new UniformCodec<>(data, network.narrow());
    }

    /// A string of at most `maxLength` characters.
    public static UniformCodec<String> string(final int maxLength) {
        return of(Codec.string(0, maxLength), StringLikeCodecs.string(maxLength));
    }

    /// A fixed value, which takes no space in either form.
    public static <T extends @Nullable Object> UniformCodec<T> unit(final T value) {
        return of(MapCodec.unit(value).codec(), NetworkCodec.unit(value));
    }

    /// A codec resolved on first use, for codecs that are defined later or depend on each other.
    public static <T extends @Nullable Object> UniformCodec<T> lazy(final Supplier<UniformCodec<T>> supplier) {
        final Supplier<UniformCodec<T>> resolved = Suppliers.memoize(supplier::get);
        return new UniformCodec<>(Codec.lazyInitialized(() -> resolved.get().data()), NetworkCodec.of(
                buf -> resolved.get().network().read(buf),
                (buf, value) -> resolved.get().network().write(buf, value)));
    }

    /// A codec for values that contain values of the same type, such as items holding items.
    public static <T extends @Nullable Object> UniformCodec<T> recursive(final Function<UniformCodec<T>, UniformCodec<T>> factory) {
        return new Recursion<>(factory).codec;
    }

    /// One of two values; on the network, a boolean that is `true` for the left one, followed by the value.
    public static <L, R> UniformCodec<Either<L, R>> either(final UniformCodec<L> left, final UniformCodec<R> right) {
        return of(Codec.either(left.data(), right.data()), NetworkCodec.of(
                buf -> buf.readBoolean() ? Either.left(left.network().read(buf)) : Either.right(right.network().read(buf)),
                (buf, value) -> value.ifLeft(l -> {
                    buf.writeBoolean(true);
                    left.network().write(buf, l);
                }).ifRight(r -> {
                    buf.writeBoolean(false);
                    right.network().write(buf, r);
                })));
    }

    /// A value sent as network NBT, in the form its data codec gives it.
    public static <T extends @Nullable Object> UniformCodec<T> viaNbt(final Codec<T> data) {
        return of(data, PrimitiveCodecs.NBT.xmap(
                tag -> data.parse(BinaryTagOps.binaryTagOps(), tag).getOrThrow(DecoderException::new),
                value -> data.encodeStart(BinaryTagOps.binaryTagOps(), value).getOrThrow(EncoderException::new)));
    }

    /// A registry entry, stored as its key and sent as its network id.
    public static <T> UniformCodec<TypedKey<T>> reference(final RegistryKey<T> registry) {
        return of(ReferenceCodecs.key(registry), RegistryNetworkCodecs.id(registry));
    }

    /// A registry entry, stored as its key and sent as its network id plus one, the way entries that could also be
    /// given inline are sent.
    public static <T> UniformCodec<TypedKey<T>> keyReference(final RegistryKey<T> registry) {
        return of(ReferenceCodecs.key(registry), RegistryNetworkCodecs.keyReference(registry));
    }

    /// An enum constant, stored as its lowercase name and sent as the VarInt `networkId` gives it.
    public static <E extends Enum<E>> UniformCodec<E> enumOf(final Class<E> type, final ToIntFunction<E> networkId) {
        final E[] values = type.getEnumConstants();
        final Map<Integer, E> byNetworkId = Arrays.stream(values).collect(Collectors.toUnmodifiableMap(networkId::applyAsInt, Function.identity()));
        return of(CommonCodecs.byId(values, value -> value.name().toLowerCase(Locale.ROOT), type.getSimpleName()), NetworkCodec.of(
                buf -> {
                    final int id = buf.readVarInt();
                    final E value = byNetworkId.get(id);
                    if (value == null) {
                        throw new DecoderException("Unknown " + type.getSimpleName() + " id: " + id);
                    }
                    return value;
                },
                (buf, value) -> buf.writeVarInt(networkId.applyAsInt(value))));
    }

    /// An int between `min` and `max`, both included, sent as a VarInt.
    public static UniformCodec<Integer> intRange(final int min, final int max) {
        return of(Codec.intRange(min, max), PrimitiveCodecs.VAR_INT.validate(value -> value >= min && value <= max,
                value -> "Value " + value + " outside of [" + min + ", " + max + "]"));
    }

    /// Entries with distinct keys; on the network, a VarInt size of at most `maxSize` followed by each key and its value.
    /// The stored form has no size limit.
    public static <K, V> UniformCodec<Map<K, V>> map(final UniformCodec<K> key, final UniformCodec<V> value, final int maxSize) {
        return of(Codec.unboundedMap(key.data(), value.data()), NetworkCodec.of(
                buf -> {
                    final int size = buf.readVarInt();
                    if (size < 0 || size > maxSize) {
                        throw new DecoderException("Map size " + size + " out of range [0, " + maxSize + "]");
                    }
                    final Map<K, V> entries = new LinkedHashMap<>(Math.min(size, 256));
                    for (int i = 0; i < size; i++) {
                        final K read = key.network().read(buf);
                        entries.put(read, value.network().read(buf));
                    }
                    return Collections.unmodifiableMap(entries);
                },
                (buf, entries) -> {
                    if (entries.size() > maxSize) {
                        throw new EncoderException("Map size " + entries.size() + " above " + maxSize);
                    }
                    buf.writeVarInt(entries.size());
                    entries.forEach((written, entry) -> {
                        key.network().write(buf, written);
                        value.network().write(buf, entry);
                    });
                }));
    }

    /// Like [#map(UniformCodec, UniformCodec, int)], but only the entries whose key `sent` accepts are written on the network.
    public static <K, V> UniformCodec<Map<K, V>> map(final UniformCodec<K> key, final UniformCodec<V> value, final int maxSize,
                                                     final BiPredicate<? super CodecAwarePacketBuffer, ? super K> sent) {
        return map(key, value, maxSize).mapNetwork(network -> NetworkCodec.of(network::read, (buf, entries) -> {
            final Map<K, V> kept = new LinkedHashMap<>(entries.size());
            entries.forEach((written, entry) -> {
                if (sent.test(buf, written)) {
                    kept.put(written, entry);
                }
            });
            network.write(buf, kept);
        }));
    }

    /// Like [#xmap], for conversions that can fail: the data side reports the error, the network side throws it.
    public <U extends @Nullable Object> UniformCodec<U> flatXmap(final Function<? super T, ? extends DataResult<? extends U>> to,
                                                                   final Function<? super U, ? extends DataResult<? extends T>> from) {
        return new UniformCodec<>(data.flatXmap(to, from), network.xmap(
                value -> to.apply(value).getOrThrow(DecoderException::new),
                value -> from.apply(value).getOrThrow(EncoderException::new)));
    }

    /// A value whose type, stored under `type` and sent first, picks the codec for the rest.
    public <E> UniformCodec<E> dispatch(final Function<? super E, ? extends T> type, final Function<? super T, ? extends UniformMapCodec<? extends E>> variant) {
        return new UniformCodec<>(data.dispatch(type, key -> variant.apply(key).data()), NetworkCodec.of(
                buf -> variant.apply(network.read(buf)).network().read(buf),
                (buf, value) -> {
                    final T key = type.apply(value);
                    network.write(buf, key);
                    writeVariant(variant.apply(key), buf, value);
                }));
    }

    @SuppressWarnings("unchecked")
    private static <E> void writeVariant(final UniformMapCodec<? extends E> variant, final CodecAwarePacketBuffer buf, final E value) {
        ((NetworkCodec<CodecAwarePacketBuffer, E>) variant.network()).write(buf, value);
    }

    private static <A extends @Nullable Object> NetworkCodec<CodecAwarePacketBuffer, A> named(final String name, final NetworkCodec<CodecAwarePacketBuffer, A> network) {
        return NetworkCodec.of(
                buf -> {
                    try {
                        return network.read(buf);
                    } catch (final RuntimeException e) {
                        throw new DecoderException(name + ": " + e.getMessage(), e);
                    }
                },
                (buf, value) -> {
                    try {
                        network.write(buf, value);
                    } catch (final RuntimeException e) {
                        throw new EncoderException(name + ": " + e.getMessage(), e);
                    }
                });
    }

    /// {@return this codec with its data side changed by `mapper`, for what the network side has no counterpart to}
    public UniformCodec<T> mapData(final UnaryOperator<Codec<T>> mapper) {
        return new UniformCodec<>(mapper.apply(data), network);
    }

    /// {@return this codec with its network side changed by `mapper`, for what the data side has no counterpart to}
    public UniformCodec<T> mapNetwork(final UnaryOperator<NetworkCodec<CodecAwarePacketBuffer, T>> mapper) {
        return new UniformCodec<>(data, mapper.apply(network));
    }

    public <U extends @Nullable Object> UniformCodec<U> xmap(final Function<? super T, ? extends U> to, final Function<? super U, ? extends T> from) {
        return new UniformCodec<>(data.xmap(to, from), network.xmap(to, from));
    }

    /// A required field stored under `name`.
    public UniformMapCodec<T> fieldOf(final String name) {
        return new UniformMapCodec<>(CommonCodecs.named(name, data.fieldOf(name)), named(name, network));
    }

    /// A field left out of the stored form while it equals `defaultValue`, and always sent.
    public UniformMapCodec<T> optionalFieldOf(final String name, final T defaultValue) {
        return new UniformMapCodec<>(CommonCodecs.named(name, data.optionalFieldOf(name, defaultValue)), named(name, network));
    }

    /// A field that may be absent; on the network, a boolean presence flag followed by the value.
    public UniformMapCodec<Optional<T>> optionalFieldOf(final String name) {
        return new UniformMapCodec<>(CommonCodecs.named(name, data.optionalFieldOf(name)), named(name, PrimitiveCodecs.prefixedOptional(network)));
    }

    /// Like [#optionalFieldOf(String, Object)], but an invalid stored value also falls back to `defaultValue`.
    public UniformMapCodec<T> lenientOptionalFieldOf(final String name, final T defaultValue) {
        return new UniformMapCodec<>(CommonCodecs.named(name, data.lenientOptionalFieldOf(name, defaultValue)), named(name, network));
    }

    /// Like [#optionalFieldOf(String)], but an invalid stored value also reads as empty.
    public UniformMapCodec<Optional<T>> lenientOptionalFieldOf(final String name) {
        return new UniformMapCodec<>(CommonCodecs.named(name, data.lenientOptionalFieldOf(name)), named(name, PrimitiveCodecs.prefixedOptional(network)));
    }

    /// Both sides fail on values `test` rejects.
    public UniformCodec<T> validate(final Predicate<? super T> test, final Function<? super T, String> message) {
        return new UniformCodec<>(data.validate(CommonCodecs.check(test, message)), network.validate(test, message));
    }

    /// At most `maxSize` values; on the network, a VarInt size followed by the values.
    public UniformCodec<List<T>> list(final int maxSize) {
        return new UniformCodec<>(data.listOf(0, maxSize), PrimitiveCodecs.prefixedList(network, maxSize));
    }

    /// Like [#list(int)], but only the values `sent` accepts are written on the network.
    public UniformCodec<List<T>> list(final int maxSize, final BiPredicate<? super CodecAwarePacketBuffer, ? super T> sent) {
        return list(maxSize).mapNetwork(network -> NetworkCodec.of(network::read, (buf, values) -> {
            final List<T> kept = new ArrayList<>(values.size());
            for (final T written : values) {
                if (sent.test(buf, written)) {
                    kept.add(written);
                }
            }
            network.write(buf, kept);
        }));
    }

    /// A record holding at most `maxSize` values; on the network, a VarInt size followed by the values.
    public <W extends @Nullable Object> UniformCodec<W> wrappedList(final int maxSize, final Function<List<T>, W> wrap, final Function<W, List<T>> unwrap) {
        return list(maxSize).xmap(wrap, unwrap);
    }

    /// A value that may come with a filtered copy, which is read and dropped, and never written.
    public UniformCodec<T> ignoringFiltered() {
        final Codec<T> full = RecordCodecBuilder.create(instance -> instance.group(
                data.fieldOf("raw").forGetter(raw -> raw),
                data.optionalFieldOf("filtered").forGetter(_ -> Optional.empty())
        ).apply(instance, (raw, _) -> raw));
        return new UniformCodec<>(Codec.withAlternative(full, data), NetworkCodec.of(buf -> {
            final T read = network.read(buf);
            if (buf.readBoolean()) {
                network.read(buf);
            }
            return read;
        }, (buf, written) -> {
            network.write(buf, written);
            buf.writeBoolean(false);
        }));
    }

    private static final class Recursion<T extends @Nullable Object> implements Supplier<UniformCodec<T>> {

        private final UniformCodec<T> codec = lazy(this);
        private final Function<UniformCodec<T>, UniformCodec<T>> factory;

        private Recursion(final Function<UniformCodec<T>, UniformCodec<T>> factory) {
            this.factory = factory;
        }

        @Override
        public UniformCodec<T> get() {
            return factory.apply(codec);
        }
    }
}
