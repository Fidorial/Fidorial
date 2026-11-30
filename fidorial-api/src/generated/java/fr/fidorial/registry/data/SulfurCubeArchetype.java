package fr.fidorial.registry.data;

import fr.fidorial.annotation.MinecraftData;
import net.kyori.adventure.key.Keyed;
import org.jetbrains.annotations.ApiStatus;

/**
 * Marker type for entries in the {@code minecraft:sulfur_cube_archetype} registry.
 *
 * <p>This interface is used as the generic type for typed registry keys.</p>
 *
 * <p>Calling {@link net.kyori.adventure.key.Keyed#key()} returns the entry's registry key.</p>
 */
@MinecraftData
@ApiStatus.NonExtendable
public interface SulfurCubeArchetype extends Keyed {
}
