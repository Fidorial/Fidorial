package fr.fidorial.entity.variant;

import com.google.common.base.Preconditions;
import fr.fidorial.annotation.MinecraftData;
import net.kyori.adventure.key.Key;

/**
 * A frog variant: the texture of the frog.
 *
 * @param assetId the texture of the frog
 * @since 0.1.0
 */
@MinecraftData
public record FrogVariantDefinition(Key assetId) {

    public FrogVariantDefinition {
        Preconditions.checkArgument(assetId != null, "The asset ID of a frog variant must not be null");
    }
}
