package fr.euphyllia.fidorial.server.codecs.api.sound;

import com.mojang.serialization.Codec;
import fr.euphyllia.fidorial.server.codecs.ReferenceCodecs;
import fr.euphyllia.fidorial.server.codecs.uniform.UniformCodec;
import fr.euphyllia.fidorial.server.codecs.uniform.UniformRecordCodec;
import fr.fidorial.registry.Reference;
import fr.fidorial.registry.RegistryKey;
import fr.fidorial.sound.SoundEventDefinition;

public final class SoundEventCodecs {

    /// A sound event defined inline: the sound it plays, and the range it is heard at if that is fixed.
    public static final UniformCodec<SoundEventDefinition> DEFINITION = UniformRecordCodec.builder()
            .required("sound_id", SoundEventDefinition::soundId, UniformCodec.KEY)
            .optional("range", SoundEventDefinition::range, UniformCodec.FLOAT)
            .build(SoundEventDefinition::new);

    /// A sound event given by its key, or defined inline.
    public static final Codec<Reference<SoundEventDefinition>> REFERENCE = ReferenceCodecs.reference(RegistryKey.SOUND_EVENT, DEFINITION.data());

    private SoundEventCodecs() {
        throw new UnsupportedOperationException("SoundEventCodecs cannot be instantiated.");
    }
}
