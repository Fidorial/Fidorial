package fr.euphyllia.fidorial.server.tests;

import fr.euphyllia.fidorial.server.entity.item.ServerItemEntity;
import fr.euphyllia.fidorial.server.world.ServerWorld;
import fr.euphyllia.fidorial.server.world.block.blockentity.BlockEntity;
import fr.euphyllia.fidorial.server.world.chunk.BlockState;
import fr.euphyllia.fidorial.server.world.chunk.ChunkColumn;
import fr.fidorial.entity.ItemEntity;
import fr.fidorial.item.ItemStack;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.math.Position;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.registry.keys.BlockEntityTypeKeys;
import fr.fidorial.registry.keys.BlockTypeKeys;
import fr.fidorial.registry.keys.ItemKeys;
import fr.fidorial.testing.ScenarioTestHelper;
import fr.fidorial.testing.ScenarioTestSequence;
import fr.fidorial.testing.annotation.ScenarioTest;
import fr.fidorial.world.ChunkPos;
import fr.fidorial.world.block.BlockType;
import fr.fidorial.world.block.Blocks;
import net.kyori.adventure.nbt.CompoundBinaryTag;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Random;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

import static fr.euphyllia.fidorial.server.tests.BlockTestSupport.server;

/// What happens to a chunk is there once it is loaded again, whatever the moment the server saved and unloaded it.
///
/// It does both every few seconds, away from the thread that changes the chunk. Here another thread does nothing else,
/// while the test changes the same chunk over and over and looks at what became of it: a chunk nobody sees, so that it
/// may go at any moment.
@SuppressWarnings("unused")
public final class ChunkUnloadTests {

    /// A chunk of the region of the test, with nobody near.
    private static final ChunkPos CHUNK = new ChunkPos(3, 3);

    /// Above the ground of the test worlds, in that chunk.
    private static final BlockPosition BLOCK = Position.block(56, -30, 56);

    private static final List<TypedKey<BlockType>> BLOCKS = List.of(BlockTypeKeys.STONE, BlockTypeKeys.GOLD_BLOCK, BlockTypeKeys.GLOWSTONE);

    private ChunkUnloadTests() {
    }

    /// A change made while the chunk is being written may not be in what is written: it has to be saved again.
    @ScenarioTest(timeoutTicks = 1200)
    public static void aChangeMadeDuringASaveIsKept(final ScenarioTestHelper helper) {
        final ServerWorld world = (ServerWorld) helper.world();
        final Meanwhile saving = new Meanwhile(world::saveDirty);
        final Random random = new Random(1L);
        final int[] rounds = new int[1];
        final int[] lost = new int[1];
        helper.sequence().execute(saving::start).waitUntil(() -> {
            for (int round = 0; round < 8; round++) {
                // the first change has the chunk saved, the second comes meanwhile
                set(world, BlockTypeKeys.AIR);
                pause(random.nextInt(1_500));
                final TypedKey<BlockType> last = BLOCKS.get(rounds[0]++ % BLOCKS.size());
                set(world, last);
                pause(3_000);
                world.unloadChunkAsync(CHUNK).join();
                if (!isThere(world, last)) {
                    lost[0]++;
                }
            }
            helper.assertTrue(rounds[0] >= 400, "Changing the chunk 400 times");
        }).execute(() -> {
            saving.stop();
            helper.assertTrue(lost[0] == 0, lost[0] + " changes were lost of " + rounds[0]);
        }).build();
    }

    /// Nor does a chunk nobody uses go with a change made since it was found saved.
    @ScenarioTest(timeoutTicks = 1200)
    public static void aChangeMadeAsTheChunkGoesIsKept(final ScenarioTestHelper helper) {
        final ServerWorld world = (ServerWorld) helper.world();
        final Meanwhile unloading = new Meanwhile(() -> saveAndUnload(world).join());
        final Random random = new Random(2L);
        final int[] rounds = new int[1];
        final int[] lost = new int[1];
        final int[] gone = new int[1];
        helper.sequence().execute(() -> {
            set(world, BLOCKS.getLast());
            unloading.start();
        }).waitUntil(() -> {
            for (int round = 0; round < 12; round++) {
                gone[0] += world.isChunkLoaded(CHUNK.x(), CHUNK.z()) ? 0 : 1;
                if (!isThere(world, BLOCKS.get(Math.floorMod(rounds[0] - 1, BLOCKS.size())))) {
                    lost[0]++;
                }
                set(world, BLOCKS.get(rounds[0]++ % BLOCKS.size()));
                pause(random.nextInt(4_000));
            }
            helper.assertTrue(rounds[0] >= 2400 && gone[0] >= 50, "Changing the chunk 2400 times, unloaded " + gone[0] + " times");
        }).execute(() -> {
            unloading.stop();
            helper.assertTrue(lost[0] == 0, lost[0] + " changes were lost of " + rounds[0] + ", the chunk was unloaded " + gone[0] + " times");
        }).build();
    }

