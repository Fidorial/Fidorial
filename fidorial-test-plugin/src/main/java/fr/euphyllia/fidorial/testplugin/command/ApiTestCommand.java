package fr.euphyllia.fidorial.testplugin.command;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.tree.LiteralCommandNode;
import fr.euphyllia.fidorial.testplugin.CounterService;
import fr.euphyllia.fidorial.testplugin.TestPlugin;
import fr.euphyllia.fidorial.testplugin.command.argument.BaguetteArgument;
import fr.euphyllia.fidorial.testplugin.terrain.HillsGenerator;
import fr.euphyllia.fidorial.testplugin.terrain.SwamplandGenerator;
import fr.fidorial.Server;
import fr.fidorial.command.CommandSource;
import fr.fidorial.command.argument.resolvers.BlockPositionResolver;
import fr.fidorial.command.argument.resolvers.PositionResolver;
import fr.fidorial.command.serializers.MessageComponentSerializer;
import fr.fidorial.entity.player.Player;
import fr.fidorial.entity.player.PlayerAbilities;
import fr.fidorial.item.ItemStack;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.math.Location;
import fr.fidorial.math.Position;
import fr.fidorial.nbt.NbtPath;
import fr.fidorial.registry.RegistryKey;
import fr.fidorial.registry.keys.ItemKeys;
import fr.fidorial.scheduler.RegionTps;
import fr.fidorial.sound.SoundEventDefinition;
import fr.fidorial.world.Chunk;
import fr.fidorial.world.ChunkPos;
import fr.fidorial.world.World;
import fr.fidorial.world.WorldSpec;
import fr.fidorial.world.generation.NoiseTerrains;
import fr.fidorial.world.generation.WorldGenerator;
import net.kyori.adventure.audience.Audience;
import net.kyori.adventure.bossbar.BossBar;
import net.kyori.adventure.inventory.Book;
import net.kyori.adventure.key.Key;
import net.kyori.adventure.resource.ResourcePackCallback;
import net.kyori.adventure.resource.ResourcePackInfo;
import net.kyori.adventure.resource.ResourcePackRequest;
import net.kyori.adventure.sound.Sound;
import net.kyori.adventure.sound.SoundStop;
import net.kyori.adventure.text.BlockNBTComponent;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.event.ClickCallback;
import net.kyori.adventure.text.event.ClickEvent;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;
import net.kyori.adventure.text.minimessage.MiniMessage;
import net.kyori.adventure.translation.GlobalTranslator;

import java.net.URI;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.UnaryOperator;
import java.util.stream.Collectors;

import static com.mojang.brigadier.arguments.BoolArgumentType.bool;
import static com.mojang.brigadier.arguments.FloatArgumentType.floatArg;
import static com.mojang.brigadier.arguments.StringArgumentType.greedyString;
import static fr.fidorial.command.Commands.argument;
import static fr.fidorial.command.Commands.literal;
import static fr.fidorial.command.argument.Arguments.arguments;

public final class ApiTestCommand {
    private static TestPlugin plugin;

    private static final String REQUIRES_PLAYER = "<red>[TestPlugin] This command must run as a player.</red>";

    private final Map<UUID, Map<Key, BossBar>> playerBossBars = new ConcurrentHashMap<>();

    private static final List<String> GENERATOR_NAMES = List.of(
            "swampland", "hills", "overworld", "amplified", "large_biomes"
    );

    public ApiTestCommand(final TestPlugin plugin) {
        ApiTestCommand.plugin = plugin;
    }

    private Map<Key, BossBar> bossBarsOf(final Player player) {
        return playerBossBars.getOrDefault(player.uuid(), Map.of());
    }

    private static final DynamicCommandExceptionType ERROR_BOSSBAR_EXISTS =
            new DynamicCommandExceptionType(
                    id -> MessageComponentSerializer.message().serialize(
                            Component.translatable(
                                    "commands.bossbar.create.failed",
                                    Component.text(id.toString())
                            )
                    )
            );

    private static final DynamicCommandExceptionType ERROR_BOSSBAR_UNKNOWN =
            new DynamicCommandExceptionType(
                    id -> MessageComponentSerializer.message().serialize(
                            Component.translatable(
                                    "commands.bossbar.unknown",
                                    Component.text(id.toString())
                            )
                    )
            );

