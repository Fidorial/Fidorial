package fr.euphyllia.fidorial.server.world.generation.material;

import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import fr.euphyllia.fidorial.server.codecs.BlockStateCodecs;
import fr.euphyllia.fidorial.server.codecs.DispatchCodecs;
import fr.euphyllia.fidorial.server.codecs.RecordCodec;
import fr.euphyllia.fidorial.server.codecs.ReferenceCodecs;
import fr.euphyllia.fidorial.server.registry.ServerRegistryKey;
import fr.euphyllia.fidorial.server.registry.keys.worldgen.MaterialRuleTypeKeys;
import fr.euphyllia.fidorial.server.world.generation.density.DensityFunctionDefinition;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.world.block.BlockData;

import java.util.List;

/**
 * A material rule as the data writes it: a named one, or one written in place.
 */
public sealed interface MaterialRuleDefinition {

    Codec<MaterialRuleDefinition> CODEC = Codec.lazyInitialized(() -> {
        final Codec<MaterialRuleDefinition> typed = DispatchCodecs.byType(ServerRegistryKey.MATERIAL_RULE_TYPE, List.of(
                DispatchCodecs.Typed.of(MaterialRuleTypeKeys.BANDLANDS, Bandlands.class, MapCodec.unit(Bandlands::new)),
                DispatchCodecs.Typed.of(MaterialRuleTypeKeys.BLOCK, Block.class, Block.CODEC),
                DispatchCodecs.Typed.of(MaterialRuleTypeKeys.SEQUENCE, Sequence.class, Sequence.CODEC),
                DispatchCodecs.Typed.of(MaterialRuleTypeKeys.CONDITION, Condition.class, Condition.CODEC),
                DispatchCodecs.Typed.of(MaterialRuleTypeKeys.ORE_VEIN, OreVein.class, OreVein.CODEC)));
        return Codec.either(ReferenceCodecs.key(ServerRegistryKey.MATERIAL_RULE), typed).xmap(
                either -> either.map(Named::new, rule -> rule),
                rule -> rule instanceof Named(final TypedKey<MaterialRuleDefinition> id) ? Either.left(id) : Either.right(rule));
    });

    record Named(TypedKey<MaterialRuleDefinition> id) implements MaterialRuleDefinition {
    }

    record Bandlands() implements MaterialRuleDefinition {
    }

    record Block(BlockData resultState) implements MaterialRuleDefinition {
        static final MapCodec<Block> CODEC = RecordCodec.builder(Block.class)
                .required("result_state", Block::resultState, BlockStateCodecs.STATE)
                .buildMap();
    }

    record Sequence(List<MaterialRuleDefinition> sequence) implements MaterialRuleDefinition {
        static final MapCodec<Sequence> CODEC = RecordCodec.builder(Sequence.class)
                .required("sequence", Sequence::sequence, MaterialRuleDefinition.CODEC.listOf())
                .buildMap();
    }

    record Condition(MaterialConditionDefinition ifTrue, MaterialRuleDefinition thenRun) implements MaterialRuleDefinition {
        static final MapCodec<Condition> CODEC = RecordCodec.builder(Condition.class)
                .required("if_true", Condition::ifTrue, MaterialConditionDefinition.CODEC)
                .required("then_run", Condition::thenRun, MaterialRuleDefinition.CODEC)
                .buildMap();
    }

    record OreVein(BlockData oreBlock, BlockData rawOreBlock, BlockData fillerBlock, float rawOreChance,
                   DensityFunctionDefinition density, DensityFunctionDefinition richness, DensityFunctionDefinition fillerGap)
            implements MaterialRuleDefinition {
        static final MapCodec<OreVein> CODEC = RecordCodec.builder(OreVein.class)
                .required("ore_block", OreVein::oreBlock, BlockStateCodecs.STATE)
                .required("raw_ore_block", OreVein::rawOreBlock, BlockStateCodecs.STATE)
                .required("filler_block", OreVein::fillerBlock, BlockStateCodecs.STATE)
                .required("raw_ore_chance", OreVein::rawOreChance, Codec.floatRange(0.0F, 1.0F))
                .required("density", OreVein::density, DensityFunctionDefinition.CODEC)
                .required("richness", OreVein::richness, DensityFunctionDefinition.CODEC)
                .required("filler_gap", OreVein::fillerGap, DensityFunctionDefinition.CODEC)
                .buildMap();
    }
}
