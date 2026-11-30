package fr.euphyllia.fidorial.server.registry.keys.worldgen;

import fr.euphyllia.fidorial.server.registry.ServerRegistryKey;
import fr.euphyllia.fidorial.server.registry.data.worldgen.PosRuleTestType;
import fr.fidorial.annotation.MinecraftData;
import fr.fidorial.registry.TypedKey;
import java.util.List;
import java.util.stream.Stream;
import net.kyori.adventure.key.KeyPattern;

/**
 * Typed keys for entries in the {@code minecraft:pos_rule_test} registry.
 */
@MinecraftData
public final class PosRuleTestTypeKeys {
    /**
     * Key for {@code minecraft:always_true}.
     */
    public static final TypedKey<PosRuleTestType> ALWAYS_TRUE = create("always_true");

    /**
     * Key for {@code minecraft:axis_aligned_linear_pos}.
     */
    public static final TypedKey<PosRuleTestType> AXIS_ALIGNED_LINEAR_POS = create("axis_aligned_linear_pos");

    /**
     * Key for {@code minecraft:linear_pos}.
     */
    public static final TypedKey<PosRuleTestType> LINEAR_POS = create("linear_pos");

    private static final List<TypedKey<PosRuleTestType>> VALUES = List.of(
        ALWAYS_TRUE,
        AXIS_ALIGNED_LINEAR_POS,
        LINEAR_POS
    );

    private PosRuleTestTypeKeys() {
        throw new UnsupportedOperationException("PosRuleTestTypeKeys cannot be instantiated.");
    }

    private static TypedKey<PosRuleTestType> create(@KeyPattern final String value) {
        return TypedKey.withRegistry(ServerRegistryKey.POS_RULE_TEST, value);
    }

    /**
     * Returns a stream containing all keys declared by this class.
     *
     * @return a stream of registry keys
     */
    public static Stream<TypedKey<PosRuleTestType>> values() {
        return VALUES.stream();
    }
}
