package fr.euphyllia.fidorial.server.item.data;

import com.google.common.base.Preconditions;
import com.mojang.datafixers.util.Pair;
import com.mojang.datafixers.util.Unit;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.MapCodec;
import fr.euphyllia.fidorial.server.FidorialServer;
import fr.euphyllia.fidorial.server.codecs.ReferenceCodecs;
import fr.euphyllia.fidorial.server.codecs.item.ServerComponents;
import fr.euphyllia.fidorial.server.codecs.networking.CommonNetworkCodecs.PrimitiveCodecs;
import fr.euphyllia.fidorial.server.codecs.networking.NetworkCodec;
import fr.euphyllia.fidorial.server.codecs.networking.NetworkDecoder;
import fr.euphyllia.fidorial.server.codecs.networking.NetworkEncoder;
import fr.euphyllia.fidorial.server.codecs.networking.RegistryNetworkCodecs;
import fr.euphyllia.fidorial.server.codecs.uniform.UniformCodec;
import fr.euphyllia.fidorial.server.codecs.uniform.UniformMapCodec;
import fr.euphyllia.fidorial.server.codecs.uniform.UniformRecordCodec;
import fr.euphyllia.fidorial.server.item.FidorialItemRegistry;
import fr.euphyllia.fidorial.server.network.serialization.CodecAwarePacketBuffer;
import fr.euphyllia.fidorial.server.registry.ServerRegistries;
import fr.fidorial.item.ItemDefinition;
import fr.fidorial.item.ItemStack;
import fr.fidorial.item.data.DataComponentMap;
import fr.fidorial.item.data.DataComponentType;
import fr.fidorial.registry.RegistryKey;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.registry.data.Item;
import io.netty.buffer.ByteBuf;
import io.netty.handler.codec.DecoderException;
import io.netty.handler.codec.EncoderException;
import net.kyori.adventure.key.Key;
import net.kyori.adventure.text.logger.slf4j.ComponentLogger;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

/// Item stacks, stored and sent, with their components read and written through [DataComponentTypesImpl].
public final class ItemStackData {

    private static final ComponentLogger LOGGER = ComponentLogger.logger(ItemStackData.class);

    /// The component prefix indicating that a stack should remove the component.
    public static final String REMOVED_PREFIX = "!";

    private static final int MAX_COMPONENTS = 256;

    private static final Codec<Unit> REMOVED = MapCodec.unitCodec(Unit.INSTANCE);

    private static final Map<DataComponentType<?>, Codec<?>> PERSISTED = new ConcurrentHashMap<>();

    private static final NetworkCodec<CodecAwarePacketBuffer, TypedKey<Item>> ITEM = RegistryNetworkCodecs.id(RegistryKey.ITEM);

    /// A component type, or `null` for a network id this server does not know.
    private static final NetworkDecoder<CodecAwarePacketBuffer, @Nullable TypedKey<DataComponentType<?>>> COMPONENT_TYPE_DECODER =
            buf -> buf.registries().registry(RegistryKey.DATA_COMPONENT_TYPE).byNetworkId(buf.readVarInt());

    private static final NetworkEncoder<CodecAwarePacketBuffer, TypedKey<DataComponentType<?>>> COMPONENT_TYPE_ENCODER =
            (buf, key) -> buf.writeVarInt(buf.registries().registry(RegistryKey.DATA_COMPONENT_TYPE).networkId(key));

    /// A component to set, or with [#REMOVED_PREFIX] one to remove.
    private static final Codec<ComponentKey> COMPONENT_KEY = Codec.STRING.comapFlatMap(
            raw -> {
                final boolean removed = raw.startsWith(REMOVED_PREFIX);
                final String key = removed ? raw.substring(REMOVED_PREFIX.length()) : raw;
                if (!Key.parseable(key)) {
                    return DataResult.error(() -> "Unparseable component key: " + raw);
                }
                final DataComponentType<?> type = ServerComponents.byKey(Key.key(key));
                if (type == null) {
                    return DataResult.error(() -> "Unmodelled component: " + raw);
                }
                return type.persistent() ? DataResult.success(new ComponentKey(type, removed)) : DataResult.error(() -> "Component is never stored: " + raw);
            },
            key -> (key.removed() ? REMOVED_PREFIX : "") + key.type().key().key().asString());

