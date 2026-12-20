package fr.fidorial.event.chat;

import net.kyori.adventure.chat.SignedMessage;

/// A [ChatEvent] for a message that carried a verified client signature.
///
/// @since 0.1.0
public interface SignedChatEvent extends ChatEvent {

    /// @return the verified signed message, carrying its signature, timestamp and salt
    /// @since 0.1.0
    SignedMessage signedMessage();
}
