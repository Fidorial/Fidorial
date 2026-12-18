package fr.fidorial.event.entity;

import fr.fidorial.entity.Entity;
import fr.fidorial.event.Event;
import fr.fidorial.event.mob.MobExplodeEvent;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.math.Location;

import java.util.List;

/**
 * Fired when an explosion caused by an entity is about to break blocks, once it has worked out
 * which ones it reaches. For a mob, it follows the {@link MobExplodeEvent} deciding whether and how
 * hard the mob blows up; an explosion kept from breaking blocks, such as a creeper's when
 * {@code mob_griefing} is off, does not fire it.
 *
 * <p>{@link #blocks()} may be changed: a position taken out of it keeps its block, one added to it
 * breaks too, and an emptied list breaks nothing. Whatever happens to the blocks, the explosion
 * hurts and pushes the entities around it.</p>
 *
 * <p>Fired on the thread of the region of the explosion.</p>
 *
 * @since 0.1.0
 */
public interface EntityExplodeEvent extends Event {

    /**
     * {@return the entity causing the explosion}
     *
     * @since 0.1.0
     */
    Entity entity();

    /**
     * {@return the centre of the explosion, in its world}
     *
     * @since 0.1.0
     */
    Location center();

    /**
     * {@return the power of the explosion}: {@code 3} for a creeper, twice that for a charged one
     *
     * @since 0.1.0
     */
    float power();

    /**
     * {@return the positions of the blocks about to break, which listeners may take out of it or add
     * to it}
     *
     * @since 0.1.0
     */
    List<BlockPosition> blocks();
}
