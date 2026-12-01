package fr.euphyllia.fidorial.server.registry.keys.worldgen;

import fr.euphyllia.fidorial.server.registry.ServerRegistryKey;
import fr.euphyllia.fidorial.server.world.generation.noise.NoiseDefinition;
import fr.fidorial.annotation.MinecraftData;
import fr.fidorial.registry.TypedKey;
import java.util.List;
import java.util.stream.Stream;
import net.kyori.adventure.key.KeyPattern;

/**
 * Typed keys for entries in the {@code minecraft:worldgen/noise} registry.
 */
@MinecraftData
public final class NoiseKeys {
    /**
     * Key for {@code minecraft:aquifer_barrier}.
     */
    public static final TypedKey<NoiseDefinition> AQUIFER_BARRIER = create("aquifer_barrier");

    /**
     * Key for {@code minecraft:aquifer_fluid_level_floodedness}.
     */
    public static final TypedKey<NoiseDefinition> AQUIFER_FLUID_LEVEL_FLOODEDNESS = create("aquifer_fluid_level_floodedness");

    /**
     * Key for {@code minecraft:aquifer_fluid_level_spread}.
     */
    public static final TypedKey<NoiseDefinition> AQUIFER_FLUID_LEVEL_SPREAD = create("aquifer_fluid_level_spread");

    /**
     * Key for {@code minecraft:aquifer_lava}.
     */
    public static final TypedKey<NoiseDefinition> AQUIFER_LAVA = create("aquifer_lava");

    /**
     * Key for {@code minecraft:badlands_pillar}.
     */
    public static final TypedKey<NoiseDefinition> BADLANDS_PILLAR = create("badlands_pillar");

    /**
     * Key for {@code minecraft:badlands_pillar_roof}.
     */
    public static final TypedKey<NoiseDefinition> BADLANDS_PILLAR_ROOF = create("badlands_pillar_roof");

    /**
     * Key for {@code minecraft:badlands_surface}.
     */
    public static final TypedKey<NoiseDefinition> BADLANDS_SURFACE = create("badlands_surface");

    /**
     * Key for {@code minecraft:calcite}.
     */
    public static final TypedKey<NoiseDefinition> CALCITE = create("calcite");

    /**
     * Key for {@code minecraft:cave_cheese}.
     */
    public static final TypedKey<NoiseDefinition> CAVE_CHEESE = create("cave_cheese");

    /**
     * Key for {@code minecraft:cave_entrance}.
     */
    public static final TypedKey<NoiseDefinition> CAVE_ENTRANCE = create("cave_entrance");

    /**
     * Key for {@code minecraft:cave_layer}.
     */
    public static final TypedKey<NoiseDefinition> CAVE_LAYER = create("cave_layer");

    /**
     * Key for {@code minecraft:clay_bands_offset}.
     */
    public static final TypedKey<NoiseDefinition> CLAY_BANDS_OFFSET = create("clay_bands_offset");

    /**
     * Key for {@code minecraft:continentalness}.
     */
    public static final TypedKey<NoiseDefinition> CONTINENTALNESS = create("continentalness");

    /**
     * Key for {@code minecraft:continentalness_large}.
     */
    public static final TypedKey<NoiseDefinition> CONTINENTALNESS_LARGE = create("continentalness_large");

    /**
     * Key for {@code minecraft:erosion}.
     */
    public static final TypedKey<NoiseDefinition> EROSION = create("erosion");

    /**
     * Key for {@code minecraft:erosion_large}.
     */
    public static final TypedKey<NoiseDefinition> EROSION_LARGE = create("erosion_large");

    /**
     * Key for {@code minecraft:gravel}.
     */
    public static final TypedKey<NoiseDefinition> GRAVEL = create("gravel");

    /**
     * Key for {@code minecraft:gravel_layer}.
     */
    public static final TypedKey<NoiseDefinition> GRAVEL_LAYER = create("gravel_layer");

    /**
     * Key for {@code minecraft:ice}.
     */
    public static final TypedKey<NoiseDefinition> ICE = create("ice");

    /**
     * Key for {@code minecraft:ice_cave_gradient}.
     */
    public static final TypedKey<NoiseDefinition> ICE_CAVE_GRADIENT = create("ice_cave_gradient");

    /**
     * Key for {@code minecraft:iceberg_pillar}.
     */
    public static final TypedKey<NoiseDefinition> ICEBERG_PILLAR = create("iceberg_pillar");

    /**
     * Key for {@code minecraft:iceberg_pillar_roof}.
     */
    public static final TypedKey<NoiseDefinition> ICEBERG_PILLAR_ROOF = create("iceberg_pillar_roof");

    /**
     * Key for {@code minecraft:iceberg_surface}.
     */
    public static final TypedKey<NoiseDefinition> ICEBERG_SURFACE = create("iceberg_surface");

    /**
     * Key for {@code minecraft:jagged}.
     */
    public static final TypedKey<NoiseDefinition> JAGGED = create("jagged");

    /**
     * Key for {@code minecraft:nether/temperature}.
     */
    public static final TypedKey<NoiseDefinition> NETHER_TEMPERATURE = create("nether/temperature");

