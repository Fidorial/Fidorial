package fr.fidorial.entity.variant;

import com.google.common.base.Preconditions;
import fr.fidorial.annotation.MinecraftData;
import fr.fidorial.registry.Reference;
import fr.fidorial.sound.SoundEventDefinition;

import java.util.Optional;

/**
 * A wolf sound variant: the sounds adult and baby wolfs make.
 *
 * @param adultSounds the sounds of an adult wolf
 * @param babySounds  the sounds of a baby wolf
 * @since 0.1.0
 */
@MinecraftData
public record WolfSoundVariantDefinition(Sounds adultSounds, Sounds babySounds) {

    public WolfSoundVariantDefinition {
        Preconditions.checkArgument(adultSounds != null, "The adult sounds of a wolf sound variant must not be null");
        Preconditions.checkArgument(babySounds != null, "The baby sounds of a wolf sound variant must not be null");
    }

    /**
     * The sounds a wolf makes.
     *
     * @param ambientSound the sound played now and then, empty for none
     * @param deathSound   the sound played when it dies, empty for none
     * @param growlSound   the sound played when it growls, empty for none
     * @param hurtSound    the sound played when it is hurt, empty for none
     * @param pantSound    the sound played when it pants, empty for none
     * @param whineSound   the sound played when it whines, empty for none
     * @param stepSound    the sound played as it walks, empty for none
     * @since 0.1.0
     */
    public record Sounds(
            Optional<Reference<SoundEventDefinition>> ambientSound,
            Optional<Reference<SoundEventDefinition>> deathSound,
            Optional<Reference<SoundEventDefinition>> growlSound,
            Optional<Reference<SoundEventDefinition>> hurtSound,
            Optional<Reference<SoundEventDefinition>> pantSound,
            Optional<Reference<SoundEventDefinition>> whineSound,
            Optional<Reference<SoundEventDefinition>> stepSound
    ) {

        public Sounds {
            Preconditions.checkArgument(ambientSound != null, "The ambient sound of wolf sounds must not be null");
            Preconditions.checkArgument(deathSound != null, "The death sound of wolf sounds must not be null");
            Preconditions.checkArgument(growlSound != null, "The growl sound of wolf sounds must not be null");
            Preconditions.checkArgument(hurtSound != null, "The hurt sound of wolf sounds must not be null");
            Preconditions.checkArgument(pantSound != null, "The pant sound of wolf sounds must not be null");
            Preconditions.checkArgument(whineSound != null, "The whine sound of wolf sounds must not be null");
            Preconditions.checkArgument(stepSound != null, "The step sound of wolf sounds must not be null");
        }
    }
}
