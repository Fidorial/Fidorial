package fr.fidorial.event.portal;

import fr.fidorial.entity.player.Player;
import fr.fidorial.event.Cancellable;
import fr.fidorial.event.player.PlayerEvent;
import fr.fidorial.world.portal.PortalEngine;
import fr.fidorial.world.portal.PortalType;

/**
 * Fired when the credits are about to roll for a player: they step into a portal whose type
 * {@linkplain PortalType#rollsCredits rolls them} and have not
 * {@linkplain Player#hasSeenCredits() seen them yet}, or a plugin
 * {@linkplain PortalEngine#rollCredits rolls them}. {@link #entity()} is the player.
 *
 * <p>Cancelling it keeps the credits from rolling: the player goes through the portal as if they had
 * seen them, without being marked as having seen them.</p>
 *
 * @since 0.1.0
 */
public interface PlayerCreditsEvent extends EntityPortalEvent, PlayerEvent, Cancellable {
}
