package fr.euphyllia.fidorial.server.entity.mob.monster;

import fr.euphyllia.fidorial.server.entity.Category;
import fr.euphyllia.fidorial.server.entity.EntityTypes;
import fr.euphyllia.fidorial.server.entity.mob.AbstractMob;
import fr.euphyllia.fidorial.server.entity.projectile.ArrowProjectileEntity;
import fr.euphyllia.fidorial.server.entity.projectile.IceBallEntity;
import fr.fidorial.combat.DamageSource;
import fr.fidorial.math.Location;

import java.util.UUID;
import java.util.function.BooleanSupplier;

public final class Wither extends AbstractMob implements Category.Monster {

    public static final float MAX_HEALTH = 300f;

    public Wither(final int entityId, final Location location) {
        super(entityId, UUID.randomUUID(), EntityTypes.WITHER, location, MAX_HEALTH);
    }

    @Override
    public boolean isFireImmune() {
        return true;
    }

    /**
     * {@return {@code false}}: the wither never goes through a portal
     */
    @Override
    public boolean canUsePortal() {
        return false;
    }

    /**
     * {@return {@code true} once this wither is down to half its health or less}: it wears its armor,
     * as the client draws it from the health alone
     */
    public boolean isPowered() {
        return health() <= maxHealth() / 2f;
    }

    /**
     * The armor of a powered wither turns away arrows and tridents, and since 26.4-pre-3 ice balls
     * too: they bounce or shatter without hurting it.
     */
    @Override
    public boolean takeHit(final DamageSource source, final float amount, final double knockback, final BooleanSupplier hurt) {
        if (isPowered() && (source.directEntity() instanceof ArrowProjectileEntity
                || source.directEntity() instanceof IceBallEntity)) {
            return false;
        }
        return hurt.getAsBoolean();
    }
}
