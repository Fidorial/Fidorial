package fr.euphyllia.fidorial.server.registry.keys.worldgen;

import fr.euphyllia.fidorial.server.registry.ServerRegistryKey;
import fr.euphyllia.fidorial.server.world.generation.material.MaterialRuleDefinition;
import fr.fidorial.annotation.MinecraftData;
import fr.fidorial.registry.TypedKey;
import java.util.List;
import java.util.stream.Stream;
import net.kyori.adventure.key.KeyPattern;

/**
 * Typed keys for entries in the {@code minecraft:worldgen/material_rule} registry.
 */
@MinecraftData
public final class MaterialRuleKeys {
    /**
     * Key for {@code minecraft:bedrock_floor}.
     */
    public static final TypedKey<MaterialRuleDefinition> BEDROCK_FLOOR = create("bedrock_floor");

    /**
     * Key for {@code minecraft:bedrock_roof}.
     */
    public static final TypedKey<MaterialRuleDefinition> BEDROCK_ROOF = create("bedrock_roof");

    /**
     * Key for {@code minecraft:end}.
     */
    public static final TypedKey<MaterialRuleDefinition> END = create("end");

    /**
     * Key for {@code minecraft:nether}.
     */
    public static final TypedKey<MaterialRuleDefinition> NETHER = create("nether");

    /**
     * Key for {@code minecraft:overworld}.
     */
    public static final TypedKey<MaterialRuleDefinition> OVERWORLD = create("overworld");

    /**
     * Key for {@code minecraft:overworld/biome_surface}.
     */
    public static final TypedKey<MaterialRuleDefinition> OVERWORLD_BIOME_SURFACE = create("overworld/biome_surface");

    /**
     * Key for {@code minecraft:overworld/biome_surface/dappled_forest}.
     */
    public static final TypedKey<MaterialRuleDefinition> OVERWORLD_BIOME_SURFACE_DAPPLED_FOREST = create("overworld/biome_surface/dappled_forest");

    /**
     * Key for {@code minecraft:overworld/biome_surface/default}.
     */
    public static final TypedKey<MaterialRuleDefinition> OVERWORLD_BIOME_SURFACE_DEFAULT = create("overworld/biome_surface/default");

    /**
     * Key for {@code minecraft:overworld/biome_surface/dripstone_caves}.
     */
    public static final TypedKey<MaterialRuleDefinition> OVERWORLD_BIOME_SURFACE_DRIPSTONE_CAVES = create("overworld/biome_surface/dripstone_caves");

    /**
     * Key for {@code minecraft:overworld/biome_surface/frozen_peaks}.
     */
    public static final TypedKey<MaterialRuleDefinition> OVERWORLD_BIOME_SURFACE_FROZEN_PEAKS = create("overworld/biome_surface/frozen_peaks");

    /**
     * Key for {@code minecraft:overworld/biome_surface/grove}.
     */
    public static final TypedKey<MaterialRuleDefinition> OVERWORLD_BIOME_SURFACE_GROVE = create("overworld/biome_surface/grove");

    /**
     * Key for {@code minecraft:overworld/biome_surface/ice_caves}.
     */
    public static final TypedKey<MaterialRuleDefinition> OVERWORLD_BIOME_SURFACE_ICE_CAVES = create("overworld/biome_surface/ice_caves");

    /**
     * Key for {@code minecraft:overworld/biome_surface/ice_spikes}.
     */
    public static final TypedKey<MaterialRuleDefinition> OVERWORLD_BIOME_SURFACE_ICE_SPIKES = create("overworld/biome_surface/ice_spikes");

    /**
     * Key for {@code minecraft:overworld/biome_surface/jagged_peaks}.
     */
    public static final TypedKey<MaterialRuleDefinition> OVERWORLD_BIOME_SURFACE_JAGGED_PEAKS = create("overworld/biome_surface/jagged_peaks");

