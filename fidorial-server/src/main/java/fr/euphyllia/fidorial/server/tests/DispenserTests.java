package fr.euphyllia.fidorial.server.tests;

import fr.euphyllia.fidorial.server.entity.AbstractEntity;
import fr.euphyllia.fidorial.server.entity.EntityTypes;
import fr.euphyllia.fidorial.server.entity.item.ServerItemEntity;
import fr.euphyllia.fidorial.server.entity.mob.AbstractMob;
import fr.euphyllia.fidorial.server.entity.mob.MobFactories;
import fr.euphyllia.fidorial.server.entity.player.ServerPlayer;
import fr.euphyllia.fidorial.server.entity.projectile.ArrowEntity;
import fr.euphyllia.fidorial.server.entity.projectile.ArrowProjectileEntity;
import fr.euphyllia.fidorial.server.entity.projectile.IceBallEntity;
import fr.euphyllia.fidorial.server.inventory.DispenserMenu;
import fr.euphyllia.fidorial.server.world.block.dispenser.DispenseBehaviors;
import fr.fidorial.entity.GameMode;
import fr.fidorial.entity.mob.Ageable;
import fr.fidorial.entity.mob.Shearable;
import fr.fidorial.event.Subscription;
import fr.fidorial.event.block.BlockDispenseEvent;
import fr.fidorial.inventory.Container;
import fr.fidorial.inventory.DispenserInventory;
import fr.fidorial.inventory.EquipmentSlot;
import fr.fidorial.item.ItemStack;
import fr.fidorial.item.data.DataComponentTypes;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.math.Location;
import fr.fidorial.math.Position;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.registry.data.Item;
import fr.fidorial.registry.keys.BlockTypeKeys;
import fr.fidorial.registry.keys.DispenseBehaviorKeys;
import fr.fidorial.registry.keys.ItemKeys;
import fr.fidorial.registry.keys.MenuTypeKeys;
import fr.fidorial.testing.ScenarioTestHelper;
import fr.fidorial.testing.annotation.ScenarioTest;
import fr.fidorial.world.BlockFace;
import fr.fidorial.world.World;
import fr.fidorial.world.block.BlockData;
import fr.fidorial.world.block.BlockProperties;
import fr.fidorial.world.block.BlockType;
import fr.fidorial.world.block.data.Directional;
import net.kyori.adventure.text.Component;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

import static fr.euphyllia.fidorial.server.tests.RedstoneTests.Y;
import static fr.euphyllia.fidorial.server.tests.RedstoneTests.at;
import static fr.euphyllia.fidorial.server.tests.RedstoneTests.defaults;
import static fr.euphyllia.fidorial.server.tests.RedstoneTests.load;
import static fr.euphyllia.fidorial.server.tests.RedstoneTests.place;
import static fr.euphyllia.fidorial.server.tests.RedstoneTests.server;
import static fr.euphyllia.fidorial.server.tests.RedstoneTests.set;
import static fr.euphyllia.fidorial.server.tests.RedstoneTests.tookTicks;
import static fr.euphyllia.fidorial.server.tests.RedstoneTests.waitFor;

/**
 * Dispensers and droppers against vanilla: where they face, the pulse they act on four game ticks
 * later and once only, quasi-connectivity, the behaviour each item names in the
 * {@code minecraft:dispense_behavior} registry (dropping, shooting arrows and ice balls, shearing,
 * putting armour on), a dropper filling the container it faces, hoppers filling them, and the
 * event plugins cancel them with.
 *
 * <p>Every block stands in the region of the origin, on the floor of the test world, so that the
 * thread running the test owns it.</p>
 */
@SuppressWarnings("unused")
public final class DispenserTests {

    /**
     * The yaw of a player looking west: a dispenser placed by them faces east, toward them.
     */
    private static final float LOOKING_WEST = 90f;

    private DispenserTests() {
    }

    /**
     * Places a dispenser or a dropper facing east, the way a player looking west places it.
     */
    private static BlockPosition facingEast(final World world, final int x, final int z, final TypedKey<BlockType> block) {
        final BlockPosition position = Position.block(x, Y, z);
        load(world, position);
        load(world, position.relative(BlockFace.EAST));
        place(world, position, block, BlockFace.UP, LOOKING_WEST, 0f);
        return position;
    }

