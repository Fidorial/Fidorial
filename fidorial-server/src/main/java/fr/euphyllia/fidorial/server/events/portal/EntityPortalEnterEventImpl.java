package fr.euphyllia.fidorial.server.events.portal;

import fr.fidorial.entity.Entity;
import fr.fidorial.event.portal.EntityPortalEnterEvent;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.world.World;
import fr.fidorial.world.portal.PortalType;

public final class EntityPortalEnterEventImpl extends AbstractEntityPortalEvent implements EntityPortalEnterEvent {

    private boolean cancelled;

    public EntityPortalEnterEventImpl(final World world, final Entity entity, final BlockPosition position,
                                      final PortalType type) {
        super(world, entity, position, type);
    }

    @Override
    public boolean isCancelled() {
        return cancelled;
    }

    @Override
    public void setCancelled(final boolean cancelled) {
        this.cancelled = cancelled;
    }
}
