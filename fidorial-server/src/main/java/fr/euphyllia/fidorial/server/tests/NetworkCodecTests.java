package fr.euphyllia.fidorial.server.tests;

import fr.euphyllia.fidorial.server.network.PacketCodecs;
import fr.euphyllia.fidorial.server.network.serialization.VarInts;
import fr.euphyllia.fidorial.server.network.serialization.util.FrameDecoder;
import fr.euphyllia.fidorial.server.network.serialization.util.FrameEncoder;
import fr.fidorial.testing.ScenarioTestHelper;
import fr.fidorial.testing.annotation.ScenarioTest;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInboundHandlerAdapter;
import io.netty.channel.embedded.EmbeddedChannel;
import io.netty.handler.codec.DecoderException;
import io.netty.handler.codec.EncoderException;
import io.papermc.crumple.Crumple;
import io.papermc.crumple.compression.CrumpleCompressorFactory;
import io.papermc.crumple.compression.JavaCrumpleCompressor;
import io.papermc.crumple.encryption.CrumpleCipherFactory;
import io.papermc.crumple.encryption.JavaCrumpleCipher;

import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.io.ByteArrayOutputStream;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.zip.DataFormatException;
import java.util.zip.Deflater;
import java.util.zip.Inflater;

/**
 * The compression and encryption of the protocol, against a client that does them the way the
 * vanilla one does: AES/CFB8 from {@code javax.crypto}, zlib from {@code java.util.zip}.
 */
public final class NetworkCodecTests {

    private static final int THRESHOLD = 256;
    /**
     * Around the threshold, across several deflate blocks, and close to the largest frame.
     */
    private static final int[] SIZES = {0, 1, 255, 256, 257, 8192, 70_000, 2_000_000};

    private NetworkCodecTests() {
    }

    @ScenarioTest(timeoutTicks = 400)
    public static void loadedCodecsTalkToAVanillaClient(final ScenarioTestHelper helper) throws Exception {
        PacketCodecs.load(true); // a no-op when the server loaded crumple already
        exchange(helper, Crumple.compress().factory(), Crumple.cipher().factory());
    }

    @ScenarioTest(timeoutTicks = 400)
    public static void javaCodecsTalkToAVanillaClient(final ScenarioTestHelper helper) throws Exception {
        exchange(helper, JavaCrumpleCompressor.FACTORY, JavaCrumpleCipher.FACTORY);
    }

    // the loaded codecs are the natives where crumple has them; the Java ones run everywhere else, Windows included

    @ScenarioTest(timeoutTicks = 100)
    public static void loadedCodecsRefuseBadlyCompressedPackets(final ScenarioTestHelper helper) {
        PacketCodecs.load(true);
        refuseBadlyCompressedPackets(helper, Crumple.compress().factory());
    }

    @ScenarioTest(timeoutTicks = 100)
    public static void javaCodecsRefuseBadlyCompressedPackets(final ScenarioTestHelper helper) {
        refuseBadlyCompressedPackets(helper, JavaCrumpleCompressor.FACTORY);
    }

    @ScenarioTest(timeoutTicks = 100)
    public static void loadedCodecsDoNotSendFramesTooLargeForTheClient(final ScenarioTestHelper helper) {
        PacketCodecs.load(true);
        doNotSendFramesTooLargeForTheClient(helper, Crumple.compress().factory());
    }

    @ScenarioTest(timeoutTicks = 100)
    public static void javaCodecsDoNotSendFramesTooLargeForTheClient(final ScenarioTestHelper helper) {
        doNotSendFramesTooLargeForTheClient(helper, JavaCrumpleCompressor.FACTORY);
    }

    @ScenarioTest(timeoutTicks = 200)
    public static void loadedCodecsCompressAtEveryConfigurableLevel(final ScenarioTestHelper helper)
            throws DataFormatException {
        PacketCodecs.load(true);
        compressAtEveryConfigurableLevel(helper, Crumple.compress().factory());
    }

    @ScenarioTest(timeoutTicks = 200)
    public static void javaCodecsCompressAtEveryConfigurableLevel(final ScenarioTestHelper helper)
            throws DataFormatException {
        compressAtEveryConfigurableLevel(helper, JavaCrumpleCompressor.FACTORY);
    }

