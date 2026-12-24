package fr.euphyllia.fidorial.server.world.block.dispenser;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mojang.serialization.JsonOps;
import fr.euphyllia.fidorial.server.FidorialServer;
import fr.euphyllia.fidorial.server.codecs.api.sound.SoundEventCodecs;
import fr.euphyllia.fidorial.server.combat.Hitboxes;
import fr.euphyllia.fidorial.server.entity.AbstractEntity;
import fr.euphyllia.fidorial.server.entity.block.PrimedTntEntity;
import fr.euphyllia.fidorial.server.entity.physics.BlockCollider;
import fr.euphyllia.fidorial.server.entity.player.ServerPlayer;
import fr.euphyllia.fidorial.server.entity.projectile.ArrowEntity;
import fr.euphyllia.fidorial.server.entity.projectile.ArrowProjectileEntity;
import fr.euphyllia.fidorial.server.entity.projectile.IceBallEntity;
import fr.euphyllia.fidorial.server.entity.projectile.SpectralArrowEntity;
import fr.euphyllia.fidorial.server.item.enchantment.effect.FloatSource;
import fr.euphyllia.fidorial.server.world.ServerWorld;
import fr.euphyllia.fidorial.server.world.block.BlockEffects;
import fr.euphyllia.fidorial.server.world.block.ContainerBlocks;
import fr.euphyllia.fidorial.server.world.block.hopper.Hoppers;
import fr.euphyllia.fidorial.server.world.block.redstone.TntBlock;
import fr.euphyllia.fidorial.server.world.chunk.BlockState;
import fr.euphyllia.fidorial.server.world.fluid.FluidType;
import fr.fidorial.entity.GameMode;
import fr.fidorial.entity.mob.Shearable;
import fr.fidorial.inventory.EquipmentSlot;
import fr.fidorial.item.ItemDefaults;
import fr.fidorial.item.ItemStack;
import fr.fidorial.item.data.DataComponentTypes;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.math.Location;
import fr.fidorial.registry.Reference;
import fr.fidorial.registry.RegistryKey;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.registry.data.DispenseBehaviorType;
import fr.fidorial.registry.keys.BlockTypeKeys;
import fr.fidorial.registry.keys.DispenseBehaviorTypeKeys;
import fr.fidorial.registry.keys.GameEventKeys;
import fr.fidorial.registry.keys.ItemKeys;
import fr.fidorial.registry.keys.ItemTagKeys;
import fr.fidorial.registry.keys.SoundEventKeys;
import fr.fidorial.sound.SoundEventDefinition;
import fr.fidorial.world.BlockFace;
import fr.fidorial.world.block.BlockData;
import fr.fidorial.world.block.BlockProperties;
import net.kyori.adventure.key.Key;
import net.kyori.adventure.text.logger.slf4j.ComponentLogger;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.Predicate;

/// The `minecraft:dispense_behavior_type`s the server knows, and how each is read from an
/// entry of a `minecraft:dispense_behavior`.
///
/// Known: `drop_item`, `insert_into_container`, `shoot_projectile` (arrows and
/// ice balls: the other projectiles do not exist yet), `grow_plant`, `shear` (the mobs
/// that can be shorn), `equip` (the armour of players), `fill_bucket` and
/// `empty_bucket` (water and lava). The other types need entities or blocks the server does not
/// simulate yet, such as boats or minecarts: an action of such a type never applies, and
/// the next action of the behaviour tries instead.
public final class DispenseActions {

    /// How far off its aim an item thrown out of the front face may fly.
    static final int DROP_ACCURACY = 6;

    /// How far off its aim a thrown item may fly, per unit of inaccuracy, along each axis.
    private static final double INACCURACY_UNIT = 0.0172275;

    /// An item a dispenser throws out can be picked up at once.
    private static final int NO_PICKUP_DELAY = 0;

    private static final float DEFAULT_LAUNCH_VOLUME = 1.0f;
    private static final float DEFAULT_LAUNCH_PITCH = 1.2f;

    private static final Set<EquipmentSlot> ARMOR_SLOTS =
            Set.of(EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET);

