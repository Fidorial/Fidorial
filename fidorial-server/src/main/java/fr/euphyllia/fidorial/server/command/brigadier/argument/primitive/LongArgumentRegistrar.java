package fr.euphyllia.fidorial.server.command.brigadier.argument.primitive;

import com.mojang.brigadier.arguments.LongArgumentType;
import fr.euphyllia.fidorial.server.codecs.networking.NetworkCodec;
import fr.euphyllia.fidorial.server.command.brigadier.packet.registry.ArgumentTypeRegistrar;
import fr.euphyllia.fidorial.server.command.brigadier.packet.registry.BoundedNumberCodecs;
import fr.euphyllia.fidorial.server.network.serialization.PacketBuffer;

public final class LongArgumentRegistrar
        implements ArgumentTypeRegistrar<LongArgumentType, LongArgumentRegistrar.Spec> {

    private static final NetworkCodec<PacketBuffer, Spec> CODEC = BoundedNumberCodecs.longs(Spec::min, Spec::max, Spec::new);

    @Override
    public NetworkCodec<PacketBuffer, Spec> codec() {
        return CODEC;
    }

    @Override
    public Spec access(final LongArgumentType argument) {
        return new Spec(argument.getMinimum(), argument.getMaximum());
    }

    public record Spec(long min, long max) implements ArgumentTypeRegistrar.Spec<LongArgumentType> {
        @Override
        public LongArgumentType instantiate() {
            return LongArgumentType.longArg(min, max);
        }
    }
}
