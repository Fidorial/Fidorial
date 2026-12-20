package fr.fidorial.event.player;

import fr.fidorial.event.Cancellable;

/// Fired when a player swings their arm with the attack key (left click by default), whether or not
/// something is hit.
///
/// Cancelling the event hides the swing from the other players. Fired on the thread of the
/// player.
///
/// @since 0.1.0
public interface PlayerSwingEvent extends PlayerEvent, Cancellable {


}