    private static DispenserInventory slots(final World world, final BlockPosition position) {
        return world.dispenserAt(position).orElseThrow(() -> new AssertionError("No dispenser or dropper at " + position));
    }

    private static boolean isTriggered(final World world, final BlockPosition position) {
        return at(world, position).get(BlockProperties.TRIGGERED);
    }

    /**
     * Powers a block, or takes its power away, with a redstone block next to it.
     */
    private static void power(final World world, final BlockPosition position, final boolean powered) {
        set(world, position, defaults(powered ? BlockTypeKeys.REDSTONE_BLOCK : BlockTypeKeys.AIR));
    }

    private static int count(final Container container, final TypedKey<Item> item) {
        int count = 0;
        for (final ItemStack stack : container.contents()) {
            if (!stack.isEmpty() && stack.id().equals(item)) {
                count += stack.count();
            }
        }
        return count;
    }

    /**
     * {@return the entities of a kind in the world, in a box from {@code (minX, minZ)} to
     * {@code (maxX, maxZ)}}
     */
    private static <T> List<T> entities(final World world, final Class<T> kind, final double minX, final double maxX,
                                        final double minZ, final double maxZ) {
        final List<T> found = new ArrayList<>();
        for (final var entity : world.entities()) {
            if (kind.isInstance(entity) && entity instanceof final AbstractEntity server && !server.isRemoved()) {
                final Location at = server.location();
                if (at.x() >= minX && at.x() <= maxX && at.z() >= minZ && at.z() <= maxZ) {
                    found.add(kind.cast(entity));
                }
            }
        }
        return found;
    }

    /**
     * A wait that passes once {@code ticks} game ticks went by since the step before: long enough for
     * a pulse to be due.
     */
    private static Runnable waitTicks(final ScenarioTestHelper helper, final int ticks) {
        final int[] waited = new int[1];
        return () -> {
            waited[0]++;
            helper.assertTrue(waited[0] > ticks, "Waiting " + ticks + " game ticks");
        };
    }

    private static int itemsOnTheGround(final World world, final TypedKey<Item> item, final double minX, final double maxX,
                                        final double minZ, final double maxZ) {
        int count = 0;
        for (final ServerItemEntity dropped : entities(world, ServerItemEntity.class, minX, maxX, minZ, maxZ)) {
            if (dropped.item().id().equals(item)) {
                count += dropped.item().count();
            }
        }
        return count;
    }

    @ScenarioTest(timeoutTicks = 20)
    public static void dispenserFacesThePlayerAndOpensItsNineSlots(final ScenarioTestHelper helper) {
        final World world = helper.world();
        helper.sequence()
                .execute(() -> {
                    final BlockPosition dispenser = facingEast(world, 4, 4, BlockTypeKeys.DISPENSER);
                    final BlockPosition up = Position.block(6, Y, 4);
                    load(world, up);
                    place(world, up, BlockTypeKeys.DROPPER, BlockFace.UP, 0f, 90f);
                    helper.assertTrue(at(world, dispenser) instanceof final Directional placed
                                    && placed.getFacing() == BlockFace.EAST && !isTriggered(world, dispenser),
                            "A dispenser placed by a player looking west should face east, untriggered, got "
                                    + at(world, dispenser).asString());
                    helper.assertTrue(at(world, up) instanceof final Directional placed && placed.getFacing() == BlockFace.UP,
                            "A dropper placed by a player looking down should face up, got " + at(world, up).asString());

                    final DispenserInventory slots = slots(world, dispenser);
                    helper.assertTrue(slots.size() == DispenserInventory.SIZE && slots.isEmpty() && !slots.isDropper(),
                            "A new dispenser should have nine empty slots");
                    helper.assertTrue(slots(world, up).isDropper(), "The slots of a dropper should say so");
                    helper.assertTrue(world.hopperAt(dispenser).isEmpty() && world.chestAt(dispenser).isEmpty(),
                            "A dispenser is neither a hopper nor a chest");

                    final ServerPlayer player = (ServerPlayer) helper.summonPlayer("DispenserUser",
                            Location.of(world, 5.5, Y, 4.5, LOOKING_WEST, 0f), GameMode.SURVIVAL);
                    final BlockData data = at(world, dispenser);
                    helper.assertTrue(server().registries().blocks().behaviour(data.key()).orElseThrow().use(player, dispenser, data)
                                    && player.containerMenu() instanceof final DispenserMenu menu
                                    && menu.menuType().equals(MenuTypeKeys.GENERIC_3X3) && menu.slotCount() == 9 + 36
                                    && menu.title().equals(Component.translatable("container.dispenser")),
                            "Using a dispenser should open its nine slots in a 3x3 grid, titled as a dispenser");
                    player.closeContainer();
                    final BlockData dropper = at(world, up);
                    helper.assertTrue(server().registries().blocks().behaviour(dropper.key()).orElseThrow().use(player, up, dropper)
                                    && player.containerMenu() instanceof final DispenserMenu menu
                                    && menu.title().equals(Component.translatable("container.dropper")),
                            "Using a dropper should open its slots, titled as a dropper");
                    player.closeContainer();
                })
                .build();
    }

