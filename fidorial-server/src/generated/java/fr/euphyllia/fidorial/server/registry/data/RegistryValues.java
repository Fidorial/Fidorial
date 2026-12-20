package fr.euphyllia.fidorial.server.registry.data;

import com.google.common.base.Preconditions;
import fr.fidorial.annotation.MinecraftData;
import fr.fidorial.registry.RegistryKey;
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
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
import net.kyori.adventure.key.Key;
import org.jspecify.annotations.Nullable;

/// Values of the registries without a bound API type, each carrying only its key.
///
/// Generated from `SupportedRegistries`; do not edit.
@MinecraftData
public final class RegistryValues {
    private static final Map<Key, Function<Key, ?>> FACTORIES = factories();

    private RegistryValues() {
        throw new UnsupportedOperationException("RegistryValues cannot be instantiated.");
    }

    /// {@return the constructor of the values of `registry`, or `null` when it has a bound API type}
    ///
    /// @param registry the registry
    /// @param <T>      the value type
    @SuppressWarnings("unchecked")
    public static <T> @Nullable Function<Key, T> factory(final RegistryKey<T> registry) {
        return (Function<Key, T>) FACTORIES.get(registry.key());
    }

    private static Map<Key, Function<Key, ?>> factories() {
        final Map<Key, Function<Key, ?>> factories = new HashMap<>();
        factories.put(RegistryKey.ATTRIBUTE.key(), AttributeValue::new);
        factories.put(RegistryKey.BANNER_PATTERN.key(), BannerPatternValue::new);
        factories.put(RegistryKey.BLOCK_ENTITY_TYPE.key(), BlockEntityTypeValue::new);
        factories.put(RegistryKey.BLOCK_SOUND_SET.key(), BlockSoundSetValue::new);
        factories.put(RegistryKey.BLOCK_TRANSFORMER.key(), BlockTransformerValue::new);
        factories.put(RegistryKey.BLOCK_STATE_PROVIDER.key(), BlockStateProviderValue::new);
        factories.put(RegistryKey.CONSUME_EFFECT_TYPE.key(), ConsumeEffectTypeValue::new);
        factories.put(RegistryKey.CUSTOM_STAT.key(), CustomStatValue::new);
        factories.put(RegistryKey.DAMAGE_TYPE.key(), DamageTypeValue::new);
        factories.put(RegistryKey.DECORATED_POT_PATTERN.key(), DecoratedPotPatternValue::new);
        factories.put(RegistryKey.DEBUG_SUBSCRIPTION.key(), DebugSubscriptionValue::new);
        factories.put(RegistryKey.DISPENSE_BEHAVIOR.key(), DispenseBehaviorValue::new);
        factories.put(RegistryKey.DISPENSE_BEHAVIOR_TYPE.key(), DispenseBehaviorTypeValue::new);
        factories.put(RegistryKey.FLUID.key(), FluidValue::new);
        factories.put(RegistryKey.GAME_EVENT.key(), GameEventValue::new);
        factories.put(RegistryKey.GAME_RULE.key(), GameRuleValue::new);
        factories.put(RegistryKey.INSTRUMENT.key(), InstrumentValue::new);
        factories.put(RegistryKey.ITEM.key(), ItemValue::new);
        factories.put(RegistryKey.JUKEBOX_SONG.key(), JukeboxSongValue::new);
        factories.put(RegistryKey.MAP_DECORATION_TYPE.key(), MapDecorationTypeValue::new);
        factories.put(RegistryKey.MENU.key(), MenuTypeValue::new);
        factories.put(RegistryKey.MOB_EFFECT.key(), MobEffectValue::new);
        factories.put(RegistryKey.PARTICLE_TYPE.key(), ParticleTypeValue::new);
        factories.put(RegistryKey.POTION.key(), PotionValue::new);
        factories.put(RegistryKey.RECIPE_BOOK_CATEGORY.key(), RecipeBookCategoryValue::new);
        factories.put(RegistryKey.RECIPE_DISPLAY.key(), RecipeDisplayValue::new);
        factories.put(RegistryKey.SLOT_DISPLAY.key(), SlotDisplayValue::new);
        factories.put(RegistryKey.STAT_TYPE.key(), StatTypeValue::new);
        factories.put(RegistryKey.SULFUR_CUBE_ARCHETYPE.key(), SulfurCubeArchetypeValue::new);
        factories.put(RegistryKey.TEST_ENVIRONMENT.key(), TestEnvironmentValue::new);
        factories.put(RegistryKey.TEST_INSTANCE.key(), TestInstanceValue::new);
        factories.put(RegistryKey.TIMELINE.key(), TimelineValue::new);
        factories.put(RegistryKey.TRIM_MATERIAL.key(), TrimMaterialValue::new);
        factories.put(RegistryKey.TRIM_PATTERN.key(), TrimPatternValue::new);
        factories.put(RegistryKey.VILLAGER_PROFESSION.key(), VillagerProfessionValue::new);
        factories.put(RegistryKey.VILLAGER_TYPE.key(), VillagerTypeValue::new);
        factories.put(RegistryKey.WORLD_CLOCK.key(), WorldClockValue::new);
        return Map.copyOf(factories);
    }

