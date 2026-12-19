package fr.fidorial.world.portal;

import fr.fidorial.entity.Entity;
import fr.fidorial.entity.player.Player;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.math.Location;
import fr.fidorial.registry.TagKey;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.registry.data.Item;
import fr.fidorial.sound.SoundEventDefinition;
import fr.fidorial.world.BlockFace;
import fr.fidorial.world.World;
import fr.fidorial.world.block.BlockData;
import fr.fidorial.world.block.BlockType;
import net.kyori.adventure.key.Key;
import net.kyori.adventure.key.Keyed;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.Nullable;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.function.ToIntFunction;

/**
 * A kind of portal: which blocks it is made of, how its frame is built and opened, which world it
 * leads to and where an entity comes out there.
 *
 * <p>The {@link PortalEngine} runs what every portal shares: it finds the entities standing in a
 * portal block, counts how long they wait, fires the events and hands them over to the other side.
 * Everything else is asked to the type of the portal block they stand in.</p>
 *
 * <p>The server registers its own types. A plugin {@linkplain PortalRegistry#register registers} one
 * it put together with a {@link Builder}, from {@link PortalRegistry#builder(Key)}, or its own
 * implementation of this interface.</p>
 *
 * <h2>Threading</h2>
 * <p>The methods looking at blocks are called from any thread, and only look at loaded blocks.
 * {@link #useItem} and {@link #blockChanged} are called on the thread of the region owning the block;
 * the methods taking an entity, on the thread owning the entity.</p>
 *
 * @see PortalRegistry
 * @since 0.1.0
 */
public interface PortalType extends Keyed {

    /**
     * {@return the key of this type}, unique in the {@link PortalRegistry}
     *
     * @since 0.1.0
     */
    @Override
    Key key();

    /**
     * {@return {@code true} if a block is a portal block of this type}: one an entity stands in to
     * travel
     *
     * @param block the block
     * @since 0.1.0
     */
    boolean isPortalBlock(BlockData block);

    /**
     * {@return {@code true} if a box touches the part of a portal block an entity stands in to
     * travel}
     *
     * <p>The box is given relative to the lowest corner of the block: {@code 0} to {@code 1} covers
     * the block along an axis.</p>
     *
     * @param block one of the {@linkplain #isPortalBlock portal blocks} of this type
     * @param minX  the lowest X of the box
     * @param minY  the lowest Y of the box
     * @param minZ  the lowest Z of the box
     * @param maxX  the highest X of the box
     * @param maxY  the highest Y of the box
     * @param maxZ  the highest Z of the box
     * @since 0.1.0
     */
    boolean touches(BlockData block, double minX, double minY, double minZ, double maxX, double maxY, double maxZ);

    /**
     * Looks for a frame of this type holding a block, whether its portal is open or not.
     *
     * @param world    the world
     * @param position a block of the frame, or of the portal it opens
     * @return the frame, empty when the blocks make none
     * @since 0.1.0
     */
    Optional<PortalFrame> findFrame(World world, BlockPosition position);

    /**
     * {@return the portal block put at a block of a frame opening}
     *
     * @param frame    the frame
     * @param position one of its {@linkplain PortalFrame#interior() inside blocks}
     * @since 0.1.0
     */
    BlockData portalBlock(PortalFrame frame, BlockPosition position);

    /**
     * {@return the block a portal block of this type leaves behind once its portal closes}
     *
     * @param block one of the {@linkplain #isPortalBlock portal blocks} of this type
     * @since 0.1.0
     */
    BlockData closedBlock(BlockData block);

    /**
     * Called once a frame opened, its portal blocks in place: the sounds and effects of the opening.
     *
     * @param frame  the frame
     * @param opener the entity opening it, {@code null} for none
     * @since 0.1.0
     */
    default void opened(final PortalFrame frame, final @Nullable Entity opener) {
    }

    /**
     * Uses the item a player holds on a block, when the item does something to the portals of this
     * type, such as opening a frame or filling it. The type uses the item up or wears it itself.
     *
     * @param player   the player
     * @param slot     the slot of the {@linkplain Player#inventory() inventory} of the player holding
     *                 the item
     * @param position the block the item is used on
     * @param face     the face of that block the player clicked
     * @return {@code true} if the item did something, and nothing else should be done with it
     * @since 0.1.0
     */
    default boolean useItem(final Player player, final int slot, final BlockPosition position, final BlockFace face) {
        return false;
    }

