package fr.fidorial.registrygen.model;

import java.util.List;

/**
 * Represents a collection of supported registries used within a Minecraft-related
 * registry system. Each registry is defined through a {@link RegistryTypeDefinition}.
 * <p>
 * This class provides a predefined list of registry types that are supported by
 * the system. Each registry is described using:
 * - An identifier: The unique string identifier for the registry.
 * - A type name: The descriptive name of the registry type.
 * - A keys class name: A derived name based on the type name, used for key management.
 * - A {@link RegistrySync}: whether the registry is baked into the client, synced
 * during the configuration phase, or never sent at all.
 * <p>
 * This list is the single source of truth for what gets generated: {@code ALL} drives
 * both the generated {@code *Keys} classes and the runtime registry dataset. Nothing
 * in Mojang's {@code registries.json} tells a datapack registry apart from a
 * client-side one, which is why {@link RegistrySync} is declared by hand here.
 * <p>
 * A registry {@linkplain RegistryTypeDefinition#bind(String) bound} to an existing API type uses
 * it for its values instead of a generated marker interface.
 *
 * @since 0.1.0
 */
public final class SupportedRegistries {

    public static final RegistryTypeDefinition ARGUMENT_TYPE = registry("minecraft:command_argument_type", "ArgumentType", RegistrySync./*FROZEN*/NONE);

    public static final RegistryTypeDefinition BLOCK = registry("minecraft:block", "BlockType", RegistrySync.FROZEN)
            .bind("fr.fidorial.world.block.BlockType");

    public static final RegistryTypeDefinition DIMENSION_TYPE = registry("minecraft:dimension_type", "DimensionType", RegistrySync.DYNAMIC)
            .bind("fr.fidorial.world.dimension.DimensionTypeDefinition");

    public static final RegistryTypeDefinition ENTITY_TYPE = registry("minecraft:entity_type", "EntityType", RegistrySync.FROZEN)
            .bind("fr.fidorial.entity.EntityType");

    public static final RegistryTypeDefinition ITEM = registry("minecraft:item", "Item", RegistrySync.FROZEN);

    public static final RegistryTypeDefinition SOUND_EVENT = registry("minecraft:sound_event", "SoundEvent", RegistrySync.FROZEN)
            .bind("fr.fidorial.sound.SoundEventDefinition");

