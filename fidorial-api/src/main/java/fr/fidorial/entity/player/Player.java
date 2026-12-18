package fr.fidorial.entity.player;

import fr.fidorial.Server;
import fr.fidorial.command.CommandSender;
import fr.fidorial.command.CommandSource;
import fr.fidorial.entity.GameMode;
import fr.fidorial.entity.LivingEntity;
import fr.fidorial.entity.RespawnPoint;
import fr.fidorial.entity.player.profile.PlayerProfile;
import fr.fidorial.event.player.PlayerCloseInventoryEvent;
import fr.fidorial.event.player.PlayerJoinEvent;
import fr.fidorial.event.player.PlayerLoginAttemptEvent;
import fr.fidorial.event.player.PlayerOpenInventoryEvent;
import fr.fidorial.event.player.PlayerQuitEvent;
import fr.fidorial.inventory.BarrelInventory;
import fr.fidorial.inventory.ChestInventory;
import fr.fidorial.inventory.Container;
import fr.fidorial.inventory.CustomInventory;
import fr.fidorial.inventory.DispenserInventory;
import fr.fidorial.inventory.DoubleChestInventory;
import fr.fidorial.inventory.EnderChestInventory;
import fr.fidorial.inventory.HopperInventory;
import fr.fidorial.inventory.PlayerInventory;
import fr.fidorial.item.ItemStack;
import fr.fidorial.math.Location;
import fr.fidorial.messaging.PluginMessage;
import fr.fidorial.messaging.PluginMessenger;
import fr.fidorial.network.Connection;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.registry.data.Attribute;
import fr.fidorial.registry.keys.AttributeKeys;
import fr.fidorial.world.World;
import fr.fidorial.world.WorldManager;
import fr.fidorial.world.border.WorldBorder;
import fr.fidorial.world.portal.PortalEngine;
import fr.fidorial.world.portal.PortalType;
import net.kyori.adventure.bossbar.BossBarViewer;
import net.kyori.adventure.identity.Identified;
import net.kyori.adventure.identity.Identity;
import net.kyori.adventure.key.Key;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.object.ObjectContentsLike;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.Unmodifiable;
import org.jspecify.annotations.Nullable;

import java.net.InetAddress;
import java.util.List;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.SequencedCollection;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;

/**
 * Represents a player currently connected to the server.
 * <p>
 * A {@code Player} reference is not stable across the server lifecycle, as entering the
 * CONFIGURATION phase (see {@link #enterConfigurationPhase()}) discards the
 * underlying player and recreates it, which invalidates every reference held
 * before that point.
 * {@code Player} references should not be cached, as a reference obtained from an event or lookup is only
 * guaranteed valid for the duration of that call. Instead, re-fetch by UUID or name via
 * {@link PlayerManager#get(UUID)} or {@link PlayerManager#get(String)}.
 *
 * @since 0.1.0
 */
public interface Player extends LivingEntity, CommandSender, Identified, BossBarViewer, ObjectContentsLike {

    /**
     * Resends the command tree to the client, after permissions or registered commands changed.
     *
     * @since 0.1.0
     */
    void refreshCommands();

    /**
     * {@return the identity and skin of this player}
     *
     * @since 0.1.0
     */
    PlayerProfile profile();

    /**
     * Replaces the properties of this player's profile, such as the {@code textures} one carrying the skin,
     * and shows the change to the other players.
     *
     * <p>The uuid and the name do not change. The player's own client keeps showing the former skin until
     * it logs in again; everyone else sees the new one at once.</p>
     *
     * @param properties the new properties
     * @throws IllegalArgumentException if {@code properties} is null or contains null
     * @since 0.1.0
     */
    void setProfileProperties(List<PlayerProfile.Property> properties);

    /**
     * Gets the connection this player plays on.
     *
     * @return the connection
     * @since 0.1.0
     */
    Connection connection();

    /**
     * Gets the offline handle for this player's identity.
     *
     * @return the handle for this player's identity
     * @since 0.1.0
     */
    default OfflinePlayer offline() {
        return server().players().offline().of(this);
    }

    @Override
    default Identity identity() {
        return Identity.identity(this.uuid());
    }

