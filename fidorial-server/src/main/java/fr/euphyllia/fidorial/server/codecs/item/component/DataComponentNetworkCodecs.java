package fr.euphyllia.fidorial.server.codecs.item.component;

import fr.euphyllia.fidorial.server.codecs.networking.CommonNetworkCodecs.PrimitiveCodecs;
import fr.euphyllia.fidorial.server.codecs.networking.CommonNetworkCodecs.StringLikeCodecs;
import fr.euphyllia.fidorial.server.codecs.networking.NetworkCodec;
import fr.euphyllia.fidorial.server.codecs.networking.NetworkRecordCodec;
import fr.euphyllia.fidorial.server.codecs.networking.RegistryNetworkCodecs;
import fr.euphyllia.fidorial.server.combat.ChargedProjectiles;
import fr.euphyllia.fidorial.server.network.protocol.packet.util.ItemStackNetworkCodecs;
import fr.euphyllia.fidorial.server.network.serialization.CodecAwarePacketBuffer;
import fr.euphyllia.fidorial.server.network.serialization.PacketBuffer;
import fr.euphyllia.fidorial.server.registry.ServerRegistry;
import fr.fidorial.item.ItemStack;
import fr.fidorial.item.component.ItemEnchantments;
import fr.fidorial.item.component.ItemLore;
import fr.fidorial.item.component.SuspiciousStewEffects;
import fr.fidorial.item.component.SwingAnimation;
import fr.fidorial.item.component.WrittenBookContent;
import fr.fidorial.item.data.DataComponentType;
import fr.fidorial.item.data.DataComponentTypes;
import fr.fidorial.item.enchantment.EnchantmentDefinition;
import fr.fidorial.registry.RegistryKey;
import fr.fidorial.registry.TypedKey;
import io.netty.handler.codec.DecoderException;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.logger.slf4j.ComponentLogger;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class DataComponentNetworkCodecs {

    private static final ComponentLogger LOGGER = ComponentLogger.logger(DataComponentNetworkCodecs.class);

    private static final int MAX_COMPONENT_TEXT_LENGTH = 262_144;

    private static final int MAX_ENCHANTMENTS = 1024;

    private static final int MAX_STEW_EFFECTS = 256;

    private static final int MAX_CHARGED_PROJECTILES = 64;

    private static final NetworkCodec<PacketBuffer, Component> TEXT =
            NetworkCodec.of(buf -> buf.readComponent(MAX_COMPONENT_TEXT_LENGTH), PacketBuffer::writeComponent);

    private static final NetworkCodec<PacketBuffer, SwingAnimation.SwingAnimationType> SWING_ANIMATION_TYPE = NetworkCodec.of(
            buf -> {
                final int id = buf.readVarInt();
                return switch (id) {
                    case 1 -> SwingAnimation.SwingAnimationType.WHACK;
                    case 2 -> SwingAnimation.SwingAnimationType.STAB;
                    default -> throw new DecoderException("Unknown swing animation type id: " + id);
                };
            },
            (buf, type) -> buf.writeVarInt(switch (type) {
                case WHACK -> 1;
                case STAB -> 2;
            }));

    private static final NetworkCodec<PacketBuffer, SwingAnimation> SWING_ANIMATION = NetworkRecordCodec.builder()
            .required(SwingAnimation::type, SWING_ANIMATION_TYPE)
            .required(SwingAnimation::duration, PrimitiveCodecs.VAR_INT)
            .build(SwingAnimation::new);

    private static final NetworkCodec<CodecAwarePacketBuffer, SuspiciousStewEffects.Entry> STEW_EFFECT = NetworkRecordCodec.builder()
            .required(SuspiciousStewEffects.Entry::effect, RegistryNetworkCodecs.id(RegistryKey.MOB_EFFECT))
            .required(SuspiciousStewEffects.Entry::duration, PrimitiveCodecs.VAR_INT)
            .build(SuspiciousStewEffects.Entry::new);

    private static final NetworkCodec<CodecAwarePacketBuffer, Level> LEVEL = NetworkRecordCodec.builder()
            .required(Level::enchantment, RegistryNetworkCodecs.id(RegistryKey.ENCHANTMENT))
            .required(Level::level, PrimitiveCodecs.VAR_INT.validate(level -> level >= 1 && level <= ItemEnchantments.MAX_LEVEL,
                    level -> "Implausible enchantment level: " + level))
            .build(Level::new);

    private static final NetworkCodec<CodecAwarePacketBuffer, List<Level>> LEVELS = PrimitiveCodecs.prefixedList(LEVEL, MAX_ENCHANTMENTS);

    private static final NetworkCodec<CodecAwarePacketBuffer, ItemEnchantments> ENCHANTMENTS = NetworkCodec.of(
            buf -> new ItemEnchantments(LEVELS.read(buf).stream().collect(Collectors.toMap(Level::enchantment, Level::level, (_, last) -> last, LinkedHashMap::new))),
            DataComponentNetworkCodecs::writeEnchantments);

    private static final NetworkCodec<PacketBuffer, Component> BOOK_TITLE = filterable(NetworkCodec.of(
            buf -> Component.text(buf.readString(WrittenBookContent.MAX_TITLE_LENGTH)), (buf, title) -> buf.writeString(WrittenBookTexts.title(title))));

    private static final NetworkCodec<PacketBuffer, Component> BOOK_AUTHOR = NetworkCodec.of(
            buf -> Component.text(buf.readString(Short.MAX_VALUE)), (buf, author) -> buf.writeString(WrittenBookTexts.author(author)));

    private static final NetworkCodec<PacketBuffer, WrittenBookContent> BOOK = NetworkRecordCodec.builder()
            .required(WrittenBookContent::title, BOOK_TITLE)
            .required(WrittenBookContent::author, BOOK_AUTHOR)
            .required(WrittenBookContent::generation, PrimitiveCodecs.VAR_INT.validate(generation -> generation >= 0 && generation <= WrittenBookContent.MAX_GENERATION,
                    generation -> "Implausible book generation: " + generation))
            .required(WrittenBookContent::pages, PrimitiveCodecs.prefixedList(filterable(TEXT), WrittenBookContent.MAX_PAGES))
            .required(WrittenBookContent::resolved, PrimitiveCodecs.BOOL)
            .build(WrittenBookContent::new);

    private static final NetworkCodec<CodecAwarePacketBuffer, List<ItemStack>> TEMPLATES =
            PrimitiveCodecs.prefixedList(ItemStackNetworkCodecs.TEMPLATE, MAX_CHARGED_PROJECTILES);

    private static final Map<DataComponentType<?>, NetworkCodec<? super CodecAwarePacketBuffer, ?>> CODECS = new LinkedHashMap<>();

    static {
        register(DataComponentTypes.MAX_STACK_SIZE, PrimitiveCodecs.VAR_INT);
        register(DataComponentTypes.MAX_DAMAGE, PrimitiveCodecs.VAR_INT);
        register(DataComponentTypes.DAMAGE, PrimitiveCodecs.VAR_INT);
        register(DataComponentTypes.ITEM_MODEL, StringLikeCodecs.KEY);
        register(DataComponentTypes.CUSTOM_NAME, TEXT);
        register(DataComponentTypes.ITEM_NAME, TEXT);
        register(DataComponentTypes.LORE, PrimitiveCodecs.prefixedList(TEXT, ItemLore.MAX_LINES).xmap(ItemLore::new, ItemLore::lines));
        register(DataComponentTypes.ATTACK_ANIMATION, SWING_ANIMATION);
        register(DataComponentTypes.INTERACT_ANIMATION, SWING_ANIMATION);
        register(DataComponentTypes.MAP_ID, PrimitiveCodecs.VAR_INT);
        register(DataComponentTypes.ENCHANTMENTS, ENCHANTMENTS);
        register(DataComponentTypes.STORED_ENCHANTMENTS, ENCHANTMENTS);
        register(DataComponentTypes.ENCHANTMENT_GLINT_OVERRIDE, PrimitiveCodecs.BOOL);
        register(DataComponentTypes.WRITTEN_BOOK_CONTENT, BOOK);
        register(DataComponentTypes.SUSPICIOUS_STEW_EFFECTS,
                PrimitiveCodecs.prefixedList(STEW_EFFECT, MAX_STEW_EFFECTS).xmap(SuspiciousStewEffects::new, SuspiciousStewEffects::effects));
        register(ChargedProjectiles.TYPE, NetworkCodec.of(buf -> new ChargedProjectiles(TEMPLATES.read(buf)), DataComponentNetworkCodecs::writeProjectiles));
    }

    private DataComponentNetworkCodecs() {
        throw new UnsupportedOperationException("DataComponentNetworkCodecs cannot be instantiated.");
    }

    private static <T> void register(final DataComponentType<T> type, final NetworkCodec<? super CodecAwarePacketBuffer, T> codec) {
        CODECS.put(type, codec);
    }

    @SuppressWarnings("unchecked")
    public static <T> @Nullable NetworkCodec<? super CodecAwarePacketBuffer, T> codec(final DataComponentType<T> type) {
        return (NetworkCodec<? super CodecAwarePacketBuffer, T>) CODECS.get(type);
    }

    public static boolean hasCodec(final DataComponentType<?> type) {
        return CODECS.containsKey(type);
    }

    public static <T> void writeErased(final CodecAwarePacketBuffer buf, final DataComponentType<T> type, final Object value) {
        final NetworkCodec<? super CodecAwarePacketBuffer, T> codec = codec(type);
        if (codec == null) {
            throw new IllegalStateException("No wire codec for component " + type);
        }
        codec.write(buf, type.valueType().cast(value));
    }

    private static void writeProjectiles(final CodecAwarePacketBuffer buf, final ChargedProjectiles value) {
        // each projectile is an item template: its item, its count, then its components
        final List<ItemStack> sent = new ArrayList<>(value.items().size());
        for (final ItemStack stack : value.items()) {
            if (!stack.isEmpty() && ItemStackNetworkCodecs.networkId(stack, buf.registries()) >= 0) {
                sent.add(stack);
            }
        }
        TEMPLATES.write(buf, sent);
    }

    private static void writeEnchantments(final CodecAwarePacketBuffer buf, final ItemEnchantments value) {
        final ServerRegistry<EnchantmentDefinition> registry = buf.registries().registry(RegistryKey.ENCHANTMENT);
        final List<Level> known = new ArrayList<>(value.levels().size());
        value.levels().forEach((enchantment, level) -> {
            if (registry.networkId(enchantment) < 0) {
                LOGGER.debug("Dropping the enchantment {}: absent from the registry", enchantment);
            } else {
                known.add(new Level(enchantment, level));
            }
        });
        LEVELS.write(buf, known);
    }

    /// The value, then an optional filtered copy that is read and dropped, and never written.
    private static <T> NetworkCodec<PacketBuffer, T> filterable(final NetworkCodec<PacketBuffer, T> value) {
        return NetworkCodec.of(buf -> {
            final T read = value.read(buf);
            if (buf.readBoolean()) {
                value.read(buf);
            }
            return read;
        }, (buf, written) -> {
            value.write(buf, written);
            buf.writeBoolean(false);
        });
    }

    private record Level(TypedKey<EnchantmentDefinition> enchantment, int level) {
    }
}
