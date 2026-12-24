package fr.euphyllia.fidorial.server.world.block;

import com.google.common.base.Preconditions;
import fr.euphyllia.fidorial.server.FidorialServer;
import fr.euphyllia.fidorial.server.entity.player.ServerPlayer;
import fr.euphyllia.fidorial.server.inventory.CrafterContainer;
import fr.euphyllia.fidorial.server.inventory.CrafterMenu;
import fr.euphyllia.fidorial.server.recipe.CraftingRemainders;
import fr.euphyllia.fidorial.server.world.ServerWorld;
import fr.euphyllia.fidorial.server.world.block.dispenser.DispenseActions;
import fr.euphyllia.fidorial.server.world.block.hopper.Hoppers;
import fr.euphyllia.fidorial.server.world.redstone.RedstoneEvents;
import fr.fidorial.entity.player.Player;
import fr.fidorial.item.ItemStack;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.recipe.CraftingMatch;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.registry.keys.BlockTypeKeys;
import fr.fidorial.registry.keys.SoundEventKeys;
import fr.fidorial.world.BlockFace;
import fr.fidorial.world.World;
import fr.fidorial.world.block.BlockBehaviour;
import fr.fidorial.world.block.BlockData;
import fr.fidorial.world.block.BlockPlaceContext;
import fr.fidorial.world.block.BlockProperties;
import fr.fidorial.world.block.BlockType;
import fr.fidorial.world.block.Blocks;
import fr.fidorial.world.block.property.Orientation;
import fr.fidorial.world.redstone.RedstoneBehaviour;
import fr.fidorial.world.redstone.RedstoneWorld;
import fr.fidorial.world.redstone.SignalGetter;
import net.kyori.adventure.nbt.CompoundBinaryTag;
import net.kyori.adventure.text.logger.slf4j.ComponentLogger;
import org.jspecify.annotations.Nullable;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/// The crafter: nine slots kept in its block entity, some of which a player may disable, and the
/// recipe they make shown in its window.
///
/// Each time it gets a signal, it crafts once, four game ticks later, and puts the result, with what the
/// ingredients leave, such as an empty bucket, into the container its front face looks at, or else throws it
/// out. A comparator reads how many of its slots are filled or disabled.
///
/// Sources: [Tutorial:Crafter](https://minecraft.wiki/w/Tutorial:Crafter),
/// [Redstone Comparator](https://minecraft.wiki/w/Redstone_Comparator).
public final class CrafterBlock implements BlockBehaviour, RedstoneBehaviour {

    public static final CrafterBlock INSTANCE = new CrafterBlock();

    public static final TypedKey<BlockType> KEY = BlockTypeKeys.CRAFTER;

    private static final ComponentLogger LOGGER = ComponentLogger.logger(CrafterBlock.class);

    /// The game ticks between the signal and the item crafted.
    private static final int CRAFT_DELAY = 4;

    private CrafterBlock() {
    }

    @Override
    public BlockType type() {
        final BlockType type = Blocks.type(KEY);
        Preconditions.checkState(type != null, "The block type %s is not registered", KEY);
        return type;
    }

    /// Like vanilla: the front faces the player; when it faces up or down, the top points away from
    /// the player, or toward them.
    @Override
    public @Nullable BlockData placementState(final BlockPlaceContext context) {
        final BlockData defaults = type().defaultData();
        final BlockFace front = context.lookingDirection().opposite();
        final BlockFace top = switch (front) {
            case DOWN -> context.horizontalFacing().opposite();
            case UP -> context.horizontalFacing();
            default -> BlockFace.UP;
        };
        return defaults.with(BlockProperties.ORIENTATION, Orientation.valueOf(front.name() + "_" + top.name()))
                .with(BlockProperties.TRIGGERED, false)
                .with(BlockProperties.CRAFTING, false);
    }

    @Override
    public boolean use(final Player player, final BlockPosition position, final BlockData data) {
        if (!(player instanceof final ServerPlayer serverPlayer) || !(player.world() instanceof final ServerWorld world)) {
            return false;
        }
        if (world.blockEntityData(position) == null) {
            LOGGER.warn("The crafter at {} has no block entity", position);
        } else {
            serverPlayer.openMenu(new CrafterMenu(serverPlayer, serverPlayer.allocateWindowId(), world, position, shared(world, position)));
        }
        return true;
    }

    /// Like vanilla: the nine slots spill on the ground where the crafter stood.
    @Override
    public void onRemove(final World world, final BlockPosition position, final BlockData data) {
        if (!(world instanceof final ServerWorld serverWorld)) {
            return;
        }
        final CrafterContainer crafter = contents(serverWorld, position);
        if (crafter == null) {
            return;
        }
        for (int slot = 0; slot < crafter.size(); slot++) {
            final ItemStack stack = crafter.get(slot);
            if (!stack.isEmpty()) {
                FidorialServer.getInstance().entities().dropNaturally(serverWorld,
                        position.blockX() + 0.5, position.blockY() + 0.5, position.blockZ() + 0.5, stack);
            }
        }
        // The windows still open on it must not hand the same items out a second time.
        crafter.clear();
    }

    /// Tells the comparators reading the crafter at a position that its slots changed.
    public static void contentsChanged(final ServerWorld world, final BlockPosition position) {
        ContainerBlocks.contentsChanged(world, position, redstone -> redstone.analogOutputChanged(position));
    }

