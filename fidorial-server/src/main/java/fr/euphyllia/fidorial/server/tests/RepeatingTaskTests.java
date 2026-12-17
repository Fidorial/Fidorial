package fr.euphyllia.fidorial.server.tests;

import fr.euphyllia.fidorial.server.entity.EntityTypes;
import fr.euphyllia.fidorial.server.entity.mob.AbstractMob;
import fr.euphyllia.fidorial.server.entity.mob.MobFactories;
import fr.fidorial.math.Location;
import fr.fidorial.math.Position;
import fr.fidorial.scheduler.ScheduledTask;
import fr.fidorial.scheduler.SchedulerSource;
import fr.fidorial.testing.ScenarioTestHelper;
import fr.fidorial.testing.annotation.ScenarioTest;
import fr.fidorial.world.ChunkPos;
import fr.fidorial.world.World;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

import static fr.euphyllia.fidorial.server.tests.BlockTestSupport.Y;
import static fr.euphyllia.fidorial.server.tests.BlockTestSupport.load;
import static fr.euphyllia.fidorial.server.tests.BlockTestSupport.server;

/**
 * Tasks repeated on a region thread until they are cancelled, by themselves or from outside, or
 * retired with their source.
 */
@SuppressWarnings("unused")
public final class RepeatingTaskTests {

    private static final long PERIOD = 5L;

    private RepeatingTaskTests() {
    }

    @ScenarioTest(timeoutTicks = 120)
    public static void aRepeatingTaskRunsEveryPeriodUntilItCancelsItself(final ScenarioTestHelper helper) {
        final World world = helper.world();
        load(world, Position.block(0, Y, 0));
        final SchedulerSource chunk = world.chunkIfLoaded(0, 0).orElseThrow();
        final AtomicInteger clock = new AtomicInteger();
        final List<Integer> runs = new CopyOnWriteArrayList<>();
        final AtomicReference<ScheduledTask> ticking = new AtomicReference<>();
        final AtomicReference<ScheduledTask> repeated = new AtomicReference<>();
        final AtomicInteger stopAt = new AtomicInteger(Integer.MAX_VALUE);
        helper.sequence()
                .execute(() -> {
                    ticking.set(chunk.executeRepeating(task -> clock.incrementAndGet(), 1L, 1L).orElseThrow());
                    repeated.set(chunk.executeRepeating(task -> {
                        runs.add(clock.get());
                        if (runs.size() == 4) {
                            task.cancel();
                        }
                    }, 2L, PERIOD).orElseThrow());
                })
                .waitUntil(() -> runs.size() >= 4, "Expected the task to run four times")
                .execute(() -> stopAt.set(clock.get() + (int) (PERIOD * 2)))
                .waitUntil(() -> clock.get() >= stopAt.get(), "Expected two more periods to pass")
                .execute(() -> {
                    ticking.get().cancel();
                    helper.assertTrue(runs.size() == 4, "A task that cancelled itself should not run again, it ran " + runs.size() + " times");
                    helper.assertTrue(repeated.get().isCancelled(), "The task should know it was cancelled");
                    final int spread = runs.getLast() - runs.getFirst();
                    helper.assertTrue(Math.abs(spread - 3 * PERIOD) <= 1,
                            "Four runs should be three periods of " + PERIOD + " ticks apart, not " + spread + " ticks: " + runs);
                })
                .build();
    }

    @ScenarioTest(timeoutTicks = 100)
    public static void aRepeatingTaskCancelledFromOutsideStops(final ScenarioTestHelper helper) {
        final World world = helper.world();
        load(world, Position.block(0, Y, 0));
        final AtomicInteger runs = new AtomicInteger();
        final AtomicInteger clock = new AtomicInteger();
        final AtomicReference<ScheduledTask> ticking = new AtomicReference<>();
        final AtomicReference<ScheduledTask> repeated = new AtomicReference<>();
        final AtomicInteger cancelledAfter = new AtomicInteger();
        final AtomicInteger stopAt = new AtomicInteger(Integer.MAX_VALUE);
        helper.sequence()
                .execute(() -> {
                    final ChunkPos origin = new ChunkPos(0, 0);
                    ticking.set(server().scheduler().executeRepeating(world.key(), origin, task -> clock.incrementAndGet(), 1L, 1L)
                            .orElseThrow());
                    repeated.set(server().scheduler().executeRepeating(world.key(), origin, task -> runs.incrementAndGet(), 0L, 1L)
                            .orElseThrow());
                })
                .waitUntil(() -> runs.get() >= 3, "Expected the task to run three times")
                .execute(() -> {
                    helper.assertTrue(repeated.get().cancel(), "The first cancel should cancel the task");
                    helper.assertFalse(repeated.get().cancel(), "A task is only cancelled once");
                    cancelledAfter.set(runs.get());
                    stopAt.set(clock.get() + 5);
                })
                .waitUntil(() -> clock.get() >= stopAt.get(), "Expected a few ticks to pass")
                .execute(() -> {
                    ticking.get().cancel();
                    helper.assertTrue(runs.get() == cancelledAfter.get(),
                            "A cancelled task should not run again, it ran " + (runs.get() - cancelledAfter.get()) + " more times");
                })
                .build();
    }

