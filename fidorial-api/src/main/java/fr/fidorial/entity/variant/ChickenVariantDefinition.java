package fr.fidorial.entity.variant;

import com.google.common.base.Preconditions;
import fr.fidorial.annotation.MinecraftData;
import net.kyori.adventure.key.Key;

/**
 * A chicken variant: its model, and the textures of adult and baby chickens.
 *
 * @param model       the model of the chicken
 * @param assetId     the texture of an adult chicken
 * @param babyAssetId the texture of a baby chicken
 * @since 0.1.0
 */
@MinecraftData
public record ChickenVariantDefinition(Model model, Key assetId, Key babyAssetId) {

    public ChickenVariantDefinition {
        Preconditions.checkArgument(model != null, "The model of a chicken variant must not be null");
        Preconditions.checkArgument(assetId != null, "The asset ID of a chicken variant must not be null");
        Preconditions.checkArgument(babyAssetId != null, "The baby asset ID of a chicken variant must not be null");
    }

    /**
     * The model a chicken is rendered with.
     *
     * @since 0.1.0
     */
    public enum Model {
        NORMAL,
        COLD
    }
}
