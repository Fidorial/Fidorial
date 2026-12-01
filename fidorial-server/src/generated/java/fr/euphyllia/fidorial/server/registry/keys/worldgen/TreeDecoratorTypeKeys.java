package fr.euphyllia.fidorial.server.registry.keys.worldgen;

import fr.euphyllia.fidorial.server.registry.ServerRegistryKey;
import fr.euphyllia.fidorial.server.registry.data.worldgen.TreeDecoratorType;
import fr.fidorial.annotation.MinecraftData;
import fr.fidorial.registry.TypedKey;
import java.util.List;
import java.util.stream.Stream;
import net.kyori.adventure.key.KeyPattern;

/**
 * Typed keys for entries in the {@code minecraft:worldgen/tree_decorator_type} registry.
 */
@MinecraftData
public final class TreeDecoratorTypeKeys {
    /**
     * Key for {@code minecraft:alter_ground}.
     */
    public static final TypedKey<TreeDecoratorType> ALTER_GROUND = create("alter_ground");

    /**
     * Key for {@code minecraft:attached_to_leaves}.
     */
    public static final TypedKey<TreeDecoratorType> ATTACHED_TO_LEAVES = create("attached_to_leaves");

    /**
     * Key for {@code minecraft:attached_to_logs}.
     */
    public static final TypedKey<TreeDecoratorType> ATTACHED_TO_LOGS = create("attached_to_logs");

    /**
     * Key for {@code minecraft:beehive}.
     */
    public static final TypedKey<TreeDecoratorType> BEEHIVE = create("beehive");

    /**
     * Key for {@code minecraft:cocoa}.
     */
    public static final TypedKey<TreeDecoratorType> COCOA = create("cocoa");

    /**
     * Key for {@code minecraft:creaking_heart}.
     */
    public static final TypedKey<TreeDecoratorType> CREAKING_HEART = create("creaking_heart");

    /**
     * Key for {@code minecraft:leave_vine}.
     */
    public static final TypedKey<TreeDecoratorType> LEAVE_VINE = create("leave_vine");

    /**
     * Key for {@code minecraft:pale_moss}.
     */
    public static final TypedKey<TreeDecoratorType> PALE_MOSS = create("pale_moss");

    /**
     * Key for {@code minecraft:place_on_ground}.
     */
    public static final TypedKey<TreeDecoratorType> PLACE_ON_GROUND = create("place_on_ground");

    /**
     * Key for {@code minecraft:shelf_mushroom}.
     */
    public static final TypedKey<TreeDecoratorType> SHELF_MUSHROOM = create("shelf_mushroom");

    /**
     * Key for {@code minecraft:trunk_vine}.
     */
    public static final TypedKey<TreeDecoratorType> TRUNK_VINE = create("trunk_vine");

    private static final List<TypedKey<TreeDecoratorType>> VALUES = List.of(
        ALTER_GROUND,
        ATTACHED_TO_LEAVES,
        ATTACHED_TO_LOGS,
        BEEHIVE,
        COCOA,
        CREAKING_HEART,
        LEAVE_VINE,
        PALE_MOSS,
        PLACE_ON_GROUND,
        SHELF_MUSHROOM,
        TRUNK_VINE
    );

    private TreeDecoratorTypeKeys() {
        throw new UnsupportedOperationException("TreeDecoratorTypeKeys cannot be instantiated.");
    }

    private static TypedKey<TreeDecoratorType> create(@KeyPattern final String value) {
        return TypedKey.withRegistry(ServerRegistryKey.TREE_DECORATOR_TYPE, value);
    }

    /**
     * Returns a stream containing all keys declared by this class.
     *
     * @return a stream of registry keys
     */
    public static Stream<TypedKey<TreeDecoratorType>> values() {
        return VALUES.stream();
    }
}
