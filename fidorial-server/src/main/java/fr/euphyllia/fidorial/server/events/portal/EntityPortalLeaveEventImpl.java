package fr.euphyllia.fidorial.server.events.portal;

import fr.fidorial.entity.Entity;
import fr.fidorial.event.portal.EntityPortalLeaveEvent;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.world.World;
import fr.fidorial.world.portal.PortalType;

public final class EntityPortalLeaveEventImpl extends AbstractEntityPortalEvent implements EntityPortalLeaveEvent {

    private final int portalTime;

    public EntityPortalLeaveEventImpl(final World world, final Entity entity, final BlockPosition position,
                                      final PortalType type, final int portalTime) {
        super(world, entity, position, type);
        this.portalTime = portalTime;
    }

    @Override
    public int portalTime() {
        return portalTime;
    }
}