    public LiteralCommandNode<CommandSource> create() {
        return literal("apitest")
                .then(literal("info").executes(ctx -> info(plugin, ctx)))
                .then(literal("tps").executes(ctx -> tps(plugin, ctx)))
                .then(literal("worlds").executes(ctx -> worlds(plugin, ctx)))
                .then(literal("forceload").executes(ApiTestCommand::forceLoad))
                .then(literal("players").executes(ctx -> players(plugin, ctx)))
                .then(literal("service").executes(ctx -> service(plugin, ctx)))
                .then(literal("schedule").executes(ctx -> schedule(plugin, ctx)))
                .then(literal("openbook").executes(ctx -> openBook(plugin, ctx)))
                .then(literal("perms").executes(ApiTestCommand::perms))
                .then(literal("teleport")
                        .then(argument("position", arguments().position())
                                .executes(ApiTestCommand::tp)))
                .then(literal("tpworld")
                        .executes(ctx -> tpWorld(plugin, ctx, Key.key("overworld")))
                        .then(argument("name", arguments().world())
                                .executes(ctx -> tpWorld(plugin, ctx, ctx.getArgument("name", World.class).key()))))
                .then(literal("createworld")
                        .executes(ctx -> createWorld(ctx, Key.key(UUID.randomUUID().toString()), "overworld"))
                        .then(argument("name", arguments().key())
                                .executes(ctx -> createWorld(ctx, ctx.getArgument("name", Key.class), "overworld"))
                                .then(argument("generator", greedyString())
                                        .suggests((_, builder) -> {
                                            final String remaining = builder.getRemaining().toLowerCase(Locale.ROOT);
                                            for (final String name : GENERATOR_NAMES) {
                                                if (name.startsWith(remaining)) {
                                                    builder.suggest(name);
                                                }
                                            }
                                            return builder.buildFuture();
                                        })
                                        .executes(ctx -> createWorld(
                                                ctx,
                                                ctx.getArgument("name", Key.class),
                                                ctx.getArgument("generator", String.class))))))
                .then(literal("unloadworld")
                        .executes(ctx -> unloadWorld(ctx, Key.key(UUID.randomUUID().toString())))
                        .then(argument("name", arguments().world())
                                .executes(ctx -> unloadWorld(ctx, ctx.getArgument("name", World.class).key()))))
                .then(literal("sound")
                        .executes(ApiTestCommand::soundDemo)
                        .then(argument("key", arguments().resource(RegistryKey.SOUND_EVENT))
                                .executes(ApiTestCommand::soundDefault)
                                .then(argument("volume", floatArg())
                                        .executes(ApiTestCommand::soundVolume)
                                        .then(argument("pitch", floatArg())
                                                .executes(ApiTestCommand::soundPitch)))))
                .then(literal("stopsound")
                        .executes(ApiTestCommand::stopAllSound)
                        .then(argument("key", arguments().key()).executes(ApiTestCommand::stopSound)))
                .then(literal("callback")
                        .executes(ApiTestCommand::clickCallback))
                .then(literal("baguette")
                        .then(argument("type", BaguetteArgument.baguette())
                                .executes(ApiTestCommand::baguette)))
                .then(literal("itemhover").executes(ApiTestCommand::itemHover))
                .then(literal("playerhead").executes(ApiTestCommand::playerHead))
                .then(literal("resourcepack")
                        .executes(ApiTestCommand::resourcePackBroadcast))
                .then(literal("tablist")
                        .then(literal("broadcast").executes(ApiTestCommand::tabListBroadcast)))
                // TODO: should be replaced by server-side /data command
                .then(literal("nbt")
                        .then(literal("entity")
                                .executes(ApiTestCommand::nbtEntitySelf)
                                .then(argument("path", arguments().nbtPath())
                                        .executes(ApiTestCommand::nbtEntityPath)))
                        .then(literal("block")
                                .then(argument("pos", arguments().blockPosition())
                                        .executes(ApiTestCommand::nbtBlockAtPos)
                                        .then(argument("path", arguments().nbtPath())
                                                .executes(ApiTestCommand::nbtBlockAtPosWithPath))))
                        .then(literal("storage")
                                .executes(ApiTestCommand::nbtStorage))
                )
                .then(literal("bossbar")
                        .then(literal("show")
                                .then(argument("name", arguments().key())
                                        .executes(this::bossBarShow)
                                        .then(argument("progress", floatArg(0f, 1f))
                                                .executes(this::bossBarShowWithProgress)
                                                .then(argument("color", arguments().bossBarColor())
                                                        .then(argument("overlay", arguments().bossBarOverlay())
                                                                .then(argument("flag", arguments().bossBarFlag())
                                                                        .executes(this::bossBarShowCustom)))))))
                        .then(literal("hide")
                                .requires(source -> source.executor() instanceof final Player player
                                        && !bossBarsOf(player).isEmpty())
                                .then(argument("name", arguments().key())
                                        .suggests((ctx, builder) -> {
                                            if (ctx.getSource().executor() instanceof final Player player) {
                                                bossBarsOf(player).keySet().forEach(key ->
                                                        builder.suggest(key.asString())
                                                );
                                            }
                                            return builder.buildFuture();
                                        })
                                        .executes(this::bossBarHide)))
                )
                .then(literal("reenter_configuration")
                        .executes(ApiTestCommand::reenterConfigurationPhase))
                .then(literal("defaultworld")
                        .then(literal("get")
                                .executes(ApiTestCommand::getDefaultWorld))
                        .then(literal("set")
                                .then(argument("world", arguments().world())
                                        .executes(ApiTestCommand::setDefaultWorld))))
                .then(literal("abilities")
                        .executes(ApiTestCommand::abilitiesShow)
                        .then(literal("may_fly")
                                .then(argument("value", bool())
                                        .executes(ctx -> updateAbilities(ctx, abilities ->
                                                abilities.withFlightAllowed(ctx.getArgument("value", Boolean.class))))))
                        .then(literal("flying")
                                .then(argument("value", bool())
                                        .executes(ctx -> updateAbilities(ctx, abilities ->
                                                abilities.withFlying(ctx.getArgument("value", Boolean.class))))))
                        .then(literal("fly_speed")
                                .then(argument("speed", floatArg(0f, 1f))
                                        .executes(ctx -> updateAbilities(ctx, abilities ->
                                                abilities.withFlySpeed(ctx.getArgument("speed", Float.class))))))
                        .then(literal("walk_speed")
                                .then(argument("speed", floatArg(0f, 1f))
                                        .executes(ctx -> updateAbilities(ctx, abilities ->
                                                abilities.withWalkSpeed(ctx.getArgument("speed", Float.class))))))
                        .then(literal("reset")
                                .executes(ctx -> updateAbilities(ctx, _ -> PlayerAbilities.DEFAULT))))
                .then(literal("translations")
                        .then(literal("unregister")
                                .executes(ctx -> {
                                    GlobalTranslator.translator().removeSource(plugin.server().translationSource());
                                    plugin.msg(ctx.getSource(), "<red>All built-in translations have been unregistered!");
                                    return Command.SINGLE_SUCCESS;
                                }))
                        .then(literal("register")
                                .executes(ctx -> {
                                    GlobalTranslator.translator().addSource(plugin.server().translationSource());
                                    plugin.msg(ctx.getSource(), "<green>All built-in translations have been re-registered!");
                                    return Command.SINGLE_SUCCESS;
                                }))
                )
                .build();
    }

