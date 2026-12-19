package fr.fidorial.registry;

import fr.fidorial.annotation.MinecraftData;
import fr.fidorial.chat.ChatTypeDefinition;
import fr.fidorial.dialog.DialogDefinition;
import fr.fidorial.entity.EntityType;
import fr.fidorial.entity.variant.CatSoundVariantDefinition;
import fr.fidorial.entity.variant.CatVariantDefinition;
import fr.fidorial.entity.variant.ChickenSoundVariantDefinition;
import fr.fidorial.entity.variant.ChickenVariantDefinition;
import fr.fidorial.entity.variant.CowSoundVariantDefinition;
import fr.fidorial.entity.variant.CowVariantDefinition;
import fr.fidorial.entity.variant.FrogVariantDefinition;
import fr.fidorial.entity.variant.PaintingVariantDefinition;
import fr.fidorial.entity.variant.PigSoundVariantDefinition;
import fr.fidorial.entity.variant.PigVariantDefinition;
import fr.fidorial.entity.variant.WolfSoundVariantDefinition;
import fr.fidorial.entity.variant.WolfVariantDefinition;
import fr.fidorial.entity.variant.ZombieNautilusVariantDefinition;
import fr.fidorial.item.data.DataComponentType;
import fr.fidorial.item.enchantment.EnchantmentDefinition;
import fr.fidorial.registry.data.Attribute;
import fr.fidorial.registry.data.BannerPattern;
import fr.fidorial.registry.data.BlockEntityType;
import fr.fidorial.registry.data.BlockSoundSet;
import fr.fidorial.registry.data.BlockStateProvider;
import fr.fidorial.registry.data.BlockTransformer;
import fr.fidorial.registry.data.ConsumeEffectType;
import fr.fidorial.registry.data.CustomStat;
import fr.fidorial.registry.data.DamageType;
import fr.fidorial.registry.data.DebugSubscription;
import fr.fidorial.registry.data.DecoratedPotPattern;
import fr.fidorial.registry.data.DispenseBehavior;
import fr.fidorial.registry.data.DispenseBehaviorType;
import fr.fidorial.registry.data.Fluid;
import fr.fidorial.registry.data.GameEvent;
import fr.fidorial.registry.data.GameRule;
import fr.fidorial.registry.data.Instrument;
import fr.fidorial.registry.data.Item;
import fr.fidorial.registry.data.JukeboxSong;
import fr.fidorial.registry.data.MapDecorationType;
import fr.fidorial.registry.data.MenuType;
import fr.fidorial.registry.data.MobEffect;
import fr.fidorial.registry.data.ParticleType;
import fr.fidorial.registry.data.Potion;
import fr.fidorial.registry.data.RecipeBookCategory;
import fr.fidorial.registry.data.RecipeDisplay;
import fr.fidorial.registry.data.SlotDisplay;
import fr.fidorial.registry.data.StatType;
import fr.fidorial.registry.data.SulfurCubeArchetype;
import fr.fidorial.registry.data.TestEnvironment;
import fr.fidorial.registry.data.TestInstance;
import fr.fidorial.registry.data.Timeline;
import fr.fidorial.registry.data.TrimMaterial;
import fr.fidorial.registry.data.TrimPattern;
import fr.fidorial.registry.data.VillagerProfession;
import fr.fidorial.registry.data.VillagerType;
import fr.fidorial.registry.data.WorldClock;
import fr.fidorial.sound.SoundEventDefinition;
import fr.fidorial.world.biome.BiomeDefinition;
import fr.fidorial.world.block.BlockType;
import fr.fidorial.world.dimension.DimensionTypeDefinition;
import java.util.Objects;
import net.kyori.adventure.key.Key;
import net.kyori.adventure.key.KeyPattern;
import org.jspecify.annotations.Nullable;

/**
 * Identifies a Minecraft registry.
 *
 * @param <T> marker type for entries contained by the registry
 * @param key namespaced registry identifier
 */
@MinecraftData
public record RegistryKey<T>(Key key) {
    /**
     * Registry key for {@code minecraft:attribute}.
     */
    public static final RegistryKey<Attribute> ATTRIBUTE = of("attribute");

    /**
     * Registry key for {@code minecraft:banner_pattern}.
     */
    public static final RegistryKey<BannerPattern> BANNER_PATTERN = of("banner_pattern");

    /**
     * Registry key for {@code minecraft:worldgen/biome}.
     */
    public static final RegistryKey<BiomeDefinition> BIOME = of("worldgen/biome");

    /**
     * Registry key for {@code minecraft:block_entity_type}.
     */
    public static final RegistryKey<BlockEntityType> BLOCK_ENTITY_TYPE = of("block_entity_type");

    /**
     * Registry key for {@code minecraft:block_sound_set}.
     */
    public static final RegistryKey<BlockSoundSet> BLOCK_SOUND_SET = of("block_sound_set");

    /**
     * Registry key for {@code minecraft:block_transformer}.
     */
    public static final RegistryKey<BlockTransformer> BLOCK_TRANSFORMER = of("block_transformer");

