package fr.euphyllia.fidorial.server.registry.keys.worldgen;

import fr.euphyllia.fidorial.server.registry.ServerRegistryKey;
import fr.euphyllia.fidorial.server.world.generation.feature.Feature;
import fr.fidorial.annotation.MinecraftData;
import fr.fidorial.registry.TagKey;
import net.kyori.adventure.key.KeyPattern;

/**
 * Keys of the vanilla tags of the {@code minecraft:worldgen/feature} registry.
 */
@MinecraftData
public final class FeatureTagKeys {
    /**
     * Tag {@code #minecraft:can_spawn_from_bone_meal}.
     */
    public static final TagKey<Feature> CAN_SPAWN_FROM_BONE_MEAL = create("can_spawn_from_bone_meal");

    private FeatureTagKeys() {
        throw new UnsupportedOperationException("FeatureTagKeys cannot be instantiated.");
    }

    private static TagKey<Feature> create(@KeyPattern final String value) {
        return TagKey.withRegistry(ServerRegistryKey.FEATURE, value);
    }
}