    /// The same goes for its entities: none is lost, doubled, or back to what it was before.
    @ScenarioTest(timeoutTicks = 1200)
    public static void anEntityIsNeitherLostNorDoubled(final ScenarioTestHelper helper) {
        final ServerWorld world = (ServerWorld) helper.world();
        final Meanwhile unloading = new Meanwhile(() -> saveAndUnload(world).join());
        final Random random = new Random(3L);
        final int[] rounds = new int[1];
        final int[] gone = new int[1];
        final List<String> wrong = new ArrayList<>();
        helper.sequence().execute(() -> {
            BlockTestSupport.load(world, BLOCK);
            stick(world);
            unloading.start();
        }).waitUntil(() -> {
            for (int round = 0; round < 12; round++) {
                gone[0] += world.isChunkLoaded(CHUNK.x(), CHUNK.z()) ? 0 : 1;
                BlockTestSupport.load(world, BLOCK);
                final List<ServerItemEntity> items = ItemEntityTests.items(world);
                final int expected = 1 + rounds[0] % 64;
                if (items.size() != 1 || items.getFirst().item().count() != expected) {
                    wrong.add(items.stream().map(item -> "x" + item.item().count()).toList() + " instead of x" + expected);
                }
                rounds[0]++;
                if (!items.isEmpty()) {
                    items.getFirst().setItem(ItemStack.of(ItemKeys.STICK, 1 + rounds[0] % 64));
                }
                pause(random.nextInt(4_000));
            }
            helper.assertTrue(rounds[0] >= 2400 && gone[0] >= 50, "Changing the item 2400 times, its chunk unloaded " + gone[0] + " times");
        }).execute(() -> {
            unloading.stop();
            helper.assertTrue(wrong.isEmpty(), "The item was wrong " + wrong.size() + " times of " + rounds[0] + ", its chunk unloaded "
                    + gone[0] + " times: " + wrong.stream().limit(5).toList());
        }).build();
    }

    /// A chunk nobody uses goes even if it never comes to rest, as one with a clock in it: it would stay for ever otherwise.
    /// The clock goes on once it is back.
    @ScenarioTest(timeoutTicks = 1200)
    public static void aChunkThatKeepsChangingGoes(final ScenarioTestHelper helper) {
        final ServerWorld world = (ServerWorld) helper.world();
        final AtomicReference<CompletableFuture<Integer>> unloading = new AtomicReference<>(CompletableFuture.completedFuture(0));
        final int[] ticks = new int[1];
        final int[] stayed = new int[1];
        final int[] stopped = new int[1];
        final int rounds = 50;
        final ScenarioTestSequence.Builder sequence = helper.sequence().execute(() -> {
            clock(world, "east", 0);
            clock(world, "west", 1);
        });
        for (int round = 0; round < rounds; round++) {
            sequence.waitUntil(() -> ++ticks[0] % 6 == 0, "The clock should run for a while").execute(() -> {
                stopped[0] += isRunning(world) ? 0 : 1;
                unloading.set(saveAndUnload(world));
            }).waitUntil(() -> unloading.get().isDone(), "The chunk should be unloaded").execute(() -> {
                stayed[0] += world.isChunkLoaded(CHUNK.x(), CHUNK.z()) ? 1 : 0;
                BlockTestSupport.load(world, BLOCK);
            });
        }
        sequence.execute(() -> helper.assertTrue(stayed[0] == 0 && stopped[0] == 0,
                "Of " + rounds + " times, the chunk stayed " + stayed[0] + " and its clock was at rest " + stopped[0])).build();
    }

