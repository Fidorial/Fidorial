package fr.euphyllia.fidorial.server.world.tick;

import fr.fidorial.math.BlockPosition;
import fr.fidorial.world.ChunkPos;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Predicate;

/// The blocks of one section that wait for a chunk nearby.
///
/// Only the thread ticking the section changes it; the threads saving chunks read it.
final class WaitingBlocks {

    /// By the chunk they are in, then by the chunk they wait for.
    private final Map<ChunkPos, Map<ChunkPos, Map<BlockPosition, Wait>>> byChunk = new ConcurrentHashMap<>();

    /// Notes a block.
    ///
    /// @param order its rank among those that wait, if it did not yet
    /// @return `false` if that much was noted already
    boolean add(final WaitingBlock block, final long order) {
        final Map<BlockPosition, Wait> waits = byChunk
                .computeIfAbsent(block.position().chunk(), _ -> new ConcurrentHashMap<>())
                .computeIfAbsent(block.chunk(), _ -> new ConcurrentHashMap<>());
        final Wait before = waits.get(block.position());
        if (before != null && before.block().missed().compareTo(block.missed()) >= 0) {
            return false;
        }
        waits.put(block.position(), new Wait(block, before == null ? order : before.order()));
        return true;
    }

    /// Takes away the blocks whose chunk to wait for is loaded. Those of a chunk that is not loaded itself are
    /// forgotten: they were saved with it.
    List<Wait> takeReady(final Predicate<ChunkPos> loaded) {
        final List<Wait> ready = new ArrayList<>();
        byChunk.entrySet().removeIf(own -> {
            if (!loaded.test(own.getKey())) {
                return true;
            }
            own.getValue().entrySet().removeIf(missing -> loaded.test(missing.getKey()) && ready.addAll(missing.getValue().values()));
            return own.getValue().isEmpty();
        });
        return ready;
    }

    /// {@return the blocks of a chunk that wait, the first noted first}
    List<WaitingBlock> in(final ChunkPos chunk) {
        return byChunk.getOrDefault(chunk, Map.of()).values().stream()
                .flatMap(waits -> waits.values().stream())
                .sorted(Wait.ORDER)
                .map(Wait::block)
                .toList();
    }

    /// Forgets the blocks of a chunk, which goes with them.
    void forget(final ChunkPos chunk) {
        byChunk.remove(chunk);
    }

    boolean isEmpty() {
        return byChunk.isEmpty();
    }

    void clear() {
        byChunk.clear();
    }

    /// A block that waits.
    ///
    /// @param order its rank, among the ticks and the blocks of every section
    record Wait(WaitingBlock block, long order) {

        static final Comparator<Wait> ORDER = Comparator.comparingLong(Wait::order);
    }
}
