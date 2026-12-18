package fr.euphyllia.fidorial.server.tests;

import fr.euphyllia.fidorial.server.FidorialServer;
import fr.euphyllia.fidorial.server.entity.player.ServerPlayer;
import fr.euphyllia.fidorial.server.inventory.ChestMenu;
import fr.euphyllia.fidorial.server.inventory.ContainerMenu;
import fr.euphyllia.fidorial.server.inventory.CustomInventoryMenu;
import fr.euphyllia.fidorial.server.inventory.EnderChestMenu;
import fr.euphyllia.fidorial.server.inventory.HopperMenu;
import fr.euphyllia.fidorial.server.inventory.ServerEnderChestInventory;
import fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.play.ClientboundOpenScreenPacket;
import fr.euphyllia.fidorial.server.network.protocol.packet.serverbound.play.ServerboundContainerClickPacket;
import fr.fidorial.event.Subscription;
import fr.fidorial.event.player.PlayerClickInventoryEvent;
import fr.fidorial.event.player.PlayerCloseInventoryEvent;
import fr.fidorial.event.player.PlayerDragInventoryEvent;
import fr.fidorial.event.player.PlayerOpenInventoryEvent;
import fr.fidorial.inventory.Container;
import fr.fidorial.inventory.CustomInventory;
import fr.fidorial.inventory.EnderChestInventory;
import fr.fidorial.inventory.PlayerInventory;
import fr.fidorial.item.ItemStack;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.math.Position;
import fr.fidorial.registry.keys.ItemKeys;
import fr.fidorial.registry.keys.MenuTypeKeys;
import fr.fidorial.testing.ScenarioTestHelper;
import fr.fidorial.testing.annotation.ScenarioTest;
import fr.fidorial.world.World;
import net.kyori.adventure.text.Component;

import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

import static fr.euphyllia.fidorial.server.tests.BlockMenuTests.player;
import static fr.euphyllia.fidorial.server.tests.CraftingTests.click;

@SuppressWarnings("unused")
public final class CustomInventoryTests {

    @ScenarioTest(timeoutTicks = 20)
    public static void inventoryRowsAreChecked(final ScenarioTestHelper helper) {
        for (final int rows : new int[]{0, CustomInventory.MAX_ROWS + 1}) {
            try {
                FidorialServer.getInstance().createInventory(rows, Component.text("Nope"));
                helper.fail("An inventory of " + rows + " rows should be refused");
            } catch (final IllegalArgumentException expected) {
                // As it should.
            }
        }
        final CustomInventory inventory = FidorialServer.getInstance().createInventory(4, Component.text("Four rows"));
        helper.assertTrue(inventory.rows() == 4 && inventory.size() == 4 * CustomInventory.ROW_SIZE && inventory.isEmpty()
                        && inventory.viewers().isEmpty(),
                "A new inventory should be empty, with the slots of its rows and no viewer");
    }

    @ScenarioTest(timeoutTicks = 20)
    public static void nullContentsLeaveTheSlotsAsTheyAre(final ScenarioTestHelper helper) {
        final ServerPlayer player = player(helper, "ContentsSetter");
        final ItemStack diamonds = ItemStack.of(ItemKeys.DIAMOND, 4);
        final CustomInventory custom = FidorialServer.getInstance().createInventory(1, Component.text("Kept"));
        for (final Container inventory : List.of(custom, player.enderChest(), player.inventory())) {
            inventory.set(0, diamonds);
            try {
                inventory.setContents(null);
                helper.fail("Null contents should be refused by " + inventory);
            } catch (final IllegalArgumentException expected) {
                helper.assertTrue(inventory.get(0).equals(diamonds), "Refused, the contents should stay as they were");
            }
            inventory.setContents(new ItemStack[]{null, diamonds});
            helper.assertTrue(inventory.get(0).isEmpty() && inventory.get(1).equals(diamonds),
                    "New contents should replace the old ones, a null entry leaving its slot empty");
        }
    }

