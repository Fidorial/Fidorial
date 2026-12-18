package fr.fidorial.event.player;

import fr.fidorial.entity.player.Player;

/**
 * Fired once a window opened on top of the player's inventory is closed, whoever closed it: every
 * window a {@link PlayerOpenInventoryEvent} let open ends with this event, which describes it the
 * same way. The player's own inventory is never closed for good, and fires none.
 *
 * <p>The window is already gone: what the cursor held went back into the player's inventory, or
 * fell at their feet without room, and the player has no other window open. A listener may open
 * another one, unless the player is {@linkplain Reason#DISCONNECT leaving}: none opens for them any
 * more.</p>
 *
 * <p>Fired on the thread of the player, except as they disconnect, where {@link PlayerQuitEvent}
 * follows.</p>
 *
 * @since 0.1.0
 */
public interface PlayerCloseInventoryEvent extends PlayerWindowEvent {

    /**
     * {@return why the window closed}
     *
     * @since 0.1.0
     */
    Reason reason();

    /**
     * Why a window closed.
     *
     * @since 0.1.0
     */
    enum Reason {
        /**
         * The player closed it.
         */
        PLAYER,
        /**
         * A plugin closed it, through {@link Player#closeInventory()}.
         */
        PLUGIN,
        /**
         * Another window opened in its place.
         */
        OPEN_NEW,
        /**
         * The player may no longer use it: the block it was opened on is gone, or out of their
         * reach.
         */
        CANNOT_USE,
        /**
         * The player died.
         */
        DEATH,
        /**
         * The player went to another world, the client starting over with no window open.
         */
        CHANGE_WORLD,
        /**
         * The player is leaving the server, or going back to the configuration phase.
         */
        DISCONNECT
    }
}
