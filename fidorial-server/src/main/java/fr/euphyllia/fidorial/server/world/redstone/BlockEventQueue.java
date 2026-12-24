package fr.euphyllia.fidorial.server.world.redstone;

import fr.euphyllia.fidorial.server.schedulers.SectionKey;
import fr.euphyllia.fidorial.server.schedulers.ThreadedRegionRegionizer;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.world.ChunkPos;
import fr.fidorial.world.block.BlockType;
import net.kyori.adventure.key.Key;
import org.jspecify.annotations.Nullable;

import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.Consumer;

/// The block events waiting to run, what pistons move on, kept by section.
///
/// They run once the scheduled ticks of the region have run, in the order they were queued whatever
/// section they are in; one queued meanwhile runs in the same game tick, after those already waiting.
/// The events of a section are only ever touched by the thread owning it.
///
/// Source: the "Block events" and the order of a game tick of
/// [Tick](https://minecraft.wiki/w/Tick).
final class BlockEventQueue {

    /// How many events run at most in one go, so that blocks endlessly queuing events never hang a
    /// region: the others wait for the next game tick.
    private static final int MAX_EVENTS = 65536;

    private final ThreadedRegionRegionizer regionizer;
    private final Map<SectionKey, Waiting> sections = new ConcurrentHashMap<>();
    private final AtomicLong order = new AtomicLong();

    BlockEventQueue(final ThreadedRegionRegionizer regionizer) {
        this.regionizer = regionizer;
    }

    /// Queues an event, unless an equal one is already waiting. Called by the thread owning the block.
    void add(final BlockEvent event) {
        final ChunkPos chunk = event.position().chunk();
        final SectionKey section = SectionKey.of(event.world(), chunk);
        Waiting waiting = sections.get(section);
        if (waiting == null) {
            waiting = new Waiting(chunk);
            sections.put(section, waiting);
            // keeps the section ticking until its events ran
            regionizer.addTicket(event.world(), chunk);
        }
        waiting.events.putIfAbsent(event, order.getAndIncrement());
    }

    /// Runs every event waiting in the sections of a world the current thread owns, those queued
    /// meanwhile included.
    void runOwned(final Key world, final Consumer<BlockEvent> runner) {
        if (sections.isEmpty()) {
            return;
        }
        for (int count = 0; count < MAX_EVENTS; count++) {
            final BlockEvent next = pollOldest(world);
            if (next == null) {
                return;
            }
            runner.accept(next);
        }
    }

    private @Nullable BlockEvent pollOldest(final Key world) {
        Waiting oldest = null;
        long oldestOrder = Long.MAX_VALUE;
        for (final Map.Entry<SectionKey, Waiting> entry : sections.entrySet()) {
            final SectionKey key = entry.getKey();
            final Waiting waiting = entry.getValue();
            if (!key.world().equals(world) || !regionizer.isOwnedByCurrentThread(world, waiting.ticket)) {
                continue;
            }
            final Map.Entry<BlockEvent, Long> first = waiting.events.firstEntry();
            if (first == null) {
                sections.remove(key, waiting);
                regionizer.removeTicket(world, waiting.ticket);
            } else if (first.getValue() < oldestOrder) {
                oldest = waiting;
                oldestOrder = first.getValue();
            }
        }
        if (oldest == null) {
            return null;
        }
        return oldest.events.pollFirstEntry().getKey();
    }

    /// Takes away the events waiting in a chunk being unloaded, on the thread owning it.
    ///
    /// @return where their blocks are
    Set<BlockPosition> takeOut(final Key world, final ChunkPos chunk) {
        final Waiting waiting = sections.get(SectionKey.of(world, chunk));
        if (waiting == null || waiting.events.isEmpty()) {
            return Set.of();
        }
        final Set<BlockPosition> blocks = new LinkedHashSet<>();
        waiting.events.keySet().removeIf(event -> {
            if (!event.position().chunk().equals(chunk)) {
                return false;
            }
            blocks.add(event.position());
            return true;
        });
        return blocks;
    }

    /// Forgets the events of a world the server unloaded: its regions stopped, and their tickets went
    /// with them.
    void forget(final Key world) {
        sections.keySet().removeIf(section -> section.world().equals(world));
    }

    /// An event waiting for a block.
    ///
    /// @param world    the world of the block
    /// @param position where the block is
    /// @param block    the type of the block; the event is dropped if another one stands there
    /// @param type     what the event is, as the block defines it
    /// @param data     the value going with it
    record BlockEvent(Key world, BlockPosition position, TypedKey<BlockType> block, int type, int data) {
    }

    /// The events waiting in one section, each with the order it was queued in.
    private static final class Waiting {

        private final ChunkPos ticket;
        private final LinkedHashMap<BlockEvent, Long> events = new LinkedHashMap<>();

        Waiting(final ChunkPos ticket) {
            this.ticket = ticket;
        }
    }
}
