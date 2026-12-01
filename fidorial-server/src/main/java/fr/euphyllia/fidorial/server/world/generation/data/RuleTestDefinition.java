package fr.euphyllia.fidorial.server.world.generation.data;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import fr.euphyllia.fidorial.server.codecs.BlockStateCodecs;
import fr.euphyllia.fidorial.server.codecs.DispatchCodecs;
import fr.euphyllia.fidorial.server.codecs.RecordCodec;
import fr.euphyllia.fidorial.server.codecs.ReferenceCodecs;
import fr.euphyllia.fidorial.server.registry.ServerRegistryKey;
import fr.euphyllia.fidorial.server.registry.keys.worldgen.RuleTestTypeKeys;
import fr.fidorial.registry.RegistryKey;
import fr.fidorial.registry.TagKey;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.world.block.BlockData;
import fr.fidorial.world.block.BlockType;

import java.util.List;

/**
 * A test of a block state as the data writes it, shared by features and structure processors.
 */
public sealed interface RuleTestDefinition {

    Codec<RuleTestDefinition> CODEC = Codec.lazyInitialized(() -> DispatchCodecs.byType(ServerRegistryKey.RULE_TEST_TYPE, "predicate_type", List.of(
            DispatchCodecs.Typed.of(RuleTestTypeKeys.ALWAYS_TRUE, AlwaysTrue.class, MapCodec.unit(AlwaysTrue::new)),
            DispatchCodecs.Typed.of(RuleTestTypeKeys.BLOCK_MATCH, BlockMatch.class, BlockMatch.CODEC),
            DispatchCodecs.Typed.of(RuleTestTypeKeys.BLOCKSTATE_MATCH, BlockstateMatch.class, BlockstateMatch.CODEC),
            DispatchCodecs.Typed.of(RuleTestTypeKeys.TAG_MATCH, TagMatch.class, TagMatch.CODEC),
            DispatchCodecs.Typed.of(RuleTestTypeKeys.RANDOM_BLOCK_MATCH, RandomBlockMatch.class, RandomBlockMatch.CODEC),
            DispatchCodecs.Typed.of(RuleTestTypeKeys.RANDOM_BLOCKSTATE_MATCH, RandomBlockstateMatch.class, RandomBlockstateMatch.CODEC),
            DispatchCodecs.Typed.of(RuleTestTypeKeys.HEIGHT_MATCH, HeightMatch.class, HeightMatch.CODEC),
            DispatchCodecs.Typed.of(RuleTestTypeKeys.ALL_OF, AllOf.class, AllOf.CODEC),
            DispatchCodecs.Typed.of(RuleTestTypeKeys.ANY_OF, AnyOf.class, AnyOf.CODEC),
            DispatchCodecs.Typed.of(RuleTestTypeKeys.NOT, Not.class, Not.CODEC))));

    record AlwaysTrue() implements RuleTestDefinition {
    }

    record BlockMatch(TypedKey<BlockType> block) implements RuleTestDefinition {
        static final MapCodec<BlockMatch> CODEC = RecordCodec.builder(BlockMatch.class)
                .required("block", BlockMatch::block, ReferenceCodecs.key(RegistryKey.BLOCK))
                .buildMap();
    }

    record BlockstateMatch(BlockData blockState) implements RuleTestDefinition {
        static final MapCodec<BlockstateMatch> CODEC = RecordCodec.builder(BlockstateMatch.class)
                .required("block_state", BlockstateMatch::blockState, BlockStateCodecs.STATE)
                .buildMap();
    }

    record TagMatch(TagKey<BlockType> tag) implements RuleTestDefinition {
        static final MapCodec<TagMatch> CODEC = RecordCodec.builder(TagMatch.class)
                .required("tag", TagMatch::tag, ReferenceCodecs.tagId(RegistryKey.BLOCK))
                .buildMap();
    }

    record RandomBlockMatch(TypedKey<BlockType> block, float probability) implements RuleTestDefinition {
        static final MapCodec<RandomBlockMatch> CODEC = RecordCodec.builder(RandomBlockMatch.class)
                .required("block", RandomBlockMatch::block, ReferenceCodecs.key(RegistryKey.BLOCK))
                .required("probability", RandomBlockMatch::probability, Codec.FLOAT)
                .buildMap();
    }

    record RandomBlockstateMatch(BlockData blockState, float probability) implements RuleTestDefinition {
        static final MapCodec<RandomBlockstateMatch> CODEC = RecordCodec.builder(RandomBlockstateMatch.class)
                .required("block_state", RandomBlockstateMatch::blockState, BlockStateCodecs.STATE)
                .required("probability", RandomBlockstateMatch::probability, Codec.FLOAT)
                .buildMap();
    }

    record HeightMatch(int minInclusive, int maxInclusive) implements RuleTestDefinition {
        static final MapCodec<HeightMatch> CODEC = RecordCodec.builder(HeightMatch.class)
                .required("min_inclusive", HeightMatch::minInclusive, Codec.INT)
                .required("max_inclusive", HeightMatch::maxInclusive, Codec.INT)
                .buildMap();
    }

    record AllOf(List<RuleTestDefinition> rules) implements RuleTestDefinition {
        static final MapCodec<AllOf> CODEC = RecordCodec.builder(AllOf.class)
                .required("rules", AllOf::rules, RuleTestDefinition.CODEC.listOf())
                .buildMap();
    }

    record AnyOf(List<RuleTestDefinition> rules) implements RuleTestDefinition {
        static final MapCodec<AnyOf> CODEC = RecordCodec.builder(AnyOf.class)
                .required("rules", AnyOf::rules, RuleTestDefinition.CODEC.listOf())
                .buildMap();
    }

    record Not(RuleTestDefinition rule) implements RuleTestDefinition {
        static final MapCodec<Not> CODEC = RecordCodec.builder(Not.class)
                .required("rule", Not::rule, RuleTestDefinition.CODEC)
                .buildMap();
    }
}
