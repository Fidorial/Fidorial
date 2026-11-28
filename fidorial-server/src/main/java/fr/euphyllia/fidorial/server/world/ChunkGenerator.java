package fr.euphyllia.fidorial.server.world;

import fr.euphyllia.fidorial.server.world.chunk.ChunkColumn;
import fr.euphyllia.fidorial.server.world.generation.NoiseChunkGenerator;
import fr.fidorial.world.dimension.DimensionTypeDefinition;
import org.jspecify.annotations.Nullable;

import java.util.function.LongPredicate;

public interface ChunkGenerator {

    ChunkColumn generate(int chunkX, int chunkZ);

    ChunkGeneratorConfig describeForSave();

    DimensionTypeDefinition dimensionType();

    default boolean generatesStructures() {
        return true;
    }

    /**
     * {@return the noise generator producing the chunks, through any wrapper, or {@code null} when the chunks come from elsewhere}
     */
    default @Nullable NoiseChunkGenerator noise() {
        return null;
    }

    /**
     * Forgets what the generator keeps between chunks and no chunk asked for since a time: terrain of neighbours,
     * decorations waiting for their last neighbour, structure starts. All of it is computed again if a chunk ever
     * needs it.
     *
     * @param unusedSince a {@link System#nanoTime()} value
     * @param near        whether a chunk, by {@link fr.fidorial.world.ChunkPos#chunkKey}, is close enough to a
     *                    player to be needed soon: what is kept for it stays, however old
     */
    default void expireCaches(final long unusedSince, final LongPredicate near) {
    }
}
