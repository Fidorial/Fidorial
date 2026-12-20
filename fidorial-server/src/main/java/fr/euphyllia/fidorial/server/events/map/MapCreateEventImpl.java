package fr.euphyllia.fidorial.server.events.map;

import fr.fidorial.entity.player.Player;
import fr.fidorial.event.map.MapCreateEvent;
import fr.fidorial.map.MapScale;
import fr.fidorial.world.World;

public final class MapCreateEventImpl implements MapCreateEvent {

    private final Player player;

    private final World world;

    private int centerX;

    private int centerZ;

    private MapScale scale;

    private boolean cancelled;

    public MapCreateEventImpl(final Player player, final World world, final int centerX, final int centerZ,
                              final MapScale scale) {
        this.player = player;
        this.world = world;
        this.centerX = centerX;
        this.centerZ = centerZ;
        this.scale = scale;
    }

    @Override
    public Player player() {
        return player;
    }

    @Override
    public World world() {
        return world;
    }

    @Override
    public int centerX() {
        return centerX;
    }

    @Override
    public int centerZ() {
        return centerZ;
    }

    @Override
    public void center(final int x, final int z) {
        this.centerX = x;
        this.centerZ = z;
    }

    @Override
    public MapScale scale() {
        return scale;
    }

    @Override
    public void scale(final MapScale scale) {
        this.scale = scale;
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
