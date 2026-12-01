package fr.euphyllia.fidorial.server.world.generation.value;

import com.mojang.serialization.Codec;
import fr.euphyllia.fidorial.server.codecs.CommonCodecs;
import fr.euphyllia.fidorial.server.codecs.api.world.IntProviderCodecs;
import fr.euphyllia.fidorial.server.world.generation.random.BitRandom;
import fr.fidorial.world.dimension.IntProvider;

import java.util.List;

/**
 * An integer drawn from a stream: a constant, a uniform pick, a weighted pick among other sources, a value biased
 * towards its minimum, a trapezoid, or a clamped source.
 */
public interface IntSource {

    int sample(BitRandom random);

    int min();

    int max();

    static IntSource constant(final int value) {
        return new IntSource() {
            @Override
            public int sample(final BitRandom random) {
                return value;
            }

            @Override
            public int min() {
                return value;
            }

            @Override
            public int max() {
                return value;
            }
        };
    }

    static Codec<IntProvider> codec(final int min, final int max) {
        return IntProviderCodecs.INT_PROVIDER.validate(CommonCodecs.check(
                provider -> {
                    final IntSource source = of(provider);
                    return source.min() >= min && source.max() <= max;
                },
                provider -> "Value provider out of [" + min + ", " + max + "]: " + provider));
    }

    static IntSource of(final IntProvider provider) {
        return switch (provider) {
            case IntProvider.Constant(final int value) -> constant(value);
            case IntProvider.Uniform(final int min, final int max) ->
                    range(min, max, (random, low, high) -> random.nextInt(high - low + 1) + low);
            case IntProvider.BiasedToBottom(final int min, final int max) ->
                    range(min, max, (random, low, high) -> low + random.nextInt(random.nextInt(high - low + 1) + 1));
            case IntProvider.VeryBiasedToBottom(final int min, final int max) -> range(min, max,
                    (random, low, high) -> low + random.nextInt(random.nextInt(random.nextInt(high - low + 1) + 1) + 1));
            case IntProvider.Trapezoid(final int min, final int max, final int plateau) -> trapezoid(min, max, plateau);
            case IntProvider.Clamped(final int min, final int max, final IntProvider inner) -> clamped(of(inner), min, max);
            case IntProvider.ClampedNormal(final float mean, final float deviation, final int min, final int max) ->
                    range(min, max, (random, low, high) ->
                            (int) Math.clamp(mean + (float) random.nextGaussian() * deviation, (float) low, (float) high));
            case IntProvider.WeightedList(final List<IntProvider.WeightedList.Entry> distribution) -> weighted(distribution);
        };
    }

    private static IntSource clamped(final IntSource source, final int low, final int high) {
        return new IntSource() {
            @Override
            public int sample(final BitRandom random) {
                return Math.clamp(source.sample(random), low, high);
            }

            @Override
            public int min() {
                return Math.max(low, source.min());
            }

            @Override
            public int max() {
                return Math.min(high, source.max());
            }
        };
    }

    private static IntSource trapezoid(final int low, final int high, final int plateau) {
        return new IntSource() {
            @Override
            public int sample(final BitRandom random) {
                if (plateau == 0 && high == -low) {
                    final int up = random.nextInt(high + 1);
                    final int down = random.nextInt(high + 1);
                    return up - down;
                }
                final int range = high - low;
                if (plateau == range) {
                    return random.nextInt(high - low + 1) + low;
                }
                final int plateauStart = (range - plateau) / 2;
                final int plateauEnd = range - plateauStart;
                return low + random.nextInt(plateauEnd + 1) + random.nextInt(plateauStart + 1);
            }

            @Override
            public int min() {
                return low;
            }

            @Override
            public int max() {
                return high;
            }
        };
    }

    /**
     * A draw between two bounds.
     */
    @FunctionalInterface
    interface RangeDraw {
        int draw(BitRandom random, int min, int max);
    }

    private static IntSource range(final int low, final int high, final RangeDraw draw) {
        return new IntSource() {
            @Override
            public int sample(final BitRandom random) {
                return draw.draw(random, low, high);
            }

            @Override
            public int min() {
                return low;
            }

            @Override
            public int max() {
                return high;
            }
        };
    }

    private static IntSource weighted(final List<IntProvider.WeightedList.Entry> distribution) {
        final IntSource[] sources = new IntSource[distribution.size()];
        final int[] weights = new int[distribution.size()];
        int total = 0;
        int low = Integer.MAX_VALUE;
        int high = Integer.MIN_VALUE;
        for (int i = 0; i < sources.length; i++) {
            final IntProvider.WeightedList.Entry entry = distribution.get(i);
            sources[i] = of(entry.data());
            weights[i] = entry.weight();
            total += weights[i];
            low = Math.min(low, sources[i].min());
            high = Math.max(high, sources[i].max());
        }
        final int totalWeight = total;
        final int lowest = low;
        final int highest = high;
        return new IntSource() {
            @Override
            public int sample(final BitRandom random) {
                return sources[Values.pickWeighted(random, weights, totalWeight)].sample(random);
            }

            @Override
            public int min() {
                return lowest;
            }

            @Override
            public int max() {
                return highest;
            }
        };
    }
}
