package fr.fidorial.event.portal;

import fr.fidorial.event.Event;
import fr.fidorial.world.World;
import fr.fidorial.world.portal.PortalType;

/**
 * An event about a portal: a frame filled or opening, a portal closing, an exit built, or an entity
 * going through one.
 *
 * <p>Subscribing to this interface observes every portal event.</p>
 *
 * @since 0.1.0
 */
public interface PortalEvent extends Event {

    /**
     * {@return the world of the portal}
     *
     * @since 0.1.0
     */
    World world();

    /**
     * {@return the type of the portal}
     *
     * @since 0.1.0
     */
    PortalType type();
}
