package fr.euphyllia.fidorial.server.item.data;

import com.google.gson.JsonElement;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.JsonOps;
import fr.euphyllia.fidorial.server.codecs.RecordCodec;
import fr.euphyllia.fidorial.server.codecs.ReferenceCodecs;
import fr.euphyllia.fidorial.server.codecs.adventure.ComponentCodecs;
import fr.euphyllia.fidorial.server.codecs.item.component.WrittenBookTexts;
import fr.euphyllia.fidorial.server.codecs.networking.CommonNetworkCodecs.PrimitiveCodecs;
import fr.euphyllia.fidorial.server.codecs.networking.CommonNetworkCodecs.StringLikeCodecs;
import fr.euphyllia.fidorial.server.codecs.networking.CommonNetworkCodecs.TextCodecs;
import fr.euphyllia.fidorial.server.codecs.networking.NetworkCodec;
import fr.euphyllia.fidorial.server.codecs.uniform.UniformCodec;
import fr.euphyllia.fidorial.server.codecs.uniform.UniformRecordCodec;
import fr.euphyllia.fidorial.server.combat.ChargedProjectiles;
import fr.euphyllia.fidorial.server.network.serialization.CodecAwarePacketBuffer;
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
import fr.fidorial.item.ItemStack;
import fr.fidorial.item.component.ItemEnchantments;
import fr.fidorial.item.component.ItemLore;
import fr.fidorial.item.component.MapItemDecorations;
import fr.fidorial.item.component.SuspiciousStewEffects;
import fr.fidorial.item.component.SwingAnimation;
import fr.fidorial.item.component.TooltipDisplay;
import fr.fidorial.item.component.WrittenBookContent;
import fr.fidorial.item.data.DataComponentType;
import fr.fidorial.item.data.DataComponentTypes;
import fr.fidorial.item.enchantment.EnchantmentDefinition;
import fr.fidorial.registry.RegistryKey;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.registry.data.VillagerType;
import net.kyori.adventure.key.Key;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.logger.slf4j.ComponentLogger;
import org.jspecify.annotations.Nullable;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import static fr.euphyllia.fidorial.server.codecs.uniform.UniformCodec.BOOL;
import static fr.euphyllia.fidorial.server.codecs.uniform.UniformCodec.KEY;
import static fr.euphyllia.fidorial.server.codecs.uniform.UniformCodec.NON_NEGATIVE_VAR_INT;
import static fr.euphyllia.fidorial.server.codecs.uniform.UniformCodec.POSITIVE_VAR_INT;
import static fr.euphyllia.fidorial.server.codecs.uniform.UniformCodec.VAR_INT;
import static fr.euphyllia.fidorial.server.codecs.uniform.UniformCodec.enumOf;
import static fr.euphyllia.fidorial.server.codecs.uniform.UniformCodec.intRange;
import static fr.euphyllia.fidorial.server.codecs.uniform.UniformCodec.reference;

/// The codecs of the data components the server models, each giving the stored and the sent form of its values.
///
/// Item stacks read and write their components through [#data] and [#network].
public final class DataComponentTypesImpl {

    private static final ComponentLogger LOGGER = ComponentLogger.logger(DataComponentTypesImpl.class);

    private static final int BOOK_PAGE_CHARACTER_LIMIT = 32767;

    private static final int MAX_CHARGED_PROJECTILES = 1024;

    private static final UniformCodec<ItemStack> TEMPLATE = UniformCodec.lazy(() -> ItemStackData.TEMPLATE); // stacks hold components, which can hold stacks

    private static final UniformCodec<Component> TEXT = UniformCodec.of(ComponentCodecs.COMPONENT_CODEC, TextCodecs.COMPONENT);

    private static final UniformCodec<Component> PAGE = TEXT.mapData(text -> text.flatXmap(DataComponentTypesImpl::checkPageLength, DataResult::success));

    private static final UniformCodec<SwingAnimation.SwingAnimationType> SWING_ANIMATION_TYPE =
            enumOf(SwingAnimation.SwingAnimationType.class, type -> switch (type) {
                case NONE -> 0;
                case WHACK -> 1;
                case STAB -> 2;
            });

    public static final UniformCodec<SwingAnimation> SWING_ANIMATION = UniformRecordCodec.builder()
            .optional("type", SwingAnimation::type, SWING_ANIMATION_TYPE, SwingAnimation.DEFAULT.type())
            .optional("duration", SwingAnimation::duration, NON_NEGATIVE_VAR_INT, SwingAnimation.DEFAULT.duration())
            .build(SwingAnimation::new);

