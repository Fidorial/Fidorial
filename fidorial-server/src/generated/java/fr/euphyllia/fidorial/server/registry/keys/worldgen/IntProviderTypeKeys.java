package fr.euphyllia.fidorial.server.registry.keys.worldgen;

import fr.euphyllia.fidorial.server.registry.ServerRegistryKey;
import fr.euphyllia.fidorial.server.registry.data.worldgen.IntProviderType;
import fr.fidorial.annotation.MinecraftData;
import fr.fidorial.registry.TypedKey;
import java.util.List;
import java.util.stream.Stream;
import net.kyori.adventure.key.KeyPattern;

/**
 * Typed keys for entries in the {@code minecraft:int_provider_type} registry.
 */
@MinecraftData
public final class IntProviderTypeKeys {
    /**
     * Key for {@code minecraft:biased_to_bottom}.
     */
    public static final TypedKey<IntProviderType> BIASED_TO_BOTTOM = create("biased_to_bottom");

    /**
     * Key for {@code minecraft:clamped}.
     */
    public static final TypedKey<IntProviderType> CLAMPED = create("clamped");

    /**
     * Key for {@code minecraft:clamped_normal}.
     */
    public static final TypedKey<IntProviderType> CLAMPED_NORMAL = create("clamped_normal");

    /**
     * Key for {@code minecraft:constant}.
     */
    public static final TypedKey<IntProviderType> CONSTANT = create("constant");

    /**
     * Key for {@code minecraft:trapezoid}.
     */
    public static final TypedKey<IntProviderType> TRAPEZOID = create("trapezoid");

    /**
     * Key for {@code minecraft:uniform}.
     */
    public static final TypedKey<IntProviderType> UNIFORM = create("uniform");

    /**
     * Key for {@code minecraft:very_biased_to_bottom}.
     */
    public static final TypedKey<IntProviderType> VERY_BIASED_TO_BOTTOM = create("very_biased_to_bottom");

    /**
     * Key for {@code minecraft:weighted_list}.
     */
    public static final TypedKey<IntProviderType> WEIGHTED_LIST = create("weighted_list");

    private static final List<TypedKey<IntProviderType>> VALUES = List.of(
        BIASED_TO_BOTTOM,
        CLAMPED,
        CLAMPED_NORMAL,
        CONSTANT,
        TRAPEZOID,
        UNIFORM,
        VERY_BIASED_TO_BOTTOM,
        WEIGHTED_LIST
    );

    private IntProviderTypeKeys() {
        throw new UnsupportedOperationException("IntProviderTypeKeys cannot be instantiated.");
    }

    private static TypedKey<IntProviderType> create(@KeyPattern final String value) {
        return TypedKey.withRegistry(ServerRegistryKey.INT_PROVIDER_TYPE, value);
    }

    /**
     * Returns a stream containing all keys declared by this class.
     *
     * @return a stream of registry keys
     */
    public static Stream<TypedKey<IntProviderType>> values() {
        return VALUES.stream();
    }
}
