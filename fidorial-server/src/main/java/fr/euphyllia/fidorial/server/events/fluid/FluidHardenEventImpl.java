package fr.euphyllia.fidorial.server.events.fluid;

import com.google.common.base.Preconditions;
import fr.fidorial.event.fluid.FluidHardenEvent;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.world.World;
import fr.fidorial.world.block.BlockData;
import fr.fidorial.world.fluid.FluidState;

public final class FluidHardenEventImpl implements FluidHardenEvent {

    private final World world;
    private final BlockPosition position;
    private final FluidState fluid;
    private BlockData block;
    private boolean cancelled;

    /**
     * @param world    the world of the fluid
     * @param position the block of fluid hardening
     * @param fluid    the fluid hardening, as it stands in the block
     * @param block    the block it hardens into
     */
    public FluidHardenEventImpl(final World world, final BlockPosition position, final FluidState fluid, final BlockData block) {
        Preconditions.checkArgument(world != null, "The world of a fluid harden event must not be null");
        Preconditions.checkArgument(position != null, "The block of a fluid harden event must not be null");
        Preconditions.checkArgument(fluid != null, "The fluid of a fluid harden event must not be null");
        this.world = world;
        this.position = position;
        this.fluid = fluid;
        setBlock(block);
    }

    @Override
    public World world() {
        return world;
    }

    @Override
    public BlockPosition position() {
        return position;
    }

    @Override
    public FluidState fluid() {
        return fluid;
    }

    @Override
    public BlockData block() {
        return block;
    }

    @Override
    public void setBlock(final BlockData block) {
        Preconditions.checkArgument(block != null, "The block a fluid hardens into must not be null");
        this.block = block;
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
