package fr.euphyllia.fidorial.server.world.structure.gen;

import fr.euphyllia.fidorial.server.world.ChunkGenerator;
import fr.euphyllia.fidorial.server.world.chunk.BlockState;
import fr.euphyllia.fidorial.server.world.chunk.ChunkColumn;
import fr.euphyllia.fidorial.server.world.generation.NoiseChunkGenerator;
import fr.euphyllia.fidorial.server.world.generation.terrain.GenChunk;
import fr.euphyllia.fidorial.server.world.structure.FutureCache;
import fr.euphyllia.fidorial.server.world.structure.worldgen.TerrainView;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.registry.keys.BlockTypeKeys;
import fr.fidorial.world.ChunkPos;
import fr.fidorial.world.biome.BiomeDefinition;
import org.jspecify.annotations.Nullable;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.LongPredicate;

public final class TerrainProbe implements TerrainView {

    private static final int SUMMARIES = 8192;
    private static final int PROTO_CHUNKS = 256;
    private static final int COLUMNS = 4096;
    private static final BlockState AIR = BlockState.defaultOf(BlockTypeKeys.AIR);

    private final ChunkGenerator base;
    private final FutureCache<Long, Column> columns = new FutureCache<>(COLUMNS);
    private final long seed;
    private final int minY;
    private final int height;
    private final FutureCache<Long, ChunkSummary> summaries = new FutureCache<>(SUMMARIES);
    private final LinkedHashMap<Long, ChunkColumn> protoChunks = new LinkedHashMap<>(PROTO_CHUNKS, 0.75F, true) {
        @Override
        protected boolean removeEldestEntry(final Map.Entry<Long, ChunkColumn> eldest) {
            return size() > PROTO_CHUNKS;
        }
    };

    public TerrainProbe(final ChunkGenerator base, final long seed) {
        this.base = base;
        this.seed = seed;
        this.minY = base.dimensionType().minY();
        this.height = base.dimensionType().height();
    }

    public ChunkSummary summary(final int chunkX, final int chunkZ) {
        return summaries.get(ChunkPos.chunkKey(chunkX, chunkZ), key -> {
            final ChunkSummary terrain = terrainSummary(chunkX, chunkZ);
            if (terrain != null) {
                return terrain;
            }
            final ChunkColumn column = base.generate(chunkX, chunkZ);
            final ChunkSummary summary = ChunkSummary.of(column);
            synchronized (protoChunks) {
                protoChunks.putIfAbsent(key, column);
            }
            return summary;
        });
    }


    /**
     * {@return the summary of the terrain the noise generator shapes for a chunk, before its features; {@code null}
     * when the chunks do not come from the noise generator}
     *
     * <p>A structure only needs the height of the ground and the biomes. Generating the chunk for them would also
     * decorate it, and a decoration needs the terrain of the 25 chunks around: probing one column would cost 25
     * terrains instead of one. The terrain is the one the generator keeps for the decorations, so the work is not
     * lost when the chunk is generated later.</p>
     */
    private @Nullable ChunkSummary terrainSummary(final int chunkX, final int chunkZ) {
        final NoiseChunkGenerator noise = base.noise();
        if (noise == null) {
            return null;
        }
        return ChunkSummary.of(noise.terrain(chunkX, chunkZ), noise.biomes(), minY, height);
    }

    public void offer(final int chunkX, final int chunkZ, final ChunkColumn column) {
        if (base.noise() != null) {
            // a noise chunk is summed up from its terrain, and only if a structure asks: the decorated column
            // would give other heights than the terrain summary does
            return;
        }
        summaries.get(ChunkPos.chunkKey(chunkX, chunkZ), key -> ChunkSummary.of(column));
    }

    /**
     * {@return a chunk of a generator that is not a noise generator, generated once and kept for its generation}
     */
    private ChunkColumn baseChunk(final int chunkX, final int chunkZ) {
        final long key = ChunkPos.chunkKey(chunkX, chunkZ);
        synchronized (protoChunks) {
            final ChunkColumn cached = protoChunks.get(key);
            if (cached != null) {
                return cached;
            }
        }
        final ChunkColumn column = base.generate(chunkX, chunkZ);
        summaries.get(key, _ -> ChunkSummary.of(column));
        synchronized (protoChunks) {
            final ChunkColumn raced = protoChunks.putIfAbsent(key, column);
            return raced == null ? column : raced;
        }
    }

