package fr.fidorial.event.gamerule;

import fr.fidorial.command.CommandSender;
import fr.fidorial.event.Cancellable;
import fr.fidorial.event.Event;
import fr.fidorial.gamerule.GameRuleDefinition;
import fr.fidorial.registry.keys.GameRuleKeys;
import fr.fidorial.world.World;
import org.jetbrains.annotations.Contract;

import java.util.Optional;

/// Fired right before a game rule changes.
///
/// @since 0.1.0
public interface GameRuleChangeEvent extends Event, Cancellable {

    /// Gets the rule about to change.
    ///
    /// @return the rule, compare its [`key`][GameRuleDefinition#key()] with
    /// [GameRuleKeys]
    /// @since 0.1.0
    @Contract(pure = true)
    GameRuleDefinition rule();

    /// Gets the world whose override is changing.
    ///
    /// @return the world, or empty when the base value changes, which every world without an
    /// override of this rule follows
    /// @since 0.1.0
    @Contract(pure = true)
    Optional<World> world();

    /// Checks whether the world is about to drop its override and follow the base value again.
    ///
    /// @return `true` when the override of [#world()] is being removed; calling
    /// [#setNewValue(String)] keeps an override instead
    /// @since 0.1.0
    @Contract(pure = true)
    boolean removesOverride();

    /// Gets the value of the rule before the change.
    ///
    /// @return the current value
    /// @since 0.1.0
    @Contract(pure = true)
    String previousValue();

    /// Gets the value about to be applied.
    ///
    /// @return the new value, possibly replaced by a previous listener
    /// @since 0.1.0
    @Contract(pure = true)
    String newValue();

    /// Applies another value instead.
    ///
    /// @param value `true`/`false` for boolean rules, a number within range otherwise
    /// @throws IllegalArgumentException if the value is not valid for this rule
    /// @since 0.1.0
    void setNewValue(String value);

    /// Applies another value instead, for a boolean rule.
    ///
    /// @param value the value to apply
    /// @throws IllegalArgumentException if the rule is not a boolean rule
    /// @since 0.1.0
    void setNewValue(boolean value);

    /// Applies another value instead, for an integer rule.
    ///
    /// @param value the value to apply
    /// @throws IllegalArgumentException if the rule is not an integer rule, or the value is out of range
    /// @since 0.1.0
    void setNewValue(int value);

    /// Gets what requested the change.
    ///
    /// @return the cause
    /// @since 0.1.0
    @Contract(pure = true)
    Cause cause();

    /// Gets who requested the change.
    ///
    /// @return the player or the console that ran `/gamerule` or used the game rule screen,
    /// or empty when a plugin changed the rule through the API
    /// @since 0.1.0
    @Contract(pure = true)
    Optional<CommandSender> source();

    /// What requested a game rule change.
    ///
    /// @since 0.1.0
    public enum Cause {
        /// A player or the console ran `/gamerule`.
        COMMAND,
        /// An operator confirmed the client's game rule screen.
        GAME_RULE_SCREEN,
        /// A plugin called [fr.fidorial.gamerule.GameRules].
        API
    }
}