    /**
     * Key for {@code minecraft:overworld/biome_surface/mangrove_swamp}.
     */
    public static final TypedKey<MaterialRuleDefinition> OVERWORLD_BIOME_SURFACE_MANGROVE_SWAMP = create("overworld/biome_surface/mangrove_swamp");

    /**
     * Key for {@code minecraft:overworld/biome_surface/mushroom_fields}.
     */
    public static final TypedKey<MaterialRuleDefinition> OVERWORLD_BIOME_SURFACE_MUSHROOM_FIELDS = create("overworld/biome_surface/mushroom_fields");

    /**
     * Key for {@code minecraft:overworld/biome_surface/old_growth_pine_taiga}.
     */
    public static final TypedKey<MaterialRuleDefinition> OVERWORLD_BIOME_SURFACE_OLD_GROWTH_PINE_TAIGA = create("overworld/biome_surface/old_growth_pine_taiga");

    /**
     * Key for {@code minecraft:overworld/biome_surface/snowy_slopes}.
     */
    public static final TypedKey<MaterialRuleDefinition> OVERWORLD_BIOME_SURFACE_SNOWY_SLOPES = create("overworld/biome_surface/snowy_slopes");

    /**
     * Key for {@code minecraft:overworld/biome_surface/stony_peaks}.
     */
    public static final TypedKey<MaterialRuleDefinition> OVERWORLD_BIOME_SURFACE_STONY_PEAKS = create("overworld/biome_surface/stony_peaks");

    /**
     * Key for {@code minecraft:overworld/biome_surface/stony_shore}.
     */
    public static final TypedKey<MaterialRuleDefinition> OVERWORLD_BIOME_SURFACE_STONY_SHORE = create("overworld/biome_surface/stony_shore");

    /**
     * Key for {@code minecraft:overworld/biome_surface/sulfur_caves}.
     */
    public static final TypedKey<MaterialRuleDefinition> OVERWORLD_BIOME_SURFACE_SULFUR_CAVES = create("overworld/biome_surface/sulfur_caves");

    /**
     * Key for {@code minecraft:overworld/biome_surface/windswept_gravelly_hills}.
     */
    public static final TypedKey<MaterialRuleDefinition> OVERWORLD_BIOME_SURFACE_WINDSWEPT_GRAVELLY_HILLS = create("overworld/biome_surface/windswept_gravelly_hills");

    /**
     * Key for {@code minecraft:overworld/biome_surface/windswept_hills}.
     */
    public static final TypedKey<MaterialRuleDefinition> OVERWORLD_BIOME_SURFACE_WINDSWEPT_HILLS = create("overworld/biome_surface/windswept_hills");

    /**
     * Key for {@code minecraft:overworld/biome_surface/windswept_savanna}.
     */
    public static final TypedKey<MaterialRuleDefinition> OVERWORLD_BIOME_SURFACE_WINDSWEPT_SAVANNA = create("overworld/biome_surface/windswept_savanna");

    /**
     * Key for {@code minecraft:overworld/copper_ore_vein}.
     */
    public static final TypedKey<MaterialRuleDefinition> OVERWORLD_COPPER_ORE_VEIN = create("overworld/copper_ore_vein");

    /**
     * Key for {@code minecraft:overworld/gravel_or_stone_if_ceiling}.
     */
    public static final TypedKey<MaterialRuleDefinition> OVERWORLD_GRAVEL_OR_STONE_IF_CEILING = create("overworld/gravel_or_stone_if_ceiling");

    /**
     * Key for {@code minecraft:overworld/ice_cave_bands}.
     */
    public static final TypedKey<MaterialRuleDefinition> OVERWORLD_ICE_CAVE_BANDS = create("overworld/ice_cave_bands");

    /**
     * Key for {@code minecraft:overworld/iron_ore_vein}.
     */
    public static final TypedKey<MaterialRuleDefinition> OVERWORLD_IRON_ORE_VEIN = create("overworld/iron_ore_vein");

