package fr.euphyllia.fidorial.server.world.generation.feature.kind;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import fr.euphyllia.fidorial.server.codecs.CommonCodecs;
import fr.euphyllia.fidorial.server.codecs.DispatchCodecs;
import fr.euphyllia.fidorial.server.codecs.RecordCodec;
import fr.euphyllia.fidorial.server.registry.data.worldgen.FeatureType;
import fr.euphyllia.fidorial.server.registry.keys.worldgen.FeatureTypeKeys;
import fr.euphyllia.fidorial.server.world.generation.feature.BlockTest;
import fr.euphyllia.fidorial.server.world.generation.feature.DecorationRegion;
import fr.euphyllia.fidorial.server.world.generation.feature.Feature;
import fr.euphyllia.fidorial.server.world.generation.feature.FeatureLibrary;
import fr.euphyllia.fidorial.server.world.generation.feature.PlacedFeature;
import fr.euphyllia.fidorial.server.world.generation.feature.PlacedReference;
import fr.euphyllia.fidorial.server.world.generation.feature.PlacedSet;
import fr.euphyllia.fidorial.server.world.generation.feature.StateFlags;
import fr.euphyllia.fidorial.server.world.generation.feature.StateSource;
import fr.euphyllia.fidorial.server.world.generation.random.BitRandom;
import fr.euphyllia.fidorial.server.world.generation.value.IntSource;
import fr.euphyllia.fidorial.server.world.generation.value.Values;
import fr.fidorial.registry.keys.BlockTypeKeys;
import fr.fidorial.world.BlockFace;
import fr.fidorial.world.block.BlockProperties;
import fr.fidorial.world.block.data.Bisected;
import fr.fidorial.world.dimension.IntProvider;

import java.util.Arrays;
import java.util.List;

/**
 * The features that pick or chain other features, and the ones that set a single block or a column of blocks.
 */
final class BasicKinds {


    private BasicKinds() {
    }

    record NoOpConfig() implements Feature.Definition {
        @Override
        public Feature compile(final FeatureLibrary library) {
            return Feature.NOTHING;
        }
    }

    /**
     * A feature drawn with its chance, in order, the default one when none is drawn.
     */
    record Chance(PlacedReference feature, float chance) {
        static final Codec<Chance> CODEC = RecordCodec.builder(Chance.class)
                .required("feature", Chance::feature, FeatureKinds.PLACED)
                .required("chance", Chance::chance, Codec.floatRange(0.0F, 1.0F))
                .build();
    }

    record RandomSelectorConfig(List<Chance> features, PlacedReference defaultFeature) implements Feature.Definition {
        static final MapCodec<RandomSelectorConfig> CODEC = RecordCodec.builder(RandomSelectorConfig.class)
                .keys(RecordCodec.KeyStyle.UNCHECKED)
                .required("features", RandomSelectorConfig::features, Chance.CODEC.listOf())
                .required("default", RandomSelectorConfig::defaultFeature, FeatureKinds.PLACED)
                .buildMap();

        @Override
        public Feature compile(final FeatureLibrary library) {
            final PlacedFeature[] options = features.stream().map(entry -> library.placed(entry.feature())).toArray(PlacedFeature[]::new);
            final float[] chances = new float[options.length];
            for (int i = 0; i < chances.length; i++) {
                chances[i] = features.get(i).chance();
            }
            final PlacedFeature fallback = library.placed(defaultFeature);
            return (region, random, x, y, z) -> {
                for (int i = 0; i < chances.length; i++) {
                    if (random.nextFloat() < chances[i]) {
                        return options[i].place(region, random, x, y, z, false);
                    }
                }
                return fallback.place(region, random, x, y, z, false);
            };
        }
    }

    /**
     * A set of placed features combined one way: one picked at random, all in sequence, or all overlaid.
     */
    record SetConfig(PlacedSet features, Combination combination) implements Feature.Definition {
        enum Combination {
            RANDOM, SEQUENCE, OVERLAY
        }

        static MapCodec<SetConfig> codec(final Combination combination) {
            return RecordCodec.builder(SetConfig.class)
                    .required("features", SetConfig::features, FeatureKinds.PLACED_SET)
                    .given(combination)
                    .buildMap();
        }

        @Override
        public Feature compile(final FeatureLibrary library) {
            final List<PlacedFeature> placed = library.placed(features);
            return switch (combination) {
                case RANDOM -> (region, random, x, y, z) -> placed.get(random.nextInt(placed.size())).place(region, random, x, y, z, false);
                case SEQUENCE -> (region, random, x, y, z) -> {
                    for (final PlacedFeature feature : placed) {
                        if (!feature.place(region, random, x, y, z, false)) {
                            return false;
                        }
                    }
                    return true;
                };
                case OVERLAY -> (region, random, x, y, z) -> {
                    boolean placedAny = false;
                    for (final PlacedFeature feature : placed) {
                        placedAny |= feature.place(region, random, x, y, z, false);
                    }
                    return placedAny;
                };
            };
        }
    }

