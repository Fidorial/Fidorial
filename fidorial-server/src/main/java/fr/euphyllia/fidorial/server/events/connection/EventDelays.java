package fr.euphyllia.fidorial.server.events.connection;

import com.google.common.base.Preconditions;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.concurrent.CompletionStage;

/**
 * The work the listeners of an event asked the server to wait for before it acts on the event.
 *
 * <p>Stages are accepted while the listeners run, and refused once the server {@linkplain #seal() sealed}
 * the event to wait for them.</p>
 */
public final class EventDelays {

    private final String eventName;
    private final List<CompletableFuture<?>> stages = new ArrayList<>();
    private boolean sealed;

    /**
     * @param eventName the name of the event, for error messages
     */
    public EventDelays(final String eventName) {
        this.eventName = eventName;
    }

    /**
     * Adds a stage to wait for.
     *
     * @param stage the stage
     * @throws IllegalArgumentException if {@code stage} is null
     * @throws IllegalStateException    if the listeners have all run
     */
    public synchronized void add(final CompletionStage<?> stage) {
        Preconditions.checkArgument(stage != null, "The stage passed to %s.delayUntil() must not be null", eventName);
        Preconditions.checkState(!sealed, "%s.delayUntil() must be called while the event is handled", eventName);
        stages.add(stage.toCompletableFuture());
    }

    /**
     * Gets what made a stage fail, without the wrapping of {@link CompletableFuture}.
     *
     * @param failure the failure of the stage
     * @return the exception the plugin threw, or {@code failure} itself
     */
    public static Throwable cause(final Throwable failure) {
        return failure instanceof CompletionException && failure.getCause() != null ? failure.getCause() : failure;
    }

    /**
     * Stops accepting stages, and gets what to wait for.
     *
     * @return a stage completing once every stage added has, exceptionally if one of them did; {@code null}
     * when there is nothing to wait for
     */
    public synchronized @Nullable CompletableFuture<?> seal() {
        sealed = true;
        if (stages.isEmpty()) {
            return null;
        }
        return CompletableFuture.allOf(stages.toArray(CompletableFuture[]::new));
    }
}
