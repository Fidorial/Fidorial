package fr.fidorial.event.player;

import fr.fidorial.entity.player.PlayerInput;

/// Fired when a player presses or releases a movement key.
///
/// Fired on the thread of the player.
///
/// @since 0.1.0
public interface PlayerInputEvent extends PlayerEvent {

    /// {@return the keys held before this change}
    ///
    /// @since 0.1.0
    PlayerInput previous();

    /// {@return the keys held now}
    ///
    /// @since 0.1.0
    PlayerInput input();
}
