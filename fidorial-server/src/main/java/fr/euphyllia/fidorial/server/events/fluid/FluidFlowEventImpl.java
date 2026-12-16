package fr.euphyllia.fidorial.server.events.fluid;

import com.google.common.base.Preconditions;
import fr.fidorial.event.fluid.FluidFlowEvent;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.world.BlockFace;
import fr.fidorial.world.World;
import fr.fidorial.world.fluid.FluidState;

public final class FluidFlowEventImpl implements FluidFlowEvent {

    private final World world;
    private final BlockPosition to;
    private final BlockFace direction;
    private final FluidState fluid;
    private boolean cancelled;

    /**
     * @param world     the world of the fluid
     * @param to        the block the fluid flows into
     * @param direction the way it flows, down or sideways
     * @param fluid     the fluid about to be put into {@code to}
     */
    public FluidFlowEventImpl(final World world, final BlockPosition to, final BlockFace direction, final FluidState fluid) {
        Preconditions.checkArgument(world != null, "The world of a fluid flow event must not be null");
        Preconditions.checkArgument(to != null, "The block of a fluid flow event must not be null");
        Preconditions.checkArgument(direction != null && direction != BlockFace.UP,
                "A fluid flows down or sideways, not %s", direction);
        Preconditions.checkArgument(fluid != null, "The fluid of a fluid flow event must not be null");
        this.world = world;
        this.to = to;
        this.direction = direction;
        this.fluid = fluid;
    }

    @Override
    public World world() {
        return world;
    }

    @Override
    public BlockPosition from() {
        return to.relative(direction.opposite());
    }

    @Override
    public BlockPosition to() {
        return to;
    }

    @Override
    public BlockFace direction() {
        return direction;
    }

    @Override
    public FluidState fluid() {
        return fluid;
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
