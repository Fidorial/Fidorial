package fr.euphyllia.fidorial.server.codecs.item;

import com.mojang.datafixers.util.Pair;
import com.mojang.datafixers.util.Unit;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.RecordBuilder;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import fr.euphyllia.fidorial.server.codecs.CommonCodecs;
import fr.euphyllia.fidorial.server.codecs.RecordCodec;
import fr.euphyllia.fidorial.server.codecs.ReferenceCodecs;
import fr.euphyllia.fidorial.server.codecs.adventure.ComponentCodecs;
import fr.euphyllia.fidorial.server.codecs.adventure.NbtCodecs;
import fr.euphyllia.fidorial.server.codecs.item.component.WrittenBookTexts;
import fr.euphyllia.fidorial.server.combat.ChargedProjectiles;
import fr.fidorial.item.ItemDefinition;
import fr.fidorial.item.ItemStack;
import fr.fidorial.item.component.ItemEnchantments;
import fr.fidorial.item.component.ItemLore;
import fr.fidorial.item.component.MapItemDecorations;
import fr.fidorial.item.component.SuspiciousStewEffects;
import fr.fidorial.item.component.SwingAnimation;
import fr.fidorial.item.component.WrittenBookContent;
import fr.fidorial.item.data.DataComponentMap;
import fr.fidorial.item.data.DataComponentType;
import fr.fidorial.item.data.DataComponentTypes;
import fr.fidorial.item.data.TypedDataComponentValue;
import fr.fidorial.registry.RegistryKey;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.registry.data.Item;
import net.kyori.adventure.key.Key;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.event.DataComponentValue;
import net.kyori.adventure.text.event.DataComponentValueConverterRegistry;
import net.kyori.adventure.text.logger.slf4j.ComponentLogger;
import org.jspecify.annotations.Nullable;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

import static fr.euphyllia.fidorial.server.codecs.CommonCodecs.KEY_CODEC;

public final class ItemStackCodecs {

    private static final ComponentLogger LOGGER = ComponentLogger.logger(ItemStackCodecs.class);
    public static final String REMOVED_PREFIX = "!";
    private static final Map<DataComponentType<?>, Codec<?>> CODECS = new LinkedHashMap<>();
    private static final Map<DataComponentType<?>, Codec<?>> PERSISTED = new LinkedHashMap<>();
    private static final Codec<Unit> REMOVED = MapCodec.unitCodec(Unit.INSTANCE);

    public static final Codec<ItemLore> LORE_CODEC = ComponentCodecs.COMPONENT_CODEC
            .listOf()
            .comapFlatMap(
                    lines -> lines.size() > ItemLore.MAX_LINES
                            ? DataResult.error(() -> "Lore has " + lines.size()
                            + " lines, the most allowed is " + ItemLore.MAX_LINES)
                            : DataResult.success(new ItemLore(lines)),
                    ItemLore::lines);

    public static final Codec<ItemEnchantments> ENCHANTMENTS_CODEC = Codec.unboundedMap(ReferenceCodecs.key(RegistryKey.ENCHANTMENT), Codec.intRange(1, ItemEnchantments.MAX_LEVEL))
            .xmap(ItemEnchantments::new, ItemEnchantments::levels);

    public static final Codec<SwingAnimation.SwingAnimationType> SWING_ANIMATION_TYPE_CODEC = Codec.STRING.comapFlatMap(
            s -> {
                try {
                    return DataResult.success(SwingAnimation.SwingAnimationType.valueOf(s.toUpperCase(Locale.ROOT)));
                } catch (final IllegalArgumentException e) {
                    return DataResult.error(() -> "Unknown swing animation type: " + s);
                }
            },
            type -> type.name().toLowerCase(Locale.ROOT)
    );

    public static final Codec<SwingAnimation> SWING_ANIMATION_CODEC = RecordCodec.builder(SwingAnimation.class)
            .defaults(SwingAnimation.DEFAULT)
            .field("type", SwingAnimation::type, SWING_ANIMATION_TYPE_CODEC)
            .field("duration", SwingAnimation::duration, CommonCodecs.NON_NEGATIVE_INT)
            .build();

