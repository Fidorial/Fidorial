package fr.euphyllia.fidorial.server.registry.keys;

import fr.euphyllia.fidorial.server.registry.ServerRegistryKey;
import fr.euphyllia.fidorial.server.registry.data.TicketType;
import fr.fidorial.annotation.MinecraftData;
import fr.fidorial.registry.TypedKey;
import java.util.List;
import java.util.stream.Stream;
import net.kyori.adventure.key.KeyPattern;

/**
 * Typed keys for entries in the {@code minecraft:ticket_type} registry.
 */
@MinecraftData
public final class TicketTypeKeys {
    /**
     * Key for {@code minecraft:dragon}.
     */
    public static final TypedKey<TicketType> DRAGON = create("dragon");

    /**
     * Key for {@code minecraft:ender_pearl}.
     */
    public static final TypedKey<TicketType> ENDER_PEARL = create("ender_pearl");

    /**
     * Key for {@code minecraft:forced}.
     */
    public static final TypedKey<TicketType> FORCED = create("forced");

    /**
     * Key for {@code minecraft:player_loading}.
     */
    public static final TypedKey<TicketType> PLAYER_LOADING = create("player_loading");

    /**
     * Key for {@code minecraft:player_simulation}.
     */
    public static final TypedKey<TicketType> PLAYER_SIMULATION = create("player_simulation");

    /**
     * Key for {@code minecraft:player_spawn}.
     */
    public static final TypedKey<TicketType> PLAYER_SPAWN = create("player_spawn");

    /**
     * Key for {@code minecraft:portal}.
     */
    public static final TypedKey<TicketType> PORTAL = create("portal");

    /**
     * Key for {@code minecraft:spawn_search}.
     */
    public static final TypedKey<TicketType> SPAWN_SEARCH = create("spawn_search");

    /**
     * Key for {@code minecraft:unknown}.
     */
    public static final TypedKey<TicketType> UNKNOWN = create("unknown");

    private static final List<TypedKey<TicketType>> VALUES = List.of(
        DRAGON,
        ENDER_PEARL,
        FORCED,
        PLAYER_LOADING,
        PLAYER_SIMULATION,
        PLAYER_SPAWN,
        PORTAL,
        SPAWN_SEARCH,
        UNKNOWN
    );

    private TicketTypeKeys() {
        throw new UnsupportedOperationException("TicketTypeKeys cannot be instantiated.");
    }

    private static TypedKey<TicketType> create(@KeyPattern final String value) {
        return TypedKey.withRegistry(ServerRegistryKey.TICKET_TYPE, value);
    }

    /**
     * Returns a stream containing all keys declared by this class.
     *
     * @return a stream of registry keys
     */
    public static Stream<TypedKey<TicketType>> values() {
        return VALUES.stream();
    }
}
