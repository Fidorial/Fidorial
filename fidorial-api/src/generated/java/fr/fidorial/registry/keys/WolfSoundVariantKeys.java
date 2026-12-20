package fr.fidorial.registry.keys;

import fr.fidorial.annotation.MinecraftData;
import fr.fidorial.entity.variant.WolfSoundVariantDefinition;
import fr.fidorial.registry.RegistryKey;
import fr.fidorial.registry.TypedKey;
import java.util.List;
import java.util.stream.Stream;
import net.kyori.adventure.key.KeyPattern;

/// Typed keys for entries in the `minecraft:wolf_sound_variant` registry.
@MinecraftData
public final class WolfSoundVariantKeys {
    /// Key for `minecraft:angry`.
    public static final TypedKey<WolfSoundVariantDefinition> ANGRY = create("angry");

    /// Key for `minecraft:big`.
    public static final TypedKey<WolfSoundVariantDefinition> BIG = create("big");

    /// Key for `minecraft:classic`.
    public static final TypedKey<WolfSoundVariantDefinition> CLASSIC = create("classic");

    /// Key for `minecraft:cute`.
    public static final TypedKey<WolfSoundVariantDefinition> CUTE = create("cute");

    /// Key for `minecraft:grumpy`.
    public static final TypedKey<WolfSoundVariantDefinition> GRUMPY = create("grumpy");

    /// Key for `minecraft:puglin`.
    public static final TypedKey<WolfSoundVariantDefinition> PUGLIN = create("puglin");

    /// Key for `minecraft:sad`.
    public static final TypedKey<WolfSoundVariantDefinition> SAD = create("sad");

    private static final List<TypedKey<WolfSoundVariantDefinition>> VALUES = List.of(
        ANGRY,
        BIG,
        CLASSIC,
        CUTE,
        GRUMPY,
        PUGLIN,
        SAD
    );

    private WolfSoundVariantKeys() {
        throw new UnsupportedOperationException("WolfSoundVariantKeys cannot be instantiated.");
    }

    private static TypedKey<WolfSoundVariantDefinition> create(@KeyPattern final String value) {
        return TypedKey.withRegistry(RegistryKey.WOLF_SOUND_VARIANT, value);
    }

    /// Returns a stream containing all keys declared by this class.
    ///
    /// @return a stream of registry keys
    public static Stream<TypedKey<WolfSoundVariantDefinition>> values() {
        return VALUES.stream();
    }
}