    @ScenarioTest(timeoutTicks = 60)
    public static void aPulseThrowsOneItemOutFourTicksLaterAndOnlyOnce(final ScenarioTestHelper helper) {
        final World world = helper.world();
        final BlockPosition dispenser = Position.block(4, Y, 8);
        final BlockPosition power = Position.block(4, Y, 9);
        final int[] tries = new int[1];
        helper.sequence()
                .execute(() -> {
                    facingEast(world, 4, 8, BlockTypeKeys.DISPENSER);
                    slots(world, dispenser).set(4, ItemStack.of(ItemKeys.DIAMOND, 3));
                    power(world, power, true);
                    helper.assertTrue(isTriggered(world, dispenser), "A powered dispenser should be triggered at once");
                })
                .waitUntil(waitFor(helper, tries, () -> itemsOnTheGround(world, ItemKeys.DIAMOND, 4.0, 6.5, 7.5, 9.5) == 1,
                        "The dispenser should throw one diamond out of its front"))
                .execute(tookTicks(helper, tries, 4, "A triggered dispenser"))
                .execute(() -> {
                    helper.assertTrue(count(slots(world, dispenser), ItemKeys.DIAMOND) == 2,
                            "The dispenser should keep the two other diamonds");
                    final ServerItemEntity thrown = entities(world, ServerItemEntity.class, 4.0, 6.5, 7.5, 9.5).getFirst();
                    helper.assertTrue(thrown.location().x() > 4.9, "The diamond should come out of the east face, at "
                            + thrown.location());
                })
                .waitUntil(waitTicks(helper, 10))
                .execute(() -> helper.assertTrue(count(slots(world, dispenser), ItemKeys.DIAMOND) == 2,
                        "A dispenser kept powered should not act again"))
                .execute(() -> {
                    power(world, power, false);
                    helper.assertFalse(isTriggered(world, dispenser), "A dispenser losing its power should be untriggered");
                    power(world, power, true);
                })
                .waitUntil(() -> helper.assertTrue(count(slots(world, dispenser), ItemKeys.DIAMOND) == 1,
                        "A second pulse should throw a second diamond"))
                .build();
    }

    @ScenarioTest(timeoutTicks = 40)
    public static void aSignalNextToTheBlockAboveTriggersItOnceANeighbourChanges(final ScenarioTestHelper helper) {
        final World world = helper.world();
        final BlockPosition dispenser = Position.block(4, Y, 12);
        helper.sequence()
                .execute(() -> {
                    facingEast(world, 4, 12, BlockTypeKeys.DROPPER);
                    slots(world, dispenser).set(0, ItemStack.of(ItemKeys.EMERALD, 2));
                    // powers the block above the dropper, from beside it
                    set(world, Position.block(4, Y + 1, 13), defaults(BlockTypeKeys.REDSTONE_BLOCK));
                    helper.assertFalse(isTriggered(world, dispenser),
                            "Like vanilla, the dropper is not told the block above it got powered");
                    set(world, Position.block(3, Y, 12), defaults(BlockTypeKeys.STONE));
                    helper.assertTrue(isTriggered(world, dispenser),
                            "Once a neighbour changes, the dropper sees the power next to the block above it");
                })
                .waitUntil(() -> helper.assertTrue(count(slots(world, dispenser), ItemKeys.EMERALD) == 1,
                        "The dropper should drop one emerald"))
                .build();
    }

