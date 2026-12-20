package fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.play;

import fr.euphyllia.fidorial.server.codecs.networking.CommonNetworkCodecs.PrimitiveCodecs;
import fr.euphyllia.fidorial.server.codecs.networking.NetworkEncoder;
import fr.euphyllia.fidorial.server.network.protocol.catalog.PlayClientboundPackets;
import fr.euphyllia.fidorial.server.network.protocol.packet.ClientboundPacket;
import fr.euphyllia.fidorial.server.network.protocol.packet.util.PositionData;
import fr.euphyllia.fidorial.server.network.serialization.CodecAwarePacketBuffer;
import fr.fidorial.registry.Reference;
import fr.fidorial.sound.SoundEventDefinition;
import net.kyori.adventure.key.Key;
import net.kyori.adventure.sound.Sound;

import java.util.concurrent.ThreadLocalRandom;

public record ClientboundSoundPacket(Reference<SoundEventDefinition> event, Sound.Source source, PositionData.Vec3D location, float volume, float pitch, long seed)
        implements ClientboundPacket<ClientboundSoundPacket> {

    public static final NetworkEncoder<CodecAwarePacketBuffer, ClientboundSoundPacket> CODEC = NetworkEncoder
            .field(SoundEventWriter.SOUND_EVENT, ClientboundSoundPacket::event)
            .then(PrimitiveCodecs.VAR_INT, packet -> SoundEventWriter.sourceId(packet.source()))
            .then(PrimitiveCodecs.INT, packet -> (int) (packet.location().x() * 8.0))
            .then(PrimitiveCodecs.INT, packet -> (int) (packet.location().y() * 8.0))
            .then(PrimitiveCodecs.INT, packet -> (int) (packet.location().z() * 8.0))
            .then(PrimitiveCodecs.FLOAT, ClientboundSoundPacket::volume)
            .then(PrimitiveCodecs.FLOAT, ClientboundSoundPacket::pitch)
            .then(PrimitiveCodecs.LONG, ClientboundSoundPacket::seed);

    public ClientboundSoundPacket(final Reference<SoundEventDefinition> event, final Sound.Source source, final PositionData.Vec3D location,
                                  final float volume, final float pitch) {
        this(event, source, location, volume, pitch, ThreadLocalRandom.current().nextLong());
    }

    public ClientboundSoundPacket(final Sound sound, final PositionData.Vec3D location) {
        this(SoundEventWriter.event(sound.name()), sound.source(), location, sound.volume(), sound.pitch(), SoundEventWriter.seed(sound));
    }

    @Override
    public Key name() {
        return PlayClientboundPackets.SOUND;
    }

    @Override
    public NetworkEncoder<CodecAwarePacketBuffer, ClientboundSoundPacket> codec() {
        return CODEC;
    }
}
