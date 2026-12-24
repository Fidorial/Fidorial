package fr.euphyllia.fidorial.server.world.block.redstone;

import fr.euphyllia.fidorial.server.entity.AbstractEntity;
import fr.euphyllia.fidorial.server.entity.AbstractLivingEntity;
import fr.euphyllia.fidorial.server.world.block.BlockEffects;
import fr.euphyllia.fidorial.server.world.redstone.RedstoneEvents;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.registry.keys.BlockTypeKeys;
import fr.fidorial.world.BlockFace;
import fr.fidorial.world.block.BlockData;
import fr.fidorial.world.block.BlockPlaceContext;
import fr.fidorial.world.block.BlockType;
import fr.fidorial.world.block.data.AnaloguePowerable;
import fr.fidorial.world.block.data.Powerable;
import fr.fidorial.world.redstone.RedstoneWorld;
import fr.fidorial.world.redstone.SignalGetter;
import fr.fidorial.world.redstone.SupportType;
import org.jspecify.annotations.Nullable;

/// A pressure plate: on while something stands on it, it powers what is around it, and the block under it
/// through.
///
/// Anything presses a wooden or a weighted plate, only players and mobs press a stone one. A plate
/// pressed looks again every twenty game ticks, ten for a weighted one, and pops back up once nothing is on
/// it. The signal of a weighted plate grows with what stands on it: one per entity for the light one, one
/// for ten entities, rounded up, for the heavy one.
///
/// Sources: [Pressure Plate](https://minecraft.wiki/w/Pressure_Plate),
/// [Light Weighted Pressure Plate](https://minecraft.wiki/w/Light_Weighted_Pressure_Plate),
/// [Heavy Weighted Pressure
/// Plate](https://minecraft.wiki/w/Heavy_Weighted_Pressure_Plate).
public final class PressurePlateBlock extends SignalBlock implements TouchedBlock {

    private static final int INTERVAL = 20;
    private static final int WEIGHTED_INTERVAL = 10;

    /// How many entities one level of the signal of a heavy plate stands for.
    private static final int ENTITIES_PER_HEAVY_LEVEL = 10;

    /// Where what presses the plate stands: over the plate, up to a quarter of a block high.
    private static final Contacts.Zone PRESSED = new Contacts.Zone(1.0 / 16.0, 0.0, 1.0 / 16.0, 15.0 / 16.0, 0.25, 15.0 / 16.0);

    private final BlockMaterial material;

    PressurePlateBlock(final TypedKey<BlockType> key, final BlockMaterial material) {
        super(key);
        this.material = material;
    }

    private boolean isWeighted() {
        return material == BlockMaterial.METAL;
    }

    /// {@return {@code true} if a plate can lie at a position}: on a block that holds something by the rim of
    /// its top, or by its middle, as a fence does
    private static boolean canLieAt(final SignalGetter world, final BlockPosition position) {
        return isHeld(world, position, BlockFace.DOWN, SupportType.RIGID) || isHeld(world, position, BlockFace.DOWN, SupportType.CENTER);
    }

    @Override
    public @Nullable BlockData placementState(final BlockPlaceContext context) {
        return canLieAt(redstone(context), context.pos()) ? super.placementState(context) : null;
    }

    private static int level(final BlockData state) {
        if (state instanceof final AnaloguePowerable weighted) {
            return weighted.getPower();
        }
        return state instanceof final Powerable plate && plate.isPowered() ? FULL_SIGNAL : 0;
    }

    @Override
    public int signal(final SignalGetter world, final BlockPosition position, final BlockData state, final BlockFace direction) {
        return level(state);
    }

    @Override
    public int directSignal(final SignalGetter world, final BlockPosition position, final BlockData state, final BlockFace direction) {
        return direction == BlockFace.UP ? level(state) : 0;
    }

    private boolean isPressedBy(final AbstractEntity entity) {
        return material != BlockMaterial.STONE || entity instanceof AbstractLivingEntity;
    }

    /// {@return the signal the plate should give for what stands on it now}
    private int expectedLevel(final RedstoneWorld world, final BlockPosition position) {
        final int count = Contacts.entities(world, position, PRESSED, this::isPressedBy).size();
        if (!isWeighted()) {
            return count > 0 ? FULL_SIGNAL : 0;
        }
        final int level = key().equals(BlockTypeKeys.HEAVY_WEIGHTED_PRESSURE_PLATE)
                ? Math.ceilDiv(count, ENTITIES_PER_HEAVY_LEVEL)
                : count;
        return Math.min(level, FULL_SIGNAL);
    }

    @Override
    public void touched(final RedstoneWorld world, final BlockPosition position, final BlockData state, final AbstractEntity entity) {
        if (level(state) == 0 && isPressedBy(entity) && Contacts.touches(entity, position, PRESSED)) {
            update(world, position, state);
        }
    }

    @Override
    public void tick(final RedstoneWorld world, final BlockPosition position, final BlockData state) {
        if (level(state) > 0) {
            update(world, position, state);
        }
    }

    /// Matches the signal of the plate with what stands on it, and looks again later while it is pressed.
    private void update(final RedstoneWorld world, final BlockPosition position, final BlockData state) {
        final int current = level(state);
        final int expected = expectedLevel(world, position);
        int now = current;
        if (current != expected && RedstoneEvents.output(world.world(), position, state, current, expected)) {
            final BlockData pressed = state instanceof final AnaloguePowerable weighted
                    ? weighted.withPower(expected)
                    : ((Powerable) state).withPowered(expected > 0);
            if (world.setBlock(position, pressed, RedstoneWorld.Update.SHAPES)) {
                now = expected;
                tellThrough(world, position, BlockFace.DOWN);
                if (current == 0 || expected == 0) {
                    final boolean on = expected > 0;
                    BlockEffects.sound(world.world(), position, material.plateClick(on), 0.4f, 1.0f);
                    BlockEffects.activated(world.world(), position, on);
                }
            }
        }
        if (now > 0) {
            world.scheduleTick(position, key(), isWeighted() ? WEIGHTED_INTERVAL : INTERVAL);
        }
    }

    @Override
    public void onRemoved(final RedstoneWorld world, final BlockPosition position, final BlockData state) {
        if (level(state) > 0) {
            tellThrough(world, position, BlockFace.DOWN);
        }
    }

    @Override
    public BlockData updateShape(final RedstoneWorld world, final BlockPosition position, final BlockData state,
                                 final BlockFace direction, final BlockData neighbor) {
        return direction == BlockFace.DOWN && !canLieAt(world, position) ? air() : state;
    }
}