    private static int reenterConfigurationPhase(final CommandContext<CommandSource> ctx) {
        final Server server = plugin.server();
        server.sendMessage(Component.text("[TestPlugin] Resending all players to the CONFIGURATION phase..."));

        final List<CompletableFuture<Boolean>> switches = server.players().online().stream()
                .map(player -> player.enterConfigurationPhase().exceptionally(_ -> false))
                .toList();

        CompletableFuture.allOf(switches.toArray(CompletableFuture[]::new)).thenRun(() -> {
            final long resent = switches.stream().filter(CompletableFuture::join).count();
            server.sendMessage(Component.text("[TestPlugin] Resent ")
                    .append(Component.text(resent).decorate(TextDecoration.BOLD))
                    .append(Component.text(" player(s)."))
                    .color(NamedTextColor.GREEN));
        });
        return Command.SINGLE_SUCCESS;
    }

    private static int tabListBroadcast(final CommandContext<CommandSource> ctx) {
        final CommandSource source = ctx.getSource();

        final Component header = MiniMessage.miniMessage().deserialize(
                "<gradient:aqua:blue><bold>Fidorial</bold></gradient> <gray>| Test Plugin</gray>");
        final Component footer = Component.text(
                "Online: " + plugin.server().players().count(), NamedTextColor.DARK_GRAY);

        plugin.server().sendPlayerListHeaderAndFooter(header, footer);

        plugin.msg(source, "[TestPlugin] Broadcasted tab list header/footer to "
                + plugin.server().players().count() + " player(s).");

        return Command.SINGLE_SUCCESS;
    }

    private static int nbtEntitySelf(final CommandContext<CommandSource> ctx) {
        return nbtEntity(ctx, "");
    }

    private static int nbtEntityPath(final CommandContext<CommandSource> ctx) {
        return nbtEntity(ctx, ctx.getArgument("path", NbtPath.class).asString());
    }

    private static int nbtEntity(final CommandContext<CommandSource> ctx, final String path) {
        final CommandSource source = ctx.getSource();
        if (!(source.executor() instanceof final Player player)) {
            plugin.msg(source, REQUIRES_PLAYER);
            return 0;
        }

        final Component nbtComponent = Component.entityNBT()
                .selector("@s")
                .nbtPath(path)
                .interpret(true)
                .build();

        player.sendMessage(nbtComponent);
        return Command.SINGLE_SUCCESS;
    }

    private static int nbtBlockAtPos(final CommandContext<CommandSource> ctx) throws CommandSyntaxException {
        return nbtBlock(ctx, "");
    }

