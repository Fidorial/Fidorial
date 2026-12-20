package fr.euphyllia.fidorial.server.events.player;

import fr.fidorial.entity.player.Player;
import fr.fidorial.event.player.PlayerQuitEvent;

public record PlayerQuitEventImpl(Player player) implements PlayerQuitEvent {
}
