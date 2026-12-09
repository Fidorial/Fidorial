package fr.euphyllia.fidorial.server.inventory;

import com.google.common.base.Preconditions;
import fr.euphyllia.fidorial.server.entity.player.ServerPlayer;
import fr.euphyllia.fidorial.server.world.ServerWorld;
import fr.euphyllia.fidorial.server.world.block.dispenser.DispenserBlock;
import fr.fidorial.inventory.Container;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.registry.data.MenuType;
import fr.fidorial.registry.keys.MenuTypeKeys;
import net.kyori.adventure.text.Component;

import java.util.ArrayList;
import java.util.List;

/**
 * The window of a dispenser or a dropper: its nine slots in a 3×3 grid, then the player inventory.
 *
 * <p>The slots are read from and written to the block entity of the block, which players looking
 * into it share, and which the block keeps emptying while the window is open.</p>
 */
public final class DispenserMenu extends ContainerMenu {

    private final BlockDispenserInventory dispenser;
    private final Component title;

    /**
     * @param block     the dispenser or the dropper at {@code position}
     * @param dispenser the slots of that block
     */
    public DispenserMenu(final ServerPlayer player, final int windowId, final ServerWorld world, final BlockPosition position,
                         final DispenserBlock block, final BlockDispenserInventory dispenser) {
        super(player, windowId, position, block.key());
        Preconditions.checkArgument(dispenser != null, "The window of the %s at %s needs its slots", block.key(), position);
        Preconditions.checkArgument(dispenser.world() == world && dispenser.position().equals(position),
                "The window of the %s at %s shows the slots of another block, at %s", block.key(), position, dispenser.position());
        Preconditions.checkArgument(dispenser.isDropper() == block.isDropper(),
                "The window of the %s at %s shows the slots of another kind of block", block.key(), position);
        this.dispenser = dispenser;
        this.title = dispenser.customName().orElseGet(() -> Component.translatable(block.titleKey()));
    }

    /**
     * {@return the window of the dispenser or the dropper at {@code position}}
     */
    public static DispenserMenu of(final ServerPlayer player, final ServerWorld world, final BlockPosition position,
                                   final DispenserBlock block) {
        return new DispenserMenu(player, player.allocateWindowId(), world, position, block,
                block.inventory(world, position));
    }

    @Override
    public Container container() {
        return dispenser;
    }

    @Override
    protected List<Slot> createSlots() {
        final List<Slot> slots = new ArrayList<>();
        for (int i = 0; i < dispenser.size(); i++) {
            slots.add(new Slot(dispenser, i));
        }
        addPlayerInventory(slots);
        return slots;
    }

    @Override
    public TypedKey<MenuType> menuType() {
        return MenuTypeKeys.GENERIC_3X3;
    }

    @Override
    public Component title() {
        return title;
    }
}
