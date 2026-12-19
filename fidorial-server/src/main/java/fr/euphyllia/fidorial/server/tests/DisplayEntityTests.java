package fr.euphyllia.fidorial.server.tests;

import fr.euphyllia.fidorial.server.entity.AbstractEntity;
import fr.euphyllia.fidorial.server.entity.player.ServerPlayer;
import fr.euphyllia.fidorial.server.network.protocol.packet.serverbound.play.ServerboundAttackPacket;
import fr.euphyllia.fidorial.server.world.entity.AnvilEntitySerializer;
import fr.fidorial.entity.GameMode;
import fr.fidorial.entity.Interaction;
import fr.fidorial.entity.ItemDisplay;
import fr.fidorial.event.Subscription;
import fr.fidorial.event.player.PlayerAttackEntityEvent;
import fr.fidorial.item.ItemStack;
import fr.fidorial.math.Location;
import fr.fidorial.math.Position;
import fr.fidorial.registry.keys.ItemKeys;
import fr.fidorial.testing.ScenarioTestHelper;
import fr.fidorial.testing.annotation.ScenarioTest;
import fr.fidorial.world.World;

import java.util.concurrent.atomic.AtomicInteger;

import static fr.euphyllia.fidorial.server.tests.RedstoneTests.Y;
import static fr.euphyllia.fidorial.server.tests.RedstoneTests.load;
import static fr.euphyllia.fidorial.server.tests.RedstoneTests.server;

/**
 * Item displays and interactions: saved with their chunk, clicked, and removed.
 */
@SuppressWarnings("unused")
public final class DisplayEntityTests {

    private DisplayEntityTests() {
    }

    @ScenarioTest(timeoutTicks = 100)
    public static void anItemDisplayIsSavedAndRemoved(final ScenarioTestHelper helper) {
        final World world = helper.world();
        load(world, Position.block(0, Y, 0));
        final ItemDisplay[] display = new ItemDisplay[1];
        helper.sequence()
                .execute(() -> {
                    display[0] = world.spawnItemDisplay(Location.of(world, 0.5, Y, 0.5, 90f, 0f), ItemStack.of(ItemKeys.DIAMOND, 1));
                    display[0].setTransform(ItemDisplay.Transform.FIXED);
                    display[0].setScale(Position.fine(0.5, 0.5, 0.5));
                    display[0].setTranslation(Position.fine(0, 1, 0));
                })
                .waitUntil(() -> world.entity(display[0].uuid()).isPresent(), "The display should join the world")
                .execute(() -> {
                    final AnvilEntitySerializer serializer = new AnvilEntitySerializer();
                    final ItemDisplay read = (ItemDisplay) serializer.fromNbt(
                            serializer.toNbt((AbstractEntity) display[0]), world, () -> server().entities().ids().allocate());
                    helper.assertTrue(read != null && read.uuid().equals(display[0].uuid())
                                    && read.item().equals(display[0].item())
                                    && read.transform() == ItemDisplay.Transform.FIXED
                                    && read.scale().x() == 0.5 && read.translation().y() == 1,
                            "A saved display should be read back as it was");
                    display[0].remove();
                })
                .waitUntil(() -> world.entity(display[0].uuid()).isEmpty(), "A removed display should leave the world")
                .build();
    }

    @ScenarioTest(timeoutTicks = 100)
    public static void aLeftClickOnAnInteractionIsTold(final ScenarioTestHelper helper) {
        final World world = helper.world();
        load(world, Position.block(0, Y, 0));
        final ServerPlayer player = (ServerPlayer) helper.summonPlayer("display_entity_guest",
                Location.of(world, 0.5, Y, 2.5, 180f, 0f), GameMode.SURVIVAL);
        final Interaction[] box = new Interaction[1];
        final AtomicInteger punches = new AtomicInteger();
        final Subscription[] subscription = new Subscription[1];
        helper.sequence()
                .execute(() -> box[0] = world.spawnInteraction(Location.of(world, 0.5, Y, 0.5, 0f, 0f), 1f, 1f))
                .waitUntil(() -> world.entity(box[0].uuid()).isPresent(), "The box should join the world")
                .execute(() -> {
                    subscription[0] = server().events().subscribe(PlayerAttackEntityEvent.class, event -> {
                        if (event.target() == box[0]) { // the bus is shared by every test
                            punches.incrementAndGet();
                        }
                    });
                    player.connection().mockReceive(new ServerboundAttackPacket(box[0].entityId()));
                })
                .waitUntil(() -> punches.get() == 1, "A left click on a box should fire the attack event")
                .execute(() -> {
                    subscription[0].unsubscribe();
                    box[0].remove();
                })
                .build();
    }
}