    private static final ComponentLogger LOGGER = ComponentLogger.logger(DispenseActions.class);

    private DispenseActions() {
        throw new UnsupportedOperationException("DispenseActions cannot be instantiated.");
    }

    /// Reads one action of a behaviour.
    ///
    /// @param definition the action, an object naming its `type`
    /// @return the action; one that never applies when its type is not known
    /// @throws IllegalArgumentException if the action cannot be read
    static DispenseAction parse(final JsonObject definition) {
        final JsonElement typeElement = definition.get("type");
        if (typeElement == null || !typeElement.isJsonPrimitive()) {
            throw new IllegalArgumentException("A dispense action needs a type: " + definition);
        }
        final TypedKey<DispenseBehaviorType> type =
                TypedKey.withRegistry(RegistryKey.DISPENSE_BEHAVIOR_TYPE, Key.key(typeElement.getAsString()));
        if (type.equals(DispenseBehaviorTypeKeys.DROP_ITEM)) {
            return DropItem.INSTANCE;
        }
        if (type.equals(DispenseBehaviorTypeKeys.INSERT_INTO_CONTAINER)) {
            return InsertIntoContainer.INSTANCE;
        }
        if (type.equals(DispenseBehaviorTypeKeys.SHOOT_PROJECTILE)) {
            return ShootProjectile.parse(definition);
        }
        if (type.equals(DispenseBehaviorTypeKeys.GROW_PLANT)) {
            return GrowPlant.INSTANCE;
        }
        if (type.equals(DispenseBehaviorTypeKeys.SHEAR)) {
            return Shear.INSTANCE;
        }
        if (type.equals(DispenseBehaviorTypeKeys.EQUIP)) {
            return Equip.INSTANCE;
        }
        if (type.equals(DispenseBehaviorTypeKeys.FILL_BUCKET)) {
            return FillBucket.INSTANCE;
        }
        if (type.equals(DispenseBehaviorTypeKeys.EMPTY_BUCKET)) {
            return EmptyBucket.INSTANCE;
        }
        if (type.equals(DispenseBehaviorTypeKeys.SPAWN_TNT)) {
            return SpawnTnt.INSTANCE;
        }
        LOGGER.debug("Dispensers do not {} yet: that action never applies", type.key().asString());
        return new Unsupported(type);
    }

    /// Throws an item out of the front face of the block, as vanilla: from the point items come
    /// out of, a little lower, with a push forward and up, off by a random amount.
    ///
    /// @param source   the dispenser
    /// @param item     the item, out of any slot
    /// @param accuracy how far off its aim it may fly
    static void spawnItem(final DispenseSource source, final ItemStack item, final int accuracy) {
        throwOut(source.world(), source.dispensePosition(), source.facing(), item, accuracy);
    }

    /// Throws an item out of the front face of a block that is no dispenser, such as a crafter, as a dropper
    /// does.
    ///
    /// @param world    the world of the block
    /// @param position where the block is
    /// @param facing   the side its front face looks to
    /// @param item     the item
    public static void throwOut(final ServerWorld world, final BlockPosition position, final BlockFace facing, final ItemStack item) {
        throwOut(world, DispenseSource.pointInFront(position, facing), facing, item, DROP_ACCURACY);
    }

    private static void throwOut(final ServerWorld world, final double[] at, final BlockFace facing, final ItemStack item,
                                 final int accuracy) {
        if (!FidorialServer.isInitialized()) {
            return;
        }
        // the item sits lower than the point, so that it looks to come out of the middle of the face
        final double y = at[1] - (facing.dy() != 0 ? 0.125 : 0.15625);
        final ThreadLocalRandom random = ThreadLocalRandom.current();
        final double speed = random.nextDouble() * 0.1 + 0.2;
        final double spread = INACCURACY_UNIT * accuracy;
        FidorialServer.getInstance().entities().dropItem(world, at[0], y, at[2], item,
                facing.dx() * speed + triangle(random, spread),
                0.2 + triangle(random, spread),
                facing.dz() * speed + triangle(random, spread),
                NO_PICKUP_DELAY, null);
    }

