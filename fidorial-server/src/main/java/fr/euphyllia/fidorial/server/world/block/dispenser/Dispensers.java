package fr.euphyllia.fidorial.server.world.block.dispenser;

import fr.euphyllia.fidorial.server.FidorialServer;
import fr.euphyllia.fidorial.server.events.SimpleEventBus;
import fr.euphyllia.fidorial.server.events.block.BlockDispenseEventImpl;
import fr.euphyllia.fidorial.server.inventory.BlockDispenserInventory;
import fr.euphyllia.fidorial.server.inventory.BlockEntityInventory;
import fr.euphyllia.fidorial.server.world.ServerWorld;
import fr.euphyllia.fidorial.server.world.block.hopper.Hoppers;
import fr.fidorial.event.block.BlockDispenseEvent;
import fr.fidorial.item.ItemStack;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.registry.keys.GameEventKeys;
import fr.fidorial.world.BlockFace;
import fr.fidorial.world.block.BlockData;
import fr.fidorial.world.block.data.Directional;
import net.kyori.adventure.text.logger.slf4j.ComponentLogger;

import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/**
 * Makes a dispenser or a dropper act, once the pulse that triggered it is due, as vanilla does.
 *
 * <p>The block takes a slot at random among those holding something, and tries the actions of the
 * behaviour of its item in order, as {@link DispenseBehaviors} gives them: the first one that acts
 * shows smoke and clicks, and the slot keeps what is left of the stack, what the item leaves once
 * used, such as an empty bucket, going into another slot. An action may also stop the others
 * without acting, and it then clicks its failure. When no action acts, or no slot holds anything,
 * the block clicks its failure, and keeps its items.</p>
 *
 * <p>Runs on the thread of the region owning the block. Players looking into the block from other
 * regions may click its slots at the same time: the stack being dispensed is taken out of its slot
 * while the block acts, and what is left of it goes back once it is done, into another slot if the
 * slot was filled meanwhile, or out of the block when it is full.</p>
 */
public final class Dispensers {

    private static final ComponentLogger LOGGER = ComponentLogger.logger(Dispensers.class);

    private Dispensers() {
        throw new UnsupportedOperationException("Dispensers cannot be instantiated.");
    }

    /**
     * Makes the block at a position act.
     *
     * @param world    the world of the block
     * @param position where the block is
     * @param state    the state of the block
     * @param block    the dispenser or the dropper
     */
    static void dispense(final ServerWorld world, final BlockPosition position, final BlockData state,
                         final DispenserBlock block) {
        if (world.blockEntityData(position) == null) {
            LOGGER.warn("Ignoring the {} at {} triggered without its block entity", block.key().key().asString(), position);
            return;
        }
        final BlockFace facing = state instanceof final Directional directional ? directional.getFacing() : BlockFace.NORTH;
        final BlockDispenserInventory inventory = block.inventory(world, position);
        final DispenseSource source = new DispenseSource(world, position, state, block, facing, inventory);

        final ItemStack[] contents = inventory.contents();
        final int slot = randomSlot(contents);
        if (slot < 0) {
            source.levelEvent(DispenseSource.FAIL_SOUND_EVENT, 0);
            if (FidorialServer.isInitialized()) {
                FidorialServer.getInstance().debug().gameEvents().emit(world, GameEventKeys.BLOCK_ACTIVATE, position);
            }
            return;
        }
        final ItemStack stack = contents[slot];
        if (refused(inventory, slot, stack) || !take(inventory, slot, stack)) {
            return;
        }
        ItemStack remaining = stack;
        try {
            remaining = act(source, DispenseBehaviors.actions(block, stack), stack);
        } finally {
            giveBack(source, slot, remaining);
            for (final ItemStack leftover : source.leftovers()) {
                store(source, leftover);
            }
        }
    }

