package fr.euphyllia.fidorial.server.entity.projectile;

import fr.euphyllia.fidorial.server.combat.DamageSourceFactoryImpl;
import fr.euphyllia.fidorial.server.combat.Hitboxes;
import fr.euphyllia.fidorial.server.entity.AbstractEntity;
import fr.euphyllia.fidorial.server.entity.AbstractLivingEntity;
import fr.euphyllia.fidorial.server.entity.EntityTypes;
import fr.euphyllia.fidorial.server.entity.ai.BlockView;
import fr.euphyllia.fidorial.server.entity.player.ServerPlayer;
import fr.euphyllia.fidorial.server.network.connection.ClientConnection;
import fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.play.ClientboundAddEntityPacket;
import fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.play.ClientboundEntityEventPacket;
import fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.play.ClientboundSoundPacket;
import fr.euphyllia.fidorial.server.network.protocol.packet.util.LocationPositionData;
import fr.euphyllia.fidorial.server.network.protocol.packet.util.PositionData;
import fr.euphyllia.fidorial.server.world.ServerWorld;
import fr.euphyllia.fidorial.server.world.block.redstone.ProjectileHits;
import fr.euphyllia.fidorial.server.world.chunk.BlockState;
import fr.fidorial.entity.GameMode;
import fr.fidorial.entity.projectile.IceBall;
import fr.fidorial.math.Location;
import fr.fidorial.math.Position;
import fr.fidorial.registry.keys.SoundEventKeys;
import net.kyori.adventure.sound.Sound;
import org.jspecify.annotations.Nullable;

import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;

/// The projectile thrown by a frostbite: it deals damage scaling with its speed,
/// and shatters on the first block or entity it meets.
///
/// It is never saved with the chunk: an ice ball only lives for a few seconds.
public final class IceBallEntity extends AbstractEntity implements IceBall {

    private static final double DAMAGE_PER_SPEED = 1.3;

    // Flight of every thrown item (snowball, egg, ...).
    private static final double GRAVITY = 0.03;
    private static final float BREAK_VOLUME = 0.5f;
    private static final double DRAG = 0.99;

    private static final double MAX_STEP = 0.25;
    private static final double HIT_MARGIN = 0.125;
    private static final int MAX_LIFETIME_TICKS = 200;

    /// How far off its aim a thrown item may fly, per unit of inaccuracy, along each axis.
    private static final double INACCURACY_UNIT = 0.0172275;


    /// Entity event of a thrown item breaking: the client plays the break particles.
    private static final byte ENTITY_EVENT_BREAK = 3;

    private final @Nullable AbstractLivingEntity owner;

    private double velocityX;
    private double velocityY;
    private double velocityZ;
    private int age;

    public IceBallEntity(final int entityId, final Location location, final @Nullable AbstractLivingEntity owner,
                         final double velocityX, final double velocityY, final double velocityZ) {
        super(entityId, UUID.randomUUID(), EntityTypes.ICE_BALL, location);
        this.owner = owner;
        this.velocityX = velocityX;
        this.velocityY = velocityY;
        this.velocityZ = velocityZ;
    }

    @Override
    public @Nullable AbstractLivingEntity owner() {
        return owner;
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
        this.velocityX = x;
        this.velocityY = y;
        this.velocityZ = z;
    }

    /// Throws the ice ball along a direction, as any thrown item: at `speed` blocks per tick,
    /// off its aim by up to {@value #INACCURACY\_UNIT} times `inaccuracy` along each axis.
    ///
    /// @param x          the direction along the x axis
    /// @param y          the direction along the y axis
    /// @param z          the direction along the z axis
    /// @param speed      the speed, in blocks per tick
    /// @param inaccuracy how far off its aim it may fly, `0` to fly straight
    public void launch(final double x, final double y, final double z, final double speed, final double inaccuracy) {
        final double length = Math.sqrt(x * x + y * y + z * z);
        if (length < 1.0E-7) {
            return;
        }
        final ThreadLocalRandom random = ThreadLocalRandom.current();
        final double spread = INACCURACY_UNIT * inaccuracy;
        setVelocity((x / length + triangle(random, spread)) * speed,
                (y / length + triangle(random, spread)) * speed,
                (z / length + triangle(random, spread)) * speed);
    }

    private static double triangle(final ThreadLocalRandom random, final double deviation) {
        return deviation * (random.nextDouble() - random.nextDouble());
    }

