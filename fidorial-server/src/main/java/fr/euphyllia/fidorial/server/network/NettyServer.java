package fr.euphyllia.fidorial.server.network;

import fr.euphyllia.fidorial.server.FidorialServer;
import fr.euphyllia.fidorial.server.configuration.ServerConfiguration;
import fr.euphyllia.fidorial.server.network.connection.ClientConnection;
import fr.euphyllia.fidorial.server.network.protocol.proxy.ProxyProtocolHandler;
import fr.euphyllia.fidorial.server.network.serialization.util.FrameDecoder;
import fr.euphyllia.fidorial.server.network.serialization.util.FrameEncoder;
import io.netty.bootstrap.ServerBootstrap;
import io.netty.channel.Channel;
import io.netty.channel.ChannelInitializer;
import io.netty.channel.ChannelOption;
import io.netty.channel.ChannelPipeline;
import io.netty.channel.MultiThreadIoEventLoopGroup;
import io.netty.channel.ServerChannel;
import io.netty.channel.epoll.Epoll;
import io.netty.channel.epoll.EpollIoHandler;
import io.netty.channel.epoll.EpollServerSocketChannel;
import io.netty.channel.kqueue.KQueue;
import io.netty.channel.kqueue.KQueueIoHandler;
import io.netty.channel.kqueue.KQueueServerSocketChannel;
import io.netty.channel.nio.NioIoHandler;
import io.netty.channel.socket.SocketChannel;
import io.netty.channel.socket.nio.NioServerSocketChannel;
import io.netty.channel.uring.IoUring;
import io.netty.channel.uring.IoUringIoHandler;
import io.netty.channel.uring.IoUringServerSocketChannel;
import net.kyori.adventure.text.logger.slf4j.ComponentLogger;
import org.jspecify.annotations.Nullable;

import java.net.InetSocketAddress;

public final class NettyServer {

    private static final ComponentLogger LOGGER = ComponentLogger.logger(NettyServer.class);
    private final FidorialServer server;
    private final int port;
    private final ServerConfiguration.ProxyProtocol proxyProtocol;
    private final MultiThreadIoEventLoopGroup bossGroup;
    private final MultiThreadIoEventLoopGroup workerGroup;
    private final Class<? extends ServerChannel> channelClass;
    private final String transport;
    private @Nullable Channel channel;

    public NettyServer(final FidorialServer server, final int port) {
        this.server = server;
        this.port = port;
        this.proxyProtocol = server.config().network().proxyProtocol();
        // before any connection can install compression or encryption
        PacketCodecs.load(server.config().network().useNativeCodecs());

        if (server.config().network().useIoUring() && IoUring.isAvailable()) {
            LOGGER.debug("Using io_uring transport");
            transport = "io_uring";
            bossGroup = new MultiThreadIoEventLoopGroup(1, IoUringIoHandler.newFactory());
            workerGroup = new MultiThreadIoEventLoopGroup(IoUringIoHandler.newFactory());
            channelClass = IoUringServerSocketChannel.class;
        } else if (Epoll.isAvailable()) {
            LOGGER.debug("Using epoll transport");
            transport = "epoll";
            bossGroup = new MultiThreadIoEventLoopGroup(1, EpollIoHandler.newFactory());
            workerGroup = new MultiThreadIoEventLoopGroup(EpollIoHandler.newFactory());
            channelClass = EpollServerSocketChannel.class;
        } else if (KQueue.isAvailable()) {
            LOGGER.debug("Using kqueue transport");
            transport = "kqueue";
            bossGroup = new MultiThreadIoEventLoopGroup(1, KQueueIoHandler.newFactory());
            workerGroup = new MultiThreadIoEventLoopGroup(KQueueIoHandler.newFactory());
            channelClass = KQueueServerSocketChannel.class;
        } else {
            LOGGER.debug("Using NIO transport");
            transport = "nio";
            bossGroup = new MultiThreadIoEventLoopGroup(1, NioIoHandler.newFactory());
            workerGroup = new MultiThreadIoEventLoopGroup(NioIoHandler.newFactory());
            channelClass = NioServerSocketChannel.class;
        }
    }

    public String transport() {
        return transport;
    }

    public void bind() throws InterruptedException {
        final ServerBootstrap bootstrap = new ServerBootstrap()
                .group(bossGroup, workerGroup)
                .channel(channelClass)
                .childOption(ChannelOption.TCP_NODELAY, true)
                .childHandler(new ChannelInitializer<SocketChannel>() {
                    @Override
                    protected void initChannel(final SocketChannel ch) {
                        initConnection(ch);
                    }
                });
        this.channel = bootstrap.bind(port).sync().channel();
    }

    /**
     * Sets up the pipeline of a connection that was just accepted.
     */
    private void initConnection(final SocketChannel ch) {
        if (proxyProtocol.enabled() && !trustsProxy(ch.remoteAddress())) {
            // Closed before anything is read, so that no one but the proxies can send a header and claim any address.
            LOGGER.debug("Closed {}: not one of network.proxy-protocol.trusted-proxies", ch.remoteAddress());
            ch.close();
            return;
        }
        final ClientConnection connection = new ClientConnection(server);
        final ChannelPipeline pipeline = ch.pipeline()
                .addLast("frame-decoder", new FrameDecoder())
                .addLast("frame-encoder", new FrameEncoder())
                .addLast("handler", connection);
        if (proxyProtocol.enabled()) {
            ProxyProtocolHandler.addTo(pipeline, connection::setProxiedAddress);
        }
    }

    private boolean trustsProxy(final @Nullable InetSocketAddress peer) {
        return peer != null && peer.getAddress() != null && proxyProtocol.trusts(peer.getAddress());
    }

    public void shutdown() {
        if (channel != null) channel.close();
        bossGroup.shutdownGracefully();
        workerGroup.shutdownGracefully();
    }
}
