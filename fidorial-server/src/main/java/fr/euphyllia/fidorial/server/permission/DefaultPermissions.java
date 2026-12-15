package fr.euphyllia.fidorial.server.permission;

import fr.euphyllia.fidorial.server.inventory.EnderChestRows;
import fr.fidorial.permission.PermissionDefinition;
import fr.fidorial.permission.PermissionRegistry;

import java.util.List;

/**
 * Declares the permissions shipped with the server.
 */
public final class DefaultPermissions {

    public static final String ROOT = "fidorial";
    public static final String COMMAND_ROOT = ROOT + ".command";
    public static final String DEBUG_SUBSCRIPTIONS = ROOT + ".debug.subscriptions";
    public static final String UPDATE_NOTIFICATIONS = ROOT + ".updates.notify";

    private DefaultPermissions() {
    }

    /**
     * Declares the built-in permissions.
     *
     * @param registry the server permission registry
     */
    public static void register(final PermissionRegistry registry) {
        registry.defineAll(List.of(
                PermissionDefinition.explicitOnly(ROOT + ".*", "Every Fidorial feature."),
                PermissionDefinition.explicitOnly(COMMAND_ROOT + ".*", "Every Fidorial command."),
                command("ban", "Ban a player, permanently or for a set time."),
                command("banip", "Ban an IP, permanently or for a set time."),
                command("banlist", "List the banned players."),
                command("bossbar", "Create a bossbar."),
                command("effect", "Applies a potion effect to an entity"),
                command("enchant", "Enchants the item held by an entity."),
                command("datapack", "List and reload the datapacks of the world."),
                command("fillbiome", "Repaint the biomes of a region."),
                command("forceload", "Keep chunks loaded without any player nearby."),
                command("gamemode", "Change the game mode."),
                command("gamerule", "Query or change the game rules, also from the in-game game rule screen."),
                command("locate", "Find the nearest datapack structure."),
                command("op", "Promote a player to operator."),
                command("deop", "Remove operator status from a player."),
                command("pardon", "Lift the ban on a player."),
                command("pardonip", "Lift the ban on an IP."),
                command("place", "Place a structure template, a jigsaw structure or a jigsaw pool."),
                command("plugins", "List the plugins and see why one failed to start."),
                command("respawn", "Respawns players stuck on the death screen, without waiting for them to click the button."),
                command("spawnpoint", "Sets where players respawn, in the world they are currently in."),
                command("seed", "Allows you to know the world seed"),
                command("stop", "Stop the server."),
                command("summon", "Summon an entity."),
                command("teleport", "Teleport entities."),
                command("tick", "Freeze, step or change the tick rate of the game."),
                command("time", "Change the time of a world."),
                command("tps", "View per-region TPS."),
                command("tpsbar", "Toggle a live bar showing the TPS, MSPT, ping, memory and thread load."),
                command("tpsbar.others", "Toggle the TPS bar of other players."),
                command("transfer", "Send players to another server."),
                command("version", "Show the version of the server and whether a newer build is available."),
                command("weather", "Change the weather."),
                command("whitelist", "Manage the whitelist."),
                command("worldborder", "Move, resize and query the border of a world."),
                command("posteffect", "Manage the active post effects on a player."),
                PermissionDefinition.operatorOnly("spark", "Use the built-in spark profiler."),
                PermissionDefinition.operatorOnly("spark.*", "Every spark subcommand."),
                PermissionDefinition.operatorOnly(
                        "minecraft.command.selector", "Use entity selectors (@a, @p, @e, @s)."),
                PermissionDefinition.operatorOnly(DEBUG_SUBSCRIPTIONS, "Use the client debug renderers."),
                PermissionDefinition.operatorOnly(UPDATE_NOTIFICATIONS,
                        "Be told when joining that a newer Fidorial build is available.")));
        registry.defineAll(EnderChestRows.permissions());
    }

    private static PermissionDefinition command(final String name, final String description) {
        return PermissionDefinition.operatorOnly(COMMAND_ROOT + "." + name, description);
    }
}
