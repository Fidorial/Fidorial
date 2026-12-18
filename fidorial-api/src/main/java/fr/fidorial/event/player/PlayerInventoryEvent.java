package fr.fidorial.event.player;

import fr.fidorial.inventory.BarrelInventory;
import fr.fidorial.inventory.ChestInventory;
import fr.fidorial.inventory.Container;
import fr.fidorial.inventory.DoubleChestInventory;

/**
 * An event about the window a player has open, their own inventory included.
 *
 * @since 0.1.0
 */
public interface PlayerInventoryEvent extends PlayerEvent {

    /**
     * {@return what the window shows above the player's inventory, such as the player's ender chest,
     * the nine slots of a crafter, a {@link ChestInventory}, a {@link DoubleChestInventory} or a
     * {@link BarrelInventory}; the 2x2 crafting grid when the window is the player's own inventory;
     * changes made to it are kept}
     *
     * @since 0.1.0
     */
    Container inventory();
}
