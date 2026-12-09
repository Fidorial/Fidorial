package fr.euphyllia.fidorial.server.update;

import com.google.common.base.Preconditions;
import fr.euphyllia.fidorial.server.FidorialServer;
import fr.euphyllia.fidorial.server.VersionConstants;
import fr.euphyllia.fidorial.server.configuration.ServerConfiguration;
import fr.euphyllia.fidorial.server.entity.player.ServerPlayer;
import fr.euphyllia.fidorial.server.lifecycle.ServerModule;
import fr.euphyllia.fidorial.server.permission.DefaultPermissions;
import fr.fidorial.entity.player.Player;
import fr.fidorial.event.Subscription;
import fr.fidorial.event.player.PlayerJoinEvent;
import fr.fidorial.version.BuildSpecification;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.logger.slf4j.ComponentLogger;
import org.jspecify.annotations.Nullable;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.time.Duration;
import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/**
 * Looks for new Fidorial builds on GitHub, at startup then every {@value #PERIOD_HOURS} hours, and tells the console
 * and the players granted {@value DefaultPermissions#UPDATE_NOTIFICATIONS} where to download them.
 *
 * <p>A newer build for the Minecraft version the server runs is told apart from a build for a newer Minecraft
 * version, since updating to the latter changes the Minecraft version players need.</p>
 *
 * <p>Local builds, which have no build number to compare, and headless servers (tests) never look.</p>
 */
public final class UpdateCheckerModule implements ServerModule {

    public static final URI DOWNLOAD_PAGE = URI.create("https://www.fidorial.moe/download/");

    private static final ComponentLogger LOGGER = ComponentLogger.logger(UpdateCheckerModule.class);
    private static final long PERIOD_HOURS = 6;
    private static final Duration CONNECT_TIMEOUT = Duration.ofSeconds(10);

    /**
     * Whether the server looks for updates.
     */
    public enum Mode {
        /**
         * It looks for updates.
         */
        ENABLED,
        /**
         * It does not: {@code update-checker.enabled} is {@code false}.
         */
        DISABLED,
        /**
         * It does not: the server is a local build, without a build number.
         */
        LOCAL_BUILD,
        /**
         * It does not: the server runs without network (tests).
         */
        HEADLESS
    }

    private record Running(ScheduledExecutorService executor, HttpClient client, GitHubReleases releases,
                           Subscription joins) {
    }

    private final FidorialServer server;
    private final ServerConfiguration.UpdateChecker config;
    private final BuildSpecification build;
    private final Mode mode;
    private volatile @Nullable Running running;
    private volatile @Nullable UpdateCheck latest;
    /**
     * What was last told to the console; only used by the thread of the checks.
     */
    private @Nullable AvailableUpdates announced;
    /**
     * Whether the console was told of a failure since the last check that succeeded; only used by the thread of the checks.
     */
    private boolean failureLogged;

    public UpdateCheckerModule(final FidorialServer server, final ServerConfiguration.UpdateChecker config,
                               final boolean headless) {
        Preconditions.checkArgument(server != null, "The server must not be null");
        Preconditions.checkArgument(config != null, "The update-checker configuration must not be null");
        this.server = server;
        this.config = config;
        this.build = VersionConstants.BUILD;
        if (headless) {
            mode = Mode.HEADLESS;
        } else if (!config.enabled()) {
            mode = Mode.DISABLED;
        } else if (build.buildNumber().isEmpty()) {
            mode = Mode.LOCAL_BUILD;
        } else {
            mode = Mode.ENABLED;
        }
    }

    @Override
    public void onStarted() {
        if (mode != Mode.ENABLED) {
            LOGGER.debug("Not looking for Fidorial updates: {}", mode);
            return;
        }
        final ScheduledExecutorService executor = Executors.newSingleThreadScheduledExecutor(
                r -> Thread.ofPlatform().name("fidorial-update-checker").daemon(true).unstarted(r));
        final HttpClient client = HttpClient.newBuilder()
                .connectTimeout(CONNECT_TIMEOUT)
                .followRedirects(HttpClient.Redirect.NORMAL)
                .build();
        final Subscription joins = server.events().subscribe(PlayerJoinEvent.class, event -> onJoin(event.player()));
        running = new Running(executor, client, new GitHubReleases(client), joins);
        executor.scheduleWithFixedDelay(() -> {
            try {
                runCheck();
            } catch (final RuntimeException e) {
                // thrown out of here, it would cancel the next checks
                LOGGER.warn("Could not look for Fidorial updates", e);
            }
        }, 0, PERIOD_HOURS, TimeUnit.HOURS);
    }

    @Override
    public void stop() {
        final Running stopping = running;
        running = null;
        if (stopping != null) {
            stopping.joins().unsubscribe();
            stopping.executor().shutdownNow();
            stopping.client().shutdownNow();
        }
    }

    /**
     * {@return whether the server looks for updates, or why it does not}
     */
    public Mode mode() {
        return mode;
    }

    /**
     * {@return the outcome of the last check, nothing before the first one}
     */
    public Optional<UpdateCheck> latest() {
        return Optional.ofNullable(latest);
    }

