package fr.euphyllia.fidorial.server.world.portal;

import fr.euphyllia.fidorial.server.entity.player.ServerPlayer;
import fr.euphyllia.fidorial.server.world.chunk.BlockState;
import fr.euphyllia.fidorial.server.world.storage.Dimension;
import fr.fidorial.entity.player.Player;
import fr.fidorial.math.Position;
import fr.fidorial.registry.RegistryKey;
import fr.fidorial.registry.TagKey;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.registry.data.Item;
import fr.fidorial.registry.keys.BlockTypeKeys;
import fr.fidorial.registry.keys.BlockTypeTagKeys;
import fr.fidorial.registry.keys.GameRuleKeys;
import fr.fidorial.registry.keys.SoundEventKeys;
import fr.fidorial.world.BlockFace;
import fr.fidorial.world.block.BlockData;
import fr.fidorial.world.block.BlockType;
import fr.fidorial.world.block.PropertyValue;
import fr.fidorial.world.block.data.Orientable;
import fr.fidorial.world.portal.PortalType;
import net.kyori.adventure.key.Key;

import java.util.List;

import static fr.fidorial.world.block.BlockProperties.EYE;
import static fr.fidorial.world.block.BlockProperties.HORIZONTAL_AXIS;
import static fr.fidorial.world.block.BlockProperties.HORIZONTAL_FACING;

/**
 * The portals the server provides, put together with the {@link PortalType.Builder} as a plugin
 * would: the Nether portal, an upright rectangle of any size opened by fire, and the End portal, a
 * ring of frames completed one at a time.
 *
 * <p>Every set of blocks and items they match is a tag, the built-in data pack defining those of the
 * {@code fidorial} namespace: a data pack changes what makes them up through the tags, without
 * touching them.</p>
 */
public final class BuiltinPortals {

    /**
     * The key of the Nether portal.
     */
    public static final Key NETHER = Key.key("fidorial", "nether");

    /**
     * The key of the End portal.
     */
    public static final Key END = Key.key("fidorial", "end");

    /**
     * The blocks a traveller stands in to reach the Nether.
     */
    public static final TagKey<BlockType> NETHER_PORTALS = TagKey.withRegistry(RegistryKey.BLOCK, "fidorial:portals/nether");

    /**
     * The blocks a traveller stands in to reach the End.
     */
    public static final TagKey<BlockType> END_PORTALS = TagKey.withRegistry(RegistryKey.BLOCK, "fidorial:portals/end");

    /**
     * The blocks the ring of an End portal is made of.
     */
    public static final TagKey<BlockType> END_PORTAL_FRAMES = TagKey.withRegistry(RegistryKey.BLOCK, "fidorial:portal_frames/end");

    /**
     * The items opening a Nether portal by striking a spark: their client plays their sound itself.
     */
    public static final TagKey<Item> STRIKERS = TagKey.withRegistry(RegistryKey.ITEM, "fidorial:portal_igniters/strikers");

    /**
     * The items opening a Nether portal by being thrown in.
     */
    public static final TagKey<Item> CHARGES = TagKey.withRegistry(RegistryKey.ITEM, "fidorial:portal_igniters/charges");

    /**
     * The items completing the frames of an End portal.
     */
    public static final TagKey<Item> END_PORTAL_FILLERS = TagKey.withRegistry(RegistryKey.ITEM, "fidorial:portal_fillers/end");

    /**
     * The name the blocks of the Nether portal are recorded under in the region files of the points of
     * interest, read by the other tools opening those worlds too.
     */
    private static final Key NETHER_POI = Key.key("minecraft", "nether_portal");

    /**
     * The level events clients know: a travel through a portal, heard by the traveller; a frame of
     * the End portal completed; the End portal opening.
     */
    private static final int TRAVEL_EVENT = 1032;
    private static final int END_FRAME_FILLED_EVENT = 1503;
    private static final int END_PORTAL_OPENED_EVENT = 1038;

    /**
     * How many game ticks a player waits before a portal takes them again, and any other entity.
     */
    private static final int PLAYER_COOLDOWN = 10;
    private static final int ENTITY_COOLDOWN = 300;

    /**
     * How many game ticks the region a traveller came out in keeps ticking.
     */
    private static final int ARRIVAL_TICKET = 300;

    private BuiltinPortals() {
        throw new UnsupportedOperationException("BuiltinPortals cannot be instantiated.");
    }

    /**
     * Registers the portals of the server, below whatever plugins register.
     *
     * @param registry the registry
     */
    public static void register(final FidorialPortalRegistry registry) {
        registry.registerBuiltin(nether(registry.builder(NETHER)));
        registry.registerBuiltin(end(registry.builder(END)));
    }

    private static BlockData block(final TypedKey<BlockType> key) {
        return BlockState.defaultOf(key).data();
    }