    @Override
    default UUID uuid() {
        return profile().uuid();
    }

    @Override
    default String name() {
        return profile().name();
    }

    /**
     * Gets the address this player is connected from.
     *
     * @return the client address
     * @throws IllegalStateException if the connection has no resolvable IP address
     * @since 0.1.0
     */
    InetAddress address();

    /**
     * Gets the round-trip time between the server and this player's client.
     *
     * @return the round-trip time in milliseconds
     * @since 0.1.0
     */
    int ping();

    /**
     * Disconnects this player.
     *
     * @param reason the message shown on the disconnection screen
     * @since 0.1.0
     */
    void kick(Component reason);

    /**
     * Sends this player to another server, as {@code /transfer} does.
     *
     * <p>The client leaves this server on its own and connects to {@code host}:{@code port}, telling it
     * that it is being transferred. The target server must accept transfers,
     * or the player is turned away there.</p>
     *
     * @param host the hostname or IP address of the target server
     * @param port the port of the target server, from {@code 1} to {@code 65535}
     * @throws IllegalArgumentException if {@code host} is null or {@code port} is out of range
     * @since 0.1.0
     */
    void transfer(String host, int port);

    /**
     * Checks whether this player joined through a transfer from another server, rather than by
     * connecting directly.
     *
     * <p>Anything can claim to be a transfer: when it matters, check where the player comes from with
     * your own means.</p>
     *
     * @return {@code true} if the client announced a transfer when it connected
     * @since 0.1.0
     */
    boolean isTransferred();

    /**
     * The most bytes a cookie can hold, as the client allows.
     *
     * @since 0.1.0
     */
    int MAX_COOKIE_SIZE = 5120;

    /**
     * Stores a cookie on this player's client, replacing any cookie stored under the same key.
     *
     * <p>The client keeps its cookies for the current session only: they follow the player through
     * {@linkplain #transfer(String, int) transfers}, so the next server can {@linkplain #retrieveCookie(Key)
     * read them back}, and are lost when the player disconnects. The client can send back anything, so
     * sign a cookie (an HMAC with a secret shared by your servers, for instance) when you need to trust
     * it.</p>
     *
     * @param key     the identifier of the cookie
     * @param payload the content of the cookie, at most {@link #MAX_COOKIE_SIZE} bytes; it is copied
     * @throws IllegalArgumentException if {@code key} or {@code payload} is null, or if the payload is
     *                                  larger than {@link #MAX_COOKIE_SIZE} bytes
     * @since 0.1.0
     */
    void storeCookie(Key key, byte[] payload);

    /**
     * Asks this player's client for a cookie, stored by this server or by the one that transferred the
     * player here.
     *
     * <p>The future completes on the network thread: do not block it, and hand any work on the world over
     * to the right thread. To check a cookie before the player joins, use
     * {@link PlayerLoginAttemptEvent#retrieveCookie(Key, Consumer)}
     * instead.</p>
     *
     * @param key the identifier of the cookie
     * @return a future completed with the content of the cookie, or with an empty optional if the client
     * has none; it completes exceptionally if the player disconnects before answering
     * @throws IllegalArgumentException if {@code key} is null
     * @since 0.1.0
     */
    CompletableFuture<Optional<byte[]>> retrieveCookie(Key key);

    /**
     * Sends a plugin message to this player's client, or to the proxy in front of the server, which reads
     * it on the player's connection.
     *
     * <p>Any channel works, without declaring it first. The other side ignores the channels it does not
     * listen to: {@link #pluginChannels()} tells which ones it announced.</p>
     *
     * @param channel the channel
     * @param data    the content of the message, at most {@link PluginMessenger#MAX_SENT_SIZE} bytes; it is
     *                copied
     * @throws IllegalArgumentException if {@code channel} or {@code data} is null, if the data is too large,
     *                                  or if the channel is {@link PluginMessenger#REGISTER} or
     *                                  {@link PluginMessenger#UNREGISTER}
     * @see PluginMessage#reply(byte[])
     * @since 0.1.0
     */
    void sendPluginMessage(Key channel, byte[] data);