    /**
     * Registry key for {@code minecraft:block}.
     */
    public static final RegistryKey<BlockType> BLOCK = of("block");

    /**
     * Registry key for {@code minecraft:worldgen/block_state_provider}.
     */
    public static final RegistryKey<BlockStateProvider> BLOCK_STATE_PROVIDER = of("worldgen/block_state_provider");

    /**
     * Registry key for {@code minecraft:cat_sound_variant}.
     */
    public static final RegistryKey<CatSoundVariantDefinition> CAT_SOUND_VARIANT = of("cat_sound_variant");

    /**
     * Registry key for {@code minecraft:cat_variant}.
     */
    public static final RegistryKey<CatVariantDefinition> CAT_VARIANT = of("cat_variant");

    /**
     * Registry key for {@code minecraft:chat_type}.
     */
    public static final RegistryKey<ChatTypeDefinition> CHAT_TYPE = of("chat_type");

    /**
     * Registry key for {@code minecraft:chicken_sound_variant}.
     */
    public static final RegistryKey<ChickenSoundVariantDefinition> CHICKEN_SOUND_VARIANT = of("chicken_sound_variant");

    /**
     * Registry key for {@code minecraft:chicken_variant}.
     */
    public static final RegistryKey<ChickenVariantDefinition> CHICKEN_VARIANT = of("chicken_variant");

    /**
     * Registry key for {@code minecraft:consume_effect_type}.
     */
    public static final RegistryKey<ConsumeEffectType> CONSUME_EFFECT_TYPE = of("consume_effect_type");

    /**
     * Registry key for {@code minecraft:cow_sound_variant}.
     */
    public static final RegistryKey<CowSoundVariantDefinition> COW_SOUND_VARIANT = of("cow_sound_variant");

    /**
     * Registry key for {@code minecraft:cow_variant}.
     */
    public static final RegistryKey<CowVariantDefinition> COW_VARIANT = of("cow_variant");

    /**
     * Registry key for {@code minecraft:custom_stat}.
     */
    public static final RegistryKey<CustomStat> CUSTOM_STAT = of("custom_stat");

    /**
     * Registry key for {@code minecraft:damage_type}.
     */
    public static final RegistryKey<DamageType> DAMAGE_TYPE = of("damage_type");

    /**
     * Registry key for {@code minecraft:data_component_type}.
     */
    public static final RegistryKey<DataComponentType<?>> DATA_COMPONENT_TYPE = of("data_component_type");

    /**
     * Registry key for {@code minecraft:dialog}.
     */
    public static final RegistryKey<DialogDefinition> DIALOG = of("dialog");

    /**
     * Registry key for {@code minecraft:decorated_pot_pattern}.
     */
    public static final RegistryKey<DecoratedPotPattern> DECORATED_POT_PATTERN = of("decorated_pot_pattern");

    /**
     * Registry key for {@code minecraft:debug_subscription}.
     */
    public static final RegistryKey<DebugSubscription> DEBUG_SUBSCRIPTION = of("debug_subscription");

    /**
     * Registry key for {@code minecraft:dispense_behavior}.
     */
    public static final RegistryKey<DispenseBehavior> DISPENSE_BEHAVIOR = of("dispense_behavior");

    /**
     * Registry key for {@code minecraft:dispense_behavior_type}.
     */
    public static final RegistryKey<DispenseBehaviorType> DISPENSE_BEHAVIOR_TYPE = of("dispense_behavior_type");

    /**
     * Registry key for {@code minecraft:dimension_type}.
     */
    public static final RegistryKey<DimensionTypeDefinition> DIMENSION_TYPE = of("dimension_type");

    /**
     * Registry key for {@code minecraft:enchantment}.
     */
    public static final RegistryKey<EnchantmentDefinition> ENCHANTMENT = of("enchantment");

    /**
     * Registry key for {@code minecraft:entity_type}.
     */
    public static final RegistryKey<EntityType> ENTITY_TYPE = of("entity_type");

    /**
     * Registry key for {@code minecraft:frog_variant}.
     */
    public static final RegistryKey<FrogVariantDefinition> FROG_VARIANT = of("frog_variant");

    /**
     * Registry key for {@code minecraft:fluid}.
     */
    public static final RegistryKey<Fluid> FLUID = of("fluid");

    /**
     * Registry key for {@code minecraft:game_event}.
     */
    public static final RegistryKey<GameEvent> GAME_EVENT = of("game_event");

    /**
     * Registry key for {@code minecraft:game_rule}.
     */
    public static final RegistryKey<GameRule> GAME_RULE = of("game_rule");

    /**
     * Registry key for {@code minecraft:instrument}.
     */
    public static final RegistryKey<Instrument> INSTRUMENT = of("instrument");

    /**
     * Registry key for {@code minecraft:item}.
     */
    public static final RegistryKey<Item> ITEM = of("item");

    /**
     * Registry key for {@code minecraft:jukebox_song}.
     */
    public static final RegistryKey<JukeboxSong> JUKEBOX_SONG = of("jukebox_song");

