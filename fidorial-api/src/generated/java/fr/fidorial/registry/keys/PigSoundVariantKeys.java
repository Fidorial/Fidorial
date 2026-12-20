package fr.fidorial.registry.keys;

import fr.fidorial.annotation.MinecraftData;
import fr.fidorial.entity.variant.PigSoundVariantDefinition;
import fr.fidorial.registry.RegistryKey;
import fr.fidorial.registry.TypedKey;
import java.util.List;
import java.util.stream.Stream;
import net.kyori.adventure.key.KeyPattern;

/// Typed keys for entries in the `minecraft:pig_sound_variant` registry.
@MinecraftData
public final class PigSoundVariantKeys {
    /// Key for `minecraft:big`.
    public static final TypedKey<PigSoundVariantDefinition> BIG = create("big");

    /// Key for `minecraft:classic`.
    public static final TypedKey<PigSoundVariantDefinition> CLASSIC = create("classic");

    /// Key for `minecraft:mini`.
    public static final TypedKey<PigSoundVariantDefinition> MINI = create("mini");

    private static final List<TypedKey<PigSoundVariantDefinition>> VALUES = List.of(
        BIG,
        CLASSIC,
        MINI
    );

    private PigSoundVariantKeys() {
        throw new UnsupportedOperationException("PigSoundVariantKeys cannot be instantiated.");
    }

    private static TypedKey<PigSoundVariantDefinition> create(@KeyPattern final String value) {
        return TypedKey.withRegistry(RegistryKey.PIG_SOUND_VARIANT, value);
    }

    /// Returns a stream containing all keys declared by this class.
    ///
    /// @return a stream of registry keys
    public static Stream<TypedKey<PigSoundVariantDefinition>> values() {
        return VALUES.stream();
    }
}
