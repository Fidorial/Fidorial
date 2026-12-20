package fr.fidorial.command.argument;

import com.google.common.collect.Range;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.suggestion.SuggestionProvider;
import fr.fidorial.command.CommandSource;
import fr.fidorial.command.argument.custom.ArgumentMapper;
import fr.fidorial.command.argument.resolvers.AngleResolver;
import fr.fidorial.command.argument.resolvers.ArgumentResolver;
import fr.fidorial.command.argument.resolvers.BlockPositionResolver;
import fr.fidorial.command.argument.resolvers.ColumnPositionResolver;
import fr.fidorial.command.argument.resolvers.EntitiesResolver;
import fr.fidorial.command.argument.resolvers.EntityResolver;
import fr.fidorial.command.argument.resolvers.PlayerProfilesResolver;
import fr.fidorial.command.argument.resolvers.PlayerResolver;
import fr.fidorial.command.argument.resolvers.PlayersResolver;
import fr.fidorial.command.argument.resolvers.PositionResolver;
import fr.fidorial.entity.Entity;
import fr.fidorial.entity.GameMode;
import fr.fidorial.entity.player.Player;
import fr.fidorial.item.ItemStack;
import fr.fidorial.item.component.SwingAnimation;
import fr.fidorial.nbt.NbtPath;
import fr.fidorial.registry.Registry;
import fr.fidorial.registry.RegistryKey;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.world.World;
import net.kyori.adventure.bossbar.BossBar;
import net.kyori.adventure.key.Key;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.Style;
import net.kyori.adventure.text.format.TextColor;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.Nullable;

import java.time.Duration;
import java.util.List;
import java.util.ServiceLoader;
import java.util.UUID;
import java.util.function.Predicate;
import java.util.regex.Pattern;

/// The argument types the server knows how to parse, suggest and send to clients.
///
/// Arguments depending on the executor or location parse to an [ArgumentResolver].
///
/// ```java
/// argument("targets", Arguments.arguments().players())
/// ```
///
/// @since 0.1.0
@ApiStatus.NonExtendable
public interface Arguments {

    /// {@return the argument types}
    ///
    /// @since 0.1.0
    static Arguments arguments() {
        final class Holder {
            static final Arguments INSTANCE = ServiceLoader.load(Arguments.class, Arguments.class.getClassLoader())
                    .findFirst()
                    .orElseThrow();
        }
        return Holder.INSTANCE;
    }

    /// {@return a selector matching exactly one entity}
    ///
    /// @since 0.1.0
    ArgumentType<EntityResolver> entity();

    /// {@return a selector matching exactly one entity accepted by `filter`}
    ///
    /// @param filter the predicate the entity must satisfy
    /// @since 0.1.0
    ArgumentType<EntityResolver> entity(Predicate<Entity> filter);

    /// {@return a selector matching any number of entities}
    ///
    /// @since 0.1.0
    ArgumentType<EntitiesResolver> entities();

    /// {@return a selector matching any number of entities accepted by `filter`}
    ///
    /// @param filter the predicate each entity must satisfy
    /// @since 0.1.0
    ArgumentType<EntitiesResolver> entities(Predicate<Entity> filter);

    /// {@return a selector matching exactly one player}
    ///
    /// @since 0.1.0
    ArgumentType<PlayerResolver> player();

    /// {@return a selector matching exactly one player accepted by `filter`}
    ///
    /// @param filter the predicate the player must satisfy
    /// @since 0.1.0
    ArgumentType<PlayerResolver> player(Predicate<Player> filter);

    /// {@return a selector matching any number of players}
    ///
    /// @since 0.1.0
    ArgumentType<PlayersResolver> players();

    /// {@return a selector matching any number of players accepted by `filter`}
    ///
    /// @param filter the predicate each player must satisfy
    /// @since 0.1.0
    ArgumentType<PlayersResolver> players(Predicate<Player> filter);

