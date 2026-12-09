package fr.fidorial.event.block;

import fr.fidorial.event.Cancellable;
import fr.fidorial.event.Event;
import fr.fidorial.inventory.DispenserInventory;
import fr.fidorial.item.ItemStack;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.world.World;

/**
 * Fired when a dispenser or a dropper is about to act with an item, once the redstone pulse it got
 * is due: before it throws the item, shoots it, puts it on an entity or into a container.
 *
 * <p>Cancelling it leaves the item in its slot: the block neither clicks nor smokes, and acts again
 * on its next pulse.</p>
 *
 * <p>Fired on the thread of the region owning the block.</p>
 *
 * @since 0.1.0
 */
public interface BlockDispenseEvent extends Event, Cancellable {

    /**
     * {@return the world of the block}
     *
     * @since 0.1.0
     */
    World world();

    /**
     * {@return where the block is}
     *
     * @since 0.1.0
     */
    BlockPosition position();

    /**
     * {@return the slots of the dispenser or the dropper}
     *
     * @since 0.1.0
     */
    DispenserInventory dispenser();

    /**
     * {@return the slot the item is taken from, drawn at random among those holding something}
     *
     * @since 0.1.0
     */
    int slot();

    /**
     * {@return the stack of that slot, as it is before the block acts with one of its items}
     *
     * @since 0.1.0
     */
    ItemStack item();
}
