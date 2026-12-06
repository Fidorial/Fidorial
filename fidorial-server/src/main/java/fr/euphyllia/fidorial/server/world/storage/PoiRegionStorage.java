package fr.euphyllia.fidorial.server.world.storage;

import fr.euphyllia.fidorial.server.world.anvil.RegionCompression;
import fr.euphyllia.fidorial.server.world.anvil.RegionConstants;
import fr.euphyllia.fidorial.server.world.anvil.RegionFile;
import net.kyori.adventure.key.Key;
import net.kyori.adventure.nbt.CompoundBinaryTag;
import org.jspecify.annotations.Nullable;

import java.io.IOException;
import java.util.function.Function;

/**
 * The points of interest of the dimensions, in the region files of their {@code poi} directory: one
 * compound per chunk, its {@code Sections} holding the {@code Records} of each section of 16 blocks.
 *
 * <p>Fidorial only reads and writes the portal blocks there; the rest of what a chunk holds is
 * written back as it was read.</p>
 */
public final class PoiRegionStorage implements AutoCloseable {

    private final WorldPathsImpl paths;
    private final Function<Key, RegionCompression> compression;
    private final RegionFileCache regions = new RegionFileCache(RegionFileCache.DEFAULT_MAX_OPEN);

    public PoiRegionStorage(final WorldPathsImpl paths, final Function<Key, RegionCompression> compression) {
        this.paths = paths;
        this.compression = compression;
    }

    private <R extends @Nullable Object> R withRegion(final Dimension dim, final int chunkX, final int chunkZ,
                                                      final RegionFileCache.RegionAction<R> action) throws IOException {
        final int rx = RegionConstants.chunkToRegion(chunkX);
        final int rz = RegionConstants.chunkToRegion(chunkZ);
        return regions.with(dim.id(), rx, rz, paths.poiDir(dim).resolve(RegionConstants.fileName(rx, rz)), action);
    }

    /**
     * {@return the points of interest of a chunk, {@code null} when none were ever saved for it}
     */
    public @Nullable CompoundBinaryTag load(final Dimension dim, final int chunkX, final int chunkZ) throws IOException {
        final RegionFile.ChunkRead read = withRegion(dim, chunkX, chunkZ, rf -> rf.read(chunkX, chunkZ));
        return read == null ? null : read.tag();
    }

    /**
     * Writes the points of interest of a chunk, replacing what was saved for it.
     */
    public void save(final Dimension dim, final int chunkX, final int chunkZ, final CompoundBinaryTag nbt) throws IOException {
        withRegion(dim, chunkX, chunkZ, rf -> {
            rf.writeChunk(chunkX, chunkZ, nbt, compression.apply(dim.id()));
            return null;
        });
    }

    @Override
    public void close() {
        regions.close();
    }
}
