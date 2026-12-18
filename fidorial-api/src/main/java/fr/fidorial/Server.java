package fr.fidorial;

import fr.fidorial.command.CommandRegistry;
import fr.fidorial.command.ConsoleCommandSender;
import fr.fidorial.entity.player.Player;
import fr.fidorial.entity.player.PlayerManager;
import fr.fidorial.event.EventBus;
import fr.fidorial.inventory.Container;
import fr.fidorial.inventory.CustomInventory;
import fr.fidorial.map.MapManager;
import fr.fidorial.network.ServerNetwork;
import fr.fidorial.plugin.PluginContext;
import fr.fidorial.plugin.PluginManager;
import fr.fidorial.registry.GameRegistries;
import fr.fidorial.scheduler.RegionizedScheduler;
import fr.fidorial.service.ServiceRegistry;
import fr.fidorial.status.ServerListing;
import fr.fidorial.version.BuildSpecification;
import fr.fidorial.world.WorldManager;
import net.kyori.adventure.audience.ForwardingAudience;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.translation.GlobalTranslator;
import net.kyori.adventure.translation.Translator;
import org.jetbrains.annotations.Contract;

/**
 * The running Fidorial server, entry point to every subsystem a plugin can reach.
 *
 * <p>A plugin obtains it through {@link PluginContext#server()}. Subsystems are grouped by domain:
 * {@link #players()}, {@link #worlds()}, {@link #registries()}, {@link #listing()}... As a
 * {@link ForwardingAudience}, the server forwards anything sent to it to every
 * {@linkplain PlayerManager#online() online player}.</p>
 *
 * @since 0.1.0
 */
public interface Server extends ForwardingAudience {
    /**
     * Gets the server brand name.
     *
     * @return server brand name
     * @since 0.1.0
     */
    @Contract(pure = true)
    String brandName();

    /**
     * Gets the build of this server: Minecraft and protocol versions, API version and build number.
     *
     * @return the build specification
     * @since 0.1.0
     */
    @Contract(pure = true)
    BuildSpecification buildSpecification();

    /**
     * Checks whether the server is running.
     *
     * @return {@code true} until {@link #shutdown()} has been requested
     * @since 0.1.0
     */
    boolean isRunning();

    /**
     * Stops the server: fires {@link fr.fidorial.event.server.ServerStoppingEvent}, kicks every
     * player, disables the plugins and saves the worlds.
     *
     * <p>Calling it again once the shutdown has started does nothing.</p>
     *
     * @since 0.1.0
     */
    void shutdown();

    /**
     * Gets how the server shows up in the multiplayer server list (description, favicon, maximum
     * player count).
     *
     * @return the server listing
     * @since 0.1.0
     */
    @Contract(pure = true)
    ServerListing listing();

    /**
     * Gets how the server meets its clients: its port, and who authenticates them.
     *
     * @return the network settings
     * @since 0.1.0
     */
    @Contract(pure = true)
    ServerNetwork network();

    /**
     * Gets the players: who is online, every known identity, bans and whitelist.
     *
     * @return the players of the server
     * @since 0.1.0
     */
    @Contract(pure = true)
    PlayerManager players();

    /**
     * Gets the worlds: loading, creating and unloading them, base game rules and structures.
     *
     * @return the worlds of the server
     * @since 0.1.0
     */
    @Contract(pure = true)
    WorldManager worlds();

    /**
     * Gets the maps: the pictures behind {@code filled_map} items, terrain maps and canvases for
     * plugins to draw on.
     *
     * @return the maps of the server
     * @since 0.1.0
     */
    @Contract(pure = true)
    MapManager maps();

    /**
     * Gets the registries plugins can extend: biomes, dimension types, chat types, dialogs, mobs,
     * effects, items and permissions.
     *
     * @return the registries of the server
     * @since 0.1.0
     */
    @Contract(pure = true)
    GameRegistries registries();

    /**
     * Gets the scheduler running tasks on the region threads.
     *
     * @return the regionized scheduler
     * @since 0.1.0
     */
    @Contract(pure = true)
    RegionizedScheduler scheduler();

    /**
     * Gets the server-wide event bus.
     *
     * <p>Plugins should prefer {@link PluginContext#events()}, whose
     * subscriptions are released automatically when the plugin is disabled.</p>
     *
     * @return the event bus
     * @since 0.1.0
     */
    @Contract(pure = true)
    EventBus events();

    /**
     * Gets the registry of services, through which plugins replace the default server behaviour.
     *
     * @return the service registry
     * @since 0.1.0
     */
    @Contract(pure = true)
    ServiceRegistry services();

    /**
     * Gets the plugin loader.
     *
     * @return the plugin manager
     * @since 0.1.0
     */
    @Contract(pure = true)
    PluginManager plugins();

    /**
     * Gets the registry of Brigadier commands.
     *
     * @return the command registry
     * @since 0.1.0
     */
    @Contract(pure = true)
    CommandRegistry commands();

    /**
     * Gets the source of the server's own translations, registered to the {@link GlobalTranslator}.
     * <p>
     * In order to remove the server's translations, remove this source from the aforementioned global translator.
     *
     * @return the server's translation source
     * @since 0.1.0
     */
    @Contract(pure = true)
    Translator translationSource();

    /// Gets the command sender representing the server's console.
    ///
    /// @return the console command sender
    /// @since 0.1.0
    @Contract(pure = true)
    ConsoleCommandSender console();

    /**
     * Creates an empty inventory of its own, which belongs to no block nor entity, to show to
     * players through {@link Player#openInventory(Container)}.
     *
     * @param rows  how many rows of {@value CustomInventory#ROW_SIZE} slots it has, from {@code 1}
     *              to {@value CustomInventory#MAX_ROWS}
     * @param title the title of its windows
     * @return a new inventory
     * @throws IllegalArgumentException if {@code rows} is out of range
     * @since 0.1.0
     */
    @Contract(value = "_, _ -> new", pure = true)
    CustomInventory createInventory(int rows, Component title);
}
