package fr.euphyllia.fidorial.server.command.defaults;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import com.mojang.brigadier.tree.LiteralCommandNode;
import fr.euphyllia.fidorial.server.FidorialServer;
import fr.euphyllia.fidorial.server.command.brigadier.argument.location.Vec2Argument;
import fr.euphyllia.fidorial.server.command.brigadier.argument.util.ExceptionFactory;
import fr.euphyllia.fidorial.server.world.ServerWorld;
import fr.fidorial.command.CommandSource;
import fr.fidorial.command.argument.resolvers.PositionResolver;
import fr.fidorial.math.Location;
import fr.fidorial.world.border.WorldBorder;
import net.kyori.adventure.text.Component;
import org.jspecify.annotations.Nullable;

import java.util.Locale;

import static com.mojang.brigadier.arguments.DoubleArgumentType.doubleArg;
import static com.mojang.brigadier.arguments.DoubleArgumentType.getDouble;
import static com.mojang.brigadier.arguments.FloatArgumentType.floatArg;
import static com.mojang.brigadier.arguments.FloatArgumentType.getFloat;
import static com.mojang.brigadier.arguments.IntegerArgumentType.getInteger;
import static com.mojang.brigadier.arguments.IntegerArgumentType.integer;
import static fr.fidorial.command.Commands.argument;
import static fr.fidorial.command.Commands.literal;
import static fr.fidorial.command.argument.Arguments.arguments;

public final class WorldBorderCommand {

    private static final String PERMISSION = "fidorial.command.worldborder";
    private static final String DISTANCE = "distance";
    private static final String TIME = "time";
    private static final String POSITION = "pos";
    private static final String DAMAGE_PER_BLOCK = "damagePerBlock";

    private static final SimpleCommandExceptionType SAME_CENTER = ExceptionFactory.simple("commands.worldborder.center.failed");
    private static final SimpleCommandExceptionType SAME_SIZE = ExceptionFactory.simple("commands.worldborder.set.failed.nochange");
    private static final SimpleCommandExceptionType TOO_SMALL = ExceptionFactory.simple("commands.worldborder.set.failed.small");
    private static final DynamicCommandExceptionType TOO_BIG = ExceptionFactory.dynamic("commands.worldborder.set.failed.big");
    private static final DynamicCommandExceptionType TOO_FAR_OUT = ExceptionFactory.dynamic("commands.worldborder.set.failed.far");
    private static final SimpleCommandExceptionType SAME_WARNING_TIME = ExceptionFactory.simple("commands.worldborder.warning.time.failed");
    private static final SimpleCommandExceptionType SAME_WARNING_DISTANCE = ExceptionFactory.simple("commands.worldborder.warning.distance.failed");
    private static final SimpleCommandExceptionType SAME_DAMAGE_BUFFER = ExceptionFactory.simple("commands.worldborder.damage.buffer.failed");
    private static final SimpleCommandExceptionType SAME_DAMAGE_AMOUNT = ExceptionFactory.simple("commands.worldborder.damage.amount.failed");
    private static final SimpleCommandExceptionType NO_WORLD = ExceptionFactory.simple("commands.worldborder.no_world");

    private WorldBorderCommand() {
        throw new UnsupportedOperationException("WorldBorderCommand cannot be instantiated.");
    }

    public static LiteralCommandNode<CommandSource> create() {
        return literal("worldborder")
                .requires(source -> source.sender().hasPermission(PERMISSION))
                .then(literal("add")
                        .then(argument(DISTANCE, doubleArg(-WorldBorder.MAX_SIZE, WorldBorder.MAX_SIZE))
                                .executes(context -> add(context, null))
                                .then(argument(TIME, arguments().time(0))
                                        .executes(context -> add(context, context.getArgument(TIME, Integer.class))))))
                .then(literal("set")
                        .then(argument(DISTANCE, doubleArg(-WorldBorder.MAX_SIZE, WorldBorder.MAX_SIZE))
                                .executes(context -> setSize(context.getSource(), getDouble(context, DISTANCE), 0L))
                                .then(argument(TIME, arguments().time(0))
                                        .executes(context -> setSize(context.getSource(), getDouble(context, DISTANCE),
                                                context.getArgument(TIME, Integer.class))))))
                .then(literal("center")
                        .then(argument(POSITION, Vec2Argument.vec2())
                                .executes(WorldBorderCommand::setCenter)))
                .then(literal("damage")
                        .then(literal("amount")
                                .then(argument(DAMAGE_PER_BLOCK, floatArg(0.0f))
                                        .executes(context -> setDamageAmount(context.getSource(), getFloat(context, DAMAGE_PER_BLOCK)))))
                        .then(literal("buffer")
                                .then(argument(DISTANCE, floatArg(0.0f))
                                        .executes(context -> setDamageBuffer(context.getSource(), getFloat(context, DISTANCE))))))
                .then(literal("get")
                        .executes(context -> getSize(context.getSource())))
                .then(literal("warning")
                        .then(literal("distance")
                                .then(argument(DISTANCE, integer(0))
                                        .executes(context -> setWarningDistance(context.getSource(), getInteger(context, DISTANCE)))))
                        .then(literal("time")
                                .then(argument(TIME, arguments().time(0))
                                        .executes(context -> setWarningTime(context.getSource(), context.getArgument(TIME, Integer.class))))))
                .build();
    }

