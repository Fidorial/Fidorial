package fr.fidorial.entity;

import fr.fidorial.item.ItemStack;
import fr.fidorial.math.FinePosition;
import fr.fidorial.math.Location;
import fr.fidorial.world.World;

/**
 * An item shown in the world ({@code minecraft:item_display}): no gravity, no hitbox, nothing can
 * touch or push it. It is saved with its chunk.
 *
 * <p>Like every entity, change it from the region thread owning its chunk.</p>
 *
 * @see World#spawnItemDisplay(Location, ItemStack)
 * @since 0.1.0
 */
public interface ItemDisplay extends Entity {

    /**
     * Which of the display settings of its model an item is shown with.
     *
     * @since 0.1.0
     */
    enum Transform {
        NONE,
        THIRD_PERSON_LEFT_HAND,
        THIRD_PERSON_RIGHT_HAND,
        FIRST_PERSON_LEFT_HAND,
        FIRST_PERSON_RIGHT_HAND,
        HEAD,
        GUI,
        GROUND,
        FIXED
    }

    /**
     * {@return the stack shown}
     *
     * @since 0.1.0
     */
    ItemStack item();

    /**
     * Changes the stack shown.
     *
     * @param item the stack
     * @since 0.1.0
     */
    void setItem(ItemStack item);

    /**
     * {@return how the model is shown}
     *
     * @since 0.1.0
     */
    Transform transform();

    /**
     * Changes how the model is shown.
     *
     * @param transform the display settings of the model to use
     * @since 0.1.0
     */
    void setTransform(Transform transform);

    /**
     * {@return how far the model is moved from the entity, in blocks}
     *
     * @since 0.1.0
     */
    FinePosition translation();

    /**
     * Moves the model away from the entity.
     *
     * @param translation the offset, in blocks
     * @since 0.1.0
     */
    void setTranslation(FinePosition translation);

    /**
     * {@return the factor of the model on each axis}
     *
     * @since 0.1.0
     */
    FinePosition scale();

    /**
     * Resizes the model.
     *
     * @param scale the factor on each axis, {@code 1} being its own size
     * @since 0.1.0
     */
    void setScale(FinePosition scale);
}
