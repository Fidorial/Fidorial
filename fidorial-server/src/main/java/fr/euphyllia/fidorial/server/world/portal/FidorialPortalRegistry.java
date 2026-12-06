package fr.euphyllia.fidorial.server.world.portal;

import com.google.common.base.Preconditions;
import fr.euphyllia.fidorial.server.registry.ServerRegistries;
import fr.euphyllia.fidorial.server.world.chunk.BlockState;
import fr.fidorial.plugin.Plugin;
import fr.fidorial.registry.RegistryKey;
import fr.fidorial.world.block.BlockData;
import fr.fidorial.world.portal.PortalRegistry;
import fr.fidorial.world.portal.PortalType;
import net.kyori.adventure.key.Key;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.Predicate;

/**
 * The server's {@link PortalRegistry}.
 *
 * <p>The {@linkplain BuiltinPortals built-in} types sit at the bottom; those of plugins stack on top
 * of them in the order they came, the latest of a key in effect. Whatever reads the types in effect,
 * on any thread, reads one {@link Snapshot} worked out after every change, without a lock.</p>
 */
public final class FidorialPortalRegistry implements PortalRegistry {

    private final ServerRegistries registries;
    /**
     * The built-in types, the oldest first. Guarded by {@code this}.
     */
    private final List<PortalType> builtins = new ArrayList<>();
    /**
     * The registrations of plugins, the oldest first. Guarded by {@code this}.
     */
    private final List<Registration> registrations = new ArrayList<>();
    private volatile Snapshot snapshot = Snapshot.of(List.of());

    /**
     * @param registries the registries the tags of the items are read from
     */
    public FidorialPortalRegistry(final ServerRegistries registries) {
        this.registries = registries;
    }

    private record Registration(PortalType type, Plugin owner) {
    }

    /**
     * The types in effect at one time, and what is worked out from them.
     *
     * @param types     the types, the latest registered first
     * @param byKey     the same, by key
     * @param anyPortal whether a block is a portal block of any of them, always the same instance for
     *                  this snapshot so that the palettes of the sections remember the answer
     * @param pois      the points of interest their portal blocks are recorded as
     */
    record Snapshot(List<PortalType> types, Map<Key, PortalType> byKey, Predicate<BlockState> anyPortal,
                    PortalPois pois) {

        static Snapshot of(final List<PortalType> types) {
            final List<PortalType> copy = List.copyOf(types);
            final Map<Key, PortalType> byKey = new LinkedHashMap<>();
            final List<PortalPois.Entry> pois = new ArrayList<>();
            for (final PortalType type : copy) {
                byKey.putIfAbsent(type.key(), type);
                if (type instanceof final BuiltPortalType data) {
                    final String poi = poiOf(data);
                    if (poi != null) {
                        pois.add(new PortalPois.Entry(poi, data.portalBlocks()));
                    }
                }
            }
            final Predicate<BlockState> anyPortal = state -> typeOf(copy, state) != null;
            return new Snapshot(copy, Map.copyOf(byKey), anyPortal, pois.isEmpty() ? PortalPois.NONE : new PortalPois(pois));
        }

        /**
         * {@return the type a block is a portal block of}, {@code null} for none
         */
        @Nullable PortalType typeOf(final BlockState state) {
            return typeOf(types, state);
        }

        private static @Nullable PortalType typeOf(final List<PortalType> types, final BlockState state) {
            for (final PortalType type : types) {
                if (type instanceof final BuiltPortalType data ? data.isPortal(state) : type.isPortalBlock(state.data())) {
                    return type;
                }
            }
            return null;
        }

        /**
         * {@return the name a type records its portal blocks under}: that of its first exit out of a
         * linked portal, {@code null} when it has none
         */
        private static @Nullable String poiOf(final BuiltPortalType type) {
            if (type.exitRule() instanceof final LinkedPortalExit linked) {
                return linked.poi();
            }
            for (final PortalLink link : type.links()) {
                if (link.exit() instanceof final LinkedPortalExit linked) {
                    return linked.poi();
                }
            }
            return null;
        }
    }