    private static final UniformCodec<SuspiciousStewEffects.Entry> STEW_EFFECT = UniformRecordCodec.builder()
            .required("id", SuspiciousStewEffects.Entry::effect, reference(RegistryKey.MOB_EFFECT))
            .lenientOptional("duration", SuspiciousStewEffects.Entry::duration, VAR_INT, SuspiciousStewEffects.DEFAULT_DURATION)
            .build(SuspiciousStewEffects.Entry::new);

    /// Enchantments by level; on the network, those absent from the registry are left out.
    private static final UniformCodec<ItemEnchantments> ITEM_ENCHANTMENTS =
            UniformCodec.map(reference(RegistryKey.ENCHANTMENT), intRange(1, ItemEnchantments.MAX_LEVEL), Integer.MAX_VALUE, DataComponentTypesImpl::isKnown)
                    .xmap(ItemEnchantments::new, ItemEnchantments::levels);

    private static final Codec<MapItemDecorations.Entry> MAP_DECORATION = RecordCodec.builder(MapItemDecorations.Entry.class)
            .required("type", MapItemDecorations.Entry::type, ReferenceCodecs.key(RegistryKey.MAP_DECORATION_TYPE))
            .required("x", MapItemDecorations.Entry::x, Codec.DOUBLE)
            .required("z", MapItemDecorations.Entry::z, Codec.DOUBLE)
            .required("rotation", MapItemDecorations.Entry::rotation, Codec.FLOAT)
            .build();

    public static final UniformCodec<Integer> MAX_STACK_SIZE = register(DataComponentTypes.MAX_STACK_SIZE,
            UniformCodec.of(Codec.intRange(1, ItemStack.MAX_COUNT), PrimitiveCodecs.VAR_INT));

    public static final UniformCodec<Integer> MAX_DAMAGE = register(DataComponentTypes.MAX_DAMAGE, POSITIVE_VAR_INT);

    public static final UniformCodec<Integer> DAMAGE = register(DataComponentTypes.DAMAGE, NON_NEGATIVE_VAR_INT);

    public static final UniformCodec<Component> CUSTOM_NAME = register(DataComponentTypes.CUSTOM_NAME, TEXT);

    public static final UniformCodec<Component> ITEM_NAME = register(DataComponentTypes.ITEM_NAME, TEXT);

    public static final UniformCodec<Key> ITEM_MODEL = register(DataComponentTypes.ITEM_MODEL, KEY);

    public static final UniformCodec<ItemLore> LORE = register(DataComponentTypes.LORE,
            TEXT.wrappedList(ItemLore.MAX_LINES, ItemLore::new, ItemLore::lines));

    public static final UniformCodec<SwingAnimation> ATTACK_ANIMATION = register(DataComponentTypes.ATTACK_ANIMATION, SWING_ANIMATION);

    public static final UniformCodec<SwingAnimation> INTERACT_ANIMATION = register(DataComponentTypes.INTERACT_ANIMATION, SWING_ANIMATION);

    public static final UniformCodec<Integer> MAP_ID = register(DataComponentTypes.MAP_ID, VAR_INT);

    /// Stored only: clients are never sent the decorations of a map.
    public static final Codec<MapItemDecorations> MAP_DECORATIONS = registerData(DataComponentTypes.MAP_DECORATIONS,
            Codec.unboundedMap(Codec.STRING, MAP_DECORATION).xmap(entries -> new MapItemDecorations(Map.copyOf(entries)), MapItemDecorations::entries));

    /// Stored only, as in vanilla: what a dispenser does with an item is never sent. Only the key of a registry entry
    /// is read, not a list of behaviours written inline.
    public static final Codec<Key> DISPENSE_BEHAVIOR = registerData(DataComponentTypes.DISPENSE_BEHAVIOR, KEY.data());

    public static final UniformCodec<ItemEnchantments> ENCHANTMENTS = register(DataComponentTypes.ENCHANTMENTS, ITEM_ENCHANTMENTS);

    public static final UniformCodec<ItemEnchantments> STORED_ENCHANTMENTS = register(DataComponentTypes.STORED_ENCHANTMENTS, ITEM_ENCHANTMENTS);

