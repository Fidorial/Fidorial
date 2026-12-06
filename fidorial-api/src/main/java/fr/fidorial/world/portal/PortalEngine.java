package fr.fidorial.world.portal;

import fr.fidorial.entity.Entity;
import fr.fidorial.entity.player.Player;
import fr.fidorial.event.portal.EntityPortalEnterEvent;
import fr.fidorial.event.portal.EntityPortalReadyEvent;
import fr.fidorial.event.portal.PlayerCreditsEvent;
import fr.fidorial.event.portal.PortalCloseEvent;
import fr.fidorial.event.portal.PortalOpenEvent;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.registry.GameRegistries;
import fr.fidorial.service.ServiceRegistry;
import fr.fidorial.world.BlockFace;
import fr.fidorial.world.World;
import fr.fidorial.world.block.BlockData;
import org.jspecify.annotations.Nullable;

import java.util.Optional;
import java.util.concurrent.CompletableFuture;

/**
 * The portal simulation, registered as a {@linkplain ServiceRegistry service}: what every portal
 * shares, whatever its {@link PortalType}.
 *
 * <p>The engine finds the entities standing in a portal block, counts the game ticks they wait
 * there, and once they waited {@linkplain PortalType#transitionTime long enough}, asks the type of
 * the portal where they go and hands them over to the other side, firing the events of
 * {@link fr.fidorial.event.portal} on the way. It opens and closes the portals the types ask for,
 * and passes them the items used on blocks and the blocks changing.</p>
 *
 * <p>The types in effect are those of the {@link PortalRegistry}, through
 * {@link GameRegistries#portals()}.</p>
 *
 * @since 0.1.0
 */
public interface PortalEngine {

    /**
     * Looks for a frame holding a block, of any type in effect: the first type finding one wins.
     *
     * @param world    the world
     * @param position a block of the frame, or of the portal it opens
     * @return the frame, empty when the blocks make none
     * @since 0.1.0
     */
    Optional<PortalFrame> findFrame(World world, BlockPosition position);

    /**
     * Gets the open portal holding a portal block.
     *
     * @param world    the world
     * @param position the portal block
     * @return the frame, empty when the block is no portal block, or the portal around it is not open
     * @since 0.1.0
     */
    Optional<PortalFrame> portalAt(World world, BlockPosition position);

    /**
     * Opens a frame: it is looked at again, and must still stand, be
     * {@linkplain PortalFrame#isComplete() complete} and not open yet; a {@link PortalOpenEvent} is
     * fired, then the {@linkplain PortalType#portalBlock portal blocks} of its type take the place of the
     * blocks inside, those an empty frame of the type may hold giving way quietly, the others breaking
     * and dropping what they drop; the type is then {@linkplain PortalType#opened told}.
     *
     * <p>Runs on the thread of the region owning the blocks of the portal.</p>
     *
     * @param frame  the frame
     * @param opener the entity opening it, {@code null} for none
     * @return {@code false} if the frame no longer stands or is not complete, a listener cancelled the
     *         event, or the calling thread does not own the blocks of the portal
     * @since 0.1.0
     */
    boolean open(PortalFrame frame, @Nullable Entity opener);

    /**
     * Closes the portal a portal block belongs to: fires a {@link PortalCloseEvent}, then every portal
     * block of the same type joined to it leaves the {@linkplain PortalType#closedBlock block} its type
     * tells in its place.
     *
     * <p>Runs on the thread of the region owning the blocks of the portal.</p>
     *
     * @param world    the world
     * @param position one of the portal blocks
     * @param cause    the block whose change closes the portal, {@code null} for none
     * @return {@code false} if the block is no portal block, a listener cancelled the event, or the
     *         calling thread does not own the block
     * @since 0.1.0
     */
    boolean close(World world, BlockPosition position, @Nullable BlockPosition cause);