    /**
     * {@return the border of the world of the source}, of the default world for a source with no
     * location
     */
    private static WorldBorder border(final CommandSource source) throws CommandSyntaxException {
        final Location location = source.location();
        final @Nullable ServerWorld world = location != null && location.world() instanceof final ServerWorld at
                ? at
                : FidorialServer.getInstance().worlds().manager().defaultWorld().orElse(null);
        if (world == null) {
            throw NO_WORLD.create();
        }
        return world.worldBorder();
    }

    private static String format(final String pattern, final double value) {
        return String.format(Locale.ROOT, pattern, value);
    }

    private static int getSize(final CommandSource source) throws CommandSyntaxException {
        final double size = border(source).size();
        source.sendMessage(Component.translatable("commands.worldborder.get", Component.text(format("%.0f", size))));
        return (int) Math.floor(size + 0.5);
    }

    /**
     * @param ticks the time given, {@code null} for none: the change then happens at once, as in vanilla
     */
    private static int add(final CommandContext<CommandSource> context, final @Nullable Integer ticks) throws CommandSyntaxException {
        final WorldBorder border = border(context.getSource());
        return setSize(context.getSource(), border.size() + getDouble(context, DISTANCE),
                ticks == null ? 0L : border.remainingTransitionTicks() + ticks);
    }

    private static int setSize(final CommandSource source, final double size, final long ticks) throws CommandSyntaxException {
        final WorldBorder border = border(source);
        final double previous = border.size();
        if (previous == size) {
            throw SAME_SIZE.create();
        }
        if (size < WorldBorder.MIN_SIZE) {
            throw TOO_SMALL.create();
        }
        if (size > WorldBorder.MAX_SIZE) {
            throw TOO_BIG.create(format("%.2f", WorldBorder.MAX_SIZE));
        }
        final Component width = Component.text(format("%.1f", size));
        if (ticks > 0L) {
            border.setSize(size, ticks);
            source.sendMessage(Component.translatable(
                    size > previous ? "commands.worldborder.set.grow" : "commands.worldborder.set.shrink",
                    width, Component.text(ticks)));
        } else {
            border.setSize(size);
            source.sendMessage(Component.translatable("commands.worldborder.set.immediate", width));
        }
        return (int) (size - previous);
    }

    private static int setCenter(final CommandContext<CommandSource> context) throws CommandSyntaxException {
        final CommandSource source = context.getSource();
        final Location center = PositionResolver.position(context, POSITION);
        final WorldBorder border = border(source);
        if (border.centerX() == center.x() && border.centerZ() == center.z()) {
            throw SAME_CENTER.create();
        }
        if (Math.abs(center.x()) > WorldBorder.MAX_CENTER || Math.abs(center.z()) > WorldBorder.MAX_CENTER) {
            throw TOO_FAR_OUT.create(format("%.0f", WorldBorder.MAX_CENTER));
        }
        border.setCenter(center.x(), center.z());
        source.sendMessage(Component.translatable("commands.worldborder.center.success",
                Component.text(format("%.2f", center.x())), Component.text(format("%.2f", center.z()))));
        return Command.SINGLE_SUCCESS;
    }

    private static int setDamageAmount(final CommandSource source, final float damage) throws CommandSyntaxException {
        final WorldBorder border = border(source);
        if (border.damagePerBlock() == damage) {
            throw SAME_DAMAGE_AMOUNT.create();
        }
        border.setDamagePerBlock(damage);
        source.sendMessage(Component.translatable("commands.worldborder.damage.amount.success",
                Component.text(format("%.2f", damage))));
        return (int) damage;
    }

    private static int setDamageBuffer(final CommandSource source, final float distance) throws CommandSyntaxException {
        final WorldBorder border = border(source);
        if (border.safeZone() == distance) {
            throw SAME_DAMAGE_BUFFER.create();
        }
        border.setSafeZone(distance);
        source.sendMessage(Component.translatable("commands.worldborder.damage.buffer.success",
                Component.text(format("%.2f", distance))));
        return (int) distance;
    }

    private static int setWarningDistance(final CommandSource source, final int distance) throws CommandSyntaxException {
        final WorldBorder border = border(source);
        if (border.warningDistance() == distance) {
            throw SAME_WARNING_DISTANCE.create();
        }
        border.setWarningDistance(distance);
        source.sendMessage(Component.translatable("commands.worldborder.warning.distance.success", Component.text(distance)));
        return distance;
    }

    private static int setWarningTime(final CommandSource source, final int ticks) throws CommandSyntaxException {
        final WorldBorder border = border(source);
        if (border.warningTime() == ticks) {
            throw SAME_WARNING_TIME.create();
        }
        border.setWarningTime(ticks);
        source.sendMessage(Component.translatable("commands.worldborder.warning.time.success", Component.text(ticks)));
        return ticks;
    }
}
