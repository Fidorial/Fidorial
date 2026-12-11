package fr.euphyllia.fidorial.server.network.serialization.util;

import fr.euphyllia.fidorial.server.network.serialization.VarInts;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToByteEncoder;
import io.papermc.crumple.CrumpleBuffers;
import io.papermc.crumple.compression.CrumpleCompressor;

import java.util.zip.DataFormatException;

/**
 * Compresses and frames what the server sends, in place of {@link FrameEncoder} once compression
 * is on. A packet under the threshold goes out as it is, behind a data length of 0; a larger one is
 * deflated by crumple (libdeflate where its natives load, {@code java.util.zip} otherwise) straight
 * into its frame, behind room left for the frame length.
 *
 * <p>The compressor is shared with the {@link CompressionDecoder} of the same connection: it keeps
 * separate state for each direction, and both handlers run on the channel's event loop. Each
 * handler closes it when removed from the pipeline, which only happens once the connection is
 * gone; closing twice is harmless.</p>
 */
public final class CompressionEncoder extends MessageToByteEncoder<ByteBuf> {

    /**
     * The room left for the length of a compressed frame, which is only known once deflated.
     */
    private static final int FRAME_LENGTH_BYTES = 3;
    private static final int MAX_VAR_INT_BYTES = 5;

    private final int threshold;
    private final CrumpleCompressor compressor;

    public CompressionEncoder(final int threshold, final CrumpleCompressor compressor) {
        this.threshold = threshold;
        this.compressor = compressor;
    }

    @Override
    protected ByteBuf allocateBuffer(final ChannelHandlerContext ctx, final ByteBuf msg, final boolean preferDirect) {
        final int uncompressed = msg.readableBytes();
        if (uncompressed < threshold) {
            final int frameLength = uncompressed + 1;
            final int size = VarInts.varIntSize(frameLength) + frameLength;
            return preferDirect ? ctx.alloc().ioBuffer(size) : ctx.alloc().heapBuffer(size);
        }
        // sized for the worst case, so that a packet that does not compress is still deflated in one pass;
        // libdeflate needs a direct buffer, which this gives it
        return CrumpleBuffers.preferredBuffer(ctx.alloc(), compressor,
                FRAME_LENGTH_BYTES + MAX_VAR_INT_BYTES + zlibBound(uncompressed));
    }

    @Override
    protected void encode(final ChannelHandlerContext ctx, final ByteBuf msg, final ByteBuf out)
            throws DataFormatException {
        final int uncompressed = msg.readableBytes();
        if (uncompressed < threshold) {
            FrameEncoder.writeFrameLength(out, uncompressed + 1);
            out.writeByte(0); // data length 0: not compressed
            out.writeBytes(msg);
            return;
        }

        final int frameStart = out.writerIndex();
        out.writeMedium(0);
        VarInts.writeVarInt(out, uncompressed);
        final ByteBuf compatible = CrumpleBuffers.ensureCompatible(ctx.alloc(), compressor, msg);
        try {
            compressor.deflate(compatible, out);
        } finally {
            compatible.release();
        }

        final int frameLength = out.writerIndex() - frameStart - FRAME_LENGTH_BYTES;
        FrameEncoder.checkFrameLength(frameLength);
        // a VarInt padded to 3 bytes with continuation bits, which the client reads like any other
        out.setMedium(frameStart, (((frameLength & 0x7F) | 0x80) << 16)
                | ((((frameLength >>> 7) & 0x7F) | 0x80) << 8)
                | (frameLength >>> 14));
    }

    /**
     * The largest zlib stream {@code length} bytes can become: libdeflate stores data it cannot
     * compress in blocks of at least 5000 bytes, with a 5 byte header each, between a 2 byte zlib
     * header and a 4 byte checksum.
     */
    private static int zlibBound(final int length) {
        return length + 5 * (length / 5000 + 1) + 6;
    }

    @Override
    public void handlerRemoved(final ChannelHandlerContext ctx) {
        compressor.close();
    }
}
