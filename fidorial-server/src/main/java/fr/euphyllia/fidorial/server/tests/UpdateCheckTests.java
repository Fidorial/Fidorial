package fr.euphyllia.fidorial.server.tests;

import fr.euphyllia.fidorial.server.FidorialServer;
import fr.euphyllia.fidorial.server.update.AvailableUpdates;
import fr.euphyllia.fidorial.server.update.GitHubReleases;
import fr.euphyllia.fidorial.server.update.PublishedBuild;
import fr.euphyllia.fidorial.server.update.UpdateCheckerModule;
import fr.fidorial.testing.ScenarioTestHelper;
import fr.fidorial.testing.annotation.ScenarioTest;
import fr.fidorial.version.MinecraftVersion;

import java.net.URI;
import java.util.List;
import java.util.Optional;
import java.util.OptionalInt;

/**
 * The update checker: reading the releases GitHub lists, and telling a newer build for the same Minecraft version
 * apart from a build for a newer Minecraft version. Nothing here reaches GitHub.
 */
@SuppressWarnings("unused")
public final class UpdateCheckTests {

    private static final URI PAGE = URI.create("https://github.com/Fidorial/Fidorial/releases/tag/test");

    private UpdateCheckTests() {
    }

    @ScenarioTest(timeoutTicks = 20)
    public static void releaseTagsGiveTheirBuild(final ScenarioTestHelper helper) {
        final Optional<PublishedBuild> build = PublishedBuild.fromTag("dev-26.4-rc-2-build.3+0.1.0", PAGE);
        helper.assertTrue(build.isPresent(), "dev-26.4-rc-2-build.3+0.1.0 should name a build");
        helper.assertTrue(build.get().minecraftVersion().compareTo(MinecraftVersion.parse("26.4-rc-2")) == 0,
                "The build should run Minecraft 26.4-rc-2, not " + build.get().minecraftVersion().id());
        helper.assertTrue(build.get().number() == 3, "The build should be number 3, not " + build.get().number());
        helper.assertTrue(build.get().version().equals("26.4-rc-2-build.3+0.1.0"),
                "The version should be 26.4-rc-2-build.3+0.1.0, not " + build.get().version());

        final Optional<PublishedBuild> release = PublishedBuild.fromTag("dev-26.4-build.12+0.1.0", PAGE);
        helper.assertTrue(release.isPresent() && release.get().minecraftVersion().compareTo(MinecraftVersion.parse("26.4")) == 0
                && release.get().number() == 12, "dev-26.4-build.12+0.1.0 should be build 12 for Minecraft 26.4");
        helper.assertTrue(PublishedBuild.fromTag("v26.4.1-build.2+0.2.0", PAGE).isPresent(),
                "A stable release tagged with a build version should count");

        for (final String other : List.of("build-112", "dev-88", "dev-26.4-rc-2-local+0.1.0", "dev-beta-build.1+0.1.0",
                "26.4-rc-2-build.3+0.1.0", "dev-26.4-rc-2-build.+0.1.0", "dev-26.4-rc-2-build.0+0.1.0")) {
            helper.assertTrue(PublishedBuild.fromTag(other, PAGE).isEmpty(), other + " should not name a build");
        }
    }

    @ScenarioTest(timeoutTicks = 20)
    public static void gitHubReleasesAreRead(final ScenarioTestHelper helper) {
        final String json = """
                [
                  {"tag_name": "dev-26.4-rc-2-build.2+0.1.0", "draft": false, "prerelease": true,
                   "html_url": "https://github.com/Fidorial/Fidorial/releases/tag/dev-26.4-rc-2-build.2%2B0.1.0"},
                  {"tag_name": "dev-26.4-rc-2-build.3+0.1.0", "draft": true, "prerelease": true,
                   "html_url": "https://github.com/Fidorial/Fidorial/releases/tag/untagged-1"},
                  {"tag_name": "dev-26.3-build.40+0.1.0", "draft": false, "prerelease": true,
                   "html_url": "https://github.com/Fidorial/Fidorial/releases/tag/dev-26.3-build.40%2B0.1.0"},
                  {"tag_name": "build-112", "draft": false, "prerelease": true,
                   "html_url": "https://github.com/Fidorial/Fidorial/releases/tag/build-112"},
                  {"tag_name": "dev-26.4-rc-1-build.5+0.1.0", "draft": false, "html_url": null},
                  {"draft": false}
                ]
                """;
        final List<PublishedBuild> builds = GitHubReleases.parse(json);
        helper.assertTrue(builds.size() == 2, "Two builds should be read, leaving out the draft, the other tags "
                + "and the releases without a page, but read " + builds);
        helper.assertTrue(builds.get(0).number() == 2 && builds.get(0).page().toString().endsWith("build.2%2B0.1.0"),
                "The first build should be build 2 with its page, not " + builds.get(0));
        helper.assertTrue(builds.get(1).minecraftVersion().compareTo(MinecraftVersion.parse("26.3")) == 0,
                "The second build should run Minecraft 26.3, not " + builds.get(1).minecraftVersion().id());
        helper.assertTrue(GitHubReleases.parse("[]").isEmpty(), "An empty list should hold no build");
    }

