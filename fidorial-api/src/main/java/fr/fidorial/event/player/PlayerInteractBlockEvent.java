package fr.fidorial.event.player;

import fr.fidorial.event.Cancellable;
import fr.fidorial.event.block.BlockPlaceEvent;
import fr.fidorial.inventory.EquipmentSlotGroup;
import fr.fidorial.item.ItemStack;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.world.BlockFace;
import fr.fidorial.world.World;
import fr.fidorial.world.block.BlockData;

/**
 * Fired when a player right-clicks a block, before anything comes of it: the block being used (a door
 * opening, a lever flipping, a container opening...), the item in hand being used on it (a hoe
 * tilling, bone meal growing a plant...) or a block being placed against it.
 *
 * <p>Cancelled, none of this happens: the block stays as it is and the client of the player is given
 * back what it may have taken out of the hand, expecting a block to be placed. A {@link
 * BlockPlaceEvent} still follows a click that goes on to place a block.</p>
 *
 * <p>The client tries its main hand first, then its off hand when the main hand did nothing: one
 * click may fire this event once for each hand. Fired on the thread of the player, which owns the
 * block. Not fired for a spectator, nor for a block outside the border of the world, which takes no
 * click.</p>
 *
 * @since 0.1.0
 */
public interface PlayerInteractBlockEvent extends PlayerEvent, Cancellable {

    /**
     * {@return the world of the block, that of the player}
     *
     * @since 0.1.0
     */
    World world();

    /**
     * {@return the position of the block clicked}
     *
     * @since 0.1.0
     */
    BlockPosition position();

    /**
     * {@return the state of the block clicked}
     *
     * @since 0.1.0
     */
    BlockData block();

    /**
     * {@return the face of the block clicked}
     *
     * @since 0.1.0
     */
    BlockFace face();

    /**
     * {@return the hand clicking, {@link EquipmentSlotGroup#MAIN_HAND} or {@link EquipmentSlotGroup#OFF_HAND}}
     *
     * @since 0.1.0
     */
    EquipmentSlotGroup hand();

    /**
     * {@return what the hand clicking holds, {@link ItemStack#EMPTY} when nothing}
     *
     * @since 0.1.0
     */
    ItemStack item();
}