    /**
     * Looks for updates, unless the last check is recent enough.
     *
     * @param maxAge how old the last check may be to be used instead of a new one
     * @return the outcome of the check, a failure when the server does not look for updates (see {@link #mode()}),
     * or not yet, or no longer
     */
    public CompletableFuture<UpdateCheck> check(final Duration maxAge) {
        final UpdateCheck last = latest;
        if (last instanceof UpdateCheck.Succeeded && !last.at().isBefore(Instant.now().minus(maxAge))) {
            return CompletableFuture.completedFuture(last);
        }
        final Running current = running;
        if (current == null) {
            return CompletableFuture.completedFuture(new UpdateCheck.Failed(Instant.now(),
                    mode == Mode.ENABLED ? "the server is not running" : "not looking for updates: " + mode));
        }
        try {
            return CompletableFuture.supplyAsync(this::runCheck, current.executor());
        } catch (final RejectedExecutionException stopped) {
            return CompletableFuture.completedFuture(new UpdateCheck.Failed(Instant.now(), "the server is stopping"));
        }
    }

    /**
     * Asks GitHub for the published builds; runs on the thread of the checks only.
     */
    private UpdateCheck runCheck() {
        final Running current = running;
        UpdateCheck result;
        if (current == null) {
            result = new UpdateCheck.Failed(Instant.now(), "the server is stopping");
        } else {
            try {
                final List<PublishedBuild> published = current.releases().fetch();
                result = new UpdateCheck.Succeeded(Instant.now(),
                        AvailableUpdates.of(build.minecraftVersion(), build.buildNumber(), published));
            } catch (final IOException e) {
                LOGGER.debug("Could not look for Fidorial updates", e);
                result = new UpdateCheck.Failed(Instant.now(), describe(e));
            } catch (final InterruptedException e) {
                Thread.currentThread().interrupt();
                result = new UpdateCheck.Failed(Instant.now(), "the check was interrupted");
            } catch (final RuntimeException e) {
                LOGGER.warn("Could not look for Fidorial updates", e);
                result = new UpdateCheck.Failed(Instant.now(), describe(e));
            }
        }
        latest = result;
        report(result);
        return result;
    }

    private void report(final UpdateCheck result) {
        switch (result) {
            case final UpdateCheck.Succeeded succeeded -> {
                failureLogged = false;
                final AvailableUpdates updates = shown(succeeded.updates());
                if (updates.equals(announced)) {
                    return;
                }
                final boolean first = announced == null;
                announced = updates;
                log(updates);
                if (!first && updates.any()) {
                    // the players online when the update came out; those joining later are told when they join
                    final List<Component> lines = UpdateMessages.announcements(build, updates);
                    for (final ServerPlayer player : server.players().online()) {
                        if (player.hasPermission(DefaultPermissions.UPDATE_NOTIFICATIONS)) {
                            lines.forEach(player::sendMessage);
                        }
                    }
                }
            }
            case final UpdateCheck.Failed failed -> {
                if (!failureLogged) {
                    failureLogged = true;
                    LOGGER.info("Could not look for Fidorial updates ({}). They are listed at {}", failed.reason(), DOWNLOAD_PAGE);
                }
            }
        }
    }

    private void log(final AvailableUpdates updates) {
        final String current = build.buildNumber().isPresent() ? Integer.toString(build.buildNumber().getAsInt()) : "local";
        updates.newerBuild().ifPresentOrElse(
                newer -> LOGGER.info("Fidorial build {} for Minecraft {} is available, this server runs build {}. Download it from {}",
                        newer.number(), newer.minecraftVersion().name(), current, DOWNLOAD_PAGE),
                () -> LOGGER.info("Fidorial is up to date: build {} is the latest for Minecraft {}",
                        current, build.minecraftVersion().name()));
        updates.newerMinecraft().ifPresent(newer -> LOGGER.info(
                "Fidorial is also available for Minecraft {} (build {}), which changes the Minecraft version players need. Download it from {}",
                newer.minecraftVersion().name(), newer.number(), DOWNLOAD_PAGE));
    }

    private void onJoin(final Player player) {
        if (!(latest instanceof final UpdateCheck.Succeeded succeeded)) {
            return;
        }
        final AvailableUpdates updates = shown(succeeded.updates());
        if (updates.any() && player.hasPermission(DefaultPermissions.UPDATE_NOTIFICATIONS)) {
            UpdateMessages.announcements(build, updates).forEach(player::sendMessage);
        }
    }

    /**
     * {@return the updates the console and the players are told about, leaving out a newer Minecraft version unless
     * {@code update-checker.newer-minecraft} is set}
     */
    private AvailableUpdates shown(final AvailableUpdates updates) {
        return config.newerMinecraft() ? updates : new AvailableUpdates(updates.newerBuild(), Optional.empty());
    }

    private static String describe(final Exception e) {
        final String message = e.getMessage();
        if (e.getClass() == IOException.class && message != null) {
            return message;
        }
        return message == null || message.isBlank() ? e.getClass().getSimpleName() : e.getClass().getSimpleName() + ": " + message;
    }
}