    @ScenarioTest(timeoutTicks = 20)
    public static void inventoryOpensWithItsRowsAndTitleThenCloses(final ScenarioTestHelper helper) {
        final ServerPlayer player = player(helper, "VirtualViewer");
        final Component title = Component.text("Island chest");
        final CustomInventory inventory = FidorialServer.getInstance().createInventory(2, title);
        final ItemStack diamonds = ItemStack.of(ItemKeys.DIAMOND, 7);
        inventory.set(0, diamonds);

        final List<PlayerOpenInventoryEvent> opened = new CopyOnWriteArrayList<>();
        final List<PlayerCloseInventoryEvent> closed = new CopyOnWriteArrayList<>();
        final Subscription onOpen = FidorialServer.getInstance().events().subscribe(PlayerOpenInventoryEvent.class, event -> {
            if (event.player() == player) {
                opened.add(event);
            }
        });
        final Subscription onClose = FidorialServer.getInstance().events().subscribe(PlayerCloseInventoryEvent.class, event -> {
            if (event.player() == player) {
                closed.add(event);
            }
        });
        try {
            player.connection().mockRecord();
            helper.assertTrue(player.openInventory(inventory), "The inventory should open");
            helper.assertTrue(player.containerMenu() instanceof CustomInventoryMenu, "The player should look into the inventory");
            helper.assertTrue(player.connection().mockRecorded().stream()
                            .anyMatch(packet -> packet instanceof final ClientboundOpenScreenPacket open
                                    && open.menuType().equals(MenuTypeKeys.GENERIC_9X2) && open.title().equals(title)),
                    "The client should be told to open two rows titled with the title of the inventory");
            helper.assertTrue(opened.size() == 1 && opened.getFirst().inventory() == inventory
                            && opened.getFirst().blockPosition().isEmpty(),
                    "The open event should show the inventory, on no block");
            helper.assertTrue(player.openedInventory().filter(inventory::equals).isPresent(),
                    "The player should have the inventory open");
            helper.assertTrue(inventory.viewers().size() == 1 && inventory.viewers().contains(player),
                    "The player should be a viewer of the inventory");

            final ContainerMenu menu = player.containerMenu();
            click(menu, 0, 0, ServerboundContainerClickPacket.MODE_PICKUP);
            helper.assertTrue(menu.carried().equals(diamonds) && inventory.get(0).isEmpty(),
                    "The diamonds should go from the inventory onto the cursor");
            player.closeInventory();
            helper.assertTrue(player.openedInventory().isEmpty() && inventory.viewers().isEmpty(),
                    "Closed, the inventory should have no viewer left");
            helper.assertTrue(player.inventory().get(PlayerInventory.HOTBAR_START).equals(diamonds)
                            || player.inventory().get(PlayerInventory.MAIN_START).equals(diamonds),
                    "The cursor should go back into the player inventory");
            helper.assertTrue(closed.size() == 1 && closed.getFirst().inventory() == inventory
                            && closed.getFirst().reason() == PlayerCloseInventoryEvent.Reason.PLUGIN,
                    "The close event should show the inventory");
        } finally {
            onOpen.unsubscribe();
            onClose.unsubscribe();
        }
    }

    @ScenarioTest(timeoutTicks = 20)
    public static void viewersShareTheInventory(final ScenarioTestHelper helper) {
        final ServerPlayer first = player(helper, "SharedViewerOne");
        final ServerPlayer second = player(helper, "SharedViewerTwo");
        final CustomInventory inventory = FidorialServer.getInstance().createInventory(1, Component.text("Shared"));
        helper.assertTrue(first.openInventory(inventory) && second.openInventory(inventory), "Both should open the inventory");
        helper.assertTrue(inventory.viewers().size() == 2, "The inventory should count two viewers");

        first.inventory().set(PlayerInventory.MAIN_START, ItemStack.of(ItemKeys.EMERALD, 3));
        // The window of one row: its nine slots, then from 9 the main inventory.
        click(first.containerMenu(), 9, 0, ServerboundContainerClickPacket.MODE_QUICK_MOVE);
        helper.assertTrue(inventory.get(0).equals(ItemStack.of(ItemKeys.EMERALD, 3)),
                "Shift clicking should send the emeralds into the inventory, got " + inventory.get(0));
        click(second.containerMenu(), 0, 0, ServerboundContainerClickPacket.MODE_PICKUP);
        helper.assertTrue(second.containerMenu().carried().equals(ItemStack.of(ItemKeys.EMERALD, 3)) && inventory.isEmpty(),
                "The other viewer should take the emeralds the first put in");

        second.closeInventory();
        helper.assertTrue(inventory.viewers().size() == 1 && inventory.viewers().contains(first),
                "One viewer should be left");
        first.closeInventory();
    }

