package fr.euphyllia.fidorial.server.command.brigadier.argument.player;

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
import fr.fidorial.entity.GameMode;

import java.util.Locale;
import java.util.concurrent.CompletableFuture;

public final class GameModeArgument implements ArgumentType<GameMode> {

    private static final DynamicCommandExceptionType ERROR_INVALID = ExceptionFactory.dynamic("argument.gamemode.invalid");

    public static GameModeArgument gameMode() {
        return new GameModeArgument();
    }

    public GameModeArgument() {
    }

    @Override
    public GameMode parse(final StringReader reader) throws CommandSyntaxException {
        final String input = reader.readUnquotedString();

        final GameMode mode = GameMode.byName(input);
        if (mode == null) {
            throw ERROR_INVALID.createWithContext(reader, input);
        }

        return mode;
    }

    @Override
    public <S> CompletableFuture<Suggestions> listSuggestions(final CommandContext<S> context, final SuggestionsBuilder builder) {
        final String remaining = builder.getRemaining().toLowerCase(Locale.ROOT);

        for (final GameMode mode : GameMode.values()) {
            final String name = mode.name().toLowerCase(Locale.ROOT);
            if (name.startsWith(remaining)) {
                builder.suggest(name);
            }
        }

        return builder.buildFuture();
    }

    public static final class Info implements ArgumentTypeRegistrar<GameModeArgument, Info.Spec> {

        private static final Spec SPEC = new Spec();
        private static final NetworkCodec<PacketBuffer, Spec> CODEC = NetworkCodec.unit(SPEC);

        @Override
        public NetworkCodec<PacketBuffer, Spec> codec() {
            return CODEC;
        }

        @Override
        public Spec access(final GameModeArgument argument) {
            return SPEC;
        }

        public record Spec() implements ArgumentTypeRegistrar.Spec<GameModeArgument> {
            @Override
            public GameModeArgument instantiate() {
                return new GameModeArgument();
            }
        }
    }
}
