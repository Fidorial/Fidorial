package fr.fidorial.event.farming;

import fr.fidorial.event.Cancellable;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.world.block.BlockData;
import fr.fidorial.world.farming.FarmingWorld;

/// Fired when a plant is about to grow: a crop reaching its next stage, a cane growing one block
/// taller, a stem bearing a fruit. [#position()] is the plant growing, and [#block()]
/// its state before it grows.
///
/// Changing [the grown state][#setGrown(BlockData)] changes what the plant turns into.
/// Cancelling the event leaves the plant as it is; it tries again on a later random tick, or the
/// next time it is fertilized.
///
/// @see FarmingWorld#grow(BlockPosition, BlockPosition, BlockData, boolean)
/// @since 0.1.0
public interface PlantGrowEvent extends FarmingEvent, Cancellable {

    /// {@return where the grown state is about to be written}: [#position()] for a plant
    /// growing in place, another block for a plant growing taller or bearing a fruit
    ///
    /// @since 0.1.0
    BlockPosition target();

    /// {@return the state about to be written at [#target()]}
    ///
    /// @since 0.1.0
    BlockData grown();

    /// Sets the state written at [#target()] once the event is over, in place of the one the
    /// plant chose.
    ///
    /// @param grown the state to write
    /// @since 0.1.0
    void setGrown(BlockData grown);

    /// {@return `true` if a fertilizer causes the growth, `false` if the plant grows on
    /// its own}
    ///
    /// @since 0.1.0
    boolean fertilized();
}
