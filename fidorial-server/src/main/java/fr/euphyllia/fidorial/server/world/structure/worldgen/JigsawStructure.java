package fr.euphyllia.fidorial.server.world.structure.worldgen;

import fr.euphyllia.fidorial.server.world.chunk.Heightmap;
import fr.euphyllia.fidorial.server.world.generation.value.HeightSource;
import fr.euphyllia.fidorial.server.world.structure.pool.TemplatePool;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.world.biome.BiomeDefinition;
import net.kyori.adventure.key.Key;
import org.jspecify.annotations.Nullable;

import java.util.List;
import java.util.Set;

public record JigsawStructure(
        Key id,
        Set<TypedKey<BiomeDefinition>> biomes,
        TypedKey<TemplatePool> startPool,
        @Nullable Key startJigsawName,
        int maxDepth,
        HeightSource startHeight,
        @Nullable Heightmap projectStartToHeightmap,
        int maxDistanceHorizontal,
        int maxDistanceVertical,
        boolean useExpansionHack,
        TerrainAdaptation adaptation,
        boolean applyWaterlogging,
        int paddingBottom,
        int paddingTop,
        List<PoolAliasBinding> aliases
) implements StructureDefinition {
}