    /**
     * Gets the channels this player's client, and the proxy in front of the server, announced they listen
     * to.
     *
     * @return the channels, as they are now
     * @since 0.1.0
     */
    Set<Key> pluginChannels();

    /**
     * Gets the brand the client announced: the name it gives itself, such as that of its mod loader.
     *
     * @return the brand, or empty if the client did not announce one
     * @since 0.1.0
     */
    Optional<String> clientBrand();

    /**
     * {@return the inventory this player carries; call {@link #updateInventory()} after changing it}
     *
     * @since 0.1.0
     */
    PlayerInventory inventory();

    /**
     * {@return the ender chest of this player, all {@value EnderChestInventory#SIZE} of its slots,
     * those of the rows they do not see included}
     *
     * @see #enderChestRows()
     * @since 0.1.0
     */
    EnderChestInventory enderChest();

    /**
     * Gets how many rows of their ender chest this player sees when they open it.
     *
     * <p>It is the most rows one of the {@code fidorial.enderchest.rows.<one|two|three|four|five|six>}
     * permissions granted to the player gives, fewer than the default included; a player granted
     * none of them sees the default rows of the server configuration,
     * {@value EnderChestInventory#DEFAULT_ROWS} unless changed.</p>
     *
     * @return the rows, from {@code 1} to {@value EnderChestInventory#MAX_ROWS}
     * @since 0.1.0
     */
    int enderChestRows();

    /**
     * @return the hotbar slot ({@code 0}-{@code 8}) currently selected by this player
     * @since 0.1.0
     */
    int selectedSlot();

    /**
     * @param slot the hotbar slot to select, {@code 0}-{@code 8}
     * @throws IllegalArgumentException if {@code slot} is out of {@code [0, 8]}
     * @since 0.1.0
     */
    void setSelectedSlot(int slot);

    /**
     * {@return the movement keys this player is holding, as last reported by their client}
     *
     * @since 0.1.0
     */
    PlayerInput input();

    /**
     *
     * {@return how high above their feet this player's eyes are, lower while sneaking}
     */
    double eyeHeight();

    /**
     * {@return how far this player fell since it last stood on the ground, in blocks}
     *
     * <p>Landing hurts the player once it fell more than three blocks, a point of damage for each
     * block beyond. Flying resets it, water breaks the fall, lava halves it.</p>
     *
     * @since 0.1.0
     */
    double fallDistance();

    /**
     * Sets how far this player fell, as if it had fallen from that high above: {@code 0} spares it
     * the damage of the fall it is in, right after a teleport for instance. Change it from the thread
     * owning the player.
     *
     * @param fallDistance the distance, in blocks; a negative one counts as {@code 0}
     * @throws IllegalArgumentException if {@code fallDistance} is not finite
     * @since 0.1.0
     */
    void setFallDistance(double fallDistance);

    /**
     * Changes the base value of an attribute for this player.
     *
     * <p>The player's client applies it at once: a {@link AttributeKeys#MOVEMENT_SPEED movement speed} of
     * {@code 0} stops them from walking, a {@link AttributeKeys#BLOCK_INTERACTION_RANGE block interaction
     * range} of {@code 0} from reaching any block. The value is kept until it is
     * {@linkplain #resetAttributeBase(TypedKey) reset} or the player disconnects, including across respawns
     * and world changes. The client clamps it to the range of the attribute.</p>
     *
     * @param attribute the attribute, see {@link AttributeKeys}
     * @param base      the new base value
     * @throws IllegalArgumentException if the attribute does not exist or {@code base} is not finite
     * @since 0.1.0
     */
    void setAttributeBase(TypedKey<Attribute> attribute, double base);

    /**
     * Gives an attribute back the base value a vanilla player has.
     *
     * <p>Does nothing when the base value was not {@linkplain #setAttributeBase(TypedKey, double) changed}.</p>
     *
     * @param attribute the attribute, see {@link AttributeKeys}
     * @throws IllegalArgumentException if the attribute does not exist
     * @since 0.1.0
     */
    void resetAttributeBase(TypedKey<Attribute> attribute);

