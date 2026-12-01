package fr.euphyllia.fidorial.server.registry.keys.worldgen;

import fr.euphyllia.fidorial.server.registry.ServerRegistryKey;
import fr.euphyllia.fidorial.server.registry.data.worldgen.HeightProviderType;
import fr.fidorial.annotation.MinecraftData;
import fr.fidorial.registry.TypedKey;
import java.util.List;
import java.util.stream.Stream;
import net.kyori.adventure.key.KeyPattern;

/**
 * Typed keys for entries in the {@code minecraft:height_provider_type} registry.
 */
@MinecraftData
public final class HeightProviderTypeKeys {
    /**
     * Key for {@code minecraft:biased_to_bottom}.
     */
    public static final TypedKey<HeightProviderType> BIASED_TO_BOTTOM = create("biased_to_bottom");

    /**
     * Key for {@code minecraft:constant}.
     */
    public static final TypedKey<HeightProviderType> CONSTANT = create("constant");

    /**
     * Key for {@code minecraft:trapezoid}.
     */
    public static final TypedKey<HeightProviderType> TRAPEZOID = create("trapezoid");

    /**
     * Key for {@code minecraft:uniform}.
     */
    public static final TypedKey<HeightProviderType> UNIFORM = create("uniform");

    /**
     * Key for {@code minecraft:very_biased_to_bottom}.
     */
    public static final TypedKey<HeightProviderType> VERY_BIASED_TO_BOTTOM = create("very_biased_to_bottom");

    /**
     * Key for {@code minecraft:weighted_list}.
     */
    public static final TypedKey<HeightProviderType> WEIGHTED_LIST = create("weighted_list");

    private static final List<TypedKey<HeightProviderType>> VALUES = List.of(
        BIASED_TO_BOTTOM,
        CONSTANT,
        TRAPEZOID,
        UNIFORM,
        VERY_BIASED_TO_BOTTOM,
        WEIGHTED_LIST
    );

    private HeightProviderTypeKeys() {
        throw new UnsupportedOperationException("HeightProviderTypeKeys cannot be instantiated.");
    }

    private static TypedKey<HeightProviderType> create(@KeyPattern final String value) {
        return TypedKey.withRegistry(ServerRegistryKey.HEIGHT_PROVIDER_TYPE, value);
    }

    /**
     * Returns a stream containing all keys declared by this class.
     *
     * @return a stream of registry keys
     */
    public static Stream<TypedKey<HeightProviderType>> values() {
        return VALUES.stream();
    }
}
