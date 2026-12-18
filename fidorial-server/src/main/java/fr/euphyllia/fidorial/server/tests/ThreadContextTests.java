package fr.euphyllia.fidorial.server.tests;

import fr.euphyllia.fidorial.server.FidorialServer;
import fr.euphyllia.fidorial.server.combat.DamageSourceFactoryImpl;
import fr.euphyllia.fidorial.server.entity.EntityTypes;
import fr.euphyllia.fidorial.server.entity.mob.AbstractPathfinderMob;
import fr.euphyllia.fidorial.server.entity.mob.MobFactories;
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
                .waitUntil(() -> helper.assertTrue(trips(() -> world.entityMoved(player, fromChunk, toChunk)), "Expected a thread violation exception to be thrown"))
                .execute(() -> helper.assertTrue(!trips(() -> player.teleport(10000, 0, 10000)), "Expected teleport not to throw a thread violation exception"))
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
    public static void changingAnEntityTripsFromForeignThread(final ScenarioTestHelper helper) {
        helper.sequence()
                .execute(() -> {
                    final AbstractPathfinderMob pig = (AbstractPathfinderMob) mob(helper, EntityTypes.PIG, 0.5, 0.5);
                    final float health = pig.health();
                    helper.assertTrue(trips(() -> pig.setVelocity(0.0, 1.0, 0.0)),
                            "Expected setting the velocity from another thread to throw a thread violation exception");
                    helper.assertTrue(trips(() -> pig.setHealth(1f)),
                            "Expected setting the health from another thread to throw a thread violation exception");
                    helper.assertTrue(trips(() -> pig.goals().clear()),
                            "Expected changing the goals from another thread to throw a thread violation exception");
                    helper.assertTrue(trips(() -> pig.navigation().stop()),
                            "Expected stopping the pig from another thread to throw a thread violation exception");
                    helper.assertTrue(trips(() -> pig.damage(DamageSourceFactoryImpl.INSTANCE.generic(), 1f)),
                            "Expected hurting from another thread to throw a thread violation exception");
                    helper.assertTrue(trips(() -> pig.kill(null)),
                            "Expected killing from another thread to throw a thread violation exception");
                    helper.assertTrue(pig.health() == health && !pig.isDead() && !pig.goals().all().isEmpty(),
                            "The pig should be left as it was");
                    pig.setVelocity(0.0, 0.1, 0.0);
                    pig.goals().clear();
                    helper.assertTrue(pig.goals().all().isEmpty(), "Expected the thread owning the pig to change its goals");
                    helper.assertTrue(pig.damage(DamageSourceFactoryImpl.INSTANCE.generic(), 1f),
                            "Expected the thread owning the pig to hurt it");
                })
                .build();
    }

    @ScenarioTest(timeoutTicks = 40)
    public static void anEntityOutOfItsWorldChangesFromAnyThread(final ScenarioTestHelper helper) {
        helper.sequence()
                .execute(() -> {
                    final FidorialServer server = FidorialServer.getInstance();
                    final AbstractPathfinderMob pig = (AbstractPathfinderMob) MobFactories.create(EntityTypes.PIG,
                            server.entities().ids().allocate(), Location.of(helper.world(), 0.5, 65.0, 0.5, 0f, 0f));
                    final @Nullable Throwable created = runOnForeignThread(() -> {
                        pig.setHealth(5f);
                        pig.goals().clear();
                        pig.setVelocity(0.0, 0.1, 0.0);
                    });
                    helper.assertTrue(created == null, "Expected a pig not in its world yet to change from any thread, got " + created);
                    server.entities().spawn(pig);
                    helper.assertTrue(trips(() -> pig.setHealth(4f)), "Expected a pig in its world to change from its own thread only");
                    pig.remove();
                    final @Nullable Throwable removed = runOnForeignThread(() -> pig.setHealth(3f));
                    helper.assertTrue(removed == null, "Expected a removed pig to change from any thread, got " + removed);
                })
                .build();
    }

    private static boolean trips(final Runnable action) {
        return runOnForeignThread(action) instanceof ThreadContexts.ThreadViolationException;
    }

    /**
     * {@return what {@code action} threw on another thread}, {@code null} if nothing
     */
    private static @Nullable Throwable runOnForeignThread(final Runnable action) {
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
                return new IllegalStateException("The foreign thread did not finish in time");
            }
        } catch (final InterruptedException e) {
            Thread.currentThread().interrupt();
            return e;
        }

        return thrown.get();
    }
}
