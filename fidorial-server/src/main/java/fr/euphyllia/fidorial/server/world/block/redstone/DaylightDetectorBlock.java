package fr.euphyllia.fidorial.server.world.block.redstone;

import fr.euphyllia.fidorial.server.entity.ai.Brightness;
import fr.euphyllia.fidorial.server.world.ServerWorld;
import fr.euphyllia.fidorial.server.world.block.blockentity.TickingBlockEntities;
import fr.euphyllia.fidorial.server.world.redstone.RedstoneEvents;
import fr.euphyllia.fidorial.server.world.storage.Dimension;
import fr.fidorial.entity.player.Player;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.registry.keys.BlockTypeKeys;
import fr.fidorial.world.BlockFace;
import fr.fidorial.world.block.BlockData;
import fr.fidorial.world.block.BlockProperties;
import fr.fidorial.world.redstone.RedstoneWorld;
import fr.fidorial.world.redstone.SignalGetter;
import fr.fidorial.world.time.DayNightCycle;

/// The daylight detector: its signal follows the height of the sun, dimmed by the rain and by what stands
/// between it and the sky; inverted by a player using it, it grows as the light of the sky fades.
///
/// It looks at the sky once a second. It powers what is around it, but no block through.
///
/// Source: [Daylight Detector](https://minecraft.wiki/w/Daylight_Detector), whose table of
/// signals by the time of the day is copied below.
public final class DaylightDetectorBlock extends SignalBlock implements TickingBlockEntities.Ticker {

    public static final DaylightDetectorBlock INSTANCE = new DaylightDetectorBlock();

    private static final int INTERVAL = 20;
    private static final int FULL_LIGHT = 15;

    /// When the signal reaches each level, from `1` up, as the sun rises, and the last tick it is
    /// still at it, as the sun sets.
    private static final DayTable CLEAR = new DayTable(
            new int[]{22331, 22782, 23070, 23297, 23530, 23768, 23961, 167, 536, 934, 1372, 1866, 2445, 3176, 4295},
            new int[]{13669, 13218, 12930, 12704, 12470, 12232, 12040, 11834, 11464, 11066, 10628, 10135, 9556, 8825, 7705});
    private static final DayTable RAIN = new DayTable(
            new int[]{22331, 22799, 23232, 23505, 23746, 23992, 395, 883, 1430, 2070, 2876, 4109},
            new int[]{13669, 13202, 12768, 12496, 12255, 12009, 11606, 11118, 10570, 9930, 9124, 7891});
    private static final DayTable THUNDER = new DayTable(
            new int[]{22331, 22944, 23353, 23701, 60, 442, 1040, 1736, 2609, 3943},
            new int[]{13669, 13057, 12647, 12299, 11940, 11559, 10961, 10265, 9391, 8058});

    private DaylightDetectorBlock() {
        super(BlockTypeKeys.DAYLIGHT_DETECTOR);
    }

    @Override
    public boolean use(final Player player, final BlockPosition position, final BlockData data) {
        if (!mayBuild(player) || !(player.world() instanceof final ServerWorld world)) {
            return false;
        }
        final BlockData switched = data.with(BlockProperties.INVERTED, !data.get(BlockProperties.INVERTED));
        redstone(world).setBlock(position, switched, RedstoneWorld.Update.SHAPES);
        update(world, position, switched);
        return true;
    }

    @Override
    public int signal(final SignalGetter world, final BlockPosition position, final BlockData state, final BlockFace direction) {
        return state.get(BlockProperties.POWER);
    }

    @Override
    public void tick(final ServerWorld world, final BlockPosition position, final long currentTick) {
        if (currentTick % INTERVAL != 0) {
            return;
        }
        final BlockData state = redstone(world).blockAt(position);
        if (state != null && state.key().equals(key())) {
            update(world, position, state);
        }
    }

    private static void update(final ServerWorld world, final BlockPosition position, final BlockData state) {
        final int current = state.get(BlockProperties.POWER);
        final int expected = state.get(BlockProperties.INVERTED) ? nightLevel(world, position) : dayLevel(world, position);
        if (current != expected && RedstoneEvents.output(world, position, state, current, expected)) {
            redstone(world).setBlock(position, state.with(BlockProperties.POWER, expected), RedstoneWorld.Update.NEIGHBORS);
        }
    }

    /// {@return the signal by day}: the one of the table under an open sky, less in the shade; none where the
    /// sun never shines
    private static int dayLevel(final ServerWorld world, final BlockPosition position) {
        if (!world.dimensionType().hasSkylight() || Dimension.THE_END.id().equals(world.dimension().id())) {
            return 0;
        }
        final DayTable table = world.weather().isThundering() ? THUNDER : world.weather().isRaining() ? RAIN : CLEAR;
        final int open = table.level(world.dayNightCycle().timeOfDay());
        final int sky = world.skyLightAt(position.blockX(), position.blockY(), position.blockZ());
        return Math.round(open * sky / (float) FULL_LIGHT);
    }

    /// {@return the signal inverted}: what is missing of the light of the sky
    private static int nightLevel(final ServerWorld world, final BlockPosition position) {
        if (!world.dimensionType().hasSkylight()) {
            return FULL_SIGNAL;
        }
        final int sky = world.skyLightAt(position.blockX(), position.blockY(), position.blockZ()) - Brightness.skyDarkening(world);
        return Math.clamp(FULL_LIGHT - sky, 0, FULL_SIGNAL);
    }

    /// The signal by the time of the day, in one kind of weather.
    ///
    /// @param from the time each level is reached at, before noon
    /// @param to   the last time each level is held at, after noon
    private record DayTable(int[] from, int[] to) {

        private static final int MIDNIGHT = 18000;

        /// {@return the signal at a time of the day}
        int level(final int time) {
            final int now = sinceMidnight(time);
            int level = 0;
            while (level < from.length && now >= sinceMidnight(from[level]) && now <= sinceMidnight(to[level])) {
                level++;
            }
            return level;
        }

        private static int sinceMidnight(final int time) {
            return Math.floorMod(time - MIDNIGHT, DayNightCycle.DAY_LENGTH);
        }
    }
}
