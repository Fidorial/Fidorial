package fr.euphyllia.fidorial.server.world;

import fr.euphyllia.fidorial.server.FidorialServer;
import fr.euphyllia.fidorial.server.combat.DamageSourceFactoryImpl;
import fr.euphyllia.fidorial.server.entity.AbstractEntity;
import fr.euphyllia.fidorial.server.entity.AbstractLivingEntity;
import fr.euphyllia.fidorial.server.entity.ai.BlockView;
import fr.euphyllia.fidorial.server.entity.item.ServerExperienceOrb;
import fr.euphyllia.fidorial.server.entity.item.ServerItemEntity;
import fr.euphyllia.fidorial.server.entity.mob.AbstractMob;
import fr.euphyllia.fidorial.server.entity.mob.AbstractMovingMob;
import fr.euphyllia.fidorial.server.entity.player.ServerPlayer;
import fr.euphyllia.fidorial.server.events.entity.EntityExplodeEventImpl;
import fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.play.ClientboundExplodePacket;
import fr.euphyllia.fidorial.server.network.protocol.packet.util.LocationPositionData;
import fr.euphyllia.fidorial.server.world.block.BlockMining;
import fr.euphyllia.fidorial.server.world.block.InfestedBlocks;
import fr.euphyllia.fidorial.server.world.chunk.BlockState;
import fr.euphyllia.fidorial.server.world.farming.Harvests;
import fr.euphyllia.fidorial.server.world.fluid.FluidBlockCodec;
import fr.fidorial.combat.DamageSource;
import fr.fidorial.entity.GameMode;
import fr.fidorial.event.entity.EntityExplodeEvent;
import fr.fidorial.item.ItemDefaults;
import fr.fidorial.item.ItemStack;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.math.Location;
import fr.fidorial.math.Position;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.registry.data.GameRule;
import fr.fidorial.registry.keys.AttributeKeys;
import fr.fidorial.registry.keys.BlockTypeKeys;
import fr.fidorial.registry.keys.DamageTypeKeys;
import fr.fidorial.registry.keys.GameEventKeys;
import fr.fidorial.registry.keys.GameRuleKeys;
import fr.fidorial.registry.keys.ParticleTypeKeys;
import fr.fidorial.sound.SoundEvents;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ThreadLocalRandom;

/**
 * Source used: <a href="https://minecraft.wiki/w/Explosion">Explosion Wiki</a>
 */
public final class Explosion {

    private static final float STEP = 0.3f;
    private static final float AIR_ATTENUATION = 0.22500001f;
    private static final float EMITTER_PARTICLE_MIN_POWER = 2.0f;

    /**
     * The most items the drops of an explosion are gathered into a stack of.
     */
    private static final int MAX_DROPS_PER_STACK = 16;

    /**
     * How far the players who see and hear an explosion stand from it, in blocks.
     */
    private static final double PACKET_RANGE = 64.0;

    /**
     * How well water and lava stand an explosion, whatever block holds them.
     */
    private static final float FLUID_BLAST_RESISTANCE = 100f;

    /**
     * The bits of blocks the client throws around an explosion.
     */
    private static final List<ClientboundExplodePacket.BlockParticleAlternative> BLOCK_PARTICLES = List.of(
            new ClientboundExplodePacket.BlockParticleAlternative(ParticleTypeKeys.POOF, 0.5f, 1.0f, 1),
            new ClientboundExplodePacket.BlockParticleAlternative(ParticleTypeKeys.SMOKE, 1.0f, 1.0f, 1));

    private static final double SNEAKING_PLAYER_HEIGHT = 1.5;

    private Explosion() {
    }

    public static void explode(final ServerWorld world, final Location center, final float power, final AbstractEntity source) {
        explode(world, center, power, source, breaksBlocks(world, source));
    }

    /**
     * Blows up a point, breaking the blocks around or not whatever the game rules say. The blocks it
     * breaks are those the listeners of the {@link EntityExplodeEvent} leave it.
     */
    public static void explode(final ServerWorld world, final Location center, final float power,
                               final AbstractEntity source, final boolean breaksBlocks) {
        final FidorialServer server = FidorialServer.getInstance();
        server.debug().gameEvents().emit(world, GameEventKeys.EXPLODE, center);
        final Reach reach = collectExplodedBlocks(world, center, power);
        damageEntities(server, world, center, power, source, breaksBlocks);
        if (breaksBlocks) {
            final List<BlockPosition> toDestroy = server.events()
                    .post(new EntityExplodeEventImpl(source, center, power, reach.blocks())).blocks();
            destroyBlocks(server, world, toDestroy, dropDecay(world, source, power));
        }
        final boolean emitterParticle = power >= EMITTER_PARTICLE_MIN_POWER && breaksBlocks;
        server.players().connections().broadcastNear(world, center.x(), center.y(), center.z(), PACKET_RANGE,
                new ClientboundExplodePacket(
                        LocationPositionData.vec3(center),
                        power,
                        reach.positions(),
                        emitterParticle ? ParticleTypeKeys.EXPLOSION_EMITTER : ParticleTypeKeys.EXPLOSION,
                        SoundEvents.ENTITY_GENERIC_EXPLODE,
                        BLOCK_PARTICLES), null);
    }

