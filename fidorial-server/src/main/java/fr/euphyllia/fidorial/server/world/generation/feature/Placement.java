package fr.euphyllia.fidorial.server.world.generation.feature;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import fr.euphyllia.fidorial.server.codecs.CommonCodecs;
import fr.euphyllia.fidorial.server.codecs.DispatchCodecs;
import fr.euphyllia.fidorial.server.codecs.RecordCodec;
import fr.euphyllia.fidorial.server.registry.ServerRegistryKey;
import fr.euphyllia.fidorial.server.registry.keys.worldgen.PlacementModifierTypeKeys;
import fr.euphyllia.fidorial.server.world.chunk.Heightmap;
import fr.euphyllia.fidorial.server.world.generation.climate.BiomeInfo;
import fr.euphyllia.fidorial.server.world.generation.random.BitRandom;
import fr.euphyllia.fidorial.server.world.generation.value.HeightSource;
import fr.euphyllia.fidorial.server.world.generation.value.IntSource;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.registry.keys.BlockTypeKeys;
import fr.fidorial.world.BlockFace;
import fr.fidorial.world.dimension.IntProvider;

import java.util.List;

/**
 * One step of the placement of a feature: turns a position into none, one or several positions, moved,
 * repeated or filtered.
 */
@FunctionalInterface
public interface Placement {

    Placement NONE = (_, _, _, _, _, _) -> {
    };

    /**
     * Where the results go, as packed positions.
     */
    @FunctionalInterface
    interface Sink {
        void accept(int x, int y, int z);
    }

    void apply(PlacementRun run, BitRandom random, int x, int y, int z, Sink out);

    sealed interface Definition {

        Codec<Definition> CODEC = Codec.lazyInitialized(() -> DispatchCodecs.byType(ServerRegistryKey.PLACEMENT_MODIFIER_TYPE, List.of(
                DispatchCodecs.Typed.of(PlacementModifierTypeKeys.BIOME, Biome.class, MapCodec.unit(Biome::new)),
                DispatchCodecs.Typed.of(PlacementModifierTypeKeys.BLOCK_PREDICATE_FILTER, BlockPredicateFilter.class, BlockPredicateFilter.CODEC),
                DispatchCodecs.Typed.of(PlacementModifierTypeKeys.COUNT, Count.class, Count.CODEC),
                DispatchCodecs.Typed.of(PlacementModifierTypeKeys.COUNT_ON_EVERY_LAYER, CountOnEveryLayer.class, CountOnEveryLayer.CODEC),
                DispatchCodecs.Typed.of(PlacementModifierTypeKeys.CUBOID, Cuboid.class, Cuboid.CODEC),
                DispatchCodecs.Typed.of(PlacementModifierTypeKeys.ENVIRONMENT_SCAN, EnvironmentScan.class, EnvironmentScan.CODEC),
                DispatchCodecs.Typed.of(PlacementModifierTypeKeys.FIXED_PLACEMENT, FixedPlacement.class, FixedPlacement.CODEC),
                DispatchCodecs.Typed.of(PlacementModifierTypeKeys.HEIGHT_RANGE, HeightRange.class, HeightRange.CODEC),
                DispatchCodecs.Typed.of(PlacementModifierTypeKeys.HEIGHTMAP, OnHeightmap.class, OnHeightmap.CODEC),
                DispatchCodecs.Typed.of(PlacementModifierTypeKeys.IN_SQUARE, InSquare.class, MapCodec.unit(InSquare::new)),
                DispatchCodecs.Typed.of(PlacementModifierTypeKeys.NOISE_BASED_COUNT, NoiseBasedCount.class, NoiseBasedCount.CODEC),
                DispatchCodecs.Typed.of(PlacementModifierTypeKeys.NOISE_THRESHOLD_COUNT, NoiseThresholdCount.class, NoiseThresholdCount.CODEC),
                DispatchCodecs.Typed.of(PlacementModifierTypeKeys.OFFSET, Offset.class, Offset.CODEC),
                DispatchCodecs.Typed.of(PlacementModifierTypeKeys.RANDOM_CHANCE, RandomChance.class, RandomChance.CODEC),
                DispatchCodecs.Typed.of(PlacementModifierTypeKeys.RANDOMLY_SELECTED, RandomlySelected.class, RandomlySelected.CODEC),
                DispatchCodecs.Typed.of(PlacementModifierTypeKeys.RARITY_FILTER, RarityFilter.class, RarityFilter.CODEC),
                DispatchCodecs.Typed.of(PlacementModifierTypeKeys.SURFACE_RELATIVE_THRESHOLD_FILTER, SurfaceRelativeThresholdFilter.class,
                        SurfaceRelativeThresholdFilter.CODEC),
                DispatchCodecs.Typed.of(PlacementModifierTypeKeys.SURFACE_WATER_DEPTH_FILTER, SurfaceWaterDepthFilter.class,
                        SurfaceWaterDepthFilter.CODEC))));

