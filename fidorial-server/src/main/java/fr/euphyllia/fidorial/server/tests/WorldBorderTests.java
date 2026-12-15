package fr.euphyllia.fidorial.server.tests;

import fr.euphyllia.fidorial.server.FidorialServer;
import fr.euphyllia.fidorial.server.command.brigadier.argument.location.Vec2Argument;
import fr.euphyllia.fidorial.server.entity.player.ServerPlayer;
import fr.euphyllia.fidorial.server.network.protocol.packet.ClientboundPacket;
import fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.play.ClientboundInitializeBorderPacket;
import fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.play.ClientboundRespawnPacket;
import fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.play.ClientboundSetBorderLerpSizePacket;
import fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.play.ClientboundSetBorderSizePacket;
import fr.euphyllia.fidorial.server.network.protocol.packet.serverbound.play.ServerboundPlayerActionPacket;
import fr.euphyllia.fidorial.server.network.protocol.packet.serverbound.play.ServerboundUseItemOnPacket;
import fr.euphyllia.fidorial.server.network.serialization.PacketBuffer;
import fr.euphyllia.fidorial.server.world.ServerWorld;
import fr.euphyllia.fidorial.server.world.border.ServerWorldBorder;
import fr.euphyllia.fidorial.server.world.chunk.BlockState;
import fr.euphyllia.fidorial.server.world.storage.Dimension;
import fr.fidorial.command.CommandRegistry;
import fr.fidorial.command.CommandSource;
import fr.fidorial.entity.GameMode;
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
import fr.fidorial.world.WorldSpec;
import fr.fidorial.world.border.WorldBorder;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import net.kyori.adventure.key.Key;
import net.kyori.adventure.nbt.BinaryTagIO;
import net.kyori.adventure.nbt.CompoundBinaryTag;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

import static fr.euphyllia.fidorial.server.tests.BlockDropTests.TARGET;
import static fr.euphyllia.fidorial.server.tests.BlockDropTests.Y;

/**
 * The border of a world: its edges, its size changing over game ticks, how it is saved, what it
 * keeps players from doing, and the borders plugins show players in its place.
 */
@SuppressWarnings("unused")
public final class WorldBorderTests {

    /**
     * Next to {@link BlockDropTests#TARGET}, inside the borders that leave it out.
     */
    private static final BlockPosition INSIDE = Position.block(11, Y, 8);
    private static final int MAIN_HAND = 0;
    private static final int FACE_UP = 1;

    private WorldBorderTests() {
    }

    /**
     * Leaves {@link BlockDropTests#TARGET} out of the border and {@link #INSIDE} in it: x from 10 to
     * 16, z from 5 to 11.
     */
    private static void leaveTargetOut(final WorldBorder border) {
        border.setCenter(13.0, 8.0);
        border.setSize(6.0);
        border.setDamagePerBlock(0.0);
    }

    @ScenarioTest
    public static void borderHasTheEdgesOfItsCentreAndSize(final ScenarioTestHelper helper) {
        final WorldBorder border = helper.world().worldBorder();
        helper.assertTrue(border.size() == WorldBorder.MAX_SIZE && border.centerX() == 0.0 && border.centerZ() == 0.0,
                "A new world should have the widest border, centred on the origin, not " + border);

        border.setCenter(100.5, -40.0);
        border.setSize(20.0);
        helper.assertTrue(border.minX() == 90.5 && border.maxX() == 110.5 && border.minZ() == -50.0 && border.maxZ() == -30.0,
                "The edges should lie half the size away from the centre, not " + border.minX() + ".." + border.maxX()
                        + ", " + border.minZ() + ".." + border.maxZ());
        helper.assertTrue(border.contains(90.5, -50.0), "The lowest corner should be inside");
        helper.assertFalse(border.contains(110.5, -40.0), "The far edge should be outside, as in vanilla");
        helper.assertTrue(border.distanceToEdge(100.5, -40.0) == 10.0, "The centre should be half the size away from the edges");
        helper.assertTrue(border.distanceToEdge(115.5, -40.0) == -5.0, "A point outside should be a negative distance away");

        rejects(helper, () -> border.setSize(0.5), "a size under 1");
        rejects(helper, () -> border.setSize(Double.NaN), "a size that is no number");
        rejects(helper, () -> border.setCenter(WorldBorder.MAX_CENTER + 1.0, 0.0), "a centre past the edge of the world");
        rejects(helper, () -> border.setDamagePerBlock(-1.0), "a negative damage");
        rejects(helper, () -> border.setWarningTime(-1), "a negative warning time");
    }