    /**
     * Called after a block of a loaded chunk changed: the type may open a frame, or close a portal
     * whose frame no longer stands, through the {@link PortalEngine}.
     *
     * @param world    the world
     * @param position the block
     * @param previous what the block was
     * @param current  what the block is now
     * @since 0.1.0
     */
    default void blockChanged(final World world, final BlockPosition position, final BlockData previous,
                              final BlockData current) {
    }

    /**
     * {@return the world a portal of this type sends an entity to}, empty when it leads nowhere from
     * that world
     *
     * @param entity the entity going through
     * @param from   the world of the portal
     * @since 0.1.0
     */
    Optional<World> destination(Entity entity, World from);

    /**
     * {@return how many game ticks an entity stands in a portal of this type before it travels}
     *
     * @param entity the entity
     * @since 0.1.0
     */
    int transitionTime(Entity entity);

    /**
     * {@return how many game ticks an entity waits before a portal takes it again, once it went
     * through one of this type}
     *
     * @param entity the entity
     * @since 0.1.0
     */
    int cooldown(Entity entity);

    /**
     * {@return {@code true} if the credits roll for a player stepping into a portal of this type, in
     * place of travelling}: the engine only asks for a player who has not
     * {@linkplain Player#hasSeenCredits() seen them}
     *
     * @param player the player
     * @param from   the world of the portal
     * @since 0.1.0
     */
    default boolean rollsCredits(final Player player, final World from) {
        return false;
    }

    /**
     * Works out where an entity going through a portal of this type comes out: looks for its exit, and
     * builds what it needs. The future may complete on any thread.
     *
     * @param entity the entity, on its thread
     * @param from   the world of the portal it goes in through
     * @param entry  the portal block it goes in through
     * @param to     the world it goes to
     * @param create {@code false} to build nothing: the entity only comes out of what stands already
     * @return a future completed with the exit, empty when the entity may not go, or has nowhere to
     *         come out
     * @since 0.1.0
     */
    CompletableFuture<Optional<PortalExit>> exit(Entity entity, World from, BlockPosition entry, World to, boolean create);

    /**
     * Called once an entity came out of a portal of this type, on the thread owning it there: the
     * sounds and effects of the arrival.
     *
     * @param entity      the entity
     * @param origin      where it stood before
     * @param destination where it came out
     * @since 0.1.0
     */
    default void arrived(final Entity entity, final Location origin, final Location destination) {
    }

    /**
     * Puts a {@link PortalType} together out of the pieces the server provides: which blocks it is
     * made of, how its frame is built and opened, where it leads and how its travellers come out.
     * Obtained from {@link PortalRegistry#builder(Key)}.
     *
     * <p>Every set of blocks or items is given as tags, or one block or item at a time: each call adds
     * to those given before, and a tag is read whenever a block or an item is looked at, so that what a
     * data pack changes in it counts. The blocks put in the world, such as the portal block of a frame
     * opening, are given as {@link BlockData}.</p>
     *
     * <pre>{@code
     * PortalType gate = portals.builder(Key.key("myplugin", "gate"))
     *         .portalBlocks(GATE_BLOCKS)
     *         .closedBlock(air)
     *         .pattern(pattern -> pattern
     *                 .rows("GGG", "G.G", "GGG")
     *                 .upright(true)
     *                 .frameCell('G', GATE_FRAMES, Map.of(), Map.of())
     *                 .portalCell('.')
     *                 .portal(gateway))
     *         .ignition(ignition -> ignition.item(GATE_KEYS, null, 1.0f, 1.0f, false))
     *         .link(link -> link.to(Key.key("minecraft", "overworld")).exit(PortalType.Builder.Exit::spawn))
     *         .cooldown(entity -> 20)
     *         .build();
     * portals.register(gate, plugin);
     * }</pre>
     *
     * <p>Builders are mutable and are not safe to share between threads.</p>
     *
     * @since 0.1.0
     */
    @ApiStatus.NonExtendable
    interface Builder {

