package fr.euphyllia.fidorial.server.command.brigadier.argument.chat;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import fr.euphyllia.fidorial.server.codecs.networking.NetworkCodec;
import fr.euphyllia.fidorial.server.command.brigadier.argument.util.ExceptionFactory;
import fr.euphyllia.fidorial.server.command.brigadier.packet.registry.ArgumentTypeRegistrar;
import fr.euphyllia.fidorial.server.network.serialization.PacketBuffer;
import net.kyori.adventure.text.format.NamedTextColor;

import java.util.concurrent.CompletableFuture;

public final class NamedColorArgument implements ArgumentType<NamedTextColor> {

    public static final DynamicCommandExceptionType ERROR_INVALID_VALUE = ExceptionFactory.dynamic("argument.color.invalid");

    public static NamedColorArgument namedColor() {
        return new NamedColorArgument();
    }

    @Override
    public NamedTextColor parse(final StringReader reader) throws CommandSyntaxException {
        final String id = reader.readUnquotedString();
        final NamedTextColor result = NamedTextColor.NAMES.value(id);
        if (result == null) {
            throw ERROR_INVALID_VALUE.createWithContext(reader, id);
        }
        return result;
    }

    @Override
    public <S> CompletableFuture<Suggestions> listSuggestions(final CommandContext<S> context, final SuggestionsBuilder builder) {
        for (final NamedTextColor color : NamedTextColor.NAMES.values()) {
            builder.suggest(NamedTextColor.NAMES.key(color));
        }
        return builder.buildFuture();
    }

    public static final class Info implements ArgumentTypeRegistrar<NamedColorArgument, Info.Spec> {

        private static final Spec SPEC = new Spec();
        private static final NetworkCodec<PacketBuffer, Spec> CODEC = NetworkCodec.unit(SPEC);

        @Override
        public NetworkCodec<PacketBuffer, Spec> codec() {
            return CODEC;
        }

        @Override
        public Spec access(final NamedColorArgument argument) {
            return SPEC;
        }

        public record Spec() implements ArgumentTypeRegistrar.Spec<NamedColorArgument> {
            @Override
            public NamedColorArgument instantiate() {
                return NamedColorArgument.namedColor();
            }
        }
    }
}