    /**
     * {@inheritDoc}
     *
     * <p>Read, like the summaries, from the terrain the noise generator shapes before its features, so that no
     * chunk is decorated to read one column.</p>
     */
    @Override
    public Column column(final int x, final int z) {
        return columns.get(ChunkPos.chunkKey(x, z), _ -> {
            final BlockState[] states = new BlockState[height];
            final NoiseChunkGenerator noise = base.noise();
            if (noise != null) {
                final GenChunk terrain = noise.terrain(x >> 4, z >> 4);
                for (int i = 0; i < height; i++) {
                    states[i] = terrain.get(x & 15, minY + i, z & 15);
                }
            } else {
                final ChunkColumn chunk = baseChunk(x >> 4, z >> 4);
                for (int i = 0; i < height; i++) {
                    states[i] = chunk.getBlock(x & 15, minY + i, z & 15);
                }
            }
            return y -> y < minY || y >= minY + height ? AIR : states[y - minY];
        });
    }

    @Override
    public TypedKey<BiomeDefinition> sourceBiome(final int x, final int y, final int z) {
        final NoiseChunkGenerator noise = base.noise();
        return noise == null ? biome(x, y, z) : noise.biomeAt(x, y, z).key();
    }

    @Override
    public TypedKey<BiomeDefinition> noiseBiome(final int x, final int y, final int z) {
        final NoiseChunkGenerator noise = base.noise();
        return noise == null ? biome(x, y, z) : noise.biomes().get(noise.noiseBiome(x >> 2, y >> 2, z >> 2)).key();
    }

    @Override
    public float temperature(final int x, final int y, final int z) {
        final NoiseChunkGenerator noise = base.noise();
        return noise == null ? 0.8F : noise.biomeAt(x, y, z).temperature();
    }

    @Override
    public int generationHeight() {
        final NoiseChunkGenerator noise = base.noise();
        return noise == null ? height : Math.min(height, noise.settings().minY() + noise.settings().height() - minY);
    }

    @Override
    public int seaLevel() {
        final NoiseChunkGenerator noise = base.noise();
        return noise == null ? TerrainView.super.seaLevel() : noise.settings().seaLevel();
    }

    public @Nullable ChunkColumn takeProtoChunk(final int chunkX, final int chunkZ) {
        synchronized (protoChunks) {
            return protoChunks.remove(ChunkPos.chunkKey(chunkX, chunkZ));
        }
    }

    /**
     * Forgets the summaries and columns no structure asked for since a time, but those of the chunks near a player.
     *
     * @param unusedSince a {@link System#nanoTime()} value
     * @param near        whether a chunk, by {@link ChunkPos#chunkKey}, is near a player
     */
    public void expire(final long unusedSince, final LongPredicate near) {
        summaries.expire(unusedSince, near::test);
        columns.expire(unusedSince, key -> {
            // a column is keyed by its block, the player test by chunk
            final int blockX = (int) (key >> 32);
            final int blockZ = (int) key.longValue();
            return near.test(ChunkPos.chunkKey(blockX >> 4, blockZ >> 4));
        });
    }

    public void clear() {
        summaries.clear();
        columns.clear();
        synchronized (protoChunks) {
            protoChunks.clear();
        }
    }

    @Override
    public long seed() {
        return seed;
    }

    @Override
    public int minY() {
        return minY;
    }

    @Override
    public int height() {
        return height;
    }

    @Override
    public int worldSurface(final int x, final int z) {
        return summary(x >> 4, z >> 4).worldSurface(x & 15, z & 15);
    }

    @Override
    public int oceanFloor(final int x, final int z) {
        return summary(x >> 4, z >> 4).oceanFloor(x & 15, z & 15);
    }

    @Override
    public int noiseSurface(final int x, final int z) {
        return summary(x >> 4, z >> 4).noiseSurface(x & 15, z & 15);
    }

    @Override
    public TypedKey<BiomeDefinition> biome(final int x, final int y, final int z) {
        return summary(x >> 4, z >> 4).biome(x & 15, y, z & 15);
    }
}
