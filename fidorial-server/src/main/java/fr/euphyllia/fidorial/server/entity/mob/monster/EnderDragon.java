package fr.euphyllia.fidorial.server.entity.mob.monster;

import fr.euphyllia.fidorial.server.entity.Category;
import fr.euphyllia.fidorial.server.entity.EntityTypes;
import fr.euphyllia.fidorial.server.entity.mob.AbstractMob;
import fr.fidorial.math.Location;

import java.util.UUID;

public final class EnderDragon extends AbstractMob implements Category.Monster {

    public static final float MAX_HEALTH = 200f;

    public EnderDragon(final int entityId, final Location location) {
        super(entityId, UUID.randomUUID(), EntityTypes.ENDER_DRAGON, location, MAX_HEALTH);
    }

    @Override
    public boolean isFireImmune() {
        return true;
    }

    /**
     * {@return {@code false}}: the dragon never goes through a portal
     */
    @Override
    public boolean canUsePortal() {
        return false;
    }
}
