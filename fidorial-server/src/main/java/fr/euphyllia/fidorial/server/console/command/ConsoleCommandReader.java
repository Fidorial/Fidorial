package fr.euphyllia.fidorial.server.console.command;

import fr.euphyllia.fidorial.server.command.CommandManager;
import fr.euphyllia.fidorial.server.console.command.brigadier.FidorialCommandCompleter;
import fr.euphyllia.fidorial.server.console.command.brigadier.FidorialCommandHighlighter;
import fr.euphyllia.fidorial.server.console.command.brigadier.FidorialConsoleParser;
import fr.fidorial.Server;
import fr.fidorial.command.CommandSource;
import io.papermc.pearl.console.ConsoleKeys;
import io.papermc.pearl.console.PearlConsole;
import io.papermc.pearl.console.log4j.PearlConsoleAppender;
import net.kyori.adventure.text.logger.slf4j.ComponentLogger;
import org.jline.reader.LineReader;
import org.jspecify.annotations.Nullable;

import java.util.function.BooleanSupplier;
import java.util.function.Supplier;

/**
 * The interactive console, run by pearl.
 *
 * <p>In a terminal, commands are typed at the bottom while logs scroll above the prompt, with Brigadier completion and
 * highlighting. Without one (a hosting panel, a service manager, {@code -Dterminal.jline=false}), lines are read
 * from standard input as they come.</p>
 */
public class ConsoleCommandReader {

    private static final ComponentLogger LOGGER = ComponentLogger.logger(ConsoleCommandReader.class);

    private final Server server;
    private final CommandManager commandManager;
    private final BooleanSupplier serverRunning;
    private final BooleanSupplier serverStarted;
    private final Supplier<CommandSource> consoleSource;
    private volatile @Nullable PearlConsole console;

    /**
     * @param serverRunning whether the server is starting or running: commands typed after are rejected
     * @param serverStarted whether the server has fully started: commands typed before are rejected
     */
    public ConsoleCommandReader(final Server server, final CommandManager commandManager, final BooleanSupplier serverRunning, final BooleanSupplier serverStarted) {
        this.server = server;
        this.commandManager = commandManager;
        this.serverRunning = serverRunning;
        this.serverStarted = serverStarted;
        this.consoleSource = () -> server.console().commandSource();
    }

    public synchronized void start() {
        if (console != null) return;

        final PearlConsole created = PearlConsole.builder()
                .logger(LOGGER)
                .commands(this::handle)
                .terminal(terminal -> terminal
                        .prompt("> ")
                        .reader(builder -> {
                            final LineReader reader = builder
                                    .appName("Fidorial")
                                    .parser(new FidorialConsoleParser(commandManager, consoleSource))
                                    .completer(new FidorialCommandCompleter(commandManager, consoleSource))
                                    .highlighter(new FidorialCommandHighlighter(commandManager, consoleSource))
                                    .build();
                            ConsoleKeys.bindKeypad(reader);
                            return reader;
                        })
                        // ^C discards the line being typed, and stops the server on an empty line
                        .onInterrupt(line -> {
                            if (line.isBlank()) {
                                stopServer();
                            }
                        })
                        // ^D on an empty line
                        .onEndOfFile(this::stopServer))
                // Input ends at once for a server started without any (nohup, some panels): keep running.
                .plain(plain -> plain.onInputEnd(() -> LOGGER.debug("Console input ended")))
                .build();

        PearlConsoleAppender.attach(created);
        this.console = created;

        final Thread thread = new Thread(created::run, "fidorial-console");
        thread.setDaemon(true);
        thread.start();
        LOGGER.debug("Interactive console ready");
    }

    /**
     * The server is stopping: erases the prompt and stops reading commands. Logs keep reaching the console.
     */
    public void stopping() {
        final PearlConsole current = console;
        if (current != null) {
            current.stopping();
        }
    }

    private void handle(final String entered) {
        final String line = entered.stripTrailing();
        if (line.isBlank()) return;

        if (!serverRunning.getAsBoolean()) {
            LOGGER.warn("Rejecting command '{}', the server is stopping", line);
            return;
        }
        // Since 26.4-pre-1 console commands are rejected while the server is starting.
        if (!serverStarted.getAsBoolean()) {
            LOGGER.warn("Rejecting command '{}', the server has not started", line);
            return;
        }

        commandManager.dispatchAsync(consoleSource.get(), line);
    }

    private void stopServer() {
        // Not on the console thread: it is a daemon, and the JVM must not exit while worlds are being saved.
        Thread.ofPlatform().name("fidorial-shutdown").daemon(false).start(server::shutdown);
    }
}
