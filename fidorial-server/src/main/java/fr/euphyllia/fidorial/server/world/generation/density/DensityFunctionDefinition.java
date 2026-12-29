package fr.euphyllia.fidorial.server.world.generation.density;

import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import fr.euphyllia.fidorial.server.codecs.CommonCodecs;
import fr.euphyllia.fidorial.server.codecs.DispatchCodecs;
import fr.euphyllia.fidorial.server.codecs.RecordCodec;
import fr.euphyllia.fidorial.server.codecs.ReferenceCodecs;
import fr.euphyllia.fidorial.server.registry.ServerRegistryKey;
import fr.euphyllia.fidorial.server.registry.data.worldgen.DensityFunctionType;
import fr.euphyllia.fidorial.server.registry.keys.worldgen.DensityFunctionTypeKeys;
import fr.euphyllia.fidorial.server.world.generation.noise.NoiseDefinition;
import fr.euphyllia.fidorial.server.world.generation.value.HeightAnchor;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.world.dimension.DimensionTypeDefinition;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/// A density function as the data writes it: a number, the name of a function of the data, or one written in place.
public sealed interface DensityFunctionDefinition {

    Codec<DensityFunctionDefinition> CODEC = Codec.lazyInitialized(() -> {
        final List<DispatchCodecs.Typed<DensityFunctionType, DensityFunctionDefinition>> types = new ArrayList<>(List.of(
                DispatchCodecs.Typed.of(DensityFunctionTypeKeys.CONSTANT, Constant.class, Constant.CODEC),
                DispatchCodecs.Typed.of(DensityFunctionTypeKeys.POW, Pow.class, Pow.CODEC),
                DispatchCodecs.Typed.of(DensityFunctionTypeKeys.CLAMP, Clamp.class, Clamp.CODEC),
                DispatchCodecs.Typed.of(DensityFunctionTypeKeys.LERP, Lerp.class, Lerp.CODEC),
                DispatchCodecs.Typed.of(DensityFunctionTypeKeys.RANGE_CHOICE, RangeChoice.class, RangeChoice.CODEC),
                DispatchCodecs.Typed.of(DensityFunctionTypeKeys.INTERVAL_SELECT, IntervalSelect.class, IntervalSelect.CODEC),
                DispatchCodecs.Typed.of(DensityFunctionTypeKeys.SPLINE, Spline.class, Spline.CODEC),
                DispatchCodecs.Typed.of(DensityFunctionTypeKeys.GRADIENT, Gradient.class, Gradient.CODEC),
                DispatchCodecs.Typed.of(DensityFunctionTypeKeys.SLICE, Slice.class, Slice.CODEC),
                DispatchCodecs.Typed.of(DensityFunctionTypeKeys.DISTANCE_TO_POINT, DistanceToPoint.class, DistanceToPoint.CODEC),
                DispatchCodecs.Typed.of(DensityFunctionTypeKeys.DOMAIN_WARP, DomainWarp.class, DomainWarp.CODEC),
                DispatchCodecs.Typed.of(DensityFunctionTypeKeys.NOISE, Noise.class, Noise.CODEC),
                DispatchCodecs.Typed.of(DensityFunctionTypeKeys.OLD_BLENDED_NOISE, OldBlendedNoise.class, OldBlendedNoise.CODEC),
                DispatchCodecs.Typed.of(DensityFunctionTypeKeys.END_OUTER_ISLANDS, EndOuterIslands.class, MapCodec.unit(EndOuterIslands::new)),
                DispatchCodecs.Typed.of(DensityFunctionTypeKeys.CACHE, Cache.class, Cache.CODEC),
                DispatchCodecs.Typed.of(DensityFunctionTypeKeys.UPSCALE, Upscale.class, Upscale.CODEC),
                DispatchCodecs.Typed.of(DensityFunctionTypeKeys.FIND_TOP_SURFACE, FindTopSurface.class, FindTopSurface.CODEC),
                DispatchCodecs.Typed.of(DensityFunctionTypeKeys.BLEND_ALPHA, BlendAlpha.class, MapCodec.unit(BlendAlpha::new)),
                DispatchCodecs.Typed.of(DensityFunctionTypeKeys.BLEND_OFFSET, BlendOffset.class, MapCodec.unit(BlendOffset::new)),
                DispatchCodecs.Typed.of(DensityFunctionTypeKeys.BEARDIFIER, Beardifier.class, MapCodec.unit(Beardifier::new)),
                DispatchCodecs.Typed.of(DensityFunctionTypeKeys.BLEND_DENSITY, BlendDensity.class, BlendDensity.CODEC)));
        for (final Binary.Operation operation : Binary.Operation.values()) {
            types.add(DispatchCodecs.Typed.of(operation.type, Binary.class, binary -> binary.operation() == operation, Binary.codec(operation)));
        }
        for (final Unary.Operation operation : Unary.Operation.values()) {
            types.add(DispatchCodecs.Typed.of(operation.type, Unary.class, unary -> unary.operation() == operation, Unary.codec(operation)));
        }
        for (final Round.Operation operation : Round.Operation.values()) {
            types.add(DispatchCodecs.Typed.of(operation.type, Round.class, round -> round.operation() == operation, Round.codec(operation)));
        }
        for (final Shift.Kind kind : Shift.Kind.values()) {
            types.add(DispatchCodecs.Typed.of(kind.type, Shift.class, shift -> shift.kind() == kind, Shift.codec(kind)));
        }
        final Codec<DensityFunctionDefinition> typed = DispatchCodecs.byType(ServerRegistryKey.DENSITY_FUNCTION_TYPE, types);
        final Codec<DensityFunctionDefinition> direct = Codec.either(noiseValue(), typed).xmap(
                either -> either.map(Constant::new, function -> function),
                function -> function instanceof Constant(final float value) ? Either.left(value) : Either.right(function));
        return Codec.either(ReferenceCodecs.key(ServerRegistryKey.DENSITY_FUNCTION), direct).xmap(
                either -> either.map(Named::new, function -> function),
                function -> function instanceof Named(final TypedKey<DensityFunctionDefinition> id) ? Either.left(id) : Either.right(function));
    });

