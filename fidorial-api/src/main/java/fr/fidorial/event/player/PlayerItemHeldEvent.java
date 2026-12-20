package fr.fidorial.event.player;

import fr.fidorial.event.Cancellable;

/// Fired when a player selects another hotbar slot, with the number keys or the mouse wheel.
///
/// @since 0.1.0
public interface PlayerItemHeldEvent extends PlayerEvent, Cancellable {

    /// {@return the hotbar slot selected before, `0`-`8`}
    ///
    /// @since 0.1.0
    int previousSlot();

    /// {@return the hotbar slot the player selects, `0`-`8`}
    ///
    /// @since 0.1.0
    int newSlot();
}
