package fr.fidorial.scheduler;

import com.google.common.base.Preconditions;
import fr.fidorial.math.Location;
import fr.fidorial.world.ChunkPos;
import net.kyori.adventure.key.Key;

import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;

/**
 * Schedules tasks to run on the region thread that owns a given world position.
 *
 * <p>The server world is split into independently-ticked regions, each owned by a single worker
 * thread. Tasks submitted through this scheduler run on whichever thread currently owns the
 * targeted {@code (worldName, pos)}, rather than on the calling thread.</p>
 *
 * <p>Region threads must never block. Long work belongs on an executor of your own, whose
 * result is then handed back to the right region with {@link #execute(Key, ChunkPos, Runnable)}.</p>
 *
 * @since 0.1.0
 */
public interface RegionizedScheduler {

    /**
     * Schedules {@code task} to run as soon as possible on the region thread owning {@code pos}.
     *
     * @param worldName the key of the world the position belongs to
     * @param pos       the chunk position identifying the target region
     * @param task      the task to run
     * @return {@code false} if the task failed to be scheduled
     * @since 0.1.0
     */
    boolean execute(Key worldName, ChunkPos pos, Runnable task);

    /**
     * Schedules {@code task} to run on the region thread owning {@code pos}, after at least
     * {@code delayTicks} server ticks have elapsed.
     *
     * @param worldName  the key of the world the position belongs to
     * @param pos        the chunk position identifying the target region
     * @param task       the task to run
     * @param delayTicks the minimum number of ticks to wait before running the task
     * @return {@code false} if the task failed to be scheduled
     * @since 0.1.0
     */
    boolean executeDelayed(Key worldName, ChunkPos pos, Runnable task, long delayTicks);


    /**
     * Schedules {@code task} to run again and again on the region thread owning {@code pos}: a first
     * time after {@code delayTicks}, then every {@code periodTicks}, until it is cancelled. The task
     * is given its own {@link ScheduledTask}, to cancel itself.
     *
     * @param worldName   the key of the world the position belongs to
     * @param pos         the chunk position identifying the target region
     * @param task        the task to run
     * @param delayTicks  the number of ticks before the first run; {@code 0} counts as {@code 1}
     * @param periodTicks the number of ticks from one run to the next
     * @return the task, to cancel it, or empty if it failed to be scheduled
     * @throws IllegalArgumentException if {@code delayTicks} is negative or {@code periodTicks} is not
     *                                  positive
     * @since 0.1.0
     */
    Optional<ScheduledTask> executeRepeating(Key worldName, ChunkPos pos, Consumer<ScheduledTask> task, long delayTicks,
                                             long periodTicks);

    /**
     * Checks whether the calling thread may safely touch the given position.
     *
     * @param worldName the key of the world the position belongs to
     * @param pos       the chunk position identifying the target region
     * @return {@code true} if the calling thread is the region thread that currently owns
     * {@code pos}
     * @since 0.1.0
     */
    boolean isOwnedByCurrentThread(Key worldName, ChunkPos pos);

    /**
     * Takes a snapshot of the current per-region tick performance.
     *
     * @return the tick performance of every currently active region, ordered by ascending TPS
     * (worst-performing regions first)
     * @since 0.1.0
     */
    List<? extends RegionTps> tpsSnapshots();

    /**
     * Takes a snapshot of the tick performance of the region owning a chunk: the TPS of the place a
     * player stands, of an island or a base.
     *
     * @param worldName the key of the world the chunk belongs to
     * @param pos       the chunk
     * @return the tick performance of the region owning the chunk, or empty if no region is active
     * there, or the region has not ticked long enough to be measured
     * @see #tpsSnapshots()
     * @since 0.1.0
     */
    Optional<RegionTps> tpsAt(Key worldName, ChunkPos pos);

    /**
     * Takes a snapshot of the tick performance of the region owning a location.
     *
     * @param location the location
     * @return the tick performance of the region owning the location, or empty if no region is
     * active there, or the region has not ticked long enough to be measured
     * @see #tpsAt(Key, ChunkPos)
     * @since 0.1.0
     */
    default Optional<RegionTps> tpsAt(final Location location) {
        Preconditions.checkArgument(location != null, "The location must not be null");
        return tpsAt(location.world().key(), location.chunk());
    }
}
