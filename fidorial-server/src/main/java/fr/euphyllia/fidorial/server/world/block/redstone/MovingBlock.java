package fr.euphyllia.fidorial.server.world.block.redstone;

import fr.euphyllia.fidorial.server.combat.Hitboxes;
import fr.euphyllia.fidorial.server.entity.AbstractEntity;
import fr.euphyllia.fidorial.server.entity.physics.BlockCollider;
import fr.euphyllia.fidorial.server.entity.player.ServerPlayer;
import fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.play.ClientboundBlockUpdatePacket;
import fr.euphyllia.fidorial.server.world.ServerWorld;
import fr.euphyllia.fidorial.server.world.block.BlockCollision;
import fr.euphyllia.fidorial.server.world.block.CollisionShape;
import fr.euphyllia.fidorial.server.world.block.blockentity.TickingBlockEntities;
import fr.euphyllia.fidorial.server.world.chunk.BlockState;
import fr.euphyllia.fidorial.server.world.redstone.ServerRedstoneWorld;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.registry.keys.BlockTypeKeys;
import fr.fidorial.world.BlockFace;
import fr.fidorial.world.block.BlockData;
import fr.fidorial.world.block.BlockPlaceContext;
import fr.fidorial.world.block.Blocks;
import fr.fidorial.world.block.data.Waterlogged;
import fr.fidorial.world.block.data.type.TechnicalPiston;
import fr.fidorial.world.redstone.RedstoneWorld;
import net.kyori.adventure.nbt.CompoundBinaryTag;
import org.jspecify.annotations.Nullable;

/// A block a piston is moving, standing where it goes until it gets there, two game ticks later: a block that
/// is pushed or pulled, the head coming out, or the base waiting for its head to come back in.
///
/// It pushes what is in its way, half a block at a time, and a slime block throws it ahead. The players are
/// not told of it: their client moves the block on its own, themselves included if it pushes them, once told
/// that the piston moves. They are told of the block when it is there.
///
/// What moves is kept in its block entity, so that a chunk saved meanwhile loses nothing.
///
/// Source: [Piston](https://minecraft.wiki/w/Piston).
public final class MovingBlock extends RedstoneBlock implements TickingBlockEntities.Ticker {

    public static final MovingBlock INSTANCE = new MovingBlock();

    /// How many steps a move is made of, one per game tick.
    private static final int STEPS = 2;
    private static final double STEP = 1.0 / STEPS;

    /// How far from the block it pushes something is left, so that they do not touch.
    private static final double CLEARANCE = 0.01;

    /// How far something is pushed at most in one step.
    private static final double FARTHEST_PUSH = 1.0;

    /// How fast a slime block throws what it pushes, in blocks per game tick.
    private static final double THROW_SPEED = 1.0;

    private static final String STATE = "fidorial_state";
    private static final String DIRECTION = "fidorial_direction";
    private static final String KIND = "fidorial_kind";
    private static final String STEP_COUNT = "fidorial_steps";

    private MovingBlock() {
        super(BlockTypeKeys.MOVING_PISTON);
    }

    /// Nobody puts one down by hand.
    @Override
    public @Nullable BlockData placementState(final BlockPlaceContext context) {
        return null;
    }

    /// Replaces a block without telling the players, whose client does it on its own.
    static void setUnseen(final RedstoneWorld world, final BlockPosition position, final BlockData state, final RedstoneWorld.Update update) {
        if (world instanceof final ServerRedstoneWorld redstone) {
            redstone.setBlockUnseen(position, state, update);
        } else {
            world.setBlock(position, state, update);
        }
    }

    /// Sets a block off, one block away from where it goes.
    ///
    /// @param position  where it goes
    /// @param moved     the block, as it is put down in the end
    /// @param direction the side it moves to
    /// @param kind      what it is of the piston
    void setOff(final RedstoneWorld world, final BlockPosition position, final BlockData moved, final BlockFace direction, final Kind kind) {
        final boolean sticky = moved.key().equals(BlockTypeKeys.STICKY_PISTON) || moved instanceof final TechnicalPiston head && head.isSticky();
        setUnseen(world, position, ((TechnicalPiston) type().defaultData()).withFacing(direction).withSticky(sticky),
                RedstoneWorld.Update.NEIGHBORS);
        if (world.world() instanceof final ServerWorld serverWorld) {
            // it moves dry: a block and the water around it do not move as one
            final BlockData dry = moved instanceof final Waterlogged block && block.isWaterlogged() ? block.withWaterlogged(false) : moved;
            new Moving(dry, direction, kind, 0).save(serverWorld, position);
        }
    }

    /// {@return {@code true} if a piston is pushing something, or its head, to a position}
    ///
    /// @param facing the side the piston faces
    /// @param kind   what is looked for
    static boolean isComingOut(final RedstoneWorld world, final BlockPosition position, final BlockFace facing, final Kind kind) {
        final BlockData state = world.blockAt(position);
        if (state == null || !state.key().equals(BlockTypeKeys.MOVING_PISTON) || !(world.world() instanceof final ServerWorld serverWorld)) {
            return false;
        }
        final Moving moving = Moving.read(serverWorld, position);
        return moving != null && moving.kind() == kind && moving.direction() == facing;
    }

    @Override
    public void tick(final ServerWorld world, final BlockPosition position, final long currentTick) {
        final Moving moving = Moving.read(world, position);
        final RedstoneWorld redstone = redstone(world);
        if (moving == null) {
            redstone.setBlock(position, air(), RedstoneWorld.Update.NEIGHBORS);
        } else if (moving.steps() < STEPS) {
            if (moving.kind() != Kind.BASE) {
                push(world, position, moving);
            }
            moving.stepped().save(world, position);
        } else {
            putDown(world, redstone, position, moving);
        }
    }

