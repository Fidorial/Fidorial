package fr.euphyllia.fidorial.server.events.chat;

import fr.fidorial.entity.player.Player;
import fr.fidorial.event.chat.ChatEvent;
import net.kyori.adventure.text.Component;

public class ChatEventImpl implements ChatEvent {

    private final Player player;

    private Component message;

    private boolean cancelled;

    public ChatEventImpl(final Player player, final Component message) {
        this.player = player;
        this.message = message;
    }

    @Override
    public Player player() {
        return player;
    }

    @Override
    public Component message() {
        return message;
    }

    @Override
    public void setMessage(final Component message) {
        this.message = message;
    }

    @Override
    public boolean isCancelled() {
        return cancelled;
    }

    @Override
    public void setCancelled(final boolean cancelled) {
        this.cancelled = cancelled;
    }
}