    private static int nbtBlockAtPosWithPath(final CommandContext<CommandSource> ctx) throws CommandSyntaxException {
        return nbtBlock(ctx, ctx.getArgument("path", NbtPath.class).asString());
    }

    private static int nbtBlock(final CommandContext<CommandSource> ctx, final String path) throws CommandSyntaxException {
        final CommandSource source = ctx.getSource();
        if (!(source.executor() instanceof final Player player)) {
            plugin.msg(source, REQUIRES_PLAYER);
            return 0;
        }

        final BlockPosition pos = BlockPositionResolver.blockPosition(ctx, "pos");

        final BlockNBTComponent nbtComponent = Component.blockNBT()
                .absoluteWorldPos(pos.blockX(), pos.blockY(), pos.blockZ())
                .nbtPath(path)
                .interpret(true)
                .build();

        player.sendMessage(nbtComponent);
        return Command.SINGLE_SUCCESS;
    }

    private static int nbtStorage(final CommandContext<CommandSource> ctx) {
        final CommandSource source = ctx.getSource();

        final Component nbtComponent = Component.storageNBT()
                .storage(Key.key("fidorial", "test"))
                .nbtPath("")
                .interpret(true)
                .build();

        source.sendMessage(nbtComponent);
        return Command.SINGLE_SUCCESS;
    }

    private static int soundDefault(final CommandContext<CommandSource> ctx) {
        return playSound(ctx, 1.0f, 1.0f);
    }

    private static int soundVolume(final CommandContext<CommandSource> ctx) {
        final Float volume = ctx.getArgument("volume", Float.class);

        return playSound(ctx, volume, 1.0f);
    }

    private static int soundPitch(final CommandContext<CommandSource> ctx) {
        final Float volume = ctx.getArgument("volume", Float.class);
        final Float pitch = ctx.getArgument("pitch", Float.class);

        return playSound(ctx, volume, pitch);
    }

    private static int playSound(final CommandContext<CommandSource> ctx, final float volume, final float pitch) {
        final CommandSource source = ctx.getSource();

        if (!(source.executor() instanceof final Player player)) {
            plugin.msg(source, REQUIRES_PLAYER);
            return Command.SINGLE_SUCCESS;
        }

        final SoundEventDefinition sound = ctx.getArgument("key", SoundEventDefinition.class);
        final Key soundKey = sound.key();

        player.playSound(Sound.sound(soundKey, Sound.Source.MASTER, volume, pitch));

        plugin.msg(source, "[TestPlugin] Played sound " + soundKey + " (volume=" + volume + ", pitch=" + pitch + ")");

        return Command.SINGLE_SUCCESS;
    }

    private static int soundDemo(final CommandContext<CommandSource> ctx) {
        final CommandSource source = ctx.getSource();

        if (!(source.executor() instanceof final Player player)) {
            plugin.msg(source, REQUIRES_PLAYER);
            return Command.SINGLE_SUCCESS;
        }

        player.playSound(Sound.sound(Key.key("entity.player.levelup"), Sound.Source.PLAYER, 1.0f, 1.0f));

        player.playSound(
                Sound.sound(Key.key("entity.experience_orb.pickup"), Sound.Source.MASTER, 0.8f, 1.4f),
                Sound.Emitter.self());

        player.playSound(
                Sound.sound(Key.key("block.bell.use"), Sound.Source.BLOCK, 1.0f, 0.8f), 0.0, 64.0, 0.0);

        plugin.msg(source, "[TestPlugin] Sound demo executed.");

        return Command.SINGLE_SUCCESS;
    }

    private static int stopSound(final CommandContext<CommandSource> ctx) {
        final CommandSource source = ctx.getSource();

        if (!(source.executor() instanceof final Player player)) {
            plugin.msg(source, REQUIRES_PLAYER);
            return Command.SINGLE_SUCCESS;
        }

        final Key key = ctx.getArgument("key", Key.class);

        player.stopSound(SoundStop.named(key));

        plugin.msg(source, "[TestPlugin] Stopped sound " + key);

        return Command.SINGLE_SUCCESS;
    }

    private static int stopAllSound(final CommandContext<CommandSource> ctx) {
        final CommandSource source = ctx.getSource();

        if (!(source.executor() instanceof final Player player)) {
            plugin.msg(source, REQUIRES_PLAYER);
            return Command.SINGLE_SUCCESS;
        }

        player.stopSound(SoundStop.all());

        plugin.msg(source, "[TestPlugin] Stopped all sounds.");

        return Command.SINGLE_SUCCESS;
    }

