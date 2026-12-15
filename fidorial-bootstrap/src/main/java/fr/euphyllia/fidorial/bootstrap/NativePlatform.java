package fr.euphyllia.fidorial.bootstrap;

import org.jspecify.annotations.Nullable;

import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Keeps, among the libraries to load, only the native ones built for the platform the server runs on.
 *
 * <p>The jar lists the natives of every platform it supports. Keeping them all on the module path
 * does more than download jars that cannot load here: two jars declaring the same module name
 * resolve to whichever comes first, and Netty 4.2.22 gives its linux-aarch_64 io_uring jar the
 * module name of the linux-x86_64 one ({@code io.netty.transport.io_uring.linux.x86_64}). Listed
 * first, the aarch_64 jar hid the x86_64 library, so io_uring could never load on x86_64.</p>
 */
final class NativePlatform {

    /**
     * The classifiers of the native jars: {@code linux-x86_64}, {@code osx-aarch_64}...
     */
    private static final Pattern PLATFORM_CLASSIFIER =
            Pattern.compile("^(linux|osx|windows)-(x86_64|aarch_64)$");

    /**
     * Maven coordinates with a classifier: {@code group:artifact:version:classifier}.
     */
    private static final Pattern COORDINATES = Pattern.compile("^[^:]+:[^:]+:[^:]+:([^:]+)$");

    private NativePlatform() {
    }

    /**
     * @param artifacts the libraries listed in the jar
     * @return those that are not native, and the native ones built for this platform; all of them
     * when this platform is not one the natives are built for
     */
    static List<Artifact> keepCurrent(final List<Artifact> artifacts) {
        final String current = current();
        if (current == null) {
            return artifacts;
        }
        return artifacts.stream()
                .filter(artifact -> {
                    final String classifier = classifier(artifact);
                    return classifier == null
                            || !PLATFORM_CLASSIFIER.matcher(classifier).matches()
                            || classifier.equals(current);
                })
                .toList();
    }

    /**
     * @return the classifier of the native jars for this platform, as Netty names them, or
     * {@code null} if it is not one of theirs
     */
    static @Nullable String current() {
        final String os = System.getProperty("os.name", "").toLowerCase(Locale.ROOT);
        final String arch = System.getProperty("os.arch", "").toLowerCase(Locale.ROOT);
        final String osName;
        if (os.startsWith("linux")) {
            osName = "linux";
        } else if (os.startsWith("mac") || os.startsWith("darwin")) {
            osName = "osx";
        } else if (os.startsWith("windows")) {
            osName = "windows";
        } else {
            return null;
        }
        final String archName = switch (arch) {
            case "amd64", "x86_64", "x64" -> "x86_64";
            case "aarch64", "arm64" -> "aarch_64";
            default -> null;
        };
        return archName == null ? null : osName + '-' + archName;
    }

    /**
     * @return the classifier of a Maven artifact ({@code group:artifact:version:classifier}), or
     * {@code null}
     */
    private static @Nullable String classifier(final Artifact artifact) {
        final Matcher parts = COORDINATES.matcher(artifact.id());
        return parts.matches() ? parts.group(1) : null;
    }
}