    public static final Codec<MapItemDecorations.Entry> MAP_DECORATION_ENTRY_CODEC =
            RecordCodec.builder(MapItemDecorations.Entry.class)
                    .required("type", MapItemDecorations.Entry::type,
                            ReferenceCodecs.key(RegistryKey.MAP_DECORATION_TYPE))
                    .required("x", MapItemDecorations.Entry::x, Codec.DOUBLE)
                    .required("z", MapItemDecorations.Entry::z, Codec.DOUBLE)
                    .required("rotation", MapItemDecorations.Entry::rotation, Codec.FLOAT)
                    .build();

    public static final Codec<MapItemDecorations> MAP_DECORATIONS_CODEC =
            Codec.unboundedMap(Codec.STRING, MAP_DECORATION_ENTRY_CODEC)
                    .xmap(entries -> new MapItemDecorations(Map.copyOf(entries)), MapItemDecorations::entries);

    private static <T> Codec<T> filterableRaw(final Codec<T> codec) {
        final Codec<T> full = RecordCodecBuilder.create(instance -> instance.group(
                codec.fieldOf("raw").forGetter(raw -> raw),
                codec.optionalFieldOf("filtered").forGetter(raw -> Optional.empty())
        ).apply(instance, (raw, filtered) -> raw));
        return Codec.withAlternative(full, codec);
    }

    public static final Codec<WrittenBookContent> WRITTEN_BOOK_CONTENT_CODEC = RecordCodecBuilder.create(instance -> instance.group(
            filterableRaw(Codec.string(0, WrittenBookContent.MAX_TITLE_LENGTH))
                    .<Component>xmap(Component::text, WrittenBookTexts::title)
                    .fieldOf("title").forGetter(WrittenBookContent::title),
            Codec.STRING.<Component>xmap(Component::text, WrittenBookTexts::author)
                    .fieldOf("author").forGetter(WrittenBookContent::author),
            Codec.intRange(0, WrittenBookContent.MAX_GENERATION).optionalFieldOf("generation", 0)
                    .forGetter(WrittenBookContent::generation),
            filterableRaw(ComponentCodecs.COMPONENT_CODEC).listOf()
                    .optionalFieldOf("pages", List.of()).forGetter(WrittenBookContent::pages),
            Codec.BOOL.optionalFieldOf("resolved", false).forGetter(WrittenBookContent::resolved)
    ).apply(instance, WrittenBookContent::new));

    public static final Codec<SuspiciousStewEffects.Entry> SUSPICIOUS_STEW_EFFECT_CODEC = RecordCodecBuilder.create(instance -> instance.group(
            ReferenceCodecs.key(RegistryKey.MOB_EFFECT).fieldOf("id").forGetter(SuspiciousStewEffects.Entry::effect),
            Codec.INT.optionalFieldOf("duration", SuspiciousStewEffects.DEFAULT_DURATION)
                    .forGetter(SuspiciousStewEffects.Entry::duration)
    ).apply(instance, SuspiciousStewEffects.Entry::new));

    public static final Codec<SuspiciousStewEffects> SUSPICIOUS_STEW_EFFECTS_CODEC = SUSPICIOUS_STEW_EFFECT_CODEC
            .listOf()
            .xmap(SuspiciousStewEffects::new, SuspiciousStewEffects::effects);

