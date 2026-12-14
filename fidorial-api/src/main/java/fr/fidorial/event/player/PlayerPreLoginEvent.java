package fr.fidorial.event.player;

import fr.fidorial.entity.player.profile.PlayerProfile;
import fr.fidorial.event.Cancellable;
import fr.fidorial.event.Event;
import fr.fidorial.network.Connection;
import net.kyori.adventure.text.Component;

import java.util.Optional;
import java.util.concurrent.CompletionStage;

/**
 * Called when a client announces the name it logs in with, before the server checks who it is.
 *
 * <p>The server checks the identity of the client with Mojang in online mode, or takes the one the
 * Velocity proxy forwards. A plugin that knows the identity of the client by other means, such as a
 * bridge for other editions of the game, can vouch for it with {@link #authenticate(PlayerProfile)}: the
 * server then skips its own check, and logs the client in with that profile.
 * {@link PlayerLoginAttemptEvent} follows, whatever the identity was established by.</p>
 *
 * <p>Listeners run on the network thread of the connection and must not block it: hand slow work to
 * {@link #delayUntil(CompletionStage)}.</p>
 *
 * @since 0.1.0
 */
public interface PlayerPreLoginEvent extends Event, Cancellable {

    /**
     * Gets the connection the client logs in on.
     *
     * @return the connection
     * @since 0.1.0
     */
    Connection connection();

    /**
     * Gets the name the client asked to log in with.
     *
     * @return the name
     * @since 0.1.0
     */
    String username();

    /**
     * Vouches for the identity of the client: the server logs it in with {@code profile}, without checking
     * it with Mojang or a proxy.
     *
     * <p>Only vouch for an identity you verified yourself: whoever the profile names, the server lets the
     * client play as them.</p>
     *
     * @param profile the identity of the client, with its skin
     * @throws IllegalArgumentException if {@code profile} is null
     * @since 0.1.0
     */
    void authenticate(PlayerProfile profile);

    /**
     * Gets the identity a listener vouched for.
     *
     * @return the profile, or empty if the server checks the identity itself
     * @since 0.1.0
     */
    Optional<PlayerProfile> authenticatedProfile();

    /**
     * Holds the login until {@code stage} completes: nothing else the client sends is read meanwhile.
     *
     * <p>Once every stage passed to this method has completed, the server reads the event again, with the
     * changes made to it in the meantime. A stage that completes exceptionally refuses the connection. Call
     * this while handling the event: the server stops accepting stages once every listener has run.</p>
     *
     * @param stage the work to wait for
     * @throws IllegalArgumentException if {@code stage} is null
     * @throws IllegalStateException    if every listener has already run
     * @since 0.1.0
     */
    void delayUntil(CompletionStage<?> stage);

    /**
     * Refuses the connection, disconnecting the client with the given reason.
     *
     * @param reason the message shown to the client
     * @throws IllegalArgumentException if {@code reason} is null
     * @since 0.1.0
     */
    void refuse(Component reason);

    /**
     * Gets the reason the connection was refused.
     *
     * @return the reason, or empty when none was given - including when the event was cancelled
     * through {@link #setCancelled(boolean)}
     * @since 0.1.0
     */
    Optional<Component> refusal();
}
