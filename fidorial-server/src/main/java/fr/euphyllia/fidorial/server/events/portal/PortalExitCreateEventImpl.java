package fr.euphyllia.fidorial.server.events.portal;

import com.google.common.base.Preconditions;
import fr.fidorial.entity.Entity;
import fr.fidorial.event.portal.PortalExitCreateEvent;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.world.World;
import fr.fidorial.world.portal.PortalFrame;
import fr.fidorial.world.portal.PortalType;
import org.jspecify.annotations.Nullable;

import java.util.List;

public final class PortalExitCreateEventImpl implements PortalExitCreateEvent {

    private final World world;
    private final PortalType type;
    private final @Nullable PortalFrame portal;
    private final List<BlockPosition> blocks;
    private final @Nullable Entity entity;
    private boolean cancelled;

    public PortalExitCreateEventImpl(final World world, final PortalType type, final @Nullable PortalFrame portal,
                                     final List<BlockPosition> blocks, final @Nullable Entity entity) {
        Preconditions.checkArgument(world != null, "The world of a portal exit create event must not be null");
        Preconditions.checkArgument(type != null, "The type of a portal exit create event must not be null");
        Preconditions.checkArgument(blocks != null, "The blocks of a portal exit create event must not be null");
        this.world = world;
        this.type = type;
        this.portal = portal;
        this.blocks = List.copyOf(blocks);
        this.entity = entity;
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
    public @Nullable PortalFrame portal() {
        return portal;
    }

    @Override
    public List<BlockPosition> blocks() {
        return blocks;
    }

    @Override
    public @Nullable Entity entity() {
        return entity;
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
