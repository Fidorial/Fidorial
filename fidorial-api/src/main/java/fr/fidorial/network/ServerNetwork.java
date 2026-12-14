package fr.fidorial.network;

/**
 * How the server meets its clients: the port it listens on, and who vouches for their identity.
 *
 * @since 0.1.0
 */
public interface ServerNetwork {

    /**
     * Gets the port the server listens on, on every network interface.
     *
     * @return the port
     * @since 0.1.0
     */
    int port();

    /**
     * Checks whether players are authenticated with Mojang.
     *
     * <p>Behind a proxy, the proxy authenticates players instead: see {@link #proxyMode()}.</p>
     *
     * @return {@code true} in online mode
     * @since 0.1.0
     */
    boolean onlineMode();

    /**
     * Gets the proxy players must connect through.
     *
     * @return the proxy mode, {@link ProxyMode#NONE} when players connect directly
     * @since 0.1.0
     */
    ProxyMode proxyMode();

    /**
     * The proxies the server can sit behind.
     *
     * @since 0.1.0
     */
    enum ProxyMode {
        /**
         * Players connect directly to the server.
         *
         * @since 0.1.0
         */
        NONE,
        /**
         * Players connect through a Velocity proxy, which forwards their identity and address.
         *
         * @since 0.1.0
         */
        VELOCITY
    }
}
