package fr.fidorial.event.portal;

import fr.fidorial.entity.Entity;
import fr.fidorial.event.Cancellable;

/**
 * Fired when an entity steps into a portal: on the first tick it stands in a portal block after
 * standing in none, unless it still waits its {@linkplain Entity#portalCooldown() portal cooldown},
 * during which portals pay it no heed.
 *
 * <p>Cancelling it keeps the portal from counting this tick; the event is fired again on the next
 * tick the entity stands in the portal.</p>
 *
 * @since 0.1.0
 */
public interface EntityPortalEnterEvent extends EntityPortalEvent, Cancellable {
}
