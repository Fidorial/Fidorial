package fr.fidorial.registry.data;

import fr.fidorial.annotation.MinecraftData;
import net.kyori.adventure.key.Keyed;
import org.jetbrains.annotations.ApiStatus;

/// Marker type for entries in the `minecraft:dispense_behavior_type` registry.
///
/// This interface is used as the generic type for typed registry keys.
///
/// Calling [net.kyori.adventure.key.Keyed#key()] returns the entry's registry key.
@MinecraftData
@ApiStatus.NonExtendable
public interface DispenseBehaviorType extends Keyed {
}
