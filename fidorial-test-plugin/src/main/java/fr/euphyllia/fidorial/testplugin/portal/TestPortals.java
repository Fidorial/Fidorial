package fr.euphyllia.fidorial.testplugin.portal;

import fr.fidorial.entity.player.Player;
import fr.fidorial.event.EventBus;
import fr.fidorial.event.portal.EntityPortalEnterEvent;
import fr.fidorial.event.portal.EntityPortalExitEvent;
import fr.fidorial.event.portal.EntityPortalLeaveEvent;
import fr.fidorial.event.portal.EntityPortalReadyEvent;
import fr.fidorial.event.portal.PlayerCreditsEvent;
import fr.fidorial.event.portal.PortalCloseEvent;
import fr.fidorial.event.portal.PortalExitCreateEvent;
import fr.fidorial.event.portal.PortalFrameFillEvent;
import fr.fidorial.event.portal.PortalOpenEvent;
import fr.fidorial.event.server.ServerStartedEvent;
import fr.fidorial.plugin.Plugin;
import fr.fidorial.plugin.PluginContext;
import fr.fidorial.registry.keys.BlockTypeKeys;
import fr.fidorial.registry.keys.BlockTypeTagKeys;
import fr.fidorial.registry.keys.ItemKeys;
import fr.fidorial.registry.keys.SoundEventKeys;
import fr.fidorial.world.World;
import fr.fidorial.world.block.BlockData;
import fr.fidorial.world.block.Blocks;
import fr.fidorial.world.portal.PortalRegistry;
import fr.fidorial.world.portal.PortalType;
import net.kyori.adventure.key.Key;
import net.kyori.adventure.text.logger.slf4j.ComponentLogger;

import java.util.Objects;

/**
 * What the plugin adds to portals, written against the API alone: a portal type of its own, put
 * together with the builder of the registry, and the portal events of every type logged as they come.
 *
 * <p>The home portal is a frame of crying obsidian, up to three blocks wide and high, opened with an
 * amethyst shard; it sends whoever stands in it to the spawn of the overworld. The
 * {@linkplain AetherPortal Aether portal} leads to a world of floating islands the plugin creates
 * once the server started.</p>
 */
public final class TestPortals {

    /**
     * The key of the home portal.
     */
    public static final Key HOME = Key.key("testplugin", "home_portal");

    /**
     * The overworld, where the home portal leads.
     */
    public static final Key OVERWORLD = Key.key("minecraft", "overworld");

    /**
     * The level event a player hears coming out of a portal.
     */
    private static final int TRAVEL_EVENT = 1032;

    private TestPortals() {
    }

    public static void register(final PortalRegistry portals, final PluginContext context, final Plugin owner,
                                final ComponentLogger logger) {
        final EventBus events = context.events();
        final BlockData air = block("minecraft:air");
        final PortalType home = portals.builder(HOME)
                .portalBlocks(BlockTypeKeys.END_GATEWAY)
                .closedBlock(air)
                .frame(frame -> frame
                        .blocks(BlockTypeKeys.CRYING_OBSIDIAN)
                        .replaceable(BlockTypeTagKeys.AIR)
                        .width(1, 3)
                        .height(2, 3)
                        .portal(block("minecraft:end_gateway"))
                        .closesWithFrame(true))
                .ignition(ignition -> ignition.item(ItemKeys.AMETHYST_SHARD, SoundEventKeys.BLOCK_AMETHYST_BLOCK_CHIME, 0.9f, 1.1f, false))
                .link(link -> link.to(OVERWORLD).exit(PortalType.Builder.Exit::spawn))
                .transitionTime(entity -> entity instanceof Player ? 20 : 0)
                .cooldown(entity -> entity instanceof Player ? 40 : 300)
                .arrivalEffect(TRAVEL_EVENT, 0)
                .arrivalTicket(100)
                .build();
        portals.register(home, owner);
        portals.register(AetherPortal.build(portals), owner);
        events.subscribe(ServerStartedEvent.class, event -> {
            final World aether = AetherPortal.world(event.server());
            logger.info("[TestPlugin] Portals: the Aether is {}, its portal opens with water in a frame of glowstone", aether.key());
        });

        events.subscribe(PortalOpenEvent.class, event -> logger.debug(
                "[TestPlugin][event] PortalOpenEvent: {} opens a portal of {} in {}, {} blocks change",
                event.opener() == null ? "nobody" : event.opener().displayName(), event.type().key().asString(),
                event.world().key(), event.blocks().size()));
        events.subscribe(PortalCloseEvent.class, event -> logger.debug(
                "[TestPlugin][event] PortalCloseEvent: a portal of {} closes in {}, broken at {}",
                event.type().key().asString(), event.world().key(), event.cause()));
        events.subscribe(PortalFrameFillEvent.class, event -> logger.debug(
                "[TestPlugin][event] PortalFrameFillEvent: {} completes a frame block of {} at {} in {}",
                event.entity() == null ? "nobody" : event.entity().displayName(), event.type().key().asString(),
                event.position(), event.world().key()));
        events.subscribe(PortalExitCreateEvent.class, event -> logger.debug(
                "[TestPlugin][event] PortalExitCreateEvent: an exit of {} is built in {} for {}, {} blocks change",
                event.type().key().asString(), event.world().key(), event.entity(), event.blocks().size()));
        events.subscribe(PlayerCreditsEvent.class, event -> logger.debug(
                "[TestPlugin][event] PlayerCreditsEvent: the credits roll for {}", event.player().name()));
        events.subscribe(EntityPortalEnterEvent.class, event -> logger.debug(
                "[TestPlugin][event] EntityPortalEnterEvent: {} steps into a portal of {} at {}",
                event.entity(), event.type().key().asString(), event.position()));
        events.subscribe(EntityPortalLeaveEvent.class, event -> logger.debug(
                "[TestPlugin][event] EntityPortalLeaveEvent: {} steps out after {} ticks", event.entity(), event.portalTime()));
        events.subscribe(EntityPortalReadyEvent.class, event -> logger.debug(
                "[TestPlugin][event] EntityPortalReadyEvent: {} leaves through a portal of {} for {}",
                event.entity(), event.type().key().asString(), event.destination().key()));
        events.subscribe(EntityPortalExitEvent.class, event -> logger.debug(
                "[TestPlugin][event] EntityPortalExitEvent: {} came out at {}", event.entity(), event.to()));
        logger.info("[TestPlugin] Portals: {} and {} added, the portal events are logged at debug level",
                HOME.asString(), AetherPortal.KEY.asString());
    }

    public static void unregisterAll(final PortalRegistry portals, final Plugin owner) {
        portals.unregisterAll(owner);
    }

    /**
     * {@return a block state, in command syntax}
     */
    static BlockData block(final String state) {
        return Objects.requireNonNull(Blocks.data(state), () -> "unknown block " + state);
    }
}
