package fr.fidorial.event.server;

import fr.fidorial.Server;
import fr.fidorial.event.Event;

/// Fired once the server has finished starting: worlds are loaded, plugins are enabled and the
/// network is listening.
///
/// @since 0.1.0
public interface ServerStartedEvent extends Event {

    /// {@return the server that started}
    ///
    /// @since 0.1.0
    Server server();
}
