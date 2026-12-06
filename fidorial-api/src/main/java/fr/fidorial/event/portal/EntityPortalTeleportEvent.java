package fr.fidorial.event.portal;

import fr.fidorial.event.Cancellable;
import fr.fidorial.math.Location;
import fr.fidorial.world.portal.PortalFrame;
import org.jspecify.annotations.Nullable;

/**
 * Fired once the exit of an entity travelling through a portal is known, right before the entity is
 * sent there.
 *
 * <p>Changing {@linkplain #setTo(Location) the destination} sends the entity elsewhere, in any world.
 * Cancelling the event keeps the entity where it is; a portal built for it stays.</p>
 *
 * @since 0.1.0
 */
public interface EntityPortalTeleportEvent extends EntityPortalEvent, Cancellable {

    /**
     * {@return where the entity stands}
     *
     * @since 0.1.0
     */
    Location from();

    /**
     * {@return where the entity is about to come out}
     *
     * @since 0.1.0
     */
    Location to();

    /**
     * Sends the entity elsewhere.
     *
     * @param to where the entity comes out, in a loaded world
     * @since 0.1.0
     */
    void setTo(Location to);

    /**
     * {@return the portal the entity comes out of}: one found, or one built for it; {@code null} when
     * the type of the portal leads to none
     *
     * @since 0.1.0
     */
    @Nullable PortalFrame exit();
}
