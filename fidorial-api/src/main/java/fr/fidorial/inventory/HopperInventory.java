package fr.fidorial.inventory;

import fr.fidorial.math.BlockPosition;
import fr.fidorial.world.World;
import fr.fidorial.world.block.data.type.Hopper;

/// The {@value #SIZE} slots of a hopper, read from and written to its block entity as
/// [BlockInventory] tells.
///
/// Once its [cooldown][#transferCooldown()] is over, an [enabled][Hopper#isEnabled()] hopper pushes items into the container it faces, then pulls items from the container
/// above it, and waits again the cooldown the configuration of its world gives after either one. With
/// no container above it, it also picks up the items lying in its bowl, and those lying above it unless
/// a full block covers it, without waiting for its cooldown nor starting it.
///
/// @see World#hopperAt(BlockPosition)
/// @since 0.1.0
public interface HopperInventory extends BlockInventory {

    /// The number of slots of a hopper.
    ///
    /// @since 0.1.0
    int SIZE = 5;

    /// {@return the game ticks left before the hopper moves items again, `0` when it is ready}
    ///
    /// A hopper only counts its cooldown down while its region ticks.
    ///
    /// @since 0.1.0
    int transferCooldown();

    /// Makes the hopper wait before moving items again, or lets it move them on its next tick.
    ///
    /// @param ticks the game ticks to wait, `0` to move items on the next tick
    /// @throws IllegalArgumentException if `ticks` is negative
    /// @since 0.1.0
    void setTransferCooldown(int ticks);
}
