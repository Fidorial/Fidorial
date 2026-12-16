package fr.euphyllia.fidorial.server.events.player;

import com.google.common.base.Preconditions;
import fr.fidorial.entity.TeleportCause;
import fr.fidorial.entity.player.Player;
import fr.fidorial.event.player.PlayerTeleportEvent;
import fr.fidorial.math.Location;

public final class PlayerTeleportEventImpl implements PlayerTeleportEvent {

    private final Player player;
    private final Location from;
    private final TeleportCause cause;
    private Location to;
    private boolean cancelled;

    /**
     * @param player the player teleported
     * @param from   where the player stands
     * @param to     where the player is about to land
     * @param cause  what teleports the player
     */
    public PlayerTeleportEventImpl(final Player player, final Location from, final Location to, final TeleportCause cause) {
        Preconditions.checkArgument(player != null, "The player of a teleport event must not be null");
        Preconditions.checkArgument(from != null, "The origin of a teleport event must not be null");
        Preconditions.checkArgument(cause != null, "The cause of a teleport event must not be null");
        this.player = player;
        this.from = from;
        this.cause = cause;
        setTo(to);
    }

    @Override
    public Player player() {
        return player;
    }

    @Override
    public Location from() {
        return from;
    }

    @Override
    public Location to() {
        return to;
    }

    @Override
    public void setTo(final Location to) {
        Preconditions.checkArgument(to != null, "The destination of a teleport event must not be null");
        Preconditions.checkArgument(to.world() != null, "The destination of a teleport event must be in a world");
        this.to = to;
    }

    @Override
    public TeleportCause cause() {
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
