package fr.fidorial.world.block.property;

import fr.fidorial.annotation.MinecraftData;

/// The progress of a vault.
///
/// @since 0.1.0
@MinecraftData
public enum VaultPhase {
    INACTIVE,
    ACTIVE,
    UNLOCKING,
    EJECTING
}
