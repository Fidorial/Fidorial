package fr.fidorial.world.border;

import fr.fidorial.entity.player.Player;
import fr.fidorial.math.Position;
import fr.fidorial.world.World;
import fr.fidorial.world.WorldManager;

/**
 * A square border on the X and Z axes, centred on a point, that players see as a wall.
 *
 * <p>Every {@linkplain World#worldBorder() world has its own}, saved with it: players outside of it
 * take damage, and cannot place or break blocks there. A plugin may also show a player a border of
 * its own in place of the one of their world, with {@link Player#setWorldBorder(WorldBorder)}: such a
 * border comes from {@link WorldManager#createWorldBorder()}, and its changes reach every player it
 * is shown to, but it is only drawn and walked against by their clients, the server enforcing the
 * border of the world alone.</p>
 *
 * <p>Like vanilla's, a border changes its size over game ticks: it stops while the game is frozen.
 * Its methods may be called from any thread.</p>
 *
 * @since 0.1.0
 */
public interface WorldBorder {

    /**
     * The farthest the centre of a border may be from the origin, on each axis, and the farthest
     * its edges reach.
     *
     * @since 0.1.0
     */
    double MAX_CENTER = 29_999_984.0;

    /**
     * The largest size of a border, which is also the size of a new one.
     *
     * @since 0.1.0
     */
    double MAX_SIZE = 59_999_968.0;

    /**
     * The smallest size of a border.
     *
     * @since 0.1.0
     */
    double MIN_SIZE = 1.0;

    /**
     * The damage a new border deals per block a player stands past its safe zone, each tick.
     *
     * @since 0.1.0
     */
    double DEFAULT_DAMAGE_PER_BLOCK = 0.2;

    /**
     * How far past the edge of a new border a player may stand without being hurt, in blocks.
     *
     * @since 0.1.0
     */
    double DEFAULT_SAFE_ZONE = 5.0;

    /**
     * How close to a new border a player sees their screen turn red, in blocks.
     *
     * @since 0.1.0
     */
    int DEFAULT_WARNING_DISTANCE = 5;

    /**
     * How long before a shrinking new border reaches a player their screen turns red, in game ticks.
     *
     * @since 0.1.0
     */
    int DEFAULT_WARNING_TIME = 300;

    /**
     * {@return the X coordinate of the centre of this border}
     *
     * @since 0.1.0
     */
    double centerX();

    /**
     * {@return the Z coordinate of the centre of this border}
     *
     * @since 0.1.0
     */
    double centerZ();

    /**
     * Moves the centre of this border.
     *
     * @param x the X coordinate of the new centre
     * @param z the Z coordinate of the new centre
     * @throws IllegalArgumentException if a coordinate is not finite or lies farther than
     *                                  {@link #MAX_CENTER} from the origin
     * @since 0.1.0
     */
    void setCenter(double x, double z);

    /**
     * Moves the centre of this border.
     *
     * @param center the new centre; only its X and Z coordinates are read
     * @throws IllegalArgumentException if a coordinate lies farther than {@link #MAX_CENTER} from
     *                                  the origin
     * @since 0.1.0
     */
    default void setCenter(final Position center) {
        setCenter(center.x(), center.z());
    }

    /**
     * {@return the length of a side of this border right now, in blocks}, between its previous size
     * and its {@linkplain #targetSize() target} while it is changing
     *
     * @since 0.1.0
     */
    double size();

    /**
     * {@return the size this border is changing to}, its {@linkplain #size() size} when it is still
     *
     * @since 0.1.0
     */
    double targetSize();

    /**
     * {@return how many game ticks are left before this border reaches its {@linkplain #targetSize()
     * target size}}, {@code 0} when it is still
     *
     * @since 0.1.0
     */
    long remainingTransitionTicks();

    /**
     * Gives this border a new size at once, stopping any change under way.
     *
     * @param size the length of a side, in blocks
     * @throws IllegalArgumentException if {@code size} is not between {@link #MIN_SIZE} and
     *                                  {@link #MAX_SIZE}
     * @since 0.1.0
     */
    void setSize(double size);

    /**
     * Makes this border grow or shrink to a new size, evenly over the given number of game ticks,
     * from the size it has now.
     *
     * @param size  the length of a side once the change is over, in blocks
     * @param ticks how many game ticks the change lasts; {@code 0} or less changes the size at once
     * @throws IllegalArgumentException if {@code size} is not between {@link #MIN_SIZE} and
     *                                  {@link #MAX_SIZE}
     * @since 0.1.0
     */
    void setSize(double size, long ticks);

