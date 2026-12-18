package fr.euphyllia.fidorial.server.tests;

import fr.euphyllia.fidorial.server.combat.DamageSourceFactoryImpl;
import fr.euphyllia.fidorial.server.entity.EntityTypes;
import fr.euphyllia.fidorial.server.entity.mob.AbstractMob;
import fr.euphyllia.fidorial.server.entity.player.ServerPlayer;
import fr.euphyllia.fidorial.server.util.threading.ThreadContexts;
import fr.euphyllia.fidorial.server.world.ServerWorld;
import fr.fidorial.entity.GameMode;
import fr.fidorial.math.Location;
import fr.fidorial.math.Position;
import fr.fidorial.testing.ScenarioTestHelper;
import fr.fidorial.testing.annotation.ScenarioTest;
import fr.fidorial.world.ChunkPos;
import org.jspecify.annotations.Nullable;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

import static fr.euphyllia.fidorial.server.tests.CombatTests.mob;

@SuppressWarnings("unused")
public final class ThreadContextTests {

    private static final Position SPAWN = Position.fine(0.5, 65, 0.5);

    @ScenarioTest(timeoutTicks = 40)
    public static void entityMovedTripsFromForeignThread(final ScenarioTestHelper helper) {
        final ServerWorld world = (ServerWorld) helper.world();
        final ServerPlayer player = (ServerPlayer) helper.summonPlayer("NotScheduledMover", SPAWN.toLocation(world), GameMode.SURVIVAL);
        final ChunkPos fromChunk = SPAWN.chunk();
        final ChunkPos toChunk = new ChunkPos(fromChunk.x() + 1, fromChunk.z());

        helper.sequence()
                .waitUntil(() -> helper.assertTrue(runOnForeignThread(() -> world.entityMoved(player, fromChunk, toChunk)), "Expected a thread violation exception to be thrown"))
                .execute(() -> helper.assertTrue(!runOnForeignThread(() -> player.teleport(10000, 0, 10000)), "Expected teleport not to throw a thread violation exception"))
                .build();
    }

    @ScenarioTest(timeoutTicks = 40)
    public static void teleportIsProperlyScheduled(final ScenarioTestHelper helper) {
        final ServerWorld world = (ServerWorld) helper.world();
        final ServerPlayer player = (ServerPlayer) helper.summonPlayer("ScheduledMover", SPAWN.toLocation(world), GameMode.SURVIVAL);
        final ChunkPos fromChunk = player.chunk();
        final Location newPos = Location.of(world, 1024, 248, -1024, 2f, 0f);

        helper.sequence()
                .execute(() -> player.teleport(newPos))
                .waitUntil(() -> player.location().equals(newPos),
                        "Expected the player to have moved to " + newPos)
                .build();
    }

    @ScenarioTest(timeoutTicks = 40)
    public static void hurtingTripsFromForeignThread(final ScenarioTestHelper helper) {
        helper.sequence()
                .execute(() -> {
                    final AbstractMob pig = mob(helper, EntityTypes.PIG, 0.5, 0.5);
                    final float health = pig.health();
                    helper.assertTrue(runOnForeignThread(() -> pig.damage(DamageSourceFactoryImpl.INSTANCE.generic(), 1f)),
                            "Expected hurting from another thread to throw a thread violation exception");
                    helper.assertTrue(runOnForeignThread(() -> pig.kill(null)),
                            "Expected killing from another thread to throw a thread violation exception");
                    helper.assertTrue(pig.health() == health && !pig.isDead(), "The pig should be left as it was");
                    helper.assertTrue(pig.damage(DamageSourceFactoryImpl.INSTANCE.generic(), 1f),
                            "Expected the thread owning the pig to hurt it");
                })
                .build();
    }

    private static boolean runOnForeignThread(final Runnable action) {
        final AtomicReference<@Nullable Throwable> thrown = new AtomicReference<>();
        final CountDownLatch done = new CountDownLatch(1);

        final Thread foreign = new Thread(() -> {
            try {
                action.run();
            } catch (final Throwable t) {
                thrown.set(t);
            } finally {
                done.countDown();
            }
        }, "thread-check-test-foreign-thread");
        foreign.setDaemon(true);
        foreign.start();

        try {
            if (!done.await(5, TimeUnit.SECONDS)) {
                return false;
            }
        } catch (final InterruptedException e) {
            Thread.currentThread().interrupt();
            return false;
        }

        return thrown.get() instanceof ThreadContexts.ThreadViolationException;
    }
}