        /**
         * Adds the blocks of a tag to those an entity stands in to travel. At least one tag or block
         * is required.
         *
         * @param tag the blocks
         * @return this builder
         * @since 0.1.0
         */
        Builder portalBlocks(TagKey<BlockType> tag);

        /**
         * Adds a block to those an entity stands in to travel.
         *
         * @param block the block
         * @return this builder
         * @since 0.1.0
         */
        Builder portalBlocks(TypedKey<BlockType> block);

        /**
         * Adds the states of the blocks of a tag having some properties to those an entity stands in
         * to travel. Their other states keep their other uses: a block a resource pack draws as a
         * portal in a few of its states only stays what it is in all the others.
         *
         * @param tag        the blocks
         * @param properties the properties the blocks must have, by name; empty for any state
         * @return this builder
         * @since 0.1.0
         */
        Builder portalBlocks(TagKey<BlockType> tag, Map<String, String> properties);

        /**
         * Adds the states of a block having some properties to those an entity stands in to travel.
         *
         * @param block      the block
         * @param properties the properties the block must have, by name; empty for any state
         * @return this builder
         * @since 0.1.0
         */
        Builder portalBlocks(TypedKey<BlockType> block, Map<String, String> properties);

        /**
         * Sets the block a portal block leaves behind once its portal closes. Required.
         *
         * @param block the block
         * @return this builder
         * @since 0.1.0
         */
        Builder closedBlock(BlockData block);

        /**
         * Adds a part of the portal blocks an entity must touch to stand in the portal, for the blocks
         * having the properties {@code when}; the first part whose properties a block has applies, and
         * the whole block when none does. Measured in blocks from the lowest corner of the block,
         * {@code 0} to {@code 1}.
         *
         * @param when the properties the block must have, by name; empty for any block
         * @param minX the lowest X of the part
         * @param minY the lowest Y of the part
         * @param minZ the lowest Z of the part
         * @param maxX the highest X of the part
         * @param maxY the highest Y of the part
         * @param maxZ the highest Z of the part
         * @return this builder
         * @since 0.1.0
         */
        Builder inside(Map<String, String> when, double minX, double minY, double minZ, double maxX, double maxY, double maxZ);

        /**
         * Builds the frames as upright rectangles of any size within bounds, standing along X or Z,
         * edged on their four sides, their corners left free. This or {@link #pattern} is required.
         *
         * @param frame sets the rectangle up
         * @return this builder
         * @since 0.1.0
         */
        Builder frame(Consumer<Frame> frame);

        /**
         * Builds the frames as a fixed grid of blocks. This or {@link #frame} is required.
         *
         * @param pattern sets the grid up
         * @return this builder
         * @since 0.1.0
         */
        Builder pattern(Consumer<Pattern> pattern);

        /**
         * Sets what opens an empty frame; nothing does by default.
         *
         * @param ignition sets it up
         * @return this builder
         * @since 0.1.0
         */
        Builder ignition(Consumer<Ignition> ignition);

        /**
         * Sets what completes the blocks of a frame one at a time; nothing does by default.
         *
         * @param filling sets it up
         * @return this builder
         * @since 0.1.0
         */
        Builder filling(Consumer<Filling> filling);

        /**
         * Adds where the portal leads from some worlds: the first link applying to the world of a
         * portal is followed. A portal with no link applying leads nowhere.
         *
         * @param link sets it up
         * @return this builder
         * @since 0.1.0
         */
        Builder link(Consumer<Link> link);

        /**
         * Sets where a traveller comes out when its link tells nowhere; nowhere by default.
         *
         * @param exit picks it
         * @return this builder
         * @since 0.1.0
         */
        Builder exit(Consumer<Exit> exit);

        /**
         * Sets how many game ticks an entity stands in a portal before it travels; none by default.
         *
         * @param ticks gives them for an entity, read on the thread owning it
         * @return this builder
         * @see PortalType#transitionTime(Entity)
         * @since 0.1.0
         */
        Builder transitionTime(ToIntFunction<Entity> ticks);