    Constant ZERO = new Constant(0.0F);

    record Named(TypedKey<DensityFunctionDefinition> id) implements DensityFunctionDefinition {
    }

    record Constant(float value) implements DensityFunctionDefinition {
        static final MapCodec<Constant> CODEC = RecordCodec.builder()
                .required("value", Constant::value, noiseValue())
                .buildMap(Constant::new);
    }

    record Binary(Operation operation, DensityFunctionDefinition left, DensityFunctionDefinition right) implements DensityFunctionDefinition {

        static MapCodec<Binary> codec(final Operation operation) {
            return RecordCodec.builder()
                    .<Binary, Operation>given(operation)
                    .required("left", Binary::left, DensityFunctionDefinition.CODEC)
                    .required("right", Binary::right, DensityFunctionDefinition.CODEC)
                    .buildMap(Binary::new);
        }

        public enum Operation {
            ADD(DensityFunctionTypeKeys.ADD),
            SUB(DensityFunctionTypeKeys.SUB),
            MUL(DensityFunctionTypeKeys.MUL),
            DIV(DensityFunctionTypeKeys.DIV),
            MIN(DensityFunctionTypeKeys.MIN),
            MAX(DensityFunctionTypeKeys.MAX);

            final TypedKey<DensityFunctionType> type;

            Operation(final TypedKey<DensityFunctionType> type) {
                this.type = type;
            }
        }
    }

    record Unary(Operation operation, DensityFunctionDefinition input) implements DensityFunctionDefinition {

        static MapCodec<Unary> codec(final Operation operation) {
            return RecordCodec.builder()
                    .<Unary, Operation>given(operation)
                    .required("input", Unary::input, DensityFunctionDefinition.CODEC)
                    .buildMap(Unary::new);
        }

