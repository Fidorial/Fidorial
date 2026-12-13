package fr.fidorial.event;

import java.util.function.Consumer;

/**
 * A class grouping several event handlers, each one a method annotated with {@link EventHandler}.
 *
 * <p>Registering it with {@link EventBus#register(Listener)} subscribes every handler at once,
 * instead of calling {@link EventBus#subscribe(Class, EventPriority, Consumer)}
 * once per event.</p>
 *
 * @see EventHandler
 * @since 0.1.0
 */
public interface Listener {
}
