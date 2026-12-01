package fr.euphyllia.fidorial.server.world.generation.density;

import fr.euphyllia.fidorial.server.registry.keys.worldgen.NoiseKeys;
import fr.euphyllia.fidorial.server.world.generation.data.HeightContext;
import fr.euphyllia.fidorial.server.world.generation.data.WorldgenData;
import fr.euphyllia.fidorial.server.world.generation.noise.BlendedTerrainNoise;
import fr.euphyllia.fidorial.server.world.generation.noise.NoiseDefinition;
import fr.euphyllia.fidorial.server.world.generation.noise.NoiseField;
import fr.euphyllia.fidorial.server.world.generation.random.BitRandom;
import fr.euphyllia.fidorial.server.world.generation.random.LegacyRandom;
import fr.euphyllia.fidorial.server.world.generation.random.PositionalRandom;
import fr.euphyllia.fidorial.server.world.generation.value.Values;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.registry.TypedKey;
import net.kyori.adventure.key.Key;

import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Compiles the density functions of a world: every function of the data, a named one or one written inline, is
 * turned into a tree of {@link Density} nodes, with the noises drawn from the seed of the world.
 *
 * <p>A named function is compiled once, so that all the places using it share its caches. Where a function that
 * depends on the height uses one that does not, the latter is cached by column: it is computed once for the whole
 * column instead of once per block.</p>
 *
 * <p>Compiling is not thread-safe; once everything is compiled, the program and its functions are immutable and
 * every thread evaluates them with its own {@linkplain #context() context}.</p>
 */
public final class DensityProgram {

    private static final Key TERRAIN_SEED = Key.key("terrain");

    private final WorldgenData data;
    private final HeightContext heights;
    private final PositionalRandom random;
    private final long seed;
    private final Map<TypedKey<DensityFunctionDefinition>, Density> named = new HashMap<>();
    private final Set<TypedKey<DensityFunctionDefinition>> compiling = new HashSet<>();
    private final Map<TypedKey<NoiseDefinition>, NoiseField> noises = new HashMap<>();
    private final Map<Density, Density> columnCaches = new IdentityHashMap<>();
    private final ThreadLocal<DensityContext> contexts = ThreadLocal.withInitial(this::newContext);
    private int cacheSlots;
    private int gridSlots;

    /**
     * @param data    where the named functions and noises are read
     * @param heights the vertical extent heights are resolved against
     * @param random  the positional factory of the world seed
     * @param seed    the world seed
     */
    public DensityProgram(final WorldgenData data, final HeightContext heights, final PositionalRandom random, final long seed) {
        this.data = data;
        this.heights = heights;
        this.random = random;
        this.seed = seed;
    }

    public HeightContext heights() {
        return heights;
    }

    /**
     * {@return the context of the calling thread}
     */
    public DensityContext context() {
        return contexts.get();
    }

    /**
     * {@return a new, empty context, for a caller that manages its own}
     */
    public synchronized DensityContext newContext() {
        return new DensityContext(cacheSlots, gridSlots);
    }

    /**
     * {@return the noise of an identifier, built once from the world seed}
     */
    public synchronized NoiseField noise(final TypedKey<NoiseDefinition> id) {
        final NoiseField known = noises.get(id);
        if (known != null) {
            return known;
        }
        final NoiseDefinition definition = NoiseDefinition.parse(data.get(id));
        final NoiseField created;
        // the climate noises of the nether are built from a stream of the world seed itself, one after the other
        if (id.equals(NoiseKeys.NETHER_TEMPERATURE)) {
            created = definition.createSequential(new LegacyRandom(seed));
        } else if (id.equals(NoiseKeys.NETHER_VEGETATION)) {
            created = definition.createSequential(new LegacyRandom(seed + 1L));
        } else {
            created = definition.create(random.named(id.key()));
        }
        noises.put(id, created);
        return created;
    }

    /**
     * {@return the stream the terrain noise is drawn from}: a legacy factory seeds it with the world seed itself
     */
    private BitRandom terrainRandom() {
        return random instanceof PositionalRandom.Legacy ? new LegacyRandom(seed) : random.named(TERRAIN_SEED);
    }

    /**
     * {@return a named function, compiled on first use}
     */
    public synchronized Density named(final TypedKey<DensityFunctionDefinition> id) {
        final Density known = named.get(id);
        if (known != null) {
            return known;
        }
        if (!compiling.add(id)) {
            throw new IllegalStateException("The density function " + id.key().asString() + " refers to itself");
        }
        try {
            final Density compiled = compile(Values.decode(DensityFunctionDefinition.CODEC, data.get(id)));
            named.put(id, compiled);
            return compiled;
        } finally {
            compiling.remove(id);
        }
    }

    private static Density constant(final float value) {
        return new DensityNodes.Constant(value);
    }

    private static boolean isConstant(final Density function, final float value) {
        return function instanceof final DensityNodes.Constant constant && constant.value == value;
    }

    private static float valueOf(final Density function) {
        return ((DensityNodes.Constant) function).value;
    }

    /**
     * {@return the child, cached by column when it is worth it: it does not depend on the height but what uses it
     * does, and it does more than read a constant}
     */
    private Density adopt(final Density child, final int parentAxes) {
        if ((parentAxes & Density.Y) == 0 || (child.axes() & Density.Y) != 0 || child.isConstant()
                || child instanceof DensityNodes.Cache || child instanceof DensityNodes.Gradient) {
            return child;
        }
        return columnCaches.computeIfAbsent(child, value -> new DensityNodes.Cache(value, cacheSlots++));
    }

    /**
     * {@return a function: a number, the identifier of a named function, or an inline definition}
     */
    public synchronized Density compile(final DensityFunctionDefinition definition) {
        return switch (definition) {
            case DensityFunctionDefinition.Named(final TypedKey<DensityFunctionDefinition> id) -> named(id);
            case DensityFunctionDefinition.Constant(final float value) -> constant(value);
            case DensityFunctionDefinition.Binary(final DensityFunctionDefinition.Binary.Operation operation,
                                                  final DensityFunctionDefinition left, final DensityFunctionDefinition right) ->
                    binary(operation, compile(left), compile(right));
            case DensityFunctionDefinition.Unary(final DensityFunctionDefinition.Unary.Operation operation, final DensityFunctionDefinition input) ->
                    unary(unaryKind(operation), compile(input));
            case DensityFunctionDefinition.Round(final DensityFunctionDefinition.Round.Operation operation,
                                                 final DensityFunctionDefinition input, final DensityFunctionDefinition multiple) ->
                    round(roundKind(operation), compile(input), compile(multiple));
            case DensityFunctionDefinition.Pow(final DensityFunctionDefinition base, final DensityFunctionDefinition exponent) ->
                    pow(compile(base), compile(exponent));
            case DensityFunctionDefinition.Clamp(final DensityFunctionDefinition input, final float min, final float max) -> {
                final Density compiled = compile(input);
                yield compiled.isConstant() ? constant(Math.clamp(valueOf(compiled), min, max)) : new DensityNodes.Clamp(compiled, min, max);
            }
            case DensityFunctionDefinition.Lerp(final DensityFunctionDefinition alpha, final DensityFunctionDefinition first,
                                                final DensityFunctionDefinition second) -> lerp(compile(alpha), compile(first), compile(second));
            case final DensityFunctionDefinition.RangeChoice choice -> rangeChoice(choice);
            case final DensityFunctionDefinition.IntervalSelect select -> intervalSelect(select);
            case DensityFunctionDefinition.Spline(final DensityFunctionDefinition.Spline.Curve spline) -> {
                final SplineDensity.Curve curve = curve(spline);
                yield curve instanceof SplineDensity.Flat(final float value) ? constant(value) : new SplineDensity(curve);
            }
            case final DensityFunctionDefinition.Gradient gradient -> gradient(gradient);
            case DensityFunctionDefinition.Slice(final DensityFunctionDefinition.Axis axis, final int coordinate, final DensityFunctionDefinition input) ->
                    new DensityNodes.Slice(compile(input), axis(axis), coordinate);
            case DensityFunctionDefinition.DistanceToPoint(final BlockPosition point, final DensityFunctionDefinition.DistanceToPoint.Metric metric) ->
                    new DensityNodes.DistanceToPoint(metric(metric), point.blockX(), point.blockY(), point.blockZ());
            case DensityFunctionDefinition.DomainWarp(final DensityFunctionDefinition input, final DensityFunctionDefinition offsetX,
                                                      final DensityFunctionDefinition offsetY, final DensityFunctionDefinition offsetZ) ->
                    new DensityNodes.DomainWarp(compile(input), compile(offsetX), compile(offsetY), compile(offsetZ));
            case final DensityFunctionDefinition.Noise noise -> noise(noise);
            case DensityFunctionDefinition.Shift(final DensityFunctionDefinition.Shift.Kind kind, final TypedKey<NoiseDefinition> noise) ->
                    new DensityNodes.Shift(noise(noise), shiftKind(kind));
            case final DensityFunctionDefinition.OldBlendedNoise blended -> new DensityNodes.Blended(new BlendedTerrainNoise(terrainRandom(),
                    blended.xzScale(), blended.yScale(), blended.xzFactor(), blended.yFactor(), blended.smearScaleMultiplier()));
            case DensityFunctionDefinition.EndOuterIslands() -> new OuterIslands(seed);
            case DensityFunctionDefinition.Cache(final DensityFunctionDefinition input) -> {
                final Density compiled = compile(input);
                yield compiled.isConstant() || compiled instanceof DensityNodes.Cache ? compiled : new DensityNodes.Cache(compiled, cacheSlots++);
            }
            case DensityFunctionDefinition.Upscale(final DensityFunctionDefinition input, final DensityFunctionDefinition.Upscale.Grid x,
                                                   final DensityFunctionDefinition.Upscale.Grid y, final DensityFunctionDefinition.Upscale.Grid z) ->
                    upscale(compile(input), grid(x), grid(y), grid(z));
            case DensityFunctionDefinition.FindTopSurface(final DensityFunctionDefinition density, final DensityFunctionDefinition upperBound,
                                                          final int lowerBound, final int cellHeight) ->
                    new DensityNodes.FindTopSurface(compile(density), adopt(compile(upperBound), Density.XYZ), lowerBound, cellHeight);
            // nothing is blended with older terrain and no structure adapts it: these keep their neutral value
            case DensityFunctionDefinition.BlendAlpha() -> constant(1.0F);
            case DensityFunctionDefinition.BlendOffset(), DensityFunctionDefinition.Beardifier() -> constant(0.0F);
            case DensityFunctionDefinition.BlendDensity(final DensityFunctionDefinition input) -> compile(input);
        };
    }

    private Density pow(final Density base, final Density exponent) {
        if (exponent.isConstant()) {
            final float power = valueOf(exponent);
            if (power == 0.5F) {
                return unary(DensityNodes.UnaryKind.SQRT, base);
            }
            if (power == 2.0F) {
                return unary(DensityNodes.UnaryKind.SQUARE, base);
            }
            if (power == 3.0F) {
                return unary(DensityNodes.UnaryKind.CUBE, base);
            }
        }
        final int axes = base.axes() | exponent.axes();
        return new DensityNodes.Pow(adopt(base, axes), adopt(exponent, axes));
    }

    private Density round(final DensityNodes.RoundKind kind, final Density input, final Density multiple) {
        if (input.isConstant() && multiple.isConstant()) {
            return constant(kind.apply(valueOf(input), valueOf(multiple)));
        }
        final int axes = input.axes() | multiple.axes();
        return new DensityNodes.Round(kind, adopt(input, axes), adopt(multiple, axes));
    }

    private Density rangeChoice(final DensityFunctionDefinition.RangeChoice choice) {
        final Density input = compile(choice.input());
        final Density inRange = compile(choice.whenInRange());
        final Density outOfRange = compile(choice.whenOutOfRange());
        final int axes = input.axes() | inRange.axes() | outOfRange.axes();
        return new DensityNodes.RangeChoice(adopt(input, axes), choice.minInclusive(), choice.maxExclusive(), adopt(inRange, axes),
                adopt(outOfRange, axes));
    }

    private Density noise(final DensityFunctionDefinition.Noise definition) {
        final Density shiftX = compile(definition.shiftX());
        final Density shiftY = compile(definition.shiftY());
        final Density shiftZ = compile(definition.shiftZ());
        final DensityNodes.Noise noise = new DensityNodes.Noise(noise(definition.noise()), definition.xzScale(), definition.yScale(),
                shiftX, shiftY, shiftZ);
        final int axes = noise.axes();
        return new DensityNodes.Noise(noise.noise, definition.xzScale(), definition.yScale(), adopt(shiftX, axes), adopt(shiftY, axes),
                adopt(shiftZ, axes));
    }

    private Density upscale(final Density input, final UpscaleDensity.Axis x, final UpscaleDensity.Axis y, final UpscaleDensity.Axis z) {
        if (input.isConstant()) {
            return input;
        }
        return new UpscaleDensity(input, gridSlots++, x, y, z);
    }

    private static UpscaleDensity.Axis grid(final DensityFunctionDefinition.Upscale.Grid grid) {
        final UpscaleDensity.Mode mode = switch (grid.mode()) {
            case NEAREST_NEIGHBOR -> UpscaleDensity.Mode.NEAREST_NEIGHBOR;
            case INTERPOLATE_LINEAR -> UpscaleDensity.Mode.INTERPOLATE_LINEAR;
            case INTERPOLATE_COSINE -> UpscaleDensity.Mode.INTERPOLATE_COSINE;
            case INTERPOLATE_CUBIC -> UpscaleDensity.Mode.INTERPOLATE_CUBIC;
            case B_SPLINE_CUBIC -> UpscaleDensity.Mode.B_SPLINE_CUBIC;
        };
        return new UpscaleDensity.Axis(mode, grid.cellSize());
    }

    private static int axis(final DensityFunctionDefinition.Axis axis) {
        return switch (axis) {
            case X -> Density.X;
            case Y -> Density.Y;
            case Z -> Density.Z;
        };
    }

    private static DensityNodes.DistanceToPoint.Metric metric(final DensityFunctionDefinition.DistanceToPoint.Metric metric) {
        return switch (metric) {
            case EUCLIDEAN -> DensityNodes.DistanceToPoint.Metric.EUCLIDEAN;
            case EUCLIDEAN_SQUARED -> DensityNodes.DistanceToPoint.Metric.EUCLIDEAN_SQUARED;
            case MANHATTAN -> DensityNodes.DistanceToPoint.Metric.MANHATTAN;
            case CHEBYSHEV -> DensityNodes.DistanceToPoint.Metric.CHEBYSHEV;
        };
    }

    private static DensityNodes.Shift.Kind shiftKind(final DensityFunctionDefinition.Shift.Kind kind) {
        return switch (kind) {
            case SHIFT_A -> DensityNodes.Shift.Kind.A;
            case SHIFT_B -> DensityNodes.Shift.Kind.B;
            case SHIFT -> DensityNodes.Shift.Kind.ALL;
        };
    }

    private static DensityNodes.UnaryKind unaryKind(final DensityFunctionDefinition.Unary.Operation operation) {
        return switch (operation) {
            case ABS -> DensityNodes.UnaryKind.ABS;
            case SQUARE -> DensityNodes.UnaryKind.SQUARE;
            case CUBE -> DensityNodes.UnaryKind.CUBE;
            case SQRT -> DensityNodes.UnaryKind.SQRT;
            case HALF_NEGATIVE -> DensityNodes.UnaryKind.HALF_NEGATIVE;
            case QUARTER_NEGATIVE -> DensityNodes.UnaryKind.QUARTER_NEGATIVE;
            case RECIPROCAL -> DensityNodes.UnaryKind.RECIPROCAL;
            case NEGATE -> DensityNodes.UnaryKind.NEGATE;
            case SQUEEZE -> DensityNodes.UnaryKind.SQUEEZE;
            case LOG -> DensityNodes.UnaryKind.LOG;
            case SIGN -> DensityNodes.UnaryKind.SIGN;
        };
    }

    private static DensityNodes.RoundKind roundKind(final DensityFunctionDefinition.Round.Operation operation) {
        return switch (operation) {
            case FLOOR -> DensityNodes.RoundKind.FLOOR;
            case ROUND -> DensityNodes.RoundKind.ROUND;
            case CEIL -> DensityNodes.RoundKind.CEIL;
            case TRUNCATE -> DensityNodes.RoundKind.TRUNCATE;
        };
    }

    private Density gradient(final DensityFunctionDefinition.Gradient gradient) {
        final DensityNodes.Gradient.Tiling tiling = switch (gradient.tiling()) {
            case CLAMP_TO_EDGE -> DensityNodes.Gradient.Tiling.CLAMP;
            case REPEAT -> DensityNodes.Gradient.Tiling.REPEAT;
            case MIRRORED_REPEAT -> DensityNodes.Gradient.Tiling.MIRROR;
        };
        return new DensityNodes.Gradient(axis(gradient.axis()), tiling, gradient.fromCoordinate().resolve(heights),
                gradient.toCoordinate().resolve(heights), gradient.fromValue(), gradient.toValue());
    }

    private Density lerp(final Density alpha, final Density first, final Density second) {
        if (alpha.isConstant()) {
            final float t = valueOf(alpha);
            if (t == 0.0F) {
                return first;
            }
            if (t == 1.0F) {
                return second;
            }
        }
        final int axes = alpha.axes() | first.axes() | second.axes();
        return new DensityNodes.Lerp(adopt(alpha, axes), adopt(first, axes), adopt(second, axes));
    }

    private Density intervalSelect(final DensityFunctionDefinition.IntervalSelect select) {
        final Density input = compile(select.input());
        final float[] thresholds = new float[select.thresholds().size()];
        for (int i = 0; i < thresholds.length; i++) {
            thresholds[i] = select.thresholds().get(i);
        }
        final Density[] functions = new Density[select.functions().size()];
        int axes = input.axes();
        for (int i = 0; i < functions.length; i++) {
            functions[i] = compile(select.functions().get(i));
            axes |= functions[i].axes();
        }
        for (int i = 0; i < functions.length; i++) {
            functions[i] = adopt(functions[i], axes);
        }
        return new DensityNodes.IntervalSelect(adopt(input, axes), thresholds, functions);
    }

    private SplineDensity.Curve curve(final DensityFunctionDefinition.Spline.Curve curve) {
        return switch (curve) {
            case DensityFunctionDefinition.Spline.Flat(final float value) -> new SplineDensity.Flat(value);
            case DensityFunctionDefinition.Spline.Multipoint(final DensityFunctionDefinition coordinate,
                                                             final List<DensityFunctionDefinition.Spline.Point> points) -> {
                final float[] locations = new float[points.size()];
                final float[] slopes = new float[points.size()];
                final SplineDensity.Curve[] values = new SplineDensity.Curve[points.size()];
                for (int i = 0; i < locations.length; i++) {
                    final DensityFunctionDefinition.Spline.Point point = points.get(i);
                    locations[i] = point.location();
                    slopes[i] = point.derivative();
                    values[i] = curve(point.value());
                }
                yield new SplineDensity.Multipoint(compile(coordinate), locations, values, slopes);
            }
        };
    }

    private static Density unary(final DensityNodes.UnaryKind kind, final Density input) {
        if (input.isConstant()) {
            return constant(kind.apply(valueOf(input)));
        }
        return new DensityNodes.Unary(kind, input, kind.range(input.min(), input.max()));
    }

    private Density binary(final DensityFunctionDefinition.Binary.Operation operation, final Density left, final Density right) {
        if (left.isConstant() && right.isConstant()) {
            final float a = valueOf(left);
            final float b = valueOf(right);
            return constant(switch (operation) {
                case ADD -> a + b;
                case SUB -> a - b;
                case MUL -> a * b;
                // dividing by a constant multiplies by its reciprocal
                case DIV -> a * (1.0F / b);
                case MIN -> Math.min(a, b);
                case MAX -> Math.max(a, b);
            });
        }
        final int axes = left.axes() | right.axes();
        final Density l = adopt(left, axes);
        final Density r = adopt(right, axes);
        return switch (operation) {
            case ADD -> {
                if (left.isConstant()) {
                    yield isConstant(left, 0.0F) ? right : new DensityNodes.AddConstant(r, valueOf(left));
                }
                if (right.isConstant()) {
                    yield isConstant(right, 0.0F) ? left : new DensityNodes.AddConstant(l, valueOf(right));
                }
                yield new DensityNodes.Add(l, r);
            }
            case SUB -> {
                if (left.isConstant()) {
                    yield new DensityNodes.ConstantMinus(valueOf(left), r);
                }
                if (right.isConstant()) {
                    yield new DensityNodes.AddConstant(l, -valueOf(right));
                }
                yield new DensityNodes.Sub(l, r);
            }
            case MUL -> {
                if (left.isConstant()) {
                    yield new DensityNodes.MulConstant(r, valueOf(left));
                }
                if (right.isConstant()) {
                    yield new DensityNodes.MulConstant(l, valueOf(right));
                }
                yield new DensityNodes.Mul(l, r, DensityNodes.productRange(left.min(), left.max(), right.min(), right.max()));
            }
            case DIV -> {
                if (right.isConstant()) {
                    yield new DensityNodes.MulConstant(l, 1.0F / valueOf(right));
                }
                final float[] reciprocal = DensityNodes.UnaryKind.RECIPROCAL.range(right.min(), right.max());
                final float[] range = DensityNodes.productRange(left.min(), left.max(), reciprocal[0], reciprocal[1]);
                if (left.isConstant()) {
                    yield new DensityNodes.ConstantOver(valueOf(left), r, range[0], range[1]);
                }
                yield new DensityNodes.Div(l, r, range[0], range[1]);
            }
            case MIN -> {
                if (left.max() < right.min()) {
                    yield left;
                }
                if (right.max() < left.min()) {
                    yield right;
                }
                if (left.isConstant()) {
                    yield new DensityNodes.MinConstant(r, valueOf(left));
                }
                if (right.isConstant()) {
                    yield new DensityNodes.MinConstant(l, valueOf(right));
                }
                yield new DensityNodes.Min(l, r);
            }
            case MAX -> {
                if (left.min() > right.max()) {
                    yield left;
                }
                if (right.min() > left.max()) {
                    yield right;
                }
                if (left.isConstant()) {
                    yield new DensityNodes.MaxConstant(r, valueOf(left));
                }
                if (right.isConstant()) {
                    yield new DensityNodes.MaxConstant(l, valueOf(right));
                }
                yield new DensityNodes.Max(l, r);
            }
        };
    }
}