    @ScenarioTest(timeoutTicks = 60)
    public static void dropperFillsTheChestItFacesThenStopsWhenItIsFull(final ScenarioTestHelper helper) {
        final World world = helper.world();
        final BlockPosition dropper = Position.block(8, Y, 4);
        final BlockPosition chest = Position.block(9, Y, 4);
        final BlockPosition power = Position.block(8, Y, 5);
        helper.sequence()
                .execute(() -> {
                    facingEast(world, 8, 4, BlockTypeKeys.DROPPER);
                    set(world, chest, defaults(BlockTypeKeys.CHEST));
                    slots(world, dropper).set(2, ItemStack.of(ItemKeys.GOLD_INGOT, 2));
                    power(world, power, true);
                })
                .waitUntil(() -> helper.assertTrue(count(world.chestAt(chest).orElseThrow(), ItemKeys.GOLD_INGOT) == 1,
                        "The dropper should put one gold ingot into the chest it faces"))
                .execute(() -> {
                    helper.assertTrue(count(slots(world, dropper), ItemKeys.GOLD_INGOT) == 1, "The dropper keeps the other one");
                    helper.assertTrue(itemsOnTheGround(world, ItemKeys.GOLD_INGOT, 7.0, 11.0, 3.0, 6.0) == 0,
                            "Nothing should fall out of a dropper feeding a chest");
                    final Container full = world.chestAt(chest).orElseThrow();
                    for (int slot = 0; slot < full.size(); slot++) {
                        full.set(slot, ItemStack.of(ItemKeys.COBBLESTONE, 64));
                    }
                    power(world, power, false);
                    power(world, power, true);
                    helper.assertTrue(isTriggered(world, dropper), "A second pulse should trigger the dropper");
                })
                .waitUntil(waitTicks(helper, 6))
                .execute(() -> {
                    helper.assertTrue(count(slots(world, dropper), ItemKeys.GOLD_INGOT) == 1,
                            "A dropper facing a full chest should keep its item");
                    helper.assertTrue(itemsOnTheGround(world, ItemKeys.GOLD_INGOT, 7.0, 11.0, 3.0, 6.0) == 0,
                            "A dropper facing a full chest should not throw its item out instead");
                })
                .build();
    }

    @ScenarioTest(timeoutTicks = 40)
    public static void dispenserShootsArrowsAndIceBallsStraightAhead(final ScenarioTestHelper helper) {
        final World world = helper.world();
        final BlockPosition arrows = Position.block(12, Y, 4);
        final BlockPosition iceBalls = Position.block(12, Y, 8);
        helper.sequence()
                .execute(() -> {
                    facingEast(world, 12, 4, BlockTypeKeys.DISPENSER);
                    facingEast(world, 12, 8, BlockTypeKeys.DISPENSER);
                    slots(world, arrows).set(0, ItemStack.of(ItemKeys.ARROW, 1));
                    slots(world, iceBalls).set(0, ItemStack.of(ItemKeys.ICE_BALL, 4));
                    power(world, Position.block(12, Y, 5), true);
                    power(world, Position.block(12, Y, 9), true);
                })
                .waitUntil(() -> helper.assertTrue(slots(world, arrows).isEmpty()
                                && count(slots(world, iceBalls), ItemKeys.ICE_BALL) == 3,
                        "Each dispenser should shoot one of its items"))
                .execute(() -> {
                    final List<ArrowEntity> shot = entities(world, ArrowEntity.class, 12.0, 40.0, 3.0, 5.5);
                    helper.assertTrue(shot.size() == 1 && shot.getFirst().owner() == null
                                    && shot.getFirst().pickup() == ArrowProjectileEntity.PickupRule.ANY_PLAYER,
                            "The dispenser should shoot an arrow nobody owns, which any player picks up");
                    final List<IceBallEntity> balls = entities(world, IceBallEntity.class, 12.0, 40.0, 7.0, 9.5);
                    helper.assertTrue(balls.size() == 1 && balls.getFirst().velocityX() > 0.9
                                    && Math.abs(balls.getFirst().velocityZ()) < 0.2,
                            "The dispenser should shoot an ice ball east, fast: " + balls);
                    helper.assertTrue(itemsOnTheGround(world, ItemKeys.ICE_BALL, 11.0, 40.0, 3.0, 10.0) == 0
                                    && itemsOnTheGround(world, ItemKeys.ARROW, 11.0, 40.0, 3.0, 10.0) == 0,
                            "Projectiles are shot, not thrown out as items");
                })
                .build();
    }

