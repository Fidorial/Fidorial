package fr.euphyllia.fidorial.server.world.storage;

import com.google.common.base.Preconditions;
import fr.euphyllia.fidorial.server.VersionConstants;
import fr.euphyllia.fidorial.server.util.AtomicFiles;
import fr.euphyllia.fidorial.server.world.storage.datafixers.DataFixerType;
import fr.euphyllia.fidorial.server.world.storage.datafixers.registry.DataFixersRegistry;
import net.kyori.adventure.nbt.BinaryTagIO;
import net.kyori.adventure.nbt.CompoundBinaryTag;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;
import java.util.Optional;

public final class WorldDataFiles {

    private static final String DATA = "data";
    private static final String DATA_VERSION = "DataVersion";

    private WorldDataFiles() {
        throw new UnsupportedOperationException("WorldDataFiles cannot be instantiated.");
    }

    public static Optional<CompoundBinaryTag> read(final Path path) throws IOException {
        if (!Files.isRegularFile(path)) {
            return Optional.empty();
        }
        final CompoundBinaryTag root = BinaryTagIO.reader().readNamed(path, BinaryTagIO.Compression.GZIP).getValue();
        return Optional.of(DataFixersRegistry.update(DataFixerType.WORLD_DATA, root, false).getCompound(DATA));
    }

    public static void write(final Path path, final CompoundBinaryTag payload) throws IOException {
        writeRoot(path, CompoundBinaryTag.builder()
                .put(DATA, payload)
                .putInt(DATA_VERSION, VersionConstants.DATA_VERSION)
                .build());
    }

    /// Writes a file in one go, as a world does not open with one cut short.
    ///
    /// @param path the file, created along with its directories if there is none
    /// @param root everything the file holds
    /// @throws IOException if the file cannot be written
    static void writeRoot(final Path path, final CompoundBinaryTag root) throws IOException {
        final Path parent = path.getParent();
        Preconditions.checkArgument(parent != null, "%s has no parent directory", path);
        Files.createDirectories(parent);
        final ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        BinaryTagIO.writer().writeNamed(Map.entry("", root), bytes, BinaryTagIO.Compression.GZIP);
        AtomicFiles.write(path, bytes.toByteArray());
    }
}