    @Override
    public Sound.Source soundSource() {
        return Sound.Source.NEUTRAL;
    }

    @Override
    public void tick(final long currentTick) {
        if (isRemoved()) {
            return;
        }
        if (++age > MAX_LIFETIME_TICKS || !(world() instanceof final ServerWorld world)) {
            server().entities().despawn(this);
            return;
        }

        // A thrown item falls then slows down before it moves, on its first tick as on the others.
        velocityY -= GRAVITY;
        velocityX *= DRAG;
        velocityY *= DRAG;
        velocityZ *= DRAG;

        final Location from = location();
        double x = from.x();
        double y = from.y();
        double z = from.z();

        // Small steps, so that a fast ball does not fly through a wall or a mob.
        final int steps = Math.max(1, (int) Math.ceil(speed() / MAX_STEP));
        for (int step = 0; step < steps; step++) {
            final double nextX = x + velocityX / steps;
            final double nextY = y + velocityY / steps;
            final double nextZ = z + velocityZ / steps;

            final BlockState state = BlockView.blockAt(world,
                    (int) Math.floor(nextX), (int) Math.floor(nextY), (int) Math.floor(nextZ));
            if (state == null) {
                // Flew out of the loaded chunks.
                server().entities().despawn(this);
                return;
            }
            if (!BlockView.isPassable(state)) {
                moveTo(world, from, x, y, z);
                ProjectileHits.hit(world, Position.block((int) Math.floor(nextX), (int) Math.floor(nextY), (int) Math.floor(nextZ)),
                        this, false, nextX, nextY, nextZ);
                shatter();
                return;
            }

            x = nextX;
            y = nextY;
            z = nextZ;

            final AbstractLivingEntity hit = findHit(world, x, y, z);
            if (hit != null) {
                moveTo(world, from, x, y, z);
                server().entities().combat().damage(hit, DamageSourceFactoryImpl.INSTANCE.thrown(this, owner), damage());
                shatter();
                return;
            }
        }

        moveTo(world, from, x, y, z);
    }

    /// {@return the damage of a hit right now, rounded up from its speed}
    @Override
    public float damage() {
        return (float) Math.ceil(speed() * DAMAGE_PER_SPEED);
    }

    private double speed() {
        return Math.sqrt(velocityX * velocityX + velocityY * velocityY + velocityZ * velocityZ);
    }

    private void moveTo(final ServerWorld world, final Location from, final double x, final double y, final double z) {
        moveWithin(world, from.with(x, y, z));
    }

    private @Nullable AbstractLivingEntity findHit(final ServerWorld world, final double x, final double y, final double z) {
        final AbstractEntity hit = world.entityManager().findInChunkRange(
                (int) Math.floor(x) >> 4, (int) Math.floor(z) >> 4, 1, entity -> canHit(entity, x, y, z));
        return (AbstractLivingEntity) hit;
    }

    private boolean canHit(final AbstractEntity entity, final double x, final double y, final double z) {
        if (entity == owner
                || !(entity instanceof final AbstractLivingEntity living)
                || living.isRemoved()
                || living.isDead()) {
            return false;
        }
        if (living instanceof final ServerPlayer player && player.gameMode() == GameMode.SPECTATOR) {
            return false;
        }
        return Hitboxes.contains(living, HIT_MARGIN, x, y, z);
    }

    private void shatter() {
        final Location location = location();
        sendToTrackers(new ClientboundEntityEventPacket(entityId(), ENTITY_EVENT_BREAK));
        sendToTrackers(new ClientboundSoundPacket(
                SoundEventKeys.ENTITY_ICE_BALL_BREAK, soundSource(),
                LocationPositionData.vec3(location), BREAK_VOLUME, 0.4f / (ThreadLocalRandom.current().nextFloat() * 0.4f + 0.8f)));
        server().entities().despawn(this);
    }

    @Override
    public void sendSpawnPackets(final ClientConnection connection) {
        // The client simulates the flight itself: it needs the velocity, and the thrower as entity data.
        final Location location = location();
        connection.send(new ClientboundAddEntityPacket(
                entityId(),
                uuid(),
                EntityTypes.networkId(type()),
                LocationPositionData.vec3(location),
                new PositionData.VelocityVec3D(velocityX, velocityY, velocityZ),
                location.pitch(),
                location.yaw(),
                0.0f,
                owner == null ? 0 : owner.entityId()));
    }
}
