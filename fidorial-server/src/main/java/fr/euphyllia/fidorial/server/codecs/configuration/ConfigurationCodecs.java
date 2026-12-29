package fr.euphyllia.fidorial.server.codecs.configuration;

import com.google.common.base.Preconditions;
import com.mojang.datafixers.util.Either;
import com.mojang.datafixers.util.Pair;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.DynamicOps;
import fr.euphyllia.fidorial.server.codecs.CommonCodecs;
import fr.euphyllia.fidorial.server.codecs.RecordCodec;
import fr.euphyllia.fidorial.server.configuration.exception.InvalidConfigurationException;
import fr.euphyllia.fidorial.server.configuration.migration.ConfigurationSchemas;
import fr.euphyllia.fidorial.server.inventory.HiddenRows;
import fr.euphyllia.fidorial.server.network.protocol.proxy.AddressRange;
import fr.euphyllia.fidorial.server.world.anvil.RegionCompression;
import fr.euphyllia.fidorial.server.world.block.redstone.alternatecurrent.UpdateOrder;
import fr.fidorial.entity.GameMode;
import fr.fidorial.network.ServerNetwork;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;
import org.geysermc.configurate.yaml.BlankLineStyle;
import org.geysermc.configurate.yaml.NodeStyle;
import org.geysermc.configurate.yaml.YamlConfigurationLoader;
import org.jspecify.annotations.Nullable;
import org.spongepowered.configurate.CommentedConfigurationNode;
import org.spongepowered.configurate.ConfigurateException;
import org.spongepowered.configurate.ConfigurationNode;
import org.spongepowered.configurate.extra.dfu.v7.ConfigurateOps;
import org.spongepowered.configurate.loader.HeaderMode;

