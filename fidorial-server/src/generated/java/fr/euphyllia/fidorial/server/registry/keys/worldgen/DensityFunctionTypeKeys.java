package fr.euphyllia.fidorial.server.registry.keys.worldgen;

import fr.euphyllia.fidorial.server.registry.ServerRegistryKey;
import fr.euphyllia.fidorial.server.registry.data.worldgen.DensityFunctionType;
import fr.fidorial.annotation.MinecraftData;
import fr.fidorial.registry.TypedKey;
import java.util.List;
import java.util.stream.Stream;
import net.kyori.adventure.key.KeyPattern;

/**
 * Typed keys for entries in the {@code minecraft:worldgen/density_function_type} registry.
 */
@MinecraftData
public final class DensityFunctionTypeKeys {
    /**
     * Key for {@code minecraft:abs}.
     */
    public static final TypedKey<DensityFunctionType> ABS = create("abs");

    /**
     * Key for {@code minecraft:add}.
     */
    public static final TypedKey<DensityFunctionType> ADD = create("add");

    /**
     * Key for {@code minecraft:beardifier}.
     */
    public static final TypedKey<DensityFunctionType> BEARDIFIER = create("beardifier");

    /**
     * Key for {@code minecraft:blend_alpha}.
     */
    public static final TypedKey<DensityFunctionType> BLEND_ALPHA = create("blend_alpha");

    /**
     * Key for {@code minecraft:blend_density}.
     */
    public static final TypedKey<DensityFunctionType> BLEND_DENSITY = create("blend_density");

    /**
     * Key for {@code minecraft:blend_offset}.
     */
    public static final TypedKey<DensityFunctionType> BLEND_OFFSET = create("blend_offset");

    /**
     * Key for {@code minecraft:cache}.
     */
    public static final TypedKey<DensityFunctionType> CACHE = create("cache");

    /**
     * Key for {@code minecraft:ceil}.
     */
    public static final TypedKey<DensityFunctionType> CEIL = create("ceil");

    /**
     * Key for {@code minecraft:clamp}.
     */
    public static final TypedKey<DensityFunctionType> CLAMP = create("clamp");

    /**
     * Key for {@code minecraft:constant}.
     */
    public static final TypedKey<DensityFunctionType> CONSTANT = create("constant");

    /**
     * Key for {@code minecraft:cube}.
     */
    public static final TypedKey<DensityFunctionType> CUBE = create("cube");

    /**
     * Key for {@code minecraft:distance_to_point}.
     */
    public static final TypedKey<DensityFunctionType> DISTANCE_TO_POINT = create("distance_to_point");

    /**
     * Key for {@code minecraft:div}.
     */
    public static final TypedKey<DensityFunctionType> DIV = create("div");

    /**
     * Key for {@code minecraft:domain_warp}.
     */
    public static final TypedKey<DensityFunctionType> DOMAIN_WARP = create("domain_warp");

    /**
     * Key for {@code minecraft:end_outer_islands}.
     */
    public static final TypedKey<DensityFunctionType> END_OUTER_ISLANDS = create("end_outer_islands");

    /**
     * Key for {@code minecraft:find_top_surface}.
     */
    public static final TypedKey<DensityFunctionType> FIND_TOP_SURFACE = create("find_top_surface");

    /**
     * Key for {@code minecraft:floor}.
     */
    public static final TypedKey<DensityFunctionType> FLOOR = create("floor");

    /**
     * Key for {@code minecraft:gradient}.
     */
    public static final TypedKey<DensityFunctionType> GRADIENT = create("gradient");

    /**
     * Key for {@code minecraft:half_negative}.
     */
    public static final TypedKey<DensityFunctionType> HALF_NEGATIVE = create("half_negative");

    /**
     * Key for {@code minecraft:interval_select}.
     */
    public static final TypedKey<DensityFunctionType> INTERVAL_SELECT = create("interval_select");

    /**
     * Key for {@code minecraft:lerp}.
     */
    public static final TypedKey<DensityFunctionType> LERP = create("lerp");

    /**
     * Key for {@code minecraft:log}.
     */
    public static final TypedKey<DensityFunctionType> LOG = create("log");

    /**
     * Key for {@code minecraft:max}.
     */
    public static final TypedKey<DensityFunctionType> MAX = create("max");

    /**
     * Key for {@code minecraft:min}.
     */
    public static final TypedKey<DensityFunctionType> MIN = create("min");

    /**
     * Key for {@code minecraft:mul}.
     */
    public static final TypedKey<DensityFunctionType> MUL = create("mul");

    /**
     * Key for {@code minecraft:negate}.
     */
    public static final TypedKey<DensityFunctionType> NEGATE = create("negate");

