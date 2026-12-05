package fr.euphyllia.fidorial.server.command.brigadier.argument.range;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import fr.euphyllia.fidorial.server.codecs.networking.NetworkCodec;
import fr.euphyllia.fidorial.server.command.brigadier.packet.registry.ArgumentTypeRegistrar;
import fr.euphyllia.fidorial.server.network.serialization.PacketBuffer;
import fr.fidorial.command.CommandSource;

import java.util.function.Function;

public interface RangeArgument {

    static RangeArgument.Ints<RangeBounds.Ints> intRange() {
        return intRange(Function.identity());
    }

    static <R> RangeArgument.Ints<R> intRange(final Function<RangeBounds.Ints, R> converter) {
        return new RangeArgument.Ints<>(converter);
    }

    static RangeArgument.Floats<RangeBounds.Doubles> floatRange() {
        return floatRange(Function.identity());
    }

    static <R> RangeArgument.Floats<R> floatRange(final Function<RangeBounds.Doubles, R> converter) {
        return new RangeArgument.Floats<>(converter);
    }

    final class Floats<R> implements ArgumentType<R> {
        private final Function<RangeBounds.Doubles, R> converter;

        public Floats(final Function<RangeBounds.Doubles, R> converter) {
            this.converter = converter;
        }

        public static RangeBounds.Doubles getRange(final CommandContext<CommandSource> context, final String name) {
            return context.getArgument(name, RangeBounds.Doubles.class);
        }

        @Override
        public R parse(final StringReader reader) throws CommandSyntaxException {
            return converter.apply(RangeBounds.Doubles.fromReader(reader));
        }

        public static final class Info implements ArgumentTypeRegistrar<Floats<?>, Info.Spec> {

            private static final Spec SPEC = new Spec();
            private static final NetworkCodec<PacketBuffer, Spec> CODEC = NetworkCodec.unit(SPEC);

            @Override
            public NetworkCodec<PacketBuffer, Spec> codec() {
                return CODEC;
            }

            @Override
            public Spec access(final Floats<?> argument) {
                return SPEC;
            }

            public record Spec() implements ArgumentTypeRegistrar.Spec<Floats<?>> {

                @Override
                public Floats<?> instantiate() {
                    return new Floats<>(Function.identity());
                }
            }
        }
    }

    final class Ints<R> implements ArgumentType<R> {
        private final Function<RangeBounds.Ints, R> converter;

        public Ints(final Function<RangeBounds.Ints, R> converter) {
            this.converter = converter;
        }

        public static RangeBounds.Ints getRange(final CommandContext<CommandSource> context, final String name) {
            return context.getArgument(name, RangeBounds.Ints.class);
        }

        @Override
        public R parse(final StringReader reader) throws CommandSyntaxException {
            return converter.apply(RangeBounds.Ints.fromReader(reader));
        }

        public static final class Info implements ArgumentTypeRegistrar<Ints<?>, Info.Spec> {

            private static final Spec SPEC = new Spec();
            private static final NetworkCodec<PacketBuffer, Spec> CODEC = NetworkCodec.unit(SPEC);

            @Override
            public NetworkCodec<PacketBuffer, Spec> codec() {
                return CODEC;
            }

            @Override
            public Spec access(final Ints<?> argument) {
                return SPEC;
            }

            public record Spec() implements ArgumentTypeRegistrar.Spec<Ints<?>> {

                @Override
                public Ints<?> instantiate() {
                    return new Ints<>(Function.identity());
                }
            }
        }
    }
}
