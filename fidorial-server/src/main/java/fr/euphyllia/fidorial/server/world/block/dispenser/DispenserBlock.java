package fr.euphyllia.fidorial.server.world.block.dispenser;

import com.google.common.base.Preconditions;
import fr.euphyllia.fidorial.server.entity.player.ServerPlayer;
import fr.euphyllia.fidorial.server.inventory.BlockDispenserInventory;
import fr.euphyllia.fidorial.server.inventory.DispenserMenu;
import fr.euphyllia.fidorial.server.world.ServerWorld;
import fr.euphyllia.fidorial.server.world.block.ContainerBlocks;
import fr.euphyllia.fidorial.server.world.light.BlockLight;
import fr.euphyllia.fidorial.server.world.redstone.RedstoneEvents;
import fr.fidorial.entity.player.Player;
import fr.fidorial.inventory.DispenserInventory;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.registry.keys.BlockTypeKeys;
import fr.fidorial.world.BlockFace;
import fr.fidorial.world.World;
import fr.fidorial.world.block.BlockBehaviour;
import fr.fidorial.world.block.BlockData;
import fr.fidorial.world.block.BlockPlaceContext;
import fr.fidorial.world.block.BlockProperties;
import fr.fidorial.world.block.BlockType;
import fr.fidorial.world.block.Blocks;
import fr.fidorial.world.block.data.Directional;
import fr.fidorial.world.redstone.RedstoneBehaviour;
import fr.fidorial.world.redstone.RedstoneWorld;
import fr.fidorial.world.redstone.SignalGetter;
import org.jspecify.annotations.Nullable;

import java.util.List;
import java.util.Optional;

/**
 * The dispenser and the dropper: nine slots kept in their block entity, behind a front face that
 * looks at the player who placed them, up or down included.
 *
 * <p>Like vanilla, the block gets {@code triggered=true} as soon as a signal reaches it or the block
 * above it, and acts four game ticks later, as {@link Dispensers} tells: once per pulse, since it only
 * acts again once it lost the signal. Placing it next to a signal does not trigger it: a neighbour has
 * to change. It spills every item it holds when it is removed, and a comparator reads how full it
 * is.</p>
 */
public final class DispenserBlock implements BlockBehaviour, RedstoneBehaviour {

    public static final DispenserBlock DISPENSER = new DispenserBlock(BlockTypeKeys.DISPENSER, false, "container.dispenser");

    public static final DispenserBlock DROPPER = new DispenserBlock(BlockTypeKeys.DROPPER, true, "container.dropper");

    public static final List<DispenserBlock> ALL = List.of(DISPENSER, DROPPER);

    /**
     * The game ticks between the pulse and the item dispensed.
     */
    private static final int TRIGGER_DELAY = 4;

    private final TypedKey<BlockType> key;
    private final boolean dropper;
    private final String titleKey;

    private DispenserBlock(final TypedKey<BlockType> key, final boolean dropper, final String titleKey) {
        this.key = key;
        this.dropper = dropper;
        this.titleKey = titleKey;
    }

    /**
     * {@return the dispenser or the dropper of a block type, {@code null} for any other block}
     */
    public static @Nullable DispenserBlock of(final TypedKey<BlockType> block) {
        for (final DispenserBlock candidate : ALL) {
            if (candidate.key.equals(block)) {
                return candidate;
            }
        }
        return null;
    }

    @Override
    public TypedKey<BlockType> key() {
        return key;
    }

    @Override
    public BlockType type() {
        final BlockType type = Blocks.type(key);
        Preconditions.checkState(type != null, "The block type %s is not registered", key);
        return type;
    }

    /**
     * {@return {@code true} for the dropper, which only drops items or puts them into a container}
     */
    public boolean isDropper() {
        return dropper;
    }

    /**
     * {@return the translation key of the title of its window}
     */
    public String titleKey() {
        return titleKey;
    }

