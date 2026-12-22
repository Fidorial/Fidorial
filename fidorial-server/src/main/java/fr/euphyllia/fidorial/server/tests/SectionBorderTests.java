package fr.euphyllia.fidorial.server.tests;

import com.google.common.base.Preconditions;
import fr.euphyllia.fidorial.server.FidorialServer;
import fr.euphyllia.fidorial.server.entity.EntityTypes;
import fr.euphyllia.fidorial.server.entity.mob.AbstractMovingMob;
import fr.euphyllia.fidorial.server.entity.mob.MobFactories;
import fr.euphyllia.fidorial.server.entity.player.ServerPlayer;
import fr.euphyllia.fidorial.server.inventory.ChestMenu;
import fr.euphyllia.fidorial.server.inventory.ContainerMenu;
import fr.euphyllia.fidorial.server.network.protocol.packet.serverbound.play.ServerboundContainerClickPacket;
import fr.euphyllia.fidorial.server.schedulers.ThreadedRegionRegionizer;
import fr.euphyllia.fidorial.server.world.BlockStateRegistry;
import fr.euphyllia.fidorial.server.world.ServerWorld;
import fr.euphyllia.fidorial.server.world.block.ServerBlockPlaceContext;
import fr.fidorial.entity.GameMode;
import fr.fidorial.entity.ItemEntity;
import fr.fidorial.inventory.PlayerInventory;
import fr.fidorial.item.ItemStack;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.math.Location;
import fr.fidorial.math.Position;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.registry.data.Item;
import fr.fidorial.registry.keys.BlockTypeKeys;
import fr.fidorial.registry.keys.ItemKeys;
import fr.fidorial.testing.ScenarioTestHelper;
import fr.fidorial.testing.annotation.ScenarioTest;
import fr.fidorial.world.BlockFace;
import fr.fidorial.world.ChunkPos;
import fr.fidorial.world.World;
import fr.fidorial.world.block.BlockData;
import fr.fidorial.world.block.BlockPlaceContext;
import fr.fidorial.world.block.data.type.Chest;

import java.util.concurrent.atomic.AtomicReference;

import static fr.euphyllia.fidorial.server.tests.BlockTestSupport.Y;
import static fr.euphyllia.fidorial.server.tests.BlockTestSupport.at;
import static fr.euphyllia.fidorial.server.tests.BlockTestSupport.load;
import static fr.euphyllia.fidorial.server.tests.BlockTestSupport.server;
import static fr.euphyllia.fidorial.server.tests.BlockTestSupport.set;

/// What the game does across the border of two sections, the squares the game stores its data by
/// and regions are made of: what works away from a border should work the same across it, as it
/// does in vanilla, which has none.
///
/// The border is the one at x = 0: the first block of the section the test runs in, x = -1 being
/// the last of the section west of it, whatever the size of the sections: these tests cross a border
/// at any size, and so run with every build. What is loaded on both sides, the region of the test
/// holds both sections, as the region of a player holds what is loaded around them.
@SuppressWarnings("unused")
public final class SectionBorderTests {

    /// Where the chests stand, as in [ChestTests].
    private static final int AIR_Y = 65;

    /// The yaw of a player looking north: the chests they place face south, toward them.
    private static final float LOOKING_NORTH = 180f;

    /// The x of the first block of the section the test runs in.
    private static final int EAST = 0;

    /// The x of the last block of the section west of the border.
    private static final int WEST = -1;

    private SectionBorderTests() {
    }

    /// Two chests side by side on both sides of the border join into a large chest, whose window
    /// puts what a player clicks into the half west of the border, and keeps it there.
    @ScenarioTest(timeoutTicks = 80)
    public static void largeChestJoinsAcrossTheBorder(final ScenarioTestHelper helper) {
        final World world = helper.world();
        final BlockPosition east = Position.block(EAST, AIR_Y, 4);
        final BlockPosition west = Position.block(WEST, AIR_Y, 4);
        helper.sequence()
                .execute(() -> {
                    load(world, east);
                    load(world, west);
                    placeChest(world, east);
                    placeChest(world, west);
                })
                .waitUntil(() -> {
                    helper.assertTrue(at(world, west) instanceof final Chest chest && chest.getType() != Chest.Type.SINGLE,
                            "The chest west of the border should be half of a large chest, is " + at(world, west).asString());
                    helper.assertTrue(at(world, east) instanceof final Chest chest && chest.getType() != Chest.Type.SINGLE,
                            "The chest east of the border should be half of a large chest, is " + at(world, east).asString());
                })
                .execute(() -> {
                    final ServerPlayer player = (ServerPlayer) helper.summonPlayer("BorderChest",
                            Location.of(world, east.blockX() + 0.5, east.blockY(), east.blockZ() + 2.5, LOOKING_NORTH, 0f),
                            GameMode.SURVIVAL);
                    helper.assertTrue(use(player, east) && player.containerMenu() instanceof ChestMenu,
                            "Using the chest should open its window");
                    final ChestMenu menu = (ChestMenu) player.containerMenu();
                    final int half = menu.halves().indexOf(west);
                    helper.assertTrue(menu.halves().size() == 2 && half >= 0,
                            "The window should show both halves, shows " + menu.halves());
                    player.inventory().set(PlayerInventory.MAIN_START, ItemStack.of(ItemKeys.OAK_LOG, 7));
                    // window slot 54 is the first slot of the main inventory, right after the 54 of the chest
                    click(menu, 54);
                    click(menu, half * 27 + 3);
                })
                .waitUntil(() -> world.chestAt(west).map(chest -> chest.get(3)).filter(ItemStack.of(ItemKeys.OAK_LOG, 7)::equals).isPresent(),
                        "Slot 3 of the half west of the border should keep what was put into it")
                .build();
    }

