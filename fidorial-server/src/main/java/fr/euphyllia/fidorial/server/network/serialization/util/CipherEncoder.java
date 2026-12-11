package fr.euphyllia.fidorial.server.network.serialization.util;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToMessageEncoder;
import io.papermc.crumple.CrumpleBuffers;
import io.papermc.crumple.encryption.CrumpleCipher;

import java.util.List;

/**
 * Encrypts what the server sends with a crumple cipher (OpenSSL where its natives load,
 * {@code javax.crypto} otherwise).
 *
 * <p>The frame is encrypted in place: this handler sits right after {@link FrameEncoder} or
 * {@link CompressionEncoder}, which write every frame into a buffer of its own, so no other channel
 * can see the bytes change. The handler owns the cipher and closes it when it is removed from the
 * pipeline.</p>
 */
public final class CipherEncoder extends MessageToMessageEncoder<ByteBuf> {

    private final CrumpleCipher cipher;

    public CipherEncoder(final CrumpleCipher cipher) {
        this.cipher = cipher;
    }

    @Override
    protected void encode(final ChannelHandlerContext ctx, final ByteBuf msg, final List<Object> out) {
        // msg itself, retained, when the cipher can work on it; a copy in the kind of buffer it needs otherwise
        final ByteBuf compatible = CrumpleBuffers.ensureCompatible(ctx.alloc(), cipher, msg);
        boolean passedOn = false;
        try {
            cipher.process(compatible);
            out.add(compatible);
            passedOn = true;
        } finally {
            if (!passedOn) {
                compatible.release();
            }
        }
    }

    @Override
    public void handlerRemoved(final ChannelHandlerContext ctx) {
        cipher.close();
    }
}
