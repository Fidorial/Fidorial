package fr.euphyllia.fidorial.server.registry;

import fr.euphyllia.fidorial.server.registry.data.LootTable;
import fr.euphyllia.fidorial.server.registry.data.TicketType;
import fr.euphyllia.fidorial.server.registry.data.worldgen.BiomeSourceType;
import fr.euphyllia.fidorial.server.registry.data.worldgen.BlockPredicateType;
import fr.euphyllia.fidorial.server.registry.data.worldgen.BlockStateProviderType;
import fr.euphyllia.fidorial.server.registry.data.worldgen.CarverType;
import fr.euphyllia.fidorial.server.registry.data.worldgen.ChunkGeneratorType;
import fr.euphyllia.fidorial.server.registry.data.worldgen.DensityFunctionType;
import fr.euphyllia.fidorial.server.registry.data.worldgen.FeatureSizeType;
import fr.euphyllia.fidorial.server.registry.data.worldgen.FeatureType;
import fr.euphyllia.fidorial.server.registry.data.worldgen.FloatProviderType;
import fr.euphyllia.fidorial.server.registry.data.worldgen.FoliagePlacerType;
import fr.euphyllia.fidorial.server.registry.data.worldgen.HeightProviderType;
import fr.euphyllia.fidorial.server.registry.data.worldgen.IntProviderType;
import fr.euphyllia.fidorial.server.registry.data.worldgen.MaterialConditionType;
import fr.euphyllia.fidorial.server.registry.data.worldgen.MaterialRuleType;
import fr.euphyllia.fidorial.server.registry.data.worldgen.PlacementModifierType;
import fr.euphyllia.fidorial.server.registry.data.worldgen.PoolAliasBindingType;
import fr.euphyllia.fidorial.server.registry.data.worldgen.PosRuleTestType;
import fr.euphyllia.fidorial.server.registry.data.worldgen.RootPlacerType;
import fr.euphyllia.fidorial.server.registry.data.worldgen.RuleBlockEntityModifierType;
import fr.euphyllia.fidorial.server.registry.data.worldgen.RuleTestType;
import fr.euphyllia.fidorial.server.registry.data.worldgen.StructurePlacementType;
import fr.euphyllia.fidorial.server.registry.data.worldgen.StructurePoolElementType;
import fr.euphyllia.fidorial.server.registry.data.worldgen.StructureProcessorType;
import fr.euphyllia.fidorial.server.registry.data.worldgen.StructureType;
import fr.euphyllia.fidorial.server.registry.data.worldgen.TreeDecoratorType;
import fr.euphyllia.fidorial.server.registry.data.worldgen.TrunkPlacerType;
import fr.euphyllia.fidorial.server.world.generation.NoiseSettings;
import fr.euphyllia.fidorial.server.world.generation.carver.Carver;
import fr.euphyllia.fidorial.server.world.generation.density.DensityFunctionDefinition;
import fr.euphyllia.fidorial.server.world.generation.feature.Feature;
import fr.euphyllia.fidorial.server.world.generation.feature.PlacedFeature;
import fr.euphyllia.fidorial.server.world.generation.material.MaterialConditionDefinition;
import fr.euphyllia.fidorial.server.world.generation.material.MaterialRuleDefinition;
import fr.euphyllia.fidorial.server.world.generation.noise.NoiseDefinition;
import fr.euphyllia.fidorial.server.world.structure.pool.TemplatePool;
import fr.euphyllia.fidorial.server.world.structure.processor.ProcessorList;
import fr.euphyllia.fidorial.server.world.structure.worldgen.StructureDefinition;
import fr.euphyllia.fidorial.server.world.structure.worldgen.StructureSet;
import fr.fidorial.annotation.MinecraftData;
import fr.fidorial.registry.RegistryKey;
import net.kyori.adventure.key.Key;

/**
 * Keys of the registries only the server reads.
 */
@MinecraftData
public final class ServerRegistryKey {
    /**
     * Registry key for {@code minecraft:block_predicate_type}.
     */
    public static final RegistryKey<BlockPredicateType> BLOCK_PREDICATE_TYPE = RegistryKey.of(Key.key("block_predicate_type"));

    /**
     * Registry key for {@code minecraft:float_provider_type}.
     */
    public static final RegistryKey<FloatProviderType> FLOAT_PROVIDER_TYPE = RegistryKey.of(Key.key("float_provider_type"));