    @ScenarioTest(timeoutTicks = 200)
    public static void viewersClickingAtOnceNeitherLoseNorMakeItems(final ScenarioTestHelper helper) {
        final ServerPlayer first = player(helper, "RacingViewerOne");
        final ServerPlayer second = player(helper, "RacingViewerTwo");
        final CustomInventory inventory = FidorialServer.getInstance().createInventory(1, Component.text("Raced"));
        inventory.set(0, ItemStack.of(ItemKeys.DIAMOND, 64));
        helper.assertTrue(first.openInventory(inventory) && second.openInventory(inventory), "Both should open the inventory");
        final ContainerMenu one = first.containerMenu();
        final ContainerMenu two = second.containerMenu();

        // Players in other regions click from other threads: each takes then puts back, again and
        // again, on the same slot.
        final List<Thread> threads = List.of(
                Thread.ofPlatform().start(() -> clickOver(one, 0)),
                Thread.ofPlatform().start(() -> clickOver(two, 1)));
        for (final Thread thread : threads) {
            try {
                thread.join();
            } catch (final InterruptedException interrupted) {
                Thread.currentThread().interrupt();
                throw new IllegalStateException(interrupted);
            }
        }
        final int total = inventory.get(0).count() + one.carried().count() + two.carried().count();
        helper.assertTrue(total == 64, "The 64 diamonds should all be there, no more, got " + total);
        first.closeInventory();
        second.closeInventory();
    }

    private static void clickOver(final ContainerMenu menu, final int button) {
        for (int i = 0; i < 5_000; i++) {
            click(menu, 0, button, ServerboundContainerClickPacket.MODE_PICKUP);
        }
    }

    @ScenarioTest(timeoutTicks = 20)
    public static void aDragLeavesOutTheSlotsFilledMeanwhile(final ScenarioTestHelper helper) {
        final ServerPlayer player = player(helper, "LateDragger");
        final CustomInventory inventory = FidorialServer.getInstance().createInventory(1, Component.text("Dragged into"));
        helper.assertTrue(player.openInventory(inventory), "The inventory should open");
        final ContainerMenu menu = player.containerMenu();
        player.inventory().set(PlayerInventory.MAIN_START, ItemStack.of(ItemKeys.DIAMOND, 10));
        // The window of one row: its nine slots, then from 9 the main inventory.
        click(menu, 9, 0, ServerboundContainerClickPacket.MODE_PICKUP);
        final List<PlayerDragInventoryEvent> seen = new CopyOnWriteArrayList<>();
        final Subscription subscription = FidorialServer.getInstance().events().subscribe(PlayerDragInventoryEvent.class, event -> {
            if (event.player() == player) {
                seen.add(event);
            }
        });
        try {
            click(menu, ServerboundContainerClickPacket.SLOT_OUTSIDE, 0, ServerboundContainerClickPacket.MODE_QUICK_CRAFT);
            click(menu, 0, 1, ServerboundContainerClickPacket.MODE_QUICK_CRAFT);
            click(menu, 1, 1, ServerboundContainerClickPacket.MODE_QUICK_CRAFT);
            // Another viewer, or a plugin, fills the second slot before the drag ends.
            final ItemStack dirt = ItemStack.of(ItemKeys.DIRT, 1);
            inventory.set(1, dirt);
            click(menu, ServerboundContainerClickPacket.SLOT_OUTSIDE, 2, ServerboundContainerClickPacket.MODE_QUICK_CRAFT);
            helper.assertTrue(inventory.get(0).equals(ItemStack.of(ItemKeys.DIAMOND, 5)) && inventory.get(1).equals(dirt)
                            && menu.carried().equals(ItemStack.of(ItemKeys.DIAMOND, 5)),
                    "The dirt should stay, the diamonds going into the first slot only, got " + inventory.get(0) + ", "
                            + inventory.get(1) + " and " + menu.carried() + " on the cursor");
            helper.assertTrue(seen.size() == 1 && seen.getFirst().newItems().keySet().equals(Set.of(0))
                            && seen.getFirst().inventorySlots().equals(Set.of(0)),
                    "The drag event should leave the filled slot out");
        } finally {
            subscription.unsubscribe();
        }
        player.closeInventory();
    }

