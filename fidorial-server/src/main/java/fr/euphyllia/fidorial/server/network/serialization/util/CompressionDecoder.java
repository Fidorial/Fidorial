package fr.euphyllia.fidorial.server.network.serialization.util;

import fr.euphyllia.fidorial.server.network.protocol.ProtocolConstants;
import fr.euphyllia.fidorial.server.network.serialization.VarInts;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.DecoderException;
import io.netty.handler.codec.MessageToMessageDecoder;
import io.papermc.crumple.CrumpleBuffers;
import io.papermc.crumple.compression.CrumpleCompressor;

import java.util.List;
import java.util.zip.DataFormatException;

/**
 * Decompresses what the client sends with a crumple compressor (libdeflate where its natives load,
 * {@code java.util.zip} otherwise).
 *
 * <p>The compressor is shared with the {@link CompressionEncoder} of the same connection; see
 * there.</p>
 */
public final class CompressionDecoder extends MessageToMessageDecoder<ByteBuf> {

    private final int threshold;
    private final CrumpleCompressor compressor;

    public CompressionDecoder(final int threshold, final CrumpleCompressor compressor) {
        this.threshold = threshold;
        this.compressor = compressor;
    }

    @Override
    protected void decode(final ChannelHandlerContext ctx, final ByteBuf in, final List<Object> out) {
        if (!in.isReadable()) return;

        final int dataLength = VarInts.readVarInt(in);
        if (dataLength == 0) {

            out.add(in.readRetainedSlice(in.readableBytes()));
            return;
        }
        if (dataLength < threshold) {
            throw new DecoderException("Compress packet under the threshold (" + dataLength + ")");
        }
        if (dataLength > ProtocolConstants.MAX_PACKET_SIZE) {
            throw new DecoderException("Decompressed packet is too large (" + dataLength + ")");
        }

        final ByteBuf compatible = CrumpleBuffers.ensureCompatible(ctx.alloc(), compressor, in);
        final ByteBuf decompressed = CrumpleBuffers.preferredBuffer(ctx.alloc(), compressor, dataLength);
        boolean passedOn = false;
        try {
            compressor.inflate(compatible, decompressed, dataLength);
            // libdeflate refuses a stream that inflates to less than announced, crumple's Java fallback does not
            if (decompressed.readableBytes() != dataLength) {
                throw new DecoderException(
                        "Inconsistent inflated size : " + decompressed.readableBytes() + " != " + dataLength);
            }
            out.add(decompressed);
            passedOn = true;
        } catch (final DataFormatException e) {
            throw new DecoderException("Invalid zlib stream", e);
        } finally {
            compatible.release();
            if (!passedOn) {
                decompressed.release();
            }
        }
    }

    @Override
    public void handlerRemoved(final ChannelHandlerContext ctx) {
        compressor.close();
    }
}
