package fr.euphyllia.fidorial.server.events.portal;

import com.google.common.base.Preconditions;
import fr.fidorial.entity.Entity;
import fr.fidorial.event.portal.EntityPortalExitEvent;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.math.Location;
import fr.fidorial.world.World;
import fr.fidorial.world.portal.PortalFrame;
import fr.fidorial.world.portal.PortalType;
import org.jspecify.annotations.Nullable;

public final class EntityPortalExitEventImpl extends AbstractEntityPortalEvent implements EntityPortalExitEvent {

    private final Location from;
    private final Location to;
    private final @Nullable PortalFrame exit;

    public EntityPortalExitEventImpl(final World world, final Entity entity, final BlockPosition position,
                                     final PortalType type, final Location from, final Location to,
                                     final @Nullable PortalFrame exit) {
        super(world, entity, position, type);
        Preconditions.checkArgument(from != null && to != null, "The locations of an entity portal exit event must not be null");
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
    public @Nullable PortalFrame exit() {
        return exit;
    }
}
