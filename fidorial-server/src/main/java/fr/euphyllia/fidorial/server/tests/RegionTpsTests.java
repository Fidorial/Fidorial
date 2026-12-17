package fr.euphyllia.fidorial.server.tests;

import fr.fidorial.math.Location;
import fr.fidorial.math.Position;
import fr.fidorial.scheduler.RegionTps;
import fr.fidorial.testing.ScenarioTestHelper;
import fr.fidorial.testing.annotation.ScenarioTest;
import fr.fidorial.world.ChunkPos;
import fr.fidorial.world.World;
import net.kyori.adventure.key.Key;

import static fr.euphyllia.fidorial.server.tests.BlockTestSupport.Y;
import static fr.euphyllia.fidorial.server.tests.BlockTestSupport.load;
import static fr.euphyllia.fidorial.server.tests.BlockTestSupport.server;

/**
 * The tick performance of the region owning a place, as a plugin shows the TPS of an island.
 */
@SuppressWarnings("unused")
public final class RegionTpsTests {

    private RegionTpsTests() {
    }

    @ScenarioTest(timeoutTicks = 100)
    public static void aChunkHasTheTpsOfTheRegionOwningIt(final ScenarioTestHelper helper) {
        final World world = helper.world();
        final ChunkPos origin = new ChunkPos(0, 0);
        load(world, Position.block(0, Y, 0));
        helper.sequence()
                .waitUntil(() -> server().scheduler().tpsAt(world.key(), origin).isPresent(),
                        "Expected the region owning the chunk to be measured")
                .execute(() -> {
                    final RegionTps tps = server().scheduler().tpsAt(world.key(), origin).orElseThrow();
                    helper.assertTrue(tps.world().equals(world.key()), "The region should be in the world of the chunk, not " + tps.world());
                    helper.assertTrue(tps.tps() > 0.0 && tps.tps() <= 20.0, "A region ticks at most twenty times a second, not " + tps.tps());
                    helper.assertTrue(tps.msptAvg() >= 0.0, "A tick cannot take a negative time, not " + tps.msptAvg());

                    final RegionTps atLocation = server().scheduler().tpsAt(Location.of(world, 8.5, Y, 8.5, 0f, 0f)).orElseThrow();
                    helper.assertTrue(atLocation.sectionX() == tps.sectionX() && atLocation.sectionZ() == tps.sectionZ(),
                            "A location in the chunk should give the region of the chunk");
                    helper.assertTrue(server().scheduler().tpsSnapshots().stream()
                                    .anyMatch(snapshot -> snapshot.world().equals(world.key()) && snapshot.sectionX() == tps.sectionX()
                                            && snapshot.sectionZ() == tps.sectionZ()),
                            "The region should be among the snapshots of every region");
                })
                .build();
    }

    @ScenarioTest(timeoutTicks = 20)
    public static void noRegionNoTps(final ScenarioTestHelper helper) {
        final World world = helper.world();
        helper.sequence()
                .execute(() -> {
                    helper.assertTrue(server().scheduler().tpsAt(world.key(), new ChunkPos(100_000, -100_000)).isEmpty(),
                            "No region owns a chunk nobody loaded");
                    helper.assertTrue(server().scheduler().tpsAt(Key.key("scenario_test", "no_such_world"), new ChunkPos(0, 0)).isEmpty(),
                            "No region owns a chunk of a world that does not exist");
                })
                .build();
    }
}
