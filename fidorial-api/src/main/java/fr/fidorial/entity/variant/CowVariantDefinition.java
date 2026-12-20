package fr.fidorial.entity.variant;

import com.google.common.base.Preconditions;
import fr.fidorial.annotation.MinecraftData;
import net.kyori.adventure.key.Key;

/**
 * A cow variant: its model, and the textures of adult and baby cows.
 *
 * @param model       the model of the cow
 * @param assetId     the texture of an adult cow
 * @param babyAssetId the texture of a baby cow
 * @since 0.1.0
 */
@MinecraftData
public record CowVariantDefinition(Model model, Key assetId, Key babyAssetId) {

    public CowVariantDefinition {
        Preconditions.checkArgument(model != null, "The model of a cow variant must not be null");
        Preconditions.checkArgument(assetId != null, "The asset ID of a cow variant must not be null");
        Preconditions.checkArgument(babyAssetId != null, "The baby asset ID of a cow variant must not be null");
    }

    /**
     * The model a cow is rendered with.
     *
     * @since 0.1.0
     */
    public enum Model {
        NORMAL,
        COLD,
        WARM
    }
}
