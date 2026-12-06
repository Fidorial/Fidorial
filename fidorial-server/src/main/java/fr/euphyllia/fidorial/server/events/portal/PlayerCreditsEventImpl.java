package fr.euphyllia.fidorial.server.events.portal;

import fr.fidorial.entity.player.Player;
import fr.fidorial.event.portal.PlayerCreditsEvent;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.world.World;
import fr.fidorial.world.portal.PortalType;

public final class PlayerCreditsEventImpl extends AbstractEntityPortalEvent implements PlayerCreditsEvent {

    private final Player player;
    private boolean cancelled;

    public PlayerCreditsEventImpl(final World world, final Player player, final BlockPosition position, final PortalType type) {
        super(world, player, position, type);
        this.player = player;
    }

    @Override
    public Player player() {
        return player;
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
