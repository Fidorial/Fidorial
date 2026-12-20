package fr.euphyllia.fidorial.server.registry.keys.worldgen;

import fr.euphyllia.fidorial.server.registry.ServerRegistryKey;
import fr.euphyllia.fidorial.server.world.generation.density.DensityFunctionDefinition;
import fr.fidorial.annotation.MinecraftData;
import fr.fidorial.registry.TypedKey;
import java.util.List;
import java.util.stream.Stream;
import net.kyori.adventure.key.KeyPattern;

/// Typed keys for entries in the `minecraft:worldgen/density_function` registry.
@MinecraftData
public final class DensityFunctionKeys {
    /// Key for `minecraft:end/base_3d_noise`.
    public static final TypedKey<DensityFunctionDefinition> END_BASE_3D_NOISE = create("end/base_3d_noise");

    /// Key for `minecraft:end/islands`.
    public static final TypedKey<DensityFunctionDefinition> END_ISLANDS = create("end/islands");

    /// Key for `minecraft:end/sloped_cheese`.
    public static final TypedKey<DensityFunctionDefinition> END_SLOPED_CHEESE = create("end/sloped_cheese");

    /// Key for `minecraft:nether/base_3d_noise`.
    public static final TypedKey<DensityFunctionDefinition> NETHER_BASE_3D_NOISE = create("nether/base_3d_noise");

    /// Key for `minecraft:overworld/base_3d_noise`.
    public static final TypedKey<DensityFunctionDefinition> OVERWORLD_BASE_3D_NOISE = create("overworld/base_3d_noise");

    /// Key for `minecraft:overworld/caves/entrances`.
    public static final TypedKey<DensityFunctionDefinition> OVERWORLD_CAVES_ENTRANCES = create("overworld/caves/entrances");

    /// Key for `minecraft:overworld/caves/noodle`.
    public static final TypedKey<DensityFunctionDefinition> OVERWORLD_CAVES_NOODLE = create("overworld/caves/noodle");

    /// Key for `minecraft:overworld/caves/pillars`.
    public static final TypedKey<DensityFunctionDefinition> OVERWORLD_CAVES_PILLARS = create("overworld/caves/pillars");

    /// Key for `minecraft:overworld/caves/spaghetti_2d`.
    public static final TypedKey<DensityFunctionDefinition> OVERWORLD_CAVES_SPAGHETTI_2D = create("overworld/caves/spaghetti_2d");

    /// Key for `minecraft:overworld/caves/spaghetti_2d_thickness_modulator`.
    public static final TypedKey<DensityFunctionDefinition> OVERWORLD_CAVES_SPAGHETTI_2D_THICKNESS_MODULATOR = create("overworld/caves/spaghetti_2d_thickness_modulator");

    /// Key for `minecraft:overworld/caves/spaghetti_roughness_function`.
    public static final TypedKey<DensityFunctionDefinition> OVERWORLD_CAVES_SPAGHETTI_ROUGHNESS_FUNCTION = create("overworld/caves/spaghetti_roughness_function");

    /// Key for `minecraft:overworld/chunk_surface_level`.
    public static final TypedKey<DensityFunctionDefinition> OVERWORLD_CHUNK_SURFACE_LEVEL = create("overworld/chunk_surface_level");

    /// Key for `minecraft:overworld/continents`.
    public static final TypedKey<DensityFunctionDefinition> OVERWORLD_CONTINENTS = create("overworld/continents");

    /// Key for `minecraft:overworld/depth`.
    public static final TypedKey<DensityFunctionDefinition> OVERWORLD_DEPTH = create("overworld/depth");

    /// Key for `minecraft:overworld/erosion`.
    public static final TypedKey<DensityFunctionDefinition> OVERWORLD_EROSION = create("overworld/erosion");

    /// Key for `minecraft:overworld/factor`.
    public static final TypedKey<DensityFunctionDefinition> OVERWORLD_FACTOR = create("overworld/factor");

    /// Key for `minecraft:overworld/final_density`.
    public static final TypedKey<DensityFunctionDefinition> OVERWORLD_FINAL_DENSITY = create("overworld/final_density");

