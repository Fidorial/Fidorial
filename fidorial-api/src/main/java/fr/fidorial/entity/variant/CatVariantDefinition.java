package fr.fidorial.entity.variant;

import com.google.common.base.Preconditions;
import fr.fidorial.annotation.MinecraftData;
import net.kyori.adventure.key.Key;

/**
 * A cat variant: the textures of adult cats and kittens.
 *
 * @param assetId     the texture of an adult cat
 * @param babyAssetId the texture of a kitten
 * @since 0.1.0
 */
@MinecraftData
public record CatVariantDefinition(Key assetId, Key babyAssetId) {

    public CatVariantDefinition {
        Preconditions.checkArgument(assetId != null, "The asset ID of a cat variant must not be null");
        Preconditions.checkArgument(babyAssetId != null, "The baby asset ID of a cat variant must not be null");
    }
}
