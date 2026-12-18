package fr.euphyllia.fidorial.server.tests;

import fr.euphyllia.fidorial.server.FidorialServer;
import fr.euphyllia.fidorial.server.entity.player.ServerPlayer;
import fr.euphyllia.fidorial.server.inventory.ContainerMenu;
import fr.euphyllia.fidorial.server.inventory.CraftingMenu;
import fr.euphyllia.fidorial.server.inventory.EnderChestMenu;
import fr.euphyllia.fidorial.server.inventory.InventoryMenu;
import fr.euphyllia.fidorial.server.network.protocol.packet.serverbound.play.ServerboundContainerClickPacket;
import fr.euphyllia.fidorial.server.network.protocol.packet.serverbound.play.ServerboundContainerClosePacket;
import fr.fidorial.event.Subscription;
import fr.fidorial.event.player.PlayerClickInventoryEvent;
import fr.fidorial.event.player.PlayerCloseInventoryEvent;
import fr.fidorial.event.player.PlayerDragInventoryEvent;
import fr.fidorial.inventory.ClickType;
import fr.fidorial.inventory.DragType;
import fr.fidorial.inventory.PlayerInventory;
import fr.fidorial.item.ItemStack;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.math.Position;
import fr.fidorial.registry.keys.BlockTypeKeys;
import fr.fidorial.registry.keys.ItemKeys;
import fr.fidorial.registry.keys.MenuTypeKeys;
import fr.fidorial.testing.ScenarioTestHelper;
import fr.fidorial.testing.annotation.ScenarioTest;
import fr.fidorial.world.World;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;

import static fr.euphyllia.fidorial.server.tests.BlockMenuTests.player;
import static fr.euphyllia.fidorial.server.tests.BlockMenuTests.stateId;
import static fr.euphyllia.fidorial.server.tests.BlockMenuTests.use;
import static fr.euphyllia.fidorial.server.tests.CraftingTests.click;
import static fr.euphyllia.fidorial.server.tests.HopperTests.count;

@SuppressWarnings("unused")
public final class InventoryEventTests {

    private static final BlockPosition TABLE = Position.block(2, 65, 0);
    private static final BlockPosition ENDER_CHEST = Position.block(0, 65, 2);

    private static Subscription closes(final ServerPlayer player, final List<PlayerCloseInventoryEvent> seen) {
        return FidorialServer.getInstance().events().subscribe(PlayerCloseInventoryEvent.class, event -> {
            if (event.player() == player) {
                seen.add(event);
            }
        });
    }

    /**
     * Drags the cursor across {@code slots}: the start, one packet per slot, then the end, as the
     * client sends them.
     *
     * @param type {@code 0} to split evenly, {@code 1} for one item each, {@code 2} for a full stack each
     */
    private static void drag(final ContainerMenu menu, final int type, final int... slots) {
        click(menu, ServerboundContainerClickPacket.SLOT_OUTSIDE, type << 2, ServerboundContainerClickPacket.MODE_QUICK_CRAFT);
        for (final int slot : slots) {
            click(menu, slot, type << 2 | 1, ServerboundContainerClickPacket.MODE_QUICK_CRAFT);
        }
        click(menu, ServerboundContainerClickPacket.SLOT_OUTSIDE, type << 2 | 2, ServerboundContainerClickPacket.MODE_QUICK_CRAFT);
    }

    private static Subscription clicks(final ServerPlayer player, final List<PlayerClickInventoryEvent> seen,
                                       final boolean cancel) {
        return FidorialServer.getInstance().events().subscribe(PlayerClickInventoryEvent.class, event -> {
            if (event.player() == player) {
                seen.add(event);
                event.setCancelled(cancel);
            }
        });
    }

    private static PlayerCloseInventoryEvent.Reason lastReason(final List<PlayerCloseInventoryEvent> seen) {
        return seen.isEmpty() ? null : seen.getLast().reason();
    }

