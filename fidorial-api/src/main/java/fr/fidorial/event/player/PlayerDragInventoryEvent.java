package fr.fidorial.event.player;

import fr.fidorial.event.Cancellable;
import fr.fidorial.inventory.DragType;
import fr.fidorial.item.ItemStack;
import org.jetbrains.annotations.Unmodifiable;

import java.util.Map;
import java.util.Set;

/**
 * Fired when a player drags the stack on their cursor across several slots of the window they
 * have open, their own inventory included, as they let go of the button, before anything moves.
 *
 * <p>Cancelled, nothing moves and the client is sent the whole window back, its cursor included.
 * A listener may close the window or open another one, which cancels the drag.</p>
 *
 * <p>A drag over one slot is a {@link PlayerClickInventoryEvent} there. A slot another player
 * filled since the drag went over it is left out, and a drag left with no slot fires nothing.
 * Fired on the thread of the player.</p>
 *
 * @since 0.1.0
 */
public interface PlayerDragInventoryEvent extends PlayerInventoryEvent, Cancellable {

    /**
     * {@return how the player drags}
     *
     * @since 0.1.0
     */
    DragType type();

    /**
     * {@return what each slot the drag covers is about to hold, by slot of the window, counted as
     * {@link PlayerClickInventoryEvent#rawSlot()}, in the order the player went over them}
     *
     * @since 0.1.0
     */
    @Unmodifiable
    Map<Integer, ItemStack> newItems();

    /**
     * {@return the slots of {@link #inventory()} the drag covers, empty when it covers only the
     * player's inventory}
     *
     * @since 0.1.0
     */
    @Unmodifiable
    Set<Integer> inventorySlots();

    /**
     * {@return what the cursor holds before the drag}
     *
     * @since 0.1.0
     */
    ItemStack oldCursor();

    /**
     * {@return what is about to stay on the cursor, {@link ItemStack#EMPTY} when nothing}
     *
     * @since 0.1.0
     */
    ItemStack cursor();
}
