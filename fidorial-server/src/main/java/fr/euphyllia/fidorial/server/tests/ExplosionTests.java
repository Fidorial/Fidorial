package fr.euphyllia.fidorial.server.tests;

import fr.euphyllia.fidorial.server.entity.EntityTypes;
import fr.euphyllia.fidorial.server.entity.ai.BlockView;
import fr.euphyllia.fidorial.server.entity.mob.monster.creeper.CreeperEntity;
import fr.euphyllia.fidorial.server.world.ServerWorld;
import fr.euphyllia.fidorial.server.world.block.BlockMining;
import fr.euphyllia.fidorial.server.world.loot.BlockLootTables;
import fr.fidorial.entity.Entity;
import fr.fidorial.entity.ExperienceOrb;
import fr.fidorial.entity.ItemEntity;
import fr.fidorial.event.Subscription;
import fr.fidorial.event.entity.EntityExplodeEvent;
import fr.fidorial.event.mob.MobExplodeEvent;
import fr.fidorial.item.ItemStack;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.math.Location;
import fr.fidorial.math.Position;
import fr.fidorial.registry.keys.BlockTypeKeys;
import fr.fidorial.registry.keys.GameRuleKeys;
import fr.fidorial.registry.keys.ItemKeys;
import fr.fidorial.testing.ScenarioTestHelper;
import fr.fidorial.testing.annotation.ScenarioTest;
import fr.fidorial.world.World;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.SplittableRandom;
import java.util.concurrent.CopyOnWriteArrayList;

import static fr.euphyllia.fidorial.server.tests.BlockDropTests.dropped;
import static fr.euphyllia.fidorial.server.tests.BlockDropTests.server;
import static fr.euphyllia.fidorial.server.tests.BlockDropTests.set;
import static fr.euphyllia.fidorial.server.tests.BlockDropTests.state;
import static fr.euphyllia.fidorial.server.tests.CombatTests.mob;

/**
 * The blocks an explosion breaks, as its listeners leave them.
 */
@SuppressWarnings("unused")
public final class ExplosionTests {

    /**
     * Under the creeper, which stands at the origin.
     */
    private static final BlockPosition UNDER = Position.block(0, 64, 0);
    private static final List<BlockPosition> FLOOR = List.of(UNDER, Position.block(1, 64, 0), Position.block(-1, 64, 0),
            Position.block(0, 64, 1), Position.block(0, 64, -1));

    private ExplosionTests() {
    }

    private static boolean isAir(final World world, final BlockPosition position) {
        return world.blockKeyAt(position).map(BlockTypeKeys.AIR::equals).orElse(true);
    }

    @ScenarioTest(timeoutTicks = 60)
    public static void blocksTakenOutOfAnExplosionAreSpared(final ScenarioTestHelper helper) {
        final World world = helper.world();
        final List<EntityExplodeEvent> seen = new CopyOnWriteArrayList<>();
        final Subscription subscription = server().events().subscribe(EntityExplodeEvent.class, event -> {
            if (event.center().world() == world) {
                seen.add(event);
                event.blocks().remove(UNDER);
            }
        });
        helper.sequence()
                .execute(() -> FLOOR.forEach(position -> set(world, position, "minecraft:dirt")))
                .execute(() -> {
                    final CreeperEntity creeper = (CreeperEntity) mob(helper, EntityTypes.CREEPER, 0.5, 0.5);
                    creeper.explode();
                    subscription.unsubscribe();
                    helper.assertTrue(seen.size() == 1, "The explosion should fire one event, got " + seen.size());
                    final EntityExplodeEvent event = seen.getFirst();
                    helper.assertTrue(event.entity() == creeper && event.power() == 3.0f,
                            "The event should name the creeper and its power, got " + event.power());
                    helper.assertTrue(world.blockKeyAt(UNDER).filter(BlockTypeKeys.DIRT::equals).isPresent(),
                            "The dirt taken out of the explosion should be spared");
                    helper.assertTrue(!event.blocks().isEmpty()
                                    && event.blocks().stream().allMatch(position -> isAir(world, position)),
                            "The blocks left to the explosion should break");
                })
                .build();
    }

