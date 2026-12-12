package fr.euphyllia.fidorial.server.network.serialization.util;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToMessageDecoder;
import io.papermc.crumple.CrumpleBuffers;
import io.papermc.crumple.encryption.CrumpleCipher;

import java.util.List;

/**
 * Decrypts what the client sends, in place, with a crumple cipher (OpenSSL where its natives
 * load, {@code javax.crypto} otherwise).
 *
 * <p>The handler owns the cipher and closes it when it is removed from the pipeline.</p>
 */
public final class CipherDecoder extends MessageToMessageDecoder<ByteBuf> {

    private final CrumpleCipher cipher;

    public CipherDecoder(final CrumpleCipher cipher) {
        this.cipher = cipher;
    }

    @Override
    protected void decode(final ChannelHandlerContext ctx, final ByteBuf msg, final List<Object> out) {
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