    /**
     * Key for {@code minecraft:nether/vegetation}.
     */
    public static final TypedKey<NoiseDefinition> NETHER_VEGETATION = create("nether/vegetation");

    /**
     * Key for {@code minecraft:nether_state_selector}.
     */
    public static final TypedKey<NoiseDefinition> NETHER_STATE_SELECTOR = create("nether_state_selector");

    /**
     * Key for {@code minecraft:nether_wart}.
     */
    public static final TypedKey<NoiseDefinition> NETHER_WART = create("nether_wart");

    /**
     * Key for {@code minecraft:netherrack}.
     */
    public static final TypedKey<NoiseDefinition> NETHERRACK = create("netherrack");

    /**
     * Key for {@code minecraft:noodle}.
     */
    public static final TypedKey<NoiseDefinition> NOODLE = create("noodle");

    /**
     * Key for {@code minecraft:noodle_ridge_a}.
     */
    public static final TypedKey<NoiseDefinition> NOODLE_RIDGE_A = create("noodle_ridge_a");

    /**
     * Key for {@code minecraft:noodle_ridge_b}.
     */
    public static final TypedKey<NoiseDefinition> NOODLE_RIDGE_B = create("noodle_ridge_b");

    /**
     * Key for {@code minecraft:noodle_thickness}.
     */
    public static final TypedKey<NoiseDefinition> NOODLE_THICKNESS = create("noodle_thickness");

    /**
     * Key for {@code minecraft:offset}.
     */
    public static final TypedKey<NoiseDefinition> OFFSET = create("offset");

    /**
     * Key for {@code minecraft:ore_gap}.
     */
    public static final TypedKey<NoiseDefinition> ORE_GAP = create("ore_gap");

    /**
     * Key for {@code minecraft:ore_vein_a}.
     */
    public static final TypedKey<NoiseDefinition> ORE_VEIN_A = create("ore_vein_a");

    /**
     * Key for {@code minecraft:ore_vein_b}.
     */
    public static final TypedKey<NoiseDefinition> ORE_VEIN_B = create("ore_vein_b");

    /**
     * Key for {@code minecraft:ore_veininess}.
     */
    public static final TypedKey<NoiseDefinition> ORE_VEININESS = create("ore_veininess");

    /**
     * Key for {@code minecraft:packed_ice}.
     */
    public static final TypedKey<NoiseDefinition> PACKED_ICE = create("packed_ice");

    /**
     * Key for {@code minecraft:patch}.
     */
    public static final TypedKey<NoiseDefinition> PATCH = create("patch");

    /**
     * Key for {@code minecraft:pillar}.
     */
    public static final TypedKey<NoiseDefinition> PILLAR = create("pillar");

    /**
     * Key for {@code minecraft:pillar_rareness}.
     */
    public static final TypedKey<NoiseDefinition> PILLAR_RARENESS = create("pillar_rareness");

    /**
     * Key for {@code minecraft:pillar_thickness}.
     */
    public static final TypedKey<NoiseDefinition> PILLAR_THICKNESS = create("pillar_thickness");

    /**
     * Key for {@code minecraft:powder_snow}.
     */
    public static final TypedKey<NoiseDefinition> POWDER_SNOW = create("powder_snow");

    /**
     * Key for {@code minecraft:ridge}.
     */
    public static final TypedKey<NoiseDefinition> RIDGE = create("ridge");

    /**
     * Key for {@code minecraft:small_patch}.
     */
    public static final TypedKey<NoiseDefinition> SMALL_PATCH = create("small_patch");

    /**
     * Key for {@code minecraft:soul_sand_layer}.
     */
    public static final TypedKey<NoiseDefinition> SOUL_SAND_LAYER = create("soul_sand_layer");

    /**
     * Key for {@code minecraft:spaghetti_2d}.
     */
    public static final TypedKey<NoiseDefinition> SPAGHETTI_2D = create("spaghetti_2d");

    /**
     * Key for {@code minecraft:spaghetti_2d_elevation}.
     */
    public static final TypedKey<NoiseDefinition> SPAGHETTI_2D_ELEVATION = create("spaghetti_2d_elevation");

    /**
     * Key for {@code minecraft:spaghetti_2d_modulator}.
     */
    public static final TypedKey<NoiseDefinition> SPAGHETTI_2D_MODULATOR = create("spaghetti_2d_modulator");

    /**
     * Key for {@code minecraft:spaghetti_2d_thickness}.
     */
    public static final TypedKey<NoiseDefinition> SPAGHETTI_2D_THICKNESS = create("spaghetti_2d_thickness");

    /**
     * Key for {@code minecraft:spaghetti_3d_1}.
     */
    public static final TypedKey<NoiseDefinition> SPAGHETTI_3D_1 = create("spaghetti_3d_1");

    /**
     * Key for {@code minecraft:spaghetti_3d_2}.
     */
    public static final TypedKey<NoiseDefinition> SPAGHETTI_3D_2 = create("spaghetti_3d_2");

