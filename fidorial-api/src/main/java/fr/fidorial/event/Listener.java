package fr.fidorial.event;

import java.util.function.Consumer;

/// A class grouping several event handlers, each one a method annotated with [EventHandler].
///
/// Registering it with [EventBus#register(Listener)] subscribes every handler at once,
/// instead of calling [EventBus#subscribe(Class, EventPriority, Consumer)]
/// once per event.
///
/// @see EventHandler
/// @since 0.1.0
public interface Listener {
}
