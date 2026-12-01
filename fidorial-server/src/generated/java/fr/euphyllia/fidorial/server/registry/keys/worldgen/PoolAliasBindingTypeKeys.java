package fr.euphyllia.fidorial.server.registry.keys.worldgen;

import fr.euphyllia.fidorial.server.registry.ServerRegistryKey;
import fr.euphyllia.fidorial.server.registry.data.worldgen.PoolAliasBindingType;
import fr.fidorial.annotation.MinecraftData;
import fr.fidorial.registry.TypedKey;
import java.util.List;
import java.util.stream.Stream;
import net.kyori.adventure.key.KeyPattern;

/**
 * Typed keys for entries in the {@code minecraft:worldgen/pool_alias_binding} registry.
 */
@MinecraftData
public final class PoolAliasBindingTypeKeys {
    /**
     * Key for {@code minecraft:direct}.
     */
    public static final TypedKey<PoolAliasBindingType> DIRECT = create("direct");

    /**
     * Key for {@code minecraft:random}.
     */
    public static final TypedKey<PoolAliasBindingType> RANDOM = create("random");

    /**
     * Key for {@code minecraft:random_group}.
     */
    public static final TypedKey<PoolAliasBindingType> RANDOM_GROUP = create("random_group");

    private static final List<TypedKey<PoolAliasBindingType>> VALUES = List.of(
        DIRECT,
        RANDOM,
        RANDOM_GROUP
    );

    private PoolAliasBindingTypeKeys() {
        throw new UnsupportedOperationException("PoolAliasBindingTypeKeys cannot be instantiated.");
    }

    private static TypedKey<PoolAliasBindingType> create(@KeyPattern final String value) {
        return TypedKey.withRegistry(ServerRegistryKey.POOL_ALIAS_BINDING, value);
    }

    /**
     * Returns a stream containing all keys declared by this class.
     *
     * @return a stream of registry keys
     */
    public static Stream<TypedKey<PoolAliasBindingType>> values() {
        return VALUES.stream();
    }
}
