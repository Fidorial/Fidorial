package fr.euphyllia.fidorial.server.registry.keys.worldgen;

import fr.euphyllia.fidorial.server.registry.ServerRegistryKey;
import fr.euphyllia.fidorial.server.registry.data.worldgen.MaterialConditionType;
import fr.fidorial.annotation.MinecraftData;
import fr.fidorial.registry.TypedKey;
import java.util.List;
import java.util.stream.Stream;
import net.kyori.adventure.key.KeyPattern;

/**
 * Typed keys for entries in the {@code minecraft:worldgen/material_condition_type} registry.
 */
@MinecraftData
public final class MaterialConditionTypeKeys {
    /**
     * Key for {@code minecraft:above_preliminary_surface}.
     */
    public static final TypedKey<MaterialConditionType> ABOVE_PRELIMINARY_SURFACE = create("above_preliminary_surface");

    /**
     * Key for {@code minecraft:biome}.
     */
    public static final TypedKey<MaterialConditionType> BIOME = create("biome");

    /**
     * Key for {@code minecraft:hole}.
     */
    public static final TypedKey<MaterialConditionType> HOLE = create("hole");

    /**
     * Key for {@code minecraft:noise_threshold}.
     */
    public static final TypedKey<MaterialConditionType> NOISE_THRESHOLD = create("noise_threshold");

    /**
     * Key for {@code minecraft:not}.
     */
    public static final TypedKey<MaterialConditionType> NOT = create("not");

    /**
     * Key for {@code minecraft:steep}.
     */
    public static final TypedKey<MaterialConditionType> STEEP = create("steep");

    /**
     * Key for {@code minecraft:stone_depth}.
     */
    public static final TypedKey<MaterialConditionType> STONE_DEPTH = create("stone_depth");

    /**
     * Key for {@code minecraft:temperature}.
     */
    public static final TypedKey<MaterialConditionType> TEMPERATURE = create("temperature");

    /**
     * Key for {@code minecraft:vertical_gradient}.
     */
    public static final TypedKey<MaterialConditionType> VERTICAL_GRADIENT = create("vertical_gradient");

    /**
     * Key for {@code minecraft:water}.
     */
    public static final TypedKey<MaterialConditionType> WATER = create("water");

    /**
     * Key for {@code minecraft:y_above}.
     */
    public static final TypedKey<MaterialConditionType> Y_ABOVE = create("y_above");

    private static final List<TypedKey<MaterialConditionType>> VALUES = List.of(
        ABOVE_PRELIMINARY_SURFACE,
        BIOME,
        HOLE,
        NOISE_THRESHOLD,
        NOT,
        STEEP,
        STONE_DEPTH,
        TEMPERATURE,
        VERTICAL_GRADIENT,
        WATER,
        Y_ABOVE
    );

    private MaterialConditionTypeKeys() {
        throw new UnsupportedOperationException("MaterialConditionTypeKeys cannot be instantiated.");
    }

    private static TypedKey<MaterialConditionType> create(@KeyPattern final String value) {
        return TypedKey.withRegistry(ServerRegistryKey.MATERIAL_CONDITION_TYPE, value);
    }

    /**
     * Returns a stream containing all keys declared by this class.
     *
     * @return a stream of registry keys
     */
    public static Stream<TypedKey<MaterialConditionType>> values() {
        return VALUES.stream();
    }
}
