package fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.play;

import fr.euphyllia.fidorial.server.codecs.api.sound.SoundEventCodecs;
import fr.euphyllia.fidorial.server.codecs.networking.NetworkEncoder;
import fr.euphyllia.fidorial.server.codecs.networking.RegistryNetworkCodecs;
import fr.euphyllia.fidorial.server.network.serialization.CodecAwarePacketBuffer;
import fr.fidorial.registry.Reference;
import fr.fidorial.registry.RegistryKey;
import fr.fidorial.sound.SoundEventDefinition;
import net.kyori.adventure.key.Key;
import net.kyori.adventure.sound.Sound;

import java.util.Optional;
import java.util.concurrent.ThreadLocalRandom;

public class SoundEventWriter {

    /// A sound event: a registered one by its network ID, or one defined inline with its range.
    static final NetworkEncoder<CodecAwarePacketBuffer, Reference<SoundEventDefinition>> SOUND_EVENT =
            RegistryNetworkCodecs.referenceEncoder(RegistryKey.SOUND_EVENT, SoundEventCodecs.DEFINITION.network());

    private SoundEventWriter() {
    }

    /// {@return the event an Adventure sound plays}, which only gives its name
    static Reference<SoundEventDefinition> event(final Key name) {
        return Reference.inline(new SoundEventDefinition(name, Optional.empty()));
    }

    /// {@return the event a sound type plays}, keeping its range if it is a definition
    static Reference<SoundEventDefinition> event(final Sound.Type type) {
        return type instanceof final SoundEventDefinition definition ? Reference.inline(definition) : event(type.key());
    }

    static int sourceId(final Sound.Source source) {
        return source.ordinal();
    }

    static long seed(final Sound sound) {
        return sound.seed().orElseGet(() -> ThreadLocalRandom.current().nextLong());
    }
}
