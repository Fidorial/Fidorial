package fr.euphyllia.fidorial.server.world.light;

import fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.play.ClientboundLightUpdatePacket;
import fr.euphyllia.fidorial.server.util.ConcurrentLongSet;
import fr.euphyllia.fidorial.server.world.ChunkNetworkSerializer;
import fr.euphyllia.fidorial.server.world.ServerWorld;
import fr.euphyllia.fidorial.server.world.chunk.ChunkColumn;
import it.unimi.dsi.fastutil.longs.LongIterator;
import it.unimi.dsi.fastutil.longs.LongSet;
import net.kyori.adventure.key.Key;
import net.kyori.adventure.text.logger.slf4j.ComponentLogger;
import org.jspecify.annotations.Nullable;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;

/**
 * Sends the light of the chunks that changed to their viewers, once a tick, as vanilla does.
 * <p>
 * Light workers only mark the chunks they changed, and each chunk keeps which of its sections
 * changed ({@link ChunkLightData#takeChanges()}): however many light tasks ran on a chunk during a
 * tick, one packet then carries the sections that changed. Sending the whole light of a chunk at
 * the end of each light task flooded the connections as soon as a redstone clock toggled lamps.
 */
public final class LightBroadcaster {

    private static final ComponentLogger LOGGER = ComponentLogger.logger(LightBroadcaster.class);

    private static final long INTERVAL_MILLIS = 50L;

    private final ChunkNetworkSerializer serializer;
    private final Function<Key, @Nullable ServerWorld> worldLookup;
    private final Map<Key, ConcurrentLongSet> changedChunks = new ConcurrentHashMap<>();
    private final ScheduledExecutorService ticker;

    public LightBroadcaster(final ChunkNetworkSerializer serializer, final Function<Key, @Nullable ServerWorld> worldLookup) {
        this.serializer = serializer;
        this.worldLookup = worldLookup;
        this.ticker = Executors.newSingleThreadScheduledExecutor(
                r -> Thread.ofPlatform().name("fidorial-light-broadcast").unstarted(r));
        ticker.scheduleWithFixedDelay(this::broadcast, INTERVAL_MILLIS, INTERVAL_MILLIS, TimeUnit.MILLISECONDS);
    }

    /**
     * Marks chunks whose light changed, to send at the next tick.
     *
     * @param world     the world of the chunks
     * @param chunkKeys the chunks
     */
    public void markChanged(final Key world, final LongSet chunkKeys) {
        if (!chunkKeys.isEmpty()) {
            changedChunks.computeIfAbsent(world, _ -> new ConcurrentLongSet()).addAll(chunkKeys);
        }
    }

    private void broadcast() {
        for (final Map.Entry<Key, ConcurrentLongSet> entry : changedChunks.entrySet()) {
            final ConcurrentLongSet changed = entry.getValue();
            if (changed.isEmpty()) {
                continue;
            }
            // a chunk marked again meanwhile keeps its sections marked in its light data: the ones
            // taken below are sent now, those marked later go with the next tick
            final LongSet chunkKeys = changed.snapshot();
            changed.removeAll(chunkKeys);

            final ServerWorld world = worldLookup.apply(entry.getKey());
            if (world == null) {
                changedChunks.remove(entry.getKey());
                continue;
            }
            try {
                broadcast(world, chunkKeys);
            } catch (final Throwable t) {
                LOGGER.error("Light updates could not be sent in world {}", entry.getKey(), t);
            }
        }
    }

    private void broadcast(final ServerWorld world, final LongSet chunkKeys) {
        final boolean hasSkylight = world.dimensionType().hasSkylight();
        final LongIterator it = chunkKeys.iterator();
        while (it.hasNext()) {
            final long key = it.nextLong();
            // an unviewed chunk keeps its changes: a viewer gets its light with the chunk itself
            if (!world.isViewed(key)) {
                continue;
            }
            final ChunkColumn column = world.loadedColumn((int) (key >> 32), (int) key);
            if (column == null) {
                continue;
            }
            final LightChanges changes = column.lightData().takeChanges();
            if (!changes.isEmpty(hasSkylight)) {
                world.sendToChunkViewers(key, new ClientboundLightUpdatePacket(serializer, column, hasSkylight, changes));
            }
        }
    }

    public void shutdown() {
        ticker.shutdownNow();
    }
}