    private static int info(final TestPlugin plugin, final CommandContext<CommandSource> ctx) {
        final CommandSource source = ctx.getSource();

        plugin.msg(
                source,
                "[TestPlugin] MC " + plugin.server().buildSpecification().minecraftVersion().name()
                        + " | protocol " + plugin.server().buildSpecification().protocolVersion()
                        + " | running=" + plugin.server().isRunning()
                        + " | plugins=" + plugin.server().plugins().loaded().size()
                        + " | events=" + plugin.eventCount());

        return Command.SINGLE_SUCCESS;
    }

    private static int tps(final TestPlugin plugin, final CommandContext<CommandSource> ctx) {
        final CommandSource source = ctx.getSource();

        final List<? extends RegionTps> snapshots = plugin.server().scheduler().tpsSnapshots();

        if (snapshots.isEmpty()) {
            plugin.msg(source, "[TestPlugin] No active region.");
            return Command.SINGLE_SUCCESS;
        }

        for (final RegionTps tps : snapshots) {
            plugin.msg(
                    source,
                    String.format(
                            Locale.ROOT,
                            "[TestPlugin] %s section(%d,%d) tps=%.1f mspt=%.2f queued=%d",
                            tps.world(),
                            tps.sectionX(),
                            tps.sectionZ(),
                            tps.tps(),
                            tps.msptAvg(),
                            tps.queuedTasks()));
        }

        return Command.SINGLE_SUCCESS;
    }

    private static int worlds(final TestPlugin plugin, final CommandContext<CommandSource> ctx) {
        final CommandSource source = ctx.getSource();

        final String worlds =
                plugin.server().worlds().all().stream().map(w -> w.key().toString()).collect(Collectors.joining(", "));

        plugin.msg(source, "[TestPlugin] " + plugin.server().worlds().all().size() + " world(s): " + worlds);

        return Command.SINGLE_SUCCESS;
    }

    private static int forceLoad(final CommandContext<CommandSource> ctx) {
        final CommandSource source = ctx.getSource();
        if (!(source.executor() instanceof final Player player)) {
            plugin.msg(source, REQUIRES_PLAYER);
            return Command.SINGLE_SUCCESS;
        }

        final World world = player.world();
        final ChunkPos pos = player.chunk();
        final boolean forced = world.isChunkForceLoaded(pos);
        final boolean chunkForced = world.chunkIfLoaded(pos.x(), pos.z())
                .map(Chunk::isForceLoaded)
                .orElse(false);

        plugin.msg(source, "[TestPlugin] Chunk " + pos.x() + ", " + pos.z()
                + " force-loaded: " + forced
                + " (Chunk#isForceLoaded: " + chunkForced + ") | "
                + world.forceLoadedChunks().size() + " force-loaded chunk(s) in " + world.key().asString());
        return Command.SINGLE_SUCCESS;
    }

    private static int tp(final CommandContext<CommandSource> ctx) throws CommandSyntaxException {
        final CommandSource source = ctx.getSource();
        if (!(source.executor() instanceof final Player player)) {
            plugin.msg(source, REQUIRES_PLAYER);
            return Command.SINGLE_SUCCESS;
        }

        final Position position = PositionResolver.position(ctx, "position");
        player.teleport(position.x(), position.y(), position.z()).whenComplete((ok, _) ->
                plugin.msg(source, "[TestPlugin] Teleporting " + (ok ? "OK" : "refused") + " to " + position.x() + ", " + position.y() + ", " + position.z()));
        return Command.SINGLE_SUCCESS;
    }

    private static int tpWorld(
            final TestPlugin plugin, final CommandContext<CommandSource> ctx, final Key key) {
        final CommandSource source = ctx.getSource();
        if (!(source.executor() instanceof final Player player)) {
            plugin.msg(source, REQUIRES_PLAYER);
            return Command.SINGLE_SUCCESS;
        }

        final Collection<? extends World> worlds = plugin.server().worlds().all();
        final World target = plugin.server().worlds().get(key).orElse(null);
        if (target == null) {
            plugin.msg(source, "[TestPlugin] World " + key + " does not exist.");
            plugin.msg(source, "Loaded worlds: ");

            for (final World world : worlds) {
                plugin.msg(source, world.key().asString());
            }

            return Command.SINGLE_SUCCESS;
        }

        final Location destination = Location.of(target, 8.5, 100.0, 8.5, 0f, 0f);
        player.teleport(destination).whenComplete((ok, _) ->
                plugin.msg(source, "[TestPlugin] Cross-world teleport " + (ok ? "OK" : "refused") + " to " + key));
        return Command.SINGLE_SUCCESS;
    }

    private static int players(final TestPlugin plugin, final CommandContext<CommandSource> ctx) {
        final CommandSource source = ctx.getSource();

        final var players = plugin.server().players().online();

        plugin.msg(
                source,
                "[TestPlugin] "
                        + players.size()
                        + " player(s): "
                        + players.stream().map(Player::name).collect(Collectors.joining(", ")));

        return Command.SINGLE_SUCCESS;
    }