    /**
     * Returns the base value set for an attribute.
     *
     * @param attribute the attribute, see {@link AttributeKeys}
     * @return the value given to {@link #setAttributeBase(TypedKey, double)}, or empty when the attribute has
     * the base value a vanilla player has
     * @since 0.1.0
     */
    OptionalDouble attributeBase(TypedKey<Attribute> attribute);

    /**
     * @return the stack in the currently {@linkplain #selectedSlot() selected} hotbar slot,
     * never {@code null} ({@link ItemStack#EMPTY} when nothing is held)
     * @since 0.1.0
     */
    default ItemStack heldItem() {
        return inventory().get(selectedSlot());
    }

    /**
     * Replaces the stack in the currently {@linkplain #selectedSlot() selected} hotbar slot.
     *
     * @param stack the new stack, {@code null} is normalized to {@link ItemStack#EMPTY}
     * @since 0.1.0
     */
    default void setHeldItem(final @Nullable ItemStack stack) {
        inventory().set(selectedSlot(), stack);
    }

    /**
     * {@return the experience level of this player}, the number shown above the experience bar
     *
     * @since 0.1.0
     */
    int experienceLevel();

    /**
     * {@return how far this player is towards the next level}, from {@code 0} to {@code 1}
     * excluded: how full the experience bar is
     *
     * @since 0.1.0
     */
    float experienceProgress();

    /**
     * {@return every experience point this player gained since they last lost their experience}
     *
     * @since 0.1.0
     */
    int totalExperience();

    /**
     * {@return how many experience points take this player from their level to the next}
     *
     * <p>As in Vanilla: {@code 7 + 2 * level} below level 15, {@code 37 + 5 * (level - 15)} below
     * level 30, {@code 112 + 9 * (level - 30)} from there on.</p>
     *
     * @since 0.1.0
     */
    int experienceForNextLevel();

    /**
     * Gives this player experience points, or takes some with a negative amount; the level follows.
     *
     * @param points how many experience points to give
     * @since 0.1.0
     */
    void giveExperience(int points);

    /**
     * Gives this player whole levels, or takes some with a negative amount; the experience bar
     * stays as full as it was. Every fifth level reached rings.
     *
     * @param levels how many levels to give
     * @since 0.1.0
     */
    void giveExperienceLevels(int levels);

    /**
     * Sets the experience of this player.
     *
     * @param level    the experience level, not negative
     * @param progress how far towards the next level, from {@code 0} to {@code 1} excluded
     * @throws IllegalArgumentException if {@code level} is negative
     * @since 0.1.0
     */
    void setExperience(int level, float progress);

    /**
     * {@return the current game mode of this player}
     *
     * @since 0.1.0
     */
    GameMode gameMode();

    /**
     * Changes the game mode of this player.
     *
     * @param gameMode the new game mode
     * @since 0.1.0
     */
    void setGameMode(GameMode gameMode);

    /**
     * {@return the abilities of this player}
     *
     * @since 0.1.0
     */
    PlayerAbilities abilities();

    /**
     * Changes the abilities of this player, on its own thread.
     *
     * @param abilities the new abilities
     * @return a future completing with {@code true} once applied, or {@code false} if the player was removed
     * @since 0.1.0
     */
    CompletableFuture<Boolean> setAbilities(PlayerAbilities abilities);

    /**
     * @return {@code true} while this player is dead and still on the respawn screen
     * @since 0.1.0
     */
    boolean isAwaitingRespawn();

    /**
     * {@return {@code true} once this player watched the credits}: they roll the first time the
     * player steps into a portal whose type
     * {@linkplain PortalType#rollsCredits rolls them}, never again
     * afterwards. Saved with the data of the player.
     *
     * @see PortalEngine#rollCredits
     * @since 0.1.0
     */
    boolean hasSeenCredits();

    /**
     * Marks this player as having watched the credits, or not: a player who has not rolls them the
     * next time they step into a portal whose type rolls them.
     *
     * @param seen {@code true} to keep the credits from rolling for this player
     * @since 0.1.0
     */
    void setSeenCredits(boolean seen);

