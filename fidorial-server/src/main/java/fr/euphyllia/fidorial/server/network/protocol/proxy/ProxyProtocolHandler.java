package fr.euphyllia.fidorial.server.network.protocol.proxy;

import com.google.common.base.Preconditions;
import com.google.common.base.Throwables;
import com.google.common.net.InetAddresses;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInboundHandlerAdapter;
import io.netty.channel.ChannelPipeline;
import io.netty.handler.codec.haproxy.HAProxyCommand;
import io.netty.handler.codec.haproxy.HAProxyMessage;
import io.netty.handler.codec.haproxy.HAProxyMessageDecoder;
import io.netty.handler.codec.haproxy.HAProxyProtocolException;
import io.netty.util.ReferenceCountUtil;
import net.kyori.adventure.text.logger.slf4j.ComponentLogger;
import org.jspecify.annotations.Nullable;

import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.Consumer;

/**
 * Reads the PROXY protocol header (v1 or v2) that HAProxy, and the load balancers and anti-DDoS services
 * speaking its protocol, send ahead of what the client sends, and hands over the address of that client.
 *
 * <p>The header is decoded by a {@link HAProxyMessageDecoder} placed in front of this handler: both
 * leave the pipeline once it is read, so that what follows reaches the Minecraft protocol untouched,
 * bytes sent in the same segment as the header included. A connection that does not start with a valid
 * header is closed, as soon as its first bytes show it: a Minecraft client connecting directly is
 * turned away at once rather than left waiting.</p>
 *
 * <p>The header of a {@code LOCAL} connection, opened by the proxy itself for a health check, and one
 * that carries no IP address ({@code UNKNOWN}, {@code AF_UNIX}) leave the address of the socket in place,
 * as the specification asks.</p>
 *
 * @see <a href="https://github.com/haproxy/haproxy/blob/master/doc/proxy-protocol.txt">The PROXY protocol</a>
 */
public final class ProxyProtocolHandler extends ChannelInboundHandlerAdapter {

    public static final String DECODER_NAME = "proxy-protocol-decoder";
    public static final String HANDLER_NAME = "proxy-protocol";

    private static final ComponentLogger LOGGER = ComponentLogger.logger(ProxyProtocolHandler.class);

    // A proxy that sends no header is a mistake worth a warning, but anyone who can reach the port can
    // send garbage: one warning a minute at most, the others are logged at debug level.
    private static final long WARNING_INTERVAL_NANOS = TimeUnit.MINUTES.toNanos(1);
    private static final AtomicLong NEXT_WARNING = new AtomicLong(System.nanoTime());

    private final Consumer<InetSocketAddress> clientAddress;
    // The address of the socket, kept for the logs: a channel the decoder closed no longer has it.
    private @Nullable SocketAddress peer;
    // Set once the connection is refused: what still comes is dropped while the channel closes.
    private boolean refused;

    /**
     * @param clientAddress receives the address of the client the header announced, on the event loop
     *                      of the channel, before anything else the client sent is read
     */
    public ProxyProtocolHandler(final Consumer<InetSocketAddress> clientAddress) {
        Preconditions.checkArgument(clientAddress != null, "The receiver of the client address must not be null");
        this.clientAddress = clientAddress;
    }

    /**
     * Puts the decoder of the header and the handler at the front of a pipeline.
     *
     * @param pipeline      the pipeline of a connection that has not read anything yet
     * @param clientAddress receives the address of the client the header announced
     */
    public static void addTo(final ChannelPipeline pipeline, final Consumer<InetSocketAddress> clientAddress) {
        pipeline.addFirst(HANDLER_NAME, new ProxyProtocolHandler(clientAddress));
        pipeline.addFirst(DECODER_NAME, new HeaderDecoder());
    }

    @Override
    public void handlerAdded(final ChannelHandlerContext ctx) {
        this.peer = ctx.channel().remoteAddress();
    }

