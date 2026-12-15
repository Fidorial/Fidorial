package fr.euphyllia.fidorial.server.command.brigadier.argument.location;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import fr.euphyllia.fidorial.server.codecs.networking.CommonNetworkCodecs.PrimitiveCodecs;
import fr.euphyllia.fidorial.server.codecs.networking.NetworkCodec;
import fr.euphyllia.fidorial.server.codecs.networking.NetworkRecordCodec;
import fr.euphyllia.fidorial.server.command.brigadier.packet.registry.ArgumentTypeRegistrar;
import fr.euphyllia.fidorial.server.network.serialization.PacketBuffer;
import fr.fidorial.command.argument.resolvers.PositionResolver;
import fr.fidorial.math.Location;

import java.util.concurrent.CompletableFuture;

public final class Vec2Argument implements ArgumentType<PositionResolver> {

    private final boolean centerCorrect;

    public Vec2Argument(final boolean centerCorrect) {
        this.centerCorrect = centerCorrect;
    }

    public static Vec2Argument vec2() {
        return new Vec2Argument(true);
    }

    @Override
    public PositionResolver parse(final StringReader reader) throws CommandSyntaxException {
        if (reader.canRead() && reader.peek() == '^') {
            final LocalColumnCoords coords = LocalColumnCoords.parse(reader);
            return source -> {
                final Location origin = PositionParsing.origin(source);
                final Location moved = coords.resolve(source);
                return origin.with(moved.x(), origin.y(), moved.z());
            };
        }

        final int start = reader.getCursor();
        final FineCoordinate x = FineCoordinate.parse(reader, centerCorrect);
        PositionParsing.separator(reader, start, PositionParsing.INCOMPLETE_2D);
        final FineCoordinate z = FineCoordinate.parse(reader, centerCorrect);

        return source -> {
            final Location origin = PositionParsing.origin(source);
            return origin.with(x.resolve(origin.x()), origin.y(), z.resolve(origin.z()));
        };
    }

    @Override
    public <S> CompletableFuture<Suggestions> listSuggestions(
            final CommandContext<S> context,
            final SuggestionsBuilder builder
    ) {
        return CommonPositionSuggestions.suggest(builder, this, 2);
    }

    public boolean centerCorrect() {
        return centerCorrect;
    }

    public static final class Info implements ArgumentTypeRegistrar<Vec2Argument, Info.Spec> {

        private static final NetworkCodec<PacketBuffer, Spec> CODEC = NetworkRecordCodec.builder()
                .required(Spec::centerCorrect, PrimitiveCodecs.BOOL)
                .build(Spec::new);

        @Override
        public NetworkCodec<PacketBuffer, Spec> codec() {
            return CODEC;
        }

        @Override
        public Spec access(final Vec2Argument argument) {
            return new Spec(argument.centerCorrect());
        }

        public record Spec(boolean centerCorrect) implements ArgumentTypeRegistrar.Spec<Vec2Argument> {
            @Override
            public Vec2Argument instantiate() {
                return new Vec2Argument(centerCorrect);
            }
        }
    }
}
