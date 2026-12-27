package fr.euphyllia.fidorial.server.tests;

import fr.euphyllia.fidorial.server.entity.EntityTypes;
import fr.euphyllia.fidorial.server.entity.mob.AbstractMob;
import fr.euphyllia.fidorial.server.entity.mob.MobFactories;
import fr.euphyllia.fidorial.server.entity.player.ServerPlayer;
import fr.euphyllia.fidorial.server.network.protocol.packet.serverbound.play.ServerboundInteractPacket;
import fr.euphyllia.fidorial.server.network.protocol.packet.util.PositionData;
import fr.fidorial.entity.GameMode;
import fr.fidorial.entity.mob.MobBehaviour;
import fr.fidorial.entity.player.Player;
import fr.fidorial.event.Subscription;
import fr.fidorial.event.player.PlayerInteractEntityEvent;
import fr.fidorial.inventory.EquipmentSlot;
import fr.fidorial.inventory.EquipmentSlotGroup;
import fr.fidorial.item.ItemStack;
import fr.fidorial.math.Location;
import fr.fidorial.math.Position;
import fr.fidorial.registry.keys.ItemKeys;
import fr.fidorial.testing.ScenarioTestHelper;
import fr.fidorial.testing.annotation.ScenarioTest;
import fr.fidorial.world.World;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

import static fr.euphyllia.fidorial.server.tests.BlockTestSupport.Y;
import static fr.euphyllia.fidorial.server.tests.BlockTestSupport.load;
import static fr.euphyllia.fidorial.server.tests.BlockTestSupport.server;

/// The right clicks of players on entities, which plugins may refuse before anything comes of them.
@SuppressWarnings("unused")
public final class EntityInteractionTests {

    private EntityInteractionTests() {
    }

    @ScenarioTest(timeoutTicks = 100)
    public static void aCancelledClickOnAnEntityChangesNothing(final ScenarioTestHelper helper) {
        final World world = helper.world();
        load(world, Position.block(0, Y, 0));
        final ServerPlayer player = (ServerPlayer) helper.summonPlayer("entity_interaction_guest",
                Location.of(world, 0.5, Y, 3.5, 180f, 0f), GameMode.SURVIVAL);
        player.inventory().set(player.selectedSlot(), ItemStack.of(ItemKeys.WHEAT, 4));
        final AbstractMob pig = MobFactories.create(EntityTypes.PIG, server().entities().ids().allocate(),
                Location.of(world, 0.5, Y, 1.5, 0f, 0f));
        server().entities().spawn(pig);
        final AtomicInteger interactions = new AtomicInteger();
        pig.addBehaviour(new MobBehaviour() {
            @Override
            public boolean onInteract(final Player clicking, final EquipmentSlotGroup hand) {
                interactions.incrementAndGet();
                return true;
            }
        });
        final List<PlayerInteractEntityEvent> seen = new CopyOnWriteArrayList<>();
        final Subscription[] subscription = new Subscription[1];
        helper.sequence()
                .execute(() -> {
                    subscription[0] = server().events().subscribe(PlayerInteractEntityEvent.class, event -> {
                        if (event.player() != player) {
                            return; // the bus is shared by every test
                        }
                        seen.add(event);
                        // the first click is refused, the second goes on
                        event.setCancelled(seen.size() == 1);
                    });
                    click(player, pig);
                    click(player, pig);
                })
                // the clicks are handled in order: once the second reached the pig, the first was refused
                .waitUntil(() -> interactions.get() > 0, "A click nobody refused should reach the pig")
                .execute(() -> {
                    subscription[0].unsubscribe();
                    helper.assertTrue(interactions.get() == 1, "A refused click should not reach the pig, it got " + interactions.get());
                    helper.assertTrue(seen.size() == 2, "Every click should fire the event once, not " + seen.size());
                    final PlayerInteractEntityEvent first = seen.getFirst();
                    helper.assertTrue(first.entity() == pig && first.hand() == EquipmentSlotGroup.MAIN_HAND
                                    && first.item().equals(ItemStack.of(ItemKeys.WHEAT, 4))
                                    && first.interactionPoint().x() == 0.1 && first.interactionPoint().y() == 0.5
                                    && first.interactionPoint().z() == -0.2,
                            "The event should tell the entity, the point, the hand and the item of the click");
                })
                .build();
    }

    private static void click(final ServerPlayer player, final AbstractMob target) {
        player.connection().mockReceive(new ServerboundInteractPacket(target.entityId(), EquipmentSlot.MAIN_HAND,
                new PositionData.VelocityVec3D(0.1, 0.5, -0.2), false));
    }
}
