package fr.fidorial.inventory;

/**
 * How a player clicked in a window, as the client tells it.
 *
 * @since 0.1.0
 */
public enum ClickType {
    /**
     * The left button: takes the stack of the slot, puts the cursor down or swaps them; outside the
     * window, throws the cursor out.
     */
    LEFT,
    /**
     * The right button: takes half the stack of the slot or puts one item of the cursor down;
     * outside the window, throws one item of the cursor out.
     */
    RIGHT,
    /**
     * The left button while holding shift: moves the stack of the slot to the other part of the
     * window; outside the window, throws the cursor out as {@link #LEFT} does.
     */
    SHIFT_LEFT,
    /**
     * The right button while holding shift: on a slot, the same as {@link #SHIFT_LEFT}; outside
     * the window, throws one item of the cursor out as {@link #RIGHT} does.
     */
    SHIFT_RIGHT,
    /**
     * A number key over the slot: swaps it with a slot of the hotbar.
     */
    NUMBER_KEY,
    /**
     * The key that swaps hands, over the slot: swaps it with the off hand.
     */
    SWAP_OFFHAND,
    /**
     * The middle button: a player in creative mode takes a full stack of what the slot holds.
     */
    MIDDLE,
    /**
     * The drop key over the slot: throws one of its items out.
     */
    DROP,
    /**
     * The drop key with control over the slot: throws its whole stack out.
     */
    CONTROL_DROP,
    /**
     * A double click: gathers the stacks like the cursor onto it.
     */
    DOUBLE_CLICK
}
