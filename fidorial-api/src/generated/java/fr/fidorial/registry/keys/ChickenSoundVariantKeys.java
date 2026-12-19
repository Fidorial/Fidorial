package fr.fidorial.registry.keys;

import fr.fidorial.annotation.MinecraftData;
import fr.fidorial.entity.variant.ChickenSoundVariantDefinition;
import fr.fidorial.registry.RegistryKey;
import fr.fidorial.registry.TypedKey;
import java.util.List;
import java.util.stream.Stream;
import net.kyori.adventure.key.KeyPattern;

/**
 * Typed keys for entries in the {@code minecraft:chicken_sound_variant} registry.
 */
@MinecraftData
public final class ChickenSoundVariantKeys {
    /**
     * Key for {@code minecraft:classic}.
     */
    public static final TypedKey<ChickenSoundVariantDefinition> CLASSIC = create("classic");

    /**
     * Key for {@code minecraft:picky}.
     */
    public static final TypedKey<ChickenSoundVariantDefinition> PICKY = create("picky");

    private static final List<TypedKey<ChickenSoundVariantDefinition>> VALUES = List.of(
        CLASSIC,
        PICKY
    );

    private ChickenSoundVariantKeys() {
        throw new UnsupportedOperationException("ChickenSoundVariantKeys cannot be instantiated.");
    }

    private static TypedKey<ChickenSoundVariantDefinition> create(@KeyPattern final String value) {
        return TypedKey.withRegistry(RegistryKey.CHICKEN_SOUND_VARIANT, value);
    }

    /**
     * Returns a stream containing all keys declared by this class.
     *
     * @return a stream of registry keys
     */
    public static Stream<TypedKey<ChickenSoundVariantDefinition>> values() {
        return VALUES.stream();
    }
}
