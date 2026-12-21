package fr.euphyllia.fidorial.server.testing;

import com.google.common.base.Preconditions;
import fr.euphyllia.fidorial.server.FidorialServer;
import fr.euphyllia.fidorial.server.console.ConsoleEncoding;
import fr.euphyllia.fidorial.server.console.ConsoleLifecycle;
import fr.fidorial.plugin.PluginMeta;
import fr.fidorial.testing.ScenarioTestInfo;
import fr.fidorial.testing.ScenarioTestInstance;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.Style;
import net.kyori.adventure.text.format.TextDecoration;
import net.kyori.adventure.text.logger.slf4j.ComponentLogger;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;

@SuppressWarnings("UnstableApiUsage") // we are permitted
final class ScenarioTestMain {

    static {
        ConsoleEncoding.useUtf8();
    }

    private static final ComponentLogger LOGGER = ComponentLogger.logger(ScenarioTestMain.class);

    private ScenarioTestMain() {
    }

    static void main(final String[] args) throws Exception {
        // Every exit path below shuts the server down itself; the hook only flushes the logs, results included.
        ConsoleLifecycle.installShutdownHook(() -> {
        });

        if (args.length == 0) {
            LOGGER.error("Usage: ScenarioTestMain <package.to.scan> [more.packages...] (recursive)");
            System.exit(2);
            return;
        }

        final AtomicReference<@Nullable FidorialServer> created = new AtomicReference<>();
        try {
            final FidorialServer server = new FidorialServer(true);
            created.set(server);
            server.start();
        } catch (final Throwable failure) {
            LOGGER.error("The server could not start, no scenario test was run", failure);
            final FidorialServer server = created.get();
            if (server != null) {
                server.shutdown();
            }
            System.exit(1);
            return;
        }

        final FidorialServer server = created.get();
        final ScenarioTestRunner runner = new ScenarioTestRunner();
        final List<ScenarioTestInstance> tests =
                ScenarioTestScanner.scanPackages(collectClassLoaders(server), args);

        final CountDownLatch done = new CountDownLatch(1);
        runner.onComplete(done::countDown);

        runner.start(tests, server);
        if (runner.isDone()) {
            done.countDown();
        }

        done.await();

        logResults(runner);

        server.shutdown();
        System.exit(runner.failedRequiredCount());
    }

    private static List<ClassLoader> collectClassLoaders(final FidorialServer server) {
        final List<ClassLoader> loaders = new ArrayList<>();
        final ClassLoader serverLoader = ScenarioTestMain.class.getClassLoader();
        Preconditions.checkState(serverLoader != null, "The server must not be loaded by the bootstrap class loader");
        loaders.add(serverLoader);
        for (final PluginMeta meta : server.plugins().loaded()) {
            server.plugins().plugin(meta.id())
                    .map(p -> p.getClass().getClassLoader())
                    .ifPresent(loaders::add);
        }
        return loaders;
    }

    private static void logResults(final ScenarioTestRunner runner) {
        for (final ScenarioTestInfo info : runner.finished()) {
            if (info.state() == ScenarioTestInfo.State.FAILED) {
                logFailure(info);
            } else {
                logSuccess(info);
            }
        }

        final int failed = runner.failedRequiredCount();
        if (failed != 0) {
            LOGGER.error(Component.text(failed + " required test(s) failed", NamedTextColor.RED, TextDecoration.BOLD));
        }
    }

    private static void logFailure(final ScenarioTestInfo info) {
        final Throwable error = info.error();
        final String message = error != null ? error.getMessage() : "unknown";
        final Throwable cause = error != null ? error.getCause() : null;
        final String suffix = cause != null ? " (last failed assertion: " + cause.getMessage() + ")" : "";

        LOGGER.error(Component.text()
                .content("FAIL: " + info.instance().id() + " - " + message + suffix)
                .decorate(TextDecoration.BOLD)
                .append(groupSuffix(info))
                .build());
    }

    private static void logSuccess(final ScenarioTestInfo info) {
        LOGGER.info(Component.text()
                .content("PASS: ")
                .style(Style.style(NamedTextColor.GREEN, TextDecoration.BOLD))
                .append(Component.text(info.instance().id(), NamedTextColor.GRAY))
                .append(groupSuffix(info))
                .build());
    }

    private static Component groupSuffix(final ScenarioTestInfo info) {
        return Component.text(" [" + info.instance().group() + "]", NamedTextColor.DARK_GRAY);
    }
}
