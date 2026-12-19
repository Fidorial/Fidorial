package fr.euphyllia.fidorial.server.codecs.networking;

import fr.euphyllia.fidorial.server.network.serialization.CodecAwarePacketBuffer;
import fr.euphyllia.fidorial.server.registry.ServerRegistry;
import fr.fidorial.registry.Reference;
import fr.fidorial.registry.RegistryKey;
import fr.fidorial.registry.TypedKey;
import io.netty.handler.codec.DecoderException;
import io.netty.handler.codec.EncoderException;

/**
 * Codecs for registry entries, which need a {@link CodecAwarePacketBuffer}.
 */
public final class RegistryNetworkCodecs {

    private RegistryNetworkCodecs() {
        throw new UnsupportedOperationException("RegistryNetworkCodecs cannot be instantiated.");
    }

    /// An entry of `registry` sent as its network ID.
    public static <T> NetworkCodec<CodecAwarePacketBuffer, TypedKey<T>> id(final RegistryKey<T> registry) {
        return NetworkCodec.of(
                buf -> byNetworkId(buf, registry, buf.readVarInt()),
                (buf, key) -> buf.writeVarInt(networkId(buf, registry, key)));
    }

    /// A reference to an entry of `registry`: its network ID plus one, or `0` followed by the value inline.
    public static <T> NetworkCodec<CodecAwarePacketBuffer, Reference<T>> reference(final RegistryKey<T> registry, final NetworkCodec<? super CodecAwarePacketBuffer, T> inline) {
        final NetworkEncoder<CodecAwarePacketBuffer, Reference<T>> encoder = referenceEncoder(registry, inline);
        return NetworkCodec.of(
                buf -> {
                    final int raw = buf.readVarInt();
                    return raw == 0 ? Reference.inline(inline.read(buf)) : byNetworkId(buf, registry, raw - 1);
                },
                encoder::write);
    }

    /// Writes a reference to an entry of `registry` the way [#reference] does, for values that are only ever sent.
    public static <T> NetworkEncoder<CodecAwarePacketBuffer, Reference<T>> referenceEncoder(final RegistryKey<T> registry, final NetworkEncoder<? super CodecAwarePacketBuffer, T> inline) {
        return (buf, reference) -> {
            switch (reference) {
                case final TypedKey<T> key -> buf.writeVarInt(networkId(buf, registry, key) + 1);
                case Reference.Inline<T>(final T value) -> {
                    buf.writeVarInt(0);
                    inline.write(buf, value);
                }
            }
        };
    }

    /// A reference to an entry of `registry` that is always sent as its network ID plus one, never inline.
    /// A `0`, which would start an inline value, is rejected.
    public static <T> NetworkCodec<CodecAwarePacketBuffer, TypedKey<T>> keyReference(final RegistryKey<T> registry) {
        return NetworkCodec.of(
                buf -> {
                    final int raw = buf.readVarInt();
                    if (raw == 0) {
                        throw new DecoderException("Inline " + registry.key().asString() + " entries are not supported");
                    }
                    return byNetworkId(buf, registry, raw - 1);
                },
                (buf, key) -> buf.writeVarInt(networkId(buf, registry, key) + 1));
    }

    private static <T> TypedKey<T> byNetworkId(final CodecAwarePacketBuffer buf, final RegistryKey<T> registry, final int id) {
        final TypedKey<T> key = registryOf(buf, registry).byNetworkId(id);
        if (key == null) {
            throw new DecoderException("Unknown " + registry.key().asString() + " network ID " + id);
        }
        return key;
    }

    private static <T> int networkId(final CodecAwarePacketBuffer buf, final RegistryKey<T> registry, final TypedKey<T> key) {
        final int id = registryOf(buf, registry).networkId(key);
        if (id < 0) {
            throw new EncoderException(key.key().asString() + " is not in " + registry.key().asString());
        }
        return id;
    }

    private static <T> ServerRegistry<T> registryOf(final CodecAwarePacketBuffer buf, final RegistryKey<T> registry) {
        return buf.registries().registry(registry);
    }
}
