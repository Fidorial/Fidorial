package fr.fidorial.entity.variant;

import com.google.common.base.Preconditions;
import fr.fidorial.annotation.MinecraftData;
import fr.fidorial.registry.Reference;
import fr.fidorial.sound.SoundEventDefinition;

import java.util.Optional;

/**
 * A cat sound variant: the sounds adult and baby cats make.
 *
 * @param adultSounds the sounds of an adult cat
 * @param babySounds  the sounds of a baby cat
 * @since 0.1.0
 */
@MinecraftData
public record CatSoundVariantDefinition(Sounds adultSounds, Sounds babySounds) {

    public CatSoundVariantDefinition {
        Preconditions.checkArgument(adultSounds != null, "The adult sounds of a cat sound variant must not be null");
        Preconditions.checkArgument(babySounds != null, "The baby sounds of a cat sound variant must not be null");
    }

    /**
     * The sounds a cat makes.
     *
     * @param ambientSound      the sound played now and then, empty for none
     * @param strayAmbientSound the sound played now and then by a cat without an owner, empty for none
     * @param hissSound         the sound played when it hisses, empty for none
     * @param hurtSound         the sound played when it is hurt, empty for none
     * @param deathSound        the sound played when it dies, empty for none
     * @param eatSound          the sound played when it eats, empty for none
     * @param begForFoodSound   the sound played when it begs for food, empty for none
     * @param purrSound         the sound played when it purrs, empty for none
     * @param purreowSound      the sound played when it purrs while meowing, empty for none
     * @since 0.1.0
     */
    public record Sounds(
            Optional<Reference<SoundEventDefinition>> ambientSound,
            Optional<Reference<SoundEventDefinition>> strayAmbientSound,
            Optional<Reference<SoundEventDefinition>> hissSound,
            Optional<Reference<SoundEventDefinition>> hurtSound,
            Optional<Reference<SoundEventDefinition>> deathSound,
            Optional<Reference<SoundEventDefinition>> eatSound,
            Optional<Reference<SoundEventDefinition>> begForFoodSound,
            Optional<Reference<SoundEventDefinition>> purrSound,
            Optional<Reference<SoundEventDefinition>> purreowSound
    ) {

        public Sounds {
            Preconditions.checkArgument(ambientSound != null, "The ambient sound of cat sounds must not be null");
            Preconditions.checkArgument(strayAmbientSound != null, "The stray ambient sound of cat sounds must not be null");
            Preconditions.checkArgument(hissSound != null, "The hiss sound of cat sounds must not be null");
            Preconditions.checkArgument(hurtSound != null, "The hurt sound of cat sounds must not be null");
            Preconditions.checkArgument(deathSound != null, "The death sound of cat sounds must not be null");
            Preconditions.checkArgument(eatSound != null, "The eat sound of cat sounds must not be null");
            Preconditions.checkArgument(begForFoodSound != null, "The beg for food sound of cat sounds must not be null");
            Preconditions.checkArgument(purrSound != null, "The purr sound of cat sounds must not be null");
            Preconditions.checkArgument(purreowSound != null, "The purreow sound of cat sounds must not be null");
        }
    }
}