    record Weighted(PlacedReference data, int weight) {
        static final Codec<Weighted> CODEC = RecordCodec.builder(Weighted.class)
                .required("data", Weighted::data, FeatureKinds.PLACED)
                .required("weight", Weighted::weight, CommonCodecs.NON_NEGATIVE_INT)
                .build();
    }

    record WeightedSelectorConfig(List<Weighted> features) implements Feature.Definition {
        static final MapCodec<WeightedSelectorConfig> CODEC = RecordCodec.builder(WeightedSelectorConfig.class)
                .required("features", WeightedSelectorConfig::features, Weighted.CODEC.listOf())
                .buildMap();

        @Override
        public Feature compile(final FeatureLibrary library) {
            final List<PlacedFeature> placed = features.stream().map(entry -> library.placed(entry.data())).toList();
            final int[] weights = features.stream().mapToInt(Weighted::weight).toArray();
            final int totalWeight = Arrays.stream(weights).sum();
            return (region, random, x, y, z) -> totalWeight > 0
                    && placed.get(Values.pickWeighted(random, weights, totalWeight)).place(region, random, x, y, z, false);
        }
    }

    record BooleanSelectorConfig(PlacedReference featureTrue, PlacedReference featureFalse) implements Feature.Definition {
        static final MapCodec<BooleanSelectorConfig> CODEC = RecordCodec.builder(BooleanSelectorConfig.class)
                .required("feature_true", BooleanSelectorConfig::featureTrue, FeatureKinds.PLACED)
                .required("feature_false", BooleanSelectorConfig::featureFalse, FeatureKinds.PLACED)
                .buildMap();

        @Override
        public Feature compile(final FeatureLibrary library) {
            final PlacedFeature whenTrue = library.placed(featureTrue);
            final PlacedFeature whenFalse = library.placed(featureFalse);
            return (region, random, x, y, z) -> (random.nextBoolean() ? whenTrue : whenFalse).place(region, random, x, y, z, false);
        }
    }

    record SimpleBlockConfig(StateSource.Definition toPlace, boolean scheduleTick) implements Feature.Definition {
        static final MapCodec<SimpleBlockConfig> CODEC = RecordCodec.builder(SimpleBlockConfig.class)
                .required("to_place", SimpleBlockConfig::toPlace, StateSource.Definition.CODEC)
                .field("schedule_tick", SimpleBlockConfig::scheduleTick, Codec.BOOL, false)
                .buildMap();

        @Override
        public Feature compile(final FeatureLibrary library) {
            return simpleBlock(library, toPlace.compile(library), scheduleTick);
        }
    }

    record Layer(IntProvider height, StateSource.Definition provider) {
        static final Codec<Layer> CODEC = RecordCodec.builder(Layer.class)
                .required("height", Layer::height, IntSource.codec(0, Integer.MAX_VALUE))
                .required("provider", Layer::provider, StateSource.Definition.CODEC)
                .build();
    }

    record ColumnConfig(List<Layer> layers, BlockFace direction, BlockTest.Definition allowedPlacement, boolean prioritizeTip)
            implements Feature.Definition {
        static final MapCodec<ColumnConfig> CODEC = RecordCodec.builder(ColumnConfig.class)
                .required("layers", ColumnConfig::layers, Layer.CODEC.listOf())
                .required("direction", ColumnConfig::direction, CommonCodecs.BLOCK_FACE)
                .required("allowed_placement", ColumnConfig::allowedPlacement, BlockTest.Definition.CODEC)
                .required("prioritize_tip", ColumnConfig::prioritizeTip, Codec.BOOL)
                .buildMap();

        @Override
        public Feature compile(final FeatureLibrary library) {
            final IntSource[] heights = layers.stream().map(layer -> IntSource.of(layer.height())).toArray(IntSource[]::new);
            final StateSource[] states = layers.stream().map(layer -> layer.provider().compile(library)).toArray(StateSource[]::new);
            final BlockTest allowed = allowedPlacement.compile(library);
            return (region, random, x, y, z) -> placeColumn(region, random, x, y, z, heights, states, direction, allowed, prioritizeTip);
        }
    }