    /**
     * What the rays of an explosion reach.
     *
     * @param blocks    the blocks they reach, air left out, in a random order
     * @param positions how many positions they reach, air included, which the client throws bits of
     *                  blocks around for
     */
    private record Reach(List<BlockPosition> blocks, int positions) {
    }

    private static boolean breaksBlocks(final ServerWorld world, final AbstractEntity source) {
        return !(source instanceof AbstractMob) || world.gameRuleValues().getBoolean(GameRuleKeys.MOB_GRIEFING);
    }

    /**
     * {@return the power the drops of the blocks an explosion breaks decay with, {@code 0} when the
     * game rules keep them whole}: those of a mob, or else of TNT, the entity that explodes besides
     */
    private static float dropDecay(final ServerWorld world, final AbstractEntity source, final float power) {
        final TypedKey<GameRule> rule = source instanceof AbstractMob
                ? GameRuleKeys.MOB_EXPLOSION_DROP_DECAY
                : GameRuleKeys.TNT_EXPLOSION_DROP_DECAY;
        return world.gameRuleValues().getBoolean(rule) ? power : 0.0f;
    }

    /**
     * Breaks the blocks, which drop their loot, gathered into stacks of at most
     * {@value #MAX_DROPS_PER_STACK} items, each dropped where the first of its items came from.
     *
     * @param dropDecay the power their drops decay with, {@code 0} for none
     */
    private static void destroyBlocks(final FidorialServer server, final ServerWorld world, final List<BlockPosition> toDestroy,
                                      final float dropDecay) {
        final List<Drop> drops = new ArrayList<>();
        for (final BlockPosition pos : toDestroy) {
            final BlockState state = BlockView.blockAt(world, pos.blockX(), pos.blockY(), pos.blockZ());
            if (state == null || state.isAir()) {
                continue;
            }
            final List<ItemStack> loot = Harvests.rollDrops(world, pos, dropDecay);
            if (server.worlds().blockEdits().set(world, pos, BlockState.defaultOf(BlockTypeKeys.AIR), true)) {
                // an infested block lets its silverfish out whatever happens to its drops
                InfestedBlocks.afterBreak(world, pos, state, ItemStack.EMPTY);
                for (final ItemStack stack : loot) {
                    gather(drops, stack, pos);
                }
            }
        }
        for (final Drop drop : drops) {
            Harvests.dropAll(world, drop.position(), List.of(drop.stack()));
        }
    }

    /**
     * Adds a stack to those an explosion drops: onto the stacks of the same item that have room, the
     * rest as a new stack dropped at {@code position}.
     */
    private static void gather(final List<Drop> drops, final ItemStack stack, final BlockPosition position) {
        ItemStack rest = stack;
        for (int index = 0; index < drops.size() && !rest.isEmpty(); index++) {
            final Drop drop = drops.get(index);
            if (!drop.stack().isSimilar(rest)) {
                continue;
            }
            final int room = Math.min(ItemDefaults.maxStackSize(drop.stack().id(), drop.stack()), MAX_DROPS_PER_STACK)
                    - drop.stack().count();
            final int moved = Math.min(room, rest.count());
            if (moved > 0) {
                drops.set(index, new Drop(drop.position(), drop.stack().withCount(drop.stack().count() + moved)));
                rest = rest.count() == moved ? ItemStack.EMPTY : rest.withCount(rest.count() - moved);
            }
        }
        if (!rest.isEmpty()) {
            drops.add(new Drop(position, rest));
        }
    }

    /**
     * A stack an explosion drops, and where.
     */
    private record Drop(BlockPosition position, ItemStack stack) {
    }