    public static final List<RegistryTypeDefinition> ALL = List.of(
            // ARGUMENT_TYPE, - we don't want keys for it in the API
            registry("minecraft:attribute", "Attribute", RegistrySync.FROZEN),
            registry("minecraft:banner_pattern", "BannerPattern", RegistrySync.DYNAMIC),
            registry("minecraft:worldgen/biome", "Biome", RegistrySync.DYNAMIC).bind("fr.fidorial.world.biome.BiomeDefinition"),
            registry("minecraft:block_entity_type", "BlockEntityType", RegistrySync.FROZEN),
            registry("minecraft:block_sound_set", "BlockSoundSet", RegistrySync.DYNAMIC),
            registry("minecraft:block_transformer", "BlockTransformer", RegistrySync.DYNAMIC),
            BLOCK,
            registry("minecraft:worldgen/block_state_provider", "BlockStateProvider", RegistrySync.DYNAMIC),
            registry("minecraft:cat_sound_variant", "CatSoundVariant", RegistrySync.DYNAMIC)
                    .bind("fr.fidorial.entity.variant.CatSoundVariantDefinition"),
            registry("minecraft:cat_variant", "CatVariant", RegistrySync.DYNAMIC)
                    .bind("fr.fidorial.entity.variant.CatVariantDefinition"),
            registry("minecraft:chat_type", "ChatType", RegistrySync.DYNAMIC).bind("fr.fidorial.chat.ChatTypeDefinition"),
            registry("minecraft:chicken_sound_variant", "ChickenSoundVariant", RegistrySync.DYNAMIC)
                    .bind("fr.fidorial.entity.variant.ChickenSoundVariantDefinition"),
            registry("minecraft:chicken_variant", "ChickenVariant", RegistrySync.DYNAMIC)
                    .bind("fr.fidorial.entity.variant.ChickenVariantDefinition"),
            registry("minecraft:consume_effect_type", "ConsumeEffectType", RegistrySync.FROZEN),
            registry("minecraft:cow_sound_variant", "CowSoundVariant", RegistrySync.DYNAMIC)
                    .bind("fr.fidorial.entity.variant.CowSoundVariantDefinition"),
            registry("minecraft:cow_variant", "CowVariant", RegistrySync.DYNAMIC)
                    .bind("fr.fidorial.entity.variant.CowVariantDefinition"),
            registry("minecraft:custom_stat", "CustomStat", RegistrySync.FROZEN),
            registry("minecraft:damage_type", "DamageType", RegistrySync.DYNAMIC),
            registry("minecraft:data_component_type", "DataComponentType", RegistrySync.FROZEN)
                    .bind("fr.fidorial.item.data.DataComponentType<?>"),
            registry("minecraft:dialog", "Dialog", RegistrySync.DYNAMIC).bind("fr.fidorial.dialog.DialogDefinition"),
            registry("minecraft:decorated_pot_pattern", "DecoratedPotPattern", RegistrySync.DYNAMIC),
            registry("minecraft:debug_subscription", "DebugSubscription", RegistrySync.FROZEN),
            registry("minecraft:dispense_behavior", "DispenseBehavior", RegistrySync.DYNAMIC),
            registry("minecraft:dispense_behavior_type", "DispenseBehaviorType", RegistrySync.FROZEN),
            DIMENSION_TYPE,
            registry("minecraft:enchantment", "Enchantment", RegistrySync.DYNAMIC).bind("fr.fidorial.item.enchantment.EnchantmentDefinition"),
            ENTITY_TYPE,
            // registry("minecraft:environment_attribute", "EnvironmentAttribute", RegistrySync.FROZEN).bind("fr.fidorial.world.environment.EnvironmentAttributes"), TODO - i do not know if it entirely fits the API type
            registry("minecraft:frog_variant", "FrogVariant", RegistrySync.DYNAMIC)
                    .bind("fr.fidorial.entity.variant.FrogVariantDefinition"),
            registry("minecraft:fluid", "Fluid", RegistrySync.FROZEN),
            registry("minecraft:game_event", "GameEvent", RegistrySync.FROZEN),
            registry("minecraft:game_rule", "GameRule", RegistrySync.FROZEN),
            registry("minecraft:instrument", "Instrument", RegistrySync.DYNAMIC),
            ITEM,
            registry("minecraft:jukebox_song", "JukeboxSong", RegistrySync.DYNAMIC),
            registry("minecraft:map_decoration_type", "MapDecorationType", RegistrySync.FROZEN),
            registry("minecraft:menu", "MenuType", RegistrySync.FROZEN),
            registry("minecraft:mob_effect", "MobEffect", RegistrySync.FROZEN),
            registry("minecraft:painting_variant", "PaintingVariant", RegistrySync.DYNAMIC)
                    .bind("fr.fidorial.entity.variant.PaintingVariantDefinition"),
            registry("minecraft:particle_type", "ParticleType", RegistrySync.FROZEN),
            registry("minecraft:pig_sound_variant", "PigSoundVariant", RegistrySync.DYNAMIC)
                    .bind("fr.fidorial.entity.variant.PigSoundVariantDefinition"),
            registry("minecraft:pig_variant", "PigVariant", RegistrySync.DYNAMIC)
                    .bind("fr.fidorial.entity.variant.PigVariantDefinition"),
            // TODO: those should prob be bound to existing APIs
            registry("minecraft:potion", "Potion", RegistrySync.FROZEN),
            registry("minecraft:recipe_book_category", "RecipeBookCategory", RegistrySync.FROZEN),
            registry("minecraft:recipe_display", "RecipeDisplay", RegistrySync.FROZEN),
            registry("minecraft:slot_display", "SlotDisplay", RegistrySync.FROZEN),
            SOUND_EVENT,
            registry("minecraft:stat_type", "StatType", RegistrySync.FROZEN),
            registry("minecraft:sulfur_cube_archetype", "SulfurCubeArchetype", RegistrySync.DYNAMIC),
            registry("minecraft:test_environment", "TestEnvironment", RegistrySync.DYNAMIC),
            registry("minecraft:test_instance", "TestInstance", RegistrySync.DYNAMIC),
            registry("minecraft:timeline", "Timeline", RegistrySync.DYNAMIC),
            registry("minecraft:trim_material", "TrimMaterial", RegistrySync.DYNAMIC),
            registry("minecraft:trim_pattern", "TrimPattern", RegistrySync.DYNAMIC),
            registry("minecraft:villager_profession", "VillagerProfession", RegistrySync.FROZEN),
            registry("minecraft:villager_type", "VillagerType", RegistrySync.FROZEN),
            registry("minecraft:wolf_sound_variant", "WolfSoundVariant", RegistrySync.DYNAMIC)
                    .bind("fr.fidorial.entity.variant.WolfSoundVariantDefinition"),
            registry("minecraft:wolf_variant", "WolfVariant", RegistrySync.DYNAMIC)
                    .bind("fr.fidorial.entity.variant.WolfVariantDefinition"),
            registry("minecraft:world_clock", "WorldClock", RegistrySync.DYNAMIC),
            registry("minecraft:zombie_nautilus_variant", "ZombieNautilusVariant", RegistrySync.DYNAMIC)
                    .bind("fr.fidorial.entity.variant.ZombieNautilusVariantDefinition"));

