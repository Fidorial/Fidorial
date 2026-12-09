package fr.euphyllia.fidorial.server.command.fidorial;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.tree.LiteralCommandNode;
import fr.euphyllia.fidorial.server.FidorialServer;
import fr.euphyllia.fidorial.server.VersionConstants;
import fr.euphyllia.fidorial.server.permission.DefaultPermissions;
import fr.euphyllia.fidorial.server.update.UpdateCheck;
import fr.euphyllia.fidorial.server.update.UpdateCheckerModule;
import fr.euphyllia.fidorial.server.update.UpdateMessages;
import fr.fidorial.command.CommandSource;
import fr.fidorial.version.BuildSpecification;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.event.HoverEvent;

import java.time.Duration;
import java.time.Instant;
import java.util.concurrent.CompletableFuture;

import static fr.fidorial.command.Commands.literal;

/**
 * {@code /version}: shows the version of the server, then looks for a newer build for its Minecraft version and for
 * a build for a newer Minecraft version, with a link to the download page.
 */
public final class VersionCommand {

    private static final String PERMISSION = DefaultPermissions.COMMAND_ROOT + ".version";
    /**
     * How old a check may be to be shown again instead of asking GitHub.
     */
    private static final Duration REUSED_FOR = Duration.ofMinutes(10);

    private VersionCommand() {
    }

    public static LiteralCommandNode<CommandSource> create() {
        return literal("version")
                .requires(source -> source.sender().hasPermission(PERMISSION))
                .executes(VersionCommand::run)
                .build();
    }

    private static int run(final CommandContext<CommandSource> context) {
        final CommandSource source = context.getSource();
        final BuildSpecification build = VersionConstants.BUILD;
        source.sendMessage(Component.translatable("command.version.running",
                        Component.text(build.version()),
                        Component.text(build.minecraftVersion().name()))
                .hoverEvent(HoverEvent.showText(Component.translatable("command.version.protocol",
                        Component.text(build.protocolVersion())))));

        final UpdateCheckerModule updates = FidorialServer.getInstance().updates();
        switch (updates.mode()) {
            case DISABLED, HEADLESS -> source.sendMessage(Component.translatable("update.disabled"));
            case LOCAL_BUILD ->
                    source.sendMessage(Component.translatable("update.local", UpdateMessages.downloadLink()));
            case ENABLED -> {
                final CompletableFuture<UpdateCheck> check = updates.check(REUSED_FOR);
                if (!check.isDone()) {
                    source.sendMessage(Component.translatable("command.version.checking"));
                }
                check.whenComplete((result, error) -> {
                    if (error != null) {
                        source.sendMessage(UpdateMessages.failure(new UpdateCheck.Failed(Instant.now(), error.toString())));
                        return;
                    }
                    switch (result) {
                        case final UpdateCheck.Succeeded succeeded ->
                                UpdateMessages.status(build, succeeded.updates()).forEach(source::sendMessage);
                        case final UpdateCheck.Failed failed -> source.sendMessage(UpdateMessages.failure(failed));
                    }
                });
            }
        }
        return Command.SINGLE_SUCCESS;
    }
}
