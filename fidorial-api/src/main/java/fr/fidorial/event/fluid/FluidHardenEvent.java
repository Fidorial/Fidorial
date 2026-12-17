package fr.fidorial.event.fluid;

import fr.fidorial.event.Cancellable;
import fr.fidorial.event.Event;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.world.World;
import fr.fidorial.world.block.BlockData;
import fr.fidorial.world.fluid.FluidState;

/**
 * Fired when a block of water or lava is about to harden into a block: lava touching water from above
 * or from a side, into obsidian for a source and into cobblestone otherwise; lava above soul soil
 * touching blue ice, into basalt; water under falling lava, into stone; water touching blue ice from
 * a side, into brittle ice.
 *
 * <p>A listener may put another block in place of the one the fluid hardens into with
 * {@link #setBlock(BlockData)}, an ore for instance. Cancelled, the fluid stays as it is, and does not
 * flow on before something next to it changes.</p>
 *
 * <p>Fired on the thread of the region owning {@link #position()}.</p>
 *
 * @since 0.1.0
 */
public interface FluidHardenEvent extends Event, Cancellable {

    /**
     * {@return the world of the fluid}
     *
     * @since 0.1.0
     */
    World world();

    /**
     * {@return the block of fluid hardening}
     *
     * @since 0.1.0
     */
    BlockPosition position();

    /**
     * {@return the fluid hardening, as it stands in the block}
     *
     * @since 0.1.0
     */
    FluidState fluid();

    /**
     * {@return the block the fluid hardens into}
     *
     * @since 0.1.0
     */
    BlockData block();

    /**
     * Makes the fluid harden into another block.
     *
     * @param block the block the fluid hardens into instead
     * @since 0.1.0
     */
    void setBlock(BlockData block);
}
