package fr.fidorial.item.data;

import com.google.common.base.Preconditions;
import fr.fidorial.annotation.MinecraftData;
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
import fr.fidorial.item.component.ItemEnchantments;
import fr.fidorial.item.component.ItemLore;
import fr.fidorial.item.component.MapItemDecorations;
import fr.fidorial.item.component.SuspiciousStewEffects;
import fr.fidorial.item.component.SwingAnimation;
import fr.fidorial.item.component.TooltipDisplay;
import fr.fidorial.item.component.WrittenBookContent;
import fr.fidorial.map.MapManager;
import fr.fidorial.registry.RegistryKey;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.registry.data.VillagerType;
import fr.fidorial.registry.keys.DataComponentTypeKeys;
import net.kyori.adventure.key.Key;
import net.kyori.adventure.text.Component;
import org.jspecify.annotations.Nullable;

import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * The data component types the API models, keyed like their vanilla counterparts.
 *
 * @since 0.1.0
 */
@MinecraftData
public class DataComponentTypes {

    private static final Map<TypedKey<DataComponentType<?>>, DataComponentType<?>> BY_KEY = new LinkedHashMap<>();

    /**
     * How many of this item fit in one slot, {@code 1}-{@code 99}.
     */
    public static final DataComponentType<Integer> MAX_STACK_SIZE =
            register(DataComponentTypeKeys.MAX_STACK_SIZE, Integer.class);

    /**
     * Total durability. Absent on items that cannot break.
     */
    public static final DataComponentType<Integer> MAX_DAMAGE =
            register(DataComponentTypeKeys.MAX_DAMAGE, Integer.class);

    /**
     * Durability already spent. {@code 0} is pristine.
     */
    public static final DataComponentType<Integer> DAMAGE =
            register(DataComponentTypeKeys.DAMAGE, Integer.class);

    /**
     * A player-assigned name, drawn in italics. This is what an anvil sets.
     */
    public static final DataComponentType<Component> CUSTOM_NAME =
            register(DataComponentTypeKeys.CUSTOM_NAME, Component.class);

    /**
     * The item's own name, drawn upright. Unlike {@link #CUSTOM_NAME} it survives
     * being renamed and does not mark the item as user-named.
     */
    public static final DataComponentType<Component> ITEM_NAME =
            register(DataComponentTypeKeys.ITEM_NAME, Component.class);

    /**
     * The model a resource pack draws for this item, overriding the one implied by
     * the item id.
     */
    public static final DataComponentType<Key> ITEM_MODEL =
            register(DataComponentTypeKeys.ITEM_MODEL, Key.class);

    /**
     * Extra tooltip lines, drawn under the item's name. Capped at
     * {@value ItemLore#MAX_LINES} lines.
     */
    public static final DataComponentType<ItemLore> LORE =
            register(DataComponentTypeKeys.LORE, ItemLore.class);

    /**
     * The animation to play when this item is used to attack something.
     */
    public static final DataComponentType<SwingAnimation> ATTACK_ANIMATION =
            register(DataComponentTypeKeys.ATTACK_ANIMATION, SwingAnimation.class);

    /**
     * The animation to play when this item is used to interact with something.
     */
    public static final DataComponentType<SwingAnimation> INTERACT_ANIMATION =
            register(DataComponentTypeKeys.INTERACT_ANIMATION, SwingAnimation.class);

    /**
     * The id of the map a {@code filled_map} shows, see {@link MapManager#of}.
     */
    public static final DataComponentType<Integer> MAP_ID =
            register(DataComponentTypeKeys.MAP_ID, Integer.class);

    /**
     * Icons a {@code filled_map} adds to its map while carried, like the target of an explorer map.
     * Kept on the server only.
     */
    public static final DataComponentType<MapItemDecorations> MAP_DECORATIONS =
            register(DataComponentTypeKeys.MAP_DECORATIONS, MapItemDecorations.class);

    /**
     * The enchantments of a stack, such as silk touch or fortune on a tool.
     */
    public static final DataComponentType<ItemEnchantments> ENCHANTMENTS =
            register(DataComponentTypeKeys.ENCHANTMENTS, ItemEnchantments.class);

