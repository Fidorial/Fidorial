package fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.play;

import fr.euphyllia.fidorial.server.codecs.networking.CommonNetworkCodecs.PrimitiveCodecs;
import fr.euphyllia.fidorial.server.codecs.networking.CommonNetworkCodecs.TextCodecs;
import fr.euphyllia.fidorial.server.codecs.networking.NetworkEncoder;
import fr.euphyllia.fidorial.server.network.protocol.catalog.PlayClientboundPackets;
import fr.euphyllia.fidorial.server.network.protocol.packet.ClientboundPacket;
import fr.euphyllia.fidorial.server.network.serialization.CodecAwarePacketBuffer;
import fr.euphyllia.fidorial.server.network.serialization.PacketBuffer;
import net.kyori.adventure.bossbar.BossBar;
import net.kyori.adventure.key.Key;
import net.kyori.adventure.text.Component;

import java.util.UUID;
import java.util.function.Function;

public sealed interface ClientboundBossEventPacket extends ClientboundPacket<ClientboundBossEventPacket> {

    NetworkEncoder<PacketBuffer, BossBar.Color> COLOR = PrimitiveCodecs.enumByOrdinal(BossBar.Color.class);
    NetworkEncoder<PacketBuffer, BossBar.Overlay> OVERLAY = PrimitiveCodecs.enumByOrdinal(BossBar.Overlay.class);

    /**
     * The id, then the operation's own encoder, which starts with the operation id.
     */
    @SuppressWarnings("ClassInitializationDeadlock") // the subtypes' codecs are only read when writing, not on init
    NetworkEncoder<CodecAwarePacketBuffer, ClientboundBossEventPacket> CODEC = NetworkEncoder
            .field(PrimitiveCodecs.UUID, ClientboundBossEventPacket::id)
            .then(NetworkEncoder.dispatch((final ClientboundBossEventPacket packet) -> switch (packet) {
                case final Add _ -> Add.CODEC;
                case final Remove _ -> Remove.CODEC;
                case final UpdateProgress _ -> UpdateProgress.CODEC;
                case final UpdateName _ -> UpdateName.CODEC;
                case final UpdateStyle _ -> UpdateStyle.CODEC;
                case final UpdateProperties _ -> UpdateProperties.CODEC;
            }), Function.identity());

    UUID id();

    @Override
    default Key name() {
        return PlayClientboundPackets.BOSS_EVENT;
    }

    @Override
    default NetworkEncoder<CodecAwarePacketBuffer, ClientboundBossEventPacket> codec() {
        return CODEC;
    }

    record Add(Component title, float progress, BossBar.Color color, BossBar.Overlay overlay,
               int flags, UUID id) implements ClientboundBossEventPacket {

        static final NetworkEncoder<CodecAwarePacketBuffer, Add> CODEC = NetworkEncoder
                .constant(PrimitiveCodecs.VAR_INT, 0)
                .then(TextCodecs.COMPONENT, Add::title)
                .then(PrimitiveCodecs.FLOAT, Add::progress)
                .then(COLOR, Add::color)
                .then(OVERLAY, Add::overlay)
                .then(PrimitiveCodecs.UNSIGNED_BYTE, Add::flags);
    }

    record Remove(UUID id) implements ClientboundBossEventPacket {

        static final NetworkEncoder<CodecAwarePacketBuffer, Remove> CODEC = NetworkEncoder.constant(PrimitiveCodecs.VAR_INT, 1);
    }

    record UpdateProgress(float progress, UUID id) implements ClientboundBossEventPacket {

        static final NetworkEncoder<CodecAwarePacketBuffer, UpdateProgress> CODEC = NetworkEncoder
                .constant(PrimitiveCodecs.VAR_INT, 2)
                .then(PrimitiveCodecs.FLOAT, UpdateProgress::progress);
    }

    record UpdateName(Component title, UUID id) implements ClientboundBossEventPacket {

        static final NetworkEncoder<CodecAwarePacketBuffer, UpdateName> CODEC = NetworkEncoder
                .constant(PrimitiveCodecs.VAR_INT, 3)
                .then(TextCodecs.COMPONENT, UpdateName::title);
    }

    record UpdateStyle(BossBar.Color color, BossBar.Overlay overlay, UUID id) implements ClientboundBossEventPacket {

        static final NetworkEncoder<CodecAwarePacketBuffer, UpdateStyle> CODEC = NetworkEncoder
                .constant(PrimitiveCodecs.VAR_INT, 4)
                .then(COLOR, UpdateStyle::color)
                .then(OVERLAY, UpdateStyle::overlay);
    }

    record UpdateProperties(int flags, UUID id) implements ClientboundBossEventPacket {

        static final NetworkEncoder<CodecAwarePacketBuffer, UpdateProperties> CODEC = NetworkEncoder
                .constant(PrimitiveCodecs.VAR_INT, 5)
                .then(PrimitiveCodecs.UNSIGNED_BYTE, UpdateProperties::flags);
    }
}
