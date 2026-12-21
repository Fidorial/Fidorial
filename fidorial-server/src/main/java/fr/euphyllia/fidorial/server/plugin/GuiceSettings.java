package fr.euphyllia.fidorial.server.plugin;

import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * The process-wide settings Guice needs on the Java version of the server.
 */
final class GuiceSettings {

    private static final String BYTECODE_GEN_PROPERTY = "guice_bytecode_gen_option";

    // held strongly: java.util.logging would otherwise forget the level
    private static final Logger LINE_NUMBERS = Logger.getLogger("com.google.inject.internal.util.LineNumbers");

    private static boolean applied;

    private GuiceSettings() {
    }

    static synchronized void apply() {
        if (applied) {
            return;
        }
        applied = true;

        // Guice's generated classes go through the terminally deprecated sun.misc.Unsafe. The
        // property is read once, when Guice is first used.
        if (System.getProperty(BYTECODE_GEN_PROPERTY) == null) {
            System.setProperty(BYTECODE_GEN_PROPERTY, "DISABLED");
        }

        // Guice's bundled ASM cannot read recent class files, and warns at length about the line
        // numbers missing from its error messages.
        LINE_NUMBERS.setLevel(Level.OFF);
    }
}