        public enum Operation {
            ABS(DensityFunctionTypeKeys.ABS),
            SQUARE(DensityFunctionTypeKeys.SQUARE),
            CUBE(DensityFunctionTypeKeys.CUBE),
            SQRT(DensityFunctionTypeKeys.SQRT),
            HALF_NEGATIVE(DensityFunctionTypeKeys.HALF_NEGATIVE),
            QUARTER_NEGATIVE(DensityFunctionTypeKeys.QUARTER_NEGATIVE),
            RECIPROCAL(DensityFunctionTypeKeys.RECIPROCAL),
            NEGATE(DensityFunctionTypeKeys.NEGATE),
            SQUEEZE(DensityFunctionTypeKeys.SQUEEZE),
            LOG(DensityFunctionTypeKeys.LOG),
            SIGN(DensityFunctionTypeKeys.SIGN);

            final TypedKey<DensityFunctionType> type;

            Operation(final TypedKey<DensityFunctionType> type) {
                this.type = type;
            }
        }
    }

    record Round(Operation operation, DensityFunctionDefinition input, DensityFunctionDefinition multiple) implements DensityFunctionDefinition {

        static MapCodec<Round> codec(final Operation operation) {
            return RecordCodec.builder()
                    .<Round, Operation>given(operation)
                    .required("input", Round::input, DensityFunctionDefinition.CODEC)
                    .optional("multiple", Round::multiple, DensityFunctionDefinition.CODEC, new Constant(1.0F))
                    .buildMap(Round::new);
        }

        public enum Operation {
            FLOOR(DensityFunctionTypeKeys.FLOOR),
            ROUND(DensityFunctionTypeKeys.ROUND),
            CEIL(DensityFunctionTypeKeys.CEIL),
            TRUNCATE(DensityFunctionTypeKeys.TRUNCATE);

            final TypedKey<DensityFunctionType> type;

            Operation(final TypedKey<DensityFunctionType> type) {
                this.type = type;
            }
        }
    }

    record Pow(DensityFunctionDefinition base, DensityFunctionDefinition exponent) implements DensityFunctionDefinition {
        static final MapCodec<Pow> CODEC = RecordCodec.builder()
                .required("base", Pow::base, DensityFunctionDefinition.CODEC)
                .required("exponent", Pow::exponent, DensityFunctionDefinition.CODEC)
                .buildMap(Pow::new);
    }

    record Clamp(DensityFunctionDefinition input, float min, float max) implements DensityFunctionDefinition {
        static final MapCodec<Clamp> CODEC = RecordCodec.builder()
                .required("input", Clamp::input, DensityFunctionDefinition.CODEC)
                .required("min", Clamp::min, noiseValue())
                .required("max", Clamp::max, noiseValue())
                .buildMap(Clamp::new)
                .validate(CommonCodecs.check(clamp -> clamp.min() <= clamp.max(), clamp -> "Expected min to be at most max, got " + clamp.min() + " and " + clamp.max()));
    }

    record Lerp(DensityFunctionDefinition alpha, DensityFunctionDefinition first, DensityFunctionDefinition second) implements DensityFunctionDefinition {
        static final MapCodec<Lerp> CODEC = RecordCodec.builder()
                .required("alpha", Lerp::alpha, DensityFunctionDefinition.CODEC)
                .required("first", Lerp::first, DensityFunctionDefinition.CODEC)
                .required("second", Lerp::second, DensityFunctionDefinition.CODEC)
                .buildMap(Lerp::new);
    }

    record RangeChoice(DensityFunctionDefinition input, float minInclusive, float maxExclusive,
                       DensityFunctionDefinition whenInRange, DensityFunctionDefinition whenOutOfRange) implements DensityFunctionDefinition {
        static final MapCodec<RangeChoice> CODEC = RecordCodec.builder()
                .required("input", RangeChoice::input, DensityFunctionDefinition.CODEC)
                .required("min_inclusive", RangeChoice::minInclusive, noiseValue())
                .required("max_exclusive", RangeChoice::maxExclusive, noiseValue())
                .required("when_in_range", RangeChoice::whenInRange, DensityFunctionDefinition.CODEC)
                .required("when_out_of_range", RangeChoice::whenOutOfRange, DensityFunctionDefinition.CODEC)
                .buildMap(RangeChoice::new);
    }

