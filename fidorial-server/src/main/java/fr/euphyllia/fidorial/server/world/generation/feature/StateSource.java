package fr.euphyllia.fidorial.server.world.generation.feature;

import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import fr.euphyllia.fidorial.server.codecs.BlockStateCodecs;
import fr.euphyllia.fidorial.server.codecs.CommonCodecs;
import fr.euphyllia.fidorial.server.codecs.DispatchCodecs;
import fr.euphyllia.fidorial.server.codecs.RecordCodec;
import fr.euphyllia.fidorial.server.codecs.ReferenceCodecs;
import fr.euphyllia.fidorial.server.codecs.api.world.IntProviderCodecs;
import fr.euphyllia.fidorial.server.registry.ServerRegistryKey;
import fr.euphyllia.fidorial.server.registry.keys.worldgen.BlockStateProviderTypeKeys;
import fr.euphyllia.fidorial.server.world.chunk.BlockState;
import fr.euphyllia.fidorial.server.world.generation.noise.NoiseDefinition;
import fr.euphyllia.fidorial.server.world.generation.noise.OctaveStack;
import fr.euphyllia.fidorial.server.world.generation.random.BitRandom;
import fr.euphyllia.fidorial.server.world.generation.random.LegacyRandom;
import fr.euphyllia.fidorial.server.world.generation.value.IntSource;
import fr.euphyllia.fidorial.server.world.generation.value.Values;
import fr.fidorial.registry.KeySet;
import fr.fidorial.registry.RegistryKey;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.registry.data.BlockStateProvider;
import fr.fidorial.world.BlockFace;
import fr.fidorial.world.block.BlockData;
import fr.fidorial.world.block.BlockProperties;
import fr.fidorial.world.block.BlockProperty;
import fr.fidorial.world.block.BlockType;
import fr.fidorial.world.block.data.Orientable;
import fr.fidorial.world.dimension.IntProvider;
import org.jspecify.annotations.Nullable;

import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/**
 * Chooses the state to set at a block: always the same one, a weighted pick, one that follows a noise, or one
 * that depends on the world around.
 *
 * <p>States are given by their number in the palette of the generator.</p>
 */
@FunctionalInterface
public interface StateSource {

    /**
     * The answer of a source that has no state for a block.
     */
    char NONE = Character.MAX_VALUE;

    /**
     * {@return the state for a block, or {@link #NONE}}
     */
    char pick(DecorationRegion region, BitRandom random, int x, int y, int z);

    /**
     * {@return the state for a block, the one already there when the source has none}
     */
    default char pickOrKeep(final DecorationRegion region, final BitRandom random, final int x, final int y, final int z) {
        final char id = pick(region, random, x, y, z);
        return id == NONE ? region.id(x, y, z) : id;
    }

    static StateSource of(final char id) {
        return (_, _, _, _, _) -> id;
    }

    sealed interface Definition {

        Codec<Definition> CODEC = Codec.lazyInitialized(() -> {
            final Codec<Definition> typed = DispatchCodecs.byType(ServerRegistryKey.BLOCK_STATE_PROVIDER_TYPE, List.of(
                    DispatchCodecs.Typed.of(BlockStateProviderTypeKeys.SIMPLE, Simple.class, Simple.CODEC),
                    DispatchCodecs.Typed.of(BlockStateProviderTypeKeys.WEIGHTED, Weighted.class, Weighted.CODEC),
                    DispatchCodecs.Typed.of(BlockStateProviderTypeKeys.RANDOMIZED_INT, RandomizedInt.class, RandomizedInt.CODEC),
                    DispatchCodecs.Typed.of(BlockStateProviderTypeKeys.ROTATED, Rotated.class, Rotated.CODEC),
                    DispatchCodecs.Typed.of(BlockStateProviderTypeKeys.RANDOM_BLOCK, RandomBlock.class, RandomBlock.CODEC),
                    DispatchCodecs.Typed.of(BlockStateProviderTypeKeys.NOISE, Noise.class, Noise.CODEC),
                    DispatchCodecs.Typed.of(BlockStateProviderTypeKeys.DUAL_NOISE, DualNoise.class, DualNoise.CODEC),
                    DispatchCodecs.Typed.of(BlockStateProviderTypeKeys.NOISE_THRESHOLD, NoiseThreshold.class, NoiseThreshold.CODEC),
                    DispatchCodecs.Typed.of(BlockStateProviderTypeKeys.RULE_BASED, RuleBased.class, RuleBased.CODEC),
                    DispatchCodecs.Typed.of(BlockStateProviderTypeKeys.COPY_PROPERTIES, CopyProperties.class, CopyProperties.CODEC)));
            final Codec<Definition> direct = Codec.either(typed, BlockStateCodecs.STATE).xmap(
                    either -> either.map(definition -> definition, Simple::new), Either::left);
            return Codec.either(ReferenceCodecs.key(RegistryKey.BLOCK_STATE_PROVIDER), direct).xmap(
                    either -> either.map(Named::new, definition -> definition),
                    definition -> definition instanceof Named(final TypedKey<BlockStateProvider> id) ? Either.left(id) : Either.right(definition));
        });