    @ScenarioTest(timeoutTicks = 40)
    public static void theBehaviourAStackNamesWinsOverThatOfItsItem(final ScenarioTestHelper helper) {
        final World world = helper.world();
        final BlockPosition dispenser = Position.block(16, Y, 4);
        final ItemStack dropped = ItemStack.of(ItemKeys.ARROW, 1).with(DataComponentTypes.DISPENSE_BEHAVIOR,
                DispenseBehaviorKeys.DEFAULT.key());
        helper.sequence()
                .execute(() -> {
                    helper.assertTrue(DispenseBehaviors.behaviourOf(ItemStack.of(ItemKeys.ARROW)).orElseThrow()
                                    .equals(DispenseBehaviorKeys.DEFAULT_PROJECTILE),
                            "An arrow should be shot by default");
                    helper.assertTrue(DispenseBehaviors.behaviourOf(ItemStack.of(ItemKeys.STONE)).orElseThrow()
                                    .equals(DispenseBehaviorKeys.DEFAULT),
                            "Stone should follow the default behaviour");
                    helper.assertTrue(DispenseBehaviors.behaviourOf(ItemStack.of(ItemKeys.ARROW)
                                    .without(DataComponentTypes.DISPENSE_BEHAVIOR)).isEmpty(),
                            "A stack whose behaviour was removed should have none");
                    facingEast(world, 16, 4, BlockTypeKeys.DISPENSER);
                    slots(world, dispenser).set(0, dropped);
                    power(world, Position.block(16, Y, 5), true);
                })
                .waitUntil(() -> helper.assertTrue(slots(world, dispenser).isEmpty(), "The dispenser should act"))
                .execute(() -> {
                    helper.assertTrue(entities(world, ArrowEntity.class, 16.0, 40.0, 3.0, 5.5).isEmpty(),
                            "An arrow naming the default behaviour should not be shot");
                    helper.assertTrue(itemsOnTheGround(world, ItemKeys.ARROW, 16.0, 19.0, 3.0, 5.5) == 1,
                            "An arrow naming the default behaviour should be thrown out as an item");
                })
                .build();
    }

    @ScenarioTest(timeoutTicks = 40)
    public static void dispenserKeepsWhatItCannotUse(final ScenarioTestHelper helper) {
        final World world = helper.world();
        final BlockPosition dispenser = Position.block(20, Y, 4);
        helper.sequence()
                .execute(() -> {
                    facingEast(world, 20, 4, BlockTypeKeys.DISPENSER);
                    // nothing to shear, nothing to fertilize in front of it
                    slots(world, dispenser).set(0, ItemStack.of(ItemKeys.SHEARS, 1));
                    slots(world, dispenser).set(1, ItemStack.of(ItemKeys.BONE_MEAL, 5));
                    power(world, Position.block(20, Y, 5), true);
                })
                .waitUntil(waitTicks(helper, 6))
                .execute(() -> {
                    helper.assertTrue(count(slots(world, dispenser), ItemKeys.SHEARS) == 1
                                    && count(slots(world, dispenser), ItemKeys.BONE_MEAL) == 5,
                            "A dispenser that cannot use its item should keep it");
                    helper.assertTrue(itemsOnTheGround(world, ItemKeys.SHEARS, 19.0, 24.0, 3.0, 6.0) == 0
                                    && itemsOnTheGround(world, ItemKeys.BONE_MEAL, 19.0, 24.0, 3.0, 6.0) == 0,
                            "Shears and bone meal are never thrown out");
                })
                .build();
    }

