package fr.fidorial.entity.variant;

import com.google.common.base.Preconditions;
import fr.fidorial.annotation.MinecraftData;
import net.kyori.adventure.key.Key;

/**
 * A pig variant: its model, and the textures of adult and baby pigs.
 *
 * @param model       the model of the pig
 * @param assetId     the texture of an adult pig
 * @param babyAssetId the texture of a baby pig
 * @since 0.1.0
 */
@MinecraftData
public record PigVariantDefinition(Model model, Key assetId, Key babyAssetId) {

    public PigVariantDefinition {
        Preconditions.checkArgument(model != null, "The model of a pig variant must not be null");
        Preconditions.checkArgument(assetId != null, "The asset ID of a pig variant must not be null");
        Preconditions.checkArgument(babyAssetId != null, "The baby asset ID of a pig variant must not be null");
    }

    /**
     * The model a pig is rendered with.
     *
     * @since 0.1.0
     */
    public enum Model {
        NORMAL,
        COLD
    }
}