    /**
     * {@return the damage this border deals per block a player stands past its safe zone, each tick}
     *
     * @since 0.1.0
     */
    double damagePerBlock();

    /**
     * Sets the damage this border deals per block a player stands past its safe zone, each tick.
     *
     * @param damage the damage per block, {@code 0} for none
     * @throws IllegalArgumentException if {@code damage} is negative or not finite
     * @since 0.1.0
     */
    void setDamagePerBlock(double damage);

    /**
     * {@return how far past the edge of this border a player may stand without being hurt, in blocks}
     *
     * @since 0.1.0
     */
    double safeZone();

    /**
     * Sets how far past the edge of this border a player may stand without being hurt.
     *
     * @param blocks the distance, in blocks
     * @throws IllegalArgumentException if {@code blocks} is negative or not finite
     * @since 0.1.0
     */
    void setSafeZone(double blocks);

    /**
     * {@return how close to this border a player sees their screen turn red, in blocks}
     *
     * @since 0.1.0
     */
    int warningDistance();

    /**
     * Sets how close to this border a player sees their screen turn red.
     *
     * @param blocks the distance, in blocks
     * @throws IllegalArgumentException if {@code blocks} is negative
     * @since 0.1.0
     */
    void setWarningDistance(int blocks);

    /**
     * {@return how long before this border, shrinking, reaches a player their screen turns red, in
     * game ticks}
     *
     * @since 0.1.0
     */
    int warningTime();

    /**
     * Sets how long before this border, shrinking, reaches a player their screen turns red.
     *
     * @param ticks the time, in game ticks
     * @throws IllegalArgumentException if {@code ticks} is negative
     * @since 0.1.0
     */
    void setWarningTime(int ticks);

    /**
     * {@return the smallest X coordinate inside this border, right now}
     *
     * @since 0.1.0
     */
    default double minX() {
        return Math.clamp(centerX() - size() / 2.0, -MAX_CENTER, MAX_CENTER);
    }

    /**
     * {@return the X coordinate where this border ends, right now: every X inside it is smaller}
     *
     * @since 0.1.0
     */
    default double maxX() {
        return Math.clamp(centerX() + size() / 2.0, -MAX_CENTER, MAX_CENTER);
    }

    /**
     * {@return the smallest Z coordinate inside this border, right now}
     *
     * @since 0.1.0
     */
    default double minZ() {
        return Math.clamp(centerZ() - size() / 2.0, -MAX_CENTER, MAX_CENTER);
    }

    /**
     * {@return the Z coordinate where this border ends, right now: every Z inside it is smaller}
     *
     * @since 0.1.0
     */
    default double maxZ() {
        return Math.clamp(centerZ() + size() / 2.0, -MAX_CENTER, MAX_CENTER);
    }

    /**
     * Checks whether a point lies inside this border, right now.
     *
     * @param x the X coordinate
     * @param z the Z coordinate
     * @return {@code true} if the point is inside
     * @since 0.1.0
     */
    default boolean contains(final double x, final double z) {
        return x >= minX() && x < maxX() && z >= minZ() && z < maxZ();
    }

    /**
     * Checks whether a position lies inside this border, right now. A block is inside when its
     * lowest corner is.
     *
     * @param position the position; only its X and Z coordinates are read
     * @return {@code true} if the position is inside
     * @since 0.1.0
     */
    default boolean contains(final Position position) {
        return contains(position.x(), position.z());
    }

    /**
     * {@return how far a point is from the nearest edge of this border, right now}: positive inside
     * it, negative outside
     *
     * @param x the X coordinate
     * @param z the Z coordinate
     * @since 0.1.0
     */
    default double distanceToEdge(final double x, final double z) {
        final double toX = Math.min(x - minX(), maxX() - x);
        final double toZ = Math.min(z - minZ(), maxZ() - z);
        return Math.min(toX, toZ);
    }

    /**
     * Gives this border the centre, size, damage and warnings of another one. A change of size
     * under way in {@code other} goes on in this border, over the ticks it has left.
     *
     * @param other the border to copy
     * @since 0.1.0
     */
    default void copyFrom(final WorldBorder other) {
        setCenter(other.centerX(), other.centerZ());
        setDamagePerBlock(other.damagePerBlock());
        setSafeZone(other.safeZone());
        setWarningDistance(other.warningDistance());
        setWarningTime(other.warningTime());
        final long remaining = other.remainingTransitionTicks();
        setSize(other.size());
        if (remaining > 0) {
            setSize(other.targetSize(), remaining);
        }
    }
}