    @ScenarioTest(timeoutTicks = 20)
    public static void aMenuCancelsWhatWouldMoveItsItems(final ScenarioTestHelper helper) {
        final ServerPlayer player = player(helper, "MenuUser");
        final CustomInventory menu = FidorialServer.getInstance().createInventory(3, Component.text("Menu"));
        final ItemStack button = ItemStack.of(ItemKeys.COMPASS, 1);
        menu.set(13, button);
        final List<Integer> pressed = new CopyOnWriteArrayList<>();
        final Subscription clicks = FidorialServer.getInstance().events().subscribe(PlayerClickInventoryEvent.class, event -> {
            if (event.inventory() == menu) {
                event.setCancelled(true);
                if (event.clickedInventory().filter(menu::equals).isPresent()) {
                    pressed.add(event.slot());
                }
            }
        });
        final Subscription drags = FidorialServer.getInstance().events().subscribe(PlayerDragInventoryEvent.class, event -> {
            if (event.inventory() == menu && !event.inventorySlots().isEmpty()) {
                event.setCancelled(true);
            }
        });
        try {
            helper.assertTrue(player.openInventory(menu), "The menu should open");
            final ContainerMenu window = player.containerMenu();
            click(window, 13, 0, ServerboundContainerClickPacket.MODE_PICKUP);
            helper.assertTrue(pressed.equals(List.of(13)), "The button should be pressed, got " + pressed);
            helper.assertTrue(menu.get(13).equals(button) && window.carried().isEmpty(), "The button should stay where it is");

            // The window of three rows: its 27 slots, then from 27 the main inventory.
            player.inventory().set(PlayerInventory.MAIN_START, ItemStack.of(ItemKeys.STONE, 4));
            click(window, 27, 0, ServerboundContainerClickPacket.MODE_QUICK_MOVE);
            helper.assertTrue(menu.get(0).isEmpty() && player.inventory().get(PlayerInventory.MAIN_START).count() == 4,
                    "Shift clicking from the inventory should put nothing into the menu");
            helper.assertTrue(pressed.size() == 1, "A click in the player inventory presses no button");
        } finally {
            clicks.unsubscribe();
            drags.unsubscribe();
        }
        player.closeInventory();
    }

    @ScenarioTest(timeoutTicks = 20)
    public static void inventoriesNoWindowShowsDoNotOpen(final ScenarioTestHelper helper) {
        final ServerPlayer player = player(helper, "StrangeOpener");
        for (final Container inventory : List.of(player.inventory(), new ForeignInventory())) {
            try {
                player.openInventory(inventory);
                helper.fail("No window should show " + inventory);
            } catch (final IllegalArgumentException expected) {
                helper.assertTrue(player.containerMenu() == player.inventoryMenu(), "Nothing should open");
            }
        }
    }

    @ScenarioTest(timeoutTicks = 60)
    public static void anEnderChestOpensForAnotherPlayerUntilTheyLeave(final ScenarioTestHelper helper) {
        final ServerPlayer owner = player(helper, "EnderChestOwner");
        final ServerPlayer viewer = player(helper, "EnderChestViewer");
        final EnderChestInventory enderChest = owner.enderChest();
        final ItemStack diamonds = ItemStack.of(ItemKeys.DIAMOND, 6);
        enderChest.set(0, diamonds);
        final List<PlayerCloseInventoryEvent> closed = new CopyOnWriteArrayList<>();
        final Subscription onClose = FidorialServer.getInstance().events().subscribe(PlayerCloseInventoryEvent.class, event -> {
            if (event.player() == viewer) {
                closed.add(event);
            }
        });

        helper.sequence()
                .execute(() -> {
                    viewer.connection().mockRecord();
                    final Component title = Component.text("Ender chest of the owner");
                    helper.assertTrue(viewer.openInventory(enderChest, title), "The ender chest should open");
                    final ContainerMenu menu = viewer.containerMenu();
                    helper.assertTrue(menu instanceof EnderChestMenu && menu.container() == enderChest
                                    && menu.blockPosition() == null
                                    && menu.slotCount() == owner.enderChestRows() * 9 + 36,
                            "The window should show the rows the owner sees, on no block");
                    helper.assertTrue(viewer.connection().mockRecorded().stream()
                                    .anyMatch(packet -> packet instanceof final ClientboundOpenScreenPacket open
                                            && open.title().equals(title)),
                            "The window should bear the title it was opened with");
                    click(menu, 0, 0, ServerboundContainerClickPacket.MODE_PICKUP);
                    helper.assertTrue(menu.carried().equals(diamonds) && enderChest.get(0).isEmpty(),
                            "The viewer should take the diamonds out of the ender chest of the owner");
                    click(menu, 1, 0, ServerboundContainerClickPacket.MODE_PICKUP);
                    helper.assertTrue(enderChest.get(1).equals(diamonds), "The viewer should put them back");

                    // As the owner leaves, their ender chest is retired before being saved.
                    ((ServerEnderChestInventory) enderChest).retire();
                    click(menu, 1, 0, ServerboundContainerClickPacket.MODE_PICKUP);
                    helper.assertTrue(enderChest.get(1).equals(diamonds) && menu.carried().isEmpty(),
                            "Once the owner left, a click should no longer change their ender chest");
                })
                .waitUntil(() -> viewer.containerMenu() == viewer.inventoryMenu(), "The window should close as the owner leaves")
                .execute(() -> {
                    onClose.unsubscribe();
                    helper.assertTrue(closed.size() == 1 && closed.getFirst().reason() == PlayerCloseInventoryEvent.Reason.CANNOT_USE
                                    && closed.getFirst().inventory() == enderChest,
                            "The window should close because the ender chest can no longer be used");
                })
                .build();
    }

