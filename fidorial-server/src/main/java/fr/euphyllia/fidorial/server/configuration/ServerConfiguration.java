package fr.euphyllia.fidorial.server.configuration;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import fr.euphyllia.fidorial.server.codecs.CommonCodecs;
import fr.euphyllia.fidorial.server.codecs.configuration.ConfigurationCodecs;
import fr.euphyllia.fidorial.server.configuration.migration.ConfigurationSchemas;
import fr.euphyllia.fidorial.server.inventory.HiddenRows;
import fr.euphyllia.fidorial.server.moderation.CodeOfConductManager;
import fr.euphyllia.fidorial.server.network.PacketCodecs;
import fr.euphyllia.fidorial.server.network.protocol.proxy.AddressRange;
import fr.fidorial.inventory.EnderChestInventory;
import fr.fidorial.network.ServerNetwork;
import net.kyori.adventure.key.Key;
import net.kyori.adventure.resource.ResourcePackInfo;
import net.kyori.adventure.resource.ResourcePackRequest;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.logger.slf4j.ComponentLogger;
import net.kyori.adventure.text.minimessage.MiniMessage;
import org.jspecify.annotations.Nullable;

import java.io.IOException;
import java.net.InetAddress;
import java.net.URI;
import java.nio.file.Path;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

import static fr.euphyllia.fidorial.server.codecs.CommonCodecs.KEY_CODEC;
import static fr.euphyllia.fidorial.server.codecs.configuration.ConfigurationCodecs.PROXY_MODE;
import static fr.euphyllia.fidorial.server.codecs.configuration.ConfigurationCodecs.commented;
import static fr.euphyllia.fidorial.server.codecs.configuration.ConfigurationCodecs.configRecord;