    /// Uses one item of a stack up, as vanilla does with an item leaving something behind: what the
    /// last item leaves takes its place in the slot, what another one leaves goes into another slot
    /// once the block is done, or out of its front when the block is full.
    ///
    /// @return the success, with what is left of the stack
    static DispenseResult consumeWithRemainder(final DispenseSource source, final ItemStack stack, final ItemStack remainder) {
        final ItemStack left = minusOne(stack);
        if (left.isEmpty()) {
            return DispenseResult.success(remainder);
        }
        source.leave(remainder);
        return DispenseResult.success(left);
    }

    /// {@return the state of a block the calling thread may change, {@code null} when its chunk is not
    /// loaded or another region owns it}
    private static @Nullable BlockData ownedStateAt(final DispenseSource source, final BlockPosition block) {
        final ServerWorld world = source.world();
        return world.scheduler().isOwnedByCurrentThread(world.key(), block.chunk()) ? ContainerBlocks.stateAt(world, block) : null;
    }

    /// {@return a stack with one item fewer, empty once none is left}
    static ItemStack minusOne(final ItemStack stack) {
        return stack.count() <= 1 ? ItemStack.EMPTY : stack.withCount(stack.count() - 1);
    }

    private static double triangle(final ThreadLocalRandom random, final double deviation) {
        return deviation * (random.nextDouble() - random.nextDouble());
    }

    /// {@return the entities of a kind owned by the calling thread whose box reaches into a block}
    private static <T> List<T> entitiesIn(final DispenseSource source, final BlockPosition block, final Class<T> kind,
                                          final Predicate<? super T> filter) {
        final BlockCollider.Box space = new BlockCollider.Box(block.blockX(), block.blockY(), block.blockZ(),
                block.blockX() + 1.0, block.blockY() + 1.0, block.blockZ() + 1.0);
        final List<T> found = new ArrayList<>();
        // a large entity standing in the next chunk may still reach into the block
        source.world().entityManager().forEachInChunkRange(block.chunkX(), block.chunkZ(), 1, entity -> {
            if (kind.isInstance(entity) && !entity.isRemoved() && entity.isOwnedByCurrentThread()
                    && Hitboxes.overlap(Hitboxes.box(entity, 0.0), space)) {
                final T candidate = kind.cast(entity);
                if (filter.test(candidate)) {
                    found.add(candidate);
                }
            }
        });
        return found;
    }

    /// `minecraft:drop_item`: throws one item out of the front face. Always acts.
    enum DropItem implements DispenseAction {
        INSTANCE;

        @Override
        public DispenseResult execute(final DispenseSource source, final ItemStack stack) {
            spawnItem(source, stack.withCount(1), DROP_ACCURACY);
            return DispenseResult.success(minusOne(stack));
        }
    }

    /// `minecraft:spawn_tnt`: puts lit TNT in front of the block. Does not apply while the
    /// `tnt_explodes` game rule is off.
    enum SpawnTnt implements DispenseAction {
        INSTANCE;

        @Override
        public DispenseResult execute(final DispenseSource source, final ItemStack stack) {
            if (!TntBlock.explodes(source.world())) {
                return DispenseResult.failure();
            }
            TntBlock.spawn(source.world(), source.front(), PrimedTntEntity.FUSE);
            return DispenseResult.success(minusOne(stack));
        }
    }

    /// `minecraft:insert_into_container`: puts one item into the container the front face looks
    /// at. Does not apply when there is no container there; stops the behaviour when the container
    /// is full. Silent: no click and no smoke.
    enum InsertIntoContainer implements DispenseAction {
        INSTANCE;

        @Override
        public DispenseResult execute(final DispenseSource source, final ItemStack stack) {
            final ItemStack left = Hoppers.insertInto(source.world(), source.front(), stack.withCount(1));
            if (left == null) {
                return DispenseResult.failure();
            }
            return left.isEmpty() ? DispenseResult.success(minusOne(stack)) : DispenseResult.stoppingFailure();
        }

        @Override
        public void playAnimation(final DispenseSource source) {
        }

        @Override
        public void playSuccessSound(final DispenseSource source) {
        }