    @ScenarioTest(timeoutTicks = 60)
    public static void anExplosionKeptFromBreakingBlocksFiresNothing(final ScenarioTestHelper helper) {
        final World world = helper.world();
        final List<EntityExplodeEvent> seen = new CopyOnWriteArrayList<>();
        final Subscription onBlocks = server().events().subscribe(EntityExplodeEvent.class, event -> {
            if (event.center().world() == world) {
                seen.add(event);
            }
        });
        final Subscription onMob = server().events().subscribe(MobExplodeEvent.class, event -> {
            if (event.mob().world() == world) {
                event.setBreaksBlocks(false);
            }
        });
        helper.sequence()
                .execute(() -> FLOOR.forEach(position -> set(world, position, "minecraft:dirt")))
                .execute(() -> {
                    ((CreeperEntity) mob(helper, EntityTypes.CREEPER, 0.5, 0.5)).explode();
                    onBlocks.unsubscribe();
                    onMob.unsubscribe();
                    helper.assertTrue(seen.isEmpty(), "An explosion breaking no block should fire nothing");
                    helper.assertTrue(FLOOR.stream().noneMatch(position -> isAir(world, position)),
                            "All the dirt should still be there");
                })
                .build();
    }

    @ScenarioTest(timeoutTicks = 60)
    public static void blocksStandAnExplosionAsTheirBlastResistanceSays(final ScenarioTestHelper helper) {
        final World world = helper.world();
        helper.assertTrue(BlockMining.resistance(BlockTypeKeys.STONE_BRICKS) == 6.0f
                        && BlockMining.resistance(BlockTypeKeys.WATER) == 100.0f,
                "The blast resistance of each block should come from the dataset");
        helper.sequence()
                .execute(() -> FLOOR.forEach(position -> set(world, position, "minecraft:stone_bricks")))
                .execute(() -> {
                    ((CreeperEntity) mob(helper, EntityTypes.CREEPER, 0.5, 0.5)).explode();
                    // A ray going through the bricks under the creeper has no strength left for the
                    // bricks around them.
                    helper.assertTrue(FLOOR.stream().skip(1).noneMatch(position -> isAir(world, position)),
                            "The stone bricks around the one under the creeper should stand the explosion");
                })
                .build();
    }

    @ScenarioTest(timeoutTicks = 60)
    public static void brokenBlocksDropTheirLoot(final ScenarioTestHelper helper) {
        final World world = helper.world();
        final List<EntityExplodeEvent> seen = new CopyOnWriteArrayList<>();
        final Subscription subscription = server().events().subscribe(EntityExplodeEvent.class, event -> {
            if (event.center().world() == world) {
                seen.add(event);
            }
        });
        helper.sequence()
                .execute(() -> FLOOR.forEach(position -> set(world, position, "minecraft:dirt")))
                .execute(() -> {
                    world.gameRules().setBoolean(GameRuleKeys.MOB_EXPLOSION_DROP_DECAY, false);
                    try {
                        ((CreeperEntity) mob(helper, EntityTypes.CREEPER, 0.5, 0.5)).explode();
                    } finally {
                        world.gameRules().setBoolean(GameRuleKeys.MOB_EXPLOSION_DROP_DECAY, true);
                        subscription.unsubscribe();
                    }
                    helper.assertTrue(seen.size() == 1 && !seen.getFirst().blocks().isEmpty(), "The explosion should break dirt");
                })
                .waitUntil(() -> dropped(world, ItemKeys.DIRT) == seen.getFirst().blocks().size(),
                        "Without decay, each block of dirt broken should drop its dirt")
                .build();
    }

    @ScenarioTest(timeoutTicks = 20)
    public static void lootDecaysWithThePowerOfTheExplosion(final ScenarioTestHelper helper) {
        final BlockLootTables tables = Objects.requireNonNull(BlockLootTables.instance(), "The loot tables are not loaded");
        final SplittableRandom random = new SplittableRandom(42);
        int survivors = 0;
        for (int roll = 0; roll < 900; roll++) {
            survivors += tables.drops(state("minecraft:dirt"), ItemStack.EMPTY, random, 3.0f).size();
        }
        helper.assertTrue(survivors > 220 && survivors < 380,
                "About a third of the dirt should survive an explosion of power 3, got " + survivors + " of 900");
        helper.assertTrue(tables.drops(state("minecraft:dirt"), ItemStack.EMPTY, random, 0.0f).size() == 1,
                "Without an explosion, the dirt should always drop");
        final int decayed = BlockLootTables.decay(900, 3.0f, random);
        helper.assertTrue(decayed > 220 && decayed < 380,
                "About a third of the items should be left of a stack decaying in an explosion of power 3, got " + decayed);
    }

