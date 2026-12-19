package fr.fidorial.entity.variant;

import com.google.common.base.Preconditions;
import fr.fidorial.annotation.MinecraftData;
import net.kyori.adventure.key.Key;

/**
 * A zombie nautilus variant: its model and texture.
 *
 * @param model   the model of the zombie nautilus
 * @param assetId the texture of the zombie nautilus
 * @since 0.1.0
 */
@MinecraftData
public record ZombieNautilusVariantDefinition(Model model, Key assetId) {

    public ZombieNautilusVariantDefinition {
        Preconditions.checkArgument(model != null, "The model of a zombie nautilus variant must not be null");
        Preconditions.checkArgument(assetId != null, "The asset ID of a zombie nautilus variant must not be null");
    }

    /**
     * The model a zombie nautilus is rendered with.
     *
     * @since 0.1.0
     */
    public enum Model {
        NORMAL,
        WARM
    }
}
