package fr.euphyllia.fidorial.server.world.block.dispenser;

import fr.euphyllia.fidorial.server.FidorialServer;
import fr.euphyllia.fidorial.server.inventory.BlockDispenserInventory;
import fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.play.ClientboundLevelEventPacket;
import fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.play.ClientboundSoundPacket;
import fr.euphyllia.fidorial.server.network.protocol.packet.util.PositionData;
import fr.euphyllia.fidorial.server.world.ServerWorld;
import fr.fidorial.item.ItemStack;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.registry.Reference;
import fr.fidorial.sound.SoundEventDefinition;
import fr.fidorial.world.BlockFace;
import fr.fidorial.world.block.BlockData;
import net.kyori.adventure.sound.Sound;

import java.util.ArrayList;
import java.util.List;

/**
 * The dispenser or the dropper acting: where it is, where it faces, its slots, and the items an
 * action leaves to put back into them once the block is done.
 *
 * <p>Used on the thread of the region owning the block.</p>
 */
public final class DispenseSource {

    /**
     * How far from the center of the block, toward its front, an item is dispensed by default.
     */
    public static final double DEFAULT_SCALE = 0.7;

    /**
     * The level event of the sound of a block that dispensed.
     */
    static final int DISPENSE_SOUND_EVENT = 1000;

    /**
     * The level event of the sound of a block that had nothing to dispense, or could not.
     */
    static final int FAIL_SOUND_EVENT = 1001;

    /**
     * The level event of the smoke out of the front face; its data is the side it faces.
     */
    static final int SMOKE_EVENT = 2000;

    private final ServerWorld world;
    private final BlockPosition position;
    private final BlockData state;
    private final DispenserBlock block;
    private final BlockFace facing;
    private final BlockDispenserInventory inventory;
    private final List<ItemStack> leftovers = new ArrayList<>();

    /**
     * @param world     the world of the block
     * @param position  where the block is
     * @param state     the state of the block
     * @param block     the dispenser or the dropper
     * @param facing    the side its front face looks to
     * @param inventory its slots
     */
    public DispenseSource(final ServerWorld world, final BlockPosition position, final BlockData state,
                          final DispenserBlock block, final BlockFace facing, final BlockDispenserInventory inventory) {
        this.world = world;
        this.position = position;
        this.state = state;
        this.block = block;
        this.facing = facing;
        this.inventory = inventory;
    }

    /**
     * {@return the world of the block}
     */
    public ServerWorld world() {
        return world;
    }

    /**
     * {@return where the block is}
     */
    public BlockPosition position() {
        return position;
    }

    /**
     * {@return the state of the block}
     */
    public BlockData state() {
        return state;
    }

    /**
     * {@return the dispenser or the dropper}
     */
    public DispenserBlock block() {
        return block;
    }

    /**
     * {@return the side the front face looks to}
     */
    public BlockFace facing() {
        return facing;
    }

    /**
     * {@return the slots of the block}
     */
    public BlockDispenserInventory inventory() {
        return inventory;
    }

    /**
     * Leaves an item to put into the slots of the block once it is done, such as the empty bucket a
     * bucket of water leaves: what does not fit is thrown out of its front.
     */
    public void leave(final ItemStack item) {
        if (!item.isEmpty()) {
            leftovers.add(item);
        }
    }

    /**
     * {@return the items left to put into the slots of the block, in the order they were left}
     */
    List<ItemStack> leftovers() {
        return List.copyOf(leftovers);
    }

    /**
     * {@return the block in front of the front face}
     */
    public BlockPosition front() {
        return position.relative(facing);
    }

    /**
     * {@return the point items come out of: {@code scale} blocks from the center toward the front,
     * moved by {@code offset}, as {@code {x, y, z}}}
     *
     * @param scale  how far from the center, toward the front
     * @param offset how far to move the point along each axis, as {@code {x, y, z}}
     */
    public double[] dispensePosition(final double scale, final double[] offset) {
        return new double[]{
                position.blockX() + 0.5 + facing.dx() * scale + offset[0],
                position.blockY() + 0.5 + facing.dy() * scale + offset[1],
                position.blockZ() + 0.5 + facing.dz() * scale + offset[2]};
    }

    /**
     * {@return the point items come out of by default, as {@code {x, y, z}}}
     */
    public double[] dispensePosition() {
        return dispensePosition(DEFAULT_SCALE, new double[3]);
    }

    /**
     * Sends a level event of the block to the players that can see it.
     *
     * @param event what happened
     * @param data  the value going with it
     */
    public void levelEvent(final int event, final int data) {
        if (!FidorialServer.isInitialized()) {
            return;
        }
        FidorialServer.getInstance().players().broadcastNear(world,
                position.blockX() + 0.5, position.blockY() + 0.5, position.blockZ() + 0.5,
                new ClientboundLevelEventPacket(event, position, data, false), null);
    }

    /**
     * Plays a sound out of the middle of the front face of the block, to the players that can hear
     * it.
     */
    public void playSoundAtFront(final Reference<SoundEventDefinition> sound, final float volume, final float pitch) {
        if (!FidorialServer.isInitialized()) {
            return;
        }
        final double x = position.blockX() + 0.5 + facing.dx() * 0.5;
        final double y = position.blockY() + 0.5 + facing.dy() * 0.5;
        final double z = position.blockZ() + 0.5 + facing.dz() * 0.5;
        FidorialServer.getInstance().players().broadcastNear(world, x, y, z,
                new ClientboundSoundPacket(sound, Sound.Source.BLOCK, new PositionData.Vec3D(x, y, z), volume, pitch), null);
    }
}
