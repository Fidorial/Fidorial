package fr.fidorial.scheduler;

/// A task that runs again and again on a region thread until it is cancelled, or retired: returned by
/// [SchedulerSource#executeRepeating] and [RegionizedScheduler#executeRepeating], and given to the task
/// on each of its runs.
///
/// @since 0.1.0
public interface ScheduledTask {

    /// Cancels the task, from any thread: it does not run again. A run already started goes to its
    /// end, and the retired callback of the task does not run.
    ///
    /// @return `true` if this call cancelled the task, `false` if it was cancelled or retired before
    /// @since 0.1.0
    boolean cancel();

    /// Checks whether the task will run again.
    ///
    /// @return `true` once the task was cancelled, or retired because it can no longer run
    /// @since 0.1.0
    boolean isCancelled();
}
