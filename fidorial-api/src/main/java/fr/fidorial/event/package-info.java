/**
 * The event bus: subscribing to, posting and cancelling events.
 *
 * <p>Listen to one event with a lambda through
 * {@link EventBus#subscribe(Class, Consumer)}, or group
 * several handlers in one {@link Listener} class, each one a method annotated with
 * {@link EventHandler}, and subscribe them all with
 * {@link EventBus#register(Listener)}.</p>
 *
 * @since 0.1.0
 */
package fr.fidorial.event;

import java.util.function.Consumer;
