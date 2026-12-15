package fr.euphyllia.fidorial.server.events.player;

import com.google.common.base.Preconditions;
import fr.fidorial.entity.player.Player;
import fr.fidorial.event.player.PlayerInteractBlockEvent;
import fr.fidorial.inventory.EquipmentSlotGroup;
import fr.fidorial.item.ItemStack;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.world.BlockFace;
import fr.fidorial.world.World;
import fr.fidorial.world.block.BlockData;

public final class PlayerInteractBlockEventImpl implements PlayerInteractBlockEvent {

    private final Player player;
    private final World world;
    private final BlockPosition position;
    private final BlockData block;
    private final BlockFace face;
    private final EquipmentSlotGroup hand;
    private final ItemStack item;
    private boolean cancelled;

    /**
     * @param player   the player clicking
     * @param world    the world of the block, that of the player
     * @param position where the block is
     * @param block    the state of the block
     * @param face     the face clicked
     * @param hand     the hand clicking, {@link EquipmentSlotGroup#MAIN_HAND} or {@link EquipmentSlotGroup#OFF_HAND}
     * @param item     what that hand holds, {@link ItemStack#EMPTY} when nothing
     */
    public PlayerInteractBlockEventImpl(final Player player, final World world, final BlockPosition position,
                                        final BlockData block, final BlockFace face, final EquipmentSlotGroup hand,
                                        final ItemStack item) {
        Preconditions.checkArgument(player != null, "The player of a block interaction event must not be null");
        Preconditions.checkArgument(world != null, "The world of a block interaction event must not be null");
        Preconditions.checkArgument(position != null, "The position of a block interaction event must not be null");
        Preconditions.checkArgument(block != null, "The block of a block interaction event must not be null");
        Preconditions.checkArgument(face != null, "The face of a block interaction event must not be null");
        Preconditions.checkArgument(hand == EquipmentSlotGroup.MAIN_HAND || hand == EquipmentSlotGroup.OFF_HAND,
                "The hand of a block interaction event must be the main hand or the off hand, not %s", hand);
        Preconditions.checkArgument(item != null, "The item of a block interaction event must not be null");
        this.player = player;
        this.world = world;
        this.position = position;
        this.block = block;
        this.face = face;
        this.hand = hand;
        this.item = item;
    }

    @Override
    public Player player() {
        return player;
    }

    @Override
    public World world() {
        return world;
    }

    @Override
    public BlockPosition position() {
        return position;
    }

    @Override
    public BlockData block() {
        return block;
    }

    @Override
    public BlockFace face() {
        return face;
    }

    @Override
    public EquipmentSlotGroup hand() {
        return hand;
    }

    @Override
    public ItemStack item() {
        return item;
    }

    @Override
    public boolean isCancelled() {
        return cancelled;
    }

    @Override
    public void setCancelled(final boolean cancelled) {
        this.cancelled = cancelled;
    }
}
