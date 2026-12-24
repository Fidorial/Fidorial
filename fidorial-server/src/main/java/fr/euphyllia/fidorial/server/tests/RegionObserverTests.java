package fr.euphyllia.fidorial.server.tests;

import fr.euphyllia.fidorial.server.schedulers.ThreadedRegionRegionizer;
import fr.fidorial.scheduler.RegionObserver;
import fr.fidorial.scheduler.TickRegion;
import fr.fidorial.testing.ScenarioTestHelper;
import fr.fidorial.testing.annotation.ScenarioTest;
import fr.fidorial.world.ChunkPos;
import net.kyori.adventure.key.Key;
import org.jspecify.annotations.Nullable;

import java.util.List;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/// What a [RegionObserver] is told of the regions: every tick and run of tasks it is told the start of ends,
/// and the regions form, merge and go away in an order that holds together.
@SuppressWarnings("unused")
public final class RegionObserverTests {

    private RegionObserverTests() {
    }

    /// Two areas lying apart, held by tickets, are two regions: they merge once what is held joins them, and
    /// go away with their world.
    @ScenarioTest(timeoutTicks = 100)
    public static void observersAreToldRegionsFormMergeAndGoAway(final ScenarioTestHelper helper) {
        final ThreadedRegionRegionizer regionizer = new ThreadedRegionRegionizer(1, ThreadedRegionRegionizer.sectionShift());
        final Key world = Key.key("scenario_test", "observed");
        final int step = regionizer.marginSections() * ThreadedRegionRegionizer.sectionSize();
        final int far = 2 * step + 4 * ThreadedRegionRegionizer.sectionSize();
        final Replay told = new Replay();
        final AtomicReference<CompletableFuture<?>> stopped = new AtomicReference<>(new CompletableFuture<>());
        regionizer.addObserver(told);
        helper.sequence()
                .execute(() -> {
                    regionizer.addTicket(world, new ChunkPos(0, 0));
                    regionizer.addTicket(world, new ChunkPos(far, 0));
                })
                .waitUntil(() -> told.ticked.size() == 2, "Both areas should be told as ticking, each a region")
                .execute(() -> {
                    helper.assertTrue(told.merges.get() == 0, "Two areas lying apart should not be told as merged");
                    // a line of tickets, each in the margin of the one before
                    for (int x = step; x < far; x += step) {
                        regionizer.addTicket(world, new ChunkPos(x, 0));
                    }
                })
                .waitUntil(() -> regionizer.regions().size() == 1, "Once what is held joins them, both areas should be one region")
                .execute(() -> {
                    helper.assertTrue(told.merges.get() > 0, "The observer should be told about the merge");
                    stopped.set(regionizer.forgetWorld(world));
                })
                .waitUntil(() -> stopped.get().isDone(), "The world should tell once its last region stopped")
                .execute(() -> {
                    regionizer.shutdown();
                    helper.assertTrue(told.alive.isEmpty(), "Every region should be told as removed, left: " + told.alive);
                    helper.assertTrue(told.running.isEmpty(), "Every run should be told as ended, left: " + told.running);
                    helper.assertTrue(told.broken.get() == null, String.valueOf(told.broken.get()));
                })
                .build();
    }

    /// Follows the regions as it is told about them, and keeps the first thing told out of order.
    private static final class Replay implements RegionObserver {

        private final Set<Long> alive = ConcurrentHashMap.newKeySet();
        private final Set<Long> running = ConcurrentHashMap.newKeySet();
        private final Set<Long> ticked = ConcurrentHashMap.newKeySet();
        private final AtomicInteger merges = new AtomicInteger();
        private final AtomicReference<@Nullable String> broken = new AtomicReference<>();

        private void check(final boolean holds, final String otherwise) {
            if (!holds) {
                broken.compareAndSet(null, otherwise);
            }
        }

        private void start(final TickRegion region) {
            check(alive.contains(region.id()), "Region " + region.id() + " ran while it was not told as created");
            check(running.add(region.id()), "Region " + region.id() + " started twice");
        }

        private void end(final TickRegion region, final long startNanos, final long endNanos) {
            check(running.remove(region.id()), "Region " + region.id() + " ended without a start");
            check(endNanos - startNanos >= 0L, "Region " + region.id() + " ended before it started");
        }

        @Override
        public void tickStarted(final TickRegion region, final long startNanos) {
            start(region);
        }

        @Override
        public void tickEnded(final TickRegion region, final long startNanos, final long endNanos) {
            end(region, startNanos, endNanos);
            ticked.add(region.id());
        }

        @Override
        public void tasksStarted(final TickRegion region, final long startNanos) {
            start(region);
        }

        @Override
        public void tasksEnded(final TickRegion region, final long startNanos, final long endNanos) {
            end(region, startNanos, endNanos);
        }

        @Override
        public void created(final TickRegion region) {
            check(alive.add(region.id()), "Region " + region.id() + " was created twice");
            check(region.sections().length > 0, "Region " + region.id() + " was created without a section");
        }

        @Override
        public void merged(final TickRegion from, final TickRegion into) {
            merges.incrementAndGet();
            check(alive.contains(from.id()) && alive.contains(into.id()),
                    "Region " + from.id() + " merged into " + into.id() + ", one of them gone");
            check(from.sections().length < into.sections().length,
                    "Region " + into.id() + " should hold the sections of " + from.id() + " too");
        }

        @Override
        public void split(final TickRegion from, final List<? extends TickRegion> into) {
            check(into.size() > 1, "Region " + from.id() + " was split in " + into.size());
        }

        @Override
        public void removed(final TickRegion region) {
            check(alive.remove(region.id()), "Region " + region.id() + " was removed twice");
        }
    }
}