    private static int service(final TestPlugin plugin, final CommandContext<CommandSource> ctx) {
        final CommandSource source = ctx.getSource();

        final var service = plugin.server().services().find(CounterService.class);

        if (service.isEmpty()) {
            plugin.msg(source, "<red>CounterService is not registered.</red>");
            return Command.SINGLE_SUCCESS;
        }

        plugin.msg(source, "[TestPlugin] counter = " + service.get().increment());

        return Command.SINGLE_SUCCESS;
    }

    private static int schedule(final TestPlugin plugin, final CommandContext<CommandSource> ctx) {
        final CommandSource source = ctx.getSource();

        final World world = plugin.server().worlds().all().stream().findFirst().orElse(null);

        if (world == null) {
            plugin.msg(source, "[TestPlugin] No world is loaded.");
            return Command.SINGLE_SUCCESS;
        }

        plugin.server()
                .scheduler()
                .executeDelayed(
                        world.key(), new ChunkPos(0, 0), () -> plugin.msg(source, "[TestPlugin] Scheduler OK"), 40L);

        return Command.SINGLE_SUCCESS;
    }

    private static int openBook(final TestPlugin plugin, final CommandContext<CommandSource> ctx) {
        final CommandSource source = ctx.getSource();
        if (source.executor() instanceof final Player player) {
            plugin.msg(source, "[TestPlugin] Opening Book at " + player.name());
            final Book book = Book.builder()
                    .author(Component.text("API TEST"))
                    .title(Component.text("Test API Test"))
                    .addPage(Component.text("Test API PAGE 1"))
                    .addPage(Component.text("Test API PAGE 2"))
                    .pages(Component.text("Test API PAGE 3"))
                    .build();
            player.openBook(book);
            return Command.SINGLE_SUCCESS;
        }
        return 0;
    }

    private static int perms(final CommandContext<CommandSource> ctx) {
        final CommandSource source = ctx.getSource();

        plugin.msg(
                source,
                source.sender().name()
                        + " | console=" + source.sender().name().equals("Console")
                        + " | testplugin.use=" + source.sender().hasPermission("testplugin.use")
                        + " | testplugin.admin=" + source.sender().hasPermission("testplugin.admin"));

        return Command.SINGLE_SUCCESS;
    }

    private static WorldGenerator resolveGenerator(final String name, final long seed) {
        return switch (name.toLowerCase(Locale.ROOT)) {
            case "swampland" -> new SwamplandGenerator(seed, 68, 5, 62, 110);
            case "hills" -> new HillsGenerator(seed, 64, 24, 60);
            case "overworld", "amplified", "large_biomes" -> plugin.server().services().find(NoiseTerrains.class)
                    .orElseThrow(() -> new IllegalStateException("No noise terrain service"))
                    .generator(Key.key(name.toLowerCase(Locale.ROOT)), Key.key("overworld"));
            default -> throw new IllegalArgumentException("Unknown generator: " + name);
        };
    }

    private static int createWorld(
            final CommandContext<CommandSource> ctx, final Key key, final String generatorName) {
        final CommandSource source = ctx.getSource();

        if (plugin.server().worlds().get(key).isPresent()) {
            plugin.msg(source, "[TestPlugin] The world " + key + " already exists (idempotence test OK).");
            return Command.SINGLE_SUCCESS;
        }

        final long seed = 20260716L;
        final WorldGenerator generator = resolveGenerator(generatorName, seed);
        final WorldSpec spec = WorldSpec.builder(key)
                .seed(seed)
                .generator(generator)
                .build();

        final World world = plugin.server().worlds().create(spec);

        plugin.msg(
                source,
                "[TestPlugin] World created: " + world.key()
                        + " | minY=" + world.minY()
                        + " | height=" + world.height()
                        + " | type=" + world.dimensionType().key()
                        + " | total=" + plugin.server().worlds().all().size());

        return Command.SINGLE_SUCCESS;
    }

    private static int unloadWorld(
            final CommandContext<CommandSource> ctx, final Key key) {
        final CommandSource source = ctx.getSource();

        plugin.server().worlds().unload(key, true).whenComplete((unloaded, error) -> {
            if (error != null) {
                plugin.msg(source, "<red>[TestPlugin] Unloading " + key + " failed: " + error.getMessage() + "</red>");
            } else if (unloaded) {
                plugin.msg(
                        source,
                        "[TestPlugin] World unloaded: " + key
                                + " | total=" + plugin.server().worlds().all().size());
            } else {
                plugin.msg(
                        source,
                        "[TestPlugin] Unload refused for " + key
                                + " (unknown world, last loaded world, already unloading, or players in it).");
            }
        });

        return Command.SINGLE_SUCCESS;
    }

