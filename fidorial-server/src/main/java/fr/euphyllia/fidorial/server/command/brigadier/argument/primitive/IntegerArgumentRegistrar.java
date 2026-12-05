package fr.euphyllia.fidorial.server.command.brigadier.argument.primitive;

import com.mojang.brigadier.arguments.IntegerArgumentType;
import fr.euphyllia.fidorial.server.codecs.networking.NetworkCodec;
import fr.euphyllia.fidorial.server.command.brigadier.packet.registry.ArgumentTypeRegistrar;
import fr.euphyllia.fidorial.server.command.brigadier.packet.registry.BoundedNumberCodecs;
import fr.euphyllia.fidorial.server.network.serialization.PacketBuffer;

public final class IntegerArgumentRegistrar
        implements ArgumentTypeRegistrar<IntegerArgumentType, IntegerArgumentRegistrar.Spec> {

    private static final NetworkCodec<PacketBuffer, Spec> CODEC = BoundedNumberCodecs.ints(Spec::min, Spec::max, Spec::new);

    @Override
    public NetworkCodec<PacketBuffer, Spec> codec() {
        return CODEC;
    }

    @Override
    public Spec access(final IntegerArgumentType argument) {
        return new Spec(argument.getMinimum(), argument.getMaximum());
    }

    public record Spec(int min, int max) implements ArgumentTypeRegistrar.Spec<IntegerArgumentType> {
        @Override
        public IntegerArgumentType instantiate() {
            return IntegerArgumentType.integer(min, max);
        }
    }
}
