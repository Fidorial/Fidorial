package fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.play;

import fr.euphyllia.fidorial.server.codecs.networking.CommonNetworkCodecs.TextCodecs;
import fr.euphyllia.fidorial.server.codecs.networking.NetworkEncoder;
import fr.euphyllia.fidorial.server.entity.player.ServerPlayer;
import fr.euphyllia.fidorial.server.network.protocol.catalog.PlayClientboundPackets;
import fr.euphyllia.fidorial.server.network.protocol.packet.ClientboundPacket;
import fr.euphyllia.fidorial.server.network.protocol.packet.util.ChatTypeNetworkCodecs;
import fr.euphyllia.fidorial.server.network.serialization.CodecAwarePacketBuffer;
import net.kyori.adventure.chat.ChatType;
import net.kyori.adventure.key.Key;
import net.kyori.adventure.text.Component;

import java.util.function.Function;

public record ClientboundDisguisedChatPacket(Component message, ChatType.Bound chatType,
                                             ServerPlayer player) implements ClientboundPacket<ClientboundDisguisedChatPacket> {

    public static final NetworkEncoder<CodecAwarePacketBuffer, ClientboundDisguisedChatPacket> CODEC = NetworkEncoder
            .field(TextCodecs.COMPONENT, ClientboundDisguisedChatPacket::message)
            .then(ChatTypeNetworkCodecs.bound(ClientboundDisguisedChatPacket::chatType, ClientboundDisguisedChatPacket::player), Function.identity());

    @Override
    public Key name() {
        return PlayClientboundPackets.DISGUISED_CHAT;
    }

    @Override
    public NetworkEncoder<CodecAwarePacketBuffer, ClientboundDisguisedChatPacket> codec() {
        return CODEC;
    }
}
