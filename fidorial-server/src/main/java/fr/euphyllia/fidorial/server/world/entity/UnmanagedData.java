package fr.euphyllia.fidorial.server.world.entity;

import net.kyori.adventure.key.Key;
import net.kyori.adventure.nbt.BinaryTag;
import net.kyori.adventure.nbt.CompoundBinaryTag;
import net.kyori.adventure.nbt.ListBinaryTag;

import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/// What the data of an entity holds that the server does not manage, such as the name of a mob or the trades of a
/// villager: it stays with the entity and is saved again as it was, as for players, so that a world does not lose it.
final class UnmanagedData {

    /// The tags holding an entry for each slot of the equipment, of which the server manages some.
    private static final Set<String> BY_SLOT = Set.of("equipment", "drop_chances");
    /// The list of attributes, of which the server manages some.
    private static final String ATTRIBUTES = "attributes";

    private UnmanagedData() {
    }

    /// {@return what an entity was read from, without what the server saves for it}
    static CompoundBinaryTag of(final CompoundBinaryTag read, final CompoundBinaryTag managed) {
        final CompoundBinaryTag.Builder unmanaged = CompoundBinaryTag.builder();
        for (final Map.Entry<String, ? extends BinaryTag> tag : read) {
            final String name = tag.getKey();
            if (!managed.contains(name)) {
                unmanaged.put(name, tag.getValue());
            } else if (BY_SLOT.contains(name)) {
                final CompoundBinaryTag slots = of(read.getCompound(name), managed.getCompound(name));
                if (!slots.isEmpty()) {
                    unmanaged.put(name, slots);
                }
            } else if (name.equals(ATTRIBUTES)) {
                final ListBinaryTag attributes = attributesBut(read.getList(name), managed.getList(name)).collect(ListBinaryTag.toListTag());
                if (!attributes.isEmpty()) {
                    unmanaged.put(name, attributes);
                }
            }
        }
        return unmanaged.build();
    }

    /// {@return what to save for an entity: what the server manages, and the rest as it was}
    static CompoundBinaryTag merge(final CompoundBinaryTag unmanaged, final CompoundBinaryTag managed) {
        if (unmanaged.isEmpty()) {
            return managed;
        }
        CompoundBinaryTag merged = unmanaged.put(managed);
        for (final String name : BY_SLOT) {
            if (managed.contains(name)) {
                merged = merged.put(name, unmanaged.getCompound(name).put(managed.getCompound(name)));
            }
        }
        if (managed.contains(ATTRIBUTES)) {
            final ListBinaryTag attributes = managed.getList(ATTRIBUTES);
            merged = merged.put(ATTRIBUTES, attributesBut(unmanaged.getList(ATTRIBUTES), attributes).collect(ListBinaryTag.toListTag(attributes)));
        }
        return merged;
    }

    private static Stream<BinaryTag> attributesBut(final ListBinaryTag attributes, final ListBinaryTag managed) {
        final Set<String> ids = managed.stream().map(UnmanagedData::attributeId).collect(Collectors.toSet());
        return attributes.stream().filter(attribute -> !ids.contains(attributeId(attribute)));
    }

    private static String attributeId(final BinaryTag attribute) {
        final String id = attribute instanceof final CompoundBinaryTag entry ? entry.getString("id") : "";
        return id.contains(":") ? id : Key.MINECRAFT_NAMESPACE + ":" + id;
    }
}
