package fr.euphyllia.fidorial.server.events.portal;

import com.google.common.base.Preconditions;
import fr.fidorial.entity.Entity;
import fr.fidorial.event.portal.PortalFrameFillEvent;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.world.World;
import fr.fidorial.world.portal.PortalType;
import org.jspecify.annotations.Nullable;

public final class PortalFrameFillEventImpl implements PortalFrameFillEvent {

    private final World world;
    private final PortalType type;
    private final BlockPosition position;
    private final @Nullable Entity entity;
    private boolean cancelled;

    public PortalFrameFillEventImpl(final World world, final PortalType type, final BlockPosition position,
                                    final @Nullable Entity entity) {
        Preconditions.checkArgument(world != null, "The world of a portal frame fill event must not be null");
        Preconditions.checkArgument(type != null, "The type of a portal frame fill event must not be null");
        Preconditions.checkArgument(position != null, "The block of a portal frame fill event must not be null");
        this.world = world;
        this.type = type;
        this.position = position;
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
    public BlockPosition position() {
        return position;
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
