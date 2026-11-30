package fr.euphyllia.fidorial.server.registry.keys.worldgen;

import fr.euphyllia.fidorial.server.registry.ServerRegistryKey;
import fr.euphyllia.fidorial.server.world.structure.worldgen.StructureDefinition;
import fr.fidorial.annotation.MinecraftData;
import fr.fidorial.registry.TypedKey;
import java.util.List;
import java.util.stream.Stream;
import net.kyori.adventure.key.KeyPattern;

/**
 * Typed keys for entries in the {@code minecraft:worldgen/structure} registry.
 */
@MinecraftData
public final class StructureKeys {
    /**
     * Key for {@code minecraft:abandoned_camp_bamboo_jungle}.
     */
    public static final TypedKey<StructureDefinition> ABANDONED_CAMP_BAMBOO_JUNGLE = create("abandoned_camp_bamboo_jungle");

    /**
     * Key for {@code minecraft:abandoned_camp_birch_forest}.
     */
    public static final TypedKey<StructureDefinition> ABANDONED_CAMP_BIRCH_FOREST = create("abandoned_camp_birch_forest");

    /**
     * Key for {@code minecraft:abandoned_camp_cherry_grove}.
     */
    public static final TypedKey<StructureDefinition> ABANDONED_CAMP_CHERRY_GROVE = create("abandoned_camp_cherry_grove");

    /**
     * Key for {@code minecraft:abandoned_camp_dappled_forest}.
     */
    public static final TypedKey<StructureDefinition> ABANDONED_CAMP_DAPPLED_FOREST = create("abandoned_camp_dappled_forest");

    /**
     * Key for {@code minecraft:abandoned_camp_flower_forest}.
     */
    public static final TypedKey<StructureDefinition> ABANDONED_CAMP_FLOWER_FOREST = create("abandoned_camp_flower_forest");

    /**
     * Key for {@code minecraft:abandoned_camp_forest}.
     */
    public static final TypedKey<StructureDefinition> ABANDONED_CAMP_FOREST = create("abandoned_camp_forest");

    /**
     * Key for {@code minecraft:abandoned_camp_meadow}.
     */
    public static final TypedKey<StructureDefinition> ABANDONED_CAMP_MEADOW = create("abandoned_camp_meadow");

    /**
     * Key for {@code minecraft:abandoned_camp_old_growth_birch_forest}.
     */
    public static final TypedKey<StructureDefinition> ABANDONED_CAMP_OLD_GROWTH_BIRCH_FOREST = create("abandoned_camp_old_growth_birch_forest");

    /**
     * Key for {@code minecraft:abandoned_camp_old_growth_pine_taiga}.
     */
    public static final TypedKey<StructureDefinition> ABANDONED_CAMP_OLD_GROWTH_PINE_TAIGA = create("abandoned_camp_old_growth_pine_taiga");

    /**
     * Key for {@code minecraft:abandoned_camp_old_growth_spruce_taiga}.
     */
    public static final TypedKey<StructureDefinition> ABANDONED_CAMP_OLD_GROWTH_SPRUCE_TAIGA = create("abandoned_camp_old_growth_spruce_taiga");

    /**
     * Key for {@code minecraft:abandoned_camp_pale_garden}.
     */
    public static final TypedKey<StructureDefinition> ABANDONED_CAMP_PALE_GARDEN = create("abandoned_camp_pale_garden");

    /**
     * Key for {@code minecraft:abandoned_camp_savanna}.
     */
    public static final TypedKey<StructureDefinition> ABANDONED_CAMP_SAVANNA = create("abandoned_camp_savanna");

    /**
     * Key for {@code minecraft:abandoned_camp_snowy_taiga}.
     */
    public static final TypedKey<StructureDefinition> ABANDONED_CAMP_SNOWY_TAIGA = create("abandoned_camp_snowy_taiga");

    /**
     * Key for {@code minecraft:abandoned_camp_sparse_jungle}.
     */
    public static final TypedKey<StructureDefinition> ABANDONED_CAMP_SPARSE_JUNGLE = create("abandoned_camp_sparse_jungle");

    /**
     * Key for {@code minecraft:abandoned_camp_swamp}.
     */
    public static final TypedKey<StructureDefinition> ABANDONED_CAMP_SWAMP = create("abandoned_camp_swamp");

    /**
     * Key for {@code minecraft:abandoned_camp_taiga}.
     */
    public static final TypedKey<StructureDefinition> ABANDONED_CAMP_TAIGA = create("abandoned_camp_taiga");

    /**
     * Key for {@code minecraft:abandoned_camp_windswept_forest}.
     */
    public static final TypedKey<StructureDefinition> ABANDONED_CAMP_WINDSWEPT_FOREST = create("abandoned_camp_windswept_forest");

