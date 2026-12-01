package fr.euphyllia.fidorial.server.registry.data.worldgen;

import fr.fidorial.annotation.MinecraftData;
import net.kyori.adventure.key.Keyed;
import org.jetbrains.annotations.ApiStatus;

/**
 * Marker type for entries in the {@code minecraft:worldgen/block_state_provider_type} registry.
 *
 * <p>This interface is used as the generic type for typed registry keys.</p>
 *
 * <p>Calling {@link net.kyori.adventure.key.Keyed#key()} returns the entry's registry key.</p>
 */
@MinecraftData
@ApiStatus.NonExtendable
public interface BlockStateProviderType extends Keyed {
}