    /// A chunk that cannot be written stays, with all that is in it, until it can be.
    @ScenarioTest(timeoutTicks = 200)
    public static void aChunkThatCannotBeWrittenStays(final ScenarioTestHelper helper) {
        final ServerWorld world = (ServerWorld) helper.world();
        final BlockEntity tooLarge = new BlockEntity(1, BLOCK.blockY(), 1, BlockEntityTypeKeys.BARREL,
                CompoundBinaryTag.builder().putByteArray("noise", noise(2 << 20)).build());
        final AtomicReference<CompletableFuture<Integer>> unloading = new AtomicReference<>(CompletableFuture.completedFuture(0));
        helper.sequence().execute(() -> {
            set(world, BlockTypeKeys.GOLD_BLOCK);
            stick(world);
            world.ticks().scheduleBlockTick(BLOCK, BlockTypeKeys.GOLD_BLOCK, 10_000);
            column(world).putBlockEntity(tooLarge);
            world.markDirty(CHUNK.x(), CHUNK.z());
            helper.assertFalse(world.unloadChunkAsync(CHUNK).join(), "A chunk that cannot be written should not be unloaded");
        }).waitUntil(() -> world.ticks().hasBlockTick(BLOCK, BlockTypeKeys.GOLD_BLOCK), "Its ticks should be scheduled again").execute(() -> {
            assertComplete(helper, world);
            helper.assertTrue(column(world).blockEntity(1, BLOCK.blockY(), 1) == tooLarge, "The chunk should be the same");
            unloading.set(saveAndUnload(world));
        }).waitUntil(() -> unloading.get().isDone(), "The chunks nobody uses should be unloaded").execute(() -> {
            assertComplete(helper, world);
            helper.assertTrue(column(world).removeBlockEntity(1, BLOCK.blockY(), 1) == tooLarge, "The chunk should have stayed");
            unloading.set(saveAndUnload(world));
        }).waitUntil(() -> unloading.get().isDone(), "It should be unloaded once it can be written").execute(() -> {
            helper.assertFalse(world.isChunkLoaded(CHUNK.x(), CHUNK.z()), "The chunk should be gone");
            BlockTestSupport.load(world, BLOCK);
        }).waitUntil(() -> world.ticks().hasBlockTick(BLOCK, BlockTypeKeys.GOLD_BLOCK), "Its ticks should be saved").execute(() -> assertComplete(helper, world)).build();
    }

    private static void assertComplete(final ScenarioTestHelper helper, final ServerWorld world) {
        helper.assertTrue(world.isChunkLoaded(CHUNK.x(), CHUNK.z()), "The chunk should be loaded");
        helper.assertTrue(isThere(world, BlockTypeKeys.GOLD_BLOCK), "The block should be there");
        helper.assertTrue(ItemEntityTests.items(world).size() == 1, "The item should be there once, not " + ItemEntityTests.items(world).size());
    }

    /// Does what the server does every few seconds.
    ///
    /// @return how many chunks are unloaded, once they are
    private static CompletableFuture<Integer> saveAndUnload(final ServerWorld world) {
        world.saveDirty();
        return world.unloadUnusedChunks();
    }

    /// {@return bytes that do not compress}
    private static byte[] noise(final int length) {
        final byte[] noise = new byte[length];
        ThreadLocalRandom.current().nextBytes(noise);
        return noise;
    }

    private static ChunkColumn column(final ServerWorld world) {
        return Objects.requireNonNull(world.loadedColumn(CHUNK.x(), CHUNK.z()));
    }

    private static void stick(final ServerWorld world) {
        server().entities().dropItem(world, 56.5, -29.0, 56.5, ItemStack.of(ItemKeys.STICK, 1), 0.0, 0.0, 0.0,
                ItemEntity.INFINITE_PICKUP_DELAY, null).setUnlimitedLifetime(true);
    }

    private static void clock(final ServerWorld world, final String facing, final int dx) {
        BlockTestSupport.set(world, BLOCK.offset(dx, 0, 0), Objects.requireNonNull(Blocks.data("minecraft:observer[facing=" + facing + "]")));
    }

    /// {@return whether a tick is pending for one of the observers of the clock}
    private static boolean isRunning(final ServerWorld world) {
        return world.ticks().hasBlockTick(BLOCK, BlockTypeKeys.OBSERVER)
                || world.ticks().hasBlockTick(BLOCK.offset(1, 0, 0), BlockTypeKeys.OBSERVER);
    }

    private static void set(final ServerWorld world, final TypedKey<BlockType> block) {
        server().worlds().blockEdits().set(world, BLOCK, BlockState.defaultOf(block), false);
    }

    private static boolean isThere(final ServerWorld world, final TypedKey<BlockType> block) {
        try {
            return world.getBlock(BLOCK.blockX(), BLOCK.blockY(), BLOCK.blockZ()).name().equals(BlockState.defaultOf(block).name());
        } catch (final IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    /// @param micros how long, in microseconds
    private static void pause(final int micros) {
        final long end = System.nanoTime() + TimeUnit.MICROSECONDS.toNanos(micros);
        while (System.nanoTime() < end) {
            Thread.onSpinWait();
        }
    }

    /// Something done over and over on a thread of its own.
    private static final class Meanwhile {

        private final AtomicBoolean stopped = new AtomicBoolean();
        private final Runnable action;

        Meanwhile(final Runnable action) {
            this.action = action;
        }

        void start() {
            Thread.ofPlatform().daemon().name("chunk-unload-test").start(() -> {
                final long end = System.nanoTime() + TimeUnit.MINUTES.toNanos(2L);
                while (!stopped.get() && System.nanoTime() < end) {
                    action.run();
                }
            });
        }

        void stop() {
            stopped.set(true);
        }
    }
}