    @ScenarioTest
    public static void onlyLevelsBothCodecsAcceptAreConfigurable(final ScenarioTestHelper helper) {
        helper.assertTrue(PacketCodecs.isCompressionLevel(-1), "-1 should let crumple choose the level");
        helper.assertFalse(PacketCodecs.isCompressionLevel(0), "Level 0 should be refused: libdeflate has no such level");
        helper.assertFalse(PacketCodecs.isCompressionLevel(10), "Level 10 should be refused: java.util.zip stops at 9");
        helper.assertFalse(PacketCodecs.isCompressionLevel(-2), "Level -2 should be refused");
        final EmbeddedChannel channel = channel(new ArrayList<>());
        try {
            PacketCodecs.installCompression(channel.pipeline(), JavaCrumpleCompressor.FACTORY, THRESHOLD, 0);
            helper.fail("Installing compression at level 0 should be refused");
        } catch (final IllegalArgumentException expected) {
            // refused before any compressor is created
        } finally {
            channel.finishAndReleaseAll();
        }
    }

    /**
     * Every level the configuration accepts, -1 included: what the server sends inflates back with
     * the client's zlib, and what the client sends still inflates on the server.
     */
    private static void compressAtEveryConfigurableLevel(final ScenarioTestHelper helper,
                                                         final CrumpleCompressorFactory compressors)
            throws DataFormatException {
        final byte[] packet = pattern(70_000);
        for (int level = -1; level <= 9; level++) {
            if (!PacketCodecs.isCompressionLevel(level)) {
                continue;
            }
            final List<ByteBuf> received = new ArrayList<>();
            final EmbeddedChannel channel = channel(received);
            PacketCodecs.installCompression(channel.pipeline(), compressors, THRESHOLD, level);

            channel.writeOutbound(channel.alloc().buffer(packet.length).writeBytes(packet));
            final ByteBuf sent = channel.readOutbound();
            final byte[] frame = new byte[sent.readableBytes()];
            sent.readBytes(frame);
            sent.release();
            final List<byte[]> read = clientRead(frame);
            helper.assertTrue(read.size() == 1 && Arrays.equals(read.getFirst(), packet),
                    "The client should read what the server compressed at level " + level);
            helper.assertTrue(frame.length < packet.length / 10,
                    "Level " + level + " should compress, not send " + frame.length + " bytes for " + packet.length);

            channel.writeInbound(channel.alloc().ioBuffer().writeBytes(clientFrame(packet)));
            helper.assertTrue(received.size() == 1, "The server should read the client's packet at level " + level);
            final byte[] inflated = new byte[received.getFirst().readableBytes()];
            received.getFirst().readBytes(inflated);
            received.getFirst().release();
            helper.assertTrue(Arrays.equals(inflated, packet),
                    "The server should inflate the client's packet as sent, at level " + level);
            channel.finishAndReleaseAll();
        }
    }

    private static void refuseBadlyCompressedPackets(final ScenarioTestHelper helper,
                                                     final CrumpleCompressorFactory compressors) {
        final List<ByteBuf> received = new ArrayList<>();
        final EmbeddedChannel channel = channel(received);
        PacketCodecs.installCompression(channel.pipeline(), compressors, THRESHOLD, PacketCodecs.DEFAULT_COMPRESSION_LEVEL);

        final byte[] compressed = deflate(pattern(1000));
        refused(helper, channel, frameOf(1000, new byte[20]), "A packet that is not a zlib stream");
        refused(helper, channel, frameOf(999, compressed), "A packet that inflates to more than announced");
        refused(helper, channel, frameOf(1001, compressed), "A packet that inflates to less than announced");
        refused(helper, channel, frameOf(100, compressed), "A compressed packet under the threshold");
        refused(helper, channel, frameOf(3_000_000, compressed), "A packet announced larger than the protocol allows");
        helper.assertTrue(received.isEmpty(), "No refused packet should reach the handler");
        channel.finishAndReleaseAll();
    }