    /**
     * The registries only the server reads, the world generation data and the types of its codecs,
     * whose keys are generated into the server module instead of the API.
     */
    public static final List<RegistryTypeDefinition> SERVER_ONLY = List.of(
            registry("minecraft:block_predicate_type", "worldgen.BlockPredicateType", RegistrySync.SERVER_ONLY),
            registry("minecraft:float_provider_type", "worldgen.FloatProviderType", RegistrySync.SERVER_ONLY),
            registry("minecraft:height_provider_type", "worldgen.HeightProviderType", RegistrySync.SERVER_ONLY),
            registry("minecraft:int_provider_type", "worldgen.IntProviderType", RegistrySync.SERVER_ONLY),
            registry("minecraft:loot_table", "LootTable", RegistrySync.SERVER_ONLY),
            registry("minecraft:pos_rule_test", "worldgen.PosRuleTestType", RegistrySync.SERVER_ONLY),
            registry("minecraft:rule_block_entity_modifier", "worldgen.RuleBlockEntityModifierType", RegistrySync.SERVER_ONLY),
            registry("minecraft:rule_test_type", "worldgen.RuleTestType", RegistrySync.SERVER_ONLY),
            registry("minecraft:ticket_type", "TicketType", RegistrySync.SERVER_ONLY),
            registry("minecraft:worldgen/biome_source", "worldgen.BiomeSourceType", RegistrySync.SERVER_ONLY),
            registry("minecraft:worldgen/block_state_provider_type", "worldgen.BlockStateProviderType", RegistrySync.SERVER_ONLY),
            registry("minecraft:worldgen/carver", "worldgen.Carver", RegistrySync.SERVER_ONLY)
                    .bind("fr.euphyllia.fidorial.server.world.generation.carver.Carver"),
            registry("minecraft:worldgen/carver_type", "worldgen.CarverType", RegistrySync.SERVER_ONLY),
            registry("minecraft:worldgen/chunk_generator", "worldgen.ChunkGeneratorType", RegistrySync.SERVER_ONLY),
            registry("minecraft:worldgen/density_function", "worldgen.DensityFunction", RegistrySync.SERVER_ONLY)
                    .bind("fr.euphyllia.fidorial.server.world.generation.density.DensityFunctionDefinition"),
            registry("minecraft:worldgen/density_function_type", "worldgen.DensityFunctionType", RegistrySync.SERVER_ONLY),
            registry("minecraft:worldgen/feature", "worldgen.Feature", RegistrySync.SERVER_ONLY)
                    .bind("fr.euphyllia.fidorial.server.world.generation.feature.Feature"),
            registry("minecraft:worldgen/feature_type", "worldgen.FeatureType", RegistrySync.SERVER_ONLY),
            registry("minecraft:worldgen/feature_size_type", "worldgen.FeatureSizeType", RegistrySync.SERVER_ONLY),
            registry("minecraft:worldgen/foliage_placer_type", "worldgen.FoliagePlacerType", RegistrySync.SERVER_ONLY),
            registry("minecraft:worldgen/material_condition", "worldgen.MaterialCondition", RegistrySync.SERVER_ONLY)
                    .bind("fr.euphyllia.fidorial.server.world.generation.material.MaterialConditionDefinition"),
            registry("minecraft:worldgen/material_condition_type", "worldgen.MaterialConditionType", RegistrySync.SERVER_ONLY),
            registry("minecraft:worldgen/material_rule", "worldgen.MaterialRule", RegistrySync.SERVER_ONLY)
                    .bind("fr.euphyllia.fidorial.server.world.generation.material.MaterialRuleDefinition"),
            registry("minecraft:worldgen/material_rule_type", "worldgen.MaterialRuleType", RegistrySync.SERVER_ONLY),
            registry("minecraft:worldgen/noise", "worldgen.Noise", RegistrySync.SERVER_ONLY)
                    .bind("fr.euphyllia.fidorial.server.world.generation.noise.NoiseDefinition"),
            registry("minecraft:worldgen/noise_settings", "worldgen.NoiseSettings", RegistrySync.SERVER_ONLY)
                    .bind("fr.euphyllia.fidorial.server.world.generation.NoiseSettings"),
            registry("minecraft:worldgen/placed_feature", "worldgen.PlacedFeature", RegistrySync.SERVER_ONLY)
                    .bind("fr.euphyllia.fidorial.server.world.generation.feature.PlacedFeature"),
            registry("minecraft:worldgen/placement_modifier_type", "worldgen.PlacementModifierType", RegistrySync.SERVER_ONLY),
            registry("minecraft:worldgen/pool_alias_binding", "worldgen.PoolAliasBindingType", RegistrySync.SERVER_ONLY),
            registry("minecraft:worldgen/processor_list", "worldgen.ProcessorList", RegistrySync.SERVER_ONLY)
                    .bind("fr.euphyllia.fidorial.server.world.structure.processor.ProcessorList"),
            registry("minecraft:worldgen/root_placer_type", "worldgen.RootPlacerType", RegistrySync.SERVER_ONLY),
            registry("minecraft:worldgen/structure", "worldgen.Structure", RegistrySync.SERVER_ONLY)
                    .bind("fr.euphyllia.fidorial.server.world.structure.worldgen.StructureDefinition"),
            registry("minecraft:worldgen/structure_placement", "worldgen.StructurePlacementType", RegistrySync.SERVER_ONLY),
            registry("minecraft:worldgen/structure_pool_element", "worldgen.StructurePoolElementType", RegistrySync.SERVER_ONLY),
            registry("minecraft:worldgen/structure_processor", "worldgen.StructureProcessorType", RegistrySync.SERVER_ONLY),
            registry("minecraft:worldgen/structure_set", "worldgen.StructureSet", RegistrySync.SERVER_ONLY)
                    .bind("fr.euphyllia.fidorial.server.world.structure.worldgen.StructureSet"),
            registry("minecraft:worldgen/structure_type", "worldgen.StructureType", RegistrySync.SERVER_ONLY),
            registry("minecraft:worldgen/template_pool", "worldgen.TemplatePool", RegistrySync.SERVER_ONLY)
                    .bind("fr.euphyllia.fidorial.server.world.structure.pool.TemplatePool"),
            registry("minecraft:worldgen/tree_decorator_type", "worldgen.TreeDecoratorType", RegistrySync.SERVER_ONLY),
            registry("minecraft:worldgen/trunk_placer_type", "worldgen.TrunkPlacerType", RegistrySync.SERVER_ONLY));

    private SupportedRegistries() {
    }

    private static RegistryTypeDefinition registry(final String identifier, final String qualifiedTypeName, final RegistrySync sync) {
        return RegistryTypeDefinition.parse(identifier, qualifiedTypeName, sync);
    }
}
