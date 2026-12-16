package fr.euphyllia.fidorial.server.events.player;

import com.google.common.base.Preconditions;
import fr.fidorial.entity.Entity;
import fr.fidorial.entity.player.Player;
import fr.fidorial.event.player.PlayerInteractEntityEvent;
import fr.fidorial.inventory.EquipmentSlotGroup;
import fr.fidorial.item.ItemStack;
import fr.fidorial.math.FinePosition;

public final class PlayerInteractEntityEventImpl implements PlayerInteractEntityEvent {

    private final Player player;
    private final Entity entity;
    private final FinePosition interactionPoint;
    private final EquipmentSlotGroup hand;
    private final ItemStack item;
    private boolean cancelled;

    /**
     * @param player           the player clicking
     * @param entity           the entity clicked
     * @param interactionPoint where the player clicked on the entity, relative to its position
     * @param hand             the hand clicking, {@link EquipmentSlotGroup#MAIN_HAND} or {@link EquipmentSlotGroup#OFF_HAND}
     * @param item             what that hand holds, {@link ItemStack#EMPTY} when nothing
     */
    public PlayerInteractEntityEventImpl(final Player player, final Entity entity, final FinePosition interactionPoint,
                                         final EquipmentSlotGroup hand, final ItemStack item) {
        Preconditions.checkArgument(player != null, "The player of an entity interaction event must not be null");
        Preconditions.checkArgument(entity != null, "The entity of an entity interaction event must not be null");
        Preconditions.checkArgument(interactionPoint != null, "The point of an entity interaction event must not be null");
        Preconditions.checkArgument(hand == EquipmentSlotGroup.MAIN_HAND || hand == EquipmentSlotGroup.OFF_HAND,
                "The hand of an entity interaction event must be the main hand or the off hand, not %s", hand);
        Preconditions.checkArgument(item != null, "The item of an entity interaction event must not be null");
        this.player = player;
        this.entity = entity;
        this.interactionPoint = interactionPoint;
        this.hand = hand;
        this.item = item;
    }

    @Override
    public Player player() {
        return player;
    }

    @Override
    public Entity entity() {
        return entity;
    }

    @Override
    public FinePosition interactionPoint() {
        return interactionPoint;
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