        Placement compile(FeatureLibrary library);

        record Biome() implements Definition {
            @Override
            public Placement compile(final FeatureLibrary library) {
                return (run, _, x, y, z, out) -> {
                    final PlacedFeature checked = run.biomeCheck();
                    if (checked == null) {
                        out.accept(x, y, z);
                        return;
                    }
                    final BiomeInfo biome = run.region().biome(x, y, z);
                    if (run.region().context().biomeHasFeature(biome, checked.id())) {
                        out.accept(x, y, z);
                    }
                };
            }
        }

        record BlockPredicateFilter(BlockTest.Definition predicate) implements Definition {
            static final MapCodec<BlockPredicateFilter> CODEC = RecordCodec.builder(BlockPredicateFilter.class)
                    .required("predicate", BlockPredicateFilter::predicate, BlockTest.Definition.CODEC)
                    .buildMap();

            @Override
            public Placement compile(final FeatureLibrary library) {
                final BlockTest test = predicate.compile(library);
                return (run, _, x, y, z, out) -> {
                    if (test.test(run.region(), x, y, z)) {
                        out.accept(x, y, z);
                    }
                };
            }
        }

        record Count(IntProvider count) implements Definition {
            static final MapCodec<Count> CODEC = RecordCodec.builder(Count.class)
                    .required("count", Count::count, IntSource.codec(0, 4096))
                    .buildMap();

            @Override
            public Placement compile(final FeatureLibrary library) {
                final IntSource times = IntSource.of(count);
                return (_, random, x, y, z, out) -> {
                    final int repeat = times.sample(random);
                    for (int i = 0; i < repeat; i++) {
                        out.accept(x, y, z);
                    }
                };
            }
        }

        /**
         * A step that spreads positions over the floors of a column, layer after layer: each round draws
         * positions in the chunk and keeps those whose column has a floor of that layer, counting down from the top;
         * the rounds stop at the first one that finds no floor. The count is drawn again before every attempt.
         */
        record CountOnEveryLayer(IntProvider count) implements Definition {
            static final MapCodec<CountOnEveryLayer> CODEC = RecordCodec.builder(CountOnEveryLayer.class)
                    .required("count", CountOnEveryLayer::count, IntSource.codec(0, 256))
                    .buildMap();

            @Override
            public Placement compile(final FeatureLibrary library) {
                final IntSource attempts = IntSource.of(count);
                return (run, random, x, _, z, out) -> {
                    final DecorationRegion region = run.region();
                    int layer = 0;
                    boolean found;
                    do {
                        found = false;
                        for (int i = 0; i < attempts.sample(random); i++) {
                            final int px = random.nextInt(16) + x;
                            final int pz = random.nextInt(16) + z;
                            final int floor = floorOfLayer(region, px, region.height(Heightmap.MOTION_BLOCKING, px, pz), pz, layer);
                            if (floor != Integer.MAX_VALUE) {
                                out.accept(px, floor, pz);
                                found = true;
                            }
                        }
                        layer++;
                    } while (found);
                };
            }
        }

        record Cuboid(IntProvider xzSize, IntProvider ySize, boolean includeEdges, boolean includeInterior) implements Definition {
            static final MapCodec<Cuboid> CODEC = RecordCodec.builder(Cuboid.class)
                    .required("xz_size", Cuboid::xzSize, IntSource.codec(1, 16))
                    .required("y_size", Cuboid::ySize, IntSource.codec(1, 16))
                    .field("include_edges", Cuboid::includeEdges, Codec.BOOL, true)
                    .field("include_interior", Cuboid::includeInterior, Codec.BOOL, true)
                    .buildMap();