    @Override
    public void channelRead(final ChannelHandlerContext ctx, final Object msg) {
        if (refused) {
            ReferenceCountUtil.release(msg);
            return;
        }
        if (!(msg instanceof final HAProxyMessage message)) {
            ctx.fireChannelRead(msg);
            return;
        }
        final @Nullable InetSocketAddress address;
        try {
            address = clientAddress(message);
        } catch (final IllegalArgumentException e) {
            refuse(ctx, "malformed address in " + message);
            return;
        } finally {
            message.release();
        }
        // the decoder removes itself once it returns, and hands what followed the header to the next handler
        ctx.pipeline().remove(this);
        if (address == null) {
            LOGGER.debug("{} sent a PROXY protocol header without a client address, keeping its own", peer);
            return;
        }
        LOGGER.debug("{} relays a connection from {}", peer, address);
        clientAddress.accept(address);
    }

    /**
     * Reads the address of the client a header announced.
     *
     * @param message the header
     * @return the address of the client, or {@code null} when the address of the socket stands
     * @throws IllegalArgumentException if the header carries an address that is not an IP address
     */
    static @Nullable InetSocketAddress clientAddress(final HAProxyMessage message) {
        if (message.command() != HAProxyCommand.PROXY) {
            return null;
        }
        return switch (message.proxiedProtocol().addressFamily()) {
            case AF_IPv4, AF_IPv6 -> new InetSocketAddress(
                    InetAddresses.forString(message.sourceAddress()), message.sourcePort());
            case AF_UNIX, AF_UNSPEC -> null;
        };
    }

    @Override
    public void exceptionCaught(final ChannelHandlerContext ctx, final Throwable cause) {
        if (refused) {
            return;
        }
        if (Throwables.getCausalChain(cause).stream().anyMatch(HAProxyProtocolException.class::isInstance)) {
            refuse(ctx, Throwables.getRootCause(cause).getMessage());
            return;
        }
        ctx.fireExceptionCaught(cause);
    }

    private void refuse(final ChannelHandlerContext ctx, final @Nullable String reason) {
        refused = true;
        final long now = System.nanoTime();
        final long next = NEXT_WARNING.get();
        if (now - next >= 0 && NEXT_WARNING.compareAndSet(next, now + WARNING_INTERVAL_NANOS)) {
            LOGGER.warn("Closed {}: no valid PROXY protocol header ({}). With network.proxy-protocol enabled, "
                            + "clients can only connect through a proxy that sends one, such as HAProxy "
                            + "with send-proxy-v2. Logged once a minute at most",
                    peer, reason);
        } else {
            LOGGER.debug("Closed {}: no valid PROXY protocol header ({})", peer, reason);
        }
        ctx.close();
    }

    /**
     * Netty's decoder, which also gives up as soon as the first bytes cannot begin a header. Netty's own
     * waits for a whole line before it checks the text one, and a Minecraft client that connects
     * directly sends a few dozen bytes, then waits for an answer that would never come.
     */
    private static final class HeaderDecoder extends HAProxyMessageDecoder {

        private static final byte[] V1_SIGNATURE = "PROXY ".getBytes(StandardCharsets.US_ASCII);
        private static final byte[] V2_SIGNATURE =
                {0x0D, 0x0A, 0x0D, 0x0A, 0x00, 0x0D, 0x0A, 0x51, 0x55, 0x49, 0x54, 0x0A};

        // how many bytes of the signatures were compared so far
        private int compared;
        private boolean maybeV1 = true;
        private boolean maybeV2 = true;

        @Override
        public void channelRead(final ChannelHandlerContext ctx, final Object msg) throws Exception {
            if (compared < V2_SIGNATURE.length && msg instanceof final ByteBuf buf) {
                final int count = Math.min(buf.readableBytes(), V2_SIGNATURE.length - compared);
                for (int i = 0; i < count; i++, compared++) {
                    final byte value = buf.getByte(buf.readerIndex() + i);
                    maybeV1 = maybeV1 && (compared >= V1_SIGNATURE.length || value == V1_SIGNATURE[compared]);
                    maybeV2 = maybeV2 && value == V2_SIGNATURE[compared];
                }
                if (!maybeV1 && !maybeV2) {
                    buf.release();
                    throw new HAProxyProtocolException("the connection does not start with a PROXY protocol signature");
                }
            }
            super.channelRead(ctx, msg);
        }
    }
}
