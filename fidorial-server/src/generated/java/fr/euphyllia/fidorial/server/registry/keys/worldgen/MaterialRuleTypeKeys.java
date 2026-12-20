package fr.euphyllia.fidorial.server.registry.keys.worldgen;

import fr.euphyllia.fidorial.server.registry.ServerRegistryKey;
import fr.euphyllia.fidorial.server.registry.data.worldgen.MaterialRuleType;
import fr.fidorial.annotation.MinecraftData;
import fr.fidorial.registry.TypedKey;
import java.util.List;
import java.util.stream.Stream;
import net.kyori.adventure.key.KeyPattern;

/// Typed keys for entries in the `minecraft:worldgen/material_rule_type` registry.
@MinecraftData
public final class MaterialRuleTypeKeys {
    /// Key for `minecraft:bandlands`.
    public static final TypedKey<MaterialRuleType> BANDLANDS = create("bandlands");

    /// Key for `minecraft:block`.
    public static final TypedKey<MaterialRuleType> BLOCK = create("block");

    /// Key for `minecraft:condition`.
    public static final TypedKey<MaterialRuleType> CONDITION = create("condition");

    /// Key for `minecraft:ore_vein`.
    public static final TypedKey<MaterialRuleType> ORE_VEIN = create("ore_vein");

    /// Key for `minecraft:sequence`.
    public static final TypedKey<MaterialRuleType> SEQUENCE = create("sequence");

    private static final List<TypedKey<MaterialRuleType>> VALUES = List.of(
        BANDLANDS,
        BLOCK,
        CONDITION,
        ORE_VEIN,
        SEQUENCE
    );

    private MaterialRuleTypeKeys() {
        throw new UnsupportedOperationException("MaterialRuleTypeKeys cannot be instantiated.");
    }

    private static TypedKey<MaterialRuleType> create(@KeyPattern final String value) {
        return TypedKey.withRegistry(ServerRegistryKey.MATERIAL_RULE_TYPE, value);
    }

    /// Returns a stream containing all keys declared by this class.
    ///
    /// @return a stream of registry keys
    public static Stream<TypedKey<MaterialRuleType>> values() {
        return VALUES.stream();
    }
}