    /// {@return a selector or name resolving to player profiles}
    ///
    /// @since 0.1.0
    ArgumentType<PlayerProfilesResolver> playerProfiles();

    /// {@return a selector or name resolving to player profiles, online players filtered by `filter`}
    ///
    /// @param filter the predicate each online player must satisfy
    /// @since 0.1.0
    ArgumentType<PlayerProfilesResolver> playerProfiles(Predicate<Player> filter);

    /// {@return a game mode}
    ///
    /// @since 0.1.0
    ArgumentType<GameMode> gameMode();

    /// {@return a UUID}
    ///
    /// @since 0.1.0
    ArgumentType<UUID> uuid();

    /// {@return a block position, absolute, relative (`~`) or local (`^`)}
    ///
    /// @since 0.1.0
    ArgumentType<BlockPositionResolver> blockPosition();

    /// {@return a block column, absolute or relative (`~`)}
    ///
    /// @since 0.1.0
    ArgumentType<ColumnPositionResolver> columnPosition();

    /// {@return a position, absolute, relative (`~`) or local (`^`)}
    ///
    /// @since 0.1.0
    ArgumentType<PositionResolver> position();

    /// {@return an angle in degrees, absolute or relative (`~`)}
    ///
    /// @since 0.1.0
    ArgumentType<AngleResolver> angle();

    /// {@return a loaded world}
    ///
    /// @since 0.1.0
    ArgumentType<World> world();

    /// {@return an item stack, with its components}
    ///
    /// @since 0.1.0
    ArgumentType<ItemStack> itemStack();

    /// {@return a predicate matching item stacks}
    ///
    /// @since 0.1.0
    ArgumentType<Predicate<ItemStack>> itemPredicate();

    /// {@return a swing animation type}
    ///
    /// @since 0.1.0
    ArgumentType<SwingAnimation.SwingAnimationType> swingAnimationType();

    /// {@return a text component}
    ///
    /// @since 0.1.0
    ArgumentType<Component> component();

    /// {@return a style}
    ///
    /// @since 0.1.0
    ArgumentType<Style> style();

    /// {@return a [NamedTextColor]}
    ///
    /// @since 0.1.0
    ArgumentType<NamedTextColor> namedColor();

    /// {@return a hex color}
    ///
    /// @since 0.1.0
    ArgumentType<TextColor> hexColor();

    /// {@return a boss bar color}
    ///
    /// @since 0.1.0
    ArgumentType<BossBar.Color> bossBarColor();

    /// {@return a boss bar overlay}
    ///
    /// @since 0.1.0
    ArgumentType<BossBar.Overlay> bossBarOverlay();

    /// {@return a boss bar flag}
    ///
    /// @since 0.1.0
    ArgumentType<BossBar.Flag> bossBarFlag();

    /// {@return an inclusive integer range, possibly open on either end}
    ///
    /// @since 0.1.0
    ArgumentType<Range<Integer>> integerRange();

    /// {@return an inclusive double range, possibly open on either end}
    ///
    /// @since 0.1.0
    ArgumentType<Range<Double>> doubleRange();

    /// {@return a time in ticks, such as `1d`, `5s`, `6t` or `2`}
    ///
    /// @since 0.1.0
    default ArgumentType<Integer> time() {
        return time(0);
    }

    /// {@return a time in ticks of at least `minTicks`}
    ///
    /// @param minTicks the minimum, inclusive
    /// @since 0.1.0
    ArgumentType<Integer> time(int minTicks);

    /// {@return a chain of amount/unit pairs (`w`, `d`, `h`, `m`, `s`), such as `1w3d12h`}
    ///
    /// A bare number is rejected.
    ///
    /// @since 0.1.0
    ArgumentType<Duration> duration();

    /// {@return a key}
    ///
    /// @since 0.1.0
    ArgumentType<Key> key();

