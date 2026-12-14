package fr.euphyllia.fidorial.server.events.player;

import com.google.common.base.Preconditions;
import fr.euphyllia.fidorial.server.events.connection.EventDelays;
import fr.fidorial.entity.player.profile.PlayerProfile;
import fr.fidorial.event.player.PlayerPreLoginEvent;
import fr.fidorial.network.Connection;
import net.kyori.adventure.text.Component;
import org.jspecify.annotations.Nullable;

import java.util.Optional;
import java.util.concurrent.CompletionStage;

/**
 * The start of a login, as its listeners see it.
 *
 * <p>Listeners that {@linkplain #delayUntil(CompletionStage) delay} the login change it from other
 * threads: every field is volatile.</p>
 */
public final class PlayerPreLoginEventImpl implements PlayerPreLoginEvent {

    private final Connection connection;
    private final String username;
    private final EventDelays delays = new EventDelays("PlayerPreLoginEvent");

    private volatile @Nullable PlayerProfile authenticatedProfile;
    private volatile boolean cancelled;
    private volatile @Nullable Component refusal;

    /**
     * Creates an event.
     *
     * @param connection the connection the client logs in on
     * @param username   the name the client asked for
     */
    public PlayerPreLoginEventImpl(final Connection connection, final String username) {
        Preconditions.checkArgument(connection != null, "The connection of a pre-login event must not be null");
        Preconditions.checkArgument(username != null, "The username of a pre-login event must not be null");
        this.connection = connection;
        this.username = username;
    }

    @Override
    public Connection connection() {
        return connection;
    }

    @Override
    public String username() {
        return username;
    }

    @Override
    public void authenticate(final PlayerProfile profile) {
        Preconditions.checkArgument(profile != null, "The profile passed to PlayerPreLoginEvent.authenticate() must not be null");
        this.authenticatedProfile = profile;
    }

    @Override
    public Optional<PlayerProfile> authenticatedProfile() {
        return Optional.ofNullable(authenticatedProfile);
    }

    @Override
    public void delayUntil(final CompletionStage<?> stage) {
        delays.add(stage);
    }

    /**
     * {@return what the listeners asked to wait for}
     */
    public EventDelays delays() {
        return delays;
    }

    @Override
    public void refuse(final Component reason) {
        Preconditions.checkArgument(reason != null, "The reason passed to PlayerPreLoginEvent.refuse() must not be null");
        this.refusal = reason;
        this.cancelled = true;
    }

    @Override
    public Optional<Component> refusal() {
        return Optional.ofNullable(refusal);
    }

    @Override
    public boolean isCancelled() {
        return cancelled;
    }

    @Override
    public void setCancelled(final boolean cancelled) {
        this.cancelled = cancelled;
        if (!cancelled) {
            this.refusal = null;
        }
    }
}
