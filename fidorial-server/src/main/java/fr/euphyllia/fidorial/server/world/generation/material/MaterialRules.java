package fr.euphyllia.fidorial.server.world.generation.material;

import fr.euphyllia.fidorial.server.world.chunk.BlockState;
import fr.euphyllia.fidorial.server.world.generation.block.BlockLookup;
import fr.euphyllia.fidorial.server.world.generation.climate.BiomeClimate;
import fr.euphyllia.fidorial.server.world.generation.climate.BiomeInfo;
import fr.euphyllia.fidorial.server.world.generation.data.HeightContext;
import fr.euphyllia.fidorial.server.world.generation.data.WorldgenData;
import fr.euphyllia.fidorial.server.world.generation.density.Density;
import fr.euphyllia.fidorial.server.world.generation.density.DensityProgram;
import fr.euphyllia.fidorial.server.world.generation.noise.NoiseField;
import fr.euphyllia.fidorial.server.world.generation.random.BitRandom;
import fr.euphyllia.fidorial.server.world.generation.random.PositionalRandom;
import fr.euphyllia.fidorial.server.world.generation.value.HeightAnchor;
import fr.euphyllia.fidorial.server.world.generation.value.Values;
import fr.fidorial.registry.KeySet;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.registry.keys.BlockTypeKeys;
import fr.fidorial.world.biome.BiomeDefinition;
import fr.fidorial.world.block.BlockData;
import net.kyori.adventure.key.Key;
import net.kyori.adventure.text.logger.slf4j.ComponentLogger;
import org.jspecify.annotations.Nullable;

import java.util.Arrays;
import java.util.BitSet;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Compiles the material rules of a noise settings into evaluators bound to one {@link MaterialContext}. A rule
 * answers the block of the current position, or nothing; a sequence answers with its first rule that does.
 *
 * <p>Conditions that only depend on the column, or on the block, remember their answer until the context moves:
 * most of the tree is shared between the blocks of a column.</p>
 */
public final class MaterialRules {

    private static final ComponentLogger LOGGER = ComponentLogger.logger(MaterialRules.class);

    private static final Key CLAY_BANDS_RANDOM = Key.key("clay_bands");
    private static final Key ORE_RANDOM = Key.key("ore");

    /**
     * A compiled rule.
     */
    @FunctionalInterface
    public interface Rule {
        /**
         * {@return the block at the current position of the context, or {@code null} when the rule does not
         * apply there}
         */
        @Nullable BlockState apply();
    }

    @FunctionalInterface
    interface Condition {
        boolean test();
    }

    private final WorldgenData data;
    private final DensityProgram program;
    private final BiomeClimate climate;
    private final HeightContext heights;
    private final PositionalRandom worldRandom;
    private final MaterialContext context;
    private final Set<String> warned = new HashSet<>();

    /**
     * @param context the context the compiled rules read
     */
    public MaterialRules(final WorldgenData data, final DensityProgram program, final BiomeClimate climate,
                         final PositionalRandom worldRandom, final MaterialContext context) {
        this.data = data;
        this.program = program;
        this.climate = climate;
        this.heights = program.heights();
        this.worldRandom = worldRandom;
        this.context = context;
    }

    /**
     * {@return the layers of the badlands for a world, bottom first: terracotta with bands of colours}
     */
    public static BlockState[] clayBands(final PositionalRandom random, final BlockLookup blocks) {
        final BitRandom draw = random.named(CLAY_BANDS_RANDOM);
        final BlockState plain = blocks.state(BlockTypeKeys.TERRACOTTA);
        final BlockState[] bands = new BlockState[192];
        Arrays.fill(bands, plain);
        for (int i = 0; i < bands.length; i++) {
            i += draw.nextInt(5) + 1;
            if (i < bands.length) {
                bands[i] = blocks.state(BlockTypeKeys.ORANGE_TERRACOTTA);
            }
        }
        paintBands(draw, bands, 1, blocks.state(BlockTypeKeys.YELLOW_TERRACOTTA));
        paintBands(draw, bands, 2, blocks.state(BlockTypeKeys.BROWN_TERRACOTTA));
        paintBands(draw, bands, 1, blocks.state(BlockTypeKeys.RED_TERRACOTTA));
        final int whiteCount = draw.nextInt(15 - 9 + 1) + 9;
        final BlockState white = blocks.state(BlockTypeKeys.WHITE_TERRACOTTA);
        final BlockState lightGray = blocks.state(BlockTypeKeys.LIGHT_GRAY_TERRACOTTA);
        int painted = 0;
        for (int start = 0; painted < whiteCount && start < bands.length; start += draw.nextInt(16) + 4) {
            bands[start] = white;
            if (start - 1 > 0 && draw.nextBoolean()) {
                bands[start - 1] = lightGray;
            }
            if (start + 1 < bands.length && draw.nextBoolean()) {
                bands[start + 1] = lightGray;
            }
            painted++;
        }
        return bands;
    }

