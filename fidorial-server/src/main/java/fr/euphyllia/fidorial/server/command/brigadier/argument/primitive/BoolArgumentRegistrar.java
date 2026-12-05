package fr.euphyllia.fidorial.server.command.brigadier.argument.primitive;

import com.mojang.brigadier.arguments.BoolArgumentType;
import fr.euphyllia.fidorial.server.codecs.networking.NetworkCodec;
import fr.euphyllia.fidorial.server.command.brigadier.packet.registry.ArgumentTypeRegistrar;
import fr.euphyllia.fidorial.server.network.serialization.PacketBuffer;

public final class BoolArgumentRegistrar
        implements ArgumentTypeRegistrar<BoolArgumentType, BoolArgumentRegistrar.Spec> {

    private static final Spec SPEC = new Spec();
    private static final NetworkCodec<PacketBuffer, Spec> CODEC = NetworkCodec.unit(SPEC);

    @Override
    public NetworkCodec<PacketBuffer, Spec> codec() {
        return CODEC;
    }

    @Override
    public Spec access(final BoolArgumentType argument) {
        return SPEC;
    }

    public record Spec() implements ArgumentTypeRegistrar.Spec<BoolArgumentType> {
        @Override
        public BoolArgumentType instantiate() {
            return BoolArgumentType.bool();
        }
    }
}