    /**
     * Casts the rays of an explosion: each loses strength with every step and with the blast
     * resistance of what it goes through, the strongest of a block and of the fluid it holds, and
     * reaches every position it still has strength at. A ray stops out of the world, or at a chunk
     * that is not loaded.
     */
    private static Reach collectExplodedBlocks(final ServerWorld world, final Location center, final float power) {
        final Set<BlockPosition> reached = new HashSet<>();
        final Set<BlockPosition> blocks = new HashSet<>();
        final var random = ThreadLocalRandom.current();
        final double ox = center.x();
        final double oy = center.y();
        final double oz = center.z();
        final int minY = world.minY();
        final int maxY = minY + world.height();

        for (int j = 0; j < 16; j++) {
            for (int k = 0; k < 16; k++) {
                for (int l = 0; l < 16; l++) {
                    if (j != 0 && j != 15 && k != 0 && k != 15 && l != 0 && l != 15) {
                        continue;
                    }
                    double dx = j / 15.0 * 2.0 - 1.0;
                    double dy = k / 15.0 * 2.0 - 1.0;
                    double dz = l / 15.0 * 2.0 - 1.0;
                    final double norm = Math.sqrt(dx * dx + dy * dy + dz * dz);
                    dx /= norm;
                    dy /= norm;
                    dz /= norm;

                    float intensity = power * (0.7f + random.nextFloat() * 0.6f);
                    double px = ox, py = oy, pz = oz;

                    for (; intensity > 0.0f; intensity -= AIR_ATTENUATION) {
                        final int bx = (int) Math.floor(px);
                        final int by = (int) Math.floor(py);
                        final int bz = (int) Math.floor(pz);
                        if (by < minY || by >= maxY) {
                            break;
                        }
                        final BlockState state = BlockView.blockAt(world, bx, by, bz);
                        if (state == null) {
                            break;
                        }
                        final boolean fluid = !FluidBlockCodec.fromBlock(state).isEmpty();
                        if (!state.isAir() || fluid) {
                            final float resistance = BlockMining.resistance(state.name());
                            intensity -= ((fluid ? Math.max(resistance, FLUID_BLAST_RESISTANCE) : resistance) + 0.3f) * 0.3f;
                        }
                        if (intensity > 0.0f) {
                            final BlockPosition position = Position.block(bx, by, bz);
                            reached.add(position);
                            if (!state.isAir()) {
                                blocks.add(position);
                            }
                        }
                        px += dx * STEP;
                        py += dy * STEP;
                        pz += dz * STEP;
                    }
                }
            }
        }
        final List<BlockPosition> shuffled = new ArrayList<>(blocks);
        Collections.shuffle(shuffled, random);
        return new Reach(shuffled, reached.size());
    }

    /**
     * Hurts and pushes away the entities around an explosion, the closer and the less shielded by
     * blocks the more: living entities are hurt, an experience orb loses health and vanishes once
     * it has none, and anything that moves is pushed. An item on the ground is neither hurt nor
     * pushed by an explosion kept from breaking blocks while {@code mob_griefing} is off.
     */
    private static void damageEntities(
            final FidorialServer server,
            final ServerWorld world,
            final Location center,
            final float power,
            final AbstractEntity source,
            final boolean breaksBlocks
    ) {
        final double range = power * 2.0;
        final double rangeSq = range * range;
        final double cx = center.x();
        final double cy = center.y();
        final double cz = center.z();
        final boolean affectsItems = breaksBlocks || world.gameRuleValues().getBoolean(GameRuleKeys.MOB_GRIEFING);

        final List<AbstractEntity> affected = new ArrayList<>();
        world.entityManager().forEachNear(center.chunk(), range, affected::add);
        final DamageSource damageSource = damageSource(source, center);

        for (final AbstractEntity entity : affected) {
            if (entity == source || entity.isRemoved() || (entity instanceof ServerItemEntity && !affectsItems)) {
                continue;
            }
            final Location pos = entity.location();

            final double fx = pos.x() - cx;
            final double fy = pos.y() - cy;
            final double fz = pos.z() - cz;
            final double feetDistSq = fx * fx + fy * fy + fz * fz;
            if (feetDistSq > rangeSq) {
                continue;
            }
            final double feetDist = Math.sqrt(feetDistSq);
            final double exposure = getExposure(world, center, entity);
            final double impact = (1.0 - feetDist / range) * exposure;
            final float damage = (float) ((impact * impact + impact) / 2.0 * 7.0 * range + 1.0);

            final double eye = eyeHeight(entity);
            final double ex = pos.x() - cx;
            final double ey = pos.y() + eye - cy;
            final double ez = pos.z() - cz;
            final double eyeDist = Math.sqrt(ex * ex + ey * ey + ez * ez);
            double knockX = 0.0, knockY = 0.0, knockZ = 0.0;
            if (eyeDist > 1.0E-4) {
                knockX = ex / eyeDist * impact;
                knockY = ey / eyeDist * impact;
                knockZ = ez / eyeDist * impact;
            }

            switch (entity) {
                case final AbstractLivingEntity living -> server.entities().combat().damage(living, damageSource, damage);
                case final ServerExperienceOrb orb -> orb.hurt(damage);
                default -> {
                    // an item, a projectile: nothing to hurt
                }
            }
            pushAway(server, entity, knockX, knockY, knockZ);
        }
    }