    /**
     * {@return {@code true} while the credits roll for this player}: they stay where they are, out of
     * reach, until their client closes the credits and they go through the portal they stepped
     * into
     *
     * @since 0.1.0
     */
    boolean isWatchingCredits();

    /**
     * Respawns this player, exactly as if they had clicked the button on the death screen.
     *
     * <p>The respawn is queued on the region owning the player and happens on the next tick, so it
     * is safe to call from a {@code PlayerDeathEvent} listener to skip the death screen entirely.
     * The player comes back at their {@linkplain #respawnPoint() respawn point}, or at the world
     * spawn when they have none, and a {@code PlayerRespawnEvent} is fired as usual.</p>
     *
     * @return a future completing with {@code true} once the player has actually been moved to
     * their respawn point, or {@code false} if the respawn was refused (the player is not waiting to
     * respawn or has left the server) or the move to the respawn point failed
     * @since 0.1.0
     */
    CompletableFuture<Boolean> respawn();

    /**
     * @return where this player respawns, or {@code null} when they use the world spawn
     * @since 0.1.0
     */
    @Nullable RespawnPoint respawnPoint();

    /**
     * Sets where this player respawns. The point is saved with the rest of their data and restored
     * on their next login.
     *
     * @param point the point to respawn at, or {@code null} to fall back to the world spawn
     * @since 0.1.0
     */
    void setRespawnPoint(@Nullable RespawnPoint point);

    /**
     * @param world    the world to respawn in
     * @param location the position to respawn at
     * @since 0.1.0
     */
    default void setRespawnPoint(final World world, final Location location) {
        setRespawnPoint(new RespawnPoint(world, location));
    }

    /**
     * @param location the position to respawn at, in the player's current world
     * @since 0.1.0
     */
    default void setRespawnPoint(final Location location) {
        setRespawnPoint(new RespawnPoint(world(), location));
    }

    /**
     * The border a plugin shows this player in place of the {@linkplain World#worldBorder() border
     * of their world}.
     *
     * @return the border given with {@link #setWorldBorder(WorldBorder)}, empty when this player
     * sees the border of their world
     * @since 0.1.0
     */
    Optional<WorldBorder> worldBorder();

    /**
     * Shows this player a border in place of the {@linkplain World#worldBorder() border of their
     * world}, and every later change of it. Several players may be shown the same border.
     *
     * <p>The border is only drawn by the client of this player, which keeps them from walking
     * through it: the server still hurts them and refuses their block edits outside the border of
     * their world alone. It stays when they change worlds, until it is replaced or taken back.</p>
     *
     * @param border a border from {@link WorldManager#createWorldBorder()}, or
     *               {@code null} to show this player the border of their world again
     * @throws IllegalArgumentException if {@code border} is the border of a world, or was not made
     *                                  by this server
     * @since 0.1.0
     */
    void setWorldBorder(@Nullable WorldBorder border);

    /**
     * {@return the border this player sees}: the one {@linkplain #setWorldBorder(WorldBorder) given
     * to them}, otherwise the {@linkplain World#worldBorder() border of their world}
     *
     * @since 0.1.0
     */
    default WorldBorder effectiveWorldBorder() {
        return worldBorder().orElseGet(() -> world().worldBorder());
    }

    /**
     * Switches this player's connection state from PLAY to CONFIGURATION.
     * Useful for resending data synced during the CONFIGURATION phase.
     *
     * @apiNote This removes the player from the world fully and creates them anew,
     * firing {@link PlayerQuitEvent}, {@link PlayerJoinEvent}, and saving their data to disk.
     * Any reference to this {@link Player} held before this call should be considered stale.
     * @return a future completing with {@code true} once the player's data is saved and the client
     * has been told to switch, or {@code false} if the player is already switching, not in play,
     * or cannot be switched
     * @since 0.1.0
     */
    CompletableFuture<Boolean> enterConfigurationPhase();

    /**
     * Updates the player's inventory on the client side.
     *
     * <p>This is useful when the server has changed the inventory contents, and the client needs to be
     * informed of those changes. This method should be called after any modifications to the player's
     * inventory, such as adding or removing items, to ensure that the client sees the correct state.
     *
     * @since 0.1.0
     */
    void updateInventory();

