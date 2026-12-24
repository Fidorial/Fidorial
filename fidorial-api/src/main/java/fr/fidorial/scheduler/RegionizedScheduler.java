package fr.fidorial.scheduler;

import com.google.common.base.Preconditions;
import fr.fidorial.math.Location;
import fr.fidorial.world.ChunkPos;
import net.kyori.adventure.key.Key;

import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;

/// Schedules tasks to run on the region thread that owns a given world position.
///
/// The server world is split into independently-ticked regions, each owned by a single worker
/// thread. Tasks submitted through this scheduler run on whichever thread currently owns the
/// targeted `(worldName, pos)`, rather than on the calling thread.
///
/// Region threads must never block. Long work belongs on an executor of your own, whose
/// result is then handed back to the right region with [#execute(Key, ChunkPos, Runnable)].
///
/// @since 0.1.0
public interface RegionizedScheduler {

    /// Schedules `task` to run as soon as possible on the region thread owning `pos`.
    ///
    /// @param worldName the key of the world the position belongs to
    /// @param pos       the chunk position identifying the target region
    /// @param task      the task to run
    /// @return `false` if the task failed to be scheduled
    /// @since 0.1.0
    boolean execute(Key worldName, ChunkPos pos, Runnable task);

    /// Schedules `task` to run on the region thread owning `pos`, after at least
    /// `delayTicks` server ticks have elapsed.
    ///
    /// @param worldName  the key of the world the position belongs to
    /// @param pos        the chunk position identifying the target region
    /// @param task       the task to run
    /// @param delayTicks the minimum number of ticks to wait before running the task
    /// @return `false` if the task failed to be scheduled
    /// @since 0.1.0
    boolean executeDelayed(Key worldName, ChunkPos pos, Runnable task, long delayTicks);


    /// Schedules `task` to run again and again on the region thread owning `pos`: a first
    /// time after `delayTicks`, then every `periodTicks`, until it is cancelled. The task
    /// is given its own [ScheduledTask], to cancel itself.
    ///
    /// @param worldName   the key of the world the position belongs to
    /// @param pos         the chunk position identifying the target region
    /// @param task        the task to run
    /// @param delayTicks  the number of ticks before the first run; `0` counts as `1`
    /// @param periodTicks the number of ticks from one run to the next
    /// @return the task, to cancel it, or empty if it failed to be scheduled
    /// @throws IllegalArgumentException if `delayTicks` is negative or `periodTicks` is not
    ///                                  positive
    /// @since 0.1.0
    Optional<ScheduledTask> executeRepeating(Key worldName, ChunkPos pos, Consumer<ScheduledTask> task, long delayTicks,
                                             long periodTicks);

    /// Checks whether the calling thread may safely touch the given position.
    ///
    /// @param worldName the key of the world the position belongs to
    /// @param pos       the chunk position identifying the target region
    /// @return `true` if the calling thread is the region thread that currently owns
    /// `pos`
    /// @since 0.1.0
    boolean isOwnedByCurrentThread(Key worldName, ChunkPos pos);

    /// Takes a snapshot of the current per-region tick performance.
    ///
    /// @return the tick performance of every currently active region, ordered by ascending TPS
    /// (worst-performing regions first)
    /// @since 0.1.0
    List<? extends RegionTps> tpsSnapshots();

    /// Takes a snapshot of the tick performance of the region owning a chunk: the TPS of the place a
    /// player stands, of an island or a base.
    ///
    /// @param worldName the key of the world the chunk belongs to
    /// @param pos       the chunk
    /// @return the tick performance of the region owning the chunk, or empty if no region is active
    /// there, or the region has not ticked long enough to be measured
    /// @see #tpsSnapshots()
    /// @since 0.1.0
    Optional<RegionTps> tpsAt(Key worldName, ChunkPos pos);

    /// Takes a snapshot of the tick performance of the region owning a location.
    ///
    /// @param location the location
    /// @return the tick performance of the region owning the location, or empty if no region is
    /// active there, or the region has not ticked long enough to be measured
    /// @see #tpsAt(Key, ChunkPos)
    /// @since 0.1.0
    default Optional<RegionTps> tpsAt(final Location location) {
        Preconditions.checkArgument(location != null, "The location must not be null");
        return tpsAt(location.world().key(), location.chunk());
    }

    /// Gets the size of the sections regions are made of: squares of `1 << shift` chunks.
    ///
    /// @return the section shift, set by `threading.region-section-shift`
    /// @see TickRegion#sections()
    /// @since 0.1.0
    int regionSectionShift();

    /// Takes a snapshot of the regions of every world, those that have not ticked yet included.
    ///
    /// @return the regions, in no particular order
    /// @since 0.1.0
    List<? extends TickRegion> regions();

    /// Adds an observer, told from now on what the regions do. Those already there are not told as
    /// created: get them from [#regions()].
    ///
    /// Observers are not released with the plugin that added them: remove yours when it is disabled.
    ///
    /// @param observer the observer
    /// @throws IllegalArgumentException if `observer` is null
    /// @see #removeObserver(RegionObserver)
    /// @since 0.1.0
    void addObserver(RegionObserver observer);

    /// Removes an observer. It is still told the end of the ticks and tasks it was told the start of.
    ///
    /// @param observer the observer; does nothing if it was not added
    /// @throws IllegalArgumentException if `observer` is null
    /// @since 0.1.0
    void removeObserver(RegionObserver observer);
}