        /**
         * Sets how many game ticks an entity waits before a portal takes it again; none by default.
         *
         * @param ticks gives them for an entity, read on the thread owning it
         * @return this builder
         * @see PortalType#cooldown(Entity)
         * @since 0.1.0
         */
        Builder cooldown(ToIntFunction<Entity> ticks);

        /**
         * Sets the level event played where a frame opens: a sound and particles clients know by
         * their number. None by default.
         *
         * @param levelEvent the number of the event
         * @param data       what the event is given along with it
         * @param everyone   whether, in a world, every player hears it wherever they are; those
         *                   around otherwise
         * @return this builder
         * @since 0.1.0
         */
        Builder openEffect(int levelEvent, int data, Predicate<World> everyone);

        /**
         * Sets the level event a player coming out of a portal hears; none by default.
         *
         * @param levelEvent the number of the event
         * @param data       what the event is given along with it
         * @return this builder
         * @since 0.1.0
         */
        Builder arrivalEffect(int levelEvent, int data);

        /**
         * Sets how many game ticks the region around the point a traveller comes out at keeps
         * ticking; none by default.
         *
         * @param ticks the game ticks
         * @return this builder
         * @since 0.1.0
         */
        Builder arrivalTicket(int ticks);

        /**
         * {@return the type}, to {@linkplain PortalRegistry#register register}
         *
         * @throws IllegalStateException if a required piece is missing, or the pieces do not fit
         *                               together
         * @since 0.1.0
         */
        PortalType build();

        /**
         * An upright rectangle of any size within bounds, edged by frame blocks on its four sides.
         * Its inside holds only replaceable blocks or portal blocks of its type, and opens when it
         * holds no portal block.
         *
         * @since 0.1.0
         */
        @ApiStatus.NonExtendable
        interface Frame {

            /**
             * Adds the blocks of a tag to those edging a frame. Required.
             *
             * @param tag the blocks
             * @return this
             * @since 0.1.0
             */
            Frame blocks(TagKey<BlockType> tag);

            /**
             * Adds a block to those edging a frame.
             *
             * @param block the block
             * @return this
             * @since 0.1.0
             */
            Frame blocks(TypedKey<BlockType> block);

            /**
             * Adds the blocks of a tag to those an empty frame may hold, giving way to the portal
             * without breaking. Required.
             *
             * @param tag the blocks
             * @return this
             * @since 0.1.0
             */
            Frame replaceable(TagKey<BlockType> tag);

            /**
             * Adds a block to those an empty frame may hold.
             *
             * @param block the block
             * @return this
             * @since 0.1.0
             */
            Frame replaceable(TypedKey<BlockType> block);

            /**
             * Sets how wide the inside may be. Required.
             *
             * @param min the narrowest, at least {@code 1}
             * @param max the widest, at least {@code min}
             * @return this
             * @since 0.1.0
             */
            Frame width(int min, int max);

            /**
             * Sets how high the inside may be. Required.
             *
             * @param min the lowest, at least {@code 1}
             * @param max the highest, at least {@code min}
             * @return this
             * @since 0.1.0
             */
            Frame height(int min, int max);

            /**
             * Sets the portal block put inside an opening frame, the same whatever way it stands.
             * This or {@link #portal(BlockData, BlockData)} is required.
             *
             * @param block the portal block
             * @return this
             * @since 0.1.0
             */
            Frame portal(BlockData block);

            /**
             * Sets the portal blocks put inside an opening frame: one for a frame standing along X,
             * one for a frame standing along Z. What tells them apart tells which way a portal block
             * of the world stands: their block when they differ, otherwise the values their
             * properties differ in.
             *
             * @param alongX the portal block of a frame standing along X
             * @param alongZ the portal block of a frame standing along Z
             * @return this
             * @since 0.1.0
             */
            Frame portal(BlockData alongX, BlockData alongZ);

            /**
             * Sets whether a portal closes once a block of its frame breaks; it does not by default.
             *
             * @param closes whether it does
             * @return this
             * @since 0.1.0
             */
            Frame closesWithFrame(boolean closes);
        }

