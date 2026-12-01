package fr.euphyllia.fidorial.server.world.structure.processor;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import fr.euphyllia.fidorial.server.codecs.BlockStateCodecs;
import fr.euphyllia.fidorial.server.codecs.DispatchCodecs;
import fr.euphyllia.fidorial.server.codecs.RecordCodec;
import fr.euphyllia.fidorial.server.codecs.ReferenceCodecs;
import fr.euphyllia.fidorial.server.registry.ServerRegistryKey;
import fr.euphyllia.fidorial.server.registry.keys.worldgen.StructureProcessorTypeKeys;
import fr.euphyllia.fidorial.server.world.chunk.Heightmap;
import fr.euphyllia.fidorial.server.world.generation.data.RuleTestDefinition;
import fr.euphyllia.fidorial.server.world.generation.value.IntSource;
import fr.fidorial.registry.KeySet;
import fr.fidorial.registry.RegistryKey;
import fr.fidorial.world.block.BlockData;
import fr.fidorial.world.block.BlockType;
import fr.fidorial.world.dimension.IntProvider;
import org.jspecify.annotations.Nullable;

import java.util.List;

/**
 * A processor, as the data describes it, shared by the structures and the template features.
 */
public sealed interface ProcessorDefinition {

    Codec<ProcessorDefinition> CODEC = Codec.lazyInitialized(() -> DispatchCodecs.byType(ServerRegistryKey.STRUCTURE_PROCESSOR, "processor_type", List.of(
            DispatchCodecs.Typed.of(StructureProcessorTypeKeys.BLOCK_IGNORE, BlockIgnore.class, BlockIgnore.CODEC),
            DispatchCodecs.Typed.of(StructureProcessorTypeKeys.BLOCK_ROT, BlockRot.class, BlockRot.CODEC),
            DispatchCodecs.Typed.of(StructureProcessorTypeKeys.GRAVITY, Gravity.class, Gravity.CODEC),
            DispatchCodecs.Typed.of(StructureProcessorTypeKeys.JIGSAW_REPLACEMENT, JigsawReplacement.class, MapCodec.unit(JigsawReplacement::new)),
            DispatchCodecs.Typed.of(StructureProcessorTypeKeys.RULE, Rule.class, Rule.CODEC),
            DispatchCodecs.Typed.of(StructureProcessorTypeKeys.NOP, Nop.class, MapCodec.unit(Nop::new)),
            DispatchCodecs.Typed.of(StructureProcessorTypeKeys.BLOCK_AGE, BlockAge.class, BlockAge.CODEC),
            DispatchCodecs.Typed.of(StructureProcessorTypeKeys.BLACKSTONE_REPLACE, BlackstoneReplace.class, MapCodec.unit(BlackstoneReplace::new)),
            DispatchCodecs.Typed.of(StructureProcessorTypeKeys.LAVA_SUBMERGED_BLOCK, LavaSubmergedBlock.class, MapCodec.unit(LavaSubmergedBlock::new)),
            DispatchCodecs.Typed.of(StructureProcessorTypeKeys.PROTECTED_BLOCKS, ProtectedBlocks.class, ProtectedBlocks.CODEC),
            DispatchCodecs.Typed.of(StructureProcessorTypeKeys.CAPPED, Capped.class, Capped.CODEC))));

    /**
     * A list of processors: bare, or under a {@code processors} key.
     */
    Codec<List<ProcessorDefinition>> LIST_CODEC = Codec.withAlternative(
            CODEC.listOf().fieldOf("processors").codec(), CODEC.listOf());

    /**
     * Leaves out the blocks of some types; the data names them by states, of which only the type counts.
     */
    record BlockIgnore(List<BlockData> blocks) implements ProcessorDefinition {
        static final MapCodec<BlockIgnore> CODEC = RecordCodec.builder(BlockIgnore.class)
                .required("blocks", BlockIgnore::blocks, BlockStateCodecs.STATE.listOf())
                .buildMap();
    }

    record BlockRot(@Nullable KeySet<BlockType> rottableBlocks, float integrity) implements ProcessorDefinition {
        static final MapCodec<BlockRot> CODEC = RecordCodec.builder(BlockRot.class)
                .nullable("rottable_blocks", BlockRot::rottableBlocks, ReferenceCodecs.keySet(RegistryKey.BLOCK))
                .required("integrity", BlockRot::integrity, Codec.floatRange(0.0F, 1.0F))
                .buildMap();
    }

    record Gravity(Heightmap heightmap, int offset) implements ProcessorDefinition {
        static final MapCodec<Gravity> CODEC = RecordCodec.builder(Gravity.class)
                .field("heightmap", Gravity::heightmap, Heightmap.CODEC, Heightmap.WORLD_SURFACE_WG)
                .field("offset", Gravity::offset, Codec.INT, 0)
                .buildMap();
    }

    record JigsawReplacement() implements ProcessorDefinition {
    }

    record Rule(List<Replacement> rules) implements ProcessorDefinition {
        static final MapCodec<Rule> CODEC = RecordCodec.builder(Rule.class)
                .required("rules", Rule::rules, Replacement.CODEC.listOf())
                .buildMap();
    }

    /**
     * A rule of a rule processor: what it matches, and what it puts instead.
     */
    record Replacement(RuleTestDefinition inputPredicate, RuleTestDefinition locationPredicate, PosRuleTest.Definition positionPredicate,
                       BlockData outputState, BlockEntityModifier.Definition blockEntityModifier) {
        static final Codec<Replacement> CODEC = RecordCodec.builder(Replacement.class)
                .required("input_predicate", Replacement::inputPredicate, RuleTestDefinition.CODEC)
                .required("location_predicate", Replacement::locationPredicate, RuleTestDefinition.CODEC)
                .field("position_predicate", Replacement::positionPredicate, PosRuleTest.Definition.CODEC, new PosRuleTest.Definition.AlwaysTrue())
                .required("output_state", Replacement::outputState, BlockStateCodecs.STATE)
                .field("block_entity_modifier", Replacement::blockEntityModifier, BlockEntityModifier.Definition.CODEC,
                        new BlockEntityModifier.Definition.Passthrough())
                .build();
    }

    record Nop() implements ProcessorDefinition {
    }

    record BlockAge(float mossiness) implements ProcessorDefinition {
        static final MapCodec<BlockAge> CODEC = RecordCodec.builder(BlockAge.class)
                .required("mossiness", BlockAge::mossiness, Codec.FLOAT)
                .buildMap();
    }

    record BlackstoneReplace() implements ProcessorDefinition {
    }

    record LavaSubmergedBlock() implements ProcessorDefinition {
    }

    record ProtectedBlocks(KeySet<BlockType> value) implements ProcessorDefinition {
        static final MapCodec<ProtectedBlocks> CODEC = RecordCodec.builder(ProtectedBlocks.class)
                .required("value", ProtectedBlocks::value, ReferenceCodecs.keySet(RegistryKey.BLOCK))
                .buildMap();
    }

    record Capped(ProcessorDefinition delegate, IntProvider limit) implements ProcessorDefinition {
        static final MapCodec<Capped> CODEC = RecordCodec.builder(Capped.class)
                .required("delegate", Capped::delegate, ProcessorDefinition.CODEC)
                .required("limit", Capped::limit, IntSource.codec(1, Integer.MAX_VALUE))
                .buildMap();
    }
}
