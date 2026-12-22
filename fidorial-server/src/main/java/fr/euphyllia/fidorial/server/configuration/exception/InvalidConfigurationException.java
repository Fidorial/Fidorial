package fr.euphyllia.fidorial.server.configuration.exception;

import com.google.common.base.Throwables;

import java.io.Serial;
import java.nio.charset.CharacterCodingException;
import java.nio.file.FileSystemException;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Collectors;

public final class InvalidConfigurationException extends RuntimeException {

    @Serial
    private static final long serialVersionUID = 1L;

    private final transient Path file;
    private final List<String> problems;

    public InvalidConfigurationException(final Path file, final List<String> problems) {
        super("Failed to load " + file + ":" + problems.stream().map(problem -> "\n - " + problem).collect(Collectors.joining()));
        this.file = file;
        this.problems = List.copyOf(problems);
    }

    /// Reports a file that cannot be read.
    ///
    /// @param file    the file
    /// @param failure what reading it threw
    /// @return the exception to throw
    public static InvalidConfigurationException unreadable(final Path file, final Exception failure) {
        final InvalidConfigurationException exception = new InvalidConfigurationException(file, List.of(problem(failure)));
        exception.initCause(failure);
        return exception;
    }

    /// {@return what is wrong in a file, without the exceptions that Gson wraps the reason in}
    ///
    /// @param failure what reading the file threw
    public static String problem(final Exception failure) {
        final Throwable reason = Throwables.getRootCause(failure);
        if (reason instanceof CharacterCodingException) {
            return "It is not encoded in UTF-8";
        }
        final String message = reason.getMessage();
        if (message == null || reason instanceof FileSystemException) {
            return reason.toString(); // the message of the latter is only the name of the file
        }
        return message.lines().findFirst().orElse(message);
    }

    public Path file() {
        return file;
    }

    public List<String> problems() {
        return problems;
    }
}
