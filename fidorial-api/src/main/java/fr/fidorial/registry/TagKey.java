package fr.fidorial.registry;

import net.kyori.adventure.key.Key;
import net.kyori.adventure.key.KeyPattern;

/// A tag bound to the registry its members belong to.
///
/// It is not a [Key]: use [#key()] to get the plain key of the tag, without the leading
/// `#`. Two tag keys are equal when they have the same registry and the same key, and a tag
/// key never equals a [TypedKey], even one with the same namespace and value.
///
/// @param <T> the type of the members
/// @since 0.1.0
public sealed interface TagKey<T> permits TagKeyImpl {

    /// {@return a tag of the given registry}
    ///
    /// @param registry the registry
    /// @param key      the key of the tag
    /// @param <T>      the type of the members
    /// @since 0.1.0
    static <T> TagKey<T> withRegistry(final RegistryKey<T> registry, final Key key) {
        return new TagKeyImpl<>(registry, key);
    }

    /// {@return a tag of the given registry}
    ///
    /// @param registry the registry
    /// @param key      the key of the tag, for instance `minecraft:logs`
    /// @param <T>      the type of the members
    /// @since 0.1.0
    static <T> TagKey<T> withRegistry(final RegistryKey<T> registry, @KeyPattern final String key) {
        return new TagKeyImpl<>(registry, Key.key(key));
    }

    /// {@return the registry of the tag}
    ///
    /// @since 0.1.0
    RegistryKey<T> registry();

    /// {@return the plain key of the tag, without the registry}
    ///
    /// @since 0.1.0
    Key key();
}
