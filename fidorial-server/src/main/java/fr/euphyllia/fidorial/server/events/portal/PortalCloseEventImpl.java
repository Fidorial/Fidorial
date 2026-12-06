package fr.euphyllia.fidorial.server.events.portal;

import com.google.common.base.Preconditions;
import fr.fidorial.event.portal.PortalCloseEvent;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.world.World;
import fr.fidorial.world.portal.PortalType;
import org.jspecify.annotations.Nullable;

import java.util.List;

public final class PortalCloseEventImpl implements PortalCloseEvent {

    private final World world;
    private final PortalType type;
    private final List<BlockPosition> blocks;
    private final @Nullable BlockPosition cause;
    private boolean cancelled;

    public PortalCloseEventImpl(final World world, final PortalType type, final List<BlockPosition> blocks,
                                final @Nullable BlockPosition cause) {
        Preconditions.checkArgument(world != null, "The world of a portal close event must not be null");
        Preconditions.checkArgument(type != null, "The type of a portal close event must not be null");
        Preconditions.checkArgument(blocks != null, "The blocks of a portal close event must not be null");
        this.world = world;
        this.type = type;
        this.blocks = List.copyOf(blocks);
        this.cause = cause;
    }

    @Override
    public World world() {
        return world;
    }

    @Override
    public PortalType type() {
        return type;
    }

    @Override
    public List<BlockPosition> blocks() {
        return blocks;
    }

    @Override
    public @Nullable BlockPosition cause() {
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
