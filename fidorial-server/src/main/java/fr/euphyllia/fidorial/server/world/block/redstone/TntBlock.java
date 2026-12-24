package fr.euphyllia.fidorial.server.world.block.redstone;

import fr.euphyllia.fidorial.server.FidorialServer;
import fr.euphyllia.fidorial.server.combat.ItemWear;
import fr.euphyllia.fidorial.server.entity.EntityModule;
import fr.euphyllia.fidorial.server.entity.block.PrimedTntEntity;
import fr.euphyllia.fidorial.server.entity.player.ServerPlayer;
import fr.euphyllia.fidorial.server.inventory.PlayerInventories;
import fr.euphyllia.fidorial.server.world.ServerWorld;
import fr.euphyllia.fidorial.server.world.block.BlockEffects;
import fr.euphyllia.fidorial.server.world.chunk.BlockState;
import fr.euphyllia.fidorial.server.world.redstone.RedstoneEvents;
import fr.fidorial.entity.GameMode;
import fr.fidorial.entity.player.Player;
import fr.fidorial.inventory.EquipmentSlot;
import fr.fidorial.item.ItemStack;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.registry.keys.BlockTypeKeys;
import fr.fidorial.registry.keys.GameEventKeys;
import fr.fidorial.registry.keys.GameRuleKeys;
import fr.fidorial.registry.keys.ItemKeys;
import fr.fidorial.registry.keys.SoundEventKeys;
import fr.fidorial.world.block.BlockData;
import fr.fidorial.world.block.BlockType;
import fr.fidorial.world.redstone.RedstoneWorld;

import java.util.concurrent.ThreadLocalRandom;

/// TNT: a signal lights it, as do a flint and steel, a fire charge, a burning arrow and another explosion.
///
/// It then falls as an entity and explodes eighty game ticks later, ten to thirty when an explosion lit
/// it. Nothing lights it while the `tnt_explodes` game rule is off.
///
/// Source: [Redstone components](https://minecraft.wiki/w/Redstone_components).
public final class TntBlock extends RedstoneBlock {

    public static final TntBlock INSTANCE = new TntBlock();

    private static final int SHORTEST_CHAINED_FUSE = 10;
    private static final int LONGEST_CHAINED_FUSE = 30;

    private TntBlock() {
        super(BlockTypeKeys.TNT);
    }

    @Override
    public void onPlace(final RedstoneWorld world, final BlockPosition position, final BlockData state, final BlockData previous) {
        if (isPutDown(state, previous)) {
            neighborChanged(world, position, state, key());
        }
    }

    @Override
    public void neighborChanged(final RedstoneWorld world, final BlockPosition position, final BlockData state,
                                final TypedKey<BlockType> source) {
        if (world.hasNeighborSignal(position) && world.world() instanceof final ServerWorld serverWorld
                && explodes(serverWorld) && RedstoneEvents.input(serverWorld, position, state, true)) {
            light(serverWorld, position, PrimedTntEntity.FUSE);
        }
    }

    /// Lights the TNT with a flint and steel, which wears, or a fire charge, which is used up.
    @Override
    public boolean use(final Player player, final BlockPosition position, final BlockData data) {
        if (!(player instanceof final ServerPlayer serverPlayer) || !(player.world() instanceof final ServerWorld world)
                || !serverPlayer.buildingAllowed() || !explodes(world)) {
            return false;
        }
        final ItemStack held = serverPlayer.heldItem();
        final boolean flint = held.id().equals(ItemKeys.FLINT_AND_STEEL);
        if (held.isEmpty() || !(flint || held.id().equals(ItemKeys.FIRE_CHARGE))
                || !light(world, position, PrimedTntEntity.FUSE)) {
            return false;
        }
        if (serverPlayer.gameMode() != GameMode.CREATIVE) {
            if (flint) {
                ItemWear.hurt(serverPlayer, EquipmentSlot.MAIN_HAND, 1);
            } else {
                PlayerInventories.takeOne(serverPlayer.inventory(), serverPlayer.selectedSlot());
            }
        }
        return true;
    }

    /// {@return {@code true} if TNT may be lit in a world}: the `tnt_explodes` game rule is on
    public static boolean explodes(final ServerWorld world) {
        return world.gameRuleValues().getBoolean(GameRuleKeys.TNT_EXPLODES);
    }

    /// Lights TNT caught in an explosion, with a short fuse.
    ///
    /// @param world    the world of the block
    /// @param position where the block caught in the explosion is
    /// @param state    its state
    /// @return `false` if it is no TNT, or if nothing may light it
    public static boolean chain(final ServerWorld world, final BlockPosition position, final BlockState state) {
        return state.name().equals(BlockTypeKeys.TNT) && explodes(world)
                && light(world, position, ThreadLocalRandom.current().nextInt(SHORTEST_CHAINED_FUSE, LONGEST_CHAINED_FUSE + 1));
    }

    /// Lights TNT a burning projectile hit.
    ///
    /// @param world    the world of the block
    /// @param position where the block is
    static void burn(final ServerWorld world, final BlockPosition position) {
        if (explodes(world)) {
            light(world, position, PrimedTntEntity.FUSE);
        }
    }

    /// Replaces the block with lit TNT.
    ///
    /// @return `false` if the block could not be removed
    private static boolean light(final ServerWorld world, final BlockPosition position, final int fuse) {
        if (!redstone(world).setBlock(position, air(), RedstoneWorld.Update.NEIGHBORS)) {
            return false;
        }
        spawn(world, position, fuse);
        return true;
    }

    /// Puts lit TNT into a world, as a dispenser does.
    ///
    /// @param world    the world
    /// @param position the block it is to be in
    /// @param fuse     how many game ticks before it explodes
    public static void spawn(final ServerWorld world, final BlockPosition position, final int fuse) {
        final EntityModule entities = FidorialServer.getInstance().entities();
        entities.spawn(new PrimedTntEntity(entities.ids().allocate(), position.offset(0.5, 0.0, 0.5).toLocation(world), fuse));
        BlockEffects.sound(world, position, SoundEventKeys.ENTITY_TNT_PRIMED, 1.0f, 1.0f);
        BlockEffects.gameEvent(world, GameEventKeys.PRIME_FUSE, position);
    }
}