    @ScenarioTest(timeoutTicks = 40)
    public static void dispenserShearsTheSheepInFrontOfIt(final ScenarioTestHelper helper) {
        final World world = helper.world();
        final BlockPosition dispenser = Position.block(4, Y, 16);
        final AbstractMob[] sheep = new AbstractMob[1];
        helper.sequence()
                .execute(() -> {
                    facingEast(world, 4, 16, BlockTypeKeys.DISPENSER);
                    sheep[0] = MobFactories.create(EntityTypes.SHEEP, server().entities().ids().allocate(),
                            Location.of(world, 5.5, Y, 16.5, 0f, 0f));
                    if (sheep[0] instanceof final Ageable ageable) {
                        ageable.setBaby(false);
                    }
                    server().entities().spawn(sheep[0]);
                    helper.assertTrue(((Shearable) sheep[0]).readyForShearing(), "A grown sheep should have its wool");
                    slots(world, dispenser).set(0, ItemStack.of(ItemKeys.SHEARS, 1));
                    power(world, Position.block(4, Y, 17), true);
                })
                .waitUntil(() -> helper.assertFalse(((Shearable) sheep[0]).readyForShearing(), "The dispenser should shear the sheep"))
                .execute(() -> {
                    final ItemStack shears = slots(world, dispenser).get(0);
                    helper.assertTrue(shears.id().equals(ItemKeys.SHEARS) && shears.getOrDefault(DataComponentTypes.DAMAGE, 0) == 1,
                            "The shears should stay in the dispenser, worn by one, got " + shears);
                })
                .build();
    }

    @ScenarioTest(timeoutTicks = 40)
    public static void dispenserPutsArmourOnThePlayerInFrontOfIt(final ScenarioTestHelper helper) {
        final World world = helper.world();
        final BlockPosition dispenser = Position.block(8, Y, 16);
        final ServerPlayer[] player = new ServerPlayer[1];
        helper.sequence()
                .execute(() -> {
                    facingEast(world, 8, 16, BlockTypeKeys.DISPENSER);
                    player[0] = (ServerPlayer) helper.summonPlayer("Knight", Location.of(world, 9.5, Y, 16.5, LOOKING_WEST, 0f),
                            GameMode.SURVIVAL);
                    slots(world, dispenser).set(0, ItemStack.of(ItemKeys.IRON_HELMET, 1));
                    power(world, Position.block(8, Y, 17), true);
                })
                .waitUntil(() -> helper.assertTrue(player[0].equipment(EquipmentSlot.HEAD).id().equals(ItemKeys.IRON_HELMET),
                        "The dispenser should put the helmet on the head of the player"))
                .execute(() -> helper.assertTrue(slots(world, dispenser).isEmpty(), "The helmet should leave the dispenser"))
                .build();
    }

    @ScenarioTest(timeoutTicks = 60)
    public static void hopperFillsTheDispenserItPointsInto(final ScenarioTestHelper helper) {
        final World world = helper.world();
        final BlockPosition dispenser = Position.block(12, Y, 16);
        final BlockPosition hopper = Position.block(12, Y + 1, 16);
        helper.sequence()
                .execute(() -> {
                    facingEast(world, 12, 16, BlockTypeKeys.DISPENSER);
                    load(world, hopper);
                    place(world, hopper, BlockTypeKeys.HOPPER, BlockFace.UP, 0f, 90f);
                    world.hopperAt(hopper).orElseThrow().set(0, ItemStack.of(ItemKeys.SNOWBALL, 2));
                })
                .waitUntil(() -> helper.assertTrue(count(slots(world, dispenser), ItemKeys.SNOWBALL) == 2,
                        "The hopper should push its snowballs into the dispenser below it"))
                .build();
    }

