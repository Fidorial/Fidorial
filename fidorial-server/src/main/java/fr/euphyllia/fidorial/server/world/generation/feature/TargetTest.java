package fr.euphyllia.fidorial.server.world.generation.feature;

import fr.euphyllia.fidorial.server.world.generation.data.RuleTestDefinition;
import fr.euphyllia.fidorial.server.world.generation.random.BitRandom;
import fr.fidorial.registry.TagKey;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.world.block.BlockData;
import fr.fidorial.world.block.BlockType;

import java.util.List;
import java.util.Set;

/**
 * A test of the block a feature is about to replace, such as "any stone an ore can replace": the state, its
 * height, and sometimes a draw from the stream.
 */
@FunctionalInterface
public interface TargetTest {

    TargetTest ALWAYS = (_, _, _) -> true;

    TargetTest NEVER = (_, _, _) -> false;

    boolean test(char state, int y, BitRandom random);

    static TargetTest of(final RuleTestDefinition definition, final FeatureLibrary library) {
        final StateFlags states = library.context().states();
        return switch (definition) {
            case RuleTestDefinition.AlwaysTrue() -> ALWAYS;
            case RuleTestDefinition.BlockMatch(final TypedKey<BlockType> block) -> {
                final StateFlags.Membership members = states.membership(Set.of(block));
                yield (state, _, _) -> members.test(state);
            }
            case RuleTestDefinition.BlockstateMatch(final BlockData blockState) -> {
                final char expected = library.state(blockState);
                yield (state, _, _) -> state == expected;
            }
            case RuleTestDefinition.TagMatch(final TagKey<BlockType> tag) -> {
                final StateFlags.Membership members = states.membership(tag);
                yield (state, _, _) -> members.test(state);
            }
            case RuleTestDefinition.RandomBlockMatch(final TypedKey<BlockType> block, final float probability) -> {
                final StateFlags.Membership members = states.membership(Set.of(block));
                yield (state, _, random) -> members.test(state) && random.nextFloat() < probability;
            }
            case RuleTestDefinition.RandomBlockstateMatch(final BlockData blockState, final float probability) -> {
                final char expected = library.state(blockState);
                yield (state, _, random) -> state == expected && random.nextFloat() < probability;
            }
            case RuleTestDefinition.HeightMatch(final int minInclusive, final int maxInclusive) ->
                    (_, y, _) -> minInclusive <= y && y <= maxInclusive;
            case RuleTestDefinition.AllOf(final List<RuleTestDefinition> rules) -> {
                final TargetTest[] parts = ofAll(rules, library);
                yield (state, y, random) -> {
                    for (final TargetTest part : parts) {
                        if (!part.test(state, y, random)) {
                            return false;
                        }
                    }
                    return true;
                };
            }
            case RuleTestDefinition.AnyOf(final List<RuleTestDefinition> rules) -> {
                final TargetTest[] parts = ofAll(rules, library);
                yield (state, y, random) -> {
                    for (final TargetTest part : parts) {
                        if (part.test(state, y, random)) {
                            return true;
                        }
                    }
                    return false;
                };
            }
            case RuleTestDefinition.Not(final RuleTestDefinition rule) -> {
                final TargetTest inner = of(rule, library);
                yield (state, y, random) -> !inner.test(state, y, random);
            }
        };
    }

    private static TargetTest[] ofAll(final List<RuleTestDefinition> definitions, final FeatureLibrary library) {
        final TargetTest[] tests = new TargetTest[definitions.size()];
        for (int i = 0; i < tests.length; i++) {
            tests[i] = of(definitions.get(i), library);
        }
        return tests;
    }
}
