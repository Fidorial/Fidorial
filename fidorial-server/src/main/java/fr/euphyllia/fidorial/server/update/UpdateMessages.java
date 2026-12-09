package fr.euphyllia.fidorial.server.update;

import fr.fidorial.version.BuildSpecification;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.event.ClickEvent;
import net.kyori.adventure.text.event.HoverEvent;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;

import java.util.ArrayList;
import java.util.List;

/**
 * The chat messages telling what a server can update to, with a link to the download page.
 */
public final class UpdateMessages {

    private UpdateMessages() {
    }

    /**
     * {@return the messages for the updates found, nothing when there are none}
     *
     * @param build   the build of the server
     * @param updates what the server can update to
     */
    public static List<Component> announcements(final BuildSpecification build, final AvailableUpdates updates) {
        final List<Component> lines = new ArrayList<>(2);
        updates.newerBuild().ifPresent(newer -> lines.add(newerBuild(build, newer)));
        updates.newerMinecraft().ifPresent(newer -> lines.add(newerMinecraft(newer)));
        return lines;
    }

    /**
     * {@return the messages telling whether the build of the server is the latest one for its Minecraft version, and
     * whether Fidorial runs a newer Minecraft version}
     *
     * @param build   the build of the server
     * @param updates what the server can update to
     */
    public static List<Component> status(final BuildSpecification build, final AvailableUpdates updates) {
        final List<Component> lines = new ArrayList<>(2);
        lines.add(updates.newerBuild()
                .map(newer -> newerBuild(build, newer))
                .orElseGet(() -> Component.translatable("update.up-to-date",
                        Component.text(build.minecraftVersion().name()),
                        Component.text(buildNumber(build)))));
        updates.newerMinecraft().ifPresent(newer -> lines.add(newerMinecraft(newer)));
        return lines;
    }

    /**
     * {@return the message telling why the check failed}
     *
     * @param failure the failed check
     */
    public static Component failure(final UpdateCheck.Failed failure) {
        return Component.translatable("update.failed", Component.text(failure.reason()));
    }

    /**
     * {@return the address of the download page, opened when clicked}
     */
    public static Component downloadLink() {
        final String address = UpdateCheckerModule.DOWNLOAD_PAGE.toString();
        return Component.text(address, NamedTextColor.AQUA, TextDecoration.UNDERLINED)
                .clickEvent(ClickEvent.openUrl(address))
                .hoverEvent(HoverEvent.showText(Component.translatable("update.download.hover")));
    }

    private static Component newerBuild(final BuildSpecification build, final PublishedBuild newer) {
        return Component.translatable("update.newer-build",
                Component.text(newer.minecraftVersion().name()),
                Component.text(newer.number()),
                Component.text(buildNumber(build)),
                downloadLink());
    }

    private static Component newerMinecraft(final PublishedBuild newer) {
        return Component.translatable("update.newer-minecraft",
                Component.text(newer.minecraftVersion().name()),
                Component.text(newer.number()),
                downloadLink());
    }

    private static String buildNumber(final BuildSpecification build) {
        return build.buildNumber().isPresent() ? Integer.toString(build.buildNumber().getAsInt()) : "local";
    }
}