    /**
     * Registry key for {@code minecraft:map_decoration_type}.
     */
    public static final RegistryKey<MapDecorationType> MAP_DECORATION_TYPE = of("map_decoration_type");

    /**
     * Registry key for {@code minecraft:menu}.
     */
    public static final RegistryKey<MenuType> MENU = of("menu");

    /**
     * Registry key for {@code minecraft:mob_effect}.
     */
    public static final RegistryKey<MobEffect> MOB_EFFECT = of("mob_effect");

    /**
     * Registry key for {@code minecraft:painting_variant}.
     */
    public static final RegistryKey<PaintingVariantDefinition> PAINTING_VARIANT = of("painting_variant");

    /**
     * Registry key for {@code minecraft:particle_type}.
     */
    public static final RegistryKey<ParticleType> PARTICLE_TYPE = of("particle_type");

    /**
     * Registry key for {@code minecraft:pig_sound_variant}.
     */
    public static final RegistryKey<PigSoundVariantDefinition> PIG_SOUND_VARIANT = of("pig_sound_variant");

    /**
     * Registry key for {@code minecraft:pig_variant}.
     */
    public static final RegistryKey<PigVariantDefinition> PIG_VARIANT = of("pig_variant");

    /**
     * Registry key for {@code minecraft:potion}.
     */
    public static final RegistryKey<Potion> POTION = of("potion");

    /**
     * Registry key for {@code minecraft:recipe_book_category}.
     */
    public static final RegistryKey<RecipeBookCategory> RECIPE_BOOK_CATEGORY = of("recipe_book_category");

    /**
     * Registry key for {@code minecraft:recipe_display}.
     */
    public static final RegistryKey<RecipeDisplay> RECIPE_DISPLAY = of("recipe_display");

    /**
     * Registry key for {@code minecraft:slot_display}.
     */
    public static final RegistryKey<SlotDisplay> SLOT_DISPLAY = of("slot_display");

    /**
     * Registry key for {@code minecraft:sound_event}.
     */
    public static final RegistryKey<SoundEventDefinition> SOUND_EVENT = of("sound_event");

    /**
     * Registry key for {@code minecraft:stat_type}.
     */
    public static final RegistryKey<StatType> STAT_TYPE = of("stat_type");

    /**
     * Registry key for {@code minecraft:sulfur_cube_archetype}.
     */
    public static final RegistryKey<SulfurCubeArchetype> SULFUR_CUBE_ARCHETYPE = of("sulfur_cube_archetype");

    /**
     * Registry key for {@code minecraft:test_environment}.
     */
    public static final RegistryKey<TestEnvironment> TEST_ENVIRONMENT = of("test_environment");

    /**
     * Registry key for {@code minecraft:test_instance}.
     */
    public static final RegistryKey<TestInstance> TEST_INSTANCE = of("test_instance");

    /**
     * Registry key for {@code minecraft:timeline}.
     */
    public static final RegistryKey<Timeline> TIMELINE = of("timeline");

    /**
     * Registry key for {@code minecraft:trim_material}.
     */
    public static final RegistryKey<TrimMaterial> TRIM_MATERIAL = of("trim_material");

    /**
     * Registry key for {@code minecraft:trim_pattern}.
     */
    public static final RegistryKey<TrimPattern> TRIM_PATTERN = of("trim_pattern");

    /**
     * Registry key for {@code minecraft:villager_profession}.
     */
    public static final RegistryKey<VillagerProfession> VILLAGER_PROFESSION = of("villager_profession");

    /**
     * Registry key for {@code minecraft:villager_type}.
     */
    public static final RegistryKey<VillagerType> VILLAGER_TYPE = of("villager_type");

    /**
     * Registry key for {@code minecraft:wolf_sound_variant}.
     */
    public static final RegistryKey<WolfSoundVariantDefinition> WOLF_SOUND_VARIANT = of("wolf_sound_variant");

    /**
     * Registry key for {@code minecraft:wolf_variant}.
     */
    public static final RegistryKey<WolfVariantDefinition> WOLF_VARIANT = of("wolf_variant");

    /**
     * Registry key for {@code minecraft:world_clock}.
     */
    public static final RegistryKey<WorldClock> WORLD_CLOCK = of("world_clock");

    /**
     * Registry key for {@code minecraft:zombie_nautilus_variant}.
     */
    public static final RegistryKey<ZombieNautilusVariantDefinition> ZOMBIE_NAUTILUS_VARIANT = of("zombie_nautilus_variant");

    public RegistryKey {
        Objects.requireNonNull(key, "key");
    }

    private static <T> RegistryKey<T> of(@KeyPattern final String path) {
        return new RegistryKey<>(Key.key(path));
    }

    public static <T> RegistryKey<T> of(final Key key) {
        return new RegistryKey<>(key.key());
    }

    @Override
    public String toString() {
        return "RegistryKey[" + key + "]";
    }

    @Override
    public boolean equals(final @Nullable Object other) {
        return this == other || (other instanceof final RegistryKey<?> that && key.equals(that.key()));
    }

    @Override
    public int hashCode() {
        return key.hashCode();
    }
}
