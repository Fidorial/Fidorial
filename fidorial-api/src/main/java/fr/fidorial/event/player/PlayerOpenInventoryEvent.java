package fr.fidorial.event.player;

import fr.fidorial.event.Cancellable;

/**
 * Fired right before a window opens on top of the player's inventory, whatever it shows: a
 * crafting table, a crafter, a chest or a large chest, a barrel, an ender chest, and every window to
 * come.
 *
 * <p>Cancelling the event keeps the window closed, and leaves whatever the player had open as it
 * was.</p>
 *
 * @since 0.1.0
 */
public interface PlayerOpenInventoryEvent extends PlayerWindowEvent, Cancellable {
}
