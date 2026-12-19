package fr.fidorial.registry.keys;

import fr.fidorial.annotation.MinecraftData;
import fr.fidorial.entity.variant.ChickenVariantDefinition;
import fr.fidorial.registry.RegistryKey;
import fr.fidorial.registry.TypedKey;
import java.util.List;
import java.util.stream.Stream;
import net.kyori.adventure.key.KeyPattern;

/**
 * Typed keys for entries in the {@code minecraft:chicken_variant} registry.
 */
@MinecraftData
public final class ChickenVariantKeys {
    /**
     * Key for {@code minecraft:cold}.
     */
    public static final TypedKey<ChickenVariantDefinition> COLD = create("cold");

    /**
     * Key for {@code minecraft:temperate}.
     */
    public static final TypedKey<ChickenVariantDefinition> TEMPERATE = create("temperate");

    /**
     * Key for {@code minecraft:warm}.
     */
    public static final TypedKey<ChickenVariantDefinition> WARM = create("warm");

    private static final List<TypedKey<ChickenVariantDefinition>> VALUES = List.of(
        COLD,
        TEMPERATE,
        WARM
    );

    private ChickenVariantKeys() {
        throw new UnsupportedOperationException("ChickenVariantKeys cannot be instantiated.");
    }

    private static TypedKey<ChickenVariantDefinition> create(@KeyPattern final String value) {
        return TypedKey.withRegistry(RegistryKey.CHICKEN_VARIANT, value);
    }

    /**
     * Returns a stream containing all keys declared by this class.
     *
     * @return a stream of registry keys
     */
    public static Stream<TypedKey<ChickenVariantDefinition>> values() {
        return VALUES.stream();
    }
}
