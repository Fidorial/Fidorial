package fr.euphyllia.fidorial.server.inventory;

import com.google.common.base.Preconditions;
import fr.euphyllia.fidorial.server.entity.player.ServerPlayer;
import fr.fidorial.inventory.Container;
import fr.fidorial.inventory.CustomInventory;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.registry.data.MenuType;
import net.kyori.adventure.text.Component;

import java.util.ArrayList;
import java.util.List;

/**
 * The window of an inventory made by a plugin: its rows, then the player inventory. It belongs to
 * no block and stays open until closed.
 */
public final class CustomInventoryMenu extends ContainerMenu {

    private final ServerCustomInventory inventory;
    private final Component title;

    /**
     * @param title the title of the window
     */
    public CustomInventoryMenu(final ServerPlayer player, final int windowId, final ServerCustomInventory inventory,
                               final Component title) {
        super(player, windowId);
        Preconditions.checkArgument(inventory != null, "The window of %s needs the inventory it shows", player.name());
        Preconditions.checkArgument(title != null, "The window of %s needs a title", player.name());
        this.inventory = inventory;
        this.title = title;
    }

    @Override
    public TypedKey<MenuType> menuType() {
        return genericRows(inventory.rows());
    }

    @Override
    public Component title() {
        return title;
    }

    @Override
    public Container container() {
        return inventory;
    }

    @Override
    protected List<Slot> createSlots() {
        final List<Slot> slots = new ArrayList<>();
        for (int i = 0; i < inventory.rows() * CustomInventory.ROW_SIZE; i++) {
            slots.add(new Slot(inventory, i));
        }
        addPlayerInventory(slots);
        return slots;
    }

    @Override
    public void onOpened() {
        inventory.addViewer(player);
    }

    @Override
    protected void onClosed() {
        inventory.removeViewer(player);
    }
}
