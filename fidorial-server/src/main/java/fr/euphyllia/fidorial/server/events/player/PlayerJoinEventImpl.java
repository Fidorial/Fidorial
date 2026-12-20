package fr.euphyllia.fidorial.server.events.player;

import fr.fidorial.entity.player.Player;
import fr.fidorial.event.player.PlayerJoinEvent;

public record PlayerJoinEventImpl(Player player) implements PlayerJoinEvent {
}