import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.file.Files;
import java.nio.file.InvalidPathException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Function;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public final class ConfigurationCodecs {

    private static final Pattern SHA1 = Pattern.compile("[0-9a-f]{40}");

    public static final Codec<Path> PATH = Codec.STRING.comapFlatMap(ConfigurationCodecs::parsePath, Path::toString);

    private static final String GAME_MODES = Arrays.stream(GameMode.values())
            .map(mode -> mode.name().toLowerCase(Locale.ROOT))
            .collect(Collectors.joining(", "));

    public static final Codec<GameMode> GAME_MODE = named("game mode",
            raw -> GameMode.byName(raw.strip()), mode -> mode.name().toLowerCase(Locale.ROOT), GAME_MODES);

    public static final Codec<RegionCompression> REGION_COMPRESSION = named("region compression",
            RegionCompression::byName, RegionCompression::configName, RegionCompression.names());

    public static final Codec<HiddenRows> HIDDEN_ROWS = named("hidden-rows",
            HiddenRows::byName, HiddenRows::configName, HiddenRows.names());

    public static final Codec<UpdateOrder> UPDATE_ORDER = named("update-order",
            UpdateOrder::byName, UpdateOrder::configName, UpdateOrder.names());

    private static final String PROXY_MODES = Arrays.stream(ServerNetwork.ProxyMode.values())
            .map(mode -> mode.name().toLowerCase(Locale.ROOT))
            .collect(Collectors.joining(", "));

    public static final Codec<ServerNetwork.ProxyMode> PROXY_MODE = named("mode",
            raw -> Arrays.stream(ServerNetwork.ProxyMode.values())
                    .filter(mode -> mode.name().equalsIgnoreCase(raw.strip()))
                    .findFirst()
                    .orElse(null),
            mode -> mode.name().toLowerCase(Locale.ROOT), PROXY_MODES);

    public static final Codec<Optional<Long>> SEED = Codec.either(Codec.LONG, Codec.STRING).xmap(
            either -> either.map(Optional::of, ConfigurationCodecs::seedFromText),
            seed -> seed.<Either<Long, String>>map(Either::left).orElseGet(() -> Either.right("")));

    public static final Codec<Optional<URI>> OPTIONAL_URI = Codec.STRING.comapFlatMap(
            raw -> {
                final String value = raw.strip();
                if (value.isEmpty()) {
                    return DataResult.success(Optional.empty());
                }
                try {
                    return DataResult.success(Optional.of(new URI(value)));
                } catch (final URISyntaxException e) {
                    return DataResult.error(() -> "Not a valid URI: '" + raw + "' (" + e.getReason() + ")");
                }
            },
            uri -> uri.map(URI::toString).orElse(""));

    /**
     * A setting that is one of a few names.
     *
     * @param setting what it is, for the errors
     * @param byName  finds what a name stands for, {@code null} for an unknown one
     * @param name    gives the name of a choice
     * @param names   every name, for the errors
     */
    private static <T> Codec<T> named(final String setting, final Function<String, @Nullable T> byName, final Function<T, String> name,
                                      final String names) {
        return Codec.STRING.comapFlatMap(
                raw -> {
                    final T choice = byName.apply(raw);
                    return choice != null
                            ? DataResult.success(choice)
                            : DataResult.error(() -> "Unknown " + setting + " '" + raw + "', expected one of: " + names);
                },
                name);
    }

    /**
     * An IP address or a CIDR block, such as {@code 10.0.0.0/8}: nothing is resolved.
     */
    public static final Codec<AddressRange> ADDRESS_RANGE = Codec.STRING.comapFlatMap(
            raw -> {
                try {
                    return DataResult.success(AddressRange.parse(raw));
                } catch (final IllegalArgumentException e) {
                    return DataResult.error(() -> "Not an IP address or a CIDR block: '" + raw + "' (" + e.getMessage() + ")");
                }
            },
            AddressRange::toString);

    /**
     * IP addresses and CIDR blocks: a list, a single one, or several separated by commas. An empty list
     * is written as an empty string, as the configuration leaves empty lists out, along with their
     * comment.
     */
    public static final Codec<List<AddressRange>> ADDRESS_RANGES = Codec.either(ADDRESS_RANGE.listOf(), Codec.STRING).comapFlatMap(
            either -> either.map(DataResult::success, ConfigurationCodecs::parseAddressRanges),
            ranges -> ranges.isEmpty() ? Either.right("") : Either.left(ranges));

    public static final Codec<String> SHA1_HEX = Codec.STRING.validate(CommonCodecs.check(
            hash -> hash.isEmpty() || SHA1.matcher(hash).matches(),
            hash -> "Not a 40-character lowercase SHA-1 hex string: '" + hash + "'"));

    private static DataResult<List<AddressRange>> parseAddressRanges(final String raw) {
        final List<AddressRange> ranges = new ArrayList<>();
        for (final String part : raw.split(",")) {
            if (part.isBlank()) {
                continue;
            }
            try {
                ranges.add(AddressRange.parse(part));
            } catch (final IllegalArgumentException e) {
                return DataResult.error(() -> "Not an IP address or a CIDR block: '" + part.strip() + "' (" + e.getMessage() + ")");
            }
        }
        return DataResult.success(List.copyOf(ranges));
    }

    private ConfigurationCodecs() {
        throw new UnsupportedOperationException("ConfigurationCodecs cannot be instantiated.");
    }

    /**
     * A {@link RecordCodec} builder for a configuration record, writing every setting.
     */
    public static RecordCodec.Builder0 configRecord(final Record defaults) {
        return configRecord(defaults, true);
    }

    /**
     * A {@link RecordCodec} builder for a configuration record.
     *
     * @param writeDefaults whether settings equal to their default are written;
     * when {@code false}, only the settings that differ from {@code defaults} are encoded
     */
    public static RecordCodec.Builder0 configRecord(final Record defaults, final boolean writeDefaults) {
        return RecordCodec.builder(defaults, writeDefaults);
    }

    /**
     * Attaches {@code comment} to the node {@code codec} encodes to, when encoding to Configurate nodes.
     */
    public static <A> Codec<A> commented(final Codec<A> codec, final String comment) {
        if (comment.isBlank()) {
            return codec;
        }
        return new Codec<>() {
            @Override
            public <T> DataResult<Pair<A, T>> decode(final DynamicOps<T> ops, final T input) {
                return codec.decode(ops, input);
            }

            @Override
            public <T> DataResult<T> encode(final A input, final DynamicOps<T> ops, final T prefix) {
                return codec.encode(input, ops, prefix).map(node -> {
                    if (node instanceof final CommentedConfigurationNode commentedNode) {
                        commentedNode.comment(comment);
                    }
                    return node;
                });
            }

            @Override
            public String toString() {
                return codec + "[commented]";
            }
        };
    }

    public static Codec<Component> miniMessage(final MiniMessage miniMessage) {
        return Codec.STRING.comapFlatMap(
                raw -> {
                    try {
                        return DataResult.success(miniMessage.deserialize(raw));
                    } catch (final RuntimeException e) {
                        return DataResult.error(() -> "Invalid MiniMessage '" + raw + "': " + e.getMessage());
                    }
                },
                miniMessage::serialize);
    }

    public static YamlConfigurationLoader.Builder yamlLoader() {
        return YamlConfigurationLoader.builder()
                .indent(2)
                .nodeStyle(NodeStyle.BLOCK)
                .commentsEnabled(true)
                .blankLineStyle(BlankLineStyle.AFTER_NESTED);
    }

    /**
     * A versioned YAML file whose contents are fully described by {@code codec}.
     * <p>
     * {@link #load()} reads the file, upgrades it through {@code schemas}, decodes it, then encodes the value back out and saves it
     */
    public record YamlFile<T>(
            Path path,
            Codec<T> codec,
            ConfigurationSchemas schemas,
            @Nullable String header
    ) {

        public CommentedConfigurationNode createNode() {
            return loader().createNode();
        }

        private static void removeBlankValues(final ConfigurationNode node) {
            for (final ConfigurationNode child : List.copyOf(node.childrenMap().values())) {
                if (child.isMap()) {
                    removeBlankValues(child);
                } else if (!child.isList() && child.rawScalar() == null) {
                    node.removeChild(Objects.requireNonNull(child.key()));
                }
            }
        }

        public T load() throws ConfigurateException, InvalidConfigurationException {
            return load(loader().load());
        }

        /**
         * Upgrades, decodes and saves {@code root}.
         */
        public T load(final CommentedConfigurationNode root) throws ConfigurateException, InvalidConfigurationException {
            schemas.upgrade(path, root);
            removeBlankValues(root);
            final T value = decode(root);
            save(value);
            return value;
        }

        /**
         * Loads the file without rewriting it, so it keeps only the settings written in it. A missing file is
         * created with just the header and the version.
         */
        public T loadSparse() throws IOException {
            final boolean existed = Files.exists(path);
            final YamlConfigurationLoader loader = loader();
            final CommentedConfigurationNode root = loader.load();
            removeBlankValues(root);
            final int version = root.node(schemas.versionKey()).getInt(-1);
            schemas.upgrade(path, root);
            if (!existed || version != schemas.latestVersion()) {
                schemas.stamp(root);
                final Path parent = path.toAbsolutePath().getParent();
                Preconditions.checkState(parent != null, "%s has no parent directory", path);
                Files.createDirectories(parent);
                loader.save(root);
            }
            return decode(root);
        }

        private T decode(final CommentedConfigurationNode root) {
            return switch (codec.parse(ops(root), root)) {
                case final DataResult.Success<T> success -> success.value();
                case final DataResult.Error<T> error ->
                        throw new InvalidConfigurationException(path, CommonCodecs.splitErrors(error.message()));
            };
        }

        public void save(final T value) throws ConfigurateException {
            final YamlConfigurationLoader loader = loader();
            final CommentedConfigurationNode root = loader.createNode();
            schemas.stamp(root);

            final ConfigurationNode encoded = codec.encodeStart(ops(root), value)
                    .getOrThrow(message -> new ConfigurateException(root, "Could not encode " + path + ": " + message));
            root.mergeFrom(encoded);
            loader.save(root);
        }

        private YamlConfigurationLoader loader() {
            return yamlLoader()
                    .path(path)
                    .headerMode(HeaderMode.PRESET)
                    .defaultOptions(options -> options.header(header))
                    .build();
        }
    }

    private static DynamicOps<ConfigurationNode> ops(final ConfigurationNode node) {
        return ConfigurateOps.builder().factoryFromNode(node).build();
    }

    private static DataResult<Path> parsePath(final String raw) {
        try {
            return DataResult.success(Path.of(raw));
        } catch (final InvalidPathException e) {
            return DataResult.error(() -> "Invalid path '" + raw + "': " + e.getReason());
        }
    }

    private static Optional<Long> seedFromText(final String text) {
        final String value = text.strip();
        if (value.isEmpty()) {
            return Optional.empty();
        }
        try {
            return Optional.of(Long.parseLong(value));
        } catch (final NumberFormatException notANumber) {
            return Optional.of((long) value.hashCode());
        }
    }
}