    record IntervalSelect(DensityFunctionDefinition input, List<Float> thresholds, List<DensityFunctionDefinition> functions) implements DensityFunctionDefinition {
        static final MapCodec<IntervalSelect> CODEC = RecordCodec.builder()
                .required("input", IntervalSelect::input, DensityFunctionDefinition.CODEC)
                .required("thresholds", IntervalSelect::thresholds, noiseValue().listOf())
                .required("functions", IntervalSelect::functions, DensityFunctionDefinition.CODEC.listOf(2, Integer.MAX_VALUE))
                .buildMap(IntervalSelect::new)
                .validate(CommonCodecs.check(select -> select.thresholds().size() == select.functions().size() - 1,
                        select -> "Expected " + (select.functions().size() - 1) + " thresholds for " + select.functions().size()
                                + " functions, got " + select.thresholds().size()))
                .validate(CommonCodecs.check(select -> select.thresholds().equals(select.thresholds().stream().sorted().toList()),
                        select -> "Expected the thresholds in increasing order, got " + select.thresholds()));
    }

    record Spline(Curve spline) implements DensityFunctionDefinition {
        static final MapCodec<Spline> CODEC = RecordCodec.builder()
                .required("spline", Spline::spline, Curve.CODEC)
                .buildMap(Spline::new);

        public sealed interface Curve {

            Codec<Curve> CODEC = Codec.lazyInitialized(() -> Codec.either(Codec.FLOAT, Multipoint.CODEC).xmap(
                    either -> either.map(Flat::new, curve -> curve),
                    curve -> switch (curve) {
                        case Flat(final float value) -> Either.left(value);
                        case final Multipoint multipoint -> Either.right(multipoint);
                    }));
        }

        public record Flat(float value) implements Curve {
        }

        public record Multipoint(DensityFunctionDefinition coordinate, List<Point> points) implements Curve {
            static final Codec<Multipoint> CODEC = RecordCodec.builder()
                    .required("coordinate", Multipoint::coordinate, DensityFunctionDefinition.CODEC)
                    .required("points", Multipoint::points, Point.CODEC.listOf(1, Integer.MAX_VALUE))
                    .build(Multipoint::new);
        }

        public record Point(float location, Curve value, float derivative) {
            static final Codec<Point> CODEC = RecordCodec.builder()
                    .required("location", Point::location, Codec.FLOAT)
                    .required("value", Point::value, Curve.CODEC)
                    .required("derivative", Point::derivative, Codec.FLOAT)
                    .build(Point::new);
        }
    }

    record Gradient(Axis axis, Tiling tiling, HeightAnchor fromCoordinate, HeightAnchor toCoordinate, float fromValue, float toValue)
            implements DensityFunctionDefinition {
        static final MapCodec<Gradient> CODEC = RecordCodec.builder()
                .required("axis", Gradient::axis, Axis.CODEC)
                .optional("tiling", Gradient::tiling, Tiling.CODEC, Tiling.CLAMP_TO_EDGE)
                .required("from_coordinate", Gradient::fromCoordinate, HeightAnchor.COORDINATE_CODEC)
                .required("to_coordinate", Gradient::toCoordinate, HeightAnchor.COORDINATE_CODEC)
                .required("from_value", Gradient::fromValue, noiseValue())
                .required("to_value", Gradient::toValue, noiseValue())
                .buildMap(Gradient::new)
                .validate(CommonCodecs.check(gradient -> !gradient.fromCoordinate().equals(gradient.toCoordinate()),
                        gradient -> "Expected different from and to coordinates, got " + gradient.fromCoordinate() + " twice"))
                .validate(CommonCodecs.check(gradient -> gradient.axis() == Axis.Y
                                || gradient.fromCoordinate() instanceof HeightAnchor.Absolute && gradient.toCoordinate() instanceof HeightAnchor.Absolute,
                        gradient -> "Expected plain coordinates on the " + gradient.axis() + " axis, got " + gradient.fromCoordinate()
                                + " and " + gradient.toCoordinate()));

        public enum Tiling {
            CLAMP_TO_EDGE,
            REPEAT,
            MIRRORED_REPEAT;

            static final Codec<Tiling> CODEC = lowerCaseNames(values(), "tiling");
        }
    }

