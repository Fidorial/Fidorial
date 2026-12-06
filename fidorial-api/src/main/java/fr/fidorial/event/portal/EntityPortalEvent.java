package fr.fidorial.event.portal;

import fr.fidorial.entity.Entity;
import fr.fidorial.math.BlockPosition;

/**
 * An event about an entity going through a portal: stepping into it, waiting in it, travelling
 * through it and coming out on the other side. {@link #world()} is the world of the portal the entity
 * went in through.
 *
 * <p>Posted on the thread owning the entity. Subscribing to this interface observes every event of an
 * entity using a portal.</p>
 *
 * @since 0.1.0
 */
public interface EntityPortalEvent extends PortalEvent {

    /**
     * {@return the entity}
     *
     * @since 0.1.0
     */
    Entity entity();

    /**
     * {@return where the portal block the entity stands in, or last stood in, is}
     *
     * @since 0.1.0
     */
    BlockPosition position();
}