    /// A `minecraft:attribute` entry.
    public record AttributeValue(Key key) implements Attribute {
        public AttributeValue {
            Preconditions.checkArgument(key != null, "The key of a minecraft:attribute value must not be null");
        }
    }

    /// A `minecraft:banner_pattern` entry.
    public record BannerPatternValue(Key key) implements BannerPattern {
        public BannerPatternValue {
            Preconditions.checkArgument(key != null, "The key of a minecraft:banner_pattern value must not be null");
        }
    }

    /// A `minecraft:block_entity_type` entry.
    public record BlockEntityTypeValue(Key key) implements BlockEntityType {
        public BlockEntityTypeValue {
            Preconditions.checkArgument(key != null, "The key of a minecraft:block_entity_type value must not be null");
        }
    }

    /// A `minecraft:block_sound_set` entry.
    public record BlockSoundSetValue(Key key) implements BlockSoundSet {
        public BlockSoundSetValue {
            Preconditions.checkArgument(key != null, "The key of a minecraft:block_sound_set value must not be null");
        }
    }

    /// A `minecraft:block_transformer` entry.
    public record BlockTransformerValue(Key key) implements BlockTransformer {
        public BlockTransformerValue {
            Preconditions.checkArgument(key != null, "The key of a minecraft:block_transformer value must not be null");
        }
    }

    /// A `minecraft:worldgen/block_state_provider` entry.
    public record BlockStateProviderValue(Key key) implements BlockStateProvider {
        public BlockStateProviderValue {
            Preconditions.checkArgument(key != null, "The key of a minecraft:worldgen/block_state_provider value must not be null");
        }
    }

    /// A `minecraft:consume_effect_type` entry.
    public record ConsumeEffectTypeValue(Key key) implements ConsumeEffectType {
        public ConsumeEffectTypeValue {
            Preconditions.checkArgument(key != null, "The key of a minecraft:consume_effect_type value must not be null");
        }
    }

    /// A `minecraft:custom_stat` entry.
    public record CustomStatValue(Key key) implements CustomStat {
        public CustomStatValue {
            Preconditions.checkArgument(key != null, "The key of a minecraft:custom_stat value must not be null");
        }
    }

    /// A `minecraft:damage_type` entry.
    public record DamageTypeValue(Key key) implements DamageType {
        public DamageTypeValue {
            Preconditions.checkArgument(key != null, "The key of a minecraft:damage_type value must not be null");
        }
    }

    /// A `minecraft:decorated_pot_pattern` entry.
    public record DecoratedPotPatternValue(Key key) implements DecoratedPotPattern {
        public DecoratedPotPatternValue {
            Preconditions.checkArgument(key != null, "The key of a minecraft:decorated_pot_pattern value must not be null");
        }
    }

    /// A `minecraft:debug_subscription` entry.
    public record DebugSubscriptionValue(Key key) implements DebugSubscription {
        public DebugSubscriptionValue {
            Preconditions.checkArgument(key != null, "The key of a minecraft:debug_subscription value must not be null");
        }
    }

    /// A `minecraft:dispense_behavior` entry.
    public record DispenseBehaviorValue(Key key) implements DispenseBehavior {
        public DispenseBehaviorValue {
            Preconditions.checkArgument(key != null, "The key of a minecraft:dispense_behavior value must not be null");
        }
    }

    /// A `minecraft:dispense_behavior_type` entry.
    public record DispenseBehaviorTypeValue(Key key) implements DispenseBehaviorType {
        public DispenseBehaviorTypeValue {
            Preconditions.checkArgument(key != null, "The key of a minecraft:dispense_behavior_type value must not be null");
        }
    }

    /// A `minecraft:fluid` entry.
    public record FluidValue(Key key) implements Fluid {
        public FluidValue {
            Preconditions.checkArgument(key != null, "The key of a minecraft:fluid value must not be null");
        }
    }

    /// A `minecraft:game_event` entry.
    public record GameEventValue(Key key) implements GameEvent {
        public GameEventValue {
            Preconditions.checkArgument(key != null, "The key of a minecraft:game_event value must not be null");
        }
    }

    /// A `minecraft:game_rule` entry.
    public record GameRuleValue(Key key) implements GameRule {
        public GameRuleValue {
            Preconditions.checkArgument(key != null, "The key of a minecraft:game_rule value must not be null");
        }
    }

    /// A `minecraft:instrument` entry.
    public record InstrumentValue(Key key) implements Instrument {
        public InstrumentValue {
            Preconditions.checkArgument(key != null, "The key of a minecraft:instrument value must not be null");
        }
    }

    /// A `minecraft:item` entry.
    public record ItemValue(Key key) implements Item {
        public ItemValue {
            Preconditions.checkArgument(key != null, "The key of a minecraft:item value must not be null");
        }
    }