        StateSource compile(FeatureLibrary library);

        record Named(TypedKey<BlockStateProvider> id) implements Definition {
            @Override
            public StateSource compile(final FeatureLibrary library) {
                return library.source(id);
            }
        }

        record Simple(BlockData state) implements Definition {
            static final MapCodec<Simple> CODEC = RecordCodec.builder(Simple.class)
                    .required("state", Simple::state, BlockStateCodecs.STATE)
                    .buildMap();

            @Override
            public StateSource compile(final FeatureLibrary library) {
                return StateSource.of(library.state(state));
            }
        }

        record Weighted(List<Entry> entries) implements Definition {
            static final MapCodec<Weighted> CODEC = RecordCodec.builder(Weighted.class)
                    .required("entries", Weighted::entries, Entry.CODEC.listOf())
                    .validate(provider -> provider.entries().stream().anyMatch(entry -> entry.weight() > 0), _ -> "Weighted list must have a positive total weight")
                    .buildMap();

            @Override
            public StateSource compile(final FeatureLibrary library) {
                final char[] states = new char[entries.size()];
                final int[] weights = new int[entries.size()];
                int total = 0;
                for (int i = 0; i < states.length; i++) {
                    states[i] = library.state(entries.get(i).data());
                    weights[i] = entries.get(i).weight();
                    total += weights[i];
                }
                final int totalWeight = total;
                return (_, random, _, _, _) -> states[Values.pickWeighted(random, weights, totalWeight)];
            }

            public record Entry(BlockData data, int weight) {
                static final Codec<Entry> CODEC = RecordCodec.builder(Entry.class)
                        .required("data", Entry::data, BlockStateCodecs.STATE)
                        .required("weight", Entry::weight, CommonCodecs.NON_NEGATIVE_INT)
                        .build();
            }
        }

        record RandomizedInt(Definition source, String property, IntProvider values) implements Definition {
            static final MapCodec<RandomizedInt> CODEC = RecordCodec.builder(RandomizedInt.class)
                    .required("source", RandomizedInt::source, Definition.CODEC)
                    .required("property", RandomizedInt::property, Codec.STRING)
                    .required("values", RandomizedInt::values, IntProviderCodecs.INT_PROVIDER)
                    .buildMap();

            @Override
            public StateSource compile(final FeatureLibrary library) {
                final StateSource base = source.compile(library);
                final IntSource drawn = IntSource.of(values);
                final StateFlags flags = library.context().states();
                final AtomicBoolean reported = new AtomicBoolean();
                return (region, random, x, y, z) -> {
                    final char state = base.pickOrKeep(region, random, x, y, z);
                    if (!(flags.palette().state(state).type().property(property) instanceof final BlockProperty.Range range)) {
                        return state;
                    }
                    if (drawn.min() < range.min() || drawn.max() > range.max()) {
                        if (reported.compareAndSet(false, true)) {
                            library.invalid("randomized_int state source", "the property " + property
                                    + " does not take every value of [" + drawn.min() + ", " + drawn.max() + "]");
                        }
                        return state;
                    }
                    return flags.with(state, range, drawn.sample(random));
                };
            }
        }

        record Rotated(Definition state, @Nullable BlockFace direction) implements Definition {
            static final MapCodec<Rotated> CODEC = RecordCodec.builder(Rotated.class)
                    .required("state", Rotated::state, Definition.CODEC)
                    .nullable("direction", Rotated::direction, CommonCodecs.BLOCK_FACE)
                    .buildMap();

            private static final BlockFace[] FACES = {BlockFace.DOWN, BlockFace.UP, BlockFace.NORTH, BlockFace.SOUTH, BlockFace.WEST, BlockFace.EAST};