    /**
     * The enchantments stored in an enchanted book, applied to another stack in an anvil.
     */
    public static final DataComponentType<ItemEnchantments> STORED_ENCHANTMENTS =
            register(DataComponentTypeKeys.STORED_ENCHANTMENTS, ItemEnchantments.class);

    /**
     * Whether a stack shows the enchantment glint, regardless of its enchantments.
     */
    public static final DataComponentType<Boolean> ENCHANTMENT_GLINT_OVERRIDE =
            register(DataComponentTypeKeys.ENCHANTMENT_GLINT_OVERRIDE, Boolean.class);

    /**
     * The title, author and pages of a signed book.
     */
    public static final DataComponentType<WrittenBookContent> WRITTEN_BOOK_CONTENT =
            register(DataComponentTypeKeys.WRITTEN_BOOK_CONTENT, WrittenBookContent.class);

    /**
     * The effects a suspicious stew gives whoever eats it.
     */
    public static final DataComponentType<SuspiciousStewEffects> SUSPICIOUS_STEW_EFFECTS =
            register(DataComponentTypeKeys.SUSPICIOUS_STEW_EFFECTS, SuspiciousStewEffects.class);

    /**
     * What a dispenser does with this item: the key of an entry of the
     * {@code minecraft:dispense_behavior} registry, such as {@code minecraft:default_projectile}.
     * Every item has one by default. Kept on the server only.
     */
    public static final DataComponentType<Key> DISPENSE_BEHAVIOR =
            register(DataComponentTypeKeys.DISPENSE_BEHAVIOR, Key.class);

    /**
     * How the tooltip of a stack is shown, such as which components leave their lines out of it.
     */
    public static final DataComponentType<TooltipDisplay> TOOLTIP_DISPLAY =
            register(DataComponentTypeKeys.TOOLTIP_DISPLAY, TooltipDisplay.class);

    /**
     * The variant of the painting a {@code painting} places.
     */
    public static final DataComponentType<TypedKey<PaintingVariantDefinition>> PAINTING_VARIANT =
            register(DataComponentTypeKeys.PAINTING_VARIANT, RegistryKey.PAINTING_VARIANT);

    /**
     * The type of a villager, which sets its outfit.
     */
    public static final DataComponentType<TypedKey<VillagerType>> VILLAGER_VARIANT =
            register(DataComponentTypeKeys.VILLAGER_VARIANT, RegistryKey.VILLAGER_TYPE);

    /**
     * The variant of a wolf, which sets its textures.
     */
    public static final DataComponentType<TypedKey<WolfVariantDefinition>> WOLF_VARIANT =
            register(DataComponentTypeKeys.WOLF_VARIANT, RegistryKey.WOLF_VARIANT);

    /**
     * The sounds a wolf makes.
     */
    public static final DataComponentType<TypedKey<WolfSoundVariantDefinition>> WOLF_SOUND_VARIANT =
            register(DataComponentTypeKeys.WOLF_SOUND_VARIANT, RegistryKey.WOLF_SOUND_VARIANT);

    /**
     * The variant of a pig, which sets its model and textures.
     */
    public static final DataComponentType<TypedKey<PigVariantDefinition>> PIG_VARIANT =
            register(DataComponentTypeKeys.PIG_VARIANT, RegistryKey.PIG_VARIANT);

    /**
     * The sounds a pig makes.
     */
    public static final DataComponentType<TypedKey<PigSoundVariantDefinition>> PIG_SOUND_VARIANT =
            register(DataComponentTypeKeys.PIG_SOUND_VARIANT, RegistryKey.PIG_SOUND_VARIANT);

    /**
     * The variant of a cow, which sets its model and textures.
     */
    public static final DataComponentType<TypedKey<CowVariantDefinition>> COW_VARIANT =
            register(DataComponentTypeKeys.COW_VARIANT, RegistryKey.COW_VARIANT);

    /**
     * The sounds a cow makes.
     */
    public static final DataComponentType<TypedKey<CowSoundVariantDefinition>> COW_SOUND_VARIANT =
            register(DataComponentTypeKeys.COW_SOUND_VARIANT, RegistryKey.COW_SOUND_VARIANT);

