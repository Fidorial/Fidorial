package fr.fidorial.event.player;

import fr.fidorial.event.Cancellable;
import fr.fidorial.inventory.ClickType;
import fr.fidorial.inventory.Container;
import fr.fidorial.inventory.PlayerInventory;
import fr.fidorial.item.ItemStack;

import java.util.Optional;

/// Fired when a player clicks in the window they have open, their own inventory included, on a
/// slot or outside the window, before anything moves.
///
/// Cancelled, nothing moves and the client is sent the whole window back, its cursor included,
/// undoing what it may have shown already. A listener may change the slots before the click goes
/// on, close the window or open another one, which cancels the click.
///
/// A drag over one slot is a click there, [ClickType#LEFT] or [ClickType#RIGHT];
/// over more slots, it fires a [PlayerDragInventoryEvent] instead. Fired on the thread of the
/// player. Not fired for a spectator nor a dead player, who move nothing, nor for a click that does
/// nothing, such as one with a button other than the left and the right ones.
///
/// @since 0.1.0
public interface PlayerClickInventoryEvent extends PlayerInventoryEvent, Cancellable {

    /// The raw slot of a click outside the window.
    ///
    /// @since 0.1.0
    int OUTSIDE = -999;

    /// {@return the slot of the window clicked, counted from the top left corner, the slots of the
    /// player's inventory coming last, or [#OUTSIDE]}
    ///
    /// @since 0.1.0
    int rawSlot();

    /// {@return the inventory the slot clicked belongs to: [#inventory()], or the
    /// [PlayerInventory] of the player; empty outside the window, or for a slot that holds
    /// nothing of its own, such as the result of a crafting grid}
    ///
    /// @since 0.1.0
    Optional<Container> clickedInventory();

    /// {@return the slot clicked in the [inventory it belongs to][#clickedInventory()],
    /// `-1` when it belongs to none}
    ///
    /// @since 0.1.0
    int slot();

    /// {@return how the player clicked}
    ///
    /// @since 0.1.0
    ClickType click();

    /// {@return the slot of the hotbar, from `0` to `8`, of a [ClickType#NUMBER_KEY]
    /// click, `-1` for any other}
    ///
    /// @since 0.1.0
    int hotbarButton();

    /// {@return what the slot clicked showed before the click, [ItemStack#EMPTY] outside the
    /// window}
    ///
    /// @since 0.1.0
    ItemStack currentItem();

    /// {@return what the cursor held before the click}
    ///
    /// @since 0.1.0
    ItemStack cursor();
}