    @ScenarioTest(timeoutTicks = 100)
    public static void closeEventTellsWhyTheWindowClosed(final ScenarioTestHelper helper) {
        final World world = helper.world();
        final ServerPlayer player = player(helper, "WindowCloser");
        final List<PlayerCloseInventoryEvent> seen = new CopyOnWriteArrayList<>();
        final Subscription subscription = closes(player, seen);

        helper.sequence()
                .execute(() -> {
                    world.setBlockStateId(TABLE, stateId(BlockTypeKeys.CRAFTING_TABLE));
                    world.setBlockStateId(ENDER_CHEST, stateId(BlockTypeKeys.ENDER_CHEST));
                })
                .waitUntil(() -> {
                    helper.assertBlockAt(TABLE, BlockTypeKeys.CRAFTING_TABLE);
                    helper.assertBlockAt(ENDER_CHEST, BlockTypeKeys.ENDER_CHEST);
                })
                .execute(() -> {
                    player.closeInventory();
                    helper.assertTrue(seen.isEmpty(), "Closing the player's own inventory should fire nothing");

                    helper.assertTrue(use(player, ENDER_CHEST) && player.containerMenu() instanceof EnderChestMenu,
                            "Using the ender chest should open it");
                    player.closeInventory();
                    helper.assertTrue(player.containerMenu() == player.inventoryMenu(), "A plugin should close the window");
                    helper.assertTrue(seen.size() == 1, "Expected one close event, got " + seen.size());
                    final PlayerCloseInventoryEvent event = seen.getFirst();
                    helper.assertTrue(event.reason() == PlayerCloseInventoryEvent.Reason.PLUGIN,
                            "Closed by a plugin, got " + event.reason());
                    helper.assertTrue(event.menuType().equals(MenuTypeKeys.GENERIC_9X3)
                                    && event.blockPosition().filter(ENDER_CHEST::equals).isPresent()
                                    && event.inventory() == player.enderChest(),
                            "The event should describe the ender chest window");

                    helper.assertTrue(use(player, ENDER_CHEST), "The ender chest should open again");
                    helper.assertTrue(use(player, TABLE) && player.containerMenu() instanceof CraftingMenu,
                            "The crafting table should open over the ender chest");
                    helper.assertTrue(lastReason(seen) == PlayerCloseInventoryEvent.Reason.OPEN_NEW,
                            "The ender chest should close for the crafting table, got " + lastReason(seen));
                    player.connection().mockReceive(new ServerboundContainerClosePacket(player.containerMenu().windowId()));
                })
                .waitUntil(() -> helper.assertTrue(lastReason(seen) == PlayerCloseInventoryEvent.Reason.PLAYER,
                        "The client closing the crafting table should say so, got " + lastReason(seen)))
                .execute(() -> {
                    helper.assertTrue(seen.size() == 3, "Expected three close events, got " + seen.size());
                    helper.assertTrue(seen.getLast().menuType().equals(MenuTypeKeys.CRAFTING)
                                    && seen.getLast().blockPosition().filter(TABLE::equals).isPresent(),
                            "The last event should describe the crafting table");
                    helper.assertTrue(use(player, TABLE), "The crafting table should open again");
                    world.setBlockStateId(TABLE, stateId(BlockTypeKeys.AIR));
                })
                .waitUntil(() -> helper.assertTrue(lastReason(seen) == PlayerCloseInventoryEvent.Reason.CANNOT_USE,
                        "Breaking the crafting table should close its window, got " + lastReason(seen)))
                .execute(() -> {
                    subscription.unsubscribe();
                    helper.assertTrue(seen.size() == 4, "Expected four close events, got " + seen.size());
                })
                .build();
    }

    @ScenarioTest(timeoutTicks = 100)
    public static void noWindowOpensForAPlayerLeaving(final ScenarioTestHelper helper) {
        final World world = helper.world();
        final ServerPlayer player = player(helper, "LeavingPlayer");
        final List<PlayerCloseInventoryEvent> seen = new CopyOnWriteArrayList<>();
        final Subscription subscription = FidorialServer.getInstance().events()
                .subscribe(PlayerCloseInventoryEvent.class, event -> {
                    if (event.player() == player) {
                        seen.add(event);
                        use(player, ENDER_CHEST);
                    }
                });

        helper.sequence()
                .execute(() -> {
                    world.setBlockStateId(TABLE, stateId(BlockTypeKeys.CRAFTING_TABLE));
                    world.setBlockStateId(ENDER_CHEST, stateId(BlockTypeKeys.ENDER_CHEST));
                })
                .waitUntil(() -> {
                    helper.assertBlockAt(TABLE, BlockTypeKeys.CRAFTING_TABLE);
                    helper.assertBlockAt(ENDER_CHEST, BlockTypeKeys.ENDER_CHEST);
                })
                .execute(() -> {
                    try {
                        helper.assertTrue(use(player, TABLE) && player.containerMenu() instanceof CraftingMenu,
                                "The crafting table should open");
                        // As a test player is despawned, which it will no longer be once removed.
                        player.connection().mockDisconnect();
                        FidorialServer.getInstance().players().disconnect(player.connection());
                    } finally {
                        subscription.unsubscribe();
                    }
                    helper.assertTrue(seen.size() == 1 && seen.getFirst().reason() == PlayerCloseInventoryEvent.Reason.DISCONNECT,
                            "Leaving should close the crafting table, got " + seen.size() + " close events");
                    helper.assertTrue(player.containerMenu() == player.inventoryMenu()
                                    && FidorialServer.getInstance().players().blockViewers().count(world.key(), ENDER_CHEST) == 0,
                            "No window should open for a player leaving");
                })
                .waitUntil(player::isRemoved, "The player should be gone")
                .build();
    }