    /// {@return the input matching `pattern` from the cursor}
    ///
    /// The match may stop before the end of the input. Only the pattern's source is sent to clients,
    /// so it is necessary to use inline flags, such as `(?i)`, instead of [Pattern#flags()].
    ///
    /// @param pattern the pattern, without flags
    /// @param errorMessage shown when the input doesn't match or `null`
    /// @since 0.1.0
    ArgumentType<String> pattern(Pattern pattern, @Nullable Component errorMessage);

    /// {@return a typed key of `registryKey`, not checked against the registry}
    ///
    /// @param registryKey the registry
    /// @param <T>         the registry value type
    /// @since 0.1.0
    <T> ArgumentType<TypedKey<T>> resourceKey(RegistryKey<T> registryKey);

    /// {@return a value of `registryKey`, resolved when parsed; suggested by the client}
    ///
    /// @param registryKey the registry
    /// @param <T>         the registry value type
    /// @since 0.1.0
    <T> ArgumentType<T> resource(RegistryKey<T> registryKey);

    /// {@return a value of `registryKey`, resolved when parsed; validated and suggested by the server}
    ///
    /// @param registryKey the registry
    /// @param <T>         the registry value type
    /// @apiNote Sent to clients as [#resourceKey(RegistryKey)], for [`registries`][Registry] clients don't know.
    /// @since 0.1.0
    <T> ArgumentType<T> serverResource(RegistryKey<T> registryKey);

    /// {@return a post effect; players are suggested those of their loaded resource packs when possible}
    ///
    /// @since 0.1.0
    ArgumentType<Key> postEffect();

    /// {@return an NBT path}
    ///
    /// @since 0.1.0
    ArgumentType<NbtPath> nbtPath();

    /// {@return `nativeType`, its parsed value converted by `mapper`}
    ///
    /// Keeps the native type's client-side grammar, highlighting and suggestions.
    ///
    /// @param nativeType the type providing grammar and suggestions
    /// @param mapper     converts the parsed value
    /// @param <N>        the native value type
    /// @param <T>        the mapped value type
    /// @since 0.1.0
    <N, T> ArgumentType<T> map(ArgumentType<N> nativeType, ArgumentMapper<N, T> mapper);

    /// {@return `nativeType`, its parsed value converted by `mapper` and its suggestions replaced}
    ///
    /// For when the native grammar fits but its completions don't, like a
    /// [StringArgumentType#word()] mapped to an enum.
    ///
    /// @param nativeType  the type providing grammar
    /// @param mapper      converts the parsed value
    /// @param suggestions suggestions computed by the server
    /// @param <N>         the native value type
    /// @param <T>         the mapped value type
    /// @since 0.1.0
    <N, T> ArgumentType<T> map(ArgumentType<N> nativeType, ArgumentMapper<N, T> mapper, SuggestionProvider<CommandSource> suggestions);

    /// {@return `type`, suggested by the server instead of the client}
    ///
    /// For hand-rolled `parse`/`listSuggestions` logic.
    ///
    /// @param type the argument type
    /// @param <T>  the parsed value type
    /// @since 0.1.0
    <T> ArgumentType<T> withServerSuggestions(ArgumentType<T> type);

    /// {@return `type`, suggested by the client from `suggestionSource`}
    ///
    /// When the server has to answer (console, client unaware of the source), it uses
    /// `fallbackSuggestions`, or `type`'s own if `null`.
    ///
    /// @param type                the argument type
    /// @param suggestionSource    the client-side suggestion source
    /// @param fallbackSuggestions server-side suggestions, or `null`
    /// @param <T>                 the parsed value type
    /// @since 0.1.0
    <T> ArgumentType<T> withClientSuggestions(ArgumentType<T> type, Key suggestionSource, @Nullable SuggestionProvider<CommandSource> fallbackSuggestions);

    /// {@return `type`, suggested by the client from `values`}
    ///
    /// When the server has to answer, it suggests the same values.
    ///
    /// @param type   the argument type
    /// @param values the suggested values
    /// @param <T>    the parsed value type
    /// @since 0.1.0
    <T> ArgumentType<T> withClientSuggestions(ArgumentType<T> type, List<String> values);
}