    /**
     * The variant of a chicken, which sets its model and textures.
     */
    public static final DataComponentType<TypedKey<ChickenVariantDefinition>> CHICKEN_VARIANT =
            register(DataComponentTypeKeys.CHICKEN_VARIANT, RegistryKey.CHICKEN_VARIANT);

    /**
     * The sounds a chicken makes.
     */
    public static final DataComponentType<TypedKey<ChickenSoundVariantDefinition>> CHICKEN_SOUND_VARIANT =
            register(DataComponentTypeKeys.CHICKEN_SOUND_VARIANT, RegistryKey.CHICKEN_SOUND_VARIANT);

    /**
     * The variant of a zombie nautilus, which sets its model and texture.
     */
    public static final DataComponentType<TypedKey<ZombieNautilusVariantDefinition>> ZOMBIE_NAUTILUS_VARIANT =
            register(DataComponentTypeKeys.ZOMBIE_NAUTILUS_VARIANT, RegistryKey.ZOMBIE_NAUTILUS_VARIANT);

    /**
     * The variant of a frog, which sets its texture.
     */
    public static final DataComponentType<TypedKey<FrogVariantDefinition>> FROG_VARIANT =
            register(DataComponentTypeKeys.FROG_VARIANT, RegistryKey.FROG_VARIANT);

    /**
     * The variant of a cat, which sets its textures.
     */
    public static final DataComponentType<TypedKey<CatVariantDefinition>> CAT_VARIANT =
            register(DataComponentTypeKeys.CAT_VARIANT, RegistryKey.CAT_VARIANT);

    /**
     * The sounds a cat makes.
     */
    public static final DataComponentType<TypedKey<CatSoundVariantDefinition>> CAT_SOUND_VARIANT =
            register(DataComponentTypeKeys.CAT_SOUND_VARIANT, RegistryKey.CAT_SOUND_VARIANT);

    private DataComponentTypes() {
        throw new UnsupportedOperationException("DataComponentTypes cannot be instantiated.");
    }

    private static <T> DataComponentType<T> register(final TypedKey<DataComponentType<?>> key, final Class<T> valueType) {
        return register(DataComponentType.of(key, valueType));
    }

    private static <T> DataComponentType<TypedKey<T>> register(final TypedKey<DataComponentType<?>> key, final RegistryKey<T> registry) {
        return register(DataComponentType.ofRegistry(key, registry));
    }

    private static <T> DataComponentType<T> register(final DataComponentType<T> type) {
        BY_KEY.put(type.key(), type);
        return type;
    }

    /**
     * Looks up a modelled component by its registry key.
     *
     * @param key the registry key, e.g. {@code minecraft:lore}
     * @return the component type, or {@code null} when Fidorial does not model it
     */
    public static @Nullable DataComponentType<?> byKey(final TypedKey<DataComponentType<?>> key) {
        Preconditions.checkArgument(key != null, "The key passed to DataComponentTypes.byKey() must not be null");
        return BY_KEY.get(key);
    }

    /**
     * Looks up a modelled component by its plain key, as Adventure's hover events carry it.
     *
     * @param key the plain key, e.g. {@code minecraft:lore}
     * @return the component type, or {@code null} when Fidorial does not model it
     */
    public static @Nullable DataComponentType<?> byKey(final Key key) {
        Preconditions.checkArgument(key != null, "The key passed to DataComponentTypes.byKey() must not be null");
        return byKey(TypedKey.withRegistry(RegistryKey.DATA_COMPONENT_TYPE, key));
    }

    /**
     * @param key the registry key
     * @return {@code true} when Fidorial has a typed handle for that component
     */
    public static boolean isModelled(final TypedKey<DataComponentType<?>> key) {
        Preconditions.checkArgument(key != null, "The key passed to DataComponentTypes.isModelled() must not be null");
        return BY_KEY.containsKey(key);
    }

    /**
     * @return every modelled component type, in declaration order
     */
    public static Collection<DataComponentType<?>> values() {
        return Collections.unmodifiableCollection(BY_KEY.values());
    }
}
