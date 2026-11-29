package fr.euphyllia.fidorial.server.world.structure.layout;

import fr.euphyllia.fidorial.server.world.generation.random.LegacyRandom;
import fr.euphyllia.fidorial.server.world.structure.BlockValidator;
import fr.euphyllia.fidorial.server.world.structure.StructureRegistry;
import fr.euphyllia.fidorial.server.world.structure.template.StructureTemplateImpl;
import fr.euphyllia.fidorial.server.world.structure.worldgen.TerrainView;
import net.kyori.adventure.key.Key;
import org.jspecify.annotations.Nullable;

/**
 * What a {@link StructureLayout} works with.
 *
 * @param registry   the templates, processor lists and tags of the data packs
 * @param terrain    the terrain before structures
 * @param structure  the structure being laid out
 * @param random     seeded from the world seed and the start chunk
 * @param checkBiome whether {@link #accepts(int, int, int)} looks at the biome; off for {@code /place structure}
 */
public record LayoutContext(
        StructureRegistry registry,
        TerrainView terrain,
        TemplateStructure structure,
        LegacyRandom random,
        boolean checkBiome
) {

    private static final int COLUMN_STEP = 8;

    /**
     * {@return a template of the data packs, {@code null} after a warning when none provides it}
     */
    public @Nullable StructureTemplateImpl template(final Key key) {
        return registry.template(key);
    }

    public BlockValidator validator() {
        return registry.validator();
    }

    /**
     * {@return whether the structure may stand at a block, going by its biomes}: the biome of the cell of the biome
     * noise holding the block, without the jitter that gives the blocks near a border the biome of a neighbouring cell
     */
    public boolean accepts(final int x, final int y, final int z) {
        return !checkBiome || structure.biomes().contains(terrain.noiseBiome(x, y, z));
    }

    /**
     * {@return {@code false} when no height of a column has a biome of the structure}: a quick test read from the
     * biome noise, to give up before the terrain of the column is generated. {@link #accepts} still decides.
     */
    public boolean mayStandAt(final int x, final int z) {
        if (!checkBiome) {
            return true;
        }
        for (int y = terrain.minY(); y <= terrain.maxY(); y += COLUMN_STEP) {
            if (structure.biomes().contains(terrain.noiseBiome(x, y, z))) {
                return true;
            }
        }
        return false;
    }
}