    /**
     * Registers a built-in type: in effect while no plugin registered one under its key, and again once
     * they all took theirs back.
     *
     * @param type the type
     */
    public void registerBuiltin(final PortalType type) {
        Preconditions.checkArgument(type != null, "The type passed to FidorialPortalRegistry.registerBuiltin() must not be null");
        synchronized (this) {
            builtins.add(type);
            refresh();
        }
    }

    /**
     * Works out the snapshot again. Holds the lock of {@code this}.
     */
    private void refresh() {
        final List<PortalType> types = new ArrayList<>();
        final Set<Key> seen = new HashSet<>();
        for (int i = registrations.size() - 1; i >= 0; i--) {
            final PortalType type = registrations.get(i).type();
            if (seen.add(type.key())) {
                types.add(type);
            }
        }
        for (int i = builtins.size() - 1; i >= 0; i--) {
            final PortalType type = builtins.get(i);
            if (seen.add(type.key())) {
                types.add(type);
            }
        }
        snapshot = Snapshot.of(types);
    }

    /**
     * {@return the types in effect now, and what is worked out from them}
     */
    Snapshot snapshot() {
        return snapshot;
    }

    /**
     * {@return the points of interest the portal blocks of the types in effect are recorded as}
     */
    public PortalPois pois() {
        return snapshot.pois();
    }

    /**
     * {@return the type a block is a portal block of}, {@code null} for none
     */
    public @Nullable PortalType typeOf(final BlockState state) {
        return snapshot.typeOf(state);
    }

    @Override
    public void register(final PortalType type, final Plugin owner) {
        Preconditions.checkArgument(type != null, "The type passed to PortalRegistry.register() must not be null");
        Preconditions.checkArgument(owner != null, "The owner passed to PortalRegistry.register() must not be null");
        Preconditions.checkArgument(type.key() != null, "The type passed to PortalRegistry.register() must have a key");
        synchronized (this) {
            registrations.add(new Registration(type, owner));
            refresh();
        }
    }

    @Override
    public boolean unregister(final Key key, final Plugin owner) {
        Preconditions.checkArgument(key != null, "The key passed to PortalRegistry.unregister() must not be null");
        Preconditions.checkArgument(owner != null, "The owner passed to PortalRegistry.unregister() must not be null");
        synchronized (this) {
            final boolean removed = registrations.removeIf(registration -> registration.owner() == owner
                    && registration.type().key().equals(key));
            if (removed) {
                refresh();
            }
            return removed;
        }
    }

    @Override
    public void unregisterAll(final Plugin owner) {
        Preconditions.checkArgument(owner != null, "The owner passed to PortalRegistry.unregisterAll() must not be null");
        synchronized (this) {
            if (registrations.removeIf(registration -> registration.owner() == owner)) {
                refresh();
            }
        }
    }

    @Override
    public Optional<PortalType> type(final Key key) {
        Preconditions.checkArgument(key != null, "The key passed to PortalRegistry.type() must not be null");
        return Optional.ofNullable(snapshot.byKey().get(key));
    }

    @Override
    public List<PortalType> types() {
        return snapshot.types();
    }

    @Override
    public Optional<PortalType> typeOf(final BlockData block) {
        Preconditions.checkArgument(block != null, "The block passed to PortalRegistry.typeOf() must not be null");
        return Optional.ofNullable(snapshot.typeOf(BlockState.of(block)));
    }

    @Override
    public PortalType.Builder builder(final Key key) {
        Preconditions.checkArgument(key != null, "The key passed to PortalRegistry.builder() must not be null");
        return new PortalTypeBuilder(key, registries.registry(RegistryKey.ITEM)::isTagged);
    }
}