    /**
     * Key for {@code minecraft:overworld/powder_snow_surface}.
     */
    public static final TypedKey<MaterialRuleDefinition> OVERWORLD_POWDER_SNOW_SURFACE = create("overworld/powder_snow_surface");

    /**
     * Key for {@code minecraft:overworld/powder_snow_under_surface}.
     */
    public static final TypedKey<MaterialRuleDefinition> OVERWORLD_POWDER_SNOW_UNDER_SURFACE = create("overworld/powder_snow_under_surface");

    /**
     * Key for {@code minecraft:overworld/sand_or_sandstone_if_ceiling}.
     */
    public static final TypedKey<MaterialRuleDefinition> OVERWORLD_SAND_OR_SANDSTONE_IF_CEILING = create("overworld/sand_or_sandstone_if_ceiling");

    /**
     * Key for {@code minecraft:overworld/sulfur_cave_bands}.
     */
    public static final TypedKey<MaterialRuleDefinition> OVERWORLD_SULFUR_CAVE_BANDS = create("overworld/sulfur_cave_bands");

    /**
     * Key for {@code minecraft:overworld/surface}.
     */
    public static final TypedKey<MaterialRuleDefinition> OVERWORLD_SURFACE = create("overworld/surface");

    /**
     * Key for {@code minecraft:overworld/under_biome_surface}.
     */
    public static final TypedKey<MaterialRuleDefinition> OVERWORLD_UNDER_BIOME_SURFACE = create("overworld/under_biome_surface");

    /**
     * Key for {@code minecraft:overworld/under_biome_surface/default}.
     */
    public static final TypedKey<MaterialRuleDefinition> OVERWORLD_UNDER_BIOME_SURFACE_DEFAULT = create("overworld/under_biome_surface/default");

    /**
     * Key for {@code minecraft:overworld/under_biome_surface/frozen_peaks}.
     */
    public static final TypedKey<MaterialRuleDefinition> OVERWORLD_UNDER_BIOME_SURFACE_FROZEN_PEAKS = create("overworld/under_biome_surface/frozen_peaks");

    /**
     * Key for {@code minecraft:overworld/under_biome_surface/grove}.
     */
    public static final TypedKey<MaterialRuleDefinition> OVERWORLD_UNDER_BIOME_SURFACE_GROVE = create("overworld/under_biome_surface/grove");

    /**
     * Key for {@code minecraft:overworld/under_biome_surface/jagged_peaks}.
     */
    public static final TypedKey<MaterialRuleDefinition> OVERWORLD_UNDER_BIOME_SURFACE_JAGGED_PEAKS = create("overworld/under_biome_surface/jagged_peaks");

    /**
     * Key for {@code minecraft:overworld/under_biome_surface/snowy_slopes}.
     */
    public static final TypedKey<MaterialRuleDefinition> OVERWORLD_UNDER_BIOME_SURFACE_SNOWY_SLOPES = create("overworld/under_biome_surface/snowy_slopes");

    /**
     * Key for {@code minecraft:overworld/under_biome_surface/windswept_gravelly_hills}.
     */
    public static final TypedKey<MaterialRuleDefinition> OVERWORLD_UNDER_BIOME_SURFACE_WINDSWEPT_GRAVELLY_HILLS = create("overworld/under_biome_surface/windswept_gravelly_hills");

    /**
     * Key for {@code minecraft:overworld/under_biome_surface/windswept_savanna}.
     */
    public static final TypedKey<MaterialRuleDefinition> OVERWORLD_UNDER_BIOME_SURFACE_WINDSWEPT_SAVANNA = create("overworld/under_biome_surface/windswept_savanna");

    /**
     * Key for {@code minecraft:overworld/underground}.
     */
    public static final TypedKey<MaterialRuleDefinition> OVERWORLD_UNDERGROUND = create("overworld/underground");

    /**
     * Key for {@code minecraft:overworld_caves}.
     */
    public static final TypedKey<MaterialRuleDefinition> OVERWORLD_CAVES = create("overworld_caves");

