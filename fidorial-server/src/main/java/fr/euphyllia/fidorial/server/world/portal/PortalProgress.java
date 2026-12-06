package fr.euphyllia.fidorial.server.world.portal;

import fr.fidorial.math.BlockPosition;
import fr.fidorial.world.portal.PortalType;

/**
 * What the built-in engine follows of an entity going through a portal: the portal block it went in
 * through, the time it spent there, and whether it is on its way to the other side, or watching the
 * credits. Only touched by the thread owning the entity.
 *
 * <p>Entities {@linkplain fr.euphyllia.fidorial.server.entity.AbstractEntity#portalProgress() hold}
 * it for the engine; only the engine creates and changes it.</p>
 */
public final class PortalProgress {

    /**
     * The portal block the entity stands in, or last stood in.
     */
    BlockPosition entry;

    /**
     * The type of the portal. Stepping into a portal of another type starts over.
     */
    PortalType type;

    /**
     * How many game ticks the entity spent in the portal, counting down once it stepped out.
     */
    int portalTime;

    /**
     * Whether the entity was found standing in a portal block since the last tick of its portals.
     */
    boolean insideThisTick;

    /**
     * Whether the entity stood in the portal on the last tick of its portals: its stepping out is
     * told once.
     */
    boolean inside;

    /**
     * Whether the entity is on its way to the other side: its exit is being worked out.
     */
    boolean travelling;

    /**
     * Whether the credits roll for the player: they go through {@link #entry} once they are closed.
     */
    boolean credits;

    PortalProgress(final BlockPosition entry, final PortalType type) {
        this.entry = entry;
        this.type = type;
    }
}
