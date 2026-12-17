package fr.euphyllia.fidorial.server.world;

import fr.euphyllia.fidorial.server.schedulers.RepeatingTask;
import fr.euphyllia.fidorial.server.world.chunk.BlockState;
import fr.euphyllia.fidorial.server.world.chunk.ChunkColumn;
import fr.fidorial.scheduler.ScheduledTask;
import fr.fidorial.world.Chunk;
import fr.fidorial.world.World;

import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;

public final class ServerChunk implements Chunk {

    private final ServerWorld world;
    private final ChunkColumn column;
    private final BlockStateRegistry blockStates;

    public ServerChunk(final ServerWorld world, final ChunkColumn column, final BlockStateRegistry blockStates) {
        this.world = world;
        this.column = column;
        this.blockStates = blockStates;
    }

    public ChunkColumn column() {
        return column;
    }

    @Override
    public World world() {
        return world;
    }

    @Override
    public int chunkX() {
        return column.chunkX();
    }

    @Override
    public int chunkZ() {
        return column.chunkZ();
    }

    @Override
    public int minY() {
        return column.minY();
    }

    @Override
    public int height() {
        return column.height();
    }

    @Override
    public int blockStateId(final int localX, final int worldY, final int localZ) {
        return blockStates.networkId(column.getBlock(localX & 15, worldY, localZ & 15));
    }

    @Override
    public CompletableFuture<Boolean> setBlockStateId(final int localX, final int worldY, final int localZ, final int stateId) {
        final CompletableFuture<Boolean> future = new CompletableFuture<>();
        final boolean scheduled = this.execute(() -> {
            if (worldY < column.minY() || worldY >= column.minY() + column.height()) {
                future.complete(false);
                return;
            }
            final BlockState state = blockStates.byId(stateId);
            column.setBlock(localX & 15, worldY, localZ & 15, state);
            world.markDirty(column.chunkX(), column.chunkZ());
            future.complete(true);
        }, () -> future.complete(false));
        if (!scheduled) future.complete(false);
        return future;
    }

    @Override
    public int blockLight(final int localX, final int worldY, final int localZ) {
        return world.blockLightAt(worldX(localX), worldY, worldZ(localZ));
    }

    @Override
    public int skyLight(final int localX, final int worldY, final int localZ) {
        return world.skyLightAt(worldX(localX), worldY, worldZ(localZ));
    }

    @Override
    public int lightLevel(final int localX, final int worldY, final int localZ) {
        return world.lightLevelAt(worldX(localX), worldY, worldZ(localZ));
    }

    private int worldX(final int localX) {
        return (column.chunkX() << 4) | (localX & 15);
    }

    private int worldZ(final int localZ) {
        return (column.chunkZ() << 4) | (localZ & 15);
    }

    @Override
    public boolean execute(final Runnable task, final Runnable retired) {
        if (!world.isChunkLoaded(column.chunkX(), column.chunkZ())) {
            return false;
        }
        return world().scheduler().execute(world().key(), pos(), () -> runOrRetire(task, retired));
    }

    @Override
    public boolean executeDelayed(final Runnable task, final Runnable retired, final long delayTicks) {
        if (!world.isChunkLoaded(column.chunkX(), column.chunkZ())) {
            return false;
        }
        return world().scheduler().executeDelayed(world().key(), pos(), () -> runOrRetire(task, retired), delayTicks);
    }

    /**
     * {@inheritDoc}
     *
     * <p>Retired once the chunk is unloaded, when its next run comes.</p>
     */
    @Override
    public Optional<ScheduledTask> executeRepeating(final Consumer<ScheduledTask> task, final Runnable retired,
                                                    final long delayTicks, final long periodTicks) {
        RepeatingTask.check(task, retired, delayTicks, periodTicks);
        if (!world.isChunkLoaded(column.chunkX(), column.chunkZ())) {
            return Optional.empty();
        }
        return world().scheduler().executeRepeating(world().key(), pos(), scheduled -> {
            if (world.loadedColumn(column.chunkX(), column.chunkZ()) == column) {
                task.accept(scheduled);
            } else if (scheduled.cancel()) {
                retired.run();
            }
        }, delayTicks, periodTicks);
    }

    @Override
    public boolean isOwnedByCurrentThread() {
        return world().scheduler().isOwnedByCurrentThread(world().key(), pos());
    }

    private void runOrRetire(final Runnable task, final Runnable retired) {
        if (world.loadedColumn(column.chunkX(), column.chunkZ()) == column) {
            task.run();
        } else {
            retired.run();
        }
    }
}
