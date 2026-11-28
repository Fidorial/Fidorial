package fr.euphyllia.fidorial.server.world.structure;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.function.Function;
import java.util.function.Predicate;

public final class FutureCache<K, V> {

    private final int capacity;
    // in access order: the slot least recently asked for comes first
    private final LinkedHashMap<K, Slot<V>> entries;

    public FutureCache(final int capacity) {
        this.capacity = capacity;
        this.entries = new LinkedHashMap<>(capacity, 0.75F, true) {
            @Override
            protected boolean removeEldestEntry(final Map.Entry<K, Slot<V>> eldest) {
                return size() > FutureCache.this.capacity;
            }
        };
    }

    public V get(final K key, final Function<K, V> loader) {
        final Slot<V> slot;
        final boolean owner;
        synchronized (entries) {
            final long now = System.nanoTime();
            final Slot<V> existing = entries.get(key);
            if (existing != null) {
                existing.lastUse = now;
                slot = existing;
                owner = false;
            } else {
                slot = new Slot<>(new CompletableFuture<>(), now);
                entries.put(key, slot);
                owner = true;
            }
        }
        final CompletableFuture<V> future = slot.future;
        if (owner) {
            try {
                future.complete(loader.apply(key));
            } catch (final Throwable failure) {
                synchronized (entries) {
                    entries.remove(key, slot);
                }
                future.completeExceptionally(failure);
            }
        }
        try {
            return future.join();
        } catch (final CompletionException failure) {
            if (failure.getCause() instanceof final RuntimeException runtime) {
                throw runtime;
            }
            throw failure;
        }
    }

    /**
     * Computes the value of a key on the calling thread when no thread has started it yet, and returns at once
     * when one has, without waiting for it.
     *
     * <p>Threads that will soon all {@link #get} the same keys call this first: each one takes the keys nobody is
     * on, instead of every thread queueing behind the one computing the first key.</p>
     *
     * @return whether this thread computed the value
     */
    public boolean prefetch(final K key, final Function<K, V> loader) {
        final Slot<V> slot;
        synchronized (entries) {
            if (entries.containsKey(key)) {
                return false;
            }
            slot = new Slot<>(new CompletableFuture<>(), System.nanoTime());
            entries.put(key, slot);
        }
        try {
            slot.future.complete(loader.apply(key));
        } catch (final Throwable failure) {
            synchronized (entries) {
                entries.remove(key, slot);
            }
            slot.future.completeExceptionally(failure);
            if (failure instanceof final Error error) {
                throw error;
            }
            // the next get computes it again and reports the failure to its caller
        }
        return true;
    }

    public void put(final K key, final V value) {
        synchronized (entries) {
            final long now = System.nanoTime();
            // get moves an existing slot last, as its new use time asks
            final Slot<V> existing = entries.get(key);
            if (existing != null) {
                existing.lastUse = now;
            } else {
                entries.put(key, new Slot<>(CompletableFuture.completedFuture(value), now));
            }
        }
    }

    /**
     * Forgets the values nobody asked for since a time; the values still being computed stay.
     *
     * @param unusedSince a {@link System#nanoTime()} value: the values last asked for before it go
     * @return how many values were forgotten
     */
    public int expire(final long unusedSince) {
        return expire(unusedSince, key -> false);
    }

    /**
     * Forgets the values nobody asked for since a time, but those of the keys to keep; the values still being
     * computed stay.
     *
     * @param unusedSince a {@link System#nanoTime()} value: the values last asked for before it go
     * @param keep        the keys whose values stay, however old
     * @return how many values were forgotten
     */
    public int expire(final long unusedSince, final Predicate<? super K> keep) {
        int removed = 0;
        synchronized (entries) {
            final Iterator<Map.Entry<K, Slot<V>>> slots = entries.entrySet().iterator();
            while (slots.hasNext()) {
                final Map.Entry<K, Slot<V>> entry = slots.next();
                final Slot<V> slot = entry.getValue();
                if (slot.lastUse - unusedSince >= 0) {
                    // in access order: every slot after this one was asked for later still
                    break;
                }
                if (slot.future.isDone() && !keep.test(entry.getKey())) {
                    slots.remove();
                    removed++;
                }
            }
        }
        return removed;
    }

    public void clear() {
        synchronized (entries) {
            entries.clear();
        }
    }

    /**
     * A value, computed or being computed, and when it was last asked for, by {@link System#nanoTime()}. Guarded
     * by the map.
     */
    private static final class Slot<V> {
        final CompletableFuture<V> future;
        long lastUse;

        Slot(final CompletableFuture<V> future, final long lastUse) {
            this.future = future;
            this.lastUse = lastUse;
        }
    }
}
