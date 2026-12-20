package fr.fidorial.event;

import fr.fidorial.event.player.PlayerEvent;

/// Marker for everything that can be [posted][EventBus#post(Event)] on the
/// [EventBus].
///
/// A listener subscribed to a type also receives its subtypes, so subscribing to an interface
/// such as [PlayerEvent] observes every player event.
///
/// @since 0.1.0
public interface Event {
}