    private static void paintBands(final BitRandom draw, final BlockState[] bands, final int baseWidth, final BlockState state) {
        final int count = draw.nextInt(15 - 6 + 1) + 6;
        for (int i = 0; i < count; i++) {
            final int width = baseWidth + draw.nextInt(3);
            final int start = draw.nextInt(bands.length);
            for (int p = 0; start + p < bands.length && p < width; p++) {
                bands[start + p] = state;
            }
        }
    }

    private void warnOnce(final String message) {
        if (warned.add(message)) {
            LOGGER.warn("[worldgen] {}", message);
        }
    }

    /**
     * {@return a rule: the identifier of a named rule, or an inline definition}
     */
    public Rule rule(final MaterialRuleDefinition definition) {
        try {
            return compile(definition);
        } catch (final IllegalArgumentException invalid) {
            warnOnce("A material rule is invalid, it places nothing: " + invalid.getMessage());
            return () -> null;
        }
    }

    private Rule compile(final MaterialRuleDefinition definition) {
        return switch (definition) {
            case MaterialRuleDefinition.Named(final TypedKey<MaterialRuleDefinition> id) ->
                    compile(Values.decode(MaterialRuleDefinition.CODEC, data.get(id)));
            case MaterialRuleDefinition.Bandlands() -> () -> context.system().band(context.x, context.y, context.z);
            case MaterialRuleDefinition.Block(final BlockData resultState) -> {
                final BlockState state = BlockState.of(resultState);
                yield () -> state;
            }
            case MaterialRuleDefinition.Sequence(final List<MaterialRuleDefinition> sequence) -> sequence(sequence);
            case MaterialRuleDefinition.Condition(final MaterialConditionDefinition ifTrue, final MaterialRuleDefinition thenRun) -> {
                final Condition condition = condition(ifTrue);
                final Rule then = compile(thenRun);
                yield () -> condition.test() ? then.apply() : null;
            }
            case final MaterialRuleDefinition.OreVein vein -> oreVein(vein);
        };
    }

    private Rule sequence(final List<MaterialRuleDefinition> definitions) {
        final Rule[] ordered = new Rule[definitions.size()];
        for (int i = 0; i < ordered.length; i++) {
            ordered[i] = compile(definitions.get(i));
        }
        if (ordered.length == 1) {
            return ordered[0];
        }
        return () -> {
            for (final Rule rule : ordered) {
                final BlockState state = rule.apply();
                if (state != null) {
                    return state;
                }
            }
            return null;
        };
    }

    private Rule oreVein(final MaterialRuleDefinition.OreVein vein) {
        final BlockState ore = BlockState.of(vein.oreBlock());
        final BlockState rawOre = BlockState.of(vein.rawOreBlock());
        final BlockState filler = BlockState.of(vein.fillerBlock());
        final float rawChance = vein.rawOreChance();
        final Density density = program.compile(vein.density());
        final Density richness = program.compile(vein.richness());
        final Density gap = program.compile(vein.fillerGap());
        final PositionalRandom random = worldRandom.named(ORE_RANDOM).splitPositional();
        return () -> {
            final int x = context.x;
            final int y = context.y;
            final int z = context.z;
            final float strength = density.compute(context.densities(), x, y, z);
            if (strength <= 0.0F) {
                return null;
            }
            final BitRandom draw = random.at(x, y, z);
            if (draw.nextFloat() > strength) {
                return null;
            }
            final float rich = richness.compute(context.densities(), x, y, z);
            if (draw.nextFloat() < rich && gap.compute(context.densities(), x, y, z) < 0.0F) {
                return draw.nextFloat() < rawChance ? rawOre : ore;
            }
            return filler;
        };
    }

    /**
     * A condition that only depends on the column: computed once per column.
     */
    private abstract class ColumnCondition implements Condition {
        private long stamp = -1;
        private boolean value;

        @Override
        public final boolean test() {
            if (stamp != context.xzStamp) {
                stamp = context.xzStamp;
                value = compute();
            }
            return value;
        }

        abstract boolean compute();
    }

    /**
     * A condition that depends on the block: computed once per block.
     */
    private abstract class BlockCondition implements Condition {
        private long stamp = -1;
        private boolean value;

        @Override
        public final boolean test() {
            if (stamp != context.yStamp) {
                stamp = context.yStamp;
                value = compute();
            }
            return value;
        }

        abstract boolean compute();
    }

