package fr.fidorial.world.block.data;

import fr.fidorial.world.block.BlockData;
import fr.fidorial.world.block.BlockProperties.Names;
import fr.fidorial.world.block.BlockTrait;

/// A block state carrying the `snowy` property: whether snow covers the block, like grass and podzol.
///
/// Block states are immutable: `with...` methods return another state and leave this one
/// untouched.
///
/// @since 0.1.0
@BlockTrait(properties = Names.SNOWY)
public interface Snowable extends BlockData {

    /// {@return `true` if the block is covered with snow}
    ///
    /// @since 0.1.0
    default boolean isSnowy() {
        return get(type().flag(Names.SNOWY));
    }

    /// {@return the same block with another `snowy` value}
    ///
    /// @param snowy `true` to cover the block with snow
    /// @since 0.1.0
    default Snowable withSnowy(final boolean snowy) {
        return (Snowable) with(type().flag(Names.SNOWY), snowy);
    }
}
