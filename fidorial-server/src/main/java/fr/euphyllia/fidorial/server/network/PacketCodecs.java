package fr.euphyllia.fidorial.server.network;

import fr.euphyllia.fidorial.server.network.serialization.util.CipherDecoder;
import fr.euphyllia.fidorial.server.network.serialization.util.CipherEncoder;
import fr.euphyllia.fidorial.server.network.serialization.util.CompressionDecoder;
import fr.euphyllia.fidorial.server.network.serialization.util.CompressionEncoder;
import io.netty.channel.ChannelPipeline;
import io.papermc.crumple.Crumple;
import io.papermc.crumple.CrumpleLoadFailure;
import io.papermc.crumple.CrumpleLoadResult;
import io.papermc.crumple.CrumpleOptions;
import io.papermc.crumple.compression.CrumpleCompressor;
import io.papermc.crumple.compression.CrumpleCompressorFactory;
import io.papermc.crumple.encryption.CrumpleCipher;
import io.papermc.crumple.encryption.CrumpleCipherFactory;
import net.kyori.adventure.text.logger.slf4j.ComponentLogger;
import org.jspecify.annotations.Nullable;

import javax.crypto.SecretKey;
import java.security.GeneralSecurityException;
import java.util.Locale;
import java.util.zip.Deflater;

/**
 * The compression and encryption of the protocol, done by
 * <a href="https://github.com/PaperMC/crumple">crumple</a>: with libdeflate and OpenSSL
 * (CommonCrypto on macOS) on the platforms it ships natives for, with {@code java.util.zip} and
 * {@code javax.crypto} elsewhere or when natives are disabled.
 *
 * <p>A connection starts with a {@code frame-decoder} and a {@code frame-encoder} ahead of its
 * {@code handler}. The login adds the rest:</p>
 * <pre>
 * in:  cipher-decoder → frame-decoder → decompress → handler
 * out: handler → compress (in place of frame-encoder) → cipher-encoder
 * </pre>
 */
public final class PacketCodecs {

    /**
     * The compression level that lets crumple choose: {@code -1}, as {@link Deflater#DEFAULT_COMPRESSION},
     * which both its implementations turn into level 6, the default of zlib.
     */
    public static final int DEFAULT_COMPRESSION_LEVEL = Deflater.DEFAULT_COMPRESSION;

    private static final ComponentLogger LOGGER = ComponentLogger.logger(PacketCodecs.class);

    private static @Nullable CrumpleLoadResult loaded;

    private PacketCodecs() {
    }

    /**
     * Loads crumple, unless it is already loaded.
     *
     * <p>crumple loads once per JVM, so the first call decides whether natives are used; later
     * calls, from a server started again in the same JVM, get what that first call loaded.</p>
     *
     * @param nativesEnabled whether crumple may load its native libraries
     * @return what crumple loaded
     */
    public static synchronized CrumpleLoadResult load(final boolean nativesEnabled) {
        final CrumpleLoadResult previous = loaded;
        if (previous != null) {
            return previous;
        }

        final CrumpleLoadResult result = Crumple.load(CrumpleOptions.defaults().withNativesEnabled(nativesEnabled));
        loaded = result;

        for (final CrumpleLoadFailure failure : result.failures()) {
            final boolean fellBackToJava = switch (failure.feature()) {
                case COMPRESSION -> !result.compress().isNative();
                case ENCRYPTION -> !result.cipher().isNative();
            };
            if (fellBackToJava) {
                LOGGER.warn("Could not load the native {} library {}, falling back to Java: {}",
                        failure.feature().name().toLowerCase(Locale.ROOT), failure.variant(), failure.cause().toString());
            }
            // otherwise another variant of the same feature loaded instead, such as OpenSSL 1.1.x after 3.x
            LOGGER.debug("Native library {} failed to load", failure.variant(), failure.cause());
        }
        LOGGER.info("Packet compression: {}, encryption: {}", result.compress().name(), result.cipher().name());
        return result;
    }

    /**
     * Encrypts everything that crosses the socket from now on, frame lengths included.
     *
     * @param pipeline   the connection's pipeline
     * @param ciphers    where the two ciphers come from, {@code Crumple.cipher().factory()} on a server
     * @param decryptKey the key of what the peer sends
     * @param decryptIv  the initialization vector of what the peer sends
     * @param encryptKey the key of what is sent to the peer
     * @param encryptIv  the initialization vector of what is sent to the peer
     * @throws GeneralSecurityException if a key or an initialization vector is refused
     */
    public static void installEncryption(final ChannelPipeline pipeline, final CrumpleCipherFactory ciphers,
                                         final SecretKey decryptKey, final byte[] decryptIv,
                                         final SecretKey encryptKey, final byte[] encryptIv)
            throws GeneralSecurityException {
        final CrumpleCipher decrypt = ciphers.forDecryption(decryptKey, decryptIv);
        final CrumpleCipher encrypt;
        try {
            encrypt = ciphers.forEncryption(encryptKey, encryptIv);
        } catch (final GeneralSecurityException | RuntimeException e) {
            decrypt.close();
            throw e;
        }
        pipeline.addBefore("frame-decoder", "cipher-decoder", new CipherDecoder(decrypt));
        pipeline.addBefore("frame-decoder", "cipher-encoder", new CipherEncoder(encrypt));
    }

    /**
     * Whether crumple accepts a compression level: those of {@link Deflater}, with libdeflate as
     * with {@code java.util.zip}.
     *
     * @param level a compression level
     * @return whether it is {@link #DEFAULT_COMPRESSION_LEVEL}, or between 0 (stored, not compressed) and 9
     */
    public static boolean isCompressionLevel(final int level) {
        return level >= DEFAULT_COMPRESSION_LEVEL && level <= Deflater.BEST_COMPRESSION;
    }

    /**
     * Compresses the packets of at least {@code threshold} bytes from now on, in both directions.
     *
     * @param pipeline    the connection's pipeline
     * @param compressors where the compressor comes from, {@code Crumple.compress().factory()} on a server
     * @param threshold   the size from which a packet is compressed
     * @param level       how hard what is sent gets compressed: from 1 (fastest) to 9 (smallest), 0 to
     *                    store it uncompressed, or {@link #DEFAULT_COMPRESSION_LEVEL} to let crumple choose
     * @throws IllegalArgumentException if the level is not one {@link #isCompressionLevel} accepts
     */
    public static void installCompression(final ChannelPipeline pipeline, final CrumpleCompressorFactory compressors,
                                          final int threshold, final int level) {
        if (!isCompressionLevel(level)) {
            throw new IllegalArgumentException("Not a compression level: " + level + " (-1 to 9)");
        }
        // one compressor for both directions; both handlers close it once the connection is gone
        final CrumpleCompressor compressor = compressors.create(level);
        pipeline.addBefore("handler", "decompress", new CompressionDecoder(threshold, compressor));
        // it writes the frame length itself, so that a compressed packet is not copied again to be framed
        pipeline.replace("frame-encoder", "compress", new CompressionEncoder(threshold, compressor));
    }
}