    record Slice(Axis axis, int coordinate, DensityFunctionDefinition input) implements DensityFunctionDefinition {
        static final MapCodec<Slice> CODEC = RecordCodec.builder()
                .required("axis", Slice::axis, Axis.CODEC)
                .required("coordinate", Slice::coordinate, Codec.INT)
                .required("input", Slice::input, DensityFunctionDefinition.CODEC)
                .buildMap(Slice::new);
    }

    record DistanceToPoint(BlockPosition point, Metric metric) implements DensityFunctionDefinition {
        static final MapCodec<DistanceToPoint> CODEC = RecordCodec.builder()
                .required("point", DistanceToPoint::point, CommonCodecs.BLOCK_POSITION)
                .required("metric", DistanceToPoint::metric, Metric.CODEC)
                .buildMap(DistanceToPoint::new);

        public enum Metric {
            EUCLIDEAN,
            EUCLIDEAN_SQUARED,
            MANHATTAN,
            CHEBYSHEV;

            static final Codec<Metric> CODEC = lowerCaseNames(values(), "distance metric");
        }
    }

    record DomainWarp(DensityFunctionDefinition input, DensityFunctionDefinition offsetX, DensityFunctionDefinition offsetY,
                      DensityFunctionDefinition offsetZ) implements DensityFunctionDefinition {
        static final MapCodec<DomainWarp> CODEC = RecordCodec.builder()
                .required("input", DomainWarp::input, DensityFunctionDefinition.CODEC)
                .optional("offset_x", DomainWarp::offsetX, DensityFunctionDefinition.CODEC, ZERO)
                .optional("offset_y", DomainWarp::offsetY, DensityFunctionDefinition.CODEC, ZERO)
                .optional("offset_z", DomainWarp::offsetZ, DensityFunctionDefinition.CODEC, ZERO)
                .buildMap(DomainWarp::new)
                .validate(CommonCodecs.check(warp -> !(warp.offsetX().equals(ZERO) && warp.offsetY().equals(ZERO) && warp.offsetZ().equals(ZERO)),
                        _ -> "Expected at least one of offset_x, offset_y and offset_z"));
    }

    record Noise(TypedKey<NoiseDefinition> noise, double xzScale, double yScale, DensityFunctionDefinition shiftX,
                 DensityFunctionDefinition shiftY, DensityFunctionDefinition shiftZ) implements DensityFunctionDefinition {
        static final MapCodec<Noise> CODEC = RecordCodec.builder()
                .required("noise", Noise::noise, ReferenceCodecs.key(ServerRegistryKey.NOISE))
                .required("xz_scale", Noise::xzScale, Codec.DOUBLE)
                .required("y_scale", Noise::yScale, Codec.DOUBLE)
                .optional("shift_x", Noise::shiftX, DensityFunctionDefinition.CODEC, ZERO)
                .optional("shift_y", Noise::shiftY, DensityFunctionDefinition.CODEC, ZERO)
                .optional("shift_z", Noise::shiftZ, DensityFunctionDefinition.CODEC, ZERO)
                .buildMap(Noise::new);
    }

    record Shift(Kind kind, TypedKey<NoiseDefinition> noise) implements DensityFunctionDefinition {

        static MapCodec<Shift> codec(final Kind kind) {
            return RecordCodec.builder()
                    .<Shift, Kind>given(kind)
                    .required("noise", Shift::noise, ReferenceCodecs.key(ServerRegistryKey.NOISE))
                    .buildMap(Shift::new);
        }

        public enum Kind {
            SHIFT_A(DensityFunctionTypeKeys.SHIFT_A),
            SHIFT_B(DensityFunctionTypeKeys.SHIFT_B),
            SHIFT(DensityFunctionTypeKeys.SHIFT);

            final TypedKey<DensityFunctionType> type;

            Kind(final TypedKey<DensityFunctionType> type) {
                this.type = type;
            }
        }
    }

