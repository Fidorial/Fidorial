package fr.euphyllia.fidorial.server.tests;

import fr.euphyllia.fidorial.server.FidorialServer;
import fr.euphyllia.fidorial.server.entity.AbstractEntity;
import fr.euphyllia.fidorial.server.entity.EntityTypes;
import fr.euphyllia.fidorial.server.entity.mob.AbstractMob;
import fr.euphyllia.fidorial.server.entity.mob.MobFactories;
import fr.euphyllia.fidorial.server.world.ServerWorld;
import fr.fidorial.math.Location;
import fr.fidorial.testing.ScenarioTestHelper;
import fr.fidorial.testing.annotation.ScenarioTest;
import fr.fidorial.world.ChunkPos;
import fr.fidorial.world.WorldSpec;
import net.kyori.adventure.key.Key;
import org.jspecify.annotations.Nullable;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;

/// Worlds the server unloads.
@SuppressWarnings("unused")
public final class WorldUnloadTests {

    private WorldUnloadTests() {
    }

    /// A world is unloaded from a thread owning none of its entities, and saved with them: they are
    /// there again once it is loaded back, and tick as they did.
    @ScenarioTest(timeoutTicks = 400)
    public static void anUnloadedWorldKeepsItsEntities(final ScenarioTestHelper helper) {
        final FidorialServer server = FidorialServer.getInstance();
        final Key key = Key.key("scenario_test", "unloaded_" + UUID.randomUUID());
        final AtomicReference<@Nullable AbstractMob> pig = new AtomicReference<>();
        final AtomicReference<@Nullable AbstractEntity> reloaded = new AtomicReference<>();
        final AtomicReference<CompletableFuture<Boolean>> unloaded = new AtomicReference<>(new CompletableFuture<>());
        final AtomicInteger ticks = new AtomicInteger();
        final AtomicInteger ticksOnceReloaded = new AtomicInteger();
        helper.sequence()
                .execute(() -> onChunk(load(server, key), world -> {
                    final AbstractMob spawned = MobFactories.create(EntityTypes.PIG, server.entities().ids().allocate(),
                            Location.of(world, 8.5, -59.0, 8.5, 0f, 0f));
                    server.entities().spawn(spawned);
                    spawned.executeRepeating(_ -> ticks.incrementAndGet(), 1L, 1L);
                    pig.set(spawned);
                }))
                .waitUntil(() -> pig.get() != null, "A pig should be spawned in the world to unload")
                .waitUntil(() -> ticks.get() > 0, "The pig should tick")
                .execute(() -> unloaded.set(server.worlds().unload(key, true)))
                .waitUntil(() -> unloaded.get().isDone(), "The world should be unloaded")
                .execute(() -> {
                    helper.assertTrue(unloaded.get().join(), "The world should be unloaded, not refused");
                    helper.assertTrue(server.worlds().get(key).isEmpty(), "An unloaded world should be gone");
                    final AbstractMob spawned = pig.get();
                    helper.assertTrue(spawned != null && spawned.isRemoved(), "The entities of an unloaded world should be released");
                })
                .execute(() -> onChunk(load(server, key), world -> world.entityManager().all().stream()
                        .filter(entity -> pig.get() != null && entity.uuid().equals(pig.get().uuid()))
                        .findFirst().ifPresent(entity -> {
                            entity.executeRepeating(_ -> ticksOnceReloaded.incrementAndGet(), 1L, 1L);
                            reloaded.set(entity);
                        })))
                .waitUntil(() -> reloaded.get() != null, "The pig should be saved with the world, and be back once it is loaded")
                .waitUntil(() -> ticksOnceReloaded.get() > 0, "The pig should tick again in the world loaded back")
                .execute(() -> unloaded.set(server.worlds().unload(key, false)))
                .waitUntil(() -> unloaded.get().isDone(), "The world should be unloaded again")
                .build();
    }

    private static ServerWorld load(final FidorialServer server, final Key key) {
        return (ServerWorld) server.worlds().createWorldSilent(WorldSpec.builder(key).build());
    }

    /// Runs a task on the thread owning the chunk at the origin of a world, once it is loaded.
    private static void onChunk(final ServerWorld world, final Consumer<ServerWorld> task) {
        world.scheduler().execute(world.key(), new ChunkPos(0, 0), () -> {
            try {
                world.getChunk(0, 0);
            } catch (final IOException exception) {
                throw new UncheckedIOException(exception);
            }
            task.accept(world);
        });
    }
}