    private static int clickCallback(final CommandContext<CommandSource> ctx) {
        final ClickCallback<Player> narrow = clicker -> {
            clicker.sendMessage(Component.text("Callback fired for " + clicker.name(), NamedTextColor.YELLOW));
            plugin.logger.info("Click callback consumed by {}", clicker.name());
        };

        final ClickCallback<Audience> callback = ClickCallback.widen(narrow, Player.class);
        final ClickCallback.Options options = ClickCallback.Options.builder()
                .uses(ClickCallback.UNLIMITED_USES)
                .lifetime(ClickCallback.DEFAULT_LIFETIME)
                .build();

        final Component callbackComponent = Component.text("[Click me!]", NamedTextColor.GREEN).clickEvent(ClickEvent.callback(callback, options));
        ctx.getSource().sendMessage(callbackComponent);
        return Command.SINGLE_SUCCESS;
    }

    private static int itemHover(final CommandContext<CommandSource> ctx) {
        final CommandSource source = ctx.getSource();

        final ItemStack diamond = ItemStack.of(ItemKeys.DIAMOND, 64);

        final Component item = Component.translatable(diamond)
                .color(NamedTextColor.AQUA)
                .hoverEvent(diamond);

        source.sendMessage(Component.text("[TestPlugin] Hover me: ").append(item));

        plugin.msg(source, "[TestPlugin] Translation key = " + diamond.translationKey());
        source.sendMessage(Component.text("[TestPlugin] Rendered key = ").append(Component.translatable(diamond.translationKey())));

        return Command.SINGLE_SUCCESS;
    }

    private static int playerHead(final CommandContext<CommandSource> ctx) {
        final CommandSource source = ctx.getSource();

        if (!(source.executor() instanceof final Player player)) {
            plugin.msg(source, REQUIRES_PLAYER);
            return Command.SINGLE_SUCCESS;
        }

        final Component head = Component.object(player);

        source.sendMessage(Component.text("[TestPlugin] Head of " + player.name() + ": ").append(head));

        return Command.SINGLE_SUCCESS;
    }

    private static int resourcePackBroadcast(final CommandContext<CommandSource> ctx) {
        final CommandSource source = ctx.getSource();
        final var server = source.server();

        final ResourcePackInfo pack = ResourcePackInfo.resourcePackInfo(
                UUID.fromString("2e26aec4-e14c-4947-bdc1-99c391d6d257"),
                URI.create("https://download.mc-packs.net/pack/e7d205a0f0c8bef05cdd540e08b0437fbdb973d2.zip"),
                "e7d205a0f0c8bef05cdd540e08b0437fbdb973d2");

        final ResourcePackRequest request = ResourcePackRequest.resourcePackRequest()
                .packs(pack)
                .required(false)
                .prompt(MiniMessage.miniMessage().deserialize(
                        "<gradient:blue:white:red>[TestPlugin] Try the best custom resource pack!</gradient>"))
                .callback(ResourcePackCallback.onTerminal(
                        (id, audience) -> audience.sendMessage(Component.text("Pack loaded, thanks!", NamedTextColor.GREEN)),
                        (id, audience) -> audience.sendMessage(Component.text("Pack failed or declined.", NamedTextColor.RED))))
                .build();

        server.sendResourcePacks(request);

        plugin.msg(source, "[TestPlugin] Resource pack request sent to " + server.players().count() + " player(s).");

        return Command.SINGLE_SUCCESS;
    }

    private int bossBarShow(final CommandContext<CommandSource> ctx) throws CommandSyntaxException {
        return createBossBar(ctx, ctx.getArgument("name", Key.class), 1.0f);
    }

    private int bossBarShowCustom(final CommandContext<CommandSource> ctx) throws CommandSyntaxException {
        return createBossBar(
                ctx,
                ctx.getArgument("name", Key.class),
                ctx.getArgument("progress", Float.class),
                ctx.getArgument("color", BossBar.Color.class),
                ctx.getArgument("overlay", BossBar.Overlay.class),
                Set.of(ctx.getArgument("flag", BossBar.Flag.class))
        );
    }

    private int bossBarShowWithProgress(final CommandContext<CommandSource> ctx) throws CommandSyntaxException {
        return createBossBar(ctx, ctx.getArgument("name", Key.class), ctx.getArgument("progress", Float.class));
    }

    private int createBossBar(final CommandContext<CommandSource> ctx, final Key name, final float progress) throws CommandSyntaxException {
        return createBossBar(
                ctx,
                name,
                progress,
                BossBar.Color.RED,
                BossBar.Overlay.PROGRESS,
                Set.of(BossBar.Flag.DARKEN_SCREEN)
        );
    }

