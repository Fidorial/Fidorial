package fr.euphyllia.fidorial.server.network.protocol.packet.util;

import fr.euphyllia.fidorial.server.FidorialServer;
import fr.euphyllia.fidorial.server.codecs.item.ServerComponents;
import fr.euphyllia.fidorial.server.codecs.item.component.DataComponentNetworkCodecs;
import fr.euphyllia.fidorial.server.codecs.networking.CommonNetworkCodecs.PrimitiveCodecs;
import fr.euphyllia.fidorial.server.codecs.networking.NetworkCodec;
import fr.euphyllia.fidorial.server.codecs.networking.NetworkRecordCodec;
import fr.euphyllia.fidorial.server.codecs.networking.RegistryNetworkCodecs;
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
import net.kyori.adventure.text.logger.slf4j.ComponentLogger;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/// Item stacks on the wire: a count, the item, then the components the stack adds to and removes from those of its item.
public final class ItemStackNetworkCodecs {

    private static final ComponentLogger LOGGER = ComponentLogger.logger(ItemStackNetworkCodecs.class);

    private static final int MAX_COMPONENTS = 256;

    private static final NetworkCodec<CodecAwarePacketBuffer, TypedKey<Item>> ITEM = RegistryNetworkCodecs.id(RegistryKey.ITEM);

    /// A component type, or {@code null} for a network id this server does not know.
    private static final NetworkCodec<CodecAwarePacketBuffer, @Nullable TypedKey<DataComponentType<?>>> COMPONENT_TYPE = NetworkCodec.of(
            buf -> buf.registries().registry(RegistryKey.DATA_COMPONENT_TYPE).byNetworkId(buf.readVarInt()),
            (buf, key) -> buf.writeVarInt(buf.registries().registry(RegistryKey.DATA_COMPONENT_TYPE).networkId(key)));

    private static final NetworkCodec<CodecAwarePacketBuffer, DataComponentMap> COMPONENTS = components(false);

    private static final NetworkCodec<CodecAwarePacketBuffer, DataComponentMap> LENGTH_PREFIXED_COMPONENTS = components(true);

    /// A stack in a slot, empty when its count is {@code 0}.
    public static final NetworkCodec<CodecAwarePacketBuffer, ItemStack> SLOT = slot(COMPONENTS);

    /// A slot whose component values each follow their length, so that a reader can skip those it does not know.
    public static final NetworkCodec<CodecAwarePacketBuffer, ItemStack> LENGTH_PREFIXED_SLOT = slot(LENGTH_PREFIXED_COMPONENTS);

    /// A stack the way the item lists of components carry it, such as the projectiles a crossbow is loaded with: its
    /// item, its count, then its components. Unlike a slot it has no leading count and is never empty.
    public static final NetworkCodec<CodecAwarePacketBuffer, ItemStack> TEMPLATE = NetworkRecordCodec.builder()
            .required(ItemStack::id, ITEM)
            .required(ItemStack::count, PrimitiveCodecs.VAR_INT.validate(count -> count > 0, count -> "Implausible item count in a template: " + count))
            .required(ItemStack::components, COMPONENTS)
            .build(ItemStack::new)
            .xmap(stack -> stack, stack -> {
                if (stack.isEmpty()) {
                    throw new EncoderException("An empty stack cannot be written as a template");
                }
                return wire(stack);
            });

    private ItemStackNetworkCodecs() {
        throw new UnsupportedOperationException("ItemStackNetworkCodecs cannot be instantiated.");
    }

    public static int networkId(final ItemStack stack, final ServerRegistries registries) {
        final ItemDefinition definition = definition(stack);
        final TypedKey<Item> item = definition == null ? stack.id() : definition.networkType();
        return registries.registry(RegistryKey.ITEM).networkId(item);
    }

    private static NetworkCodec<CodecAwarePacketBuffer, ItemStack> slot(final NetworkCodec<CodecAwarePacketBuffer, DataComponentMap> components) {
        return NetworkCodec.of(
                buf -> {
                    final int count = buf.readVarInt();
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

    /// The components a stack adds to and removes from those of its item: how many of each, then the added ones, each its
    /// type and its value, then the types of the removed ones.
    private static NetworkCodec<CodecAwarePacketBuffer, DataComponentMap> components(final boolean lengthPrefixed) {
        return NetworkCodec.of(
                buf -> {
                    final int added = boundedCount(buf.readVarInt(), "components to add");
                    final int removed = boundedCount(buf.readVarInt(), "components to remove");
                    final DataComponentMap.Builder components = DataComponentMap.builder();
                    for (int i = 0; i < added; i++) {
                        final TypedKey<DataComponentType<?>> key = COMPONENT_TYPE.read(buf);
                        final DataComponentType<?> type = key == null ? null : ServerComponents.byKey(key);
                        if (lengthPrefixed) {
                            readLengthPrefixed(buf, components, key, type);
                        } else if (type == null || !DataComponentNetworkCodecs.hasCodec(type)) {
                            throw new DecoderException("Data component " + (key == null ? "of an unknown type" : key.key()) + " has no wire codec; the rest of these components cannot be read");
                        } else {
                            readInto(buf, components, type);
                        }
                    }
                    for (int i = 0; i < removed; i++) {
                        final TypedKey<DataComponentType<?>> key = COMPONENT_TYPE.read(buf);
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
                        COMPONENT_TYPE.write(buf, entry.getKey().key());
                        if (lengthPrefixed) {
                            writeLengthPrefixed(buf, entry.getKey(), entry.getValue());
                        } else {
                            DataComponentNetworkCodecs.writeErased(buf, entry.getKey(), entry.getValue());
                        }
                    }
                    for (final DataComponentType<?> type : removed) {
                        COMPONENT_TYPE.write(buf, type.key());
                    }
                });
    }

    private static void readLengthPrefixed(final CodecAwarePacketBuffer buf, final DataComponentMap.Builder components,
                                           final @Nullable TypedKey<DataComponentType<?>> key, final @Nullable DataComponentType<?> type) {
        final int length = buf.readVarInt();
        if (length < 0 || length > buf.readableBytes()) {
            throw new DecoderException("Implausible payload length " + length + " for data component " + (key == null ? "of an unknown type" : key.key()));
        }
        final CodecAwarePacketBuffer payload = new CodecAwarePacketBuffer(buf.nettyBuf().readSlice(length), buf.registries());
        if (type == null || !DataComponentNetworkCodecs.hasCodec(type)) {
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
            DataComponentNetworkCodecs.writeErased(new CodecAwarePacketBuffer(scratch, buf.registries()), type, value);
            buf.writeVarInt(scratch.readableBytes());
            buf.nettyBuf().writeBytes(scratch);
        } finally {
            scratch.release();
        }
    }

    private static <T> void readInto(final CodecAwarePacketBuffer buf, final DataComponentMap.Builder components, final DataComponentType<T> type) {
        final NetworkCodec<? super CodecAwarePacketBuffer, T> codec = DataComponentNetworkCodecs.codec(type);
        if (codec == null) {
            throw new DecoderException("Data component " + type + " has no wire codec; the rest of this slot cannot be read");
        }
        components.set(type, codec.read(buf));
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

            if (!DataComponentNetworkCodecs.hasCodec(type)) {
                LOGGER.debug("Dropping component {}: no wire codec", type);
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
}
