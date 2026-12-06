package fr.euphyllia.fidorial.server.events.portal;

import com.google.common.base.Preconditions;
import fr.fidorial.entity.Entity;
import fr.fidorial.event.portal.EntityPortalTeleportEvent;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.math.Location;
import fr.fidorial.world.World;
import fr.fidorial.world.portal.PortalFrame;
import fr.fidorial.world.portal.PortalType;
import org.jspecify.annotations.Nullable;

public final class EntityPortalTeleportEventImpl extends AbstractEntityPortalEvent implements EntityPortalTeleportEvent {

    private final Location from;
    private final @Nullable PortalFrame exit;
    private Location to;
    private boolean cancelled;

    public EntityPortalTeleportEventImpl(final World world, final Entity entity, final BlockPosition position,
                                         final PortalType type, final Location from, final Location to,
                                         final @Nullable PortalFrame exit) {
        super(world, entity, position, type);
        Preconditions.checkArgument(from != null, "The origin of an entity portal teleport event must not be null");
        Preconditions.checkArgument(to != null, "The destination of an entity portal teleport event must not be null");
        this.from = from;
        this.to = to;
        this.exit = exit;
    }

    @Override
    public Location from() {
        return from;
    }

    @Override
    public Location to() {
        return to;
    }

    @Override
    public void setTo(final Location to) {
        Preconditions.checkArgument(to != null, "The destination of an entity portal teleport event must not be null");
        this.to = to;
    }

    @Override
    public @Nullable PortalFrame exit() {
        return exit;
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