    static final List<DispatchCodecs.Typed<FeatureType, Feature.Definition>> TYPES = List.of(
            DispatchCodecs.Typed.of(FeatureTypeKeys.NO_OP, NoOpConfig.class, MapCodec.unit(NoOpConfig::new)),
            DispatchCodecs.Typed.of(FeatureTypeKeys.RANDOM_SELECTOR, RandomSelectorConfig.class, RandomSelectorConfig.CODEC),
            DispatchCodecs.Typed.of(FeatureTypeKeys.SIMPLE_RANDOM_SELECTOR, SetConfig.class,
                    config -> config.combination() == SetConfig.Combination.RANDOM, SetConfig.codec(SetConfig.Combination.RANDOM)),
            DispatchCodecs.Typed.of(FeatureTypeKeys.SEQUENCE, SetConfig.class,
                    config -> config.combination() == SetConfig.Combination.SEQUENCE, SetConfig.codec(SetConfig.Combination.SEQUENCE)),
            DispatchCodecs.Typed.of(FeatureTypeKeys.OVERLAY, SetConfig.class,
                    config -> config.combination() == SetConfig.Combination.OVERLAY, SetConfig.codec(SetConfig.Combination.OVERLAY)),
            DispatchCodecs.Typed.of(FeatureTypeKeys.WEIGHTED_RANDOM_SELECTOR, WeightedSelectorConfig.class, WeightedSelectorConfig.CODEC),
            DispatchCodecs.Typed.of(FeatureTypeKeys.RANDOM_BOOLEAN_SELECTOR, BooleanSelectorConfig.class, BooleanSelectorConfig.CODEC),
            DispatchCodecs.Typed.of(FeatureTypeKeys.SIMPLE_BLOCK, SimpleBlockConfig.class, SimpleBlockConfig.CODEC),
            DispatchCodecs.Typed.of(FeatureTypeKeys.BLOCK_COLUMN, ColumnConfig.class, ColumnConfig.CODEC));

    private static Feature simpleBlock(final FeatureLibrary library, final StateSource source, final boolean scheduleTick) {
        final StateFlags states = library.context().states();
        return (region, random, x, y, z) -> {
            final char state = source.pick(region, random, x, y, z);
            if (state == StateSource.NONE || !region.canSurvive(state, x, y, z)) {
                return false;
            }
            if (states.has(state, StateFlags.TWO_BLOCKS_TALL)) {
                final char above = region.id(x, y + 1, z);
                if (!states.isAir(above)) {
                    final long fluids = StateFlags.WATER | StateFlags.WATER_SOURCE | StateFlags.LAVA | StateFlags.LAVA_SOURCE;
                    final boolean sameFluid = (states.flags(state) & fluids) == (states.flags(above) & fluids);
                    if (!sameFluid || !states.has(above, StateFlags.REPLACEABLE)) {
                        return false;
                    }
                }
                placeDoublePlant(region, state, x, y, z);
            } else if (states.is(state, BlockTypeKeys.PALE_MOSS_CARPET)) {
                MossCarpets.place(region, x, y, z, region.ownRandom());
            } else {
                region.set(x, y, z, state);
            }
            if (scheduleTick) {
                region.scheduleFluid(x, y, z);
            }
            return true;
        };
    }

    /**
     * Sets both halves of a two-block plant, each holding water when it replaces water.
     */
    static void placeDoublePlant(final DecorationRegion region, final char state, final int x, final int y, final int z) {
        final StateFlags states = region.states();
        region.set(x, y, z, keepWater(region, states.with(state, BlockProperties.DOUBLE_BLOCK_HALF, Bisected.Half.LOWER), x, y, z));
        region.set(x, y + 1, z, keepWater(region, states.with(state, BlockProperties.DOUBLE_BLOCK_HALF, Bisected.Half.UPPER), x, y + 1, z));
    }

    /**
     * {@return a state that holds water when its block holds some now, for the blocks that can}
     */
    static char keepWater(final DecorationRegion region, final char state, final int x, final int y, final int z) {
        return region.states().with(state, BlockProperties.WATERLOGGED, region.has(x, y, z, StateFlags.WATER));
    }

    private static boolean placeColumn(final DecorationRegion region, final BitRandom random, final int x, final int y, final int z,
                                       final IntSource[] heights, final StateSource[] states, final BlockFace direction,
                                       final BlockTest allowed, final boolean prioritizeTip) {
        final int[] counts = new int[heights.length];
        int total = 0;
        for (int i = 0; i < counts.length; i++) {
            counts[i] = heights[i].sample(random);
            total += counts[i];
        }
        if (total == 0) {
            return false;
        }
        final int dx = direction.dx();
        final int dy = direction.dy();
        final int dz = direction.dz();
        int nx = x + dx;
        int ny = y + dy;
        int nz = z + dz;
        for (int i = 0; i < total; i++) {
            if (!allowed.test(region, nx, ny, nz)) {
                trim(counts, total, i, prioritizeTip);
                break;
            }
            nx += dx;
            ny += dy;
            nz += dz;
        }
        int px = x;
        int py = y;
        int pz = z;
        for (int i = 0; i < counts.length; i++) {
            for (int j = 0; j < counts[i]; j++) {
                region.set(px, py, pz, states[i].pickOrKeep(region, random, px, py, pz));
                px += dx;
                py += dy;
                pz += dz;
            }
        }
        return true;
    }

    /**
     * Shortens a column to the room it has, taking the blocks away from the tip, or from the base when the tip
     * must stay.
     */
    private static void trim(final int[] counts, final int total, final int room, final boolean keepTip) {
        int excess = total - room;
        final int step = keepTip ? 1 : -1;
        final int start = keepTip ? 0 : counts.length - 1;
        final int end = keepTip ? counts.length : -1;
        for (int i = start; i != end && excess > 0; i += step) {
            final int removed = Math.min(counts[i], excess);
            excess -= removed;
            counts[i] -= removed;
        }
    }
}