    /**
     * Key for {@code minecraft:noise}.
     */
    public static final TypedKey<DensityFunctionType> NOISE = create("noise");

    /**
     * Key for {@code minecraft:old_blended_noise}.
     */
    public static final TypedKey<DensityFunctionType> OLD_BLENDED_NOISE = create("old_blended_noise");

    /**
     * Key for {@code minecraft:pow}.
     */
    public static final TypedKey<DensityFunctionType> POW = create("pow");

    /**
     * Key for {@code minecraft:quarter_negative}.
     */
    public static final TypedKey<DensityFunctionType> QUARTER_NEGATIVE = create("quarter_negative");

    /**
     * Key for {@code minecraft:range_choice}.
     */
    public static final TypedKey<DensityFunctionType> RANGE_CHOICE = create("range_choice");

    /**
     * Key for {@code minecraft:reciprocal}.
     */
    public static final TypedKey<DensityFunctionType> RECIPROCAL = create("reciprocal");

    /**
     * Key for {@code minecraft:round}.
     */
    public static final TypedKey<DensityFunctionType> ROUND = create("round");

    /**
     * Key for {@code minecraft:shift}.
     */
    public static final TypedKey<DensityFunctionType> SHIFT = create("shift");

    /**
     * Key for {@code minecraft:shift_a}.
     */
    public static final TypedKey<DensityFunctionType> SHIFT_A = create("shift_a");

    /**
     * Key for {@code minecraft:shift_b}.
     */
    public static final TypedKey<DensityFunctionType> SHIFT_B = create("shift_b");

    /**
     * Key for {@code minecraft:sign}.
     */
    public static final TypedKey<DensityFunctionType> SIGN = create("sign");

    /**
     * Key for {@code minecraft:slice}.
     */
    public static final TypedKey<DensityFunctionType> SLICE = create("slice");

    /**
     * Key for {@code minecraft:spline}.
     */
    public static final TypedKey<DensityFunctionType> SPLINE = create("spline");

    /**
     * Key for {@code minecraft:sqrt}.
     */
    public static final TypedKey<DensityFunctionType> SQRT = create("sqrt");

    /**
     * Key for {@code minecraft:square}.
     */
    public static final TypedKey<DensityFunctionType> SQUARE = create("square");

    /**
     * Key for {@code minecraft:squeeze}.
     */
    public static final TypedKey<DensityFunctionType> SQUEEZE = create("squeeze");

    /**
     * Key for {@code minecraft:sub}.
     */
    public static final TypedKey<DensityFunctionType> SUB = create("sub");

    /**
     * Key for {@code minecraft:truncate}.
     */
    public static final TypedKey<DensityFunctionType> TRUNCATE = create("truncate");

    /**
     * Key for {@code minecraft:upscale}.
     */
    public static final TypedKey<DensityFunctionType> UPSCALE = create("upscale");

    private static final List<TypedKey<DensityFunctionType>> VALUES = List.of(
        ABS,
        ADD,
        BEARDIFIER,
        BLEND_ALPHA,
        BLEND_DENSITY,
        BLEND_OFFSET,
        CACHE,
        CEIL,
        CLAMP,
        CONSTANT,
        CUBE,
        DISTANCE_TO_POINT,
        DIV,
        DOMAIN_WARP,
        END_OUTER_ISLANDS,
        FIND_TOP_SURFACE,
        FLOOR,
        GRADIENT,
        HALF_NEGATIVE,
        INTERVAL_SELECT,
        LERP,
        LOG,
        MAX,
        MIN,
        MUL,
        NEGATE,
        NOISE,
        OLD_BLENDED_NOISE,
        POW,
        QUARTER_NEGATIVE,
        RANGE_CHOICE,
        RECIPROCAL,
        ROUND,
        SHIFT,
        SHIFT_A,
        SHIFT_B,
        SIGN,
        SLICE,
        SPLINE,
        SQRT,
        SQUARE,
        SQUEEZE,
        SUB,
        TRUNCATE,
        UPSCALE
    );

    private DensityFunctionTypeKeys() {
        throw new UnsupportedOperationException("DensityFunctionTypeKeys cannot be instantiated.");
    }

    private static TypedKey<DensityFunctionType> create(@KeyPattern final String value) {
        return TypedKey.withRegistry(ServerRegistryKey.DENSITY_FUNCTION_TYPE, value);
    }

    /**
     * Returns a stream containing all keys declared by this class.
     *
     * @return a stream of registry keys
     */
    public static Stream<TypedKey<DensityFunctionType>> values() {
        return VALUES.stream();
    }
}