    /// Puts the block down where it was going, and lets it follow what is around it: an observer sees that it
    /// moved, a rail over the void breaks.
    private static void putDown(final ServerWorld world, final RedstoneWorld redstone, final BlockPosition position, final Moving moving) {
        redstone.setBlock(position, moving.state(), RedstoneWorld.Update.NEIGHBORS);
        for (final BlockFace side : BlockFace.values()) {
            redstone.neighborShapeChanged(position, side);
        }
        // in case the client of a player moved something else than what moved
        final BlockPosition behind = position.relative(moving.direction().opposite());
        final BlockData left = redstone.blockAt(behind);
        if (left != null && (left.isAir() || moving.kind() == Kind.HEAD)) {
            world.sendToChunkViewers(behind.chunkX(), behind.chunkZ(), new ClientboundBlockUpdatePacket(behind, left.networkId()));
        }
    }

    /// Pushes the entities in the way of the block out of it, for one step of its move.
    private static void push(final ServerWorld world, final BlockPosition position, final Moving moving) {
        final BlockFace direction = moving.direction();
        final CollisionShape shape = BlockCollision.shape(BlockState.of(moving.state()));
        if (shape.isEmpty()) {
            return;
        }
        final double left = 1.0 - moving.steps() * STEP;
        final BlockCollider.Box box = shape.bounds().move(position.blockX(), position.blockY(), position.blockZ())
                .move(-left * direction.dx(), -left * direction.dy(), -left * direction.dz());
        final BlockCollider.Box swept = box.expandTowards(STEP * direction.dx(), STEP * direction.dy(), STEP * direction.dz());
        final boolean slime = moving.state().key().equals(BlockTypeKeys.SLIME_BLOCK);
        world.entityManager().forEachInChunkRange(position.chunkX(), position.chunkZ(), 1, entity -> {
            if (entity instanceof ServerPlayer || entity.isRemoved() || !entity.isOwnedByCurrentThread()) {
                return; // the client of a player moves them on its own
            }
            final BlockCollider.Box pushed = Hitboxes.box(entity, 0.0);
            if (Hitboxes.overlap(pushed, swept)) {
                final double distance = Math.min(overlap(pushed, swept, direction) + CLEARANCE, FARTHEST_PUSH);
                entity.shove(direction.dx() * distance, direction.dy() * distance, direction.dz() * distance);
                takeAlong(entity, direction, slime ? THROW_SPEED : 0.0);
            }
        });
    }

    /// Keeps something from going against the block that pushes it.
    ///
    /// @param speed how fast it goes ahead at least
    private static void takeAlong(final AbstractEntity entity, final BlockFace direction, final double speed) {
        final double ahead = entity.velocityX() * direction.dx() + entity.velocityY() * direction.dy() + entity.velocityZ() * direction.dz();
        if (ahead < speed) {
            entity.setVelocity(
                    direction.dx() == 0 ? entity.velocityX() : direction.dx() * speed,
                    direction.dy() == 0 ? entity.velocityY() : direction.dy() * speed,
                    direction.dz() == 0 ? entity.velocityZ() : direction.dz() * speed);
        }
    }

    /// {@return how far the front of a block that moved gets past the back of what it pushes}
    private static double overlap(final BlockCollider.Box pushed, final BlockCollider.Box swept, final BlockFace direction) {
        return switch (direction) {
            case EAST -> swept.maxX() - pushed.minX();
            case WEST -> pushed.maxX() - swept.minX();
            case UP -> swept.maxY() - pushed.minY();
            case DOWN -> pushed.maxY() - swept.minY();
            case SOUTH -> swept.maxZ() - pushed.minZ();
            case NORTH -> pushed.maxZ() - swept.minZ();
        };
    }

    /// What a moving block is of the piston moving it.
    enum Kind {

        /// A block it pushes or pulls.
        BLOCK,

        /// Its head, coming out.
        HEAD,

        /// Its base, which stays where it is while the head comes back in.
        BASE
    }

    /// What is moving somewhere.
    ///
    /// @param state     the block, as it is put down in the end
    /// @param direction the side it moves to
    /// @param kind      what it is of the piston
    /// @param steps     how many steps it made
    private record Moving(BlockData state, BlockFace direction, Kind kind, int steps) {

        /// {@return what is moving at a position, {@code null} if nothing tells}
        static @Nullable Moving read(final ServerWorld world, final BlockPosition position) {
            final CompoundBinaryTag data = world.blockEntityData(position);
            if (data == null || data.getString(STATE).isEmpty()) {
                return null;
            }
            try {
                final BlockData state = Blocks.data(data.getString(STATE));
                return state == null ? null : new Moving(state, BlockFace.valueOf(data.getString(DIRECTION)),
                        Kind.valueOf(data.getString(KIND)), data.getInt(STEP_COUNT));
            } catch (final IllegalArgumentException unknown) {
                return null; // a block or a side this server does not know
            }
        }

        void save(final ServerWorld world, final BlockPosition position) {
            world.setBlockEntityData(position, CompoundBinaryTag.builder()
                    .putString(STATE, state.asString())
                    .putString(DIRECTION, direction.name())
                    .putString(KIND, kind.name())
                    .putInt(STEP_COUNT, steps)
                    .build());
        }

        Moving stepped() {
            return new Moving(state, direction, kind, steps + 1);
        }
    }
}
