package fr.euphyllia.fidorial.server.network.serialization.util;

import fr.euphyllia.fidorial.server.network.serialization.VarInts;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.EncoderException;
import io.netty.handler.codec.MessageToByteEncoder;

/**
 * Puts the length of each packet in front of it, until {@link CompressionEncoder} takes over.
 */
public final class FrameEncoder extends MessageToByteEncoder<ByteBuf> {

    /**
     * The longest frame a client accepts: what a VarInt of 3 bytes can hold.
     */
    static final int MAX_FRAME_LENGTH = (1 << 21) - 1;

    @Override
    protected ByteBuf allocateBuffer(final ChannelHandlerContext ctx, final ByteBuf msg, final boolean preferDirect) {
        final int size = VarInts.varIntSize(msg.readableBytes()) + msg.readableBytes();
        return preferDirect ? ctx.alloc().ioBuffer(size) : ctx.alloc().heapBuffer(size);
    }

    @Override
    protected void encode(final ChannelHandlerContext ctx, final ByteBuf msg, final ByteBuf out) {
        writeFrameLength(out, msg.readableBytes());
        out.writeBytes(msg);
    }

    static void writeFrameLength(final ByteBuf out, final int length) {
        checkFrameLength(length);
        VarInts.writeVarInt(out, length);
    }

    static void checkFrameLength(final int length) {
        if (length > MAX_FRAME_LENGTH) {
            throw new EncoderException("Packet too large: a frame of " + length
                    + " bytes, over the " + MAX_FRAME_LENGTH + " a client accepts");
        }
    }
}
