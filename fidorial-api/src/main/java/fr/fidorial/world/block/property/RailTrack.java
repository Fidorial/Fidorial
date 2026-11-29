package fr.fidorial.world.block.property;

import fr.fidorial.annotation.MinecraftData;

/// The track a rail lays.
///
/// @since 0.1.0
@MinecraftData
public enum RailTrack {
    NORTH_SOUTH,
    EAST_WEST,
    ASCENDING_EAST,
    ASCENDING_WEST,
    ASCENDING_NORTH,
    ASCENDING_SOUTH,
    SOUTH_EAST,
    SOUTH_WEST,
    NORTH_WEST,
    NORTH_EAST
}
