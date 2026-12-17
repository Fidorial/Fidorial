package fr.euphyllia.fidorial.server.tests;

import fr.euphyllia.fidorial.server.entity.EntityTypes;
import fr.euphyllia.fidorial.server.entity.item.ServerItemEntity;
import fr.euphyllia.fidorial.server.entity.mob.AbstractMob;
import fr.euphyllia.fidorial.server.entity.mob.MobFactories;
import fr.euphyllia.fidorial.server.entity.player.ServerPlayer;
import fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.play.ClientboundSetEntityMotionPacket;
import fr.euphyllia.fidorial.server.world.ServerWorld;
import fr.fidorial.entity.Entity;
import fr.fidorial.entity.GameMode;
import fr.fidorial.item.ItemStack;
import fr.fidorial.math.Location;
import fr.fidorial.math.Position;
import fr.fidorial.registry.keys.ItemKeys;
import fr.fidorial.testing.ScenarioTestHelper;
import fr.fidorial.testing.annotation.ScenarioTest;
import fr.fidorial.world.World;

import java.util.concurrent.atomic.AtomicReference;

import static fr.euphyllia.fidorial.server.tests.BlockTestSupport.Y;
import static fr.euphyllia.fidorial.server.tests.BlockTestSupport.load;
import static fr.euphyllia.fidorial.server.tests.BlockTestSupport.server;

/**
 * The velocity of entities and the fall distance of players, which plugins read and set: stopping a
 * player and sparing them their fall after a teleport, or throwing an item.
 */
@SuppressWarnings("unused")
public final class EntityVelocityTests {

    private EntityVelocityTests() {
    }

    @ScenarioTest(timeoutTicks = 60)
    public static void theClientOfAPlayerIsToldTheVelocityItIsGiven(final ScenarioTestHelper helper) {
        final ServerPlayer player = (ServerPlayer) helper.summonPlayer("velocity_given",
                Location.of(helper.world(), 0.5, Y, 0.5, 0f, 0f), GameMode.SURVIVAL);
        helper.sequence()
                .execute(() -> {
                    player.connection().mockRecord();
                    player.setVelocity(0.125, 0.5, -0.25);
                    helper.assertTrue(player.velocityX() == 0.125 && player.velocityY() == 0.5 && player.velocityZ() == -0.25,
                            "Until its next move, the velocity of the player should be the one given, not ("
                                    + player.velocityX() + ", " + player.velocityY() + ", " + player.velocityZ() + ")");
                })
                .waitUntil(() -> player.connection().mockRecorded().stream()
                                .anyMatch(packet -> packet instanceof final ClientboundSetEntityMotionPacket motion
                                        && motion.entityId() == player.entityId() && motion.velocity().x() == 0.125
                                        && motion.velocity().y() == 0.5 && motion.velocity().z() == -0.25),
                        "The client of the player should be sent its new velocity")
                .build();
    }

    @ScenarioTest(timeoutTicks = 60)
    public static void aFallDistanceOfZeroSparesThePlayerTheLanding(final ScenarioTestHelper helper) {
        final ServerPlayer falling = (ServerPlayer) helper.summonPlayer("fall_kept",
                Location.of(helper.world(), 0.5, Y, 0.5, 0f, 0f), GameMode.SURVIVAL);
        final ServerPlayer spared = (ServerPlayer) helper.summonPlayer("fall_spared",
                Location.of(helper.world(), 4.5, Y, 0.5, 0f, 0f), GameMode.SURVIVAL);
        helper.sequence()
                .execute(() -> {
                    falling.setFallDistance(10.0);
                    helper.assertTrue(falling.fallDistance() == 10.0, "The fall distance should be the one set, not " + falling.fallDistance());
                    helper.assertTrue(falling.landAfterFall() == 7f, "Ten blocks of fall should deal seven points of damage on landing");
                    helper.assertTrue(falling.fallDistance() == 0.0, "Landing should end the fall");

                    spared.setFallDistance(10.0);
                    spared.setFallDistance(0.0);
                    helper.assertTrue(spared.landAfterFall() == 0f, "A player whose fall was reset should land unhurt");
                    helper.assertTrue(spared.health() == spared.maxHealth(), "A player whose fall was reset should keep their health");

                    spared.setFallDistance(-2.0);
                    helper.assertTrue(spared.fallDistance() == 0.0, "A negative fall distance should count as none");
                    helper.assertTrue(throwsIllegalArgument(() -> spared.setFallDistance(Double.NaN)),
                            "A fall distance that is not a number should be refused");
                })
                .build();
    }

    @ScenarioTest(timeoutTicks = 100)
    public static void anItemGivenAVelocitySlidesAlongIt(final ScenarioTestHelper helper) {
        final World world = helper.world();
        load(world, Position.block(2, Y, 2));
        final AtomicReference<ServerItemEntity> item = new AtomicReference<>();
        final double startX = 2.5;
        helper.sequence()
                .execute(() -> {
                    item.set(server().entities().dropItem((ServerWorld) world, startX, Y, 2.5, ItemStack.of(ItemKeys.STICK, 1),
                            0.0, 0.0, 0.0, 40, null));
                    item.get().setVelocity(0.5, 0.0, 0.0);
                    helper.assertTrue(item.get().velocityX() == 0.5, "The item should have the velocity given, not " + item.get().velocityX());
                    helper.assertTrue(throwsIllegalArgument(() -> item.get().setVelocity(Double.POSITIVE_INFINITY, 0.0, 0.0)),
                            "An infinite velocity should be refused");
                })
                .waitUntil(() -> item.get().location().x() > startX + 0.5, "Expected the item to slide east along its velocity")
                .build();
    }

    @ScenarioTest(timeoutTicks = 40)
    public static void anEntityTheServerDoesNotMoveKeepsStill(final ScenarioTestHelper helper) {
        final World world = helper.world();
        final Location at = Location.of(world, 6.5, Y, 6.5, 0f, 0f);
        load(world, Position.block(6, Y, 6));
        final AtomicReference<AbstractMob> horse = new AtomicReference<>();
        helper.sequence()
                .execute(() -> {
                    horse.set(MobFactories.create(EntityTypes.HORSE, server().entities().ids().allocate(), at));
                    server().entities().spawn(horse.get());
                })
                .waitUntil(() -> world.entity(horse.get().entityId()).isPresent(), "Expected the horse in the world")
                .execute(() -> {
                    final Entity still = horse.get();
                    still.setVelocity(1.0, 0.0, 0.0);
                    helper.assertTrue(still.velocityX() == 0.0, "An entity the server does not move should have no velocity");
                })
                .build();
    }

    private static boolean throwsIllegalArgument(final Runnable action) {
        try {
            action.run();
            return false;
        } catch (final IllegalArgumentException expected) {
            return true;
        }
    }
}