            @Override
            public Placement compile(final FeatureLibrary library) {
                final IntSource horizontal = IntSource.of(xzSize);
                final IntSource vertical = IntSource.of(ySize);
                return (_, random, x, y, z, out) -> {
                    final int height = vertical.sample(random);
                    final int width = horizontal.sample(random);
                    final int length = horizontal.sample(random);
                    for (int dx = 0; dx < width; dx++) {
                        final boolean xFace = dx == 0 || dx == width - 1;
                        for (int dy = 0; dy < height; dy++) {
                            final boolean yFace = dy == 0 || dy == height - 1;
                            for (int dz = 0; dz < length; dz++) {
                                final boolean zFace = dz == 0 || dz == length - 1;
                                // an edge is where two faces meet
                                final boolean edge = (xFace && yFace) || (zFace && yFace) || (xFace && zFace);
                                final boolean onFace = xFace || yFace || zFace;
                                if ((includeEdges || !edge) && (includeInterior || onFace)) {
                                    out.accept(x + dx, y + dy, z + dz);
                                }
                            }
                        }
                    }
                };
            }
        }

        record EnvironmentScan(BlockFace directionOfSearch, BlockTest.Definition targetCondition, BlockTest.Definition allowedSearchCondition, int maxSteps) implements Definition {
            static final MapCodec<EnvironmentScan> CODEC = RecordCodec.builder(EnvironmentScan.class)
                    .required("direction_of_search", EnvironmentScan::directionOfSearch, CommonCodecs.BLOCK_FACE.validate(CommonCodecs.check(
                            face -> face == BlockFace.UP || face == BlockFace.DOWN, face -> "Expected a vertical direction, got " + face)))
                    .required("target_condition", EnvironmentScan::targetCondition, BlockTest.Definition.CODEC)
                    .field("allowed_search_condition", EnvironmentScan::allowedSearchCondition, BlockTest.Definition.CODEC,
                            new BlockTest.Definition.True())
                    .required("max_steps", EnvironmentScan::maxSteps, Codec.intRange(1, 32))
                    .buildMap();

            @Override
            public Placement compile(final FeatureLibrary library) {
                final BlockTest target = targetCondition.compile(library);
                final BlockTest allowed = allowedSearchCondition.compile(library);
                final int sx = directionOfSearch.dx();
                final int sy = directionOfSearch.dy();
                final int sz = directionOfSearch.dz();
                return (run, _, x, y, z, out) -> {
                    final DecorationRegion region = run.region();
                    int px = x;
                    int py = y;
                    int pz = z;
                    if (!allowed.test(region, px, py, pz)) {
                        return;
                    }
                    for (int i = 0; i < maxSteps; i++) {
                        if (target.test(region, px, py, pz)) {
                            out.accept(px, py, pz);
                            return;
                        }
                        px += sx;
                        py += sy;
                        pz += sz;
                        if (region.isOutsideHeight(py)) {
                            return;
                        }
                        if (!allowed.test(region, px, py, pz)) {
                            break;
                        }
                    }
                    if (target.test(region, px, py, pz)) {
                        out.accept(px, py, pz);
                    }
                };
            }
        }

        record FixedPlacement(List<BlockPosition> positions) implements Definition {
            static final MapCodec<FixedPlacement> CODEC = RecordCodec.builder(FixedPlacement.class)
                    .required("positions", FixedPlacement::positions, CommonCodecs.BLOCK_POSITION.listOf(1, Integer.MAX_VALUE))
                    .buildMap();

            @Override
            public Placement compile(final FeatureLibrary library) {
                return (_, _, x, _, z, out) -> {
                    for (final BlockPosition position : positions) {
                        if ((position.blockX() >> 4) == (x >> 4) && (position.blockZ() >> 4) == (z >> 4)) {
                            out.accept(position.blockX(), position.blockY(), position.blockZ());
                        }
                    }
                };
            }
        }

        record HeightRange(HeightSource height) implements Definition {
            static final MapCodec<HeightRange> CODEC = RecordCodec.builder(HeightRange.class)
                    .required("height", HeightRange::height, HeightSource.CODEC)
                    .buildMap();