    public static final UniformCodec<Boolean> ENCHANTMENT_GLINT_OVERRIDE = register(DataComponentTypes.ENCHANTMENT_GLINT_OVERRIDE, BOOL);

    public static final UniformCodec<WrittenBookContent> WRITTEN_BOOK_CONTENT = register(DataComponentTypes.WRITTEN_BOOK_CONTENT,
            UniformRecordCodec.builder()
                    .required("title", WrittenBookContent::title, UniformCodec.string(WrittenBookContent.MAX_TITLE_LENGTH)
                            .ignoringFiltered()
                            .xmap(Component::text, WrittenBookTexts::title))
                    .required("author", WrittenBookContent::author, UniformCodec.of(Codec.STRING, StringLikeCodecs.string(Short.MAX_VALUE))
                            .xmap(Component::text, WrittenBookTexts::author))
                    .optional("generation", WrittenBookContent::generation, intRange(0, WrittenBookContent.MAX_GENERATION), 0)
                    .optional("pages", WrittenBookContent::pages, PAGE.ignoringFiltered().list(WrittenBookContent.MAX_PAGES), List.of())
                    .optional("resolved", WrittenBookContent::resolved, BOOL, false)
                    .build(WrittenBookContent::new));

    public static final UniformCodec<SuspiciousStewEffects> SUSPICIOUS_STEW_EFFECTS = register(DataComponentTypes.SUSPICIOUS_STEW_EFFECTS,
            STEW_EFFECT.wrappedList(Integer.MAX_VALUE, SuspiciousStewEffects::new, SuspiciousStewEffects::effects));

    public static final UniformCodec<TooltipDisplay> TOOLTIP_DISPLAY = register(DataComponentTypes.TOOLTIP_DISPLAY,
            UniformRecordCodec.builder()
                    .optional("split_lines", TooltipDisplay::splitLines, BOOL, TooltipDisplay.DEFAULT.splitLines())
                    .optional("hide_tooltip", TooltipDisplay::hideTooltip, BOOL, TooltipDisplay.DEFAULT.hideTooltip())
                    .optional("hidden_components", TooltipDisplay::hiddenComponents, reference(RegistryKey.DATA_COMPONENT_TYPE).list(Integer.MAX_VALUE), TooltipDisplay.DEFAULT.hiddenComponents())
                    .build(TooltipDisplay::new));

    /// At most {@value #MAX_CHARGED_PROJECTILES} stacks; on the network, empty and unknown ones are left out.
    public static final UniformCodec<ChargedProjectiles> CHARGED_PROJECTILES = register(ChargedProjectiles.TYPE,
            TEMPLATE.list(MAX_CHARGED_PROJECTILES, (buf, stack) -> !stack.isEmpty() && ItemStackData.networkId(stack, buf.registries()) >= 0)
                    .xmap(ChargedProjectiles::new, ChargedProjectiles::items));

    public static final UniformCodec<TypedKey<PaintingVariantDefinition>> PAINTING_VARIANT =
            register(DataComponentTypes.PAINTING_VARIANT, UniformCodec.keyReference(RegistryKey.PAINTING_VARIANT));

    public static final UniformCodec<TypedKey<VillagerType>> VILLAGER_VARIANT =
            register(DataComponentTypes.VILLAGER_VARIANT, reference(RegistryKey.VILLAGER_TYPE));

    public static final UniformCodec<TypedKey<WolfVariantDefinition>> WOLF_VARIANT =
            register(DataComponentTypes.WOLF_VARIANT, reference(RegistryKey.WOLF_VARIANT));

    public static final UniformCodec<TypedKey<WolfSoundVariantDefinition>> WOLF_SOUND_VARIANT =
            register(DataComponentTypes.WOLF_SOUND_VARIANT, reference(RegistryKey.WOLF_SOUND_VARIANT));

    public static final UniformCodec<TypedKey<PigVariantDefinition>> PIG_VARIANT =
            register(DataComponentTypes.PIG_VARIANT, reference(RegistryKey.PIG_VARIANT));

    public static final UniformCodec<TypedKey<PigSoundVariantDefinition>> PIG_SOUND_VARIANT =
            register(DataComponentTypes.PIG_SOUND_VARIANT, reference(RegistryKey.PIG_SOUND_VARIANT));

