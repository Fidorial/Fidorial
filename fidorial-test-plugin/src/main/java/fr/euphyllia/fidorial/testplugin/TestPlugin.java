package fr.euphyllia.fidorial.testplugin;

import fr.euphyllia.fidorial.testplugin.command.ApiTestCommand;
import fr.euphyllia.fidorial.testplugin.command.BiomeCommand;
import fr.euphyllia.fidorial.testplugin.command.CookieTestCommand;
import fr.euphyllia.fidorial.testplugin.command.CustomMobCommand;
import fr.euphyllia.fidorial.testplugin.command.DialogCommand;
import fr.euphyllia.fidorial.testplugin.command.EffectTestCommand;
import fr.euphyllia.fidorial.testplugin.command.ItemCommand;
import fr.euphyllia.fidorial.testplugin.command.MessagingTestCommand;
import fr.euphyllia.fidorial.testplugin.command.PregenCommand;
import fr.euphyllia.fidorial.testplugin.command.TransferTestCommand;
import fr.euphyllia.fidorial.testplugin.command.WorldgenCommand;
import fr.euphyllia.fidorial.testplugin.dialog.TestDialogs;
import fr.euphyllia.fidorial.testplugin.effect.TestEffects;
import fr.euphyllia.fidorial.testplugin.enchantment.TestEnchantments;
import fr.euphyllia.fidorial.testplugin.farming.TestFarming;
import fr.euphyllia.fidorial.testplugin.listener.TestListener;
import fr.euphyllia.fidorial.testplugin.mob.BullMobs;
import fr.euphyllia.fidorial.testplugin.mob.CompanionMobs;
import fr.euphyllia.fidorial.testplugin.portal.TestPortals;
import fr.euphyllia.fidorial.testplugin.pregen.PregenTask;
import fr.euphyllia.fidorial.testplugin.recipe.TestRecipes;
import fr.euphyllia.fidorial.testplugin.terrain.TestBiomes;
import fr.euphyllia.fidorial.testplugin.terrain.TestChatTypes;
import fr.euphyllia.fidorial.testplugin.terrain.TestDimensionTypes;
import fr.euphyllia.fidorial.testplugin.transfer.TransferTickets;
import fr.fidorial.Server;
import fr.fidorial.command.CommandRegistry;
import fr.fidorial.command.CommandSender;
import fr.fidorial.entity.player.Player;
import fr.fidorial.entity.variant.ChickenSoundVariantDefinition;
import fr.fidorial.entity.variant.CowSoundVariantDefinition;
import fr.fidorial.event.EventPriority;
import fr.fidorial.event.block.BlockBreakEvent;
import fr.fidorial.event.block.BlockPlaceEvent;
import fr.fidorial.event.player.PlayerChatEvent;
import fr.fidorial.event.player.PlayerDialogActionEvent;
import fr.fidorial.event.player.PlayerJoinEvent;
import fr.fidorial.event.player.PlayerLoginAttemptEvent;
import fr.fidorial.event.player.PlayerQuitEvent;
import fr.fidorial.event.player.PlayerSignedChatEvent;
import fr.fidorial.event.server.GameRuleChangeEvent;
import fr.fidorial.event.server.ServerStartedEvent;
import fr.fidorial.event.server.ServerStatusRequestEvent;
import fr.fidorial.event.server.ServerStoppingEvent;
import fr.fidorial.plugin.Plugin;
import fr.fidorial.plugin.PluginContext;
import fr.fidorial.registry.RegistryKey;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.registry.keys.GameRuleKeys;
import fr.fidorial.registry.keys.SoundEventKeys;
import fr.fidorial.service.ServicePriority;
import fr.fidorial.status.ServerStatus;
import net.kyori.adventure.audience.Audience;
import net.kyori.adventure.chat.SignedMessage;
import net.kyori.adventure.key.Key;
import net.kyori.adventure.resource.ResourcePackInfo;
import net.kyori.adventure.resource.ResourcePackRequest;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.event.ClickEvent;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;
import net.kyori.adventure.text.logger.slf4j.ComponentLogger;
import net.kyori.adventure.text.minimessage.MiniMessage;
import net.kyori.adventure.text.serializer.plain.PlainTextComponentSerializer;
import org.jspecify.annotations.Nullable;

