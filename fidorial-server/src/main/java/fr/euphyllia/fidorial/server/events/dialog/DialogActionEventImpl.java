package fr.euphyllia.fidorial.server.events.dialog;

import com.google.common.base.Preconditions;
import fr.fidorial.dialog.DialogResponse;
import fr.fidorial.entity.player.Player;
import fr.fidorial.event.dialog.DialogActionEvent;
import net.kyori.adventure.key.Key;

public record DialogActionEventImpl(Player player, Key id, DialogResponse response) implements DialogActionEvent {

    public DialogActionEventImpl {
        Preconditions.checkArgument(player != null, "The player of a player dialog action event must not be null");
        Preconditions.checkArgument(id != null, "The ID of a player dialog action event must not be null");
        Preconditions.checkArgument(response != null, "The response of a player dialog action event must not be null");
    }

    @Override
    public Key id() {
        return id;
    }

    @Override
    public DialogResponse response() {
        return response;
    }
}
