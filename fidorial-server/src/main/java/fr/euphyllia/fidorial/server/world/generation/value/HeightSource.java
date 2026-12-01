package fr.euphyllia.fidorial.server.world.generation.value;

import com.google.common.base.Preconditions;
import com.google.gson.JsonElement;
import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import fr.euphyllia.fidorial.server.codecs.CommonCodecs;
import fr.euphyllia.fidorial.server.codecs.DispatchCodecs;
import fr.euphyllia.fidorial.server.codecs.RecordCodec;
import fr.euphyllia.fidorial.server.registry.ServerRegistryKey;
import fr.euphyllia.fidorial.server.registry.keys.worldgen.HeightProviderTypeKeys;
import fr.euphyllia.fidorial.server.world.generation.data.HeightContext;
import fr.euphyllia.fidorial.server.world.generation.random.BitRandom;

import java.util.List;

/**
 * A height drawn from a stream, between two heights resolved against the dimension: uniform, a trapezoid, biased
 * towards the bottom, or a weighted pick among other sources.
 */
public sealed interface HeightSource {

    Codec<HeightSource> CODEC = Codec.lazyInitialized(() -> {
        final Codec<HeightSource> typed = DispatchCodecs.byType(ServerRegistryKey.HEIGHT_PROVIDER_TYPE, List.of(
                DispatchCodecs.Typed.of(HeightProviderTypeKeys.CONSTANT, Constant.class, Constant.CODEC),
                DispatchCodecs.Typed.of(HeightProviderTypeKeys.UNIFORM, Uniform.class, Uniform.CODEC),
                DispatchCodecs.Typed.of(HeightProviderTypeKeys.TRAPEZOID, Trapezoid.class, Trapezoid.CODEC),
                DispatchCodecs.Typed.of(HeightProviderTypeKeys.BIASED_TO_BOTTOM, BiasedToBottom.class, BiasedToBottom.CODEC),
                DispatchCodecs.Typed.of(HeightProviderTypeKeys.VERY_BIASED_TO_BOTTOM, VeryBiasedToBottom.class, VeryBiasedToBottom.CODEC),
                DispatchCodecs.Typed.of(HeightProviderTypeKeys.WEIGHTED_LIST, WeightedList.class, WeightedList.CODEC)));
        return Codec.either(HeightAnchor.CODEC, typed).xmap(
                either -> either.map(Constant::new, source -> source),
                source -> source instanceof Constant(final HeightAnchor value) ? Either.left(value) : Either.right(source));
    });

    int sample(BitRandom random, HeightContext heights);

    /**
     * Reads a height source: a bare height, or an object with a {@code type}.
     */
    static HeightSource parse(final JsonElement element) {
        return Values.decode(CODEC, element);
    }

    record Constant(HeightAnchor value) implements HeightSource {
        static final MapCodec<Constant> CODEC = RecordCodec.builder(Constant.class)
                .required("value", Constant::value, HeightAnchor.CODEC)
                .buildMap();

        @Override
        public int sample(final BitRandom random, final HeightContext heights) {
            return value.resolve(heights);
        }
    }

    record Uniform(HeightAnchor minInclusive, HeightAnchor maxInclusive) implements HeightSource {
        static final MapCodec<Uniform> CODEC = RecordCodec.builder(Uniform.class)
                .required("min_inclusive", Uniform::minInclusive, HeightAnchor.CODEC)
                .required("max_inclusive", Uniform::maxInclusive, HeightAnchor.CODEC)
                .buildMap();

        @Override
        public int sample(final BitRandom random, final HeightContext heights) {
            final int min = minInclusive.resolve(heights);
            final int max = maxInclusive.resolve(heights);
            return min > max ? min : random.nextInt(max - min + 1) + min;
        }
    }

    record Trapezoid(HeightAnchor minInclusive, HeightAnchor maxInclusive, int plateau) implements HeightSource {
        static final MapCodec<Trapezoid> CODEC = RecordCodec.builder(Trapezoid.class)
                .required("min_inclusive", Trapezoid::minInclusive, HeightAnchor.CODEC)
                .required("max_inclusive", Trapezoid::maxInclusive, HeightAnchor.CODEC)
                .field("plateau", Trapezoid::plateau, Codec.INT, 0)
                .buildMap();