        /**
         * A fixed grid of blocks, each character of its rows standing for what its key tells. A space
         * stands for any block.
         *
         * <p>Laid flat, the rows run from north to south and their characters from west to east;
         * upright, the rows run from the top down and their characters from west to east, or, turned
         * a quarter, from north to south. With {@link #rotates}, the grid is also tried turned by
         * every quarter around the vertical axis, the sides and axes its properties name turning
         * with it.</p>
         *
         * @since 0.1.0
         */
        @ApiStatus.NonExtendable
        interface Pattern {

            /**
             * Sets the rows of the grid. Required.
             *
             * @param rows the rows
             * @return this
             * @since 0.1.0
             */
            Pattern rows(String... rows);

            /**
             * Sets whether the grid stands upright rather than lies flat; it lies flat by default.
             *
             * @param upright whether it stands upright
             * @return this
             * @since 0.1.0
             */
            Pattern upright(boolean upright);

            /**
             * Sets whether the grid is tried turned by every quarter; it is not by default.
             *
             * @param rotates whether it is
             * @return this
             * @since 0.1.0
             */
            Pattern rotates(boolean rotates);

            /**
             * Makes a character stand for a block of the frame.
             *
             * @param symbol     the character, not a space
             * @param tag        the blocks it may be
             * @param properties what a block must have to belong to the frame, by name
             * @param complete   what a block must have for the frame to be complete, by name
             * @return this
             * @since 0.1.0
             */
            Pattern frameCell(char symbol, TagKey<BlockType> tag, Map<String, String> properties, Map<String, String> complete);

            /**
             * Makes a character stand for a block of the frame, of one kind.
             *
             * @param symbol     the character, not a space
             * @param block      the block it may be
             * @param properties what the block must have to belong to the frame, by name
             * @param complete   what the block must have for the frame to be complete, by name
             * @return this
             * @since 0.1.0
             */
            Pattern frameCell(char symbol, TypedKey<BlockType> block, Map<String, String> properties, Map<String, String> complete);

            /**
             * Makes a character stand for a block the portal fills, whatever it holds before.
             *
             * @param symbol the character, not a space
             * @return this
             * @since 0.1.0
             */
            Pattern portalCell(char symbol);

            /**
             * Sets the portal block put in the cells of the portal. Required.
             *
             * @param block the portal block
             * @return this
             * @since 0.1.0
             */
            Pattern portal(BlockData block);

            /**
             * Sets whether a portal closes once a block of its frame breaks; it does not by default.
             *
             * @param closes whether it does
             * @return this
             * @since 0.1.0
             */
            Pattern closesWithFrame(boolean closes);
        }

        /**
         * What opens an empty frame: a block appearing inside it, or an item used next to it. An item
         * used on a block opens the frame around the empty block in front of the face clicked, next to
         * a block of the frame; an item that can be damaged wears, any other is used up, unless the
         * player is in creative mode.
         *
         * @since 0.1.0
         */
        @ApiStatus.NonExtendable
        interface Ignition {

            /**
             * Sets the worlds frames open in; any by default.
             *
             * @param worlds the keys of the worlds
             * @return this
             * @since 0.1.0
             */
            Ignition worlds(Key... worlds);

            /**
             * Adds the blocks of a tag to those opening a frame by appearing inside it.
             *
             * @param tag the blocks
             * @return this
             * @since 0.1.0
             */
            Ignition blocks(TagKey<BlockType> tag);

            /**
             * Adds a block to those opening a frame by appearing inside it.
             *
             * @param block the block
             * @return this
             * @since 0.1.0
             */
            Ignition blocks(TypedKey<BlockType> block);

            /**
             * Adds items opening a frame.
             *
             * @param tag       the items
             * @param sound     the sound heard around, {@code null} for none
             * @param minPitch  the lowest pitch of the sound
             * @param maxPitch  the highest pitch of the sound
             * @param predicted {@code true} if the client of the player plays the sound itself: the
             *                  player does not hear it from the server
             * @return this
             * @since 0.1.0
             */
            Ignition item(TagKey<Item> tag, @Nullable TypedKey<SoundEventDefinition> sound, float minPitch, float maxPitch, boolean predicted);

