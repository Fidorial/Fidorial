package fr.euphyllia.fidorial.server.world.tick;

import fr.euphyllia.fidorial.server.world.fluid.FluidType;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.world.block.BlockType;

import java.util.ArrayList;
import java.util.List;

/// The ticks pending for the blocks and the fluids of a chunk, in the order they were scheduled, and its
/// blocks waiting for a chunk nearby.
///
/// @param blocks  the block ticks
/// @param fluids  the fluid ticks
/// @param waiting the blocks to look at again once a chunk nearby is loaded
public record ChunkTicks(List<PendingTick<TypedKey<BlockType>>> blocks, List<PendingTick<FluidType>> fluids,
                         List<WaitingBlock> waiting) {

    /// No tick at all.
    public static final ChunkTicks NONE = new ChunkTicks(List.of(), List.of());

    public ChunkTicks {
        blocks = List.copyOf(blocks);
        fluids = List.copyOf(fluids);
        waiting = List.copyOf(waiting);
    }

    /// Ticks, without any block waiting.
    ///
    /// @param blocks the block ticks
    /// @param fluids the fluid ticks
    public ChunkTicks(final List<PendingTick<TypedKey<BlockType>>> blocks, final List<PendingTick<FluidType>> fluids) {
        this(blocks, fluids, List.of());
    }

    /// {@return {@code true} if no tick is pending and no block waits}
    public boolean isEmpty() {
        return blocks.isEmpty() && fluids.isEmpty() && waiting.isEmpty();
    }

    /// {@return these ticks, then those of another list}
    ///
    /// @param more the ticks scheduled after these
    public ChunkTicks and(final ChunkTicks more) {
        if (more.isEmpty()) {
            return this;
        }
        if (isEmpty()) {
            return more;
        }
        final List<PendingTick<TypedKey<BlockType>>> allBlocks = new ArrayList<>(blocks);
        allBlocks.addAll(more.blocks);
        final List<PendingTick<FluidType>> allFluids = new ArrayList<>(fluids);
        allFluids.addAll(more.fluids);
        final List<WaitingBlock> allWaiting = new ArrayList<>(waiting);
        allWaiting.addAll(more.waiting);
        return new ChunkTicks(allBlocks, allFluids, allWaiting);
    }
}
