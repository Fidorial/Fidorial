package fr.fidorial.event.player;

import fr.fidorial.entity.Entity;
import fr.fidorial.entity.TeleportCause;
import fr.fidorial.event.Cancellable;
import fr.fidorial.math.Location;

/// Fired when a player is about to be teleported, by a plugin, a command or a portal, before the player
/// leaves where it stands.
///
/// Cancelled, the player stays where it is and the future of [Entity#teleport(Location, TeleportCause)]
/// completes with `false`. A listener may also send the player elsewhere with [#setTo(Location)],
/// another world included. A player moving by itself fires [PlayerMoveEvent] instead.
///
/// Fired on the thread of the player.
///
/// @since 0.1.0
public interface PlayerTeleportEvent extends PlayerEvent, Cancellable {

    /// {@return where the player stands}
    ///
    /// @since 0.1.0
    Location from();

    /// {@return where the player is about to land}
    ///
    /// @since 0.1.0
    Location to();

    /// Sends the player somewhere else, in any world.
    ///
    /// @param to where the player lands instead
    /// @since 0.1.0
    void setTo(Location to);

    /// {@return what teleports the player}
    ///
    /// @since 0.1.0
    TeleportCause cause();
}
