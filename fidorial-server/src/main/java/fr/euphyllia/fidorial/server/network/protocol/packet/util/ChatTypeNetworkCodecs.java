package fr.euphyllia.fidorial.server.network.protocol.packet.util;

import com.google.common.base.Preconditions;
import fr.euphyllia.fidorial.server.codecs.networking.CommonNetworkCodecs.PrimitiveCodecs;
import fr.euphyllia.fidorial.server.codecs.networking.CommonNetworkCodecs.TextCodecs;
import fr.euphyllia.fidorial.server.codecs.networking.NetworkEncoder;
import fr.euphyllia.fidorial.server.codecs.networking.RegistryNetworkCodecs;
import fr.euphyllia.fidorial.server.entity.player.ServerPlayer;
import fr.euphyllia.fidorial.server.network.serialization.CodecAwarePacketBuffer;
import fr.fidorial.registry.RegistryKey;
import fr.fidorial.registry.TypedKey;
import net.kyori.adventure.chat.ChatType;
import net.kyori.adventure.key.Key;
import net.kyori.adventure.text.Component;

import java.util.function.Function;

public final class ChatTypeNetworkCodecs {

    private static final NetworkEncoder<CodecAwarePacketBuffer, ChatType> TYPE = RegistryNetworkCodecs
            .keyReference(RegistryKey.CHAT_TYPE)
            .comap(type -> {
                final Key key = type.key();
                Preconditions.checkState(key != null, "Inline chat types are not supported");
                return TypedKey.withRegistry(RegistryKey.CHAT_TYPE, key);
            });

    public static final NetworkEncoder<CodecAwarePacketBuffer, ChatType.Bound> BOUND = NetworkEncoder
            .field(TYPE, ChatType.Bound::type)
            .then(TextCodecs.COMPONENT, ChatType.Bound::name)
            .then(PrimitiveCodecs.prefixedNullable(TextCodecs.COMPONENT), ChatType.Bound::target);

    private ChatTypeNetworkCodecs() {
        throw new UnsupportedOperationException("ChatTypeNetworkCodecs cannot be instantiated.");
    }

    public static <R> NetworkEncoder<CodecAwarePacketBuffer, R> bound(final Function<R, ChatType.Bound> chatType, final Function<R, ServerPlayer> player) {
        return BOUND.comap(value -> prepared(chatType.apply(value), player.apply(value)));
    }

    private static ChatType.Bound prepared(final ChatType.Bound chatType, final ServerPlayer player) {
        final Component target = chatType.target();
        return chatType.type().bind(player.prepareMessageForSend(chatType.name()),
                target == null ? null : player.prepareMessageForSend(target));
    }
}
