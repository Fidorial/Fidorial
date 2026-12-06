package fr.euphyllia.fidorial.server.world.portal;

import fr.euphyllia.fidorial.server.world.chunk.BlockState;
import org.jspecify.annotations.Nullable;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.Predicate;

/**
 * The points of interest the portal blocks of the types in effect are recorded as: which blocks are
 * recorded, under which name. Only the types whose exit is a {@link LinkedPortalExit} record theirs.
 *
 * <p>Immutable: the {@link FidorialPortalRegistry} works out a new one whenever the types in effect
 * change.</p>
 */
public final class PortalPois {

    /**
     * No block is recorded.
     */
    public static final PortalPois NONE = new PortalPois(List.of());

    /**
     * The blocks recorded under a name.
     *
     * @param name   the name of the points of interest
     * @param blocks the blocks recorded under it
     */
    record Entry(String name, Predicate<BlockState> blocks) {
    }

    private final List<Entry> entries;
    private final Set<String> names;
    /**
     * The test the palettes of a chunk are checked against: one instance, so that the answer of a
     * section is remembered.
     */
    private final Predicate<BlockState> any;

    PortalPois(final List<Entry> entries) {
        this.entries = List.copyOf(entries);
        final Set<String> all = new HashSet<>();
        for (final Entry entry : this.entries) {
            all.add(entry.name());
        }
        this.names = Set.copyOf(all);
        this.any = state -> of(state) != null;
    }

    /**
     * {@return the name a block is recorded under}, {@code null} when it is not recorded
     */
    public @Nullable String of(final BlockState state) {
        for (final Entry entry : entries) {
            if (entry.blocks().test(state)) {
                return entry.name();
            }
        }
        return null;
    }

    /**
     * {@return {@code true} if no block is recorded}
     */
    public boolean isEmpty() {
        return entries.isEmpty();
    }

    /**
     * {@return {@code true} if the points of interest of a name are kept here}: those of any other name
     * are written back as they were read
     */
    boolean manages(final String name) {
        return names.contains(name);
    }

    /**
     * {@return the names of the points of interest kept here}
     */
    Set<String> names() {
        return names;
    }

    /**
     * {@return whether a block is recorded}, always the same instance for this set
     */
    Predicate<BlockState> any() {
        return any;
    }
}
