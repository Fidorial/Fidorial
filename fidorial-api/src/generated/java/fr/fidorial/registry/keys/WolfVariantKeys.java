package fr.fidorial.registry.keys;

import fr.fidorial.annotation.MinecraftData;
import fr.fidorial.entity.variant.WolfVariantDefinition;
import fr.fidorial.registry.RegistryKey;
import fr.fidorial.registry.TypedKey;
import java.util.List;
import java.util.stream.Stream;
import net.kyori.adventure.key.KeyPattern;

/// Typed keys for entries in the `minecraft:wolf_variant` registry.
@MinecraftData
public final class WolfVariantKeys {
    /// Key for `minecraft:ashen`.
    public static final TypedKey<WolfVariantDefinition> ASHEN = create("ashen");

    /// Key for `minecraft:black`.
    public static final TypedKey<WolfVariantDefinition> BLACK = create("black");

    /// Key for `minecraft:chestnut`.
    public static final TypedKey<WolfVariantDefinition> CHESTNUT = create("chestnut");

    /// Key for `minecraft:pale`.
    public static final TypedKey<WolfVariantDefinition> PALE = create("pale");

    /// Key for `minecraft:rusty`.
    public static final TypedKey<WolfVariantDefinition> RUSTY = create("rusty");

    /// Key for `minecraft:snowy`.
    public static final TypedKey<WolfVariantDefinition> SNOWY = create("snowy");

    /// Key for `minecraft:spotted`.
    public static final TypedKey<WolfVariantDefinition> SPOTTED = create("spotted");

    /// Key for `minecraft:striped`.
    public static final TypedKey<WolfVariantDefinition> STRIPED = create("striped");

    /// Key for `minecraft:woods`.
    public static final TypedKey<WolfVariantDefinition> WOODS = create("woods");

    private static final List<TypedKey<WolfVariantDefinition>> VALUES = List.of(
        ASHEN,
        BLACK,
        CHESTNUT,
        PALE,
        RUSTY,
        SNOWY,
        SPOTTED,
        STRIPED,
        WOODS
    );

    private WolfVariantKeys() {
        throw new UnsupportedOperationException("WolfVariantKeys cannot be instantiated.");
    }

    private static TypedKey<WolfVariantDefinition> create(@KeyPattern final String value) {
        return TypedKey.withRegistry(RegistryKey.WOLF_VARIANT, value);
    }

    /// Returns a stream containing all keys declared by this class.
    ///
    /// @return a stream of registry keys
    public static Stream<TypedKey<WolfVariantDefinition>> values() {
        return VALUES.stream();
    }
}
