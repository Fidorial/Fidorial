package fr.euphyllia.fidorial.server.events.portal;

import com.google.common.base.Preconditions;
import fr.fidorial.entity.Entity;
import fr.fidorial.event.portal.EntityPortalReadyEvent;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.world.World;
import fr.fidorial.world.portal.PortalType;

public final class EntityPortalReadyEventImpl extends AbstractEntityPortalEvent implements EntityPortalReadyEvent {

    private World destination;
    private boolean canCreateExit;
    private boolean cancelled;

    public EntityPortalReadyEventImpl(final World world, final Entity entity, final BlockPosition position,
                                      final PortalType type, final World destination, final boolean canCreateExit) {
        super(world, entity, position, type);
        Preconditions.checkArgument(destination != null, "The destination of an entity portal ready event must not be null");
        this.destination = destination;
        this.canCreateExit = canCreateExit;
    }

    @Override
    public World destination() {
        return destination;
    }

    @Override
    public void setDestination(final World destination) {
        Preconditions.checkArgument(destination != null, "The destination of an entity portal ready event must not be null");
        this.destination = destination;
    }

    @Override
    public boolean canCreateExit() {
        return canCreateExit;
    }

    @Override
    public void setCanCreateExit(final boolean canCreateExit) {
        this.canCreateExit = canCreateExit;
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
