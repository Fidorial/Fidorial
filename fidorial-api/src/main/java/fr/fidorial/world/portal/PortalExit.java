package fr.fidorial.world.portal;

import fr.fidorial.math.Location;
import org.jspecify.annotations.Nullable;

/**
 * Where an entity going through a portal comes out, as its {@link PortalType} worked it out.
 *
 * @see PortalType#exit
 * @since 0.1.0
 */
public interface PortalExit {

    /**
     * {@return the portal the entity comes out of}, {@code null} when it comes out of none
     *
     * @since 0.1.0
     */
    @Nullable PortalFrame portal();

    /**
     * {@return where the entity comes out}, from where it stands as it leaves: the exit may keep or
     * turn the way it looks
     *
     * @param origin where the entity stands, in the world it leaves
     * @since 0.1.0
     */
    Location arrival(Location origin);
}
