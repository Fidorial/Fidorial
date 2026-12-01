package fr.euphyllia.fidorial.server.registry.keys.worldgen;

import fr.euphyllia.fidorial.server.registry.ServerRegistryKey;
import fr.euphyllia.fidorial.server.registry.data.worldgen.RootPlacerType;
import fr.fidorial.annotation.MinecraftData;
import fr.fidorial.registry.TypedKey;
import java.util.List;
import java.util.stream.Stream;
import net.kyori.adventure.key.KeyPattern;

/**
 * Typed keys for entries in the {@code minecraft:worldgen/root_placer_type} registry.
 */
@MinecraftData
public final class RootPlacerTypeKeys {
    /**
     * Key for {@code minecraft:mangrove_root_placer}.
     */
    public static final TypedKey<RootPlacerType> MANGROVE_ROOT_PLACER = create("mangrove_root_placer");

    private static final List<TypedKey<RootPlacerType>> VALUES = List.of(
        MANGROVE_ROOT_PLACER
    );

    private RootPlacerTypeKeys() {
        throw new UnsupportedOperationException("RootPlacerTypeKeys cannot be instantiated.");
    }

    private static TypedKey<RootPlacerType> create(@KeyPattern final String value) {
        return TypedKey.withRegistry(ServerRegistryKey.ROOT_PLACER_TYPE, value);
    }

    /**
     * Returns a stream containing all keys declared by this class.
     *
     * @return a stream of registry keys
     */
    public static Stream<TypedKey<RootPlacerType>> values() {
        return VALUES.stream();
    }
}
