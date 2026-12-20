package fr.euphyllia.fidorial.server.tests;

import fr.euphyllia.fidorial.server.entity.AbstractEntity;
import fr.euphyllia.fidorial.server.entity.EntityTypes;
import fr.euphyllia.fidorial.server.entity.item.ServerExperienceOrb;
import fr.euphyllia.fidorial.server.entity.mob.AbstractAnimal;
import fr.euphyllia.fidorial.server.entity.mob.AbstractMob;
import fr.euphyllia.fidorial.server.entity.mob.MobFactories;
import fr.euphyllia.fidorial.server.entity.mob.monster.cube.AbstractCubeMob;
import fr.euphyllia.fidorial.server.entity.mob.monster.silverfish.SilverfishEntity;
import fr.euphyllia.fidorial.server.world.ServerWorld;
import fr.euphyllia.fidorial.server.world.block.InfestedBlocks;
import fr.fidorial.command.CommandSource;
import fr.fidorial.entity.EntityType;
import fr.fidorial.entity.mob.Mob;
import fr.fidorial.event.Subscription;
import fr.fidorial.event.mob.CubeSplitEvent;
import fr.fidorial.event.mob.MobSpawnEvent;
import fr.fidorial.item.ItemStack;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.math.Location;
import fr.fidorial.math.Position;
import fr.fidorial.registry.keys.BlockTypeKeys;
import fr.fidorial.registry.keys.EntityTypeKeys;
import fr.fidorial.registry.keys.MobEffectKeys;
import fr.fidorial.testing.ScenarioTestHelper;
import fr.fidorial.testing.annotation.ScenarioTest;
import fr.fidorial.world.World;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Consumer;
import java.util.function.Predicate;

