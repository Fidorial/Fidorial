package fr.euphyllia.fidorial.server.tests;

import fr.euphyllia.fidorial.server.FidorialServer;
import fr.euphyllia.fidorial.server.entity.AbstractEntity;
import fr.euphyllia.fidorial.server.entity.EntityTypes;
import fr.euphyllia.fidorial.server.entity.mob.AbstractMob;
import fr.euphyllia.fidorial.server.entity.mob.MobFactories;
import fr.euphyllia.fidorial.server.schedulers.ThreadedRegionRegionizer;
import fr.euphyllia.fidorial.server.world.ServerWorld;
import fr.euphyllia.fidorial.server.world.farming.FidorialFarmingEngine;
import fr.euphyllia.fidorial.server.world.tick.ScheduledTickEngine;
import fr.fidorial.entity.GameMode;
import fr.fidorial.entity.player.Player;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.math.Location;
import fr.fidorial.math.Position;
import fr.fidorial.registry.keys.BlockTypeKeys;
import fr.fidorial.testing.ScenarioTestHelper;
import fr.fidorial.testing.annotation.ScenarioTest;
import fr.fidorial.world.ChunkPos;
import fr.fidorial.world.WorldSpec;
import fr.fidorial.world.redstone.TickPriority;
import net.kyori.adventure.key.Key;
import org.jspecify.annotations.Nullable;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;
import java.util.stream.Stream;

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

    /// The ticks scheduled in a world go with it: once loaded back it has those it was saved with, and
    /// no other. One left from the first world would give back a ticket it no longer holds, and so
    /// take the one of a mob or a player.
    @ScenarioTest(timeoutTicks = 400)
    public static void anUnloadedWorldTakesItsScheduledTicksWithIt(final ScenarioTestHelper helper) {
        final FidorialServer server = FidorialServer.getInstance();
        final ScheduledTickEngine ticks = server.worlds().ticks();
        final Key key = Key.key("scenario_test", "unloaded_" + UUID.randomUUID());
        final BlockPosition saved = Position.block(4, -59, 4);
        final BlockPosition unsaved = Position.block(12, -59, 12);
        final AtomicInteger scheduled = new AtomicInteger();
        final AtomicReference<@Nullable List<BlockPosition>> pending = new AtomicReference<>();
        final AtomicReference<CompletableFuture<Boolean>> unloaded = new AtomicReference<>(new CompletableFuture<>());
        helper.sequence()
                .execute(() -> onChunk(load(server, key), world -> {
                    ticks.scheduleBlockTick(world, saved, BlockTypeKeys.STONE, 1000, TickPriority.NORMAL);
                    scheduled.incrementAndGet();
                }))
                .waitUntil(() -> scheduled.get() == 1, "A tick should be scheduled in the world to unload")
                .execute(() -> unloaded.set(server.worlds().unload(key, true)))
                .waitUntil(() -> unloaded.get().isDone(), "The world should be unloaded")
                .execute(() -> onChunk(load(server, key), world -> {
                    ticks.scheduleBlockTick(world, unsaved, BlockTypeKeys.STONE, 1000, TickPriority.NORMAL);
                    scheduled.incrementAndGet();
                }))
                .waitUntil(() -> scheduled.get() == 2, "A tick should be scheduled in the world loaded back")
                .execute(() -> unloaded.set(server.worlds().unload(key, false)))
                .waitUntil(() -> unloaded.get().isDone(), "The world should be unloaded without being saved")
                // the ticks a chunk was saved with are scheduled right after it is loaded
                .execute(() -> onChunk(load(server, key), loaded -> onChunk(loaded, world -> pending.set(Stream.of(saved, unsaved)
                        .filter(position -> ticks.hasBlockTick(world, position, BlockTypeKeys.STONE)).toList()))))
                .waitUntil(() -> pending.get() != null, "The world should be loaded back again")
                .execute(() -> helper.assertTrue(List.of(saved).equals(pending.get()),
                        "Only the tick the world was saved with should be there, at " + saved + ", not those at " + pending.get()))
                .execute(() -> unloaded.set(server.worlds().unload(key, false)))
                .waitUntil(() -> unloaded.get().isDone(), "The world should be unloaded again")
                .build();
    }

    /// Farming keeps awake the regions a player reaches from across a border, for a while after the
    /// player left. These tickets go with the world: given back once it is loaded again, they would be
    /// those of a mob or a player.
    @ScenarioTest(timeoutTicks = 400)
    public static void anUnloadedWorldTakesTheTicketsOfFarmingWithIt(final ScenarioTestHelper helper) {
        final FidorialServer server = FidorialServer.getInstance();
        final ThreadedRegionRegionizer regionizer = server.workers().regionizer();
        final Key key = Key.key("scenario_test", "unloaded_" + UUID.randomUUID());
        // the last chunk before a border, and one reached from there across it
        final ChunkPos edge = new ChunkPos(ThreadedRegionRegionizer.sectionSize() - 1, 0);
        final ChunkPos reached = new ChunkPos(edge.x() + FidorialFarmingEngine.TICK_DISTANCE, FidorialFarmingEngine.TICK_DISTANCE);
        final Location home = Location.of(helper.world(), 0.5, 65, 0.5, 0f, 0f);
        final Player player = helper.summonPlayer("border_farmer", home, GameMode.SURVIVAL);
        final AtomicReference<CompletableFuture<Boolean>> done = new AtomicReference<>(new CompletableFuture<>());
        helper.sequence()
                .execute(() -> done.set(player.teleport(Location.of(load(server, key), edge.x() * 16 + 8.5, 65, 8.5, 0f, 0f))))
                .waitUntil(() -> done.get().isDone() && tickets(key, edge) > 0, "The region of the player should tick")
                .execute(() -> done.set(player.teleport(home)))
                .waitUntil(() -> done.get().isDone(), "The player should leave the world to unload")
                .execute(() -> {
                    helper.assertTrue(tickets(key, reached) > 0, "Farming should keep the region across the border awake for a while");
                    done.set(server.worlds().unload(key, false));
                })
                .waitUntil(() -> done.get().isDone(), "The world should be unloaded")
                .execute(() -> {
                    load(server, key);
                    // as a mob standing there does
                    regionizer.addTicket(key, reached);
                })
                .waitUntil(() -> tickets(key, reached) == 1, "Only the ticket of the mob should be held in the world loaded back")
                .execute(() -> {
                    server.worlds().builtinFarming().releaseRegion(key, ThreadedRegionRegionizer.chunkToSection(reached.x()),
                            ThreadedRegionRegionizer.chunkToSection(reached.z()));
                    helper.assertTrue(tickets(key, reached) == 1, "Farming should not give back the ticket of the mob");
                    done.set(server.worlds().unload(key, false));
                })
                .waitUntil(() -> done.get().isDone(), "The world should be unloaded again")
                .build();
    }

    /// {@return how many tickets the region of a chunk holds, `-1` until it is measured}
    private static int tickets(final Key world, final ChunkPos chunk) {
        final ThreadedRegionRegionizer.RegionTpsSnapshot region = FidorialServer.getInstance().workers().regionizer()
                .snapshotAt(world, chunk);
        return region == null ? -1 : region.tickets();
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
