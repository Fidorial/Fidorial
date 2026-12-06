package fr.fidorial.event.portal;

import fr.fidorial.math.Location;
import fr.fidorial.world.portal.PortalFrame;
import org.jspecify.annotations.Nullable;

/**
 * Fired once an entity came out of a portal on the other side, on the thread owning it there.
 * {@link #world()} and {@link #position()} still name the portal it went in through.
 *
 * @since 0.1.0
 */
public interface EntityPortalExitEvent extends EntityPortalEvent {

    /**
     * {@return where the entity stood before it travelled}
     *
     * @since 0.1.0
     */
    Location from();

    /**
     * {@return where the entity came out}
     *
     * @since 0.1.0
     */
    Location to();

    /**
     * {@return the portal the entity was sent out of}, {@code null} when the type of the portal leads
     * to none
     *
     * @since 0.1.0
     */
    @Nullable PortalFrame exit();
}
