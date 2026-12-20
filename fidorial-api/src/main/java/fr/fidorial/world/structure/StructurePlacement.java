package fr.fidorial.world.structure;

import com.google.common.base.Preconditions;

/// How a template is placed in a world.
///
/// ```java
/// StructurePlacement placement = StructurePlacement.DEFAULT
///         .withRotation(StructureRotation.CLOCKWISE_90)
///         .withIgnoreAir(true);
/// ```
///
/// @param rotation  the rotation around the origin
/// @param ignoreAir whether the air of the template leaves the blocks of the world where they are, rather than
///                  clearing them
/// @param entities  whether the entities saved with the template come with it
/// @since 0.1.0
public record StructurePlacement(StructureRotation rotation, boolean ignoreAir, boolean entities) {

    /// A template placed as it was saved: not turned, its air clearing the blocks of the world, its entities
    /// with it.
    ///
    /// @since 0.1.0
    public static final StructurePlacement DEFAULT = new StructurePlacement(StructureRotation.NONE, false, true);

    public StructurePlacement {
        Preconditions.checkArgument(rotation != null, "The rotation of a structure placement must not be null");
    }

    /// {@return this placement, turned another way}
    ///
    /// @param rotation the rotation around the origin
    /// @since 0.1.0
    public StructurePlacement withRotation(final StructureRotation rotation) {
        return new StructurePlacement(rotation, ignoreAir, entities);
    }

    /// {@return this placement, its air clearing the blocks of the world or not}
    ///
    /// @param ignoreAir whether the air of the template leaves the blocks of the world where they are
    /// @since 0.1.0
    public StructurePlacement withIgnoreAir(final boolean ignoreAir) {
        return new StructurePlacement(rotation, ignoreAir, entities);
    }

    /// {@return this placement, with the entities of the template or without them}
    ///
    /// @param entities whether the entities saved with the template come with it
    /// @since 0.1.0
    public StructurePlacement withEntities(final boolean entities) {
        return new StructurePlacement(rotation, ignoreAir, entities);
    }
}