    @ScenarioTest(timeoutTicks = 20)
    public static void entitiesAreShieldedOnlyByWhatTheyBumpInto(final ScenarioTestHelper helper) {
        final ServerWorld world = (ServerWorld) helper.world();
        final BlockPosition between = Position.block(2, 70, 0);
        final List<String> shields = List.of("minecraft:stone", "minecraft:short_grass", "minecraft:water",
                "minecraft:smooth_stone_slab[type=bottom]");
        final List<Boolean> lower = new ArrayList<>();
        final List<Boolean> upper = new ArrayList<>();
        for (final String shield : shields) {
            set(world, between, shield);
            // Through the lower half of the block, then through its upper half.
            lower.add(BlockView.hitsCollision(world, 0.5, 70.25, 0.5, 4.5, 70.25, 0.5));
            upper.add(BlockView.hitsCollision(world, 0.5, 70.75, 0.5, 4.5, 70.75, 0.5));
        }
        set(world, between, "minecraft:air");
        helper.assertTrue(lower.equals(List.of(true, false, false, true)) && upper.equals(List.of(true, false, false, false)),
                "Only stone and the lower half of a slab should shield, got " + lower + " and " + upper);
    }

    @ScenarioTest(timeoutTicks = 60)
    public static void anExplosionPushesItemsAndDestroysExperienceOrbs(final ScenarioTestHelper helper) {
        final World world = helper.world();
        helper.sequence()
                // Something to stand on loads the chunk of the explosion.
                .execute(() -> set(world, Position.block(0, 63, 0), "minecraft:bedrock"))
                .execute(() -> {
                    final ItemEntity item = world.dropItem(Location.of(world, 2.5, 65.0, 0.5), ItemStack.of(ItemKeys.DIRT, 1));
                    world.dropExperience(Location.of(world, 1.5, 65.0, 0.5), 3);
                    final List<ExperienceOrb> orbs = new ArrayList<>();
                    for (final Entity entity : world.entities()) {
                        if (entity instanceof final ExperienceOrb orb) {
                            orbs.add(orb);
                        }
                    }
                    final double before = item.velocityX();
                    ((CreeperEntity) mob(helper, EntityTypes.CREEPER, 0.5, 0.5)).explode();
                    helper.assertTrue(item.velocityX() > before + 0.2,
                            "The item should be pushed away from the explosion, from " + before + " to " + item.velocityX());
                    helper.assertTrue(!orbs.isEmpty() && orbs.stream().allMatch(Entity::isRemoved),
                            "The experience orbs next to the explosion should be destroyed");
                })
                .build();
    }

    @ScenarioTest(timeoutTicks = 60)
    public static void itemsAreLeftAloneWithoutMobGriefing(final ScenarioTestHelper helper) {
        final World world = helper.world();
        helper.sequence()
                // Something to stand on loads the chunk of the explosion.
                .execute(() -> set(world, Position.block(0, 63, 0), "minecraft:bedrock"))
                .execute(() -> {
                    world.gameRules().setBoolean(GameRuleKeys.MOB_GRIEFING, false);
                    try {
                        final ItemEntity item = world.dropItem(Location.of(world, 2.5, 65.0, 0.5), ItemStack.of(ItemKeys.DIRT, 1));
                        final double before = item.velocityX();
                        ((CreeperEntity) mob(helper, EntityTypes.CREEPER, 0.5, 0.5)).explode();
                        helper.assertTrue(item.velocityX() == before && !item.isRemoved(),
                                "An explosion breaking no block without mob griefing should leave the item alone");
                    } finally {
                        world.gameRules().setBoolean(GameRuleKeys.MOB_GRIEFING, true);
                    }
                })
                .build();
    }
}
