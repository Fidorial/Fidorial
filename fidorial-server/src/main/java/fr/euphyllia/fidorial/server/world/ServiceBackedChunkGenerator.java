package fr.euphyllia.fidorial.server.world;

import fr.euphyllia.fidorial.server.world.chunk.BlockState;
import fr.euphyllia.fidorial.server.world.chunk.ChunkColumn;
import fr.euphyllia.fidorial.server.world.generation.NoiseChunkGenerator;
import fr.euphyllia.fidorial.server.world.generation.NoiseWorldGenerator;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.registry.keys.BiomeKeys;
import fr.fidorial.service.ServiceRegistry;
import fr.fidorial.world.biome.BiomeDefinition;
import fr.fidorial.world.block.BlockType;
import fr.fidorial.world.dimension.DimensionTypeDefinition;
import fr.fidorial.world.generation.GenerationDescriptor;
import fr.fidorial.world.generation.WorldGenerator;
import net.kyori.adventure.key.Key;
import net.kyori.adventure.text.logger.slf4j.ComponentLogger;
import org.jspecify.annotations.Nullable;

import java.util.function.LongPredicate;

public class ServiceBackedChunkGenerator implements ChunkGenerator {

    private static final ComponentLogger LOGGER = ComponentLogger.logger(ServiceBackedChunkGenerator.class);
    private static final TypedKey<BiomeDefinition> DEFAULT_BIOME = BiomeKeys.PLAINS;

    private final ServiceRegistry services;
    private final ChunkGenerator fallback;

    public ServiceBackedChunkGenerator(final ServiceRegistry services, final ChunkGenerator fallback) {
        this.services = services;
        this.fallback = fallback;
    }

    @Override
    public ChunkColumn generate(final int chunkX, final int chunkZ) {
        final WorldGenerator custom = services.find(WorldGenerator.class).orElse(null);
        if (custom == null) {
            return fallback.generate(chunkX, chunkZ);
        }
        if (custom instanceof final NoiseWorldGenerator noise) {
            return noise.forSave().generate(chunkX, chunkZ);
        }

        final PluginGeneratedChunk chunk = new PluginGeneratedChunk(chunkX, chunkZ, custom.dimensionType().minY(), custom.dimensionType().height(), DEFAULT_BIOME);
        try {
            custom.generate(chunk);
            return chunk.column();
        } catch (final Exception e) {
            LOGGER.error(
                    "The World Generator {} failed; reverting to the default generator.",
                    custom.getClass().getName(),
                    e);
            return fallback.generate(chunkX, chunkZ);
        }
    }

    @Override
    public ChunkGeneratorConfig describeForSave() {
        final WorldGenerator custom = services.find(WorldGenerator.class).orElse(null);
        if (custom == null) {
            return fallback.describeForSave();
        }

        return switch (custom.describeForSave()) {
            case GenerationDescriptor.Flat(final TypedKey<BlockType> floorBlock, final int floorThickness, final TypedKey<BiomeDefinition> biome) ->
                    new ChunkGeneratorConfig.Flat(
                            BlockState.defaultOf(floorBlock), floorThickness, biome);
            case GenerationDescriptor.Noise(final Key settings, final Key biomeSourcePreset) ->
                    new ChunkGeneratorConfig.Noise(settings, biomeSourcePreset);
            case GenerationDescriptor.Unknown _ -> fallback.describeForSave();
        };
    }

    @Override
    public DimensionTypeDefinition dimensionType() {
        final WorldGenerator custom = services.find(WorldGenerator.class).orElse(null);
        if (custom == null) {
            return fallback.dimensionType();
        }

        return custom.dimensionType();
    }

    @Override
    public boolean generatesStructures() {
        final WorldGenerator custom = services.find(WorldGenerator.class).orElse(null);
        return custom == null ? fallback.generatesStructures() : custom.generatesStructures();
    }

    @Override
    public void expireCaches(final long unusedSince, final LongPredicate near) {
        fallback.expireCaches(unusedSince, near);
        final NoiseChunkGenerator noise = noise();
        if (noise != null && noise != fallback.noise()) {
            noise.expireCaches(unusedSince, near);
        }
    }

    @Override
    public @Nullable NoiseChunkGenerator noise() {
        final WorldGenerator custom = services.find(WorldGenerator.class).orElse(null);
        if (custom == null) {
            return fallback.noise();
        }
        return custom instanceof final NoiseWorldGenerator noise ? noise.forSave() : null;
    }
}