public record ServerConfiguration(
        Network network,
        Status status,
        General general,
        WorldSettings worlds,
        Threading threading,
        @Nullable ResourcePackRequest resourcePack,
        CodeOfConduct codeOfConduct,
        Spark spark,
        EnderChest enderChest,
        UpdateChecker updateChecker
) {

    private static final ComponentLogger LOGGER = ComponentLogger.logger(ServerConfiguration.class);
    public static final Path DIRECTORY = Path.of("config");
    private static final Path FILE = DIRECTORY.resolve("fidorial.yaml");

    private static final String HEADER = """
            Fidorial server-wide configuration.
            This file is generated in the 'config' directory on first startup.""";

    public record Network(
            int port,
            boolean onlineMode,
            boolean encryptOfflineModeConnections,
            int keyRotationPeriodSeconds,
            int compressionThreshold,
            int compressionLevel,
            boolean useIoUring,
            boolean useNativeCodecs,
            boolean enforceSecureChat,
            boolean acceptsTransfers,
            ProxyForwarding proxy,
            ProxyProtocol proxyProtocol
    ) {
        static final Network DEFAULTS = new Network(
                25565, true, false, 60, 256, PacketCodecs.DEFAULT_COMPRESSION_LEVEL, false, true, true, false,
                new ProxyForwarding.None(), ProxyProtocol.DEFAULTS);

        private static final Codec<Integer> COMPRESSION_LEVEL = Codec.INT.validate(CommonCodecs.check(
                PacketCodecs::isCompressionLevel, level -> "Not a compression level: " + level + " (-1 to 9)"));

        static final Codec<Network> CODEC = configRecord(DEFAULTS)
                .defaulted("port", Network::port, commented(Codec.intRange(1, 65535),
                        "The port to which the server should bind"))
                .defaulted("online-mode", Network::onlineMode, commented(Codec.BOOL,
                        "Whether to authenticate players with Mojang"))
                .defaulted("encrypt-offline-mode-connections", Network::encryptOfflineModeConnections, commented(Codec.BOOL,
                        "Whether offline mode connections should be encrypted"))
                .defaulted("key-rotation-period-seconds", Network::keyRotationPeriodSeconds, commented(CommonCodecs.NON_NEGATIVE_INT,
                        "The minimum time in seconds before the key used to establish new encrypted connections is "
                                + "recreated. Set to 0 to use a different key for every connection"))
                .defaulted("compression-threshold", Network::compressionThreshold, commented(Codec.INT,
                        "The minimum size in bytes for a packet to be compressed. Set to -1 to disable"))
                .defaulted("compression-level", Network::compressionLevel, commented(COMPRESSION_LEVEL, """
                        How hard the server compresses the packets it sends: from 1 (fastest) to 9 (smallest).
                        -1 lets crumple choose its default, level 6, as zlib does. 0 only stores them:
                        to turn compression off, set compression-threshold to -1"""))
                .defaulted("use-io-uring", Network::useIoUring, commented(Codec.BOOL,
                        "Whether the server should attempt to use IO_Uring for network transport when it's available"))
                .defaulted("use-native-codecs", Network::useNativeCodecs, commented(Codec.BOOL, """
                        Whether packets are compressed and encrypted with native libraries (libdeflate, OpenSSL)
                        where crumple ships them: Linux x86_64 and aarch64, macOS on Apple Silicon.
                        Elsewhere, or when false, the JDK's own implementations are used"""))
                .defaulted("enforce-secure-chat", Network::enforceSecureChat, commented(Codec.BOOL,
                        "Whether secure chat is enforced on this server"))
                .defaulted("accepts-transfers", Network::acceptsTransfers, commented(Codec.BOOL, """
                        Whether players sent here by another server with /transfer (or a transfer packet) may join.
                        When false, they are disconnected with 'transfers disabled'"""))
                .defaulted("proxy", Network::proxy, commented(ProxyForwarding.CODEC,
                        "Configuration for Velocity proxies"))
                .defaulted("proxy-protocol", Network::proxyProtocol, commented(ProxyProtocol.CODEC, """
                        The PROXY protocol of HAProxy, which load balancers and anti-DDoS services in front of the
                        server (HAProxy, nginx, Traefik, TCPShield...) use to tell it the real address of each client.
                        Independent from 'proxy': a Velocity proxy may sit behind one of them"""))
                .build(Network::new);
    }

    /**
     * The PROXY protocol header every connection starts with, when a load balancer such as HAProxy is in
     * front of the server.
     *
     * @param enabled        whether connections must start with the header
     * @param trustedProxies the addresses the header is accepted from, any when empty
     */
    public record ProxyProtocol(boolean enabled, List<AddressRange> trustedProxies) {

        static final ProxyProtocol DEFAULTS = new ProxyProtocol(false, List.of());

        static final Codec<ProxyProtocol> CODEC = configRecord(DEFAULTS)
                .defaulted("enabled", ProxyProtocol::enabled, commented(Codec.BOOL, """
                        Whether every connection starts with a PROXY protocol header, v1 or v2: with HAProxy,
                        'send-proxy' or 'send-proxy-v2' on the server line. The address it carries becomes the
                        address of the player, for bans and logs. While true, clients can no longer connect
                        directly, only through the proxy"""))
                .defaulted("trusted-proxies", ProxyProtocol::trustedProxies, commented(ConfigurationCodecs.ADDRESS_RANGES, """
                        The addresses the proxies connect from: a list of IP addresses or CIDR blocks, such as
                        [10.0.0.0/8, 2001:db8::/32]. Host names are not resolved. Connections from anywhere else
                        are closed before anything is read. Leave empty ('') to accept the header from any address:
                        then make sure only the proxies can reach the port, or anyone could claim any address"""))
                .build(ProxyProtocol::new);

        public ProxyProtocol {
            trustedProxies = List.copyOf(trustedProxies);
        }

        /**
         * Checks whether a connection may send the header, judging by the address it comes from.
         *
         * @param address the address of the socket, that is of the proxy
         * @return {@code true} if no address is listed, or one of the listed blocks holds {@code address}
         */
        public boolean trusts(final InetAddress address) {
            if (trustedProxies.isEmpty()) {
                return true;
            }
            for (final AddressRange range : trustedProxies) {
                if (range.contains(address)) {
                    return true;
                }
            }
            return false;
        }
    }

    public sealed interface ProxyForwarding {

        Codec<ProxyForwarding> CODEC = ProxySection.CODEC.flatXmap(
                ProxySection::toForwarding,
                forwarding -> DataResult.success(ProxySection.of(forwarding)));

        record None() implements ProxyForwarding {
        }

        record Velocity(String secret) implements ProxyForwarding {
            @Override
            public String toString() {
                return "Velocity[secret=<redacted>]";
            }
        }
    }

    private record ProxySection(ServerNetwork.ProxyMode mode, String secret) {

        private static final ProxySection NONE = new ProxySection(ServerNetwork.ProxyMode.NONE, "");

        private static final Codec<ProxySection> CODEC = configRecord(NONE)
                .defaulted("mode", ProxySection::mode, commented(PROXY_MODE,
                        "How players reach this server: 'none' to connect directly, 'velocity' through a Velocity proxy"))
                .defaulted("secret", ProxySection::secret, commented(Codec.STRING,
                        "The proxy's secret, used with 'velocity'. Must match the proxy's forwarding.secret file"))
                .build(ProxySection::new);

        private DataResult<ProxyForwarding> toForwarding() {
            return switch (mode) {
                case NONE -> DataResult.success(new ProxyForwarding.None());
                case VELOCITY -> secret.isBlank()
                        ? DataResult.error(() -> "secret: Must be set when mode is 'velocity'")
                        : DataResult.success(new ProxyForwarding.Velocity(secret));
            };
        }

        private static ProxySection of(final ProxyForwarding forwarding) {
            return switch (forwarding) {
                case final ProxyForwarding.None _ -> NONE;
                case ProxyForwarding.Velocity(final String secret) -> new ProxySection(ServerNetwork.ProxyMode.VELOCITY, secret);
            };
        }
    }

    public record Status(Component motd, int maxPlayers) {
        private static final MiniMessage MOTD_MINI_MESSAGE = MiniMessage.miniMessage(MiniMessage.Preset.FORMATTED_TEXT);

        static final Status DEFAULTS =
                new Status(MOTD_MINI_MESSAGE.deserialize("<red>Fidorial <white>| <blue>Alternative Minecraft Server"), 100);

        static final Codec<Status> CODEC = configRecord(DEFAULTS)
                .defaulted("motd", Status::motd, commented(ConfigurationCodecs.miniMessage(MOTD_MINI_MESSAGE),
                        "The message that should be displayed in the server list of the client. Formatted using MiniMessage"))
                .defaulted("max-players", Status::maxPlayers, commented(CommonCodecs.NON_NEGATIVE_INT,
                        "The maximum amount of players able to concurrently play on this server"))
                .build(Status::new);
    }

    public record General(int viewDistance, int sendDistance, int autoSaveSeconds, int generationCacheSeconds, Path pluginsPath) {
        static final General DEFAULTS = new General(10, 10, 5, 60, Path.of("plugins"));

        static final Codec<General> CODEC = configRecord(DEFAULTS)
                .defaulted("view-distance", General::viewDistance, commented(CommonCodecs.POSITIVE_INT,
                        "The distance advertised to the client, in chunks"))
                .defaulted("send-distance", General::sendDistance, commented(CommonCodecs.POSITIVE_INT,
                        "The actual streaming radius. Must not exceed view-distance"))
                .defaulted("auto-save-seconds", General::autoSaveSeconds, commented(CommonCodecs.POSITIVE_INT,
                        "How often should auto-save happen. Declared in seconds"))
                .defaulted("generation-cache-seconds", General::generationCacheSeconds, commented(CommonCodecs.POSITIVE_INT, """
                        How long world generation keeps what it prepared for chunks no player is near:
                        their terrain, and the chunks whose decorations still wait for a neighbour.
                        Checked at each auto-save. Lower uses less memory; a player coming back after
                        that time has these chunks prepared again. Declared in seconds"""))
                .defaulted("plugins-path", General::pluginsPath, commented(ConfigurationCodecs.PATH,
                        "The path to the directory containing plugins"))
                .build(General::new)
                .validate(CommonCodecs.check(general -> general.sendDistance() <= general.viewDistance(),
                        general -> "send-distance (" + general.sendDistance()
                                + ") is greater than view-distance (" + general.viewDistance() + ")"));
    }

    public record WorldSettings(Path path, Key defaultWorld, @Nullable Long levelSeed, List<Key> initialEnabledPacks) {
        static final WorldSettings DEFAULTS = new WorldSettings(Path.of("world"), Key.key("overworld"), null, List.of(Key.key("vanilla")));

        static final Codec<WorldSettings> CODEC = configRecord(DEFAULTS)
                .defaulted("path", WorldSettings::path, commented(ConfigurationCodecs.PATH,
                        "The path to the directory containing worlds"))
                .defaulted("default-world", WorldSettings::defaultWorld, commented(KEY_CODEC,
                        "The dimension that should serve as the default for various operations, like selecting players' default spawn world"))
                .nullableInline("level-seed", WorldSettings::levelSeed, commented(ConfigurationCodecs.SEED,
                        "The seed to use for the default world generator"))
                .defaulted("initial-enabled-packs", WorldSettings::initialEnabledPacks, commented(KEY_CODEC.listOf(),
                        "The feature packs to be enabled during first world creation. Ignored for existing worlds"))
                .build(WorldSettings::new)
                .validate(CommonCodecs.check(settings -> settings.initialEnabledPacks().contains(Key.key("vanilla")),
                        _ -> "initial-enabled-packs must contain 'minecraft:vanilla'"));
    }

    public record Threading(int regionWorkers, int chunkWorkers, int lightWorkers, int aiWorkers, int regionSectionShift) {
        private static final int CPUS = Runtime.getRuntime().availableProcessors();

        static final Threading DEFAULTS = new Threading(
                Math.max(2, CPUS / 2), Math.max(2, CPUS / 8), Math.max(2, CPUS / 8), Math.max(2, CPUS / 8), 5);

        static final Codec<Threading> CODEC = configRecord(DEFAULTS)
                .defaulted("region-workers", Threading::regionWorkers, commented(CommonCodecs.POSITIVE_INT,
                        "The amount of threads to be used for managing regions"))
                .defaulted("chunk-workers", Threading::chunkWorkers, commented(CommonCodecs.POSITIVE_INT,
                        "The amount of threads to be used for chunk related work, such as generation"))
                .defaulted("light-workers", Threading::lightWorkers, commented(CommonCodecs.POSITIVE_INT,
                        "The amount of threads to be used for light updates"))
                .defaulted("ai-workers", Threading::aiWorkers, commented(CommonCodecs.POSITIVE_INT,
                        "The amount of threads to be used by entities' pathfinding"))
                .defaulted("region-section-shift", Threading::regionSectionShift, commented(Codec.intRange(0, 10), """
                        Size of the sections regions are made of, as a power of two: a section is
                        2^value x 2^value chunks. 4 = 16x16, 5 = 32x32 (default), 6 = 64x64
                        A region gathers the sections around what is loaded, with a margin of at least
                        8 chunks, and ticks on a single thread: areas lying apart tick on separate threads
                        Smaller sections fit the regions closer to what is loaded, larger ones change less often
                        Between 0 and 10. Takes effect on restart"""))
                .build(Threading::new);
    }

    public record CodeOfConduct(boolean enabled, Path path) {
        static final CodeOfConduct DEFAULTS = new CodeOfConduct(false, Path.of(CodeOfConductManager.DEFAULT_FOLDER));

        static final Codec<CodeOfConduct> CODEC = configRecord(DEFAULTS)
                .defaulted("enabled", CodeOfConduct::enabled, commented(Codec.BOOL,
                        "Whether the server should send the Code of Conduct to connecting clients"))
                .defaulted("path", CodeOfConduct::path, commented(ConfigurationCodecs.PATH,
                        "The path to the directory containing Code of Conduct files"))
                .build(CodeOfConduct::new);
    }

    public record Spark(boolean enabled, Path path) {
        static final Spark DEFAULTS = new Spark(true, Path.of("spark"));

        static final Codec<Spark> CODEC = configRecord(DEFAULTS)
                .defaulted("enabled", Spark::enabled, commented(Codec.BOOL,
                        "Whether the built-in spark module should be enabled"))
                .defaulted("path", Spark::path, commented(ConfigurationCodecs.PATH,
                        "The directory for temporary data generated by spark"))
                .build(Spark::new);
    }

    public record EnderChest(int defaultRows, HiddenRows hiddenRows) {
        static final EnderChest DEFAULTS = new EnderChest(EnderChestInventory.DEFAULT_ROWS, HiddenRows.CLEAR);

        static final Codec<EnderChest> CODEC = configRecord(DEFAULTS)
                .defaulted("default-rows", EnderChest::defaultRows, commented(Codec.intRange(1, EnderChestInventory.MAX_ROWS), """
                        The rows of the ender chest of the players granted none of the permissions
                        fidorial.enderchest.rows.<one|two|three|four|five|six>, from 1 to 6
                        A player granted some of them sees the most rows they give, even fewer than this"""))
                .defaulted("hidden-rows", EnderChest::hiddenRows, commented(ConfigurationCodecs.HIDDEN_ROWS,
                        "What becomes of the items of the rows a player no longer sees, once their ender chest shrinks.\n"
                                + "Available options are: " + HiddenRows.names() + ".\n"
                                + "clear empties those rows when the player opens their ender chest: the items are lost, and logged.\n"
                                + "keep keeps the items out of reach, until the player is granted those rows again"))
                .build(EnderChest::new);
    }

    public record UpdateChecker(boolean enabled, boolean newerMinecraft) {
        static final UpdateChecker DEFAULTS = new UpdateChecker(true, true);

        static final Codec<UpdateChecker> CODEC = configRecord(DEFAULTS)
                .defaulted("enabled", UpdateChecker::enabled, commented(Codec.BOOL, """
                        Whether to look on GitHub for new Fidorial builds, at startup then every 6 hours
                        The console, and the players granted fidorial.updates.notify (operators) when they join,
                        are told where to download them. Local builds never look"""))
                .defaulted("newer-minecraft", UpdateChecker::newerMinecraft, commented(Codec.BOOL, """
                        Whether to also tell about the builds for a newer Minecraft version than the server runs,
                        which players need a newer client to join. A newer build for the same Minecraft version is
                        always told. /version shows both anyway"""))
                .build(UpdateChecker::new);
    }

    private record ResourcePackSection(Optional<URI> url, String hash, Optional<UUID> id, boolean required, Component prompt) {

        private static final ResourcePackSection DISABLED = new ResourcePackSection(
                Optional.empty(), "", Optional.empty(), false, Component.empty());

        private static final Codec<ResourcePackSection> SECTION_CODEC = configRecord(DISABLED)
                .defaulted("url", ResourcePackSection::url, commented(ConfigurationCodecs.OPTIONAL_URI,
                        "The resource pack's URL"))
                .defaulted("hash", ResourcePackSection::hash, commented(ConfigurationCodecs.SHA1_HEX,
                        "The optional SHA-1 digest of the resource pack. Must be formatted as a lowercase hexadecimal string"))
                .optional("id", ResourcePackSection::id, commented(CommonCodecs.UUID_STRING_CODEC,
                        "The resource pack's UUID. Generated on first startup when missing"))
                .defaulted("required", ResourcePackSection::required, commented(Codec.BOOL,
                        "Whether clients are forced to accept this resource pack in order to continue playing"))
                .defaulted("prompt", ResourcePackSection::prompt, commented(ConfigurationCodecs.miniMessage(MiniMessage.miniMessage()),
                        "The prompt to send to clients. Formatted using MiniMessage"))
                .build(ResourcePackSection::new);

        static final Codec<Optional<ResourcePackRequest>> CODEC =
                SECTION_CODEC.xmap(ResourcePackSection::toRequest, ResourcePackSection::of);

        private Optional<ResourcePackRequest> toRequest() {
            return url.map(uri -> {
                final ResourcePackRequest.Builder builder = ResourcePackRequest.resourcePackRequest()
                        .packs(ResourcePackInfo.resourcePackInfo(id.orElseGet(UUID::randomUUID), uri, hash))
                        .required(required);
                if (!Component.empty().equals(prompt)) {
                    builder.prompt(prompt);
                }
                return builder.build();
            });
        }

        private static ResourcePackSection of(final Optional<ResourcePackRequest> request) {
            return request.map(r -> {
                final ResourcePackInfo pack = r.packs().getFirst();
                return new ResourcePackSection(
                        Optional.of(pack.uri()),
                        pack.hash(),
                        Optional.of(pack.id()),
                        r.required(),
                        Objects.requireNonNullElse(r.prompt(), Component.empty()));
            }).orElse(DISABLED);
        }
    }

    public static final ServerConfiguration DEFAULTS = new ServerConfiguration(
            Network.DEFAULTS, Status.DEFAULTS, General.DEFAULTS, WorldSettings.DEFAULTS, Threading.DEFAULTS,
            null, CodeOfConduct.DEFAULTS, Spark.DEFAULTS, EnderChest.DEFAULTS, UpdateChecker.DEFAULTS);

    public static final Codec<ServerConfiguration> CODEC = configRecord(DEFAULTS)
            .defaulted("network", ServerConfiguration::network, commented(Network.CODEC,
                    "Connection, authentication and proxy settings"))
            .defaulted("status", ServerConfiguration::status, commented(Status.CODEC,
                    "How the server appears in the client's server list"))
            .defaulted("general", ServerConfiguration::general, commented(General.CODEC,
                    "Server-wide settings"))
            .defaulted("worlds", ServerConfiguration::worlds, commented(WorldSettings.CODEC,
                    "World storage and the default world. Per-world settings are in worlds/"))
            .defaulted("threading", ServerConfiguration::threading, commented(Threading.CODEC, """
                    Thread pool sizes and region layout. Each '*-workers' value must be at least 1
                    Leave a value blank to let the server choose it (pool sizes are based on the number of CPU cores)"""))
            .nullableInline("resource-pack", ServerConfiguration::resourcePack, commented(ResourcePackSection.CODEC,
                    "The resource pack sent to players when they join. Leave 'url' empty to disable it"))
            .defaulted("code-of-conduct", ServerConfiguration::codeOfConduct, commented(CodeOfConduct.CODEC, """
                    The Code of Conduct screen shown to players joining for the first time
                    Example files are written to 'path' on first startup"""))
            .defaulted("spark", ServerConfiguration::spark, commented(Spark.CODEC,
                    "The built-in spark profiler"))
            .defaulted("ender-chest", ServerConfiguration::enderChest, commented(EnderChest.CODEC,
                    "The size of the ender chests of players, chosen by permission"))
            .defaulted("update-checker", ServerConfiguration::updateChecker, commented(UpdateChecker.CODEC,
                    "Notices of new Fidorial builds, with the link to https://www.fidorial.moe/download/"))
            .build(ServerConfiguration::new);

    public static ServerConfiguration load() throws IOException {
        final ConfigurationCodecs.YamlFile<ServerConfiguration> file =
                new ConfigurationCodecs.YamlFile<>(FILE, CODEC, ConfigurationSchemas.SERVER, HEADER);

        final ServerConfiguration config = file.load();
        LOGGER.debug("Configuration loaded from {}", FILE);
        return config;
    }
}
