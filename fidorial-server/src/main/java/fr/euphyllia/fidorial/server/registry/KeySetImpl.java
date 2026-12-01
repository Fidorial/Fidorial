package fr.euphyllia.fidorial.server.registry;

import fr.fidorial.registry.KeySet;
import fr.fidorial.registry.TagKey;
import fr.fidorial.registry.TypedKey;
import org.jspecify.annotations.Nullable;

import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Optional;
import java.util.Set;

/**
 * Server implementation of {@link KeySet}.
 *
 * @param tagKey  the tag, {@code null} for a list
 * @param entries the listed keys, in order, empty for a tag
 * @param <T>     the type of the entries
 */
public record KeySetImpl<T>(@Nullable TagKey<T> tagKey, Set<TypedKey<T>> entries) implements KeySet<T> {

    private static final KeySetImpl<?> EMPTY = new KeySetImpl<>(null, Set.of());

    public KeySetImpl {
        entries = Collections.unmodifiableSet(new LinkedHashSet<>(entries));
        if (tagKey != null && !entries.isEmpty()) {
            throw new IllegalArgumentException("A key set is either a tag or a list");
        }
    }

    @SuppressWarnings("unchecked")
    public static <T> KeySetImpl<T> empty() {
        return (KeySetImpl<T>) EMPTY;
    }

    public static <T> KeySetImpl<T> ofTag(final TagKey<T> tag) {
        return new KeySetImpl<>(tag, Set.of());
    }

    public static <T> KeySetImpl<T> of(final Collection<TypedKey<T>> keys) {
        return new KeySetImpl<>(null, new LinkedHashSet<>(keys));
    }

    @Override
    public Optional<TagKey<T>> tag() {
        return Optional.ofNullable(tagKey);
    }

    @Override
    public Set<TypedKey<T>> keys() {
        return entries;
    }
}