    static {
        register(DataComponentTypes.MAX_STACK_SIZE, Codec.INT);
        register(DataComponentTypes.MAX_DAMAGE, Codec.INT);
        register(DataComponentTypes.DAMAGE, Codec.INT);
        register(DataComponentTypes.ITEM_MODEL, KEY_CODEC);
        register(DataComponentTypes.CUSTOM_NAME, ComponentCodecs.COMPONENT_CODEC);
        register(DataComponentTypes.ITEM_NAME, ComponentCodecs.COMPONENT_CODEC);
        register(DataComponentTypes.LORE, LORE_CODEC);
        register(DataComponentTypes.ATTACK_ANIMATION, SWING_ANIMATION_CODEC);
        register(DataComponentTypes.INTERACT_ANIMATION, SWING_ANIMATION_CODEC);
        register(DataComponentTypes.MAP_ID, Codec.INT);
        register(DataComponentTypes.MAP_DECORATIONS, MAP_DECORATIONS_CODEC);
        register(DataComponentTypes.ENCHANTMENTS, ENCHANTMENTS_CODEC);
        register(DataComponentTypes.STORED_ENCHANTMENTS, ENCHANTMENTS_CODEC);
        register(DataComponentTypes.ENCHANTMENT_GLINT_OVERRIDE, Codec.BOOL);
        register(DataComponentTypes.WRITTEN_BOOK_CONTENT, WRITTEN_BOOK_CONTENT_CODEC);
        register(DataComponentTypes.SUSPICIOUS_STEW_EFFECTS, SUSPICIOUS_STEW_EFFECTS_CODEC);
    }

    /// A component to set, or with [#REMOVED_PREFIX] one to remove.
    private static final Codec<ComponentKey> COMPONENT_KEY = Codec.STRING.comapFlatMap(
            raw -> {
                final boolean removed = raw.startsWith(REMOVED_PREFIX);
                final String key = removed ? raw.substring(REMOVED_PREFIX.length()) : raw;
                if (!Key.parseable(key)) {
                    return DataResult.error(() -> "Unparseable component key: " + raw);
                }
                final DataComponentType<?> type = ServerComponents.byKey(Key.key(key));
                return type == null ? DataResult.error(() -> "Unmodelled component: " + raw) : DataResult.success(new ComponentKey(type, removed));
            },
            key -> (key.removed() ? REMOVED_PREFIX : "") + key.type().key().key().asString());

    private static final Codec<Map<ComponentKey, Object>> COMPONENT_ENTRIES = Codec.dispatchedMap(COMPONENT_KEY, ItemStackCodecs::componentCodec);

    public static final Codec<DataComponentMap> COMPONENT_MAP_CODEC = COMPONENT_ENTRIES
            .promotePartial(message -> LOGGER.warn("Dropping components on load: {}", message))
            .xmap(ItemStackCodecs::components, ItemStackCodecs::persistedComponents);

    /**
     * The {@code components} of an item hover event: a component patch, in the format of
     * {@link #COMPONENT_MAP_CODEC}, holding Adventure data component values.
     *
     * <p>Modelled components are decoded as {@link TypedDataComponentValue}s, the others are kept as
     * binary tag holders so that no component is lost. Values that are neither typed nor binary tags,
     * such as those of the Gson serializer, are converted through the
     * {@link DataComponentValueConverterRegistry}.</p>
     */
    public static final Codec<Map<Key, DataComponentValue>> HOVER_COMPONENTS_CODEC = new Codec<>() {

        @Override
        public <T> DataResult<Pair<Map<Key, DataComponentValue>, T>> decode(final DynamicOps<T> ops, final T input) {
            return ops.getMapValues(input).map(entries -> {
                final Map<Key, DataComponentValue> values = new LinkedHashMap<>();
                entries.forEach(entry -> {
                    final Optional<String> name = ops.getStringValue(entry.getFirst()).result();
                    if (name.isEmpty()) {
                        LOGGER.warn("Skipping hover component with a non-string key");
                        return;
                    }
                    final boolean removed = name.get().startsWith(REMOVED_PREFIX);
                    final String raw = removed ? name.get().substring(REMOVED_PREFIX.length()) : name.get();
                    if (!Key.parseable(raw)) {
                        LOGGER.warn("Skipping unparseable hover component key: {}", name.get());
                        return;
                    }
                    final Key key = Key.key(raw);
                    if (removed) {
                        values.put(key, DataComponentValue.removed());
                        return;
                    }
                    decodeHoverValue(ops, key, entry.getSecond())
                            .resultOrPartial(message -> LOGGER.warn("Skipping hover component {}: {}", raw, message))
                            .ifPresent(value -> values.put(key, value));
                });
                return Pair.of(Collections.unmodifiableMap(values), ops.empty());
            });
        }

        @Override
        public <T> DataResult<T> encode(final Map<Key, DataComponentValue> input, final DynamicOps<T> ops, final T prefix) {
            final RecordBuilder<T> record = ops.mapBuilder();
            for (final Map.Entry<Key, DataComponentValue> entry : input.entrySet()) {
                final Key key = entry.getKey();
                if (entry.getValue() instanceof DataComponentValue.Removed) {
                    record.add(REMOVED_PREFIX + key.asString(), ops.emptyMap());
                    continue;
                }
                encodeHoverValue(ops, key, entry.getValue())
                        .resultOrPartial(message -> LOGGER.warn("Not showing component {} in a hover event: {}",
                                key.asString(), message))
                        .ifPresent(value -> record.add(key.asString(), value));
            }
            return record.build(prefix);
        }
    };

