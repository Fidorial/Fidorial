package fr.fidorial.command;

import com.google.common.base.Preconditions;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;

/// @since 0.1.0
public interface Commands {

    /// Creates a new [LiteralArgumentBuilder] of the required name.
    ///
    /// @param name the literal name
    /// @return a new literal argument builder
    /// @since 0.1.0
    static LiteralArgumentBuilder<CommandSource> literal(final String name) {
        Preconditions.checkArgument(name != null, "The name of a literal argument must not be null");
        Preconditions.checkArgument(name.indexOf(' ') == -1, "The name of a literal argument cannot contain spaces, got '%s'", name);

        return LiteralArgumentBuilder.literal(name);
    }

    /// Creates a new [RequiredArgumentBuilder] of the required name and type.
    ///
    /// @param name         the argument name
    /// @param argumentType the argument type required
    /// @param <T>          the argument type
    /// @return a new required argument builder
    /// @since 0.1.0
    static <T> RequiredArgumentBuilder<CommandSource, T> argument(
            final String name,
            final ArgumentType<T> argumentType
    ) {
        Preconditions.checkArgument(name != null, "The name of a required argument must not be null");
        Preconditions.checkArgument(argumentType != null, "The type of the required argument %s must not be null", name);

        return RequiredArgumentBuilder.argument(name, argumentType);
    }
}
