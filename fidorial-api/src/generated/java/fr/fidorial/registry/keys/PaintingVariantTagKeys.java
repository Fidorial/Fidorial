package fr.fidorial.registry.keys;

import fr.fidorial.annotation.MinecraftData;
import fr.fidorial.entity.variant.PaintingVariantDefinition;
import fr.fidorial.registry.RegistryKey;
import fr.fidorial.registry.TagKey;
import net.kyori.adventure.key.KeyPattern;

/**
 * Keys of the vanilla tags of the {@code minecraft:painting_variant} registry.
 */
@MinecraftData
public final class PaintingVariantTagKeys {
    /**
     * Tag {@code #minecraft:placeable}.
     */
    public static final TagKey<PaintingVariantDefinition> PLACEABLE = create("placeable");

    private PaintingVariantTagKeys() {
        throw new UnsupportedOperationException("PaintingVariantTagKeys cannot be instantiated.");
    }

    private static TagKey<PaintingVariantDefinition> create(@KeyPattern final String value) {
        return TagKey.withRegistry(RegistryKey.PAINTING_VARIANT, value);
    }
}
