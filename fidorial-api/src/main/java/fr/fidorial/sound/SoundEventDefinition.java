package fr.fidorial.sound;

import com.google.common.base.Preconditions;
import fr.fidorial.annotation.MinecraftData;
import net.kyori.adventure.key.Key;
import net.kyori.adventure.sound.Sound;

import java.util.Optional;

/**
 * A sound the server tells clients to play: the client-side sound, and how far it is heard.
 * <p>
 * As a {@link Sound.Type}, it can be played through Adventure, which leaves out its range.
 *
 * @param soundId the client-side sound, as defined by the resource packs
 * @param range   the fixed distance in blocks the sound is heard from, empty for one that depends on its volume
 * @since 0.1.0
 */
@MinecraftData
public record SoundEventDefinition(Key soundId, Optional<Float> range) implements Sound.Type {

    public SoundEventDefinition {
        Preconditions.checkArgument(soundId != null, "The sound ID of a sound event definition must not be null");
        Preconditions.checkArgument(range != null, "The range of a sound event definition must not be null");
    }

    /**
     * {@return the client-side sound to play, the same as {@link #soundId()}}
     */
    @Override
    public Key key() {
        return soundId;
    }
}
