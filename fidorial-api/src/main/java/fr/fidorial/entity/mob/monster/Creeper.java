package fr.fidorial.entity.mob.monster;

import fr.fidorial.entity.mob.Mob;

/// A creeper (`minecraft:creeper`): it walks up to a player and swells until it explodes,
/// twice as hard when lightning charged it.
///
/// Like every entity, change it from the region thread owning its chunk.
///
/// @since 0.1.0
public interface Creeper extends Mob {

    /// How many ticks a creeper swells before it explodes, unless told otherwise.
    ///
    /// @since 0.1.0
    int DEFAULT_FUSE_TICKS = 30;

    /// How big the explosion of a creeper is, unless told otherwise; twice that for a charged one.
    ///
    /// @since 0.1.0
    int DEFAULT_EXPLOSION_RADIUS = 3;

    /// {@return `true` if lightning charged this creeper}: its explosion is twice as big
    ///
    /// @since 0.1.0
    boolean isPowered();

    /// Charges this creeper, as lightning does, or takes its charge away.
    ///
    /// @param powered `true` to charge it
    /// @since 0.1.0
    void setPowered(boolean powered);

    /// {@return `true` once this creeper was lit}: it then swells until it explodes, whatever
    /// happens around it
    ///
    /// @since 0.1.0
    boolean isIgnited();

    /// Lights this creeper, as flint and steel does.
    ///
    /// @since 0.1.0
    void ignite();

    /// {@return how many ticks this creeper has swollen}: it explodes once it reaches its
    /// [fuse][#fuseTicks()]
    ///
    /// @since 0.1.0
    int swell();

    /// {@return how many ticks this creeper swells before it explodes}
    ///
    /// @since 0.1.0
    int fuseTicks();

    /// Sets how many ticks this creeper swells before it explodes.
    ///
    /// @param ticks the fuse, kept between `1` and `32767`
    /// @since 0.1.0
    void setFuseTicks(int ticks);

    /// {@return how big the explosion of this creeper is, before a charge doubles it}
    ///
    /// @since 0.1.0
    int explosionRadius();

    /// Sets how big the explosion of this creeper is, before a charge doubles it.
    ///
    /// @param radius the radius, kept between `0` and `127`
    /// @since 0.1.0
    void setExplosionRadius(int radius);

    /// Makes this creeper explode at once, then vanish.
    ///
    /// @since 0.1.0
    void explode();
}
