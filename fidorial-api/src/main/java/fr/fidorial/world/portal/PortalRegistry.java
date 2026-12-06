package fr.fidorial.world.portal;

import fr.fidorial.plugin.Plugin;
import fr.fidorial.registry.GameRegistries;
import fr.fidorial.world.block.BlockData;
import net.kyori.adventure.key.Key;

import java.util.List;
import java.util.Optional;

/**
 * The kinds of portals in effect.
 *
 * <p>The server registers its own first. A plugin registers more, put together with a
 * {@link #builder(Key) builder} or implemented by itself, or puts its own in place of one: whatever
 * it registers is in effect until it is disabled, or until it takes it back with
 * {@link #unregisterAll(Plugin)}. The latest registration of a key wins, and
 * the previous one is in effect again once the latest is taken back.</p>
 *
 * @see GameRegistries#portals()
 * @since 0.1.0
 */
public interface PortalRegistry {

    /**
     * Registers a type, in place of the one in effect under its key.
     *
     * @param type  the type
     * @param owner the owner of the registration, usually the {@link Plugin} instance; it is
     *              released by {@link #unregisterAll(Plugin)}
     * @since 0.1.0
     */
    void register(PortalType type, Plugin owner);

    /**
     * Takes back the types an owner registered under a key.
     *
     * @param key   the key of the type
     * @param owner the owner given when registering
     * @return {@code true} if at least one type was taken back
     * @since 0.1.0
     */
    boolean unregister(Key key, Plugin owner);

    /**
     * Takes back every type an owner registered.
     *
     * @param owner the owner given when registering
     * @since 0.1.0
     */
    void unregisterAll(Plugin owner);

    /**
     * {@return the type in effect under a key}
     *
     * @param key the key of the type
     * @since 0.1.0
     */
    Optional<PortalType> type(Key key);

    /**
     * {@return the types in effect}, the latest registered first
     *
     * <p>The list cannot be modified, and does not follow later registrations.</p>
     *
     * @since 0.1.0
     */
    List<PortalType> types();

    /**
     * {@return the type a block is a portal block of}: the first of {@link #types()} it belongs to
     *
     * @param block the block
     * @since 0.1.0
     */
    Optional<PortalType> typeOf(BlockData block);

    /**
     * {@return a builder of a type}, to {@linkplain #register register} once built
     *
     * @param key the key of the type
     * @since 0.1.0
     */
    PortalType.Builder builder(Key key);
}
