package fr.fidorial.registry.keys;

import fr.fidorial.annotation.MinecraftData;
import fr.fidorial.entity.variant.PigVariantDefinition;
import fr.fidorial.registry.RegistryKey;
import fr.fidorial.registry.TypedKey;
import java.util.List;
import java.util.stream.Stream;
import net.kyori.adventure.key.KeyPattern;

/**
 * Typed keys for entries in the {@code minecraft:pig_variant} registry.
 */
@MinecraftData
public final class PigVariantKeys {
    /**
     * Key for {@code minecraft:cold}.
     */
    public static final TypedKey<PigVariantDefinition> COLD = create("cold");

    /**
     * Key for {@code minecraft:temperate}.
     */
    public static final TypedKey<PigVariantDefinition> TEMPERATE = create("temperate");

    /**
     * Key for {@code minecraft:warm}.
     */
    public static final TypedKey<PigVariantDefinition> WARM = create("warm");

    private static final List<TypedKey<PigVariantDefinition>> VALUES = List.of(
        COLD,
        TEMPERATE,
        WARM
    );

    private PigVariantKeys() {
        throw new UnsupportedOperationException("PigVariantKeys cannot be instantiated.");
    }

    private static TypedKey<PigVariantDefinition> create(@KeyPattern final String value) {
        return TypedKey.withRegistry(RegistryKey.PIG_VARIANT, value);
    }

    /**
     * Returns a stream containing all keys declared by this class.
     *
     * @return a stream of registry keys
     */
    public static Stream<TypedKey<PigVariantDefinition>> values() {
        return VALUES.stream();
    }
}
