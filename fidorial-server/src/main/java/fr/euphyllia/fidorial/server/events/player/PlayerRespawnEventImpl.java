package fr.euphyllia.fidorial.server.events.player;

import fr.fidorial.entity.RespawnPoint;
import fr.fidorial.entity.player.Player;
import fr.fidorial.event.player.PlayerRespawnEvent;
import fr.fidorial.math.Location;
import org.jetbrains.annotations.Contract;

public final class PlayerRespawnEventImpl implements PlayerRespawnEvent {

    private final Player player;

    private final Cause cause;

    private final boolean usedRespawnPoint;

    private Location location;

    public PlayerRespawnEventImpl(
            final Player player,
            final Location location,
            final Cause cause,
            final boolean usedRespawnPoint) {
        this.player = player;
        this.location = location;
        this.cause = cause;
        this.usedRespawnPoint = usedRespawnPoint;
    }

    @Contract(pure = true)
    @Override
    public Player player() {
        return player;
    }

    @Override
    @Contract(pure = true)
    public Location location() {
        return location;
    }

    @Override
    public Cause cause() {
        return cause;
    }

    @Override
    public boolean usedRespawnPoint() {
        return usedRespawnPoint;
    }

    @Override
    public void setRespawnLocation(final Location location) {
        this.location = location;
    }

    @Override
    public void setRespawnLocation(final RespawnPoint point) {
        this.location = point.position().toLocation(point.world());
    }
}