    private static void doNotSendFramesTooLargeForTheClient(final ScenarioTestHelper helper,
                                                            final CrumpleCompressorFactory compressors) {
        final byte[] noise = bytes(new Random(7), 2_200_000);

        final EmbeddedChannel plain = channel(new ArrayList<>());
        helper.assertTrue(sendFails(plain, noise), "A frame over 2097151 bytes should not be sent uncompressed");
        plain.finishAndReleaseAll();

        final EmbeddedChannel compressing = channel(new ArrayList<>());
        PacketCodecs.installCompression(compressing.pipeline(), compressors, THRESHOLD, PacketCodecs.DEFAULT_COMPRESSION_LEVEL);
        helper.assertTrue(sendFails(compressing, noise),
                "A packet that does not compress under 2097151 bytes should not be sent");
        compressing.finishAndReleaseAll();
    }

    /**
     * Sends {@link #SIZES packets of every size} both ways, through the pipeline a server
     * connection has once encrypted and compressed.
     */
    private static void exchange(final ScenarioTestHelper helper, final CrumpleCompressorFactory compressors,
                                 final CrumpleCipherFactory ciphers) throws GeneralSecurityException, DataFormatException {
        final Random random = new Random(42);
        final SecretKey clientToServerKey = new SecretKeySpec(bytes(random, 16), "AES");
        final SecretKey serverToClientKey = new SecretKeySpec(bytes(random, 16), "AES");
        final byte[] clientToServerIv = bytes(random, 16);
        final byte[] serverToClientIv = bytes(random, 16);

        final List<ByteBuf> received = new ArrayList<>();
        final EmbeddedChannel channel = channel(received);
        PacketCodecs.installEncryption(channel.pipeline(), ciphers,
                clientToServerKey, clientToServerIv, serverToClientKey, serverToClientIv);
        PacketCodecs.installCompression(channel.pipeline(), compressors, THRESHOLD, PacketCodecs.DEFAULT_COMPRESSION_LEVEL);

        final Cipher clientEncrypt = Cipher.getInstance("AES/CFB8/NoPadding");
        clientEncrypt.init(Cipher.ENCRYPT_MODE, clientToServerKey, new IvParameterSpec(clientToServerIv));
        final Cipher clientDecrypt = Cipher.getInstance("AES/CFB8/NoPadding");
        clientDecrypt.init(Cipher.DECRYPT_MODE, serverToClientKey, new IvParameterSpec(serverToClientIv));

        final List<byte[]> packets = new ArrayList<>();
        for (final int size : SIZES) {
            // odd sizes compress, even ones are noise that does not
            packets.add(size % 2 == 0 ? bytes(random, size) : pattern(size));
        }

        // the client's stream, received in pieces that cut across frames
        final ByteArrayOutputStream stream = new ByteArrayOutputStream();
        for (final byte[] packet : packets) {
            stream.writeBytes(clientFrame(packet));
        }
        final byte[] wire = clientEncrypt.update(stream.toByteArray());
        for (int offset = 0; offset < wire.length; ) {
            final int length = Math.min(wire.length - offset, 1 + random.nextInt(40_000));
            channel.writeInbound(channel.alloc().ioBuffer(length).writeBytes(wire, offset, length));
            offset += length;
        }
        helper.assertTrue(received.size() == packets.size(),
                "The server should read " + packets.size() + " packets, not " + received.size());
        for (int i = 0; i < packets.size(); i++) {
            final ByteBuf packet = received.get(i);
            final byte[] read = new byte[packet.readableBytes()];
            packet.readBytes(read);
            packet.release();
            helper.assertTrue(Arrays.equals(read, packets.get(i)),
                    "The server should read the packet of " + SIZES[i] + " bytes as the client sent it");
        }

        for (final byte[] packet : packets) {
            channel.writeOutbound(channel.alloc().buffer(packet.length).writeBytes(packet));
        }
        final ByteArrayOutputStream sent = new ByteArrayOutputStream();
        for (ByteBuf out = channel.readOutbound(); out != null; out = channel.readOutbound()) {
            final byte[] encrypted = new byte[out.readableBytes()];
            out.readBytes(encrypted);
            out.release();
            sent.writeBytes(clientDecrypt.update(encrypted));
        }
        final List<byte[]> read = clientRead(sent.toByteArray());
        helper.assertTrue(read.size() == packets.size(),
                "The client should read " + packets.size() + " packets, not " + read.size());
        for (int i = 0; i < packets.size(); i++) {
            helper.assertTrue(Arrays.equals(read.get(i), packets.get(i)),
                    "The client should read the packet of " + SIZES[i] + " bytes as the server sent it");
        }
        channel.finishAndReleaseAll();
    }

