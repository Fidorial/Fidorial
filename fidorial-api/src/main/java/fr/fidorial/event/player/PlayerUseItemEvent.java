package fr.fidorial.event.player;

import fr.fidorial.event.Cancellable;
import fr.fidorial.inventory.EquipmentSlotGroup;
import fr.fidorial.item.ItemStack;

/// Fired when a player uses what they hold without aiming at a block.
///
/// @since 0.1.0
public interface PlayerUseItemEvent extends PlayerEvent, Cancellable {

    /// {@return the hand used, [EquipmentSlotGroup#MAIN_HAND] or [EquipmentSlotGroup#OFF_HAND]}
    ///
    /// @since 0.1.0
    EquipmentSlotGroup hand();

    /// {@return what the hand holds, [ItemStack#EMPTY] when nothing}
    ///
    /// @since 0.1.0
    ItemStack item();
}