    @ScenarioTest(timeoutTicks = 100)
    public static void aWindowOpenedAsAnotherClosesStays(final ScenarioTestHelper helper) {
        final World world = helper.world();
        final ServerPlayer player = player(helper, "WindowReopener");
        final Subscription subscription = FidorialServer.getInstance().events()
                .subscribe(PlayerCloseInventoryEvent.class, event -> {
                    if (event.player() == player && event.reason() == PlayerCloseInventoryEvent.Reason.OPEN_NEW) {
                        use(player, ENDER_CHEST);
                    }
                });

        helper.sequence()
                .execute(() -> {
                    world.setBlockStateId(TABLE, stateId(BlockTypeKeys.CRAFTING_TABLE));
                    world.setBlockStateId(ENDER_CHEST, stateId(BlockTypeKeys.ENDER_CHEST));
                })
                .waitUntil(() -> {
                    helper.assertBlockAt(TABLE, BlockTypeKeys.CRAFTING_TABLE);
                    helper.assertBlockAt(ENDER_CHEST, BlockTypeKeys.ENDER_CHEST);
                })
                .execute(() -> {
                    try {
                        helper.assertTrue(use(player, TABLE) && player.containerMenu() instanceof CraftingMenu,
                                "The crafting table should open");
                        use(player, TABLE);
                        helper.assertTrue(player.containerMenu() instanceof EnderChestMenu,
                                "The window a listener opened as the crafting table closed should stay, got "
                                        + player.containerMenu());
                        helper.assertTrue(FidorialServer.getInstance().players().blockViewers()
                                        .count(world.key(), ENDER_CHEST) == 1,
                                "The ender chest should count its one viewer");
                    } finally {
                        subscription.unsubscribe();
                    }
                    player.closeInventory();
                })
                .build();
    }