    /**
     * Registry key for {@code minecraft:height_provider_type}.
     */
    public static final RegistryKey<HeightProviderType> HEIGHT_PROVIDER_TYPE = RegistryKey.of(Key.key("height_provider_type"));

    /**
     * Registry key for {@code minecraft:int_provider_type}.
     */
    public static final RegistryKey<IntProviderType> INT_PROVIDER_TYPE = RegistryKey.of(Key.key("int_provider_type"));

    /**
     * Registry key for {@code minecraft:loot_table}.
     */
    public static final RegistryKey<LootTable> LOOT_TABLE = RegistryKey.of(Key.key("loot_table"));

    /**
     * Registry key for {@code minecraft:pos_rule_test}.
     */
    public static final RegistryKey<PosRuleTestType> POS_RULE_TEST = RegistryKey.of(Key.key("pos_rule_test"));

    /**
     * Registry key for {@code minecraft:rule_block_entity_modifier}.
     */
    public static final RegistryKey<RuleBlockEntityModifierType> RULE_BLOCK_ENTITY_MODIFIER = RegistryKey.of(Key.key("rule_block_entity_modifier"));

    /**
     * Registry key for {@code minecraft:rule_test_type}.
     */
    public static final RegistryKey<RuleTestType> RULE_TEST_TYPE = RegistryKey.of(Key.key("rule_test_type"));

    /**
     * Registry key for {@code minecraft:ticket_type}.
     */
    public static final RegistryKey<TicketType> TICKET_TYPE = RegistryKey.of(Key.key("ticket_type"));

    /**
     * Registry key for {@code minecraft:worldgen/biome_source}.
     */
    public static final RegistryKey<BiomeSourceType> BIOME_SOURCE = RegistryKey.of(Key.key("worldgen/biome_source"));

    /**
     * Registry key for {@code minecraft:worldgen/block_state_provider_type}.
     */
    public static final RegistryKey<BlockStateProviderType> BLOCK_STATE_PROVIDER_TYPE = RegistryKey.of(Key.key("worldgen/block_state_provider_type"));

    /**
     * Registry key for {@code minecraft:worldgen/carver}.
     */
    public static final RegistryKey<Carver> CARVER = RegistryKey.of(Key.key("worldgen/carver"));

    /**
     * Registry key for {@code minecraft:worldgen/carver_type}.
     */
    public static final RegistryKey<CarverType> CARVER_TYPE = RegistryKey.of(Key.key("worldgen/carver_type"));

    /**
     * Registry key for {@code minecraft:worldgen/chunk_generator}.
     */
    public static final RegistryKey<ChunkGeneratorType> CHUNK_GENERATOR = RegistryKey.of(Key.key("worldgen/chunk_generator"));

    /**
     * Registry key for {@code minecraft:worldgen/density_function}.
     */
    public static final RegistryKey<DensityFunctionDefinition> DENSITY_FUNCTION = RegistryKey.of(Key.key("worldgen/density_function"));

    /**
     * Registry key for {@code minecraft:worldgen/density_function_type}.
     */
    public static final RegistryKey<DensityFunctionType> DENSITY_FUNCTION_TYPE = RegistryKey.of(Key.key("worldgen/density_function_type"));

    /**
     * Registry key for {@code minecraft:worldgen/feature}.
     */
    public static final RegistryKey<Feature> FEATURE = RegistryKey.of(Key.key("worldgen/feature"));

    /**
     * Registry key for {@code minecraft:worldgen/feature_type}.
     */
    public static final RegistryKey<FeatureType> FEATURE_TYPE = RegistryKey.of(Key.key("worldgen/feature_type"));

    /**
     * Registry key for {@code minecraft:worldgen/feature_size_type}.
     */
    public static final RegistryKey<FeatureSizeType> FEATURE_SIZE_TYPE = RegistryKey.of(Key.key("worldgen/feature_size_type"));

    /**
     * Registry key for {@code minecraft:worldgen/foliage_placer_type}.
     */
    public static final RegistryKey<FoliagePlacerType> FOLIAGE_PLACER_TYPE = RegistryKey.of(Key.key("worldgen/foliage_placer_type"));

    /**
     * Registry key for {@code minecraft:worldgen/material_condition}.
     */
    public static final RegistryKey<MaterialConditionDefinition> MATERIAL_CONDITION = RegistryKey.of(Key.key("worldgen/material_condition"));

    /**
     * Registry key for {@code minecraft:worldgen/material_condition_type}.
     */
    public static final RegistryKey<MaterialConditionType> MATERIAL_CONDITION_TYPE = RegistryKey.of(Key.key("worldgen/material_condition_type"));

