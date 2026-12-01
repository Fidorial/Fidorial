package fr.euphyllia.fidorial.server.registry.keys.worldgen;

import fr.euphyllia.fidorial.server.registry.ServerRegistryKey;
import fr.euphyllia.fidorial.server.registry.data.worldgen.StructurePoolElementType;
import fr.fidorial.annotation.MinecraftData;
import fr.fidorial.registry.TypedKey;
import java.util.List;
import java.util.stream.Stream;
import net.kyori.adventure.key.KeyPattern;

/**
 * Typed keys for entries in the {@code minecraft:worldgen/structure_pool_element} registry.
 */
@MinecraftData
public final class StructurePoolElementTypeKeys {
    /**
     * Key for {@code minecraft:empty_pool_element}.
     */
    public static final TypedKey<StructurePoolElementType> EMPTY_POOL_ELEMENT = create("empty_pool_element");

    /**
     * Key for {@code minecraft:feature_pool_element}.
     */
    public static final TypedKey<StructurePoolElementType> FEATURE_POOL_ELEMENT = create("feature_pool_element");

    /**
     * Key for {@code minecraft:legacy_single_pool_element}.
     */
    public static final TypedKey<StructurePoolElementType> LEGACY_SINGLE_POOL_ELEMENT = create("legacy_single_pool_element");

    /**
     * Key for {@code minecraft:list_pool_element}.
     */
    public static final TypedKey<StructurePoolElementType> LIST_POOL_ELEMENT = create("list_pool_element");

    /**
     * Key for {@code minecraft:single_pool_element}.
     */
    public static final TypedKey<StructurePoolElementType> SINGLE_POOL_ELEMENT = create("single_pool_element");

    private static final List<TypedKey<StructurePoolElementType>> VALUES = List.of(
        EMPTY_POOL_ELEMENT,
        FEATURE_POOL_ELEMENT,
        LEGACY_SINGLE_POOL_ELEMENT,
        LIST_POOL_ELEMENT,
        SINGLE_POOL_ELEMENT
    );

    private StructurePoolElementTypeKeys() {
        throw new UnsupportedOperationException("StructurePoolElementTypeKeys cannot be instantiated.");
    }

    private static TypedKey<StructurePoolElementType> create(@KeyPattern final String value) {
        return TypedKey.withRegistry(ServerRegistryKey.STRUCTURE_POOL_ELEMENT, value);
    }

    /**
     * Returns a stream containing all keys declared by this class.
     *
     * @return a stream of registry keys
     */
    public static Stream<TypedKey<StructurePoolElementType>> values() {
        return VALUES.stream();
    }
}
