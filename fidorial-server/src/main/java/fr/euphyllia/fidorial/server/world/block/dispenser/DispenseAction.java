package fr.euphyllia.fidorial.server.world.block.dispenser;

import fr.fidorial.item.ItemStack;

/**
 * One of the actions a {@code minecraft:dispense_behavior} lists, which a dispenser tries in order
 * until one acts or stops the others: drop the item, shoot it, put it on an entity...
 *
 * <p>Each action is a {@code minecraft:dispense_behavior_type}. Runs on the thread of the region
 * owning the dispenser.</p>
 */
public interface DispenseAction {

    /**
     * Acts with the stack of a slot.
     *
     * @param source the dispenser
     * @param stack  the stack of the slot; never changed, what is left of it is returned
     * @return what came of it
     */
    DispenseResult execute(DispenseSource source, ItemStack stack);

    /**
     * Shows that the block acted, or tried to: by default, smoke out of its front face.
     */
    default void playAnimation(final DispenseSource source) {
        source.levelEvent(DispenseSource.SMOKE_EVENT, source.facing().ordinal());
    }

    /**
     * Plays the sound of the block that acted: by default, a click.
     */
    default void playSuccessSound(final DispenseSource source) {
        source.levelEvent(DispenseSource.DISPENSE_SOUND_EVENT, 0);
    }

    /**
     * Plays the sound of the block that could not act: by default, a duller click.
     */
    default void playFailureSound(final DispenseSource source) {
        source.levelEvent(DispenseSource.FAIL_SOUND_EVENT, 0);
    }
}