    @ScenarioTest(timeoutTicks = 60)
    public static void clickEventDescribesTheClickAndCanCancelIt(final ScenarioTestHelper helper) {
        final World world = helper.world();
        final ServerPlayer player = player(helper, "WindowClicker");
        final ItemStack diamonds = ItemStack.of(ItemKeys.DIAMOND, 5);

        helper.sequence()
                .execute(() -> world.setBlockStateId(ENDER_CHEST, stateId(BlockTypeKeys.ENDER_CHEST)))
                .waitUntil(() -> helper.assertBlockAt(ENDER_CHEST, BlockTypeKeys.ENDER_CHEST))
                .execute(() -> {
                    player.enderChest().set(0, diamonds);
                    helper.assertTrue(use(player, ENDER_CHEST) && player.containerMenu() instanceof EnderChestMenu,
                            "Using the ender chest should open it");
                    final ContainerMenu menu = player.containerMenu();
                    final int firstInventorySlot = player.enderChestRows() * 9;
                    final List<PlayerClickInventoryEvent> seen = new CopyOnWriteArrayList<>();
                    Subscription subscription = clicks(player, seen, true);
                    try {
                        click(menu, 0, 0, ServerboundContainerClickPacket.MODE_PICKUP);
                        helper.assertTrue(player.enderChest().get(0).equals(diamonds) && menu.carried().isEmpty(),
                                "A cancelled click should move nothing, got " + player.enderChest().get(0)
                                        + " in the slot and " + menu.carried() + " on the cursor");
                        helper.assertTrue(seen.size() == 1, "Expected one click event, got " + seen.size());
                        final PlayerClickInventoryEvent event = seen.getFirst();
                        helper.assertTrue(event.inventory() == player.enderChest() && event.rawSlot() == 0
                                        && event.clickedInventory().filter(player.enderChest()::equals).isPresent()
                                        && event.slot() == 0 && event.click() == ClickType.LEFT
                                        && event.hotbarButton() == -1 && event.currentItem().equals(diamonds)
                                        && event.cursor().isEmpty(),
                                "The event should describe a left click on the first slot of the ender chest");

                        click(menu, 3, 4, ServerboundContainerClickPacket.MODE_SWAP);
                        helper.assertTrue(seen.getLast().click() == ClickType.NUMBER_KEY && seen.getLast().hotbarButton() == 4,
                                "A number key should name its hotbar slot");
                        click(menu, ServerboundContainerClickPacket.SLOT_OUTSIDE, 1, ServerboundContainerClickPacket.MODE_PICKUP);
                        helper.assertTrue(seen.getLast().rawSlot() == PlayerClickInventoryEvent.OUTSIDE
                                        && seen.getLast().clickedInventory().isEmpty() && seen.getLast().slot() == -1
                                        && seen.getLast().click() == ClickType.RIGHT,
                                "A click outside the window should belong to no inventory");
                        click(menu, ServerboundContainerClickPacket.SLOT_OUTSIDE, 0, ServerboundContainerClickPacket.MODE_THROW);
                        helper.assertTrue(seen.size() == 3, "A click outside that cannot do anything should fire nothing");
                    } finally {
                        subscription.unsubscribe();
                    }

                    seen.clear();
                    subscription = clicks(player, seen, false);
                    try {
                        click(menu, 0, 0, ServerboundContainerClickPacket.MODE_PICKUP);
                        helper.assertTrue(menu.carried().equals(diamonds) && player.enderChest().get(0).isEmpty(),
                                "Without cancelling, the diamonds should go onto the cursor");
                        click(menu, firstInventorySlot, 0, ServerboundContainerClickPacket.MODE_PICKUP);
                        helper.assertTrue(player.inventory().get(PlayerInventory.MAIN_START).equals(diamonds),
                                "The diamonds should be put down in the inventory");
                        final PlayerClickInventoryEvent event = seen.getLast();
                        helper.assertTrue(event.rawSlot() == firstInventorySlot
                                        && event.clickedInventory().filter(player.inventory()::equals).isPresent()
                                        && event.slot() == PlayerInventory.MAIN_START && event.cursor().equals(diamonds)
                                        && event.currentItem().isEmpty(),
                                "The event should describe a click in the player's inventory, holding the diamonds");
                    } finally {
                        subscription.unsubscribe();
                    }
                    player.closeInventory();
                })
                .build();
    }

    @ScenarioTest(timeoutTicks = 20)
    public static void clickOnACraftingResultBelongsToNoInventory(final ScenarioTestHelper helper) {
        final ServerPlayer player = player(helper, "ResultClicker");
        final InventoryMenu menu = player.inventoryMenu();
        menu.grid().set(0, ItemStack.of(ItemKeys.OAK_LOG, 1));
        menu.refreshResult();
        final List<PlayerClickInventoryEvent> seen = new CopyOnWriteArrayList<>();
        final Subscription subscription = clicks(player, seen, true);
        try {
            click(menu, InventoryMenu.RESULT_SLOT, 0, ServerboundContainerClickPacket.MODE_QUICK_MOVE);
            helper.assertTrue(seen.size() == 1, "Expected one click event, got " + seen.size());
            final PlayerClickInventoryEvent event = seen.getFirst();
            helper.assertTrue(event.inventory() == menu.grid() && event.clickedInventory().isEmpty()
                            && event.slot() == -1 && event.click() == ClickType.SHIFT_LEFT
                            && event.currentItem().equals(ItemStack.of(ItemKeys.OAK_PLANKS, 4)),
                    "The event should describe a shift click on the result of the 2x2 grid");
            helper.assertTrue(menu.grid().get(0).equals(ItemStack.of(ItemKeys.OAK_LOG, 1))
                            && count(player.inventory(), ItemKeys.OAK_PLANKS) == 0,
                    "A cancelled click should craft nothing");
        } finally {
            subscription.unsubscribe();
        }
    }

