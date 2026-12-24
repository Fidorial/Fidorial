package fr.euphyllia.fidorial.server.entity;

import ca.spottedleaf.concurrentutil.map.concurrent.ints.ConcurrentChainedInt2ReferenceHashTable;
import ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable;
import fr.euphyllia.fidorial.server.schedulers.ThreadedRegionRegionizer;
import fr.fidorial.world.ChunkPos;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.UnmodifiableView;
import org.jspecify.annotations.Nullable;

import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Consumer;
import java.util.function.Predicate;

public final class EntityManager {

    private final ConcurrentChainedInt2ReferenceHashTable<@Nullable AbstractEntity> byId =
            ConcurrentChainedInt2ReferenceHashTable.createWithExpected(1024);
    private final Map<UUID, AbstractEntity> byUuid = new ConcurrentHashMap<>(1024);
    private final ConcurrentChainedLong2ReferenceHashTable<Set<AbstractEntity>> byChunk =
            ConcurrentChainedLong2ReferenceHashTable.createWithExpected(1024);
    private final ConcurrentChainedLong2ReferenceHashTable<Set<AbstractEntity>> bySection =
            new ConcurrentChainedLong2ReferenceHashTable<>();

    private static long sectionKey(final ChunkPos pos) {
        return sectionKey(
                ThreadedRegionRegionizer.chunkToSection(pos.x()), ThreadedRegionRegionizer.chunkToSection(pos.z()));
    }

    private static long sectionKey(final int sectionX, final int sectionZ) {
        return ((long) sectionZ << 32) | (sectionX & 0xFFFFFFFFL);
    }

    @ApiStatus.Internal
    public void add(final AbstractEntity entity) {
        byId.put(entity.entityId(), entity);
        byUuid.put(entity.uuid(), entity);
        final ChunkPos chunk = entity.chunk();
        addTo(byChunk, ChunkPos.chunkKey(chunk), entity);
        addTo(bySection, sectionKey(chunk), entity);
    }

    /// Adds an entity to the set of a key, within the lock the table holds on that key. Added once
    /// `computeIfAbsent` has returned, it could land in a set that another thread, the one
    /// owning the region an entity crossing a border enters, emptied and dropped in between: the
    /// entity would then be in no set, and never ticked.
    private static void addTo(final ConcurrentChainedLong2ReferenceHashTable<Set<AbstractEntity>> table,
                              final long key, final AbstractEntity entity) {
        table.compute(key, (_, set) -> {
            final Set<AbstractEntity> into = set != null ? set : ConcurrentHashMap.newKeySet();
            into.add(entity);
            return into;
        });
    }

    @ApiStatus.Internal
    public void remove(final AbstractEntity entity) {
        byId.remove(entity.entityId());
        byUuid.remove(entity.uuid());
        final ChunkPos chunk = entity.chunk();
        byChunk.computeIfPresent(ChunkPos.chunkKey(chunk), (_, set) -> {
            set.remove(entity);
            return set.isEmpty() ? null : set;
        });
        bySection.computeIfPresent(sectionKey(chunk), (_, set) -> {
            set.remove(entity);
            return set.isEmpty() ? null : set;
        });
    }

    @ApiStatus.Internal
    public void moved(final AbstractEntity entity, final ChunkPos from, final ChunkPos to) {
        if (from.equals(to) || byId.get(entity.entityId()) != entity) {
            return; // one that left with its chunk meanwhile would be there twice once that chunk is back
        }
        byChunk.computeIfPresent(ChunkPos.chunkKey(from), (_, set) -> {
            set.remove(entity);
            return set.isEmpty() ? null : set;
        });
        addTo(byChunk, ChunkPos.chunkKey(to), entity);

        final long fromSection = sectionKey(from);
        final long toSection = sectionKey(to);
        if (fromSection != toSection) {
            bySection.computeIfPresent(fromSection, (_, set) -> {
                set.remove(entity);
                return set.isEmpty() ? null : set;
            });
            addTo(bySection, toSection, entity);
        }
    }

    public @Nullable AbstractEntity byId(final int entityId) {
        return byId.get(entityId);
    }

    public @Nullable AbstractEntity byUuid(final UUID uuid) {
        return byUuid.get(uuid);
    }

    public Set<AbstractEntity> inChunk(final ChunkPos pos) {
        return byChunk.getOrDefault(ChunkPos.chunkKey(pos), Set.of());
    }

    public Set<AbstractEntity> inSection(final int sectionX, final int sectionZ) {
        return bySection.getOrDefault(sectionKey(sectionX, sectionZ), Set.of());
    }

    @SuppressWarnings("NullAway") // the table never holds null values
    public @UnmodifiableView Collection<AbstractEntity> all() {
        //noinspection NullableProblems
        return Collections.unmodifiableCollection(byId.values());
    }

    public @Nullable AbstractEntity findInChunkRange(final int chunkX, final int chunkZ, final int chunkRadius, final Predicate<AbstractEntity> filter) {
        for (int x = chunkX - chunkRadius; x <= chunkX + chunkRadius; x++) {
            for (int z = chunkZ - chunkRadius; z <= chunkZ + chunkRadius; z++) {
                final Set<AbstractEntity> entitySet = byChunk.get(ChunkPos.chunkKey(x, z));
                if (entitySet == null) {
                    continue;
                }
                for (final AbstractEntity entity : entitySet) {
                    if (filter.test(entity)) {
                        return entity;
                    }
                }
            }
        }
        return null;
    }

    public void forEachInChunkRange(final int chunkX, final int chunkZ, final int chunkRadius, final Consumer<AbstractEntity> action) {
        for (int x = chunkX - chunkRadius; x <= chunkX + chunkRadius; x++) {
            for (int z = chunkZ - chunkRadius; z <= chunkZ + chunkRadius; z++) {
                final Set<AbstractEntity> entitySet = byChunk.get(ChunkPos.chunkKey(x, z));
                if (entitySet == null || entitySet.isEmpty()) {
                    continue;
                }
                for (final AbstractEntity entity : entitySet) {
                    action.accept(entity);
                }
            }
        }
    }

    public void forEachNear(final ChunkPos center, final double blockRadius, final Consumer<AbstractEntity> action) {
        final int chunkRadius = (int) Math.ceil(blockRadius / 16.0);
        forEachInChunkRange(center.x(), center.z(), chunkRadius, action);
    }

    public int count() {
        return byId.size();
    }
}
