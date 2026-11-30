package fr.euphyllia.fidorial.server.world.structure.processor;

import fr.euphyllia.fidorial.server.world.chunk.BlockState;
import fr.euphyllia.fidorial.server.world.generation.data.RuleTestDefinition;
import fr.euphyllia.fidorial.server.world.generation.random.LegacyRandom;
import fr.fidorial.registry.TagKey;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.world.block.BlockData;
import fr.fidorial.world.block.BlockType;

import java.util.List;
import java.util.Set;
import java.util.function.Function;

public interface RuleTest {

    RuleTest ALWAYS_TRUE = (_, _, _) -> true;

    boolean test(BlockState state, int y, LegacyRandom random);

    static RuleTest block(final TypedKey<BlockType> block) {
        return (state, _, _) -> state.name().equals(block);
    }

    static RuleTest randomBlock(final TypedKey<BlockType> block, final float probability) {
        return (state, _, random) -> state.name().equals(block) && random.nextFloat() < probability;
    }

    /**
     * {@return the test of a definition}
     *
     * @param tags the blocks of a tag of the data packs
     */
    static RuleTest of(final RuleTestDefinition definition, final Function<TagKey<BlockType>, Set<TypedKey<BlockType>>> tags) {
        return switch (definition) {
            case RuleTestDefinition.AlwaysTrue() -> ALWAYS_TRUE;
            case RuleTestDefinition.BlockMatch(final TypedKey<BlockType> block) -> block(block);
            case RuleTestDefinition.BlockstateMatch(final BlockData blockState) -> {
                final BlockState expected = BlockState.of(blockState);
                yield (state, _, _) -> state.equals(expected);
            }
            case RuleTestDefinition.TagMatch(final TagKey<BlockType> tag) -> {
                final Set<TypedKey<BlockType>> blocks = tags.apply(tag);
                yield (state, _, _) -> blocks.contains(state.name());
            }
            case RuleTestDefinition.RandomBlockMatch(final TypedKey<BlockType> block, final float probability) ->
                    randomBlock(block, probability);
            case RuleTestDefinition.RandomBlockstateMatch(final BlockData blockState, final float probability) -> {
                final BlockState expected = BlockState.of(blockState);
                yield (state, _, random) -> state.equals(expected) && random.nextFloat() < probability;
            }
            case RuleTestDefinition.HeightMatch(final int minInclusive, final int maxInclusive) ->
                    (_, y, _) -> minInclusive <= y && y <= maxInclusive;
            case RuleTestDefinition.AllOf(final List<RuleTestDefinition> rules) -> {
                final RuleTest[] parts = ofAll(rules, tags);
                yield (state, y, random) -> {
                    for (final RuleTest part : parts) {
                        if (!part.test(state, y, random)) {
                            return false;
                        }
                    }
                    return true;
                };
            }
            case RuleTestDefinition.AnyOf(final List<RuleTestDefinition> rules) -> {
                final RuleTest[] parts = ofAll(rules, tags);
                yield (state, y, random) -> {
                    for (final RuleTest part : parts) {
                        if (part.test(state, y, random)) {
                            return true;
                        }
                    }
                    return false;
                };
            }
            case RuleTestDefinition.Not(final RuleTestDefinition rule) -> {
                final RuleTest inner = of(rule, tags);
                yield (state, y, random) -> !inner.test(state, y, random);
            }
        };
    }

    private static RuleTest[] ofAll(final List<RuleTestDefinition> definitions,
                                    final Function<TagKey<BlockType>, Set<TypedKey<BlockType>>> tags) {
        final RuleTest[] tests = new RuleTest[definitions.size()];
        for (int i = 0; i < tests.length; i++) {
            tests[i] = of(definitions.get(i), tags);
        }
        return tests;
    }
}