    /// Triggers the crafter as it gets a signal; it shows it is at work until it crafted.
    @Override
    public void neighborChanged(final RedstoneWorld world, final BlockPosition position, final BlockData state,
                                final TypedKey<BlockType> source) {
        final boolean powered = world.hasNeighborSignal(position);
        if (powered == state.get(BlockProperties.TRIGGERED) || !RedstoneEvents.input(world.world(), position, state, powered)) {
            return;
        }
        BlockData triggered = state.with(BlockProperties.TRIGGERED, powered);
        if (powered) {
            triggered = triggered.with(BlockProperties.CRAFTING, true);
            world.scheduleTick(position, KEY, CRAFT_DELAY);
        }
        world.setBlock(position, triggered, RedstoneWorld.Update.SHAPES);
        if (world.world() instanceof final ServerWorld serverWorld) {
            edit(serverWorld, position, crafter -> crafter.setTriggered(powered));
        }
    }

    @Override
    public void tick(final RedstoneWorld world, final BlockPosition position, final BlockData state) {
        world.setBlock(position, state.with(BlockProperties.CRAFTING, false), RedstoneWorld.Update.SHAPES);
        if (!(world.world() instanceof final ServerWorld serverWorld)) {
            return;
        }
        final List<ItemStack> made = new ArrayList<>();
        edit(serverWorld, position, crafter -> craft(crafter, made));
        if (made.isEmpty()) {
            BlockEffects.sound(serverWorld, position, SoundEventKeys.BLOCK_CRAFTER_FAIL, 1.0f, 1.0f);
            return;
        }
        final BlockFace front = front(state);
        for (final ItemStack stack : made) {
            final ItemStack left = Hoppers.insertInto(serverWorld, position.relative(front), stack);
            final ItemStack thrown = left == null ? stack : left;
            if (!thrown.isEmpty()) {
                DispenseActions.throwOut(serverWorld, position, front, thrown);
            }
        }
        BlockEffects.sound(serverWorld, position, SoundEventKeys.BLOCK_CRAFTER_CRAFT, 1.0f, 1.0f);
    }

    /// Crafts once what the grid makes.
    ///
    /// @param made takes the result, then what the ingredients leave; stays empty when the grid makes nothing
    private static void craft(final CrafterContainer crafter, final List<ItemStack> made) {
        final CraftingMatch match = FidorialServer.getInstance().registries().recipes().matchCrafting(crafter.asInput()).orElse(null);
        if (match == null) {
            return;
        }
        made.add(match.result());
        for (int slot = 0; slot < crafter.size(); slot++) {
            final int consumed = match.consumed(slot);
            final ItemStack stack = crafter.get(slot);
            if (consumed <= 0 || stack.isEmpty()) {
                continue;
            }
            final ItemStack remainder = CraftingRemainders.of(stack.withCount(consumed));
            crafter.set(slot, stack.count() <= consumed ? ItemStack.EMPTY : stack.withCount(stack.count() - consumed));
            if (!remainder.isEmpty()) {
                made.add(remainder);
            }
        }
    }

    /// {@return the side the front face of a crafter looks to}
    private static BlockFace front(final BlockData state) {
        final String orientation = state.get(BlockProperties.ORIENTATION).name();
        return BlockFace.valueOf(orientation.substring(0, orientation.indexOf('_')));
    }

    /// Changes the slots of the crafter, those its viewers share while its window is open, and saves them.
    private static void edit(final ServerWorld world, final BlockPosition position, final Consumer<CrafterContainer> change) {
        final CrafterContainer crafter = contents(world, position);
        if (crafter != null) {
            change.accept(crafter);
            save(world, position, crafter);
        }
    }

    /// Saves the slots of the crafter at a position, and tells the comparators reading it.
    public static void save(final ServerWorld world, final BlockPosition position, final CrafterContainer crafter) {
        try {
            world.setBlockEntityData(position, crafter.save(world.blockEntityData(position)));
            contentsChanged(world, position);
        } catch (final IOException exception) {
            LOGGER.error("Unable to save the crafter at {}", position, exception);
        }
    }

    /// {@return the slots of the crafter at a position, those its viewers share while its window is open;
    /// {@code null} when it has none or they cannot be read}
    private static @Nullable CrafterContainer contents(final ServerWorld world, final BlockPosition position) {
        final CrafterContainer viewed = viewed(world, position);
        return viewed == null ? read(world, position) : viewed;
    }

    /// {@return the slots the viewers of the crafter at a position share, {@code null} while nobody looks into it}
    public static @Nullable CrafterContainer viewed(final ServerWorld world, final BlockPosition position) {
        return FidorialServer.getInstance().players().blockViewers().count(world.key(), position) > 0 ? shared(world, position) : null;
    }

    /// {@return the slots every viewer of the crafter shares}, read from its block entity by the first one; it opens
    /// empty when they cannot be
    private static CrafterContainer shared(final ServerWorld world, final BlockPosition position) {
        return FidorialServer.getInstance().players().blockViewers().shared(world.key(), position,
                () -> Objects.requireNonNullElseGet(read(world, position), CrafterContainer::new));
    }

    private static @Nullable CrafterContainer read(final ServerWorld world, final BlockPosition position) {
        final CompoundBinaryTag data = world.blockEntityData(position);
        if (data == null) {
            return null;
        }
        try {
            return CrafterContainer.load(data);
        } catch (final IOException exception) {
            LOGGER.error("Unable to read the crafter at {}", position, exception);
            return null;
        }
    }

    @Override
    public boolean hasAnalogOutput(final BlockData state) {
        return true;
    }

    /// How many slots are filled or disabled.
    @Override
    public int analogOutput(final SignalGetter world, final BlockPosition position, final BlockData state, final BlockFace direction) {
        final CrafterContainer crafter = world.world() instanceof final ServerWorld serverWorld ? contents(serverWorld, position) : null;
        int used = 0;
        for (int slot = 0; crafter != null && slot < crafter.size(); slot++) {
            if (crafter.isSlotDisabled(slot) || !crafter.get(slot).isEmpty()) {
                used++;
            }
        }
        return used;
    }
}