    @ScenarioTest(timeoutTicks = 60)
    public static void aListenerClosingTheWindowCancelsTheClick(final ScenarioTestHelper helper) {
        final World world = helper.world();
        final ServerPlayer player = player(helper, "ClickCloser");
        final ItemStack diamonds = ItemStack.of(ItemKeys.DIAMOND, 5);

        helper.sequence()
                .execute(() -> world.setBlockStateId(ENDER_CHEST, stateId(BlockTypeKeys.ENDER_CHEST)))
                .waitUntil(() -> helper.assertBlockAt(ENDER_CHEST, BlockTypeKeys.ENDER_CHEST))
                .execute(() -> {
                    player.enderChest().set(0, diamonds);
                    helper.assertTrue(use(player, ENDER_CHEST), "Using the ender chest should open it");
                    final ContainerMenu menu = player.containerMenu();
                    final Subscription subscription = FidorialServer.getInstance().events()
                            .subscribe(PlayerClickInventoryEvent.class, event -> {
                                if (event.player() == player) {
                                    player.closeInventory();
                                }
                            });
                    try {
                        click(menu, 0, 0, ServerboundContainerClickPacket.MODE_PICKUP);
                    } finally {
                        subscription.unsubscribe();
                    }
                    helper.assertTrue(player.containerMenu() == player.inventoryMenu(), "The listener should close the window");
                    helper.assertTrue(player.enderChest().get(0).equals(diamonds) && menu.carried().isEmpty()
                                    && player.inventoryMenu().carried().isEmpty(),
                            "Closing the window should cancel the click, got " + player.enderChest().get(0));
                })
                .build();
    }

    @ScenarioTest(timeoutTicks = 20)
    public static void dragEventTellsWhatEachSlotGetsAndCanCancelIt(final ScenarioTestHelper helper) {
        final ServerPlayer player = player(helper, "SlotDragger");
        final InventoryMenu menu = player.inventoryMenu();
        // The window of the player inventory: 0 the result, 1 to 4 the grid, then the armor and from
        // 9 the main inventory.
        final int first = 9;
        player.inventory().set(PlayerInventory.MAIN_START, ItemStack.of(ItemKeys.DIAMOND, 10));
        click(menu, first, 0, ServerboundContainerClickPacket.MODE_PICKUP);
        helper.assertTrue(menu.carried().equals(ItemStack.of(ItemKeys.DIAMOND, 10)), "The diamonds should be on the cursor");

        final List<PlayerDragInventoryEvent> seen = new CopyOnWriteArrayList<>();
        Subscription subscription = FidorialServer.getInstance().events().subscribe(PlayerDragInventoryEvent.class, event -> {
            if (event.player() == player) {
                seen.add(event);
                event.setCancelled(true);
            }
        });
        try {
            drag(menu, 0, first + 1, first + 2, first + 3);
            helper.assertTrue(seen.size() == 1, "Expected one drag event, got " + seen.size());
            final PlayerDragInventoryEvent event = seen.getFirst();
            final ItemStack three = ItemStack.of(ItemKeys.DIAMOND, 3);
            helper.assertTrue(event.type() == DragType.EVEN && event.inventory() == menu.grid()
                            && event.newItems().equals(Map.of(first + 1, three, first + 2, three, first + 3, three))
                            && event.inventorySlots().isEmpty()
                            && event.oldCursor().equals(ItemStack.of(ItemKeys.DIAMOND, 10))
                            && event.cursor().equals(ItemStack.of(ItemKeys.DIAMOND, 1)),
                    "The event should split ten diamonds in three slots of the inventory, got " + event.newItems()
                            + " and " + event.cursor() + " left");
            helper.assertTrue(menu.carried().count() == 10 && player.inventory().get(PlayerInventory.MAIN_START + 1).isEmpty(),
                    "A cancelled drag should move nothing");

            drag(menu, 1, 1, 2);
            helper.assertTrue(seen.getLast().type() == DragType.SINGLE && seen.getLast().inventorySlots().equals(Set.of(0, 1)),
                    "A drag over the grid should name its slots, got " + seen.getLast().inventorySlots());
        } finally {
            subscription.unsubscribe();
        }

        final List<PlayerClickInventoryEvent> clicked = new CopyOnWriteArrayList<>();
        subscription = clicks(player, clicked, false);
        try {
            drag(menu, 0, first + 1, first + 2, first + 3);
            helper.assertTrue(player.inventory().get(PlayerInventory.MAIN_START + 2).count() == 3 && menu.carried().count() == 1,
                    "Without listeners against it, the drag should split the diamonds");
            helper.assertTrue(clicked.isEmpty(), "A drag across slots is no click");
            drag(menu, 1, first + 4);
            helper.assertTrue(clicked.size() == 1 && clicked.getFirst().click() == ClickType.RIGHT
                            && clicked.getFirst().rawSlot() == first + 4 && menu.carried().isEmpty(),
                    "A drag over one slot should be a click there");
        } finally {
            subscription.unsubscribe();
        }
        helper.assertTrue(seen.size() == 2, "The cancelling listener should be gone");
    }