        @Override
        public int sample(final BitRandom random, final HeightContext heights) {
            final int min = minInclusive.resolve(heights);
            final int max = maxInclusive.resolve(heights);
            if (min > max) {
                return min;
            }
            final int range = max - min;
            if (plateau >= range) {
                return random.nextInt(max - min + 1) + min;
            }
            final int plateauStart = (range - plateau) / 2;
            final int plateauEnd = range - plateauStart;
            return min + random.nextInt(plateauEnd + 1) + random.nextInt(plateauStart + 1);
        }
    }

    record BiasedToBottom(HeightAnchor minInclusive, HeightAnchor maxInclusive, int inner) implements HeightSource {
        static final MapCodec<BiasedToBottom> CODEC = RecordCodec.builder(BiasedToBottom.class)
                .required("min_inclusive", BiasedToBottom::minInclusive, HeightAnchor.CODEC)
                .required("max_inclusive", BiasedToBottom::maxInclusive, HeightAnchor.CODEC)
                .field("inner", BiasedToBottom::inner, CommonCodecs.POSITIVE_INT, 1)
                .buildMap();

        @Override
        public int sample(final BitRandom random, final HeightContext heights) {
            final int min = minInclusive.resolve(heights);
            final int max = maxInclusive.resolve(heights);
            if (max - min - inner + 1 <= 0) {
                return min;
            }
            final int limit = random.nextInt(max - min - inner + 1);
            return random.nextInt(limit + inner) + min;
        }
    }

    record VeryBiasedToBottom(HeightAnchor minInclusive, HeightAnchor maxInclusive, int inner) implements HeightSource {
        static final MapCodec<VeryBiasedToBottom> CODEC = RecordCodec.builder(VeryBiasedToBottom.class)
                .required("min_inclusive", VeryBiasedToBottom::minInclusive, HeightAnchor.CODEC)
                .required("max_inclusive", VeryBiasedToBottom::maxInclusive, HeightAnchor.CODEC)
                .field("inner", VeryBiasedToBottom::inner, CommonCodecs.POSITIVE_INT, 1)
                .buildMap();

        @Override
        public int sample(final BitRandom random, final HeightContext heights) {
            final int min = minInclusive.resolve(heights);
            final int max = maxInclusive.resolve(heights);
            if (max - min - inner + 1 <= 0) {
                return min;
            }
            final int upper = random.nextIntInRange(min + inner, max);
            final int biased = random.nextIntInRange(min, upper - 1);
            return random.nextIntInRange(min, biased - 1 + inner);
        }
    }

    record WeightedList(List<Entry> distribution) implements HeightSource {
        static final MapCodec<WeightedList> CODEC = RecordCodec.builder(WeightedList.class)
                .required("distribution", WeightedList::distribution, Entry.CODEC.listOf())
                .buildMap();

        public WeightedList {
            distribution = List.copyOf(distribution);
            Preconditions.checkArgument(distribution.stream().mapToLong(Entry::weight).sum() > 0,
                    "A weighted list needs an entry with a positive weight");
        }

        @Override
        public int sample(final BitRandom random, final HeightContext heights) {
            int total = 0;
            for (final Entry entry : distribution) {
                total += entry.weight();
            }
            int selection = random.nextInt(total);
            for (final Entry entry : distribution) {
                selection -= entry.weight();
                if (selection < 0) {
                    return entry.data().sample(random, heights);
                }
            }
            return distribution.getLast().data().sample(random, heights);
        }

        public record Entry(HeightSource data, int weight) {
            static final Codec<Entry> CODEC = RecordCodec.builder(Entry.class)
                    .required("data", Entry::data, HeightSource.CODEC)
                    .required("weight", Entry::weight, CommonCodecs.NON_NEGATIVE_INT)
                    .build();

            public Entry {
                Preconditions.checkArgument(weight >= 0, "The weight %s must not be negative", weight);
            }
        }
    }
}
