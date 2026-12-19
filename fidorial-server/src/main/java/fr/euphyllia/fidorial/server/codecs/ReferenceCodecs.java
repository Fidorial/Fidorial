package fr.euphyllia.fidorial.server.codecs;

import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import fr.euphyllia.fidorial.server.codecs.networking.NetworkCodec;
import fr.euphyllia.fidorial.server.codecs.networking.RegistryNetworkCodecs;
import fr.euphyllia.fidorial.server.network.serialization.CodecAwarePacketBuffer;
import fr.euphyllia.fidorial.server.network.serialization.PacketBuffer;
import fr.euphyllia.fidorial.server.registry.KeySetImpl;
import fr.euphyllia.fidorial.server.registry.ServerRegistry;
import fr.fidorial.registry.KeySet;
import fr.fidorial.registry.Reference;
import fr.fidorial.registry.RegistryKey;
import fr.fidorial.registry.TagKey;
import fr.fidorial.registry.TypedKey;
import net.kyori.adventure.key.Key;

import java.util.List;

/**
 * Codecs for {@link TypedKey} and {@link Reference}.
 */
public final class ReferenceCodecs {

    private ReferenceCodecs() {
        throw new UnsupportedOperationException("ReferenceCodecs cannot be instantiated.");
    }

    /**
     * {@return a key of {@code registry}, as a {@code namespace:value} string}
     */
    public static <T> Codec<TypedKey<T>> key(final RegistryKey<T> registry) {
        return CommonCodecs.KEY_CODEC.flatComapMap(
                key -> TypedKey.withRegistry(registry, key),
                key -> checkRegistry(registry, key.registry()).map(_ -> key.key()));
    }

    /**
     * {@return a tag of {@code registry}, as a {@code #namespace:value} string}
     */
    public static <T> Codec<TagKey<T>> tag(final RegistryKey<T> registry) {
        return Codec.STRING.flatXmap(
                s -> s.startsWith("#") && Key.parseable(s.substring(1))
                        ? DataResult.success(TagKey.withRegistry(registry, Key.key(s.substring(1))))
                        : DataResult.error(() -> "Expected a #tag, got: " + s),
                tag -> checkRegistry(registry, tag.registry()).map(_ -> "#" + tag.key().asString()));
    }

    /**
     * {@return a tag of {@code registry}, as a {@code namespace:value} string without {@code #}}
     */
    public static <T> Codec<TagKey<T>> tagId(final RegistryKey<T> registry) {
        return CommonCodecs.KEY_CODEC.flatComapMap(
                key -> TagKey.withRegistry(registry, key),
                tag -> checkRegistry(registry, tag.registry()).map(_ -> tag.key()));
    }

    /**
     * {@return a set of keys of {@code registry}: a {@code #namespace:value} tag, a key, or a list of keys}
     */
    public static <T> Codec<KeySet<T>> keySet(final RegistryKey<T> registry) {
        final Codec<List<TypedKey<T>>> keys = Codec.either(key(registry), key(registry).listOf()).xmap(
                either -> either.map(List::of, list -> list),
                list -> list.size() == 1 ? Either.left(list.getFirst()) : Either.right(list));
        return Codec.either(tag(registry), keys).xmap(
                either -> either.<KeySet<T>>map(KeySetImpl::ofTag, KeySetImpl::of),
                set -> set.tag().<Either<TagKey<T>, List<TypedKey<T>>>>map(Either::left)
                        .orElseGet(() -> Either.right(List.copyOf(set.keys()))));
    }

    /**
     * {@return a reference: a key string, or the value inline}
     *
     * @param inline the codec of a value given inline
     */
    public static <T> Codec<Reference<T>> reference(final RegistryKey<T> registry, final Codec<T> inline) {
        return Codec.either(key(registry), inline).xmap(
                either -> either.<Reference<T>>map(key -> key, Reference::inline),
                reference -> switch (reference) {
                    case final TypedKey<T> key -> Either.left(key);
                    case Reference.Inline<T>(final T value) -> Either.right(value);
                });
    }

    /**
     * {@return a key of {@code registry}, as its network ID}
     */
    public static <T> NetworkCodec<PacketBuffer, TypedKey<T>> networkKey(final ServerRegistry<T> registry) {
        return NetworkCodec.of(
                buf -> byNetworkId(registry, buf.readVarInt()),
                (buf, key) -> buf.writeVarInt(networkId(registry, key)));
    }

    /**
     * {@return a reference: its network ID plus one, or {@code 0} followed by the value inline}
     *
     * @param inline the codec of a value given inline
     */
    public static <T> NetworkCodec<CodecAwarePacketBuffer, Reference<T>> networkReference(final ServerRegistry<T> registry, final NetworkCodec<CodecAwarePacketBuffer, T> inline) {
        return RegistryNetworkCodecs.reference(registry.registryKey(), inline);
    }

    private static <T> DataResult<RegistryKey<T>> checkRegistry(final RegistryKey<T> registry, final RegistryKey<T> other) {
        return registry.equals(other)
                ? DataResult.success(registry)
                : DataResult.error(() -> "A key of the registry " + other.key().asString()
                        + " was used on the registry " + registry.key().asString());
    }

    private static <T> int networkId(final ServerRegistry<T> registry, final TypedKey<T> key) {
        final int id = registry.networkId(key);
        if (id < 0) {
            throw new IllegalArgumentException("Nothing is registered under " + key + " in " + registry.name().asString());
        }
        return id;
    }

    private static <T> TypedKey<T> byNetworkId(final ServerRegistry<T> registry, final int id) {
        final TypedKey<T> key = registry.byNetworkId(id);
        if (key == null) {
            throw new IllegalArgumentException("No entry with the network ID " + id + " in " + registry.name().asString());
        }
        return key;
    }
}
