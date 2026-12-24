package fr.fidorial.scheduler;

import java.util.List;

/// Watches the [regions][TickRegion] tick, form and go away: what a profiler needs to tell which region a
/// thread was working for, and when.
///
/// The ticks and the tasks of a region are told on the thread running them. The other calls come from
/// whichever thread changes the regions of a world, holding the lock of its regions. Either way the regions
/// wait for the observer: it must return quickly, never block, and neither touch the world nor schedule
/// anything from there. What an observer throws is logged, and stops nothing.
///
/// The times are those [System#nanoTime()] gives.
///
/// @see RegionizedScheduler#addObserver(RegionObserver)
/// @since 0.1.0
public interface RegionObserver {

    /// Called when a region starts a tick, on the thread ticking it.
    ///
    /// @param region     the region
    /// @param startNanos when the tick started
    /// @since 0.1.0
    default void tickStarted(final TickRegion region, final long startNanos) {
    }

    /// Called when a region ends a tick, on the thread ticking it, before the region merges or splits.
    ///
    /// @param region     the region
    /// @param startNanos when the tick started
    /// @param endNanos   when the tick ended
    /// @since 0.1.0
    default void tickEnded(final TickRegion region, final long startNanos, final long endNanos) {
    }

    /// Called when a region starts running the tasks waiting for it between two ticks, on the thread running
    /// them.
    ///
    /// @param region     the region
    /// @param startNanos when the tasks started
    /// @since 0.1.0
    default void tasksStarted(final TickRegion region, final long startNanos) {
    }

    /// Called when a region is done running tasks between two ticks, on the thread that ran them, before the
    /// region merges.
    ///
    /// @param region     the region
    /// @param startNanos when the tasks started
    /// @param endNanos   when the tasks ended
    /// @since 0.1.0
    default void tasksEnded(final TickRegion region, final long startNanos, final long endNanos) {
    }

    /// Called when a region is created, before it first runs.
    ///
    /// @param region the new region
    /// @since 0.1.0
    default void created(final TickRegion region) {
    }

    /// Called when a region was merged into another one, which holds the sections of both from then on.
    /// [#removed(TickRegion)] follows for the merged region.
    ///
    /// @param from the region merged
    /// @param into the region that remains
    /// @since 0.1.0
    default void merged(final TickRegion from, final TickRegion into) {
    }

    /// Called when a region was split into the parts of it lying apart. [#created(TickRegion)] follows for
    /// each of them, then [#removed(TickRegion)] for the region split.
    ///
    /// @param from the region split
    /// @param into the regions taking its place
    /// @since 0.1.0
    default void split(final TickRegion from, final List<? extends TickRegion> into) {
    }

    /// Called when a region is gone: merged, split, left with nothing loaded, or its world unloaded. It does
    /// not run any longer.
    ///
    /// @param region the region
    /// @since 0.1.0
    default void removed(final TickRegion region) {
    }
}