    /// A player east of the border picks up an item lying just west of it, within their reach.
    @ScenarioTest(timeoutTicks = 100)
    public static void playerPicksUpAnItemAcrossTheBorder(final ScenarioTestHelper helper) {
        final World world = helper.world();
        final AtomicReference<ServerPlayer> player = new AtomicReference<>();
        helper.sequence()
                .execute(() -> {
                    load(world, Position.block(WEST, Y, 8));
                    player.set((ServerPlayer) helper.summonPlayer("BorderPicker",
                            Location.of(world, EAST + 0.5, Y, 8.5, 90f, 0f), GameMode.SURVIVAL));
                    // lying still half a block west of the border, a block from the player
                    server().entities().dropItem((ServerWorld) world, WEST + 0.5, Y, 8.5, ItemStack.of(ItemKeys.OAK_LOG, 3),
                            0.0, 0.0, 0.0, ItemEntity.DEFAULT_PICKUP_DELAY, null);
                })
                .waitUntil(() -> count(player.get(), ItemKeys.OAK_LOG) == 3,
                        "The player should pick up the item lying across the border")
                .build();
    }

    /// A mob going across the border takes its only ticket along: one more would keep the region
    /// ticking for nobody once the mob is gone. It comes from the west, as the ticket of the test, east
    /// of the border, would make up for one taken too many.
    @ScenarioTest(timeoutTicks = 100)
    public static void mobTakesItsTicketAcrossTheBorder(final ScenarioTestHelper helper) {
        final World world = helper.world();
        final AtomicReference<AbstractMovingMob> pig = new AtomicReference<>();
        helper.sequence()
                .waitUntil(() -> holdsTickets(helper, 1, "Before the pig comes"))
                .execute(() -> {
                    load(world, Position.block(EAST, Y, 8));
                    load(world, Position.block(WEST, Y, 8));
                    pig.set((AbstractMovingMob) MobFactories.create(EntityTypes.PIG, server().entities().ids().allocate(),
                            Location.of(world, WEST + 0.5, Y, 8.5, 0f, 0f)));
                    pig.get().goals().clear();
                    server().entities().spawn(pig.get());
                    pig.get().setVelocity(1.0, 0.0, 0.0);
                })
                .waitUntil(() -> pig.get().location().x() > EAST, "The pig should slide across the border")
                .waitUntil(() -> holdsTickets(helper, 2, "Once the pig crossed the border"))
                .execute(() -> server().entities().despawn(pig.get()))
                .waitUntil(() -> holdsTickets(helper, 1, "Once the pig is gone"))
                .build();
    }

    /// Checks how many tickets the region of the test holds, its own included.
    private static void holdsTickets(final ScenarioTestHelper helper, final int expected, final String when) {
        final ThreadedRegionRegionizer.RegionTpsSnapshot region = server().workers().regionizer()
                .snapshotAt(helper.world().key(), new ChunkPos(0, 0));
        helper.assertTrue(region != null, "The region of the test should be measured");
        helper.assertTrue(region.tickets() == expected,
                when + " the region should hold " + expected + " ticket(s), holds " + region.tickets());
    }

    /// Places a chest the way a player looking north does, on the block under it.
    private static void placeChest(final World world, final BlockPosition position) {
        final BlockStateRegistry states = server().registries().blockStates();
        final BlockPlaceContext context = new ServerBlockPlaceContext(position, BlockFace.UP,
                Location.of(world, position.blockX() + 0.5, position.blockY() + 1.6, position.blockZ() + 3.5, LOOKING_NORTH, 30f),
                states.view((ServerWorld) world), 0.5f, false);
        final BlockData placed = server().registries().blocks().behaviour(BlockTypeKeys.CHEST).orElseThrow().placementState(context);
        Preconditions.checkArgument(placed != null, "A chest refused to be placed at %s", position);
        set(world, position, placed);
    }

    /// Uses the block the way a right click does: through its behaviour.
    private static boolean use(final ServerPlayer player, final BlockPosition position) {
        final FidorialServer server = FidorialServer.getInstance();
        final BlockData data = server.registries().blocks().fromNetworkId(player.world().blockStateId(position));
        if (data == null) {
            return false;
        }
        return server.registries().blocks().behaviour(data.key()).orElseThrow().use(player, position, data);
    }

    private static void click(final ContainerMenu menu, final int slot) {
        menu.click(new ServerboundContainerClickPacket(menu.windowId(), menu.stateId(), (short) slot, (byte) 0,
                ServerboundContainerClickPacket.MODE_PICKUP));
    }

    private static int count(final ServerPlayer player, final TypedKey<Item> item) {
        final PlayerInventory inventory = player.inventory();
        int count = 0;
        for (int slot = 0; slot < inventory.size(); slot++) {
            final ItemStack stack = inventory.get(slot);
            if (stack.id().equals(item)) {
                count += stack.count();
            }
        }
        return count;
    }
}