            @Override
            public StateSource compile(final FeatureLibrary library) {
                final StateSource source = state.compile(library);
                final StateFlags flags = library.context().states();
                return (region, random, x, y, z) -> {
                    final BlockFace face = direction != null ? direction : FACES[random.nextInt(FACES.length)];
                    final char picked = source.pickOrKeep(region, random, x, y, z);
                    final Orientable.Axis axis = switch (face) {
                        case DOWN, UP -> Orientable.Axis.Y;
                        case NORTH, SOUTH -> Orientable.Axis.Z;
                        case WEST, EAST -> Orientable.Axis.X;
                    };
                    return flags.with(flags.with(picked, BlockProperties.AXIS, axis), BlockProperties.FACING, face);
                };
            }
        }

        record RandomBlock(KeySet<BlockType> blocks) implements Definition {
            static final MapCodec<RandomBlock> CODEC = RecordCodec.builder(RandomBlock.class)
                    .required("blocks", RandomBlock::blocks, ReferenceCodecs.keySet(RegistryKey.BLOCK))
                    .buildMap();

            @Override
            public StateSource compile(final FeatureLibrary library) {
                final char[] states = library.blockList(blocks);
                return (_, random, _, _, _) -> states.length == 0 ? NONE : states[random.nextInt(states.length)];
            }
        }

        record Noise(long seed, NoiseDefinition noise, float scale, List<BlockData> states) implements Definition {
            static final MapCodec<Noise> CODEC = RecordCodec.builder(Noise.class)
                    .required("seed", Noise::seed, Codec.LONG)
                    .required("noise", Noise::noise, NoiseDefinition.CODEC)
                    .required("scale", Noise::scale, positiveScale())
                    .required("states", Noise::states, nonEmptyStates())
                    .buildMap();

            @Override
            public StateSource compile(final FeatureLibrary library) {
                final OctaveStack field = noise.create(new LegacyRandom(seed));
                final char[] palette = stateIds(library, states);
                return (_, _, x, y, z) -> pickByNoise(palette, field.sample(x * (double) scale, y * (double) scale, z * (double) scale));
            }
        }

        record DualNoise(long seed, NoiseDefinition noise, float scale, List<BlockData> states, List<Integer> variety, NoiseDefinition slowNoise, float slowScale) implements Definition {
            static final MapCodec<DualNoise> CODEC = RecordCodec.builder(DualNoise.class)
                    .required("seed", DualNoise::seed, Codec.LONG)
                    .required("noise", DualNoise::noise, NoiseDefinition.CODEC)
                    .required("scale", DualNoise::scale, positiveScale())
                    .required("states", DualNoise::states, nonEmptyStates())
                    .required("variety", DualNoise::variety, Codec.intRange(1, 64).listOf(2, 2))
                    .required("slow_noise", DualNoise::slowNoise, NoiseDefinition.CODEC)
                    .required("slow_scale", DualNoise::slowScale, positiveScale())
                    .validate(provider -> provider.variety().getFirst() <= provider.variety().getLast(),
                            provider -> "Expected the variety bounds in order, got " + provider.variety())
                    .buildMap();

            @Override
            public StateSource compile(final FeatureLibrary library) {
                final OctaveStack field = noise.create(new LegacyRandom(seed));
                final OctaveStack slow = slowNoise.create(new LegacyRandom(seed));
                final char[] palette = stateIds(library, states);
                final int minVariety = variety.getFirst();
                final int maxVariety = variety.getLast();
                return (_, _, x, y, z) -> {
                    final double varietyNoise = slow.sample(x * (double) slowScale, y * (double) slowScale, z * (double) slowScale);
                    final int count = (int) clampedMap(varietyNoise, -1.0, 1.0, minVariety, maxVariety + 1);
                    final char[] candidates = new char[count];
                    for (int i = 0; i < count; i++) {
                        final float value = slow.sample((x + i * 54545) * (double) slowScale, y * (double) slowScale,
                                (z + i * 34234) * (double) slowScale);
                        candidates[i] = pickByNoise(palette, value);
                    }
                    return pickByNoise(candidates, field.sample(x * (double) scale, y * (double) scale, z * (double) scale));
                };
            }
        }

        record NoiseThreshold(long seed, NoiseDefinition noise, float scale, float threshold, float highChance, BlockData defaultState, List<BlockData> lowStates, List<BlockData> highStates) implements Definition {
            static final MapCodec<NoiseThreshold> CODEC = RecordCodec.builder(NoiseThreshold.class)
                    .required("seed", NoiseThreshold::seed, Codec.LONG)
                    .required("noise", NoiseThreshold::noise, NoiseDefinition.CODEC)
                    .required("scale", NoiseThreshold::scale, positiveScale())
                    .required("threshold", NoiseThreshold::threshold, Codec.floatRange(-1.0F, 1.0F))
                    .required("high_chance", NoiseThreshold::highChance, Codec.floatRange(0.0F, 1.0F))
                    .required("default_state", NoiseThreshold::defaultState, BlockStateCodecs.STATE)
                    .required("low_states", NoiseThreshold::lowStates, nonEmptyStates())
                    .required("high_states", NoiseThreshold::highStates, nonEmptyStates())
                    .buildMap();

