package fr.euphyllia.fidorial.server.world.structure.worldgen;

import fr.fidorial.registry.TypedKey;
import fr.fidorial.world.biome.BiomeDefinition;
import net.kyori.adventure.key.Key;

import java.util.Set;

/**
 * A structure read from {@code worldgen/structure}: a jigsaw structure, or one of the types laid out from templates.
 */
public interface StructureDefinition {

    Key id();

    Set<TypedKey<BiomeDefinition>> biomes();

    TerrainAdaptation adaptation();

    boolean applyWaterlogging();
}
