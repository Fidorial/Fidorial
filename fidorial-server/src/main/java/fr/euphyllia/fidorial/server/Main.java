package fr.euphyllia.fidorial.server;

import fr.euphyllia.fidorial.server.configuration.exception.InvalidConfigurationException;
import fr.euphyllia.fidorial.server.console.ConsoleEncoding;
import fr.euphyllia.fidorial.server.console.ConsoleLifecycle;
import net.kyori.adventure.text.logger.slf4j.ComponentLogger;
import org.jspecify.annotations.Nullable;

import java.util.concurrent.atomic.AtomicReference;

public final class Main {

    static {
        // Before the logger below starts the logging, and so the console.
        ConsoleEncoding.useUtf8();
    }

    private static final ComponentLogger LOGGER = ComponentLogger.logger(Main.class);

    private Main() {
    }

    static void main(final String[] args) {
        final AtomicReference<@Nullable FidorialServer> created = new AtomicReference<>();
        // Installed before the server exists, so that what is logged when it fails to build is flushed too.
        ConsoleLifecycle.installShutdownHook(() -> {
            final FidorialServer server = created.get();
            if (server != null) {
                server.shutdown();
                server.awaitShutdown(); // when another thread (the stop command) is already stopping it
            }
        });

        try {
            final FidorialServer server = new FidorialServer();
            created.set(server);
            server.start();
        } catch (final InvalidConfigurationException e) {
            LOGGER.error(e.getMessage());
            System.exit(1);
        } catch (final Throwable t) {
            LOGGER.error("Fidorial could not start", t);
            System.exit(1);
        }
    }
}
