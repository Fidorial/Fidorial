package fr.fidorial.event.player;

import fr.fidorial.entity.RespawnPoint;
import fr.fidorial.entity.player.Player;
import fr.fidorial.math.Location;
import org.jetbrains.annotations.Contract;

/// Fired when a dead player clicks respawn, before they are placed back in the world.
///
/// @since 0.1.0
public interface PlayerRespawnEvent extends PlayerEvent {

    /// @return the position the player is about to respawn at
    @Contract(pure = true)
    Location location();

    /// @return what triggered this respawn
    /// @since 0.1.0
    Cause cause();

    /// @return `true` when the position comes from the player's
    /// [respawn point][Player#respawnPoint()], `false` when it is the world spawn
    /// @since 0.1.0
    boolean usedRespawnPoint();

    /// @param location the position to respawn at instead, in the same world
    void setRespawnLocation(Location location);

    /// @param point the point to respawn at instead
    /// @since 0.1.0
    void setRespawnLocation(RespawnPoint point);

    /// What made the player respawn.
    ///
    /// @since 0.1.0
    public enum Cause {
        /// The player clicked the button on the death screen.
        DEATH_SCREEN,
        /// A plugin called [Player#respawn()], or an operator ran `/respawn`.
        API
    }
}