        @Override
        public void playFailureSound(final DispenseSource source) {
        }
    }

    /// `minecraft:shoot_projectile`: shoots the item out of the front face, straight ahead.
    /// Does not apply to an item that is not a projectile.
    ///
    /// @param offsetX     how far the projectile starts from the point items come out of, along the x
    ///                    axis
    /// @param offsetY     the same along the y axis
    /// @param offsetZ     the same along the z axis
    /// @param scale       how far that point is from the center of the block, toward the front
    /// @param power       the speed of the projectile, in blocks per tick
    /// @param uncertainty how far off its aim it may fly
    /// @param sound       the sound played, `null` for the launch sound of a dispenser
    record ShootProjectile(double offsetX, double offsetY, double offsetZ, double scale, float power, float uncertainty,
                           @Nullable LaunchSound sound) implements DispenseAction {

        static ShootProjectile parse(final JsonObject definition) {
            final double[] offset = new double[3];
            if (definition.get("offset") instanceof final JsonArray array) {
                if (array.size() != offset.length) {
                    throw new IllegalArgumentException("The offset of a projectile has three coordinates: " + array);
                }
                for (int axis = 0; axis < offset.length; axis++) {
                    offset[axis] = array.get(axis).getAsDouble();
                }
            }
            return new ShootProjectile(offset[0], offset[1], offset[2],
                    definition.has("scale") ? definition.get("scale").getAsDouble() : DispenseSource.DEFAULT_SCALE,
                    definition.has("power") ? definition.get("power").getAsFloat() : 1.1f,
                    definition.has("uncertainty") ? definition.get("uncertainty").getAsFloat() : 6.0f,
                    definition.get("sound") instanceof final JsonObject sound ? LaunchSound.parse(sound) : null);
        }

        @Override
        public DispenseResult execute(final DispenseSource source, final ItemStack stack) {
            if (!FidorialServer.isInitialized()) {
                return DispenseResult.failure();
            }
            final FidorialServer server = FidorialServer.getInstance();
            final double[] at = source.dispensePosition(scale, new double[]{offsetX, offsetY, offsetZ});
            final Location from = Location.of(source.world(), at[0], at[1], at[2], 0f, 0f);
            final BlockFace facing = source.facing();
            final AbstractEntity projectile;
            final ItemStack item = stack.withCount(1);
            if (item.id().equals(ItemKeys.ICE_BALL)) {
                final IceBallEntity ball = new IceBallEntity(server.entities().ids().allocate(), from, null, 0.0, 0.0, 0.0);
                ball.launch(facing.dx(), facing.dy(), facing.dz(), power, uncertainty);
                projectile = ball;
            } else if (server.registries().registry(RegistryKey.ITEM).isTagged(item.id(), ItemTagKeys.ARROWS)) {
                final int id = server.entities().ids().allocate();
                final ArrowProjectileEntity arrow = item.id().equals(ItemKeys.SPECTRAL_ARROW)
                        ? new SpectralArrowEntity(id, from, null, ItemStack.EMPTY, item)
                        : new ArrowEntity(id, from, null, ItemStack.EMPTY, item);
                arrow.setPickup(ArrowProjectileEntity.PickupRule.ANY_PLAYER);
                arrow.launch(facing.dx(), facing.dy(), facing.dz(), power, uncertainty);
                projectile = arrow;
            } else {
                // eggs, snowballs, potions, fire charges, fireworks and wind charges do not fly yet
                return DispenseResult.failure();
            }
            server.entities().spawn(projectile);
            return DispenseResult.success(minusOne(stack));
        }

        @Override
        public void playSuccessSound(final DispenseSource source) {
            if (sound == null) {
                source.playSoundAtFront(SoundEventKeys.BLOCK_DISPENSER_LAUNCH, DEFAULT_LAUNCH_VOLUME, DEFAULT_LAUNCH_PITCH);
                return;
            }
            final ThreadLocalRandom random = ThreadLocalRandom.current();
            source.playSoundAtFront(sound.sound(), sound.volume().sample(0, random), sound.pitch().sample(0, random));
        }
    }

