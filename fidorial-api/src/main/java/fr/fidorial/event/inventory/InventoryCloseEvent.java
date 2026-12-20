package fr.fidorial.event.inventory;

import fr.fidorial.entity.player.Player;
import fr.fidorial.event.player.PlayerQuitEvent;

/// Fired once a window opened on top of the player's inventory is closed, whoever closed it: every
/// window a [InventoryOpenEvent] let open ends with this event, which describes it the
/// same way. The player's own inventory is never closed for good, and fires none.
///
/// The window is already gone: what the cursor held went back into the player's inventory, or
/// fell at their feet without room, and the player has no other window open. A listener may open
/// another one, unless the player is [leaving][Reason#DISCONNECT]: none opens for them any
/// more.
///
/// Fired on the thread of the player. As they disconnect, [PlayerQuitEvent] follows.
///
/// @since 0.1.0
public interface InventoryCloseEvent extends InventoryWindowEvent {

    /// {@return why the window closed}
    ///
    /// @since 0.1.0
    Reason reason();

    /// Why a window closed.
    ///
    /// @since 0.1.0
    enum Reason {
        /// The player closed it.
        PLAYER,
        /// A plugin closed it, through [Player#closeInventory()].
        PLUGIN,
        /// Another window opened in its place.
        OPEN_NEW,
        /// The player may no longer use it: the block it was opened on is gone, or out of their
        /// reach.
        CANNOT_USE,
        /// The player died.
        DEATH,
        /// The player went to another world, the client starting over with no window open.
        CHANGE_WORLD,
        /// The player is leaving the server, or going back to the configuration phase.
        DISCONNECT
    }
}