    @ScenarioTest(timeoutTicks = 40)
    public static void cancellingTheEventKeepsTheItemInItsSlot(final ScenarioTestHelper helper) {
        final World world = helper.world();
        final BlockPosition dispenser = Position.block(16, Y, 16);
        final AtomicInteger fired = new AtomicInteger();
        final Subscription subscription = server().events().subscribe(BlockDispenseEvent.class, event -> {
            if (event.world() == world && event.position().equals(dispenser)) {
                helper.assertTrue(event.slot() == 3 && event.item().id().equals(ItemKeys.EMERALD) && !event.dispenser().isDropper(),
                        "The event should name the slot and the item dispensed");
                fired.incrementAndGet();
                event.setCancelled(true);
            }
        });
        helper.sequence()
                .execute(() -> {
                    facingEast(world, 16, 16, BlockTypeKeys.DISPENSER);
                    slots(world, dispenser).set(3, ItemStack.of(ItemKeys.EMERALD, 1));
                    power(world, Position.block(16, Y, 17), true);
                })
                .waitUntil(() -> helper.assertTrue(fired.get() == 1, "The event should fire once the pulse is due"))
                .execute(() -> {
                    subscription.unsubscribe();
                    helper.assertTrue(slots(world, dispenser).get(3).equals(ItemStack.of(ItemKeys.EMERALD, 1)),
                            "A cancelled dispense should leave the emerald in its slot");
                    helper.assertTrue(itemsOnTheGround(world, ItemKeys.EMERALD, 15.0, 20.0, 15.0, 18.0) == 0,
                            "A cancelled dispense should throw nothing out");
                })
                .build();
    }

    @ScenarioTest(timeoutTicks = 60)
    public static void dispensersPourAndPickUpWaterWithBuckets(final ScenarioTestHelper helper) {
        final World world = helper.world();
        final BlockPosition pouring = Position.block(4, Y, 20);
        final BlockPosition pickingUp = Position.block(8, Y, 20);
        final BlockPosition pool = Position.block(9, Y, 20);
        helper.sequence()
                .execute(() -> {
                    facingEast(world, 4, 20, BlockTypeKeys.DISPENSER);
                    slots(world, pouring).set(0, ItemStack.of(ItemKeys.WATER_BUCKET, 1));
                    facingEast(world, 8, 20, BlockTypeKeys.DISPENSER);
                    // walls around the source, so that it does not flow away before it is picked up
                    for (final BlockFace side : List.of(BlockFace.NORTH, BlockFace.SOUTH, BlockFace.EAST)) {
                        load(world, pool.relative(side));
                        set(world, pool.relative(side), defaults(BlockTypeKeys.STONE));
                    }
                    set(world, pool, defaults(BlockTypeKeys.WATER));
                    slots(world, pickingUp).set(0, ItemStack.of(ItemKeys.BUCKET, 2));
                    power(world, Position.block(4, Y, 21), true);
                    power(world, Position.block(8, Y, 21), true);
                })
                .waitUntil(() -> helper.assertTrue(slots(world, pouring).get(0).equals(ItemStack.of(ItemKeys.BUCKET, 1))
                                && slots(world, pickingUp).get(0).equals(ItemStack.of(ItemKeys.BUCKET, 1)),
                        "Each dispenser should use one of its buckets"))
                .execute(() -> {
                    helper.assertBlockAt(Position.block(5, Y, 20), BlockTypeKeys.WATER);
                    helper.assertTrue(at(world, Position.block(5, Y, 20)).get(BlockProperties.LEVEL_0_15) == 0,
                            "A poured bucket should leave a source");
                    helper.assertBlockAt(pool, BlockTypeKeys.AIR);
                    helper.assertTrue(count(slots(world, pickingUp), ItemKeys.WATER_BUCKET) == 1,
                            "The filled bucket should go into another slot of the dispenser, got "
                                    + Arrays.toString(slots(world, pickingUp).contents()));
                })
                .build();
    }
}
