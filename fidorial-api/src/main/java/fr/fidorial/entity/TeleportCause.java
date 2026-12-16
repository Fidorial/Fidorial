package fr.fidorial.entity;

import fr.fidorial.event.player.PlayerTeleportEvent;
import fr.fidorial.math.Location;

/**
 * What teleports an entity, told to the plugins by {@link PlayerTeleportEvent}.
 *
 * @since 0.1.0
 */
public enum TeleportCause {

    /**
     * A plugin, through {@link Entity#teleport(Location)}.
     *
     * @since 0.1.0
     */
    PLUGIN,

    /**
     * A command, such as {@code /tp}.
     *
     * @since 0.1.0
     */
    COMMAND,

    /**
     * A portal the entity went through.
     *
     * @since 0.1.0
     */
    PORTAL
}