    /**
     * Key for {@code minecraft:overworld_floating_islands}.
     */
    public static final TypedKey<MaterialRuleDefinition> OVERWORLD_FLOATING_ISLANDS = create("overworld_floating_islands");

    private static final List<TypedKey<MaterialRuleDefinition>> VALUES = List.of(
        BEDROCK_FLOOR,
        BEDROCK_ROOF,
        END,
        NETHER,
        OVERWORLD,
        OVERWORLD_BIOME_SURFACE,
        OVERWORLD_BIOME_SURFACE_DAPPLED_FOREST,
        OVERWORLD_BIOME_SURFACE_DEFAULT,
        OVERWORLD_BIOME_SURFACE_DRIPSTONE_CAVES,
        OVERWORLD_BIOME_SURFACE_FROZEN_PEAKS,
        OVERWORLD_BIOME_SURFACE_GROVE,
        OVERWORLD_BIOME_SURFACE_ICE_CAVES,
        OVERWORLD_BIOME_SURFACE_ICE_SPIKES,
        OVERWORLD_BIOME_SURFACE_JAGGED_PEAKS,
        OVERWORLD_BIOME_SURFACE_MANGROVE_SWAMP,
        OVERWORLD_BIOME_SURFACE_MUSHROOM_FIELDS,
        OVERWORLD_BIOME_SURFACE_OLD_GROWTH_PINE_TAIGA,
        OVERWORLD_BIOME_SURFACE_SNOWY_SLOPES,
        OVERWORLD_BIOME_SURFACE_STONY_PEAKS,
        OVERWORLD_BIOME_SURFACE_STONY_SHORE,
        OVERWORLD_BIOME_SURFACE_SULFUR_CAVES,
        OVERWORLD_BIOME_SURFACE_WINDSWEPT_GRAVELLY_HILLS,
        OVERWORLD_BIOME_SURFACE_WINDSWEPT_HILLS,
        OVERWORLD_BIOME_SURFACE_WINDSWEPT_SAVANNA,
        OVERWORLD_COPPER_ORE_VEIN,
        OVERWORLD_GRAVEL_OR_STONE_IF_CEILING,
        OVERWORLD_ICE_CAVE_BANDS,
        OVERWORLD_IRON_ORE_VEIN,
        OVERWORLD_POWDER_SNOW_SURFACE,
        OVERWORLD_POWDER_SNOW_UNDER_SURFACE,
        OVERWORLD_SAND_OR_SANDSTONE_IF_CEILING,
        OVERWORLD_SULFUR_CAVE_BANDS,
        OVERWORLD_SURFACE,
        OVERWORLD_UNDER_BIOME_SURFACE,
        OVERWORLD_UNDER_BIOME_SURFACE_DEFAULT,
        OVERWORLD_UNDER_BIOME_SURFACE_FROZEN_PEAKS,
        OVERWORLD_UNDER_BIOME_SURFACE_GROVE,
        OVERWORLD_UNDER_BIOME_SURFACE_JAGGED_PEAKS,
        OVERWORLD_UNDER_BIOME_SURFACE_SNOWY_SLOPES,
        OVERWORLD_UNDER_BIOME_SURFACE_WINDSWEPT_GRAVELLY_HILLS,
        OVERWORLD_UNDER_BIOME_SURFACE_WINDSWEPT_SAVANNA,
        OVERWORLD_UNDERGROUND,
        OVERWORLD_CAVES,
        OVERWORLD_FLOATING_ISLANDS
    );

    private MaterialRuleKeys() {
        throw new UnsupportedOperationException("MaterialRuleKeys cannot be instantiated.");
    }

    private static TypedKey<MaterialRuleDefinition> create(@KeyPattern final String value) {
        return TypedKey.withRegistry(ServerRegistryKey.MATERIAL_RULE, value);
    }

    /**
     * Returns a stream containing all keys declared by this class.
     *
     * @return a stream of registry keys
     */
    public static Stream<TypedKey<MaterialRuleDefinition>> values() {
        return VALUES.stream();
    }
}