    /**
     * {@return a slot drawn at random among those holding something, each as likely, {@code -1}
     * when all are empty}
     */
    static int randomSlot(final ItemStack[] contents) {
        final ThreadLocalRandom random = ThreadLocalRandom.current();
        int chosen = -1;
        int seen = 0;
        for (int slot = 0; slot < contents.length; slot++) {
            // the n-th slot holding something replaces the one chosen so far one time out of n
            if (!contents[slot].isEmpty() && random.nextInt(++seen) == 0) {
                chosen = slot;
            }
        }
        return chosen;
    }

    /**
     * Tries the actions in order, until one acts or stops the others.
     *
     * @return what is left of the stack
     */
    private static ItemStack act(final DispenseSource source, final List<DispenseAction> actions, final ItemStack stack) {
        for (final DispenseAction action : actions) {
            final DispenseResult result;
            try {
                result = action.execute(source, stack);
            } catch (final RuntimeException exception) {
                LOGGER.error("The dispense action {} failed at {}, the next one tries", action, source.position(), exception);
                continue;
            }
            if (!result.stops()) {
                continue;
            }
            action.playAnimation(source);
            if (result instanceof DispenseResult.Success(final ItemStack remaining)) {
                action.playSuccessSound(source);
                return remaining;
            }
            action.playFailureSound(source);
            return stack;
        }
        source.levelEvent(DispenseSource.FAIL_SOUND_EVENT, 0);
        source.levelEvent(DispenseSource.SMOKE_EVENT, source.facing().ordinal());
        return stack;
    }

    /**
     * Takes the stack out of its slot, as one step against the players looking into the block.
     *
     * @return {@code false} if the slot no longer holds the stack, which then stays where it is
     */
    private static boolean take(final BlockDispenserInventory inventory, final int slot, final ItemStack stack) {
        final AtomicBoolean taken = new AtomicBoolean();
        BlockEntityInventory.atomically(List.of(inventory), () -> {
            if (inventory.isPresent() && inventory.get(slot).equals(stack)) {
                inventory.set(slot, ItemStack.EMPTY);
                taken.set(true);
            }
        });
        return taken.get();
    }

    /**
     * Puts what is left of the stack back: into its slot when it is still empty, into the others
     * otherwise, and what does not fit out of the front of the block, as {@link #store} does.
     */
    private static void giveBack(final DispenseSource source, final int slot, final ItemStack remaining) {
        if (remaining.isEmpty()) {
            return;
        }
        final BlockDispenserInventory inventory = source.inventory();
        final AtomicReference<ItemStack> left = new AtomicReference<>(remaining);
        BlockEntityInventory.atomically(List.of(inventory), () -> {
            if (inventory.isPresent() && inventory.get(slot).isEmpty()) {
                inventory.set(slot, remaining);
                left.set(ItemStack.EMPTY);
            }
        });
        store(source, left.get());
    }

    /**
     * Puts items into the slots of the block, and throws what does not fit out of its front, with
     * a click and smoke, as vanilla does with what is left of an item once used.
     */
    private static void store(final DispenseSource source, final ItemStack items) {
        if (items.isEmpty()) {
            return;
        }
        final ItemStack notInserted = Hoppers.insertInto(source.world(), source.position(), items);
        final ItemStack spilled = notInserted == null ? items : notInserted;
        if (!spilled.isEmpty()) {
            DispenseActions.spawnItem(source, spilled, DispenseActions.DROP_ACCURACY);
            source.levelEvent(DispenseSource.DISPENSE_SOUND_EVENT, 0);
            source.levelEvent(DispenseSource.SMOKE_EVENT, source.facing().ordinal());
        }
    }

    /**
     * {@return {@code true} if a listener cancelled the dispensing}
     */
    private static boolean refused(final BlockDispenserInventory inventory, final int slot, final ItemStack stack) {
        if (!FidorialServer.isInitialized()
                || !(FidorialServer.getInstance().events() instanceof final SimpleEventBus bus)
                || !bus.hasListeners(BlockDispenseEvent.class)) {
            return false;
        }
        return bus.post(new BlockDispenseEventImpl(inventory, slot, stack)).isCancelled();
    }
}
