package fr.fidorial.inventory;

/**
 * How a player drags the stack on their cursor across slots.
 *
 * @since 0.1.0
 */
public enum DragType {
    /**
     * With the left button: the stack is split evenly between the slots, what does not divide
     * staying on the cursor.
     */
    EVEN,
    /**
     * With the right button: one item goes into each slot.
     */
    SINGLE,
    /**
     * With the middle button, in creative mode: each slot gets a full stack, the cursor keeping its
     * own.
     */
    CLONE
}