    @ScenarioTest(timeoutTicks = 100)
    public static void removingAnEntityRetiresItsRepeatingTask(final ScenarioTestHelper helper) {
        final World world = helper.world();
        final Location at = Location.of(world, 3.5, Y, 3.5, 0f, 0f);
        load(world, Position.block(3, Y, 3));
        final AbstractMob pig = MobFactories.create(EntityTypes.PIG, server().entities().ids().allocate(), at);
        server().entities().spawn(pig);
        final AtomicInteger runs = new AtomicInteger();
        final AtomicInteger retired = new AtomicInteger();
        final AtomicInteger removedAfter = new AtomicInteger();
        final AtomicInteger clock = new AtomicInteger();
        final List<Integer> ranAt = new CopyOnWriteArrayList<>();
        final AtomicReference<ScheduledTask> ticking = new AtomicReference<>();
        final AtomicReference<ScheduledTask> repeated = new AtomicReference<>();
        helper.sequence()
                .waitUntil(() -> world.entity(pig.entityId()).isPresent(), "Expected the pig in the world")
                .execute(() -> {
                    ticking.set(server().scheduler().executeRepeating(world.key(), new ChunkPos(0, 0), task -> clock.incrementAndGet(), 1L, 1L)
                            .orElseThrow());
                    repeated.set(pig.executeRepeating(task -> {
                        runs.incrementAndGet();
                        ranAt.add(clock.get());
                    }, retired::incrementAndGet, 0L, 2L).orElseThrow());
                })
                .waitUntil(() -> runs.get() >= 4, "Expected the task of the pig to run four times")
                .execute(() -> {
                    ticking.get().cancel();
                    final int spread = ranAt.get(3) - ranAt.get(0);
                    helper.assertTrue(Math.abs(spread - 6) <= 1,
                            "Four runs of the pig should be three periods of 2 ticks apart, not " + spread + " ticks: " + ranAt);
                    removedAfter.set(runs.get());
                    pig.remove();
                })
                .waitUntil(() -> retired.get() > 0, "Expected the task of the removed pig to be retired")
                .execute(() -> {
                    helper.assertTrue(retired.get() == 1, "A task should be retired once, not " + retired.get() + " times");
                    helper.assertTrue(repeated.get().isCancelled(), "A retired task should not run again");
                    helper.assertFalse(repeated.get().cancel(), "A retired task is no longer cancelled");
                    helper.assertTrue(runs.get() == removedAfter.get(), "The task of a removed entity should not run again");
                    helper.assertTrue(pig.executeRepeating(task -> {
                    }, 0L, 1L).isEmpty(), "A removed entity should refuse a new repeating task");
                })
                .build();
    }

    @ScenarioTest(timeoutTicks = 20)
    public static void aRepeatingTaskNeedsAPositivePeriod(final ScenarioTestHelper helper) {
        final World world = helper.world();
        load(world, Position.block(0, Y, 0));
        final SchedulerSource chunk = world.chunkIfLoaded(0, 0).orElseThrow();
        final AtomicBoolean ran = new AtomicBoolean();
        helper.sequence()
                .execute(() -> {
                    helper.assertTrue(throwsIllegalArgument(() -> chunk.executeRepeating(task -> ran.set(true), 0L, 0L)),
                            "A period of zero ticks should be refused");
                    helper.assertTrue(throwsIllegalArgument(() -> chunk.executeRepeating(task -> ran.set(true), -1L, 5L)),
                            "A negative delay should be refused");
                    helper.assertFalse(ran.get(), "A refused task should not run");
                })
                .build();
    }

    private static boolean throwsIllegalArgument(final Runnable action) {
        try {
            action.run();
            return false;
        } catch (final IllegalArgumentException expected) {
            return true;
        }
    }
}