    /**
     * Key for {@code minecraft:spaghetti_3d_rarity}.
     */
    public static final TypedKey<NoiseDefinition> SPAGHETTI_3D_RARITY = create("spaghetti_3d_rarity");

    /**
     * Key for {@code minecraft:spaghetti_3d_thickness}.
     */
    public static final TypedKey<NoiseDefinition> SPAGHETTI_3D_THICKNESS = create("spaghetti_3d_thickness");

    /**
     * Key for {@code minecraft:spaghetti_roughness}.
     */
    public static final TypedKey<NoiseDefinition> SPAGHETTI_ROUGHNESS = create("spaghetti_roughness");

    /**
     * Key for {@code minecraft:spaghetti_roughness_modulator}.
     */
    public static final TypedKey<NoiseDefinition> SPAGHETTI_ROUGHNESS_MODULATOR = create("spaghetti_roughness_modulator");

    /**
     * Key for {@code minecraft:sulfur_cave_gradient}.
     */
    public static final TypedKey<NoiseDefinition> SULFUR_CAVE_GRADIENT = create("sulfur_cave_gradient");

    /**
     * Key for {@code minecraft:surface}.
     */
    public static final TypedKey<NoiseDefinition> SURFACE = create("surface");

    /**
     * Key for {@code minecraft:surface_secondary}.
     */
    public static final TypedKey<NoiseDefinition> SURFACE_SECONDARY = create("surface_secondary");

    /**
     * Key for {@code minecraft:surface_swamp}.
     */
    public static final TypedKey<NoiseDefinition> SURFACE_SWAMP = create("surface_swamp");

    /**
     * Key for {@code minecraft:temperature}.
     */
    public static final TypedKey<NoiseDefinition> TEMPERATURE = create("temperature");

    /**
     * Key for {@code minecraft:temperature_large}.
     */
    public static final TypedKey<NoiseDefinition> TEMPERATURE_LARGE = create("temperature_large");

    /**
     * Key for {@code minecraft:vegetation}.
     */
    public static final TypedKey<NoiseDefinition> VEGETATION = create("vegetation");

    /**
     * Key for {@code minecraft:vegetation_large}.
     */
    public static final TypedKey<NoiseDefinition> VEGETATION_LARGE = create("vegetation_large");

    private static final List<TypedKey<NoiseDefinition>> VALUES = List.of(
        AQUIFER_BARRIER,
        AQUIFER_FLUID_LEVEL_FLOODEDNESS,
        AQUIFER_FLUID_LEVEL_SPREAD,
        AQUIFER_LAVA,
        BADLANDS_PILLAR,
        BADLANDS_PILLAR_ROOF,
        BADLANDS_SURFACE,
        CALCITE,
        CAVE_CHEESE,
        CAVE_ENTRANCE,
        CAVE_LAYER,
        CLAY_BANDS_OFFSET,
        CONTINENTALNESS,
        CONTINENTALNESS_LARGE,
        EROSION,
        EROSION_LARGE,
        GRAVEL,
        GRAVEL_LAYER,
        ICE,
        ICE_CAVE_GRADIENT,
        ICEBERG_PILLAR,
        ICEBERG_PILLAR_ROOF,
        ICEBERG_SURFACE,
        JAGGED,
        NETHER_TEMPERATURE,
        NETHER_VEGETATION,
        NETHER_STATE_SELECTOR,
        NETHER_WART,
        NETHERRACK,
        NOODLE,
        NOODLE_RIDGE_A,
        NOODLE_RIDGE_B,
        NOODLE_THICKNESS,
        OFFSET,
        ORE_GAP,
        ORE_VEIN_A,
        ORE_VEIN_B,
        ORE_VEININESS,
        PACKED_ICE,
        PATCH,
        PILLAR,
        PILLAR_RARENESS,
        PILLAR_THICKNESS,
        POWDER_SNOW,
        RIDGE,
        SMALL_PATCH,
        SOUL_SAND_LAYER,
        SPAGHETTI_2D,
        SPAGHETTI_2D_ELEVATION,
        SPAGHETTI_2D_MODULATOR,
        SPAGHETTI_2D_THICKNESS,
        SPAGHETTI_3D_1,
        SPAGHETTI_3D_2,
        SPAGHETTI_3D_RARITY,
        SPAGHETTI_3D_THICKNESS,
        SPAGHETTI_ROUGHNESS,
        SPAGHETTI_ROUGHNESS_MODULATOR,
        SULFUR_CAVE_GRADIENT,
        SURFACE,
        SURFACE_SECONDARY,
        SURFACE_SWAMP,
        TEMPERATURE,
        TEMPERATURE_LARGE,
        VEGETATION,
        VEGETATION_LARGE
    );

    private NoiseKeys() {
        throw new UnsupportedOperationException("NoiseKeys cannot be instantiated.");
    }

    private static TypedKey<NoiseDefinition> create(@KeyPattern final String value) {
        return TypedKey.withRegistry(ServerRegistryKey.NOISE, value);
    }

    /**
     * Returns a stream containing all keys declared by this class.
     *
     * @return a stream of registry keys
     */
    public static Stream<TypedKey<NoiseDefinition>> values() {
        return VALUES.stream();
    }
}