    /// The sound a `minecraft:shoot_projectile` action plays instead of the launch sound of a
    /// dispenser.
    ///
    /// @param sound  the sound event
    /// @param volume how loud, drawn on every shot
    /// @param pitch  how high, drawn on every shot
    record LaunchSound(Reference<SoundEventDefinition> sound, FloatSource volume, FloatSource pitch) {

        static LaunchSound parse(final JsonObject definition) {
            final JsonElement event = definition.get("sound");
            if (event == null) {
                throw new IllegalArgumentException("The sound of a projectile names a sound event: " + definition);
            }
            final Reference<SoundEventDefinition> sound = SoundEventCodecs.REFERENCE.parse(JsonOps.INSTANCE, event)
                    .getOrThrow(error -> new IllegalArgumentException("Invalid sound of a projectile: " + error));
            return new LaunchSound(sound,
                    definition.has("volume") ? FloatSource.parse(definition.get("volume")) : (level, random) -> 1.0f,
                    definition.has("pitch") ? FloatSource.parse(definition.get("pitch")) : (level, random) -> 1.0f);
        }
    }

    /// `minecraft:grow_plant`: feeds the plant the front face looks at with the item, as bone
    /// meal does. Does not apply when the plant does not take it.
    enum GrowPlant implements DispenseAction {
        INSTANCE;

        @Override
        public DispenseResult execute(final DispenseSource source, final ItemStack stack) {
            if (!FidorialServer.isInitialized()) {
                return DispenseResult.failure();
            }
            final boolean grew = FidorialServer.getInstance().worlds().farming().world(source.world())
                    .fertilize(source.front(), stack.withCount(1));
            return grew ? DispenseResult.success(minusOne(stack)) : DispenseResult.failure();
        }
    }

    /// `minecraft:shear`: shears the first mob in front of the block that can be shorn, and
    /// wears the shears. Does not apply when none can be.
    ///
    /// The shears lose one point of durability whatever their enchantments: Unbreaking needs a
    /// holder to be worked out, and a dispenser is none.
    enum Shear implements DispenseAction {
        INSTANCE;

        @Override
        public DispenseResult execute(final DispenseSource source, final ItemStack stack) {
            final List<AbstractEntity> shorn = entitiesIn(source, source.front(), AbstractEntity.class,
                    entity -> entity instanceof final Shearable mob && mob.readyForShearing());
            if (shorn.isEmpty()) {
                return DispenseResult.failure();
            }
            final AbstractEntity mob = shorn.getFirst();
            ((Shearable) mob).shear();
            if (FidorialServer.isInitialized()) {
                FidorialServer.getInstance().debug().gameEvents().emit(source.world(), GameEventKeys.SHEAR, mob.location());
            }
            return DispenseResult.success(worn(stack));
        }

        /// {@return the shears once they lost one point of durability, empty once they broke}
        private static ItemStack worn(final ItemStack shears) {
            final int durability = ItemDefaults.maxDamage(shears.id(), shears);
            if (durability <= 0) {
                return shears;
            }
            final int damage = shears.getOrDefault(DataComponentTypes.DAMAGE, 0) + 1;
            return damage >= durability ? ItemStack.EMPTY : shears.with(DataComponentTypes.DAMAGE, damage);
        }
    }

    /// `minecraft:equip`: puts the item on the first player in front of the block whose slot
    /// for it is empty, a piece of armour in its armour slot. Does not apply when there is none.
    ///
    /// Only players wear what a dispenser hands out: the mobs of the server do not keep equipment
    /// yet.
    enum Equip implements DispenseAction {
        INSTANCE;

        @Override
        public DispenseResult execute(final DispenseSource source, final ItemStack stack) {
            final EquipmentSlot slot = ItemDefaults.equipmentSlot(stack.id());
            if (slot == null || !ARMOR_SLOTS.contains(slot)) {
                return DispenseResult.failure();
            }
            final List<ServerPlayer> wearers = entitiesIn(source, source.front(), ServerPlayer.class,
                    player -> player.gameMode() != GameMode.SPECTATOR && !player.isDead() && player.equipment(slot).isEmpty());
            if (wearers.isEmpty()) {
                return DispenseResult.failure();
            }
            wearers.getFirst().setEquipment(slot, stack.withCount(1));
            return DispenseResult.success(minusOne(stack));
        }
    }

