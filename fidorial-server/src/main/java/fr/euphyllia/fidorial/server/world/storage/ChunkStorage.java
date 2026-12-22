package fr.euphyllia.fidorial.server.world.storage;

import fr.euphyllia.fidorial.server.world.anvil.RegionCompression;
import fr.euphyllia.fidorial.server.world.anvil.RegionConstants;
import fr.euphyllia.fidorial.server.world.anvil.RegionFile;
import fr.euphyllia.fidorial.server.world.chunk.AnvilChunkSerializer;
import fr.euphyllia.fidorial.server.world.chunk.BlockState;
import fr.euphyllia.fidorial.server.world.chunk.ChunkColumn;
import fr.euphyllia.fidorial.server.world.storage.datafixers.DataFixerType;
import fr.euphyllia.fidorial.server.world.storage.datafixers.registry.DataFixersRegistry;
import fr.euphyllia.fidorial.server.world.tick.ChunkTicks;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.world.biome.BiomeDefinition;
import net.kyori.adventure.key.Key;
import net.kyori.adventure.nbt.CompoundBinaryTag;
import net.kyori.adventure.text.logger.slf4j.ComponentLogger;
import org.jspecify.annotations.Nullable;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.function.Function;

public final class ChunkStorage implements AutoCloseable {

    private static final ComponentLogger LOGGER = ComponentLogger.logger(ChunkStorage.class);

    /// The directory, in the `region` and `entities` directories of a dimension, holding what could not be read there.
    public static final String UNREADABLE_DIRECTORY = "unreadable";

    private final WorldPathsImpl paths;
    private final AnvilChunkSerializer serializer;
    private final BlockState defaultBlock;
    private final TypedKey<BiomeDefinition> defaultBiome;
    private final Function<Key, RegionCompression> compression;

    private final RegionFileCache regions = new RegionFileCache(RegionFileCache.DEFAULT_MAX_OPEN);

    public ChunkStorage(
            final WorldPathsImpl paths,
            final AnvilChunkSerializer serializer,
            final BlockState defaultBlock,
            final TypedKey<BiomeDefinition> defaultBiome,
            final Function<Key, RegionCompression> compression
    ) {
        this.paths = paths;
        this.serializer = serializer;
        this.defaultBlock = defaultBlock;
        this.defaultBiome = defaultBiome;
        this.compression = compression;
    }

    private <R extends @Nullable Object> R withRegion(final Dimension dim, final int chunkX, final int chunkZ,
                                                      final RegionFileCache.RegionAction<R> action) throws IOException {
        final int rx = RegionConstants.chunkToRegion(chunkX);
        final int rz = RegionConstants.chunkToRegion(chunkZ);
        return regions.with(dim.id(), rx, rz, paths.regionDir(dim).resolve(RegionConstants.fileName(rx, rz)), action);
    }

    public @Nullable ChunkColumn load(final Dimension dim, final int chunkX, final int chunkZ, final int minY, final int height) throws IOException {
        final RegionFile.ChunkRead read = withRegion(dim, chunkX, chunkZ, rf -> {
            final RegionFile.ChunkRead found = rf.read(chunkX, chunkZ);
            if (found != null) {
                convertIfNeeded(rf, dim, chunkX, chunkZ, found);
            }
            return found;
        });
        if (read == null) return null;
        final CompoundBinaryTag nbt = DataFixersRegistry.update(DataFixerType.CHUNK, read.tag(), true);
        return serializer.fromNbt(nbt, minY, height, defaultBlock, defaultBiome);
    }

    /// Copies what the region file holds for a chunk, as is, to
    /// `region/`{@value #UNREADABLE_DIRECTORY}`/c.<x>.<z>.<millis>.bin`, so that a chunk that cannot be
    /// read is kept before a new one is saved over it. The copy starts with the frame of the chunk:
    /// `[length][compression byte][name, if custom][compressed data]`.
    ///
    /// @return the copy, or `null` if the region file holds nothing for the chunk
    /// @throws IOException if the region file cannot be read or the copy cannot be written
    public @Nullable Path backupUnreadable(final Dimension dim, final int chunkX, final int chunkZ) throws IOException {
        final byte[] sectors = withRegion(dim, chunkX, chunkZ, rf -> rf.rawSectors(chunkX, chunkZ));
        return copyUnreadable(paths.regionDir(dim), chunkX, chunkZ, sectors);
    }

    static @Nullable Path copyUnreadable(final Path regions, final int chunkX, final int chunkZ,
                                         final byte @Nullable [] sectors) throws IOException {
        if (sectors == null) return null;
        final Path directory = regions.resolve(UNREADABLE_DIRECTORY);
        Files.createDirectories(directory);
        final Path copy = directory.resolve("c." + chunkX + "." + chunkZ + "." + System.currentTimeMillis() + ".bin");
        Files.write(copy, sectors, StandardOpenOption.CREATE_NEW, StandardOpenOption.WRITE);
        return copy;
    }

    /// Rewrites a chunk stored with another compression than the configured one (after
    /// `storage.region-compression` changed). The original NBT is written back as is; a failure does not prevent
    /// the chunk from loading.
    private void convertIfNeeded(final RegionFile rf, final Dimension dim, final int chunkX, final int chunkZ,
                                 final RegionFile.ChunkRead read) {
        final RegionCompression target = compression.apply(dim.id());
        if (read.compression() == target) return;
        try {
            rf.recompress(chunkX, chunkZ, target);
        } catch (final IOException e) {
            LOGGER.warn("Could not convert chunk {},{} of {} from {} to {}: {}", chunkX, chunkZ, dim.id().asString(),
                    read.compression().configName(), target.configName(), e.getMessage());
        }
    }

    /// Rewrites in `target` every chunk of `dim` stored with another compression. Must be called while the
    /// world is not loaded, so that no other region file of the dimension is opened during the conversion.
    RegionRecompressor.Result convertAll(final Dimension dim, final RegionCompression target) throws IOException {
        return RegionRecompressor.convertDirectory(paths.regionDir(dim), target,
                (rx, rz) -> regions.peek(dim.id(), rx, rz));
    }

    /// Writes a chunk to its region file.
    ///
    /// @param dim       the dimension of the chunk
    /// @param chunk     the chunk
    /// @param scheduled the ticks scheduled for its blocks and fluids
    /// @throws IOException if the region file cannot be written
    public void save(final Dimension dim, final ChunkColumn chunk, final ChunkTicks scheduled) throws IOException {
        chunk.setLastUpdate(System.currentTimeMillis() / 50L);
        final CompoundBinaryTag nbt = serializer.toNbt(chunk, scheduled);
        withRegion(dim, chunk.chunkX(), chunk.chunkZ(), rf -> {
            rf.writeChunk(chunk.chunkX(), chunk.chunkZ(), nbt, compression.apply(dim.id()));
            return null;
        });
    }

    @Override
    public void close() {
        regions.close();
    }
}
