package fr.fidorial.registry.keys;

import fr.fidorial.annotation.MinecraftData;
import fr.fidorial.entity.variant.CatSoundVariantDefinition;
import fr.fidorial.registry.RegistryKey;
import fr.fidorial.registry.TypedKey;
import java.util.List;
import java.util.stream.Stream;
import net.kyori.adventure.key.KeyPattern;

/**
 * Typed keys for entries in the {@code minecraft:cat_sound_variant} registry.
 */
@MinecraftData
public final class CatSoundVariantKeys {
    /**
     * Key for {@code minecraft:classic}.
     */
    public static final TypedKey<CatSoundVariantDefinition> CLASSIC = create("classic");

    /**
     * Key for {@code minecraft:royal}.
     */
    public static final TypedKey<CatSoundVariantDefinition> ROYAL = create("royal");

    private static final List<TypedKey<CatSoundVariantDefinition>> VALUES = List.of(
        CLASSIC,
        ROYAL
    );

    private CatSoundVariantKeys() {
        throw new UnsupportedOperationException("CatSoundVariantKeys cannot be instantiated.");
    }

    private static TypedKey<CatSoundVariantDefinition> create(@KeyPattern final String value) {
        return TypedKey.withRegistry(RegistryKey.CAT_SOUND_VARIANT, value);
    }

    /**
     * Returns a stream containing all keys declared by this class.
     *
     * @return a stream of registry keys
     */
    public static Stream<TypedKey<CatSoundVariantDefinition>> values() {
        return VALUES.stream();
    }
}
