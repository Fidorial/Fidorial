package fr.euphyllia.fidorial.server.registry.keys.worldgen;

import fr.euphyllia.fidorial.server.registry.ServerRegistryKey;
import fr.euphyllia.fidorial.server.registry.data.worldgen.FloatProviderType;
import fr.fidorial.annotation.MinecraftData;
import fr.fidorial.registry.TypedKey;
import java.util.List;
import java.util.stream.Stream;
import net.kyori.adventure.key.KeyPattern;

/**
 * Typed keys for entries in the {@code minecraft:float_provider_type} registry.
 */
@MinecraftData
public final class FloatProviderTypeKeys {
    /**
     * Key for {@code minecraft:clamped_normal}.
     */
    public static final TypedKey<FloatProviderType> CLAMPED_NORMAL = create("clamped_normal");

    /**
     * Key for {@code minecraft:constant}.
     */
    public static final TypedKey<FloatProviderType> CONSTANT = create("constant");

    /**
     * Key for {@code minecraft:trapezoid}.
     */
    public static final TypedKey<FloatProviderType> TRAPEZOID = create("trapezoid");

    /**
     * Key for {@code minecraft:uniform}.
     */
    public static final TypedKey<FloatProviderType> UNIFORM = create("uniform");

    private static final List<TypedKey<FloatProviderType>> VALUES = List.of(
        CLAMPED_NORMAL,
        CONSTANT,
        TRAPEZOID,
        UNIFORM
    );

    private FloatProviderTypeKeys() {
        throw new UnsupportedOperationException("FloatProviderTypeKeys cannot be instantiated.");
    }

    private static TypedKey<FloatProviderType> create(@KeyPattern final String value) {
        return TypedKey.withRegistry(ServerRegistryKey.FLOAT_PROVIDER_TYPE, value);
    }

    /**
     * Returns a stream containing all keys declared by this class.
     *
     * @return a stream of registry keys
     */
    public static Stream<TypedKey<FloatProviderType>> values() {
        return VALUES.stream();
    }
}
