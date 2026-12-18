package fr.euphyllia.fidorial.server.inventory;

import com.google.common.base.Preconditions;
import fr.euphyllia.fidorial.server.FidorialServer;
import fr.euphyllia.fidorial.server.entity.player.ServerPlayer;
import fr.euphyllia.fidorial.server.world.ServerWorld;
import fr.fidorial.inventory.Container;
import fr.fidorial.inventory.EnderChestInventory;
import fr.fidorial.item.ItemStack;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.registry.data.MenuType;
import fr.fidorial.registry.keys.BlockTypeKeys;
import fr.fidorial.registry.keys.SoundEventKeys;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.logger.slf4j.ComponentLogger;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

/**
 * The window of an ender chest: the rows of the player's own ender chest they see, from one to six,
 * opened on a block whose lid opens while anyone looks inside; or the rows of the ender chest of
 * any player its owner sees, opened by a plugin on no block.
 *
 * <p>The rows beyond are not in the window. When the configuration says so, they are emptied as the
 * player opens their own, what they held being logged; otherwise they keep it out of reach.</p>
 *
 * @see EnderChestRows
 */
public final class EnderChestMenu extends ContainerMenu {

    private static final ComponentLogger LOGGER = ComponentLogger.logger(EnderChestMenu.class);

    private final @Nullable ServerWorld world;
    private final List<BlockPosition> block;
    private final EnderChestInventory enderChest;
    private final int rows;
    private final HiddenRows hiddenRows;

    /**
     * @param world      the world of the ender chest block, {@code null} for a window on no block
     * @param position   where the ender chest block is, {@code null} for a window on no block
     * @param enderChest the ender chest shown, the player's own on a block
     * @param rows       the rows of the ender chest shown, from {@code 1} to {@value EnderChestInventory#MAX_ROWS}
     * @param hiddenRows what becomes of the rows beyond
     */
    public EnderChestMenu(final ServerPlayer player, final int windowId, final @Nullable ServerWorld world,
                          final @Nullable BlockPosition position, final EnderChestInventory enderChest, final int rows,
                          final HiddenRows hiddenRows) {
        super(player, windowId, position, BlockTypeKeys.ENDER_CHEST);
        Preconditions.checkArgument((world == null) == (position == null),
                "The window of an ender chest is opened on a block of a world, or on none");
        Preconditions.checkArgument(enderChest != null, "The window of an ender chest needs the ender chest it shows");
        Preconditions.checkArgument(rows >= 1 && rows <= EnderChestInventory.MAX_ROWS,
                "The window of an ender chest shows from 1 to %s rows, not %s", EnderChestInventory.MAX_ROWS, rows);
        Preconditions.checkArgument(hiddenRows != null,
                "The window of the ender chest of %s needs to know what becomes of the rows it does not show", player.name());
        this.world = world;
        this.block = position == null ? List.of() : List.of(position);
        this.enderChest = enderChest;
        this.rows = rows;
        this.hiddenRows = hiddenRows;
    }

    /**
     * {@return the window of the ender chest at {@code position}, showing the rows the player sees,
     * the rows beyond following the server configuration}
     */
    public static EnderChestMenu of(final ServerPlayer player, final ServerWorld world, final BlockPosition position) {
        return new EnderChestMenu(player, player.allocateWindowId(), world, position, player.enderChest(),
                player.enderChestRows(), player.connection().server().config().enderChest().hiddenRows());
    }

    /**
     * {@return the window a plugin opens on {@code enderChest} for {@code player}, on no block: the
     * rows its owner sees, the default rows of the server when they are not online; the rows beyond
     * are left as they are}
     */
    public static EnderChestMenu of(final ServerPlayer player, final EnderChestInventory enderChest) {
        final FidorialServer server = player.connection().server();
        int rows = server.config().enderChest().defaultRows();
        for (final ServerPlayer owner : server.players().online()) {
            if (owner.enderChest() == enderChest) {
                rows = owner.enderChestRows();
                break;
            }
        }
        return new EnderChestMenu(player, player.allocateWindowId(), null, null, enderChest, rows, HiddenRows.KEEP);
    }

    /**
     * {@return the rows of the ender chest the window shows}
     */
    public int rows() {
        return rows;
    }

    @Override
    public Container container() {
        return enderChest;
    }

    @Override
    protected List<Slot> createSlots() {
        final List<Slot> slots = new ArrayList<>();
        for (int i = 0; i < rows * EnderChestInventory.ROW_SIZE; i++) {
            slots.add(new Slot(enderChest, i));
        }
        addPlayerInventory(slots);
        return slots;
    }

    @Override
    public TypedKey<MenuType> menuType() {
        return genericRows(rows);
    }

    @Override
    public Component title() {
        return Component.translatable("container.enderchest");
    }

    @Override
    public void onOpened() {
        if (hiddenRows == HiddenRows.CLEAR) {
            final List<ItemStack> cleared = EnderChestRows.clearHidden(enderChest, rows);
            if (!cleared.isEmpty()) {
                LOGGER.info("Cleared the rows {} sees no more in their ender chest, beyond row {}: {}",
                        player.name(), rows, HiddenRows.describe(cleared));
            }
        }
        if (world != null) {
            BlockLid.open(server(), world, block, SoundEventKeys.BLOCK_ENDER_CHEST_OPEN);
        }
    }

    @Override
    protected void onClosed() {
        if (world != null) {
            BlockLid.close(server(), world, block, SoundEventKeys.BLOCK_ENDER_CHEST_CLOSE);
        }
    }

    private FidorialServer server() {
        return player.connection().server();
    }
}
