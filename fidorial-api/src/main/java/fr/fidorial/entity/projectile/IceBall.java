package fr.fidorial.entity.projectile;

/**
 * A thrown ice ball ({@code minecraft:ice_ball}), thrown by a player, a frostbite or a dispenser.
 *
 * <p>The faster it flies, the harder it hits: the first entity it meets takes damage scaling with
 * its speed, then it shatters, as it does on the first block it meets.</p>
 *
 * @since 0.1.0
 */
public interface IceBall extends Projectile {

    /**
     * {@return the damage the ice ball deals if it hits an entity now, from its current speed}
     *
     * @since 0.1.0
     */
    float damage();
}