    private Condition condition(final MaterialConditionDefinition definition) {
        return switch (definition) {
            case MaterialConditionDefinition.Named(final TypedKey<MaterialConditionDefinition> id) ->
                    condition(Values.decode(MaterialConditionDefinition.CODEC, data.get(id)));
            case MaterialConditionDefinition.Biome(final KeySet<BiomeDefinition> biomeIs) -> biome(biomeIs);
            case final MaterialConditionDefinition.NoiseThreshold threshold -> noiseThreshold(threshold);
            case final MaterialConditionDefinition.VerticalGradient gradient -> verticalGradient(gradient);
            case MaterialConditionDefinition.YAbove(final HeightAnchor anchor, final int multiplier, final boolean addStone) -> {
                final int y = anchor.resolve(heights);
                yield new BlockCondition() {
                    @Override
                    boolean compute() {
                        return context.y + (addStone ? context.stoneAbove : 0) >= y + context.surfaceDepth * multiplier;
                    }
                };
            }
            case MaterialConditionDefinition.Water(final int offset, final int multiplier, final boolean addStone) -> new BlockCondition() {
                @Override
                boolean compute() {
                    return context.waterHeight == Integer.MIN_VALUE
                            || context.y + (addStone ? context.stoneAbove : 0) >= context.waterHeight + offset + context.surfaceDepth * multiplier;
                }
            };
            case MaterialConditionDefinition.Temperature() ->
                    () -> climate.coldEnoughToSnow(context.biome(), context.x, context.y, context.z, context.system().seaLevel());
            case MaterialConditionDefinition.Steep() -> new ColumnCondition() {
                @Override
                boolean compute() {
                    return context.gradientX <= -4 || context.gradientZ >= 4;
                }
            };
            case MaterialConditionDefinition.Not(final MaterialConditionDefinition invert) -> {
                final Condition inner = condition(invert);
                yield () -> !inner.test();
            }
            case MaterialConditionDefinition.Hole() -> new ColumnCondition() {
                @Override
                boolean compute() {
                    return context.surfaceDepth <= 0;
                }
            };
            case MaterialConditionDefinition.AbovePreliminarySurface() -> () -> context.y >= context.minSurfaceLevel();
            case final MaterialConditionDefinition.StoneDepth depth -> stoneDepth(depth);
        };
    }

    private Condition biome(final KeySet<BiomeDefinition> biomes) {
        final BitSet matching = new BitSet();
        for (final TypedKey<BiomeDefinition> biome : data.keys(biomes)) {
            final BiomeInfo info = context.system().biomes().find(biome);
            if (info != null) {
                matching.set(info.index());
            }
        }
        return new BlockCondition() {
            @Override
            boolean compute() {
                return matching.get(context.biome().index());
            }
        };
    }

    private Condition noiseThreshold(final MaterialConditionDefinition.NoiseThreshold threshold) {
        final NoiseField noise = program.noise(threshold.noise());
        final double min = threshold.minThreshold();
        final double max = threshold.maxThreshold();
        if (threshold.is3d()) {
            return new BlockCondition() {
                @Override
                boolean compute() {
                    final double value = noise.sample(context.x, context.y, context.z);
                    return value >= min && value <= max;
                }
            };
        }
        // the noise of a column is shared by the conditions on the same noise
        return new ColumnCondition() {
            @Override
            boolean compute() {
                final double value = noise.sample(context.x, 0.0, context.z);
                return value >= min && value <= max;
            }
        };
    }

    private Condition verticalGradient(final MaterialConditionDefinition.VerticalGradient gradient) {
        final int trueAtAndBelow = gradient.trueAtAndBelow().resolve(heights);
        final int falseAtAndAbove = gradient.falseAtAndAbove().resolve(heights);
        final PositionalRandom random = worldRandom.named(gradient.randomName()).splitPositional();
        return new BlockCondition() {
            @Override
            boolean compute() {
                final int y = context.y;
                if (y <= trueAtAndBelow) {
                    return true;
                }
                if (y >= falseAtAndAbove) {
                    return false;
                }
                final double probability = 1.0 + (y - (double) trueAtAndBelow) / (falseAtAndAbove - (double) trueAtAndBelow) * (0.0 - 1.0);
                return random.at(context.x, y, context.z).nextFloat() < probability;
            }
        };
    }

    private Condition stoneDepth(final MaterialConditionDefinition.StoneDepth depth) {
        final int offset = depth.offset();
        final boolean addSurfaceDepth = depth.addSurfaceDepth();
        final int secondaryRange = depth.secondaryDepthRange();
        final boolean ceiling = depth.surfaceType() == MaterialConditionDefinition.StoneDepth.SurfaceType.CEILING;
        return new BlockCondition() {
            @Override
            boolean compute() {
                final int stoneDepth = ceiling ? context.stoneBelow : context.stoneAbove;
                final int surface = addSurfaceDepth ? context.surfaceDepth : 0;
                final int secondary = secondaryRange == 0 ? 0
                        : (int) (0.0 + (context.surfaceSecondary() - -1.0) / (1.0 - -1.0) * (secondaryRange - 0.0));
                return stoneDepth <= 1 + offset + surface + secondary;
            }
        };
    }
}
