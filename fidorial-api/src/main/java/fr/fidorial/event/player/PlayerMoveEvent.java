package fr.fidorial.event.player;

import fr.fidorial.event.Cancellable;
import fr.fidorial.math.Location;

/// Fired when a player moves or turns, before the new position is applied.
///
/// Cancelling the event teleports the player back to [#from()].
///
/// @since 0.1.0
public interface PlayerMoveEvent extends PlayerEvent, Cancellable {

    /// {@return the location before the move}
    ///
    /// @since 0.1.0
    Location from();

    /// {@return the location the player is moving to}
    ///
    /// @since 0.1.0
    Location to();
}
