package fr.euphyllia.fidorial.server.plugin;

import java.io.Serial;

/**
 * Thrown when the {@code components} of a plugin are not declared properly. The message is shown
 * to the plugin developer.
 */
final class ComponentDeclarationException extends RuntimeException {

    @Serial
    private static final long serialVersionUID = 1L;

    ComponentDeclarationException(final String message) {
        super(message);
    }

    ComponentDeclarationException(final String message, final Throwable cause) {
        super(message, cause);
    }
}