            @Override
            public Placement compile(final FeatureLibrary library) {
                return (run, random, x, _, z, out) -> out.accept(x, height.sample(random, run.region().heights()), z);
            }
        }

        record OnHeightmap(Heightmap heightmap) implements Definition {
            static final MapCodec<OnHeightmap> CODEC = RecordCodec.builder(OnHeightmap.class)
                    .required("heightmap", OnHeightmap::heightmap, Heightmap.CODEC)
                    .buildMap();

            @Override
            public Placement compile(final FeatureLibrary library) {
                return (run, _, x, _, z, out) -> {
                    final int height = run.region().height(heightmap, x, z);
                    if (height > run.region().minY()) {
                        out.accept(x, height, z);
                    }
                };
            }
        }

        record InSquare() implements Definition {
            @Override
            public Placement compile(final FeatureLibrary library) {
                return (_, random, x, y, z, out) -> {
                    final int px = random.nextInt(16) + x;
                    final int pz = random.nextInt(16) + z;
                    out.accept(px, y, pz);
                };
            }
        }

        record NoiseBasedCount(int noiseToCountRatio, double noiseFactor, double noiseOffset) implements Definition {
            static final MapCodec<NoiseBasedCount> CODEC = RecordCodec.builder(NoiseBasedCount.class)
                    .required("noise_to_count_ratio", NoiseBasedCount::noiseToCountRatio, Codec.INT)
                    .required("noise_factor", NoiseBasedCount::noiseFactor, Codec.DOUBLE)
                    .field("noise_offset", NoiseBasedCount::noiseOffset, Codec.DOUBLE, 0.0)
                    .buildMap();

            @Override
            public Placement compile(final FeatureLibrary library) {
                return (run, _, x, y, z, out) -> {
                    final double noise = run.region().context().vegetationNoise(x / noiseFactor, z / noiseFactor);
                    final int times = (int) Math.ceil((noise + noiseOffset) * noiseToCountRatio);
                    for (int i = 0; i < times; i++) {
                        out.accept(x, y, z);
                    }
                };
            }
        }

        record NoiseThresholdCount(double noiseLevel, int belowNoise, int aboveNoise) implements Definition {
            static final MapCodec<NoiseThresholdCount> CODEC = RecordCodec.builder(NoiseThresholdCount.class)
                    .required("noise_level", NoiseThresholdCount::noiseLevel, Codec.DOUBLE)
                    .required("below_noise", NoiseThresholdCount::belowNoise, Codec.INT)
                    .required("above_noise", NoiseThresholdCount::aboveNoise, Codec.INT)
                    .buildMap();

            @Override
            public Placement compile(final FeatureLibrary library) {
                return (run, _, x, y, z, out) -> {
                    final double noise = run.region().context().vegetationNoise(x / 200.0, z / 200.0);
                    final int times = noise < noiseLevel ? belowNoise : aboveNoise;
                    for (int i = 0; i < times; i++) {
                        out.accept(x, y, z);
                    }
                };
            }
        }

        record Offset(IntProvider x, IntProvider y, IntProvider z) implements Definition {
            static final MapCodec<Offset> CODEC = RecordCodec.builder(Offset.class)
                    .required("x", Offset::x, IntSource.codec(-16, 16))
                    .required("y", Offset::y, IntSource.codec(-16, 16))
                    .required("z", Offset::z, IntSource.codec(-16, 16))
                    .buildMap();

            @Override
            public Placement compile(final FeatureLibrary library) {
                final IntSource dx = IntSource.of(x);
                final IntSource dy = IntSource.of(y);
                final IntSource dz = IntSource.of(z);
                return (_, random, px, py, pz, out) -> {
                    final int ox = dx.sample(random);
                    final int oy = dy.sample(random);
                    final int oz = dz.sample(random);
                    out.accept(px + ox, py + oy, pz + oz);
                };
            }
        }

        record RandomChance(float chance) implements Definition {
            static final MapCodec<RandomChance> CODEC = RecordCodec.builder(RandomChance.class)
                    .required("chance", RandomChance::chance, Codec.floatRange(0.0F, 1.0F))
                    .buildMap();

            @Override
            public Placement compile(final FeatureLibrary library) {
                return (_, random, x, y, z, out) -> {
                    if (random.nextFloat() < chance) {
                        out.accept(x, y, z);
                    }
                };
            }
        }

