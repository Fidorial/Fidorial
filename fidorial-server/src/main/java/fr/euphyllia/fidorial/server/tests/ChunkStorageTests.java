package fr.euphyllia.fidorial.server.tests;

import fr.euphyllia.fidorial.server.VersionConstants;
import fr.euphyllia.fidorial.server.world.ServerWorld;
import fr.euphyllia.fidorial.server.world.anvil.RegionCompression;
import fr.euphyllia.fidorial.server.world.anvil.RegionConstants;
import fr.euphyllia.fidorial.server.world.anvil.RegionFile;
import fr.euphyllia.fidorial.server.world.chunk.AnvilChunkSerializer;
import fr.euphyllia.fidorial.server.world.chunk.BlockState;
import fr.euphyllia.fidorial.server.world.entity.AnvilEntitySerializer;
import fr.euphyllia.fidorial.server.world.storage.ChunkStorage;
import fr.euphyllia.fidorial.server.world.storage.WorldPathsImpl;
import fr.euphyllia.fidorial.server.world.storage.util.BinaryTags;
import fr.fidorial.registry.keys.BiomeKeys;
import fr.fidorial.registry.keys.BlockTypeKeys;
import fr.fidorial.testing.ScenarioTestHelper;
import fr.fidorial.testing.annotation.ScenarioTest;
import fr.fidorial.world.Chunk;
import fr.fidorial.world.ChunkPos;
import net.kyori.adventure.nbt.BinaryTagTypes;
import net.kyori.adventure.nbt.CompoundBinaryTag;
import net.kyori.adventure.nbt.ListBinaryTag;
import org.jspecify.annotations.Nullable;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.ByteBuffer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.IntStream;
import java.util.stream.Stream;