    /**
     * Pushes an entity away from an explosion, a living one less if it resists the blast; a
     * spectator and a creative player who flies are not pushed.
     */
    private static void pushAway(final FidorialServer server, final AbstractEntity entity, final double x, final double y,
                                 final double z) {
        if (entity instanceof final ServerPlayer player
                && (player.gameMode() == GameMode.SPECTATOR || (player.gameMode() == GameMode.CREATIVE && player.isFlying()))) {
            return;
        }
        final double kept = entity instanceof final AbstractLivingEntity living
                ? 1.0 - Math.clamp(living.attributeValue(AttributeKeys.EXPLOSION_KNOCKBACK_RESISTANCE), 0.0, 1.0)
                : 1.0;
        server.entities().combat().addVelocity(entity, x * kept, y * kept, z * kept);
    }

    /**
     * {@return what the victims of an explosion are hurt by}: an explosion with an attacker when a
     * living entity set it off, a plain one otherwise
     */
    private static DamageSource damageSource(final AbstractEntity source, final Location center) {
        return source instanceof final AbstractLivingEntity living
                ? DamageSourceFactoryImpl.INSTANCE.of(DamageTypeKeys.PLAYER_EXPLOSION, living, source).withPosition(center)
                : DamageSourceFactoryImpl.INSTANCE.of(DamageTypeKeys.EXPLOSION, null, source).withPosition(center);
    }

    private static float getExposure(final ServerWorld world, final Location center, final AbstractEntity entity) {
        final double[] box = boundingBox(entity);
        final double width = box[3] - box[0];
        final double height = box[4] - box[1];

        final double stepX = 1.0 / (width * 2.0 + 1.0);
        final double stepY = 1.0 / (height * 2.0 + 1.0);
        final double stepZ = stepX;
        if (stepX <= 0.0 || stepY <= 0.0) {
            return 0.0f;
        }
        final double offX = (1.0 - Math.floor(1.0 / stepX) * stepX) / 2.0;
        final double offZ = (1.0 - Math.floor(1.0 / stepZ) * stepZ) / 2.0;

        int clear = 0, total = 0;
        for (double fx = 0.0; fx <= 1.0; fx += stepX) {
            for (double fy = 0.0; fy <= 1.0; fy += stepY) {
                for (double fz = 0.0; fz <= 1.0; fz += stepZ) {
                    final double sx = lerp(fx, box[0], box[3]) + offX;
                    final double sy = lerp(fy, box[1], box[4]);
                    final double sz = lerp(fz, box[2], box[5]) + offZ;
                    if (!BlockView.hitsCollision(world, sx, sy, sz, center.x(), center.y(), center.z())) {
                        clear++;
                    }
                    total++;
                }
            }
        }
        return total == 0 ? 0.0f : (float) clear / total;
    }

    private static double eyeHeight(final AbstractEntity entity) {
        final double eyes = AbstractMovingMob.eyeHeightOf(entity);
        if (eyes > 0.0) {
            return eyes;
        }
        final double[] box = boundingBox(entity);
        return (box[4] - box[1]) * 0.85;
    }

    private static double[] boundingBox(final AbstractEntity entity) {
        double width = 0.6;
        double height = 1.8;
        if (entity instanceof final AbstractMovingMob mob) {
            width = mob.width();
            height = mob.height();
        } else if (entity instanceof final ServerPlayer player && player.isSneaking()) {
            height = SNEAKING_PLAYER_HEIGHT;
        } else if (!(entity instanceof ServerPlayer)) {
            width = entity.type().width();
            height = entity.type().height();
        }
        final Location loc = entity.location();
        final double half = width / 2.0;
        return new double[]{loc.x() - half, loc.y(), loc.z() - half, loc.x() + half, loc.y() + height, loc.z() + half};
    }

    private static double lerp(final double t, final double a, final double b) {
        return a + (b - a) * t;
    }
}
