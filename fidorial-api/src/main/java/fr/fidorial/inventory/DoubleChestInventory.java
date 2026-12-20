package fr.fidorial.inventory;

import fr.fidorial.math.BlockPosition;
import fr.fidorial.world.World;

/// A large chest: two chests standing side by side, facing the same way, seen as one container of
/// {@value #SIZE} slots. Slots `0` to `26` are those of the [first][#first()]
/// half, the next ones those of the [second][#second()].
///
/// It holds nothing of its own: reading and writing a slot reads and writes the chest holding
/// it, as [ChestInventory] tells.
///
/// @see ChestInventory#doubleChest()
/// @since 0.1.0
public interface DoubleChestInventory extends Container {

    /// The number of slots of a large chest.
    ///
    /// @since 0.1.0
    int SIZE = ChestInventory.SIZE * 2;

    /// {@return the world of the large chest}
    ///
    /// @since 0.1.0
    default World world() {
        return first().world();
    }

    /// {@return the half holding slots `0` to `26`, the top three rows of the window: the
    /// one on the left of a player facing the front of the large chest, whose state is
    /// `type=right`}
    ///
    /// @since 0.1.0
    ChestInventory first();

    /// {@return the half holding slots `27` to `53`, the bottom three rows of the window:
    /// the one on the right of a player facing the front of the large chest, whose state is
    /// `type=left`}
    ///
    /// @since 0.1.0
    ChestInventory second();

    /// {@return `true` if one of the two halves stands at `position`}
    ///
    /// @param position a block position, in the world of the large chest
    /// @since 0.1.0
    default boolean contains(final BlockPosition position) {
        return first().position().equals(position) || second().position().equals(position);
    }
}
