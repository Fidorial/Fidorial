package fr.fidorial.event;

import fr.fidorial.plugin.PluginContext;

import java.util.function.Consumer;

/// Dispatches [events][Event] to the listeners subscribed to them.
///
/// Events are delivered synchronously, on the thread that [posts][#post(Event)] them,
/// usually the region thread owning the block or entity involved. A listener that throws is logged
/// and does not prevent the other listeners from running.
///
/// Every subscription has an owner, released all at once by [#unsubscribeAll(Object)]. The
/// bus returned by [PluginContext#events()] is bound to its plugin: what is
/// subscribed through it is released when the plugin is disabled, whatever the thread it was
/// subscribed from.
///
/// @since 0.1.0
public interface EventBus {

    /// Subscribes a listener at [EventPriority#NORMAL] priority.
    ///
    /// @param type     the event type to observe; subtypes are delivered too
    /// @param listener the listener to call
    /// @param <E>      the event type
    /// @return the handle of the subscription
    /// @since 0.1.0
    default <E extends Event> Subscription subscribe(final Class<E> type, final Consumer<E> listener) {
        return subscribe(type, EventPriority.NORMAL, listener);
    }

    /// Subscribes a listener.
    ///
    /// @param type     the event type to observe; subtypes are delivered too
    /// @param priority when the listener is called relative to the others
    /// @param listener the listener to call
    /// @param <E>      the event type
    /// @return the handle of the subscription
    /// @since 0.1.0
    <E extends Event> Subscription subscribe(Class<E> type, EventPriority priority, Consumer<E> listener);

    /// Subscribes every [EventHandler] method of a listener, each with the priority its
    /// annotation gives.
    ///
    /// The methods declared by the listener's class and its superclasses are scanned once, here;
    /// an override without the annotation is not a handler. Every method is checked before the first
    /// one is subscribed, so a listener with a bad handler subscribes nothing.
    ///
    /// Each handler is an ordinary subscription: it has the same owner as
    /// [#subscribe(Class, EventPriority, Consumer)] would give it and is released with
    /// [#unsubscribeAll(Object)].
    ///
    /// @param listener the listener whose handlers to subscribe
    /// @return a handle releasing every handler of the listener at once
    /// @throws IllegalArgumentException if the listener has no [EventHandler] method, or one of
    ///                                  them does not take a single [Event] or does not return
    ///                                  `void`
    /// @since 0.1.0
    Subscription register(Listener listener);

    /// Delivers an event to every matching listener, in priority order, on the calling thread.
    ///
    /// @param event the event to deliver
    /// @param <E>   the event type
    /// @return the same event, as left by the listeners
    /// @since 0.1.0
    <E extends Event> E post(E event);

    /// Unsubscribes every listener owned by `owner`.
    ///
    /// @param owner the owner of the subscriptions, usually a [fr.fidorial.plugin.Plugin]
    /// @since 0.1.0
    void unsubscribeAll(Object owner);
}
