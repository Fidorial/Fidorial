package fr.euphyllia.fidorial.server.network.protocol.packet.serverbound.play;

import fr.euphyllia.fidorial.server.codecs.networking.CommonNetworkCodecs.StringLikeCodecs;
import fr.euphyllia.fidorial.server.codecs.networking.NetworkDecoder;
import fr.euphyllia.fidorial.server.codecs.networking.RegistryNetworkCodecs;
import fr.euphyllia.fidorial.server.network.protocol.packet.listener.PlayPacketListener;
import fr.euphyllia.fidorial.server.network.serialization.CodecAwarePacketBuffer;
import fr.fidorial.protocol.PacketListener;
import fr.fidorial.protocol.ServerboundPacket;
import fr.fidorial.registry.RegistryKey;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.registry.data.GameRule;

import java.util.List;

/**
 * The game rules a player changes in the game rules screen. Since 26.4.1 each rule is sent by its network id in the
 * {@code minecraft:game_rule} registry, an id the server does not know failing the packet as in vanilla, and the
 * packet holds at most 256 rules with values of at most 64 characters.
 *
 * @param entries the rules and their new values, as typed
 */
public record ServerboundSetGameRulePacket(List<Entry> entries) implements ServerboundPacket {

    private static final int MAX_ENTRIES = 256;
    private static final int MAX_VALUE_LENGTH = 64;

    public static final NetworkDecoder<CodecAwarePacketBuffer, ServerboundSetGameRulePacket> DECODER = NetworkDecoder.composite(
            Entry.DECODER.listOf(CodecAwarePacketBuffer::readVarInt, MAX_ENTRIES),
            ServerboundSetGameRulePacket::new);

    public ServerboundSetGameRulePacket {
        entries = List.copyOf(entries);
    }

    @Override
    public void handle(final PacketListener listener) {
        ((PlayPacketListener) listener).handleSetGameRule(this);
    }

    /**
     * @param rule  the game rule
     * @param value its new value, as typed
     */
    public record Entry(TypedKey<GameRule> rule, String value) {

        public static final NetworkDecoder<CodecAwarePacketBuffer, Entry> DECODER = NetworkDecoder.composite(
                RegistryNetworkCodecs.id(RegistryKey.GAME_RULE),
                StringLikeCodecs.string(MAX_VALUE_LENGTH),
                Entry::new);
    }
}