            /**
             * Adds an item opening a frame.
             *
             * @param item      the item
             * @param sound     the sound heard around, {@code null} for none
             * @param minPitch  the lowest pitch of the sound
             * @param maxPitch  the highest pitch of the sound
             * @param predicted {@code true} if the client of the player plays the sound itself
             * @return this
             * @since 0.1.0
             */
            Ignition item(TypedKey<Item> item, @Nullable TypedKey<SoundEventDefinition> sound, float minPitch, float maxPitch, boolean predicted);
        }

        /**
         * What completes the blocks of a frame one at a time: an item used on a block of the frame
         * gives it properties, and is used up unless the player is in creative mode; the entities
         * standing where the block grows are lifted onto it. The frame opens once it is complete.
         *
         * @since 0.1.0
         */
        @ApiStatus.NonExtendable
        interface Filling {

            /**
             * Adds the items of a tag to those completing a block. Required.
             *
             * @param tag the items
             * @return this
             * @since 0.1.0
             */
            Filling items(TagKey<Item> tag);

            /**
             * Adds an item to those completing a block.
             *
             * @param item the item
             * @return this
             * @since 0.1.0
             */
            Filling items(TypedKey<Item> item);

            /**
             * Adds the blocks of a tag to those the items complete. Required.
             *
             * @param tag the blocks
             * @return this
             * @since 0.1.0
             */
            Filling blocks(TagKey<BlockType> tag);

            /**
             * Adds a block to those the items complete.
             *
             * @param block the block
             * @return this
             * @since 0.1.0
             */
            Filling blocks(TypedKey<BlockType> block);

            /**
             * Adds a property a completed block has. At least one is required.
             *
             * @param name  the name of the property
             * @param value the name of its value
             * @return this
             * @since 0.1.0
             */
            Filling property(String name, String value);

            /**
             * Sets the level event played where a block is completed; none by default.
             *
             * @param levelEvent the number of the event
             * @param data       what the event is given along with it
             * @return this
             * @since 0.1.0
             */
            Filling effect(int levelEvent, int data);
        }

        /**
         * Where the portal leads from some worlds: to a world, or where the traveller respawns.
         *
         * @since 0.1.0
         */
        @ApiStatus.NonExtendable
        interface Link {

            /**
             * Sets the worlds the link applies from; any by default.
             *
             * @param worlds the keys of the worlds
             * @return this
             * @since 0.1.0
             */
            Link from(Key... worlds);

            /**
             * Leads to a world. This or {@link #toRespawn()} is required.
             *
             * @param world the key of the world
             * @return this
             * @since 0.1.0
             */
            Link to(Key world);

            /**
             * Leads to the world of the respawn point of a player, the world players respawn in for
             * anything else. This or {@link #to(Key)} is required.
             *
             * @return this
             * @since 0.1.0
             */
            Link toRespawn();

            /**
             * Sets when the link may be taken, from the world left; always by default.
             *
             * @param allowed whether it may be taken from a world
             * @return this
             * @since 0.1.0
             */
            Link allowedWhen(Predicate<World> allowed);

            /**
             * Sets whether the credits roll for a player taking the link the first time; they do not
             * by default.
             *
             * @param credits whether they do
             * @return this
             * @see PortalType#rollsCredits(Player, World)
             * @since 0.1.0
             */
            Link rollsCredits(boolean credits);

            /**
             * Sets where a traveller taking the link comes out, in place of the exit of the type.
             *
             * @param exit picks it
             * @return this
             * @since 0.1.0
             */
            Link exit(Consumer<Exit> exit);
        }

        /**
         * Where a traveller comes out: one of its methods picks it, the last one called wins.
         *
         * @since 0.1.0
         */
        @ApiStatus.NonExtendable
        interface Exit {

            /**
             * Comes out of a portal of the same type near the point matching the one left, the
             * coordinates scaled by the worlds, building one when none stands there. Only for a type
             * whose frames are {@linkplain Builder#frame rectangles}.
             *
             * @param portal sets up how the portal is looked for, and built
             * @since 0.1.0
             */
            void linkedPortal(Consumer<LinkedPortal> portal);

            /**
             * Comes out at a set point, looking a set way.
             *
             * @param point sets the point up
             * @since 0.1.0
             */
            void fixedPoint(Consumer<FixedPoint> point);

