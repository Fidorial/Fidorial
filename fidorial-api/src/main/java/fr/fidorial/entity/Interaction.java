package fr.fidorial.entity;

import fr.fidorial.event.player.PlayerAttackEntityEvent;
import fr.fidorial.event.player.PlayerInteractEntityEvent;
import fr.fidorial.math.Location;
import fr.fidorial.world.World;

/**
 * An invisible box players can click ({@code minecraft:interaction}), standing on its location. A
 * right click fires {@link PlayerInteractEntityEvent}, a left click {@link PlayerAttackEntityEvent}
 * with no damage: nothing else happens to it. It is saved with its chunk.
 *
 * <p>Like every entity, change it from the region thread owning its chunk.</p>
 *
 * @see World#spawnInteraction(Location, float, float)
 * @since 0.1.0
 */
public interface Interaction extends Entity {

    /**
     * {@return the width of the box, in blocks}
     *
     * @since 0.1.0
     */
    float width();

    /**
     * {@return the height of the box, in blocks}
     *
     * @since 0.1.0
     */
    float height();

    /**
     * Resizes the box.
     *
     * @param width  the width, in blocks, not negative
     * @param height the height, in blocks, not negative
     * @throws IllegalArgumentException if a size is negative
     * @since 0.1.0
     */
    void setSize(float width, float height);
}
