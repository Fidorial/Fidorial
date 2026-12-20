package fr.euphyllia.fidorial.server.world.block;

import com.google.common.base.Preconditions;
import fr.euphyllia.fidorial.server.registry.data.BlockStateIds;
import fr.euphyllia.fidorial.server.util.ConcurrentInt2ObjectMap;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.world.block.BlockBehaviour;
import fr.fidorial.world.block.BlockData;
import fr.fidorial.world.block.BlockRegistry;
import fr.fidorial.world.block.BlockType;
import fr.fidorial.world.block.PropertyValue;
import org.jspecify.annotations.Nullable;

import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public final class FidorialBlockRegistry implements BlockRegistry {

    private final Map<TypedKey<BlockType>, BlockType> types = new ConcurrentHashMap<>(BlockStateIds.BLOCK_COUNT);
    private final Map<TypedKey<BlockType>, BlockBehaviour> behaviours = new ConcurrentHashMap<>();
    private final Map<TypedKey<BlockType>, BlockBehaviour> fallbackBehaviours = new ConcurrentHashMap<>(BlockStateIds.BLOCK_COUNT);
    private final ConcurrentInt2ObjectMap<BlockData> byNetworkId = new ConcurrentInt2ObjectMap<>(BlockStateIds.STATE_COUNT);

    @Override
    public void register(final BlockType type) {
        final BlockType previous = types.put(type.key(), type);
        if (previous != null) {
            throw new IllegalStateException("Block '" + type.key() + "' is already registered");
        }
        for (int ordinal = 0; ordinal < type.stateCount(); ordinal++) {
            final BlockData data = type.stateAt(ordinal);
            byNetworkId.put(data.networkId(), data);
        }
    }

    @Override
    public void register(final BlockBehaviour behaviour) {
        final TypedKey<BlockType> key = behaviour.key();
        if (!types.containsKey(key)) {
            register(behaviour.type());
        }
        if (behaviours.putIfAbsent(key, behaviour) != null) {
            throw new IllegalStateException("Block '" + key + "' already has a behaviour");
        }
        fallbackBehaviours.remove(key);
    }

    @Override
    public Optional<BlockType> type(final TypedKey<BlockType> key) {
        return Optional.ofNullable(types.get(key));
    }

    @Override
    public @Nullable BlockData fromNetworkId(final int networkId) {
        return byNetworkId.get(networkId);
    }

    @Override
    public BlockData data(final TypedKey<BlockType> key, final PropertyValue<?>... values) {
        Preconditions.checkArgument(key != null, "The key of a block must not be null");
        Preconditions.checkArgument(values != null, "The property values of a block must not be null");
        final BlockType type = types.get(key);
        Preconditions.checkArgument(type != null, "No block %s", key.key().asString());
        BlockData data = type.defaultData();
        for (final PropertyValue<?> value : values) {
            Preconditions.checkArgument(value != null, "The property values of %s must not be null", key.key().asString());
            data = with(data, value);
        }
        return data;
    }

    private static <T> BlockData with(final BlockData data, final PropertyValue<T> value) {
        return data.with(value.property(), value.value());
    }

    @Override
    public Optional<BlockBehaviour> behaviour(final TypedKey<BlockType> key) {
        final BlockBehaviour explicit = behaviours.get(key);
        if (explicit != null) {
            return Optional.of(explicit);
        }
        if (!types.containsKey(key)) {
            return Optional.empty();
        }
        return Optional.of(fallbackBehaviours.computeIfAbsent(key,
                SimpleBlock::vanilla));
    }

    @Override
    public Collection<BlockType> types() {
        return Collections.unmodifiableCollection(types.values());
    }

    public int definedCount() {
        return types.size();
    }
}
