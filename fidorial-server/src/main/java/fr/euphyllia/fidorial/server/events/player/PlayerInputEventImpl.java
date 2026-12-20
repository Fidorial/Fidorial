package fr.euphyllia.fidorial.server.events.player;

import fr.fidorial.entity.player.Player;
import fr.fidorial.entity.player.PlayerInput;
import fr.fidorial.event.player.PlayerInputEvent;

public record PlayerInputEventImpl(Player player, PlayerInput previous, PlayerInput input) implements PlayerInputEvent {

    public PlayerInputEventImpl {
    }

    @Override
    public PlayerInput previous() {
        return previous;
    }

    @Override
    public PlayerInput input() {
        return input;
    }
}
