package fr.euphyllia.fidorial.server.world.storage.datafixers.minecraft.V26_4.chunk;

import ca.spottedleaf.converter.DataConverter;
import ca.spottedleaf.converter.types.ListType;
import ca.spottedleaf.converter.types.MapType;
import org.jspecify.annotations.Nullable;

import java.util.Map;

/**
 * Renames the flowing fluids, gone from the fluid registry in 26.4 (data version 5123): a fluid
 * tick scheduled for {@code minecraft:flowing_water} or {@code minecraft:flowing_lava} is now
 * scheduled for {@code minecraft:water} or {@code minecraft:lava}.
 *
 * <p>Vanilla renames the fluids wherever a chunk names one: its {@code fluid_ticks}, and the
 * {@code neighbor_fluid_ticks} its {@code UpgradeData} keeps for the chunks around it. Without this,
 * the ticks of an older world would name an unknown fluid and be dropped, leaving its flowing
 * water and lava still until a neighbour changed.</p>
 */
public final class V5123 extends DataConverter<MapType, MapType> {

    public static final int TO_VERSION = 5123;

    private static final Map<String, String> RENAMES = Map.of(
            "minecraft:flowing_water", "minecraft:water",
            "minecraft:flowing_lava", "minecraft:lava");

    private static final String FLUID_TICKS = "fluid_ticks";
    private static final String UPGRADE_DATA = "UpgradeData";
    private static final String NEIGHBOR_FLUID_TICKS = "neighbor_fluid_ticks";
    private static final String TICKED = "i";

    public V5123() {
        super(TO_VERSION);
    }

    @Override
    public @Nullable MapType convert(final @Nullable MapType chunk, final long sourceVersion, final long toVersion) {
        if (chunk == null) {
            return null;
        }
        renameTicks(chunk, FLUID_TICKS);
        final MapType upgrade = chunk.getMap(UPGRADE_DATA, null);
        if (upgrade != null && renameTicks(upgrade, NEIGHBOR_FLUID_TICKS)) {
            // the map read is a copy: it goes back into the chunk once changed
            chunk.setMap(UPGRADE_DATA, upgrade);
        }
        return chunk;
    }

    /**
     * Renames the fluid of every tick of a list.
     *
     * @param holder the compound holding the list
     * @param key    the name of the list
     * @return {@code true} if a tick was renamed, and the list written back into {@code holder}
     */
    private static boolean renameTicks(final MapType holder, final String key) {
        final ListType ticks = holder.getListUnchecked(key, null);
        if (ticks == null) {
            return false;
        }
        boolean renamed = false;
        for (int i = 0, len = ticks.size(); i < len; ++i) {
            final MapType tick = ticks.getMap(i, null);
            if (tick == null) {
                continue;
            }
            final String renamedFluid = RENAMES.get(tick.getString(TICKED, null));
            if (renamedFluid != null) {
                tick.setString(TICKED, renamedFluid);
                ticks.setMap(i, tick);
                renamed = true;
            }
        }
        if (renamed) {
            holder.setList(key, ticks);
        }
        return renamed;
    }
}
