package fr.euphyllia.fidorial.server.events.portal;

import com.google.common.base.Preconditions;
import fr.fidorial.entity.Entity;
import fr.fidorial.event.portal.EntityPortalEvent;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.world.World;
import fr.fidorial.world.portal.PortalType;

/**
 * What every event of an entity going through a portal holds: the entity, and the world, the place and
 * the type of the portal block it went in through.
 */
abstract class AbstractEntityPortalEvent implements EntityPortalEvent {

    private final World world;
    private final Entity entity;
    private final BlockPosition position;
    private final PortalType type;

    AbstractEntityPortalEvent(final World world, final Entity entity, final BlockPosition position,
                              final PortalType type) {
        Preconditions.checkArgument(world != null, "The world of an entity portal event must not be null");
        Preconditions.checkArgument(entity != null, "The entity of an entity portal event must not be null");
        Preconditions.checkArgument(position != null, "The portal block of an entity portal event must not be null");
        Preconditions.checkArgument(type != null, "The type of the portal of an entity portal event must not be null");
        this.world = world;
        this.entity = entity;
        this.position = position;
        this.type = type;
    }

    @Override
    public final World world() {
        return world;
    }

    @Override
    public final Entity entity() {
        return entity;
    }

    @Override
    public final BlockPosition position() {
        return position;
    }

    @Override
    public final PortalType type() {
        return type;
    }
}
