package fr.euphyllia.fidorial.server.world.generation.value;

import com.google.common.base.Preconditions;
import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import fr.euphyllia.fidorial.server.codecs.CommonCodecs;
import fr.euphyllia.fidorial.server.codecs.DispatchCodecs;
import fr.euphyllia.fidorial.server.codecs.RecordCodec;
import fr.euphyllia.fidorial.server.registry.ServerRegistryKey;
import fr.euphyllia.fidorial.server.registry.keys.worldgen.FloatProviderTypeKeys;
import fr.euphyllia.fidorial.server.world.generation.random.BitRandom;

import java.util.List;

/**
 * A float drawn from a stream: a constant, a uniform pick, a trapezoid or a clamped normal value.
 */
public sealed interface FloatSource {

    Codec<FloatSource> CODEC = Codec.lazyInitialized(() -> {
        final Codec<FloatSource> typed = DispatchCodecs.byType(ServerRegistryKey.FLOAT_PROVIDER_TYPE, List.of(
                DispatchCodecs.Typed.of(FloatProviderTypeKeys.CONSTANT, Constant.class, Constant.CODEC),
                DispatchCodecs.Typed.of(FloatProviderTypeKeys.UNIFORM, Uniform.class, Uniform.CODEC),
                DispatchCodecs.Typed.of(FloatProviderTypeKeys.TRAPEZOID, Trapezoid.class, Trapezoid.CODEC),
                DispatchCodecs.Typed.of(FloatProviderTypeKeys.CLAMPED_NORMAL, ClampedNormal.class, ClampedNormal.CODEC)));
        return Codec.either(Codec.FLOAT, typed).xmap(
                either -> either.map(Constant::new, source -> source),
                source -> source instanceof Constant(final float value) ? Either.left(value) : Either.right(source));
    });

    float sample(BitRandom random);

    float min();

    float max();

    static FloatSource constant(final float value) {
        return new Constant(value);
    }

    static Codec<FloatSource> codec(final float min, final float max) {
        return CODEC.validate(CommonCodecs.check(
                source -> source.min() >= min && source.max() <= max,
                source -> "Float source spans [" + source.min() + ", " + source.max() + "], outside [" + min + ", " + max + "]"));
    }

    static Codec<FloatSource> codec(final float min) {
        return CODEC.validate(CommonCodecs.check(
                source -> source.min() >= min,
                source -> "Float source starts at " + source.min() + ", below " + min));
    }

    record Constant(float value) implements FloatSource {
        static final MapCodec<Constant> CODEC = RecordCodec.builder(Constant.class)
                .required("value", Constant::value, Codec.FLOAT)
                .buildMap();

        @Override
        public float sample(final BitRandom random) {
            return value;
        }

        @Override
        public float min() {
            return value;
        }

        @Override
        public float max() {
            return value;
        }
    }

    record Uniform(float minInclusive, float maxExclusive) implements FloatSource {
        static final MapCodec<Uniform> CODEC = RecordCodec.builder(Uniform.class)
                .required("min_inclusive", Uniform::minInclusive, Codec.FLOAT)
                .required("max_exclusive", Uniform::maxExclusive, Codec.FLOAT)
                .buildMap();

        public Uniform {
            Preconditions.checkArgument(maxExclusive > minInclusive, "The maximum %s must be above the minimum %s", maxExclusive, minInclusive);
        }

        @Override
        public float sample(final BitRandom random) {
            return random.nextFloat() * (maxExclusive - minInclusive) + minInclusive;
        }

        @Override
        public float min() {
            return minInclusive;
        }

        @Override
        public float max() {
            return maxExclusive;
        }
    }

    record Trapezoid(float min, float max, float plateau) implements FloatSource {
        static final MapCodec<Trapezoid> CODEC = RecordCodec.builder(Trapezoid.class)
                .required("min", Trapezoid::min, Codec.FLOAT)
                .required("max", Trapezoid::max, Codec.FLOAT)
                .required("plateau", Trapezoid::plateau, Codec.FLOAT)
                .buildMap();

        public Trapezoid {
            Preconditions.checkArgument(max >= min, "The maximum %s must not be below the minimum %s", max, min);
            Preconditions.checkArgument(plateau <= max - min, "The plateau %s must not exceed the span %s", plateau, max - min);
        }

        @Override
        public float sample(final BitRandom random) {
            final float range = max - min;
            final float plateauStart = (range - plateau) / 2.0F;
            final float plateauEnd = range - plateauStart;
            return min + random.nextFloat() * plateauEnd + random.nextFloat() * plateauStart;
        }
    }

    record ClampedNormal(float mean, float deviation, float min, float max) implements FloatSource {
        static final MapCodec<ClampedNormal> CODEC = RecordCodec.builder(ClampedNormal.class)
                .required("mean", ClampedNormal::mean, Codec.FLOAT)
                .required("deviation", ClampedNormal::deviation, Codec.FLOAT)
                .required("min", ClampedNormal::min, Codec.FLOAT)
                .required("max", ClampedNormal::max, Codec.FLOAT)
                .buildMap();

        public ClampedNormal {
            Preconditions.checkArgument(max >= min, "The maximum %s must not be below the minimum %s", max, min);
        }

        @Override
        public float sample(final BitRandom random) {
            return Math.clamp(mean + (float) random.nextGaussian() * deviation, min, max);
        }
    }
}
