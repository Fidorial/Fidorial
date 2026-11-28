package fr.euphyllia.fidorial.server.world.structure.layout;

import fr.euphyllia.fidorial.server.world.structure.worldgen.StructureDefinition;
import fr.euphyllia.fidorial.server.world.structure.worldgen.TerrainAdaptation;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.world.biome.BiomeDefinition;
import net.kyori.adventure.key.Key;

import java.util.Set;

/**
 * A structure whose type, rather than a jigsaw pool, says how its templates are put together: igloos, shipwrecks,
 * ocean ruins, nether fossils and ruined portals. The templates themselves come from the data packs.
 *
 * @param id         the structure, {@code minecraft:igloo} for example
 * @param biomes     where it may start
 * @param adaptation how the terrain is reshaped around it
 * @param layout     how its pieces are chosen and positioned
 */
public record TemplateStructure(
        Key id,
        Set<TypedKey<BiomeDefinition>> biomes,
        TerrainAdaptation adaptation,
        StructureLayout layout
) implements StructureDefinition {

    public TemplateStructure {
        biomes = Set.copyOf(biomes);
    }

    @Override
    public boolean applyWaterlogging() {
        return true;
    }
}
