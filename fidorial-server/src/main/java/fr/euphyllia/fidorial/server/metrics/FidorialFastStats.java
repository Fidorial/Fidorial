package fr.euphyllia.fidorial.server.metrics;

import dev.faststats.FastStatsContext;
import dev.faststats.SimpleContext;
import dev.faststats.Token;
import dev.faststats.config.SimpleConfig;
import dev.faststats.internal.Logger;
import dev.faststats.internal.PlatformLoggerFactory;
import fr.euphyllia.fidorial.server.FidorialServer;
import fr.euphyllia.fidorial.server.configuration.ServerConfiguration;
import net.kyori.adventure.text.logger.slf4j.ComponentLogger;
import org.jetbrains.annotations.Contract;
import org.jspecify.annotations.Nullable;

import java.nio.file.Path;

import static fr.euphyllia.fidorial.server.VersionConstants.FIDORIAL_VERSION;
import static fr.euphyllia.fidorial.server.VersionConstants.MINECRAFT_VERSION_ID;

final class FidorialFastStats {

    private static final ComponentLogger LOGGER = ComponentLogger.logger("FastStats");
    private static final Path CONFIG_FILE = Path.of("faststats").resolve("config.properties");
    private static final String SERVER_TYPE = "Fidorial";

    private FidorialFastStats() {
        throw new UnsupportedOperationException("FidorialFastStats cannot be instantiated.");
    }

    @Contract(value = "_, _ -> new", mutates = "io")
    static FastStatsContext.Builder builder(final FidorialServer server, @Token final String token) {
        final var loggerFactory = new PlatformLoggerFactory(FidorialFastStats::log);
        final var config = SimpleConfig.read(CONFIG_FILE, loggerFactory);
        return new SimpleContext.Builder("fidorial")
                .loggerFactory(loggerFactory)
                .config(config)
                .projectName(SERVER_TYPE)
                .token(token)
                .defaultMetrics((context, metrics) -> {
                    metrics.addProperty("game_version", MINECRAFT_VERSION_ID);
                    metrics.addProperty("online_mode", isOnlineMode(server));
                    metrics.addProperty("platform_version", FIDORIAL_VERSION);
                    metrics.addProperty("player_count", server.players().count());
                    metrics.addProperty("plugin_version", FIDORIAL_VERSION);
                    metrics.addProperty("server_type", SERVER_TYPE);
                })
                .onReady(context -> {
                    if (config.preSubmissionStart(loggerFactory)) ((SimpleContext) context).startSubmission();
                });
    }

    private static boolean isOnlineMode(final FidorialServer server) {
        final ServerConfiguration.Network network = server.config().network();
        return network.onlineMode() || network.proxy() instanceof ServerConfiguration.ProxyForwarding.Velocity;
    }

    private static void log(final Logger.LogLevel level, final @Nullable Throwable throwable, final String message) {
        switch (level) {
            case INFO -> {
                if (throwable == null) LOGGER.info(message);
                else LOGGER.info(message, throwable);
            }
            case WARN -> {
                if (throwable == null) LOGGER.warn(message);
                else LOGGER.warn(message, throwable);
            }
            case ERROR -> {
                if (throwable == null) LOGGER.error(message);
                else LOGGER.error(message, throwable);
            }
        }
    }
}
