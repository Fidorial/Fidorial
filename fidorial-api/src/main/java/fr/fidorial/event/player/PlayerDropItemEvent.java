package fr.fidorial.event.player;

import fr.fidorial.event.Cancellable;
import fr.fidorial.item.ItemStack;

/// Fired when a player presses the drop key with an item in hand.
///
/// @since 0.1.0
public interface PlayerDropItemEvent extends PlayerEvent, Cancellable {

    /// {@return what the selected hotbar slot holds, [ItemStack#EMPTY] when nothing}
    ///
    /// @since 0.1.0
    ItemStack item();

    /// {@return whether the whole stack is dropped rather than one item}
    ///
    /// @since 0.1.0
    boolean wholeStack();
}
