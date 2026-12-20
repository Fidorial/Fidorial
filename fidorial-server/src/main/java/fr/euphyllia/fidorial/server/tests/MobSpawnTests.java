package fr.euphyllia.fidorial.server.tests;

import fr.euphyllia.fidorial.server.entity.AbstractEntity;
import fr.euphyllia.fidorial.server.world.ServerWorld;
import fr.fidorial.command.CommandSource;
import fr.fidorial.entity.mob.Mob;
import fr.fidorial.event.Subscription;
import fr.fidorial.event.mob.MobSpawnEvent;
import fr.fidorial.math.Location;
import fr.fidorial.math.Position;
import fr.fidorial.registry.keys.EntityTypeKeys;
import fr.fidorial.testing.ScenarioTestHelper;
import fr.fidorial.testing.annotation.ScenarioTest;
import fr.fidorial.world.World;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Consumer;

import static fr.euphyllia.fidorial.server.tests.BlockTestSupport.Y;
import static fr.euphyllia.fidorial.server.tests.BlockTestSupport.load;
import static fr.euphyllia.fidorial.server.tests.BlockTestSupport.server;

/**
 * The mobs coming anew into a world, which plugins may keep out.
 */
@SuppressWarnings("unused")
public final class MobSpawnTests {

    private MobSpawnTests() {
    }

    @ScenarioTest(timeoutTicks = 20)
    public static void aPluginSpawnMayBeKeptOut(final ScenarioTestHelper helper) {
        final World world = helper.world();
        final Location at = Location.of(world, 0.5, Y, 0.5, 0f, 0f);
        load(world, Position.block(0, Y, 0));
        final List<MobSpawnEvent> seen = new CopyOnWriteArrayList<>();
        final Subscription subscription = listen(world, event -> {
            seen.add(event);
            event.setCancelled(seen.size() == 1);
        });
        try {
            final Optional<Mob> refused = server().registries().mobs().spawn(EntityTypeKeys.PIG, at);
            final Optional<Mob> spawned = server().registries().mobs().spawn(EntityTypeKeys.PIG, at);
            helper.assertTrue(refused.isEmpty(), "A plugin keeping the pig out should get no handle");
            helper.assertTrue(spawned.isPresent() && isIn(world, spawned.get()), "A pig nobody kept out should come");
            helper.assertTrue(seen.size() == 2 && seen.stream().allMatch(event -> event.reason() == MobSpawnEvent.Reason.PLUGIN),
                    "Each spawn should fire the event once, from a plugin, not " + seen);
            helper.assertFalse(isIn(world, seen.getFirst().mob()), "The pig kept out should not be in the world");
            helper.assertTrue(seen.getLast().mob() == spawned.get(), "The event should tell the mob that comes");
        } finally {
            subscription.unsubscribe();
        }
    }

    @ScenarioTest(timeoutTicks = 60)
    public static void aSummonMayBeKeptOut(final ScenarioTestHelper helper) {
        final World world = helper.world();
        final CommandSource source = CommandSource.of(server().console()).at(Location.of(world, 0.5, Y, 0.5, 0f, 0f));
        final List<MobSpawnEvent> seen = new CopyOnWriteArrayList<>();
        final Subscription[] subscription = new Subscription[1];
        helper.sequence()
                .execute(() -> {
                    subscription[0] = listen(world, event -> {
                        seen.add(event);
                        event.setCancelled(true);
                    });
                    server().commands().dispatchAsyncResult(source, "summon minecraft:pig 3.5 " + Y + " 3.5");
                })
                .waitUntil(() -> !seen.isEmpty(), "/summon should ask for the pig")
                .execute(() -> {
                    subscription[0].unsubscribe();
                    helper.assertTrue(seen.size() == 1 && seen.getFirst().reason() == MobSpawnEvent.Reason.COMMAND,
                            "/summon should ask once, as a command, not " + seen);
                    helper.assertFalse(isIn(world, seen.getFirst().mob()), "The pig kept out should not be in the world");
                })
                .build();
    }

    /**
     * Hears the mobs coming into one world only: the bus is shared by every test.
     */
    private static Subscription listen(final World world, final Consumer<MobSpawnEvent> listener) {
        return server().events().subscribe(MobSpawnEvent.class, event -> {
            if (event.mob().world() == world) {
                listener.accept(event);
            }
        });
    }

    private static boolean isIn(final World world, final Mob mob) {
        final AbstractEntity entity = (AbstractEntity) mob;
        return ((ServerWorld) world).entityManager().byId(entity.entityId()) == entity;
    }
}
