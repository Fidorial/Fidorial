package fr.fidorial.registry.keys;

import fr.fidorial.annotation.MinecraftData;
import fr.fidorial.entity.variant.CowSoundVariantDefinition;
import fr.fidorial.registry.RegistryKey;
import fr.fidorial.registry.TypedKey;
import java.util.List;
import java.util.stream.Stream;
import net.kyori.adventure.key.KeyPattern;

/**
 * Typed keys for entries in the {@code minecraft:cow_sound_variant} registry.
 */
@MinecraftData
public final class CowSoundVariantKeys {
    /**
     * Key for {@code minecraft:classic}.
     */
    public static final TypedKey<CowSoundVariantDefinition> CLASSIC = create("classic");

    /**
     * Key for {@code minecraft:moody}.
     */
    public static final TypedKey<CowSoundVariantDefinition> MOODY = create("moody");

    private static final List<TypedKey<CowSoundVariantDefinition>> VALUES = List.of(
        CLASSIC,
        MOODY
    );

    private CowSoundVariantKeys() {
        throw new UnsupportedOperationException("CowSoundVariantKeys cannot be instantiated.");
    }

    private static TypedKey<CowSoundVariantDefinition> create(@KeyPattern final String value) {
        return TypedKey.withRegistry(RegistryKey.COW_SOUND_VARIANT, value);
    }

    /**
     * Returns a stream containing all keys declared by this class.
     *
     * @return a stream of registry keys
     */
    public static Stream<TypedKey<CowSoundVariantDefinition>> values() {
        return VALUES.stream();
    }
}
