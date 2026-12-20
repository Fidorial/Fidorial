package fr.fidorial.world.block.data;

import fr.fidorial.world.block.BlockData;
import fr.fidorial.world.block.BlockProperties.Names;
import fr.fidorial.world.block.BlockTrait;

/// A block state carrying the `rotation` property: the sixteen-step orientation of signs, banners and heads.
///
/// Block states are immutable: `with...` methods return another state and leave this one
/// untouched.
///
/// @since 0.1.0
@BlockTrait(properties = Names.ROTATION)
public interface Rotatable extends BlockData {

    /// {@return the rotation, from `0` (south) to `15`, clockwise}
    ///
    /// @since 0.1.0
    default int getRotation() {
        return get(type().range(Names.ROTATION));
    }

    /// {@return the same block with another `rotation` value}
    ///
    /// @param rotation the rotation, from `0` to `15`
    /// @since 0.1.0
    default Rotatable withRotation(final int rotation) {
        return (Rotatable) with(type().range(Names.ROTATION), rotation);
    }
}