    record OldBlendedNoise(double xzScale, double yScale, double xzFactor, double yFactor, double smearScaleMultiplier)
            implements DensityFunctionDefinition {
        static final MapCodec<OldBlendedNoise> CODEC = RecordCodec.builder()
                .required("xz_scale", OldBlendedNoise::xzScale, blendedScale())
                .required("y_scale", OldBlendedNoise::yScale, blendedScale())
                .required("xz_factor", OldBlendedNoise::xzFactor, blendedScale())
                .required("y_factor", OldBlendedNoise::yFactor, blendedScale())
                .required("smear_scale_multiplier", OldBlendedNoise::smearScaleMultiplier, Codec.doubleRange(1.0, 8.0))
                .buildMap(OldBlendedNoise::new);

        private static Codec<Double> blendedScale() {
            return Codec.doubleRange(0.001, 1000.0);
        }
    }

    record EndOuterIslands() implements DensityFunctionDefinition {
    }

    record Cache(DensityFunctionDefinition input) implements DensityFunctionDefinition {
        static final MapCodec<Cache> CODEC = RecordCodec.builder()
                .required("input", Cache::input, DensityFunctionDefinition.CODEC)
                .buildMap(Cache::new);
    }

    record Upscale(DensityFunctionDefinition input, Grid x, Grid y, Grid z) implements DensityFunctionDefinition {
        static final MapCodec<Upscale> CODEC = RecordCodec.builder()
                .required("input", Upscale::input, DensityFunctionDefinition.CODEC)
                .required("x", Upscale::x, Grid.CODEC)
                .required("y", Upscale::y, Grid.CODEC)
                .required("z", Upscale::z, Grid.CODEC)
                .buildMap(Upscale::new);

        public record Grid(Mode mode, int cellSize) {
            static final Codec<Grid> CODEC = RecordCodec.builder()
                    .required("mode", Grid::mode, Mode.CODEC)
                    .required("cell_size", Grid::cellSize, Codec.intRange(1, 64))
                    .build(Grid::new);
        }

        public enum Mode {
            NEAREST_NEIGHBOR,
            INTERPOLATE_LINEAR,
            INTERPOLATE_COSINE,
            INTERPOLATE_CUBIC,
            B_SPLINE_CUBIC;

            static final Codec<Mode> CODEC = lowerCaseNames(values(), "upscale mode");
        }
    }

    record FindTopSurface(DensityFunctionDefinition density, DensityFunctionDefinition upperBound, int lowerBound, int cellHeight)
            implements DensityFunctionDefinition {
        static final MapCodec<FindTopSurface> CODEC = RecordCodec.builder()
                .required("density", FindTopSurface::density, DensityFunctionDefinition.CODEC)
                .required("upper_bound", FindTopSurface::upperBound, DensityFunctionDefinition.CODEC)
                .required("lower_bound", FindTopSurface::lowerBound,
                        Codec.intRange(DimensionTypeDefinition.LOWEST_Y * 2, DimensionTypeDefinition.HIGHEST_Y * 2))
                .required("cell_height", FindTopSurface::cellHeight, CommonCodecs.POSITIVE_INT)
                .buildMap(FindTopSurface::new);
    }

    record BlendAlpha() implements DensityFunctionDefinition {
    }

    record BlendOffset() implements DensityFunctionDefinition {
    }

    record Beardifier() implements DensityFunctionDefinition {
    }

    record BlendDensity(DensityFunctionDefinition input) implements DensityFunctionDefinition {
        static final MapCodec<BlendDensity> CODEC = RecordCodec.builder()
                .required("input", BlendDensity::input, DensityFunctionDefinition.CODEC)
                .buildMap(BlendDensity::new);
    }

    enum Axis {
        X,
        Y,
        Z;

        static final Codec<Axis> CODEC = lowerCaseNames(values(), "axis");
    }

    private static Codec<Float> noiseValue() {
        return Codec.floatRange(-1000000.0F, 1000000.0F);
    }

    private static <E extends Enum<E>> Codec<E> lowerCaseNames(final E[] values, final String what) {
        return CommonCodecs.byId(values, value -> value.name().toLowerCase(Locale.ROOT), what);
    }
}
