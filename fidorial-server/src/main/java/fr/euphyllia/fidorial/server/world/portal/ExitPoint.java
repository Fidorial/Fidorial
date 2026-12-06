package fr.euphyllia.fidorial.server.world.portal;

import fr.fidorial.math.Location;
import fr.fidorial.world.portal.PortalExit;
import fr.fidorial.world.portal.PortalFrame;
import org.jspecify.annotations.Nullable;

import java.util.function.Function;

/**
 * An exit worked out by a type put together with the builder.
 *
 * @param portal  the portal the traveller comes out of, {@code null} for none
 * @param arrival where it comes out, from where it stands
 */
record ExitPoint(@Nullable PortalFrame portal, Function<Location, Location> arrival) implements PortalExit {

    @Override
    public Location arrival(final Location origin) {
        return arrival.apply(origin);
    }
}