    @ScenarioTest(timeoutTicks = 20)
    public static void aNewerBuildIsToldApartFromANewerMinecraft(final ScenarioTestHelper helper) {
        final MinecraftVersion rc2 = MinecraftVersion.parse("26.4-rc-2");
        final List<PublishedBuild> published = List.of(
                build("26.3-build.40+0.1.0"),
                build("26.4-rc-1-build.9+0.1.0"),
                build("26.4-rc-2-build.2+0.1.0"),
                build("26.4-rc-2-build.4+0.1.0"),
                build("26.4-rc-2-build.3+0.1.0"));

        final AvailableUpdates fromBuild2 = AvailableUpdates.of(rc2, OptionalInt.of(2), published);
        helper.assertTrue(fromBuild2.newerBuild().map(PublishedBuild::number).equals(Optional.of(4)),
                "Build 4 should be offered to build 2, not " + fromBuild2.newerBuild());
        helper.assertTrue(fromBuild2.newerMinecraft().isEmpty(),
                "No newer Minecraft should be offered, older ones being left out, not " + fromBuild2.newerMinecraft());

        final AvailableUpdates fromBuild4 = AvailableUpdates.of(rc2, OptionalInt.of(4), published);
        helper.assertFalse(fromBuild4.any(), "Nothing should be offered to the latest build, not " + fromBuild4);

        final List<PublishedBuild> withNewerMinecraft = List.of(
                build("26.4-rc-2-build.4+0.1.0"),
                build("26.4-build.1+0.1.0"),
                build("26.4-build.2+0.1.0"),
                build("26.4-rc-3-build.6+0.1.0"));
        final AvailableUpdates both = AvailableUpdates.of(rc2, OptionalInt.of(2), withNewerMinecraft);
        helper.assertTrue(both.newerBuild().map(PublishedBuild::number).equals(Optional.of(4)),
                "Build 4 for the same Minecraft version should still be offered, not " + both.newerBuild());
        helper.assertTrue(both.newerMinecraft().map(PublishedBuild::version).equals(Optional.of("26.4-build.2+0.1.0")),
                "The latest build of the newest Minecraft version, 26.4 build 2, should be offered, not " + both.newerMinecraft());

        final AvailableUpdates local = AvailableUpdates.of(rc2, OptionalInt.empty(), withNewerMinecraft);
        helper.assertTrue(local.newerBuild().isEmpty(), "No build should be offered to a local build, not " + local.newerBuild());
        helper.assertTrue(local.newerMinecraft().isPresent(), "A local build should still be told of a newer Minecraft");
    }

    @ScenarioTest(timeoutTicks = 20)
    public static void aHeadlessServerDoesNotLook(final ScenarioTestHelper helper) {
        final UpdateCheckerModule updates = FidorialServer.getInstance().updates();
        helper.assertTrue(updates.mode() == UpdateCheckerModule.Mode.HEADLESS,
                "A headless server should not look for updates, but is " + updates.mode());
        helper.assertTrue(updates.latest().isEmpty(), "A headless server should never have looked for updates");
    }

    private static PublishedBuild build(final String version) {
        return PublishedBuild.fromTag("dev-" + version, PAGE)
                .orElseThrow(() -> new IllegalArgumentException("Not a build version: " + version));
    }
}
