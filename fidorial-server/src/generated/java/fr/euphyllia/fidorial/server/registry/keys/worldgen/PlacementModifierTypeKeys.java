package fr.euphyllia.fidorial.server.registry.keys.worldgen;

import fr.euphyllia.fidorial.server.registry.ServerRegistryKey;
import fr.euphyllia.fidorial.server.registry.data.worldgen.PlacementModifierType;
import fr.fidorial.annotation.MinecraftData;
import fr.fidorial.registry.TypedKey;
import java.util.List;
import java.util.stream.Stream;
import net.kyori.adventure.key.KeyPattern;

/**
 * Typed keys for entries in the {@code minecraft:worldgen/placement_modifier_type} registry.
 */
@MinecraftData
public final class PlacementModifierTypeKeys {
    /**
     * Key for {@code minecraft:biome}.
     */
    public static final TypedKey<PlacementModifierType> BIOME = create("biome");

    /**
     * Key for {@code minecraft:block_predicate_filter}.
     */
    public static final TypedKey<PlacementModifierType> BLOCK_PREDICATE_FILTER = create("block_predicate_filter");

    /**
     * Key for {@code minecraft:count}.
     */
    public static final TypedKey<PlacementModifierType> COUNT = create("count");

    /**
     * Key for {@code minecraft:count_on_every_layer}.
     */
    public static final TypedKey<PlacementModifierType> COUNT_ON_EVERY_LAYER = create("count_on_every_layer");

    /**
     * Key for {@code minecraft:cuboid}.
     */
    public static final TypedKey<PlacementModifierType> CUBOID = create("cuboid");

    /**
     * Key for {@code minecraft:environment_scan}.
     */
    public static final TypedKey<PlacementModifierType> ENVIRONMENT_SCAN = create("environment_scan");

    /**
     * Key for {@code minecraft:fixed_placement}.
     */
    public static final TypedKey<PlacementModifierType> FIXED_PLACEMENT = create("fixed_placement");

    /**
     * Key for {@code minecraft:height_range}.
     */
    public static final TypedKey<PlacementModifierType> HEIGHT_RANGE = create("height_range");

    /**
     * Key for {@code minecraft:heightmap}.
     */
    public static final TypedKey<PlacementModifierType> HEIGHTMAP = create("heightmap");

    /**
     * Key for {@code minecraft:in_square}.
     */
    public static final TypedKey<PlacementModifierType> IN_SQUARE = create("in_square");

    /**
     * Key for {@code minecraft:noise_based_count}.
     */
    public static final TypedKey<PlacementModifierType> NOISE_BASED_COUNT = create("noise_based_count");

    /**
     * Key for {@code minecraft:noise_threshold_count}.
     */
    public static final TypedKey<PlacementModifierType> NOISE_THRESHOLD_COUNT = create("noise_threshold_count");

    /**
     * Key for {@code minecraft:offset}.
     */
    public static final TypedKey<PlacementModifierType> OFFSET = create("offset");

    /**
     * Key for {@code minecraft:random_chance}.
     */
    public static final TypedKey<PlacementModifierType> RANDOM_CHANCE = create("random_chance");

    /**
     * Key for {@code minecraft:randomly_selected}.
     */
    public static final TypedKey<PlacementModifierType> RANDOMLY_SELECTED = create("randomly_selected");

    /**
     * Key for {@code minecraft:rarity_filter}.
     */
    public static final TypedKey<PlacementModifierType> RARITY_FILTER = create("rarity_filter");

    /**
     * Key for {@code minecraft:surface_relative_threshold_filter}.
     */
    public static final TypedKey<PlacementModifierType> SURFACE_RELATIVE_THRESHOLD_FILTER = create("surface_relative_threshold_filter");

    /**
     * Key for {@code minecraft:surface_water_depth_filter}.
     */
    public static final TypedKey<PlacementModifierType> SURFACE_WATER_DEPTH_FILTER = create("surface_water_depth_filter");

    private static final List<TypedKey<PlacementModifierType>> VALUES = List.of(
        BIOME,
        BLOCK_PREDICATE_FILTER,
        COUNT,
        COUNT_ON_EVERY_LAYER,
        CUBOID,
        ENVIRONMENT_SCAN,
        FIXED_PLACEMENT,
        HEIGHT_RANGE,
        HEIGHTMAP,
        IN_SQUARE,
        NOISE_BASED_COUNT,
        NOISE_THRESHOLD_COUNT,
        OFFSET,
        RANDOM_CHANCE,
        RANDOMLY_SELECTED,
        RARITY_FILTER,
        SURFACE_RELATIVE_THRESHOLD_FILTER,
        SURFACE_WATER_DEPTH_FILTER
    );

    private PlacementModifierTypeKeys() {
        throw new UnsupportedOperationException("PlacementModifierTypeKeys cannot be instantiated.");
    }

    private static TypedKey<PlacementModifierType> create(@KeyPattern final String value) {
        return TypedKey.withRegistry(ServerRegistryKey.PLACEMENT_MODIFIER_TYPE, value);
    }

    /**
     * Returns a stream containing all keys declared by this class.
     *
     * @return a stream of registry keys
     */
    public static Stream<TypedKey<PlacementModifierType>> values() {
        return VALUES.stream();
    }
}