    /// Key for `minecraft:overworld/jaggedness`.
    public static final TypedKey<DensityFunctionDefinition> OVERWORLD_JAGGEDNESS = create("overworld/jaggedness");

    /// Key for `minecraft:overworld/offset`.
    public static final TypedKey<DensityFunctionDefinition> OVERWORLD_OFFSET = create("overworld/offset");

    /// Key for `minecraft:overworld/ore_vein/copper_density`.
    public static final TypedKey<DensityFunctionDefinition> OVERWORLD_ORE_VEIN_COPPER_DENSITY = create("overworld/ore_vein/copper_density");

    /// Key for `minecraft:overworld/ore_vein/gap`.
    public static final TypedKey<DensityFunctionDefinition> OVERWORLD_ORE_VEIN_GAP = create("overworld/ore_vein/gap");

    /// Key for `minecraft:overworld/ore_vein/iron_density`.
    public static final TypedKey<DensityFunctionDefinition> OVERWORLD_ORE_VEIN_IRON_DENSITY = create("overworld/ore_vein/iron_density");

    /// Key for `minecraft:overworld/ore_vein/mask`.
    public static final TypedKey<DensityFunctionDefinition> OVERWORLD_ORE_VEIN_MASK = create("overworld/ore_vein/mask");

    /// Key for `minecraft:overworld/ore_vein/richness`.
    public static final TypedKey<DensityFunctionDefinition> OVERWORLD_ORE_VEIN_RICHNESS = create("overworld/ore_vein/richness");

    /// Key for `minecraft:overworld/ore_vein/toggle`.
    public static final TypedKey<DensityFunctionDefinition> OVERWORLD_ORE_VEIN_TOGGLE = create("overworld/ore_vein/toggle");

    /// Key for `minecraft:overworld/preliminary_surface_level`.
    public static final TypedKey<DensityFunctionDefinition> OVERWORLD_PRELIMINARY_SURFACE_LEVEL = create("overworld/preliminary_surface_level");

    /// Key for `minecraft:overworld/ridges`.
    public static final TypedKey<DensityFunctionDefinition> OVERWORLD_RIDGES = create("overworld/ridges");

    /// Key for `minecraft:overworld/ridges_folded`.
    public static final TypedKey<DensityFunctionDefinition> OVERWORLD_RIDGES_FOLDED = create("overworld/ridges_folded");

    /// Key for `minecraft:overworld/sloped_cheese`.
    public static final TypedKey<DensityFunctionDefinition> OVERWORLD_SLOPED_CHEESE = create("overworld/sloped_cheese");

    /// Key for `minecraft:overworld/temperature`.
    public static final TypedKey<DensityFunctionDefinition> OVERWORLD_TEMPERATURE = create("overworld/temperature");

    /// Key for `minecraft:overworld/vegetation`.
    public static final TypedKey<DensityFunctionDefinition> OVERWORLD_VEGETATION = create("overworld/vegetation");

    /// Key for `minecraft:overworld_amplified/chunk_surface_level`.
    public static final TypedKey<DensityFunctionDefinition> OVERWORLD_AMPLIFIED_CHUNK_SURFACE_LEVEL = create("overworld_amplified/chunk_surface_level");

    /// Key for `minecraft:overworld_amplified/depth`.
    public static final TypedKey<DensityFunctionDefinition> OVERWORLD_AMPLIFIED_DEPTH = create("overworld_amplified/depth");

    /// Key for `minecraft:overworld_amplified/factor`.
    public static final TypedKey<DensityFunctionDefinition> OVERWORLD_AMPLIFIED_FACTOR = create("overworld_amplified/factor");

    /// Key for `minecraft:overworld_amplified/final_density`.
    public static final TypedKey<DensityFunctionDefinition> OVERWORLD_AMPLIFIED_FINAL_DENSITY = create("overworld_amplified/final_density");

    /// Key for `minecraft:overworld_amplified/jaggedness`.
    public static final TypedKey<DensityFunctionDefinition> OVERWORLD_AMPLIFIED_JAGGEDNESS = create("overworld_amplified/jaggedness");

