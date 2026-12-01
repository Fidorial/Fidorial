package fr.euphyllia.fidorial.server.world.structure.layout;

import fr.euphyllia.fidorial.server.registry.data.LootTable;
import fr.euphyllia.fidorial.server.world.chunk.BlockState;
import fr.euphyllia.fidorial.server.world.generation.random.LegacyRandom;
import fr.euphyllia.fidorial.server.world.structure.BlockValidator;
import fr.euphyllia.fidorial.server.world.structure.StructureBlocks;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.registry.keys.BlockTypeKeys;
import net.kyori.adventure.nbt.CompoundBinaryTag;

import java.util.Map;

/**
 * The data markers the template structures understand.
 */
final class Markers {

    private Markers() {
    }

    static CompoundBinaryTag lootData(final TypedKey<LootTable> lootTable, final LegacyRandom random) {
        return CompoundBinaryTag.builder()
                .putString("LootTable", lootTable.key().asString())
                .putLong("LootTableSeed", random.nextLong())
                .build();
    }

    /**
     * {@return a handler giving a loot table to the container just below a marker, the table picked by the marker text}
     */
    static TemplatePiece.MarkerHandler lootBelow(final Map<String, TypedKey<LootTable>> tables) {
        return (marker, x, y, z, target, random) -> {
            final TypedKey<LootTable> table = tables.get(marker.metadata());
            if (table == null || !target.contains(x, y - 1, z)) {
                return;
            }
            final BlockState container = target.get(x, y - 1, z);
            if (container.blockEntityType() != null) {
                target.set(x, y - 1, z, container, lootData(table, random));
            }
        };
    }

    /**
     * {@return a handler putting a chest with a loot table where a {@code chest} marker is}
     */
    static TemplatePiece.MarkerHandler chestHere(final BlockValidator validator, final TypedKey<LootTable> table) {
        return (marker, x, y, z, target, random) -> {
            if (!marker.metadata().equals("chest") || !target.contains(x, y, z)) {
                return;
            }
            final boolean water = target.get(x, y, z).isWater();
            final BlockState chest = StructureBlocks.resolve(validator, BlockTypeKeys.CHEST,
                    Map.of("waterlogged", Boolean.toString(water)));
            if (chest != null) {
                target.set(x, y, z, chest, lootData(table, random));
            }
        };
    }
}