    private static void rejects(final ScenarioTestHelper helper, final Runnable change, final String what) {
        try {
            change.run();
        } catch (final IllegalArgumentException expected) {
            return;
        }
        helper.fail("A world border should refuse " + what);
    }

    @ScenarioTest
    public static void sizeChangesEvenlyOverGameTicks(final ScenarioTestHelper helper) {
        final AtomicLong clock = new AtomicLong(1_000L);
        final ServerWorldBorder border = ServerWorldBorder.detached(clock::get);
        border.setSize(10.0);
        border.setSize(30.0, 40L);
        helper.assertTrue(border.size() == 10.0 && border.targetSize() == 30.0 && border.remainingTransitionTicks() == 40L,
                "A change of size should start from the size the border had, not " + border);

        clock.addAndGet(10L);
        helper.assertTrue(border.size() == 15.0 && border.remainingTransitionTicks() == 30L,
                "A quarter of the way, the border should be a quarter of the way through, not " + border);

        border.setSize(50.0, 10L);
        helper.assertTrue(border.size() == 15.0 && border.remainingTransitionTicks() == 10L,
                "A new change of size should start from where the previous one was, not " + border);

        clock.addAndGet(100L);
        helper.assertTrue(border.size() == 50.0 && border.remainingTransitionTicks() == 0L,
                "Once the change is over the border should keep its target size, not " + border);

        border.setSize(20.0, 0L);
        helper.assertTrue(border.size() == 20.0 && border.targetSize() == 20.0,
                "A change over no tick should happen at once, not " + border);
    }

    @ScenarioTest(timeoutTicks = 200)
    public static void worldBorderFollowsTheGameTimeOfItsWorld(final ScenarioTestHelper helper) {
        final WorldBorder border = helper.world().worldBorder();
        // long enough to still be under way however slowly the region of the test ticks
        final long longChange = 12_000L;
        helper.sequence()
                .execute(() -> {
                    border.setSize(10.0);
                    border.setSize(1000.0, longChange);
                })
                .waitUntil(() -> border.size() > 10.0 && border.remainingTransitionTicks() < longChange,
                        "The border of a world should grow while its world ticks")
                .execute(() -> border.setSize(20.0, 5L))
                .waitUntil(() -> border.size() == 20.0 && border.remainingTransitionTicks() == 0L,
                        "The border of a world should reach its size once the ticks are over")
                .build();
    }

