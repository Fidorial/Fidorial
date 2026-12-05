package fr.euphyllia.fidorial.server.command.brigadier.argument.custom;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.suggestion.SuggestionProvider;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import fr.euphyllia.fidorial.server.codecs.networking.NetworkCodec;
import fr.euphyllia.fidorial.server.command.brigadier.packet.registry.ArgumentTypeRegistrar;
import fr.euphyllia.fidorial.server.network.serialization.PacketBuffer;
import fr.fidorial.command.CommandSource;

import java.util.concurrent.CompletableFuture;

public final class ServerSuggestionsArgumentType<T> implements ArgumentType<T>, ServerSuggestions {

    private final ArgumentType<T> delegate;
    private final SuggestionProvider<CommandSource> suggestions;

    public ServerSuggestionsArgumentType(final ArgumentType<T> delegate) {
        this.delegate = delegate;
        this.suggestions = this::listSuggestions;
    }

    @Override
    public T parse(final StringReader reader) throws CommandSyntaxException {
        return delegate.parse(reader);
    }

    @Override
    public <S> CompletableFuture<Suggestions> listSuggestions(final CommandContext<S> context, final SuggestionsBuilder builder) {
        return delegate.listSuggestions(context, builder);
    }

    @Override
    public SuggestionProvider<CommandSource> suggestionProvider() {
        return suggestions;
    }

    public ArgumentType<T> delegate() {
        return delegate;
    }

    public static final class Info implements ArgumentTypeRegistrar<ServerSuggestionsArgumentType<?>, Info.Spec> {

        private static final Spec SPEC = new Spec();
        private static final NetworkCodec<PacketBuffer, Spec> CODEC = NetworkCodec.unit(SPEC);

        @Override
        public NetworkCodec<PacketBuffer, Spec> codec() {
            return CODEC;
        }

        @Override
        public Spec access(final ServerSuggestionsArgumentType<?> argument) {
            return SPEC;
        }

        public record Spec() implements ArgumentTypeRegistrar.Spec<ServerSuggestionsArgumentType<?>> {

            @Override
            public ServerSuggestionsArgumentType<?> instantiate() {
                throw new UnsupportedOperationException(
                        "ServerSuggestionsArgumentType cannot be reconstructed from network data");
            }
        }
    }
}
