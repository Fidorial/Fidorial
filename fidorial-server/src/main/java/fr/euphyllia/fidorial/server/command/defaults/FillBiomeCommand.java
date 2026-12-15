package fr.euphyllia.fidorial.server.command.defaults;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.tree.LiteralCommandNode;
import fr.euphyllia.fidorial.server.FidorialServer;
import fr.euphyllia.fidorial.server.registry.ServerRegistry;
import fr.euphyllia.fidorial.server.world.BiomeFill;
import fr.euphyllia.fidorial.server.world.ServerWorld;
import fr.fidorial.command.CommandSource;
import fr.fidorial.command.argument.resolvers.BlockPositionResolver;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.math.Location;
import fr.fidorial.registry.RegistryKey;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.registry.keys.GameRuleKeys;
import fr.fidorial.world.biome.BiomeDefinition;
import net.kyori.adventure.text.Component;
import org.jspecify.annotations.Nullable;

import static fr.fidorial.command.Commands.argument;
import static fr.fidorial.command.Commands.literal;
import static fr.fidorial.command.argument.Arguments.arguments;

public final class FillBiomeCommand {

    private static final String PERMISSION = "fidorial.command.fillbiome";

    private FillBiomeCommand() {
        throw new UnsupportedOperationException("FillBiomeCommand cannot be instantiated.");
    }

    public static LiteralCommandNode<CommandSource> create() {
        return literal("fillbiome")
                .requires(source -> source.sender().hasPermission(PERMISSION))
                .then(argument("from", arguments().blockPosition())
                        .then(argument("to", arguments().blockPosition())
                                .then(argument("biome", arguments().resource(RegistryKey.BIOME))
                                        .executes(context -> fill(context, null))
                                        .then(literal("replace")
                                                .then(argument("filter", arguments().resource(RegistryKey.BIOME))
                                                        .executes(context -> fill(
                                                                context,
                                                                context.getArgument("filter", BiomeDefinition.class).key())))))))
                .build();
    }

    private static int fill(
            final CommandContext<CommandSource> context,
            final @Nullable TypedKey<BiomeDefinition> filter
    ) throws CommandSyntaxException {

        final FidorialServer server = FidorialServer.getInstance();
        final ServerRegistry<BiomeDefinition> biomes = server.registries().registry(RegistryKey.BIOME);

        final BiomeDefinition target = context.getArgument("biome", BiomeDefinition.class);
        final TypedKey<BiomeDefinition> biome = target.key();

        if (filter != null && !biomes.contains(filter)) {
            context.getSource().sendMessage(
                    Component.translatable("command.fillbiome.unknown", Component.text(filter.key().asString())));
            return 0;
        }

        final ServerWorld world = worldOf(context);
        if (world == null) {
            context.getSource().sendMessage(Component.translatable("command.fillbiome.no_world"));
            return 0;
        }
        final BlockPosition from = BlockPositionResolver.blockPosition(context, "from");
        final BlockPosition to = BlockPositionResolver.blockPosition(context, "to");

        final long volume = span(from.blockX(), to.blockX()) * span(from.blockY(), to.blockY()) * span(from.blockZ(), to.blockZ());
        final int limit = world.gameRuleValues().getInt(GameRuleKeys.MAX_BLOCK_MODIFICATIONS);
        if (volume > limit) {
            context.getSource().sendMessage(Component.translatable(
                    "command.fillbiome.toobig", Component.text(limit), Component.text(volume)));
            return 0;
        }

        final int floor = world.minY();
        final int ceiling = floor + world.height() - 1;
        if (Math.max(from.blockY(), to.blockY()) < floor || Math.min(from.blockY(), to.blockY()) > ceiling) {
            context.getSource().sendMessage(Component.translatable("command.fillbiome.outofworld"));
            return 0;
        }

        BiomeFill.fill(world, from, to, biome, filter).whenComplete((changed, failure) -> {
            if (failure != null) {
                context.getSource().sendMessage(Component.translatable(
                        "command.fillbiome.failed", Component.text(rootMessage(failure))));
                return;
            }
            context.getSource().sendMessage(Component.translatable(
                    "command.fillbiome.success",
                    Component.text(changed),
                    Component.text(biome.key().asString())));
        });

        return Command.SINGLE_SUCCESS;
    }

    private static long span(final int a, final int b) {
        return Math.abs((long) (a & ~3) - (b & ~3)) + 1L;
    }

    private static String rootMessage(final Throwable failure) {
        Throwable cause = failure;
        while (cause.getCause() != null) {
            cause = cause.getCause();
        }
        final String message = cause.getMessage();
        return message != null ? message : cause.toString();
    }

    private static @Nullable ServerWorld worldOf(final CommandContext<CommandSource> context) {
        final Location location = context.getSource().location();
        return location != null && location.world() instanceof final ServerWorld world ? world : null;
    }
}
