package fr.euphyllia.fidorial.server.entity.mob.monster.zombie;

import fr.euphyllia.fidorial.server.entity.AbstractLivingEntity;
import fr.euphyllia.fidorial.server.entity.EntityTypes;
import fr.euphyllia.fidorial.server.world.ServerWorld;
import fr.fidorial.entity.mob.monster.Husk;
import fr.fidorial.math.Location;
import fr.fidorial.registry.Reference;
import fr.fidorial.registry.keys.MobEffectKeys;
import fr.fidorial.registry.keys.SoundEventKeys;
import fr.fidorial.sound.SoundEventDefinition;

import java.util.Optional;

/**
 * The husk, the zombie of the deserts: the sun does not burn it, its bare hands leave its target
 * hungry, and water or powder snow turns it into a zombie. It spawns under the open sky.
 */
public final class HuskEntity extends ZombieEntity implements Husk {

    public static final float MAX_HEALTH = 20f;

    private static final double BABY_EYE_HEIGHT = 0.825;
    private static final int HUNGER_TICKS_PER_DIFFICULTY = 140;

    public HuskEntity(final int entityId, final Location location) {
        this(entityId, location, true);
    }

    /**
     * @param spawned {@code true} for a husk that spawns, with the random traits of a zombie that does
     */
    public HuskEntity(final int entityId, final Location location, final boolean spawned) {
        super(entityId, EntityTypes.HUSK, location, spawned);
    }

    /**
     * {@return {@code true} if husks may spawn on a block}: on solid ground in the dark, under the
     * open sky
     */
    public static boolean canSpawn(final ServerWorld world, final int x, final int y, final int z) {
        return checkSurfaceMonsterSpawnRules(world, x, y, z);
    }

    @Override
    public double eyeHeight() {
        return isBaby() ? BABY_EYE_HEIGHT : super.eyeHeight();
    }

    /**
     * A husk that hits with its bare hands leaves its target hungry: 7 seconds for each whole point
     * of the difficulty where it stands.
     */
    @Override
    protected void onAttackLanded(final AbstractLivingEntity target) {
        final int duration = HUNGER_TICKS_PER_DIFFICULTY * (int) localDifficulty().effective();
        if (duration <= 0 || target.isDead()) {
            return;
        }
        target.addEffect(server().registries().effects().builder(MobEffectKeys.HUNGER).duration(duration).build());
    }

    @Override
    protected Optional<Reference<SoundEventDefinition>> ambientSound() {
        return Optional.of(SoundEventKeys.ENTITY_HUSK_AMBIENT);
    }

    @Override
    protected Optional<Reference<SoundEventDefinition>> hurtSound() {
        return Optional.of(SoundEventKeys.ENTITY_HUSK_HURT);
    }
    @Override
    protected Optional<Reference<SoundEventDefinition>> deathSound() {
        return Optional.of(SoundEventKeys.ENTITY_HUSK_DEATH);
    }

    @Override
    protected Reference<SoundEventDefinition> stepSound() {
        return SoundEventKeys.ENTITY_HUSK_STEP;
    }

    @Override
    protected ZombieEntity drownedForm(final int entityId, final Location location) {
        return new ZombieEntity(entityId, location, false);
    }

    @Override
    protected Reference<SoundEventDefinition> drownedSound() {
        return SoundEventKeys.ENTITY_HUSK_CONVERTED_TO_ZOMBIE;
    }

    @Override
    protected ZombieEntity frozenForm(final int entityId, final Location location) {
        return new ZombieEntity(entityId, location, false);
    }

    @Override
    protected Reference<SoundEventDefinition> frozenSound() {
        return SoundEventKeys.ENTITY_HUSK_CONVERTED_TO_ZOMBIE;
    }
}
