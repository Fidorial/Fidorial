package fr.fidorial.entity.variant;

import com.google.common.base.Preconditions;
import fr.fidorial.annotation.MinecraftData;
import fr.fidorial.registry.Reference;
import fr.fidorial.sound.SoundEventDefinition;

import java.util.Optional;

/**
 * A chicken sound variant: the sounds adult and baby chickens make.
 *
 * @param adultSounds the sounds of an adult chicken
 * @param babySounds  the sounds of a baby chicken
 * @since 0.1.0
 */
@MinecraftData
public record ChickenSoundVariantDefinition(Sounds adultSounds, Sounds babySounds) {

    public ChickenSoundVariantDefinition {
        Preconditions.checkArgument(adultSounds != null, "The adult sounds of a chicken sound variant must not be null");
        Preconditions.checkArgument(babySounds != null, "The baby sounds of a chicken sound variant must not be null");
    }

    /**
     * The sounds a chicken makes.
     *
     * @param ambientSound the sound played now and then, empty for none
     * @param hurtSound    the sound played when it is hurt, empty for none
     * @param deathSound   the sound played when it dies, empty for none
     * @param stepSound    the sound played as it walks, empty for none
     * @since 0.1.0
     */
    public record Sounds(
            Optional<Reference<SoundEventDefinition>> ambientSound,
            Optional<Reference<SoundEventDefinition>> hurtSound,
            Optional<Reference<SoundEventDefinition>> deathSound,
            Optional<Reference<SoundEventDefinition>> stepSound
    ) {

        public Sounds {
            Preconditions.checkArgument(ambientSound != null, "The ambient sound of chicken sounds must not be null");
            Preconditions.checkArgument(hurtSound != null, "The hurt sound of chicken sounds must not be null");
            Preconditions.checkArgument(deathSound != null, "The death sound of chicken sounds must not be null");
            Preconditions.checkArgument(stepSound != null, "The step sound of chicken sounds must not be null");
        }
    }
}
