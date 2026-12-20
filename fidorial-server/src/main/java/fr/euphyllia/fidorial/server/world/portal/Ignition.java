package fr.euphyllia.fidorial.server.world.portal;

import fr.euphyllia.fidorial.server.world.chunk.BlockState;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.registry.data.Item;
import fr.fidorial.sound.SoundEventDefinition;
import net.kyori.adventure.key.Key;
import org.jspecify.annotations.Nullable;

import java.util.List;
import java.util.Set;
import java.util.function.Predicate;

/**
 * What opens an empty frame: {@link fr.fidorial.world.portal.PortalType.Builder#ignition}.
 *
 * <p>A block of {@code blocks} appearing inside a frame that may open opens it. An igniter used on a
 * block opens the frame around the empty block in front of the face clicked, next to a block of the
 * frame: an item that can be damaged wears, any other is used up, unless the player is in creative
 * mode; the sound is heard around, by the player too unless their own client predicted it. Only in
 * the {@code dimensions} listed, in any when the set is empty.</p>
 *
 * @param dimensions the worlds a frame opens in, empty for any
 * @param blocks     the blocks opening a frame by appearing inside it, {@code null} for none
 * @param igniters   the items opening a frame
 */
record Ignition(Set<Key> dimensions, @Nullable Predicate<BlockState> blocks, List<Igniter> igniters) {

    Ignition {
        dimensions = Set.copyOf(dimensions);
        igniters = List.copyOf(igniters);
    }

    /**
     * An item opening a frame.
     *
     * @param items     the items
     * @param sound     the sound heard, {@code null} for none
     * @param minPitch  the lowest pitch of the sound
     * @param maxPitch  the highest pitch of the sound
     * @param predicted whether the client of the player plays the sound itself
     */
    record Igniter(Predicate<TypedKey<Item>> items, @Nullable TypedKey<SoundEventDefinition> sound, float minPitch,
                   float maxPitch,
                   boolean predicted) {
    }

    /**
     * {@return {@code true} if frames open in a world}
     */
    boolean allows(final Key world) {
        return dimensions.isEmpty() || dimensions.contains(world);
    }

    /**
     * {@return the igniter an item is, {@code null} for none}
     */
    @Nullable Igniter igniter(final TypedKey<Item> item) {
        for (final Igniter igniter : igniters) {
            if (igniter.items().test(item)) {
                return igniter;
            }
        }
        return null;
    }
}
