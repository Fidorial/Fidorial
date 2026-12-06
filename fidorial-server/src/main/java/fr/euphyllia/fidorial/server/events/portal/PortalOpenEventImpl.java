package fr.euphyllia.fidorial.server.events.portal;

import com.google.common.base.Preconditions;
import fr.fidorial.entity.Entity;
import fr.fidorial.event.portal.PortalOpenEvent;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.world.World;
import fr.fidorial.world.portal.PortalFrame;
import fr.fidorial.world.portal.PortalType;
import org.jspecify.annotations.Nullable;

import java.util.List;

public final class PortalOpenEventImpl implements PortalOpenEvent {

    private final PortalFrame frame;
    private final List<BlockPosition> blocks;
    private final @Nullable Entity opener;
    private boolean cancelled;

    public PortalOpenEventImpl(final PortalFrame frame, final List<BlockPosition> blocks, final @Nullable Entity opener) {
        Preconditions.checkArgument(frame != null, "The frame of a portal open event must not be null");
        Preconditions.checkArgument(blocks != null, "The blocks of a portal open event must not be null");
        this.frame = frame;
        this.blocks = List.copyOf(blocks);
        this.opener = opener;
    }

    @Override
    public World world() {
        return frame.world();
    }

    @Override
    public PortalType type() {
        return frame.type();
    }

    @Override
    public PortalFrame frame() {
        return frame;
    }

    @Override
    public List<BlockPosition> blocks() {
        return blocks;
    }

    @Override
    public @Nullable Entity opener() {
        return opener;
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
