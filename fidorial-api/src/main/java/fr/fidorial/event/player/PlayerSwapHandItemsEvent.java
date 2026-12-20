package fr.fidorial.event.player;

import fr.fidorial.event.Cancellable;
import fr.fidorial.item.ItemStack;

/// Fired when a player swaps the items of their two hands.
///
/// @since 0.1.0
public interface PlayerSwapHandItemsEvent extends PlayerEvent, Cancellable {

    /// {@return what the main hand holds before the swap, and the off hand after it}
    ///
    /// @since 0.1.0
    ItemStack mainHand();

    /// {@return what the off hand holds before the swap, and the main hand after it}
    ///
    /// @since 0.1.0
    ItemStack offHand();
}
