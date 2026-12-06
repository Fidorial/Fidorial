package fr.euphyllia.fidorial.testplugin.terrain;

import fr.fidorial.registry.RegistryKey;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.world.biome.BiomeDefinition;
import fr.fidorial.world.block.BlockType;
import fr.fidorial.world.dimension.DimensionTypeDefinition;
import fr.fidorial.world.generation.GeneratedChunk;
import fr.fidorial.world.generation.GenerationDescriptor;
import fr.fidorial.world.generation.WorldGenerator;
import net.kyori.adventure.key.Key;

/**
 * Floating islands over the void, after the Aether: grassy tops on a few layers of dirt, cores of
 * calcite hanging below them and narrowing downwards, and banks of clouds far below.
 */
public final class AetherGenerator implements WorldGenerator {

    private static final TypedKey<BlockType> GRASS_BLOCK = TypedKey.withRegistry(RegistryKey.BLOCK, "grass_block");
    private static final TypedKey<BlockType> DIRT = TypedKey.withRegistry(RegistryKey.BLOCK, "dirt");
    private static final TypedKey<BlockType> CALCITE = TypedKey.withRegistry(RegistryKey.BLOCK, "calcite");
    private static final TypedKey<BlockType> CLOUD = TypedKey.withRegistry(RegistryKey.BLOCK, "white_wool");

    private static final TypedKey<BiomeDefinition> BIOME = TestBiomes.AETHER_HIGHLANDS.key();

    /**
     * The height the islands float around.
     */
    private static final int ISLAND_LEVEL = 96;
    /**
     * How far above or below {@link #ISLAND_LEVEL} an island may float.
     */
    private static final int ISLAND_DRIFT = 20;
    /**
     * Below this value of the noise of the islands, a column is void.
     */
    private static final double ISLAND_THRESHOLD = 0.12;
    /**
     * Above this value of the noise of the islands, a column is in the heart of its island.
     */
    private static final double ISLAND_HEART = 0.45;
    /**
     * The lowest layer of the clouds, two blocks thick.
     */
    private static final int CLOUD_LEVEL = 48;
    /**
     * Above this value of the noise of the clouds, a column holds a cloud.
     */
    private static final double CLOUD_THRESHOLD = 0.42;

    private final PerlinNoise islands;
    private final PerlinNoise heights;
    private final PerlinNoise clouds;

    public AetherGenerator(final long seed) {
        this.islands = new PerlinNoise(seed);
        this.heights = new PerlinNoise(seed * 31 + 11);
        this.clouds = new PerlinNoise(seed * 17 + 3);
    }

    @Override
    public void generate(final GeneratedChunk chunk) {
        final int minY = chunk.minY();
        final int maxY = minY + chunk.height() - 1;
        final int baseX = chunk.chunkX() << 4;
        final int baseZ = chunk.chunkZ() << 4;

        for (int x = 0; x < 16; x++) {
            for (int z = 0; z < 16; z++) {
                final int worldX = baseX + x;
                final int worldZ = baseZ + z;

                final double strength = islandStrength(worldX, worldZ);
                if (strength > 0.0) {
                    final int centre = ISLAND_LEVEL + (int) Math.round(heights.fbm(worldX * 0.01, worldZ * 0.01, 2) * ISLAND_DRIFT);
                    final int surface = Math.min(maxY, centre + (int) Math.round(strength * 4));
                    // the core hangs lowest under the heart of the island
                    final int bottom = Math.max(minY, centre - 1 - (int) Math.round(Math.sqrt(strength) * 22));
                    for (int y = bottom; y < surface; y++) {
                        chunk.setBlock(x, y, z, y >= surface - 3 ? DIRT : CALCITE);
                    }
                    chunk.setBlock(x, surface, z, GRASS_BLOCK);
                }

                if (clouds.fbm(worldX * 0.035, worldZ * 0.035, 2) > CLOUD_THRESHOLD) {
                    for (int y = Math.max(minY, CLOUD_LEVEL); y <= Math.min(maxY, CLOUD_LEVEL + 1); y++) {
                        chunk.setBlock(x, y, z, CLOUD);
                    }
                }

                // biomes are stored by cells of 4x4x4: one write per cell
                if ((x & 3) == 0 && (z & 3) == 0) {
                    for (int y = minY; y <= maxY; y += 4) {
                        chunk.setBiome(x, y, z, BIOME);
                    }
                }
            }
        }
    }

    /**
     * {@return how deep into an island a column lies}, from {@code 0} for the void to {@code 1} for
     * the heart of an island
     */
    private double islandStrength(final int worldX, final int worldZ) {
        final double noise = islands.fbm(worldX * 0.012, worldZ * 0.012, 3);
        if (noise <= ISLAND_THRESHOLD) {
            return 0.0;
        }
        return Math.min(1.0, (noise - ISLAND_THRESHOLD) / (ISLAND_HEART - ISLAND_THRESHOLD));
    }

    @Override
    public DimensionTypeDefinition dimensionType() {
        return TestDimensionTypes.AETHER;
    }

    @Override
    public GenerationDescriptor describeForSave() {
        return GenerationDescriptor.noise(TestDimensionTypes.AETHER.key().key(), Key.key("fidorial", "aether"));
    }

    @Override
    public boolean generatesStructures() {
        return false;
    }
}
