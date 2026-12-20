package fr.euphyllia.fidorial.server.events.gamerule;

import com.google.common.base.Preconditions;
import fr.fidorial.command.CommandSender;
import fr.fidorial.event.gamerule.GameRuleChangeEvent;
import fr.fidorial.gamerule.GameRuleDefinition;
import fr.fidorial.gamerule.GameRuleType;
import fr.fidorial.world.World;
import org.jetbrains.annotations.Contract;
import org.jspecify.annotations.Nullable;

import java.util.Locale;
import java.util.Optional;

public final class GameRuleChangeEventImpl implements GameRuleChangeEvent {

    private final GameRuleDefinition rule;

    private final @Nullable World world;

    private final String previousValue;

    private final boolean removesOverride;

    private final Cause cause;

    private final @Nullable CommandSender source;

    private String newValue;

    private boolean valueReplaced;

    private boolean cancelled;

    public GameRuleChangeEventImpl(
            final GameRuleDefinition rule,
            final @Nullable World world,
            final String previousValue,
            final String newValue,
            final boolean removesOverride,
            final Cause cause,
            final @Nullable CommandSender source) {
        Preconditions.checkArgument(rule != null, "The game rule that changes must not be null");
        Preconditions.checkArgument(previousValue != null, "The previous value of the game rule must not be null");
        Preconditions.checkArgument(newValue != null, "The new value of the game rule must not be null");
        Preconditions.checkArgument(cause != null, "The cause of the game rule change must not be null");
        this.rule = rule;
        this.previousValue = previousValue;
        this.newValue = newValue;
        this.cause = cause;
        if (removesOverride && world == null) {
            throw new IllegalArgumentException("Only a world can drop its override of game rule " + rule.key().key());
        }
        this.world = world;
        this.removesOverride = removesOverride;
        this.source = source;
    }

    @Override
    @Contract(pure = true)
    public GameRuleDefinition rule() {
        return rule;
    }

    @Override
    @Contract(pure = true)
    public Optional<World> world() {
        return Optional.ofNullable(world);
    }

    @Override
    @Contract(pure = true)
    public boolean removesOverride() {
        return removesOverride && !valueReplaced;
    }

    @Override
    @Contract(pure = true)
    public String previousValue() {
        return previousValue;
    }

    @Override
    @Contract(pure = true)
    public String newValue() {
        return newValue;
    }

    @Override
    public void setNewValue(final String value) {
        Preconditions.checkArgument(value != null, "The value to apply to the game rule must not be null");
        final Integer parsed = rule.parse(value);
        if (parsed == null) {
            throw new IllegalArgumentException("Invalid value '" + value + "' for game rule " + rule.key().key());
        }
        replaceValue(rule.format(parsed));
    }

    @Override
    public void setNewValue(final boolean value) {
        requireType(GameRuleType.BOOLEAN);
        replaceValue(Boolean.toString(value));
    }

    @Override
    public void setNewValue(final int value) {
        requireType(GameRuleType.INTEGER);
        if (!rule.accepts(value)) {
            throw new IllegalArgumentException("Value " + value + " is out of range for game rule " + rule.key().key());
        }
        replaceValue(Integer.toString(value));
    }

    @Override
    @Contract(pure = true)
    public Cause cause() {
        return cause;
    }

    @Override
    @Contract(pure = true)
    public Optional<CommandSender> source() {
        return Optional.ofNullable(source);
    }

    @Override
    public boolean isCancelled() {
        return cancelled;
    }

    @Override
    public void setCancelled(final boolean cancelled) {
        this.cancelled = cancelled;
    }

    private void replaceValue(final String value) {
        this.newValue = value;
        this.valueReplaced = true;
    }

    private void requireType(final GameRuleType expected) {
        if (rule.type() != expected) {
            throw new IllegalArgumentException("Game rule " + rule.key().key() + " is not a "
                    + expected.name().toLowerCase(Locale.ROOT) + " rule");
        }
    }
}
