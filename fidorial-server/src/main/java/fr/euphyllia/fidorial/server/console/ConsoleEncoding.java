package fr.euphyllia.fidorial.server.console;

import java.lang.management.ManagementFactory;
import java.nio.charset.StandardCharsets;
import java.util.List;

/**
 * Reads and writes the console in UTF-8, as the server did with Logback.
 *
 * <p>The console (pearl and JLine) follows {@code stdout.encoding} and {@code stdin.encoding}, which the JVM takes
 * from the system: the locale on Linux (US-ASCII when none is set, as in most containers), and the ANSI code page on
 * Windows (windows-1252 in French) whenever the output is not a console window, as in an IDE, Gradle or Git Bash. Those
 * all show UTF-8, so accents came out as {@code ?} or {@code �}. A Windows console window is not affected: JLine writes
 * to it in UTF-16.</p>
 */
public final class ConsoleEncoding {

    private static final List<String> PROPERTIES = List.of("stdout.encoding", "stderr.encoding", "stdin.encoding");

    private ConsoleEncoding() {
        throw new UnsupportedOperationException("ConsoleEncoding cannot be instantiated.");
    }

    /**
     * Switches the console to UTF-8, except for an encoding given on the command line, such as
     * {@code -Dstdout.encoding=ISO-8859-1} for a terminal that really is not UTF-8. Call it before anything is logged.
     */
    public static void useUtf8() {
        final List<String> arguments = ManagementFactory.getRuntimeMXBean().getInputArguments();
        for (final String property : PROPERTIES) {
            final String given = "-D" + property + "=";
            if (arguments.stream().noneMatch(argument -> argument.startsWith(given))) {
                System.setProperty(property, StandardCharsets.UTF_8.name());
            }
        }
    }
}