        record RandomlySelected(List<Definition> placements) implements Definition {
            static final MapCodec<RandomlySelected> CODEC = RecordCodec.builder(RandomlySelected.class)
                    .required("placements", RandomlySelected::placements, Definition.CODEC.listOf(1, Integer.MAX_VALUE))
                    .buildMap();

            @Override
            public Placement compile(final FeatureLibrary library) {
                final Placement[] choices = new Placement[placements.size()];
                for (int i = 0; i < choices.length; i++) {
                    choices[i] = placements.get(i).compile(library);
                }
                return (run, random, x, y, z, out) -> choices[random.nextInt(choices.length)].apply(run, random, x, y, z, out);
            }
        }

        record RarityFilter(int chance) implements Definition {
            static final MapCodec<RarityFilter> CODEC = RecordCodec.builder(RarityFilter.class)
                    .required("chance", RarityFilter::chance, CommonCodecs.POSITIVE_INT)
                    .buildMap();

            @Override
            public Placement compile(final FeatureLibrary library) {
                final float probability = 1.0F / chance;
                return (_, random, x, y, z, out) -> {
                    if (random.nextFloat() < probability) {
                        out.accept(x, y, z);
                    }
                };
            }
        }

        record SurfaceRelativeThresholdFilter(Heightmap heightmap, int minInclusive, int maxInclusive) implements Definition {
            static final MapCodec<SurfaceRelativeThresholdFilter> CODEC = RecordCodec.builder(SurfaceRelativeThresholdFilter.class)
                    .required("heightmap", SurfaceRelativeThresholdFilter::heightmap, Heightmap.CODEC)
                    .field("min_inclusive", SurfaceRelativeThresholdFilter::minInclusive, Codec.INT, Integer.MIN_VALUE)
                    .field("max_inclusive", SurfaceRelativeThresholdFilter::maxInclusive, Codec.INT, Integer.MAX_VALUE)
                    .buildMap();

            @Override
            public Placement compile(final FeatureLibrary library) {
                return (run, _, x, y, z, out) -> {
                    final long surface = run.region().height(heightmap, x, z);
                    if (surface + minInclusive <= y && y <= surface + maxInclusive) {
                        out.accept(x, y, z);
                    }
                };
            }
        }

        record SurfaceWaterDepthFilter(int maxWaterDepth) implements Definition {
            static final MapCodec<SurfaceWaterDepthFilter> CODEC = RecordCodec.builder(SurfaceWaterDepthFilter.class)
                    .required("max_water_depth", SurfaceWaterDepthFilter::maxWaterDepth, Codec.INT)
                    .buildMap();

            @Override
            public Placement compile(final FeatureLibrary library) {
                return (run, _, x, y, z, out) -> {
                    final int floor = run.region().height(Heightmap.OCEAN_FLOOR, x, z);
                    final int surface = run.region().height(Heightmap.WORLD_SURFACE, x, z);
                    if (surface - floor <= maxWaterDepth) {
                        out.accept(x, y, z);
                    }
                };
            }
        }

        /**
         * {@return the height just above a floor of a column}: going down from a height, a floor is a block that is
         * neither empty nor bedrock with an empty block above it, and the layers count the floors met;
         * {@link Integer#MAX_VALUE} when the column has fewer floors
         */
        private static int floorOfLayer(final DecorationRegion region, final int x, final int top, final int z, final int layer) {
            final StateFlags states = region.states();
            int floors = 0;
            char above = region.id(x, top, z);
            for (int height = top; height >= region.minY() + 1; height--) {
                final char below = region.id(x, height - 1, z);
                if (isEmpty(states, above) && !isEmpty(states, below) && !states.is(below, BlockTypeKeys.BEDROCK)) {
                    if (floors == layer) {
                        return height;
                    }
                    floors++;
                }
                above = below;
            }
            return Integer.MAX_VALUE;
        }

        /**
         * {@return {@code true} for air and for the blocks of water and lava themselves}
         */
        private static boolean isEmpty(final StateFlags states, final char id) {
            return states.isAir(id) || states.isWaterBlock(id) || states.isLavaBlock(id);
        }
    }
}
