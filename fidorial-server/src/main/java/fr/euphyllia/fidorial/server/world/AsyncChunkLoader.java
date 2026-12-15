package fr.euphyllia.fidorial.server.world;

import fr.euphyllia.fidorial.server.world.chunk.ChunkColumn;

import java.util.concurrent.CompletableFuture;

@FunctionalInterface
public interface AsyncChunkLoader {

    CompletableFuture<ChunkColumn> loadAsync(ServerWorld world, int chunkX, int chunkZ);

    /**
     * Runs a task for the chunks off the region threads, such as generating a chunk again. Runs it
     * at once by default.
     *
     * @param task the task
     */
    default void execute(final Runnable task) {
        task.run();
    }
}
