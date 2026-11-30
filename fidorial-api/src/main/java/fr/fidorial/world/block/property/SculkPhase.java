package fr.fidorial.world.block.property;

import fr.fidorial.annotation.MinecraftData;

/// The activity of a sculk sensor.
///
/// @since 0.1.0
@MinecraftData
public enum SculkPhase {
    INACTIVE,
    ACTIVE,
    COOLDOWN
}
