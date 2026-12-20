package fr.fidorial.registry.keys;

import fr.fidorial.annotation.MinecraftData;
import fr.fidorial.entity.variant.CowVariantDefinition;
import fr.fidorial.registry.RegistryKey;
import fr.fidorial.registry.TypedKey;
import java.util.List;
import java.util.stream.Stream;
import net.kyori.adventure.key.KeyPattern;

/**
 * Typed keys for entries in the {@code minecraft:cow_variant} registry.
 */
@MinecraftData
public final class CowVariantKeys {
    /**
     * Key for {@code minecraft:cold}.
     */
    public static final TypedKey<CowVariantDefinition> COLD = create("cold");

    /**
     * Key for {@code minecraft:temperate}.
     */
    public static final TypedKey<CowVariantDefinition> TEMPERATE = create("temperate");

    /**
     * Key for {@code minecraft:warm}.
     */
    public static final TypedKey<CowVariantDefinition> WARM = create("warm");

    private static final List<TypedKey<CowVariantDefinition>> VALUES = List.of(
        COLD,
        TEMPERATE,
        WARM
    );

    private CowVariantKeys() {
        throw new UnsupportedOperationException("CowVariantKeys cannot be instantiated.");
    }

    private static TypedKey<CowVariantDefinition> create(@KeyPattern final String value) {
        return TypedKey.withRegistry(RegistryKey.COW_VARIANT, value);
    }

    /**
     * Returns a stream containing all keys declared by this class.
     *
     * @return a stream of registry keys
     */
    public static Stream<TypedKey<CowVariantDefinition>> values() {
        return VALUES.stream();
    }
}
