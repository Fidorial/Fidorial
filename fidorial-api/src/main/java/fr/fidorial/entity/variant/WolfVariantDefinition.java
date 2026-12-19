package fr.fidorial.entity.variant;

import com.google.common.base.Preconditions;
import fr.fidorial.annotation.MinecraftData;
import net.kyori.adventure.key.Key;

/**
 * A wolf variant: the textures of adult and baby wolves.
 *
 * @param assets     the textures of an adult wolf
 * @param babyAssets the textures of a baby wolf
 * @since 0.1.0
 */
@MinecraftData
public record WolfVariantDefinition(Assets assets, Assets babyAssets) {

    public WolfVariantDefinition {
        Preconditions.checkArgument(assets != null, "The assets of a wolf variant must not be null");
        Preconditions.checkArgument(babyAssets != null, "The baby assets of a wolf variant must not be null");
    }

    /**
     * The textures of a wolf, for each of its moods.
     *
     * @param wild  the texture of a wolf without an owner
     * @param tame  the texture of a tamed wolf
     * @param angry the texture of an angry wolf
     * @since 0.1.0
     */
    public record Assets(
            Key wild,
            Key tame,
            Key angry
    ) {

        public Assets {
            Preconditions.checkArgument(wild != null, "The wild of wolf assets must not be null");
            Preconditions.checkArgument(tame != null, "The tame of wolf assets must not be null");
            Preconditions.checkArgument(angry != null, "The angry of wolf assets must not be null");
        }
    }
}
