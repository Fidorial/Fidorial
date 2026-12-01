package fr.euphyllia.fidorial.server.registry.keys.worldgen;

import fr.euphyllia.fidorial.server.registry.ServerRegistryKey;
import fr.euphyllia.fidorial.server.world.generation.carver.Carver;
import fr.fidorial.annotation.MinecraftData;
import fr.fidorial.registry.TypedKey;
import java.util.List;
import java.util.stream.Stream;
import net.kyori.adventure.key.KeyPattern;

/**
 * Typed keys for entries in the {@code minecraft:worldgen/carver} registry.
 */
@MinecraftData
public final class CarverKeys {
    /**
     * Key for {@code minecraft:canyon}.
     */
    public static final TypedKey<Carver> CANYON = create("canyon");

    /**
     * Key for {@code minecraft:cave}.
     */
    public static final TypedKey<Carver> CAVE = create("cave");

    /**
     * Key for {@code minecraft:cave_extra_underground}.
     */
    public static final TypedKey<Carver> CAVE_EXTRA_UNDERGROUND = create("cave_extra_underground");

    /**
     * Key for {@code minecraft:nether_cave}.
     */
    public static final TypedKey<Carver> NETHER_CAVE = create("nether_cave");

    private static final List<TypedKey<Carver>> VALUES = List.of(
        CANYON,
        CAVE,
        CAVE_EXTRA_UNDERGROUND,
        NETHER_CAVE
    );

    private CarverKeys() {
        throw new UnsupportedOperationException("CarverKeys cannot be instantiated.");
    }

    private static TypedKey<Carver> create(@KeyPattern final String value) {
        return TypedKey.withRegistry(ServerRegistryKey.CARVER, value);
    }

    /**
     * Returns a stream containing all keys declared by this class.
     *
     * @return a stream of registry keys
     */
    public static Stream<TypedKey<Carver>> values() {
        return VALUES.stream();
    }
}