    /// Key for `minecraft:overworld_amplified/offset`.
    public static final TypedKey<DensityFunctionDefinition> OVERWORLD_AMPLIFIED_OFFSET = create("overworld_amplified/offset");

    /// Key for `minecraft:overworld_amplified/preliminary_surface_level`.
    public static final TypedKey<DensityFunctionDefinition> OVERWORLD_AMPLIFIED_PRELIMINARY_SURFACE_LEVEL = create("overworld_amplified/preliminary_surface_level");

    /// Key for `minecraft:overworld_amplified/sloped_cheese`.
    public static final TypedKey<DensityFunctionDefinition> OVERWORLD_AMPLIFIED_SLOPED_CHEESE = create("overworld_amplified/sloped_cheese");

    /// Key for `minecraft:overworld_large_biomes/chunk_surface_level`.
    public static final TypedKey<DensityFunctionDefinition> OVERWORLD_LARGE_BIOMES_CHUNK_SURFACE_LEVEL = create("overworld_large_biomes/chunk_surface_level");

    /// Key for `minecraft:overworld_large_biomes/continents`.
    public static final TypedKey<DensityFunctionDefinition> OVERWORLD_LARGE_BIOMES_CONTINENTS = create("overworld_large_biomes/continents");

    /// Key for `minecraft:overworld_large_biomes/depth`.
    public static final TypedKey<DensityFunctionDefinition> OVERWORLD_LARGE_BIOMES_DEPTH = create("overworld_large_biomes/depth");

    /// Key for `minecraft:overworld_large_biomes/erosion`.
    public static final TypedKey<DensityFunctionDefinition> OVERWORLD_LARGE_BIOMES_EROSION = create("overworld_large_biomes/erosion");

    /// Key for `minecraft:overworld_large_biomes/factor`.
    public static final TypedKey<DensityFunctionDefinition> OVERWORLD_LARGE_BIOMES_FACTOR = create("overworld_large_biomes/factor");

    /// Key for `minecraft:overworld_large_biomes/final_density`.
    public static final TypedKey<DensityFunctionDefinition> OVERWORLD_LARGE_BIOMES_FINAL_DENSITY = create("overworld_large_biomes/final_density");

    /// Key for `minecraft:overworld_large_biomes/jaggedness`.
    public static final TypedKey<DensityFunctionDefinition> OVERWORLD_LARGE_BIOMES_JAGGEDNESS = create("overworld_large_biomes/jaggedness");

    /// Key for `minecraft:overworld_large_biomes/offset`.
    public static final TypedKey<DensityFunctionDefinition> OVERWORLD_LARGE_BIOMES_OFFSET = create("overworld_large_biomes/offset");

    /// Key for `minecraft:overworld_large_biomes/preliminary_surface_level`.
    public static final TypedKey<DensityFunctionDefinition> OVERWORLD_LARGE_BIOMES_PRELIMINARY_SURFACE_LEVEL = create("overworld_large_biomes/preliminary_surface_level");

    /// Key for `minecraft:overworld_large_biomes/sloped_cheese`.
    public static final TypedKey<DensityFunctionDefinition> OVERWORLD_LARGE_BIOMES_SLOPED_CHEESE = create("overworld_large_biomes/sloped_cheese");

    /// Key for `minecraft:overworld_large_biomes/temperature`.
    public static final TypedKey<DensityFunctionDefinition> OVERWORLD_LARGE_BIOMES_TEMPERATURE = create("overworld_large_biomes/temperature");

    /// Key for `minecraft:overworld_large_biomes/vegetation`.
    public static final TypedKey<DensityFunctionDefinition> OVERWORLD_LARGE_BIOMES_VEGETATION = create("overworld_large_biomes/vegetation");

    /// Key for `minecraft:shift_x`.
    public static final TypedKey<DensityFunctionDefinition> SHIFT_X = create("shift_x");

    /// Key for `minecraft:shift_z`.
    public static final TypedKey<DensityFunctionDefinition> SHIFT_Z = create("shift_z");

    /// Key for `minecraft:y`.
    public static final TypedKey<DensityFunctionDefinition> Y = create("y");

