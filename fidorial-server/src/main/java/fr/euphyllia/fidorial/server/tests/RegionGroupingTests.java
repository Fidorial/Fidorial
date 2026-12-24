package fr.euphyllia.fidorial.server.tests;

import fr.euphyllia.fidorial.server.FidorialServer;
import fr.euphyllia.fidorial.server.schedulers.ThreadedRegionRegionizer;
import fr.fidorial.testing.ScenarioTestHelper;
import fr.fidorial.testing.ScenarioTestSequence;
import fr.fidorial.testing.annotation.ScenarioTest;
import fr.fidorial.world.ChunkPos;
import fr.fidorial.world.World;
import net.kyori.adventure.key.Key;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/// Regions forming around what is loaded: two areas lying apart tick apart, each on its own thread,
/// and come together in one region, ticked by one thread, once what is loaded between them joins
/// them.
///
/// The areas are held by tickets, as players and mobs hold theirs; the test runs in the region of
/// the origin, which its own ticket holds. Splitting again takes a minute of nothing held between
/// the areas, longer than a test.
///
/// The regions of a world the server unloads stop with it.
@SuppressWarnings("unused")
public final class RegionGroupingTests {

    private RegionGroupingTests() {
    }

    @ScenarioTest(timeoutTicks = 60)
    public static void areasApartTickApartUntilWhatIsLoadedJoinsThem(final ScenarioTestHelper helper) {
        final World world = helper.world();
        final ThreadedRegionRegionizer regionizer = FidorialServer.getInstance().workers().regionizer();
        final int size = ThreadedRegionRegionizer.sectionSize();
        final int margin = regionizer.marginSections();
        // past the margins of both areas, and a gap between them, whatever the size of the sections
        final int far = (2 * margin + 4) * size;
        final ChunkPos away = new ChunkPos(far, 0);
        final List<ChunkPos> held = new ArrayList<>();
        helper.sequence()
                .execute(() -> {
                    regionizer.addTicket(world.key(), away);
                    held.add(away);
                    helper.assertFalse(regionizer.inRegionOf(world.key(), away, 0, 0),
                            "An area " + far + " chunks away should be a region of its own");
                    helper.assertFalse(regionizer.isOwnedByCurrentThread(world.key(), away),
                            "The thread of the origin should not own an area far away");
                    // a line of tickets, each in the margin of the one before
                    for (int x = margin * size; x < far; x += margin * size) {
                        final ChunkPos between = new ChunkPos(x, 0);
                        regionizer.addTicket(world.key(), between);
                        held.add(between);
                    }
                })
                .waitUntil(() -> regionizer.inRegionOf(world.key(), away, 0, 0),
                        "Once what is held joins them, both areas should be one region")
                .execute(() -> {
                    helper.assertTrue(regionizer.isOwnedByCurrentThread(world.key(), away),
                            "The thread of the origin should own the area away once they are one region");
                    for (final ChunkPos chunk : held) {
                        regionizer.removeTicket(world.key(), chunk);
                    }
                })
                .build();
    }

    /// A region that ends, merged into another or gone with its world, leaves the others ticking, whichever the thread it
    /// was on was waiting for. Here a single thread runs them all: nothing else wakes it up, nor takes over from it.
    @ScenarioTest(timeoutTicks = 1200)
    public static void aRegionThatEndsLeavesTheOthersTicking(final ScenarioTestHelper helper) {
        final ThreadedRegionRegionizer regionizer = new ThreadedRegionRegionizer(1, ThreadedRegionRegionizer.sectionShift());
        final ChunkPos chunk = new ChunkPos(0, 0);
        final AtomicInteger ticks = new AtomicInteger();
        final int[] waited = {0};
        final int[] seen = {0};
        final ScenarioTestSequence.Builder sequence = helper.sequence().execute(() -> regionizer.executeRepeating(
                Key.key("scenario_test", "lasting"), chunk, _ -> ticks.incrementAndGet(), 1L, 1L));
        for (int round = 0; round < 12; round++) {
            final Key brief = Key.key("scenario_test", "brief_" + round);
            sequence.execute(() -> regionizer.addTicket(brief, chunk))
                    .waitUntil(() -> helper.assertTrue(++waited[0] % 5 == 0, "Waiting for five game ticks"))
                    .execute(() -> {
                        regionizer.forgetWorld(brief);
                        seen[0] = ticks.get();
                    })
                    .waitUntil(() -> ticks.get() >= seen[0] + 5, "The other region should go on ticking");
        }
        sequence.execute(regionizer::shutdown).build();
    }

    /// A world the server unloads stops its regions: none of them ticks any longer, and its sections
    /// are forgotten. A world with no level, held by a ticket alone, stands for it: unloading a real
    /// world sends every player back to configuration, the players of the other tests included.
    @ScenarioTest(timeoutTicks = 60)
    public static void regionsOfAForgottenWorldStop(final ScenarioTestHelper helper) {
        final ThreadedRegionRegionizer regionizer = FidorialServer.getInstance().workers().regionizer();
        final Key world = Key.key("scenario_test", "forgotten_" + UUID.randomUUID());
        final ChunkPos chunk = new ChunkPos(0, 0);
        final AtomicInteger ticks = new AtomicInteger();
        final AtomicInteger seenOnceForgotten = new AtomicInteger();
        final AtomicReference<CompletableFuture<?>> stopped = new AtomicReference<>(new CompletableFuture<>());
        final int[] waited = {0};
        regionizer.registerTickHandler((key, sectionX, sectionZ, tick) -> {
            if (key.equals(world)) {
                ticks.incrementAndGet();
            }
        });
        helper.sequence()
                .execute(() -> regionizer.addTicket(world, chunk))
                .waitUntil(() -> ticks.get() > 0, "A world held by a ticket should tick")
                .execute(() -> {
                    stopped.set(regionizer.forgetWorld(world));
                    helper.assertTrue(regionizer.describeOwningThread(world, chunk) == null,
                            "A forgotten world should have no region left");
                })
                // a tick of its region already running when it was forgotten ends meanwhile
                .waitUntil(() -> stopped.get().isDone(), "The world should tell once its last region stopped")
                .execute(() -> seenOnceForgotten.set(ticks.get()))
                .waitUntil(() -> helper.assertTrue(++waited[0] >= 10, "Waiting for ten game ticks"))
                .execute(() -> {
                    helper.assertTrue(ticks.get() == seenOnceForgotten.get(),
                            "No region of a forgotten world should tick, it ticked " + (ticks.get() - seenOnceForgotten.get()) + " more times");
                    regionizer.removeTicket(world, chunk);
                })
                .build();
    }
}
