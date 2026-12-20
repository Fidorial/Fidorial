package fr.fidorial.entity.variant;

import com.google.common.base.Preconditions;
import fr.fidorial.annotation.MinecraftData;
import fr.fidorial.registry.Reference;
import fr.fidorial.sound.SoundEventDefinition;

import java.util.Optional;

/**
 * A cow sound variant: the sounds a cow makes.
 *
 * @param ambientSound the sound played now and then, empty for none
 * @param hurtSound    the sound played when it is hurt, empty for none
 * @param deathSound   the sound played when it dies, empty for none
 * @param stepSound    the sound played as it walks, empty for none
 * @since 0.1.0
 */
@MinecraftData
public record CowSoundVariantDefinition(
        Optional<Reference<SoundEventDefinition>> ambientSound,
        Optional<Reference<SoundEventDefinition>> hurtSound,
        Optional<Reference<SoundEventDefinition>> deathSound,
        Optional<Reference<SoundEventDefinition>> stepSound
) {

    public CowSoundVariantDefinition {
        Preconditions.checkArgument(ambientSound != null, "The ambient sound of a cow sound variant must not be null");
        Preconditions.checkArgument(hurtSound != null, "The hurt sound of a cow sound variant must not be null");
        Preconditions.checkArgument(deathSound != null, "The death sound of a cow sound variant must not be null");
        Preconditions.checkArgument(stepSound != null, "The step sound of a cow sound variant must not be null");
    }
}
