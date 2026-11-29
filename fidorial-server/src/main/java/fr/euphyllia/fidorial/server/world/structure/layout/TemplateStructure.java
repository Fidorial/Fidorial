package fr.euphyllia.fidorial.server.world.structure.layout;

import fr.euphyllia.fidorial.server.world.structure.worldgen.StructureDefinition;
import fr.euphyllia.fidorial.server.world.structure.worldgen.TerrainAdaptation;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.world.biome.BiomeDefinition;
import net.kyori.adventure.key.Key;

import java.util.Set;

/**
 * A structure whose type, rather than a jigsaw pool, says how its templates are put together: igloos, shipwrecks,
 * ocean ruins, nether fossils, ruined portals, mansions, End cities, and the buildings no data pack provides. The
 * templates come from the data packs, or for these buildings are drawn in code: desert pyramids, jungle temples,
 * swamp huts and buried treasures. Mineshafts have no templates at all: their pieces are grown and dug in code.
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