    private static final Codec<Map<ComponentKey, Object>> COMPONENT_ENTRIES = Codec.dispatchedMap(COMPONENT_KEY, ItemStackData::componentCodec);

    /// The components a stack adds to and removes from those of its item. Components that fail to load are dropped.
    ///
    /// On the network: how many of each, then the added ones, each its type and its value, then the types of the removed ones.
    public static final UniformCodec<DataComponentMap> COMPONENTS = UniformCodec.of(
            COMPONENT_ENTRIES
                    .promotePartial(message -> LOGGER.warn("Dropping components on load: {}", message))
                    .xmap(ItemStackData::components, ItemStackData::persistedComponents),
            sentComponents(false));

    /// Like the network side of [#COMPONENTS], with each value prefixed by its length so that unknown ones can be skipped.
    private static final NetworkCodec<CodecAwarePacketBuffer, DataComponentMap> LENGTH_PREFIXED_COMPONENTS = sentComponents(true);

    private static final NetworkCodec<CodecAwarePacketBuffer, Integer> SENT_COUNT =
            PrimitiveCodecs.VAR_INT.validate(count -> count > 0, count -> "Implausible item count: " + count).narrow();

    private static final UniformMapCodec<Integer> COUNT = new UniformMapCodec<>(
            Codec.intRange(1, ItemStack.MAX_COUNT).optionalFieldOf("count").xmap(count -> count.orElse(1), Optional::of), SENT_COUNT);

    /// The item, count and components of a stack, stored among the keys of an enclosing map, such as a container slot.
    public static final UniformMapCodec<ItemStack> ITEM_STACK_FIELDS = UniformRecordCodec.builder()
            .required("id", ItemStack::id, UniformCodec.reference(RegistryKey.ITEM))
            .field(ItemStack::count, COUNT)
            .optional("components", ItemStack::components, COMPONENTS, DataComponentMap.EMPTY)
            .buildMap(ItemStack::new);

    /// A stack that is never empty, such as a loaded projectile.
    /// Unlike [#ITEM_STACK_FIELDS], a count of `1` is not stored, and a lone item id is read as one of that item.
    public static final UniformCodec<ItemStack> TEMPLATE = UniformRecordCodec.builder()
            .required("id", ItemStack::id, UniformCodec.reference(RegistryKey.ITEM))
            .optional("count", ItemStack::count, UniformCodec.of(Codec.intRange(1, ItemStack.MAX_COUNT), SENT_COUNT), 1)
            .optional("components", ItemStack::components, COMPONENTS, DataComponentMap.EMPTY)
            .build(ItemStack::new)
            .mapData(data -> Codec.withAlternative(data, ReferenceCodecs.key(RegistryKey.ITEM), item -> new ItemStack(item, 1)))
            .mapNetwork(network -> network.xmap(stack -> stack, ItemStackData::sent));

    /// A stack in a slot on the wire: a count, the item, then the components the stack adds to and removes from those of
    /// its item. Empty when its count is `0`.
    public static final NetworkCodec<CodecAwarePacketBuffer, ItemStack> SLOT = slot(COMPONENTS.network());

    /// A slot whose component values each follow their length, so that a reader can skip those it does not know.
    public static final NetworkCodec<CodecAwarePacketBuffer, ItemStack> LENGTH_PREFIXED_SLOT = slot(LENGTH_PREFIXED_COMPONENTS);

    private ItemStackData() {
        throw new UnsupportedOperationException("ItemStackData cannot be instantiated.");
    }

    public static int networkId(final ItemStack stack, final ServerRegistries registries) {
        final ItemDefinition definition = definition(stack);
        final TypedKey<Item> item = definition == null ? stack.id() : definition.networkType();
        return registries.registry(RegistryKey.ITEM).networkId(item);
    }

    private static Codec<?> componentCodec(final ComponentKey key) {
        if (key.removed()) {
            return REMOVED;
        }
        if (DataComponentTypesImpl.data(key.type()) == null) {
            return REMOVED.validate(_ -> DataResult.error(() -> "No NBT codec for " + key.type()));
        }
        return PERSISTED.computeIfAbsent(key.type(), ItemStackData::persisted);
    }