    @ScenarioTest(timeoutTicks = 100)
    public static void aChestOpensFromAfarUntilItIsBroken(final ScenarioTestHelper helper) {
        final World world = helper.world();
        // Out of reach of the player, but in the region of the origin.
        final BlockPosition position = Position.block(14, 65, 0);
        final ServerPlayer player = player(helper, "FarChestOpener");
        final AtomicInteger ticks = new AtomicInteger();
        final List<PlayerCloseInventoryEvent> closed = new CopyOnWriteArrayList<>();
        final Subscription onClose = FidorialServer.getInstance().events().subscribe(PlayerCloseInventoryEvent.class, event -> {
            if (event.player() == player) {
                closed.add(event);
            }
        });

        helper.sequence()
                .execute(() -> BlockDropTests.set(world, position, "minecraft:chest"))
                .waitUntil(() -> world.chestAt(position).isPresent(), "The chest should be placed")
                .execute(() -> {
                    world.chestAt(position).orElseThrow().set(0, ItemStack.of(ItemKeys.EMERALD, 2));
                    helper.assertTrue(player.openInventory(world.chestAt(position).orElseThrow()), "The chest should open");
                    helper.assertTrue(player.containerMenu() instanceof ChestMenu
                                    && position.equals(player.containerMenu().blockPosition())
                                    && player.containerMenu().container().get(0).equals(ItemStack.of(ItemKeys.EMERALD, 2)),
                            "The window of the chest should open, showing what it holds");
                    helper.assertTrue(FidorialServer.getInstance().players().blockViewers().count(world.key(), position) == 1,
                            "The chest should count its viewer");
                })
                .waitUntil(() -> ticks.incrementAndGet() >= 10, "Ten ticks should go by")
                .execute(() -> {
                    helper.assertTrue(player.containerMenu() instanceof ChestMenu, "The chest should stay open from afar");
                    BlockDropTests.set(world, position, "minecraft:air");
                })
                .waitUntil(() -> player.containerMenu() == player.inventoryMenu(), "The window should close with the chest")
                .execute(() -> {
                    onClose.unsubscribe();
                    helper.assertTrue(closed.size() == 1 && closed.getFirst().reason() == PlayerCloseInventoryEvent.Reason.CANNOT_USE,
                            "The window should close because the chest is gone");
                })
                .build();
    }

    @ScenarioTest(timeoutTicks = 60)
    public static void aHopperOpensFromAfarUnderAnotherTitle(final ScenarioTestHelper helper) {
        final World world = helper.world();
        final BlockPosition position = Position.block(-14, 65, 0);
        final ServerPlayer player = player(helper, "FarHopperOpener");

        helper.sequence()
                .execute(() -> BlockDropTests.set(world, position, "minecraft:hopper"))
                .waitUntil(() -> world.hopperAt(position).isPresent(), "The hopper should be placed")
                .execute(() -> {
                    final Component title = Component.text("Sorting hopper");
                    player.connection().mockRecord();
                    helper.assertTrue(player.openInventory(world.hopperAt(position).orElseThrow(), title), "The hopper should open");
                    helper.assertTrue(player.containerMenu() instanceof HopperMenu
                                    && player.containerMenu().menuType().equals(MenuTypeKeys.HOPPER),
                            "The window of the hopper should open");
                    helper.assertTrue(player.connection().mockRecorded().stream()
                                    .anyMatch(packet -> packet instanceof final ClientboundOpenScreenPacket open
                                            && open.title().equals(title)),
                            "The window should bear the title it was opened with");
                    player.closeInventory();
                })
                .build();
    }

    /**
     * An inventory a plugin wrote itself, which no window of the server shows.
     */
    private static final class ForeignInventory implements Container {

        @Override
        public int size() {
            return 9;
        }

        @Override
        public ItemStack get(final int slot) {
            return ItemStack.EMPTY;
        }

        @Override
        public void set(final int slot, final ItemStack stack) {
        }

        @Override
        public void clear() {
        }

        @Override
        public boolean isEmpty() {
            return true;
        }
    }
}