    /// `minecraft:fill_bucket`: fills an empty bucket with the water or the lava source the
    /// front face looks at, which leaves the world. Does not apply to anything else: waterlogged
    /// blocks and powder snow are not picked up yet.
    enum FillBucket implements DispenseAction {
        INSTANCE;

        @Override
        public DispenseResult execute(final DispenseSource source, final ItemStack stack) {
            if (!FidorialServer.isInitialized() || !stack.id().equals(ItemKeys.BUCKET)) {
                return DispenseResult.failure();
            }
            final BlockPosition front = source.front();
            final BlockData state = ownedStateAt(source, front);
            if (state == null) {
                return DispenseResult.failure();
            }
            final FluidType fluid = FluidType.byBlockKey(state.key());
            if (fluid == null || state.getOrDefault(BlockProperties.LEVEL_0_15, 0) != 0) {
                return DispenseResult.failure();
            }
            final FidorialServer server = FidorialServer.getInstance();
            if (!server.worlds().blockEdits().set(source.world(), front, BlockState.defaultOf(BlockTypeKeys.AIR), true)) {
                return DispenseResult.failure();
            }
            BlockEffects.sound(source.world(), front,
                    fluid == FluidType.LAVA ? SoundEventKeys.ITEM_BUCKET_FILL_LAVA : SoundEventKeys.ITEM_BUCKET_FILL, 1.0f, 1.0f);
            BlockEffects.gameEvent(source.world(), GameEventKeys.FLUID_PICKUP, front);
            return consumeWithRemainder(source, stack,
                    ItemStack.of(fluid == FluidType.LAVA ? ItemKeys.LAVA_BUCKET : ItemKeys.WATER_BUCKET));
        }
    }

    /// `minecraft:empty_bucket`: pours the water or the lava of a bucket out in front of the
    /// block, a source where there is air or the same fluid flowing, as a player does; the bucket is
    /// left empty. Does not apply to anything else: fish, axolotls and powder snow are not poured
    /// yet.
    enum EmptyBucket implements DispenseAction {
        INSTANCE;

        @Override
        public DispenseResult execute(final DispenseSource source, final ItemStack stack) {
            final FluidType fluid = stack.id().equals(ItemKeys.WATER_BUCKET) ? FluidType.WATER
                    : stack.id().equals(ItemKeys.LAVA_BUCKET) ? FluidType.LAVA
                    : null;
            if (fluid == null || !FidorialServer.isInitialized()) {
                return DispenseResult.failure();
            }
            final BlockPosition front = source.front();
            final BlockData state = ownedStateAt(source, front);
            final boolean room = state != null && (state.isAir()
                    || (state.key().equals(fluid.blockKey()) && state.getOrDefault(BlockProperties.LEVEL_0_15, 0) != 0));
            final FidorialServer server = FidorialServer.getInstance();
            if (!room || !server.worlds().blockEdits().set(source.world(), front, BlockState.defaultOf(fluid.blockKey()), true)) {
                return DispenseResult.failure();
            }
            BlockEffects.sound(source.world(), front,
                    fluid == FluidType.LAVA ? SoundEventKeys.ITEM_BUCKET_EMPTY_LAVA : SoundEventKeys.ITEM_BUCKET_EMPTY, 1.0f, 1.0f);
            BlockEffects.gameEvent(source.world(), GameEventKeys.FLUID_PLACE, front);
            return consumeWithRemainder(source, stack, ItemStack.of(ItemKeys.BUCKET));
        }
    }

    /// An action of a type the server does not know or simulate yet: it never applies.
    ///
    /// @param type the type of the action
    record Unsupported(TypedKey<DispenseBehaviorType> type) implements DispenseAction {

        @Override
        public DispenseResult execute(final DispenseSource source, final ItemStack stack) {
            return DispenseResult.failure();
        }
    }
}
