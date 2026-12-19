package fr.fidorial.entity;

import fr.fidorial.Server;
import fr.fidorial.event.player.PlayerTeleportEvent;
import fr.fidorial.math.Location;
import fr.fidorial.scheduler.SchedulerSource;
import fr.fidorial.world.ChunkPos;
import fr.fidorial.world.World;
import fr.fidorial.world.portal.PortalType;
import net.kyori.adventure.sound.Sound;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.event.HoverEvent;
import net.kyori.adventure.text.event.HoverEventSource;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * Anything living in a {@link World}: players, mobs, items, projectiles.
 *
 * <p>An entity is bound to the region thread owning its chunk. Read its state freely, but change it
 * from that thread, through {@link SchedulerSource#execute(Runnable)} when
 * needed: once the entity is in its world, a change from another thread throws an
 * {@link IllegalStateException}. A teleport, or any change returning a
 * {@link CompletableFuture}, goes to that thread by itself.</p>
 *
 * @since 0.1.0
 */
public interface Entity extends HoverEventSource<HoverEvent.ShowEntity>, Sound.Emitter, Sound.Source.Provider, SchedulerSource {

    /**
     * {@return the network identifier of this entity, unique while the server runs}
     *
     * @since 0.1.0
     */
    int entityId();

    /**
     * {@return the persistent identity of this entity}
     *
     * @since 0.1.0
     */
    UUID uuid();

    /**
     * {@return the name shown for this entity, its custom name or its type name}
     *
     * @since 0.1.0
     */
    Component displayName();

    /**
     * {@return the type of this entity}
     *
     * @since 0.1.0
     */
    EntityType type();

    /**
     * {@return the world this entity is in}
     *
     * @since 0.1.0
     */
    World world();

    /**
     * {@return the current position and orientation of this entity}
     *
     * @since 0.1.0
     */
    Location location();

    /**
     * {@return the position of the chunk holding this entity}
     *
     * @since 0.1.0
     */
    default ChunkPos chunk() {
        return location().chunk();
    }

    /**
     * {@return the server this entity belongs to}
     *
     * @since 0.1.0
     */
    Server server();

    /**
     * {@return {@code true} once this entity has left its world for good}
     *
     * @since 0.1.0
     */
    boolean isRemoved();

    /**
     * Removes this entity from its world for good.
     *
     * @since 0.1.0
     */
    void remove();

    /**
     * Teleports this entity to the given location, moving it to the {@linkplain Location#world() world of the
     * location} when that is not its current {@linkplain #world() world}, as a plugin does: the same as
     * {@link #teleport(Location, TeleportCause)} with {@link TeleportCause#PLUGIN}.
     *
     * @param location the destination position and orientation
     * @return a future completing with {@code true} if the teleport happened, {@code false} if it was
     * refused (for example because the entity has been {@linkplain #isRemoved() removed})
     * @since 0.1.0
     */
    default CompletableFuture<Boolean> teleport(final Location location) {
        return teleport(location, TeleportCause.PLUGIN);
    }

    /**
     * Teleports this entity to the given location, moving it to the {@linkplain Location#world() world of the
     * location} when that is not its current {@linkplain #world() world}.
     *
     * <p>A player is teleported only once a {@link PlayerTeleportEvent} was fired, which may refuse the
     * teleport or change where it leads.</p>
     *
     * @param location the destination position and orientation
     * @param cause    what teleports this entity
     * @return a future completing with {@code true} if the teleport happened, {@code false} if it was
     * refused (for example because the entity has been {@linkplain #isRemoved() removed}, the world of
     * the location is being unloaded, or a listener cancelled the teleport of a player)
     * @since 0.1.0
     */
    CompletableFuture<Boolean> teleport(Location location, TeleportCause cause);

    /**
     * Teleports this entity within its current world, keeping its orientation.
     *
     * @param x the destination x coordinate
     * @param y the destination y coordinate
     * @param z the destination z coordinate
     * @return a future completing with {@code true} if the teleport happened, {@code false} if it was refused
     * @since 0.1.0
     */
    default CompletableFuture<Boolean> teleport(final double x, final double y, final double z) {
        return teleport(location().with(x, y, z));
    }

    /**
     * Teleports this entity to another entity, moving worlds when needed.
     *
     * @param target the entity to teleport to
     * @return a future completing with {@code true} if the teleport happened, {@code false} if it was refused
     * @since 0.1.0
     */
    default CompletableFuture<Boolean> teleport(final Entity target) {
        return teleport(target.location());
    }

    /**
     * {@return the velocity of this entity along the x axis, in blocks per tick}
     *
     * <p>The client of a player moves it: the velocity of a player is its last move, as its client
     * told it. An entity the server does not move has none.</p>
     *
     * @since 0.1.0
     */
    double velocityX();

    /**
     * {@return the velocity of this entity along the y axis, in blocks per tick}, upwards when
     * positive
     *
     * @see #velocityX()
     * @since 0.1.0
     */
    double velocityY();

    /**
     * {@return the velocity of this entity along the z axis, in blocks per tick}
     *
     * @see #velocityX()
     * @since 0.1.0
     */
    double velocityZ();

    /**
     * Gives this entity a velocity, which it then follows as when it moves by itself. The client of a
     * player takes it over: {@code setVelocity(0, 0, 0)} stops a player falling, right after a
     * teleport for instance. An entity the server does not move keeps still. Change it from the thread
     * owning the entity.
     *
     * @param x the velocity along the x axis, in blocks per tick
     * @param y the velocity along the y axis, in blocks per tick, upwards when positive
     * @param z the velocity along the z axis, in blocks per tick
     * @throws IllegalArgumentException if a component is not finite
     * @since 0.1.0
     */
    void setVelocity(double x, double y, double z);

    /**
     * {@return how many game ticks this entity still waits before a portal takes it}
     *
     * <p>An entity coming out of a portal waits the {@linkplain PortalType#cooldown(Entity) cooldown}
     * of its type, and standing in a portal while it waits starts it over: it only travels again once
     * it stepped out of the portal long enough. Saved with the entities of a chunk; a player joining
     * waits none.</p>
     *
     * @since 0.1.0
     */
    int portalCooldown();

    /**
     * Sets how many game ticks this entity waits before a portal takes it. Change it from the thread
     * owning the entity.
     *
     * @param ticks the cooldown, {@code 0} to let portals take it right away
     * @throws IllegalArgumentException if {@code ticks} is negative
     * @since 0.1.0
     */
    void setPortalCooldown(int ticks);

    /**
     * {@return {@code true} while this entity waits its {@linkplain #portalCooldown() portal
     * cooldown}}
     *
     * @since 0.1.0
     */
    default boolean isOnPortalCooldown() {
        return portalCooldown() > 0;
    }
}
