package fr.euphyllia.fidorial.server.console;

import io.papermc.pearl.console.log4j.ConsoleShutdown;
import net.kyori.adventure.text.logger.slf4j.ComponentLogger;

/**
 * Stops logging and restores the terminal at the very end of the JVM's shutdown, once the server has finished
 * stopping.
 *
 * <p>The JVM runs shutdown hooks concurrently. Log4j and JLine register hooks of their own, which would race the
 * server's: logging could stop, or the terminal be restored, while worlds are still being saved. Those hooks are
 * disabled and replaced by a single one that stops the server first.</p>
 */
public final class ConsoleLifecycle {

    private static final ComponentLogger LOGGER = ComponentLogger.logger(ConsoleLifecycle.class);

    private ConsoleLifecycle() {
        throw new UnsupportedOperationException("ConsoleLifecycle cannot be instantiated.");
    }

    /**
     * Installs the JVM shutdown hook. Call it once, at the start of {@code main}, before the console opens.
     *
     * @param stop stops the server and waits until it has stopped; logging still works while it runs
     */
    public static void installShutdownHook(final Runnable stop) {
        ConsoleShutdown.disableDefaultHooks();
        Runtime.getRuntime().addShutdownHook(Thread.ofPlatform().name("fidorial-shutdown").unstarted(() -> {
            try {
                stop.run();
            } catch (final Throwable t) {
                LOGGER.error("Error while stopping the server", t);
            } finally {
                // Flushes the asynchronous appenders, then gives the terminal back as it was.
                ConsoleShutdown.shutdown();
            }
        }));
    }
}
