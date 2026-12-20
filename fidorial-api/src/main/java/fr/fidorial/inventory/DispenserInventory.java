package fr.fidorial.inventory;

import fr.fidorial.math.BlockPosition;
import fr.fidorial.world.World;

/// The {@value #SIZE} slots of a dispenser or a dropper, read from and written to its block entity
/// as [BlockInventory] tells.
///
/// When the block gets powered, by a signal reaching it or the block above it, it waits four game
/// ticks, then takes one item out of a slot drawn at random among those holding something, and acts
/// with it as the `minecraft:dispense_behavior` the item names: it throws it out of its front
/// face, shoots it, puts it on an entity... A dropper ignores what the item names: it puts the item
/// into the container it faces, and throws it out when there is none.
///
/// @see World#dispenserAt(BlockPosition)
/// @since 0.1.0
public interface DispenserInventory extends BlockInventory {

    /// The number of slots of a dispenser or a dropper.
    ///
    /// @since 0.1.0
    int SIZE = 9;

    /// {@return `true` for the slots of a dropper, `false` for those of a dispenser}
    ///
    /// @since 0.1.0
    boolean isDropper();
}
