package fr.euphyllia.fidorial.server.inventory;

import fr.euphyllia.fidorial.server.world.ServerWorld;
import fr.euphyllia.fidorial.server.world.block.dispenser.DispenserBlock;
import fr.fidorial.inventory.DispenserInventory;
import fr.fidorial.math.BlockPosition;

/**
 * The {@value #SIZE} slots of a dispenser or a dropper, kept in its block entity as
 * {@link BlockEntityInventory} tells.
 */
public final class BlockDispenserInventory extends BlockEntityInventory implements DispenserInventory {

    private final boolean dropper;

    /**
     * @param dropper {@code true} for the slots of a dropper, {@code false} for those of a dispenser
     */
    public BlockDispenserInventory(final ServerWorld world, final BlockPosition position, final boolean dropper) {
        super(world, position, dropper ? "dropper" : "dispenser", SIZE, SIZE);
        this.dropper = dropper;
    }

    @Override
    public boolean isDropper() {
        return dropper;
    }

    @Override
    protected void contentsChanged() {
        DispenserBlock.contentsChanged(world(), position());
    }
}