    /**
     * A stack as it is saved: its item, its count and the components that differ from the item's.
     */
    public static final MapCodec<ItemStack> ITEM_CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            ReferenceCodecs.key(RegistryKey.ITEM).fieldOf("id").forGetter(ItemStack::id),
            Codec.INT.fieldOf("count").orElse(1).forGetter(ItemStack::count),
            COMPONENT_MAP_CODEC.optionalFieldOf("components", DataComponentMap.EMPTY).forGetter(ItemStack::components)
    ).apply(instance, ItemStack::new));

    static {
        // Charged projectiles are stacks themselves: their codec needs the stack codec above.
        register(ChargedProjectiles.TYPE, ITEM_CODEC.codec()
                .listOf()
                .xmap(ChargedProjectiles::new, ChargedProjectiles::items));
    }

    /// An item a datapack defines under {@code key}: the item the client renders, then the components every stack of it starts with.
    public static Codec<ItemDefinition> itemDefinition(final TypedKey<Item> key) {
        return RecordCodec.builder(ItemDefinition.class)
                .given(key)
                .required("network_type", ItemDefinition::networkType, ReferenceCodecs.key(RegistryKey.ITEM))
                .field("components", ItemDefinition::components, COMPONENT_MAP_CODEC, DataComponentMap.EMPTY)
                .build();
    }

    private ItemStackCodecs() {
        throw new UnsupportedOperationException("ItemStackCodecs cannot be instantiated.");
    }

    private static <T> void register(final DataComponentType<T> type, final Codec<T> codec) {
        CODECS.put(type, codec);
        PERSISTED.put(type, persisted(type, codec));
    }

    @SuppressWarnings("unchecked")
    public static <T> @Nullable Codec<T> codec(final DataComponentType<T> type) {
        return (Codec<T>) CODECS.get(Objects.requireNonNull(type, "type"));
    }

    /**
     * Encodes the value of a data component with the codec of its component.
     *
     * @param ops   the format to encode to
     * @param value the data component value
     * @param <T>   the type of the format
     * @return the encoded value, or an error if the component has no codec
     */
    public static <T> DataResult<T> encodeValue(final DynamicOps<T> ops, final TypedDataComponentValue<?> value) {
        return encodeTyped(ops, value);
    }

    /**
     * Decodes the value of a data component with the codec of its component.
     *
     * @param ops   the format to decode from
     * @param type  the component
     * @param input the encoded value
     * @param <T>   the type of the format
     * @return the data component value, or an error if the component has no codec or the input is invalid
     */
    public static <T> DataResult<TypedDataComponentValue<?>> decodeValue(final DynamicOps<T> ops,
                                                                         final DataComponentType<?> type,
                                                                         final T input) {
        return decodeTyped(ops, type, input);
    }

    private static <T, V> DataResult<T> encodeTyped(final DynamicOps<T> ops, final TypedDataComponentValue<V> value) {
        final Codec<V> codec = codec(value.type());
        if (codec == null) {
            return DataResult.error(() -> "No codec for the data component " + value.type());
        }
        return codec.encodeStart(ops, value.value());
    }

    private static <T, V> DataResult<TypedDataComponentValue<?>> decodeTyped(final DynamicOps<T> ops,
                                                                             final DataComponentType<V> type,
                                                                             final T input) {
        final Codec<V> codec = codec(type);
        if (codec == null) {
            return DataResult.error(() -> "No codec for the data component " + type);
        }
        return codec.parse(ops, input).map(value -> TypedDataComponentValue.of(type, value));
    }

    private static <T> DataResult<DataComponentValue> decodeHoverValue(final DynamicOps<T> ops, final Key key, final T input) {
        final DataComponentType<?> type = DataComponentTypes.byKey(key);
        if (type != null && CODECS.containsKey(type)) {
            final DataResult<TypedDataComponentValue<?>> typed = decodeTyped(ops, type, input);
            if (typed.result().isPresent()) {
                return typed.<DataComponentValue>map(value -> value);
            }
        }
        return NbtCodecs.BINARY_TAG_CODEC.parse(ops, input).map(NbtCodecs::toHolder);
    }

    private static <T> DataResult<T> encodeHoverValue(final DynamicOps<T> ops, final Key key, final DataComponentValue value) {
        if (value instanceof final TypedDataComponentValue<?> typed) {
            return encodeTyped(ops, typed);
        }
        try {
            if (value instanceof final DataComponentValue.TagSerializable tag) {
                return NbtCodecs.BINARY_TAG_CODEC.encodeStart(ops, NbtCodecs.fromHolder(tag.asBinaryTag()));
            }
            final TypedDataComponentValue<?> converted =
                    DataComponentValueConverterRegistry.convert(TypedDataComponentValue.class, key, value);
            return encodeTyped(ops, converted);
        } catch (final RuntimeException exception) {
            final String message = exception.getMessage();
            return DataResult.error(() -> message != null ? message : exception.toString());
        }
    }

    private static Codec<?> componentCodec(final ComponentKey key) {
        if (key.removed()) {
            return REMOVED;
        }
        final Codec<?> codec = PERSISTED.get(key.type());
        return codec == null ? REMOVED.validate(_ -> DataResult.error(() -> "No NBT codec for " + key.type())) : codec;
    }

    /// Writes {@code {}} for a value that fails to encode, rather than failing the whole map.
    private static <V> Codec<V> persisted(final DataComponentType<?> type, final Codec<V> codec) {
        return codec.mapResult(new Codec.ResultFunction<>() {
            @Override
            public <T> DataResult<Pair<V, T>> apply(final DynamicOps<T> ops, final T input, final DataResult<Pair<V, T>> decoded) {
                return decoded;
            }

            @Override
            public <T> DataResult<T> coApply(final DynamicOps<T> ops, final V input, final DataResult<T> encoded) {
                return DataResult.success(encoded.resultOrPartial(message -> LOGGER.warn("Failed to encode component {}: {}", type, message)).orElseGet(ops::emptyMap));
            }
        });
    }

    private static DataComponentMap components(final Map<ComponentKey, ?> entries) {
        final DataComponentMap.Builder builder = DataComponentMap.builder();
        entries.forEach((key, value) -> {
            if (key.removed()) {
                builder.remove(key.type());
            } else {
                set(builder, key.type(), value);
            }
        });
        return builder.build();
    }

    private static <V> void set(final DataComponentMap.Builder builder, final DataComponentType<V> type, final Object value) {
        builder.set(type, type.valueType().cast(value));
    }

    private static Map<ComponentKey, Object> persistedComponents(final DataComponentMap components) {
        final Map<ComponentKey, Object> entries = new LinkedHashMap<>();
        for (final Map.Entry<DataComponentType<?>, Object> entry : components.entries()) {
            final DataComponentType<?> type = entry.getKey();
            if (!type.persistent()) {
                continue;
            }
            if (!CODECS.containsKey(type)) {
                LOGGER.debug("Not persisting component {}: no NBT codec", type);
                continue;
            }
            entries.put(new ComponentKey(type, false), entry.getValue());
        }
        for (final DataComponentType<?> removed : components.removedTypes()) {
            entries.put(new ComponentKey(removed, true), Unit.INSTANCE);
        }
        return entries;
    }

    private record ComponentKey(DataComponentType<?> type, boolean removed) {
    }
}
