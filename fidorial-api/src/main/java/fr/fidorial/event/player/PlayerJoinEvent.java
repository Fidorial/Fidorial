package fr.fidorial.event.player;

import fr.fidorial.entity.player.Player;

/// Fired once a player has entered the world.
///
/// Also fired when a player comes back from [Player#enterConfigurationPhase()].
///
/// @param player the player who joined
/// @since 0.1.0
public record PlayerJoinEvent(Player player) implements PlayerEvent {
}
