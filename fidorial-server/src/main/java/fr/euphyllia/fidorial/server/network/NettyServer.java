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
import io.netty.util.concurrent.EventExecutor;
import io.netty.util.concurrent.Future;
import net.kyori.adventure.text.logger.slf4j.ComponentLogger;
import org.jspecify.annotations.Nullable;

import java.net.InetSocketAddress;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.StringJoiner;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;

public final class NettyServer {

    private static final ComponentLogger LOGGER = ComponentLogger.logger(NettyServer.class);
    private static final boolean IS_LINUX = System.getProperty("os.name", "").toLowerCase(Locale.ROOT).startsWith("linux");
    private static final long EVENT_LOOP_START_TIMEOUT_SECONDS = 10;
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

        final boolean ioUringWanted = server.config().network().useIoUring();
        if (ioUringWanted && !IoUring.isAvailable()) {
            LOGGER.warn("network.use-io-uring is enabled but io_uring cannot be used here, falling back to {}: {}",
                    fallbackName(), describeCauses(IoUring.unavailabilityCause()));
            LOGGER.debug("io_uring is unavailable", IoUring.unavailabilityCause());
        }
        Transport chosen = null;
        if (ioUringWanted && IoUring.isAvailable()) {
            final Transport ioUring = new Transport("io_uring",
                    new MultiThreadIoEventLoopGroup(1, IoUringIoHandler.newFactory()),
                    new MultiThreadIoEventLoopGroup(IoUringIoHandler.newFactory()),
                    IoUringServerSocketChannel.class);
            final int failed = failedEventLoops(ioUring);
            if (failed == 0) {
                chosen = ioUring;
            } else {
                LOGGER.warn("io_uring is available but {} of its {} event loops could not start (see the error above), "
                                + "falling back to {}. Set network.use-io-uring to false to skip io_uring on this host",
                        failed, ioUring.eventLoops(), fallbackName());
                ioUring.shutdown();
            }
        }
        if (chosen == null) {
            chosen = fallbackTransport();
        }
        LOGGER.debug("Using {} transport", chosen.name());
        transport = chosen.name();
        bossGroup = chosen.bossGroup();
        workerGroup = chosen.workerGroup();
        channelClass = chosen.channelClass();
    }

    public String transport() {
        return transport;
    }

    /**
     * @return how many event loops read and write the connections; each connection stays on one of them
     */
    public int ioThreads() {
        return workerGroup.executorCount();
    }

    /**
     * The event loops of one transport, and the class of its server channel.
     */
    private record Transport(String name, MultiThreadIoEventLoopGroup bossGroup, MultiThreadIoEventLoopGroup workerGroup,
                             Class<? extends ServerChannel> channelClass) {

        int eventLoops() {
            return bossGroup.executorCount() + workerGroup.executorCount();
        }

        void shutdown() {
            bossGroup.shutdownGracefully(0, 0, TimeUnit.SECONDS);
            workerGroup.shutdownGracefully(0, 0, TimeUnit.SECONDS);
        }
    }

    /**
     * The transport used without io_uring: epoll on Linux, kqueue on macOS, NIO elsewhere.
     */
    private static Transport fallbackTransport() {
        if (Epoll.isAvailable()) {
            return new Transport("epoll",
                    new MultiThreadIoEventLoopGroup(1, EpollIoHandler.newFactory()),
                    new MultiThreadIoEventLoopGroup(EpollIoHandler.newFactory()),
                    EpollServerSocketChannel.class);
        }
        if (KQueue.isAvailable()) {
            return new Transport("kqueue",
                    new MultiThreadIoEventLoopGroup(1, KQueueIoHandler.newFactory()),
                    new MultiThreadIoEventLoopGroup(KQueueIoHandler.newFactory()),
                    KQueueServerSocketChannel.class);
        }
        if (IS_LINUX) {
            // epoll ships with the server for Linux: without it, a native library failed to load
            LOGGER.warn("epoll cannot be used, falling back to the slower NIO transport: {}",
                    describeCauses(Epoll.unavailabilityCause()));
            LOGGER.debug("epoll is unavailable", Epoll.unavailabilityCause());
        }
        return new Transport("nio",
                new MultiThreadIoEventLoopGroup(1, NioIoHandler.newFactory()),
                new MultiThreadIoEventLoopGroup(NioIoHandler.newFactory()),
                NioServerSocketChannel.class);
    }

    private static String fallbackName() {
        return Epoll.isAvailable() ? "epoll" : KQueue.isAvailable() ? "kqueue" : "NIO";
    }

    /**
     * Starts every event loop of a transport, and counts those that stopped while starting.
     *
     * <p>Netty starts an event loop on its first task. One whose start fails stops at once: the tasks
     * it was given still run, but while it shuts down, which is how they tell it apart.</p>
     */
    private static int failedEventLoops(final Transport transport) {
        final List<Future<Boolean>> starts = new ArrayList<>();
        int failed = 0;
        for (final MultiThreadIoEventLoopGroup group : List.of(transport.bossGroup(), transport.workerGroup())) {
            for (final EventExecutor eventLoop : group) {
                try {
                    starts.add(eventLoop.submit(() -> !eventLoop.isShuttingDown()));
                } catch (final RejectedExecutionException e) {
                    failed++;
                }
            }
        }
        for (final Future<Boolean> start : starts) {
            if (!start.awaitUninterruptibly(EVENT_LOOP_START_TIMEOUT_SECONDS, TimeUnit.SECONDS)
                    || !start.isSuccess() || !Boolean.TRUE.equals(start.getNow())) {
                failed++;
            }
        }
        return failed;
    }

    /**
     * The causes of a failure on one line, outermost first: the root cause of a missing native
     * transport (an old kernel, a system call refused by seccomp...) is usually the last one.
     */
    private static String describeCauses(final @Nullable Throwable failure) {
        if (failure == null) {
            return "no reason given by Netty";
        }
        final StringJoiner causes = new StringJoiner(" <- ");
        Throwable cause = failure;
        for (int depth = 0; cause != null && depth < 8; depth++) {
            causes.add(cause.toString());
            cause = cause.getCause() == cause ? null : cause.getCause();
        }
        return causes.toString();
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