    /**
     * Registry key for {@code minecraft:worldgen/material_rule}.
     */
    public static final RegistryKey<MaterialRuleDefinition> MATERIAL_RULE = RegistryKey.of(Key.key("worldgen/material_rule"));

    /**
     * Registry key for {@code minecraft:worldgen/material_rule_type}.
     */
    public static final RegistryKey<MaterialRuleType> MATERIAL_RULE_TYPE = RegistryKey.of(Key.key("worldgen/material_rule_type"));

    /**
     * Registry key for {@code minecraft:worldgen/noise}.
     */
    public static final RegistryKey<NoiseDefinition> NOISE = RegistryKey.of(Key.key("worldgen/noise"));

    /**
     * Registry key for {@code minecraft:worldgen/noise_settings}.
     */
    public static final RegistryKey<NoiseSettings> NOISE_SETTINGS = RegistryKey.of(Key.key("worldgen/noise_settings"));

    /**
     * Registry key for {@code minecraft:worldgen/placed_feature}.
     */
    public static final RegistryKey<PlacedFeature> PLACED_FEATURE = RegistryKey.of(Key.key("worldgen/placed_feature"));

    /**
     * Registry key for {@code minecraft:worldgen/placement_modifier_type}.
     */
    public static final RegistryKey<PlacementModifierType> PLACEMENT_MODIFIER_TYPE = RegistryKey.of(Key.key("worldgen/placement_modifier_type"));

    /**
     * Registry key for {@code minecraft:worldgen/pool_alias_binding}.
     */
    public static final RegistryKey<PoolAliasBindingType> POOL_ALIAS_BINDING = RegistryKey.of(Key.key("worldgen/pool_alias_binding"));

    /**
     * Registry key for {@code minecraft:worldgen/processor_list}.
     */
    public static final RegistryKey<ProcessorList> PROCESSOR_LIST = RegistryKey.of(Key.key("worldgen/processor_list"));

    /**
     * Registry key for {@code minecraft:worldgen/root_placer_type}.
     */
    public static final RegistryKey<RootPlacerType> ROOT_PLACER_TYPE = RegistryKey.of(Key.key("worldgen/root_placer_type"));

    /**
     * Registry key for {@code minecraft:worldgen/structure}.
     */
    public static final RegistryKey<StructureDefinition> STRUCTURE = RegistryKey.of(Key.key("worldgen/structure"));

    /**
     * Registry key for {@code minecraft:worldgen/structure_placement}.
     */
    public static final RegistryKey<StructurePlacementType> STRUCTURE_PLACEMENT = RegistryKey.of(Key.key("worldgen/structure_placement"));

    /**
     * Registry key for {@code minecraft:worldgen/structure_pool_element}.
     */
    public static final RegistryKey<StructurePoolElementType> STRUCTURE_POOL_ELEMENT = RegistryKey.of(Key.key("worldgen/structure_pool_element"));

    /**
     * Registry key for {@code minecraft:worldgen/structure_processor}.
     */
    public static final RegistryKey<StructureProcessorType> STRUCTURE_PROCESSOR = RegistryKey.of(Key.key("worldgen/structure_processor"));

    /**
     * Registry key for {@code minecraft:worldgen/structure_set}.
     */
    public static final RegistryKey<StructureSet> STRUCTURE_SET = RegistryKey.of(Key.key("worldgen/structure_set"));

    /**
     * Registry key for {@code minecraft:worldgen/structure_type}.
     */
    public static final RegistryKey<StructureType> STRUCTURE_TYPE = RegistryKey.of(Key.key("worldgen/structure_type"));

    /**
     * Registry key for {@code minecraft:worldgen/template_pool}.
     */
    public static final RegistryKey<TemplatePool> TEMPLATE_POOL = RegistryKey.of(Key.key("worldgen/template_pool"));

    /**
     * Registry key for {@code minecraft:worldgen/tree_decorator_type}.
     */
    public static final RegistryKey<TreeDecoratorType> TREE_DECORATOR_TYPE = RegistryKey.of(Key.key("worldgen/tree_decorator_type"));

    /**
     * Registry key for {@code minecraft:worldgen/trunk_placer_type}.
     */
    public static final RegistryKey<TrunkPlacerType> TRUNK_PLACER_TYPE = RegistryKey.of(Key.key("worldgen/trunk_placer_type"));

    private ServerRegistryKey() {
        throw new UnsupportedOperationException("ServerRegistryKey cannot be instantiated.");
    }
}
