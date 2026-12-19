package fr.fidorial.event.player;

import fr.fidorial.entity.player.Player;

/**
 * Fired when a player leaves the world.
 *
 * <p>Also fired when a player enters the configuration phase through
 * {@link Player#enterConfigurationPhase()}.</p>
 *
 * <p>Fired on the thread of the player, while they are still in their world and among the players
 * online: a listener may still change them, before what they carry is saved.</p>
 *
 * @param player the player who left
 * @since 0.1.0
 */
public record PlayerQuitEvent(Player player) implements PlayerEvent {
}
