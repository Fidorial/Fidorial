package fr.euphyllia.fidorial.server.world.structure;

import com.google.common.base.Preconditions;
import fr.fidorial.registry.RegistryKey;
import fr.fidorial.registry.TypedKey;
import net.kyori.adventure.key.InvalidKeyException;
import net.kyori.adventure.key.Key;
import org.jspecify.annotations.Nullable;

public final class Keys {

    // Jigsaw names, which no registry holds
    public static final Key EMPTY = Key.key("empty");
    public static final Key BOTTOM = Key.key("bottom");

    private Keys() {
    }

    public static @Nullable Key parse(final @Nullable String raw) {
        if (raw == null) {
            return null;
        }
        final String trimmed = raw.strip();
        if (trimmed.isEmpty()) {
            return null;
        }
        try {
            return Key.key(trimmed);
        } catch (final InvalidKeyException | IllegalArgumentException _) {
            return null;
        }
    }

    public static Key parseOr(final @Nullable String raw, final Key fallback) {
        final Key key = parse(raw);
        return key == null ? fallback : key;
    }

    public static <T> @Nullable TypedKey<T> parse(final RegistryKey<T> registry, final @Nullable String raw) {
        final Key key = parse(raw);
        return key == null ? null : TypedKey.withRegistry(registry, key);
    }

    public static <T> TypedKey<T> parseOr(final RegistryKey<T> registry, final @Nullable String raw, final TypedKey<T> fallback) {
        final TypedKey<T> key = parse(registry, raw);
        return key == null ? fallback : key;
    }

    public static <T> TypedKey<T> require(final RegistryKey<T> registry, final @Nullable String raw) {
        final TypedKey<T> key = parse(registry, raw);
        Preconditions.checkArgument(key != null, "Expected a key, got '%s'", raw);
        return key;
    }
}
