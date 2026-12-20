package fr.fidorial.event;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.function.Consumer;

/// Marks a method of a [Listener] as a handler of the event it takes.
///
/// The method takes exactly one parameter, the [event][Event] type to observe, and
/// returns `void`. It may be private and may be static. Subtypes of that event are delivered
/// too, exactly like with [EventBus#subscribe(Class, EventPriority, Consumer)].
///
/// ```java
/// public final class MyListener implements Listener {
///
///     @EventHandler
///     public void onJoin(final PlayerJoinEvent event) {
///         event.player().sendMessage(Component.text("Welcome!"));
///     }
///
///     @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
///     public void onBreak(final BlockBreakEvent event) {
///         // only called while the event is not cancelled
///     }
/// }
/// ```
///
/// @see EventBus#register(Listener)
/// @since 0.1.0
@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
public @interface EventHandler {

    /// {@return when the handler is called relative to the other listeners of the event}
    ///
    /// @since 0.1.0
    EventPriority priority() default EventPriority.NORMAL;

    /// {@return `true` to skip the handler while the event is [cancelled][Cancellable]}
    ///
    /// Only meaningful for events implementing [Cancellable]; ignored for the others.
    ///
    /// @since 0.1.0
    boolean ignoreCancelled() default false;
}
