package fr.euphyllia.fidorial.server.command.brigadier.argument.primitive;

import com.mojang.brigadier.arguments.DoubleArgumentType;
import fr.euphyllia.fidorial.server.codecs.networking.NetworkCodec;
import fr.euphyllia.fidorial.server.command.brigadier.packet.registry.ArgumentTypeRegistrar;
import fr.euphyllia.fidorial.server.command.brigadier.packet.registry.BoundedNumberCodecs;
import fr.euphyllia.fidorial.server.network.serialization.PacketBuffer;

public final class DoubleArgumentRegistrar
        implements ArgumentTypeRegistrar<DoubleArgumentType, DoubleArgumentRegistrar.Spec> {

    private static final NetworkCodec<PacketBuffer, Spec> CODEC = BoundedNumberCodecs.doubles(Spec::min, Spec::max, Spec::new);

    @Override
    public NetworkCodec<PacketBuffer, Spec> codec() {
        return CODEC;
    }

    @Override
    public Spec access(final DoubleArgumentType argument) {
        return new Spec(argument.getMinimum(), argument.getMaximum());
    }

    public record Spec(double min, double max) implements ArgumentTypeRegistrar.Spec<DoubleArgumentType> {
        @Override
        public DoubleArgumentType instantiate() {
            return DoubleArgumentType.doubleArg(min, max);
        }
    }
}