    @ScenarioTest(timeoutTicks = 20)
    public static void ignoredClicksMoveNothing(final ScenarioTestHelper helper) {
        final ServerPlayer player = player(helper, "IgnoredClicker");
        final InventoryMenu menu = player.inventoryMenu();
        // The window of the player inventory: from 9 the main inventory.
        final int first = 9;
        final ItemStack diamonds = ItemStack.of(ItemKeys.DIAMOND, 10);
        player.inventory().set(PlayerInventory.MAIN_START, diamonds);
        final List<PlayerClickInventoryEvent> seen = new CopyOnWriteArrayList<>();
        final Subscription subscription = clicks(player, seen, false);
        try {
            click(menu, first, 2, ServerboundContainerClickPacket.MODE_PICKUP);
            click(menu, first, 5, ServerboundContainerClickPacket.MODE_QUICK_MOVE);
            helper.assertTrue(seen.isEmpty() && menu.carried().isEmpty()
                            && player.inventory().get(PlayerInventory.MAIN_START).equals(diamonds),
                    "A click with another button than the left or the right one should do nothing");

            click(menu, first, 0, ServerboundContainerClickPacket.MODE_PICKUP);
            helper.assertTrue(menu.carried().equals(diamonds), "The diamonds should be on the cursor");
            click(menu, ServerboundContainerClickPacket.SLOT_OUTSIDE, 0, ServerboundContainerClickPacket.MODE_QUICK_CRAFT);
            click(menu, first + 1, 1, ServerboundContainerClickPacket.MODE_QUICK_CRAFT);
            click(menu, first + 2, 0, ServerboundContainerClickPacket.MODE_PICKUP);
            click(menu, ServerboundContainerClickPacket.SLOT_OUTSIDE, 2, ServerboundContainerClickPacket.MODE_QUICK_CRAFT);
            helper.assertTrue(seen.size() == 1 && menu.carried().equals(diamonds)
                            && player.inventory().get(PlayerInventory.MAIN_START + 1).isEmpty()
                            && player.inventory().get(PlayerInventory.MAIN_START + 2).isEmpty(),
                    "A click in the middle of a drag should only end it, moving nothing");
        } finally {
            subscription.unsubscribe();
        }
        player.closeInventory();
    }

    @ScenarioTest(timeoutTicks = 20)
    public static void shiftClickOutsideThrowsTheCursor(final ScenarioTestHelper helper) {
        final ServerPlayer player = player(helper, "ShiftThrower");
        final InventoryMenu menu = player.inventoryMenu();
        player.inventory().set(PlayerInventory.MAIN_START, ItemStack.of(ItemKeys.DIAMOND, 10));
        click(menu, 9, 0, ServerboundContainerClickPacket.MODE_PICKUP);
        final List<PlayerClickInventoryEvent> seen = new CopyOnWriteArrayList<>();
        final Subscription subscription = clicks(player, seen, false);
        try {
            click(menu, ServerboundContainerClickPacket.SLOT_OUTSIDE, 1, ServerboundContainerClickPacket.MODE_QUICK_MOVE);
            helper.assertTrue(menu.carried().count() == 9, "Shift and the right button outside should throw one item");
            helper.assertTrue(seen.size() == 1 && seen.getFirst().click() == ClickType.SHIFT_RIGHT
                            && seen.getFirst().rawSlot() == PlayerClickInventoryEvent.OUTSIDE,
                    "The event should describe a shift click outside the window");
            click(menu, ServerboundContainerClickPacket.SLOT_OUTSIDE, 0, ServerboundContainerClickPacket.MODE_QUICK_MOVE);
            helper.assertTrue(menu.carried().isEmpty(), "Shift and the left button outside should throw the whole cursor");
        } finally {
            subscription.unsubscribe();
        }
    }
}
