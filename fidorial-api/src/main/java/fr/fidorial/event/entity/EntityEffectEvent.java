package fr.fidorial.event.entity;

import fr.fidorial.entity.LivingEntity;
import fr.fidorial.entity.effect.MobEffectInstance;
import fr.fidorial.event.Cancellable;
import fr.fidorial.event.Event;
import org.jspecify.annotations.Nullable;

/// Fired before a status effect of an entity is added, changed or removed.
///
/// Cancelling it keeps the previous effects untouched, except for [Action#EXPIRED]: an effect
/// that ran out is always removed.
///
/// @since 0.1.0
public interface EntityEffectEvent extends Event, Cancellable {

    /// {@return the affected entity}
    ///
    /// @since 0.1.0
    LivingEntity entity();

    /// {@return what happens to the effect}
    ///
    /// @since 0.1.0
    Action action();

    /// {@return the effect running before, `null` when the effect is added}
    ///
    /// @since 0.1.0
    @Nullable MobEffectInstance previous();

    /// {@return the effect running after, `null` when the effect is removed}
    ///
    /// @since 0.1.0
    @Nullable MobEffectInstance effect();

    /// Replaces the effect about to be applied, for instance to shorten it.
    ///
    /// @param effect the effect to apply instead, of the same type
    /// @throws IllegalStateException    if the effect is being removed
    /// @throws IllegalArgumentException if the effect is of another type
    /// @since 0.1.0
    void setEffect(MobEffectInstance effect);

    /// What happens to the effect.
    ///
    /// @since 0.1.0
    public enum Action {
        /// The entity did not have the effect yet.
        ADDED,
        /// The entity already had the effect, which gets a new level or duration.
        CHANGED,
        /// The effect is removed by a plugin, a command or the game.
        REMOVED,
        /// The effect ran out; this removal cannot be cancelled.
        EXPIRED
    }
}
