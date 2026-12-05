package fr.euphyllia.fidorial.server.command.brigadier.argument.item.component;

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
import fr.fidorial.command.CommandSource;
import fr.fidorial.item.component.SwingAnimation.SwingAnimationType;

import java.util.Locale;
import java.util.concurrent.CompletableFuture;

public final class SwingAnimationTypeArgument implements ArgumentType<SwingAnimationType> {

    private static final DynamicCommandExceptionType ERROR_INVALID_SWING_ANIMATION = ExceptionFactory.dynamic("argument.swing_animation.invalid");

    public static SwingAnimationTypeArgument swingAnimationType() {
        return new SwingAnimationTypeArgument();
    }

    @Override
    public SwingAnimationType parse(final StringReader reader) throws CommandSyntaxException {
        final int start = reader.getCursor();
        final String value = reader.readUnquotedString();
        for (final SwingAnimationType type : SwingAnimationType.values()) {
            if (type.name().equalsIgnoreCase(value)) {
                return type;
            }
        }

        reader.setCursor(start);
        throw ERROR_INVALID_SWING_ANIMATION.createWithContext(reader, value);
    }

    @Override
    public <S> CompletableFuture<Suggestions> listSuggestions(final CommandContext<S> context, final SuggestionsBuilder builder) {
        if (!(context.getSource() instanceof CommandSource)) {
            return Suggestions.empty();
        }
        for (final SwingAnimationType type : SwingAnimationType.values()) {
            builder.suggest(type.name().toLowerCase(Locale.ROOT));
        }
        return builder.buildFuture();
    }

    public static final class Info implements ArgumentTypeRegistrar<SwingAnimationTypeArgument, Info.Spec> {

        private static final Spec SPEC = new Spec();
        private static final NetworkCodec<PacketBuffer, Spec> CODEC = NetworkCodec.unit(SPEC);

        @Override
        public NetworkCodec<PacketBuffer, Spec> codec() {
            return CODEC;
        }

        @Override
        public Spec access(final SwingAnimationTypeArgument argument) {
            return SPEC;
        }

        public record Spec() implements ArgumentTypeRegistrar.Spec<SwingAnimationTypeArgument> {
            @Override
            public SwingAnimationTypeArgument instantiate() {
                return SwingAnimationTypeArgument.swingAnimationType();
            }
        }
    }
}
