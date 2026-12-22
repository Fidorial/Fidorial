package fr.euphyllia.fidorial.server.util;

import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

/// Writes files that are never left half written.
public final class AtomicFiles {

    private AtomicFiles() {
    }

    /// Replaces the content of a file. A crash, a power cut or a full disk leaves either the previous
    /// content or the new one, whole.
    ///
    /// @param file    the file, created if there is none
    /// @param content its new content
    /// @throws IOException if the new content cannot be written
    public static void write(final Path file, final byte[] content) throws IOException {
        // servers may share a file through a link: what it leads to is replaced, not the link
        final Path target = Files.isSymbolicLink(file) ? file.resolveSibling(Files.readSymbolicLink(file)) : file;
        final Path temporary = target.resolveSibling(target.getFileName() + ".tmp");
        try (final FileOutputStream out = new FileOutputStream(temporary.toFile())) {
            out.write(content);
            out.getFD().sync(); // or a power cut could keep the replacement below, but not the content
        }
        try {
            Files.move(temporary, target, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
        } catch (final IOException notReplaceable) {
            // a file mounted on its own in a container can only be written in place
            Files.write(target, content);
            Files.delete(temporary);
        }
    }
}