import java.net.URI;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public final class TestPlugin implements Plugin {

    /**
     * The system property giving where the resource pack drawing the portals of the plugin is
     * hosted, once built by {@code ./gradlew :fidorial-test-plugin:resourcePack}: pushed to the
     * players joining with the other pack when set.
     */
    public static final String PORTAL_PACK_PROPERTY = "fidorial.test.resource-pack";

    private static final MiniMessage MM = MiniMessage.miniMessage();
    private static final PlainTextComponentSerializer PLAIN = PlainTextComponentSerializer.plainText();

    private final AtomicLong eventCount = new AtomicLong();
    private final TransferTickets transferTickets = TransferTickets.fromSystemProperty();
    public @Nullable ComponentLogger logger;
    public @Nullable Server server;
    private @Nullable PluginContext context;
    private volatile @Nullable PregenTask task;
    private volatile @Nullable ResourcePackRequest resourcePackRequest;
    private boolean forceDisablePlugin = Boolean.getBoolean("testplugin.forceDisable");

    public PregenTask getTask() {
        return task;
    }

    public void setTask(final PregenTask task) {
        this.task = task;
    }

    public Server server() {
        return server;
    }

    public long eventCount() {
        return eventCount.get();
    }

    public TransferTickets transferTickets() {
        return transferTickets;
    }

    @Override
    public void onLoad(final PluginContext context) {
        this.context = context;
        this.logger = context.logger();
        this.server = context.server();

        TestBiomes.registerAll(context.server().registries().writable(RegistryKey.BIOME), this, context.logger());

        TestDialogs.registerAll(context.server().registries().writable(RegistryKey.DIALOG), this, context.logger());

        TestDimensionTypes.registerAll(context.server().registries().writable(RegistryKey.DIMENSION_TYPE), this, context.logger());

        TestChatTypes.registerAll(context.server().registries().writable(RegistryKey.CHAT_TYPE), this, context.logger());

//        BullMobs.attachToCows(context.server().registries().mobs(), this, context.logger());
        BullMobs.registerBull(context.server().registries().mobs(), this, context.logger());
        CompanionMobs.register(context.server().registries().mobs(), this, context.logger());
        TestEffects.registerAll(context.server().registries().effects(), this, context.logger());
        TestEnchantments.registerAll(context.server().registries(), this, context.logger());

        registerCustomSounds();

        logger.info(
                "[TestPlugin] onLoad OK - id={} version={} dataFolder={}",
                context.meta().id(),
                context.meta().version(),
                context.dataFolder());
    }

    @Override
    public void onEnable() {
        if (forceDisablePlugin) {
            throw new IllegalStateException("[TestPlugin] Plugin has been disabled.");
        }
        logger.info("[TestPlugin] onEnable - Starting API tests");

        registerServices();
        registerEvents();
        registerCommands();
        TestRecipes.register(server.registries().recipes(), this, logger);
        TestFarming.register(server.registries().farming(), context.events(), this, logger);
        TestPortals.register(server.registries().portals(), context, this, logger);
        TestPluginTranslations.register(context);
        createResourcePack();

        logger.info("[TestPlugin] Ready. Type /apitest to launch the interactive tests.");
    }

    @Override
    public void onDisable() {
        logger.info("[TestPlugin] onDisable - {} event(s) observed during the session", eventCount.get());
        if (task != null && task.isRunning()) {
            task.cancel();
        }
        server.commands().unregisterNamespace(context.meta());
        TestBiomes.unregisterAll(server.registries().writable(RegistryKey.BIOME));
        TestDialogs.unregisterAll(server.registries().writable(RegistryKey.DIALOG), this);
        TestDimensionTypes.unregisterAll(server.registries().writable(RegistryKey.DIMENSION_TYPE));
        TestChatTypes.unregisterAll(server.registries().writable(RegistryKey.CHAT_TYPE));
        BullMobs.unregisterAll(server.registries().mobs(), this);
        server.registries().mobs().unregisterAll(this);
        TestEffects.unregisterAll(server.registries().effects(), this);
        TestEnchantments.unregisterAll(server.registries(), this);
        TestRecipes.unregisterAll(server.registries().recipes(), this);
        TestFarming.unregisterAll(server.registries().farming(), this);
        TestPortals.unregisterAll(server.registries().portals(), this);
        server.registries().writable(RegistryKey.CHICKEN_SOUND_VARIANT).unregisterAll(this);
        server.registries().writable(RegistryKey.COW_SOUND_VARIANT).unregisterAll(this);
        TestPluginTranslations.unregister();
    }

    public void msg(final Audience audience, final String miniMessageText) {
        audience.sendMessage(MM.deserialize(miniMessageText));
    }

    // the sounds for mobs are chosen randomly from their sound variant registries while spawning, which includes plugin added entries too.
    private void registerCustomSounds() {
        // chicken but cow
        final TypedKey<ChickenSoundVariantDefinition> chickenCowSounds =
                TypedKey.withRegistry(RegistryKey.CHICKEN_SOUND_VARIANT, Key.key("testplugin", "moody_chicken_cow"));
        final ChickenSoundVariantDefinition.Sounds chickenCow = new ChickenSoundVariantDefinition.Sounds(
                Optional.of(SoundEventKeys.ENTITY_COW_MOODY_AMBIENT),
                Optional.of(SoundEventKeys.ENTITY_COW_MOODY_HURT),
                Optional.of(SoundEventKeys.ENTITY_COW_MOODY_DEATH),
                Optional.of(SoundEventKeys.ENTITY_COW_MOODY_STEP));

        context.server().registries().writable(RegistryKey.CHICKEN_SOUND_VARIANT)
                .register(chickenCowSounds, new ChickenSoundVariantDefinition(chickenCow, chickenCow), this);

        // cow but dolphin
        final TypedKey<CowSoundVariantDefinition> cowDolphinSounds =
                TypedKey.withRegistry(RegistryKey.COW_SOUND_VARIANT, Key.key("testplugin", "cow_dolphin"));
        final CowSoundVariantDefinition cowDolphin = new CowSoundVariantDefinition(
                Optional.of(SoundEventKeys.ENTITY_DOLPHIN_AMBIENT),
                Optional.of(SoundEventKeys.ENTITY_DOLPHIN_HURT),
                Optional.of(SoundEventKeys.ENTITY_DOLPHIN_DEATH),
                Optional.of(SoundEventKeys.ENTITY_DOLPHIN_SPLASH));

        context.server().registries().writable(RegistryKey.COW_SOUND_VARIANT)
                .register(cowDolphinSounds, cowDolphin, this);
    }

    private void createResourcePack() {
        final ResourcePackInfo pack = ResourcePackInfo.resourcePackInfo(
                UUID.fromString("b1c885f3-aea8-4b82-8aca-dedd715cda5f"),
                URI.create("https://download.mc-packs.net/pack/afcc460c660db5a960e987a23f8f7257177620b3.zip"),
                "afcc460c660db5a960e987a23f8f7257177620b3");

        this.resourcePackRequest = resourcePackRequest(pack);

        final String portalPack = System.getProperty(PORTAL_PACK_PROPERTY);
        if (portalPack == null || portalPack.isBlank()) {
            return;
        }
        // its hash is worked out once downloaded: the players joining before get the other pack alone
        ResourcePackInfo.resourcePackInfo()
                .id(UUID.fromString("5f1b9a3e-7c2d-4e8a-9b6f-ae7e4e2c0d31"))
                .uri(URI.create(portalPack))
                .computeHashAndBuild()
                .thenAccept(portals -> {
                    this.resourcePackRequest = resourcePackRequest(pack, portals);
                    logger.info("[TestPlugin] The portal resource pack {} is pushed to the players joining", portalPack);
                })
                .exceptionally(failure -> {
                    logger.warn("[TestPlugin] The portal resource pack {} could not be read", portalPack, failure);
                    return null;
                });
    }

    private static ResourcePackRequest resourcePackRequest(final ResourcePackInfo... packs) {
        return ResourcePackRequest.resourcePackRequest()
                .packs(List.of(packs))
                .required(false)
                .prompt(MiniMessage.miniMessage().deserialize(
                        "<gradient:blue:white:red>[TestPlugin] Try out our custom post-effect resource pack!</gradient>"))
                .build();
    }

    private void registerServices() {
        final AtomicLong counter = new AtomicLong();
        final CounterService impl = new CounterService() {
            @Override
            public long increment() {
                return counter.incrementAndGet();
            }

            @Override
            public long current() {
                return counter.get();
            }
        };
        server.services().register(CounterService.class, impl, this, ServicePriority.NORMAL);
        logger.info(
                "[TestPlugin] ServiceRegistry: CounterService register = {}",
                server.services().find(CounterService.class).isPresent());
    }

    private void registerEvents() {
        final var events = context.events();

        TestEffects.capAmplifier(events, logger);

        events.register(new TestListener(logger));

        events.subscribe(ServerStatusRequestEvent.class, event -> event.status(event.status().toBuilder()
                .description(Component.text("HELLO!!!"))
                .enforceSecureChat(true)
                .samplePlayer(new ServerStatus.SamplePlayer("test", UUID.randomUUID()))
                .maxPlayers(-999)
                .players(999)
                .version(new ServerStatus.Version(
                        "§aIDK §cXOXO",
                        event.status().version().protocolVersion()
                ))
                .build()));

        events.subscribe(ServerStartedEvent.class, e ->
                logger.info("[TestPlugin][event] ServerStartedEvent received, MC version {}",
                        e.server().buildSpecification().minecraftVersion().name()));

        events.subscribe(ServerStoppingEvent.class, _ -> logger.info("[TestPlugin][event] ServerStoppingEvent received"));

        events.subscribe(PlayerJoinEvent.class, e -> {
            final Player player = e.player();
            if (player == null) return;
            eventCount.incrementAndGet();
            logger.info("[TestPlugin][event] PlayerJoin: {}", player.name());
            msg(player, "[TestPlugin] Welcome " + player.name() + "! Type /apitest to test the API.");

            final var chatType = TestChatTypes.ARRIVAL.bind(player.displayName());
            server.players().online().forEach(viewer -> viewer.sendMessage(Component.text("Hi!"), chatType));
            final ResourcePackRequest packs = resourcePackRequest;
            if (packs != null) {
                player.sendResourcePacks(packs);
            }
//            final int totalExp = player.totalExperience();
//            player.giveExperience(totalExp + 1);
//            final Location at = player.location();
//            final World world = at.world();
//            world.scheduler().executeDelayed(world.key(), at.chunk(), () -> world.dropExperience(at, totalExp), 20*10);
        });

        events.subscribe(PlayerQuitEvent.class, e -> {
            eventCount.incrementAndGet();
            logger.info("[TestPlugin][event] PlayerQuit de {}", e.player().name());

            final var chatType = TestChatTypes.DEPARTURE.bind(e.player().displayName());
            server.players().online().forEach(viewer -> viewer.sendMessage(Component.text("Bye!"), chatType));
        });

        events.subscribe(PlayerChatEvent.class, EventPriority.HIGH, e -> {
            eventCount.incrementAndGet();
            final String raw = PLAIN.serialize(e.message());

            if (raw.equalsIgnoreCase("!cancel")) {
                e.setCancelled(true);
                msg(e.player(), "[TestPlugin] Message cancelled (Cancellable test OK).");
                return;
            }

            if (raw.startsWith("!upper ")) {
                e.setMessage(Component.text(raw.substring(7).toUpperCase(Locale.ROOT)));
                return;
            }

            if (raw.startsWith("!me ")) {
                e.setCancelled(true);
                final String content = raw.substring(4);
                final var chatType = TestChatTypes.EMOTE.bind(Component.text(e.player().name()));
                server.players().online().forEach(viewer -> viewer.sendMessage(Component.text(content), chatType));
                return;
            }

            if (raw.startsWith("!shout ")) {
                e.setCancelled(true);
                final String content = raw.substring(7);
                final var chatType = TestChatTypes.ANNOUNCEMENT.bind(Component.text(e.player().name()));
                server.players().online().forEach(viewer -> viewer.sendMessage(Component.text(content), chatType));
                return;
            }

            if (raw.startsWith("!whisper ")) {
                e.setCancelled(true);
                final String rest = raw.substring(9);
                final int space = rest.indexOf(' ');
                if (space < 0) {
                    msg(e.player(), "[TestPlugin] Usage: !whisper <player> <message>");
                    return;
                }
                final String targetName = rest.substring(0, space);
                final String content = rest.substring(space + 1);
                final Player target = server.players().get(targetName).orElse(null);
                if (target == null) {
                    msg(e.player(), "[TestPlugin] No player named '" + targetName + "' online.");
                    return;
                }
                final var chatType = TestChatTypes.SERVER_WHISPER
                        .bind(Component.text(e.player().name()), Component.text(target.name()));
                target.sendMessage(Component.text(content), chatType);
                e.player().sendMessage(Component.text(content), chatType);
            }
        });

        events.subscribe(PlayerSignedChatEvent.class, EventPriority.HIGH, e -> {
            final String raw = PLAIN.serialize(e.message());
            if (!raw.startsWith("!deletable")) {
                return;
            }

            final SignedMessage.Signature signature = e.signedMessage().signature();
            if (signature == null) {
                return;
            }

            final String rest = raw.length() > "!deletable".length()
                    ? raw.substring("!deletable".length()).trim()
                    : "";

            final Component deleteCross = Component.textOfChildren(
                            Component.text("[", NamedTextColor.DARK_GRAY),
                            Component.text("X", NamedTextColor.DARK_RED, TextDecoration.BOLD),
                            Component.text("]", NamedTextColor.DARK_GRAY))
                    .hoverEvent(Component.text("Click to delete your message!", NamedTextColor.RED))
                    .clickEvent(ClickEvent.callback(_ -> server.deleteMessage(signature)));

            e.setMessage(Component.text(rest).appendSpace().append(deleteCross));
        });

        events.subscribe(BlockBreakEvent.class, e -> {
            eventCount.incrementAndGet();
        });

        events.subscribe(BlockPlaceEvent.class, e -> {
            eventCount.incrementAndGet();
        });
        events.subscribe(PlayerDialogActionEvent.class, e -> {
            eventCount.incrementAndGet();

            // The client sends these on its own initiative, so filter on the id before trusting anything.
            if (!e.id().equals(TestDialogs.SUBMIT_ID)) {
                return;
            }

            final var response = e.response();
            logger.info("[TestPlugin][event] dialogue submitted by {} : {}", e.player().name(), response.keys());

            if (response.isEmpty()) {
                msg(e.player(), "[TestPlugin] Custom action received, no value (no input in this dialog).");
                return;
            }

            msg(e.player(), "[TestPlugin] username=%s notify=%s color=%s volume=%s button=%s".formatted(
                    response.text("username").orElse("?"),
                    response.bool("notify").orElse(false),
                    response.text("color").orElse("?"),
                    response.number("volume").orElse(-1),
                    response.text("button").orElse("?")));
        });

        final boolean cancelLogin = false;
        events.subscribe(PlayerLoginAttemptEvent.class, e -> {
            eventCount.incrementAndGet();
            logger.info("[TestPlugin][event] login attempt de {} (auth={}, transferred={})",
                    e.profile().name(), e.authenticated(), e.transferred());
            if (!cancelLogin) return;
            e.setCancelled(cancelLogin);
            e.refuse(Component.text("Server under maintenance", NamedTextColor.RED));
        });

        // A player transferred here by /testtransfer carries a signed ticket: the login waits for the cookie.
        final boolean requireTransferTicket = false;
        if (transferTickets.usesDefaultSecret()) {
            logger.warn("[TestPlugin] Transfer tickets are signed with the default secret: "
                    + "start every server with -Dfidorial.test.transfer-secret=<the same secret>");
        }
        events.subscribe(PlayerLoginAttemptEvent.class, e -> {
            if (!e.transferred()) return;
            e.retrieveCookie(TransferTickets.COOKIE, cookie -> {
                final TransferTickets.Verdict verdict = transferTickets.verify(cookie, e.profile().uuid());
                logger.info("[TestPlugin][event] {} was transferred here, ticket: {}", e.profile().name(), verdict);
                if (verdict != TransferTickets.Verdict.VALID && requireTransferTicket) {
                    e.refuse(Component.text("Join through the lobby (transfer ticket " + verdict + ")", NamedTextColor.RED));
                }
            });
        });

        final boolean lockPvp = false;
        events.subscribe(GameRuleChangeEvent.class, e -> {
            eventCount.incrementAndGet();
            logger.info("[TestPlugin][event] game rule {} in {} : {} -> {}{} ({}, by {})",
                    e.rule().id(), e.world().map(world -> world.key().asString()).orElse("every world"),
                    e.previousValue(), e.newValue(), e.removesOverride() ? " (override removed)" : "",
                    e.cause(), e.source().map(CommandSender::name).orElse("a plugin"));
            if (!lockPvp || !e.rule().key().equals(GameRuleKeys.PVP)) return;
            e.setCancelled(true);
            e.source().ifPresent(source -> msg(source, "[TestPlugin] pvp is locked by the test plugin."));
        });
    }

    private void registerCommands() {
        final CommandRegistry registry = server.commands();
        registry.register(context.meta(), new PregenCommand(this).create());
        registry.register(context.meta(), new ApiTestCommand(this).create());
        registry.register(context.meta(), new BiomeCommand(this).create());
        registry.register(context.meta(), new WorldgenCommand(this).create());
        registry.register(context.meta(), new DialogCommand(this).create());
        registry.register(context.meta(), new CustomMobCommand(this).create());
        registry.register(context.meta(), new ItemCommand(this).create());
        registry.register(context.meta(), new EffectTestCommand(this).create());
        registry.register(context.meta(), new TransferTestCommand(this).create());
        registry.register(context.meta(), new CookieTestCommand(this).create());
        registry.register(context.meta(), new MessagingTestCommand(this, context.messenger()).create());
    }
}
