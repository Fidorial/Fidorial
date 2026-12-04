package fr.euphyllia.fidorial.server.command.brigadier.argument.primitive;

import com.mojang.brigadier.arguments.FloatArgumentType;
import fr.euphyllia.fidorial.server.codecs.networking.NetworkCodec;
import fr.euphyllia.fidorial.server.command.brigadier.packet.registry.ArgumentTypeRegistrar;
import fr.euphyllia.fidorial.server.command.brigadier.packet.registry.BoundedNumberCodecs;
import fr.euphyllia.fidorial.server.network.serialization.PacketBuffer;

public final class FloatArgumentRegistrar
        implements ArgumentTypeRegistrar<FloatArgumentType, FloatArgumentRegistrar.Spec> {

    private static final NetworkCodec<PacketBuffer, Spec> CODEC = BoundedNumberCodecs.floats(Spec::min, Spec::max, Spec::new);

    @Override
    public NetworkCodec<PacketBuffer, Spec> codec() {
        return CODEC;
    }

    @Override
    public Spec access(final FloatArgumentType argument) {
        return new Spec(argument.getMinimum(), argument.getMaximum());
    }

    public record Spec(float min, float max) implements ArgumentTypeRegistrar.Spec<FloatArgumentType> {
        @Override
        public FloatArgumentType instantiate() {
            return FloatArgumentType.floatArg(min, max);
        }
    }
}
