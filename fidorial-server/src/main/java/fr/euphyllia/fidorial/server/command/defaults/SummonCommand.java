package fr.euphyllia.fidorial.server.command.defaults;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.tree.LiteralCommandNode;
import fr.euphyllia.fidorial.server.FidorialServer;
import fr.euphyllia.fidorial.server.entity.mob.AbstractMob;
import fr.euphyllia.fidorial.server.entity.mob.AbstractMovingMob;
import fr.euphyllia.fidorial.server.entity.mob.MobFactories;
import fr.euphyllia.fidorial.server.entity.mob.monster.LocalDifficulty;
import fr.euphyllia.fidorial.server.world.ServerWorld;
import fr.fidorial.command.CommandSource;
import fr.fidorial.command.argument.resolvers.PositionResolver;
import fr.fidorial.entity.EntityType;
import fr.fidorial.event.mob.MobSpawnEvent;
import fr.fidorial.math.Location;
import fr.fidorial.registry.RegistryKey;
import net.kyori.adventure.text.Component;
import org.jspecify.annotations.Nullable;

import static fr.fidorial.command.Commands.argument;
import static fr.fidorial.command.Commands.literal;
import static fr.fidorial.command.argument.Arguments.arguments;

public final class SummonCommand {
    public static LiteralCommandNode<CommandSource> create() {
        return literal("summon")
                .requires(source -> source.sender().hasPermission("fidorial.command.summon"))
                .then(argument("entity", arguments().serverResource(RegistryKey.ENTITY_TYPE))
                        .executes(SummonCommand::executeSelf)
                        .then(argument("position", arguments().position())
                                .executes(SummonCommand::executeCoordinates))).build();
    }

    private static int executeSelf(final CommandContext<CommandSource> context) {
        final CommandSource source = context.getSource();
        final Location location = source.location();
        if (location == null) {
            source.sendMessage(Component.translatable("command.summon.no_world"));
            return 0;
        }
        return summon(
                context,
                worldOf(context),
                location);
    }

    private static int executeCoordinates(final CommandContext<CommandSource> context) throws CommandSyntaxException {
        final Location location = PositionResolver.position(context, "position");

        final ServerWorld world = worldOf(context);

        return summon(context, world, location);
    }

    private static int summon(final CommandContext<CommandSource> context, final @Nullable ServerWorld world, final Location location) {
        final EntityType entity = context.getArgument("entity", EntityType.class);

        if (!MobFactories.isMob(entity)) {
            context.getSource()
                    .sendMessage(Component.translatable(
                            "command.summon.notmob", Component.text(entity.key().key().asString())));
            return 0;
        }

        final FidorialServer server = FidorialServer.getInstance();
        final CommandSource source = context.getSource();
        if (world == null) {
            source.sendMessage(Component.translatable("command.summon.no_world"));
            return 0;
        }
        world.scheduler().execute(world.key(), location.chunk(), () -> {
            final AbstractMob mob = MobFactories.create(entity, server.entities().ids().allocate(), location);
            if (mob instanceof final AbstractMovingMob moving && moving.despawnsInPeaceful()
                    && server.worlds().manager().levelData().difficulty == LocalDifficulty.PEACEFUL) {
                source.sendMessage(Component.translatable("command.summon.peaceful"));
                return;
            }
            if (!server.entities().spawn(mob, MobSpawnEvent.Reason.COMMAND)) {
                source.sendMessage(Component.translatable("command.summon.refused", Component.text(entity.key().key().value())));
                return;
            }

            source.sendMessage(Component.translatable(
                    "command.summon.done", Component.text(entity.key().key().value()), Component.text(mob.entityId())));
        });

        return Command.SINGLE_SUCCESS;
    }

    private static @Nullable ServerWorld worldOf(final CommandContext<CommandSource> context) {
        final Location location = context.getSource().location();
        return location != null && location.world() instanceof final ServerWorld world ? world : null;
    }
}
