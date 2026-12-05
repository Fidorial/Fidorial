package fr.euphyllia.fidorial.server.command.brigadier.argument.primitive;

import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType.StringType;
import fr.euphyllia.fidorial.server.codecs.networking.NetworkCodec;
import fr.euphyllia.fidorial.server.command.brigadier.packet.registry.ArgumentTypeRegistrar;
import fr.euphyllia.fidorial.server.network.serialization.PacketBuffer;
import fr.euphyllia.fidorial.server.registry.data.ArgumentTypeIds;

/**
 * Brigadier's string arguments.
 *
 * <p>Since 26.4-snapshot-9 the protocol has one argument type per kind of string,
 * {@code minecraft:word}, {@code minecraft:quoted_string} and {@code minecraft:greedy_string},
 * none with properties, instead of a single {@code minecraft:string} followed by the kind.</p>
 */
public final class StringArgumentRegistrar
        implements ArgumentTypeRegistrar<StringArgumentType, StringArgumentRegistrar.Spec> {

    // The kind of string is carried by the network id alone, so reading falls back on a quoted string.
    private static final NetworkCodec<PacketBuffer, Spec> CODEC = NetworkCodec.unit(new Spec(StringType.QUOTABLE_PHRASE));

    @Override
    public NetworkCodec<PacketBuffer, Spec> codec() {
        return CODEC;
    }

    @Override
    public int networkId(final Spec spec) {
        return switch (spec.stringType()) {
            case SINGLE_WORD -> ArgumentTypeIds.WORD_ARGUMENT_ID;
            case QUOTABLE_PHRASE -> ArgumentTypeIds.QUOTED_STRING_ARGUMENT_ID;
            case GREEDY_PHRASE -> ArgumentTypeIds.GREEDY_STRING_ARGUMENT_ID;
        };
    }

    @Override
    public Spec access(final StringArgumentType argument) {
        return new Spec(argument.getType());
    }

    public record Spec(StringType stringType) implements ArgumentTypeRegistrar.Spec<StringArgumentType> {
        @Override
        public StringArgumentType instantiate() {
            return switch (stringType) {
                case SINGLE_WORD -> StringArgumentType.word();
                case QUOTABLE_PHRASE -> StringArgumentType.string();
                case GREEDY_PHRASE -> StringArgumentType.greedyString();
            };
        }
    }
}
