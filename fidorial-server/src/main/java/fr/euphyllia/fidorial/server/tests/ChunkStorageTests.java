package fr.euphyllia.fidorial.server.tests;

import fr.euphyllia.fidorial.server.world.ServerWorld;
import fr.euphyllia.fidorial.server.world.anvil.RegionCompression;
import fr.euphyllia.fidorial.server.world.anvil.RegionConstants;
import fr.euphyllia.fidorial.server.world.chunk.AnvilChunkSerializer;
import fr.euphyllia.fidorial.server.world.chunk.BlockState;
import fr.euphyllia.fidorial.server.world.storage.ChunkStorage;
import fr.euphyllia.fidorial.server.world.storage.WorldPathsImpl;
import fr.fidorial.registry.keys.BiomeKeys;
import fr.fidorial.registry.keys.BlockTypeKeys;
import fr.fidorial.testing.ScenarioTestHelper;
import fr.fidorial.testing.annotation.ScenarioTest;
import fr.fidorial.world.Chunk;
import org.jspecify.annotations.Nullable;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.ByteBuffer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.IntStream;
import java.util.stream.Stream;

/// Chunks that cannot be read from their region file, as vanilla since 26.4-rc-1: they are generated again and saved
/// over the old data, which is copied first to `region/unreadable`. When that copy cannot be made, nothing is
/// overwritten and the chunk stays unloaded.
///
/// The chunks are in regions far away, written by hand: a frame announcing zlib data that is no zlib stream. Both
/// cases run in one test, one after the other: the second one replaces the `unreadable` directory by a file.
@SuppressWarnings("unused")
public final class ChunkStorageTests {

    /// `[length = 5][compression = zlib][4 bytes that are no zlib stream]`.
    private static final byte[] CORRUPTED_FRAME = {0, 0, 0, 5, RegionConstants.COMPRESSION_ZLIB,
            (byte) 0xDE, (byte) 0xAD, (byte) 0xBE, (byte) 0xEF};

    private ChunkStorageTests() {
    }

    @ScenarioTest(timeoutTicks = 200)
    public static void unreadableChunksAreCopiedBeforeBeingGeneratedAgain(final ScenarioTestHelper helper) {
        final ServerWorld world = (ServerWorld) helper.world();
        final Path regionDir = world.paths().directory().resolve("region");
        final Path unreadable = regionDir.resolve(ChunkStorage.UNREADABLE_DIRECTORY);
        final Path kept = regionDir.resolve(ChunkStorage.UNREADABLE_DIRECTORY + "-kept-by-test");

        final int regionX = 4000 + ThreadLocalRandom.current().nextInt(1000);
        final int regionZ = 4000 + ThreadLocalRandom.current().nextInt(1000);
        final int copiedX = regionX * RegionConstants.REGION_SIZE + 5;
        final int copiedZ = regionZ * RegionConstants.REGION_SIZE + 7;
        final int keptX = (regionX + 2) * RegionConstants.REGION_SIZE + 5;
        final int keptZ = regionZ * RegionConstants.REGION_SIZE + 7;
        final Path keptRegion = regionDir.resolve(RegionConstants.fileName(regionX + 2, regionZ));

        final AtomicReference<@Nullable CompletableFuture<Chunk>> loading = new AtomicReference<>();
        final AtomicReference<byte @Nullable []> keptBytes = new AtomicReference<>();
        helper.sequence()
                .execute(() -> {
                    writeRegion(regionDir.resolve(RegionConstants.fileName(regionX, regionZ)), copiedX, copiedZ);
                    loading.set(world.chunkAsync(copiedX, copiedZ));
                })
                .waitUntil(() -> done(loading), "The unreadable chunk should be generated again")
                .execute(() -> {
                    helper.assertFalse(future(loading).isCompletedExceptionally(),
                            "The unreadable chunk should load, generated again");
                    final List<Path> copies = copiesOf(unreadable, copiedX, copiedZ);
                    helper.assertTrue(copies.size() == 1, "One copy of the unreadable chunk should be kept, found " + copies);
                    final byte[] copy = read(copies.getFirst());
                    helper.assertTrue(copy.length == RegionConstants.SECTOR_BYTES,
                            "The copy should hold the sector of the chunk, but holds " + copy.length + " bytes");
                    helper.assertTrue(Arrays.equals(copy, 0, CORRUPTED_FRAME.length, CORRUPTED_FRAME, 0, CORRUPTED_FRAME.length),
                            "The copy should start with the frame of the chunk as it was stored");

                    // the copy can no longer be made: the chunk must not be generated over its data
                    move(unreadable, kept);
                    write(unreadable, new byte[0]);
                    writeRegion(keptRegion, keptX, keptZ);
                    keptBytes.set(read(keptRegion));
                    loading.set(world.chunkAsync(keptX, keptZ));
                })
                .waitUntil(() -> done(loading), "Loading the chunk that cannot be copied should end")
                .execute(() -> {
                    try {
                        helper.assertTrue(future(loading).isCompletedExceptionally(),
                                "A chunk that cannot be copied should not be generated again");
                        helper.assertTrue(world.chunkIfLoaded(keptX, keptZ).isEmpty(),
                                "A chunk that cannot be copied should stay unloaded");
                        helper.assertTrue(Arrays.equals(read(keptRegion), keptBytes.get()),
                                "The region file of a chunk that cannot be copied should be left as it is");
                    } finally {
                        delete(unreadable);
                        move(kept, unreadable);
                    }
                })
                .build();
    }

