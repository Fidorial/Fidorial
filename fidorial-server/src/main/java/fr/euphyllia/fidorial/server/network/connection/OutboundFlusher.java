package fr.euphyllia.fidorial.server.network.connection;

import io.netty.channel.EventLoop;
import net.kyori.adventure.text.logger.slf4j.ComponentLogger;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;

/**
 * Batches the wake-ups of the event loops that a region thread asks for while it runs a region.
 *
 * <p>A packet sent from outside the event loop of its connection is queued, and that event loop is
 * woken up to write it. Netty wakes a sleeping event loop with a system call (a write to an eventfd
 * with epoll), and an idle event loop goes back to sleep as soon as it has written what was queued:
 * a region thread sending the movement of each player to each of its viewers spent nearly all its
 * time in those system calls. While a region runs, the connections are only noted here; when it is
 * done, each event loop is woken up once to write the packets of all its connections.</p>
 *
 * <p>Only the threads that call {@link #begin()} batch: the others still wake the event loop at
 * once. A long run of tasks does not hold the packets back: those waiting for longer than
 * {@value #MAX_DELAY_MILLIS} ms go out as soon as another connection is noted.</p>
 */
public final class OutboundFlusher {

    private static final ComponentLogger LOGGER = ComponentLogger.logger(OutboundFlusher.class);

    private static final long MAX_DELAY_MILLIS = 5;
    private static final long MAX_DELAY_NANOS = TimeUnit.MILLISECONDS.toNanos(MAX_DELAY_MILLIS);

    /**
     * Left empty on the threads that never batch, so that they allocate nothing.
     */
    private static final ThreadLocal<@Nullable OutboundFlusher> CURRENT = new ThreadLocal<>();

    private final List<ClientConnection> pending = new ArrayList<>();
    private boolean active;
    private long oldestNanos;

    private OutboundFlusher() {
    }

    /**
     * Starts batching on the current thread, until {@link #end()}.
     */
    public static void begin() {
        OutboundFlusher flusher = CURRENT.get();
        if (flusher == null) {
            flusher = new OutboundFlusher();
            CURRENT.set(flusher);
        }
        flusher.active = true;
    }

    /**
     * Stops batching on the current thread and wakes up, once each, the event loops of the
     * connections that were sent packets meanwhile.
     */
    public static void end() {
        final OutboundFlusher flusher = CURRENT.get();
        if (flusher == null || !flusher.active) {
            return;
        }
        flusher.active = false;
        flusher.flush();
    }

    /**
     * @return the batch of the current thread, or {@code null} if it is not batching
     */
    static @Nullable OutboundFlusher current() {
        final OutboundFlusher flusher = CURRENT.get();
        return flusher != null && flusher.active ? flusher : null;
    }

    /**
     * Notes a connection whose queued packets are written when the batch ends.
     */
    void defer(final ClientConnection connection) {
        final long now = System.nanoTime();
        if (pending.isEmpty()) {
            oldestNanos = now;
        }
        pending.add(connection);
        if (now - oldestNanos > MAX_DELAY_NANOS) {
            flush();
        }
    }

    private void flush() {
        if (pending.isEmpty()) {
            return;
        }
        final Map<EventLoop, List<ClientConnection>> byLoop = new IdentityHashMap<>();
        for (final ClientConnection connection : pending) {
            byLoop.computeIfAbsent(connection.eventLoop(), _ -> new ArrayList<>()).add(connection);
        }
        pending.clear();
        for (final Map.Entry<EventLoop, List<ClientConnection>> entry : byLoop.entrySet()) {
            final List<ClientConnection> connections = entry.getValue();
            try {
                entry.getKey().execute(() -> drainAll(connections));
            } catch (final RejectedExecutionException e) {
                // the event loop is shutting down with the server: its connections are closing
                LOGGER.debug("Could not write the packets of {} connection(s): event loop stopped", connections.size());
            }
        }
    }

    private static void drainAll(final List<ClientConnection> connections) {
        for (final ClientConnection connection : connections) {
            try {
                connection.drainOutbound();
            } catch (final Throwable t) {
                LOGGER.error("Writing the queued packets of {} failed", connection.username(), t);
            }
        }
    }
}
