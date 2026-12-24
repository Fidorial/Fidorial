package fr.euphyllia.fidorial.server.entity.block;

import fr.euphyllia.fidorial.server.entity.AbstractEntity;
import fr.euphyllia.fidorial.server.entity.EntityTypes;
import fr.euphyllia.fidorial.server.entity.physics.BlockCollider;
import fr.euphyllia.fidorial.server.world.Explosion;
import fr.euphyllia.fidorial.server.world.ServerWorld;
import fr.fidorial.math.Location;
import net.kyori.adventure.sound.Sound;

import java.util.UUID;

/// Lit TNT (`minecraft:tnt`): it falls like any item on the ground, and explodes once its fuse has
/// burnt.
///
/// It is never saved with its chunk: it stays in memory while its chunk is not loaded, and goes on once it
/// is.
///
/// Source: the TNT of [Redstone components](https://minecraft.wiki/w/Redstone_components).
public final class PrimedTntEntity extends AbstractEntity {

    /// The fuse of TNT lit by redstone, by fire or by hand, in game ticks.
    public static final int FUSE = 80;

    /// How strong the explosion is.
    private static final float POWER = 4.0f;

    private static final double GRAVITY = 0.04;
    private static final double AIR_DRAG = 0.98;
    private static final double GROUND_FRICTION = 0.7;

    /// How often the players are told where it is, in game ticks: their client makes it fall by itself.
    private static final int SYNC_INTERVAL = 10;

    private double velocityX;
    private double velocityY;
    private double velocityZ;
    private boolean onGround;
    private int fuse;

    /// @param entityId its identifier
    /// @param location where it is, the middle of its bottom
    /// @param fuse     how many game ticks are left before it explodes
    public PrimedTntEntity(final int entityId, final Location location, final int fuse) {
        super(entityId, UUID.randomUUID(), EntityTypes.TNT, location);
        this.fuse = fuse;
    }

    /// {@return how many game ticks are left before it explodes}
    public int fuse() {
        return fuse;
    }

    @Override
    public Sound.Source soundSource() {
        return Sound.Source.BLOCK;
    }

    @Override
    public double velocityX() {
        return velocityX;
    }

    @Override
    public double velocityY() {
        return velocityY;
    }

    @Override
    public double velocityZ() {
        return velocityZ;
    }

    @Override
    public void setVelocity(final double x, final double y, final double z) {
        checkVelocity(x, y, z);
        velocityX = x;
        velocityY = y;
        velocityZ = z;
        if (!isRemoved()) {
            sendMotion();
        }
    }

    @Override
    public void tick(final long currentTick) {
        if (isRemoved() || !(world() instanceof final ServerWorld world)) {
            return;
        }
        if (!world.isChunkLoaded(chunk().x(), chunk().z())) {
            return; // its chunk was unloaded: its fuse burns on once it is back
        }
        fall(world);
        fuse--;
        if (fuse > 0) {
            if (fuse % SYNC_INTERVAL == 0) {
                sync();
            }
            return;
        }
        final Location at = location();
        server().entities().despawn(this);
        // from its middle rather than its bottom, so that the block it lies on does not shield everything
        Explosion.explode(world, at.with(at.x(), at.y() + type().height() / 2.0, at.z()), POWER, this);
    }

    /// Tells the players at once: their client does not push it.
    @Override
    public void shove(final double dx, final double dy, final double dz) {
        super.shove(dx, dy, dz);
        sync();
    }

    private void fall(final ServerWorld world) {
        velocityY -= GRAVITY;
        final BlockCollider.Movement moved = moveUntilBlocked(world, velocityX, velocityY, velocityZ, onGround);
        onGround = velocityY < 0.0 && moved.y() > velocityY;
        final double drag = onGround ? AIR_DRAG * GROUND_FRICTION : AIR_DRAG;
        velocityX *= drag;
        velocityY = onGround ? 0.0 : velocityY * AIR_DRAG;
        velocityZ *= drag;
    }

    private void sync() {
        sendPosition(onGround);
        sendMotion();
    }
}
