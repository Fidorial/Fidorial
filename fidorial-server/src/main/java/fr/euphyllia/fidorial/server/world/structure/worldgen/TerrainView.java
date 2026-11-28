package fr.euphyllia.fidorial.server.world.structure.worldgen;

import fr.euphyllia.fidorial.server.world.chunk.BlockState;
import fr.euphyllia.fidorial.server.world.chunk.Heightmap;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.world.biome.BiomeDefinition;

public interface TerrainView {

    long seed();

    int minY();

    int height();

    int worldSurface(int x, int z);

    int oceanFloor(int x, int z);

    TypedKey<BiomeDefinition> biome(int x, int y, int z);

    /**
     * {@return the blocks of a column as the terrain generator made them, before any structure}
     */
    Column column(int x, int z);

    /**
     * {@return the biome the generator would give a block, read from its noise when it can so that no chunk is built}
     */
    default TypedKey<BiomeDefinition> sourceBiome(final int x, final int y, final int z) {
        return biome(x, y, z);
    }

    /**
     * {@return the base temperature of the biome of a block}
     */
    default float temperature(final int x, final int y, final int z) {
        return 0.8F;
    }

    default int seaLevel() {
        return 63;
    }

    /**
     * {@return the height the terrain generator works in, from {@link #minY()}}: less than {@link #height()} where
     * the dimension is taller than its terrain, as in the Nether
     */
    default int generationHeight() {
        return height();
    }

    default int height(final Heightmap heightmap, final int x, final int z) {
        return heightmap.ignoresFluids() ? oceanFloor(x, z) : worldSurface(x, z);
    }

    default int maxY() {
        return minY() + height() - 1;
    }

    /**
     * The blocks of one column, from {@link #minY()} to {@link #maxY()}.
     */
    interface Column {

        /**
         * {@return the block at a height, air outside the world}
         */
        BlockState get(int y);
    }
}
