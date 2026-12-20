package fr.euphyllia.fidorial.server.events.player;

import fr.fidorial.entity.player.Player;
import fr.fidorial.event.player.PlayerPostEffectsModifyEvent;
import net.kyori.adventure.key.Key;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.Unmodifiable;

import java.util.List;

public final class PlayerPostEffectsModifyEventImpl implements PlayerPostEffectsModifyEvent {

    private final Player player;

    private final List<Key> currentPostEffects;

    private final List<Key> newPostEffects;

    private final Cause cause;

    private boolean cancelled;

    @ApiStatus.Internal
    public PlayerPostEffectsModifyEventImpl(final Player player, final Cause cause, final List<Key> currentPostEffects, final List<Key> newPostEffects) {
        this.player = player;
        this.cause = cause;
        this.currentPostEffects = List.copyOf(currentPostEffects);
        this.newPostEffects = List.copyOf(newPostEffects);
    }

    @Override
    public Player player() {
        return this.player;
    }

    @Override
    @Unmodifiable
    public List<Key> newPostEffects() {
        return this.newPostEffects;
    }

    @Override
    @Unmodifiable
    public List<Key> currentPostEffects() {
        return this.currentPostEffects;
    }

    @Override
    public Cause cause() {
        return cause;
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