    /// Threads reading chunks from more region files than a storage keeps open: it closes some while others are
    /// in use, and no read fails meanwhile. One that fails has a chunk in good order generated again.
    @ScenarioTest(timeoutTicks = 600)
    public static void readingFromManyRegionFilesAtOnceNeverFails(final ScenarioTestHelper helper) {
        final ServerWorld world = (ServerWorld) helper.world();
        final ChunkStorage storage = new ChunkStorage(
                new WorldPathsImpl(world.paths().directory().resolve("many-regions")), new AnvilChunkSerializer(),
                BlockState.defaultOf(BlockTypeKeys.AIR), BiomeKeys.PLAINS, _ -> RegionCompression.ZLIB);
        final int regions = 400;
        final CompletableFuture<Void> reading = CompletableFuture.allOf(IntStream.range(0, 4)
                .mapToObj(_ -> CompletableFuture.runAsync(() -> {
                    for (int read = 0; read < 60_000; read++) {
                        final int region = ThreadLocalRandom.current().nextInt(regions);
                        try {
                            storage.load(world.dimension(), region * RegionConstants.REGION_SIZE, 0, world.minY(), world.height());
                        } catch (final IOException e) {
                            throw new UncheckedIOException(e);
                        }
                    }
                }, reader -> Thread.ofPlatform().start(reader)))
                .toArray(CompletableFuture<?>[]::new));
        helper.sequence()
                .waitUntil(reading::isDone, "The chunks should be read")
                .execute(() -> {
                    storage.close();
                    helper.assertFalse(reading.isCompletedExceptionally(),
                            "No read should fail, one did: " + (reading.isCompletedExceptionally() ? reading.exceptionNow() : ""));
                })
                .build();
    }

    private static CompletableFuture<Chunk> future(final AtomicReference<@Nullable CompletableFuture<Chunk>> loading) {
        final CompletableFuture<Chunk> future = loading.get();
        if (future == null) throw new IllegalStateException("No chunk is being loaded");
        return future;
    }

    private static boolean done(final AtomicReference<@Nullable CompletableFuture<Chunk>> loading) {
        return future(loading).isDone();
    }

    /// A region file holding one chunk, in the sector after the header: [#CORRUPTED_FRAME].
    private static void writeRegion(final Path file, final int chunkX, final int chunkZ) {
        final ByteBuffer region = ByteBuffer.allocate(RegionConstants.HEADER_BYTES + RegionConstants.SECTOR_BYTES);
        region.putInt(RegionConstants.headerIndex(chunkX, chunkZ) * Integer.BYTES, RegionConstants.HEADER_SECTORS << 8 | 1);
        region.put(RegionConstants.HEADER_BYTES, CORRUPTED_FRAME);
        try {
            Files.createDirectories(file.getParent());
            Files.write(file, region.array(), StandardOpenOption.CREATE_NEW, StandardOpenOption.WRITE);
        } catch (final IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    private static List<Path> copiesOf(final Path directory, final int chunkX, final int chunkZ) {
        final String prefix = "c." + chunkX + "." + chunkZ + ".";
        try (final Stream<Path> files = Files.list(directory)) {
            return files.filter(file -> file.getFileName().toString().startsWith(prefix)).toList();
        } catch (final IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    private static byte[] read(final Path file) {
        try {
            return Files.readAllBytes(file);
        } catch (final IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    private static void write(final Path file, final byte[] bytes) {
        try {
            Files.write(file, bytes);
        } catch (final IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    private static void move(final Path from, final Path to) {
        try {
            Files.move(from, to);
        } catch (final IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    private static void delete(final Path file) {
        try {
            Files.deleteIfExists(file);
        } catch (final IOException e) {
            throw new UncheckedIOException(e);
        }
    }
}
