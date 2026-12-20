package fr.fidorial.event.chat;

import fr.fidorial.event.Cancellable;
import fr.fidorial.event.player.PlayerEvent;
import net.kyori.adventure.text.Component;

/// Fired when a player sends a chat message, before it is broadcast.
///
/// Cancelling the event drops the message.
///
/// @see SignedChatEvent
/// @since 0.1.0
public interface ChatEvent extends PlayerEvent, Cancellable {

    /// {@return the message about to be broadcast, possibly replaced by a previous listener}
    ///
    /// @since 0.1.0
    Component message();

    /// Replaces the message about to be broadcast.
    ///
    /// @param message the message to broadcast instead
    /// @since 0.1.0
    void setMessage(Component message);
}
