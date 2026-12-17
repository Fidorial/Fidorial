package fr.euphyllia.fidorial.server.schedulers;

import com.google.common.base.Preconditions;
import fr.fidorial.scheduler.ScheduledTask;
import net.kyori.adventure.text.logger.slf4j.ComponentLogger;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Consumer;

/// A task run again and again until it is cancelled or retired: by the regionizer, which queues it
/// back a period after each run, or by the entity it belongs to, which counts its ticks down.
public final class RepeatingTask implements ScheduledTask, Runnable {

    private static final ComponentLogger LOGGER = ComponentLogger.logger(RepeatingTask.class);

    private final Consumer<ScheduledTask> task;
    private final Runnable retired;
    private final long delayTicks;
    private final long periodTicks;
    private final AtomicBoolean cancelled = new AtomicBoolean();
    /// The ticks left before the next run, for an entity counting them down. Only touched by the
    /// thread owning the entity.
    private long remainingTicks;

    /// @param task        the task to run
    /// @param retired     called once in place of the next run if the task can no longer run
    /// @param delayTicks  the number of ticks before the first run; `0` counts as `1`
    /// @param periodTicks the number of ticks from one run to the next
    /// @throws IllegalArgumentException if `delayTicks` is negative or `periodTicks` is not positive
    public RepeatingTask(final Consumer<ScheduledTask> task, final Runnable retired, final long delayTicks,
                         final long periodTicks) {
        check(task, retired, delayTicks, periodTicks);
        this.task = task;
        this.retired = retired;
        this.delayTicks = Math.max(1L, delayTicks);
        this.periodTicks = periodTicks;
        this.remainingTicks = this.delayTicks;
    }

    /// Checks the arguments of a repeating task, before a source that is gone refuses it.
    ///
    /// @throws IllegalArgumentException if an argument is `null`, `delayTicks` is negative or
    /// `periodTicks` is not positive
    public static void check(final Consumer<ScheduledTask> task, final Runnable retired, final long delayTicks,
                             final long periodTicks) {
        Preconditions.checkArgument(task != null, "The task to repeat must not be null");
        Preconditions.checkArgument(retired != null, "The retired callback of a repeating task must not be null");
        Preconditions.checkArgument(delayTicks >= 0L, "The delay of a repeating task must not be negative, got %s", delayTicks);
        Preconditions.checkArgument(periodTicks > 0L, "The period of a repeating task must be positive, got %s", periodTicks);
    }

    /// {@return the number of ticks before the first run}, at least one
    public long delayTicks() {
        return delayTicks;
    }

    /// {@return the number of ticks from one run to the next}
    public long periodTicks() {
        return periodTicks;
    }

    /// Runs the task once, unless it was cancelled. A failure of the task is left to the caller.
    @Override
    public void run() {
        if (!cancelled.get()) {
            task.accept(this);
        }
    }

    /// Counts one tick of the entity owning the task down, and runs the task once it is due.
    ///
    /// @return `false` once the task is cancelled: the entity forgets it
    public boolean tick() {
        if (cancelled.get()) {
            return false;
        }
        if (--remainingTicks > 0L) {
            return true;
        }
        remainingTicks = periodTicks;
        try {
            run();
        } catch (final Throwable throwable) {
            LOGGER.error("Error in a repeating task", throwable);
        }
        return !cancelled.get();
    }

    /// Retires the task, if it was not cancelled: it does not run again, and its retired callback runs.
    public void retire() {
        if (!cancelled.compareAndSet(false, true)) {
            return;
        }
        try {
            retired.run();
        } catch (final Throwable throwable) {
            LOGGER.error("Error in the retired callback of a repeating task", throwable);
        }
    }

    @Override
    public boolean cancel() {
        return cancelled.compareAndSet(false, true);
    }

    @Override
    public boolean isCancelled() {
        return cancelled.get();
    }
}