/// Chunks that cannot be read from their region file, as vanilla since 26.4-rc-1: they are generated again and saved
/// over the old data, which is copied first to `region/unreadable`. When that copy cannot be made, nothing is
/// overwritten and the chunk stays unloaded. It is the same for their entities, in `entities/unreadable`.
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
        assertCopiedBeforeBeingLost(helper, "region");
    }

    @ScenarioTest(timeoutTicks = 200)
    public static void unreadableEntitiesAreCopiedBeforeTheChunkGoesWithoutThem(final ScenarioTestHelper helper) {
        assertCopiedBeforeBeingLost(helper, "entities");
    }

    private static void assertCopiedBeforeBeingLost(final ScenarioTestHelper helper, final String regions) {
        final ServerWorld world = (ServerWorld) helper.world();
        final Path regionDir = world.paths().directory().resolve(regions);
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
                .waitUntil(() -> done(loading), "Loading the unreadable chunk should end")
                .execute(() -> {
                    helper.assertFalse(future(loading).isCompletedExceptionally(),
                            "The chunk should load without what is unreadable");
                    final List<Path> copies = copiesOf(unreadable, copiedX, copiedZ);
                    helper.assertTrue(copies.size() == 1, "One copy of the unreadable chunk should be kept, found " + copies);
                    final byte[] copy = read(copies.getFirst());
                    helper.assertTrue(copy.length == RegionConstants.SECTOR_BYTES,
                            "The copy should hold the sector of the chunk, but holds " + copy.length + " bytes");
                    helper.assertTrue(Arrays.equals(copy, 0, CORRUPTED_FRAME.length, CORRUPTED_FRAME, 0, CORRUPTED_FRAME.length),
                            "The copy should start with the frame of the chunk as it was stored");

                    // the copy can no longer be made: nothing may be saved over the data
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
                                "A chunk that cannot be copied should not load");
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

    /// Entities the server cannot read, invalid or of a type it does not have, cost neither the others of their
    /// chunk nor their own data: they are saved as they were, until the chunk is generated again.
    @ScenarioTest(timeoutTicks = 200)
    public static void entitiesThatCannotBeReadAreSavedAsTheyWere(final ScenarioTestHelper helper) {
        final ServerWorld world = (ServerWorld) helper.world();
        final int regionX = 4000 + ThreadLocalRandom.current().nextInt(1000);
        final int regionZ = 6000 + ThreadLocalRandom.current().nextInt(1000);
        final int chunkX = regionX * RegionConstants.REGION_SIZE + 5;
        final int chunkZ = regionZ * RegionConstants.REGION_SIZE + 7;
        final Path file = world.paths().directory().resolve("entities").resolve(RegionConstants.fileName(regionX, regionZ));
        final List<CompoundBinaryTag> stored = Stream.of("minecraft:cow", "not an id", "minecraft:armor_stand", "plugin:gone", "minecraft:pig")
                .map(id -> entity(id, chunkX, chunkZ))
                .toList();

        final AtomicReference<@Nullable CompletableFuture<Chunk>> loading = new AtomicReference<>();
        final AtomicReference<@Nullable CompletableFuture<Void>> generating = new AtomicReference<>();
        final AtomicReference<@Nullable CompletableFuture<Boolean>> unloading = new AtomicReference<>();
        helper.sequence()
                .execute(() -> {
                    writeEntities(file, chunkX, chunkZ, stored);
                    loading.set(world.chunkAsync(chunkX, chunkZ));
                })
                .waitUntil(() -> done(loading), "The chunk should load")
                .execute(() -> {
                    helper.assertFalse(future(loading).isCompletedExceptionally(), "The chunk should load without the entities that cannot be read");
                    final List<String> types = world.entityManager().inChunk(new ChunkPos(chunkX, chunkZ)).stream()
                            .map(entity -> entity.type().key().key().asString()).sorted().toList();
                    helper.assertTrue(types.equals(List.of("minecraft:cow", "minecraft:pig")),
                            "The entities that can be read should be in the world, found " + types);
                    unloading.set(world.unloadChunkAsync(chunkX, chunkZ));
                })
                .waitUntil(() -> done(unloading), "The chunk should unload")
                .execute(() -> {
                    final List<CompoundBinaryTag> saved = readEntities(file, chunkX, chunkZ);
                    helper.assertTrue(saved.size() == stored.size(), "Every entity should be saved, found " + saved);
                    helper.assertTrue(saved.containsAll(stored.subList(1, 4)),
                            "The entities that cannot be read should be saved as they were, found " + saved);
                    generating.set(world.regenerateChunk(new ChunkPos(chunkX, chunkZ)));
                })
                .waitUntil(() -> done(generating), "The chunk should be generated again")
                .execute(() -> unloading.set(world.unloadChunkAsync(chunkX, chunkZ)))
                .waitUntil(() -> done(unloading), "The chunk generated again should unload")
                .execute(() -> {
                    final List<CompoundBinaryTag> saved = readEntities(file, chunkX, chunkZ);
                    helper.assertTrue(saved.isEmpty(), "A chunk generated again should have none of its entities left, found " + saved);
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

    private static <T> CompletableFuture<T> future(final AtomicReference<@Nullable CompletableFuture<T>> pending) {
        final CompletableFuture<T> future = pending.get();
        if (future == null) throw new IllegalStateException("No chunk is being loaded or unloaded");
        return future;
    }

    private static <T> boolean done(final AtomicReference<@Nullable CompletableFuture<T>> pending) {
        return future(pending).isDone();
    }

    /// The data of an entity in the middle of a chunk.
    private static CompoundBinaryTag entity(final String id, final int chunkX, final int chunkZ) {
        return CompoundBinaryTag.builder()
                .putString("id", id)
                .putIntArray("UUID", AnvilEntitySerializer.uuidToInts(UUID.randomUUID()))
                .put("Pos", BinaryTags.doubleList(chunkX * 16 + 8.5, 100.0, chunkZ * 16 + 8.5))
                .build();
    }

    private static void writeEntities(final Path file, final int chunkX, final int chunkZ, final List<CompoundBinaryTag> entities) {
        final CompoundBinaryTag chunk = CompoundBinaryTag.builder()
                .putInt("DataVersion", VersionConstants.DATA_VERSION)
                .putIntArray("Position", new int[] {chunkX, chunkZ})
                .put("Entities", ListBinaryTag.builder(BinaryTagTypes.COMPOUND).add(entities).build())
                .build();
        try {
            Files.createDirectories(file.getParent());
            try (final RegionFile region = new RegionFile(file)) {
                region.writeChunk(chunkX, chunkZ, chunk, RegionCompression.ZLIB);
            }
        } catch (final IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    private static List<CompoundBinaryTag> readEntities(final Path file, final int chunkX, final int chunkZ) {
        try (final RegionFile region = new RegionFile(file)) {
            final RegionFile.ChunkRead read = region.read(chunkX, chunkZ);
            return read == null ? List.of() : read.tag().getList("Entities").stream().map(CompoundBinaryTag.class::cast).toList();
        } catch (final IOException e) {
            throw new UncheckedIOException(e);
        }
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
