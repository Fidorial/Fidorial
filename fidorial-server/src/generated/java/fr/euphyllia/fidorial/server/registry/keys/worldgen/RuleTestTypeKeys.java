package fr.euphyllia.fidorial.server.registry.keys.worldgen;

import fr.euphyllia.fidorial.server.registry.ServerRegistryKey;
import fr.euphyllia.fidorial.server.registry.data.worldgen.RuleTestType;
import fr.fidorial.annotation.MinecraftData;
import fr.fidorial.registry.TypedKey;
import java.util.List;
import java.util.stream.Stream;
import net.kyori.adventure.key.KeyPattern;

/**
 * Typed keys for entries in the {@code minecraft:rule_test_type} registry.
 */
@MinecraftData
public final class RuleTestTypeKeys {
    /**
     * Key for {@code minecraft:all_of}.
     */
    public static final TypedKey<RuleTestType> ALL_OF = create("all_of");

    /**
     * Key for {@code minecraft:always_true}.
     */
    public static final TypedKey<RuleTestType> ALWAYS_TRUE = create("always_true");

    /**
     * Key for {@code minecraft:any_of}.
     */
    public static final TypedKey<RuleTestType> ANY_OF = create("any_of");

    /**
     * Key for {@code minecraft:block_match}.
     */
    public static final TypedKey<RuleTestType> BLOCK_MATCH = create("block_match");

    /**
     * Key for {@code minecraft:blockstate_match}.
     */
    public static final TypedKey<RuleTestType> BLOCKSTATE_MATCH = create("blockstate_match");

    /**
     * Key for {@code minecraft:height_match}.
     */
    public static final TypedKey<RuleTestType> HEIGHT_MATCH = create("height_match");

    /**
     * Key for {@code minecraft:not}.
     */
    public static final TypedKey<RuleTestType> NOT = create("not");

    /**
     * Key for {@code minecraft:random_block_match}.
     */
    public static final TypedKey<RuleTestType> RANDOM_BLOCK_MATCH = create("random_block_match");

    /**
     * Key for {@code minecraft:random_blockstate_match}.
     */
    public static final TypedKey<RuleTestType> RANDOM_BLOCKSTATE_MATCH = create("random_blockstate_match");

    /**
     * Key for {@code minecraft:tag_match}.
     */
    public static final TypedKey<RuleTestType> TAG_MATCH = create("tag_match");

    private static final List<TypedKey<RuleTestType>> VALUES = List.of(
        ALL_OF,
        ALWAYS_TRUE,
        ANY_OF,
        BLOCK_MATCH,
        BLOCKSTATE_MATCH,
        HEIGHT_MATCH,
        NOT,
        RANDOM_BLOCK_MATCH,
        RANDOM_BLOCKSTATE_MATCH,
        TAG_MATCH
    );

    private RuleTestTypeKeys() {
        throw new UnsupportedOperationException("RuleTestTypeKeys cannot be instantiated.");
    }

    private static TypedKey<RuleTestType> create(@KeyPattern final String value) {
        return TypedKey.withRegistry(ServerRegistryKey.RULE_TEST_TYPE, value);
    }

    /**
     * Returns a stream containing all keys declared by this class.
     *
     * @return a stream of registry keys
     */
    public static Stream<TypedKey<RuleTestType>> values() {
        return VALUES.stream();
    }
}