    /**
     * A connection as {@code NettyServer} opens it, with a handler that keeps what it reads.
     */
    private static EmbeddedChannel channel(final List<ByteBuf> received) {
        final EmbeddedChannel channel = new EmbeddedChannel();
        channel.pipeline()
                .addLast("frame-decoder", new FrameDecoder())
                .addLast("frame-encoder", new FrameEncoder())
                .addLast("handler", new ChannelInboundHandlerAdapter() {
                    @Override
                    public void channelRead(final ChannelHandlerContext ctx, final Object msg) {
                        received.add((ByteBuf) msg);
                    }
                });
        return channel;
    }

    private static void refused(final ScenarioTestHelper helper, final EmbeddedChannel channel, final byte[] frame,
                                final String what) {
        try {
            channel.writeInbound(channel.alloc().ioBuffer(frame.length).writeBytes(frame));
        } catch (final DecoderException expected) {
            return;
        }
        helper.fail(what + " should be refused");
    }

    private static boolean sendFails(final EmbeddedChannel channel, final byte[] packet) {
        try {
            channel.writeOutbound(channel.alloc().buffer(packet.length).writeBytes(packet));
        } catch (final EncoderException expected) {
            return true;
        }
        return false;
    }

    /**
     * A frame as the vanilla client writes it once compression is on.
     */
    private static byte[] clientFrame(final byte[] packet) {
        return packet.length < THRESHOLD
                ? frame(1 + packet.length, 0, packet)
                : frameOf(packet.length, deflate(packet));
    }

    private static byte[] frameOf(final int dataLength, final byte[] data) {
        return frame(VarInts.varIntSize(dataLength) + data.length, dataLength, data);
    }

    private static byte[] frame(final int frameLength, final int dataLength, final byte[] data) {
        final ByteBuf frame = Unpooled.buffer();
        try {
            VarInts.writeVarInt(frame, frameLength);
            VarInts.writeVarInt(frame, dataLength);
            frame.writeBytes(data);
            final byte[] bytes = new byte[frame.readableBytes()];
            frame.readBytes(bytes);
            return bytes;
        } finally {
            frame.release();
        }
    }

    /**
     * Reads the frames the server sent the way the vanilla client does.
     */
    private static List<byte[]> clientRead(final byte[] stream) throws DataFormatException {
        final ByteBuf in = Unpooled.wrappedBuffer(stream);
        try {
            final List<byte[]> packets = new ArrayList<>();
            while (in.isReadable()) {
                final ByteBuf frame = in.readSlice(VarInts.readVarInt(in));
                final int dataLength = VarInts.readVarInt(frame);
                final byte[] data = new byte[frame.readableBytes()];
                frame.readBytes(data);
                packets.add(dataLength == 0 ? data : inflate(data, dataLength));
            }
            return packets;
        } finally {
            in.release();
        }
    }

    private static byte[] deflate(final byte[] data) {
        final Deflater deflater = new Deflater();
        try {
            deflater.setInput(data);
            deflater.finish();
            final ByteArrayOutputStream out = new ByteArrayOutputStream();
            final byte[] chunk = new byte[8192];
            while (!deflater.finished()) {
                out.write(chunk, 0, deflater.deflate(chunk));
            }
            return out.toByteArray();
        } finally {
            deflater.end();
        }
    }

    private static byte[] inflate(final byte[] data, final int length) throws DataFormatException {
        final Inflater inflater = new Inflater();
        try {
            inflater.setInput(data);
            final byte[] out = new byte[length];
            final int inflated = inflater.inflate(out);
            if (inflated != length || !inflater.finished()) {
                throw new DataFormatException("Inflated " + inflated + " bytes, announced " + length);
            }
            return out;
        } finally {
            inflater.end();
        }
    }

    private static byte[] bytes(final Random random, final int length) {
        final byte[] bytes = new byte[length];
        random.nextBytes(bytes);
        return bytes;
    }

    /**
     * Text-like data, which compresses.
     */
    private static byte[] pattern(final int length) {
        final byte[] bytes = new byte[length];
        for (int i = 0; i < length; i++) {
            bytes[i] = (byte) ("fidorial".charAt(i % 8) + i / 1000);
        }
        return bytes;
    }
}
