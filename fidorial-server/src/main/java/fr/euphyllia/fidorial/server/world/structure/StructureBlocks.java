package fr.euphyllia.fidorial.server.world.structure;

import fr.euphyllia.fidorial.server.world.chunk.BlockState;
import fr.fidorial.registry.RegistryKey;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.world.block.BlockType;
import fr.fidorial.world.block.PropertyValue;
import net.kyori.adventure.key.Key;
import org.jspecify.annotations.Nullable;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Builds the blocks the structure types and processors place.
 */
public final class StructureBlocks {

    private StructureBlocks() {
    }

    /**
     * {@return the properties of a block by name, to rebuild it as another block of the same shape}
     */
    public static Map<String, String> properties(final BlockState state) {
        final List<PropertyValue<?>> values = state.data().values();
        final Map<String, String> properties = new HashMap<>(values.size());
        for (final PropertyValue<?> value : values) {
            properties.put(value.property().name(), value.valueName());
        }
        return properties;
    }

    /**
     * {@return a block of the {@code minecraft} namespace, see {@link #resolve(BlockValidator, TypedKey, Map)}}
     */
    public static @Nullable BlockState resolve(final BlockValidator validator, final String name,
                                               final Map<String, String> properties) {
        return resolve(validator, TypedKey.withRegistry(RegistryKey.BLOCK, Key.key(Key.MINECRAFT_NAMESPACE, name)), properties);
    }

    /**
     * {@return a block with the given properties, those it does not have left out, or {@code null} if it is unknown}
     */
    public static @Nullable BlockState resolve(final BlockValidator validator, final TypedKey<BlockType> block,
                                               final Map<String, String> properties) {
        final BlockState plain = validator.resolve(block, Map.of());
        if (plain == null || properties.isEmpty()) {
            return plain;
        }
        final Map<String, String> kept = new HashMap<>(properties.size());
        for (final Map.Entry<String, String> entry : properties.entrySet()) {
            if (plain.type().property(entry.getKey()) != null) {
                kept.put(entry.getKey(), entry.getValue());
            }
        }
        return kept.isEmpty() ? plain : validator.resolve(block, kept);
    }
}