    public static final UniformCodec<TypedKey<CowVariantDefinition>> COW_VARIANT =
            register(DataComponentTypes.COW_VARIANT, reference(RegistryKey.COW_VARIANT));

    public static final UniformCodec<TypedKey<CowSoundVariantDefinition>> COW_SOUND_VARIANT =
            register(DataComponentTypes.COW_SOUND_VARIANT, reference(RegistryKey.COW_SOUND_VARIANT));

    public static final UniformCodec<TypedKey<ChickenVariantDefinition>> CHICKEN_VARIANT =
            register(DataComponentTypes.CHICKEN_VARIANT, reference(RegistryKey.CHICKEN_VARIANT));

    public static final UniformCodec<TypedKey<ChickenSoundVariantDefinition>> CHICKEN_SOUND_VARIANT =
            register(DataComponentTypes.CHICKEN_SOUND_VARIANT, reference(RegistryKey.CHICKEN_SOUND_VARIANT));

    public static final UniformCodec<TypedKey<ZombieNautilusVariantDefinition>> ZOMBIE_NAUTILUS_VARIANT =
            register(DataComponentTypes.ZOMBIE_NAUTILUS_VARIANT, reference(RegistryKey.ZOMBIE_NAUTILUS_VARIANT));

    public static final UniformCodec<TypedKey<FrogVariantDefinition>> FROG_VARIANT =
            register(DataComponentTypes.FROG_VARIANT, reference(RegistryKey.FROG_VARIANT));

    public static final UniformCodec<TypedKey<CatVariantDefinition>> CAT_VARIANT =
            register(DataComponentTypes.CAT_VARIANT, reference(RegistryKey.CAT_VARIANT));

    public static final UniformCodec<TypedKey<CatSoundVariantDefinition>> CAT_SOUND_VARIANT =
            register(DataComponentTypes.CAT_SOUND_VARIANT, reference(RegistryKey.CAT_SOUND_VARIANT));

    private DataComponentTypesImpl() {
        throw new UnsupportedOperationException("DataComponentTypesImpl cannot be instantiated.");
    }

    /// {@return how values of a component are stored, or `null` if they are not}
    public static <T> @Nullable Codec<T> data(final DataComponentType<T> type) {
        final Entry<T> entry = entry(type);
        return entry == null ? null : entry.data();
    }

    /// {@return how values of a component are sent, or `null` if they are not}
    public static <T> @Nullable NetworkCodec<CodecAwarePacketBuffer, T> network(final DataComponentType<T> type) {
        final Entry<T> entry = entry(type);
        return entry == null ? null : entry.network();
    }

    @SuppressWarnings("unchecked")
    private static <T> @Nullable Entry<T> entry(final DataComponentType<T> type) {
        return (Entry<T>) Entries.BY_TYPE.get(type);
    }

    private static <T> UniformCodec<T> register(final DataComponentType<T> type, final UniformCodec<T> codec) {
        Entries.BY_TYPE.put(type, new Entry<>(codec.data(), codec.network()));
        return codec;
    }

    private static <T> Codec<T> registerData(final DataComponentType<T> type, final Codec<T> codec) {
        Entries.BY_TYPE.put(type, new Entry<>(codec, null));
        return codec;
    }

    private static DataResult<Component> checkPageLength(final Component page) {
        final Optional<JsonElement> json = ComponentCodecs.COMPONENT_CODEC.encodeStart(JsonOps.INSTANCE, page).result();
        return json.isPresent() && json.get().toString().length() > BOOK_PAGE_CHARACTER_LIMIT
                ? DataResult.error(() -> "Book page longer than " + BOOK_PAGE_CHARACTER_LIMIT + " characters as JSON")
                : DataResult.success(page);
    }

    private static boolean isKnown(final CodecAwarePacketBuffer buf, final TypedKey<EnchantmentDefinition> enchantment) {
        if (buf.registries().registry(RegistryKey.ENCHANTMENT).networkId(enchantment) < 0) {
            LOGGER.debug("Dropping the enchantment {}: absent from the registry", enchantment);
            return false;
        }
        return true;
    }

    /// How the values of a component are stored and sent, with `null` for a form they never take.
    private record Entry<T>(@Nullable Codec<T> data, @Nullable NetworkCodec<CodecAwarePacketBuffer, T> network) {
    }

    private static final class Entries {
        private static final Map<DataComponentType<?>, Entry<?>> BY_TYPE = new HashMap<>();
    }
}
