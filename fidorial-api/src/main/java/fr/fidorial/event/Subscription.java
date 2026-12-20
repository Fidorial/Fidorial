package fr.fidorial.event;

/// The handle of a listener subscribed to an [EventBus].
///
/// Closing it, for instance through try-with-resources, unsubscribes the listener.
///
/// @since 0.1.0
public interface Subscription extends AutoCloseable {

    /// {@return `true` until the listener is unsubscribed}
    ///
    /// @since 0.1.0
    boolean isActive();

    /// Unsubscribes the listener. Calling it again does nothing.
    ///
    /// @since 0.1.0
    void unsubscribe();

    /// Unsubscribes the listener, exactly like [#unsubscribe()].
    ///
    /// @since 0.1.0
    @Override
    default void close() {
        unsubscribe();
    }
}