import static fr.euphyllia.fidorial.server.tests.BlockTestSupport.Y;
import static fr.euphyllia.fidorial.server.tests.BlockTestSupport.defaults;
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

    @ScenarioTest(timeoutTicks = 20)
    public static void aChildKeptOutLeavesItsParentsWaiting(final ScenarioTestHelper helper) {
        final World world = helper.world();
        final AbstractAnimal mother = (AbstractAnimal) mob(world, EntityTypes.COW, 0.5);
        final AbstractAnimal father = (AbstractAnimal) mob(world, EntityTypes.COW, 2.5);
        final List<MobSpawnEvent> seen = new CopyOnWriteArrayList<>();
        final Subscription subscription = listen(world, event -> {
            seen.add(event);
            event.setCancelled(seen.size() == 1);
        });
        try {
            mother.spawnChildFromBreeding(father);
            helper.assertTrue(seen.size() == 1 && seen.getFirst().reason() == MobSpawnEvent.Reason.BREEDING
                            && ((AbstractAnimal) seen.getFirst().mob()).isBaby(),
                    "Breeding should ask for a baby once, not " + seen);
            helper.assertFalse(isIn(world, seen.getFirst().mob()), "The calf kept out should not be in the world");
            helper.assertTrue(mother.age() == AbstractAnimal.PARENT_AGE_AFTER_BREEDING
                            && father.age() == AbstractAnimal.PARENT_AGE_AFTER_BREEDING,
                    "Both parents should wait before breeding again, the calf kept out or not");
            helper.assertTrue(count(world, ServerExperienceOrb.class::isInstance) == 0,
                    "Nobody should earn experience for a calf kept out");

            mother.spawnChildFromBreeding(father);
            helper.assertTrue(seen.size() == 2 && isIn(world, seen.getLast().mob()), "A calf nobody kept out should come");
            helper.assertTrue(count(world, ServerExperienceOrb.class::isInstance) == 1,
                    "A calf that comes should give experience");
        } finally {
            subscription.unsubscribe();
        }
    }

    @ScenarioTest(timeoutTicks = 60)
    public static void aSplitCubeMayBeKeptOut(final ScenarioTestHelper helper) {
        final World world = helper.world();
        final AbstractCubeMob slime = (AbstractCubeMob) MobFactories.create(EntityTypes.SLIME,
                server().entities().ids().allocate(), Location.of(world, 0.5, Y, 0.5, 0f, 0f));
        slime.setSize(2, true);
        load(world, Position.block(0, Y, 0));
        server().entities().spawn(slime);
        final List<MobSpawnEvent> seen = new CopyOnWriteArrayList<>();
        final AtomicInteger split = new AtomicInteger();
        final Subscription spawns = listen(world, event -> {
            seen.add(event);
            event.setCancelled(seen.size() == 1);
        });
        final Subscription splits = server().events().subscribe(CubeSplitEvent.class, event -> {
            if (event.mob() == slime) {
                split.set(event.count());
            }
        });
        helper.sequence()
                .execute(() -> slime.kill(null))
                .waitUntil(() -> split.get() > 0 && seen.size() == split.get(), "The slime should split once dead")
                .execute(() -> {
                    spawns.unsubscribe();
                    splits.unsubscribe();
                    helper.assertTrue(seen.stream().allMatch(event -> event.reason() == MobSpawnEvent.Reason.SPLIT),
                            "Every cube should come as split off, not " + seen);
                    helper.assertFalse(isIn(world, seen.getFirst().mob()), "The cube kept out should not be in the world");
                    helper.assertTrue(count(world, entity -> entity instanceof final AbstractCubeMob cube && cube != slime)
                            == split.get() - 1, "Every cube nobody kept out should come");
                })
                .build();
    }

    @ScenarioTest(timeoutTicks = 20)
    public static void aSilverfishMayBeKeptInItsBlock(final ScenarioTestHelper helper) {
        final World world = helper.world();
        final BlockPosition position = Position.block(4, Y, 4);
        load(world, position);
        final List<MobSpawnEvent> seen = new CopyOnWriteArrayList<>();
        final Subscription subscription = listen(world, event -> {
            seen.add(event);
            event.setCancelled(true);
        });
        try {
            InfestedBlocks.afterBreak((ServerWorld) world, position,
                    server().registries().blockStates().toBlockState(defaults(BlockTypeKeys.INFESTED_STONE)), ItemStack.EMPTY);
            helper.assertTrue(seen.size() == 1 && seen.getFirst().reason() == MobSpawnEvent.Reason.INFESTED_BLOCK,
                    "Breaking an infested block should ask for a silverfish once, not " + seen);
            helper.assertTrue(count(world, SilverfishEntity.class::isInstance) == 0,
                    "The silverfish kept out should not be in the world");
        } finally {
            subscription.unsubscribe();
        }
    }

    @ScenarioTest(timeoutTicks = 60)
    public static void splitCubesComeWithTheEffectsOfTheDeadOne(final ScenarioTestHelper helper) {
        final World world = helper.world();
        final AbstractCubeMob slime = (AbstractCubeMob) MobFactories.create(EntityTypes.SLIME,
                server().entities().ids().allocate(), Location.of(world, 0.5, Y, 0.5, 0f, 0f));
        slime.setSize(2, true);
        load(world, Position.block(0, Y, 0));
        server().entities().spawn(slime);
        slime.addEffect(server().registries().effects().builder(MobEffectKeys.SPEED).duration(600).build());
        final List<Boolean> withEffect = new CopyOnWriteArrayList<>();
        final Subscription subscription = listen(world, event -> withEffect.add(event.mob().hasEffect(MobEffectKeys.SPEED)));
        helper.sequence()
                .execute(() -> slime.kill(null))
                .waitUntil(() -> withEffect.size() >= 2, "The slime should split once dead")
                .execute(() -> {
                    subscription.unsubscribe();
                    helper.assertTrue(!withEffect.contains(false),
                            "Every cube should already have the effects of the dead one as it comes, not " + withEffect);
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

    private static AbstractMob mob(final World world, final EntityType type, final double x) {
        final Location at = Location.of(world, x, Y, 0.5, 0f, 0f);
        load(world, Position.block((int) Math.floor(x), Y, 0));
        final AbstractMob mob = MobFactories.create(type, server().entities().ids().allocate(), at);
        server().entities().spawn(mob);
        return mob;
    }

    private static long count(final World world, final Predicate<AbstractEntity> filter) {
        return ((ServerWorld) world).entityManager().all().stream().filter(filter).count();
    }
}
