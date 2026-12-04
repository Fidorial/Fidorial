package fr.euphyllia.fidorial.server.command.brigadier.argument.resource;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import fr.euphyllia.fidorial.server.codecs.networking.NetworkCodec;
import fr.euphyllia.fidorial.server.command.brigadier.argument.util.KeyReader;
import fr.euphyllia.fidorial.server.command.brigadier.packet.registry.ArgumentTypeRegistrar;
import fr.euphyllia.fidorial.server.network.serialization.PacketBuffer;
import net.kyori.adventure.key.Key;

public final class KeyArgument implements ArgumentType<Key> {

    public static KeyArgument key() {
        return new KeyArgument();
    }

    @Override
    public Key parse(final StringReader reader) throws CommandSyntaxException {
        return KeyReader.readKey(reader);
    }

    public static final class Info implements ArgumentTypeRegistrar<KeyArgument, Info.Spec> {

        private static final Spec SPEC = new Spec();
        private static final NetworkCodec<PacketBuffer, Spec> CODEC = NetworkCodec.unit(SPEC);

        @Override
        public NetworkCodec<PacketBuffer, Spec> codec() {
            return CODEC;
        }

        @Override
        public Spec access(final KeyArgument argument) {
            return SPEC;
        }

        public record Spec() implements ArgumentTypeRegistrar.Spec<KeyArgument> {
            @Override
            public KeyArgument instantiate() {
                return KeyArgument.key();
            }
        }
    }
}
