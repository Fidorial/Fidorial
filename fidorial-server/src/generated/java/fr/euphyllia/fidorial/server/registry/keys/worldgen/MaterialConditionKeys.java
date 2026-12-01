package fr.euphyllia.fidorial.server.registry.keys.worldgen;

import fr.euphyllia.fidorial.server.registry.ServerRegistryKey;
import fr.euphyllia.fidorial.server.world.generation.material.MaterialConditionDefinition;
import fr.fidorial.annotation.MinecraftData;
import fr.fidorial.registry.TypedKey;
import java.util.List;
import java.util.stream.Stream;
import net.kyori.adventure.key.KeyPattern;

/**
 * Typed keys for entries in the {@code minecraft:worldgen/material_condition} registry.
 */
@MinecraftData
public final class MaterialConditionKeys {
    /**
     * Key for {@code minecraft:deep_under_floor}.
     */
    public static final TypedKey<MaterialConditionDefinition> DEEP_UNDER_FLOOR = create("deep_under_floor");

    /**
     * Key for {@code minecraft:not_under_deep_water}.
     */
    public static final TypedKey<MaterialConditionDefinition> NOT_UNDER_DEEP_WATER = create("not_under_deep_water");

    /**
     * Key for {@code minecraft:not_underwater}.
     */
    public static final TypedKey<MaterialConditionDefinition> NOT_UNDERWATER = create("not_underwater");

    /**
     * Key for {@code minecraft:on_ceiling}.
     */
    public static final TypedKey<MaterialConditionDefinition> ON_CEILING = create("on_ceiling");

    /**
     * Key for {@code minecraft:on_floor}.
     */
    public static final TypedKey<MaterialConditionDefinition> ON_FLOOR = create("on_floor");

    /**
     * Key for {@code minecraft:under_ceiling}.
     */
    public static final TypedKey<MaterialConditionDefinition> UNDER_CEILING = create("under_ceiling");

    /**
     * Key for {@code minecraft:under_floor}.
     */
    public static final TypedKey<MaterialConditionDefinition> UNDER_FLOOR = create("under_floor");

    /**
     * Key for {@code minecraft:very_deep_under_floor}.
     */
    public static final TypedKey<MaterialConditionDefinition> VERY_DEEP_UNDER_FLOOR = create("very_deep_under_floor");

    private static final List<TypedKey<MaterialConditionDefinition>> VALUES = List.of(
        DEEP_UNDER_FLOOR,
        NOT_UNDER_DEEP_WATER,
        NOT_UNDERWATER,
        ON_CEILING,
        ON_FLOOR,
        UNDER_CEILING,
        UNDER_FLOOR,
        VERY_DEEP_UNDER_FLOOR
    );

    private MaterialConditionKeys() {
        throw new UnsupportedOperationException("MaterialConditionKeys cannot be instantiated.");
    }

    private static TypedKey<MaterialConditionDefinition> create(@KeyPattern final String value) {
        return TypedKey.withRegistry(ServerRegistryKey.MATERIAL_CONDITION, value);
    }

    /**
     * Returns a stream containing all keys declared by this class.
     *
     * @return a stream of registry keys
     */
    public static Stream<TypedKey<MaterialConditionDefinition>> values() {
        return VALUES.stream();
    }
}