    private int createBossBar(
            final CommandContext<CommandSource> ctx,
            final Key name,
            final float progress,
            final BossBar.Color color,
            final BossBar.Overlay overlay,
            final Set<BossBar.Flag> flags
    ) throws CommandSyntaxException {
        final CommandSource source = ctx.getSource();

        if (!(source.executor() instanceof final Player player)) {
            plugin.msg(source, REQUIRES_PLAYER);
            return Command.SINGLE_SUCCESS;
        }

        final Map<Key, BossBar> bars = playerBossBars.computeIfAbsent(
                player.uuid(),
                _ -> new ConcurrentHashMap<>()
        );

        if (bars.containsKey(name)) {
            throw ERROR_BOSSBAR_EXISTS.create(name);
        }

        final BossBar bar = BossBar.bossBar(
                Component.text("Test Boss Bar", NamedTextColor.RED),
                Math.clamp(progress, 0.0f, 1.0f),
                color,
                overlay,
                flags
        );

        bars.put(name, bar);
        player.showBossBar(bar);
        player.refreshCommands();

        source.sendMessage(
                Component.translatable(
                        "commands.bossbar.create.success",
                        Component.text(name.toString())
                )
        );

        return Command.SINGLE_SUCCESS;
    }

    private int bossBarHide(final CommandContext<CommandSource> ctx) throws CommandSyntaxException {
        final CommandSource source = ctx.getSource();

        if (!(source.executor() instanceof final Player player)) {
            plugin.msg(source, REQUIRES_PLAYER);
            return Command.SINGLE_SUCCESS;
        }

        final Key key = ctx.getArgument("name", Key.class);

        final Map<Key, BossBar> bars = playerBossBars.get(player.uuid());
        final BossBar bar = bars == null ? null : bars.remove(key);

        if (bar == null) {
            throw ERROR_BOSSBAR_UNKNOWN.create(key);
        }

        player.hideBossBar(bar);
        player.refreshCommands();

        source.sendMessage(
                Component.translatable(
                        "commands.bossbar.hide.success",
                        Component.text(key.toString())
                )
        );

        return Command.SINGLE_SUCCESS;
    }

    private static int baguette(final CommandContext<CommandSource> ctx) {
        final CommandSource source = ctx.getSource();
        final BaguetteArgument.Baguette baguette = ctx.getArgument("type", BaguetteArgument.Baguette.class);

        plugin.msg(source, "[TestPlugin] You chose: " + baguette.name().toLowerCase(Locale.ROOT));

        return Command.SINGLE_SUCCESS;
    }

    private static int getDefaultWorld(final CommandContext<CommandSource> ctx) {
        final CommandSource source = ctx.getSource();

        plugin.server().worlds().defaultWorld().ifPresentOrElse(
                key -> plugin.msg(source, "[TestPlugin] Configured default world: " + key.asString()),
                () -> plugin.msg(source, "[TestPlugin] No default world is configured."));

        return Command.SINGLE_SUCCESS;
    }

    private static int setDefaultWorld(final CommandContext<CommandSource> ctx) {
        final CommandSource source = ctx.getSource();
        final World world = ctx.getArgument("world", World.class);

        plugin.server().worlds().defaultWorld(world.key());

        plugin.msg(source, "[TestPlugin] Default world set to " + world.key().asString());
        return Command.SINGLE_SUCCESS;
    }

    private static int abilitiesShow(final CommandContext<CommandSource> ctx) {
        final CommandSource source = ctx.getSource();
        if (!(source.executor() instanceof final Player player)) {
            plugin.msg(source, REQUIRES_PLAYER);
            return Command.SINGLE_SUCCESS;
        }
        printAbilities(source, player.abilities());
        return Command.SINGLE_SUCCESS;
    }

    private static int updateAbilities(final CommandContext<CommandSource> ctx, final UnaryOperator<PlayerAbilities> change) {
        final CommandSource source = ctx.getSource();
        if (!(source.executor() instanceof final Player player)) {
            plugin.msg(source, REQUIRES_PLAYER);
            return Command.SINGLE_SUCCESS;
        }

        final PlayerAbilities requested = change.apply(player.abilities());
        player.setAbilities(requested).whenComplete((applied, error) -> {
            if (error != null) {
                plugin.msg(source, "<red>[TestPlugin] Changing abilities failed: " + error.getMessage() + "</red>");
            } else if (!applied) {
                plugin.msg(source, "<red>[TestPlugin] Abilities not applied: the player left.</red>");
            } else {
                printAbilities(source, player.abilities());
            }
        });
        return Command.SINGLE_SUCCESS;
    }

    private static void printAbilities(final CommandSource source, final PlayerAbilities abilities) {
        plugin.msg(source, "[TestPlugin] may_fly=" + abilities.flightAllowed()
                + " | flying=" + abilities.flying()
                + " | fly_speed=" + abilities.flySpeed()
                + " | walk_speed=" + abilities.walkSpeed());
    }
}