    /**
     * Key for {@code minecraft:abandoned_camp_wooded_badlands}.
     */
    public static final TypedKey<StructureDefinition> ABANDONED_CAMP_WOODED_BADLANDS = create("abandoned_camp_wooded_badlands");

    /**
     * Key for {@code minecraft:ancient_city}.
     */
    public static final TypedKey<StructureDefinition> ANCIENT_CITY = create("ancient_city");

    /**
     * Key for {@code minecraft:bastion_remnant}.
     */
    public static final TypedKey<StructureDefinition> BASTION_REMNANT = create("bastion_remnant");

    /**
     * Key for {@code minecraft:buried_treasure}.
     */
    public static final TypedKey<StructureDefinition> BURIED_TREASURE = create("buried_treasure");

    /**
     * Key for {@code minecraft:desert_pyramid}.
     */
    public static final TypedKey<StructureDefinition> DESERT_PYRAMID = create("desert_pyramid");

    /**
     * Key for {@code minecraft:end_city}.
     */
    public static final TypedKey<StructureDefinition> END_CITY = create("end_city");

    /**
     * Key for {@code minecraft:fortress}.
     */
    public static final TypedKey<StructureDefinition> FORTRESS = create("fortress");

    /**
     * Key for {@code minecraft:igloo}.
     */
    public static final TypedKey<StructureDefinition> IGLOO = create("igloo");

    /**
     * Key for {@code minecraft:jungle_pyramid}.
     */
    public static final TypedKey<StructureDefinition> JUNGLE_PYRAMID = create("jungle_pyramid");

    /**
     * Key for {@code minecraft:mansion}.
     */
    public static final TypedKey<StructureDefinition> MANSION = create("mansion");

    /**
     * Key for {@code minecraft:mineshaft}.
     */
    public static final TypedKey<StructureDefinition> MINESHAFT = create("mineshaft");

    /**
     * Key for {@code minecraft:mineshaft_mesa}.
     */
    public static final TypedKey<StructureDefinition> MINESHAFT_MESA = create("mineshaft_mesa");

    /**
     * Key for {@code minecraft:monument}.
     */
    public static final TypedKey<StructureDefinition> MONUMENT = create("monument");

    /**
     * Key for {@code minecraft:nether_fossil}.
     */
    public static final TypedKey<StructureDefinition> NETHER_FOSSIL = create("nether_fossil");

    /**
     * Key for {@code minecraft:ocean_ruin_cold}.
     */
    public static final TypedKey<StructureDefinition> OCEAN_RUIN_COLD = create("ocean_ruin_cold");

    /**
     * Key for {@code minecraft:ocean_ruin_warm}.
     */
    public static final TypedKey<StructureDefinition> OCEAN_RUIN_WARM = create("ocean_ruin_warm");

    /**
     * Key for {@code minecraft:pillager_outpost}.
     */
    public static final TypedKey<StructureDefinition> PILLAGER_OUTPOST = create("pillager_outpost");

    /**
     * Key for {@code minecraft:ruined_portal}.
     */
    public static final TypedKey<StructureDefinition> RUINED_PORTAL = create("ruined_portal");

    /**
     * Key for {@code minecraft:ruined_portal_desert}.
     */
    public static final TypedKey<StructureDefinition> RUINED_PORTAL_DESERT = create("ruined_portal_desert");

    /**
     * Key for {@code minecraft:ruined_portal_jungle}.
     */
    public static final TypedKey<StructureDefinition> RUINED_PORTAL_JUNGLE = create("ruined_portal_jungle");

    /**
     * Key for {@code minecraft:ruined_portal_mountain}.
     */
    public static final TypedKey<StructureDefinition> RUINED_PORTAL_MOUNTAIN = create("ruined_portal_mountain");

    /**
     * Key for {@code minecraft:ruined_portal_nether}.
     */
    public static final TypedKey<StructureDefinition> RUINED_PORTAL_NETHER = create("ruined_portal_nether");

    /**
     * Key for {@code minecraft:ruined_portal_ocean}.
     */
    public static final TypedKey<StructureDefinition> RUINED_PORTAL_OCEAN = create("ruined_portal_ocean");

    /**
     * Key for {@code minecraft:ruined_portal_swamp}.
     */
    public static final TypedKey<StructureDefinition> RUINED_PORTAL_SWAMP = create("ruined_portal_swamp");

    /**
     * Key for {@code minecraft:shipwreck}.
     */
    public static final TypedKey<StructureDefinition> SHIPWRECK = create("shipwreck");