    private static PortalType nether(final PortalType.Builder builder) {
        final BlockData obsidian = block(BlockTypeKeys.OBSIDIAN);
        final BlockData air = block(BlockTypeKeys.AIR);
        return builder
                .portalBlocks(NETHER_PORTALS)
                .closedBlock(air)
                // a slab four pixels thick across the axis the portal spreads along
                .inside(0.0, 0.0, 6.0 / 16.0, 1.0, 1.0, 10.0 / 16.0, HORIZONTAL_AXIS.is(Orientable.Axis.X))
                .inside(6.0 / 16.0, 0.0, 0.0, 10.0 / 16.0, 1.0, 1.0, HORIZONTAL_AXIS.is(Orientable.Axis.Z))
                .frame(frame -> frame
                        .blocks(BlockTypeTagKeys.NETHER_PORTAL_FRAME)
                        .replaceable(BlockTypeTagKeys.AIR)
                        .replaceable(BlockTypeTagKeys.FIRE)
                        .width(2, 21)
                        .height(3, 21)
                        .portal(block(BlockTypeKeys.NETHER_PORTAL).with(HORIZONTAL_AXIS, Orientable.Axis.X),
                                block(BlockTypeKeys.NETHER_PORTAL).with(HORIZONTAL_AXIS, Orientable.Axis.Z))
                        .closesWithFrame(true))
                .ignition(ignition -> ignition
                        .worlds(Dimension.OVERWORLD.id(), Dimension.THE_NETHER.id())
                        .blocks(BlockTypeTagKeys.FIRE)
                        .item(STRIKERS, SoundEventKeys.ITEM_FLINTANDSTEEL_USE, 0.8f, 1.2f, true)
                        .item(CHARGES, SoundEventKeys.ITEM_FIRECHARGE_USE, 0.8f, 1.2f, false))
                .link(link -> link.from(Dimension.THE_NETHER.id()).to(Dimension.OVERWORLD.id()))
                .link(link -> link.to(Dimension.THE_NETHER.id())
                        .allowedWhen(world -> world.gameRules().getBoolean(GameRuleKeys.ALLOW_ENTERING_NETHER_USING_PORTALS)))
                .exit(exit -> exit.linkedPortal(portal -> portal
                        .poi(NETHER_POI)
                        .searchRadius(128)
                        .create(obsidian, obsidian, air, 2, 3, 16)
                        .replaceable(BlockTypeTagKeys.AIR)
                        .replaceable(BlockTypeTagKeys.REPLACEABLE)
                        .floorBounds(70, 9)))
                .transitionTime(entity -> entity instanceof final ServerPlayer player
                        ? Math.max(0, player.world().gameRules().getInt(player.isInvulnerableToDamage()
                        ? GameRuleKeys.PLAYERS_NETHER_PORTAL_CREATIVE_DELAY
                        : GameRuleKeys.PLAYERS_NETHER_PORTAL_DEFAULT_DELAY))
                        : 0)
                .cooldown(entity -> entity instanceof Player ? PLAYER_COOLDOWN : ENTITY_COOLDOWN)
                .arrivalEffect(TRAVEL_EVENT, 0)
                .arrivalTicket(ARRIVAL_TICKET)
                .build();
    }

    private static PortalType end(final PortalType.Builder builder) {
        final BlockData obsidian = block(BlockTypeKeys.OBSIDIAN);
        final BlockData air = block(BlockTypeKeys.AIR);
        final List<PropertyValue<Boolean>> withEye = List.of(EYE.is(true));
        return builder
                .portalBlocks(END_PORTALS)
                .closedBlock(air)
                // a slab up the middle of the block
                .inside(0.0, 6.0 / 16.0, 0.0, 1.0, 12.0 / 16.0, 1.0)
                .pattern(pattern -> pattern
                        .rows(" NNN ", "W...E", "W...E", "W...E", " SSS ")
                        // every frame faces the middle of the ring
                        .frameCell('N', END_PORTAL_FRAMES, List.of(HORIZONTAL_FACING.is(BlockFace.SOUTH)), withEye)
                        .frameCell('S', END_PORTAL_FRAMES, List.of(HORIZONTAL_FACING.is(BlockFace.NORTH)), withEye)
                        .frameCell('W', END_PORTAL_FRAMES, List.of(HORIZONTAL_FACING.is(BlockFace.EAST)), withEye)
                        .frameCell('E', END_PORTAL_FRAMES, List.of(HORIZONTAL_FACING.is(BlockFace.WEST)), withEye)
                        .portalCell('.')
                        .portal(block(BlockTypeKeys.END_PORTAL)))
                .filling(filling -> filling
                        .items(END_PORTAL_FILLERS)
                        .blocks(END_PORTAL_FRAMES)
                        .property(EYE.is(true))
                        .effect(END_FRAME_FILLED_EVENT, 0))
                .link(link -> link.from(Dimension.THE_END.id())
                        .toRespawn()
                        .rollsCredits(true)
                        .exit(PortalType.Builder.Exit::spawn))
                .link(link -> link.to(Dimension.THE_END.id())
                        // on a platform facing west, a player standing on it one block lower than any other entity
                        .exit(exit -> exit.fixedPoint(point -> point
                                .at(100.5, 50.0, 0.5)
                                .playersAt(100.5, 49.0, 0.5)
                                .yaw(90.0f)
                                .platform(obsidian, air, Position.block(100, 48, 0), 2, 3))))
                .cooldown(entity -> entity instanceof Player ? PLAYER_COOLDOWN : ENTITY_COOLDOWN)
                .openEffect(END_PORTAL_OPENED_EVENT, 0, world -> world.gameRules().getBoolean(GameRuleKeys.GLOBAL_SOUND_EVENTS))
                .arrivalEffect(TRAVEL_EVENT, 0)
                .arrivalTicket(ARRIVAL_TICKET)
                .build();
    }
}
