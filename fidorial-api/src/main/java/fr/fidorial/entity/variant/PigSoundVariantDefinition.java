package fr.fidorial.entity.variant;

import com.google.common.base.Preconditions;
import fr.fidorial.annotation.MinecraftData;
import fr.fidorial.registry.Reference;
import fr.fidorial.sound.SoundEventDefinition;

import java.util.Optional;

/**
 * A pig sound variant: the sounds adult and baby pigs make.
 *
 * @param adultSounds the sounds of an adult pig
 * @param babySounds  the sounds of a baby pig
 * @since 0.1.0
 */
@MinecraftData
public record PigSoundVariantDefinition(Sounds adultSounds, Sounds babySounds) {

    public PigSoundVariantDefinition {
        Preconditions.checkArgument(adultSounds != null, "The adult sounds of a pig sound variant must not be null");
        Preconditions.checkArgument(babySounds != null, "The baby sounds of a pig sound variant must not be null");
    }

    /**
     * The sounds a pig makes.
     *
     * @param ambientSound the sound played now and then, empty for none
     * @param hurtSound    the sound played when it is hurt, empty for none
     * @param deathSound   the sound played when it dies, empty for none
     * @param stepSound    the sound played as it walks, empty for none
     * @param eatSound     the sound played when it eats, empty for none
     * @since 0.1.0
     */
    public record Sounds(
            Optional<Reference<SoundEventDefinition>> ambientSound,
            Optional<Reference<SoundEventDefinition>> hurtSound,
            Optional<Reference<SoundEventDefinition>> deathSound,
            Optional<Reference<SoundEventDefinition>> stepSound,
            Optional<Reference<SoundEventDefinition>> eatSound
    ) {

        public Sounds {
            Preconditions.checkArgument(ambientSound != null, "The ambient sound of pig sounds must not be null");
            Preconditions.checkArgument(hurtSound != null, "The hurt sound of pig sounds must not be null");
            Preconditions.checkArgument(deathSound != null, "The death sound of pig sounds must not be null");
            Preconditions.checkArgument(stepSound != null, "The step sound of pig sounds must not be null");
            Preconditions.checkArgument(eatSound != null, "The eat sound of pig sounds must not be null");
        }
    }
}