    /**
     * {@return the slots of this block at a position}
     */
    public BlockDispenserInventory inventory(final ServerWorld world, final BlockPosition position) {
        return new BlockDispenserInventory(world, position, dropper);
    }

    /**
     * {@return the slots of the dispenser or the dropper at a position, empty when there is none, it
     * has no block entity or it is not loaded}
     */
    public static Optional<DispenserInventory> inventoryAt(final ServerWorld world, final BlockPosition position) {
        final BlockData state = ContainerBlocks.stateAt(world, position);
        final DispenserBlock block = state == null ? null : of(state.key());
        if (block == null || world.blockEntityData(position) == null) {
            return Optional.empty();
        }
        return Optional.of(block.inventory(world, position));
    }

    /**
     * Tells the comparators reading the dispenser or the dropper at a position that its contents
     * changed.
     */
    public static void contentsChanged(final ServerWorld world, final BlockPosition position) {
        ContainerBlocks.contentsChanged(world, position, redstone -> redstone.analogOutputChanged(position));
    }

    /**
     * Like vanilla: the front faces the player, up or down included, and the block is placed
     * untriggered.
     */
    @Override
    public @Nullable BlockData placementState(final BlockPlaceContext context) {
        final BlockData defaults = type().defaultData();
        final BlockData facing = defaults instanceof final Directional directional
                ? directional.withFacing(context.lookingDirection().opposite())
                : defaults;
        return facing.with(BlockProperties.TRIGGERED, false);
    }

    @Override
    public boolean use(final Player player, final BlockPosition position, final BlockData data) {
        if (!(player instanceof final ServerPlayer serverPlayer) || !(player.world() instanceof final ServerWorld world)) {
            return false;
        }
        serverPlayer.openMenu(DispenserMenu.of(serverPlayer, inventory(world, position)));
        return true;
    }

    /**
     * Spills every item the block holds.
     */
    @Override
    public void onRemove(final World world, final BlockPosition position, final BlockData data) {
        if (world instanceof final ServerWorld serverWorld) {
            ContainerBlocks.spill(inventory(serverWorld, position));
        }
    }

    @Override
    public int lightEmission(final BlockData data) {
        return BlockLight.emission(data);
    }

    @Override
    public int lightOpacity(final BlockData data) {
        return BlockLight.opacity(data);
    }

    /**
     * Like vanilla: a block powered, or whose block above is, gets triggered and acts four game
     * ticks later; once it no longer is, it can be triggered again.
     */
    @Override
    public void neighborChanged(final RedstoneWorld world, final BlockPosition position, final BlockData state,
                                final TypedKey<BlockType> source) {
        final boolean powered = world.hasNeighborSignal(position) || world.hasNeighborSignal(position.relative(BlockFace.UP));
        final boolean triggered = state.get(BlockProperties.TRIGGERED);
        if (powered == triggered || !RedstoneEvents.input(world.world(), position, state, powered)) {
            return;
        }
        if (powered) {
            world.scheduleTick(position, key, TRIGGER_DELAY);
        }
        world.setBlock(position, state.with(BlockProperties.TRIGGERED, powered), RedstoneWorld.Update.SHAPES);
    }

    /**
     * Dispenses an item, the pulse that triggered the block being due.
     */
    @Override
    public void tick(final RedstoneWorld world, final BlockPosition position, final BlockData state) {
        if (world.world() instanceof final ServerWorld serverWorld) {
            Dispensers.dispense(serverWorld, position, state, this);
        }
    }

    @Override
    public boolean hasAnalogOutput(final BlockData state) {
        return true;
    }

    /**
     * How full the nine slots of the block are.
     */
    @Override
    public int analogOutput(final SignalGetter world, final BlockPosition position, final BlockData state,
                            final BlockFace direction) {
        if (!(world.world() instanceof final ServerWorld serverWorld)) {
            return 0;
        }
        return ContainerBlocks.signal(inventory(serverWorld, position));
    }
}
