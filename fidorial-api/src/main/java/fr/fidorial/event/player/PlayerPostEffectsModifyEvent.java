package fr.fidorial.event.player;

import fr.fidorial.entity.player.Player;
import fr.fidorial.event.Cancellable;
import net.kyori.adventure.key.Key;
import org.jetbrains.annotations.Unmodifiable;

import java.util.List;

/// Fired right before a player has their post effects modified.
///
/// Cancelling the event keeps their current post effects.
///
/// @apiNote the event is not fired whenever the underlying list of post effects hasn't changed
/// @since 0.1.0
public interface PlayerPostEffectsModifyEvent extends PlayerEvent, Cancellable {

    /// {@return the new post effects}
    /// @since 0.1.0
    @Unmodifiable
    List<Key> newPostEffects();

    /// {@return the current active post effects}
    /// @since 0.1.0
    @Unmodifiable
    List<Key> currentPostEffects();

    /// {@return what triggered the change in active post effects}
    /// @since 0.1.0
    Cause cause();

    /// What triggered the change in the player's active post effects
    /// @since 0.1.0
    public enum Cause {
        /// A plugin called a post-effect mutating method on [Player].
        /// @since 0.1.0
        API,
        /// Someone ran the /posteffect command.
        /// @since 0.1.0
        COMMAND
    }
}