            /**
             * Comes out where the traveller respawns: a player at their respawn point when it lies in
             * the world gone to, at the spawn of that world otherwise, keeping the way they look; any
             * other entity on the ground of the column of the spawn.
             *
             * @since 0.1.0
             */
            void spawn();
        }

        /**
         * How the portal a traveller comes out of is looked for, and built when none stands.
         *
         * <p>The portal blocks of the type are recorded as points of interest named {@link #poi} in
         * the region files of each world, so that one is found without loading the chunks around.</p>
         *
         * @since 0.1.0
         */
        @ApiStatus.NonExtendable
        interface LinkedPortal {

            /**
             * Sets the name the portal blocks are recorded under. Required.
             *
             * @param poi the name
             * @return this
             * @since 0.1.0
             */
            LinkedPortal poi(Key poi);

            /**
             * Sets how far around the point, along X and Z, a portal is looked for in a world of scale
             * {@code 1}; a world whose coordinates are scaled up looks as much less far. Required.
             *
             * @param blocks how far
             * @return this
             * @since 0.1.0
             */
            LinkedPortal searchRadius(int blocks);

            /**
             * Builds a portal when none stands around the point: where there is room for its frame on
             * solid ground, closest to the point, within {@code radius} blocks along X and Z; on a
             * floor built in the air when there is no such place. Nothing is built by default.
             *
             * @param frame  the block of the frame
             * @param floor  the block of the floor built in the air
             * @param room   the block filling the room cleared above the floor
             * @param width  how wide the portal is, within the bounds of the frames of the type
             * @param height how high the portal is, within the bounds of the frames of the type
             * @param radius how far around the point a place is looked for
             * @return this
             * @since 0.1.0
             */
            LinkedPortal create(BlockData frame, BlockData floor, BlockData room, int width, int height, int radius);

            /**
             * Adds the blocks of a tag to those a built portal may take the place of. At least one is
             * required to build.
             *
             * @param tag the blocks
             * @return this
             * @since 0.1.0
             */
            LinkedPortal replaceable(TagKey<BlockType> tag);

            /**
             * Adds a block to those a built portal may take the place of.
             *
             * @param block the block
             * @return this
             * @since 0.1.0
             */
            LinkedPortal replaceable(TypedKey<BlockType> block);

            /**
             * Sets where a floor built in the air stands: no lower than {@code lowest}, and at least
             * {@code headroom} blocks below the top of the world.
             *
             * @param lowest   the lowest it stands
             * @param headroom how far below the top of the world it stands at least
             * @return this
             * @since 0.1.0
             */
            LinkedPortal floorBounds(int lowest, int headroom);
        }

        /**
         * A set point a traveller comes out at, on a platform built for it.
         *
         * @since 0.1.0
         */
        @ApiStatus.NonExtendable
        interface FixedPoint {

            /**
             * Sets where any entity comes out. Required.
             *
             * @param x the X of the point
             * @param y the Y of the point
             * @param z the Z of the point
             * @return this
             * @since 0.1.0
             */
            FixedPoint at(double x, double y, double z);

            /**
             * Sets where a player comes out; at the point of any entity by default.
             *
             * @param x the X of the point
             * @param y the Y of the point
             * @param z the Z of the point
             * @return this
             * @since 0.1.0
             */
            FixedPoint playersAt(double x, double y, double z);

            /**
             * Sets the way the traveller looks once out, which keeps the way it looks up or down;
             * south by default.
             *
             * @param yaw the yaw
             * @return this
             * @since 0.1.0
             */
            FixedPoint yaw(float yaw);

            /**
             * Builds a square of floor blocks with room above it before the traveller comes out,
             * whenever building is allowed; the blocks in its way break with their drops. The traveller
             * comes out whether it could be built or not.
             *
             * @param floor  the block of the floor
             * @param room   the block filling the room above it
             * @param center the middle block of the floor
             * @param radius how far the square spreads from its middle, along X and Z
             * @param height how high the room above the floor is
             * @return this
             * @since 0.1.0
             */
            FixedPoint platform(BlockData floor, BlockData room, BlockPosition center, int radius, int height);
        }
    }
}
