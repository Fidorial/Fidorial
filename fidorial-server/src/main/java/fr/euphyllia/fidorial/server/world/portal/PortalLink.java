package fr.euphyllia.fidorial.server.world.portal;

import fr.fidorial.world.World;
import net.kyori.adventure.key.Key;
import org.jspecify.annotations.Nullable;

import java.util.Set;
import java.util.function.Predicate;

/**
 * Where a portal leads from some worlds: {@link fr.fidorial.world.portal.PortalType.Builder#link}.
 *
 * <p>The first link whose {@code from} holds the world of the portal applies; a link without
 * {@code from} applies to any world. It leads {@code to} a world, or with {@code respawn} to the world
 * of the respawn point of a player, the world players respawn in for anything else, as long as it is
 * {@code allowed} from the world left. With {@code credits}, the credits roll for a player taking it
 * the first time. Its {@code exit} replaces the one of the type.</p>
 *
 * @param from    the worlds it leads from, empty for any
 * @param to      the world it leads to, {@code null} with {@code respawn}
 * @param respawn whether it leads where the traveller respawns
 * @param allowed whether it may be taken from a world, {@code null} for always
 * @param credits whether the credits roll on the way
 * @param exit    where a traveller comes out, {@code null} for the exit of the type
 */
record PortalLink(Set<Key> from, @Nullable Key to, boolean respawn, @Nullable Predicate<World> allowed, boolean credits,
                  @Nullable ExitRule exit) {

    PortalLink {
        from = Set.copyOf(from);
    }

    /**
     * {@return {@code true} if the link applies to a portal standing in a world}
     */
    boolean appliesFrom(final Key world) {
        return from.isEmpty() || from.contains(world);
    }
}
