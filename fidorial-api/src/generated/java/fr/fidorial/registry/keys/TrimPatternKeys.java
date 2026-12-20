package fr.fidorial.registry.keys;

import fr.fidorial.annotation.MinecraftData;
import fr.fidorial.registry.RegistryKey;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.registry.data.TrimPattern;
import java.util.List;
import java.util.stream.Stream;
import net.kyori.adventure.key.KeyPattern;

/// Typed keys for entries in the `minecraft:trim_pattern` registry.
@MinecraftData
public final class TrimPatternKeys {
    /// Key for `minecraft:bolt`.
    public static final TypedKey<TrimPattern> BOLT = create("bolt");

    /// Key for `minecraft:coast`.
    public static final TypedKey<TrimPattern> COAST = create("coast");

    /// Key for `minecraft:dune`.
    public static final TypedKey<TrimPattern> DUNE = create("dune");

    /// Key for `minecraft:eye`.
    public static final TypedKey<TrimPattern> EYE = create("eye");

    /// Key for `minecraft:flow`.
    public static final TypedKey<TrimPattern> FLOW = create("flow");

    /// Key for `minecraft:host`.
    public static final TypedKey<TrimPattern> HOST = create("host");

    /// Key for `minecraft:raiser`.
    public static final TypedKey<TrimPattern> RAISER = create("raiser");

    /// Key for `minecraft:rib`.
    public static final TypedKey<TrimPattern> RIB = create("rib");

    /// Key for `minecraft:sentry`.
    public static final TypedKey<TrimPattern> SENTRY = create("sentry");

    /// Key for `minecraft:shaper`.
    public static final TypedKey<TrimPattern> SHAPER = create("shaper");

    /// Key for `minecraft:silence`.
    public static final TypedKey<TrimPattern> SILENCE = create("silence");

    /// Key for `minecraft:snout`.
    public static final TypedKey<TrimPattern> SNOUT = create("snout");

    /// Key for `minecraft:spire`.
    public static final TypedKey<TrimPattern> SPIRE = create("spire");

    /// Key for `minecraft:tide`.
    public static final TypedKey<TrimPattern> TIDE = create("tide");

    /// Key for `minecraft:vex`.
    public static final TypedKey<TrimPattern> VEX = create("vex");

    /// Key for `minecraft:ward`.
    public static final TypedKey<TrimPattern> WARD = create("ward");

    /// Key for `minecraft:wayfinder`.
    public static final TypedKey<TrimPattern> WAYFINDER = create("wayfinder");

    /// Key for `minecraft:wild`.
    public static final TypedKey<TrimPattern> WILD = create("wild");

    private static final List<TypedKey<TrimPattern>> VALUES = List.of(
        BOLT,
        COAST,
        DUNE,
        EYE,
        FLOW,
        HOST,
        RAISER,
        RIB,
        SENTRY,
        SHAPER,
        SILENCE,
        SNOUT,
        SPIRE,
        TIDE,
        VEX,
        WARD,
        WAYFINDER,
        WILD
    );

    private TrimPatternKeys() {
        throw new UnsupportedOperationException("TrimPatternKeys cannot be instantiated.");
    }

    private static TypedKey<TrimPattern> create(@KeyPattern final String value) {
        return TypedKey.withRegistry(RegistryKey.TRIM_PATTERN, value);
    }

    /// Returns a stream containing all keys declared by this class.
    ///
    /// @return a stream of registry keys
    public static Stream<TypedKey<TrimPattern>> values() {
        return VALUES.stream();
    }
}
