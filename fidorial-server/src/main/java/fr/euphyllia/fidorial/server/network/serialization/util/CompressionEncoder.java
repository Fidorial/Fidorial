package fr.euphyllia.fidorial.server.network.serialization.util;

import fr.euphyllia.fidorial.server.network.serialization.VarInts;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToByteEncoder;

import java.util.zip.Deflater;

public final class CompressionEncoder extends MessageToByteEncoder<ByteBuf> {

    private static final int MAX_VAR_INT_BYTES = 5;

    private final int threshold;
    private final Deflater deflater = new Deflater(Deflater.DEFAULT_COMPRESSION);
    // the encoder runs on its channel's event loop only, so one output chunk serves every packet
    private final byte[] chunk = new byte[8192];

    public CompressionEncoder(final int threshold) {
        this.threshold = threshold;
    }

    @Override
    protected ByteBuf allocateBuffer(final ChannelHandlerContext ctx, final ByteBuf msg, final boolean preferDirect) {
        // sized once for the packet, instead of grown from 256 bytes by doubling
        final int initial = msg.readableBytes() + MAX_VAR_INT_BYTES;
        return preferDirect ? ctx.alloc().ioBuffer(initial) : ctx.alloc().heapBuffer(initial);
    }

    @Override
    protected void encode(final ChannelHandlerContext ctx, final ByteBuf msg, final ByteBuf out) {
        final int uncompressed = msg.readableBytes();
        if (uncompressed < threshold) {
            VarInts.writeVarInt(out, 0);
            out.writeBytes(msg);
            return;
        }

        VarInts.writeVarInt(out, uncompressed);
        // read in place, without copying the packet into a new array first
        deflater.setInput(msg.nioBuffer());
        deflater.finish();
        while (!deflater.finished()) {
            final int n = deflater.deflate(chunk);
            out.writeBytes(chunk, 0, n);
        }
        deflater.reset();
        msg.skipBytes(uncompressed);
    }

    @Override
    public void handlerRemoved(final ChannelHandlerContext ctx) {
        deflater.end();
    }
}
