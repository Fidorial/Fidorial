package fr.fidorial.entity.variant;

import com.google.common.base.Preconditions;
import fr.fidorial.annotation.MinecraftData;
import net.kyori.adventure.key.Key;
import net.kyori.adventure.text.Component;
import org.jetbrains.annotations.Range;

import java.util.Optional;

/**
 * A painting variant: its size in blocks, its texture, and the title and author shown for it.
 *
 * @param width   how many blocks wide the painting is, from {@code 1} to {@code 16}
 * @param height  how many blocks high the painting is, from {@code 1} to {@code 16}
 * @param assetId the texture of the painting
 * @param title   the title of the painting, empty for none
 * @param author  the author of the painting, empty for none
 * @since 0.1.0
 */
@MinecraftData
public record PaintingVariantDefinition(
        @Range(from = 1L, to = 16L) int width,
        @Range(from = 1L, to = 16L) int height,
        Key assetId,
        Optional<Component> title,
        Optional<Component> author
) {

    public PaintingVariantDefinition {
        Preconditions.checkArgument(width > 0 && width <= 16, "The width of a painting variant must be between 1 and 16, got %s", width);
        Preconditions.checkArgument(height > 0 && height <= 16, "The height of a painting variant must be between 1 and 16, got %s", height);
        Preconditions.checkArgument(assetId != null, "The asset ID of a painting variant must not be null");
        Preconditions.checkArgument(title != null, "The title of a painting variant must not be null");
        Preconditions.checkArgument(author != null, "The author of a painting variant must not be null");
    }
}
