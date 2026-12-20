package fr.fidorial.event.connection;

import fr.fidorial.event.Event;
import fr.fidorial.event.player.PlayerQuitEvent;
import fr.fidorial.network.Connection;

/// Called once a connection that came to log in has closed, whether or not the client made it into the game.
///
/// Players who were in the game get a [PlayerQuitEvent] first, and are saved before this event.
/// Status requests do not fire this event. The attributes of the connection can still be read; it is
/// posted on the network thread, or on the thread saving the player who was in the game.
///
/// @since 0.1.0
public interface ConnectionCloseEvent extends Event {

    /// {@return the connection that closed}
    ///
    /// @since 0.1.0
    Connection connection();
}
