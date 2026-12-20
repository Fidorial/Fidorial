package fr.fidorial.event.mob;

import fr.fidorial.entity.mob.MobRegistry;
import fr.fidorial.event.Cancellable;

/**
 * Fired when a mob is about to come into its world, before it does: it is not ticked yet, and a
 * listener may still change it. Fired on the thread owning where it comes.
 *
 * <p>Cancelling it keeps the mob out of the world. A mob coming back with its chunk, or taking the
 * place of another through a {@link MobConvertEvent}, does not fire it.</p>
 *
 * @since 0.1.0
 */
public interface MobSpawnEvent extends MobEvent, Cancellable {

    /**
     * {@return why the mob comes}
     *
     * @since 0.1.0
     */
    Reason reason();

    /**
     * Why a mob comes into its world.
     *
     * @since 0.1.0
     */
    enum Reason {

        /**
         * A plugin, through {@link MobRegistry#spawn}.
         *
         * @since 0.1.0
         */
        PLUGIN,

        /**
         * A command, such as {@code /summon}.
         *
         * @since 0.1.0
         */
        COMMAND,

        /**
         * Two animals bred it; when it is kept out, the parents still wait before breeding again.
         *
         * @since 0.1.0
         */
        BREEDING,

        /**
         * A zombie hurt by an enemy called it to help.
         *
         * @since 0.1.0
         */
        REINFORCEMENT,

        /**
         * It split off a cube that died.
         *
         * @since 0.1.0
         */
        SPLIT,

        /**
         * It came out of an infested block that was broken.
         *
         * @since 0.1.0
         */
        INFESTED_BLOCK
    }
}
