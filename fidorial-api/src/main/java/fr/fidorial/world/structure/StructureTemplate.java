package fr.fidorial.world.structure;

import net.kyori.adventure.key.Key;
import net.kyori.adventure.key.Keyed;

/// A structure template, read from a datapack `.nbt` file
/// (`data/<namespace>/structure/<path>.nbt`) or from a file of a plugin.
///
/// @since 0.1.0
public interface StructureTemplate extends Keyed {

    /// @return the template identifier
    @Override
    Key key();

    /// {@return the size of the template along X, in blocks}
    ///
    /// @since 0.1.0
    int sizeX();

    /// {@return the size of the template along Y, in blocks}
    ///
    /// @since 0.1.0
    int sizeY();

    /// {@return the size of the template along Z, in blocks}
    ///
    /// @since 0.1.0
    int sizeZ();

    /// @return the number of stored blocks, structure voids excluded
    int blockCount();

    /// @return the number of jigsaw blocks the template exposes
    int jigsawCount();

    /// {@return the number of entities saved with the template}
    ///
    /// @since 0.1.0
    int entityCount();
}
