package fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.play;

import fr.euphyllia.fidorial.server.codecs.networking.CommonNetworkCodecs.PrimitiveCodecs;
import fr.euphyllia.fidorial.server.codecs.networking.NetworkEncoder;
import fr.euphyllia.fidorial.server.network.protocol.catalog.PlayClientboundPackets;
import fr.euphyllia.fidorial.server.network.protocol.packet.ClientboundPacket;
import fr.euphyllia.fidorial.server.network.serialization.CodecAwarePacketBuffer;
import fr.fidorial.registry.Reference;
import fr.fidorial.sound.SoundEventDefinition;
import net.kyori.adventure.key.Key;
import net.kyori.adventure.sound.Sound;

import java.util.concurrent.ThreadLocalRandom;

public record ClientboundSoundEntityPacket(Reference<SoundEventDefinition> event, Sound.Source source, int entityId, float volume, float pitch, long seed)
        implements ClientboundPacket<ClientboundSoundEntityPacket> {

    public static final NetworkEncoder<CodecAwarePacketBuffer, ClientboundSoundEntityPacket> CODEC = NetworkEncoder
            .field(SoundEventWriter.SOUND_EVENT, ClientboundSoundEntityPacket::event)
            .then(PrimitiveCodecs.VAR_INT, packet -> SoundEventWriter.sourceId(packet.source()))
            .then(PrimitiveCodecs.VAR_INT, ClientboundSoundEntityPacket::entityId)
            .then(PrimitiveCodecs.FLOAT, ClientboundSoundEntityPacket::volume)
            .then(PrimitiveCodecs.FLOAT, ClientboundSoundEntityPacket::pitch)
            .then(PrimitiveCodecs.LONG, ClientboundSoundEntityPacket::seed);

    public ClientboundSoundEntityPacket(final Reference<SoundEventDefinition> event, final Sound.Source source, final int entityId,
                                        final float volume, final float pitch) {
        this(event, source, entityId, volume, pitch, ThreadLocalRandom.current().nextLong());
    }

    public ClientboundSoundEntityPacket(final Sound sound, final int entityId) {
        this(SoundEventWriter.event(sound.name()), sound.source(), entityId, sound.volume(), sound.pitch(), SoundEventWriter.seed(sound));
    }

    @Override
    public Key name() {
        return PlayClientboundPackets.SOUND_ENTITY;
    }

    @Override
    public NetworkEncoder<CodecAwarePacketBuffer, ClientboundSoundEntityPacket> codec() {
        return CODEC;
    }
}
