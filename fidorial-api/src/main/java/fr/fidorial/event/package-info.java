/// The event bus: subscribing to, posting and cancelling events.
///
/// Listen to one event with a lambda through
/// [EventBus#subscribe(Class, Consumer)], or group
/// several handlers in one [Listener] class, each one a method annotated with
/// [EventHandler], and subscribe them all with
/// [EventBus#register(Listener)].
///
/// @since 0.1.0
package fr.fidorial.event;

import java.util.function.Consumer;
