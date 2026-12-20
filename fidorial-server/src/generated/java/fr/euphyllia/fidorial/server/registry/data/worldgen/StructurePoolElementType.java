package fr.euphyllia.fidorial.server.registry.data.worldgen;

import fr.fidorial.annotation.MinecraftData;
import net.kyori.adventure.key.Keyed;
import org.jetbrains.annotations.ApiStatus;

/// Marker type for entries in the `minecraft:worldgen/structure_pool_element` registry.
///
/// This interface is used as the generic type for typed registry keys.
///
/// Calling [net.kyori.adventure.key.Keyed#key()] returns the entry's registry key.
@MinecraftData
@ApiStatus.NonExtendable
public interface StructurePoolElementType extends Keyed {
}
