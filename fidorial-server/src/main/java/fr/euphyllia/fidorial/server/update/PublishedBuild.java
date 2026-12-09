package fr.euphyllia.fidorial.server.update;

import com.google.common.base.Preconditions;
import fr.fidorial.version.MinecraftVersion;

import java.net.URI;
import java.util.List;
import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * A Fidorial build published on GitHub. Each push to a {@code dev/*} branch publishes a pre-release tagged
 * {@code dev-<version>}, where the version is {@code <minecraft version>-build.<number>+<api version>} (see
 * {@code .github/workflows/snapshot.yml}): {@code dev-26.4-rc-2-build.3+0.1.0}. Build numbers count from 1 again for
 * each Minecraft version. A stable release tagged {@code v<version>} with a version of that form counts too.
 *
 * @param minecraftVersion the Minecraft version the build runs
 * @param number           the number of the build among the builds for that Minecraft version
 * @param version          the full version, such as {@code 26.4-rc-2-build.3+0.1.0}
 * @param page             the GitHub page of the release
 */
public record PublishedBuild(MinecraftVersion minecraftVersion, int number, String version, URI page) {

    private static final List<String> TAG_PREFIXES = List.of("dev-", "v");
    private static final Pattern VERSION = Pattern.compile("(?<minecraft>.+?)-build\\.(?<number>\\d{1,9})\\+(?<api>[^+\\s]+)");

    public PublishedBuild {
        Preconditions.checkArgument(minecraftVersion != null, "The Minecraft version of a build must not be null");
        Preconditions.checkArgument(version != null, "The version of a build must not be null");
        Preconditions.checkArgument(number > 0, "The number of build %s must be positive, not %s", version, number);
        Preconditions.checkArgument(page != null, "The page of build %s must not be null", version);
    }

    /**
     * {@return the build a release tag names, or nothing for a tag of another form, such as the older
     * {@code dev-<number>} and {@code build-<number>} tags, which do not say their Minecraft version}
     *
     * @param tag  the tag of the release
     * @param page the GitHub page of the release
     */
    public static Optional<PublishedBuild> fromTag(final String tag, final URI page) {
        final Optional<String> prefix = TAG_PREFIXES.stream().filter(tag::startsWith).findFirst();
        if (prefix.isEmpty()) {
            return Optional.empty();
        }
        final String version = tag.substring(prefix.get().length());
        final Matcher matcher = VERSION.matcher(version);
        if (!matcher.matches()) {
            return Optional.empty();
        }
        final MinecraftVersion minecraft;
        try {
            minecraft = MinecraftVersion.parse(matcher.group("minecraft"));
        } catch (final IllegalArgumentException notMinecraft) {
            return Optional.empty();
        }
        final int number = Integer.parseInt(matcher.group("number"));
        if (number == 0) {
            return Optional.empty(); // builds count from 1
        }
        return Optional.of(new PublishedBuild(minecraft, number, version, page));
    }
}
