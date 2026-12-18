package fr.euphyllia.fidorial.server.world.generation;

import com.mojang.serialization.Codec;
import fr.euphyllia.fidorial.server.codecs.BlockStateCodecs;
import fr.euphyllia.fidorial.server.codecs.RecordCodec;
import fr.euphyllia.fidorial.server.world.generation.data.WorldgenData;
import fr.euphyllia.fidorial.server.world.generation.density.DensityFunctionDefinition;
import fr.euphyllia.fidorial.server.world.generation.material.MaterialRuleDefinition;
import fr.euphyllia.fidorial.server.world.generation.value.Values;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.world.block.BlockData;
import fr.fidorial.world.dimension.DimensionTypeDefinition;
import org.jspecify.annotations.Nullable;

/**
 * The noise settings of a dimension, as a data pack writes them: the height of the terrain, the sea, the
 * aquifers, the material rule and the functions of the noise router.
 *
 * @param noise              the vertical extent of the terrain
 * @param defaultFluid       the fluid of the seas
 * @param noiseRouter        the noise router
 * @param materialRule       the material rule, an identifier or an inline rule
 * @param seaLevel           the sea level
 * @param aquifers           the aquifer functions, {@code null} when the settings have none
 * @param legacyRandomSource whether the streams of the generator come from the legacy 48-bit generator
 */
public record NoiseSettings(Noise noise, BlockData defaultFluid, Router noiseRouter,
                            MaterialRuleDefinition materialRule, int seaLevel,
                            @Nullable Aquifers aquifers, boolean legacyRandomSource) {

    public static final Codec<NoiseSettings> CODEC = RecordCodec.builder(NoiseSettings.class)
            .required("noise", NoiseSettings::noise, Noise.CODEC)
            .required("default_fluid", NoiseSettings::defaultFluid, BlockStateCodecs.STATE)
            .required("noise_router", NoiseSettings::noiseRouter, Router.CODEC)
            .required("material_rule", NoiseSettings::materialRule, MaterialRuleDefinition.CODEC)
            .required("sea_level", NoiseSettings::seaLevel, Codec.INT)
            .nullable("aquifers", NoiseSettings::aquifers, Aquifers.CODEC)
            .required("legacy_random_source", NoiseSettings::legacyRandomSource, Codec.BOOL)
            .build();

    /**
     * Reads the noise settings of an identifier.
     */
    public static NoiseSettings read(final WorldgenData data, final TypedKey<NoiseSettings> id) {
        return Values.decode(CODEC, data.get(id));
    }

    /**
     * @param minY   the lowest block of the terrain
     * @param height how many blocks the terrain is high
     */
    public record Noise(int minY, int height) {
        static final Codec<Noise> CODEC = RecordCodec.builder(Noise.class)
                .required("min_y", Noise::minY, Codec.intRange(DimensionTypeDefinition.LOWEST_Y, DimensionTypeDefinition.HIGHEST_Y))
                .required("height", Noise::height, Codec.intRange(0, DimensionTypeDefinition.HIGHEST_Y - DimensionTypeDefinition.LOWEST_Y + 1))
                .validate(noise -> noise.minY() % 16 == 0 && noise.height() % 16 == 0,
                        noise -> "Expected min_y and height to be multiples of 16, got " + noise.minY() + " and " + noise.height())
                .validate(noise -> noise.minY() + noise.height() <= DimensionTypeDefinition.HIGHEST_Y + 1,
                        noise -> "Expected the terrain to end at most at " + (DimensionTypeDefinition.HIGHEST_Y + 1) + ", got "
                                + (noise.minY() + noise.height()))
                .build();
    }

    public record Router(DensityFunctionDefinition temperature, DensityFunctionDefinition vegetation,
                         DensityFunctionDefinition continents,
                         DensityFunctionDefinition erosion, DensityFunctionDefinition depth,
                         DensityFunctionDefinition ridges,
                         DensityFunctionDefinition chunkSurfaceLevel, DensityFunctionDefinition finalDensity) {
        static final Codec<Router> CODEC = RecordCodec.builder(Router.class)
                .required("temperature", Router::temperature, DensityFunctionDefinition.CODEC)
                .required("vegetation", Router::vegetation, DensityFunctionDefinition.CODEC)
                .required("continents", Router::continents, DensityFunctionDefinition.CODEC)
                .required("erosion", Router::erosion, DensityFunctionDefinition.CODEC)
                .required("depth", Router::depth, DensityFunctionDefinition.CODEC)
                .required("ridges", Router::ridges, DensityFunctionDefinition.CODEC)
                .required("chunk_surface_level", Router::chunkSurfaceLevel, DensityFunctionDefinition.CODEC)
                .required("final_density", Router::finalDensity, DensityFunctionDefinition.CODEC)
                .build();
    }

    public record Aquifers(DensityFunctionDefinition barrier, DensityFunctionDefinition fluidLevelFloodedness,
                           DensityFunctionDefinition fluidLevelSpread, DensityFunctionDefinition lava,
                           DensityFunctionDefinition exclusion,
                           DensityFunctionDefinition surfaceLevel) {
        static final Codec<Aquifers> CODEC = RecordCodec.builder(Aquifers.class)
                .required("barrier", Aquifers::barrier, DensityFunctionDefinition.CODEC)
                .required("fluid_level_floodedness", Aquifers::fluidLevelFloodedness, DensityFunctionDefinition.CODEC)
                .required("fluid_level_spread", Aquifers::fluidLevelSpread, DensityFunctionDefinition.CODEC)
                .required("lava", Aquifers::lava, DensityFunctionDefinition.CODEC)
                .required("exclusion", Aquifers::exclusion, DensityFunctionDefinition.CODEC)
                .required("surface_level", Aquifers::surfaceLevel, DensityFunctionDefinition.CODEC)
                .build();
    }
}