    /**
     * Key for {@code minecraft:shipwreck_beached}.
     */
    public static final TypedKey<StructureDefinition> SHIPWRECK_BEACHED = create("shipwreck_beached");

    /**
     * Key for {@code minecraft:stronghold}.
     */
    public static final TypedKey<StructureDefinition> STRONGHOLD = create("stronghold");

    /**
     * Key for {@code minecraft:swamp_hut}.
     */
    public static final TypedKey<StructureDefinition> SWAMP_HUT = create("swamp_hut");

    /**
     * Key for {@code minecraft:trail_ruins}.
     */
    public static final TypedKey<StructureDefinition> TRAIL_RUINS = create("trail_ruins");

    /**
     * Key for {@code minecraft:trial_chambers}.
     */
    public static final TypedKey<StructureDefinition> TRIAL_CHAMBERS = create("trial_chambers");

    /**
     * Key for {@code minecraft:village_desert}.
     */
    public static final TypedKey<StructureDefinition> VILLAGE_DESERT = create("village_desert");

    /**
     * Key for {@code minecraft:village_plains}.
     */
    public static final TypedKey<StructureDefinition> VILLAGE_PLAINS = create("village_plains");

    /**
     * Key for {@code minecraft:village_savanna}.
     */
    public static final TypedKey<StructureDefinition> VILLAGE_SAVANNA = create("village_savanna");

    /**
     * Key for {@code minecraft:village_snowy}.
     */
    public static final TypedKey<StructureDefinition> VILLAGE_SNOWY = create("village_snowy");

    /**
     * Key for {@code minecraft:village_taiga}.
     */
    public static final TypedKey<StructureDefinition> VILLAGE_TAIGA = create("village_taiga");

    private static final List<TypedKey<StructureDefinition>> VALUES = List.of(
        ABANDONED_CAMP_BAMBOO_JUNGLE,
        ABANDONED_CAMP_BIRCH_FOREST,
        ABANDONED_CAMP_CHERRY_GROVE,
        ABANDONED_CAMP_DAPPLED_FOREST,
        ABANDONED_CAMP_FLOWER_FOREST,
        ABANDONED_CAMP_FOREST,
        ABANDONED_CAMP_MEADOW,
        ABANDONED_CAMP_OLD_GROWTH_BIRCH_FOREST,
        ABANDONED_CAMP_OLD_GROWTH_PINE_TAIGA,
        ABANDONED_CAMP_OLD_GROWTH_SPRUCE_TAIGA,
        ABANDONED_CAMP_PALE_GARDEN,
        ABANDONED_CAMP_SAVANNA,
        ABANDONED_CAMP_SNOWY_TAIGA,
        ABANDONED_CAMP_SPARSE_JUNGLE,
        ABANDONED_CAMP_SWAMP,
        ABANDONED_CAMP_TAIGA,
        ABANDONED_CAMP_WINDSWEPT_FOREST,
        ABANDONED_CAMP_WOODED_BADLANDS,
        ANCIENT_CITY,
        BASTION_REMNANT,
        BURIED_TREASURE,
        DESERT_PYRAMID,
        END_CITY,
        FORTRESS,
        IGLOO,
        JUNGLE_PYRAMID,
        MANSION,
        MINESHAFT,
        MINESHAFT_MESA,
        MONUMENT,
        NETHER_FOSSIL,
        OCEAN_RUIN_COLD,
        OCEAN_RUIN_WARM,
        PILLAGER_OUTPOST,
        RUINED_PORTAL,
        RUINED_PORTAL_DESERT,
        RUINED_PORTAL_JUNGLE,
        RUINED_PORTAL_MOUNTAIN,
        RUINED_PORTAL_NETHER,
        RUINED_PORTAL_OCEAN,
        RUINED_PORTAL_SWAMP,
        SHIPWRECK,
        SHIPWRECK_BEACHED,
        STRONGHOLD,
        SWAMP_HUT,
        TRAIL_RUINS,
        TRIAL_CHAMBERS,
        VILLAGE_DESERT,
        VILLAGE_PLAINS,
        VILLAGE_SAVANNA,
        VILLAGE_SNOWY,
        VILLAGE_TAIGA
    );

    private StructureKeys() {
        throw new UnsupportedOperationException("StructureKeys cannot be instantiated.");
    }

    private static TypedKey<StructureDefinition> create(@KeyPattern final String value) {
        return TypedKey.withRegistry(ServerRegistryKey.STRUCTURE, value);
    }

    /**
     * Returns a stream containing all keys declared by this class.
     *
     * @return a stream of registry keys
     */
    public static Stream<TypedKey<StructureDefinition>> values() {
        return VALUES.stream();
    }
}
