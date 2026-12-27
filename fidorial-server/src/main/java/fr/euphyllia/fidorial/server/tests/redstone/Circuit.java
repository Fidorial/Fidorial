package fr.euphyllia.fidorial.server.tests.redstone;

import fr.euphyllia.fidorial.server.entity.AbstractEntity;
import fr.euphyllia.fidorial.server.entity.item.ServerItemEntity;
import fr.euphyllia.fidorial.server.entity.mob.AbstractMovingMob;
import fr.euphyllia.fidorial.server.entity.mob.MobFactories;
import fr.euphyllia.fidorial.server.entity.player.ServerPlayer;
import fr.euphyllia.fidorial.server.entity.projectile.ArrowEntity;
import fr.euphyllia.fidorial.server.network.protocol.packet.ClientboundPacket;
import fr.euphyllia.fidorial.server.tests.BlockTestSupport;
import fr.euphyllia.fidorial.server.world.ChunkViewSource;
import fr.euphyllia.fidorial.server.world.ServerWorld;
import fr.fidorial.entity.EntityType;
import fr.fidorial.entity.GameMode;
import fr.fidorial.entity.ItemEntity;
import fr.fidorial.item.ItemStack;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.math.Location;
import fr.fidorial.math.Position;
import fr.fidorial.registry.RegistryKey;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.registry.data.Item;
import fr.fidorial.registry.keys.ItemKeys;
import fr.fidorial.testing.ScenarioTestHelper;
import fr.fidorial.testing.ScenarioTestSequence;
import fr.fidorial.world.BlockFace;
import fr.fidorial.world.ChunkPos;
import fr.fidorial.world.block.BlockData;
import fr.fidorial.world.block.BlockType;
import fr.fidorial.world.block.Blocks;
import fr.fidorial.world.redstone.RedstoneBehaviour;
import fr.fidorial.world.redstone.RedstoneWorld;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.longs.LongSet;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NavigableMap;
import java.util.Objects;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Consumer;
import java.util.function.IntConsumer;

import static fr.euphyllia.fidorial.server.tests.BlockTestSupport.Y;
import static fr.euphyllia.fidorial.server.tests.BlockTestSupport.server;

/// A circuit on the floor of a test world, and a stopwatch to follow it, one game tick after the
/// other.
///
/// Blocks are written the way commands do, `repeater[delay=2,facing=north]`, at coordinates
/// counted from the first layer of air of the world. They stay near its origin, so that the thread
/// running the test owns them all.
///
/// The steps of a game tick run once all the rest of it did: what they do counts as done by a player
/// at the end of that game tick. A repeater set to two game ticks and powered [at][#at] `0` is on
/// at `2`, and a piston starts moving at `1`.
@SuppressWarnings("unused")
final class Circuit {

    /// How many chunks around the origin are loaded, and stay so: blocks near a chunk that is not wait for it.
    private static final int AROUND = 2;

    /// How many players were called in, so that no two tests share one.
    private static final AtomicInteger BUILDERS = new AtomicInteger();

    private final ScenarioTestHelper helper;
    private final ServerWorld world;
    private final NavigableMap<Integer, List<Runnable>> steps = new TreeMap<>();
    private @Nullable ServerPlayer builder;

    Circuit(final ScenarioTestHelper helper) {
        this.helper = helper;
        this.world = (ServerWorld) helper.world();
        at(0, () -> {
            final LongSet around = new LongOpenHashSet();
            for (int chunkX = -AROUND; chunkX <= AROUND; chunkX++) {
                for (int chunkZ = -AROUND; chunkZ <= AROUND; chunkZ++) {
                    pos(chunkX << 4, 0, chunkZ << 4);
                    around.add(ChunkPos.chunkKey(chunkX, chunkZ));
                }
            }
            world.addViewer(new Spectator(around));
        });
    }

    ServerWorld world() {
        return world;
    }

    RedstoneWorld redstone() {
        return BlockTestSupport.redstone(world);
    }

    /// {@return a position, counted from the first layer of air}, in a chunk loaded if it was not
    BlockPosition pos(final int x, final int y, final int z) {
        final BlockPosition position = Position.block(x, Y + y, z);
        BlockTestSupport.load(world, position);
        return position;
    }

    /// {@return the middle of a position, moved up}
    Location middle(final int x, final double y, final int z) {
        return Location.of(world, x + 0.5, Y + y, z + 0.5);
    }

    static TypedKey<BlockType> key(final String name) {
        return TypedKey.withRegistry(RegistryKey.BLOCK, "minecraft:" + name);
    }

