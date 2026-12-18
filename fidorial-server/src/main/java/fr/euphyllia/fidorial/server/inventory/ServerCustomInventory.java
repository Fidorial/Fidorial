package fr.euphyllia.fidorial.server.inventory;

import com.google.common.base.Preconditions;
import fr.euphyllia.fidorial.server.entity.player.ServerPlayer;
import fr.fidorial.entity.player.Player;
import fr.fidorial.inventory.CustomInventory;
import net.kyori.adventure.text.Component;

import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/**
 * An inventory made by a plugin, shown in {@link CustomInventoryMenu}s, to players of any region.
 */
public final class ServerCustomInventory extends SharedContainer implements CustomInventory {

    private final int rows;
    private final Component title;
    private final Set<ServerPlayer> viewers = ConcurrentHashMap.newKeySet();

    /**
     * @param rows  from {@code 1} to {@value CustomInventory#MAX_ROWS}
     * @param title the title of its windows
     */
    public ServerCustomInventory(final int rows, final Component title) {
        super(checkRows(rows) * ROW_SIZE);
        Preconditions.checkArgument(title != null, "The title of an inventory must not be null");
        this.rows = rows;
        this.title = title;
    }

    private static int checkRows(final int rows) {
        Preconditions.checkArgument(rows >= 1 && rows <= MAX_ROWS, "An inventory has from 1 to %s rows, not %s", MAX_ROWS, rows);
        return rows;
    }

    @Override
    public int rows() {
        return rows;
    }

    @Override
    public Component title() {
        return title;
    }

    @Override
    public Collection<? extends Player> viewers() {
        return List.copyOf(viewers);
    }

    void addViewer(final ServerPlayer player) {
        viewers.add(player);
    }

    void removeViewer(final ServerPlayer player) {
        viewers.remove(player);
    }

    @Override
    public String toString() {
        return "ServerCustomInventory[rows=" + rows + ", viewers=" + viewers.size() + "]";
    }
}
