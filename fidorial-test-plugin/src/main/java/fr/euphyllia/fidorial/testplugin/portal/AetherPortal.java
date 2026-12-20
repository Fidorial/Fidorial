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
import fr.fidorial.world.block.Blocks;
import fr.fidorial.world.portal.PortalRegistry;
import fr.fidorial.world.portal.PortalType;
import net.kyori.adventure.key.Key;

import static fr.fidorial.world.block.BlockProperties.ATTACHED;
import static fr.fidorial.world.block.BlockProperties.DISARMED;
import static fr.fidorial.world.block.BlockProperties.EAST;
import static fr.fidorial.world.block.BlockProperties.NORTH;
import static fr.fidorial.world.block.BlockProperties.POWERED;
import static fr.fidorial.world.block.BlockProperties.SOUTH;
import static fr.fidorial.world.block.BlockProperties.WEST;

public final class AetherPortal {

    /**
     * The key of the Aether portal.
     */
    public static final Key KEY = Key.key("testplugin", "aether_portal");

    /**
     * The world the portal leads to.
     */
    public static final Key WORLD = Key.key("testplugin", "aether");

    /// The portal block of a frame standing along X: a disarmed and powered tripwire, which the resource
    /// pack draws as the portal, stretching from east to west.
    public static final BlockData ALONG_X = Blocks.data(BlockTypeKeys.TRIPWIRE,
            DISARMED.is(true), POWERED.is(true), EAST.is(true), WEST.is(true));

    /// The portal block of a frame standing along Z: the same tripwire, stretching from north to south.
    public static final BlockData ALONG_Z = Blocks.data(BlockTypeKeys.TRIPWIRE,
            DISARMED.is(true), POWERED.is(true), NORTH.is(true), SOUTH.is(true));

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
        final BlockData air = Blocks.data(BlockTypeKeys.AIR);
        final BlockData glowstone = Blocks.data(BlockTypeKeys.GLOWSTONE);
        final BlockData calcite = Blocks.data(BlockTypeKeys.CALCITE);
        return portals.builder(KEY)
                // the tripwire in the states the pack draws as the portal, whatever way it stands
                .portalBlocks(BlockTypeKeys.TRIPWIRE, ATTACHED.is(false), DISARMED.is(true), POWERED.is(true))
                .closedBlock(air)
                // a slab four pixels thick across the way the portal stands, as the pack draws it
                .inside(0.0, 0.0, 6.0 / 16.0, 1.0, 1.0, 10.0 / 16.0, EAST.is(true))
                .inside(6.0 / 16.0, 0.0, 0.0, 10.0 / 16.0, 1.0, 1.0, NORTH.is(true))
                .frame(frame -> frame
                        .blocks(BlockTypeKeys.GLOWSTONE)
                        .replaceable(BlockTypeTagKeys.AIR)
                        // the water poured in gives way to the portal
                        .replaceable(BlockTypeKeys.WATER)
                        .width(2, 21)
                        .height(3, 21)
                        .portal(ALONG_X, ALONG_Z)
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
