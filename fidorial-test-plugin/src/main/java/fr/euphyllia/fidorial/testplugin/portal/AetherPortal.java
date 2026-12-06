package fr.euphyllia.fidorial.testplugin.portal;

import fr.euphyllia.fidorial.testplugin.terrain.AetherGenerator;
import fr.fidorial.Server;
import fr.fidorial.entity.GameMode;
import fr.fidorial.entity.player.Player;
import fr.fidorial.registry.keys.BlockTypeKeys;
import fr.fidorial.registry.keys.BlockTypeTagKeys;
import fr.fidorial.world.World;
import fr.fidorial.world.WorldSpec;
import fr.fidorial.world.block.BlockData;
import fr.fidorial.world.portal.PortalRegistry;
import fr.fidorial.world.portal.PortalType;
import net.kyori.adventure.key.Key;

import java.util.Map;

public final class AetherPortal {

    /**
     * The key of the Aether portal.
     */
    public static final Key KEY = Key.key("testplugin", "aether_portal");

    /**
     * The world the portal leads to.
     */
    public static final Key WORLD = Key.key("testplugin", "aether");

    /**
     * The properties of the tripwire the portal stands in, whatever way it stands; the resource pack
     * draws these states as the portal.
     */
    public static final Map<String, String> PORTAL_STATE = Map.of("attached", "false", "disarmed", "true", "powered", "true");

    /**
     * The portal block of a frame standing along X: the tripwire stretching from east to west.
     */
    public static final String ALONG_X = "minecraft:tripwire[attached=false,disarmed=true,powered=true,"
            + "east=true,west=true,north=false,south=false]";

    /**
     * The portal block of a frame standing along Z: the tripwire stretching from north to south.
     */
    public static final String ALONG_Z = "minecraft:tripwire[attached=false,disarmed=true,powered=true,"
            + "east=false,west=false,north=true,south=true]";

    /**
     * The seed of the Aether.
     */
    private static final long SEED = 20261206L;

    /**
     * The name the portal blocks are recorded under, to find the portal on the other side again.
     */
    private static final Key POI = Key.key("testplugin", "aether_portal");

    /**
     * The level event a traveller hears coming out of a portal.
     */
    private static final int TRAVEL_EVENT = 1032;

    /**
     * How many game ticks a player stands in the portal before it takes them, out of creative mode.
     */
    private static final int PLAYER_WAIT = 80;

    private AetherPortal() {
    }

    /**
     * Puts the portal together.
     *
     * @param portals the registry whose builder is used
     * @return the portal type, not registered yet
     */
    public static PortalType build(final PortalRegistry portals) {
        final BlockData air = TestPortals.block("minecraft:air");
        final BlockData glowstone = TestPortals.block("minecraft:glowstone");
        final BlockData calcite = TestPortals.block("minecraft:calcite");
        return portals.builder(KEY)
                .portalBlocks(BlockTypeKeys.TRIPWIRE, PORTAL_STATE)
                .closedBlock(air)
                // a slab four pixels thick across the way the portal stands, as the pack draws it
                .inside(Map.of("east", "true"), 0.0, 0.0, 6.0 / 16.0, 1.0, 1.0, 10.0 / 16.0)
                .inside(Map.of("north", "true"), 6.0 / 16.0, 0.0, 0.0, 10.0 / 16.0, 1.0, 1.0)
                .frame(frame -> frame
                        .blocks(BlockTypeKeys.GLOWSTONE)
                        .replaceable(BlockTypeTagKeys.AIR)
                        // the water poured in gives way to the portal
                        .replaceable(BlockTypeKeys.WATER)
                        .width(2, 21)
                        .height(3, 21)
                        .portal(TestPortals.block(ALONG_X), TestPortals.block(ALONG_Z))
                        .closesWithFrame(true))
                .ignition(ignition -> ignition.blocks(BlockTypeKeys.WATER))
                .link(link -> link.from(WORLD).to(TestPortals.OVERWORLD))
                .link(link -> link.to(WORLD))
                .exit(exit -> exit.linkedPortal(portal -> portal
                        .poi(POI)
                        .searchRadius(128)
                        .create(glowstone, calcite, air, 2, 3, 16)
                        .replaceable(BlockTypeTagKeys.AIR)
                        .replaceable(BlockTypeTagKeys.REPLACEABLE)
                        .floorBounds(64, 10)))
                .transitionTime(entity -> entity instanceof final Player player
                        ? player.gameMode() == GameMode.CREATIVE ? 1 : PLAYER_WAIT
                        : 0)
                .cooldown(entity -> entity instanceof Player ? 10 : 300)
                .arrivalEffect(TRAVEL_EVENT, 0)
                .arrivalTicket(300)
                .build();
    }

    /**
     * Creates the Aether, or gives it back once it exists.
     *
     * @param server the server
     * @return the Aether
     */
    public static World world(final Server server) {
        return server.worlds().create(WorldSpec.builder(WORLD)
                .seed(SEED)
                .generator(new AetherGenerator(SEED))
                .build());
    }
}