    @ScenarioTest
    public static void borderIsSavedAsVanillaSavesIt(final ScenarioTestHelper helper) {
        final AtomicLong clock = new AtomicLong();
        final ServerWorldBorder border = ServerWorldBorder.detached(clock::get);
        border.setCenter(-1200.0, 345.5);
        border.setSize(100.0);
        border.setSize(40.0, 600L);
        border.setDamagePerBlock(0.5);
        border.setSafeZone(2.0);
        border.setWarningDistance(7);
        border.setWarningTime(120);
        clock.addAndGet(200L);
        try {
            final Path file = Files.createTempDirectory("fidorial-border").resolve(ServerWorldBorder.FILE_NAME);
            border.save(file);
            final CompoundBinaryTag data = BinaryTagIO.reader().readNamed(file, BinaryTagIO.Compression.GZIP).getValue()
                    .getCompound("data");
            helper.assertTrue(data.getDouble("center_x") == -1200.0 && data.getDouble("center_z") == 345.5,
                    "The centre should be saved under vanilla's names, not " + data);
            helper.assertTrue(Math.abs(data.getDouble("size") - 80.0) < 1e-9 && data.getLong("lerp_time") == 400L
                            && data.getDouble("lerp_target") == 40.0,
                    "The change under way should be saved with the ticks it has left, not " + data);
            helper.assertTrue(data.getDouble("damage_per_block") == 0.5 && data.getDouble("safe_zone") == 2.0
                            && data.getInt("warning_blocks") == 7 && data.getInt("warning_time") == 120,
                    "The damage and the warnings should be saved, not " + data);

            final AtomicLong laterClock = new AtomicLong(50_000L);
            final ServerWorldBorder restored = ServerWorldBorder.detached(laterClock::get);
            helper.assertTrue(restored.restore(file), "The saved border should be read back");
            helper.assertTrue(restored.centerX() == -1200.0 && restored.centerZ() == 345.5
                            && Math.abs(restored.size() - 80.0) < 1e-9 && restored.targetSize() == 40.0
                            && restored.remainingTransitionTicks() == 400L && restored.damagePerBlock() == 0.5
                            && restored.safeZone() == 2.0 && restored.warningDistance() == 7 && restored.warningTime() == 120,
                    "The restored border should go on where the saved one was, not " + restored);
        } catch (final IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    @ScenarioTest(timeoutTicks = 100)
    public static void playersSeeTheBorderTheyAreGiven(final ScenarioTestHelper helper) {
        final ServerPlayer islander = (ServerPlayer) helper.summonPlayer("border_islander",
                Location.of(helper.world(), 8.5, Y, 8.5, 0f, 0f), GameMode.CREATIVE);
        final ServerPlayer visitor = (ServerPlayer) helper.summonPlayer("border_visitor",
                Location.of(helper.world(), 8.5, Y, 4.5, 0f, 0f), GameMode.CREATIVE);
        final WorldBorder island = FidorialServer.getInstance().worlds().createWorldBorder();
        final WorldBorder worldBorder = helper.world().worldBorder();
        helper.sequence()
                .execute(() -> {
                    island.setCenter(8.0, 8.0);
                    island.setSize(32.0);
                    islander.connection().mockRecord();
                    visitor.connection().mockRecord();
                    islander.setWorldBorder(island);
                    helper.assertTrue(islander.worldBorder().orElse(null) == island && islander.effectiveWorldBorder() == island,
                            "The player should see the border given to them");
                    helper.assertTrue(visitor.effectiveWorldBorder() == worldBorder,
                            "A player given no border should see the one of their world");
                })
                .waitUntil(() -> sent(islander, ClientboundInitializeBorderPacket.class).stream()
                                .anyMatch(packet -> packet.centerX() == 8.0 && packet.newSize() == 32.0),
                        "The border given to a player should be sent to them whole")
                .execute(() -> {
                    island.setSize(64.0);
                    worldBorder.setSize(1000.0);
                    // a change of the given border reaches the islander only, one of the world the visitor only
                    island.setSize(128.0, 20L);
                })
                .waitUntil(() -> sent(islander, ClientboundSetBorderLerpSizePacket.class).stream()
                                .anyMatch(packet -> packet.newSize() == 128.0)
                                && sent(visitor, ClientboundSetBorderSizePacket.class).stream()
                                .anyMatch(packet -> packet.size() == 1000.0),
                        "The changes of a border should reach the players who see it")
                .execute(() -> {
                    helper.assertTrue(sent(islander, ClientboundSetBorderSizePacket.class).stream()
                                    .anyMatch(packet -> packet.size() == 64.0)
                                    && sent(islander, ClientboundSetBorderSizePacket.class).stream()
                                    .noneMatch(packet -> packet.size() == 1000.0),
                            "The islander should see the changes of their border, and not those of the world");
                    helper.assertTrue(sent(visitor, ClientboundSetBorderSizePacket.class).stream()
                                    .noneMatch(packet -> packet.size() == 64.0)
                                    && sent(visitor, ClientboundSetBorderLerpSizePacket.class).isEmpty(),
                            "The visitor should not see the border given to someone else");
                    rejects(helper, () -> islander.setWorldBorder(worldBorder), "the border of a world given to a player");
                    islander.connection().mockRecord();
                    islander.setWorldBorder(null);
                    helper.assertTrue(islander.worldBorder().isEmpty(), "Taking the border back should leave the player none");
                })
                .waitUntil(() -> sent(islander, ClientboundInitializeBorderPacket.class).stream()
                                .anyMatch(packet -> packet.newSize() == 1000.0),
                        "A player given no border any more should be sent the one of their world")
                .execute(() -> {
                    islander.connection().mockRecord();
                    island.setSize(256.0);
                    worldBorder.setSize(2000.0);
                })
                .waitUntil(() -> sent(islander, ClientboundSetBorderSizePacket.class).stream()
                                .anyMatch(packet -> packet.size() == 2000.0),
                        "A player who sees the border of their world again should follow its changes")
                .execute(() -> helper.assertTrue(sent(islander, ClientboundSetBorderSizePacket.class).stream()
                                .noneMatch(packet -> packet.size() == 256.0),
                        "A border taken back should no longer reach the player"))
                .build();
    }

    @ScenarioTest(timeoutTicks = 100)
    public static void changingWorldsResendsTheBorder(final ScenarioTestHelper helper) {
        final World destination = world("border_destination");
        final ServerPlayer player = (ServerPlayer) helper.summonPlayer("border_traveller",
                Location.of(helper.world(), 0.5, 65, 0.5, 0f, 0f), GameMode.CREATIVE);
        final AtomicReference<CompletableFuture<Boolean>> teleport = new AtomicReference<>();
        helper.sequence()
                .execute(() -> {
                    destination.worldBorder().setCenter(7.0, -3.0);
                    destination.worldBorder().setSize(77.0);
                    player.connection().mockRecord();
                    teleport.set(player.teleport(Location.of(destination, 9.5, 70, 9.5, 0f, 0f)));
                })
                .waitUntil(() -> teleport.get().isDone(), "Expected the teleport to complete")
                .waitUntil(() -> {
                    final List<ClientboundPacket<?>> sent = player.connection().mockRecorded();
                    int respawn = -1;
                    for (int index = 0; index < sent.size(); index++) {
                        if (sent.get(index) instanceof ClientboundRespawnPacket) {
                            respawn = index;
                        }
                        if (respawn >= 0 && sent.get(index) instanceof final ClientboundInitializeBorderPacket border
                                && border.centerX() == 7.0 && border.centerZ() == -3.0 && border.newSize() == 77.0) {
                            return true;
                        }
                    }
                    return false;
                }, "The border of the new world should be sent after the respawn packet")
                .build();
    }

    @ScenarioTest(timeoutTicks = 200)
    public static void standingOutsideTheBorderHurts(final ScenarioTestHelper helper) {
        final WorldBorder border = helper.world().worldBorder();
        final ServerPlayer player = (ServerPlayer) helper.summonPlayer("border_outsider",
                Location.of(helper.world(), 8.5, Y, 8.5, 0f, 0f), GameMode.SURVIVAL);
        helper.sequence()
                .execute(() -> {
                    border.setCenter(-100.0, 8.0);
                    border.setSize(10.0);
                    border.setSafeZone(0.0);
                    border.setDamagePerBlock(0.01);
                })
                .waitUntil(() -> player.health() < player.maxHealth(),
                        "A player standing past the safe zone should be hurt by the border")
                .build();
    }

    @ScenarioTest(timeoutTicks = 100)
    public static void blocksOutsideTheBorderCannotBePlaced(final ScenarioTestHelper helper) {
        final ServerPlayer player = BlockDropTests.player(helper, "border_mason", GameMode.CREATIVE,
                ItemStack.of(ItemKeys.COBBLESTONE, 64));
        helper.sequence()
                .execute(() -> {
                    leaveTargetOut(helper.world().worldBorder());
                    placeOnTopOf(player, TARGET.relative(BlockFace.DOWN));
                    placeOnTopOf(player, INSIDE.relative(BlockFace.DOWN));
                })
                // the clicks are handled in order: once the second placed its block, the first was refused
                .waitUntil(() -> helper.assertBlockAt(INSIDE, BlockTypeKeys.COBBLESTONE))
                .execute(() -> helper.assertBlockAt(TARGET, BlockTypeKeys.AIR))
                .build();
    }

    @ScenarioTest(timeoutTicks = 100)
    public static void blocksOutsideTheBorderCannotBeBroken(final ScenarioTestHelper helper) {
        final ServerPlayer player = BlockDropTests.player(helper, "border_breaker", GameMode.CREATIVE, ItemStack.EMPTY);
        final ServerWorld world = (ServerWorld) helper.world();
        helper.sequence()
                .execute(() -> {
                    try {
                        world.setBlock(TARGET.blockX(), TARGET.blockY(), TARGET.blockZ(), BlockState.defaultOf(BlockTypeKeys.STONE));
                        world.setBlock(INSIDE.blockX(), INSIDE.blockY(), INSIDE.blockZ(), BlockState.defaultOf(BlockTypeKeys.STONE));
                    } catch (final IOException e) {
                        throw new UncheckedIOException(e);
                    }
                    leaveTargetOut(world.worldBorder());
                    startBreaking(player, TARGET);
                    startBreaking(player, INSIDE);
                })
                .waitUntil(() -> helper.assertBlockAt(INSIDE, BlockTypeKeys.AIR))
                .execute(() -> helper.assertBlockAt(TARGET, BlockTypeKeys.STONE))
                .build();
    }

    @ScenarioTest(timeoutTicks = 200)
    public static void commandChangesTheBorderOfTheWorldOfItsSource(final ScenarioTestHelper helper) {
        final FidorialServer server = FidorialServer.getInstance();
        final WorldBorder border = helper.world().worldBorder();
        final CommandSource source = CommandSource.of(server.console()).at(Location.of(helper.world(), 0.5, Y, 0.5, 0f, 0f));
        final AtomicReference<CompletableFuture<List<CommandRegistry.CommandResult>>> run = new AtomicReference<>();
        helper.sequence()
                .execute(() -> run.set(dispatch(server, source,
                        "worldborder set 100",
                        "worldborder add 25",
                        "worldborder get",
                        "worldborder center 10 -20",
                        "worldborder damage amount 1.5",
                        "worldborder damage buffer 3",
                        "worldborder warning distance 9",
                        "worldborder warning time 10s",
                        "worldborder set 0.5")))
                .waitUntil(() -> run.get().isDone(), "Expected the commands to run")
                .execute(() -> {
                    final List<CommandRegistry.CommandResult> results = run.get().join();
                    helper.assertTrue(results.get(2).returnValue() == 125,
                            "/worldborder get should give the size, not " + results.get(2).returnValue());
                    helper.assertTrue(border.size() == 125.0,
                            "/worldborder add should add to the size set before, not give " + border.size());
                    helper.assertTrue(border.centerX() == 10.5 && border.centerZ() == -19.5,
                            "Whole coordinates should move the centre to the middle of their block, not "
                                    + border.centerX() + ", " + border.centerZ());
                    helper.assertTrue(border.damagePerBlock() == 1.5 && border.safeZone() == 3.0,
                            "/worldborder damage should set the damage and the buffer, not " + border.damagePerBlock()
                                    + " and " + border.safeZone());
                    helper.assertTrue(border.warningDistance() == 9 && border.warningTime() == 200,
                            "/worldborder warning should set the distance and the time in ticks, not "
                                    + border.warningDistance() + " and " + border.warningTime());
                    helper.assertTrue(results.get(8).returnValue() == 0,
                            "A border smaller than a block should be refused");
                    helper.assertTrue(server.worlds().manager().dimension(Dimension.OVERWORLD).worldBorder().size() == WorldBorder.MAX_SIZE,
                            "The command should only change the border of the world of its source");
                    run.set(dispatch(server, source, "worldborder center 10.25 ~", "worldborder set 50 100"));
                })
                .waitUntil(() -> run.get().isDone(), "Expected the commands to run")
                .execute(() -> {
                    helper.assertTrue(border.centerX() == 10.25 && border.centerZ() == 0.5,
                            "Decimals and relative coordinates should be taken as they are, not "
                                    + border.centerX() + ", " + border.centerZ());
                    helper.assertTrue(border.targetSize() == 50.0 && border.remainingTransitionTicks() > 0L
                                    && border.remainingTransitionTicks() <= 100L,
                            "/worldborder set with a time should shrink the border over those ticks, not " + border);
                })
                .build();
    }

    /**
     * Since 26.4 the client reads an {@code auto_center} flag after a {@code minecraft:vec2}: without
     * it, the whole command tree of an operator fails to decode and the client disconnects.
     */
    @ScenarioTest
    public static void centreArgumentIsSentAsVanillaSendsIt(final ScenarioTestHelper helper) {
        final Vec2Argument.Info info = new Vec2Argument.Info();
        final ByteBuf out = Unpooled.buffer();
        info.codec().write(new PacketBuffer(out), info.access(Vec2Argument.vec2()));
        helper.assertTrue(out.readableBytes() == 1 && out.getByte(0) == 1,
                "A vec2 argument should be sent with its auto_center flag set, not " + out.readableBytes() + " byte(s)");
    }

    private static CompletableFuture<List<CommandRegistry.CommandResult>> dispatch(final FidorialServer server,
                                                                                   final CommandSource source,
                                                                                   final String... commands) {
        CompletableFuture<List<CommandRegistry.CommandResult>> chain = CompletableFuture.completedFuture(List.of());
        for (final String command : commands) {
            chain = chain.thenCompose(done -> server.commands().dispatchAsyncResult(source, command)
                    .thenApply(result -> {
                        final List<CommandRegistry.CommandResult> all = new ArrayList<>(done);
                        all.add(result);
                        return all;
                    }));
        }
        return chain;
    }

    private static void placeOnTopOf(final ServerPlayer player, final BlockPosition clicked) {
        player.connection().mockReceive(new ServerboundUseItemOnPacket(MAIN_HAND, clicked, FACE_UP, 0.5f, 1.0f, 0.5f, false, 0));
    }

    private static void startBreaking(final ServerPlayer player, final BlockPosition position) {
        player.connection().mockReceive(new ServerboundPlayerActionPacket(
                ServerboundPlayerActionPacket.START_DESTROY_BLOCK, position, FACE_UP, 0));
    }

    private static <P> List<P> sent(final ServerPlayer player, final Class<P> type) {
        return player.connection().mockRecorded().stream().filter(type::isInstance).map(type::cast).toList();
    }

    private static World world(final String name) {
        final FidorialServer server = FidorialServer.getInstance();
        final Key key = Key.key("scenario_test", name);
        final World world = server.worlds().manager().world(key);
        return world != null ? world : server.worlds().create(WorldSpec.builder(key).build());
    }
}
