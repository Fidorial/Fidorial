package fr.euphyllia.fidorial.server.world.block.dispenser;

import com.google.common.base.Preconditions;
import fr.fidorial.item.ItemStack;

/**
 * What came of a {@link DispenseAction}: whether it acted, and whether the next actions of the
 * behaviour may still try.
 */
public sealed interface DispenseResult {

    /**
     * {@return {@code true} if no other action of the behaviour may try after this one}
     */
    boolean stops();

    /**
     * {@return the action acted, and the slot now holds {@code remaining}}
     *
     * @param remaining what is left of the stack, empty once its last item went
     */
    static DispenseResult success(final ItemStack remaining) {
        return new Success(remaining);
    }

    /**
     * {@return the action does not apply: the next one of the behaviour tries}
     */
    static DispenseResult failure() {
        return Failure.INSTANCE;
    }

    /**
     * {@return the action applies but could not act, and no other one may try instead}
     */
    static DispenseResult stoppingFailure() {
        return StoppingFailure.INSTANCE;
    }

    /**
     * The action acted.
     *
     * @param remaining what is left of the stack, empty once its last item went
     */
    record Success(ItemStack remaining) implements DispenseResult {

        public Success {
            Preconditions.checkArgument(remaining != null, "What is left of a dispensed stack must not be null");
        }

        @Override
        public boolean stops() {
            return true;
        }
    }

    /**
     * The action does not apply: the next one of the behaviour tries.
     */
    enum Failure implements DispenseResult {
        INSTANCE;

        @Override
        public boolean stops() {
            return false;
        }
    }

    /**
     * The action applies but could not act, and no other one may try instead.
     */
    enum StoppingFailure implements DispenseResult {
        INSTANCE;

        @Override
        public boolean stops() {
            return true;
        }
    }
}