            @Override
            public StateSource compile(final FeatureLibrary library) {
                final OctaveStack field = noise.create(new LegacyRandom(seed));
                final char fallback = library.state(defaultState);
                final char[] low = stateIds(library, lowStates);
                final char[] high = stateIds(library, highStates);
                return (_, random, x, y, z) -> {
                    final double value = field.sample(x * (double) scale, y * (double) scale, z * (double) scale);
                    if (value < threshold) {
                        return low[random.nextInt(low.length)];
                    }
                    return random.nextFloat() < highChance ? high[random.nextInt(high.length)] : fallback;
                };
            }
        }

        record RuleBased(List<Rule> rules, @Nullable Definition fallback) implements Definition {
            static final MapCodec<RuleBased> CODEC = RecordCodec.builder(RuleBased.class)
                    .required("rules", RuleBased::rules, Rule.CODEC.listOf())
                    .nullable("fallback", RuleBased::fallback, Definition.CODEC)
                    .buildMap();

            @Override
            public StateSource compile(final FeatureLibrary library) {
                final BlockTest[] tests = new BlockTest[rules.size()];
                final StateSource[] results = new StateSource[rules.size()];
                for (int i = 0; i < tests.length; i++) {
                    tests[i] = rules.get(i).ifTrue().compile(library);
                    results[i] = rules.get(i).then().compile(library);
                }
                final StateSource otherwise = fallback == null ? (_, _, _, _, _) -> NONE : fallback.compile(library);
                return (region, random, x, y, z) -> {
                    for (int i = 0; i < tests.length; i++) {
                        if (tests[i].test(region, x, y, z)) {
                            final char state = results[i].pick(region, random, x, y, z);
                            if (state != NONE) {
                                return state;
                            }
                        }
                    }
                    return otherwise.pick(region, random, x, y, z);
                };
            }

            public record Rule(BlockTest.Definition ifTrue, Definition then) {
                static final Codec<Rule> CODEC = RecordCodec.builder(Rule.class)
                        .required("if_true", Rule::ifTrue, BlockTest.Definition.CODEC)
                        .required("then", Rule::then, Definition.CODEC)
                        .build();
            }
        }

        record CopyProperties(Definition source) implements Definition {
            static final MapCodec<CopyProperties> CODEC = RecordCodec.builder(CopyProperties.class)
                    .required("source", CopyProperties::source, Definition.CODEC)
                    .buildMap();

            @Override
            public StateSource compile(final FeatureLibrary library) {
                final StateSource base = source.compile(library);
                return (region, random, x, y, z) -> {
                    final BlockState existing = region.state(x, y, z);
                    BlockState state = region.state(base.pickOrKeep(region, random, x, y, z));
                    for (final BlockProperty<?> property : existing.type().properties()) {
                        state = copy(existing, state, property);
                    }
                    return region.id(state);
                };
            }

            private static <T> BlockState copy(final BlockState from, final BlockState to, final BlockProperty<T> property) {
                return to.withIfAllowed(property, from.get(property));
            }
        }

        private static char[] stateIds(final FeatureLibrary library, final List<BlockData> states) {
            final char[] ids = new char[states.size()];
            for (int i = 0; i < ids.length; i++) {
                ids[i] = library.state(states.get(i));
            }
            return ids;
        }

        /**
         * {@return the state at the place the noise points to along the list}
         */
        private static char pickByNoise(final char[] states, final float noise) {
            final float placement = Math.clamp((1.0F + noise) / 2.0F, 0.0F, 0.9999F);
            return states[(int) (placement * states.length)];
        }

        private static double clampedMap(final double value, final double fromLow, final double fromHigh, final double toLow, final double toHigh) {
            final double t = Math.clamp((value - fromLow) / (fromHigh - fromLow), 0.0, 1.0);
            return toLow + t * (toHigh - toLow);
        }

        private static Codec<Float> positiveScale() {
            return Codec.FLOAT.validate(CommonCodecs.check(scale -> scale > 0.0F, scale -> "Expected a positive scale, got " + scale));
        }

        private static Codec<List<BlockData>> nonEmptyStates() {
            return BlockStateCodecs.STATE.listOf(1, Integer.MAX_VALUE);
        }
    }
}
