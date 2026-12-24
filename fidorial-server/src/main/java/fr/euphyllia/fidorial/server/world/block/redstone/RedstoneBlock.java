package fr.euphyllia.fidorial.server.world.block.redstone;

import com.google.common.base.Preconditions;
import fr.euphyllia.fidorial.server.FidorialServer;
import fr.euphyllia.fidorial.server.entity.player.ServerPlayer;
import fr.euphyllia.fidorial.server.world.block.SimpleBlock;
import fr.euphyllia.fidorial.server.world.light.BlockLight;
import fr.fidorial.entity.player.Player;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.registry.keys.BlockTypeKeys;
import fr.fidorial.world.BlockFace;
import fr.fidorial.world.World;
import fr.fidorial.world.block.BlockBehaviour;
import fr.fidorial.world.block.BlockData;
import fr.fidorial.world.block.BlockPlaceContext;
import fr.fidorial.world.block.BlockType;
import fr.fidorial.world.block.Blocks;
import fr.fidorial.world.block.data.Directional;
import fr.fidorial.world.redstone.RedstoneBehaviour;
import fr.fidorial.world.redstone.RedstoneWorld;
import fr.fidorial.world.redstone.SignalGetter;
import fr.fidorial.world.redstone.SupportType;
import org.jspecify.annotations.Nullable;

import java.util.List;

/// What the blocks taking part in redstone share: their type, their light, a plain placement, and what they
/// look at to be put down and to stay where they are.
abstract class RedstoneBlock implements BlockBehaviour, RedstoneBehaviour {

    /// The signal of a component that is only on or off.
    static final int FULL_SIGNAL = 15;

    private final TypedKey<BlockType> key;

    RedstoneBlock(final TypedKey<BlockType> key) {
        this.key = key;
    }

    @Override
    public final TypedKey<BlockType> key() {
        return key;
    }

    @Override
    public final BlockType type() {
        final BlockType type = Blocks.type(key);
        Preconditions.checkState(type != null, "The block type %s is not registered", key);
        return type;
    }

    @Override
    public int lightEmission(final BlockData data) {
        return BlockLight.emission(data);
    }

    @Override
    public int lightOpacity(final BlockData data) {
        return BlockLight.opacity(data);
    }

    @Override
    public @Nullable BlockData placementState(final BlockPlaceContext context) {
        return SimpleBlock.placementState(type(), context);
    }

    /// {@return the redstone of a world, as the engine in effect gives it}
    static RedstoneWorld redstone(final World world) {
        return FidorialServer.getInstance().worlds().redstone().world(world);
    }

    /// {@return the redstone of the world a block is being placed in}
    static RedstoneWorld redstone(final BlockPlaceContext context) {
        return redstone(context.placer().world());
    }

    /// {@return {@code true} if a player may change blocks, those they use included}
    static boolean mayBuild(final Player player) {
        return player instanceof final ServerPlayer serverPlayer && serverPlayer.buildingAllowed();
    }

    /// {@return {@code true} if a block was just put down}: it took the place of another one, rather than going from
    /// one of its states to another
    static boolean isPutDown(final BlockData state, final BlockData previous) {
        return !previous.key().equals(state.key());
    }

    /// {@return the side a block that has a front faces}
    static BlockFace facing(final BlockData state) {
        return ((Directional) state).getFacing();
    }

    /// {@return the state a block that can no longer stand turns into}
    static BlockData air() {
        return Blocks.data(BlockTypeKeys.AIR);
    }

    /// {@return {@code true} if the block on one side of a position has a face to hold another block
    /// against}
    ///
    /// @param side    the side the holding block is on
    /// @param support how much of its face must be covered
    static boolean isHeld(final SignalGetter world, final BlockPosition position, final BlockFace side, final SupportType support) {
        return world.isFaceSturdy(position.relative(side), side.opposite(), support);
    }

    /// {@return the side of the first block around that has a full face to hold another one against, {@code null}
    /// for none}
    ///
    /// @param clicked the side of the block a player clicked, which comes first if it is among the sides
    /// @param sides   the sides the holding block may be on, the first first
    static @Nullable BlockFace holder(final SignalGetter world, final BlockPosition position, final BlockFace clicked,
                                      final List<BlockFace> sides) {
        if (sides.contains(clicked) && isHeld(world, position, clicked, SupportType.FULL)) {
            return clicked;
        }
        for (final BlockFace side : sides) {
            if (isHeld(world, position, side, SupportType.FULL)) {
                return side;
            }
        }
        return null;
    }

    /// {@return a block as it is once another one around it changed: gone if that one held it, and no longer does}
    ///
    /// @param changed the side the other block is on
    /// @param holder  the side of the block that holds this one
    /// @param support how much of the face of that one must be covered
    static BlockData whileHeld(final SignalGetter world, final BlockPosition position, final BlockData state,
                               final BlockFace changed, final BlockFace holder, final SupportType support) {
        return changed == holder && !isHeld(world, position, holder, support) ? air() : state;
    }
}
