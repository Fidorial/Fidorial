package fr.euphyllia.fidorial.server.world.block.redstone;

import fr.euphyllia.fidorial.server.FidorialServer;
import fr.euphyllia.fidorial.server.world.ServerWorld;
import fr.euphyllia.fidorial.server.world.block.CrafterBlock;
import fr.euphyllia.fidorial.server.world.redstone.FidorialRedstoneRegistry;
import fr.fidorial.item.ItemStack;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.registry.keys.ItemKeys;
import fr.fidorial.world.BlockFace;
import fr.fidorial.world.block.BlockBehaviour;
import fr.fidorial.world.block.BlockData;
import fr.fidorial.world.block.BlockType;
import fr.fidorial.world.block.Blocks;
import fr.fidorial.world.block.data.Bisected;
import fr.fidorial.world.block.data.type.Door;
import fr.fidorial.world.block.data.type.Piston;
import fr.fidorial.world.block.data.type.PistonHead;
import fr.fidorial.world.redstone.RedstoneBehaviour;
import fr.fidorial.world.redstone.RedstoneWorld;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/// The blocks of the game that take part in redstone, each with its behaviour.
///
/// Those holding items, chests, hoppers, dispensers and the like, register themselves with what else they
/// do.
public final class BuiltinRedstone {

    private BuiltinRedstone() {
        throw new UnsupportedOperationException("BuiltinRedstone cannot be instantiated.");
    }

    /// {@return how the blocks that are part of a circuit are placed and used}, once every block type is
    /// registered
    public static List<BlockBehaviour> blockBehaviours() {
        return List.copyOf(components());
    }

    /// Gives every block its behaviour with a signal.
    ///
    /// @param registry where to
    public static void attach(final FidorialRedstoneRegistry registry) {
        components().forEach(component -> registry.attachVanilla(component.key(), component));
        registry.attachVanilla(CrafterBlock.KEY, CrafterBlock.INSTANCE);
        MeasuredBlock.all(Blocks.registry().types()).forEach(registry::attachVanilla);
        EmittingBlock.ALL.forEach(registry::attachVanilla);
        MobHeadBlock.ALL.forEach(head -> registry.attachVanilla(head.key(), head));
    }

    /// Gets a block ready for a player to break it: shears cut a string without pulling its hooks, and the other
    /// part of a door or of a piston gives nothing when this one does not.
    ///
    /// @param world    the world of the block
    /// @param position where the block is
    /// @param block    its state
    /// @param tool     what the player holds
    /// @param drops    whether breaking the block gives something, unlike in creative mode
    public static void beforeBreak(final ServerWorld world, final BlockPosition position, final BlockData block, final ItemStack tool,
                                   final boolean drops) {
        if (tool.id().equals(ItemKeys.SHEARS)) {
            TripwireBlock.disarm(world, position);
        }
        final BlockPosition giving = drops ? null : givingPart(position, block);
        final RedstoneWorld redstone = RedstoneBlock.redstone(world);
        final BlockData part = giving == null ? null : redstone.blockAt(giving);
        if (part instanceof final Door door && door.key().equals(block.key()) && door.getHalf() == Bisected.Half.LOWER
                || part instanceof final Piston piston && piston.isExtended() && piston.getFacing() == ((PistonHead) block).getFacing()) {
            redstone.setBlock(giving, RedstoneBlock.air(), RedstoneWorld.Update.QUIET);
        }
    }

    /// {@return where the part that drops the item of a block made of two is, {@code null} if it is this one}
    private static @Nullable BlockPosition givingPart(final BlockPosition position, final BlockData block) {
        if (block instanceof final Door door && door.getHalf() == Bisected.Half.UPPER) {
            return position.relative(BlockFace.DOWN);
        }
        return block instanceof final PistonHead head ? position.relative(head.getFacing().opposite()) : null;
    }

    /// {@return the behaviour in effect for a block, that of a plugin if one replaced it, {@code null} if the
    /// block takes no part in redstone}
    public static @Nullable RedstoneBehaviour behaviour(final BlockData state) {
        return FidorialServer.getInstance().registries().redstone().behaviourOrNull(state);
    }

    private static Collection<RedstoneBlock> components() {
        final List<RedstoneBlock> components = new ArrayList<>(List.of(
                RedstoneDustBlock.INSTANCE, RepeaterBlock.INSTANCE, ComparatorBlock.INSTANCE, RedstoneSourceBlock.INSTANCE,
                LeverBlock.INSTANCE, TripwireBlock.INSTANCE, TripwireHookBlock.INSTANCE, ObserverBlock.INSTANCE,
                DaylightDetectorBlock.INSTANCE, TargetBlock.INSTANCE, RedstoneLampBlock.INSTANCE, TntBlock.INSTANCE,
                NoteBlockBlock.INSTANCE, BellBlock.INSTANCE, PistonBlock.NORMAL, PistonBlock.STICKY, PistonHeadBlock.INSTANCE,
                MovingBlock.INSTANCE));
        components.addAll(RedstoneTorchBlock.ALL);
        components.addAll(RailBlock.ALL);
        for (final BlockType type : Blocks.registry().types()) {
            final RedstoneBlock component = ofKind(type.key());
            if (component != null) {
                components.add(component);
            }
        }
        return components;
    }

    /// {@return what a block of a kind that comes in several materials does, {@code null} for any other}
    private static @Nullable RedstoneBlock ofKind(final TypedKey<BlockType> block) {
        final String name = block.key().value();
        if (name.endsWith("_button")) {
            return new ButtonBlock(block, BlockMaterial.of(block));
        }
        if (name.endsWith("_pressure_plate")) {
            return new PressurePlateBlock(block, BlockMaterial.of(block));
        }
        if (name.endsWith("_trapdoor")) {
            return new TrapdoorBlock(block, BlockMaterial.of(block));
        }
        if (name.endsWith("_door")) {
            return new DoorBlock(block, BlockMaterial.of(block));
        }
        if (name.endsWith("_fence_gate")) {
            return new FenceGateBlock(block, BlockMaterial.of(block));
        }
        if (name.endsWith("copper_bulb")) {
            return new CopperBulbBlock(block);
        }
        return name.endsWith("lightning_rod") ? new LightningRodBlock(block) : null;
    }
}
