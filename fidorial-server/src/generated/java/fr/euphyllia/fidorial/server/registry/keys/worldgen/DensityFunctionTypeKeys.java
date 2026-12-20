package fr.euphyllia.fidorial.server.registry.keys.worldgen;

import fr.euphyllia.fidorial.server.registry.ServerRegistryKey;
import fr.euphyllia.fidorial.server.registry.data.worldgen.DensityFunctionType;
import fr.fidorial.annotation.MinecraftData;
import fr.fidorial.registry.TypedKey;
import java.util.List;
import java.util.stream.Stream;
import net.kyori.adventure.key.KeyPattern;

/// Typed keys for entries in the `minecraft:worldgen/density_function_type` registry.
@MinecraftData
public final class DensityFunctionTypeKeys {
    /// Key for `minecraft:abs`.
    public static final TypedKey<DensityFunctionType> ABS = create("abs");

    /// Key for `minecraft:add`.
    public static final TypedKey<DensityFunctionType> ADD = create("add");

    /// Key for `minecraft:beardifier`.
    public static final TypedKey<DensityFunctionType> BEARDIFIER = create("beardifier");

    /// Key for `minecraft:blend_alpha`.
    public static final TypedKey<DensityFunctionType> BLEND_ALPHA = create("blend_alpha");

    /// Key for `minecraft:blend_density`.
    public static final TypedKey<DensityFunctionType> BLEND_DENSITY = create("blend_density");

    /// Key for `minecraft:blend_offset`.
    public static final TypedKey<DensityFunctionType> BLEND_OFFSET = create("blend_offset");

    /// Key for `minecraft:cache`.
    public static final TypedKey<DensityFunctionType> CACHE = create("cache");

    /// Key for `minecraft:ceil`.
    public static final TypedKey<DensityFunctionType> CEIL = create("ceil");

    /// Key for `minecraft:clamp`.
    public static final TypedKey<DensityFunctionType> CLAMP = create("clamp");

    /// Key for `minecraft:constant`.
    public static final TypedKey<DensityFunctionType> CONSTANT = create("constant");

    /// Key for `minecraft:cube`.
    public static final TypedKey<DensityFunctionType> CUBE = create("cube");

    /// Key for `minecraft:distance_to_point`.
    public static final TypedKey<DensityFunctionType> DISTANCE_TO_POINT = create("distance_to_point");

    /// Key for `minecraft:div`.
    public static final TypedKey<DensityFunctionType> DIV = create("div");

    /// Key for `minecraft:domain_warp`.
    public static final TypedKey<DensityFunctionType> DOMAIN_WARP = create("domain_warp");

    /// Key for `minecraft:end_outer_islands`.
    public static final TypedKey<DensityFunctionType> END_OUTER_ISLANDS = create("end_outer_islands");

    /// Key for `minecraft:find_top_surface`.
    public static final TypedKey<DensityFunctionType> FIND_TOP_SURFACE = create("find_top_surface");

    /// Key for `minecraft:floor`.
    public static final TypedKey<DensityFunctionType> FLOOR = create("floor");

    /// Key for `minecraft:gradient`.
    public static final TypedKey<DensityFunctionType> GRADIENT = create("gradient");

    /// Key for `minecraft:half_negative`.
    public static final TypedKey<DensityFunctionType> HALF_NEGATIVE = create("half_negative");

    /// Key for `minecraft:interval_select`.
    public static final TypedKey<DensityFunctionType> INTERVAL_SELECT = create("interval_select");

    /// Key for `minecraft:lerp`.
    public static final TypedKey<DensityFunctionType> LERP = create("lerp");

    /// Key for `minecraft:log`.
    public static final TypedKey<DensityFunctionType> LOG = create("log");

    /// Key for `minecraft:max`.
    public static final TypedKey<DensityFunctionType> MAX = create("max");

    /// Key for `minecraft:min`.
    public static final TypedKey<DensityFunctionType> MIN = create("min");

    /// Key for `minecraft:mul`.
    public static final TypedKey<DensityFunctionType> MUL = create("mul");

    /// Key for `minecraft:negate`.
    public static final TypedKey<DensityFunctionType> NEGATE = create("negate");

    /// Key for `minecraft:noise`.
    public static final TypedKey<DensityFunctionType> NOISE = create("noise");

    /// Key for `minecraft:old_blended_noise`.
    public static final TypedKey<DensityFunctionType> OLD_BLENDED_NOISE = create("old_blended_noise");

    /// Key for `minecraft:pow`.
    public static final TypedKey<DensityFunctionType> POW = create("pow");

    /// Key for `minecraft:quarter_negative`.
    public static final TypedKey<DensityFunctionType> QUARTER_NEGATIVE = create("quarter_negative");

    /// Key for `minecraft:range_choice`.
    public static final TypedKey<DensityFunctionType> RANGE_CHOICE = create("range_choice");

    /// Key for `minecraft:reciprocal`.
    public static final TypedKey<DensityFunctionType> RECIPROCAL = create("reciprocal");

    /// Key for `minecraft:round`.
    public static final TypedKey<DensityFunctionType> ROUND = create("round");

    /// Key for `minecraft:shift`.
    public static final TypedKey<DensityFunctionType> SHIFT = create("shift");

    /// Key for `minecraft:shift_a`.
    public static final TypedKey<DensityFunctionType> SHIFT_A = create("shift_a");

    /// Key for `minecraft:shift_b`.
    public static final TypedKey<DensityFunctionType> SHIFT_B = create("shift_b");

    /// Key for `minecraft:sign`.
    public static final TypedKey<DensityFunctionType> SIGN = create("sign");

    /// Key for `minecraft:slice`.
    public static final TypedKey<DensityFunctionType> SLICE = create("slice");

    /// Key for `minecraft:spline`.
    public static final TypedKey<DensityFunctionType> SPLINE = create("spline");

    /// Key for `minecraft:sqrt`.
    public static final TypedKey<DensityFunctionType> SQRT = create("sqrt");

    /// Key for `minecraft:square`.
    public static final TypedKey<DensityFunctionType> SQUARE = create("square");

    /// Key for `minecraft:squeeze`.
    public static final TypedKey<DensityFunctionType> SQUEEZE = create("squeeze");

    /// Key for `minecraft:sub`.
    public static final TypedKey<DensityFunctionType> SUB = create("sub");

    /// Key for `minecraft:truncate`.
    public static final TypedKey<DensityFunctionType> TRUNCATE = create("truncate");

    /// Key for `minecraft:upscale`.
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

    /// Returns a stream containing all keys declared by this class.
    ///
    /// @return a stream of registry keys
    public static Stream<TypedKey<DensityFunctionType>> values() {
        return VALUES.stream();
    }
}