    private static BlockData parse(final String state) {
        return Objects.requireNonNull(Blocks.data("minecraft:" + state), () -> "Unknown block " + state);
    }

    /// Puts a block in a given state down, as a command does.
    Circuit set(final int x, final int y, final int z, final String state) {
        BlockTestSupport.set(world, pos(x, y, z), parse(state));
        return this;
    }

    /// Fills a box with a block.
    Circuit fill(final int fromX, final int fromY, final int fromZ, final int toX, final int toY, final int toZ, final String state) {
        for (int y = fromY; y <= toY; y++) {
            for (int x = fromX; x <= toX; x++) {
                for (int z = fromZ; z <= toZ; z++) {
                    set(x, y, z, state);
                }
            }
        }
        return this;
    }

    /// Gives a type of block of no use to redstone something to do. It does it in every world: each test needs a type of its
    /// own, as they run side by side.
    void attach(final String block, final RedstoneBehaviour behaviour) {
        server().registries().redstone().attachVanilla(key(block), behaviour);
    }

    /// Has a type of block do something each time a neighbour of it changes in this world.
    void onUpdate(final String block, final Consumer<BlockPosition> action) {
        attach(block, new RedstoneBehaviour() {
            @Override
            public void neighborChanged(final RedstoneWorld changed, final BlockPosition position, final BlockData state,
                                        final TypedKey<BlockType> source) {
                if (changed.world() == world) {
                    action.accept(position);
                }
            }
        });
    }

    /// Lays dust, which takes its shape from what is around it, as a player does.
    Circuit dust(final int x, final int y, final int z) {
        return place(x, y, z, "redstone_wire", BlockFace.UP, 0f, 90f);
    }

    /// Lays a line of dust along X.
    Circuit dustLine(final int fromX, final int toX, final int y, final int z) {
        for (int x = fromX; x <= toX; x++) {
            dust(x, y, z);
        }
        return this;
    }

    /// Places a block as a player clicking a face of its neighbour and looking somewhere does.
    Circuit place(final int x, final int y, final int z, final String block, final BlockFace clicked, final float yaw, final float pitch) {
        final BlockData placed = placement(x, y, z, block, clicked, yaw, pitch);
        helper.assertTrue(placed != null, block + " could not be placed at " + x + " " + y + " " + z);
        BlockTestSupport.set(world, pos(x, y, z), placed);
        return this;
    }

    /// {@return the state a block takes when a player places it, `null` when it cannot be there}
    @Nullable BlockData placement(final int x, final int y, final int z, final String block, final BlockFace clicked,
                                  final float yaw, final float pitch) {
        return BlockTestSupport.placement(world, pos(x, y, z), key(block), clicked, yaw, pitch);
    }

    /// Uses a block as a player clicking it does.
    ///
    /// @return whether the block did something of it
    boolean use(final int x, final int y, final int z) {
        final BlockData state = state(x, y, z);
        return server().registries().blocks().behaviour(state.key()).orElseThrow().use(player(), pos(x, y, z), state);
    }

    /// {@return a player in creative mode, standing a few blocks north of the origin}
    ServerPlayer player() {
        ServerPlayer player = builder;
        if (player == null) {
            player = (ServerPlayer) helper.summonPlayer("Builder" + BUILDERS.incrementAndGet(), Location.of(world, 0.5, Y, -3.5), GameMode.CREATIVE);
            builder = player;
        }
        return player;
    }

    BlockData state(final int x, final int y, final int z) {
        return BlockTestSupport.at(world, pos(x, y, z));
    }

    /// {@return a property of a block, as commands write it}
    String property(final int x, final int y, final int z, final String property) {
        return properties(state(x, y, z).asString()).getOrDefault(property, "none");
    }

    /// {@return the power of the dust at a position}
    int power(final int x, final int y, final int z) {
        return Integer.parseInt(property(x, y, z, "power"));
    }

    private static Map<String, String> properties(final String state) {
        final Map<String, String> properties = new TreeMap<>();
        final int bracket = state.indexOf('[');
        if (bracket >= 0) {
            for (final String pair : state.substring(bracket + 1, state.length() - 1).split(",")) {
                final int equals = pair.indexOf('=');
                properties.put(pair.substring(0, equals), pair.substring(equals + 1));
            }
        }
        return properties;
    }

    /// {@return `true` if a block is of a type and has the properties written with it}, whatever
    /// the others are
    boolean is(final int x, final int y, final int z, final String expected) {
        final String actual = state(x, y, z).asString();
        final int bracket = expected.indexOf('[');
        final String type = bracket < 0 ? expected : expected.substring(0, bracket);
        return actual.equals("minecraft:" + type) || actual.startsWith("minecraft:" + type + "[")
                && properties(actual).entrySet().containsAll(properties(expected).entrySet());
    }

