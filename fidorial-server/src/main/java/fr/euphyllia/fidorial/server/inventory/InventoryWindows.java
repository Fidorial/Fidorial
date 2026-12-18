package fr.euphyllia.fidorial.server.inventory;

import fr.euphyllia.fidorial.server.entity.player.ServerPlayer;
import fr.euphyllia.fidorial.server.world.ServerWorld;
import fr.euphyllia.fidorial.server.world.block.chest.ChestBlock;
import fr.euphyllia.fidorial.server.world.block.chest.ChestBlocks;
import fr.fidorial.inventory.ChestInventory;
import fr.fidorial.inventory.Container;
import fr.fidorial.math.BlockPosition;
import net.kyori.adventure.text.Component;
import org.jspecify.annotations.Nullable;

import java.util.List;

/**
 * The windows a plugin opens on an inventory, through {@code Player#openInventory}: the window
 * each kind of inventory already has.
 */
public final class InventoryWindows {

    private InventoryWindows() {
        throw new UnsupportedOperationException("InventoryWindows cannot be instantiated.");
    }

    /**
     * {@return the window showing {@code inventory} to {@code viewer}, not opened yet}
     *
     * <ul>
     *     <li>an inventory of a plugin: its rows;</li>
     *     <li>an ender chest: {@linkplain EnderChestMenu#of(ServerPlayer, fr.fidorial.inventory.EnderChestInventory)
     *     the rows its owner sees}, on no block;</li>
     *     <li>the slots of a chest, a large chest, a barrel, a hopper, a dispenser or a dropper: the
     *     window of the block.</li>
     * </ul>
     *
     * <p>All but the first are {@linkplain ContainerMenu#fromAfar opened from afar}.</p>
     *
     * @param title the title of the window, {@code null} for the usual one
     * @throws IllegalArgumentException if no window shows such an inventory, or the block it
     *                                  belongs to is gone or not loaded
     */
    public static ContainerMenu of(final ServerPlayer viewer, final Container inventory, final @Nullable Component title) {
        if (inventory instanceof final ServerCustomInventory custom) {
            return new CustomInventoryMenu(viewer, viewer.allocateWindowId(), custom, title == null ? custom.title() : title);
        }
        if (!BlockEntityInventory.present(inventory)) {
            throw new IllegalArgumentException("What " + inventory + " belongs to is gone, or not loaded");
        }
        final ContainerMenu menu = switch (inventory) {
            case final ServerEnderChestInventory enderChest -> EnderChestMenu.of(viewer, enderChest);
            case final LargeChestInventory large -> chest(viewer, large, large.first(),
                    List.of(large.first().position(), large.second().position()));
            case final BlockChestInventory chest -> chest(viewer, chest, chest, List.of(chest.position()));
            case final BlockBarrelInventory barrel -> BarrelMenu.of(viewer, barrel);
            case final BlockHopperInventory hopper -> HopperMenu.of(viewer, hopper);
            case final BlockDispenserInventory dispenser -> DispenserMenu.of(viewer, dispenser);
            default -> throw new IllegalArgumentException("No window shows an inventory such as " + inventory);
        };
        return menu.fromAfar(title);
    }

    private static ChestMenu chest(final ServerPlayer viewer, final Container contents, final ChestInventory first,
                                   final List<BlockPosition> halves) {
        final ServerWorld world = (ServerWorld) first.world();
        final ChestBlock block = ChestBlocks.chestAt(world, first.position())
                .map(chest -> ChestBlocks.behaviour(chest.key()))
                .orElseThrow(() -> new IllegalArgumentException("No chest is left at " + first.position()));
        return ChestMenu.of(viewer, world, first.position(), block, halves, contents);
    }
}
