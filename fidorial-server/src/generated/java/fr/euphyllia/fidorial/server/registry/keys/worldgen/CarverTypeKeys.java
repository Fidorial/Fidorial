package fr.euphyllia.fidorial.server.registry.keys.worldgen;

import fr.euphyllia.fidorial.server.registry.ServerRegistryKey;
import fr.euphyllia.fidorial.server.registry.data.worldgen.CarverType;
import fr.fidorial.annotation.MinecraftData;
import fr.fidorial.registry.TypedKey;
import java.util.List;
import java.util.stream.Stream;
import net.kyori.adventure.key.KeyPattern;

/**
 * Typed keys for entries in the {@code minecraft:worldgen/carver_type} registry.
 */
@MinecraftData
public final class CarverTypeKeys {
    /**
     * Key for {@code minecraft:canyon}.
     */
    public static final TypedKey<CarverType> CANYON = create("canyon");

    /**
     * Key for {@code minecraft:cave}.
     */
    public static final TypedKey<CarverType> CAVE = create("cave");

    private static final List<TypedKey<CarverType>> VALUES = List.of(
        CANYON,
        CAVE
    );

    private CarverTypeKeys() {
        throw new UnsupportedOperationException("CarverTypeKeys cannot be instantiated.");
    }

    private static TypedKey<CarverType> create(@KeyPattern final String value) {
        return TypedKey.withRegistry(ServerRegistryKey.CARVER_TYPE, value);
    }

    /**
     * Returns a stream containing all keys declared by this class.
     *
     * @return a stream of registry keys
     */
    public static Stream<TypedKey<CarverType>> values() {
        return VALUES.stream();
    }
}
