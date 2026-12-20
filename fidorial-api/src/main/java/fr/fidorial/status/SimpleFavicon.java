package fr.fidorial.status;

import com.google.common.base.Preconditions;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;

/// The PNG favicon implementation behind [Favicon].
record SimpleFavicon(byte[] data) implements Favicon {
    @Override
    public byte[] data() {
        return data.clone();
    }

    /// Reads a 64x64 image file. See [Favicon].
    public static Favicon read(final Path path) throws IOException {
        try (final InputStream stream = Files.newInputStream(path)) {
            return read(stream);
        }
    }

    /// Reads a 64x64 image stream. See [Favicon].
    public static Favicon read(final InputStream stream) throws IOException {
        final BufferedImage image = ImageIO.read(stream);
        Preconditions.checkArgument(image != null, "Unsupported favicon image format");
        return of(image);
    }

    /// Encodes a 64x64 image. See [Favicon].
    public static Favicon of(final BufferedImage image) throws IOException {
        Preconditions.checkArgument(image.getWidth() == 64 && image.getHeight() == 64, "Server favicon must be 64x64 pixels");

        final ByteArrayOutputStream output = new ByteArrayOutputStream();
        if (!ImageIO.write(image, "png", output)) {
            throw new IllegalStateException("No PNG image writer is available");
        }
        return new SimpleFavicon(output.toByteArray());
    }
}