    /// Key for `minecraft:zero`.
    public static final TypedKey<DensityFunctionDefinition> ZERO = create("zero");

    private static final List<TypedKey<DensityFunctionDefinition>> VALUES = List.of(
        END_BASE_3D_NOISE,
        END_ISLANDS,
        END_SLOPED_CHEESE,
        NETHER_BASE_3D_NOISE,
        OVERWORLD_BASE_3D_NOISE,
        OVERWORLD_CAVES_ENTRANCES,
        OVERWORLD_CAVES_NOODLE,
        OVERWORLD_CAVES_PILLARS,
        OVERWORLD_CAVES_SPAGHETTI_2D,
        OVERWORLD_CAVES_SPAGHETTI_2D_THICKNESS_MODULATOR,
        OVERWORLD_CAVES_SPAGHETTI_ROUGHNESS_FUNCTION,
        OVERWORLD_CHUNK_SURFACE_LEVEL,
        OVERWORLD_CONTINENTS,
        OVERWORLD_DEPTH,
        OVERWORLD_EROSION,
        OVERWORLD_FACTOR,
        OVERWORLD_FINAL_DENSITY,
        OVERWORLD_JAGGEDNESS,
        OVERWORLD_OFFSET,
        OVERWORLD_ORE_VEIN_COPPER_DENSITY,
        OVERWORLD_ORE_VEIN_GAP,
        OVERWORLD_ORE_VEIN_IRON_DENSITY,
        OVERWORLD_ORE_VEIN_MASK,
        OVERWORLD_ORE_VEIN_RICHNESS,
        OVERWORLD_ORE_VEIN_TOGGLE,
        OVERWORLD_PRELIMINARY_SURFACE_LEVEL,
        OVERWORLD_RIDGES,
        OVERWORLD_RIDGES_FOLDED,
        OVERWORLD_SLOPED_CHEESE,
        OVERWORLD_TEMPERATURE,
        OVERWORLD_VEGETATION,
        OVERWORLD_AMPLIFIED_CHUNK_SURFACE_LEVEL,
        OVERWORLD_AMPLIFIED_DEPTH,
        OVERWORLD_AMPLIFIED_FACTOR,
        OVERWORLD_AMPLIFIED_FINAL_DENSITY,
        OVERWORLD_AMPLIFIED_JAGGEDNESS,
        OVERWORLD_AMPLIFIED_OFFSET,
        OVERWORLD_AMPLIFIED_PRELIMINARY_SURFACE_LEVEL,
        OVERWORLD_AMPLIFIED_SLOPED_CHEESE,
        OVERWORLD_LARGE_BIOMES_CHUNK_SURFACE_LEVEL,
        OVERWORLD_LARGE_BIOMES_CONTINENTS,
        OVERWORLD_LARGE_BIOMES_DEPTH,
        OVERWORLD_LARGE_BIOMES_EROSION,
        OVERWORLD_LARGE_BIOMES_FACTOR,
        OVERWORLD_LARGE_BIOMES_FINAL_DENSITY,
        OVERWORLD_LARGE_BIOMES_JAGGEDNESS,
        OVERWORLD_LARGE_BIOMES_OFFSET,
        OVERWORLD_LARGE_BIOMES_PRELIMINARY_SURFACE_LEVEL,
        OVERWORLD_LARGE_BIOMES_SLOPED_CHEESE,
        OVERWORLD_LARGE_BIOMES_TEMPERATURE,
        OVERWORLD_LARGE_BIOMES_VEGETATION,
        SHIFT_X,
        SHIFT_Z,
        Y,
        ZERO
    );

    private DensityFunctionKeys() {
        throw new UnsupportedOperationException("DensityFunctionKeys cannot be instantiated.");
    }

    private static TypedKey<DensityFunctionDefinition> create(@KeyPattern final String value) {
        return TypedKey.withRegistry(ServerRegistryKey.DENSITY_FUNCTION, value);
    }

    /// Returns a stream containing all keys declared by this class.
    ///
    /// @return a stream of registry keys
    public static Stream<TypedKey<DensityFunctionDefinition>> values() {
        return VALUES.stream();
    }
}