    /**
     * Closes the window this player has open on top of their inventory, firing a
     * {@link PlayerCloseInventoryEvent} for the reason {@link PlayerCloseInventoryEvent.Reason#PLUGIN
     * PLUGIN}, or else their inventory screen; what the cursor holds goes back into their
     * inventory.
     *
     * <p>Must be called on the thread of the player.</p>
     *
     * @since 0.1.0
     */
    void closeInventory();

    /**
     * Opens {@code inventory} for this player under its usual title, over whatever window they had
     * open, unless a {@link PlayerOpenInventoryEvent} listener cancels it.
     *
     * <p>Must be called on the thread of the player.</p>
     *
     * @param inventory the inventory to show
     * @return {@code true} when the window opened
     * @throws IllegalArgumentException if no window shows such an inventory
     * @see #openInventory(Container, Component)
     * @since 0.1.0
     */
    boolean openInventory(Container inventory);

    /**
     * Opens {@code inventory} for this player under {@code title}, over whatever window they had
     * open, unless a {@link PlayerOpenInventoryEvent} listener cancels it. The window depends on
     * the inventory:
     *
     * <ul>
     *     <li>a {@link CustomInventory}, from {@link Server#createInventory(int, Component)}: its
     *     rows;</li>
     *     <li>the {@link EnderChestInventory} of a player, this one or another: the rows its player
     *     sees, the default rows of the server when they are not online; the window closes as its
     *     player leaves;</li>
     *     <li>a {@link ChestInventory}, a {@link DoubleChestInventory}, a {@link BarrelInventory}, a
     *     {@link HopperInventory} or a {@link DispenserInventory}: the window of its block, opened
     *     from afar. It stays open wherever this player goes, until the block is gone or its chunk
     *     unloaded.</li>
     * </ul>
     *
     * <p>Must be called on the thread of the player.</p>
     *
     * @param inventory the inventory to show
     * @param title     the title of the window
     * @return {@code true} when the window opened
     * @throws IllegalArgumentException if no window shows such an inventory, such as a
     *                                  {@link PlayerInventory}, or the block it belongs to is gone or
     *                                  its chunk not loaded
     * @since 0.1.0
     */
    boolean openInventory(Container inventory, Component title);

    /**
     * {@return what the window this player has open shows above their inventory, such as a
     * {@link CustomInventory} or the slots of a chest; empty when they have no window open but
     * their own inventory}
     *
     * @since 0.1.0
     */
    Optional<Container> openedInventory();

    /**
     * {@return the active post effects, in order}
     *
     * @since 0.1.0
     */
    @Unmodifiable
    @Contract(pure = true)
    List<Key> activePostEffects();

    /**
     * Replaces the currently active post effects.
     *
     * @param effects the post effect keys, in order
     * @return a future completing with {@code true} if the active post effects changed, or {@code false} if
     * they were already {@code effects}, the change was cancelled, or the player left first
     * @since 0.1.0
     */
    CompletableFuture<Boolean> setActivePostEffects(SequencedCollection<Key> effects);

    /**
     * Activates a post effect if it is not already active, adding it to the end of the list.
     *
     * @param effect the post effect key
     * @return a future completing with {@code true} if it was activated, or {@code false} if it was
     * already active, the change was cancelled, or the player left first
     * @since 0.1.0
     */
    CompletableFuture<Boolean> activatePostEffect(Key effect);

    /**
     * Deactivates a post effect if it is active.
     *
     * @param effect the post effect key
     * @return a future completing with {@code true} if it was deactivated, or {@code false} if it was not
     * active, the change was cancelled, or the player left first
     * @since 0.1.0
     */
    CompletableFuture<Boolean> deactivatePostEffect(Key effect);

    /**
     * Deactivates every active post effect.
     *
     * @return a future completing with {@code true} if any post effect was deactivated, or {@code false} if
     * none were active, the change was cancelled, or the player left first
     * @since 0.1.0
     */
    CompletableFuture<Boolean> clearActivePostEffects();

    @Override
    default CommandSource commandSource() {
        return CommandSource.of(this)
                .as(this)
                .at(this.location());
    }
}
