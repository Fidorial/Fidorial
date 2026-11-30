package fr.fidorial.world.block.property;

import fr.fidorial.annotation.MinecraftData;

/// The progress of a trial spawner.
///
/// @since 0.1.0
@MinecraftData
public enum TrialSpawnerPhase {
    INACTIVE,
    WAITING_FOR_PLAYERS,
    ACTIVE,
    WAITING_FOR_REWARD_EJECTION,
    EJECTING_REWARD,
    COOLDOWN
}