    /**
     * Sends an entity through a portal now, as if it had waited long enough in it: its cooldown is
     * set, an {@link EntityPortalReadyEvent} is fired, its exit is worked out by the type of the
     * portal block at {@code position}, then it travels.
     *
     * @param entity   the entity
     * @param position the portal block it goes in through, in its world
     * @return a future completed with {@code true} once the entity came out on the other side, with
     *         {@code false} when it did not travel: no portal block there, nowhere to go, a listener
     *         stopping it, no exit, or the entity removed meanwhile
     * @since 0.1.0
     */
    CompletableFuture<Boolean> travel(Entity entity, BlockPosition position);

    /**
     * Tells the engine an entity stands in a portal block on this tick: it starts or keeps counting the
     * time it spends in the portal, and fires an {@link EntityPortalEnterEvent} on the first tick. An
     * entity waiting its {@linkplain Entity#portalCooldown() cooldown} only starts that cooldown over.
     * A player who has not {@linkplain Player#hasSeenCredits() seen the credits} watches them instead,
     * through {@link #rollCredits}, when the type of the portal {@linkplain PortalType#rollsCredits
     * rolls them}.
     *
     * <p>Called from the thread owning the entity.</p>
     *
     * @param entity   the entity
     * @param position the portal block it stands in, in its world
     * @since 0.1.0
     */
    void entityInside(Entity entity, BlockPosition position);

    /**
     * Runs a game tick of the portals of an entity: its cooldown counts down, the time it spent in a
     * portal grows or shrinks, and it travels once it waited long enough. The built-in engine then
     * looks for the portal blocks the entity stands in, as their types
     * {@linkplain PortalType#touches tell}.
     *
     * <p>The server calls it on every game tick of every entity, from the thread owning it.</p>
     *
     * @param entity the entity
     * @since 0.1.0
     */
    void tick(Entity entity);

    /**
     * Called after a block of a loaded chunk changed: every type in effect is
     * {@linkplain PortalType#blockChanged told}.
     *
     * <p>The server calls it on the thread of the region owning the block.</p>
     *
     * @param world    the world
     * @param position the block
     * @param previous what the block was
     * @param current  what the block is now
     * @since 0.1.0
     */
    void blockChanged(World world, BlockPosition position, BlockData previous, BlockData current);

    /**
     * Uses the item a player holds on a block: the types in effect are
     * {@linkplain PortalType#useItem asked} in turn, until one does something with it.
     *
     * <p>The server calls it when a player uses an item on a block, before trying to place a block
     * out of the item.</p>
     *
     * @param player   the player
     * @param slot     the slot of the {@linkplain Player#inventory() inventory} of the player holding
     *                 the item
     * @param position the block the item is used on
     * @param face     the face of that block the player clicked
     * @return {@code true} if a type did something with the item, and nothing else should be done with
     *         it
     * @since 0.1.0
     */
    boolean useItem(Player player, int slot, BlockPosition position, BlockFace face);

    /**
     * Rolls the credits for a player stepping into a portal: fires a {@link PlayerCreditsEvent},
     * then the player {@linkplain Player#hasSeenCredits() has seen the credits}, and stays where they
     * are, out of reach, until their client closes them and {@link #closeCredits} sends them through
     * the portal.
     *
     * <p>Runs on the thread owning the player.</p>
     *
     * @param player the player
     * @param portal the portal block they step into, in their world
     * @return {@code true} if the credits roll; {@code false} if the block is no portal block, the
     *         player is already watching them, may not use a portal, or a listener cancelled the event
     * @since 0.1.0
     */
    boolean rollCredits(Player player, BlockPosition portal);

    /**
     * Brings a player back from the credits: they go through the portal they stepped into, firing the
     * events of any travel, keeping everything they have. The server calls it once the client of the
     * player closed the credits.
     *
     * @param player the player
     * @return a future completed with {@code true} once the player came out, with {@code false} when
     *         they were not watching the credits or did not travel: they then stay where they are
     * @since 0.1.0
     */
    CompletableFuture<Boolean> closeCredits(Player player);
}