    /// Fails the test unless a block [is][#is] what it should be.
    Circuit expect(final int x, final int y, final int z, final String expected) {
        helper.assertTrue(is(x, y, z, expected), "Expected " + expected + " at " + x + " " + y + " " + z
                + " but found " + state(x, y, z).asString());
        return this;
    }

    /// Fails the test unless the dust at a position carries a given power.
    Circuit expectPower(final int x, final int y, final int z, final int expected) {
        helper.assertTrue(power(x, y, z) == expected, "Expected a power of " + expected + " at " + x + " " + y + " " + z
                + " but found " + power(x, y, z));
        return this;
    }

    Circuit check(final boolean condition, final String message) {
        helper.assertTrue(condition, message);
        return this;
    }

    /// Drops an item at the middle of a position, without any speed.
    ServerItemEntity item(final int x, final double y, final int z, final TypedKey<Item> item) {
        final Location at = middle(x, y, z);
        return server().entities().dropItem(world, at.x(), at.y(), at.z(), ItemStack.of(item), 0.0, 0.0, 0.0,
                ItemEntity.INFINITE_PICKUP_DELAY, null);
    }

    /// Puts a mob without a will of its own at the middle of a position.
    AbstractMovingMob mob(final int x, final double y, final int z, final EntityType type) {
        final AbstractMovingMob mob = (AbstractMovingMob) MobFactories.create(type, server().entities().ids().allocate(), middle(x, y, z));
        mob.goals().clear();
        server().entities().spawn(mob);
        return mob;
    }

    /// Shoots an arrow from a point, along an axis.
    ArrowEntity arrow(final double x, final double y, final double z, final double dx, final double dy, final double dz) {
        final ArrowEntity arrow = new ArrowEntity(server().entities().ids().allocate(), Location.of(world, x, Y + y, z), null,
                ItemStack.EMPTY, ItemStack.of(ItemKeys.ARROW));
        arrow.launch(dx, dy, dz, 2.0, 0.0);
        server().entities().spawn(arrow);
        return arrow;
    }

    /// {@return the entities of a class in the world, those removed left out}
    <T> List<T> entities(final Class<T> type) {
        final List<T> found = new ArrayList<>();
        for (final AbstractEntity entity : world.entityManager().all()) {
            if (type.isInstance(entity) && !entity.isRemoved()) {
                found.add(type.cast(entity));
            }
        }
        return found;
    }

    /// {@return how many items of a type lie in the world}
    int dropped(final TypedKey<Item> item) {
        return entities(ItemEntity.class).stream().filter(entity -> entity.item().id().equals(item)).mapToInt(entity -> entity.item().count()).sum();
    }

    /// Runs a step at the end of a game tick, `0` being the one the test starts in.
    Circuit at(final int tick, final Runnable step) {
        steps.computeIfAbsent(tick, _ -> new ArrayList<>()).add(() -> {
            try {
                step.run();
            } catch (final RuntimeException failure) {
                throw failure.getMessage() == null ? failure : named(failure, tick);
            }
        });
        return this;
    }

    private RuntimeException named(final RuntimeException failure, final int tick) {
        try {
            helper.fail(String.format(Locale.ROOT, "[game tick %d] %s", tick, failure.getMessage()));
        } catch (final RuntimeException named) {
            named.initCause(failure);
            return named;
        }
        return failure;
    }

    /// Runs a step at the end of every game tick from one to another, both included.
    Circuit during(final int from, final int to, final IntConsumer step) {
        for (int tick = from; tick <= to; tick++) {
            final int current = tick;
            at(tick, () -> step.accept(current));
        }
        return this;
    }

    /// Starts the stopwatch. The test passes once the last step ran.
    void run() {
        final ScenarioTestSequence.Builder sequence = helper.sequence();
        final int[] now = new int[1];
        steps.forEach((tick, due) -> {
            sequence.waitUntil(() -> {
                if (now[0] < tick) {
                    now[0]++;
                    helper.fail("Waiting for game tick " + tick);
                }
            });
            due.forEach(sequence::execute);
        });
        sequence.build();
    }

    /// Keeps chunks loaded, as a player seeing them does: the server unloads the others every few seconds.
    private record Spectator(LongSet chunks) implements ChunkViewSource {

        @Override
        public void collectViewedChunks(final LongSet target) {
            target.addAll(chunks);
        }

        @Override
        public boolean isViewing(final long chunkKey) {
            return chunks.contains(chunkKey);
        }

        @Override
        public void send(final ClientboundPacket<?> packet) {
        }
    }
}
