package fr.euphyllia.fidorial.server.world.portal;

import fr.euphyllia.fidorial.server.entity.player.ServerPlayer;
import fr.euphyllia.fidorial.server.world.ServerWorld;
import fr.euphyllia.fidorial.server.world.chunk.ChunkColumn;
import fr.euphyllia.fidorial.server.world.chunk.Heightmap;
import fr.fidorial.entity.RespawnPoint;
import fr.fidorial.math.Location;
import fr.fidorial.world.ChunkPos;
import fr.fidorial.world.portal.PortalExit;

import java.util.Optional;
import java.util.concurrent.CompletableFuture;

/**
 * Where the traveller respawns: {@link fr.fidorial.world.portal.PortalType.Builder.Exit#spawn}. A
 * player comes out at their respawn point when it lies in the world gone to, at the spawn of that
 * world otherwise, looking the way it does; any other entity comes out on the {@code surface} of the
 * column of the spawn, turned by as much as the spawn is.
 *
 * @param surface the height map giving the ground of the column of the spawn
 */
record SpawnExit(Heightmap surface) implements ExitRule {

    @Override
    public CompletableFuture<Optional<PortalExit>> exit(final Request request) {
        final ServerWorld to = request.to();
        if (request.entity() instanceof final ServerPlayer player) {
            final RespawnPoint point = player.respawnPoint();
            final Location spawn = point != null && point.world().key().equals(to.key())
                    ? point.position().toLocation(to)
                    : to.spawnLocation();
            final ChunkPos chunk = spawn.chunk();
            final PortalExit exit = new ExitPoint(null, _ -> spawn);
            return to.chunkAsync(chunk.x(), chunk.z()).thenApply(_ -> Optional.of(exit));
        }
        final Location spawn = to.spawnLocation();
        final int x = (int) Math.floor(spawn.x());
        final int z = (int) Math.floor(spawn.z());
        final ChunkPos chunk = new ChunkPos(x >> 4, z >> 4);
        return to.chunkAsync(chunk.x(), chunk.z()).thenCompose(_ -> FidorialPortalEngine.onRegion(to, chunk, () -> {
            final ChunkColumn column = to.loadedColumn(chunk.x(), chunk.z());
            final int y = column == null ? (int) Math.floor(spawn.y()) : column.height(surface, x & 15, z & 15);
            final PortalExit exit = new ExitPoint(null,
                    origin -> Location.of(to, x + 0.5, y, z + 0.5, origin.yaw() + spawn.yaw(), origin.pitch() + spawn.pitch()));
            return Optional.of(exit);
        }));
    }
}
