package fr.fidorial.event.player;

import fr.fidorial.entity.Entity;
import fr.fidorial.event.Cancellable;
import fr.fidorial.inventory.EquipmentSlotGroup;
import fr.fidorial.item.ItemStack;
import fr.fidorial.math.FinePosition;

/**
 * Fired when a player right-clicks an entity within their reach, before anything comes of it: an
 * animal being fed, bred or tamed, a mob taking a name tag or a lead, a villager trading...
 *
 * <p>Cancelled, nothing happens and the client of the player is given its inventory back. Attacking
 * an entity fires {@link PlayerAttackEntityEvent} instead.</p>
 *
 * <p>The client tries its main hand first, then its off hand when the main hand did nothing: one
 * click may fire this event once for each hand. Fired on the thread of the player.</p>
 *
 * @since 0.1.0
 */
public interface PlayerInteractEntityEvent extends PlayerEvent, Cancellable {

    /**
     * {@return the entity clicked}
     *
     * @since 0.1.0
     */
    Entity entity();

    /**
     * {@return where the player clicked on the entity, relative to its position}
     *
     * @since 0.1.0
     */
    FinePosition interactionPoint();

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
