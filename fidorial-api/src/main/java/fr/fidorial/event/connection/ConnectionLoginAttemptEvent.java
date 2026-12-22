package fr.fidorial.event.connection;

import fr.fidorial.entity.player.Player;
import fr.fidorial.entity.player.profile.PlayerProfile;
import fr.fidorial.event.Cancellable;
import fr.fidorial.event.Event;
import fr.fidorial.network.Connection;
import net.kyori.adventure.key.Key;
import net.kyori.adventure.text.Component;

import java.util.Optional;
import java.util.function.Consumer;

/// Called when a client attempts to log in.
///
/// Listeners can refuse the connection with [#refuse(Component)]. This is preferred over
/// [#setCancelled(boolean)], which does not allow you to say why. To decide from a cookie, such as one
/// stored by the server that transferred the player here, use [#retrieveCookie(Key, Consumer)]: the
/// login waits for the client's answer.
///
/// A player the server turns away by itself, as it is banned, off the whitelist or one too many for a
/// full server, is already [refused][#refusal()] when this event is called. A listener may let it in all
/// the same with [#setCancelled(boolean)], for example to keep a way into a full server for the staff.
///
/// @since 0.1.0
public interface ConnectionLoginAttemptEvent extends Event, Cancellable {

    /// Gets the connection the client logs in on.
    ///
    /// @return the connection
    /// @since 0.1.0
    Connection connection();

    /// Gets the identity the client is connecting with.
    ///
    /// @return the profile
    /// @since 0.1.0
    PlayerProfile profile();

    /// Gets the address the client is connecting from.
    ///
    /// When a proxy sits in front of the server, this is the address the proxy forwarded, not the
    /// proxy's own.
    ///
    /// @return the client address
    /// @since 0.1.0
    String address();

    /// Checks whether this identity was actually verified, by Mojang, by the Velocity proxy, or by a plugin
    /// that [vouched][ConnectionPreLoginEvent#authenticate(PlayerProfile)] for it.
    ///
    /// `false` means the server is running in offline mode and the uuid was derived from
    /// the name the client asked for, so it proves nothing. Treat anything security-sensitive
    /// accordingly.
    ///
    /// @return `true` if the identity was verified
    /// @since 0.1.0
    boolean authenticated();

    /// Checks whether the client was sent here by another server, with a transfer.
    ///
    /// Only clients the server accepts transfers from get this far: with
    /// `network.accepts-transfers` off, they are turned away before this event. The flag is
    /// whatever the client announced, so it does not prove which server sent it.
    ///
    /// @return `true` if the client announced a transfer
    /// @since 0.1.0
    boolean transferred();

    /// Asks the client for a cookie, and holds the login until it answers.
    ///
    /// `action` receives the content of the cookie, or an empty optional if the client has none,
    /// and can still [refuse][#refuse(Component)] the connection: the server decides once every
    /// cookie asked for has been answered. Call this while handling the event, or from the action of
    /// another cookie; the action runs on the network thread, so it must not block. If it throws, the
    /// connection is refused.
    ///
    /// ```java
    /// event.retrieveCookie(TICKET, ticket -> {
    ///     if (ticket.isEmpty() || !tickets.verify(ticket.get())) {
    ///         event.refuse(Component.text("Join through the lobby"));
    ///     }
    /// });
    /// ```
    ///
    /// Clients only keep cookies through a [transfer][#transferred()]: a client connecting
    /// directly has none. The client can send back anything, so sign the cookies you need to trust.
    ///
    /// @param key    the identifier of the cookie
    /// @param action what to do with the cookie, once the client has answered
    /// @throws IllegalArgumentException if `key` or `action` is null
    /// @see Player#storeCookie(Key, byte[])
    /// @since 0.1.0
    void retrieveCookie(Key key, Consumer<Optional<byte[]>> action);

    /// Refuses the connection, disconnecting the client with the given reason.
    ///
    /// @param reason the message shown to the client
    /// @throws IllegalArgumentException if `reason` is null
    /// @since 0.1.0
    void refuse(Component reason);

    /// Gets the reason the connection was refused.
    ///
    /// @return the reason, or empty when none was given - including when the event was cancelled
    /// through [#setCancelled(boolean)]
    /// @since 0.1.0
    Optional<Component> refusal();

    /// Refuses or re-allows the connection.
    ///
    /// Prefer [#refuse(Component)], which lets you say why. Re-allowing a connection another
    /// listener refused also drops the reason it gave.
    ///
    /// @param cancelled whether the connection should be refused
    /// @since 0.1.0
    @Override
    void setCancelled(boolean cancelled);
}
