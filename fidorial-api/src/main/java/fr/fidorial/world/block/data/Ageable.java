package fr.fidorial.world.block.data;

import fr.fidorial.world.block.BlockData;
import fr.fidorial.world.block.BlockProperties.Names;
import fr.fidorial.world.block.BlockTrait;

/// A block state carrying the `age` property: the growth stage of crops and similar blocks.
///
/// Block states are immutable: `with...` methods return another state and leave this one
/// untouched.
///
/// @since 0.1.0
@BlockTrait(properties = Names.AGE)
public interface Ageable extends BlockData {

    /// {@return the current growth stage, from `0` to [#getMaximumAge()]}
    ///
    /// @since 0.1.0
    default int getAge() {
        return get(type().range(Names.AGE));
    }

    /// {@return the same block with another `age` value}
    ///
    /// @param age the growth stage
    /// @since 0.1.0
    default Ageable withAge(final int age) {
        return (Ageable) with(type().range(Names.AGE), age);
    }

    /// {@return the last growth stage of this block}
    ///
    /// @throws IllegalStateException if the block type declares no `age` property
    /// @since 0.1.0
    default int getMaximumAge() {
        return type().range(Names.AGE).max();
    }
}
