package fr.euphyllia.fidorial.server.update;

import com.google.common.base.Preconditions;
import fr.fidorial.version.MinecraftVersion;

import java.util.Collection;
import java.util.Comparator;
import java.util.Optional;
import java.util.OptionalInt;

/**
 * What a server can update to, kept apart since one does not always want to change its Minecraft version.
 *
 * @param newerBuild     the latest build for the Minecraft version the server runs, when it is newer than the build of
 *                       the server: updating to it keeps the Minecraft version
 * @param newerMinecraft the latest build for the newest Minecraft version past the one the server runs: updating to
 *                       it changes the Minecraft version players need
 */
public record AvailableUpdates(Optional<PublishedBuild> newerBuild, Optional<PublishedBuild> newerMinecraft) {

    public static final AvailableUpdates NONE = new AvailableUpdates(Optional.empty(), Optional.empty());

    private static final Comparator<PublishedBuild> BY_NUMBER = Comparator.comparingInt(PublishedBuild::number);

    public AvailableUpdates {
        Preconditions.checkArgument(newerBuild != null, "The newer build must not be null, use Optional.empty()");
        Preconditions.checkArgument(newerMinecraft != null, "The newer Minecraft build must not be null, use Optional.empty()");
    }

    /**
     * Compares a server with the published builds.
     *
     * @param minecraft the Minecraft version the server runs
     * @param build     the build number of the server, empty for a local build: no build is newer than it, only
     *                  Minecraft versions are
     * @param published the published builds, in any order
     * @return what the server can update to
     */
    public static AvailableUpdates of(final MinecraftVersion minecraft, final OptionalInt build,
                                      final Collection<PublishedBuild> published) {
        Preconditions.checkArgument(minecraft != null, "The Minecraft version of the server must not be null");
        Preconditions.checkArgument(build != null, "The build number of the server must not be null, use OptionalInt.empty() for a local build");
        Preconditions.checkArgument(published != null, "The published builds must not be null");
        final Optional<PublishedBuild> newerBuild = build.isEmpty() ? Optional.empty() : published.stream()
                .filter(candidate -> candidate.minecraftVersion().compareTo(minecraft) == 0)
                .filter(candidate -> candidate.number() > build.getAsInt())
                .max(BY_NUMBER);
        final Optional<PublishedBuild> newerMinecraft = published.stream()
                .filter(candidate -> candidate.minecraftVersion().compareTo(minecraft) > 0)
                .max(Comparator.comparing(PublishedBuild::minecraftVersion).thenComparing(BY_NUMBER));
        return new AvailableUpdates(newerBuild, newerMinecraft);
    }

    /**
     * {@return whether there is anything to update to}
     */
    public boolean any() {
        return newerBuild.isPresent() || newerMinecraft.isPresent();
    }
}
