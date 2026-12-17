package fr.fidorial.event.fluid;

import fr.fidorial.event.Cancellable;
import fr.fidorial.event.Event;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.world.BlockFace;
import fr.fidorial.world.World;
import fr.fidorial.world.fluid.FluidState;

/**
 * Fired when water or lava is about to flow into a block, down or sideways: before it fills the block,
 * washes away what stood there, waterlogs it, or hardens the water it falls into.
 *
 * <p>Cancelled, the block is left as it is. The fluid tries again the next time it ticks, after a
 * neighbouring block changed for instance. Water about to harden under falling lava then fires a
 * {@link FluidHardenEvent}.</p>
 *
 * <p>Fired on the thread of the region owning {@link #to()}, which may not own {@link #from()}: read
 * nothing at {@code from} from the listener.</p>
 *
 * @since 0.1.0
 */
public interface FluidFlowEvent extends Event, Cancellable {

    /**
     * {@return the world of the fluid}
     *
     * @since 0.1.0
     */
    World world();

    /**
     * {@return the block the fluid flows from}
     *
     * @since 0.1.0
     */
    BlockPosition from();

    /**
     * {@return the block the fluid flows into}
     *
     * @since 0.1.0
     */
    BlockPosition to();

    /**
     * {@return the way the fluid flows, from {@link #from()} to {@link #to()}}: {@link BlockFace#DOWN} or
     * one of the four horizontal faces
     *
     * @since 0.1.0
     */
    BlockFace direction();

    /**
     * {@return the fluid about to be put into {@link #to()}}
     *
     * @since 0.1.0
     */
    FluidState fluid();
}
