package fr.fidorial.world.block.data;

import fr.fidorial.world.block.BlockData;
import fr.fidorial.world.block.BlockProperties.Names;
import fr.fidorial.world.block.BlockTrait;

/// A block state carrying the `level` property: the fill level of fluids, cauldrons and similar blocks.
///
/// Block states are immutable: `with...` methods return another state and leave this one
/// untouched.
///
/// @since 0.1.0
@BlockTrait(properties = Names.LEVEL)
public interface Levelled extends BlockData {

    /// {@return the current level, from `0` to [#getMaximumLevel()]}
    ///
    /// @since 0.1.0
    default int getLevel() {
        return get(type().range(Names.LEVEL));
    }

    /// {@return the same block with another `level` value}
    ///
    /// @param level the level
    /// @since 0.1.0
    default Levelled withLevel(final int level) {
        return (Levelled) with(type().range(Names.LEVEL), level);
    }

    /// {@return the highest level of this block}
    ///
    /// @throws IllegalStateException if the block type declares no `level` property
    /// @since 0.1.0
    default int getMaximumLevel() {
        return type().range(Names.LEVEL).max();
    }
}