    /// A `minecraft:jukebox_song` entry.
    public record JukeboxSongValue(Key key) implements JukeboxSong {
        public JukeboxSongValue {
            Preconditions.checkArgument(key != null, "The key of a minecraft:jukebox_song value must not be null");
        }
    }

    /// A `minecraft:map_decoration_type` entry.
    public record MapDecorationTypeValue(Key key) implements MapDecorationType {
        public MapDecorationTypeValue {
            Preconditions.checkArgument(key != null, "The key of a minecraft:map_decoration_type value must not be null");
        }
    }

    /// A `minecraft:menu` entry.
    public record MenuTypeValue(Key key) implements MenuType {
        public MenuTypeValue {
            Preconditions.checkArgument(key != null, "The key of a minecraft:menu value must not be null");
        }
    }

    /// A `minecraft:mob_effect` entry.
    public record MobEffectValue(Key key) implements MobEffect {
        public MobEffectValue {
            Preconditions.checkArgument(key != null, "The key of a minecraft:mob_effect value must not be null");
        }
    }

    /// A `minecraft:particle_type` entry.
    public record ParticleTypeValue(Key key) implements ParticleType {
        public ParticleTypeValue {
            Preconditions.checkArgument(key != null, "The key of a minecraft:particle_type value must not be null");
        }
    }

    /// A `minecraft:potion` entry.
    public record PotionValue(Key key) implements Potion {
        public PotionValue {
            Preconditions.checkArgument(key != null, "The key of a minecraft:potion value must not be null");
        }
    }

    /// A `minecraft:recipe_book_category` entry.
    public record RecipeBookCategoryValue(Key key) implements RecipeBookCategory {
        public RecipeBookCategoryValue {
            Preconditions.checkArgument(key != null, "The key of a minecraft:recipe_book_category value must not be null");
        }
    }

    /// A `minecraft:recipe_display` entry.
    public record RecipeDisplayValue(Key key) implements RecipeDisplay {
        public RecipeDisplayValue {
            Preconditions.checkArgument(key != null, "The key of a minecraft:recipe_display value must not be null");
        }
    }

    /// A `minecraft:slot_display` entry.
    public record SlotDisplayValue(Key key) implements SlotDisplay {
        public SlotDisplayValue {
            Preconditions.checkArgument(key != null, "The key of a minecraft:slot_display value must not be null");
        }
    }

    /// A `minecraft:stat_type` entry.
    public record StatTypeValue(Key key) implements StatType {
        public StatTypeValue {
            Preconditions.checkArgument(key != null, "The key of a minecraft:stat_type value must not be null");
        }
    }

    /// A `minecraft:sulfur_cube_archetype` entry.
    public record SulfurCubeArchetypeValue(Key key) implements SulfurCubeArchetype {
        public SulfurCubeArchetypeValue {
            Preconditions.checkArgument(key != null, "The key of a minecraft:sulfur_cube_archetype value must not be null");
        }
    }

    /// A `minecraft:test_environment` entry.
    public record TestEnvironmentValue(Key key) implements TestEnvironment {
        public TestEnvironmentValue {
            Preconditions.checkArgument(key != null, "The key of a minecraft:test_environment value must not be null");
        }
    }

    /// A `minecraft:test_instance` entry.
    public record TestInstanceValue(Key key) implements TestInstance {
        public TestInstanceValue {
            Preconditions.checkArgument(key != null, "The key of a minecraft:test_instance value must not be null");
        }
    }

    /// A `minecraft:timeline` entry.
    public record TimelineValue(Key key) implements Timeline {
        public TimelineValue {
            Preconditions.checkArgument(key != null, "The key of a minecraft:timeline value must not be null");
        }
    }

    /// A `minecraft:trim_material` entry.
    public record TrimMaterialValue(Key key) implements TrimMaterial {
        public TrimMaterialValue {
            Preconditions.checkArgument(key != null, "The key of a minecraft:trim_material value must not be null");
        }
    }

    /// A `minecraft:trim_pattern` entry.
    public record TrimPatternValue(Key key) implements TrimPattern {
        public TrimPatternValue {
            Preconditions.checkArgument(key != null, "The key of a minecraft:trim_pattern value must not be null");
        }
    }

    /// A `minecraft:villager_profession` entry.
    public record VillagerProfessionValue(Key key) implements VillagerProfession {
        public VillagerProfessionValue {
            Preconditions.checkArgument(key != null, "The key of a minecraft:villager_profession value must not be null");
        }
    }

    /// A `minecraft:villager_type` entry.
    public record VillagerTypeValue(Key key) implements VillagerType {
        public VillagerTypeValue {
            Preconditions.checkArgument(key != null, "The key of a minecraft:villager_type value must not be null");
        }
    }

    /// A `minecraft:world_clock` entry.
    public record WorldClockValue(Key key) implements WorldClock {
        public WorldClockValue {
            Preconditions.checkArgument(key != null, "The key of a minecraft:world_clock value must not be null");
        }
    }
}
