package fr.fidorial.item.data;

import com.google.common.base.Preconditions;
import fr.fidorial.registry.RegistryKey;
import fr.fidorial.registry.TypedKey;
import org.jspecify.annotations.Nullable;


/**
 * A kind of data an item stack may carry, such as its lore or maximum damage.
 *
 * @param <T> the type of the value
 * @since 0.1.0
 */
public final class DataComponentType<T> {

    private final TypedKey<DataComponentType<?>> key;
    private final Class<? super T> valueType;
    private final @Nullable RegistryKey<?> registry;
    private final boolean persistent;

    private DataComponentType(final TypedKey<DataComponentType<?>> key, final Class<? super T> valueType,
                              final @Nullable RegistryKey<?> registry, final boolean persistent) {
        Preconditions.checkArgument(key != null, "The key of a data component type must not be null");
        Preconditions.checkArgument(valueType != null, "The value type of a data component type must not be null");
        this.key = key;
        this.valueType = valueType;
        this.registry = registry;
        this.persistent = persistent;
    }


    /**
     * Creates a component type that is both sent to clients and written to disk.
     *
     * @param key       registry key, e.g. {@code minecraft:lore}
     * @param valueType the class of the value this component carries
     * @param <T>       the value this component carries
     * @return a new component type
     */
    public static <T> DataComponentType<T> of(final TypedKey<DataComponentType<?>> key, final Class<T> valueType) {
        return new DataComponentType<>(key, valueType, null, true);
    }

    /**
     * Creates a component type whose value is an entry of {@code registry}, that is both sent to clients and written to disk.
     *
     * @param key       registry key, e.g. {@code minecraft:wolf_variant}
     * @param registry  the registry of the entries this component carries
     * @param <T>       the type of the registry values
     * @return a new component type
     */
    public static <T> DataComponentType<TypedKey<T>> ofRegistry(final TypedKey<DataComponentType<?>> key, final RegistryKey<T> registry) {
        Preconditions.checkArgument(registry != null, "The registry of a data component type must not be null");
        return new DataComponentType<>(key, TypedKey.class, registry, true);
    }

    /**
     * @return {@code true} if this component survives a server restart
     */
    public boolean persistent() {
        return persistent;
    }

    /**
     * @return the key of this component type
     */
    public TypedKey<DataComponentType<?>> key() {
        return key;
    }

    /**
     * @param value the value to check
     * @return {@code true} if {@code value} can be a value of this component
     */
    public boolean accepts(final Object value) {
        return valueType.isInstance(value)
                && (registry == null || value instanceof final TypedKey<?> entry && entry.registry().equals(registry));
    }

    /**
     * Narrows an untyped value to this component's value type.
     *
     * @param value the value to cast
     * @return the value, typed
     * @throws ClassCastException if {@code value} is not a value of this component
     */
    @SuppressWarnings("unchecked")
    public T cast(final Object value) {
        if (!accepts(value)) {
            throw new ClassCastException(value + " is not a value of the data component " + this);
        }
        return (T) value;
    }

    @Override
    public boolean equals(final @Nullable Object o) {
        return this == o || (o instanceof final DataComponentType<?> other && key.equals(other.key));
    }

    @Override
    public int hashCode() {
        return key.hashCode();
    }

    @Override
    public String toString() {
        return key.key().asString();
    }
}