    private static Codec<?> persisted(final DataComponentType<?> type) {
        final Codec<?> codec = DataComponentTypesImpl.data(type);
        Preconditions.checkArgument(codec != null, "No NBT codec for %s", type);
        return persisted(type, codec);
    }

    /// Writes `{}` for a value that fails to encode, rather than failing the whole map.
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
            if (DataComponentTypesImpl.data(type) == null) {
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

    private static NetworkCodec<CodecAwarePacketBuffer, ItemStack> slot(final NetworkCodec<CodecAwarePacketBuffer, DataComponentMap> components) {
        return NetworkCodec.of(
                buf -> {
                    final int count = buf.readVarInt();
                    if (count > ItemStack.MAX_COUNT) {
                        throw new DecoderException("Implausible item count: " + count);
                    }
                    return count <= 0 ? ItemStack.EMPTY : new ItemStack(ITEM.read(buf), count, components.read(buf));
                },
                (buf, stack) -> {
                    if (stack.isEmpty()) {
                        buf.writeVarInt(0);
                        return;
                    }
                    final ItemStack wire = wire(stack);
                    if (buf.registries().registry(RegistryKey.ITEM).networkId(wire.id()) < 0) {
                        LOGGER.warn("Item {} is not in the item registry; sending an empty slot instead", stack.id());
                        buf.writeVarInt(0);
                        return;
                    }
                    buf.writeVarInt(wire.count());
                    ITEM.write(buf, wire.id());
                    components.write(buf, wire.components());
                });
    }

    private static NetworkCodec<CodecAwarePacketBuffer, DataComponentMap> sentComponents(final boolean lengthPrefixed) {
        return NetworkCodec.of(
                buf -> {
                    final int added = boundedCount(buf.readVarInt(), "components to add");
                    final int removed = boundedCount(buf.readVarInt(), "components to remove");
                    final DataComponentMap.Builder components = DataComponentMap.builder();
                    for (int i = 0; i < added; i++) {
                        final TypedKey<DataComponentType<?>> key = COMPONENT_TYPE_DECODER.read(buf);
                        final DataComponentType<?> type = key == null ? null : ServerComponents.byKey(key);
                        if (lengthPrefixed) {
                            readLengthPrefixed(buf, components, key, type);
                        } else if (type == null || DataComponentTypesImpl.network(type) == null) {
                            throw new DecoderException("Data component " + (key == null ? "of an unknown type" : key.key()) + " has no wire codec; the rest of these components cannot be read");
                        } else {
                            readInto(buf, components, type);
                        }
                    }
                    for (int i = 0; i < removed; i++) {
                        final TypedKey<DataComponentType<?>> key = COMPONENT_TYPE_DECODER.read(buf);
                        final DataComponentType<?> type = key == null ? null : ServerComponents.byKey(key);
                        if (type != null) {
                            components.remove(type);
                        }
                    }
                    return components.build();
                },
                (buf, components) -> {
                    final List<Map.Entry<DataComponentType<?>, Object>> added = encodableAdditions(components, buf.registries());
                    final List<DataComponentType<?>> removed = encodableRemovals(components, buf.registries());
                    buf.writeVarInt(added.size());
                    buf.writeVarInt(removed.size());
                    for (final Map.Entry<DataComponentType<?>, Object> entry : added) {
                        COMPONENT_TYPE_ENCODER.write(buf, entry.getKey().key());
                        if (lengthPrefixed) {
                            writeLengthPrefixed(buf, entry.getKey(), entry.getValue());
                        } else {
                            writeErased(buf, entry.getKey(), entry.getValue());
                        }
                    }
                    for (final DataComponentType<?> type : removed) {
                        COMPONENT_TYPE_ENCODER.write(buf, type.key());
                    }
                });
    }

    private static void readLengthPrefixed(final CodecAwarePacketBuffer buf, final DataComponentMap.Builder components, final @Nullable TypedKey<DataComponentType<?>> key, final @Nullable DataComponentType<?> type) {
        final int length = buf.readVarInt();
        if (length < 0 || length > buf.readableBytes()) {
            throw new DecoderException("Implausible payload length " + length + " for data component " + (key == null ? "of an unknown type" : key.key()));
        }
        final CodecAwarePacketBuffer payload = new CodecAwarePacketBuffer(buf.nettyBuf().readSlice(length), buf.registries());
        if (type == null || DataComponentTypesImpl.network(type) == null) {
            LOGGER.debug("Skipping component {}: not modelled here ({} bytes)", key == null ? "of an unknown type" : key.key(), length);
            return;
        }
        try {
            readInto(payload, components, type);
        } catch (final RuntimeException e) {
            LOGGER.warn("Dropping component {}: {}", type.key(), e.getMessage());
            return;
        }
        if (payload.readableBytes() != 0) {
            LOGGER.warn("Component {} left {} of its {} bytes unread; the wire format here is wrong", type.key(), payload.readableBytes(), length);
        }
    }

    private static void writeLengthPrefixed(final CodecAwarePacketBuffer buf, final DataComponentType<?> type, final Object value) {
        final ByteBuf scratch = buf.nettyBuf().alloc().buffer();
        try {
            writeErased(new CodecAwarePacketBuffer(scratch, buf.registries()), type, value);
            buf.writeVarInt(scratch.readableBytes());
            buf.nettyBuf().writeBytes(scratch);
        } finally {
            scratch.release();
        }
    }

    private static <T> void readInto(final CodecAwarePacketBuffer buf, final DataComponentMap.Builder components, final DataComponentType<T> type) {
        final NetworkCodec<CodecAwarePacketBuffer, T> codec = DataComponentTypesImpl.network(type);
        if (codec == null) {
            throw new DecoderException("Data component " + type + " has no wire codec; the rest of this slot cannot be read");
        }
        components.set(type, codec.read(buf));
    }

    private static <T> void writeErased(final CodecAwarePacketBuffer buf, final DataComponentType<T> type, final Object value) {
        final NetworkCodec<CodecAwarePacketBuffer, T> codec = DataComponentTypesImpl.network(type);
        if (codec == null) {
            throw new IllegalStateException("No wire codec for component " + type);
        }
        codec.write(buf, type.valueType().cast(value));
    }

    private static ItemStack sent(final ItemStack stack) {
        if (stack.isEmpty()) {
            throw new EncoderException("An empty stack cannot be written as a template");
        }
        return wire(stack);
    }

    /// {@return the stack as clients know it: an item defined by the server is sent as its network type}
    private static ItemStack wire(final ItemStack stack) {
        final ItemDefinition definition = definition(stack);
        return definition == null
                ? stack
                : new ItemStack(definition.networkType(), stack.count(),
                FidorialItemRegistry.withDefaults(definition, stack.components()));
    }

    private static @Nullable ItemDefinition definition(final ItemStack stack) {
        return FidorialServer.getInstance().registries().items().definition(stack.id()).orElse(null);
    }

    private static List<Map.Entry<DataComponentType<?>, Object>> encodableAdditions(
            final DataComponentMap components, final ServerRegistries registries) {

        final List<Map.Entry<DataComponentType<?>, Object>> encodable = new ArrayList<>();

        for (final Map.Entry<DataComponentType<?>, Object> entry : components.entries()) {
            final DataComponentType<?> type = entry.getKey();

            if (DataComponentTypesImpl.network(type) == null) {
                if (DataComponentTypesImpl.data(type) == null) {
                    LOGGER.debug("Dropping component {}: no codec", type);
                }
                continue;
            }
            if (registries.registry(RegistryKey.DATA_COMPONENT_TYPE).networkId(type.key()) < 0) {
                LOGGER.debug("Dropping component {}: absent from the registry", type);
                continue;
            }
            encodable.add(entry);
        }

        return encodable;
    }

    private static List<DataComponentType<?>> encodableRemovals(final DataComponentMap components, final ServerRegistries registries) {
        final List<DataComponentType<?>> types = new ArrayList<>();
        for (final DataComponentType<?> type : components.removedTypes()) {
            if (registries.registry(RegistryKey.DATA_COMPONENT_TYPE).networkId(type.key()) >= 0) {
                types.add(type);
            }
        }
        return types;
    }

    private static int boundedCount(final int count, final String what) {
        if (count < 0 || count > MAX_COMPONENTS) {
            throw new DecoderException("Implausible " + what + " count: " + count);
        }
        return count;
    }

    private record ComponentKey(DataComponentType<?> type, boolean removed) {
    }
}
