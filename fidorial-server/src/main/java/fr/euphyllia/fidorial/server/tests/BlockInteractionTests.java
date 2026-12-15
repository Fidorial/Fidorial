package fr.euphyllia.fidorial.server.tests;

import fr.euphyllia.fidorial.server.entity.player.ServerPlayer;
import fr.euphyllia.fidorial.server.network.protocol.packet.serverbound.play.ServerboundUseItemOnPacket;
import fr.fidorial.entity.GameMode;
import fr.fidorial.event.Subscription;
import fr.fidorial.event.player.PlayerInteractBlockEvent;
import fr.fidorial.inventory.EquipmentSlotGroup;
import fr.fidorial.item.ItemStack;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.math.Location;
import fr.fidorial.math.Position;
import fr.fidorial.registry.keys.BlockTypeKeys;
import fr.fidorial.registry.keys.ItemKeys;
import fr.fidorial.testing.ScenarioTestHelper;
import fr.fidorial.testing.annotation.ScenarioTest;
import fr.fidorial.world.BlockFace;
import fr.fidorial.world.World;
import fr.fidorial.world.block.BlockProperties;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

import static fr.euphyllia.fidorial.server.tests.BlockTestSupport.Y;
import static fr.euphyllia.fidorial.server.tests.BlockTestSupport.at;
import static fr.euphyllia.fidorial.server.tests.BlockTestSupport.defaults;
import static fr.euphyllia.fidorial.server.tests.BlockTestSupport.load;
import static fr.euphyllia.fidorial.server.tests.BlockTestSupport.server;
import static fr.euphyllia.fidorial.server.tests.BlockTestSupport.set;

/**
 * The right clicks of players on blocks, which plugins may refuse before anything comes of them.
 */
@SuppressWarnings("unused")
public final class BlockInteractionTests {

    private static final BlockPosition GUARDED_BUSH = Position.block(8, Y, 8);
    private static final BlockPosition FREE_BUSH = Position.block(10, Y, 8);
    /**
     * The floor a block is placed on, in a guarded spot.
     */
    private static final BlockPosition GUARDED_FLOOR = Position.block(6, Y - 1, 8);
    private static final int MAIN_HAND = 0;
    private static final int FACE_UP = 1;

    private BlockInteractionTests() {
    }

    @ScenarioTest(timeoutTicks = 100)
    public static void aCancelledClickLeavesTheBlockAsItIs(final ScenarioTestHelper helper) {
        final World world = helper.world();
        load(world, GUARDED_BUSH);
        final ServerPlayer player = (ServerPlayer) helper.summonPlayer("interaction_guest",
                Location.of(world, 8.5, Y, 5.5, 0f, 0f), GameMode.SURVIVAL);
        player.inventory().set(player.selectedSlot(), ItemStack.of(ItemKeys.COBBLESTONE, 16));
        final List<PlayerInteractBlockEvent> seen = new CopyOnWriteArrayList<>();
        final Subscription[] subscription = new Subscription[1];
        helper.sequence()
                .execute(() -> {
                    plant(world, GUARDED_BUSH);
                    plant(world, FREE_BUSH);
                    subscription[0] = server().events().subscribe(PlayerInteractBlockEvent.class, event -> {
                        if (event.world() != world) {
                            return; // every test has its own world, and the bus is shared
                        }
                        seen.add(event);
                        if (!event.position().equals(FREE_BUSH)) {
                            event.setCancelled(true);
                        }
                    });
                    click(player, GUARDED_BUSH);
                    click(player, GUARDED_FLOOR);
                    click(player, FREE_BUSH);
                })
                // the clicks are handled in order: once the free bush is picked, the others were refused
                .waitUntil(() -> isPicked(world, FREE_BUSH), "A click nobody refused should pick the bush")
                .execute(() -> {
                    subscription[0].unsubscribe();
                    helper.assertFalse(isPicked(world, GUARDED_BUSH), "A refused click should not pick the bush");
                    helper.assertBlockAt(GUARDED_FLOOR.relative(BlockFace.UP), BlockTypeKeys.AIR);
                    helper.assertTrue(player.inventory().get(player.selectedSlot()).equals(ItemStack.of(ItemKeys.COBBLESTONE, 16)),
                            "A refused click should use up nothing");
                    helper.assertTrue(seen.size() == 3, "Every click should fire the event once, not " + seen.size());
                    final PlayerInteractBlockEvent first = seen.getFirst();
                    helper.assertTrue(first.player() == player && first.position().equals(GUARDED_BUSH)
                                    && first.block().key().equals(BlockTypeKeys.SWEET_BERRY_BUSH) && first.face() == BlockFace.UP
                                    && first.hand() == EquipmentSlotGroup.MAIN_HAND
                                    && first.item().equals(ItemStack.of(ItemKeys.COBBLESTONE, 16)),
                            "The event should tell the block, the face, the hand and the item of the click");
                })
                .build();
    }

    /**
     * Plants a ripe bush, which a right click picks.
     */
    private static void plant(final World world, final BlockPosition position) {
        set(world, position.relative(BlockFace.DOWN), defaults(BlockTypeKeys.DIRT));
        set(world, position, defaults(BlockTypeKeys.SWEET_BERRY_BUSH).with(BlockProperties.AGE_0_3, 3));
    }

    private static boolean isPicked(final World world, final BlockPosition position) {
        return at(world, position).get(BlockProperties.AGE_0_3) < 3;
    }

    private static void click(final ServerPlayer player, final BlockPosition position) {
        player.connection().mockReceive(new ServerboundUseItemOnPacket(MAIN_HAND, position, FACE_UP, 0.5f, 1.0f, 0.5f, false, 0));
    }
}
