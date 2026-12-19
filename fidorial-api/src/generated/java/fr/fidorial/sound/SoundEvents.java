package fr.fidorial.sound;

import fr.fidorial.annotation.MinecraftData;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.registry.keys.SoundEventKeys;
import java.util.Optional;

/**
 * The vanilla sound events, which can be played through Adventure.
 * <p>
 * For their registry keys, see {@link SoundEventKeys}.
 *
 * @since 0.1.0
 */
@MinecraftData
public final class SoundEvents {
    /**
     * The {@code minecraft:ambient.basalt_deltas.additions} sound event.
     */
    public static final SoundEventDefinition AMBIENT_BASALT_DELTAS_ADDITIONS = of(SoundEventKeys.AMBIENT_BASALT_DELTAS_ADDITIONS);

    /**
     * The {@code minecraft:ambient.basalt_deltas.loop} sound event.
     */
    public static final SoundEventDefinition AMBIENT_BASALT_DELTAS_LOOP = of(SoundEventKeys.AMBIENT_BASALT_DELTAS_LOOP);

    /**
     * The {@code minecraft:ambient.basalt_deltas.mood} sound event.
     */
    public static final SoundEventDefinition AMBIENT_BASALT_DELTAS_MOOD = of(SoundEventKeys.AMBIENT_BASALT_DELTAS_MOOD);

    /**
     * The {@code minecraft:ambient.cave} sound event.
     */
    public static final SoundEventDefinition AMBIENT_CAVE = of(SoundEventKeys.AMBIENT_CAVE);

    /**
     * The {@code minecraft:ambient.crimson_forest.additions} sound event.
     */
    public static final SoundEventDefinition AMBIENT_CRIMSON_FOREST_ADDITIONS = of(SoundEventKeys.AMBIENT_CRIMSON_FOREST_ADDITIONS);

    /**
     * The {@code minecraft:ambient.crimson_forest.loop} sound event.
     */
    public static final SoundEventDefinition AMBIENT_CRIMSON_FOREST_LOOP = of(SoundEventKeys.AMBIENT_CRIMSON_FOREST_LOOP);

    /**
     * The {@code minecraft:ambient.crimson_forest.mood} sound event.
     */
    public static final SoundEventDefinition AMBIENT_CRIMSON_FOREST_MOOD = of(SoundEventKeys.AMBIENT_CRIMSON_FOREST_MOOD);

    /**
     * The {@code minecraft:ambient.nether_wastes.additions} sound event.
     */
    public static final SoundEventDefinition AMBIENT_NETHER_WASTES_ADDITIONS = of(SoundEventKeys.AMBIENT_NETHER_WASTES_ADDITIONS);

    /**
     * The {@code minecraft:ambient.nether_wastes.loop} sound event.
     */
    public static final SoundEventDefinition AMBIENT_NETHER_WASTES_LOOP = of(SoundEventKeys.AMBIENT_NETHER_WASTES_LOOP);

    /**
     * The {@code minecraft:ambient.nether_wastes.mood} sound event.
     */
    public static final SoundEventDefinition AMBIENT_NETHER_WASTES_MOOD = of(SoundEventKeys.AMBIENT_NETHER_WASTES_MOOD);

    /**
     * The {@code minecraft:ambient.soul_sand_valley.additions} sound event.
     */
    public static final SoundEventDefinition AMBIENT_SOUL_SAND_VALLEY_ADDITIONS = of(SoundEventKeys.AMBIENT_SOUL_SAND_VALLEY_ADDITIONS);

    /**
     * The {@code minecraft:ambient.soul_sand_valley.loop} sound event.
     */
    public static final SoundEventDefinition AMBIENT_SOUL_SAND_VALLEY_LOOP = of(SoundEventKeys.AMBIENT_SOUL_SAND_VALLEY_LOOP);

    /**
     * The {@code minecraft:ambient.soul_sand_valley.mood} sound event.
     */
    public static final SoundEventDefinition AMBIENT_SOUL_SAND_VALLEY_MOOD = of(SoundEventKeys.AMBIENT_SOUL_SAND_VALLEY_MOOD);

    /**
     * The {@code minecraft:ambient.underwater.enter} sound event.
     */
    public static final SoundEventDefinition AMBIENT_UNDERWATER_ENTER = of(SoundEventKeys.AMBIENT_UNDERWATER_ENTER);

    /**
     * The {@code minecraft:ambient.underwater.exit} sound event.
     */
    public static final SoundEventDefinition AMBIENT_UNDERWATER_EXIT = of(SoundEventKeys.AMBIENT_UNDERWATER_EXIT);

    /**
     * The {@code minecraft:ambient.underwater.loop} sound event.
     */
    public static final SoundEventDefinition AMBIENT_UNDERWATER_LOOP = of(SoundEventKeys.AMBIENT_UNDERWATER_LOOP);

    /**
     * The {@code minecraft:ambient.underwater.loop.additions} sound event.
     */
    public static final SoundEventDefinition AMBIENT_UNDERWATER_LOOP_ADDITIONS = of(SoundEventKeys.AMBIENT_UNDERWATER_LOOP_ADDITIONS);

    /**
     * The {@code minecraft:ambient.underwater.loop.additions.rare} sound event.
     */
    public static final SoundEventDefinition AMBIENT_UNDERWATER_LOOP_ADDITIONS_RARE = of(SoundEventKeys.AMBIENT_UNDERWATER_LOOP_ADDITIONS_RARE);

    /**
     * The {@code minecraft:ambient.underwater.loop.additions.ultra_rare} sound event.
     */
    public static final SoundEventDefinition AMBIENT_UNDERWATER_LOOP_ADDITIONS_ULTRA_RARE = of(SoundEventKeys.AMBIENT_UNDERWATER_LOOP_ADDITIONS_ULTRA_RARE);

    /**
     * The {@code minecraft:ambient.warped_forest.additions} sound event.
     */
    public static final SoundEventDefinition AMBIENT_WARPED_FOREST_ADDITIONS = of(SoundEventKeys.AMBIENT_WARPED_FOREST_ADDITIONS);

    /**
     * The {@code minecraft:ambient.warped_forest.loop} sound event.
     */
    public static final SoundEventDefinition AMBIENT_WARPED_FOREST_LOOP = of(SoundEventKeys.AMBIENT_WARPED_FOREST_LOOP);

    /**
     * The {@code minecraft:ambient.warped_forest.mood} sound event.
     */
    public static final SoundEventDefinition AMBIENT_WARPED_FOREST_MOOD = of(SoundEventKeys.AMBIENT_WARPED_FOREST_MOOD);

    /**
     * The {@code minecraft:block.amethyst_block.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_AMETHYST_BLOCK_BREAK = of(SoundEventKeys.BLOCK_AMETHYST_BLOCK_BREAK);

    /**
     * The {@code minecraft:block.amethyst_block.chime} sound event.
     */
    public static final SoundEventDefinition BLOCK_AMETHYST_BLOCK_CHIME = of(SoundEventKeys.BLOCK_AMETHYST_BLOCK_CHIME);

    /**
     * The {@code minecraft:block.amethyst_block.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_AMETHYST_BLOCK_FALL = of(SoundEventKeys.BLOCK_AMETHYST_BLOCK_FALL);

    /**
     * The {@code minecraft:block.amethyst_block.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_AMETHYST_BLOCK_HIT = of(SoundEventKeys.BLOCK_AMETHYST_BLOCK_HIT);

    /**
     * The {@code minecraft:block.amethyst_block.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_AMETHYST_BLOCK_PLACE = of(SoundEventKeys.BLOCK_AMETHYST_BLOCK_PLACE);

    /**
     * The {@code minecraft:block.amethyst_block.resonate} sound event.
     */
    public static final SoundEventDefinition BLOCK_AMETHYST_BLOCK_RESONATE = of(SoundEventKeys.BLOCK_AMETHYST_BLOCK_RESONATE);

    /**
     * The {@code minecraft:block.amethyst_block.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_AMETHYST_BLOCK_STEP = of(SoundEventKeys.BLOCK_AMETHYST_BLOCK_STEP);

    /**
     * The {@code minecraft:block.amethyst_cluster.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_AMETHYST_CLUSTER_BREAK = of(SoundEventKeys.BLOCK_AMETHYST_CLUSTER_BREAK);

    /**
     * The {@code minecraft:block.amethyst_cluster.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_AMETHYST_CLUSTER_FALL = of(SoundEventKeys.BLOCK_AMETHYST_CLUSTER_FALL);

    /**
     * The {@code minecraft:block.amethyst_cluster.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_AMETHYST_CLUSTER_HIT = of(SoundEventKeys.BLOCK_AMETHYST_CLUSTER_HIT);

    /**
     * The {@code minecraft:block.amethyst_cluster.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_AMETHYST_CLUSTER_PLACE = of(SoundEventKeys.BLOCK_AMETHYST_CLUSTER_PLACE);

    /**
     * The {@code minecraft:block.amethyst_cluster.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_AMETHYST_CLUSTER_STEP = of(SoundEventKeys.BLOCK_AMETHYST_CLUSTER_STEP);

    /**
     * The {@code minecraft:block.ancient_debris.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_ANCIENT_DEBRIS_BREAK = of(SoundEventKeys.BLOCK_ANCIENT_DEBRIS_BREAK);

    /**
     * The {@code minecraft:block.ancient_debris.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_ANCIENT_DEBRIS_FALL = of(SoundEventKeys.BLOCK_ANCIENT_DEBRIS_FALL);

    /**
     * The {@code minecraft:block.ancient_debris.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_ANCIENT_DEBRIS_HIT = of(SoundEventKeys.BLOCK_ANCIENT_DEBRIS_HIT);

    /**
     * The {@code minecraft:block.ancient_debris.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_ANCIENT_DEBRIS_PLACE = of(SoundEventKeys.BLOCK_ANCIENT_DEBRIS_PLACE);

    /**
     * The {@code minecraft:block.ancient_debris.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_ANCIENT_DEBRIS_STEP = of(SoundEventKeys.BLOCK_ANCIENT_DEBRIS_STEP);

    /**
     * The {@code minecraft:block.anvil.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_ANVIL_BREAK = of(SoundEventKeys.BLOCK_ANVIL_BREAK);

    /**
     * The {@code minecraft:block.anvil.destroy} sound event.
     */
    public static final SoundEventDefinition BLOCK_ANVIL_DESTROY = of(SoundEventKeys.BLOCK_ANVIL_DESTROY);

    /**
     * The {@code minecraft:block.anvil.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_ANVIL_FALL = of(SoundEventKeys.BLOCK_ANVIL_FALL);

    /**
     * The {@code minecraft:block.anvil.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_ANVIL_HIT = of(SoundEventKeys.BLOCK_ANVIL_HIT);

    /**
     * The {@code minecraft:block.anvil.land} sound event.
     */
    public static final SoundEventDefinition BLOCK_ANVIL_LAND = of(SoundEventKeys.BLOCK_ANVIL_LAND);

    /**
     * The {@code minecraft:block.anvil.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_ANVIL_PLACE = of(SoundEventKeys.BLOCK_ANVIL_PLACE);

    /**
     * The {@code minecraft:block.anvil.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_ANVIL_STEP = of(SoundEventKeys.BLOCK_ANVIL_STEP);

    /**
     * The {@code minecraft:block.anvil.use} sound event.
     */
    public static final SoundEventDefinition BLOCK_ANVIL_USE = of(SoundEventKeys.BLOCK_ANVIL_USE);

    /**
     * The {@code minecraft:block.azalea.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_AZALEA_BREAK = of(SoundEventKeys.BLOCK_AZALEA_BREAK);

    /**
     * The {@code minecraft:block.azalea.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_AZALEA_FALL = of(SoundEventKeys.BLOCK_AZALEA_FALL);

    /**
     * The {@code minecraft:block.azalea.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_AZALEA_HIT = of(SoundEventKeys.BLOCK_AZALEA_HIT);

    /**
     * The {@code minecraft:block.azalea.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_AZALEA_PLACE = of(SoundEventKeys.BLOCK_AZALEA_PLACE);

    /**
     * The {@code minecraft:block.azalea.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_AZALEA_STEP = of(SoundEventKeys.BLOCK_AZALEA_STEP);

    /**
     * The {@code minecraft:block.azalea_leaves.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_AZALEA_LEAVES_BREAK = of(SoundEventKeys.BLOCK_AZALEA_LEAVES_BREAK);

    /**
     * The {@code minecraft:block.azalea_leaves.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_AZALEA_LEAVES_FALL = of(SoundEventKeys.BLOCK_AZALEA_LEAVES_FALL);

    /**
     * The {@code minecraft:block.azalea_leaves.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_AZALEA_LEAVES_HIT = of(SoundEventKeys.BLOCK_AZALEA_LEAVES_HIT);

    /**
     * The {@code minecraft:block.azalea_leaves.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_AZALEA_LEAVES_PLACE = of(SoundEventKeys.BLOCK_AZALEA_LEAVES_PLACE);

    /**
     * The {@code minecraft:block.azalea_leaves.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_AZALEA_LEAVES_STEP = of(SoundEventKeys.BLOCK_AZALEA_LEAVES_STEP);

    /**
     * The {@code minecraft:block.bamboo.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_BAMBOO_BREAK = of(SoundEventKeys.BLOCK_BAMBOO_BREAK);

    /**
     * The {@code minecraft:block.bamboo.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_BAMBOO_FALL = of(SoundEventKeys.BLOCK_BAMBOO_FALL);

    /**
     * The {@code minecraft:block.bamboo.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_BAMBOO_HIT = of(SoundEventKeys.BLOCK_BAMBOO_HIT);

    /**
     * The {@code minecraft:block.bamboo.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_BAMBOO_PLACE = of(SoundEventKeys.BLOCK_BAMBOO_PLACE);

    /**
     * The {@code minecraft:block.bamboo.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_BAMBOO_STEP = of(SoundEventKeys.BLOCK_BAMBOO_STEP);

    /**
     * The {@code minecraft:block.bamboo_sapling.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_BAMBOO_SAPLING_BREAK = of(SoundEventKeys.BLOCK_BAMBOO_SAPLING_BREAK);

    /**
     * The {@code minecraft:block.bamboo_sapling.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_BAMBOO_SAPLING_HIT = of(SoundEventKeys.BLOCK_BAMBOO_SAPLING_HIT);

    /**
     * The {@code minecraft:block.bamboo_sapling.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_BAMBOO_SAPLING_PLACE = of(SoundEventKeys.BLOCK_BAMBOO_SAPLING_PLACE);

    /**
     * The {@code minecraft:block.bamboo_wood.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_BAMBOO_WOOD_BREAK = of(SoundEventKeys.BLOCK_BAMBOO_WOOD_BREAK);

    /**
     * The {@code minecraft:block.bamboo_wood.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_BAMBOO_WOOD_FALL = of(SoundEventKeys.BLOCK_BAMBOO_WOOD_FALL);

    /**
     * The {@code minecraft:block.bamboo_wood.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_BAMBOO_WOOD_HIT = of(SoundEventKeys.BLOCK_BAMBOO_WOOD_HIT);

    /**
     * The {@code minecraft:block.bamboo_wood.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_BAMBOO_WOOD_PLACE = of(SoundEventKeys.BLOCK_BAMBOO_WOOD_PLACE);

    /**
     * The {@code minecraft:block.bamboo_wood.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_BAMBOO_WOOD_STEP = of(SoundEventKeys.BLOCK_BAMBOO_WOOD_STEP);

    /**
     * The {@code minecraft:block.bamboo_wood_button.click_off} sound event.
     */
    public static final SoundEventDefinition BLOCK_BAMBOO_WOOD_BUTTON_CLICK_OFF = of(SoundEventKeys.BLOCK_BAMBOO_WOOD_BUTTON_CLICK_OFF);

    /**
     * The {@code minecraft:block.bamboo_wood_button.click_on} sound event.
     */
    public static final SoundEventDefinition BLOCK_BAMBOO_WOOD_BUTTON_CLICK_ON = of(SoundEventKeys.BLOCK_BAMBOO_WOOD_BUTTON_CLICK_ON);

    /**
     * The {@code minecraft:block.bamboo_wood_door.close} sound event.
     */
    public static final SoundEventDefinition BLOCK_BAMBOO_WOOD_DOOR_CLOSE = of(SoundEventKeys.BLOCK_BAMBOO_WOOD_DOOR_CLOSE);

    /**
     * The {@code minecraft:block.bamboo_wood_door.open} sound event.
     */
    public static final SoundEventDefinition BLOCK_BAMBOO_WOOD_DOOR_OPEN = of(SoundEventKeys.BLOCK_BAMBOO_WOOD_DOOR_OPEN);

    /**
     * The {@code minecraft:block.bamboo_wood_fence_gate.close} sound event.
     */
    public static final SoundEventDefinition BLOCK_BAMBOO_WOOD_FENCE_GATE_CLOSE = of(SoundEventKeys.BLOCK_BAMBOO_WOOD_FENCE_GATE_CLOSE);

    /**
     * The {@code minecraft:block.bamboo_wood_fence_gate.open} sound event.
     */
    public static final SoundEventDefinition BLOCK_BAMBOO_WOOD_FENCE_GATE_OPEN = of(SoundEventKeys.BLOCK_BAMBOO_WOOD_FENCE_GATE_OPEN);

    /**
     * The {@code minecraft:block.bamboo_wood_hanging_sign.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_BAMBOO_WOOD_HANGING_SIGN_BREAK = of(SoundEventKeys.BLOCK_BAMBOO_WOOD_HANGING_SIGN_BREAK);

    /**
     * The {@code minecraft:block.bamboo_wood_hanging_sign.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_BAMBOO_WOOD_HANGING_SIGN_FALL = of(SoundEventKeys.BLOCK_BAMBOO_WOOD_HANGING_SIGN_FALL);

    /**
     * The {@code minecraft:block.bamboo_wood_hanging_sign.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_BAMBOO_WOOD_HANGING_SIGN_HIT = of(SoundEventKeys.BLOCK_BAMBOO_WOOD_HANGING_SIGN_HIT);

    /**
     * The {@code minecraft:block.bamboo_wood_hanging_sign.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_BAMBOO_WOOD_HANGING_SIGN_PLACE = of(SoundEventKeys.BLOCK_BAMBOO_WOOD_HANGING_SIGN_PLACE);

    /**
     * The {@code minecraft:block.bamboo_wood_hanging_sign.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_BAMBOO_WOOD_HANGING_SIGN_STEP = of(SoundEventKeys.BLOCK_BAMBOO_WOOD_HANGING_SIGN_STEP);

    /**
     * The {@code minecraft:block.bamboo_wood_pressure_plate.click_off} sound event.
     */
    public static final SoundEventDefinition BLOCK_BAMBOO_WOOD_PRESSURE_PLATE_CLICK_OFF = of(SoundEventKeys.BLOCK_BAMBOO_WOOD_PRESSURE_PLATE_CLICK_OFF);

    /**
     * The {@code minecraft:block.bamboo_wood_pressure_plate.click_on} sound event.
     */
    public static final SoundEventDefinition BLOCK_BAMBOO_WOOD_PRESSURE_PLATE_CLICK_ON = of(SoundEventKeys.BLOCK_BAMBOO_WOOD_PRESSURE_PLATE_CLICK_ON);

    /**
     * The {@code minecraft:block.bamboo_wood_trapdoor.close} sound event.
     */
    public static final SoundEventDefinition BLOCK_BAMBOO_WOOD_TRAPDOOR_CLOSE = of(SoundEventKeys.BLOCK_BAMBOO_WOOD_TRAPDOOR_CLOSE);

    /**
     * The {@code minecraft:block.bamboo_wood_trapdoor.open} sound event.
     */
    public static final SoundEventDefinition BLOCK_BAMBOO_WOOD_TRAPDOOR_OPEN = of(SoundEventKeys.BLOCK_BAMBOO_WOOD_TRAPDOOR_OPEN);

    /**
     * The {@code minecraft:block.barrel.close} sound event.
     */
    public static final SoundEventDefinition BLOCK_BARREL_CLOSE = of(SoundEventKeys.BLOCK_BARREL_CLOSE);

    /**
     * The {@code minecraft:block.barrel.open} sound event.
     */
    public static final SoundEventDefinition BLOCK_BARREL_OPEN = of(SoundEventKeys.BLOCK_BARREL_OPEN);

    /**
     * The {@code minecraft:block.basalt.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_BASALT_BREAK = of(SoundEventKeys.BLOCK_BASALT_BREAK);

    /**
     * The {@code minecraft:block.basalt.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_BASALT_FALL = of(SoundEventKeys.BLOCK_BASALT_FALL);

    /**
     * The {@code minecraft:block.basalt.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_BASALT_HIT = of(SoundEventKeys.BLOCK_BASALT_HIT);

    /**
     * The {@code minecraft:block.basalt.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_BASALT_PLACE = of(SoundEventKeys.BLOCK_BASALT_PLACE);

    /**
     * The {@code minecraft:block.basalt.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_BASALT_STEP = of(SoundEventKeys.BLOCK_BASALT_STEP);

    /**
     * The {@code minecraft:block.beacon.activate} sound event.
     */
    public static final SoundEventDefinition BLOCK_BEACON_ACTIVATE = of(SoundEventKeys.BLOCK_BEACON_ACTIVATE);

    /**
     * The {@code minecraft:block.beacon.ambient} sound event.
     */
    public static final SoundEventDefinition BLOCK_BEACON_AMBIENT = of(SoundEventKeys.BLOCK_BEACON_AMBIENT);

    /**
     * The {@code minecraft:block.beacon.deactivate} sound event.
     */
    public static final SoundEventDefinition BLOCK_BEACON_DEACTIVATE = of(SoundEventKeys.BLOCK_BEACON_DEACTIVATE);

    /**
     * The {@code minecraft:block.beacon.power_select} sound event.
     */
    public static final SoundEventDefinition BLOCK_BEACON_POWER_SELECT = of(SoundEventKeys.BLOCK_BEACON_POWER_SELECT);

    /**
     * The {@code minecraft:block.beehive.drip} sound event.
     */
    public static final SoundEventDefinition BLOCK_BEEHIVE_DRIP = of(SoundEventKeys.BLOCK_BEEHIVE_DRIP);

    /**
     * The {@code minecraft:block.beehive.enter} sound event.
     */
    public static final SoundEventDefinition BLOCK_BEEHIVE_ENTER = of(SoundEventKeys.BLOCK_BEEHIVE_ENTER);

    /**
     * The {@code minecraft:block.beehive.exit} sound event.
     */
    public static final SoundEventDefinition BLOCK_BEEHIVE_EXIT = of(SoundEventKeys.BLOCK_BEEHIVE_EXIT);

    /**
     * The {@code minecraft:block.beehive.shear} sound event.
     */
    public static final SoundEventDefinition BLOCK_BEEHIVE_SHEAR = of(SoundEventKeys.BLOCK_BEEHIVE_SHEAR);

    /**
     * The {@code minecraft:block.beehive.work} sound event.
     */
    public static final SoundEventDefinition BLOCK_BEEHIVE_WORK = of(SoundEventKeys.BLOCK_BEEHIVE_WORK);

    /**
     * The {@code minecraft:block.bell.resonate} sound event.
     */
    public static final SoundEventDefinition BLOCK_BELL_RESONATE = of(SoundEventKeys.BLOCK_BELL_RESONATE);

    /**
     * The {@code minecraft:block.bell.use} sound event.
     */
    public static final SoundEventDefinition BLOCK_BELL_USE = of(SoundEventKeys.BLOCK_BELL_USE);

    /**
     * The {@code minecraft:block.big_dripleaf.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_BIG_DRIPLEAF_BREAK = of(SoundEventKeys.BLOCK_BIG_DRIPLEAF_BREAK);

    /**
     * The {@code minecraft:block.big_dripleaf.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_BIG_DRIPLEAF_FALL = of(SoundEventKeys.BLOCK_BIG_DRIPLEAF_FALL);

    /**
     * The {@code minecraft:block.big_dripleaf.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_BIG_DRIPLEAF_HIT = of(SoundEventKeys.BLOCK_BIG_DRIPLEAF_HIT);

    /**
     * The {@code minecraft:block.big_dripleaf.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_BIG_DRIPLEAF_PLACE = of(SoundEventKeys.BLOCK_BIG_DRIPLEAF_PLACE);

    /**
     * The {@code minecraft:block.big_dripleaf.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_BIG_DRIPLEAF_STEP = of(SoundEventKeys.BLOCK_BIG_DRIPLEAF_STEP);

    /**
     * The {@code minecraft:block.big_dripleaf.tilt_down} sound event.
     */
    public static final SoundEventDefinition BLOCK_BIG_DRIPLEAF_TILT_DOWN = of(SoundEventKeys.BLOCK_BIG_DRIPLEAF_TILT_DOWN);

    /**
     * The {@code minecraft:block.big_dripleaf.tilt_up} sound event.
     */
    public static final SoundEventDefinition BLOCK_BIG_DRIPLEAF_TILT_UP = of(SoundEventKeys.BLOCK_BIG_DRIPLEAF_TILT_UP);

    /**
     * The {@code minecraft:block.blastfurnace.fire_crackle} sound event.
     */
    public static final SoundEventDefinition BLOCK_BLASTFURNACE_FIRE_CRACKLE = of(SoundEventKeys.BLOCK_BLASTFURNACE_FIRE_CRACKLE);

    /**
     * The {@code minecraft:block.blue_ice.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_BLUE_ICE_BREAK = of(SoundEventKeys.BLOCK_BLUE_ICE_BREAK);

    /**
     * The {@code minecraft:block.blue_ice.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_BLUE_ICE_FALL = of(SoundEventKeys.BLOCK_BLUE_ICE_FALL);

    /**
     * The {@code minecraft:block.blue_ice.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_BLUE_ICE_HIT = of(SoundEventKeys.BLOCK_BLUE_ICE_HIT);

    /**
     * The {@code minecraft:block.blue_ice.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_BLUE_ICE_PLACE = of(SoundEventKeys.BLOCK_BLUE_ICE_PLACE);

    /**
     * The {@code minecraft:block.blue_ice.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_BLUE_ICE_STEP = of(SoundEventKeys.BLOCK_BLUE_ICE_STEP);

    /**
     * The {@code minecraft:block.bone_block.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_BONE_BLOCK_BREAK = of(SoundEventKeys.BLOCK_BONE_BLOCK_BREAK);

    /**
     * The {@code minecraft:block.bone_block.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_BONE_BLOCK_FALL = of(SoundEventKeys.BLOCK_BONE_BLOCK_FALL);

    /**
     * The {@code minecraft:block.bone_block.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_BONE_BLOCK_HIT = of(SoundEventKeys.BLOCK_BONE_BLOCK_HIT);

    /**
     * The {@code minecraft:block.bone_block.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_BONE_BLOCK_PLACE = of(SoundEventKeys.BLOCK_BONE_BLOCK_PLACE);

    /**
     * The {@code minecraft:block.bone_block.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_BONE_BLOCK_STEP = of(SoundEventKeys.BLOCK_BONE_BLOCK_STEP);

    /**
     * The {@code minecraft:block.brewing_stand.brew} sound event.
     */
    public static final SoundEventDefinition BLOCK_BREWING_STAND_BREW = of(SoundEventKeys.BLOCK_BREWING_STAND_BREW);

    /**
     * The {@code minecraft:block.brittle_ice.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_BRITTLE_ICE_BREAK = of(SoundEventKeys.BLOCK_BRITTLE_ICE_BREAK);

    /**
     * The {@code minecraft:block.brittle_ice.crack} sound event.
     */
    public static final SoundEventDefinition BLOCK_BRITTLE_ICE_CRACK = of(SoundEventKeys.BLOCK_BRITTLE_ICE_CRACK);

    /**
     * The {@code minecraft:block.brittle_ice.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_BRITTLE_ICE_FALL = of(SoundEventKeys.BLOCK_BRITTLE_ICE_FALL);

    /**
     * The {@code minecraft:block.brittle_ice.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_BRITTLE_ICE_HIT = of(SoundEventKeys.BLOCK_BRITTLE_ICE_HIT);

    /**
     * The {@code minecraft:block.brittle_ice.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_BRITTLE_ICE_PLACE = of(SoundEventKeys.BLOCK_BRITTLE_ICE_PLACE);

    /**
     * The {@code minecraft:block.brittle_ice.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_BRITTLE_ICE_STEP = of(SoundEventKeys.BLOCK_BRITTLE_ICE_STEP);

    /**
     * The {@code minecraft:block.bubble_column.bubble_pop} sound event.
     */
    public static final SoundEventDefinition BLOCK_BUBBLE_COLUMN_BUBBLE_POP = of(SoundEventKeys.BLOCK_BUBBLE_COLUMN_BUBBLE_POP);

    /**
     * The {@code minecraft:block.bubble_column.upwards_ambient} sound event.
     */
    public static final SoundEventDefinition BLOCK_BUBBLE_COLUMN_UPWARDS_AMBIENT = of(SoundEventKeys.BLOCK_BUBBLE_COLUMN_UPWARDS_AMBIENT);

    /**
     * The {@code minecraft:block.bubble_column.upwards_inside} sound event.
     */
    public static final SoundEventDefinition BLOCK_BUBBLE_COLUMN_UPWARDS_INSIDE = of(SoundEventKeys.BLOCK_BUBBLE_COLUMN_UPWARDS_INSIDE);

    /**
     * The {@code minecraft:block.bubble_column.whirlpool_ambient} sound event.
     */
    public static final SoundEventDefinition BLOCK_BUBBLE_COLUMN_WHIRLPOOL_AMBIENT = of(SoundEventKeys.BLOCK_BUBBLE_COLUMN_WHIRLPOOL_AMBIENT);

    /**
     * The {@code minecraft:block.bubble_column.whirlpool_inside} sound event.
     */
    public static final SoundEventDefinition BLOCK_BUBBLE_COLUMN_WHIRLPOOL_INSIDE = of(SoundEventKeys.BLOCK_BUBBLE_COLUMN_WHIRLPOOL_INSIDE);

    /**
     * The {@code minecraft:block.cactus_flower.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_CACTUS_FLOWER_BREAK = of(SoundEventKeys.BLOCK_CACTUS_FLOWER_BREAK);

    /**
     * The {@code minecraft:block.cactus_flower.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_CACTUS_FLOWER_PLACE = of(SoundEventKeys.BLOCK_CACTUS_FLOWER_PLACE);

    /**
     * The {@code minecraft:block.cake.add_candle} sound event.
     */
    public static final SoundEventDefinition BLOCK_CAKE_ADD_CANDLE = of(SoundEventKeys.BLOCK_CAKE_ADD_CANDLE);

    /**
     * The {@code minecraft:block.calcite.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_CALCITE_BREAK = of(SoundEventKeys.BLOCK_CALCITE_BREAK);

    /**
     * The {@code minecraft:block.calcite.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_CALCITE_FALL = of(SoundEventKeys.BLOCK_CALCITE_FALL);

    /**
     * The {@code minecraft:block.calcite.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_CALCITE_HIT = of(SoundEventKeys.BLOCK_CALCITE_HIT);

    /**
     * The {@code minecraft:block.calcite.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_CALCITE_PLACE = of(SoundEventKeys.BLOCK_CALCITE_PLACE);

    /**
     * The {@code minecraft:block.calcite.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_CALCITE_STEP = of(SoundEventKeys.BLOCK_CALCITE_STEP);

    /**
     * The {@code minecraft:block.campfire.crackle} sound event.
     */
    public static final SoundEventDefinition BLOCK_CAMPFIRE_CRACKLE = of(SoundEventKeys.BLOCK_CAMPFIRE_CRACKLE);

    /**
     * The {@code minecraft:block.candle.ambient} sound event.
     */
    public static final SoundEventDefinition BLOCK_CANDLE_AMBIENT = of(SoundEventKeys.BLOCK_CANDLE_AMBIENT);

    /**
     * The {@code minecraft:block.candle.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_CANDLE_BREAK = of(SoundEventKeys.BLOCK_CANDLE_BREAK);

    /**
     * The {@code minecraft:block.candle.extinguish} sound event.
     */
    public static final SoundEventDefinition BLOCK_CANDLE_EXTINGUISH = of(SoundEventKeys.BLOCK_CANDLE_EXTINGUISH);

    /**
     * The {@code minecraft:block.candle.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_CANDLE_FALL = of(SoundEventKeys.BLOCK_CANDLE_FALL);

    /**
     * The {@code minecraft:block.candle.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_CANDLE_HIT = of(SoundEventKeys.BLOCK_CANDLE_HIT);

    /**
     * The {@code minecraft:block.candle.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_CANDLE_PLACE = of(SoundEventKeys.BLOCK_CANDLE_PLACE);

    /**
     * The {@code minecraft:block.candle.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_CANDLE_STEP = of(SoundEventKeys.BLOCK_CANDLE_STEP);

    /**
     * The {@code minecraft:block.cave_vines.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_CAVE_VINES_BREAK = of(SoundEventKeys.BLOCK_CAVE_VINES_BREAK);

    /**
     * The {@code minecraft:block.cave_vines.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_CAVE_VINES_FALL = of(SoundEventKeys.BLOCK_CAVE_VINES_FALL);

    /**
     * The {@code minecraft:block.cave_vines.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_CAVE_VINES_HIT = of(SoundEventKeys.BLOCK_CAVE_VINES_HIT);

    /**
     * The {@code minecraft:block.cave_vines.pick_berries} sound event.
     */
    public static final SoundEventDefinition BLOCK_CAVE_VINES_PICK_BERRIES = of(SoundEventKeys.BLOCK_CAVE_VINES_PICK_BERRIES);

    /**
     * The {@code minecraft:block.cave_vines.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_CAVE_VINES_PLACE = of(SoundEventKeys.BLOCK_CAVE_VINES_PLACE);

    /**
     * The {@code minecraft:block.cave_vines.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_CAVE_VINES_STEP = of(SoundEventKeys.BLOCK_CAVE_VINES_STEP);

    /**
     * The {@code minecraft:block.chain.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_CHAIN_BREAK = of(SoundEventKeys.BLOCK_CHAIN_BREAK);

    /**
     * The {@code minecraft:block.chain.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_CHAIN_FALL = of(SoundEventKeys.BLOCK_CHAIN_FALL);

    /**
     * The {@code minecraft:block.chain.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_CHAIN_HIT = of(SoundEventKeys.BLOCK_CHAIN_HIT);

    /**
     * The {@code minecraft:block.chain.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_CHAIN_PLACE = of(SoundEventKeys.BLOCK_CHAIN_PLACE);

    /**
     * The {@code minecraft:block.chain.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_CHAIN_STEP = of(SoundEventKeys.BLOCK_CHAIN_STEP);

    /**
     * The {@code minecraft:block.cherry_leaves.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_CHERRY_LEAVES_BREAK = of(SoundEventKeys.BLOCK_CHERRY_LEAVES_BREAK);

    /**
     * The {@code minecraft:block.cherry_leaves.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_CHERRY_LEAVES_FALL = of(SoundEventKeys.BLOCK_CHERRY_LEAVES_FALL);

    /**
     * The {@code minecraft:block.cherry_leaves.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_CHERRY_LEAVES_HIT = of(SoundEventKeys.BLOCK_CHERRY_LEAVES_HIT);

    /**
     * The {@code minecraft:block.cherry_leaves.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_CHERRY_LEAVES_PLACE = of(SoundEventKeys.BLOCK_CHERRY_LEAVES_PLACE);

    /**
     * The {@code minecraft:block.cherry_leaves.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_CHERRY_LEAVES_STEP = of(SoundEventKeys.BLOCK_CHERRY_LEAVES_STEP);

    /**
     * The {@code minecraft:block.cherry_sapling.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_CHERRY_SAPLING_BREAK = of(SoundEventKeys.BLOCK_CHERRY_SAPLING_BREAK);

    /**
     * The {@code minecraft:block.cherry_sapling.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_CHERRY_SAPLING_FALL = of(SoundEventKeys.BLOCK_CHERRY_SAPLING_FALL);

    /**
     * The {@code minecraft:block.cherry_sapling.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_CHERRY_SAPLING_HIT = of(SoundEventKeys.BLOCK_CHERRY_SAPLING_HIT);

    /**
     * The {@code minecraft:block.cherry_sapling.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_CHERRY_SAPLING_PLACE = of(SoundEventKeys.BLOCK_CHERRY_SAPLING_PLACE);

    /**
     * The {@code minecraft:block.cherry_sapling.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_CHERRY_SAPLING_STEP = of(SoundEventKeys.BLOCK_CHERRY_SAPLING_STEP);

    /**
     * The {@code minecraft:block.cherry_wood.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_CHERRY_WOOD_BREAK = of(SoundEventKeys.BLOCK_CHERRY_WOOD_BREAK);

    /**
     * The {@code minecraft:block.cherry_wood.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_CHERRY_WOOD_FALL = of(SoundEventKeys.BLOCK_CHERRY_WOOD_FALL);

    /**
     * The {@code minecraft:block.cherry_wood.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_CHERRY_WOOD_HIT = of(SoundEventKeys.BLOCK_CHERRY_WOOD_HIT);

    /**
     * The {@code minecraft:block.cherry_wood.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_CHERRY_WOOD_PLACE = of(SoundEventKeys.BLOCK_CHERRY_WOOD_PLACE);

    /**
     * The {@code minecraft:block.cherry_wood.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_CHERRY_WOOD_STEP = of(SoundEventKeys.BLOCK_CHERRY_WOOD_STEP);

    /**
     * The {@code minecraft:block.cherry_wood_button.click_off} sound event.
     */
    public static final SoundEventDefinition BLOCK_CHERRY_WOOD_BUTTON_CLICK_OFF = of(SoundEventKeys.BLOCK_CHERRY_WOOD_BUTTON_CLICK_OFF);

    /**
     * The {@code minecraft:block.cherry_wood_button.click_on} sound event.
     */
    public static final SoundEventDefinition BLOCK_CHERRY_WOOD_BUTTON_CLICK_ON = of(SoundEventKeys.BLOCK_CHERRY_WOOD_BUTTON_CLICK_ON);

    /**
     * The {@code minecraft:block.cherry_wood_door.close} sound event.
     */
    public static final SoundEventDefinition BLOCK_CHERRY_WOOD_DOOR_CLOSE = of(SoundEventKeys.BLOCK_CHERRY_WOOD_DOOR_CLOSE);

    /**
     * The {@code minecraft:block.cherry_wood_door.open} sound event.
     */
    public static final SoundEventDefinition BLOCK_CHERRY_WOOD_DOOR_OPEN = of(SoundEventKeys.BLOCK_CHERRY_WOOD_DOOR_OPEN);

    /**
     * The {@code minecraft:block.cherry_wood_fence_gate.close} sound event.
     */
    public static final SoundEventDefinition BLOCK_CHERRY_WOOD_FENCE_GATE_CLOSE = of(SoundEventKeys.BLOCK_CHERRY_WOOD_FENCE_GATE_CLOSE);

    /**
     * The {@code minecraft:block.cherry_wood_fence_gate.open} sound event.
     */
    public static final SoundEventDefinition BLOCK_CHERRY_WOOD_FENCE_GATE_OPEN = of(SoundEventKeys.BLOCK_CHERRY_WOOD_FENCE_GATE_OPEN);

    /**
     * The {@code minecraft:block.cherry_wood_hanging_sign.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_CHERRY_WOOD_HANGING_SIGN_BREAK = of(SoundEventKeys.BLOCK_CHERRY_WOOD_HANGING_SIGN_BREAK);

    /**
     * The {@code minecraft:block.cherry_wood_hanging_sign.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_CHERRY_WOOD_HANGING_SIGN_FALL = of(SoundEventKeys.BLOCK_CHERRY_WOOD_HANGING_SIGN_FALL);

    /**
     * The {@code minecraft:block.cherry_wood_hanging_sign.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_CHERRY_WOOD_HANGING_SIGN_HIT = of(SoundEventKeys.BLOCK_CHERRY_WOOD_HANGING_SIGN_HIT);

    /**
     * The {@code minecraft:block.cherry_wood_hanging_sign.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_CHERRY_WOOD_HANGING_SIGN_PLACE = of(SoundEventKeys.BLOCK_CHERRY_WOOD_HANGING_SIGN_PLACE);

    /**
     * The {@code minecraft:block.cherry_wood_hanging_sign.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_CHERRY_WOOD_HANGING_SIGN_STEP = of(SoundEventKeys.BLOCK_CHERRY_WOOD_HANGING_SIGN_STEP);

    /**
     * The {@code minecraft:block.cherry_wood_pressure_plate.click_off} sound event.
     */
    public static final SoundEventDefinition BLOCK_CHERRY_WOOD_PRESSURE_PLATE_CLICK_OFF = of(SoundEventKeys.BLOCK_CHERRY_WOOD_PRESSURE_PLATE_CLICK_OFF);

    /**
     * The {@code minecraft:block.cherry_wood_pressure_plate.click_on} sound event.
     */
    public static final SoundEventDefinition BLOCK_CHERRY_WOOD_PRESSURE_PLATE_CLICK_ON = of(SoundEventKeys.BLOCK_CHERRY_WOOD_PRESSURE_PLATE_CLICK_ON);

    /**
     * The {@code minecraft:block.cherry_wood_trapdoor.close} sound event.
     */
    public static final SoundEventDefinition BLOCK_CHERRY_WOOD_TRAPDOOR_CLOSE = of(SoundEventKeys.BLOCK_CHERRY_WOOD_TRAPDOOR_CLOSE);

    /**
     * The {@code minecraft:block.cherry_wood_trapdoor.open} sound event.
     */
    public static final SoundEventDefinition BLOCK_CHERRY_WOOD_TRAPDOOR_OPEN = of(SoundEventKeys.BLOCK_CHERRY_WOOD_TRAPDOOR_OPEN);

    /**
     * The {@code minecraft:block.chest.close} sound event.
     */
    public static final SoundEventDefinition BLOCK_CHEST_CLOSE = of(SoundEventKeys.BLOCK_CHEST_CLOSE);

    /**
     * The {@code minecraft:block.chest.locked} sound event.
     */
    public static final SoundEventDefinition BLOCK_CHEST_LOCKED = of(SoundEventKeys.BLOCK_CHEST_LOCKED);

    /**
     * The {@code minecraft:block.chest.open} sound event.
     */
    public static final SoundEventDefinition BLOCK_CHEST_OPEN = of(SoundEventKeys.BLOCK_CHEST_OPEN);

    /**
     * The {@code minecraft:block.chiseled_bookshelf.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_CHISELED_BOOKSHELF_BREAK = of(SoundEventKeys.BLOCK_CHISELED_BOOKSHELF_BREAK);

    /**
     * The {@code minecraft:block.chiseled_bookshelf.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_CHISELED_BOOKSHELF_FALL = of(SoundEventKeys.BLOCK_CHISELED_BOOKSHELF_FALL);

    /**
     * The {@code minecraft:block.chiseled_bookshelf.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_CHISELED_BOOKSHELF_HIT = of(SoundEventKeys.BLOCK_CHISELED_BOOKSHELF_HIT);

    /**
     * The {@code minecraft:block.chiseled_bookshelf.insert} sound event.
     */
    public static final SoundEventDefinition BLOCK_CHISELED_BOOKSHELF_INSERT = of(SoundEventKeys.BLOCK_CHISELED_BOOKSHELF_INSERT);

    /**
     * The {@code minecraft:block.chiseled_bookshelf.insert.enchanted} sound event.
     */
    public static final SoundEventDefinition BLOCK_CHISELED_BOOKSHELF_INSERT_ENCHANTED = of(SoundEventKeys.BLOCK_CHISELED_BOOKSHELF_INSERT_ENCHANTED);

    /**
     * The {@code minecraft:block.chiseled_bookshelf.pickup} sound event.
     */
    public static final SoundEventDefinition BLOCK_CHISELED_BOOKSHELF_PICKUP = of(SoundEventKeys.BLOCK_CHISELED_BOOKSHELF_PICKUP);

    /**
     * The {@code minecraft:block.chiseled_bookshelf.pickup.enchanted} sound event.
     */
    public static final SoundEventDefinition BLOCK_CHISELED_BOOKSHELF_PICKUP_ENCHANTED = of(SoundEventKeys.BLOCK_CHISELED_BOOKSHELF_PICKUP_ENCHANTED);

    /**
     * The {@code minecraft:block.chiseled_bookshelf.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_CHISELED_BOOKSHELF_PLACE = of(SoundEventKeys.BLOCK_CHISELED_BOOKSHELF_PLACE);

    /**
     * The {@code minecraft:block.chiseled_bookshelf.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_CHISELED_BOOKSHELF_STEP = of(SoundEventKeys.BLOCK_CHISELED_BOOKSHELF_STEP);

    /**
     * The {@code minecraft:block.chiseled_soulshale.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_CHISELED_SOULSHALE_BREAK = of(SoundEventKeys.BLOCK_CHISELED_SOULSHALE_BREAK);

    /**
     * The {@code minecraft:block.chiseled_soulshale.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_CHISELED_SOULSHALE_FALL = of(SoundEventKeys.BLOCK_CHISELED_SOULSHALE_FALL);

    /**
     * The {@code minecraft:block.chiseled_soulshale.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_CHISELED_SOULSHALE_HIT = of(SoundEventKeys.BLOCK_CHISELED_SOULSHALE_HIT);

    /**
     * The {@code minecraft:block.chiseled_soulshale.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_CHISELED_SOULSHALE_PLACE = of(SoundEventKeys.BLOCK_CHISELED_SOULSHALE_PLACE);

    /**
     * The {@code minecraft:block.chiseled_soulshale.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_CHISELED_SOULSHALE_STEP = of(SoundEventKeys.BLOCK_CHISELED_SOULSHALE_STEP);

    /**
     * The {@code minecraft:block.chorus_flower.death} sound event.
     */
    public static final SoundEventDefinition BLOCK_CHORUS_FLOWER_DEATH = of(SoundEventKeys.BLOCK_CHORUS_FLOWER_DEATH);

    /**
     * The {@code minecraft:block.chorus_flower.grow} sound event.
     */
    public static final SoundEventDefinition BLOCK_CHORUS_FLOWER_GROW = of(SoundEventKeys.BLOCK_CHORUS_FLOWER_GROW);

    /**
     * The {@code minecraft:block.cinnabar.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_CINNABAR_BREAK = of(SoundEventKeys.BLOCK_CINNABAR_BREAK);

    /**
     * The {@code minecraft:block.cinnabar.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_CINNABAR_FALL = of(SoundEventKeys.BLOCK_CINNABAR_FALL);

    /**
     * The {@code minecraft:block.cinnabar.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_CINNABAR_HIT = of(SoundEventKeys.BLOCK_CINNABAR_HIT);

    /**
     * The {@code minecraft:block.cinnabar.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_CINNABAR_PLACE = of(SoundEventKeys.BLOCK_CINNABAR_PLACE);

    /**
     * The {@code minecraft:block.cinnabar.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_CINNABAR_STEP = of(SoundEventKeys.BLOCK_CINNABAR_STEP);

    /**
     * The {@code minecraft:block.cobweb.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_COBWEB_BREAK = of(SoundEventKeys.BLOCK_COBWEB_BREAK);

    /**
     * The {@code minecraft:block.cobweb.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_COBWEB_FALL = of(SoundEventKeys.BLOCK_COBWEB_FALL);

    /**
     * The {@code minecraft:block.cobweb.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_COBWEB_HIT = of(SoundEventKeys.BLOCK_COBWEB_HIT);

    /**
     * The {@code minecraft:block.cobweb.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_COBWEB_PLACE = of(SoundEventKeys.BLOCK_COBWEB_PLACE);

    /**
     * The {@code minecraft:block.cobweb.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_COBWEB_STEP = of(SoundEventKeys.BLOCK_COBWEB_STEP);

    /**
     * The {@code minecraft:block.comparator.click} sound event.
     */
    public static final SoundEventDefinition BLOCK_COMPARATOR_CLICK = of(SoundEventKeys.BLOCK_COMPARATOR_CLICK);

    /**
     * The {@code minecraft:block.composter.empty} sound event.
     */
    public static final SoundEventDefinition BLOCK_COMPOSTER_EMPTY = of(SoundEventKeys.BLOCK_COMPOSTER_EMPTY);

    /**
     * The {@code minecraft:block.composter.fill} sound event.
     */
    public static final SoundEventDefinition BLOCK_COMPOSTER_FILL = of(SoundEventKeys.BLOCK_COMPOSTER_FILL);

    /**
     * The {@code minecraft:block.composter.fill_success} sound event.
     */
    public static final SoundEventDefinition BLOCK_COMPOSTER_FILL_SUCCESS = of(SoundEventKeys.BLOCK_COMPOSTER_FILL_SUCCESS);

    /**
     * The {@code minecraft:block.composter.ready} sound event.
     */
    public static final SoundEventDefinition BLOCK_COMPOSTER_READY = of(SoundEventKeys.BLOCK_COMPOSTER_READY);

    /**
     * The {@code minecraft:block.conduit.activate} sound event.
     */
    public static final SoundEventDefinition BLOCK_CONDUIT_ACTIVATE = of(SoundEventKeys.BLOCK_CONDUIT_ACTIVATE);

    /**
     * The {@code minecraft:block.conduit.ambient} sound event.
     */
    public static final SoundEventDefinition BLOCK_CONDUIT_AMBIENT = of(SoundEventKeys.BLOCK_CONDUIT_AMBIENT);

    /**
     * The {@code minecraft:block.conduit.ambient.short} sound event.
     */
    public static final SoundEventDefinition BLOCK_CONDUIT_AMBIENT_SHORT = of(SoundEventKeys.BLOCK_CONDUIT_AMBIENT_SHORT);

    /**
     * The {@code minecraft:block.conduit.attack.target} sound event.
     */
    public static final SoundEventDefinition BLOCK_CONDUIT_ATTACK_TARGET = of(SoundEventKeys.BLOCK_CONDUIT_ATTACK_TARGET);

    /**
     * The {@code minecraft:block.conduit.deactivate} sound event.
     */
    public static final SoundEventDefinition BLOCK_CONDUIT_DEACTIVATE = of(SoundEventKeys.BLOCK_CONDUIT_DEACTIVATE);

    /**
     * The {@code minecraft:block.copper.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_COPPER_BREAK = of(SoundEventKeys.BLOCK_COPPER_BREAK);

    /**
     * The {@code minecraft:block.copper.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_COPPER_FALL = of(SoundEventKeys.BLOCK_COPPER_FALL);

    /**
     * The {@code minecraft:block.copper.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_COPPER_HIT = of(SoundEventKeys.BLOCK_COPPER_HIT);

    /**
     * The {@code minecraft:block.copper.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_COPPER_PLACE = of(SoundEventKeys.BLOCK_COPPER_PLACE);

    /**
     * The {@code minecraft:block.copper.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_COPPER_STEP = of(SoundEventKeys.BLOCK_COPPER_STEP);

    /**
     * The {@code minecraft:block.copper_bulb.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_COPPER_BULB_BREAK = of(SoundEventKeys.BLOCK_COPPER_BULB_BREAK);

    /**
     * The {@code minecraft:block.copper_bulb.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_COPPER_BULB_FALL = of(SoundEventKeys.BLOCK_COPPER_BULB_FALL);

    /**
     * The {@code minecraft:block.copper_bulb.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_COPPER_BULB_HIT = of(SoundEventKeys.BLOCK_COPPER_BULB_HIT);

    /**
     * The {@code minecraft:block.copper_bulb.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_COPPER_BULB_PLACE = of(SoundEventKeys.BLOCK_COPPER_BULB_PLACE);

    /**
     * The {@code minecraft:block.copper_bulb.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_COPPER_BULB_STEP = of(SoundEventKeys.BLOCK_COPPER_BULB_STEP);

    /**
     * The {@code minecraft:block.copper_bulb.turn_off} sound event.
     */
    public static final SoundEventDefinition BLOCK_COPPER_BULB_TURN_OFF = of(SoundEventKeys.BLOCK_COPPER_BULB_TURN_OFF);

    /**
     * The {@code minecraft:block.copper_bulb.turn_on} sound event.
     */
    public static final SoundEventDefinition BLOCK_COPPER_BULB_TURN_ON = of(SoundEventKeys.BLOCK_COPPER_BULB_TURN_ON);

    /**
     * The {@code minecraft:block.copper_chest.close} sound event.
     */
    public static final SoundEventDefinition BLOCK_COPPER_CHEST_CLOSE = of(SoundEventKeys.BLOCK_COPPER_CHEST_CLOSE);

    /**
     * The {@code minecraft:block.copper_chest.open} sound event.
     */
    public static final SoundEventDefinition BLOCK_COPPER_CHEST_OPEN = of(SoundEventKeys.BLOCK_COPPER_CHEST_OPEN);

    /**
     * The {@code minecraft:block.copper_chest_oxidized.close} sound event.
     */
    public static final SoundEventDefinition BLOCK_COPPER_CHEST_OXIDIZED_CLOSE = of(SoundEventKeys.BLOCK_COPPER_CHEST_OXIDIZED_CLOSE);

    /**
     * The {@code minecraft:block.copper_chest_oxidized.open} sound event.
     */
    public static final SoundEventDefinition BLOCK_COPPER_CHEST_OXIDIZED_OPEN = of(SoundEventKeys.BLOCK_COPPER_CHEST_OXIDIZED_OPEN);

    /**
     * The {@code minecraft:block.copper_chest_weathered.close} sound event.
     */
    public static final SoundEventDefinition BLOCK_COPPER_CHEST_WEATHERED_CLOSE = of(SoundEventKeys.BLOCK_COPPER_CHEST_WEATHERED_CLOSE);

    /**
     * The {@code minecraft:block.copper_chest_weathered.open} sound event.
     */
    public static final SoundEventDefinition BLOCK_COPPER_CHEST_WEATHERED_OPEN = of(SoundEventKeys.BLOCK_COPPER_CHEST_WEATHERED_OPEN);

    /**
     * The {@code minecraft:block.copper_door.close} sound event.
     */
    public static final SoundEventDefinition BLOCK_COPPER_DOOR_CLOSE = of(SoundEventKeys.BLOCK_COPPER_DOOR_CLOSE);

    /**
     * The {@code minecraft:block.copper_door.open} sound event.
     */
    public static final SoundEventDefinition BLOCK_COPPER_DOOR_OPEN = of(SoundEventKeys.BLOCK_COPPER_DOOR_OPEN);

    /**
     * The {@code minecraft:block.copper_golem_statue.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_COPPER_GOLEM_STATUE_BREAK = of(SoundEventKeys.BLOCK_COPPER_GOLEM_STATUE_BREAK);

    /**
     * The {@code minecraft:block.copper_golem_statue.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_COPPER_GOLEM_STATUE_FALL = of(SoundEventKeys.BLOCK_COPPER_GOLEM_STATUE_FALL);

    /**
     * The {@code minecraft:block.copper_golem_statue.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_COPPER_GOLEM_STATUE_HIT = of(SoundEventKeys.BLOCK_COPPER_GOLEM_STATUE_HIT);

    /**
     * The {@code minecraft:block.copper_golem_statue.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_COPPER_GOLEM_STATUE_PLACE = of(SoundEventKeys.BLOCK_COPPER_GOLEM_STATUE_PLACE);

    /**
     * The {@code minecraft:block.copper_golem_statue.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_COPPER_GOLEM_STATUE_STEP = of(SoundEventKeys.BLOCK_COPPER_GOLEM_STATUE_STEP);

    /**
     * The {@code minecraft:block.copper_grate.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_COPPER_GRATE_BREAK = of(SoundEventKeys.BLOCK_COPPER_GRATE_BREAK);

    /**
     * The {@code minecraft:block.copper_grate.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_COPPER_GRATE_FALL = of(SoundEventKeys.BLOCK_COPPER_GRATE_FALL);

    /**
     * The {@code minecraft:block.copper_grate.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_COPPER_GRATE_HIT = of(SoundEventKeys.BLOCK_COPPER_GRATE_HIT);

    /**
     * The {@code minecraft:block.copper_grate.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_COPPER_GRATE_PLACE = of(SoundEventKeys.BLOCK_COPPER_GRATE_PLACE);

    /**
     * The {@code minecraft:block.copper_grate.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_COPPER_GRATE_STEP = of(SoundEventKeys.BLOCK_COPPER_GRATE_STEP);

    /**
     * The {@code minecraft:block.copper_trapdoor.close} sound event.
     */
    public static final SoundEventDefinition BLOCK_COPPER_TRAPDOOR_CLOSE = of(SoundEventKeys.BLOCK_COPPER_TRAPDOOR_CLOSE);

    /**
     * The {@code minecraft:block.copper_trapdoor.open} sound event.
     */
    public static final SoundEventDefinition BLOCK_COPPER_TRAPDOOR_OPEN = of(SoundEventKeys.BLOCK_COPPER_TRAPDOOR_OPEN);

    /**
     * The {@code minecraft:block.coral_block.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_CORAL_BLOCK_BREAK = of(SoundEventKeys.BLOCK_CORAL_BLOCK_BREAK);

    /**
     * The {@code minecraft:block.coral_block.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_CORAL_BLOCK_FALL = of(SoundEventKeys.BLOCK_CORAL_BLOCK_FALL);

    /**
     * The {@code minecraft:block.coral_block.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_CORAL_BLOCK_HIT = of(SoundEventKeys.BLOCK_CORAL_BLOCK_HIT);

    /**
     * The {@code minecraft:block.coral_block.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_CORAL_BLOCK_PLACE = of(SoundEventKeys.BLOCK_CORAL_BLOCK_PLACE);

    /**
     * The {@code minecraft:block.coral_block.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_CORAL_BLOCK_STEP = of(SoundEventKeys.BLOCK_CORAL_BLOCK_STEP);

    /**
     * The {@code minecraft:block.crafter.craft} sound event.
     */
    public static final SoundEventDefinition BLOCK_CRAFTER_CRAFT = of(SoundEventKeys.BLOCK_CRAFTER_CRAFT);

    /**
     * The {@code minecraft:block.crafter.fail} sound event.
     */
    public static final SoundEventDefinition BLOCK_CRAFTER_FAIL = of(SoundEventKeys.BLOCK_CRAFTER_FAIL);

    /**
     * The {@code minecraft:block.creaking_heart.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_CREAKING_HEART_BREAK = of(SoundEventKeys.BLOCK_CREAKING_HEART_BREAK);

    /**
     * The {@code minecraft:block.creaking_heart.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_CREAKING_HEART_FALL = of(SoundEventKeys.BLOCK_CREAKING_HEART_FALL);

    /**
     * The {@code minecraft:block.creaking_heart.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_CREAKING_HEART_HIT = of(SoundEventKeys.BLOCK_CREAKING_HEART_HIT);

    /**
     * The {@code minecraft:block.creaking_heart.hurt} sound event.
     */
    public static final SoundEventDefinition BLOCK_CREAKING_HEART_HURT = of(SoundEventKeys.BLOCK_CREAKING_HEART_HURT);

    /**
     * The {@code minecraft:block.creaking_heart.idle} sound event.
     */
    public static final SoundEventDefinition BLOCK_CREAKING_HEART_IDLE = of(SoundEventKeys.BLOCK_CREAKING_HEART_IDLE);

    /**
     * The {@code minecraft:block.creaking_heart.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_CREAKING_HEART_PLACE = of(SoundEventKeys.BLOCK_CREAKING_HEART_PLACE);

    /**
     * The {@code minecraft:block.creaking_heart.spawn} sound event.
     */
    public static final SoundEventDefinition BLOCK_CREAKING_HEART_SPAWN = of(SoundEventKeys.BLOCK_CREAKING_HEART_SPAWN);

    /**
     * The {@code minecraft:block.creaking_heart.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_CREAKING_HEART_STEP = of(SoundEventKeys.BLOCK_CREAKING_HEART_STEP);

    /**
     * The {@code minecraft:block.crop.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_CROP_BREAK = of(SoundEventKeys.BLOCK_CROP_BREAK);

    /**
     * The {@code minecraft:block.deadbush.idle} sound event.
     */
    public static final SoundEventDefinition BLOCK_DEADBUSH_IDLE = of(SoundEventKeys.BLOCK_DEADBUSH_IDLE);

    /**
     * The {@code minecraft:block.decorated_pot.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_DECORATED_POT_BREAK = of(SoundEventKeys.BLOCK_DECORATED_POT_BREAK);

    /**
     * The {@code minecraft:block.decorated_pot.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_DECORATED_POT_FALL = of(SoundEventKeys.BLOCK_DECORATED_POT_FALL);

    /**
     * The {@code minecraft:block.decorated_pot.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_DECORATED_POT_HIT = of(SoundEventKeys.BLOCK_DECORATED_POT_HIT);

    /**
     * The {@code minecraft:block.decorated_pot.insert} sound event.
     */
    public static final SoundEventDefinition BLOCK_DECORATED_POT_INSERT = of(SoundEventKeys.BLOCK_DECORATED_POT_INSERT);

    /**
     * The {@code minecraft:block.decorated_pot.insert_fail} sound event.
     */
    public static final SoundEventDefinition BLOCK_DECORATED_POT_INSERT_FAIL = of(SoundEventKeys.BLOCK_DECORATED_POT_INSERT_FAIL);

    /**
     * The {@code minecraft:block.decorated_pot.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_DECORATED_POT_PLACE = of(SoundEventKeys.BLOCK_DECORATED_POT_PLACE);

    /**
     * The {@code minecraft:block.decorated_pot.shatter} sound event.
     */
    public static final SoundEventDefinition BLOCK_DECORATED_POT_SHATTER = of(SoundEventKeys.BLOCK_DECORATED_POT_SHATTER);

    /**
     * The {@code minecraft:block.decorated_pot.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_DECORATED_POT_STEP = of(SoundEventKeys.BLOCK_DECORATED_POT_STEP);

    /**
     * The {@code minecraft:block.deepslate.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_DEEPSLATE_BREAK = of(SoundEventKeys.BLOCK_DEEPSLATE_BREAK);

    /**
     * The {@code minecraft:block.deepslate.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_DEEPSLATE_FALL = of(SoundEventKeys.BLOCK_DEEPSLATE_FALL);

    /**
     * The {@code minecraft:block.deepslate.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_DEEPSLATE_HIT = of(SoundEventKeys.BLOCK_DEEPSLATE_HIT);

    /**
     * The {@code minecraft:block.deepslate.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_DEEPSLATE_PLACE = of(SoundEventKeys.BLOCK_DEEPSLATE_PLACE);

    /**
     * The {@code minecraft:block.deepslate.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_DEEPSLATE_STEP = of(SoundEventKeys.BLOCK_DEEPSLATE_STEP);

    /**
     * The {@code minecraft:block.deepslate_bricks.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_DEEPSLATE_BRICKS_BREAK = of(SoundEventKeys.BLOCK_DEEPSLATE_BRICKS_BREAK);

    /**
     * The {@code minecraft:block.deepslate_bricks.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_DEEPSLATE_BRICKS_FALL = of(SoundEventKeys.BLOCK_DEEPSLATE_BRICKS_FALL);

    /**
     * The {@code minecraft:block.deepslate_bricks.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_DEEPSLATE_BRICKS_HIT = of(SoundEventKeys.BLOCK_DEEPSLATE_BRICKS_HIT);

    /**
     * The {@code minecraft:block.deepslate_bricks.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_DEEPSLATE_BRICKS_PLACE = of(SoundEventKeys.BLOCK_DEEPSLATE_BRICKS_PLACE);

    /**
     * The {@code minecraft:block.deepslate_bricks.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_DEEPSLATE_BRICKS_STEP = of(SoundEventKeys.BLOCK_DEEPSLATE_BRICKS_STEP);

    /**
     * The {@code minecraft:block.deepslate_tiles.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_DEEPSLATE_TILES_BREAK = of(SoundEventKeys.BLOCK_DEEPSLATE_TILES_BREAK);

    /**
     * The {@code minecraft:block.deepslate_tiles.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_DEEPSLATE_TILES_FALL = of(SoundEventKeys.BLOCK_DEEPSLATE_TILES_FALL);

    /**
     * The {@code minecraft:block.deepslate_tiles.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_DEEPSLATE_TILES_HIT = of(SoundEventKeys.BLOCK_DEEPSLATE_TILES_HIT);

    /**
     * The {@code minecraft:block.deepslate_tiles.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_DEEPSLATE_TILES_PLACE = of(SoundEventKeys.BLOCK_DEEPSLATE_TILES_PLACE);

    /**
     * The {@code minecraft:block.deepslate_tiles.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_DEEPSLATE_TILES_STEP = of(SoundEventKeys.BLOCK_DEEPSLATE_TILES_STEP);

    /**
     * The {@code minecraft:block.dispenser.dispense} sound event.
     */
    public static final SoundEventDefinition BLOCK_DISPENSER_DISPENSE = of(SoundEventKeys.BLOCK_DISPENSER_DISPENSE);

    /**
     * The {@code minecraft:block.dispenser.fail} sound event.
     */
    public static final SoundEventDefinition BLOCK_DISPENSER_FAIL = of(SoundEventKeys.BLOCK_DISPENSER_FAIL);

    /**
     * The {@code minecraft:block.dispenser.launch} sound event.
     */
    public static final SoundEventDefinition BLOCK_DISPENSER_LAUNCH = of(SoundEventKeys.BLOCK_DISPENSER_LAUNCH);

    /**
     * The {@code minecraft:block.dried_ghast.ambient} sound event.
     */
    public static final SoundEventDefinition BLOCK_DRIED_GHAST_AMBIENT = of(SoundEventKeys.BLOCK_DRIED_GHAST_AMBIENT);

    /**
     * The {@code minecraft:block.dried_ghast.ambient_water} sound event.
     */
    public static final SoundEventDefinition BLOCK_DRIED_GHAST_AMBIENT_WATER = of(SoundEventKeys.BLOCK_DRIED_GHAST_AMBIENT_WATER);

    /**
     * The {@code minecraft:block.dried_ghast.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_DRIED_GHAST_BREAK = of(SoundEventKeys.BLOCK_DRIED_GHAST_BREAK);

    /**
     * The {@code minecraft:block.dried_ghast.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_DRIED_GHAST_FALL = of(SoundEventKeys.BLOCK_DRIED_GHAST_FALL);

    /**
     * The {@code minecraft:block.dried_ghast.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_DRIED_GHAST_PLACE = of(SoundEventKeys.BLOCK_DRIED_GHAST_PLACE);

    /**
     * The {@code minecraft:block.dried_ghast.place_in_water} sound event.
     */
    public static final SoundEventDefinition BLOCK_DRIED_GHAST_PLACE_IN_WATER = of(SoundEventKeys.BLOCK_DRIED_GHAST_PLACE_IN_WATER);

    /**
     * The {@code minecraft:block.dried_ghast.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_DRIED_GHAST_STEP = of(SoundEventKeys.BLOCK_DRIED_GHAST_STEP);

    /**
     * The {@code minecraft:block.dried_ghast.transition} sound event.
     */
    public static final SoundEventDefinition BLOCK_DRIED_GHAST_TRANSITION = of(SoundEventKeys.BLOCK_DRIED_GHAST_TRANSITION);

    /**
     * The {@code minecraft:block.dripstone_block.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_DRIPSTONE_BLOCK_BREAK = of(SoundEventKeys.BLOCK_DRIPSTONE_BLOCK_BREAK);

    /**
     * The {@code minecraft:block.dripstone_block.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_DRIPSTONE_BLOCK_FALL = of(SoundEventKeys.BLOCK_DRIPSTONE_BLOCK_FALL);

    /**
     * The {@code minecraft:block.dripstone_block.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_DRIPSTONE_BLOCK_HIT = of(SoundEventKeys.BLOCK_DRIPSTONE_BLOCK_HIT);

    /**
     * The {@code minecraft:block.dripstone_block.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_DRIPSTONE_BLOCK_PLACE = of(SoundEventKeys.BLOCK_DRIPSTONE_BLOCK_PLACE);

    /**
     * The {@code minecraft:block.dripstone_block.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_DRIPSTONE_BLOCK_STEP = of(SoundEventKeys.BLOCK_DRIPSTONE_BLOCK_STEP);

    /**
     * The {@code minecraft:block.dry_grass.ambient} sound event.
     */
    public static final SoundEventDefinition BLOCK_DRY_GRASS_AMBIENT = of(SoundEventKeys.BLOCK_DRY_GRASS_AMBIENT);

    /**
     * The {@code minecraft:block.enchantment_table.use} sound event.
     */
    public static final SoundEventDefinition BLOCK_ENCHANTMENT_TABLE_USE = of(SoundEventKeys.BLOCK_ENCHANTMENT_TABLE_USE);

    /**
     * The {@code minecraft:block.end_gateway.spawn} sound event.
     */
    public static final SoundEventDefinition BLOCK_END_GATEWAY_SPAWN = of(SoundEventKeys.BLOCK_END_GATEWAY_SPAWN);

    /**
     * The {@code minecraft:block.end_portal.spawn} sound event.
     */
    public static final SoundEventDefinition BLOCK_END_PORTAL_SPAWN = of(SoundEventKeys.BLOCK_END_PORTAL_SPAWN);

    /**
     * The {@code minecraft:block.end_portal_frame.fill} sound event.
     */
    public static final SoundEventDefinition BLOCK_END_PORTAL_FRAME_FILL = of(SoundEventKeys.BLOCK_END_PORTAL_FRAME_FILL);

    /**
     * The {@code minecraft:block.ender_chest.close} sound event.
     */
    public static final SoundEventDefinition BLOCK_ENDER_CHEST_CLOSE = of(SoundEventKeys.BLOCK_ENDER_CHEST_CLOSE);

    /**
     * The {@code minecraft:block.ender_chest.open} sound event.
     */
    public static final SoundEventDefinition BLOCK_ENDER_CHEST_OPEN = of(SoundEventKeys.BLOCK_ENDER_CHEST_OPEN);

    /**
     * The {@code minecraft:block.eyeblossom.close} sound event.
     */
    public static final SoundEventDefinition BLOCK_EYEBLOSSOM_CLOSE = of(SoundEventKeys.BLOCK_EYEBLOSSOM_CLOSE);

    /**
     * The {@code minecraft:block.eyeblossom.close_long} sound event.
     */
    public static final SoundEventDefinition BLOCK_EYEBLOSSOM_CLOSE_LONG = of(SoundEventKeys.BLOCK_EYEBLOSSOM_CLOSE_LONG);

    /**
     * The {@code minecraft:block.eyeblossom.idle} sound event.
     */
    public static final SoundEventDefinition BLOCK_EYEBLOSSOM_IDLE = of(SoundEventKeys.BLOCK_EYEBLOSSOM_IDLE);

    /**
     * The {@code minecraft:block.eyeblossom.open} sound event.
     */
    public static final SoundEventDefinition BLOCK_EYEBLOSSOM_OPEN = of(SoundEventKeys.BLOCK_EYEBLOSSOM_OPEN);

    /**
     * The {@code minecraft:block.eyeblossom.open_long} sound event.
     */
    public static final SoundEventDefinition BLOCK_EYEBLOSSOM_OPEN_LONG = of(SoundEventKeys.BLOCK_EYEBLOSSOM_OPEN_LONG);

    /**
     * The {@code minecraft:block.fence_gate.close} sound event.
     */
    public static final SoundEventDefinition BLOCK_FENCE_GATE_CLOSE = of(SoundEventKeys.BLOCK_FENCE_GATE_CLOSE);

    /**
     * The {@code minecraft:block.fence_gate.open} sound event.
     */
    public static final SoundEventDefinition BLOCK_FENCE_GATE_OPEN = of(SoundEventKeys.BLOCK_FENCE_GATE_OPEN);

    /**
     * The {@code minecraft:block.fire.ambient} sound event.
     */
    public static final SoundEventDefinition BLOCK_FIRE_AMBIENT = of(SoundEventKeys.BLOCK_FIRE_AMBIENT);

    /**
     * The {@code minecraft:block.fire.extinguish} sound event.
     */
    public static final SoundEventDefinition BLOCK_FIRE_EXTINGUISH = of(SoundEventKeys.BLOCK_FIRE_EXTINGUISH);

    /**
     * The {@code minecraft:block.firefly_bush.idle} sound event.
     */
    public static final SoundEventDefinition BLOCK_FIREFLY_BUSH_IDLE = of(SoundEventKeys.BLOCK_FIREFLY_BUSH_IDLE);

    /**
     * The {@code minecraft:block.flowering_azalea.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_FLOWERING_AZALEA_BREAK = of(SoundEventKeys.BLOCK_FLOWERING_AZALEA_BREAK);

    /**
     * The {@code minecraft:block.flowering_azalea.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_FLOWERING_AZALEA_FALL = of(SoundEventKeys.BLOCK_FLOWERING_AZALEA_FALL);

    /**
     * The {@code minecraft:block.flowering_azalea.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_FLOWERING_AZALEA_HIT = of(SoundEventKeys.BLOCK_FLOWERING_AZALEA_HIT);

    /**
     * The {@code minecraft:block.flowering_azalea.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_FLOWERING_AZALEA_PLACE = of(SoundEventKeys.BLOCK_FLOWERING_AZALEA_PLACE);

    /**
     * The {@code minecraft:block.flowering_azalea.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_FLOWERING_AZALEA_STEP = of(SoundEventKeys.BLOCK_FLOWERING_AZALEA_STEP);

    /**
     * The {@code minecraft:block.froglight.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_FROGLIGHT_BREAK = of(SoundEventKeys.BLOCK_FROGLIGHT_BREAK);

    /**
     * The {@code minecraft:block.froglight.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_FROGLIGHT_FALL = of(SoundEventKeys.BLOCK_FROGLIGHT_FALL);

    /**
     * The {@code minecraft:block.froglight.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_FROGLIGHT_HIT = of(SoundEventKeys.BLOCK_FROGLIGHT_HIT);

    /**
     * The {@code minecraft:block.froglight.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_FROGLIGHT_PLACE = of(SoundEventKeys.BLOCK_FROGLIGHT_PLACE);

    /**
     * The {@code minecraft:block.froglight.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_FROGLIGHT_STEP = of(SoundEventKeys.BLOCK_FROGLIGHT_STEP);

    /**
     * The {@code minecraft:block.frogspawn.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_FROGSPAWN_BREAK = of(SoundEventKeys.BLOCK_FROGSPAWN_BREAK);

    /**
     * The {@code minecraft:block.frogspawn.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_FROGSPAWN_FALL = of(SoundEventKeys.BLOCK_FROGSPAWN_FALL);

    /**
     * The {@code minecraft:block.frogspawn.hatch} sound event.
     */
    public static final SoundEventDefinition BLOCK_FROGSPAWN_HATCH = of(SoundEventKeys.BLOCK_FROGSPAWN_HATCH);

    /**
     * The {@code minecraft:block.frogspawn.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_FROGSPAWN_HIT = of(SoundEventKeys.BLOCK_FROGSPAWN_HIT);

    /**
     * The {@code minecraft:block.frogspawn.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_FROGSPAWN_PLACE = of(SoundEventKeys.BLOCK_FROGSPAWN_PLACE);

    /**
     * The {@code minecraft:block.frogspawn.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_FROGSPAWN_STEP = of(SoundEventKeys.BLOCK_FROGSPAWN_STEP);

    /**
     * The {@code minecraft:block.frosted_ice.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_FROSTED_ICE_BREAK = of(SoundEventKeys.BLOCK_FROSTED_ICE_BREAK);

    /**
     * The {@code minecraft:block.frosted_ice.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_FROSTED_ICE_FALL = of(SoundEventKeys.BLOCK_FROSTED_ICE_FALL);

    /**
     * The {@code minecraft:block.frosted_ice.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_FROSTED_ICE_HIT = of(SoundEventKeys.BLOCK_FROSTED_ICE_HIT);

    /**
     * The {@code minecraft:block.frosted_ice.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_FROSTED_ICE_PLACE = of(SoundEventKeys.BLOCK_FROSTED_ICE_PLACE);

    /**
     * The {@code minecraft:block.frosted_ice.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_FROSTED_ICE_STEP = of(SoundEventKeys.BLOCK_FROSTED_ICE_STEP);

    /**
     * The {@code minecraft:block.fungus.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_FUNGUS_BREAK = of(SoundEventKeys.BLOCK_FUNGUS_BREAK);

    /**
     * The {@code minecraft:block.fungus.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_FUNGUS_FALL = of(SoundEventKeys.BLOCK_FUNGUS_FALL);

    /**
     * The {@code minecraft:block.fungus.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_FUNGUS_HIT = of(SoundEventKeys.BLOCK_FUNGUS_HIT);

    /**
     * The {@code minecraft:block.fungus.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_FUNGUS_PLACE = of(SoundEventKeys.BLOCK_FUNGUS_PLACE);

    /**
     * The {@code minecraft:block.fungus.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_FUNGUS_STEP = of(SoundEventKeys.BLOCK_FUNGUS_STEP);

    /**
     * The {@code minecraft:block.furnace.fire_crackle} sound event.
     */
    public static final SoundEventDefinition BLOCK_FURNACE_FIRE_CRACKLE = of(SoundEventKeys.BLOCK_FURNACE_FIRE_CRACKLE);

    /**
     * The {@code minecraft:block.gilded_blackstone.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_GILDED_BLACKSTONE_BREAK = of(SoundEventKeys.BLOCK_GILDED_BLACKSTONE_BREAK);

    /**
     * The {@code minecraft:block.gilded_blackstone.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_GILDED_BLACKSTONE_FALL = of(SoundEventKeys.BLOCK_GILDED_BLACKSTONE_FALL);

    /**
     * The {@code minecraft:block.gilded_blackstone.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_GILDED_BLACKSTONE_HIT = of(SoundEventKeys.BLOCK_GILDED_BLACKSTONE_HIT);

    /**
     * The {@code minecraft:block.gilded_blackstone.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_GILDED_BLACKSTONE_PLACE = of(SoundEventKeys.BLOCK_GILDED_BLACKSTONE_PLACE);

    /**
     * The {@code minecraft:block.gilded_blackstone.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_GILDED_BLACKSTONE_STEP = of(SoundEventKeys.BLOCK_GILDED_BLACKSTONE_STEP);

    /**
     * The {@code minecraft:block.glass.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_GLASS_BREAK = of(SoundEventKeys.BLOCK_GLASS_BREAK);

    /**
     * The {@code minecraft:block.glass.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_GLASS_FALL = of(SoundEventKeys.BLOCK_GLASS_FALL);

    /**
     * The {@code minecraft:block.glass.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_GLASS_HIT = of(SoundEventKeys.BLOCK_GLASS_HIT);

    /**
     * The {@code minecraft:block.glass.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_GLASS_PLACE = of(SoundEventKeys.BLOCK_GLASS_PLACE);

    /**
     * The {@code minecraft:block.glass.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_GLASS_STEP = of(SoundEventKeys.BLOCK_GLASS_STEP);

    /**
     * The {@code minecraft:block.grass.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_GRASS_BREAK = of(SoundEventKeys.BLOCK_GRASS_BREAK);

    /**
     * The {@code minecraft:block.grass.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_GRASS_FALL = of(SoundEventKeys.BLOCK_GRASS_FALL);

    /**
     * The {@code minecraft:block.grass.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_GRASS_HIT = of(SoundEventKeys.BLOCK_GRASS_HIT);

    /**
     * The {@code minecraft:block.grass.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_GRASS_PLACE = of(SoundEventKeys.BLOCK_GRASS_PLACE);

    /**
     * The {@code minecraft:block.grass.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_GRASS_STEP = of(SoundEventKeys.BLOCK_GRASS_STEP);

    /**
     * The {@code minecraft:block.gravel.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_GRAVEL_BREAK = of(SoundEventKeys.BLOCK_GRAVEL_BREAK);

    /**
     * The {@code minecraft:block.gravel.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_GRAVEL_FALL = of(SoundEventKeys.BLOCK_GRAVEL_FALL);

    /**
     * The {@code minecraft:block.gravel.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_GRAVEL_HIT = of(SoundEventKeys.BLOCK_GRAVEL_HIT);

    /**
     * The {@code minecraft:block.gravel.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_GRAVEL_PLACE = of(SoundEventKeys.BLOCK_GRAVEL_PLACE);

    /**
     * The {@code minecraft:block.gravel.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_GRAVEL_STEP = of(SoundEventKeys.BLOCK_GRAVEL_STEP);

    /**
     * The {@code minecraft:block.grindstone.use} sound event.
     */
    public static final SoundEventDefinition BLOCK_GRINDSTONE_USE = of(SoundEventKeys.BLOCK_GRINDSTONE_USE);

    /**
     * The {@code minecraft:block.growing_plant.crop} sound event.
     */
    public static final SoundEventDefinition BLOCK_GROWING_PLANT_CROP = of(SoundEventKeys.BLOCK_GROWING_PLANT_CROP);

    /**
     * The {@code minecraft:block.hanging_roots.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_HANGING_ROOTS_BREAK = of(SoundEventKeys.BLOCK_HANGING_ROOTS_BREAK);

    /**
     * The {@code minecraft:block.hanging_roots.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_HANGING_ROOTS_FALL = of(SoundEventKeys.BLOCK_HANGING_ROOTS_FALL);

    /**
     * The {@code minecraft:block.hanging_roots.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_HANGING_ROOTS_HIT = of(SoundEventKeys.BLOCK_HANGING_ROOTS_HIT);

    /**
     * The {@code minecraft:block.hanging_roots.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_HANGING_ROOTS_PLACE = of(SoundEventKeys.BLOCK_HANGING_ROOTS_PLACE);

    /**
     * The {@code minecraft:block.hanging_roots.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_HANGING_ROOTS_STEP = of(SoundEventKeys.BLOCK_HANGING_ROOTS_STEP);

    /**
     * The {@code minecraft:block.hanging_sign.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_HANGING_SIGN_BREAK = of(SoundEventKeys.BLOCK_HANGING_SIGN_BREAK);

    /**
     * The {@code minecraft:block.hanging_sign.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_HANGING_SIGN_FALL = of(SoundEventKeys.BLOCK_HANGING_SIGN_FALL);

    /**
     * The {@code minecraft:block.hanging_sign.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_HANGING_SIGN_HIT = of(SoundEventKeys.BLOCK_HANGING_SIGN_HIT);

    /**
     * The {@code minecraft:block.hanging_sign.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_HANGING_SIGN_PLACE = of(SoundEventKeys.BLOCK_HANGING_SIGN_PLACE);

    /**
     * The {@code minecraft:block.hanging_sign.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_HANGING_SIGN_STEP = of(SoundEventKeys.BLOCK_HANGING_SIGN_STEP);

    /**
     * The {@code minecraft:block.hanging_sign.waxed_interact_fail} sound event.
     */
    public static final SoundEventDefinition BLOCK_HANGING_SIGN_WAXED_INTERACT_FAIL = of(SoundEventKeys.BLOCK_HANGING_SIGN_WAXED_INTERACT_FAIL);

    /**
     * The {@code minecraft:block.heavy_core.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_HEAVY_CORE_BREAK = of(SoundEventKeys.BLOCK_HEAVY_CORE_BREAK);

    /**
     * The {@code minecraft:block.heavy_core.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_HEAVY_CORE_FALL = of(SoundEventKeys.BLOCK_HEAVY_CORE_FALL);

    /**
     * The {@code minecraft:block.heavy_core.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_HEAVY_CORE_HIT = of(SoundEventKeys.BLOCK_HEAVY_CORE_HIT);

    /**
     * The {@code minecraft:block.heavy_core.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_HEAVY_CORE_PLACE = of(SoundEventKeys.BLOCK_HEAVY_CORE_PLACE);

    /**
     * The {@code minecraft:block.heavy_core.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_HEAVY_CORE_STEP = of(SoundEventKeys.BLOCK_HEAVY_CORE_STEP);

    /**
     * The {@code minecraft:block.honey_block.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_HONEY_BLOCK_BREAK = of(SoundEventKeys.BLOCK_HONEY_BLOCK_BREAK);

    /**
     * The {@code minecraft:block.honey_block.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_HONEY_BLOCK_FALL = of(SoundEventKeys.BLOCK_HONEY_BLOCK_FALL);

    /**
     * The {@code minecraft:block.honey_block.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_HONEY_BLOCK_HIT = of(SoundEventKeys.BLOCK_HONEY_BLOCK_HIT);

    /**
     * The {@code minecraft:block.honey_block.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_HONEY_BLOCK_PLACE = of(SoundEventKeys.BLOCK_HONEY_BLOCK_PLACE);

    /**
     * The {@code minecraft:block.honey_block.slide} sound event.
     */
    public static final SoundEventDefinition BLOCK_HONEY_BLOCK_SLIDE = of(SoundEventKeys.BLOCK_HONEY_BLOCK_SLIDE);

    /**
     * The {@code minecraft:block.honey_block.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_HONEY_BLOCK_STEP = of(SoundEventKeys.BLOCK_HONEY_BLOCK_STEP);

    /**
     * The {@code minecraft:block.ice.ambient} sound event.
     */
    public static final SoundEventDefinition BLOCK_ICE_AMBIENT = of(SoundEventKeys.BLOCK_ICE_AMBIENT);

    /**
     * The {@code minecraft:block.ice.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_ICE_BREAK = of(SoundEventKeys.BLOCK_ICE_BREAK);

    /**
     * The {@code minecraft:block.ice.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_ICE_FALL = of(SoundEventKeys.BLOCK_ICE_FALL);

    /**
     * The {@code minecraft:block.ice.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_ICE_HIT = of(SoundEventKeys.BLOCK_ICE_HIT);

    /**
     * The {@code minecraft:block.ice.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_ICE_PLACE = of(SoundEventKeys.BLOCK_ICE_PLACE);

    /**
     * The {@code minecraft:block.ice.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_ICE_STEP = of(SoundEventKeys.BLOCK_ICE_STEP);

    /**
     * The {@code minecraft:block.ice_crystal.ambient} sound event.
     */
    public static final SoundEventDefinition BLOCK_ICE_CRYSTAL_AMBIENT = of(SoundEventKeys.BLOCK_ICE_CRYSTAL_AMBIENT);

    /**
     * The {@code minecraft:block.ice_crystal.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_ICE_CRYSTAL_BREAK = of(SoundEventKeys.BLOCK_ICE_CRYSTAL_BREAK);

    /**
     * The {@code minecraft:block.ice_crystal.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_ICE_CRYSTAL_FALL = of(SoundEventKeys.BLOCK_ICE_CRYSTAL_FALL);

    /**
     * The {@code minecraft:block.ice_crystal.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_ICE_CRYSTAL_HIT = of(SoundEventKeys.BLOCK_ICE_CRYSTAL_HIT);

    /**
     * The {@code minecraft:block.ice_crystal.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_ICE_CRYSTAL_PLACE = of(SoundEventKeys.BLOCK_ICE_CRYSTAL_PLACE);

    /**
     * The {@code minecraft:block.ice_crystal.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_ICE_CRYSTAL_STEP = of(SoundEventKeys.BLOCK_ICE_CRYSTAL_STEP);

    /**
     * The {@code minecraft:block.icicle.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_ICICLE_BREAK = of(SoundEventKeys.BLOCK_ICICLE_BREAK);

    /**
     * The {@code minecraft:block.icicle.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_ICICLE_FALL = of(SoundEventKeys.BLOCK_ICICLE_FALL);

    /**
     * The {@code minecraft:block.icicle.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_ICICLE_HIT = of(SoundEventKeys.BLOCK_ICICLE_HIT);

    /**
     * The {@code minecraft:block.icicle.land} sound event.
     */
    public static final SoundEventDefinition BLOCK_ICICLE_LAND = of(SoundEventKeys.BLOCK_ICICLE_LAND);

    /**
     * The {@code minecraft:block.icicle.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_ICICLE_PLACE = of(SoundEventKeys.BLOCK_ICICLE_PLACE);

    /**
     * The {@code minecraft:block.icicle.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_ICICLE_STEP = of(SoundEventKeys.BLOCK_ICICLE_STEP);

    /**
     * The {@code minecraft:block.iron.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_IRON_BREAK = of(SoundEventKeys.BLOCK_IRON_BREAK);

    /**
     * The {@code minecraft:block.iron.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_IRON_FALL = of(SoundEventKeys.BLOCK_IRON_FALL);

    /**
     * The {@code minecraft:block.iron.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_IRON_HIT = of(SoundEventKeys.BLOCK_IRON_HIT);

    /**
     * The {@code minecraft:block.iron.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_IRON_PLACE = of(SoundEventKeys.BLOCK_IRON_PLACE);

    /**
     * The {@code minecraft:block.iron.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_IRON_STEP = of(SoundEventKeys.BLOCK_IRON_STEP);

    /**
     * The {@code minecraft:block.iron_door.close} sound event.
     */
    public static final SoundEventDefinition BLOCK_IRON_DOOR_CLOSE = of(SoundEventKeys.BLOCK_IRON_DOOR_CLOSE);

    /**
     * The {@code minecraft:block.iron_door.open} sound event.
     */
    public static final SoundEventDefinition BLOCK_IRON_DOOR_OPEN = of(SoundEventKeys.BLOCK_IRON_DOOR_OPEN);

    /**
     * The {@code minecraft:block.iron_trapdoor.close} sound event.
     */
    public static final SoundEventDefinition BLOCK_IRON_TRAPDOOR_CLOSE = of(SoundEventKeys.BLOCK_IRON_TRAPDOOR_CLOSE);

    /**
     * The {@code minecraft:block.iron_trapdoor.open} sound event.
     */
    public static final SoundEventDefinition BLOCK_IRON_TRAPDOOR_OPEN = of(SoundEventKeys.BLOCK_IRON_TRAPDOOR_OPEN);

    /**
     * The {@code minecraft:block.ladder.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_LADDER_BREAK = of(SoundEventKeys.BLOCK_LADDER_BREAK);

    /**
     * The {@code minecraft:block.ladder.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_LADDER_FALL = of(SoundEventKeys.BLOCK_LADDER_FALL);

    /**
     * The {@code minecraft:block.ladder.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_LADDER_HIT = of(SoundEventKeys.BLOCK_LADDER_HIT);

    /**
     * The {@code minecraft:block.ladder.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_LADDER_PLACE = of(SoundEventKeys.BLOCK_LADDER_PLACE);

    /**
     * The {@code minecraft:block.ladder.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_LADDER_STEP = of(SoundEventKeys.BLOCK_LADDER_STEP);

    /**
     * The {@code minecraft:block.lantern.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_LANTERN_BREAK = of(SoundEventKeys.BLOCK_LANTERN_BREAK);

    /**
     * The {@code minecraft:block.lantern.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_LANTERN_FALL = of(SoundEventKeys.BLOCK_LANTERN_FALL);

    /**
     * The {@code minecraft:block.lantern.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_LANTERN_HIT = of(SoundEventKeys.BLOCK_LANTERN_HIT);

    /**
     * The {@code minecraft:block.lantern.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_LANTERN_PLACE = of(SoundEventKeys.BLOCK_LANTERN_PLACE);

    /**
     * The {@code minecraft:block.lantern.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_LANTERN_STEP = of(SoundEventKeys.BLOCK_LANTERN_STEP);

    /**
     * The {@code minecraft:block.large_amethyst_bud.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_LARGE_AMETHYST_BUD_BREAK = of(SoundEventKeys.BLOCK_LARGE_AMETHYST_BUD_BREAK);

    /**
     * The {@code minecraft:block.large_amethyst_bud.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_LARGE_AMETHYST_BUD_PLACE = of(SoundEventKeys.BLOCK_LARGE_AMETHYST_BUD_PLACE);

    /**
     * The {@code minecraft:block.lava.ambient} sound event.
     */
    public static final SoundEventDefinition BLOCK_LAVA_AMBIENT = of(SoundEventKeys.BLOCK_LAVA_AMBIENT);

    /**
     * The {@code minecraft:block.lava.extinguish} sound event.
     */
    public static final SoundEventDefinition BLOCK_LAVA_EXTINGUISH = of(SoundEventKeys.BLOCK_LAVA_EXTINGUISH);

    /**
     * The {@code minecraft:block.lava.pop} sound event.
     */
    public static final SoundEventDefinition BLOCK_LAVA_POP = of(SoundEventKeys.BLOCK_LAVA_POP);

    /**
     * The {@code minecraft:block.leaf_litter.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_LEAF_LITTER_BREAK = of(SoundEventKeys.BLOCK_LEAF_LITTER_BREAK);

    /**
     * The {@code minecraft:block.leaf_litter.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_LEAF_LITTER_FALL = of(SoundEventKeys.BLOCK_LEAF_LITTER_FALL);

    /**
     * The {@code minecraft:block.leaf_litter.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_LEAF_LITTER_HIT = of(SoundEventKeys.BLOCK_LEAF_LITTER_HIT);

    /**
     * The {@code minecraft:block.leaf_litter.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_LEAF_LITTER_PLACE = of(SoundEventKeys.BLOCK_LEAF_LITTER_PLACE);

    /**
     * The {@code minecraft:block.leaf_litter.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_LEAF_LITTER_STEP = of(SoundEventKeys.BLOCK_LEAF_LITTER_STEP);

    /**
     * The {@code minecraft:block.lever.click} sound event.
     */
    public static final SoundEventDefinition BLOCK_LEVER_CLICK = of(SoundEventKeys.BLOCK_LEVER_CLICK);

    /**
     * The {@code minecraft:block.lily_pad.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_LILY_PAD_PLACE = of(SoundEventKeys.BLOCK_LILY_PAD_PLACE);

    /**
     * The {@code minecraft:block.lodestone.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_LODESTONE_BREAK = of(SoundEventKeys.BLOCK_LODESTONE_BREAK);

    /**
     * The {@code minecraft:block.lodestone.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_LODESTONE_FALL = of(SoundEventKeys.BLOCK_LODESTONE_FALL);

    /**
     * The {@code minecraft:block.lodestone.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_LODESTONE_HIT = of(SoundEventKeys.BLOCK_LODESTONE_HIT);

    /**
     * The {@code minecraft:block.lodestone.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_LODESTONE_PLACE = of(SoundEventKeys.BLOCK_LODESTONE_PLACE);

    /**
     * The {@code minecraft:block.lodestone.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_LODESTONE_STEP = of(SoundEventKeys.BLOCK_LODESTONE_STEP);

    /**
     * The {@code minecraft:block.mangrove_roots.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_MANGROVE_ROOTS_BREAK = of(SoundEventKeys.BLOCK_MANGROVE_ROOTS_BREAK);

    /**
     * The {@code minecraft:block.mangrove_roots.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_MANGROVE_ROOTS_FALL = of(SoundEventKeys.BLOCK_MANGROVE_ROOTS_FALL);

    /**
     * The {@code minecraft:block.mangrove_roots.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_MANGROVE_ROOTS_HIT = of(SoundEventKeys.BLOCK_MANGROVE_ROOTS_HIT);

    /**
     * The {@code minecraft:block.mangrove_roots.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_MANGROVE_ROOTS_PLACE = of(SoundEventKeys.BLOCK_MANGROVE_ROOTS_PLACE);

    /**
     * The {@code minecraft:block.mangrove_roots.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_MANGROVE_ROOTS_STEP = of(SoundEventKeys.BLOCK_MANGROVE_ROOTS_STEP);

    /**
     * The {@code minecraft:block.medium_amethyst_bud.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_MEDIUM_AMETHYST_BUD_BREAK = of(SoundEventKeys.BLOCK_MEDIUM_AMETHYST_BUD_BREAK);

    /**
     * The {@code minecraft:block.medium_amethyst_bud.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_MEDIUM_AMETHYST_BUD_PLACE = of(SoundEventKeys.BLOCK_MEDIUM_AMETHYST_BUD_PLACE);

    /**
     * The {@code minecraft:block.metal.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_METAL_BREAK = of(SoundEventKeys.BLOCK_METAL_BREAK);

    /**
     * The {@code minecraft:block.metal.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_METAL_FALL = of(SoundEventKeys.BLOCK_METAL_FALL);

    /**
     * The {@code minecraft:block.metal.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_METAL_HIT = of(SoundEventKeys.BLOCK_METAL_HIT);

    /**
     * The {@code minecraft:block.metal.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_METAL_PLACE = of(SoundEventKeys.BLOCK_METAL_PLACE);

    /**
     * The {@code minecraft:block.metal.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_METAL_STEP = of(SoundEventKeys.BLOCK_METAL_STEP);

    /**
     * The {@code minecraft:block.metal_pressure_plate.click_off} sound event.
     */
    public static final SoundEventDefinition BLOCK_METAL_PRESSURE_PLATE_CLICK_OFF = of(SoundEventKeys.BLOCK_METAL_PRESSURE_PLATE_CLICK_OFF);

    /**
     * The {@code minecraft:block.metal_pressure_plate.click_on} sound event.
     */
    public static final SoundEventDefinition BLOCK_METAL_PRESSURE_PLATE_CLICK_ON = of(SoundEventKeys.BLOCK_METAL_PRESSURE_PLATE_CLICK_ON);

    /**
     * The {@code minecraft:block.moss.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_MOSS_BREAK = of(SoundEventKeys.BLOCK_MOSS_BREAK);

    /**
     * The {@code minecraft:block.moss.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_MOSS_FALL = of(SoundEventKeys.BLOCK_MOSS_FALL);

    /**
     * The {@code minecraft:block.moss.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_MOSS_HIT = of(SoundEventKeys.BLOCK_MOSS_HIT);

    /**
     * The {@code minecraft:block.moss.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_MOSS_PLACE = of(SoundEventKeys.BLOCK_MOSS_PLACE);

    /**
     * The {@code minecraft:block.moss.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_MOSS_STEP = of(SoundEventKeys.BLOCK_MOSS_STEP);

    /**
     * The {@code minecraft:block.moss_carpet.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_MOSS_CARPET_BREAK = of(SoundEventKeys.BLOCK_MOSS_CARPET_BREAK);

    /**
     * The {@code minecraft:block.moss_carpet.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_MOSS_CARPET_FALL = of(SoundEventKeys.BLOCK_MOSS_CARPET_FALL);

    /**
     * The {@code minecraft:block.moss_carpet.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_MOSS_CARPET_HIT = of(SoundEventKeys.BLOCK_MOSS_CARPET_HIT);

    /**
     * The {@code minecraft:block.moss_carpet.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_MOSS_CARPET_PLACE = of(SoundEventKeys.BLOCK_MOSS_CARPET_PLACE);

    /**
     * The {@code minecraft:block.moss_carpet.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_MOSS_CARPET_STEP = of(SoundEventKeys.BLOCK_MOSS_CARPET_STEP);

    /**
     * The {@code minecraft:block.mud.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_MUD_BREAK = of(SoundEventKeys.BLOCK_MUD_BREAK);

    /**
     * The {@code minecraft:block.mud.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_MUD_FALL = of(SoundEventKeys.BLOCK_MUD_FALL);

    /**
     * The {@code minecraft:block.mud.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_MUD_HIT = of(SoundEventKeys.BLOCK_MUD_HIT);

    /**
     * The {@code minecraft:block.mud.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_MUD_PLACE = of(SoundEventKeys.BLOCK_MUD_PLACE);

    /**
     * The {@code minecraft:block.mud.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_MUD_STEP = of(SoundEventKeys.BLOCK_MUD_STEP);

    /**
     * The {@code minecraft:block.mud_bricks.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_MUD_BRICKS_BREAK = of(SoundEventKeys.BLOCK_MUD_BRICKS_BREAK);

    /**
     * The {@code minecraft:block.mud_bricks.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_MUD_BRICKS_FALL = of(SoundEventKeys.BLOCK_MUD_BRICKS_FALL);

    /**
     * The {@code minecraft:block.mud_bricks.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_MUD_BRICKS_HIT = of(SoundEventKeys.BLOCK_MUD_BRICKS_HIT);

    /**
     * The {@code minecraft:block.mud_bricks.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_MUD_BRICKS_PLACE = of(SoundEventKeys.BLOCK_MUD_BRICKS_PLACE);

    /**
     * The {@code minecraft:block.mud_bricks.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_MUD_BRICKS_STEP = of(SoundEventKeys.BLOCK_MUD_BRICKS_STEP);

    /**
     * The {@code minecraft:block.muddy_mangrove_roots.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_MUDDY_MANGROVE_ROOTS_BREAK = of(SoundEventKeys.BLOCK_MUDDY_MANGROVE_ROOTS_BREAK);

    /**
     * The {@code minecraft:block.muddy_mangrove_roots.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_MUDDY_MANGROVE_ROOTS_FALL = of(SoundEventKeys.BLOCK_MUDDY_MANGROVE_ROOTS_FALL);

    /**
     * The {@code minecraft:block.muddy_mangrove_roots.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_MUDDY_MANGROVE_ROOTS_HIT = of(SoundEventKeys.BLOCK_MUDDY_MANGROVE_ROOTS_HIT);

    /**
     * The {@code minecraft:block.muddy_mangrove_roots.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_MUDDY_MANGROVE_ROOTS_PLACE = of(SoundEventKeys.BLOCK_MUDDY_MANGROVE_ROOTS_PLACE);

    /**
     * The {@code minecraft:block.muddy_mangrove_roots.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_MUDDY_MANGROVE_ROOTS_STEP = of(SoundEventKeys.BLOCK_MUDDY_MANGROVE_ROOTS_STEP);

    /**
     * The {@code minecraft:block.nether_bricks.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_NETHER_BRICKS_BREAK = of(SoundEventKeys.BLOCK_NETHER_BRICKS_BREAK);

    /**
     * The {@code minecraft:block.nether_bricks.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_NETHER_BRICKS_FALL = of(SoundEventKeys.BLOCK_NETHER_BRICKS_FALL);

    /**
     * The {@code minecraft:block.nether_bricks.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_NETHER_BRICKS_HIT = of(SoundEventKeys.BLOCK_NETHER_BRICKS_HIT);

    /**
     * The {@code minecraft:block.nether_bricks.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_NETHER_BRICKS_PLACE = of(SoundEventKeys.BLOCK_NETHER_BRICKS_PLACE);

    /**
     * The {@code minecraft:block.nether_bricks.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_NETHER_BRICKS_STEP = of(SoundEventKeys.BLOCK_NETHER_BRICKS_STEP);

    /**
     * The {@code minecraft:block.nether_gold_ore.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_NETHER_GOLD_ORE_BREAK = of(SoundEventKeys.BLOCK_NETHER_GOLD_ORE_BREAK);

    /**
     * The {@code minecraft:block.nether_gold_ore.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_NETHER_GOLD_ORE_FALL = of(SoundEventKeys.BLOCK_NETHER_GOLD_ORE_FALL);

    /**
     * The {@code minecraft:block.nether_gold_ore.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_NETHER_GOLD_ORE_HIT = of(SoundEventKeys.BLOCK_NETHER_GOLD_ORE_HIT);

    /**
     * The {@code minecraft:block.nether_gold_ore.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_NETHER_GOLD_ORE_PLACE = of(SoundEventKeys.BLOCK_NETHER_GOLD_ORE_PLACE);

    /**
     * The {@code minecraft:block.nether_gold_ore.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_NETHER_GOLD_ORE_STEP = of(SoundEventKeys.BLOCK_NETHER_GOLD_ORE_STEP);

    /**
     * The {@code minecraft:block.nether_ore.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_NETHER_ORE_BREAK = of(SoundEventKeys.BLOCK_NETHER_ORE_BREAK);

    /**
     * The {@code minecraft:block.nether_ore.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_NETHER_ORE_FALL = of(SoundEventKeys.BLOCK_NETHER_ORE_FALL);

    /**
     * The {@code minecraft:block.nether_ore.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_NETHER_ORE_HIT = of(SoundEventKeys.BLOCK_NETHER_ORE_HIT);

    /**
     * The {@code minecraft:block.nether_ore.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_NETHER_ORE_PLACE = of(SoundEventKeys.BLOCK_NETHER_ORE_PLACE);

    /**
     * The {@code minecraft:block.nether_ore.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_NETHER_ORE_STEP = of(SoundEventKeys.BLOCK_NETHER_ORE_STEP);

    /**
     * The {@code minecraft:block.nether_sprouts.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_NETHER_SPROUTS_BREAK = of(SoundEventKeys.BLOCK_NETHER_SPROUTS_BREAK);

    /**
     * The {@code minecraft:block.nether_sprouts.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_NETHER_SPROUTS_FALL = of(SoundEventKeys.BLOCK_NETHER_SPROUTS_FALL);

    /**
     * The {@code minecraft:block.nether_sprouts.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_NETHER_SPROUTS_HIT = of(SoundEventKeys.BLOCK_NETHER_SPROUTS_HIT);

    /**
     * The {@code minecraft:block.nether_sprouts.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_NETHER_SPROUTS_PLACE = of(SoundEventKeys.BLOCK_NETHER_SPROUTS_PLACE);

    /**
     * The {@code minecraft:block.nether_sprouts.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_NETHER_SPROUTS_STEP = of(SoundEventKeys.BLOCK_NETHER_SPROUTS_STEP);

    /**
     * The {@code minecraft:block.nether_wart.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_NETHER_WART_BREAK = of(SoundEventKeys.BLOCK_NETHER_WART_BREAK);

    /**
     * The {@code minecraft:block.nether_wood.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_NETHER_WOOD_BREAK = of(SoundEventKeys.BLOCK_NETHER_WOOD_BREAK);

    /**
     * The {@code minecraft:block.nether_wood.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_NETHER_WOOD_FALL = of(SoundEventKeys.BLOCK_NETHER_WOOD_FALL);

    /**
     * The {@code minecraft:block.nether_wood.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_NETHER_WOOD_HIT = of(SoundEventKeys.BLOCK_NETHER_WOOD_HIT);

    /**
     * The {@code minecraft:block.nether_wood.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_NETHER_WOOD_PLACE = of(SoundEventKeys.BLOCK_NETHER_WOOD_PLACE);

    /**
     * The {@code minecraft:block.nether_wood.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_NETHER_WOOD_STEP = of(SoundEventKeys.BLOCK_NETHER_WOOD_STEP);

    /**
     * The {@code minecraft:block.nether_wood_button.click_off} sound event.
     */
    public static final SoundEventDefinition BLOCK_NETHER_WOOD_BUTTON_CLICK_OFF = of(SoundEventKeys.BLOCK_NETHER_WOOD_BUTTON_CLICK_OFF);

    /**
     * The {@code minecraft:block.nether_wood_button.click_on} sound event.
     */
    public static final SoundEventDefinition BLOCK_NETHER_WOOD_BUTTON_CLICK_ON = of(SoundEventKeys.BLOCK_NETHER_WOOD_BUTTON_CLICK_ON);

    /**
     * The {@code minecraft:block.nether_wood_door.close} sound event.
     */
    public static final SoundEventDefinition BLOCK_NETHER_WOOD_DOOR_CLOSE = of(SoundEventKeys.BLOCK_NETHER_WOOD_DOOR_CLOSE);

    /**
     * The {@code minecraft:block.nether_wood_door.open} sound event.
     */
    public static final SoundEventDefinition BLOCK_NETHER_WOOD_DOOR_OPEN = of(SoundEventKeys.BLOCK_NETHER_WOOD_DOOR_OPEN);

    /**
     * The {@code minecraft:block.nether_wood_fence_gate.close} sound event.
     */
    public static final SoundEventDefinition BLOCK_NETHER_WOOD_FENCE_GATE_CLOSE = of(SoundEventKeys.BLOCK_NETHER_WOOD_FENCE_GATE_CLOSE);

    /**
     * The {@code minecraft:block.nether_wood_fence_gate.open} sound event.
     */
    public static final SoundEventDefinition BLOCK_NETHER_WOOD_FENCE_GATE_OPEN = of(SoundEventKeys.BLOCK_NETHER_WOOD_FENCE_GATE_OPEN);

    /**
     * The {@code minecraft:block.nether_wood_hanging_sign.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_NETHER_WOOD_HANGING_SIGN_BREAK = of(SoundEventKeys.BLOCK_NETHER_WOOD_HANGING_SIGN_BREAK);

    /**
     * The {@code minecraft:block.nether_wood_hanging_sign.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_NETHER_WOOD_HANGING_SIGN_FALL = of(SoundEventKeys.BLOCK_NETHER_WOOD_HANGING_SIGN_FALL);

    /**
     * The {@code minecraft:block.nether_wood_hanging_sign.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_NETHER_WOOD_HANGING_SIGN_HIT = of(SoundEventKeys.BLOCK_NETHER_WOOD_HANGING_SIGN_HIT);

    /**
     * The {@code minecraft:block.nether_wood_hanging_sign.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_NETHER_WOOD_HANGING_SIGN_PLACE = of(SoundEventKeys.BLOCK_NETHER_WOOD_HANGING_SIGN_PLACE);

    /**
     * The {@code minecraft:block.nether_wood_hanging_sign.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_NETHER_WOOD_HANGING_SIGN_STEP = of(SoundEventKeys.BLOCK_NETHER_WOOD_HANGING_SIGN_STEP);

    /**
     * The {@code minecraft:block.nether_wood_pressure_plate.click_off} sound event.
     */
    public static final SoundEventDefinition BLOCK_NETHER_WOOD_PRESSURE_PLATE_CLICK_OFF = of(SoundEventKeys.BLOCK_NETHER_WOOD_PRESSURE_PLATE_CLICK_OFF);

    /**
     * The {@code minecraft:block.nether_wood_pressure_plate.click_on} sound event.
     */
    public static final SoundEventDefinition BLOCK_NETHER_WOOD_PRESSURE_PLATE_CLICK_ON = of(SoundEventKeys.BLOCK_NETHER_WOOD_PRESSURE_PLATE_CLICK_ON);

    /**
     * The {@code minecraft:block.nether_wood_trapdoor.close} sound event.
     */
    public static final SoundEventDefinition BLOCK_NETHER_WOOD_TRAPDOOR_CLOSE = of(SoundEventKeys.BLOCK_NETHER_WOOD_TRAPDOOR_CLOSE);

    /**
     * The {@code minecraft:block.nether_wood_trapdoor.open} sound event.
     */
    public static final SoundEventDefinition BLOCK_NETHER_WOOD_TRAPDOOR_OPEN = of(SoundEventKeys.BLOCK_NETHER_WOOD_TRAPDOOR_OPEN);

    /**
     * The {@code minecraft:block.netherite_block.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_NETHERITE_BLOCK_BREAK = of(SoundEventKeys.BLOCK_NETHERITE_BLOCK_BREAK);

    /**
     * The {@code minecraft:block.netherite_block.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_NETHERITE_BLOCK_FALL = of(SoundEventKeys.BLOCK_NETHERITE_BLOCK_FALL);

    /**
     * The {@code minecraft:block.netherite_block.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_NETHERITE_BLOCK_HIT = of(SoundEventKeys.BLOCK_NETHERITE_BLOCK_HIT);

    /**
     * The {@code minecraft:block.netherite_block.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_NETHERITE_BLOCK_PLACE = of(SoundEventKeys.BLOCK_NETHERITE_BLOCK_PLACE);

    /**
     * The {@code minecraft:block.netherite_block.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_NETHERITE_BLOCK_STEP = of(SoundEventKeys.BLOCK_NETHERITE_BLOCK_STEP);

    /**
     * The {@code minecraft:block.netherrack.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_NETHERRACK_BREAK = of(SoundEventKeys.BLOCK_NETHERRACK_BREAK);

    /**
     * The {@code minecraft:block.netherrack.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_NETHERRACK_FALL = of(SoundEventKeys.BLOCK_NETHERRACK_FALL);

    /**
     * The {@code minecraft:block.netherrack.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_NETHERRACK_HIT = of(SoundEventKeys.BLOCK_NETHERRACK_HIT);

    /**
     * The {@code minecraft:block.netherrack.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_NETHERRACK_PLACE = of(SoundEventKeys.BLOCK_NETHERRACK_PLACE);

    /**
     * The {@code minecraft:block.netherrack.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_NETHERRACK_STEP = of(SoundEventKeys.BLOCK_NETHERRACK_STEP);

    /**
     * The {@code minecraft:block.note_block.banjo} sound event.
     */
    public static final SoundEventDefinition BLOCK_NOTE_BLOCK_BANJO = of(SoundEventKeys.BLOCK_NOTE_BLOCK_BANJO);

    /**
     * The {@code minecraft:block.note_block.basedrum} sound event.
     */
    public static final SoundEventDefinition BLOCK_NOTE_BLOCK_BASEDRUM = of(SoundEventKeys.BLOCK_NOTE_BLOCK_BASEDRUM);

    /**
     * The {@code minecraft:block.note_block.bass} sound event.
     */
    public static final SoundEventDefinition BLOCK_NOTE_BLOCK_BASS = of(SoundEventKeys.BLOCK_NOTE_BLOCK_BASS);

    /**
     * The {@code minecraft:block.note_block.bell} sound event.
     */
    public static final SoundEventDefinition BLOCK_NOTE_BLOCK_BELL = of(SoundEventKeys.BLOCK_NOTE_BLOCK_BELL);

    /**
     * The {@code minecraft:block.note_block.bit} sound event.
     */
    public static final SoundEventDefinition BLOCK_NOTE_BLOCK_BIT = of(SoundEventKeys.BLOCK_NOTE_BLOCK_BIT);

    /**
     * The {@code minecraft:block.note_block.chime} sound event.
     */
    public static final SoundEventDefinition BLOCK_NOTE_BLOCK_CHIME = of(SoundEventKeys.BLOCK_NOTE_BLOCK_CHIME);

    /**
     * The {@code minecraft:block.note_block.cow_bell} sound event.
     */
    public static final SoundEventDefinition BLOCK_NOTE_BLOCK_COW_BELL = of(SoundEventKeys.BLOCK_NOTE_BLOCK_COW_BELL);

    /**
     * The {@code minecraft:block.note_block.didgeridoo} sound event.
     */
    public static final SoundEventDefinition BLOCK_NOTE_BLOCK_DIDGERIDOO = of(SoundEventKeys.BLOCK_NOTE_BLOCK_DIDGERIDOO);

    /**
     * The {@code minecraft:block.note_block.flute} sound event.
     */
    public static final SoundEventDefinition BLOCK_NOTE_BLOCK_FLUTE = of(SoundEventKeys.BLOCK_NOTE_BLOCK_FLUTE);

    /**
     * The {@code minecraft:block.note_block.guitar} sound event.
     */
    public static final SoundEventDefinition BLOCK_NOTE_BLOCK_GUITAR = of(SoundEventKeys.BLOCK_NOTE_BLOCK_GUITAR);

    /**
     * The {@code minecraft:block.note_block.harp} sound event.
     */
    public static final SoundEventDefinition BLOCK_NOTE_BLOCK_HARP = of(SoundEventKeys.BLOCK_NOTE_BLOCK_HARP);

    /**
     * The {@code minecraft:block.note_block.hat} sound event.
     */
    public static final SoundEventDefinition BLOCK_NOTE_BLOCK_HAT = of(SoundEventKeys.BLOCK_NOTE_BLOCK_HAT);

    /**
     * The {@code minecraft:block.note_block.imitate.creeper} sound event.
     */
    public static final SoundEventDefinition BLOCK_NOTE_BLOCK_IMITATE_CREEPER = of(SoundEventKeys.BLOCK_NOTE_BLOCK_IMITATE_CREEPER);

    /**
     * The {@code minecraft:block.note_block.imitate.ender_dragon} sound event.
     */
    public static final SoundEventDefinition BLOCK_NOTE_BLOCK_IMITATE_ENDER_DRAGON = of(SoundEventKeys.BLOCK_NOTE_BLOCK_IMITATE_ENDER_DRAGON);

    /**
     * The {@code minecraft:block.note_block.imitate.piglin} sound event.
     */
    public static final SoundEventDefinition BLOCK_NOTE_BLOCK_IMITATE_PIGLIN = of(SoundEventKeys.BLOCK_NOTE_BLOCK_IMITATE_PIGLIN);

    /**
     * The {@code minecraft:block.note_block.imitate.skeleton} sound event.
     */
    public static final SoundEventDefinition BLOCK_NOTE_BLOCK_IMITATE_SKELETON = of(SoundEventKeys.BLOCK_NOTE_BLOCK_IMITATE_SKELETON);

    /**
     * The {@code minecraft:block.note_block.imitate.wither_skeleton} sound event.
     */
    public static final SoundEventDefinition BLOCK_NOTE_BLOCK_IMITATE_WITHER_SKELETON = of(SoundEventKeys.BLOCK_NOTE_BLOCK_IMITATE_WITHER_SKELETON);

    /**
     * The {@code minecraft:block.note_block.imitate.zombie} sound event.
     */
    public static final SoundEventDefinition BLOCK_NOTE_BLOCK_IMITATE_ZOMBIE = of(SoundEventKeys.BLOCK_NOTE_BLOCK_IMITATE_ZOMBIE);

    /**
     * The {@code minecraft:block.note_block.iron_xylophone} sound event.
     */
    public static final SoundEventDefinition BLOCK_NOTE_BLOCK_IRON_XYLOPHONE = of(SoundEventKeys.BLOCK_NOTE_BLOCK_IRON_XYLOPHONE);

    /**
     * The {@code minecraft:block.note_block.pling} sound event.
     */
    public static final SoundEventDefinition BLOCK_NOTE_BLOCK_PLING = of(SoundEventKeys.BLOCK_NOTE_BLOCK_PLING);

    /**
     * The {@code minecraft:block.note_block.snare} sound event.
     */
    public static final SoundEventDefinition BLOCK_NOTE_BLOCK_SNARE = of(SoundEventKeys.BLOCK_NOTE_BLOCK_SNARE);

    /**
     * The {@code minecraft:block.note_block.trumpet} sound event.
     */
    public static final SoundEventDefinition BLOCK_NOTE_BLOCK_TRUMPET = of(SoundEventKeys.BLOCK_NOTE_BLOCK_TRUMPET);

    /**
     * The {@code minecraft:block.note_block.trumpet_exposed} sound event.
     */
    public static final SoundEventDefinition BLOCK_NOTE_BLOCK_TRUMPET_EXPOSED = of(SoundEventKeys.BLOCK_NOTE_BLOCK_TRUMPET_EXPOSED);

    /**
     * The {@code minecraft:block.note_block.trumpet_oxidized} sound event.
     */
    public static final SoundEventDefinition BLOCK_NOTE_BLOCK_TRUMPET_OXIDIZED = of(SoundEventKeys.BLOCK_NOTE_BLOCK_TRUMPET_OXIDIZED);

    /**
     * The {@code minecraft:block.note_block.trumpet_weathered} sound event.
     */
    public static final SoundEventDefinition BLOCK_NOTE_BLOCK_TRUMPET_WEATHERED = of(SoundEventKeys.BLOCK_NOTE_BLOCK_TRUMPET_WEATHERED);

    /**
     * The {@code minecraft:block.note_block.xylophone} sound event.
     */
    public static final SoundEventDefinition BLOCK_NOTE_BLOCK_XYLOPHONE = of(SoundEventKeys.BLOCK_NOTE_BLOCK_XYLOPHONE);

    /**
     * The {@code minecraft:block.nylium.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_NYLIUM_BREAK = of(SoundEventKeys.BLOCK_NYLIUM_BREAK);

    /**
     * The {@code minecraft:block.nylium.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_NYLIUM_FALL = of(SoundEventKeys.BLOCK_NYLIUM_FALL);

    /**
     * The {@code minecraft:block.nylium.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_NYLIUM_HIT = of(SoundEventKeys.BLOCK_NYLIUM_HIT);

    /**
     * The {@code minecraft:block.nylium.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_NYLIUM_PLACE = of(SoundEventKeys.BLOCK_NYLIUM_PLACE);

    /**
     * The {@code minecraft:block.nylium.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_NYLIUM_STEP = of(SoundEventKeys.BLOCK_NYLIUM_STEP);

    /**
     * The {@code minecraft:block.packed_ice.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_PACKED_ICE_BREAK = of(SoundEventKeys.BLOCK_PACKED_ICE_BREAK);

    /**
     * The {@code minecraft:block.packed_ice.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_PACKED_ICE_FALL = of(SoundEventKeys.BLOCK_PACKED_ICE_FALL);

    /**
     * The {@code minecraft:block.packed_ice.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_PACKED_ICE_HIT = of(SoundEventKeys.BLOCK_PACKED_ICE_HIT);

    /**
     * The {@code minecraft:block.packed_ice.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_PACKED_ICE_PLACE = of(SoundEventKeys.BLOCK_PACKED_ICE_PLACE);

    /**
     * The {@code minecraft:block.packed_ice.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_PACKED_ICE_STEP = of(SoundEventKeys.BLOCK_PACKED_ICE_STEP);

    /**
     * The {@code minecraft:block.packed_mud.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_PACKED_MUD_BREAK = of(SoundEventKeys.BLOCK_PACKED_MUD_BREAK);

    /**
     * The {@code minecraft:block.packed_mud.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_PACKED_MUD_FALL = of(SoundEventKeys.BLOCK_PACKED_MUD_FALL);

    /**
     * The {@code minecraft:block.packed_mud.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_PACKED_MUD_HIT = of(SoundEventKeys.BLOCK_PACKED_MUD_HIT);

    /**
     * The {@code minecraft:block.packed_mud.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_PACKED_MUD_PLACE = of(SoundEventKeys.BLOCK_PACKED_MUD_PLACE);

    /**
     * The {@code minecraft:block.packed_mud.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_PACKED_MUD_STEP = of(SoundEventKeys.BLOCK_PACKED_MUD_STEP);

    /**
     * The {@code minecraft:block.pale_hanging_moss.idle} sound event.
     */
    public static final SoundEventDefinition BLOCK_PALE_HANGING_MOSS_IDLE = of(SoundEventKeys.BLOCK_PALE_HANGING_MOSS_IDLE);

    /**
     * The {@code minecraft:block.pink_petals.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_PINK_PETALS_BREAK = of(SoundEventKeys.BLOCK_PINK_PETALS_BREAK);

    /**
     * The {@code minecraft:block.pink_petals.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_PINK_PETALS_FALL = of(SoundEventKeys.BLOCK_PINK_PETALS_FALL);

    /**
     * The {@code minecraft:block.pink_petals.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_PINK_PETALS_HIT = of(SoundEventKeys.BLOCK_PINK_PETALS_HIT);

    /**
     * The {@code minecraft:block.pink_petals.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_PINK_PETALS_PLACE = of(SoundEventKeys.BLOCK_PINK_PETALS_PLACE);

    /**
     * The {@code minecraft:block.pink_petals.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_PINK_PETALS_STEP = of(SoundEventKeys.BLOCK_PINK_PETALS_STEP);

    /**
     * The {@code minecraft:block.piston.contract} sound event.
     */
    public static final SoundEventDefinition BLOCK_PISTON_CONTRACT = of(SoundEventKeys.BLOCK_PISTON_CONTRACT);

    /**
     * The {@code minecraft:block.piston.extend} sound event.
     */
    public static final SoundEventDefinition BLOCK_PISTON_EXTEND = of(SoundEventKeys.BLOCK_PISTON_EXTEND);

    /**
     * The {@code minecraft:block.pointed_dripstone.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_POINTED_DRIPSTONE_BREAK = of(SoundEventKeys.BLOCK_POINTED_DRIPSTONE_BREAK);

    /**
     * The {@code minecraft:block.pointed_dripstone.drip_lava} sound event.
     */
    public static final SoundEventDefinition BLOCK_POINTED_DRIPSTONE_DRIP_LAVA = of(SoundEventKeys.BLOCK_POINTED_DRIPSTONE_DRIP_LAVA);

    /**
     * The {@code minecraft:block.pointed_dripstone.drip_lava_into_cauldron} sound event.
     */
    public static final SoundEventDefinition BLOCK_POINTED_DRIPSTONE_DRIP_LAVA_INTO_CAULDRON = of(SoundEventKeys.BLOCK_POINTED_DRIPSTONE_DRIP_LAVA_INTO_CAULDRON);

    /**
     * The {@code minecraft:block.pointed_dripstone.drip_water} sound event.
     */
    public static final SoundEventDefinition BLOCK_POINTED_DRIPSTONE_DRIP_WATER = of(SoundEventKeys.BLOCK_POINTED_DRIPSTONE_DRIP_WATER);

    /**
     * The {@code minecraft:block.pointed_dripstone.drip_water_into_cauldron} sound event.
     */
    public static final SoundEventDefinition BLOCK_POINTED_DRIPSTONE_DRIP_WATER_INTO_CAULDRON = of(SoundEventKeys.BLOCK_POINTED_DRIPSTONE_DRIP_WATER_INTO_CAULDRON);

    /**
     * The {@code minecraft:block.pointed_dripstone.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_POINTED_DRIPSTONE_FALL = of(SoundEventKeys.BLOCK_POINTED_DRIPSTONE_FALL);

    /**
     * The {@code minecraft:block.pointed_dripstone.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_POINTED_DRIPSTONE_HIT = of(SoundEventKeys.BLOCK_POINTED_DRIPSTONE_HIT);

    /**
     * The {@code minecraft:block.pointed_dripstone.land} sound event.
     */
    public static final SoundEventDefinition BLOCK_POINTED_DRIPSTONE_LAND = of(SoundEventKeys.BLOCK_POINTED_DRIPSTONE_LAND);

    /**
     * The {@code minecraft:block.pointed_dripstone.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_POINTED_DRIPSTONE_PLACE = of(SoundEventKeys.BLOCK_POINTED_DRIPSTONE_PLACE);

    /**
     * The {@code minecraft:block.pointed_dripstone.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_POINTED_DRIPSTONE_STEP = of(SoundEventKeys.BLOCK_POINTED_DRIPSTONE_STEP);

    /**
     * The {@code minecraft:block.polished_deepslate.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_POLISHED_DEEPSLATE_BREAK = of(SoundEventKeys.BLOCK_POLISHED_DEEPSLATE_BREAK);

    /**
     * The {@code minecraft:block.polished_deepslate.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_POLISHED_DEEPSLATE_FALL = of(SoundEventKeys.BLOCK_POLISHED_DEEPSLATE_FALL);

    /**
     * The {@code minecraft:block.polished_deepslate.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_POLISHED_DEEPSLATE_HIT = of(SoundEventKeys.BLOCK_POLISHED_DEEPSLATE_HIT);

    /**
     * The {@code minecraft:block.polished_deepslate.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_POLISHED_DEEPSLATE_PLACE = of(SoundEventKeys.BLOCK_POLISHED_DEEPSLATE_PLACE);

    /**
     * The {@code minecraft:block.polished_deepslate.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_POLISHED_DEEPSLATE_STEP = of(SoundEventKeys.BLOCK_POLISHED_DEEPSLATE_STEP);

    /**
     * The {@code minecraft:block.polished_tuff.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_POLISHED_TUFF_BREAK = of(SoundEventKeys.BLOCK_POLISHED_TUFF_BREAK);

    /**
     * The {@code minecraft:block.polished_tuff.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_POLISHED_TUFF_FALL = of(SoundEventKeys.BLOCK_POLISHED_TUFF_FALL);

    /**
     * The {@code minecraft:block.polished_tuff.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_POLISHED_TUFF_HIT = of(SoundEventKeys.BLOCK_POLISHED_TUFF_HIT);

    /**
     * The {@code minecraft:block.polished_tuff.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_POLISHED_TUFF_PLACE = of(SoundEventKeys.BLOCK_POLISHED_TUFF_PLACE);

    /**
     * The {@code minecraft:block.polished_tuff.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_POLISHED_TUFF_STEP = of(SoundEventKeys.BLOCK_POLISHED_TUFF_STEP);

    /**
     * The {@code minecraft:block.poplar_leaves.ambient} sound event.
     */
    public static final SoundEventDefinition BLOCK_POPLAR_LEAVES_AMBIENT = of(SoundEventKeys.BLOCK_POPLAR_LEAVES_AMBIENT);

    /**
     * The {@code minecraft:block.poplar_leaves.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_POPLAR_LEAVES_BREAK = of(SoundEventKeys.BLOCK_POPLAR_LEAVES_BREAK);

    /**
     * The {@code minecraft:block.poplar_leaves.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_POPLAR_LEAVES_FALL = of(SoundEventKeys.BLOCK_POPLAR_LEAVES_FALL);

    /**
     * The {@code minecraft:block.poplar_leaves.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_POPLAR_LEAVES_HIT = of(SoundEventKeys.BLOCK_POPLAR_LEAVES_HIT);

    /**
     * The {@code minecraft:block.poplar_leaves.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_POPLAR_LEAVES_PLACE = of(SoundEventKeys.BLOCK_POPLAR_LEAVES_PLACE);

    /**
     * The {@code minecraft:block.poplar_leaves.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_POPLAR_LEAVES_STEP = of(SoundEventKeys.BLOCK_POPLAR_LEAVES_STEP);

    /**
     * The {@code minecraft:block.portal.ambient} sound event.
     */
    public static final SoundEventDefinition BLOCK_PORTAL_AMBIENT = of(SoundEventKeys.BLOCK_PORTAL_AMBIENT);

    /**
     * The {@code minecraft:block.portal.travel} sound event.
     */
    public static final SoundEventDefinition BLOCK_PORTAL_TRAVEL = of(SoundEventKeys.BLOCK_PORTAL_TRAVEL);

    /**
     * The {@code minecraft:block.portal.trigger} sound event.
     */
    public static final SoundEventDefinition BLOCK_PORTAL_TRIGGER = of(SoundEventKeys.BLOCK_PORTAL_TRIGGER);

    /**
     * The {@code minecraft:block.potent_sulfur.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_POTENT_SULFUR_BREAK = of(SoundEventKeys.BLOCK_POTENT_SULFUR_BREAK);

    /**
     * The {@code minecraft:block.potent_sulfur.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_POTENT_SULFUR_FALL = of(SoundEventKeys.BLOCK_POTENT_SULFUR_FALL);

    /**
     * The {@code minecraft:block.potent_sulfur.geyser_continuous_eruption} sound event.
     */
    public static final SoundEventDefinition BLOCK_POTENT_SULFUR_GEYSER_CONTINUOUS_ERUPTION = of(SoundEventKeys.BLOCK_POTENT_SULFUR_GEYSER_CONTINUOUS_ERUPTION);

    /**
     * The {@code minecraft:block.potent_sulfur.geyser_continuous_eruption_active} sound event.
     */
    public static final SoundEventDefinition BLOCK_POTENT_SULFUR_GEYSER_CONTINUOUS_ERUPTION_ACTIVE = of(SoundEventKeys.BLOCK_POTENT_SULFUR_GEYSER_CONTINUOUS_ERUPTION_ACTIVE);

    /**
     * The {@code minecraft:block.potent_sulfur.geyser_eruption} sound event.
     */
    public static final SoundEventDefinition BLOCK_POTENT_SULFUR_GEYSER_ERUPTION = of(SoundEventKeys.BLOCK_POTENT_SULFUR_GEYSER_ERUPTION);

    /**
     * The {@code minecraft:block.potent_sulfur.geyser_eruption_active} sound event.
     */
    public static final SoundEventDefinition BLOCK_POTENT_SULFUR_GEYSER_ERUPTION_ACTIVE = of(SoundEventKeys.BLOCK_POTENT_SULFUR_GEYSER_ERUPTION_ACTIVE);

    /**
     * The {@code minecraft:block.potent_sulfur.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_POTENT_SULFUR_HIT = of(SoundEventKeys.BLOCK_POTENT_SULFUR_HIT);

    /**
     * The {@code minecraft:block.potent_sulfur.noxious_gas} sound event.
     */
    public static final SoundEventDefinition BLOCK_POTENT_SULFUR_NOXIOUS_GAS = of(SoundEventKeys.BLOCK_POTENT_SULFUR_NOXIOUS_GAS);

    /**
     * The {@code minecraft:block.potent_sulfur.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_POTENT_SULFUR_PLACE = of(SoundEventKeys.BLOCK_POTENT_SULFUR_PLACE);

    /**
     * The {@code minecraft:block.potent_sulfur.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_POTENT_SULFUR_STEP = of(SoundEventKeys.BLOCK_POTENT_SULFUR_STEP);

    /**
     * The {@code minecraft:block.powder_snow.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_POWDER_SNOW_BREAK = of(SoundEventKeys.BLOCK_POWDER_SNOW_BREAK);

    /**
     * The {@code minecraft:block.powder_snow.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_POWDER_SNOW_FALL = of(SoundEventKeys.BLOCK_POWDER_SNOW_FALL);

    /**
     * The {@code minecraft:block.powder_snow.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_POWDER_SNOW_HIT = of(SoundEventKeys.BLOCK_POWDER_SNOW_HIT);

    /**
     * The {@code minecraft:block.powder_snow.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_POWDER_SNOW_PLACE = of(SoundEventKeys.BLOCK_POWDER_SNOW_PLACE);

    /**
     * The {@code minecraft:block.powder_snow.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_POWDER_SNOW_STEP = of(SoundEventKeys.BLOCK_POWDER_SNOW_STEP);

    /**
     * The {@code minecraft:block.pumpkin.carve} sound event.
     */
    public static final SoundEventDefinition BLOCK_PUMPKIN_CARVE = of(SoundEventKeys.BLOCK_PUMPKIN_CARVE);

    /**
     * The {@code minecraft:block.red_shrub.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_RED_SHRUB_BREAK = of(SoundEventKeys.BLOCK_RED_SHRUB_BREAK);

    /**
     * The {@code minecraft:block.red_shrub.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_RED_SHRUB_PLACE = of(SoundEventKeys.BLOCK_RED_SHRUB_PLACE);

    /**
     * The {@code minecraft:block.redstone_torch.burnout} sound event.
     */
    public static final SoundEventDefinition BLOCK_REDSTONE_TORCH_BURNOUT = of(SoundEventKeys.BLOCK_REDSTONE_TORCH_BURNOUT);

    /**
     * The {@code minecraft:block.resin.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_RESIN_BREAK = of(SoundEventKeys.BLOCK_RESIN_BREAK);

    /**
     * The {@code minecraft:block.resin.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_RESIN_FALL = of(SoundEventKeys.BLOCK_RESIN_FALL);

    /**
     * The {@code minecraft:block.resin.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_RESIN_PLACE = of(SoundEventKeys.BLOCK_RESIN_PLACE);

    /**
     * The {@code minecraft:block.resin.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_RESIN_STEP = of(SoundEventKeys.BLOCK_RESIN_STEP);

    /**
     * The {@code minecraft:block.resin_bricks.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_RESIN_BRICKS_BREAK = of(SoundEventKeys.BLOCK_RESIN_BRICKS_BREAK);

    /**
     * The {@code minecraft:block.resin_bricks.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_RESIN_BRICKS_FALL = of(SoundEventKeys.BLOCK_RESIN_BRICKS_FALL);

    /**
     * The {@code minecraft:block.resin_bricks.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_RESIN_BRICKS_HIT = of(SoundEventKeys.BLOCK_RESIN_BRICKS_HIT);

    /**
     * The {@code minecraft:block.resin_bricks.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_RESIN_BRICKS_PLACE = of(SoundEventKeys.BLOCK_RESIN_BRICKS_PLACE);

    /**
     * The {@code minecraft:block.resin_bricks.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_RESIN_BRICKS_STEP = of(SoundEventKeys.BLOCK_RESIN_BRICKS_STEP);

    /**
     * The {@code minecraft:block.respawn_anchor.ambient} sound event.
     */
    public static final SoundEventDefinition BLOCK_RESPAWN_ANCHOR_AMBIENT = of(SoundEventKeys.BLOCK_RESPAWN_ANCHOR_AMBIENT);

    /**
     * The {@code minecraft:block.respawn_anchor.charge} sound event.
     */
    public static final SoundEventDefinition BLOCK_RESPAWN_ANCHOR_CHARGE = of(SoundEventKeys.BLOCK_RESPAWN_ANCHOR_CHARGE);

    /**
     * The {@code minecraft:block.respawn_anchor.deplete} sound event.
     */
    public static final SoundEventDefinition BLOCK_RESPAWN_ANCHOR_DEPLETE = of(SoundEventKeys.BLOCK_RESPAWN_ANCHOR_DEPLETE);

    /**
     * The {@code minecraft:block.respawn_anchor.set_spawn} sound event.
     */
    public static final SoundEventDefinition BLOCK_RESPAWN_ANCHOR_SET_SPAWN = of(SoundEventKeys.BLOCK_RESPAWN_ANCHOR_SET_SPAWN);

    /**
     * The {@code minecraft:block.rooted_dirt.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_ROOTED_DIRT_BREAK = of(SoundEventKeys.BLOCK_ROOTED_DIRT_BREAK);

    /**
     * The {@code minecraft:block.rooted_dirt.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_ROOTED_DIRT_FALL = of(SoundEventKeys.BLOCK_ROOTED_DIRT_FALL);

    /**
     * The {@code minecraft:block.rooted_dirt.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_ROOTED_DIRT_HIT = of(SoundEventKeys.BLOCK_ROOTED_DIRT_HIT);

    /**
     * The {@code minecraft:block.rooted_dirt.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_ROOTED_DIRT_PLACE = of(SoundEventKeys.BLOCK_ROOTED_DIRT_PLACE);

    /**
     * The {@code minecraft:block.rooted_dirt.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_ROOTED_DIRT_STEP = of(SoundEventKeys.BLOCK_ROOTED_DIRT_STEP);

    /**
     * The {@code minecraft:block.roots.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_ROOTS_BREAK = of(SoundEventKeys.BLOCK_ROOTS_BREAK);

    /**
     * The {@code minecraft:block.roots.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_ROOTS_FALL = of(SoundEventKeys.BLOCK_ROOTS_FALL);

    /**
     * The {@code minecraft:block.roots.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_ROOTS_HIT = of(SoundEventKeys.BLOCK_ROOTS_HIT);

    /**
     * The {@code minecraft:block.roots.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_ROOTS_PLACE = of(SoundEventKeys.BLOCK_ROOTS_PLACE);

    /**
     * The {@code minecraft:block.roots.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_ROOTS_STEP = of(SoundEventKeys.BLOCK_ROOTS_STEP);

    /**
     * The {@code minecraft:block.sand.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_SAND_BREAK = of(SoundEventKeys.BLOCK_SAND_BREAK);

    /**
     * The {@code minecraft:block.sand.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_SAND_FALL = of(SoundEventKeys.BLOCK_SAND_FALL);

    /**
     * The {@code minecraft:block.sand.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_SAND_HIT = of(SoundEventKeys.BLOCK_SAND_HIT);

    /**
     * The {@code minecraft:block.sand.idle} sound event.
     */
    public static final SoundEventDefinition BLOCK_SAND_IDLE = of(SoundEventKeys.BLOCK_SAND_IDLE);

    /**
     * The {@code minecraft:block.sand.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_SAND_PLACE = of(SoundEventKeys.BLOCK_SAND_PLACE);

    /**
     * The {@code minecraft:block.sand.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_SAND_STEP = of(SoundEventKeys.BLOCK_SAND_STEP);

    /**
     * The {@code minecraft:block.scaffolding.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_SCAFFOLDING_BREAK = of(SoundEventKeys.BLOCK_SCAFFOLDING_BREAK);

    /**
     * The {@code minecraft:block.scaffolding.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_SCAFFOLDING_FALL = of(SoundEventKeys.BLOCK_SCAFFOLDING_FALL);

    /**
     * The {@code minecraft:block.scaffolding.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_SCAFFOLDING_HIT = of(SoundEventKeys.BLOCK_SCAFFOLDING_HIT);

    /**
     * The {@code minecraft:block.scaffolding.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_SCAFFOLDING_PLACE = of(SoundEventKeys.BLOCK_SCAFFOLDING_PLACE);

    /**
     * The {@code minecraft:block.scaffolding.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_SCAFFOLDING_STEP = of(SoundEventKeys.BLOCK_SCAFFOLDING_STEP);

    /**
     * The {@code minecraft:block.sculk.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_SCULK_BREAK = of(SoundEventKeys.BLOCK_SCULK_BREAK);

    /**
     * The {@code minecraft:block.sculk.charge} sound event.
     */
    public static final SoundEventDefinition BLOCK_SCULK_CHARGE = of(SoundEventKeys.BLOCK_SCULK_CHARGE);

    /**
     * The {@code minecraft:block.sculk.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_SCULK_FALL = of(SoundEventKeys.BLOCK_SCULK_FALL);

    /**
     * The {@code minecraft:block.sculk.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_SCULK_HIT = of(SoundEventKeys.BLOCK_SCULK_HIT);

    /**
     * The {@code minecraft:block.sculk.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_SCULK_PLACE = of(SoundEventKeys.BLOCK_SCULK_PLACE);

    /**
     * The {@code minecraft:block.sculk.spread} sound event.
     */
    public static final SoundEventDefinition BLOCK_SCULK_SPREAD = of(SoundEventKeys.BLOCK_SCULK_SPREAD);

    /**
     * The {@code minecraft:block.sculk.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_SCULK_STEP = of(SoundEventKeys.BLOCK_SCULK_STEP);

    /**
     * The {@code minecraft:block.sculk_catalyst.bloom} sound event.
     */
    public static final SoundEventDefinition BLOCK_SCULK_CATALYST_BLOOM = of(SoundEventKeys.BLOCK_SCULK_CATALYST_BLOOM);

    /**
     * The {@code minecraft:block.sculk_catalyst.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_SCULK_CATALYST_BREAK = of(SoundEventKeys.BLOCK_SCULK_CATALYST_BREAK);

    /**
     * The {@code minecraft:block.sculk_catalyst.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_SCULK_CATALYST_FALL = of(SoundEventKeys.BLOCK_SCULK_CATALYST_FALL);

    /**
     * The {@code minecraft:block.sculk_catalyst.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_SCULK_CATALYST_HIT = of(SoundEventKeys.BLOCK_SCULK_CATALYST_HIT);

    /**
     * The {@code minecraft:block.sculk_catalyst.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_SCULK_CATALYST_PLACE = of(SoundEventKeys.BLOCK_SCULK_CATALYST_PLACE);

    /**
     * The {@code minecraft:block.sculk_catalyst.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_SCULK_CATALYST_STEP = of(SoundEventKeys.BLOCK_SCULK_CATALYST_STEP);

    /**
     * The {@code minecraft:block.sculk_sensor.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_SCULK_SENSOR_BREAK = of(SoundEventKeys.BLOCK_SCULK_SENSOR_BREAK);

    /**
     * The {@code minecraft:block.sculk_sensor.clicking} sound event.
     */
    public static final SoundEventDefinition BLOCK_SCULK_SENSOR_CLICKING = of(SoundEventKeys.BLOCK_SCULK_SENSOR_CLICKING);

    /**
     * The {@code minecraft:block.sculk_sensor.clicking_stop} sound event.
     */
    public static final SoundEventDefinition BLOCK_SCULK_SENSOR_CLICKING_STOP = of(SoundEventKeys.BLOCK_SCULK_SENSOR_CLICKING_STOP);

    /**
     * The {@code minecraft:block.sculk_sensor.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_SCULK_SENSOR_FALL = of(SoundEventKeys.BLOCK_SCULK_SENSOR_FALL);

    /**
     * The {@code minecraft:block.sculk_sensor.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_SCULK_SENSOR_HIT = of(SoundEventKeys.BLOCK_SCULK_SENSOR_HIT);

    /**
     * The {@code minecraft:block.sculk_sensor.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_SCULK_SENSOR_PLACE = of(SoundEventKeys.BLOCK_SCULK_SENSOR_PLACE);

    /**
     * The {@code minecraft:block.sculk_sensor.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_SCULK_SENSOR_STEP = of(SoundEventKeys.BLOCK_SCULK_SENSOR_STEP);

    /**
     * The {@code minecraft:block.sculk_shrieker.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_SCULK_SHRIEKER_BREAK = of(SoundEventKeys.BLOCK_SCULK_SHRIEKER_BREAK);

    /**
     * The {@code minecraft:block.sculk_shrieker.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_SCULK_SHRIEKER_FALL = of(SoundEventKeys.BLOCK_SCULK_SHRIEKER_FALL);

    /**
     * The {@code minecraft:block.sculk_shrieker.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_SCULK_SHRIEKER_HIT = of(SoundEventKeys.BLOCK_SCULK_SHRIEKER_HIT);

    /**
     * The {@code minecraft:block.sculk_shrieker.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_SCULK_SHRIEKER_PLACE = of(SoundEventKeys.BLOCK_SCULK_SHRIEKER_PLACE);

    /**
     * The {@code minecraft:block.sculk_shrieker.shriek} sound event.
     */
    public static final SoundEventDefinition BLOCK_SCULK_SHRIEKER_SHRIEK = of(SoundEventKeys.BLOCK_SCULK_SHRIEKER_SHRIEK);

    /**
     * The {@code minecraft:block.sculk_shrieker.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_SCULK_SHRIEKER_STEP = of(SoundEventKeys.BLOCK_SCULK_SHRIEKER_STEP);

    /**
     * The {@code minecraft:block.sculk_vein.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_SCULK_VEIN_BREAK = of(SoundEventKeys.BLOCK_SCULK_VEIN_BREAK);

    /**
     * The {@code minecraft:block.sculk_vein.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_SCULK_VEIN_FALL = of(SoundEventKeys.BLOCK_SCULK_VEIN_FALL);

    /**
     * The {@code minecraft:block.sculk_vein.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_SCULK_VEIN_HIT = of(SoundEventKeys.BLOCK_SCULK_VEIN_HIT);

    /**
     * The {@code minecraft:block.sculk_vein.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_SCULK_VEIN_PLACE = of(SoundEventKeys.BLOCK_SCULK_VEIN_PLACE);

    /**
     * The {@code minecraft:block.sculk_vein.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_SCULK_VEIN_STEP = of(SoundEventKeys.BLOCK_SCULK_VEIN_STEP);

    /**
     * The {@code minecraft:block.shelf.activate} sound event.
     */
    public static final SoundEventDefinition BLOCK_SHELF_ACTIVATE = of(SoundEventKeys.BLOCK_SHELF_ACTIVATE);

    /**
     * The {@code minecraft:block.shelf.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_SHELF_BREAK = of(SoundEventKeys.BLOCK_SHELF_BREAK);

    /**
     * The {@code minecraft:block.shelf.deactivate} sound event.
     */
    public static final SoundEventDefinition BLOCK_SHELF_DEACTIVATE = of(SoundEventKeys.BLOCK_SHELF_DEACTIVATE);

    /**
     * The {@code minecraft:block.shelf.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_SHELF_FALL = of(SoundEventKeys.BLOCK_SHELF_FALL);

    /**
     * The {@code minecraft:block.shelf.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_SHELF_HIT = of(SoundEventKeys.BLOCK_SHELF_HIT);

    /**
     * The {@code minecraft:block.shelf.multi_swap} sound event.
     */
    public static final SoundEventDefinition BLOCK_SHELF_MULTI_SWAP = of(SoundEventKeys.BLOCK_SHELF_MULTI_SWAP);

    /**
     * The {@code minecraft:block.shelf.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_SHELF_PLACE = of(SoundEventKeys.BLOCK_SHELF_PLACE);

    /**
     * The {@code minecraft:block.shelf.place_item} sound event.
     */
    public static final SoundEventDefinition BLOCK_SHELF_PLACE_ITEM = of(SoundEventKeys.BLOCK_SHELF_PLACE_ITEM);

    /**
     * The {@code minecraft:block.shelf.single_swap} sound event.
     */
    public static final SoundEventDefinition BLOCK_SHELF_SINGLE_SWAP = of(SoundEventKeys.BLOCK_SHELF_SINGLE_SWAP);

    /**
     * The {@code minecraft:block.shelf.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_SHELF_STEP = of(SoundEventKeys.BLOCK_SHELF_STEP);

    /**
     * The {@code minecraft:block.shelf.take_item} sound event.
     */
    public static final SoundEventDefinition BLOCK_SHELF_TAKE_ITEM = of(SoundEventKeys.BLOCK_SHELF_TAKE_ITEM);

    /**
     * The {@code minecraft:block.shelf_mushroom.bounce} sound event.
     */
    public static final SoundEventDefinition BLOCK_SHELF_MUSHROOM_BOUNCE = of(SoundEventKeys.BLOCK_SHELF_MUSHROOM_BOUNCE);

    /**
     * The {@code minecraft:block.shelf_mushroom.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_SHELF_MUSHROOM_BREAK = of(SoundEventKeys.BLOCK_SHELF_MUSHROOM_BREAK);

    /**
     * The {@code minecraft:block.shelf_mushroom.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_SHELF_MUSHROOM_FALL = of(SoundEventKeys.BLOCK_SHELF_MUSHROOM_FALL);

    /**
     * The {@code minecraft:block.shelf_mushroom.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_SHELF_MUSHROOM_PLACE = of(SoundEventKeys.BLOCK_SHELF_MUSHROOM_PLACE);

    /**
     * The {@code minecraft:block.shelf_mushroom.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_SHELF_MUSHROOM_STEP = of(SoundEventKeys.BLOCK_SHELF_MUSHROOM_STEP);

    /**
     * The {@code minecraft:block.shroomlight.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_SHROOMLIGHT_BREAK = of(SoundEventKeys.BLOCK_SHROOMLIGHT_BREAK);

    /**
     * The {@code minecraft:block.shroomlight.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_SHROOMLIGHT_FALL = of(SoundEventKeys.BLOCK_SHROOMLIGHT_FALL);

    /**
     * The {@code minecraft:block.shroomlight.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_SHROOMLIGHT_HIT = of(SoundEventKeys.BLOCK_SHROOMLIGHT_HIT);

    /**
     * The {@code minecraft:block.shroomlight.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_SHROOMLIGHT_PLACE = of(SoundEventKeys.BLOCK_SHROOMLIGHT_PLACE);

    /**
     * The {@code minecraft:block.shroomlight.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_SHROOMLIGHT_STEP = of(SoundEventKeys.BLOCK_SHROOMLIGHT_STEP);

    /**
     * The {@code minecraft:block.shulker_box.close} sound event.
     */
    public static final SoundEventDefinition BLOCK_SHULKER_BOX_CLOSE = of(SoundEventKeys.BLOCK_SHULKER_BOX_CLOSE);

    /**
     * The {@code minecraft:block.shulker_box.open} sound event.
     */
    public static final SoundEventDefinition BLOCK_SHULKER_BOX_OPEN = of(SoundEventKeys.BLOCK_SHULKER_BOX_OPEN);

    /**
     * The {@code minecraft:block.sign.waxed_interact_fail} sound event.
     */
    public static final SoundEventDefinition BLOCK_SIGN_WAXED_INTERACT_FAIL = of(SoundEventKeys.BLOCK_SIGN_WAXED_INTERACT_FAIL);

    /**
     * The {@code minecraft:block.slime_block.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_SLIME_BLOCK_BREAK = of(SoundEventKeys.BLOCK_SLIME_BLOCK_BREAK);

    /**
     * The {@code minecraft:block.slime_block.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_SLIME_BLOCK_FALL = of(SoundEventKeys.BLOCK_SLIME_BLOCK_FALL);

    /**
     * The {@code minecraft:block.slime_block.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_SLIME_BLOCK_HIT = of(SoundEventKeys.BLOCK_SLIME_BLOCK_HIT);

    /**
     * The {@code minecraft:block.slime_block.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_SLIME_BLOCK_PLACE = of(SoundEventKeys.BLOCK_SLIME_BLOCK_PLACE);

    /**
     * The {@code minecraft:block.slime_block.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_SLIME_BLOCK_STEP = of(SoundEventKeys.BLOCK_SLIME_BLOCK_STEP);

    /**
     * The {@code minecraft:block.small_amethyst_bud.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_SMALL_AMETHYST_BUD_BREAK = of(SoundEventKeys.BLOCK_SMALL_AMETHYST_BUD_BREAK);

    /**
     * The {@code minecraft:block.small_amethyst_bud.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_SMALL_AMETHYST_BUD_PLACE = of(SoundEventKeys.BLOCK_SMALL_AMETHYST_BUD_PLACE);

    /**
     * The {@code minecraft:block.small_dripleaf.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_SMALL_DRIPLEAF_BREAK = of(SoundEventKeys.BLOCK_SMALL_DRIPLEAF_BREAK);

    /**
     * The {@code minecraft:block.small_dripleaf.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_SMALL_DRIPLEAF_FALL = of(SoundEventKeys.BLOCK_SMALL_DRIPLEAF_FALL);

    /**
     * The {@code minecraft:block.small_dripleaf.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_SMALL_DRIPLEAF_HIT = of(SoundEventKeys.BLOCK_SMALL_DRIPLEAF_HIT);

    /**
     * The {@code minecraft:block.small_dripleaf.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_SMALL_DRIPLEAF_PLACE = of(SoundEventKeys.BLOCK_SMALL_DRIPLEAF_PLACE);

    /**
     * The {@code minecraft:block.small_dripleaf.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_SMALL_DRIPLEAF_STEP = of(SoundEventKeys.BLOCK_SMALL_DRIPLEAF_STEP);

    /**
     * The {@code minecraft:block.smithing_table.use} sound event.
     */
    public static final SoundEventDefinition BLOCK_SMITHING_TABLE_USE = of(SoundEventKeys.BLOCK_SMITHING_TABLE_USE);

    /**
     * The {@code minecraft:block.smoker.smoke} sound event.
     */
    public static final SoundEventDefinition BLOCK_SMOKER_SMOKE = of(SoundEventKeys.BLOCK_SMOKER_SMOKE);

    /**
     * The {@code minecraft:block.sniffer_egg.crack} sound event.
     */
    public static final SoundEventDefinition BLOCK_SNIFFER_EGG_CRACK = of(SoundEventKeys.BLOCK_SNIFFER_EGG_CRACK);

    /**
     * The {@code minecraft:block.sniffer_egg.hatch} sound event.
     */
    public static final SoundEventDefinition BLOCK_SNIFFER_EGG_HATCH = of(SoundEventKeys.BLOCK_SNIFFER_EGG_HATCH);

    /**
     * The {@code minecraft:block.sniffer_egg.plop} sound event.
     */
    public static final SoundEventDefinition BLOCK_SNIFFER_EGG_PLOP = of(SoundEventKeys.BLOCK_SNIFFER_EGG_PLOP);

    /**
     * The {@code minecraft:block.snow.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_SNOW_BREAK = of(SoundEventKeys.BLOCK_SNOW_BREAK);

    /**
     * The {@code minecraft:block.snow.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_SNOW_FALL = of(SoundEventKeys.BLOCK_SNOW_FALL);

    /**
     * The {@code minecraft:block.snow.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_SNOW_HIT = of(SoundEventKeys.BLOCK_SNOW_HIT);

    /**
     * The {@code minecraft:block.snow.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_SNOW_PLACE = of(SoundEventKeys.BLOCK_SNOW_PLACE);

    /**
     * The {@code minecraft:block.snow.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_SNOW_STEP = of(SoundEventKeys.BLOCK_SNOW_STEP);

    /**
     * The {@code minecraft:block.soul_sand.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_SOUL_SAND_BREAK = of(SoundEventKeys.BLOCK_SOUL_SAND_BREAK);

    /**
     * The {@code minecraft:block.soul_sand.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_SOUL_SAND_FALL = of(SoundEventKeys.BLOCK_SOUL_SAND_FALL);

    /**
     * The {@code minecraft:block.soul_sand.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_SOUL_SAND_HIT = of(SoundEventKeys.BLOCK_SOUL_SAND_HIT);

    /**
     * The {@code minecraft:block.soul_sand.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_SOUL_SAND_PLACE = of(SoundEventKeys.BLOCK_SOUL_SAND_PLACE);

    /**
     * The {@code minecraft:block.soul_sand.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_SOUL_SAND_STEP = of(SoundEventKeys.BLOCK_SOUL_SAND_STEP);

    /**
     * The {@code minecraft:block.soul_soil.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_SOUL_SOIL_BREAK = of(SoundEventKeys.BLOCK_SOUL_SOIL_BREAK);

    /**
     * The {@code minecraft:block.soul_soil.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_SOUL_SOIL_FALL = of(SoundEventKeys.BLOCK_SOUL_SOIL_FALL);

    /**
     * The {@code minecraft:block.soul_soil.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_SOUL_SOIL_HIT = of(SoundEventKeys.BLOCK_SOUL_SOIL_HIT);

    /**
     * The {@code minecraft:block.soul_soil.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_SOUL_SOIL_PLACE = of(SoundEventKeys.BLOCK_SOUL_SOIL_PLACE);

    /**
     * The {@code minecraft:block.soul_soil.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_SOUL_SOIL_STEP = of(SoundEventKeys.BLOCK_SOUL_SOIL_STEP);

    /**
     * The {@code minecraft:block.spawner.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_SPAWNER_BREAK = of(SoundEventKeys.BLOCK_SPAWNER_BREAK);

    /**
     * The {@code minecraft:block.spawner.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_SPAWNER_FALL = of(SoundEventKeys.BLOCK_SPAWNER_FALL);

    /**
     * The {@code minecraft:block.spawner.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_SPAWNER_HIT = of(SoundEventKeys.BLOCK_SPAWNER_HIT);

    /**
     * The {@code minecraft:block.spawner.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_SPAWNER_PLACE = of(SoundEventKeys.BLOCK_SPAWNER_PLACE);

    /**
     * The {@code minecraft:block.spawner.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_SPAWNER_STEP = of(SoundEventKeys.BLOCK_SPAWNER_STEP);

    /**
     * The {@code minecraft:block.sponge.absorb} sound event.
     */
    public static final SoundEventDefinition BLOCK_SPONGE_ABSORB = of(SoundEventKeys.BLOCK_SPONGE_ABSORB);

    /**
     * The {@code minecraft:block.sponge.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_SPONGE_BREAK = of(SoundEventKeys.BLOCK_SPONGE_BREAK);

    /**
     * The {@code minecraft:block.sponge.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_SPONGE_FALL = of(SoundEventKeys.BLOCK_SPONGE_FALL);

    /**
     * The {@code minecraft:block.sponge.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_SPONGE_HIT = of(SoundEventKeys.BLOCK_SPONGE_HIT);

    /**
     * The {@code minecraft:block.sponge.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_SPONGE_PLACE = of(SoundEventKeys.BLOCK_SPONGE_PLACE);

    /**
     * The {@code minecraft:block.sponge.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_SPONGE_STEP = of(SoundEventKeys.BLOCK_SPONGE_STEP);

    /**
     * The {@code minecraft:block.spore_blossom.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_SPORE_BLOSSOM_BREAK = of(SoundEventKeys.BLOCK_SPORE_BLOSSOM_BREAK);

    /**
     * The {@code minecraft:block.spore_blossom.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_SPORE_BLOSSOM_FALL = of(SoundEventKeys.BLOCK_SPORE_BLOSSOM_FALL);

    /**
     * The {@code minecraft:block.spore_blossom.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_SPORE_BLOSSOM_HIT = of(SoundEventKeys.BLOCK_SPORE_BLOSSOM_HIT);

    /**
     * The {@code minecraft:block.spore_blossom.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_SPORE_BLOSSOM_PLACE = of(SoundEventKeys.BLOCK_SPORE_BLOSSOM_PLACE);

    /**
     * The {@code minecraft:block.spore_blossom.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_SPORE_BLOSSOM_STEP = of(SoundEventKeys.BLOCK_SPORE_BLOSSOM_STEP);

    /**
     * The {@code minecraft:block.stem.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_STEM_BREAK = of(SoundEventKeys.BLOCK_STEM_BREAK);

    /**
     * The {@code minecraft:block.stem.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_STEM_FALL = of(SoundEventKeys.BLOCK_STEM_FALL);

    /**
     * The {@code minecraft:block.stem.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_STEM_HIT = of(SoundEventKeys.BLOCK_STEM_HIT);

    /**
     * The {@code minecraft:block.stem.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_STEM_PLACE = of(SoundEventKeys.BLOCK_STEM_PLACE);

    /**
     * The {@code minecraft:block.stem.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_STEM_STEP = of(SoundEventKeys.BLOCK_STEM_STEP);

    /**
     * The {@code minecraft:block.stone.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_STONE_BREAK = of(SoundEventKeys.BLOCK_STONE_BREAK);

    /**
     * The {@code minecraft:block.stone.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_STONE_FALL = of(SoundEventKeys.BLOCK_STONE_FALL);

    /**
     * The {@code minecraft:block.stone.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_STONE_HIT = of(SoundEventKeys.BLOCK_STONE_HIT);

    /**
     * The {@code minecraft:block.stone.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_STONE_PLACE = of(SoundEventKeys.BLOCK_STONE_PLACE);

    /**
     * The {@code minecraft:block.stone.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_STONE_STEP = of(SoundEventKeys.BLOCK_STONE_STEP);

    /**
     * The {@code minecraft:block.stone_button.click_off} sound event.
     */
    public static final SoundEventDefinition BLOCK_STONE_BUTTON_CLICK_OFF = of(SoundEventKeys.BLOCK_STONE_BUTTON_CLICK_OFF);

    /**
     * The {@code minecraft:block.stone_button.click_on} sound event.
     */
    public static final SoundEventDefinition BLOCK_STONE_BUTTON_CLICK_ON = of(SoundEventKeys.BLOCK_STONE_BUTTON_CLICK_ON);

    /**
     * The {@code minecraft:block.stone_pressure_plate.click_off} sound event.
     */
    public static final SoundEventDefinition BLOCK_STONE_PRESSURE_PLATE_CLICK_OFF = of(SoundEventKeys.BLOCK_STONE_PRESSURE_PLATE_CLICK_OFF);

    /**
     * The {@code minecraft:block.stone_pressure_plate.click_on} sound event.
     */
    public static final SoundEventDefinition BLOCK_STONE_PRESSURE_PLATE_CLICK_ON = of(SoundEventKeys.BLOCK_STONE_PRESSURE_PLATE_CLICK_ON);

    /**
     * The {@code minecraft:block.straw_bed.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_STRAW_BED_BREAK = of(SoundEventKeys.BLOCK_STRAW_BED_BREAK);

    /**
     * The {@code minecraft:block.straw_bed.break_leave} sound event.
     */
    public static final SoundEventDefinition BLOCK_STRAW_BED_BREAK_LEAVE = of(SoundEventKeys.BLOCK_STRAW_BED_BREAK_LEAVE);

    /**
     * The {@code minecraft:block.straw_bed.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_STRAW_BED_FALL = of(SoundEventKeys.BLOCK_STRAW_BED_FALL);

    /**
     * The {@code minecraft:block.straw_bed.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_STRAW_BED_HIT = of(SoundEventKeys.BLOCK_STRAW_BED_HIT);

    /**
     * The {@code minecraft:block.straw_bed.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_STRAW_BED_PLACE = of(SoundEventKeys.BLOCK_STRAW_BED_PLACE);

    /**
     * The {@code minecraft:block.straw_bed.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_STRAW_BED_STEP = of(SoundEventKeys.BLOCK_STRAW_BED_STEP);

    /**
     * The {@code minecraft:block.sulfur.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_SULFUR_BREAK = of(SoundEventKeys.BLOCK_SULFUR_BREAK);

    /**
     * The {@code minecraft:block.sulfur.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_SULFUR_FALL = of(SoundEventKeys.BLOCK_SULFUR_FALL);

    /**
     * The {@code minecraft:block.sulfur.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_SULFUR_HIT = of(SoundEventKeys.BLOCK_SULFUR_HIT);

    /**
     * The {@code minecraft:block.sulfur.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_SULFUR_PLACE = of(SoundEventKeys.BLOCK_SULFUR_PLACE);

    /**
     * The {@code minecraft:block.sulfur.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_SULFUR_STEP = of(SoundEventKeys.BLOCK_SULFUR_STEP);

    /**
     * The {@code minecraft:block.sulfur_spike.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_SULFUR_SPIKE_BREAK = of(SoundEventKeys.BLOCK_SULFUR_SPIKE_BREAK);

    /**
     * The {@code minecraft:block.sulfur_spike.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_SULFUR_SPIKE_FALL = of(SoundEventKeys.BLOCK_SULFUR_SPIKE_FALL);

    /**
     * The {@code minecraft:block.sulfur_spike.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_SULFUR_SPIKE_HIT = of(SoundEventKeys.BLOCK_SULFUR_SPIKE_HIT);

    /**
     * The {@code minecraft:block.sulfur_spike.land} sound event.
     */
    public static final SoundEventDefinition BLOCK_SULFUR_SPIKE_LAND = of(SoundEventKeys.BLOCK_SULFUR_SPIKE_LAND);

    /**
     * The {@code minecraft:block.sulfur_spike.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_SULFUR_SPIKE_PLACE = of(SoundEventKeys.BLOCK_SULFUR_SPIKE_PLACE);

    /**
     * The {@code minecraft:block.sulfur_spike.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_SULFUR_SPIKE_STEP = of(SoundEventKeys.BLOCK_SULFUR_SPIKE_STEP);

    /**
     * The {@code minecraft:block.suspicious_gravel.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_SUSPICIOUS_GRAVEL_BREAK = of(SoundEventKeys.BLOCK_SUSPICIOUS_GRAVEL_BREAK);

    /**
     * The {@code minecraft:block.suspicious_gravel.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_SUSPICIOUS_GRAVEL_FALL = of(SoundEventKeys.BLOCK_SUSPICIOUS_GRAVEL_FALL);

    /**
     * The {@code minecraft:block.suspicious_gravel.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_SUSPICIOUS_GRAVEL_HIT = of(SoundEventKeys.BLOCK_SUSPICIOUS_GRAVEL_HIT);

    /**
     * The {@code minecraft:block.suspicious_gravel.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_SUSPICIOUS_GRAVEL_PLACE = of(SoundEventKeys.BLOCK_SUSPICIOUS_GRAVEL_PLACE);

    /**
     * The {@code minecraft:block.suspicious_gravel.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_SUSPICIOUS_GRAVEL_STEP = of(SoundEventKeys.BLOCK_SUSPICIOUS_GRAVEL_STEP);

    /**
     * The {@code minecraft:block.suspicious_sand.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_SUSPICIOUS_SAND_BREAK = of(SoundEventKeys.BLOCK_SUSPICIOUS_SAND_BREAK);

    /**
     * The {@code minecraft:block.suspicious_sand.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_SUSPICIOUS_SAND_FALL = of(SoundEventKeys.BLOCK_SUSPICIOUS_SAND_FALL);

    /**
     * The {@code minecraft:block.suspicious_sand.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_SUSPICIOUS_SAND_HIT = of(SoundEventKeys.BLOCK_SUSPICIOUS_SAND_HIT);

    /**
     * The {@code minecraft:block.suspicious_sand.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_SUSPICIOUS_SAND_PLACE = of(SoundEventKeys.BLOCK_SUSPICIOUS_SAND_PLACE);

    /**
     * The {@code minecraft:block.suspicious_sand.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_SUSPICIOUS_SAND_STEP = of(SoundEventKeys.BLOCK_SUSPICIOUS_SAND_STEP);

    /**
     * The {@code minecraft:block.sweet_berry_bush.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_SWEET_BERRY_BUSH_BREAK = of(SoundEventKeys.BLOCK_SWEET_BERRY_BUSH_BREAK);

    /**
     * The {@code minecraft:block.sweet_berry_bush.pick_berries} sound event.
     */
    public static final SoundEventDefinition BLOCK_SWEET_BERRY_BUSH_PICK_BERRIES = of(SoundEventKeys.BLOCK_SWEET_BERRY_BUSH_PICK_BERRIES);

    /**
     * The {@code minecraft:block.sweet_berry_bush.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_SWEET_BERRY_BUSH_PLACE = of(SoundEventKeys.BLOCK_SWEET_BERRY_BUSH_PLACE);

    /**
     * The {@code minecraft:block.trial_spawner.about_to_spawn_item} sound event.
     */
    public static final SoundEventDefinition BLOCK_TRIAL_SPAWNER_ABOUT_TO_SPAWN_ITEM = of(SoundEventKeys.BLOCK_TRIAL_SPAWNER_ABOUT_TO_SPAWN_ITEM);

    /**
     * The {@code minecraft:block.trial_spawner.ambient} sound event.
     */
    public static final SoundEventDefinition BLOCK_TRIAL_SPAWNER_AMBIENT = of(SoundEventKeys.BLOCK_TRIAL_SPAWNER_AMBIENT);

    /**
     * The {@code minecraft:block.trial_spawner.ambient_ominous} sound event.
     */
    public static final SoundEventDefinition BLOCK_TRIAL_SPAWNER_AMBIENT_OMINOUS = of(SoundEventKeys.BLOCK_TRIAL_SPAWNER_AMBIENT_OMINOUS);

    /**
     * The {@code minecraft:block.trial_spawner.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_TRIAL_SPAWNER_BREAK = of(SoundEventKeys.BLOCK_TRIAL_SPAWNER_BREAK);

    /**
     * The {@code minecraft:block.trial_spawner.close_shutter} sound event.
     */
    public static final SoundEventDefinition BLOCK_TRIAL_SPAWNER_CLOSE_SHUTTER = of(SoundEventKeys.BLOCK_TRIAL_SPAWNER_CLOSE_SHUTTER);

    /**
     * The {@code minecraft:block.trial_spawner.detect_player} sound event.
     */
    public static final SoundEventDefinition BLOCK_TRIAL_SPAWNER_DETECT_PLAYER = of(SoundEventKeys.BLOCK_TRIAL_SPAWNER_DETECT_PLAYER);

    /**
     * The {@code minecraft:block.trial_spawner.eject_item} sound event.
     */
    public static final SoundEventDefinition BLOCK_TRIAL_SPAWNER_EJECT_ITEM = of(SoundEventKeys.BLOCK_TRIAL_SPAWNER_EJECT_ITEM);

    /**
     * The {@code minecraft:block.trial_spawner.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_TRIAL_SPAWNER_FALL = of(SoundEventKeys.BLOCK_TRIAL_SPAWNER_FALL);

    /**
     * The {@code minecraft:block.trial_spawner.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_TRIAL_SPAWNER_HIT = of(SoundEventKeys.BLOCK_TRIAL_SPAWNER_HIT);

    /**
     * The {@code minecraft:block.trial_spawner.ominous_activate} sound event.
     */
    public static final SoundEventDefinition BLOCK_TRIAL_SPAWNER_OMINOUS_ACTIVATE = of(SoundEventKeys.BLOCK_TRIAL_SPAWNER_OMINOUS_ACTIVATE);

    /**
     * The {@code minecraft:block.trial_spawner.open_shutter} sound event.
     */
    public static final SoundEventDefinition BLOCK_TRIAL_SPAWNER_OPEN_SHUTTER = of(SoundEventKeys.BLOCK_TRIAL_SPAWNER_OPEN_SHUTTER);

    /**
     * The {@code minecraft:block.trial_spawner.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_TRIAL_SPAWNER_PLACE = of(SoundEventKeys.BLOCK_TRIAL_SPAWNER_PLACE);

    /**
     * The {@code minecraft:block.trial_spawner.spawn_item} sound event.
     */
    public static final SoundEventDefinition BLOCK_TRIAL_SPAWNER_SPAWN_ITEM = of(SoundEventKeys.BLOCK_TRIAL_SPAWNER_SPAWN_ITEM);

    /**
     * The {@code minecraft:block.trial_spawner.spawn_item_begin} sound event.
     */
    public static final SoundEventDefinition BLOCK_TRIAL_SPAWNER_SPAWN_ITEM_BEGIN = of(SoundEventKeys.BLOCK_TRIAL_SPAWNER_SPAWN_ITEM_BEGIN);

    /**
     * The {@code minecraft:block.trial_spawner.spawn_mob} sound event.
     */
    public static final SoundEventDefinition BLOCK_TRIAL_SPAWNER_SPAWN_MOB = of(SoundEventKeys.BLOCK_TRIAL_SPAWNER_SPAWN_MOB);

    /**
     * The {@code minecraft:block.trial_spawner.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_TRIAL_SPAWNER_STEP = of(SoundEventKeys.BLOCK_TRIAL_SPAWNER_STEP);

    /**
     * The {@code minecraft:block.tripwire.attach} sound event.
     */
    public static final SoundEventDefinition BLOCK_TRIPWIRE_ATTACH = of(SoundEventKeys.BLOCK_TRIPWIRE_ATTACH);

    /**
     * The {@code minecraft:block.tripwire.click_off} sound event.
     */
    public static final SoundEventDefinition BLOCK_TRIPWIRE_CLICK_OFF = of(SoundEventKeys.BLOCK_TRIPWIRE_CLICK_OFF);

    /**
     * The {@code minecraft:block.tripwire.click_on} sound event.
     */
    public static final SoundEventDefinition BLOCK_TRIPWIRE_CLICK_ON = of(SoundEventKeys.BLOCK_TRIPWIRE_CLICK_ON);

    /**
     * The {@code minecraft:block.tripwire.detach} sound event.
     */
    public static final SoundEventDefinition BLOCK_TRIPWIRE_DETACH = of(SoundEventKeys.BLOCK_TRIPWIRE_DETACH);

    /**
     * The {@code minecraft:block.tuff.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_TUFF_BREAK = of(SoundEventKeys.BLOCK_TUFF_BREAK);

    /**
     * The {@code minecraft:block.tuff.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_TUFF_FALL = of(SoundEventKeys.BLOCK_TUFF_FALL);

    /**
     * The {@code minecraft:block.tuff.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_TUFF_HIT = of(SoundEventKeys.BLOCK_TUFF_HIT);

    /**
     * The {@code minecraft:block.tuff.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_TUFF_PLACE = of(SoundEventKeys.BLOCK_TUFF_PLACE);

    /**
     * The {@code minecraft:block.tuff.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_TUFF_STEP = of(SoundEventKeys.BLOCK_TUFF_STEP);

    /**
     * The {@code minecraft:block.tuff_bricks.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_TUFF_BRICKS_BREAK = of(SoundEventKeys.BLOCK_TUFF_BRICKS_BREAK);

    /**
     * The {@code minecraft:block.tuff_bricks.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_TUFF_BRICKS_FALL = of(SoundEventKeys.BLOCK_TUFF_BRICKS_FALL);

    /**
     * The {@code minecraft:block.tuff_bricks.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_TUFF_BRICKS_HIT = of(SoundEventKeys.BLOCK_TUFF_BRICKS_HIT);

    /**
     * The {@code minecraft:block.tuff_bricks.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_TUFF_BRICKS_PLACE = of(SoundEventKeys.BLOCK_TUFF_BRICKS_PLACE);

    /**
     * The {@code minecraft:block.tuff_bricks.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_TUFF_BRICKS_STEP = of(SoundEventKeys.BLOCK_TUFF_BRICKS_STEP);

    /**
     * The {@code minecraft:block.vault.activate} sound event.
     */
    public static final SoundEventDefinition BLOCK_VAULT_ACTIVATE = of(SoundEventKeys.BLOCK_VAULT_ACTIVATE);

    /**
     * The {@code minecraft:block.vault.ambient} sound event.
     */
    public static final SoundEventDefinition BLOCK_VAULT_AMBIENT = of(SoundEventKeys.BLOCK_VAULT_AMBIENT);

    /**
     * The {@code minecraft:block.vault.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_VAULT_BREAK = of(SoundEventKeys.BLOCK_VAULT_BREAK);

    /**
     * The {@code minecraft:block.vault.close_shutter} sound event.
     */
    public static final SoundEventDefinition BLOCK_VAULT_CLOSE_SHUTTER = of(SoundEventKeys.BLOCK_VAULT_CLOSE_SHUTTER);

    /**
     * The {@code minecraft:block.vault.deactivate} sound event.
     */
    public static final SoundEventDefinition BLOCK_VAULT_DEACTIVATE = of(SoundEventKeys.BLOCK_VAULT_DEACTIVATE);

    /**
     * The {@code minecraft:block.vault.eject_item} sound event.
     */
    public static final SoundEventDefinition BLOCK_VAULT_EJECT_ITEM = of(SoundEventKeys.BLOCK_VAULT_EJECT_ITEM);

    /**
     * The {@code minecraft:block.vault.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_VAULT_FALL = of(SoundEventKeys.BLOCK_VAULT_FALL);

    /**
     * The {@code minecraft:block.vault.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_VAULT_HIT = of(SoundEventKeys.BLOCK_VAULT_HIT);

    /**
     * The {@code minecraft:block.vault.insert_item} sound event.
     */
    public static final SoundEventDefinition BLOCK_VAULT_INSERT_ITEM = of(SoundEventKeys.BLOCK_VAULT_INSERT_ITEM);

    /**
     * The {@code minecraft:block.vault.insert_item_fail} sound event.
     */
    public static final SoundEventDefinition BLOCK_VAULT_INSERT_ITEM_FAIL = of(SoundEventKeys.BLOCK_VAULT_INSERT_ITEM_FAIL);

    /**
     * The {@code minecraft:block.vault.open_shutter} sound event.
     */
    public static final SoundEventDefinition BLOCK_VAULT_OPEN_SHUTTER = of(SoundEventKeys.BLOCK_VAULT_OPEN_SHUTTER);

    /**
     * The {@code minecraft:block.vault.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_VAULT_PLACE = of(SoundEventKeys.BLOCK_VAULT_PLACE);

    /**
     * The {@code minecraft:block.vault.reject_rewarded_player} sound event.
     */
    public static final SoundEventDefinition BLOCK_VAULT_REJECT_REWARDED_PLAYER = of(SoundEventKeys.BLOCK_VAULT_REJECT_REWARDED_PLAYER);

    /**
     * The {@code minecraft:block.vault.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_VAULT_STEP = of(SoundEventKeys.BLOCK_VAULT_STEP);

    /**
     * The {@code minecraft:block.vine.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_VINE_BREAK = of(SoundEventKeys.BLOCK_VINE_BREAK);

    /**
     * The {@code minecraft:block.vine.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_VINE_FALL = of(SoundEventKeys.BLOCK_VINE_FALL);

    /**
     * The {@code minecraft:block.vine.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_VINE_HIT = of(SoundEventKeys.BLOCK_VINE_HIT);

    /**
     * The {@code minecraft:block.vine.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_VINE_PLACE = of(SoundEventKeys.BLOCK_VINE_PLACE);

    /**
     * The {@code minecraft:block.vine.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_VINE_STEP = of(SoundEventKeys.BLOCK_VINE_STEP);

    /**
     * The {@code minecraft:block.wart_block.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_WART_BLOCK_BREAK = of(SoundEventKeys.BLOCK_WART_BLOCK_BREAK);

    /**
     * The {@code minecraft:block.wart_block.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_WART_BLOCK_FALL = of(SoundEventKeys.BLOCK_WART_BLOCK_FALL);

    /**
     * The {@code minecraft:block.wart_block.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_WART_BLOCK_HIT = of(SoundEventKeys.BLOCK_WART_BLOCK_HIT);

    /**
     * The {@code minecraft:block.wart_block.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_WART_BLOCK_PLACE = of(SoundEventKeys.BLOCK_WART_BLOCK_PLACE);

    /**
     * The {@code minecraft:block.wart_block.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_WART_BLOCK_STEP = of(SoundEventKeys.BLOCK_WART_BLOCK_STEP);

    /**
     * The {@code minecraft:block.water.ambient} sound event.
     */
    public static final SoundEventDefinition BLOCK_WATER_AMBIENT = of(SoundEventKeys.BLOCK_WATER_AMBIENT);

    /**
     * The {@code minecraft:block.weeping_vines.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_WEEPING_VINES_BREAK = of(SoundEventKeys.BLOCK_WEEPING_VINES_BREAK);

    /**
     * The {@code minecraft:block.weeping_vines.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_WEEPING_VINES_FALL = of(SoundEventKeys.BLOCK_WEEPING_VINES_FALL);

    /**
     * The {@code minecraft:block.weeping_vines.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_WEEPING_VINES_HIT = of(SoundEventKeys.BLOCK_WEEPING_VINES_HIT);

    /**
     * The {@code minecraft:block.weeping_vines.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_WEEPING_VINES_PLACE = of(SoundEventKeys.BLOCK_WEEPING_VINES_PLACE);

    /**
     * The {@code minecraft:block.weeping_vines.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_WEEPING_VINES_STEP = of(SoundEventKeys.BLOCK_WEEPING_VINES_STEP);

    /**
     * The {@code minecraft:block.wet_grass.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_WET_GRASS_BREAK = of(SoundEventKeys.BLOCK_WET_GRASS_BREAK);

    /**
     * The {@code minecraft:block.wet_grass.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_WET_GRASS_FALL = of(SoundEventKeys.BLOCK_WET_GRASS_FALL);

    /**
     * The {@code minecraft:block.wet_grass.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_WET_GRASS_HIT = of(SoundEventKeys.BLOCK_WET_GRASS_HIT);

    /**
     * The {@code minecraft:block.wet_grass.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_WET_GRASS_PLACE = of(SoundEventKeys.BLOCK_WET_GRASS_PLACE);

    /**
     * The {@code minecraft:block.wet_grass.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_WET_GRASS_STEP = of(SoundEventKeys.BLOCK_WET_GRASS_STEP);

    /**
     * The {@code minecraft:block.wet_sponge.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_WET_SPONGE_BREAK = of(SoundEventKeys.BLOCK_WET_SPONGE_BREAK);

    /**
     * The {@code minecraft:block.wet_sponge.dries} sound event.
     */
    public static final SoundEventDefinition BLOCK_WET_SPONGE_DRIES = of(SoundEventKeys.BLOCK_WET_SPONGE_DRIES);

    /**
     * The {@code minecraft:block.wet_sponge.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_WET_SPONGE_FALL = of(SoundEventKeys.BLOCK_WET_SPONGE_FALL);

    /**
     * The {@code minecraft:block.wet_sponge.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_WET_SPONGE_HIT = of(SoundEventKeys.BLOCK_WET_SPONGE_HIT);

    /**
     * The {@code minecraft:block.wet_sponge.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_WET_SPONGE_PLACE = of(SoundEventKeys.BLOCK_WET_SPONGE_PLACE);

    /**
     * The {@code minecraft:block.wet_sponge.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_WET_SPONGE_STEP = of(SoundEventKeys.BLOCK_WET_SPONGE_STEP);

    /**
     * The {@code minecraft:block.wood.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_WOOD_BREAK = of(SoundEventKeys.BLOCK_WOOD_BREAK);

    /**
     * The {@code minecraft:block.wood.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_WOOD_FALL = of(SoundEventKeys.BLOCK_WOOD_FALL);

    /**
     * The {@code minecraft:block.wood.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_WOOD_HIT = of(SoundEventKeys.BLOCK_WOOD_HIT);

    /**
     * The {@code minecraft:block.wood.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_WOOD_PLACE = of(SoundEventKeys.BLOCK_WOOD_PLACE);

    /**
     * The {@code minecraft:block.wood.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_WOOD_STEP = of(SoundEventKeys.BLOCK_WOOD_STEP);

    /**
     * The {@code minecraft:block.wooden_button.click_off} sound event.
     */
    public static final SoundEventDefinition BLOCK_WOODEN_BUTTON_CLICK_OFF = of(SoundEventKeys.BLOCK_WOODEN_BUTTON_CLICK_OFF);

    /**
     * The {@code minecraft:block.wooden_button.click_on} sound event.
     */
    public static final SoundEventDefinition BLOCK_WOODEN_BUTTON_CLICK_ON = of(SoundEventKeys.BLOCK_WOODEN_BUTTON_CLICK_ON);

    /**
     * The {@code minecraft:block.wooden_door.close} sound event.
     */
    public static final SoundEventDefinition BLOCK_WOODEN_DOOR_CLOSE = of(SoundEventKeys.BLOCK_WOODEN_DOOR_CLOSE);

    /**
     * The {@code minecraft:block.wooden_door.open} sound event.
     */
    public static final SoundEventDefinition BLOCK_WOODEN_DOOR_OPEN = of(SoundEventKeys.BLOCK_WOODEN_DOOR_OPEN);

    /**
     * The {@code minecraft:block.wooden_pressure_plate.click_off} sound event.
     */
    public static final SoundEventDefinition BLOCK_WOODEN_PRESSURE_PLATE_CLICK_OFF = of(SoundEventKeys.BLOCK_WOODEN_PRESSURE_PLATE_CLICK_OFF);

    /**
     * The {@code minecraft:block.wooden_pressure_plate.click_on} sound event.
     */
    public static final SoundEventDefinition BLOCK_WOODEN_PRESSURE_PLATE_CLICK_ON = of(SoundEventKeys.BLOCK_WOODEN_PRESSURE_PLATE_CLICK_ON);

    /**
     * The {@code minecraft:block.wooden_trapdoor.close} sound event.
     */
    public static final SoundEventDefinition BLOCK_WOODEN_TRAPDOOR_CLOSE = of(SoundEventKeys.BLOCK_WOODEN_TRAPDOOR_CLOSE);

    /**
     * The {@code minecraft:block.wooden_trapdoor.open} sound event.
     */
    public static final SoundEventDefinition BLOCK_WOODEN_TRAPDOOR_OPEN = of(SoundEventKeys.BLOCK_WOODEN_TRAPDOOR_OPEN);

    /**
     * The {@code minecraft:block.wool.break} sound event.
     */
    public static final SoundEventDefinition BLOCK_WOOL_BREAK = of(SoundEventKeys.BLOCK_WOOL_BREAK);

    /**
     * The {@code minecraft:block.wool.fall} sound event.
     */
    public static final SoundEventDefinition BLOCK_WOOL_FALL = of(SoundEventKeys.BLOCK_WOOL_FALL);

    /**
     * The {@code minecraft:block.wool.hit} sound event.
     */
    public static final SoundEventDefinition BLOCK_WOOL_HIT = of(SoundEventKeys.BLOCK_WOOL_HIT);

    /**
     * The {@code minecraft:block.wool.place} sound event.
     */
    public static final SoundEventDefinition BLOCK_WOOL_PLACE = of(SoundEventKeys.BLOCK_WOOL_PLACE);

    /**
     * The {@code minecraft:block.wool.step} sound event.
     */
    public static final SoundEventDefinition BLOCK_WOOL_STEP = of(SoundEventKeys.BLOCK_WOOL_STEP);

    /**
     * The {@code minecraft:enchant.thorns.hit} sound event.
     */
    public static final SoundEventDefinition ENCHANT_THORNS_HIT = of(SoundEventKeys.ENCHANT_THORNS_HIT);

    /**
     * The {@code minecraft:entity.allay.ambient_with_item} sound event.
     */
    public static final SoundEventDefinition ENTITY_ALLAY_AMBIENT_WITH_ITEM = of(SoundEventKeys.ENTITY_ALLAY_AMBIENT_WITH_ITEM);

    /**
     * The {@code minecraft:entity.allay.ambient_without_item} sound event.
     */
    public static final SoundEventDefinition ENTITY_ALLAY_AMBIENT_WITHOUT_ITEM = of(SoundEventKeys.ENTITY_ALLAY_AMBIENT_WITHOUT_ITEM);

    /**
     * The {@code minecraft:entity.allay.death} sound event.
     */
    public static final SoundEventDefinition ENTITY_ALLAY_DEATH = of(SoundEventKeys.ENTITY_ALLAY_DEATH);

    /**
     * The {@code minecraft:entity.allay.hurt} sound event.
     */
    public static final SoundEventDefinition ENTITY_ALLAY_HURT = of(SoundEventKeys.ENTITY_ALLAY_HURT);

    /**
     * The {@code minecraft:entity.allay.item_given} sound event.
     */
    public static final SoundEventDefinition ENTITY_ALLAY_ITEM_GIVEN = of(SoundEventKeys.ENTITY_ALLAY_ITEM_GIVEN);

    /**
     * The {@code minecraft:entity.allay.item_taken} sound event.
     */
    public static final SoundEventDefinition ENTITY_ALLAY_ITEM_TAKEN = of(SoundEventKeys.ENTITY_ALLAY_ITEM_TAKEN);

    /**
     * The {@code minecraft:entity.allay.item_thrown} sound event.
     */
    public static final SoundEventDefinition ENTITY_ALLAY_ITEM_THROWN = of(SoundEventKeys.ENTITY_ALLAY_ITEM_THROWN);

    /**
     * The {@code minecraft:entity.armadillo.ambient} sound event.
     */
    public static final SoundEventDefinition ENTITY_ARMADILLO_AMBIENT = of(SoundEventKeys.ENTITY_ARMADILLO_AMBIENT);

    /**
     * The {@code minecraft:entity.armadillo.brush} sound event.
     */
    public static final SoundEventDefinition ENTITY_ARMADILLO_BRUSH = of(SoundEventKeys.ENTITY_ARMADILLO_BRUSH);

    /**
     * The {@code minecraft:entity.armadillo.death} sound event.
     */
    public static final SoundEventDefinition ENTITY_ARMADILLO_DEATH = of(SoundEventKeys.ENTITY_ARMADILLO_DEATH);

    /**
     * The {@code minecraft:entity.armadillo.eat} sound event.
     */
    public static final SoundEventDefinition ENTITY_ARMADILLO_EAT = of(SoundEventKeys.ENTITY_ARMADILLO_EAT);

    /**
     * The {@code minecraft:entity.armadillo.hurt} sound event.
     */
    public static final SoundEventDefinition ENTITY_ARMADILLO_HURT = of(SoundEventKeys.ENTITY_ARMADILLO_HURT);

    /**
     * The {@code minecraft:entity.armadillo.hurt_reduced} sound event.
     */
    public static final SoundEventDefinition ENTITY_ARMADILLO_HURT_REDUCED = of(SoundEventKeys.ENTITY_ARMADILLO_HURT_REDUCED);

    /**
     * The {@code minecraft:entity.armadillo.land} sound event.
     */
    public static final SoundEventDefinition ENTITY_ARMADILLO_LAND = of(SoundEventKeys.ENTITY_ARMADILLO_LAND);

    /**
     * The {@code minecraft:entity.armadillo.peek} sound event.
     */
    public static final SoundEventDefinition ENTITY_ARMADILLO_PEEK = of(SoundEventKeys.ENTITY_ARMADILLO_PEEK);

    /**
     * The {@code minecraft:entity.armadillo.roll} sound event.
     */
    public static final SoundEventDefinition ENTITY_ARMADILLO_ROLL = of(SoundEventKeys.ENTITY_ARMADILLO_ROLL);

    /**
     * The {@code minecraft:entity.armadillo.scute_drop} sound event.
     */
    public static final SoundEventDefinition ENTITY_ARMADILLO_SCUTE_DROP = of(SoundEventKeys.ENTITY_ARMADILLO_SCUTE_DROP);

    /**
     * The {@code minecraft:entity.armadillo.step} sound event.
     */
    public static final SoundEventDefinition ENTITY_ARMADILLO_STEP = of(SoundEventKeys.ENTITY_ARMADILLO_STEP);

    /**
     * The {@code minecraft:entity.armadillo.unroll_finish} sound event.
     */
    public static final SoundEventDefinition ENTITY_ARMADILLO_UNROLL_FINISH = of(SoundEventKeys.ENTITY_ARMADILLO_UNROLL_FINISH);

    /**
     * The {@code minecraft:entity.armadillo.unroll_start} sound event.
     */
    public static final SoundEventDefinition ENTITY_ARMADILLO_UNROLL_START = of(SoundEventKeys.ENTITY_ARMADILLO_UNROLL_START);

    /**
     * The {@code minecraft:entity.armor_stand.break} sound event.
     */
    public static final SoundEventDefinition ENTITY_ARMOR_STAND_BREAK = of(SoundEventKeys.ENTITY_ARMOR_STAND_BREAK);

    /**
     * The {@code minecraft:entity.armor_stand.fall} sound event.
     */
    public static final SoundEventDefinition ENTITY_ARMOR_STAND_FALL = of(SoundEventKeys.ENTITY_ARMOR_STAND_FALL);

    /**
     * The {@code minecraft:entity.armor_stand.hit} sound event.
     */
    public static final SoundEventDefinition ENTITY_ARMOR_STAND_HIT = of(SoundEventKeys.ENTITY_ARMOR_STAND_HIT);

    /**
     * The {@code minecraft:entity.armor_stand.place} sound event.
     */
    public static final SoundEventDefinition ENTITY_ARMOR_STAND_PLACE = of(SoundEventKeys.ENTITY_ARMOR_STAND_PLACE);

    /**
     * The {@code minecraft:entity.arrow.hit} sound event.
     */
    public static final SoundEventDefinition ENTITY_ARROW_HIT = of(SoundEventKeys.ENTITY_ARROW_HIT);

    /**
     * The {@code minecraft:entity.arrow.hit_player} sound event.
     */
    public static final SoundEventDefinition ENTITY_ARROW_HIT_PLAYER = of(SoundEventKeys.ENTITY_ARROW_HIT_PLAYER);

    /**
     * The {@code minecraft:entity.arrow.shoot} sound event.
     */
    public static final SoundEventDefinition ENTITY_ARROW_SHOOT = of(SoundEventKeys.ENTITY_ARROW_SHOOT);

    /**
     * The {@code minecraft:entity.axolotl.attack} sound event.
     */
    public static final SoundEventDefinition ENTITY_AXOLOTL_ATTACK = of(SoundEventKeys.ENTITY_AXOLOTL_ATTACK);

    /**
     * The {@code minecraft:entity.axolotl.death} sound event.
     */
    public static final SoundEventDefinition ENTITY_AXOLOTL_DEATH = of(SoundEventKeys.ENTITY_AXOLOTL_DEATH);

    /**
     * The {@code minecraft:entity.axolotl.hurt} sound event.
     */
    public static final SoundEventDefinition ENTITY_AXOLOTL_HURT = of(SoundEventKeys.ENTITY_AXOLOTL_HURT);

    /**
     * The {@code minecraft:entity.axolotl.idle_air} sound event.
     */
    public static final SoundEventDefinition ENTITY_AXOLOTL_IDLE_AIR = of(SoundEventKeys.ENTITY_AXOLOTL_IDLE_AIR);

    /**
     * The {@code minecraft:entity.axolotl.idle_water} sound event.
     */
    public static final SoundEventDefinition ENTITY_AXOLOTL_IDLE_WATER = of(SoundEventKeys.ENTITY_AXOLOTL_IDLE_WATER);

    /**
     * The {@code minecraft:entity.axolotl.splash} sound event.
     */
    public static final SoundEventDefinition ENTITY_AXOLOTL_SPLASH = of(SoundEventKeys.ENTITY_AXOLOTL_SPLASH);

    /**
     * The {@code minecraft:entity.axolotl.swim} sound event.
     */
    public static final SoundEventDefinition ENTITY_AXOLOTL_SWIM = of(SoundEventKeys.ENTITY_AXOLOTL_SWIM);

    /**
     * The {@code minecraft:entity.baby_cat.ambient} sound event.
     */
    public static final SoundEventDefinition ENTITY_BABY_CAT_AMBIENT = of(SoundEventKeys.ENTITY_BABY_CAT_AMBIENT);

    /**
     * The {@code minecraft:entity.baby_cat.beg_for_food} sound event.
     */
    public static final SoundEventDefinition ENTITY_BABY_CAT_BEG_FOR_FOOD = of(SoundEventKeys.ENTITY_BABY_CAT_BEG_FOR_FOOD);

    /**
     * The {@code minecraft:entity.baby_cat.death} sound event.
     */
    public static final SoundEventDefinition ENTITY_BABY_CAT_DEATH = of(SoundEventKeys.ENTITY_BABY_CAT_DEATH);

    /**
     * The {@code minecraft:entity.baby_cat.eat} sound event.
     */
    public static final SoundEventDefinition ENTITY_BABY_CAT_EAT = of(SoundEventKeys.ENTITY_BABY_CAT_EAT);

    /**
     * The {@code minecraft:entity.baby_cat.hiss} sound event.
     */
    public static final SoundEventDefinition ENTITY_BABY_CAT_HISS = of(SoundEventKeys.ENTITY_BABY_CAT_HISS);

    /**
     * The {@code minecraft:entity.baby_cat.hurt} sound event.
     */
    public static final SoundEventDefinition ENTITY_BABY_CAT_HURT = of(SoundEventKeys.ENTITY_BABY_CAT_HURT);

    /**
     * The {@code minecraft:entity.baby_cat.purr} sound event.
     */
    public static final SoundEventDefinition ENTITY_BABY_CAT_PURR = of(SoundEventKeys.ENTITY_BABY_CAT_PURR);

    /**
     * The {@code minecraft:entity.baby_cat.purreow} sound event.
     */
    public static final SoundEventDefinition ENTITY_BABY_CAT_PURREOW = of(SoundEventKeys.ENTITY_BABY_CAT_PURREOW);

    /**
     * The {@code minecraft:entity.baby_cat.stray_ambient} sound event.
     */
    public static final SoundEventDefinition ENTITY_BABY_CAT_STRAY_AMBIENT = of(SoundEventKeys.ENTITY_BABY_CAT_STRAY_AMBIENT);

    /**
     * The {@code minecraft:entity.baby_chicken.ambient} sound event.
     */
    public static final SoundEventDefinition ENTITY_BABY_CHICKEN_AMBIENT = of(SoundEventKeys.ENTITY_BABY_CHICKEN_AMBIENT);

    /**
     * The {@code minecraft:entity.baby_chicken.death} sound event.
     */
    public static final SoundEventDefinition ENTITY_BABY_CHICKEN_DEATH = of(SoundEventKeys.ENTITY_BABY_CHICKEN_DEATH);

    /**
     * The {@code minecraft:entity.baby_chicken.hurt} sound event.
     */
    public static final SoundEventDefinition ENTITY_BABY_CHICKEN_HURT = of(SoundEventKeys.ENTITY_BABY_CHICKEN_HURT);

    /**
     * The {@code minecraft:entity.baby_chicken.step} sound event.
     */
    public static final SoundEventDefinition ENTITY_BABY_CHICKEN_STEP = of(SoundEventKeys.ENTITY_BABY_CHICKEN_STEP);

    /**
     * The {@code minecraft:entity.baby_horse.ambient} sound event.
     */
    public static final SoundEventDefinition ENTITY_BABY_HORSE_AMBIENT = of(SoundEventKeys.ENTITY_BABY_HORSE_AMBIENT);

    /**
     * The {@code minecraft:entity.baby_horse.angry} sound event.
     */
    public static final SoundEventDefinition ENTITY_BABY_HORSE_ANGRY = of(SoundEventKeys.ENTITY_BABY_HORSE_ANGRY);

    /**
     * The {@code minecraft:entity.baby_horse.breathe} sound event.
     */
    public static final SoundEventDefinition ENTITY_BABY_HORSE_BREATHE = of(SoundEventKeys.ENTITY_BABY_HORSE_BREATHE);

    /**
     * The {@code minecraft:entity.baby_horse.death} sound event.
     */
    public static final SoundEventDefinition ENTITY_BABY_HORSE_DEATH = of(SoundEventKeys.ENTITY_BABY_HORSE_DEATH);

    /**
     * The {@code minecraft:entity.baby_horse.eat} sound event.
     */
    public static final SoundEventDefinition ENTITY_BABY_HORSE_EAT = of(SoundEventKeys.ENTITY_BABY_HORSE_EAT);

    /**
     * The {@code minecraft:entity.baby_horse.hurt} sound event.
     */
    public static final SoundEventDefinition ENTITY_BABY_HORSE_HURT = of(SoundEventKeys.ENTITY_BABY_HORSE_HURT);

    /**
     * The {@code minecraft:entity.baby_horse.land} sound event.
     */
    public static final SoundEventDefinition ENTITY_BABY_HORSE_LAND = of(SoundEventKeys.ENTITY_BABY_HORSE_LAND);

    /**
     * The {@code minecraft:entity.baby_horse.step} sound event.
     */
    public static final SoundEventDefinition ENTITY_BABY_HORSE_STEP = of(SoundEventKeys.ENTITY_BABY_HORSE_STEP);

    /**
     * The {@code minecraft:entity.baby_nautilus.ambient} sound event.
     */
    public static final SoundEventDefinition ENTITY_BABY_NAUTILUS_AMBIENT = of(SoundEventKeys.ENTITY_BABY_NAUTILUS_AMBIENT);

    /**
     * The {@code minecraft:entity.baby_nautilus.ambient_land} sound event.
     */
    public static final SoundEventDefinition ENTITY_BABY_NAUTILUS_AMBIENT_LAND = of(SoundEventKeys.ENTITY_BABY_NAUTILUS_AMBIENT_LAND);

    /**
     * The {@code minecraft:entity.baby_nautilus.death} sound event.
     */
    public static final SoundEventDefinition ENTITY_BABY_NAUTILUS_DEATH = of(SoundEventKeys.ENTITY_BABY_NAUTILUS_DEATH);

    /**
     * The {@code minecraft:entity.baby_nautilus.death_land} sound event.
     */
    public static final SoundEventDefinition ENTITY_BABY_NAUTILUS_DEATH_LAND = of(SoundEventKeys.ENTITY_BABY_NAUTILUS_DEATH_LAND);

    /**
     * The {@code minecraft:entity.baby_nautilus.eat} sound event.
     */
    public static final SoundEventDefinition ENTITY_BABY_NAUTILUS_EAT = of(SoundEventKeys.ENTITY_BABY_NAUTILUS_EAT);

    /**
     * The {@code minecraft:entity.baby_nautilus.hurt} sound event.
     */
    public static final SoundEventDefinition ENTITY_BABY_NAUTILUS_HURT = of(SoundEventKeys.ENTITY_BABY_NAUTILUS_HURT);

    /**
     * The {@code minecraft:entity.baby_nautilus.hurt_land} sound event.
     */
    public static final SoundEventDefinition ENTITY_BABY_NAUTILUS_HURT_LAND = of(SoundEventKeys.ENTITY_BABY_NAUTILUS_HURT_LAND);

    /**
     * The {@code minecraft:entity.baby_nautilus.swim} sound event.
     */
    public static final SoundEventDefinition ENTITY_BABY_NAUTILUS_SWIM = of(SoundEventKeys.ENTITY_BABY_NAUTILUS_SWIM);

    /**
     * The {@code minecraft:entity.baby_pig.ambient} sound event.
     */
    public static final SoundEventDefinition ENTITY_BABY_PIG_AMBIENT = of(SoundEventKeys.ENTITY_BABY_PIG_AMBIENT);

    /**
     * The {@code minecraft:entity.baby_pig.death} sound event.
     */
    public static final SoundEventDefinition ENTITY_BABY_PIG_DEATH = of(SoundEventKeys.ENTITY_BABY_PIG_DEATH);

    /**
     * The {@code minecraft:entity.baby_pig.eat} sound event.
     */
    public static final SoundEventDefinition ENTITY_BABY_PIG_EAT = of(SoundEventKeys.ENTITY_BABY_PIG_EAT);

    /**
     * The {@code minecraft:entity.baby_pig.hurt} sound event.
     */
    public static final SoundEventDefinition ENTITY_BABY_PIG_HURT = of(SoundEventKeys.ENTITY_BABY_PIG_HURT);

    /**
     * The {@code minecraft:entity.baby_pig.step} sound event.
     */
    public static final SoundEventDefinition ENTITY_BABY_PIG_STEP = of(SoundEventKeys.ENTITY_BABY_PIG_STEP);

    /**
     * The {@code minecraft:entity.baby_wolf.ambient} sound event.
     */
    public static final SoundEventDefinition ENTITY_BABY_WOLF_AMBIENT = of(SoundEventKeys.ENTITY_BABY_WOLF_AMBIENT);

    /**
     * The {@code minecraft:entity.baby_wolf.death} sound event.
     */
    public static final SoundEventDefinition ENTITY_BABY_WOLF_DEATH = of(SoundEventKeys.ENTITY_BABY_WOLF_DEATH);

    /**
     * The {@code minecraft:entity.baby_wolf.growl} sound event.
     */
    public static final SoundEventDefinition ENTITY_BABY_WOLF_GROWL = of(SoundEventKeys.ENTITY_BABY_WOLF_GROWL);

    /**
     * The {@code minecraft:entity.baby_wolf.hurt} sound event.
     */
    public static final SoundEventDefinition ENTITY_BABY_WOLF_HURT = of(SoundEventKeys.ENTITY_BABY_WOLF_HURT);

    /**
     * The {@code minecraft:entity.baby_wolf.pant} sound event.
     */
    public static final SoundEventDefinition ENTITY_BABY_WOLF_PANT = of(SoundEventKeys.ENTITY_BABY_WOLF_PANT);

    /**
     * The {@code minecraft:entity.baby_wolf.step} sound event.
     */
    public static final SoundEventDefinition ENTITY_BABY_WOLF_STEP = of(SoundEventKeys.ENTITY_BABY_WOLF_STEP);

    /**
     * The {@code minecraft:entity.baby_wolf.whine} sound event.
     */
    public static final SoundEventDefinition ENTITY_BABY_WOLF_WHINE = of(SoundEventKeys.ENTITY_BABY_WOLF_WHINE);

    /**
     * The {@code minecraft:entity.bat.ambient} sound event.
     */
    public static final SoundEventDefinition ENTITY_BAT_AMBIENT = of(SoundEventKeys.ENTITY_BAT_AMBIENT);

    /**
     * The {@code minecraft:entity.bat.death} sound event.
     */
    public static final SoundEventDefinition ENTITY_BAT_DEATH = of(SoundEventKeys.ENTITY_BAT_DEATH);

    /**
     * The {@code minecraft:entity.bat.hurt} sound event.
     */
    public static final SoundEventDefinition ENTITY_BAT_HURT = of(SoundEventKeys.ENTITY_BAT_HURT);

    /**
     * The {@code minecraft:entity.bat.loop} sound event.
     */
    public static final SoundEventDefinition ENTITY_BAT_LOOP = of(SoundEventKeys.ENTITY_BAT_LOOP);

    /**
     * The {@code minecraft:entity.bat.takeoff} sound event.
     */
    public static final SoundEventDefinition ENTITY_BAT_TAKEOFF = of(SoundEventKeys.ENTITY_BAT_TAKEOFF);

    /**
     * The {@code minecraft:entity.bee.death} sound event.
     */
    public static final SoundEventDefinition ENTITY_BEE_DEATH = of(SoundEventKeys.ENTITY_BEE_DEATH);

    /**
     * The {@code minecraft:entity.bee.hurt} sound event.
     */
    public static final SoundEventDefinition ENTITY_BEE_HURT = of(SoundEventKeys.ENTITY_BEE_HURT);

    /**
     * The {@code minecraft:entity.bee.loop} sound event.
     */
    public static final SoundEventDefinition ENTITY_BEE_LOOP = of(SoundEventKeys.ENTITY_BEE_LOOP);

    /**
     * The {@code minecraft:entity.bee.loop_aggressive} sound event.
     */
    public static final SoundEventDefinition ENTITY_BEE_LOOP_AGGRESSIVE = of(SoundEventKeys.ENTITY_BEE_LOOP_AGGRESSIVE);

    /**
     * The {@code minecraft:entity.bee.pollinate} sound event.
     */
    public static final SoundEventDefinition ENTITY_BEE_POLLINATE = of(SoundEventKeys.ENTITY_BEE_POLLINATE);

    /**
     * The {@code minecraft:entity.bee.sting} sound event.
     */
    public static final SoundEventDefinition ENTITY_BEE_STING = of(SoundEventKeys.ENTITY_BEE_STING);

    /**
     * The {@code minecraft:entity.blaze.ambient} sound event.
     */
    public static final SoundEventDefinition ENTITY_BLAZE_AMBIENT = of(SoundEventKeys.ENTITY_BLAZE_AMBIENT);

    /**
     * The {@code minecraft:entity.blaze.burn} sound event.
     */
    public static final SoundEventDefinition ENTITY_BLAZE_BURN = of(SoundEventKeys.ENTITY_BLAZE_BURN);

    /**
     * The {@code minecraft:entity.blaze.death} sound event.
     */
    public static final SoundEventDefinition ENTITY_BLAZE_DEATH = of(SoundEventKeys.ENTITY_BLAZE_DEATH);

    /**
     * The {@code minecraft:entity.blaze.hurt} sound event.
     */
    public static final SoundEventDefinition ENTITY_BLAZE_HURT = of(SoundEventKeys.ENTITY_BLAZE_HURT);

    /**
     * The {@code minecraft:entity.blaze.shoot} sound event.
     */
    public static final SoundEventDefinition ENTITY_BLAZE_SHOOT = of(SoundEventKeys.ENTITY_BLAZE_SHOOT);

    /**
     * The {@code minecraft:entity.boat.paddle_land} sound event.
     */
    public static final SoundEventDefinition ENTITY_BOAT_PADDLE_LAND = of(SoundEventKeys.ENTITY_BOAT_PADDLE_LAND);

    /**
     * The {@code minecraft:entity.boat.paddle_water} sound event.
     */
    public static final SoundEventDefinition ENTITY_BOAT_PADDLE_WATER = of(SoundEventKeys.ENTITY_BOAT_PADDLE_WATER);

    /**
     * The {@code minecraft:entity.bogged.ambient} sound event.
     */
    public static final SoundEventDefinition ENTITY_BOGGED_AMBIENT = of(SoundEventKeys.ENTITY_BOGGED_AMBIENT);

    /**
     * The {@code minecraft:entity.bogged.death} sound event.
     */
    public static final SoundEventDefinition ENTITY_BOGGED_DEATH = of(SoundEventKeys.ENTITY_BOGGED_DEATH);

    /**
     * The {@code minecraft:entity.bogged.hurt} sound event.
     */
    public static final SoundEventDefinition ENTITY_BOGGED_HURT = of(SoundEventKeys.ENTITY_BOGGED_HURT);

    /**
     * The {@code minecraft:entity.bogged.shear} sound event.
     */
    public static final SoundEventDefinition ENTITY_BOGGED_SHEAR = of(SoundEventKeys.ENTITY_BOGGED_SHEAR);

    /**
     * The {@code minecraft:entity.bogged.step} sound event.
     */
    public static final SoundEventDefinition ENTITY_BOGGED_STEP = of(SoundEventKeys.ENTITY_BOGGED_STEP);

    /**
     * The {@code minecraft:entity.breeze.charge} sound event.
     */
    public static final SoundEventDefinition ENTITY_BREEZE_CHARGE = of(SoundEventKeys.ENTITY_BREEZE_CHARGE);

    /**
     * The {@code minecraft:entity.breeze.death} sound event.
     */
    public static final SoundEventDefinition ENTITY_BREEZE_DEATH = of(SoundEventKeys.ENTITY_BREEZE_DEATH);

    /**
     * The {@code minecraft:entity.breeze.deflect} sound event.
     */
    public static final SoundEventDefinition ENTITY_BREEZE_DEFLECT = of(SoundEventKeys.ENTITY_BREEZE_DEFLECT);

    /**
     * The {@code minecraft:entity.breeze.hurt} sound event.
     */
    public static final SoundEventDefinition ENTITY_BREEZE_HURT = of(SoundEventKeys.ENTITY_BREEZE_HURT);

    /**
     * The {@code minecraft:entity.breeze.idle_air} sound event.
     */
    public static final SoundEventDefinition ENTITY_BREEZE_IDLE_AIR = of(SoundEventKeys.ENTITY_BREEZE_IDLE_AIR);

    /**
     * The {@code minecraft:entity.breeze.idle_ground} sound event.
     */
    public static final SoundEventDefinition ENTITY_BREEZE_IDLE_GROUND = of(SoundEventKeys.ENTITY_BREEZE_IDLE_GROUND);

    /**
     * The {@code minecraft:entity.breeze.inhale} sound event.
     */
    public static final SoundEventDefinition ENTITY_BREEZE_INHALE = of(SoundEventKeys.ENTITY_BREEZE_INHALE);

    /**
     * The {@code minecraft:entity.breeze.jump} sound event.
     */
    public static final SoundEventDefinition ENTITY_BREEZE_JUMP = of(SoundEventKeys.ENTITY_BREEZE_JUMP);

    /**
     * The {@code minecraft:entity.breeze.land} sound event.
     */
    public static final SoundEventDefinition ENTITY_BREEZE_LAND = of(SoundEventKeys.ENTITY_BREEZE_LAND);

    /**
     * The {@code minecraft:entity.breeze.shoot} sound event.
     */
    public static final SoundEventDefinition ENTITY_BREEZE_SHOOT = of(SoundEventKeys.ENTITY_BREEZE_SHOOT);

    /**
     * The {@code minecraft:entity.breeze.slide} sound event.
     */
    public static final SoundEventDefinition ENTITY_BREEZE_SLIDE = of(SoundEventKeys.ENTITY_BREEZE_SLIDE);

    /**
     * The {@code minecraft:entity.breeze.whirl} sound event.
     */
    public static final SoundEventDefinition ENTITY_BREEZE_WHIRL = of(SoundEventKeys.ENTITY_BREEZE_WHIRL);

    /**
     * The {@code minecraft:entity.breeze.wind_burst} sound event.
     */
    public static final SoundEventDefinition ENTITY_BREEZE_WIND_BURST = of(SoundEventKeys.ENTITY_BREEZE_WIND_BURST);

    /**
     * The {@code minecraft:entity.camel.ambient} sound event.
     */
    public static final SoundEventDefinition ENTITY_CAMEL_AMBIENT = of(SoundEventKeys.ENTITY_CAMEL_AMBIENT);

    /**
     * The {@code minecraft:entity.camel.dash} sound event.
     */
    public static final SoundEventDefinition ENTITY_CAMEL_DASH = of(SoundEventKeys.ENTITY_CAMEL_DASH);

    /**
     * The {@code minecraft:entity.camel.dash_ready} sound event.
     */
    public static final SoundEventDefinition ENTITY_CAMEL_DASH_READY = of(SoundEventKeys.ENTITY_CAMEL_DASH_READY);

    /**
     * The {@code minecraft:entity.camel.death} sound event.
     */
    public static final SoundEventDefinition ENTITY_CAMEL_DEATH = of(SoundEventKeys.ENTITY_CAMEL_DEATH);

    /**
     * The {@code minecraft:entity.camel.eat} sound event.
     */
    public static final SoundEventDefinition ENTITY_CAMEL_EAT = of(SoundEventKeys.ENTITY_CAMEL_EAT);

    /**
     * The {@code minecraft:entity.camel.hurt} sound event.
     */
    public static final SoundEventDefinition ENTITY_CAMEL_HURT = of(SoundEventKeys.ENTITY_CAMEL_HURT);

    /**
     * The {@code minecraft:entity.camel.saddle} sound event.
     */
    public static final SoundEventDefinition ENTITY_CAMEL_SADDLE = of(SoundEventKeys.ENTITY_CAMEL_SADDLE);

    /**
     * The {@code minecraft:entity.camel.sit} sound event.
     */
    public static final SoundEventDefinition ENTITY_CAMEL_SIT = of(SoundEventKeys.ENTITY_CAMEL_SIT);

    /**
     * The {@code minecraft:entity.camel.stand} sound event.
     */
    public static final SoundEventDefinition ENTITY_CAMEL_STAND = of(SoundEventKeys.ENTITY_CAMEL_STAND);

    /**
     * The {@code minecraft:entity.camel.step} sound event.
     */
    public static final SoundEventDefinition ENTITY_CAMEL_STEP = of(SoundEventKeys.ENTITY_CAMEL_STEP);

    /**
     * The {@code minecraft:entity.camel.step_sand} sound event.
     */
    public static final SoundEventDefinition ENTITY_CAMEL_STEP_SAND = of(SoundEventKeys.ENTITY_CAMEL_STEP_SAND);

    /**
     * The {@code minecraft:entity.camel_husk.ambient} sound event.
     */
    public static final SoundEventDefinition ENTITY_CAMEL_HUSK_AMBIENT = of(SoundEventKeys.ENTITY_CAMEL_HUSK_AMBIENT);

    /**
     * The {@code minecraft:entity.camel_husk.dash} sound event.
     */
    public static final SoundEventDefinition ENTITY_CAMEL_HUSK_DASH = of(SoundEventKeys.ENTITY_CAMEL_HUSK_DASH);

    /**
     * The {@code minecraft:entity.camel_husk.dash_ready} sound event.
     */
    public static final SoundEventDefinition ENTITY_CAMEL_HUSK_DASH_READY = of(SoundEventKeys.ENTITY_CAMEL_HUSK_DASH_READY);

    /**
     * The {@code minecraft:entity.camel_husk.death} sound event.
     */
    public static final SoundEventDefinition ENTITY_CAMEL_HUSK_DEATH = of(SoundEventKeys.ENTITY_CAMEL_HUSK_DEATH);

    /**
     * The {@code minecraft:entity.camel_husk.eat} sound event.
     */
    public static final SoundEventDefinition ENTITY_CAMEL_HUSK_EAT = of(SoundEventKeys.ENTITY_CAMEL_HUSK_EAT);

    /**
     * The {@code minecraft:entity.camel_husk.hurt} sound event.
     */
    public static final SoundEventDefinition ENTITY_CAMEL_HUSK_HURT = of(SoundEventKeys.ENTITY_CAMEL_HUSK_HURT);

    /**
     * The {@code minecraft:entity.camel_husk.saddle} sound event.
     */
    public static final SoundEventDefinition ENTITY_CAMEL_HUSK_SADDLE = of(SoundEventKeys.ENTITY_CAMEL_HUSK_SADDLE);

    /**
     * The {@code minecraft:entity.camel_husk.sit} sound event.
     */
    public static final SoundEventDefinition ENTITY_CAMEL_HUSK_SIT = of(SoundEventKeys.ENTITY_CAMEL_HUSK_SIT);

    /**
     * The {@code minecraft:entity.camel_husk.stand} sound event.
     */
    public static final SoundEventDefinition ENTITY_CAMEL_HUSK_STAND = of(SoundEventKeys.ENTITY_CAMEL_HUSK_STAND);

    /**
     * The {@code minecraft:entity.camel_husk.step} sound event.
     */
    public static final SoundEventDefinition ENTITY_CAMEL_HUSK_STEP = of(SoundEventKeys.ENTITY_CAMEL_HUSK_STEP);

    /**
     * The {@code minecraft:entity.camel_husk.step_sand} sound event.
     */
    public static final SoundEventDefinition ENTITY_CAMEL_HUSK_STEP_SAND = of(SoundEventKeys.ENTITY_CAMEL_HUSK_STEP_SAND);

    /**
     * The {@code minecraft:entity.cat.ambient} sound event.
     */
    public static final SoundEventDefinition ENTITY_CAT_AMBIENT = of(SoundEventKeys.ENTITY_CAT_AMBIENT);

    /**
     * The {@code minecraft:entity.cat.beg_for_food} sound event.
     */
    public static final SoundEventDefinition ENTITY_CAT_BEG_FOR_FOOD = of(SoundEventKeys.ENTITY_CAT_BEG_FOR_FOOD);

    /**
     * The {@code minecraft:entity.cat.death} sound event.
     */
    public static final SoundEventDefinition ENTITY_CAT_DEATH = of(SoundEventKeys.ENTITY_CAT_DEATH);

    /**
     * The {@code minecraft:entity.cat.eat} sound event.
     */
    public static final SoundEventDefinition ENTITY_CAT_EAT = of(SoundEventKeys.ENTITY_CAT_EAT);

    /**
     * The {@code minecraft:entity.cat.hiss} sound event.
     */
    public static final SoundEventDefinition ENTITY_CAT_HISS = of(SoundEventKeys.ENTITY_CAT_HISS);

    /**
     * The {@code minecraft:entity.cat.hurt} sound event.
     */
    public static final SoundEventDefinition ENTITY_CAT_HURT = of(SoundEventKeys.ENTITY_CAT_HURT);

    /**
     * The {@code minecraft:entity.cat.purr} sound event.
     */
    public static final SoundEventDefinition ENTITY_CAT_PURR = of(SoundEventKeys.ENTITY_CAT_PURR);

    /**
     * The {@code minecraft:entity.cat.purreow} sound event.
     */
    public static final SoundEventDefinition ENTITY_CAT_PURREOW = of(SoundEventKeys.ENTITY_CAT_PURREOW);

    /**
     * The {@code minecraft:entity.cat.stray_ambient} sound event.
     */
    public static final SoundEventDefinition ENTITY_CAT_STRAY_AMBIENT = of(SoundEventKeys.ENTITY_CAT_STRAY_AMBIENT);

    /**
     * The {@code minecraft:entity.cat_royal.ambient} sound event.
     */
    public static final SoundEventDefinition ENTITY_CAT_ROYAL_AMBIENT = of(SoundEventKeys.ENTITY_CAT_ROYAL_AMBIENT);

    /**
     * The {@code minecraft:entity.cat_royal.beg_for_food} sound event.
     */
    public static final SoundEventDefinition ENTITY_CAT_ROYAL_BEG_FOR_FOOD = of(SoundEventKeys.ENTITY_CAT_ROYAL_BEG_FOR_FOOD);

    /**
     * The {@code minecraft:entity.cat_royal.death} sound event.
     */
    public static final SoundEventDefinition ENTITY_CAT_ROYAL_DEATH = of(SoundEventKeys.ENTITY_CAT_ROYAL_DEATH);

    /**
     * The {@code minecraft:entity.cat_royal.eat} sound event.
     */
    public static final SoundEventDefinition ENTITY_CAT_ROYAL_EAT = of(SoundEventKeys.ENTITY_CAT_ROYAL_EAT);

    /**
     * The {@code minecraft:entity.cat_royal.hiss} sound event.
     */
    public static final SoundEventDefinition ENTITY_CAT_ROYAL_HISS = of(SoundEventKeys.ENTITY_CAT_ROYAL_HISS);

    /**
     * The {@code minecraft:entity.cat_royal.hurt} sound event.
     */
    public static final SoundEventDefinition ENTITY_CAT_ROYAL_HURT = of(SoundEventKeys.ENTITY_CAT_ROYAL_HURT);

    /**
     * The {@code minecraft:entity.cat_royal.purr} sound event.
     */
    public static final SoundEventDefinition ENTITY_CAT_ROYAL_PURR = of(SoundEventKeys.ENTITY_CAT_ROYAL_PURR);

    /**
     * The {@code minecraft:entity.cat_royal.purreow} sound event.
     */
    public static final SoundEventDefinition ENTITY_CAT_ROYAL_PURREOW = of(SoundEventKeys.ENTITY_CAT_ROYAL_PURREOW);

    /**
     * The {@code minecraft:entity.cat_royal.stray_ambient} sound event.
     */
    public static final SoundEventDefinition ENTITY_CAT_ROYAL_STRAY_AMBIENT = of(SoundEventKeys.ENTITY_CAT_ROYAL_STRAY_AMBIENT);

    /**
     * The {@code minecraft:entity.chicken.ambient} sound event.
     */
    public static final SoundEventDefinition ENTITY_CHICKEN_AMBIENT = of(SoundEventKeys.ENTITY_CHICKEN_AMBIENT);

    /**
     * The {@code minecraft:entity.chicken.death} sound event.
     */
    public static final SoundEventDefinition ENTITY_CHICKEN_DEATH = of(SoundEventKeys.ENTITY_CHICKEN_DEATH);

    /**
     * The {@code minecraft:entity.chicken.egg} sound event.
     */
    public static final SoundEventDefinition ENTITY_CHICKEN_EGG = of(SoundEventKeys.ENTITY_CHICKEN_EGG);

    /**
     * The {@code minecraft:entity.chicken.hurt} sound event.
     */
    public static final SoundEventDefinition ENTITY_CHICKEN_HURT = of(SoundEventKeys.ENTITY_CHICKEN_HURT);

    /**
     * The {@code minecraft:entity.chicken.step} sound event.
     */
    public static final SoundEventDefinition ENTITY_CHICKEN_STEP = of(SoundEventKeys.ENTITY_CHICKEN_STEP);

    /**
     * The {@code minecraft:entity.chicken_picky.ambient} sound event.
     */
    public static final SoundEventDefinition ENTITY_CHICKEN_PICKY_AMBIENT = of(SoundEventKeys.ENTITY_CHICKEN_PICKY_AMBIENT);

    /**
     * The {@code minecraft:entity.chicken_picky.death} sound event.
     */
    public static final SoundEventDefinition ENTITY_CHICKEN_PICKY_DEATH = of(SoundEventKeys.ENTITY_CHICKEN_PICKY_DEATH);

    /**
     * The {@code minecraft:entity.chicken_picky.hurt} sound event.
     */
    public static final SoundEventDefinition ENTITY_CHICKEN_PICKY_HURT = of(SoundEventKeys.ENTITY_CHICKEN_PICKY_HURT);

    /**
     * The {@code minecraft:entity.chicken_picky.step} sound event.
     */
    public static final SoundEventDefinition ENTITY_CHICKEN_PICKY_STEP = of(SoundEventKeys.ENTITY_CHICKEN_PICKY_STEP);

    /**
     * The {@code minecraft:entity.cod.ambient} sound event.
     */
    public static final SoundEventDefinition ENTITY_COD_AMBIENT = of(SoundEventKeys.ENTITY_COD_AMBIENT);

    /**
     * The {@code minecraft:entity.cod.death} sound event.
     */
    public static final SoundEventDefinition ENTITY_COD_DEATH = of(SoundEventKeys.ENTITY_COD_DEATH);

    /**
     * The {@code minecraft:entity.cod.flop} sound event.
     */
    public static final SoundEventDefinition ENTITY_COD_FLOP = of(SoundEventKeys.ENTITY_COD_FLOP);

    /**
     * The {@code minecraft:entity.cod.hurt} sound event.
     */
    public static final SoundEventDefinition ENTITY_COD_HURT = of(SoundEventKeys.ENTITY_COD_HURT);

    /**
     * The {@code minecraft:entity.copper_golem.death} sound event.
     */
    public static final SoundEventDefinition ENTITY_COPPER_GOLEM_DEATH = of(SoundEventKeys.ENTITY_COPPER_GOLEM_DEATH);

    /**
     * The {@code minecraft:entity.copper_golem.hurt} sound event.
     */
    public static final SoundEventDefinition ENTITY_COPPER_GOLEM_HURT = of(SoundEventKeys.ENTITY_COPPER_GOLEM_HURT);

    /**
     * The {@code minecraft:entity.copper_golem.item_drop} sound event.
     */
    public static final SoundEventDefinition ENTITY_COPPER_GOLEM_ITEM_DROP = of(SoundEventKeys.ENTITY_COPPER_GOLEM_ITEM_DROP);

    /**
     * The {@code minecraft:entity.copper_golem.item_no_drop} sound event.
     */
    public static final SoundEventDefinition ENTITY_COPPER_GOLEM_ITEM_NO_DROP = of(SoundEventKeys.ENTITY_COPPER_GOLEM_ITEM_NO_DROP);

    /**
     * The {@code minecraft:entity.copper_golem.no_item_get} sound event.
     */
    public static final SoundEventDefinition ENTITY_COPPER_GOLEM_NO_ITEM_GET = of(SoundEventKeys.ENTITY_COPPER_GOLEM_NO_ITEM_GET);

    /**
     * The {@code minecraft:entity.copper_golem.no_item_no_get} sound event.
     */
    public static final SoundEventDefinition ENTITY_COPPER_GOLEM_NO_ITEM_NO_GET = of(SoundEventKeys.ENTITY_COPPER_GOLEM_NO_ITEM_NO_GET);

    /**
     * The {@code minecraft:entity.copper_golem.shear} sound event.
     */
    public static final SoundEventDefinition ENTITY_COPPER_GOLEM_SHEAR = of(SoundEventKeys.ENTITY_COPPER_GOLEM_SHEAR);

    /**
     * The {@code minecraft:entity.copper_golem.spawn} sound event.
     */
    public static final SoundEventDefinition ENTITY_COPPER_GOLEM_SPAWN = of(SoundEventKeys.ENTITY_COPPER_GOLEM_SPAWN);

    /**
     * The {@code minecraft:entity.copper_golem.spin} sound event.
     */
    public static final SoundEventDefinition ENTITY_COPPER_GOLEM_SPIN = of(SoundEventKeys.ENTITY_COPPER_GOLEM_SPIN);

    /**
     * The {@code minecraft:entity.copper_golem.step} sound event.
     */
    public static final SoundEventDefinition ENTITY_COPPER_GOLEM_STEP = of(SoundEventKeys.ENTITY_COPPER_GOLEM_STEP);

    /**
     * The {@code minecraft:entity.copper_golem_become_statue} sound event.
     */
    public static final SoundEventDefinition ENTITY_COPPER_GOLEM_BECOME_STATUE = of(SoundEventKeys.ENTITY_COPPER_GOLEM_BECOME_STATUE);

    /**
     * The {@code minecraft:entity.copper_golem_oxidized.death} sound event.
     */
    public static final SoundEventDefinition ENTITY_COPPER_GOLEM_OXIDIZED_DEATH = of(SoundEventKeys.ENTITY_COPPER_GOLEM_OXIDIZED_DEATH);

    /**
     * The {@code minecraft:entity.copper_golem_oxidized.hurt} sound event.
     */
    public static final SoundEventDefinition ENTITY_COPPER_GOLEM_OXIDIZED_HURT = of(SoundEventKeys.ENTITY_COPPER_GOLEM_OXIDIZED_HURT);

    /**
     * The {@code minecraft:entity.copper_golem_oxidized.spin} sound event.
     */
    public static final SoundEventDefinition ENTITY_COPPER_GOLEM_OXIDIZED_SPIN = of(SoundEventKeys.ENTITY_COPPER_GOLEM_OXIDIZED_SPIN);

    /**
     * The {@code minecraft:entity.copper_golem_oxidized.step} sound event.
     */
    public static final SoundEventDefinition ENTITY_COPPER_GOLEM_OXIDIZED_STEP = of(SoundEventKeys.ENTITY_COPPER_GOLEM_OXIDIZED_STEP);

    /**
     * The {@code minecraft:entity.copper_golem_weathered.death} sound event.
     */
    public static final SoundEventDefinition ENTITY_COPPER_GOLEM_WEATHERED_DEATH = of(SoundEventKeys.ENTITY_COPPER_GOLEM_WEATHERED_DEATH);

    /**
     * The {@code minecraft:entity.copper_golem_weathered.hurt} sound event.
     */
    public static final SoundEventDefinition ENTITY_COPPER_GOLEM_WEATHERED_HURT = of(SoundEventKeys.ENTITY_COPPER_GOLEM_WEATHERED_HURT);

    /**
     * The {@code minecraft:entity.copper_golem_weathered.spin} sound event.
     */
    public static final SoundEventDefinition ENTITY_COPPER_GOLEM_WEATHERED_SPIN = of(SoundEventKeys.ENTITY_COPPER_GOLEM_WEATHERED_SPIN);

    /**
     * The {@code minecraft:entity.copper_golem_weathered.step} sound event.
     */
    public static final SoundEventDefinition ENTITY_COPPER_GOLEM_WEATHERED_STEP = of(SoundEventKeys.ENTITY_COPPER_GOLEM_WEATHERED_STEP);

    /**
     * The {@code minecraft:entity.cow.ambient} sound event.
     */
    public static final SoundEventDefinition ENTITY_COW_AMBIENT = of(SoundEventKeys.ENTITY_COW_AMBIENT);

    /**
     * The {@code minecraft:entity.cow.death} sound event.
     */
    public static final SoundEventDefinition ENTITY_COW_DEATH = of(SoundEventKeys.ENTITY_COW_DEATH);

    /**
     * The {@code minecraft:entity.cow.hurt} sound event.
     */
    public static final SoundEventDefinition ENTITY_COW_HURT = of(SoundEventKeys.ENTITY_COW_HURT);

    /**
     * The {@code minecraft:entity.cow.milk} sound event.
     */
    public static final SoundEventDefinition ENTITY_COW_MILK = of(SoundEventKeys.ENTITY_COW_MILK);

    /**
     * The {@code minecraft:entity.cow.step} sound event.
     */
    public static final SoundEventDefinition ENTITY_COW_STEP = of(SoundEventKeys.ENTITY_COW_STEP);

    /**
     * The {@code minecraft:entity.cow_moody.ambient} sound event.
     */
    public static final SoundEventDefinition ENTITY_COW_MOODY_AMBIENT = of(SoundEventKeys.ENTITY_COW_MOODY_AMBIENT);

    /**
     * The {@code minecraft:entity.cow_moody.death} sound event.
     */
    public static final SoundEventDefinition ENTITY_COW_MOODY_DEATH = of(SoundEventKeys.ENTITY_COW_MOODY_DEATH);

    /**
     * The {@code minecraft:entity.cow_moody.hurt} sound event.
     */
    public static final SoundEventDefinition ENTITY_COW_MOODY_HURT = of(SoundEventKeys.ENTITY_COW_MOODY_HURT);

    /**
     * The {@code minecraft:entity.cow_moody.step} sound event.
     */
    public static final SoundEventDefinition ENTITY_COW_MOODY_STEP = of(SoundEventKeys.ENTITY_COW_MOODY_STEP);

    /**
     * The {@code minecraft:entity.creaking.activate} sound event.
     */
    public static final SoundEventDefinition ENTITY_CREAKING_ACTIVATE = of(SoundEventKeys.ENTITY_CREAKING_ACTIVATE);

    /**
     * The {@code minecraft:entity.creaking.ambient} sound event.
     */
    public static final SoundEventDefinition ENTITY_CREAKING_AMBIENT = of(SoundEventKeys.ENTITY_CREAKING_AMBIENT);

    /**
     * The {@code minecraft:entity.creaking.attack} sound event.
     */
    public static final SoundEventDefinition ENTITY_CREAKING_ATTACK = of(SoundEventKeys.ENTITY_CREAKING_ATTACK);

    /**
     * The {@code minecraft:entity.creaking.deactivate} sound event.
     */
    public static final SoundEventDefinition ENTITY_CREAKING_DEACTIVATE = of(SoundEventKeys.ENTITY_CREAKING_DEACTIVATE);

    /**
     * The {@code minecraft:entity.creaking.death} sound event.
     */
    public static final SoundEventDefinition ENTITY_CREAKING_DEATH = of(SoundEventKeys.ENTITY_CREAKING_DEATH);

    /**
     * The {@code minecraft:entity.creaking.freeze} sound event.
     */
    public static final SoundEventDefinition ENTITY_CREAKING_FREEZE = of(SoundEventKeys.ENTITY_CREAKING_FREEZE);

    /**
     * The {@code minecraft:entity.creaking.spawn} sound event.
     */
    public static final SoundEventDefinition ENTITY_CREAKING_SPAWN = of(SoundEventKeys.ENTITY_CREAKING_SPAWN);

    /**
     * The {@code minecraft:entity.creaking.step} sound event.
     */
    public static final SoundEventDefinition ENTITY_CREAKING_STEP = of(SoundEventKeys.ENTITY_CREAKING_STEP);

    /**
     * The {@code minecraft:entity.creaking.sway} sound event.
     */
    public static final SoundEventDefinition ENTITY_CREAKING_SWAY = of(SoundEventKeys.ENTITY_CREAKING_SWAY);

    /**
     * The {@code minecraft:entity.creaking.twitch} sound event.
     */
    public static final SoundEventDefinition ENTITY_CREAKING_TWITCH = of(SoundEventKeys.ENTITY_CREAKING_TWITCH);

    /**
     * The {@code minecraft:entity.creaking.unfreeze} sound event.
     */
    public static final SoundEventDefinition ENTITY_CREAKING_UNFREEZE = of(SoundEventKeys.ENTITY_CREAKING_UNFREEZE);

    /**
     * The {@code minecraft:entity.creeper.death} sound event.
     */
    public static final SoundEventDefinition ENTITY_CREEPER_DEATH = of(SoundEventKeys.ENTITY_CREEPER_DEATH);

    /**
     * The {@code minecraft:entity.creeper.hurt} sound event.
     */
    public static final SoundEventDefinition ENTITY_CREEPER_HURT = of(SoundEventKeys.ENTITY_CREEPER_HURT);

    /**
     * The {@code minecraft:entity.creeper.primed} sound event.
     */
    public static final SoundEventDefinition ENTITY_CREEPER_PRIMED = of(SoundEventKeys.ENTITY_CREEPER_PRIMED);

    /**
     * The {@code minecraft:entity.cushion.break} sound event.
     */
    public static final SoundEventDefinition ENTITY_CUSHION_BREAK = of(SoundEventKeys.ENTITY_CUSHION_BREAK);

    /**
     * The {@code minecraft:entity.cushion.get_up} sound event.
     */
    public static final SoundEventDefinition ENTITY_CUSHION_GET_UP = of(SoundEventKeys.ENTITY_CUSHION_GET_UP);

    /**
     * The {@code minecraft:entity.cushion.place} sound event.
     */
    public static final SoundEventDefinition ENTITY_CUSHION_PLACE = of(SoundEventKeys.ENTITY_CUSHION_PLACE);

    /**
     * The {@code minecraft:entity.cushion.sit} sound event.
     */
    public static final SoundEventDefinition ENTITY_CUSHION_SIT = of(SoundEventKeys.ENTITY_CUSHION_SIT);

    /**
     * The {@code minecraft:entity.dolphin.ambient} sound event.
     */
    public static final SoundEventDefinition ENTITY_DOLPHIN_AMBIENT = of(SoundEventKeys.ENTITY_DOLPHIN_AMBIENT);

    /**
     * The {@code minecraft:entity.dolphin.ambient_water} sound event.
     */
    public static final SoundEventDefinition ENTITY_DOLPHIN_AMBIENT_WATER = of(SoundEventKeys.ENTITY_DOLPHIN_AMBIENT_WATER);

    /**
     * The {@code minecraft:entity.dolphin.attack} sound event.
     */
    public static final SoundEventDefinition ENTITY_DOLPHIN_ATTACK = of(SoundEventKeys.ENTITY_DOLPHIN_ATTACK);

    /**
     * The {@code minecraft:entity.dolphin.death} sound event.
     */
    public static final SoundEventDefinition ENTITY_DOLPHIN_DEATH = of(SoundEventKeys.ENTITY_DOLPHIN_DEATH);

    /**
     * The {@code minecraft:entity.dolphin.eat} sound event.
     */
    public static final SoundEventDefinition ENTITY_DOLPHIN_EAT = of(SoundEventKeys.ENTITY_DOLPHIN_EAT);

    /**
     * The {@code minecraft:entity.dolphin.hurt} sound event.
     */
    public static final SoundEventDefinition ENTITY_DOLPHIN_HURT = of(SoundEventKeys.ENTITY_DOLPHIN_HURT);

    /**
     * The {@code minecraft:entity.dolphin.jump} sound event.
     */
    public static final SoundEventDefinition ENTITY_DOLPHIN_JUMP = of(SoundEventKeys.ENTITY_DOLPHIN_JUMP);

    /**
     * The {@code minecraft:entity.dolphin.play} sound event.
     */
    public static final SoundEventDefinition ENTITY_DOLPHIN_PLAY = of(SoundEventKeys.ENTITY_DOLPHIN_PLAY);

    /**
     * The {@code minecraft:entity.dolphin.splash} sound event.
     */
    public static final SoundEventDefinition ENTITY_DOLPHIN_SPLASH = of(SoundEventKeys.ENTITY_DOLPHIN_SPLASH);

    /**
     * The {@code minecraft:entity.dolphin.swim} sound event.
     */
    public static final SoundEventDefinition ENTITY_DOLPHIN_SWIM = of(SoundEventKeys.ENTITY_DOLPHIN_SWIM);

    /**
     * The {@code minecraft:entity.donkey.ambient} sound event.
     */
    public static final SoundEventDefinition ENTITY_DONKEY_AMBIENT = of(SoundEventKeys.ENTITY_DONKEY_AMBIENT);

    /**
     * The {@code minecraft:entity.donkey.angry} sound event.
     */
    public static final SoundEventDefinition ENTITY_DONKEY_ANGRY = of(SoundEventKeys.ENTITY_DONKEY_ANGRY);

    /**
     * The {@code minecraft:entity.donkey.chest} sound event.
     */
    public static final SoundEventDefinition ENTITY_DONKEY_CHEST = of(SoundEventKeys.ENTITY_DONKEY_CHEST);

    /**
     * The {@code minecraft:entity.donkey.death} sound event.
     */
    public static final SoundEventDefinition ENTITY_DONKEY_DEATH = of(SoundEventKeys.ENTITY_DONKEY_DEATH);

    /**
     * The {@code minecraft:entity.donkey.eat} sound event.
     */
    public static final SoundEventDefinition ENTITY_DONKEY_EAT = of(SoundEventKeys.ENTITY_DONKEY_EAT);

    /**
     * The {@code minecraft:entity.donkey.hurt} sound event.
     */
    public static final SoundEventDefinition ENTITY_DONKEY_HURT = of(SoundEventKeys.ENTITY_DONKEY_HURT);

    /**
     * The {@code minecraft:entity.donkey.jump} sound event.
     */
    public static final SoundEventDefinition ENTITY_DONKEY_JUMP = of(SoundEventKeys.ENTITY_DONKEY_JUMP);

    /**
     * The {@code minecraft:entity.dragon_fireball.explode} sound event.
     */
    public static final SoundEventDefinition ENTITY_DRAGON_FIREBALL_EXPLODE = of(SoundEventKeys.ENTITY_DRAGON_FIREBALL_EXPLODE);

    /**
     * The {@code minecraft:entity.drowned.ambient} sound event.
     */
    public static final SoundEventDefinition ENTITY_DROWNED_AMBIENT = of(SoundEventKeys.ENTITY_DROWNED_AMBIENT);

    /**
     * The {@code minecraft:entity.drowned.ambient_water} sound event.
     */
    public static final SoundEventDefinition ENTITY_DROWNED_AMBIENT_WATER = of(SoundEventKeys.ENTITY_DROWNED_AMBIENT_WATER);

    /**
     * The {@code minecraft:entity.drowned.converted_to_zombie} sound event.
     */
    public static final SoundEventDefinition ENTITY_DROWNED_CONVERTED_TO_ZOMBIE = of(SoundEventKeys.ENTITY_DROWNED_CONVERTED_TO_ZOMBIE);

    /**
     * The {@code minecraft:entity.drowned.death} sound event.
     */
    public static final SoundEventDefinition ENTITY_DROWNED_DEATH = of(SoundEventKeys.ENTITY_DROWNED_DEATH);

    /**
     * The {@code minecraft:entity.drowned.death_water} sound event.
     */
    public static final SoundEventDefinition ENTITY_DROWNED_DEATH_WATER = of(SoundEventKeys.ENTITY_DROWNED_DEATH_WATER);

    /**
     * The {@code minecraft:entity.drowned.hurt} sound event.
     */
    public static final SoundEventDefinition ENTITY_DROWNED_HURT = of(SoundEventKeys.ENTITY_DROWNED_HURT);

    /**
     * The {@code minecraft:entity.drowned.hurt_water} sound event.
     */
    public static final SoundEventDefinition ENTITY_DROWNED_HURT_WATER = of(SoundEventKeys.ENTITY_DROWNED_HURT_WATER);

    /**
     * The {@code minecraft:entity.drowned.shoot} sound event.
     */
    public static final SoundEventDefinition ENTITY_DROWNED_SHOOT = of(SoundEventKeys.ENTITY_DROWNED_SHOOT);

    /**
     * The {@code minecraft:entity.drowned.step} sound event.
     */
    public static final SoundEventDefinition ENTITY_DROWNED_STEP = of(SoundEventKeys.ENTITY_DROWNED_STEP);

    /**
     * The {@code minecraft:entity.drowned.swim} sound event.
     */
    public static final SoundEventDefinition ENTITY_DROWNED_SWIM = of(SoundEventKeys.ENTITY_DROWNED_SWIM);

    /**
     * The {@code minecraft:entity.egg.throw} sound event.
     */
    public static final SoundEventDefinition ENTITY_EGG_THROW = of(SoundEventKeys.ENTITY_EGG_THROW);

    /**
     * The {@code minecraft:entity.elder_guardian.ambient} sound event.
     */
    public static final SoundEventDefinition ENTITY_ELDER_GUARDIAN_AMBIENT = of(SoundEventKeys.ENTITY_ELDER_GUARDIAN_AMBIENT);

    /**
     * The {@code minecraft:entity.elder_guardian.ambient_land} sound event.
     */
    public static final SoundEventDefinition ENTITY_ELDER_GUARDIAN_AMBIENT_LAND = of(SoundEventKeys.ENTITY_ELDER_GUARDIAN_AMBIENT_LAND);

    /**
     * The {@code minecraft:entity.elder_guardian.curse} sound event.
     */
    public static final SoundEventDefinition ENTITY_ELDER_GUARDIAN_CURSE = of(SoundEventKeys.ENTITY_ELDER_GUARDIAN_CURSE);

    /**
     * The {@code minecraft:entity.elder_guardian.death} sound event.
     */
    public static final SoundEventDefinition ENTITY_ELDER_GUARDIAN_DEATH = of(SoundEventKeys.ENTITY_ELDER_GUARDIAN_DEATH);

    /**
     * The {@code minecraft:entity.elder_guardian.death_land} sound event.
     */
    public static final SoundEventDefinition ENTITY_ELDER_GUARDIAN_DEATH_LAND = of(SoundEventKeys.ENTITY_ELDER_GUARDIAN_DEATH_LAND);

    /**
     * The {@code minecraft:entity.elder_guardian.flop} sound event.
     */
    public static final SoundEventDefinition ENTITY_ELDER_GUARDIAN_FLOP = of(SoundEventKeys.ENTITY_ELDER_GUARDIAN_FLOP);

    /**
     * The {@code minecraft:entity.elder_guardian.hurt} sound event.
     */
    public static final SoundEventDefinition ENTITY_ELDER_GUARDIAN_HURT = of(SoundEventKeys.ENTITY_ELDER_GUARDIAN_HURT);

    /**
     * The {@code minecraft:entity.elder_guardian.hurt_land} sound event.
     */
    public static final SoundEventDefinition ENTITY_ELDER_GUARDIAN_HURT_LAND = of(SoundEventKeys.ENTITY_ELDER_GUARDIAN_HURT_LAND);

    /**
     * The {@code minecraft:entity.ender_dragon.ambient} sound event.
     */
    public static final SoundEventDefinition ENTITY_ENDER_DRAGON_AMBIENT = of(SoundEventKeys.ENTITY_ENDER_DRAGON_AMBIENT);

    /**
     * The {@code minecraft:entity.ender_dragon.death} sound event.
     */
    public static final SoundEventDefinition ENTITY_ENDER_DRAGON_DEATH = of(SoundEventKeys.ENTITY_ENDER_DRAGON_DEATH);

    /**
     * The {@code minecraft:entity.ender_dragon.flap} sound event.
     */
    public static final SoundEventDefinition ENTITY_ENDER_DRAGON_FLAP = of(SoundEventKeys.ENTITY_ENDER_DRAGON_FLAP);

    /**
     * The {@code minecraft:entity.ender_dragon.growl} sound event.
     */
    public static final SoundEventDefinition ENTITY_ENDER_DRAGON_GROWL = of(SoundEventKeys.ENTITY_ENDER_DRAGON_GROWL);

    /**
     * The {@code minecraft:entity.ender_dragon.hurt} sound event.
     */
    public static final SoundEventDefinition ENTITY_ENDER_DRAGON_HURT = of(SoundEventKeys.ENTITY_ENDER_DRAGON_HURT);

    /**
     * The {@code minecraft:entity.ender_dragon.shoot} sound event.
     */
    public static final SoundEventDefinition ENTITY_ENDER_DRAGON_SHOOT = of(SoundEventKeys.ENTITY_ENDER_DRAGON_SHOOT);

    /**
     * The {@code minecraft:entity.ender_eye.death} sound event.
     */
    public static final SoundEventDefinition ENTITY_ENDER_EYE_DEATH = of(SoundEventKeys.ENTITY_ENDER_EYE_DEATH);

    /**
     * The {@code minecraft:entity.ender_eye.launch} sound event.
     */
    public static final SoundEventDefinition ENTITY_ENDER_EYE_LAUNCH = of(SoundEventKeys.ENTITY_ENDER_EYE_LAUNCH);

    /**
     * The {@code minecraft:entity.ender_pearl.throw} sound event.
     */
    public static final SoundEventDefinition ENTITY_ENDER_PEARL_THROW = of(SoundEventKeys.ENTITY_ENDER_PEARL_THROW);

    /**
     * The {@code minecraft:entity.enderman.ambient} sound event.
     */
    public static final SoundEventDefinition ENTITY_ENDERMAN_AMBIENT = of(SoundEventKeys.ENTITY_ENDERMAN_AMBIENT);

    /**
     * The {@code minecraft:entity.enderman.death} sound event.
     */
    public static final SoundEventDefinition ENTITY_ENDERMAN_DEATH = of(SoundEventKeys.ENTITY_ENDERMAN_DEATH);

    /**
     * The {@code minecraft:entity.enderman.hurt} sound event.
     */
    public static final SoundEventDefinition ENTITY_ENDERMAN_HURT = of(SoundEventKeys.ENTITY_ENDERMAN_HURT);

    /**
     * The {@code minecraft:entity.enderman.scream} sound event.
     */
    public static final SoundEventDefinition ENTITY_ENDERMAN_SCREAM = of(SoundEventKeys.ENTITY_ENDERMAN_SCREAM);

    /**
     * The {@code minecraft:entity.enderman.stare} sound event.
     */
    public static final SoundEventDefinition ENTITY_ENDERMAN_STARE = of(SoundEventKeys.ENTITY_ENDERMAN_STARE);

    /**
     * The {@code minecraft:entity.enderman.teleport} sound event.
     */
    public static final SoundEventDefinition ENTITY_ENDERMAN_TELEPORT = of(SoundEventKeys.ENTITY_ENDERMAN_TELEPORT);

    /**
     * The {@code minecraft:entity.endermite.ambient} sound event.
     */
    public static final SoundEventDefinition ENTITY_ENDERMITE_AMBIENT = of(SoundEventKeys.ENTITY_ENDERMITE_AMBIENT);

    /**
     * The {@code minecraft:entity.endermite.death} sound event.
     */
    public static final SoundEventDefinition ENTITY_ENDERMITE_DEATH = of(SoundEventKeys.ENTITY_ENDERMITE_DEATH);

    /**
     * The {@code minecraft:entity.endermite.hurt} sound event.
     */
    public static final SoundEventDefinition ENTITY_ENDERMITE_HURT = of(SoundEventKeys.ENTITY_ENDERMITE_HURT);

    /**
     * The {@code minecraft:entity.endermite.step} sound event.
     */
    public static final SoundEventDefinition ENTITY_ENDERMITE_STEP = of(SoundEventKeys.ENTITY_ENDERMITE_STEP);

    /**
     * The {@code minecraft:entity.evoker.ambient} sound event.
     */
    public static final SoundEventDefinition ENTITY_EVOKER_AMBIENT = of(SoundEventKeys.ENTITY_EVOKER_AMBIENT);

    /**
     * The {@code minecraft:entity.evoker.cast_spell} sound event.
     */
    public static final SoundEventDefinition ENTITY_EVOKER_CAST_SPELL = of(SoundEventKeys.ENTITY_EVOKER_CAST_SPELL);

    /**
     * The {@code minecraft:entity.evoker.celebrate} sound event.
     */
    public static final SoundEventDefinition ENTITY_EVOKER_CELEBRATE = of(SoundEventKeys.ENTITY_EVOKER_CELEBRATE);

    /**
     * The {@code minecraft:entity.evoker.death} sound event.
     */
    public static final SoundEventDefinition ENTITY_EVOKER_DEATH = of(SoundEventKeys.ENTITY_EVOKER_DEATH);

    /**
     * The {@code minecraft:entity.evoker.hurt} sound event.
     */
    public static final SoundEventDefinition ENTITY_EVOKER_HURT = of(SoundEventKeys.ENTITY_EVOKER_HURT);

    /**
     * The {@code minecraft:entity.evoker.prepare_attack} sound event.
     */
    public static final SoundEventDefinition ENTITY_EVOKER_PREPARE_ATTACK = of(SoundEventKeys.ENTITY_EVOKER_PREPARE_ATTACK);

    /**
     * The {@code minecraft:entity.evoker.prepare_summon} sound event.
     */
    public static final SoundEventDefinition ENTITY_EVOKER_PREPARE_SUMMON = of(SoundEventKeys.ENTITY_EVOKER_PREPARE_SUMMON);

    /**
     * The {@code minecraft:entity.evoker.prepare_wololo} sound event.
     */
    public static final SoundEventDefinition ENTITY_EVOKER_PREPARE_WOLOLO = of(SoundEventKeys.ENTITY_EVOKER_PREPARE_WOLOLO);

    /**
     * The {@code minecraft:entity.evoker_fangs.attack} sound event.
     */
    public static final SoundEventDefinition ENTITY_EVOKER_FANGS_ATTACK = of(SoundEventKeys.ENTITY_EVOKER_FANGS_ATTACK);

    /**
     * The {@code minecraft:entity.experience_bottle.throw} sound event.
     */
    public static final SoundEventDefinition ENTITY_EXPERIENCE_BOTTLE_THROW = of(SoundEventKeys.ENTITY_EXPERIENCE_BOTTLE_THROW);

    /**
     * The {@code minecraft:entity.experience_orb.pickup} sound event.
     */
    public static final SoundEventDefinition ENTITY_EXPERIENCE_ORB_PICKUP = of(SoundEventKeys.ENTITY_EXPERIENCE_ORB_PICKUP);

    /**
     * The {@code minecraft:entity.firework_rocket.blast} sound event.
     */
    public static final SoundEventDefinition ENTITY_FIREWORK_ROCKET_BLAST = of(SoundEventKeys.ENTITY_FIREWORK_ROCKET_BLAST);

    /**
     * The {@code minecraft:entity.firework_rocket.blast_far} sound event.
     */
    public static final SoundEventDefinition ENTITY_FIREWORK_ROCKET_BLAST_FAR = of(SoundEventKeys.ENTITY_FIREWORK_ROCKET_BLAST_FAR);

    /**
     * The {@code minecraft:entity.firework_rocket.large_blast} sound event.
     */
    public static final SoundEventDefinition ENTITY_FIREWORK_ROCKET_LARGE_BLAST = of(SoundEventKeys.ENTITY_FIREWORK_ROCKET_LARGE_BLAST);

    /**
     * The {@code minecraft:entity.firework_rocket.large_blast_far} sound event.
     */
    public static final SoundEventDefinition ENTITY_FIREWORK_ROCKET_LARGE_BLAST_FAR = of(SoundEventKeys.ENTITY_FIREWORK_ROCKET_LARGE_BLAST_FAR);

    /**
     * The {@code minecraft:entity.firework_rocket.launch} sound event.
     */
    public static final SoundEventDefinition ENTITY_FIREWORK_ROCKET_LAUNCH = of(SoundEventKeys.ENTITY_FIREWORK_ROCKET_LAUNCH);

    /**
     * The {@code minecraft:entity.firework_rocket.shoot} sound event.
     */
    public static final SoundEventDefinition ENTITY_FIREWORK_ROCKET_SHOOT = of(SoundEventKeys.ENTITY_FIREWORK_ROCKET_SHOOT);

    /**
     * The {@code minecraft:entity.firework_rocket.twinkle} sound event.
     */
    public static final SoundEventDefinition ENTITY_FIREWORK_ROCKET_TWINKLE = of(SoundEventKeys.ENTITY_FIREWORK_ROCKET_TWINKLE);

    /**
     * The {@code minecraft:entity.firework_rocket.twinkle_far} sound event.
     */
    public static final SoundEventDefinition ENTITY_FIREWORK_ROCKET_TWINKLE_FAR = of(SoundEventKeys.ENTITY_FIREWORK_ROCKET_TWINKLE_FAR);

    /**
     * The {@code minecraft:entity.fish.swim} sound event.
     */
    public static final SoundEventDefinition ENTITY_FISH_SWIM = of(SoundEventKeys.ENTITY_FISH_SWIM);

    /**
     * The {@code minecraft:entity.fishing_bobber.retrieve} sound event.
     */
    public static final SoundEventDefinition ENTITY_FISHING_BOBBER_RETRIEVE = of(SoundEventKeys.ENTITY_FISHING_BOBBER_RETRIEVE);

    /**
     * The {@code minecraft:entity.fishing_bobber.splash} sound event.
     */
    public static final SoundEventDefinition ENTITY_FISHING_BOBBER_SPLASH = of(SoundEventKeys.ENTITY_FISHING_BOBBER_SPLASH);

    /**
     * The {@code minecraft:entity.fishing_bobber.throw} sound event.
     */
    public static final SoundEventDefinition ENTITY_FISHING_BOBBER_THROW = of(SoundEventKeys.ENTITY_FISHING_BOBBER_THROW);

    /**
     * The {@code minecraft:entity.fox.aggro} sound event.
     */
    public static final SoundEventDefinition ENTITY_FOX_AGGRO = of(SoundEventKeys.ENTITY_FOX_AGGRO);

    /**
     * The {@code minecraft:entity.fox.ambient} sound event.
     */
    public static final SoundEventDefinition ENTITY_FOX_AMBIENT = of(SoundEventKeys.ENTITY_FOX_AMBIENT);

    /**
     * The {@code minecraft:entity.fox.bite} sound event.
     */
    public static final SoundEventDefinition ENTITY_FOX_BITE = of(SoundEventKeys.ENTITY_FOX_BITE);

    /**
     * The {@code minecraft:entity.fox.death} sound event.
     */
    public static final SoundEventDefinition ENTITY_FOX_DEATH = of(SoundEventKeys.ENTITY_FOX_DEATH);

    /**
     * The {@code minecraft:entity.fox.eat} sound event.
     */
    public static final SoundEventDefinition ENTITY_FOX_EAT = of(SoundEventKeys.ENTITY_FOX_EAT);

    /**
     * The {@code minecraft:entity.fox.hurt} sound event.
     */
    public static final SoundEventDefinition ENTITY_FOX_HURT = of(SoundEventKeys.ENTITY_FOX_HURT);

    /**
     * The {@code minecraft:entity.fox.screech} sound event.
     */
    public static final SoundEventDefinition ENTITY_FOX_SCREECH = of(SoundEventKeys.ENTITY_FOX_SCREECH);

    /**
     * The {@code minecraft:entity.fox.sleep} sound event.
     */
    public static final SoundEventDefinition ENTITY_FOX_SLEEP = of(SoundEventKeys.ENTITY_FOX_SLEEP);

    /**
     * The {@code minecraft:entity.fox.sniff} sound event.
     */
    public static final SoundEventDefinition ENTITY_FOX_SNIFF = of(SoundEventKeys.ENTITY_FOX_SNIFF);

    /**
     * The {@code minecraft:entity.fox.spit} sound event.
     */
    public static final SoundEventDefinition ENTITY_FOX_SPIT = of(SoundEventKeys.ENTITY_FOX_SPIT);

    /**
     * The {@code minecraft:entity.fox.teleport} sound event.
     */
    public static final SoundEventDefinition ENTITY_FOX_TELEPORT = of(SoundEventKeys.ENTITY_FOX_TELEPORT);

    /**
     * The {@code minecraft:entity.frog.ambient} sound event.
     */
    public static final SoundEventDefinition ENTITY_FROG_AMBIENT = of(SoundEventKeys.ENTITY_FROG_AMBIENT);

    /**
     * The {@code minecraft:entity.frog.death} sound event.
     */
    public static final SoundEventDefinition ENTITY_FROG_DEATH = of(SoundEventKeys.ENTITY_FROG_DEATH);

    /**
     * The {@code minecraft:entity.frog.eat} sound event.
     */
    public static final SoundEventDefinition ENTITY_FROG_EAT = of(SoundEventKeys.ENTITY_FROG_EAT);

    /**
     * The {@code minecraft:entity.frog.hurt} sound event.
     */
    public static final SoundEventDefinition ENTITY_FROG_HURT = of(SoundEventKeys.ENTITY_FROG_HURT);

    /**
     * The {@code minecraft:entity.frog.lay_spawn} sound event.
     */
    public static final SoundEventDefinition ENTITY_FROG_LAY_SPAWN = of(SoundEventKeys.ENTITY_FROG_LAY_SPAWN);

    /**
     * The {@code minecraft:entity.frog.long_jump} sound event.
     */
    public static final SoundEventDefinition ENTITY_FROG_LONG_JUMP = of(SoundEventKeys.ENTITY_FROG_LONG_JUMP);

    /**
     * The {@code minecraft:entity.frog.step} sound event.
     */
    public static final SoundEventDefinition ENTITY_FROG_STEP = of(SoundEventKeys.ENTITY_FROG_STEP);

    /**
     * The {@code minecraft:entity.frog.tongue} sound event.
     */
    public static final SoundEventDefinition ENTITY_FROG_TONGUE = of(SoundEventKeys.ENTITY_FROG_TONGUE);

    /**
     * The {@code minecraft:entity.frostbite.ambient} sound event.
     */
    public static final SoundEventDefinition ENTITY_FROSTBITE_AMBIENT = of(SoundEventKeys.ENTITY_FROSTBITE_AMBIENT);

    /**
     * The {@code minecraft:entity.frostbite.converted_to_zombie} sound event.
     */
    public static final SoundEventDefinition ENTITY_FROSTBITE_CONVERTED_TO_ZOMBIE = of(SoundEventKeys.ENTITY_FROSTBITE_CONVERTED_TO_ZOMBIE);

    /**
     * The {@code minecraft:entity.frostbite.death} sound event.
     */
    public static final SoundEventDefinition ENTITY_FROSTBITE_DEATH = of(SoundEventKeys.ENTITY_FROSTBITE_DEATH);

    /**
     * The {@code minecraft:entity.frostbite.hurt} sound event.
     */
    public static final SoundEventDefinition ENTITY_FROSTBITE_HURT = of(SoundEventKeys.ENTITY_FROSTBITE_HURT);

    /**
     * The {@code minecraft:entity.frostbite.step} sound event.
     */
    public static final SoundEventDefinition ENTITY_FROSTBITE_STEP = of(SoundEventKeys.ENTITY_FROSTBITE_STEP);

    /**
     * The {@code minecraft:entity.frostbite.throw} sound event.
     */
    public static final SoundEventDefinition ENTITY_FROSTBITE_THROW = of(SoundEventKeys.ENTITY_FROSTBITE_THROW);

    /**
     * The {@code minecraft:entity.generic.big_fall} sound event.
     */
    public static final SoundEventDefinition ENTITY_GENERIC_BIG_FALL = of(SoundEventKeys.ENTITY_GENERIC_BIG_FALL);

    /**
     * The {@code minecraft:entity.generic.burn} sound event.
     */
    public static final SoundEventDefinition ENTITY_GENERIC_BURN = of(SoundEventKeys.ENTITY_GENERIC_BURN);

    /**
     * The {@code minecraft:entity.generic.death} sound event.
     */
    public static final SoundEventDefinition ENTITY_GENERIC_DEATH = of(SoundEventKeys.ENTITY_GENERIC_DEATH);

    /**
     * The {@code minecraft:entity.generic.drink} sound event.
     */
    public static final SoundEventDefinition ENTITY_GENERIC_DRINK = of(SoundEventKeys.ENTITY_GENERIC_DRINK);

    /**
     * The {@code minecraft:entity.generic.eat} sound event.
     */
    public static final SoundEventDefinition ENTITY_GENERIC_EAT = of(SoundEventKeys.ENTITY_GENERIC_EAT);

    /**
     * The {@code minecraft:entity.generic.explode} sound event.
     */
    public static final SoundEventDefinition ENTITY_GENERIC_EXPLODE = of(SoundEventKeys.ENTITY_GENERIC_EXPLODE);

    /**
     * The {@code minecraft:entity.generic.extinguish_fire} sound event.
     */
    public static final SoundEventDefinition ENTITY_GENERIC_EXTINGUISH_FIRE = of(SoundEventKeys.ENTITY_GENERIC_EXTINGUISH_FIRE);

    /**
     * The {@code minecraft:entity.generic.hurt} sound event.
     */
    public static final SoundEventDefinition ENTITY_GENERIC_HURT = of(SoundEventKeys.ENTITY_GENERIC_HURT);

    /**
     * The {@code minecraft:entity.generic.small_fall} sound event.
     */
    public static final SoundEventDefinition ENTITY_GENERIC_SMALL_FALL = of(SoundEventKeys.ENTITY_GENERIC_SMALL_FALL);

    /**
     * The {@code minecraft:entity.generic.splash} sound event.
     */
    public static final SoundEventDefinition ENTITY_GENERIC_SPLASH = of(SoundEventKeys.ENTITY_GENERIC_SPLASH);

    /**
     * The {@code minecraft:entity.generic.swim} sound event.
     */
    public static final SoundEventDefinition ENTITY_GENERIC_SWIM = of(SoundEventKeys.ENTITY_GENERIC_SWIM);

    /**
     * The {@code minecraft:entity.ghast.ambient} sound event.
     */
    public static final SoundEventDefinition ENTITY_GHAST_AMBIENT = of(SoundEventKeys.ENTITY_GHAST_AMBIENT);

    /**
     * The {@code minecraft:entity.ghast.death} sound event.
     */
    public static final SoundEventDefinition ENTITY_GHAST_DEATH = of(SoundEventKeys.ENTITY_GHAST_DEATH);

    /**
     * The {@code minecraft:entity.ghast.hurt} sound event.
     */
    public static final SoundEventDefinition ENTITY_GHAST_HURT = of(SoundEventKeys.ENTITY_GHAST_HURT);

    /**
     * The {@code minecraft:entity.ghast.scream} sound event.
     */
    public static final SoundEventDefinition ENTITY_GHAST_SCREAM = of(SoundEventKeys.ENTITY_GHAST_SCREAM);

    /**
     * The {@code minecraft:entity.ghast.shoot} sound event.
     */
    public static final SoundEventDefinition ENTITY_GHAST_SHOOT = of(SoundEventKeys.ENTITY_GHAST_SHOOT);

    /**
     * The {@code minecraft:entity.ghast.warn} sound event.
     */
    public static final SoundEventDefinition ENTITY_GHAST_WARN = of(SoundEventKeys.ENTITY_GHAST_WARN);

    /**
     * The {@code minecraft:entity.ghastling.ambient} sound event.
     */
    public static final SoundEventDefinition ENTITY_GHASTLING_AMBIENT = of(SoundEventKeys.ENTITY_GHASTLING_AMBIENT);

    /**
     * The {@code minecraft:entity.ghastling.death} sound event.
     */
    public static final SoundEventDefinition ENTITY_GHASTLING_DEATH = of(SoundEventKeys.ENTITY_GHASTLING_DEATH);

    /**
     * The {@code minecraft:entity.ghastling.hurt} sound event.
     */
    public static final SoundEventDefinition ENTITY_GHASTLING_HURT = of(SoundEventKeys.ENTITY_GHASTLING_HURT);

    /**
     * The {@code minecraft:entity.ghastling.spawn} sound event.
     */
    public static final SoundEventDefinition ENTITY_GHASTLING_SPAWN = of(SoundEventKeys.ENTITY_GHASTLING_SPAWN);

    /**
     * The {@code minecraft:entity.glow_item_frame.add_item} sound event.
     */
    public static final SoundEventDefinition ENTITY_GLOW_ITEM_FRAME_ADD_ITEM = of(SoundEventKeys.ENTITY_GLOW_ITEM_FRAME_ADD_ITEM);

    /**
     * The {@code minecraft:entity.glow_item_frame.break} sound event.
     */
    public static final SoundEventDefinition ENTITY_GLOW_ITEM_FRAME_BREAK = of(SoundEventKeys.ENTITY_GLOW_ITEM_FRAME_BREAK);

    /**
     * The {@code minecraft:entity.glow_item_frame.place} sound event.
     */
    public static final SoundEventDefinition ENTITY_GLOW_ITEM_FRAME_PLACE = of(SoundEventKeys.ENTITY_GLOW_ITEM_FRAME_PLACE);

    /**
     * The {@code minecraft:entity.glow_item_frame.remove_item} sound event.
     */
    public static final SoundEventDefinition ENTITY_GLOW_ITEM_FRAME_REMOVE_ITEM = of(SoundEventKeys.ENTITY_GLOW_ITEM_FRAME_REMOVE_ITEM);

    /**
     * The {@code minecraft:entity.glow_item_frame.rotate_item} sound event.
     */
    public static final SoundEventDefinition ENTITY_GLOW_ITEM_FRAME_ROTATE_ITEM = of(SoundEventKeys.ENTITY_GLOW_ITEM_FRAME_ROTATE_ITEM);

    /**
     * The {@code minecraft:entity.glow_squid.ambient} sound event.
     */
    public static final SoundEventDefinition ENTITY_GLOW_SQUID_AMBIENT = of(SoundEventKeys.ENTITY_GLOW_SQUID_AMBIENT);

    /**
     * The {@code minecraft:entity.glow_squid.death} sound event.
     */
    public static final SoundEventDefinition ENTITY_GLOW_SQUID_DEATH = of(SoundEventKeys.ENTITY_GLOW_SQUID_DEATH);

    /**
     * The {@code minecraft:entity.glow_squid.hurt} sound event.
     */
    public static final SoundEventDefinition ENTITY_GLOW_SQUID_HURT = of(SoundEventKeys.ENTITY_GLOW_SQUID_HURT);

    /**
     * The {@code minecraft:entity.glow_squid.squirt} sound event.
     */
    public static final SoundEventDefinition ENTITY_GLOW_SQUID_SQUIRT = of(SoundEventKeys.ENTITY_GLOW_SQUID_SQUIRT);

    /**
     * The {@code minecraft:entity.goat.ambient} sound event.
     */
    public static final SoundEventDefinition ENTITY_GOAT_AMBIENT = of(SoundEventKeys.ENTITY_GOAT_AMBIENT);

    /**
     * The {@code minecraft:entity.goat.death} sound event.
     */
    public static final SoundEventDefinition ENTITY_GOAT_DEATH = of(SoundEventKeys.ENTITY_GOAT_DEATH);

    /**
     * The {@code minecraft:entity.goat.eat} sound event.
     */
    public static final SoundEventDefinition ENTITY_GOAT_EAT = of(SoundEventKeys.ENTITY_GOAT_EAT);

    /**
     * The {@code minecraft:entity.goat.horn_break} sound event.
     */
    public static final SoundEventDefinition ENTITY_GOAT_HORN_BREAK = of(SoundEventKeys.ENTITY_GOAT_HORN_BREAK);

    /**
     * The {@code minecraft:entity.goat.hurt} sound event.
     */
    public static final SoundEventDefinition ENTITY_GOAT_HURT = of(SoundEventKeys.ENTITY_GOAT_HURT);

    /**
     * The {@code minecraft:entity.goat.long_jump} sound event.
     */
    public static final SoundEventDefinition ENTITY_GOAT_LONG_JUMP = of(SoundEventKeys.ENTITY_GOAT_LONG_JUMP);

    /**
     * The {@code minecraft:entity.goat.milk} sound event.
     */
    public static final SoundEventDefinition ENTITY_GOAT_MILK = of(SoundEventKeys.ENTITY_GOAT_MILK);

    /**
     * The {@code minecraft:entity.goat.prepare_ram} sound event.
     */
    public static final SoundEventDefinition ENTITY_GOAT_PREPARE_RAM = of(SoundEventKeys.ENTITY_GOAT_PREPARE_RAM);

    /**
     * The {@code minecraft:entity.goat.ram_impact} sound event.
     */
    public static final SoundEventDefinition ENTITY_GOAT_RAM_IMPACT = of(SoundEventKeys.ENTITY_GOAT_RAM_IMPACT);

    /**
     * The {@code minecraft:entity.goat.screaming.ambient} sound event.
     */
    public static final SoundEventDefinition ENTITY_GOAT_SCREAMING_AMBIENT = of(SoundEventKeys.ENTITY_GOAT_SCREAMING_AMBIENT);

    /**
     * The {@code minecraft:entity.goat.screaming.death} sound event.
     */
    public static final SoundEventDefinition ENTITY_GOAT_SCREAMING_DEATH = of(SoundEventKeys.ENTITY_GOAT_SCREAMING_DEATH);

    /**
     * The {@code minecraft:entity.goat.screaming.eat} sound event.
     */
    public static final SoundEventDefinition ENTITY_GOAT_SCREAMING_EAT = of(SoundEventKeys.ENTITY_GOAT_SCREAMING_EAT);

    /**
     * The {@code minecraft:entity.goat.screaming.hurt} sound event.
     */
    public static final SoundEventDefinition ENTITY_GOAT_SCREAMING_HURT = of(SoundEventKeys.ENTITY_GOAT_SCREAMING_HURT);

    /**
     * The {@code minecraft:entity.goat.screaming.long_jump} sound event.
     */
    public static final SoundEventDefinition ENTITY_GOAT_SCREAMING_LONG_JUMP = of(SoundEventKeys.ENTITY_GOAT_SCREAMING_LONG_JUMP);

    /**
     * The {@code minecraft:entity.goat.screaming.milk} sound event.
     */
    public static final SoundEventDefinition ENTITY_GOAT_SCREAMING_MILK = of(SoundEventKeys.ENTITY_GOAT_SCREAMING_MILK);

    /**
     * The {@code minecraft:entity.goat.screaming.prepare_ram} sound event.
     */
    public static final SoundEventDefinition ENTITY_GOAT_SCREAMING_PREPARE_RAM = of(SoundEventKeys.ENTITY_GOAT_SCREAMING_PREPARE_RAM);

    /**
     * The {@code minecraft:entity.goat.screaming.ram_impact} sound event.
     */
    public static final SoundEventDefinition ENTITY_GOAT_SCREAMING_RAM_IMPACT = of(SoundEventKeys.ENTITY_GOAT_SCREAMING_RAM_IMPACT);

    /**
     * The {@code minecraft:entity.goat.step} sound event.
     */
    public static final SoundEventDefinition ENTITY_GOAT_STEP = of(SoundEventKeys.ENTITY_GOAT_STEP);

    /**
     * The {@code minecraft:entity.guardian.ambient} sound event.
     */
    public static final SoundEventDefinition ENTITY_GUARDIAN_AMBIENT = of(SoundEventKeys.ENTITY_GUARDIAN_AMBIENT);

    /**
     * The {@code minecraft:entity.guardian.ambient_land} sound event.
     */
    public static final SoundEventDefinition ENTITY_GUARDIAN_AMBIENT_LAND = of(SoundEventKeys.ENTITY_GUARDIAN_AMBIENT_LAND);

    /**
     * The {@code minecraft:entity.guardian.attack} sound event.
     */
    public static final SoundEventDefinition ENTITY_GUARDIAN_ATTACK = of(SoundEventKeys.ENTITY_GUARDIAN_ATTACK);

    /**
     * The {@code minecraft:entity.guardian.death} sound event.
     */
    public static final SoundEventDefinition ENTITY_GUARDIAN_DEATH = of(SoundEventKeys.ENTITY_GUARDIAN_DEATH);

    /**
     * The {@code minecraft:entity.guardian.death_land} sound event.
     */
    public static final SoundEventDefinition ENTITY_GUARDIAN_DEATH_LAND = of(SoundEventKeys.ENTITY_GUARDIAN_DEATH_LAND);

    /**
     * The {@code minecraft:entity.guardian.flop} sound event.
     */
    public static final SoundEventDefinition ENTITY_GUARDIAN_FLOP = of(SoundEventKeys.ENTITY_GUARDIAN_FLOP);

    /**
     * The {@code minecraft:entity.guardian.hurt} sound event.
     */
    public static final SoundEventDefinition ENTITY_GUARDIAN_HURT = of(SoundEventKeys.ENTITY_GUARDIAN_HURT);

    /**
     * The {@code minecraft:entity.guardian.hurt_land} sound event.
     */
    public static final SoundEventDefinition ENTITY_GUARDIAN_HURT_LAND = of(SoundEventKeys.ENTITY_GUARDIAN_HURT_LAND);

    /**
     * The {@code minecraft:entity.happy_ghast.ambient} sound event.
     */
    public static final SoundEventDefinition ENTITY_HAPPY_GHAST_AMBIENT = of(SoundEventKeys.ENTITY_HAPPY_GHAST_AMBIENT);

    /**
     * The {@code minecraft:entity.happy_ghast.death} sound event.
     */
    public static final SoundEventDefinition ENTITY_HAPPY_GHAST_DEATH = of(SoundEventKeys.ENTITY_HAPPY_GHAST_DEATH);

    /**
     * The {@code minecraft:entity.happy_ghast.equip} sound event.
     */
    public static final SoundEventDefinition ENTITY_HAPPY_GHAST_EQUIP = of(SoundEventKeys.ENTITY_HAPPY_GHAST_EQUIP);

    /**
     * The {@code minecraft:entity.happy_ghast.harness_goggles_down} sound event.
     */
    public static final SoundEventDefinition ENTITY_HAPPY_GHAST_HARNESS_GOGGLES_DOWN = of(SoundEventKeys.ENTITY_HAPPY_GHAST_HARNESS_GOGGLES_DOWN);

    /**
     * The {@code minecraft:entity.happy_ghast.harness_goggles_up} sound event.
     */
    public static final SoundEventDefinition ENTITY_HAPPY_GHAST_HARNESS_GOGGLES_UP = of(SoundEventKeys.ENTITY_HAPPY_GHAST_HARNESS_GOGGLES_UP);

    /**
     * The {@code minecraft:entity.happy_ghast.hurt} sound event.
     */
    public static final SoundEventDefinition ENTITY_HAPPY_GHAST_HURT = of(SoundEventKeys.ENTITY_HAPPY_GHAST_HURT);

    /**
     * The {@code minecraft:entity.happy_ghast.riding} sound event.
     */
    public static final SoundEventDefinition ENTITY_HAPPY_GHAST_RIDING = of(SoundEventKeys.ENTITY_HAPPY_GHAST_RIDING);

    /**
     * The {@code minecraft:entity.happy_ghast.unequip} sound event.
     */
    public static final SoundEventDefinition ENTITY_HAPPY_GHAST_UNEQUIP = of(SoundEventKeys.ENTITY_HAPPY_GHAST_UNEQUIP);

    /**
     * The {@code minecraft:entity.hoglin.ambient} sound event.
     */
    public static final SoundEventDefinition ENTITY_HOGLIN_AMBIENT = of(SoundEventKeys.ENTITY_HOGLIN_AMBIENT);

    /**
     * The {@code minecraft:entity.hoglin.angry} sound event.
     */
    public static final SoundEventDefinition ENTITY_HOGLIN_ANGRY = of(SoundEventKeys.ENTITY_HOGLIN_ANGRY);

    /**
     * The {@code minecraft:entity.hoglin.attack} sound event.
     */
    public static final SoundEventDefinition ENTITY_HOGLIN_ATTACK = of(SoundEventKeys.ENTITY_HOGLIN_ATTACK);

    /**
     * The {@code minecraft:entity.hoglin.converted_to_zombified} sound event.
     */
    public static final SoundEventDefinition ENTITY_HOGLIN_CONVERTED_TO_ZOMBIFIED = of(SoundEventKeys.ENTITY_HOGLIN_CONVERTED_TO_ZOMBIFIED);

    /**
     * The {@code minecraft:entity.hoglin.death} sound event.
     */
    public static final SoundEventDefinition ENTITY_HOGLIN_DEATH = of(SoundEventKeys.ENTITY_HOGLIN_DEATH);

    /**
     * The {@code minecraft:entity.hoglin.hurt} sound event.
     */
    public static final SoundEventDefinition ENTITY_HOGLIN_HURT = of(SoundEventKeys.ENTITY_HOGLIN_HURT);

    /**
     * The {@code minecraft:entity.hoglin.retreat} sound event.
     */
    public static final SoundEventDefinition ENTITY_HOGLIN_RETREAT = of(SoundEventKeys.ENTITY_HOGLIN_RETREAT);

    /**
     * The {@code minecraft:entity.hoglin.step} sound event.
     */
    public static final SoundEventDefinition ENTITY_HOGLIN_STEP = of(SoundEventKeys.ENTITY_HOGLIN_STEP);

    /**
     * The {@code minecraft:entity.horse.ambient} sound event.
     */
    public static final SoundEventDefinition ENTITY_HORSE_AMBIENT = of(SoundEventKeys.ENTITY_HORSE_AMBIENT);

    /**
     * The {@code minecraft:entity.horse.angry} sound event.
     */
    public static final SoundEventDefinition ENTITY_HORSE_ANGRY = of(SoundEventKeys.ENTITY_HORSE_ANGRY);

    /**
     * The {@code minecraft:entity.horse.armor} sound event.
     */
    public static final SoundEventDefinition ENTITY_HORSE_ARMOR = of(SoundEventKeys.ENTITY_HORSE_ARMOR);

    /**
     * The {@code minecraft:entity.horse.breathe} sound event.
     */
    public static final SoundEventDefinition ENTITY_HORSE_BREATHE = of(SoundEventKeys.ENTITY_HORSE_BREATHE);

    /**
     * The {@code minecraft:entity.horse.death} sound event.
     */
    public static final SoundEventDefinition ENTITY_HORSE_DEATH = of(SoundEventKeys.ENTITY_HORSE_DEATH);

    /**
     * The {@code minecraft:entity.horse.eat} sound event.
     */
    public static final SoundEventDefinition ENTITY_HORSE_EAT = of(SoundEventKeys.ENTITY_HORSE_EAT);

    /**
     * The {@code minecraft:entity.horse.gallop} sound event.
     */
    public static final SoundEventDefinition ENTITY_HORSE_GALLOP = of(SoundEventKeys.ENTITY_HORSE_GALLOP);

    /**
     * The {@code minecraft:entity.horse.hurt} sound event.
     */
    public static final SoundEventDefinition ENTITY_HORSE_HURT = of(SoundEventKeys.ENTITY_HORSE_HURT);

    /**
     * The {@code minecraft:entity.horse.jump} sound event.
     */
    public static final SoundEventDefinition ENTITY_HORSE_JUMP = of(SoundEventKeys.ENTITY_HORSE_JUMP);

    /**
     * The {@code minecraft:entity.horse.land} sound event.
     */
    public static final SoundEventDefinition ENTITY_HORSE_LAND = of(SoundEventKeys.ENTITY_HORSE_LAND);

    /**
     * The {@code minecraft:entity.horse.saddle} sound event.
     */
    public static final SoundEventDefinition ENTITY_HORSE_SADDLE = of(SoundEventKeys.ENTITY_HORSE_SADDLE);

    /**
     * The {@code minecraft:entity.horse.step} sound event.
     */
    public static final SoundEventDefinition ENTITY_HORSE_STEP = of(SoundEventKeys.ENTITY_HORSE_STEP);

    /**
     * The {@code minecraft:entity.horse.step_wood} sound event.
     */
    public static final SoundEventDefinition ENTITY_HORSE_STEP_WOOD = of(SoundEventKeys.ENTITY_HORSE_STEP_WOOD);

    /**
     * The {@code minecraft:entity.hostile.big_fall} sound event.
     */
    public static final SoundEventDefinition ENTITY_HOSTILE_BIG_FALL = of(SoundEventKeys.ENTITY_HOSTILE_BIG_FALL);

    /**
     * The {@code minecraft:entity.hostile.death} sound event.
     */
    public static final SoundEventDefinition ENTITY_HOSTILE_DEATH = of(SoundEventKeys.ENTITY_HOSTILE_DEATH);

    /**
     * The {@code minecraft:entity.hostile.hurt} sound event.
     */
    public static final SoundEventDefinition ENTITY_HOSTILE_HURT = of(SoundEventKeys.ENTITY_HOSTILE_HURT);

    /**
     * The {@code minecraft:entity.hostile.small_fall} sound event.
     */
    public static final SoundEventDefinition ENTITY_HOSTILE_SMALL_FALL = of(SoundEventKeys.ENTITY_HOSTILE_SMALL_FALL);

    /**
     * The {@code minecraft:entity.hostile.splash} sound event.
     */
    public static final SoundEventDefinition ENTITY_HOSTILE_SPLASH = of(SoundEventKeys.ENTITY_HOSTILE_SPLASH);

    /**
     * The {@code minecraft:entity.hostile.swim} sound event.
     */
    public static final SoundEventDefinition ENTITY_HOSTILE_SWIM = of(SoundEventKeys.ENTITY_HOSTILE_SWIM);

    /**
     * The {@code minecraft:entity.husk.ambient} sound event.
     */
    public static final SoundEventDefinition ENTITY_HUSK_AMBIENT = of(SoundEventKeys.ENTITY_HUSK_AMBIENT);

    /**
     * The {@code minecraft:entity.husk.converted_to_zombie} sound event.
     */
    public static final SoundEventDefinition ENTITY_HUSK_CONVERTED_TO_ZOMBIE = of(SoundEventKeys.ENTITY_HUSK_CONVERTED_TO_ZOMBIE);

    /**
     * The {@code minecraft:entity.husk.death} sound event.
     */
    public static final SoundEventDefinition ENTITY_HUSK_DEATH = of(SoundEventKeys.ENTITY_HUSK_DEATH);

    /**
     * The {@code minecraft:entity.husk.hurt} sound event.
     */
    public static final SoundEventDefinition ENTITY_HUSK_HURT = of(SoundEventKeys.ENTITY_HUSK_HURT);

    /**
     * The {@code minecraft:entity.husk.step} sound event.
     */
    public static final SoundEventDefinition ENTITY_HUSK_STEP = of(SoundEventKeys.ENTITY_HUSK_STEP);

    /**
     * The {@code minecraft:entity.ice_ball.break} sound event.
     */
    public static final SoundEventDefinition ENTITY_ICE_BALL_BREAK = of(SoundEventKeys.ENTITY_ICE_BALL_BREAK);

    /**
     * The {@code minecraft:entity.ice_ball.throw} sound event.
     */
    public static final SoundEventDefinition ENTITY_ICE_BALL_THROW = of(SoundEventKeys.ENTITY_ICE_BALL_THROW);

    /**
     * The {@code minecraft:entity.illusioner.ambient} sound event.
     */
    public static final SoundEventDefinition ENTITY_ILLUSIONER_AMBIENT = of(SoundEventKeys.ENTITY_ILLUSIONER_AMBIENT);

    /**
     * The {@code minecraft:entity.illusioner.cast_spell} sound event.
     */
    public static final SoundEventDefinition ENTITY_ILLUSIONER_CAST_SPELL = of(SoundEventKeys.ENTITY_ILLUSIONER_CAST_SPELL);

    /**
     * The {@code minecraft:entity.illusioner.death} sound event.
     */
    public static final SoundEventDefinition ENTITY_ILLUSIONER_DEATH = of(SoundEventKeys.ENTITY_ILLUSIONER_DEATH);

    /**
     * The {@code minecraft:entity.illusioner.hurt} sound event.
     */
    public static final SoundEventDefinition ENTITY_ILLUSIONER_HURT = of(SoundEventKeys.ENTITY_ILLUSIONER_HURT);

    /**
     * The {@code minecraft:entity.illusioner.mirror_move} sound event.
     */
    public static final SoundEventDefinition ENTITY_ILLUSIONER_MIRROR_MOVE = of(SoundEventKeys.ENTITY_ILLUSIONER_MIRROR_MOVE);

    /**
     * The {@code minecraft:entity.illusioner.prepare_blindness} sound event.
     */
    public static final SoundEventDefinition ENTITY_ILLUSIONER_PREPARE_BLINDNESS = of(SoundEventKeys.ENTITY_ILLUSIONER_PREPARE_BLINDNESS);

    /**
     * The {@code minecraft:entity.illusioner.prepare_mirror} sound event.
     */
    public static final SoundEventDefinition ENTITY_ILLUSIONER_PREPARE_MIRROR = of(SoundEventKeys.ENTITY_ILLUSIONER_PREPARE_MIRROR);

    /**
     * The {@code minecraft:entity.iron_golem.attack} sound event.
     */
    public static final SoundEventDefinition ENTITY_IRON_GOLEM_ATTACK = of(SoundEventKeys.ENTITY_IRON_GOLEM_ATTACK);

    /**
     * The {@code minecraft:entity.iron_golem.damage} sound event.
     */
    public static final SoundEventDefinition ENTITY_IRON_GOLEM_DAMAGE = of(SoundEventKeys.ENTITY_IRON_GOLEM_DAMAGE);

    /**
     * The {@code minecraft:entity.iron_golem.death} sound event.
     */
    public static final SoundEventDefinition ENTITY_IRON_GOLEM_DEATH = of(SoundEventKeys.ENTITY_IRON_GOLEM_DEATH);

    /**
     * The {@code minecraft:entity.iron_golem.hurt} sound event.
     */
    public static final SoundEventDefinition ENTITY_IRON_GOLEM_HURT = of(SoundEventKeys.ENTITY_IRON_GOLEM_HURT);

    /**
     * The {@code minecraft:entity.iron_golem.repair} sound event.
     */
    public static final SoundEventDefinition ENTITY_IRON_GOLEM_REPAIR = of(SoundEventKeys.ENTITY_IRON_GOLEM_REPAIR);

    /**
     * The {@code minecraft:entity.iron_golem.step} sound event.
     */
    public static final SoundEventDefinition ENTITY_IRON_GOLEM_STEP = of(SoundEventKeys.ENTITY_IRON_GOLEM_STEP);

    /**
     * The {@code minecraft:entity.item.break} sound event.
     */
    public static final SoundEventDefinition ENTITY_ITEM_BREAK = of(SoundEventKeys.ENTITY_ITEM_BREAK);

    /**
     * The {@code minecraft:entity.item.pickup} sound event.
     */
    public static final SoundEventDefinition ENTITY_ITEM_PICKUP = of(SoundEventKeys.ENTITY_ITEM_PICKUP);

    /**
     * The {@code minecraft:entity.item_frame.add_item} sound event.
     */
    public static final SoundEventDefinition ENTITY_ITEM_FRAME_ADD_ITEM = of(SoundEventKeys.ENTITY_ITEM_FRAME_ADD_ITEM);

    /**
     * The {@code minecraft:entity.item_frame.break} sound event.
     */
    public static final SoundEventDefinition ENTITY_ITEM_FRAME_BREAK = of(SoundEventKeys.ENTITY_ITEM_FRAME_BREAK);

    /**
     * The {@code minecraft:entity.item_frame.place} sound event.
     */
    public static final SoundEventDefinition ENTITY_ITEM_FRAME_PLACE = of(SoundEventKeys.ENTITY_ITEM_FRAME_PLACE);

    /**
     * The {@code minecraft:entity.item_frame.remove_item} sound event.
     */
    public static final SoundEventDefinition ENTITY_ITEM_FRAME_REMOVE_ITEM = of(SoundEventKeys.ENTITY_ITEM_FRAME_REMOVE_ITEM);

    /**
     * The {@code minecraft:entity.item_frame.rotate_item} sound event.
     */
    public static final SoundEventDefinition ENTITY_ITEM_FRAME_ROTATE_ITEM = of(SoundEventKeys.ENTITY_ITEM_FRAME_ROTATE_ITEM);

    /**
     * The {@code minecraft:entity.lightning_bolt.impact} sound event.
     */
    public static final SoundEventDefinition ENTITY_LIGHTNING_BOLT_IMPACT = of(SoundEventKeys.ENTITY_LIGHTNING_BOLT_IMPACT);

    /**
     * The {@code minecraft:entity.lightning_bolt.thunder} sound event.
     */
    public static final SoundEventDefinition ENTITY_LIGHTNING_BOLT_THUNDER = of(SoundEventKeys.ENTITY_LIGHTNING_BOLT_THUNDER);

    /**
     * The {@code minecraft:entity.lingering_potion.throw} sound event.
     */
    public static final SoundEventDefinition ENTITY_LINGERING_POTION_THROW = of(SoundEventKeys.ENTITY_LINGERING_POTION_THROW);

    /**
     * The {@code minecraft:entity.llama.ambient} sound event.
     */
    public static final SoundEventDefinition ENTITY_LLAMA_AMBIENT = of(SoundEventKeys.ENTITY_LLAMA_AMBIENT);

    /**
     * The {@code minecraft:entity.llama.angry} sound event.
     */
    public static final SoundEventDefinition ENTITY_LLAMA_ANGRY = of(SoundEventKeys.ENTITY_LLAMA_ANGRY);

    /**
     * The {@code minecraft:entity.llama.chest} sound event.
     */
    public static final SoundEventDefinition ENTITY_LLAMA_CHEST = of(SoundEventKeys.ENTITY_LLAMA_CHEST);

    /**
     * The {@code minecraft:entity.llama.death} sound event.
     */
    public static final SoundEventDefinition ENTITY_LLAMA_DEATH = of(SoundEventKeys.ENTITY_LLAMA_DEATH);

    /**
     * The {@code minecraft:entity.llama.eat} sound event.
     */
    public static final SoundEventDefinition ENTITY_LLAMA_EAT = of(SoundEventKeys.ENTITY_LLAMA_EAT);

    /**
     * The {@code minecraft:entity.llama.hurt} sound event.
     */
    public static final SoundEventDefinition ENTITY_LLAMA_HURT = of(SoundEventKeys.ENTITY_LLAMA_HURT);

    /**
     * The {@code minecraft:entity.llama.spit} sound event.
     */
    public static final SoundEventDefinition ENTITY_LLAMA_SPIT = of(SoundEventKeys.ENTITY_LLAMA_SPIT);

    /**
     * The {@code minecraft:entity.llama.step} sound event.
     */
    public static final SoundEventDefinition ENTITY_LLAMA_STEP = of(SoundEventKeys.ENTITY_LLAMA_STEP);

    /**
     * The {@code minecraft:entity.llama.swag} sound event.
     */
    public static final SoundEventDefinition ENTITY_LLAMA_SWAG = of(SoundEventKeys.ENTITY_LLAMA_SWAG);

    /**
     * The {@code minecraft:entity.magma_cube.death} sound event.
     */
    public static final SoundEventDefinition ENTITY_MAGMA_CUBE_DEATH = of(SoundEventKeys.ENTITY_MAGMA_CUBE_DEATH);

    /**
     * The {@code minecraft:entity.magma_cube.death_small} sound event.
     */
    public static final SoundEventDefinition ENTITY_MAGMA_CUBE_DEATH_SMALL = of(SoundEventKeys.ENTITY_MAGMA_CUBE_DEATH_SMALL);

    /**
     * The {@code minecraft:entity.magma_cube.hurt} sound event.
     */
    public static final SoundEventDefinition ENTITY_MAGMA_CUBE_HURT = of(SoundEventKeys.ENTITY_MAGMA_CUBE_HURT);

    /**
     * The {@code minecraft:entity.magma_cube.hurt_small} sound event.
     */
    public static final SoundEventDefinition ENTITY_MAGMA_CUBE_HURT_SMALL = of(SoundEventKeys.ENTITY_MAGMA_CUBE_HURT_SMALL);

    /**
     * The {@code minecraft:entity.magma_cube.jump} sound event.
     */
    public static final SoundEventDefinition ENTITY_MAGMA_CUBE_JUMP = of(SoundEventKeys.ENTITY_MAGMA_CUBE_JUMP);

    /**
     * The {@code minecraft:entity.magma_cube.squish} sound event.
     */
    public static final SoundEventDefinition ENTITY_MAGMA_CUBE_SQUISH = of(SoundEventKeys.ENTITY_MAGMA_CUBE_SQUISH);

    /**
     * The {@code minecraft:entity.magma_cube.squish_small} sound event.
     */
    public static final SoundEventDefinition ENTITY_MAGMA_CUBE_SQUISH_SMALL = of(SoundEventKeys.ENTITY_MAGMA_CUBE_SQUISH_SMALL);

    /**
     * The {@code minecraft:entity.minecart.inside} sound event.
     */
    public static final SoundEventDefinition ENTITY_MINECART_INSIDE = of(SoundEventKeys.ENTITY_MINECART_INSIDE);

    /**
     * The {@code minecraft:entity.minecart.inside.underwater} sound event.
     */
    public static final SoundEventDefinition ENTITY_MINECART_INSIDE_UNDERWATER = of(SoundEventKeys.ENTITY_MINECART_INSIDE_UNDERWATER);

    /**
     * The {@code minecraft:entity.minecart.riding} sound event.
     */
    public static final SoundEventDefinition ENTITY_MINECART_RIDING = of(SoundEventKeys.ENTITY_MINECART_RIDING);

    /**
     * The {@code minecraft:entity.mooshroom.convert} sound event.
     */
    public static final SoundEventDefinition ENTITY_MOOSHROOM_CONVERT = of(SoundEventKeys.ENTITY_MOOSHROOM_CONVERT);

    /**
     * The {@code minecraft:entity.mooshroom.eat} sound event.
     */
    public static final SoundEventDefinition ENTITY_MOOSHROOM_EAT = of(SoundEventKeys.ENTITY_MOOSHROOM_EAT);

    /**
     * The {@code minecraft:entity.mooshroom.milk} sound event.
     */
    public static final SoundEventDefinition ENTITY_MOOSHROOM_MILK = of(SoundEventKeys.ENTITY_MOOSHROOM_MILK);

    /**
     * The {@code minecraft:entity.mooshroom.shear} sound event.
     */
    public static final SoundEventDefinition ENTITY_MOOSHROOM_SHEAR = of(SoundEventKeys.ENTITY_MOOSHROOM_SHEAR);

    /**
     * The {@code minecraft:entity.mooshroom.suspicious_milk} sound event.
     */
    public static final SoundEventDefinition ENTITY_MOOSHROOM_SUSPICIOUS_MILK = of(SoundEventKeys.ENTITY_MOOSHROOM_SUSPICIOUS_MILK);

    /**
     * The {@code minecraft:entity.mule.ambient} sound event.
     */
    public static final SoundEventDefinition ENTITY_MULE_AMBIENT = of(SoundEventKeys.ENTITY_MULE_AMBIENT);

    /**
     * The {@code minecraft:entity.mule.angry} sound event.
     */
    public static final SoundEventDefinition ENTITY_MULE_ANGRY = of(SoundEventKeys.ENTITY_MULE_ANGRY);

    /**
     * The {@code minecraft:entity.mule.chest} sound event.
     */
    public static final SoundEventDefinition ENTITY_MULE_CHEST = of(SoundEventKeys.ENTITY_MULE_CHEST);

    /**
     * The {@code minecraft:entity.mule.death} sound event.
     */
    public static final SoundEventDefinition ENTITY_MULE_DEATH = of(SoundEventKeys.ENTITY_MULE_DEATH);

    /**
     * The {@code minecraft:entity.mule.eat} sound event.
     */
    public static final SoundEventDefinition ENTITY_MULE_EAT = of(SoundEventKeys.ENTITY_MULE_EAT);

    /**
     * The {@code minecraft:entity.mule.hurt} sound event.
     */
    public static final SoundEventDefinition ENTITY_MULE_HURT = of(SoundEventKeys.ENTITY_MULE_HURT);

    /**
     * The {@code minecraft:entity.mule.jump} sound event.
     */
    public static final SoundEventDefinition ENTITY_MULE_JUMP = of(SoundEventKeys.ENTITY_MULE_JUMP);

    /**
     * The {@code minecraft:entity.nautilus.ambient} sound event.
     */
    public static final SoundEventDefinition ENTITY_NAUTILUS_AMBIENT = of(SoundEventKeys.ENTITY_NAUTILUS_AMBIENT);

    /**
     * The {@code minecraft:entity.nautilus.ambient_land} sound event.
     */
    public static final SoundEventDefinition ENTITY_NAUTILUS_AMBIENT_LAND = of(SoundEventKeys.ENTITY_NAUTILUS_AMBIENT_LAND);

    /**
     * The {@code minecraft:entity.nautilus.dash} sound event.
     */
    public static final SoundEventDefinition ENTITY_NAUTILUS_DASH = of(SoundEventKeys.ENTITY_NAUTILUS_DASH);

    /**
     * The {@code minecraft:entity.nautilus.dash_land} sound event.
     */
    public static final SoundEventDefinition ENTITY_NAUTILUS_DASH_LAND = of(SoundEventKeys.ENTITY_NAUTILUS_DASH_LAND);

    /**
     * The {@code minecraft:entity.nautilus.dash_ready} sound event.
     */
    public static final SoundEventDefinition ENTITY_NAUTILUS_DASH_READY = of(SoundEventKeys.ENTITY_NAUTILUS_DASH_READY);

    /**
     * The {@code minecraft:entity.nautilus.dash_ready_land} sound event.
     */
    public static final SoundEventDefinition ENTITY_NAUTILUS_DASH_READY_LAND = of(SoundEventKeys.ENTITY_NAUTILUS_DASH_READY_LAND);

    /**
     * The {@code minecraft:entity.nautilus.death} sound event.
     */
    public static final SoundEventDefinition ENTITY_NAUTILUS_DEATH = of(SoundEventKeys.ENTITY_NAUTILUS_DEATH);

    /**
     * The {@code minecraft:entity.nautilus.death_land} sound event.
     */
    public static final SoundEventDefinition ENTITY_NAUTILUS_DEATH_LAND = of(SoundEventKeys.ENTITY_NAUTILUS_DEATH_LAND);

    /**
     * The {@code minecraft:entity.nautilus.eat} sound event.
     */
    public static final SoundEventDefinition ENTITY_NAUTILUS_EAT = of(SoundEventKeys.ENTITY_NAUTILUS_EAT);

    /**
     * The {@code minecraft:entity.nautilus.hurt} sound event.
     */
    public static final SoundEventDefinition ENTITY_NAUTILUS_HURT = of(SoundEventKeys.ENTITY_NAUTILUS_HURT);

    /**
     * The {@code minecraft:entity.nautilus.hurt_land} sound event.
     */
    public static final SoundEventDefinition ENTITY_NAUTILUS_HURT_LAND = of(SoundEventKeys.ENTITY_NAUTILUS_HURT_LAND);

    /**
     * The {@code minecraft:entity.nautilus.riding} sound event.
     */
    public static final SoundEventDefinition ENTITY_NAUTILUS_RIDING = of(SoundEventKeys.ENTITY_NAUTILUS_RIDING);

    /**
     * The {@code minecraft:entity.nautilus.swim} sound event.
     */
    public static final SoundEventDefinition ENTITY_NAUTILUS_SWIM = of(SoundEventKeys.ENTITY_NAUTILUS_SWIM);

    /**
     * The {@code minecraft:entity.ocelot.ambient} sound event.
     */
    public static final SoundEventDefinition ENTITY_OCELOT_AMBIENT = of(SoundEventKeys.ENTITY_OCELOT_AMBIENT);

    /**
     * The {@code minecraft:entity.ocelot.death} sound event.
     */
    public static final SoundEventDefinition ENTITY_OCELOT_DEATH = of(SoundEventKeys.ENTITY_OCELOT_DEATH);

    /**
     * The {@code minecraft:entity.ocelot.hurt} sound event.
     */
    public static final SoundEventDefinition ENTITY_OCELOT_HURT = of(SoundEventKeys.ENTITY_OCELOT_HURT);

    /**
     * The {@code minecraft:entity.painting.break} sound event.
     */
    public static final SoundEventDefinition ENTITY_PAINTING_BREAK = of(SoundEventKeys.ENTITY_PAINTING_BREAK);

    /**
     * The {@code minecraft:entity.painting.place} sound event.
     */
    public static final SoundEventDefinition ENTITY_PAINTING_PLACE = of(SoundEventKeys.ENTITY_PAINTING_PLACE);

    /**
     * The {@code minecraft:entity.panda.aggressive_ambient} sound event.
     */
    public static final SoundEventDefinition ENTITY_PANDA_AGGRESSIVE_AMBIENT = of(SoundEventKeys.ENTITY_PANDA_AGGRESSIVE_AMBIENT);

    /**
     * The {@code minecraft:entity.panda.ambient} sound event.
     */
    public static final SoundEventDefinition ENTITY_PANDA_AMBIENT = of(SoundEventKeys.ENTITY_PANDA_AMBIENT);

    /**
     * The {@code minecraft:entity.panda.bite} sound event.
     */
    public static final SoundEventDefinition ENTITY_PANDA_BITE = of(SoundEventKeys.ENTITY_PANDA_BITE);

    /**
     * The {@code minecraft:entity.panda.cant_breed} sound event.
     */
    public static final SoundEventDefinition ENTITY_PANDA_CANT_BREED = of(SoundEventKeys.ENTITY_PANDA_CANT_BREED);

    /**
     * The {@code minecraft:entity.panda.death} sound event.
     */
    public static final SoundEventDefinition ENTITY_PANDA_DEATH = of(SoundEventKeys.ENTITY_PANDA_DEATH);

    /**
     * The {@code minecraft:entity.panda.eat} sound event.
     */
    public static final SoundEventDefinition ENTITY_PANDA_EAT = of(SoundEventKeys.ENTITY_PANDA_EAT);

    /**
     * The {@code minecraft:entity.panda.hurt} sound event.
     */
    public static final SoundEventDefinition ENTITY_PANDA_HURT = of(SoundEventKeys.ENTITY_PANDA_HURT);

    /**
     * The {@code minecraft:entity.panda.pre_sneeze} sound event.
     */
    public static final SoundEventDefinition ENTITY_PANDA_PRE_SNEEZE = of(SoundEventKeys.ENTITY_PANDA_PRE_SNEEZE);

    /**
     * The {@code minecraft:entity.panda.sneeze} sound event.
     */
    public static final SoundEventDefinition ENTITY_PANDA_SNEEZE = of(SoundEventKeys.ENTITY_PANDA_SNEEZE);

    /**
     * The {@code minecraft:entity.panda.step} sound event.
     */
    public static final SoundEventDefinition ENTITY_PANDA_STEP = of(SoundEventKeys.ENTITY_PANDA_STEP);

    /**
     * The {@code minecraft:entity.panda.worried_ambient} sound event.
     */
    public static final SoundEventDefinition ENTITY_PANDA_WORRIED_AMBIENT = of(SoundEventKeys.ENTITY_PANDA_WORRIED_AMBIENT);

    /**
     * The {@code minecraft:entity.parched.ambient} sound event.
     */
    public static final SoundEventDefinition ENTITY_PARCHED_AMBIENT = of(SoundEventKeys.ENTITY_PARCHED_AMBIENT);

    /**
     * The {@code minecraft:entity.parched.death} sound event.
     */
    public static final SoundEventDefinition ENTITY_PARCHED_DEATH = of(SoundEventKeys.ENTITY_PARCHED_DEATH);

    /**
     * The {@code minecraft:entity.parched.hurt} sound event.
     */
    public static final SoundEventDefinition ENTITY_PARCHED_HURT = of(SoundEventKeys.ENTITY_PARCHED_HURT);

    /**
     * The {@code minecraft:entity.parched.step} sound event.
     */
    public static final SoundEventDefinition ENTITY_PARCHED_STEP = of(SoundEventKeys.ENTITY_PARCHED_STEP);

    /**
     * The {@code minecraft:entity.parrot.ambient} sound event.
     */
    public static final SoundEventDefinition ENTITY_PARROT_AMBIENT = of(SoundEventKeys.ENTITY_PARROT_AMBIENT);

    /**
     * The {@code minecraft:entity.parrot.death} sound event.
     */
    public static final SoundEventDefinition ENTITY_PARROT_DEATH = of(SoundEventKeys.ENTITY_PARROT_DEATH);

    /**
     * The {@code minecraft:entity.parrot.eat} sound event.
     */
    public static final SoundEventDefinition ENTITY_PARROT_EAT = of(SoundEventKeys.ENTITY_PARROT_EAT);

    /**
     * The {@code minecraft:entity.parrot.fly} sound event.
     */
    public static final SoundEventDefinition ENTITY_PARROT_FLY = of(SoundEventKeys.ENTITY_PARROT_FLY);

    /**
     * The {@code minecraft:entity.parrot.hurt} sound event.
     */
    public static final SoundEventDefinition ENTITY_PARROT_HURT = of(SoundEventKeys.ENTITY_PARROT_HURT);

    /**
     * The {@code minecraft:entity.parrot.imitate.blaze} sound event.
     */
    public static final SoundEventDefinition ENTITY_PARROT_IMITATE_BLAZE = of(SoundEventKeys.ENTITY_PARROT_IMITATE_BLAZE);

    /**
     * The {@code minecraft:entity.parrot.imitate.bogged} sound event.
     */
    public static final SoundEventDefinition ENTITY_PARROT_IMITATE_BOGGED = of(SoundEventKeys.ENTITY_PARROT_IMITATE_BOGGED);

    /**
     * The {@code minecraft:entity.parrot.imitate.breeze} sound event.
     */
    public static final SoundEventDefinition ENTITY_PARROT_IMITATE_BREEZE = of(SoundEventKeys.ENTITY_PARROT_IMITATE_BREEZE);

    /**
     * The {@code minecraft:entity.parrot.imitate.camel_husk} sound event.
     */
    public static final SoundEventDefinition ENTITY_PARROT_IMITATE_CAMEL_HUSK = of(SoundEventKeys.ENTITY_PARROT_IMITATE_CAMEL_HUSK);

    /**
     * The {@code minecraft:entity.parrot.imitate.creaking} sound event.
     */
    public static final SoundEventDefinition ENTITY_PARROT_IMITATE_CREAKING = of(SoundEventKeys.ENTITY_PARROT_IMITATE_CREAKING);

    /**
     * The {@code minecraft:entity.parrot.imitate.creeper} sound event.
     */
    public static final SoundEventDefinition ENTITY_PARROT_IMITATE_CREEPER = of(SoundEventKeys.ENTITY_PARROT_IMITATE_CREEPER);

    /**
     * The {@code minecraft:entity.parrot.imitate.drowned} sound event.
     */
    public static final SoundEventDefinition ENTITY_PARROT_IMITATE_DROWNED = of(SoundEventKeys.ENTITY_PARROT_IMITATE_DROWNED);

    /**
     * The {@code minecraft:entity.parrot.imitate.elder_guardian} sound event.
     */
    public static final SoundEventDefinition ENTITY_PARROT_IMITATE_ELDER_GUARDIAN = of(SoundEventKeys.ENTITY_PARROT_IMITATE_ELDER_GUARDIAN);

    /**
     * The {@code minecraft:entity.parrot.imitate.ender_dragon} sound event.
     */
    public static final SoundEventDefinition ENTITY_PARROT_IMITATE_ENDER_DRAGON = of(SoundEventKeys.ENTITY_PARROT_IMITATE_ENDER_DRAGON);

    /**
     * The {@code minecraft:entity.parrot.imitate.endermite} sound event.
     */
    public static final SoundEventDefinition ENTITY_PARROT_IMITATE_ENDERMITE = of(SoundEventKeys.ENTITY_PARROT_IMITATE_ENDERMITE);

    /**
     * The {@code minecraft:entity.parrot.imitate.evoker} sound event.
     */
    public static final SoundEventDefinition ENTITY_PARROT_IMITATE_EVOKER = of(SoundEventKeys.ENTITY_PARROT_IMITATE_EVOKER);

    /**
     * The {@code minecraft:entity.parrot.imitate.frostbite} sound event.
     */
    public static final SoundEventDefinition ENTITY_PARROT_IMITATE_FROSTBITE = of(SoundEventKeys.ENTITY_PARROT_IMITATE_FROSTBITE);

    /**
     * The {@code minecraft:entity.parrot.imitate.ghast} sound event.
     */
    public static final SoundEventDefinition ENTITY_PARROT_IMITATE_GHAST = of(SoundEventKeys.ENTITY_PARROT_IMITATE_GHAST);

    /**
     * The {@code minecraft:entity.parrot.imitate.guardian} sound event.
     */
    public static final SoundEventDefinition ENTITY_PARROT_IMITATE_GUARDIAN = of(SoundEventKeys.ENTITY_PARROT_IMITATE_GUARDIAN);

    /**
     * The {@code minecraft:entity.parrot.imitate.hoglin} sound event.
     */
    public static final SoundEventDefinition ENTITY_PARROT_IMITATE_HOGLIN = of(SoundEventKeys.ENTITY_PARROT_IMITATE_HOGLIN);

    /**
     * The {@code minecraft:entity.parrot.imitate.husk} sound event.
     */
    public static final SoundEventDefinition ENTITY_PARROT_IMITATE_HUSK = of(SoundEventKeys.ENTITY_PARROT_IMITATE_HUSK);

    /**
     * The {@code minecraft:entity.parrot.imitate.illusioner} sound event.
     */
    public static final SoundEventDefinition ENTITY_PARROT_IMITATE_ILLUSIONER = of(SoundEventKeys.ENTITY_PARROT_IMITATE_ILLUSIONER);

    /**
     * The {@code minecraft:entity.parrot.imitate.magma_cube} sound event.
     */
    public static final SoundEventDefinition ENTITY_PARROT_IMITATE_MAGMA_CUBE = of(SoundEventKeys.ENTITY_PARROT_IMITATE_MAGMA_CUBE);

    /**
     * The {@code minecraft:entity.parrot.imitate.parched} sound event.
     */
    public static final SoundEventDefinition ENTITY_PARROT_IMITATE_PARCHED = of(SoundEventKeys.ENTITY_PARROT_IMITATE_PARCHED);

    /**
     * The {@code minecraft:entity.parrot.imitate.phantom} sound event.
     */
    public static final SoundEventDefinition ENTITY_PARROT_IMITATE_PHANTOM = of(SoundEventKeys.ENTITY_PARROT_IMITATE_PHANTOM);

    /**
     * The {@code minecraft:entity.parrot.imitate.piglin} sound event.
     */
    public static final SoundEventDefinition ENTITY_PARROT_IMITATE_PIGLIN = of(SoundEventKeys.ENTITY_PARROT_IMITATE_PIGLIN);

    /**
     * The {@code minecraft:entity.parrot.imitate.piglin_brute} sound event.
     */
    public static final SoundEventDefinition ENTITY_PARROT_IMITATE_PIGLIN_BRUTE = of(SoundEventKeys.ENTITY_PARROT_IMITATE_PIGLIN_BRUTE);

    /**
     * The {@code minecraft:entity.parrot.imitate.pillager} sound event.
     */
    public static final SoundEventDefinition ENTITY_PARROT_IMITATE_PILLAGER = of(SoundEventKeys.ENTITY_PARROT_IMITATE_PILLAGER);

    /**
     * The {@code minecraft:entity.parrot.imitate.ravager} sound event.
     */
    public static final SoundEventDefinition ENTITY_PARROT_IMITATE_RAVAGER = of(SoundEventKeys.ENTITY_PARROT_IMITATE_RAVAGER);

    /**
     * The {@code minecraft:entity.parrot.imitate.shulker} sound event.
     */
    public static final SoundEventDefinition ENTITY_PARROT_IMITATE_SHULKER = of(SoundEventKeys.ENTITY_PARROT_IMITATE_SHULKER);

    /**
     * The {@code minecraft:entity.parrot.imitate.silverfish} sound event.
     */
    public static final SoundEventDefinition ENTITY_PARROT_IMITATE_SILVERFISH = of(SoundEventKeys.ENTITY_PARROT_IMITATE_SILVERFISH);

    /**
     * The {@code minecraft:entity.parrot.imitate.skeleton} sound event.
     */
    public static final SoundEventDefinition ENTITY_PARROT_IMITATE_SKELETON = of(SoundEventKeys.ENTITY_PARROT_IMITATE_SKELETON);

    /**
     * The {@code minecraft:entity.parrot.imitate.slime} sound event.
     */
    public static final SoundEventDefinition ENTITY_PARROT_IMITATE_SLIME = of(SoundEventKeys.ENTITY_PARROT_IMITATE_SLIME);

    /**
     * The {@code minecraft:entity.parrot.imitate.spider} sound event.
     */
    public static final SoundEventDefinition ENTITY_PARROT_IMITATE_SPIDER = of(SoundEventKeys.ENTITY_PARROT_IMITATE_SPIDER);

    /**
     * The {@code minecraft:entity.parrot.imitate.stray} sound event.
     */
    public static final SoundEventDefinition ENTITY_PARROT_IMITATE_STRAY = of(SoundEventKeys.ENTITY_PARROT_IMITATE_STRAY);

    /**
     * The {@code minecraft:entity.parrot.imitate.vex} sound event.
     */
    public static final SoundEventDefinition ENTITY_PARROT_IMITATE_VEX = of(SoundEventKeys.ENTITY_PARROT_IMITATE_VEX);

    /**
     * The {@code minecraft:entity.parrot.imitate.vindicator} sound event.
     */
    public static final SoundEventDefinition ENTITY_PARROT_IMITATE_VINDICATOR = of(SoundEventKeys.ENTITY_PARROT_IMITATE_VINDICATOR);

    /**
     * The {@code minecraft:entity.parrot.imitate.warden} sound event.
     */
    public static final SoundEventDefinition ENTITY_PARROT_IMITATE_WARDEN = of(SoundEventKeys.ENTITY_PARROT_IMITATE_WARDEN);

    /**
     * The {@code minecraft:entity.parrot.imitate.witch} sound event.
     */
    public static final SoundEventDefinition ENTITY_PARROT_IMITATE_WITCH = of(SoundEventKeys.ENTITY_PARROT_IMITATE_WITCH);

    /**
     * The {@code minecraft:entity.parrot.imitate.wither} sound event.
     */
    public static final SoundEventDefinition ENTITY_PARROT_IMITATE_WITHER = of(SoundEventKeys.ENTITY_PARROT_IMITATE_WITHER);

    /**
     * The {@code minecraft:entity.parrot.imitate.wither_skeleton} sound event.
     */
    public static final SoundEventDefinition ENTITY_PARROT_IMITATE_WITHER_SKELETON = of(SoundEventKeys.ENTITY_PARROT_IMITATE_WITHER_SKELETON);

    /**
     * The {@code minecraft:entity.parrot.imitate.zoglin} sound event.
     */
    public static final SoundEventDefinition ENTITY_PARROT_IMITATE_ZOGLIN = of(SoundEventKeys.ENTITY_PARROT_IMITATE_ZOGLIN);

    /**
     * The {@code minecraft:entity.parrot.imitate.zombie} sound event.
     */
    public static final SoundEventDefinition ENTITY_PARROT_IMITATE_ZOMBIE = of(SoundEventKeys.ENTITY_PARROT_IMITATE_ZOMBIE);

    /**
     * The {@code minecraft:entity.parrot.imitate.zombie_horse} sound event.
     */
    public static final SoundEventDefinition ENTITY_PARROT_IMITATE_ZOMBIE_HORSE = of(SoundEventKeys.ENTITY_PARROT_IMITATE_ZOMBIE_HORSE);

    /**
     * The {@code minecraft:entity.parrot.imitate.zombie_nautilus} sound event.
     */
    public static final SoundEventDefinition ENTITY_PARROT_IMITATE_ZOMBIE_NAUTILUS = of(SoundEventKeys.ENTITY_PARROT_IMITATE_ZOMBIE_NAUTILUS);

    /**
     * The {@code minecraft:entity.parrot.imitate.zombie_villager} sound event.
     */
    public static final SoundEventDefinition ENTITY_PARROT_IMITATE_ZOMBIE_VILLAGER = of(SoundEventKeys.ENTITY_PARROT_IMITATE_ZOMBIE_VILLAGER);

    /**
     * The {@code minecraft:entity.parrot.step} sound event.
     */
    public static final SoundEventDefinition ENTITY_PARROT_STEP = of(SoundEventKeys.ENTITY_PARROT_STEP);

    /**
     * The {@code minecraft:entity.phantom.ambient} sound event.
     */
    public static final SoundEventDefinition ENTITY_PHANTOM_AMBIENT = of(SoundEventKeys.ENTITY_PHANTOM_AMBIENT);

    /**
     * The {@code minecraft:entity.phantom.bite} sound event.
     */
    public static final SoundEventDefinition ENTITY_PHANTOM_BITE = of(SoundEventKeys.ENTITY_PHANTOM_BITE);

    /**
     * The {@code minecraft:entity.phantom.death} sound event.
     */
    public static final SoundEventDefinition ENTITY_PHANTOM_DEATH = of(SoundEventKeys.ENTITY_PHANTOM_DEATH);

    /**
     * The {@code minecraft:entity.phantom.flap} sound event.
     */
    public static final SoundEventDefinition ENTITY_PHANTOM_FLAP = of(SoundEventKeys.ENTITY_PHANTOM_FLAP);

    /**
     * The {@code minecraft:entity.phantom.hurt} sound event.
     */
    public static final SoundEventDefinition ENTITY_PHANTOM_HURT = of(SoundEventKeys.ENTITY_PHANTOM_HURT);

    /**
     * The {@code minecraft:entity.phantom.swoop} sound event.
     */
    public static final SoundEventDefinition ENTITY_PHANTOM_SWOOP = of(SoundEventKeys.ENTITY_PHANTOM_SWOOP);

    /**
     * The {@code minecraft:entity.pig.ambient} sound event.
     */
    public static final SoundEventDefinition ENTITY_PIG_AMBIENT = of(SoundEventKeys.ENTITY_PIG_AMBIENT);

    /**
     * The {@code minecraft:entity.pig.death} sound event.
     */
    public static final SoundEventDefinition ENTITY_PIG_DEATH = of(SoundEventKeys.ENTITY_PIG_DEATH);

    /**
     * The {@code minecraft:entity.pig.eat} sound event.
     */
    public static final SoundEventDefinition ENTITY_PIG_EAT = of(SoundEventKeys.ENTITY_PIG_EAT);

    /**
     * The {@code minecraft:entity.pig.hurt} sound event.
     */
    public static final SoundEventDefinition ENTITY_PIG_HURT = of(SoundEventKeys.ENTITY_PIG_HURT);

    /**
     * The {@code minecraft:entity.pig.saddle} sound event.
     */
    public static final SoundEventDefinition ENTITY_PIG_SADDLE = of(SoundEventKeys.ENTITY_PIG_SADDLE);

    /**
     * The {@code minecraft:entity.pig.step} sound event.
     */
    public static final SoundEventDefinition ENTITY_PIG_STEP = of(SoundEventKeys.ENTITY_PIG_STEP);

    /**
     * The {@code minecraft:entity.pig_big.ambient} sound event.
     */
    public static final SoundEventDefinition ENTITY_PIG_BIG_AMBIENT = of(SoundEventKeys.ENTITY_PIG_BIG_AMBIENT);

    /**
     * The {@code minecraft:entity.pig_big.death} sound event.
     */
    public static final SoundEventDefinition ENTITY_PIG_BIG_DEATH = of(SoundEventKeys.ENTITY_PIG_BIG_DEATH);

    /**
     * The {@code minecraft:entity.pig_big.eat} sound event.
     */
    public static final SoundEventDefinition ENTITY_PIG_BIG_EAT = of(SoundEventKeys.ENTITY_PIG_BIG_EAT);

    /**
     * The {@code minecraft:entity.pig_big.hurt} sound event.
     */
    public static final SoundEventDefinition ENTITY_PIG_BIG_HURT = of(SoundEventKeys.ENTITY_PIG_BIG_HURT);

    /**
     * The {@code minecraft:entity.pig_mini.ambient} sound event.
     */
    public static final SoundEventDefinition ENTITY_PIG_MINI_AMBIENT = of(SoundEventKeys.ENTITY_PIG_MINI_AMBIENT);

    /**
     * The {@code minecraft:entity.pig_mini.death} sound event.
     */
    public static final SoundEventDefinition ENTITY_PIG_MINI_DEATH = of(SoundEventKeys.ENTITY_PIG_MINI_DEATH);

    /**
     * The {@code minecraft:entity.pig_mini.eat} sound event.
     */
    public static final SoundEventDefinition ENTITY_PIG_MINI_EAT = of(SoundEventKeys.ENTITY_PIG_MINI_EAT);

    /**
     * The {@code minecraft:entity.pig_mini.hurt} sound event.
     */
    public static final SoundEventDefinition ENTITY_PIG_MINI_HURT = of(SoundEventKeys.ENTITY_PIG_MINI_HURT);

    /**
     * The {@code minecraft:entity.piglin.admiring_item} sound event.
     */
    public static final SoundEventDefinition ENTITY_PIGLIN_ADMIRING_ITEM = of(SoundEventKeys.ENTITY_PIGLIN_ADMIRING_ITEM);

    /**
     * The {@code minecraft:entity.piglin.ambient} sound event.
     */
    public static final SoundEventDefinition ENTITY_PIGLIN_AMBIENT = of(SoundEventKeys.ENTITY_PIGLIN_AMBIENT);

    /**
     * The {@code minecraft:entity.piglin.angry} sound event.
     */
    public static final SoundEventDefinition ENTITY_PIGLIN_ANGRY = of(SoundEventKeys.ENTITY_PIGLIN_ANGRY);

    /**
     * The {@code minecraft:entity.piglin.celebrate} sound event.
     */
    public static final SoundEventDefinition ENTITY_PIGLIN_CELEBRATE = of(SoundEventKeys.ENTITY_PIGLIN_CELEBRATE);

    /**
     * The {@code minecraft:entity.piglin.converted_to_zombified} sound event.
     */
    public static final SoundEventDefinition ENTITY_PIGLIN_CONVERTED_TO_ZOMBIFIED = of(SoundEventKeys.ENTITY_PIGLIN_CONVERTED_TO_ZOMBIFIED);

    /**
     * The {@code minecraft:entity.piglin.death} sound event.
     */
    public static final SoundEventDefinition ENTITY_PIGLIN_DEATH = of(SoundEventKeys.ENTITY_PIGLIN_DEATH);

    /**
     * The {@code minecraft:entity.piglin.hurt} sound event.
     */
    public static final SoundEventDefinition ENTITY_PIGLIN_HURT = of(SoundEventKeys.ENTITY_PIGLIN_HURT);

    /**
     * The {@code minecraft:entity.piglin.jealous} sound event.
     */
    public static final SoundEventDefinition ENTITY_PIGLIN_JEALOUS = of(SoundEventKeys.ENTITY_PIGLIN_JEALOUS);

    /**
     * The {@code minecraft:entity.piglin.retreat} sound event.
     */
    public static final SoundEventDefinition ENTITY_PIGLIN_RETREAT = of(SoundEventKeys.ENTITY_PIGLIN_RETREAT);

    /**
     * The {@code minecraft:entity.piglin.step} sound event.
     */
    public static final SoundEventDefinition ENTITY_PIGLIN_STEP = of(SoundEventKeys.ENTITY_PIGLIN_STEP);

    /**
     * The {@code minecraft:entity.piglin_brute.ambient} sound event.
     */
    public static final SoundEventDefinition ENTITY_PIGLIN_BRUTE_AMBIENT = of(SoundEventKeys.ENTITY_PIGLIN_BRUTE_AMBIENT);

    /**
     * The {@code minecraft:entity.piglin_brute.angry} sound event.
     */
    public static final SoundEventDefinition ENTITY_PIGLIN_BRUTE_ANGRY = of(SoundEventKeys.ENTITY_PIGLIN_BRUTE_ANGRY);

    /**
     * The {@code minecraft:entity.piglin_brute.converted_to_zombified} sound event.
     */
    public static final SoundEventDefinition ENTITY_PIGLIN_BRUTE_CONVERTED_TO_ZOMBIFIED = of(SoundEventKeys.ENTITY_PIGLIN_BRUTE_CONVERTED_TO_ZOMBIFIED);

    /**
     * The {@code minecraft:entity.piglin_brute.death} sound event.
     */
    public static final SoundEventDefinition ENTITY_PIGLIN_BRUTE_DEATH = of(SoundEventKeys.ENTITY_PIGLIN_BRUTE_DEATH);

    /**
     * The {@code minecraft:entity.piglin_brute.hurt} sound event.
     */
    public static final SoundEventDefinition ENTITY_PIGLIN_BRUTE_HURT = of(SoundEventKeys.ENTITY_PIGLIN_BRUTE_HURT);

    /**
     * The {@code minecraft:entity.piglin_brute.step} sound event.
     */
    public static final SoundEventDefinition ENTITY_PIGLIN_BRUTE_STEP = of(SoundEventKeys.ENTITY_PIGLIN_BRUTE_STEP);

    /**
     * The {@code minecraft:entity.pillager.ambient} sound event.
     */
    public static final SoundEventDefinition ENTITY_PILLAGER_AMBIENT = of(SoundEventKeys.ENTITY_PILLAGER_AMBIENT);

    /**
     * The {@code minecraft:entity.pillager.celebrate} sound event.
     */
    public static final SoundEventDefinition ENTITY_PILLAGER_CELEBRATE = of(SoundEventKeys.ENTITY_PILLAGER_CELEBRATE);

    /**
     * The {@code minecraft:entity.pillager.death} sound event.
     */
    public static final SoundEventDefinition ENTITY_PILLAGER_DEATH = of(SoundEventKeys.ENTITY_PILLAGER_DEATH);

    /**
     * The {@code minecraft:entity.pillager.hurt} sound event.
     */
    public static final SoundEventDefinition ENTITY_PILLAGER_HURT = of(SoundEventKeys.ENTITY_PILLAGER_HURT);

    /**
     * The {@code minecraft:entity.player.attack.crit} sound event.
     */
    public static final SoundEventDefinition ENTITY_PLAYER_ATTACK_CRIT = of(SoundEventKeys.ENTITY_PLAYER_ATTACK_CRIT);

    /**
     * The {@code minecraft:entity.player.attack.knockback} sound event.
     */
    public static final SoundEventDefinition ENTITY_PLAYER_ATTACK_KNOCKBACK = of(SoundEventKeys.ENTITY_PLAYER_ATTACK_KNOCKBACK);

    /**
     * The {@code minecraft:entity.player.attack.nodamage} sound event.
     */
    public static final SoundEventDefinition ENTITY_PLAYER_ATTACK_NODAMAGE = of(SoundEventKeys.ENTITY_PLAYER_ATTACK_NODAMAGE);

    /**
     * The {@code minecraft:entity.player.attack.strong} sound event.
     */
    public static final SoundEventDefinition ENTITY_PLAYER_ATTACK_STRONG = of(SoundEventKeys.ENTITY_PLAYER_ATTACK_STRONG);

    /**
     * The {@code minecraft:entity.player.attack.sweep} sound event.
     */
    public static final SoundEventDefinition ENTITY_PLAYER_ATTACK_SWEEP = of(SoundEventKeys.ENTITY_PLAYER_ATTACK_SWEEP);

    /**
     * The {@code minecraft:entity.player.attack.weak} sound event.
     */
    public static final SoundEventDefinition ENTITY_PLAYER_ATTACK_WEAK = of(SoundEventKeys.ENTITY_PLAYER_ATTACK_WEAK);

    /**
     * The {@code minecraft:entity.player.big_fall} sound event.
     */
    public static final SoundEventDefinition ENTITY_PLAYER_BIG_FALL = of(SoundEventKeys.ENTITY_PLAYER_BIG_FALL);

    /**
     * The {@code minecraft:entity.player.breath} sound event.
     */
    public static final SoundEventDefinition ENTITY_PLAYER_BREATH = of(SoundEventKeys.ENTITY_PLAYER_BREATH);

    /**
     * The {@code minecraft:entity.player.burp} sound event.
     */
    public static final SoundEventDefinition ENTITY_PLAYER_BURP = of(SoundEventKeys.ENTITY_PLAYER_BURP);

    /**
     * The {@code minecraft:entity.player.death} sound event.
     */
    public static final SoundEventDefinition ENTITY_PLAYER_DEATH = of(SoundEventKeys.ENTITY_PLAYER_DEATH);

    /**
     * The {@code minecraft:entity.player.hurt} sound event.
     */
    public static final SoundEventDefinition ENTITY_PLAYER_HURT = of(SoundEventKeys.ENTITY_PLAYER_HURT);

    /**
     * The {@code minecraft:entity.player.hurt_drown} sound event.
     */
    public static final SoundEventDefinition ENTITY_PLAYER_HURT_DROWN = of(SoundEventKeys.ENTITY_PLAYER_HURT_DROWN);

    /**
     * The {@code minecraft:entity.player.hurt_freeze} sound event.
     */
    public static final SoundEventDefinition ENTITY_PLAYER_HURT_FREEZE = of(SoundEventKeys.ENTITY_PLAYER_HURT_FREEZE);

    /**
     * The {@code minecraft:entity.player.hurt_on_fire} sound event.
     */
    public static final SoundEventDefinition ENTITY_PLAYER_HURT_ON_FIRE = of(SoundEventKeys.ENTITY_PLAYER_HURT_ON_FIRE);

    /**
     * The {@code minecraft:entity.player.hurt_sweet_berry_bush} sound event.
     */
    public static final SoundEventDefinition ENTITY_PLAYER_HURT_SWEET_BERRY_BUSH = of(SoundEventKeys.ENTITY_PLAYER_HURT_SWEET_BERRY_BUSH);

    /**
     * The {@code minecraft:entity.player.levelup} sound event.
     */
    public static final SoundEventDefinition ENTITY_PLAYER_LEVELUP = of(SoundEventKeys.ENTITY_PLAYER_LEVELUP);

    /**
     * The {@code minecraft:entity.player.small_fall} sound event.
     */
    public static final SoundEventDefinition ENTITY_PLAYER_SMALL_FALL = of(SoundEventKeys.ENTITY_PLAYER_SMALL_FALL);

    /**
     * The {@code minecraft:entity.player.splash} sound event.
     */
    public static final SoundEventDefinition ENTITY_PLAYER_SPLASH = of(SoundEventKeys.ENTITY_PLAYER_SPLASH);

    /**
     * The {@code minecraft:entity.player.splash.high_speed} sound event.
     */
    public static final SoundEventDefinition ENTITY_PLAYER_SPLASH_HIGH_SPEED = of(SoundEventKeys.ENTITY_PLAYER_SPLASH_HIGH_SPEED);

    /**
     * The {@code minecraft:entity.player.swim} sound event.
     */
    public static final SoundEventDefinition ENTITY_PLAYER_SWIM = of(SoundEventKeys.ENTITY_PLAYER_SWIM);

    /**
     * The {@code minecraft:entity.player.teleport} sound event.
     */
    public static final SoundEventDefinition ENTITY_PLAYER_TELEPORT = of(SoundEventKeys.ENTITY_PLAYER_TELEPORT);

    /**
     * The {@code minecraft:entity.polar_bear.ambient} sound event.
     */
    public static final SoundEventDefinition ENTITY_POLAR_BEAR_AMBIENT = of(SoundEventKeys.ENTITY_POLAR_BEAR_AMBIENT);

    /**
     * The {@code minecraft:entity.polar_bear.ambient_baby} sound event.
     */
    public static final SoundEventDefinition ENTITY_POLAR_BEAR_AMBIENT_BABY = of(SoundEventKeys.ENTITY_POLAR_BEAR_AMBIENT_BABY);

    /**
     * The {@code minecraft:entity.polar_bear.death} sound event.
     */
    public static final SoundEventDefinition ENTITY_POLAR_BEAR_DEATH = of(SoundEventKeys.ENTITY_POLAR_BEAR_DEATH);

    /**
     * The {@code minecraft:entity.polar_bear.hurt} sound event.
     */
    public static final SoundEventDefinition ENTITY_POLAR_BEAR_HURT = of(SoundEventKeys.ENTITY_POLAR_BEAR_HURT);

    /**
     * The {@code minecraft:entity.polar_bear.step} sound event.
     */
    public static final SoundEventDefinition ENTITY_POLAR_BEAR_STEP = of(SoundEventKeys.ENTITY_POLAR_BEAR_STEP);

    /**
     * The {@code minecraft:entity.polar_bear.warning} sound event.
     */
    public static final SoundEventDefinition ENTITY_POLAR_BEAR_WARNING = of(SoundEventKeys.ENTITY_POLAR_BEAR_WARNING);

    /**
     * The {@code minecraft:entity.puffer_fish.blow_out} sound event.
     */
    public static final SoundEventDefinition ENTITY_PUFFER_FISH_BLOW_OUT = of(SoundEventKeys.ENTITY_PUFFER_FISH_BLOW_OUT);

    /**
     * The {@code minecraft:entity.puffer_fish.blow_up} sound event.
     */
    public static final SoundEventDefinition ENTITY_PUFFER_FISH_BLOW_UP = of(SoundEventKeys.ENTITY_PUFFER_FISH_BLOW_UP);

    /**
     * The {@code minecraft:entity.puffer_fish.death} sound event.
     */
    public static final SoundEventDefinition ENTITY_PUFFER_FISH_DEATH = of(SoundEventKeys.ENTITY_PUFFER_FISH_DEATH);

    /**
     * The {@code minecraft:entity.puffer_fish.flop} sound event.
     */
    public static final SoundEventDefinition ENTITY_PUFFER_FISH_FLOP = of(SoundEventKeys.ENTITY_PUFFER_FISH_FLOP);

    /**
     * The {@code minecraft:entity.puffer_fish.hurt} sound event.
     */
    public static final SoundEventDefinition ENTITY_PUFFER_FISH_HURT = of(SoundEventKeys.ENTITY_PUFFER_FISH_HURT);

    /**
     * The {@code minecraft:entity.puffer_fish.sting} sound event.
     */
    public static final SoundEventDefinition ENTITY_PUFFER_FISH_STING = of(SoundEventKeys.ENTITY_PUFFER_FISH_STING);

    /**
     * The {@code minecraft:entity.rabbit.ambient} sound event.
     */
    public static final SoundEventDefinition ENTITY_RABBIT_AMBIENT = of(SoundEventKeys.ENTITY_RABBIT_AMBIENT);

    /**
     * The {@code minecraft:entity.rabbit.attack} sound event.
     */
    public static final SoundEventDefinition ENTITY_RABBIT_ATTACK = of(SoundEventKeys.ENTITY_RABBIT_ATTACK);

    /**
     * The {@code minecraft:entity.rabbit.death} sound event.
     */
    public static final SoundEventDefinition ENTITY_RABBIT_DEATH = of(SoundEventKeys.ENTITY_RABBIT_DEATH);

    /**
     * The {@code minecraft:entity.rabbit.hurt} sound event.
     */
    public static final SoundEventDefinition ENTITY_RABBIT_HURT = of(SoundEventKeys.ENTITY_RABBIT_HURT);

    /**
     * The {@code minecraft:entity.rabbit.jump} sound event.
     */
    public static final SoundEventDefinition ENTITY_RABBIT_JUMP = of(SoundEventKeys.ENTITY_RABBIT_JUMP);

    /**
     * The {@code minecraft:entity.ravager.ambient} sound event.
     */
    public static final SoundEventDefinition ENTITY_RAVAGER_AMBIENT = of(SoundEventKeys.ENTITY_RAVAGER_AMBIENT);

    /**
     * The {@code minecraft:entity.ravager.attack} sound event.
     */
    public static final SoundEventDefinition ENTITY_RAVAGER_ATTACK = of(SoundEventKeys.ENTITY_RAVAGER_ATTACK);

    /**
     * The {@code minecraft:entity.ravager.celebrate} sound event.
     */
    public static final SoundEventDefinition ENTITY_RAVAGER_CELEBRATE = of(SoundEventKeys.ENTITY_RAVAGER_CELEBRATE);

    /**
     * The {@code minecraft:entity.ravager.death} sound event.
     */
    public static final SoundEventDefinition ENTITY_RAVAGER_DEATH = of(SoundEventKeys.ENTITY_RAVAGER_DEATH);

    /**
     * The {@code minecraft:entity.ravager.hurt} sound event.
     */
    public static final SoundEventDefinition ENTITY_RAVAGER_HURT = of(SoundEventKeys.ENTITY_RAVAGER_HURT);

    /**
     * The {@code minecraft:entity.ravager.roar} sound event.
     */
    public static final SoundEventDefinition ENTITY_RAVAGER_ROAR = of(SoundEventKeys.ENTITY_RAVAGER_ROAR);

    /**
     * The {@code minecraft:entity.ravager.step} sound event.
     */
    public static final SoundEventDefinition ENTITY_RAVAGER_STEP = of(SoundEventKeys.ENTITY_RAVAGER_STEP);

    /**
     * The {@code minecraft:entity.ravager.stunned} sound event.
     */
    public static final SoundEventDefinition ENTITY_RAVAGER_STUNNED = of(SoundEventKeys.ENTITY_RAVAGER_STUNNED);

    /**
     * The {@code minecraft:entity.salmon.ambient} sound event.
     */
    public static final SoundEventDefinition ENTITY_SALMON_AMBIENT = of(SoundEventKeys.ENTITY_SALMON_AMBIENT);

    /**
     * The {@code minecraft:entity.salmon.death} sound event.
     */
    public static final SoundEventDefinition ENTITY_SALMON_DEATH = of(SoundEventKeys.ENTITY_SALMON_DEATH);

    /**
     * The {@code minecraft:entity.salmon.flop} sound event.
     */
    public static final SoundEventDefinition ENTITY_SALMON_FLOP = of(SoundEventKeys.ENTITY_SALMON_FLOP);

    /**
     * The {@code minecraft:entity.salmon.hurt} sound event.
     */
    public static final SoundEventDefinition ENTITY_SALMON_HURT = of(SoundEventKeys.ENTITY_SALMON_HURT);

    /**
     * The {@code minecraft:entity.sheep.ambient} sound event.
     */
    public static final SoundEventDefinition ENTITY_SHEEP_AMBIENT = of(SoundEventKeys.ENTITY_SHEEP_AMBIENT);

    /**
     * The {@code minecraft:entity.sheep.death} sound event.
     */
    public static final SoundEventDefinition ENTITY_SHEEP_DEATH = of(SoundEventKeys.ENTITY_SHEEP_DEATH);

    /**
     * The {@code minecraft:entity.sheep.hurt} sound event.
     */
    public static final SoundEventDefinition ENTITY_SHEEP_HURT = of(SoundEventKeys.ENTITY_SHEEP_HURT);

    /**
     * The {@code minecraft:entity.sheep.shear} sound event.
     */
    public static final SoundEventDefinition ENTITY_SHEEP_SHEAR = of(SoundEventKeys.ENTITY_SHEEP_SHEAR);

    /**
     * The {@code minecraft:entity.sheep.step} sound event.
     */
    public static final SoundEventDefinition ENTITY_SHEEP_STEP = of(SoundEventKeys.ENTITY_SHEEP_STEP);

    /**
     * The {@code minecraft:entity.shulker.ambient} sound event.
     */
    public static final SoundEventDefinition ENTITY_SHULKER_AMBIENT = of(SoundEventKeys.ENTITY_SHULKER_AMBIENT);

    /**
     * The {@code minecraft:entity.shulker.close} sound event.
     */
    public static final SoundEventDefinition ENTITY_SHULKER_CLOSE = of(SoundEventKeys.ENTITY_SHULKER_CLOSE);

    /**
     * The {@code minecraft:entity.shulker.death} sound event.
     */
    public static final SoundEventDefinition ENTITY_SHULKER_DEATH = of(SoundEventKeys.ENTITY_SHULKER_DEATH);

    /**
     * The {@code minecraft:entity.shulker.hurt} sound event.
     */
    public static final SoundEventDefinition ENTITY_SHULKER_HURT = of(SoundEventKeys.ENTITY_SHULKER_HURT);

    /**
     * The {@code minecraft:entity.shulker.hurt_closed} sound event.
     */
    public static final SoundEventDefinition ENTITY_SHULKER_HURT_CLOSED = of(SoundEventKeys.ENTITY_SHULKER_HURT_CLOSED);

    /**
     * The {@code minecraft:entity.shulker.open} sound event.
     */
    public static final SoundEventDefinition ENTITY_SHULKER_OPEN = of(SoundEventKeys.ENTITY_SHULKER_OPEN);

    /**
     * The {@code minecraft:entity.shulker.shoot} sound event.
     */
    public static final SoundEventDefinition ENTITY_SHULKER_SHOOT = of(SoundEventKeys.ENTITY_SHULKER_SHOOT);

    /**
     * The {@code minecraft:entity.shulker.teleport} sound event.
     */
    public static final SoundEventDefinition ENTITY_SHULKER_TELEPORT = of(SoundEventKeys.ENTITY_SHULKER_TELEPORT);

    /**
     * The {@code minecraft:entity.shulker_bullet.hit} sound event.
     */
    public static final SoundEventDefinition ENTITY_SHULKER_BULLET_HIT = of(SoundEventKeys.ENTITY_SHULKER_BULLET_HIT);

    /**
     * The {@code minecraft:entity.shulker_bullet.hurt} sound event.
     */
    public static final SoundEventDefinition ENTITY_SHULKER_BULLET_HURT = of(SoundEventKeys.ENTITY_SHULKER_BULLET_HURT);

    /**
     * The {@code minecraft:entity.silverfish.ambient} sound event.
     */
    public static final SoundEventDefinition ENTITY_SILVERFISH_AMBIENT = of(SoundEventKeys.ENTITY_SILVERFISH_AMBIENT);

    /**
     * The {@code minecraft:entity.silverfish.death} sound event.
     */
    public static final SoundEventDefinition ENTITY_SILVERFISH_DEATH = of(SoundEventKeys.ENTITY_SILVERFISH_DEATH);

    /**
     * The {@code minecraft:entity.silverfish.hurt} sound event.
     */
    public static final SoundEventDefinition ENTITY_SILVERFISH_HURT = of(SoundEventKeys.ENTITY_SILVERFISH_HURT);

    /**
     * The {@code minecraft:entity.silverfish.step} sound event.
     */
    public static final SoundEventDefinition ENTITY_SILVERFISH_STEP = of(SoundEventKeys.ENTITY_SILVERFISH_STEP);

    /**
     * The {@code minecraft:entity.skeleton.ambient} sound event.
     */
    public static final SoundEventDefinition ENTITY_SKELETON_AMBIENT = of(SoundEventKeys.ENTITY_SKELETON_AMBIENT);

    /**
     * The {@code minecraft:entity.skeleton.converted_to_stray} sound event.
     */
    public static final SoundEventDefinition ENTITY_SKELETON_CONVERTED_TO_STRAY = of(SoundEventKeys.ENTITY_SKELETON_CONVERTED_TO_STRAY);

    /**
     * The {@code minecraft:entity.skeleton.death} sound event.
     */
    public static final SoundEventDefinition ENTITY_SKELETON_DEATH = of(SoundEventKeys.ENTITY_SKELETON_DEATH);

    /**
     * The {@code minecraft:entity.skeleton.hurt} sound event.
     */
    public static final SoundEventDefinition ENTITY_SKELETON_HURT = of(SoundEventKeys.ENTITY_SKELETON_HURT);

    /**
     * The {@code minecraft:entity.skeleton.shoot} sound event.
     */
    public static final SoundEventDefinition ENTITY_SKELETON_SHOOT = of(SoundEventKeys.ENTITY_SKELETON_SHOOT);

    /**
     * The {@code minecraft:entity.skeleton.step} sound event.
     */
    public static final SoundEventDefinition ENTITY_SKELETON_STEP = of(SoundEventKeys.ENTITY_SKELETON_STEP);

    /**
     * The {@code minecraft:entity.skeleton_horse.ambient} sound event.
     */
    public static final SoundEventDefinition ENTITY_SKELETON_HORSE_AMBIENT = of(SoundEventKeys.ENTITY_SKELETON_HORSE_AMBIENT);

    /**
     * The {@code minecraft:entity.skeleton_horse.ambient_water} sound event.
     */
    public static final SoundEventDefinition ENTITY_SKELETON_HORSE_AMBIENT_WATER = of(SoundEventKeys.ENTITY_SKELETON_HORSE_AMBIENT_WATER);

    /**
     * The {@code minecraft:entity.skeleton_horse.death} sound event.
     */
    public static final SoundEventDefinition ENTITY_SKELETON_HORSE_DEATH = of(SoundEventKeys.ENTITY_SKELETON_HORSE_DEATH);

    /**
     * The {@code minecraft:entity.skeleton_horse.gallop_water} sound event.
     */
    public static final SoundEventDefinition ENTITY_SKELETON_HORSE_GALLOP_WATER = of(SoundEventKeys.ENTITY_SKELETON_HORSE_GALLOP_WATER);

    /**
     * The {@code minecraft:entity.skeleton_horse.hurt} sound event.
     */
    public static final SoundEventDefinition ENTITY_SKELETON_HORSE_HURT = of(SoundEventKeys.ENTITY_SKELETON_HORSE_HURT);

    /**
     * The {@code minecraft:entity.skeleton_horse.jump_water} sound event.
     */
    public static final SoundEventDefinition ENTITY_SKELETON_HORSE_JUMP_WATER = of(SoundEventKeys.ENTITY_SKELETON_HORSE_JUMP_WATER);

    /**
     * The {@code minecraft:entity.skeleton_horse.step_water} sound event.
     */
    public static final SoundEventDefinition ENTITY_SKELETON_HORSE_STEP_WATER = of(SoundEventKeys.ENTITY_SKELETON_HORSE_STEP_WATER);

    /**
     * The {@code minecraft:entity.skeleton_horse.swim} sound event.
     */
    public static final SoundEventDefinition ENTITY_SKELETON_HORSE_SWIM = of(SoundEventKeys.ENTITY_SKELETON_HORSE_SWIM);

    /**
     * The {@code minecraft:entity.slime.attack} sound event.
     */
    public static final SoundEventDefinition ENTITY_SLIME_ATTACK = of(SoundEventKeys.ENTITY_SLIME_ATTACK);

    /**
     * The {@code minecraft:entity.slime.death} sound event.
     */
    public static final SoundEventDefinition ENTITY_SLIME_DEATH = of(SoundEventKeys.ENTITY_SLIME_DEATH);

    /**
     * The {@code minecraft:entity.slime.death_small} sound event.
     */
    public static final SoundEventDefinition ENTITY_SLIME_DEATH_SMALL = of(SoundEventKeys.ENTITY_SLIME_DEATH_SMALL);

    /**
     * The {@code minecraft:entity.slime.hurt} sound event.
     */
    public static final SoundEventDefinition ENTITY_SLIME_HURT = of(SoundEventKeys.ENTITY_SLIME_HURT);

    /**
     * The {@code minecraft:entity.slime.hurt_small} sound event.
     */
    public static final SoundEventDefinition ENTITY_SLIME_HURT_SMALL = of(SoundEventKeys.ENTITY_SLIME_HURT_SMALL);

    /**
     * The {@code minecraft:entity.slime.jump} sound event.
     */
    public static final SoundEventDefinition ENTITY_SLIME_JUMP = of(SoundEventKeys.ENTITY_SLIME_JUMP);

    /**
     * The {@code minecraft:entity.slime.jump_small} sound event.
     */
    public static final SoundEventDefinition ENTITY_SLIME_JUMP_SMALL = of(SoundEventKeys.ENTITY_SLIME_JUMP_SMALL);

    /**
     * The {@code minecraft:entity.slime.squish} sound event.
     */
    public static final SoundEventDefinition ENTITY_SLIME_SQUISH = of(SoundEventKeys.ENTITY_SLIME_SQUISH);

    /**
     * The {@code minecraft:entity.slime.squish_small} sound event.
     */
    public static final SoundEventDefinition ENTITY_SLIME_SQUISH_SMALL = of(SoundEventKeys.ENTITY_SLIME_SQUISH_SMALL);

    /**
     * The {@code minecraft:entity.small_sulfur_cube.death} sound event.
     */
    public static final SoundEventDefinition ENTITY_SMALL_SULFUR_CUBE_DEATH = of(SoundEventKeys.ENTITY_SMALL_SULFUR_CUBE_DEATH);

    /**
     * The {@code minecraft:entity.small_sulfur_cube.eat} sound event.
     */
    public static final SoundEventDefinition ENTITY_SMALL_SULFUR_CUBE_EAT = of(SoundEventKeys.ENTITY_SMALL_SULFUR_CUBE_EAT);

    /**
     * The {@code minecraft:entity.small_sulfur_cube.hurt} sound event.
     */
    public static final SoundEventDefinition ENTITY_SMALL_SULFUR_CUBE_HURT = of(SoundEventKeys.ENTITY_SMALL_SULFUR_CUBE_HURT);

    /**
     * The {@code minecraft:entity.small_sulfur_cube.jump} sound event.
     */
    public static final SoundEventDefinition ENTITY_SMALL_SULFUR_CUBE_JUMP = of(SoundEventKeys.ENTITY_SMALL_SULFUR_CUBE_JUMP);

    /**
     * The {@code minecraft:entity.small_sulfur_cube.squish} sound event.
     */
    public static final SoundEventDefinition ENTITY_SMALL_SULFUR_CUBE_SQUISH = of(SoundEventKeys.ENTITY_SMALL_SULFUR_CUBE_SQUISH);

    /**
     * The {@code minecraft:entity.sniffer.death} sound event.
     */
    public static final SoundEventDefinition ENTITY_SNIFFER_DEATH = of(SoundEventKeys.ENTITY_SNIFFER_DEATH);

    /**
     * The {@code minecraft:entity.sniffer.digging} sound event.
     */
    public static final SoundEventDefinition ENTITY_SNIFFER_DIGGING = of(SoundEventKeys.ENTITY_SNIFFER_DIGGING);

    /**
     * The {@code minecraft:entity.sniffer.digging_stop} sound event.
     */
    public static final SoundEventDefinition ENTITY_SNIFFER_DIGGING_STOP = of(SoundEventKeys.ENTITY_SNIFFER_DIGGING_STOP);

    /**
     * The {@code minecraft:entity.sniffer.drop_seed} sound event.
     */
    public static final SoundEventDefinition ENTITY_SNIFFER_DROP_SEED = of(SoundEventKeys.ENTITY_SNIFFER_DROP_SEED);

    /**
     * The {@code minecraft:entity.sniffer.eat} sound event.
     */
    public static final SoundEventDefinition ENTITY_SNIFFER_EAT = of(SoundEventKeys.ENTITY_SNIFFER_EAT);

    /**
     * The {@code minecraft:entity.sniffer.happy} sound event.
     */
    public static final SoundEventDefinition ENTITY_SNIFFER_HAPPY = of(SoundEventKeys.ENTITY_SNIFFER_HAPPY);

    /**
     * The {@code minecraft:entity.sniffer.hurt} sound event.
     */
    public static final SoundEventDefinition ENTITY_SNIFFER_HURT = of(SoundEventKeys.ENTITY_SNIFFER_HURT);

    /**
     * The {@code minecraft:entity.sniffer.idle} sound event.
     */
    public static final SoundEventDefinition ENTITY_SNIFFER_IDLE = of(SoundEventKeys.ENTITY_SNIFFER_IDLE);

    /**
     * The {@code minecraft:entity.sniffer.scenting} sound event.
     */
    public static final SoundEventDefinition ENTITY_SNIFFER_SCENTING = of(SoundEventKeys.ENTITY_SNIFFER_SCENTING);

    /**
     * The {@code minecraft:entity.sniffer.searching} sound event.
     */
    public static final SoundEventDefinition ENTITY_SNIFFER_SEARCHING = of(SoundEventKeys.ENTITY_SNIFFER_SEARCHING);

    /**
     * The {@code minecraft:entity.sniffer.sniffing} sound event.
     */
    public static final SoundEventDefinition ENTITY_SNIFFER_SNIFFING = of(SoundEventKeys.ENTITY_SNIFFER_SNIFFING);

    /**
     * The {@code minecraft:entity.sniffer.step} sound event.
     */
    public static final SoundEventDefinition ENTITY_SNIFFER_STEP = of(SoundEventKeys.ENTITY_SNIFFER_STEP);

    /**
     * The {@code minecraft:entity.snow_golem.ambient} sound event.
     */
    public static final SoundEventDefinition ENTITY_SNOW_GOLEM_AMBIENT = of(SoundEventKeys.ENTITY_SNOW_GOLEM_AMBIENT);

    /**
     * The {@code minecraft:entity.snow_golem.death} sound event.
     */
    public static final SoundEventDefinition ENTITY_SNOW_GOLEM_DEATH = of(SoundEventKeys.ENTITY_SNOW_GOLEM_DEATH);

    /**
     * The {@code minecraft:entity.snow_golem.hurt} sound event.
     */
    public static final SoundEventDefinition ENTITY_SNOW_GOLEM_HURT = of(SoundEventKeys.ENTITY_SNOW_GOLEM_HURT);

    /**
     * The {@code minecraft:entity.snow_golem.shear} sound event.
     */
    public static final SoundEventDefinition ENTITY_SNOW_GOLEM_SHEAR = of(SoundEventKeys.ENTITY_SNOW_GOLEM_SHEAR);

    /**
     * The {@code minecraft:entity.snow_golem.shoot} sound event.
     */
    public static final SoundEventDefinition ENTITY_SNOW_GOLEM_SHOOT = of(SoundEventKeys.ENTITY_SNOW_GOLEM_SHOOT);

    /**
     * The {@code minecraft:entity.snowball.throw} sound event.
     */
    public static final SoundEventDefinition ENTITY_SNOWBALL_THROW = of(SoundEventKeys.ENTITY_SNOWBALL_THROW);

    /**
     * The {@code minecraft:entity.spider.ambient} sound event.
     */
    public static final SoundEventDefinition ENTITY_SPIDER_AMBIENT = of(SoundEventKeys.ENTITY_SPIDER_AMBIENT);

    /**
     * The {@code minecraft:entity.spider.death} sound event.
     */
    public static final SoundEventDefinition ENTITY_SPIDER_DEATH = of(SoundEventKeys.ENTITY_SPIDER_DEATH);

    /**
     * The {@code minecraft:entity.spider.hurt} sound event.
     */
    public static final SoundEventDefinition ENTITY_SPIDER_HURT = of(SoundEventKeys.ENTITY_SPIDER_HURT);

    /**
     * The {@code minecraft:entity.spider.step} sound event.
     */
    public static final SoundEventDefinition ENTITY_SPIDER_STEP = of(SoundEventKeys.ENTITY_SPIDER_STEP);

    /**
     * The {@code minecraft:entity.splash_potion.break} sound event.
     */
    public static final SoundEventDefinition ENTITY_SPLASH_POTION_BREAK = of(SoundEventKeys.ENTITY_SPLASH_POTION_BREAK);

    /**
     * The {@code minecraft:entity.splash_potion.throw} sound event.
     */
    public static final SoundEventDefinition ENTITY_SPLASH_POTION_THROW = of(SoundEventKeys.ENTITY_SPLASH_POTION_THROW);

    /**
     * The {@code minecraft:entity.squid.ambient} sound event.
     */
    public static final SoundEventDefinition ENTITY_SQUID_AMBIENT = of(SoundEventKeys.ENTITY_SQUID_AMBIENT);

    /**
     * The {@code minecraft:entity.squid.death} sound event.
     */
    public static final SoundEventDefinition ENTITY_SQUID_DEATH = of(SoundEventKeys.ENTITY_SQUID_DEATH);

    /**
     * The {@code minecraft:entity.squid.hurt} sound event.
     */
    public static final SoundEventDefinition ENTITY_SQUID_HURT = of(SoundEventKeys.ENTITY_SQUID_HURT);

    /**
     * The {@code minecraft:entity.squid.squirt} sound event.
     */
    public static final SoundEventDefinition ENTITY_SQUID_SQUIRT = of(SoundEventKeys.ENTITY_SQUID_SQUIRT);

    /**
     * The {@code minecraft:entity.stray.ambient} sound event.
     */
    public static final SoundEventDefinition ENTITY_STRAY_AMBIENT = of(SoundEventKeys.ENTITY_STRAY_AMBIENT);

    /**
     * The {@code minecraft:entity.stray.death} sound event.
     */
    public static final SoundEventDefinition ENTITY_STRAY_DEATH = of(SoundEventKeys.ENTITY_STRAY_DEATH);

    /**
     * The {@code minecraft:entity.stray.hurt} sound event.
     */
    public static final SoundEventDefinition ENTITY_STRAY_HURT = of(SoundEventKeys.ENTITY_STRAY_HURT);

    /**
     * The {@code minecraft:entity.stray.step} sound event.
     */
    public static final SoundEventDefinition ENTITY_STRAY_STEP = of(SoundEventKeys.ENTITY_STRAY_STEP);

    /**
     * The {@code minecraft:entity.strider.ambient} sound event.
     */
    public static final SoundEventDefinition ENTITY_STRIDER_AMBIENT = of(SoundEventKeys.ENTITY_STRIDER_AMBIENT);

    /**
     * The {@code minecraft:entity.strider.death} sound event.
     */
    public static final SoundEventDefinition ENTITY_STRIDER_DEATH = of(SoundEventKeys.ENTITY_STRIDER_DEATH);

    /**
     * The {@code minecraft:entity.strider.eat} sound event.
     */
    public static final SoundEventDefinition ENTITY_STRIDER_EAT = of(SoundEventKeys.ENTITY_STRIDER_EAT);

    /**
     * The {@code minecraft:entity.strider.happy} sound event.
     */
    public static final SoundEventDefinition ENTITY_STRIDER_HAPPY = of(SoundEventKeys.ENTITY_STRIDER_HAPPY);

    /**
     * The {@code minecraft:entity.strider.hurt} sound event.
     */
    public static final SoundEventDefinition ENTITY_STRIDER_HURT = of(SoundEventKeys.ENTITY_STRIDER_HURT);

    /**
     * The {@code minecraft:entity.strider.retreat} sound event.
     */
    public static final SoundEventDefinition ENTITY_STRIDER_RETREAT = of(SoundEventKeys.ENTITY_STRIDER_RETREAT);

    /**
     * The {@code minecraft:entity.strider.saddle} sound event.
     */
    public static final SoundEventDefinition ENTITY_STRIDER_SADDLE = of(SoundEventKeys.ENTITY_STRIDER_SADDLE);

    /**
     * The {@code minecraft:entity.strider.step} sound event.
     */
    public static final SoundEventDefinition ENTITY_STRIDER_STEP = of(SoundEventKeys.ENTITY_STRIDER_STEP);

    /**
     * The {@code minecraft:entity.strider.step_lava} sound event.
     */
    public static final SoundEventDefinition ENTITY_STRIDER_STEP_LAVA = of(SoundEventKeys.ENTITY_STRIDER_STEP_LAVA);

    /**
     * The {@code minecraft:entity.sulfur_cube.absorb} sound event.
     */
    public static final SoundEventDefinition ENTITY_SULFUR_CUBE_ABSORB = of(SoundEventKeys.ENTITY_SULFUR_CUBE_ABSORB);

    /**
     * The {@code minecraft:entity.sulfur_cube.bounce} sound event.
     */
    public static final SoundEventDefinition ENTITY_SULFUR_CUBE_BOUNCE = of(SoundEventKeys.ENTITY_SULFUR_CUBE_BOUNCE);

    /**
     * The {@code minecraft:entity.sulfur_cube.bouncy.hit} sound event.
     */
    public static final SoundEventDefinition ENTITY_SULFUR_CUBE_BOUNCY_HIT = of(SoundEventKeys.ENTITY_SULFUR_CUBE_BOUNCY_HIT);

    /**
     * The {@code minecraft:entity.sulfur_cube.bouncy.push} sound event.
     */
    public static final SoundEventDefinition ENTITY_SULFUR_CUBE_BOUNCY_PUSH = of(SoundEventKeys.ENTITY_SULFUR_CUBE_BOUNCY_PUSH);

    /**
     * The {@code minecraft:entity.sulfur_cube.death} sound event.
     */
    public static final SoundEventDefinition ENTITY_SULFUR_CUBE_DEATH = of(SoundEventKeys.ENTITY_SULFUR_CUBE_DEATH);

    /**
     * The {@code minecraft:entity.sulfur_cube.eject} sound event.
     */
    public static final SoundEventDefinition ENTITY_SULFUR_CUBE_EJECT = of(SoundEventKeys.ENTITY_SULFUR_CUBE_EJECT);

    /**
     * The {@code minecraft:entity.sulfur_cube.explosive.hit} sound event.
     */
    public static final SoundEventDefinition ENTITY_SULFUR_CUBE_EXPLOSIVE_HIT = of(SoundEventKeys.ENTITY_SULFUR_CUBE_EXPLOSIVE_HIT);

    /**
     * The {@code minecraft:entity.sulfur_cube.explosive.push} sound event.
     */
    public static final SoundEventDefinition ENTITY_SULFUR_CUBE_EXPLOSIVE_PUSH = of(SoundEventKeys.ENTITY_SULFUR_CUBE_EXPLOSIVE_PUSH);

    /**
     * The {@code minecraft:entity.sulfur_cube.fast_flat.hit} sound event.
     */
    public static final SoundEventDefinition ENTITY_SULFUR_CUBE_FAST_FLAT_HIT = of(SoundEventKeys.ENTITY_SULFUR_CUBE_FAST_FLAT_HIT);

    /**
     * The {@code minecraft:entity.sulfur_cube.fast_flat.push} sound event.
     */
    public static final SoundEventDefinition ENTITY_SULFUR_CUBE_FAST_FLAT_PUSH = of(SoundEventKeys.ENTITY_SULFUR_CUBE_FAST_FLAT_PUSH);

    /**
     * The {@code minecraft:entity.sulfur_cube.fast_sliding.hit} sound event.
     */
    public static final SoundEventDefinition ENTITY_SULFUR_CUBE_FAST_SLIDING_HIT = of(SoundEventKeys.ENTITY_SULFUR_CUBE_FAST_SLIDING_HIT);

    /**
     * The {@code minecraft:entity.sulfur_cube.fast_sliding.push} sound event.
     */
    public static final SoundEventDefinition ENTITY_SULFUR_CUBE_FAST_SLIDING_PUSH = of(SoundEventKeys.ENTITY_SULFUR_CUBE_FAST_SLIDING_PUSH);

    /**
     * The {@code minecraft:entity.sulfur_cube.high_resistance.hit} sound event.
     */
    public static final SoundEventDefinition ENTITY_SULFUR_CUBE_HIGH_RESISTANCE_HIT = of(SoundEventKeys.ENTITY_SULFUR_CUBE_HIGH_RESISTANCE_HIT);

    /**
     * The {@code minecraft:entity.sulfur_cube.high_resistance.push} sound event.
     */
    public static final SoundEventDefinition ENTITY_SULFUR_CUBE_HIGH_RESISTANCE_PUSH = of(SoundEventKeys.ENTITY_SULFUR_CUBE_HIGH_RESISTANCE_PUSH);

    /**
     * The {@code minecraft:entity.sulfur_cube.hot.hit} sound event.
     */
    public static final SoundEventDefinition ENTITY_SULFUR_CUBE_HOT_HIT = of(SoundEventKeys.ENTITY_SULFUR_CUBE_HOT_HIT);

    /**
     * The {@code minecraft:entity.sulfur_cube.hot.push} sound event.
     */
    public static final SoundEventDefinition ENTITY_SULFUR_CUBE_HOT_PUSH = of(SoundEventKeys.ENTITY_SULFUR_CUBE_HOT_PUSH);

    /**
     * The {@code minecraft:entity.sulfur_cube.hurt} sound event.
     */
    public static final SoundEventDefinition ENTITY_SULFUR_CUBE_HURT = of(SoundEventKeys.ENTITY_SULFUR_CUBE_HURT);

    /**
     * The {@code minecraft:entity.sulfur_cube.jump} sound event.
     */
    public static final SoundEventDefinition ENTITY_SULFUR_CUBE_JUMP = of(SoundEventKeys.ENTITY_SULFUR_CUBE_JUMP);

    /**
     * The {@code minecraft:entity.sulfur_cube.light.hit} sound event.
     */
    public static final SoundEventDefinition ENTITY_SULFUR_CUBE_LIGHT_HIT = of(SoundEventKeys.ENTITY_SULFUR_CUBE_LIGHT_HIT);

    /**
     * The {@code minecraft:entity.sulfur_cube.light.push} sound event.
     */
    public static final SoundEventDefinition ENTITY_SULFUR_CUBE_LIGHT_PUSH = of(SoundEventKeys.ENTITY_SULFUR_CUBE_LIGHT_PUSH);

    /**
     * The {@code minecraft:entity.sulfur_cube.regular.hit} sound event.
     */
    public static final SoundEventDefinition ENTITY_SULFUR_CUBE_REGULAR_HIT = of(SoundEventKeys.ENTITY_SULFUR_CUBE_REGULAR_HIT);

    /**
     * The {@code minecraft:entity.sulfur_cube.regular.push} sound event.
     */
    public static final SoundEventDefinition ENTITY_SULFUR_CUBE_REGULAR_PUSH = of(SoundEventKeys.ENTITY_SULFUR_CUBE_REGULAR_PUSH);

    /**
     * The {@code minecraft:entity.sulfur_cube.slow_bouncy.hit} sound event.
     */
    public static final SoundEventDefinition ENTITY_SULFUR_CUBE_SLOW_BOUNCY_HIT = of(SoundEventKeys.ENTITY_SULFUR_CUBE_SLOW_BOUNCY_HIT);

    /**
     * The {@code minecraft:entity.sulfur_cube.slow_bouncy.push} sound event.
     */
    public static final SoundEventDefinition ENTITY_SULFUR_CUBE_SLOW_BOUNCY_PUSH = of(SoundEventKeys.ENTITY_SULFUR_CUBE_SLOW_BOUNCY_PUSH);

    /**
     * The {@code minecraft:entity.sulfur_cube.slow_flat.hit} sound event.
     */
    public static final SoundEventDefinition ENTITY_SULFUR_CUBE_SLOW_FLAT_HIT = of(SoundEventKeys.ENTITY_SULFUR_CUBE_SLOW_FLAT_HIT);

    /**
     * The {@code minecraft:entity.sulfur_cube.slow_flat.push} sound event.
     */
    public static final SoundEventDefinition ENTITY_SULFUR_CUBE_SLOW_FLAT_PUSH = of(SoundEventKeys.ENTITY_SULFUR_CUBE_SLOW_FLAT_PUSH);

    /**
     * The {@code minecraft:entity.sulfur_cube.slow_sliding.hit} sound event.
     */
    public static final SoundEventDefinition ENTITY_SULFUR_CUBE_SLOW_SLIDING_HIT = of(SoundEventKeys.ENTITY_SULFUR_CUBE_SLOW_SLIDING_HIT);

    /**
     * The {@code minecraft:entity.sulfur_cube.slow_sliding.push} sound event.
     */
    public static final SoundEventDefinition ENTITY_SULFUR_CUBE_SLOW_SLIDING_PUSH = of(SoundEventKeys.ENTITY_SULFUR_CUBE_SLOW_SLIDING_PUSH);

    /**
     * The {@code minecraft:entity.sulfur_cube.squish} sound event.
     */
    public static final SoundEventDefinition ENTITY_SULFUR_CUBE_SQUISH = of(SoundEventKeys.ENTITY_SULFUR_CUBE_SQUISH);

    /**
     * The {@code minecraft:entity.sulfur_cube.sticky.hit} sound event.
     */
    public static final SoundEventDefinition ENTITY_SULFUR_CUBE_STICKY_HIT = of(SoundEventKeys.ENTITY_SULFUR_CUBE_STICKY_HIT);

    /**
     * The {@code minecraft:entity.sulfur_cube.sticky.push} sound event.
     */
    public static final SoundEventDefinition ENTITY_SULFUR_CUBE_STICKY_PUSH = of(SoundEventKeys.ENTITY_SULFUR_CUBE_STICKY_PUSH);

    /**
     * The {@code minecraft:entity.tadpole.death} sound event.
     */
    public static final SoundEventDefinition ENTITY_TADPOLE_DEATH = of(SoundEventKeys.ENTITY_TADPOLE_DEATH);

    /**
     * The {@code minecraft:entity.tadpole.flop} sound event.
     */
    public static final SoundEventDefinition ENTITY_TADPOLE_FLOP = of(SoundEventKeys.ENTITY_TADPOLE_FLOP);

    /**
     * The {@code minecraft:entity.tadpole.grow_up} sound event.
     */
    public static final SoundEventDefinition ENTITY_TADPOLE_GROW_UP = of(SoundEventKeys.ENTITY_TADPOLE_GROW_UP);

    /**
     * The {@code minecraft:entity.tadpole.hurt} sound event.
     */
    public static final SoundEventDefinition ENTITY_TADPOLE_HURT = of(SoundEventKeys.ENTITY_TADPOLE_HURT);

    /**
     * The {@code minecraft:entity.tnt.primed} sound event.
     */
    public static final SoundEventDefinition ENTITY_TNT_PRIMED = of(SoundEventKeys.ENTITY_TNT_PRIMED);

    /**
     * The {@code minecraft:entity.tropical_fish.ambient} sound event.
     */
    public static final SoundEventDefinition ENTITY_TROPICAL_FISH_AMBIENT = of(SoundEventKeys.ENTITY_TROPICAL_FISH_AMBIENT);

    /**
     * The {@code minecraft:entity.tropical_fish.death} sound event.
     */
    public static final SoundEventDefinition ENTITY_TROPICAL_FISH_DEATH = of(SoundEventKeys.ENTITY_TROPICAL_FISH_DEATH);

    /**
     * The {@code minecraft:entity.tropical_fish.flop} sound event.
     */
    public static final SoundEventDefinition ENTITY_TROPICAL_FISH_FLOP = of(SoundEventKeys.ENTITY_TROPICAL_FISH_FLOP);

    /**
     * The {@code minecraft:entity.tropical_fish.hurt} sound event.
     */
    public static final SoundEventDefinition ENTITY_TROPICAL_FISH_HURT = of(SoundEventKeys.ENTITY_TROPICAL_FISH_HURT);

    /**
     * The {@code minecraft:entity.turtle.ambient_land} sound event.
     */
    public static final SoundEventDefinition ENTITY_TURTLE_AMBIENT_LAND = of(SoundEventKeys.ENTITY_TURTLE_AMBIENT_LAND);

    /**
     * The {@code minecraft:entity.turtle.death} sound event.
     */
    public static final SoundEventDefinition ENTITY_TURTLE_DEATH = of(SoundEventKeys.ENTITY_TURTLE_DEATH);

    /**
     * The {@code minecraft:entity.turtle.death_baby} sound event.
     */
    public static final SoundEventDefinition ENTITY_TURTLE_DEATH_BABY = of(SoundEventKeys.ENTITY_TURTLE_DEATH_BABY);

    /**
     * The {@code minecraft:entity.turtle.egg_break} sound event.
     */
    public static final SoundEventDefinition ENTITY_TURTLE_EGG_BREAK = of(SoundEventKeys.ENTITY_TURTLE_EGG_BREAK);

    /**
     * The {@code minecraft:entity.turtle.egg_crack} sound event.
     */
    public static final SoundEventDefinition ENTITY_TURTLE_EGG_CRACK = of(SoundEventKeys.ENTITY_TURTLE_EGG_CRACK);

    /**
     * The {@code minecraft:entity.turtle.egg_hatch} sound event.
     */
    public static final SoundEventDefinition ENTITY_TURTLE_EGG_HATCH = of(SoundEventKeys.ENTITY_TURTLE_EGG_HATCH);

    /**
     * The {@code minecraft:entity.turtle.hurt} sound event.
     */
    public static final SoundEventDefinition ENTITY_TURTLE_HURT = of(SoundEventKeys.ENTITY_TURTLE_HURT);

    /**
     * The {@code minecraft:entity.turtle.hurt_baby} sound event.
     */
    public static final SoundEventDefinition ENTITY_TURTLE_HURT_BABY = of(SoundEventKeys.ENTITY_TURTLE_HURT_BABY);

    /**
     * The {@code minecraft:entity.turtle.lay_egg} sound event.
     */
    public static final SoundEventDefinition ENTITY_TURTLE_LAY_EGG = of(SoundEventKeys.ENTITY_TURTLE_LAY_EGG);

    /**
     * The {@code minecraft:entity.turtle.shamble} sound event.
     */
    public static final SoundEventDefinition ENTITY_TURTLE_SHAMBLE = of(SoundEventKeys.ENTITY_TURTLE_SHAMBLE);

    /**
     * The {@code minecraft:entity.turtle.shamble_baby} sound event.
     */
    public static final SoundEventDefinition ENTITY_TURTLE_SHAMBLE_BABY = of(SoundEventKeys.ENTITY_TURTLE_SHAMBLE_BABY);

    /**
     * The {@code minecraft:entity.turtle.swim} sound event.
     */
    public static final SoundEventDefinition ENTITY_TURTLE_SWIM = of(SoundEventKeys.ENTITY_TURTLE_SWIM);

    /**
     * The {@code minecraft:entity.vex.ambient} sound event.
     */
    public static final SoundEventDefinition ENTITY_VEX_AMBIENT = of(SoundEventKeys.ENTITY_VEX_AMBIENT);

    /**
     * The {@code minecraft:entity.vex.charge} sound event.
     */
    public static final SoundEventDefinition ENTITY_VEX_CHARGE = of(SoundEventKeys.ENTITY_VEX_CHARGE);

    /**
     * The {@code minecraft:entity.vex.death} sound event.
     */
    public static final SoundEventDefinition ENTITY_VEX_DEATH = of(SoundEventKeys.ENTITY_VEX_DEATH);

    /**
     * The {@code minecraft:entity.vex.hurt} sound event.
     */
    public static final SoundEventDefinition ENTITY_VEX_HURT = of(SoundEventKeys.ENTITY_VEX_HURT);

    /**
     * The {@code minecraft:entity.villager.ambient} sound event.
     */
    public static final SoundEventDefinition ENTITY_VILLAGER_AMBIENT = of(SoundEventKeys.ENTITY_VILLAGER_AMBIENT);

    /**
     * The {@code minecraft:entity.villager.celebrate} sound event.
     */
    public static final SoundEventDefinition ENTITY_VILLAGER_CELEBRATE = of(SoundEventKeys.ENTITY_VILLAGER_CELEBRATE);

    /**
     * The {@code minecraft:entity.villager.death} sound event.
     */
    public static final SoundEventDefinition ENTITY_VILLAGER_DEATH = of(SoundEventKeys.ENTITY_VILLAGER_DEATH);

    /**
     * The {@code minecraft:entity.villager.hurt} sound event.
     */
    public static final SoundEventDefinition ENTITY_VILLAGER_HURT = of(SoundEventKeys.ENTITY_VILLAGER_HURT);

    /**
     * The {@code minecraft:entity.villager.no} sound event.
     */
    public static final SoundEventDefinition ENTITY_VILLAGER_NO = of(SoundEventKeys.ENTITY_VILLAGER_NO);

    /**
     * The {@code minecraft:entity.villager.trade} sound event.
     */
    public static final SoundEventDefinition ENTITY_VILLAGER_TRADE = of(SoundEventKeys.ENTITY_VILLAGER_TRADE);

    /**
     * The {@code minecraft:entity.villager.work_armorer} sound event.
     */
    public static final SoundEventDefinition ENTITY_VILLAGER_WORK_ARMORER = of(SoundEventKeys.ENTITY_VILLAGER_WORK_ARMORER);

    /**
     * The {@code minecraft:entity.villager.work_butcher} sound event.
     */
    public static final SoundEventDefinition ENTITY_VILLAGER_WORK_BUTCHER = of(SoundEventKeys.ENTITY_VILLAGER_WORK_BUTCHER);

    /**
     * The {@code minecraft:entity.villager.work_cartographer} sound event.
     */
    public static final SoundEventDefinition ENTITY_VILLAGER_WORK_CARTOGRAPHER = of(SoundEventKeys.ENTITY_VILLAGER_WORK_CARTOGRAPHER);

    /**
     * The {@code minecraft:entity.villager.work_cleric} sound event.
     */
    public static final SoundEventDefinition ENTITY_VILLAGER_WORK_CLERIC = of(SoundEventKeys.ENTITY_VILLAGER_WORK_CLERIC);

    /**
     * The {@code minecraft:entity.villager.work_farmer} sound event.
     */
    public static final SoundEventDefinition ENTITY_VILLAGER_WORK_FARMER = of(SoundEventKeys.ENTITY_VILLAGER_WORK_FARMER);

    /**
     * The {@code minecraft:entity.villager.work_fisherman} sound event.
     */
    public static final SoundEventDefinition ENTITY_VILLAGER_WORK_FISHERMAN = of(SoundEventKeys.ENTITY_VILLAGER_WORK_FISHERMAN);

    /**
     * The {@code minecraft:entity.villager.work_fletcher} sound event.
     */
    public static final SoundEventDefinition ENTITY_VILLAGER_WORK_FLETCHER = of(SoundEventKeys.ENTITY_VILLAGER_WORK_FLETCHER);

    /**
     * The {@code minecraft:entity.villager.work_leatherworker} sound event.
     */
    public static final SoundEventDefinition ENTITY_VILLAGER_WORK_LEATHERWORKER = of(SoundEventKeys.ENTITY_VILLAGER_WORK_LEATHERWORKER);

    /**
     * The {@code minecraft:entity.villager.work_librarian} sound event.
     */
    public static final SoundEventDefinition ENTITY_VILLAGER_WORK_LIBRARIAN = of(SoundEventKeys.ENTITY_VILLAGER_WORK_LIBRARIAN);

    /**
     * The {@code minecraft:entity.villager.work_mason} sound event.
     */
    public static final SoundEventDefinition ENTITY_VILLAGER_WORK_MASON = of(SoundEventKeys.ENTITY_VILLAGER_WORK_MASON);

    /**
     * The {@code minecraft:entity.villager.work_shepherd} sound event.
     */
    public static final SoundEventDefinition ENTITY_VILLAGER_WORK_SHEPHERD = of(SoundEventKeys.ENTITY_VILLAGER_WORK_SHEPHERD);

    /**
     * The {@code minecraft:entity.villager.work_toolsmith} sound event.
     */
    public static final SoundEventDefinition ENTITY_VILLAGER_WORK_TOOLSMITH = of(SoundEventKeys.ENTITY_VILLAGER_WORK_TOOLSMITH);

    /**
     * The {@code minecraft:entity.villager.work_weaponsmith} sound event.
     */
    public static final SoundEventDefinition ENTITY_VILLAGER_WORK_WEAPONSMITH = of(SoundEventKeys.ENTITY_VILLAGER_WORK_WEAPONSMITH);

    /**
     * The {@code minecraft:entity.villager.yes} sound event.
     */
    public static final SoundEventDefinition ENTITY_VILLAGER_YES = of(SoundEventKeys.ENTITY_VILLAGER_YES);

    /**
     * The {@code minecraft:entity.vindicator.ambient} sound event.
     */
    public static final SoundEventDefinition ENTITY_VINDICATOR_AMBIENT = of(SoundEventKeys.ENTITY_VINDICATOR_AMBIENT);

    /**
     * The {@code minecraft:entity.vindicator.celebrate} sound event.
     */
    public static final SoundEventDefinition ENTITY_VINDICATOR_CELEBRATE = of(SoundEventKeys.ENTITY_VINDICATOR_CELEBRATE);

    /**
     * The {@code minecraft:entity.vindicator.death} sound event.
     */
    public static final SoundEventDefinition ENTITY_VINDICATOR_DEATH = of(SoundEventKeys.ENTITY_VINDICATOR_DEATH);

    /**
     * The {@code minecraft:entity.vindicator.hurt} sound event.
     */
    public static final SoundEventDefinition ENTITY_VINDICATOR_HURT = of(SoundEventKeys.ENTITY_VINDICATOR_HURT);

    /**
     * The {@code minecraft:entity.wandering_trader.ambient} sound event.
     */
    public static final SoundEventDefinition ENTITY_WANDERING_TRADER_AMBIENT = of(SoundEventKeys.ENTITY_WANDERING_TRADER_AMBIENT);

    /**
     * The {@code minecraft:entity.wandering_trader.death} sound event.
     */
    public static final SoundEventDefinition ENTITY_WANDERING_TRADER_DEATH = of(SoundEventKeys.ENTITY_WANDERING_TRADER_DEATH);

    /**
     * The {@code minecraft:entity.wandering_trader.disappeared} sound event.
     */
    public static final SoundEventDefinition ENTITY_WANDERING_TRADER_DISAPPEARED = of(SoundEventKeys.ENTITY_WANDERING_TRADER_DISAPPEARED);

    /**
     * The {@code minecraft:entity.wandering_trader.drink_milk} sound event.
     */
    public static final SoundEventDefinition ENTITY_WANDERING_TRADER_DRINK_MILK = of(SoundEventKeys.ENTITY_WANDERING_TRADER_DRINK_MILK);

    /**
     * The {@code minecraft:entity.wandering_trader.drink_potion} sound event.
     */
    public static final SoundEventDefinition ENTITY_WANDERING_TRADER_DRINK_POTION = of(SoundEventKeys.ENTITY_WANDERING_TRADER_DRINK_POTION);

    /**
     * The {@code minecraft:entity.wandering_trader.hurt} sound event.
     */
    public static final SoundEventDefinition ENTITY_WANDERING_TRADER_HURT = of(SoundEventKeys.ENTITY_WANDERING_TRADER_HURT);

    /**
     * The {@code minecraft:entity.wandering_trader.no} sound event.
     */
    public static final SoundEventDefinition ENTITY_WANDERING_TRADER_NO = of(SoundEventKeys.ENTITY_WANDERING_TRADER_NO);

    /**
     * The {@code minecraft:entity.wandering_trader.reappeared} sound event.
     */
    public static final SoundEventDefinition ENTITY_WANDERING_TRADER_REAPPEARED = of(SoundEventKeys.ENTITY_WANDERING_TRADER_REAPPEARED);

    /**
     * The {@code minecraft:entity.wandering_trader.trade} sound event.
     */
    public static final SoundEventDefinition ENTITY_WANDERING_TRADER_TRADE = of(SoundEventKeys.ENTITY_WANDERING_TRADER_TRADE);

    /**
     * The {@code minecraft:entity.wandering_trader.yes} sound event.
     */
    public static final SoundEventDefinition ENTITY_WANDERING_TRADER_YES = of(SoundEventKeys.ENTITY_WANDERING_TRADER_YES);

    /**
     * The {@code minecraft:entity.warden.agitated} sound event.
     */
    public static final SoundEventDefinition ENTITY_WARDEN_AGITATED = of(SoundEventKeys.ENTITY_WARDEN_AGITATED);

    /**
     * The {@code minecraft:entity.warden.ambient} sound event.
     */
    public static final SoundEventDefinition ENTITY_WARDEN_AMBIENT = of(SoundEventKeys.ENTITY_WARDEN_AMBIENT);

    /**
     * The {@code minecraft:entity.warden.angry} sound event.
     */
    public static final SoundEventDefinition ENTITY_WARDEN_ANGRY = of(SoundEventKeys.ENTITY_WARDEN_ANGRY);

    /**
     * The {@code minecraft:entity.warden.attack_impact} sound event.
     */
    public static final SoundEventDefinition ENTITY_WARDEN_ATTACK_IMPACT = of(SoundEventKeys.ENTITY_WARDEN_ATTACK_IMPACT);

    /**
     * The {@code minecraft:entity.warden.death} sound event.
     */
    public static final SoundEventDefinition ENTITY_WARDEN_DEATH = of(SoundEventKeys.ENTITY_WARDEN_DEATH);

    /**
     * The {@code minecraft:entity.warden.dig} sound event.
     */
    public static final SoundEventDefinition ENTITY_WARDEN_DIG = of(SoundEventKeys.ENTITY_WARDEN_DIG);

    /**
     * The {@code minecraft:entity.warden.emerge} sound event.
     */
    public static final SoundEventDefinition ENTITY_WARDEN_EMERGE = of(SoundEventKeys.ENTITY_WARDEN_EMERGE);

    /**
     * The {@code minecraft:entity.warden.heartbeat} sound event.
     */
    public static final SoundEventDefinition ENTITY_WARDEN_HEARTBEAT = of(SoundEventKeys.ENTITY_WARDEN_HEARTBEAT);

    /**
     * The {@code minecraft:entity.warden.hurt} sound event.
     */
    public static final SoundEventDefinition ENTITY_WARDEN_HURT = of(SoundEventKeys.ENTITY_WARDEN_HURT);

    /**
     * The {@code minecraft:entity.warden.listening} sound event.
     */
    public static final SoundEventDefinition ENTITY_WARDEN_LISTENING = of(SoundEventKeys.ENTITY_WARDEN_LISTENING);

    /**
     * The {@code minecraft:entity.warden.listening_angry} sound event.
     */
    public static final SoundEventDefinition ENTITY_WARDEN_LISTENING_ANGRY = of(SoundEventKeys.ENTITY_WARDEN_LISTENING_ANGRY);

    /**
     * The {@code minecraft:entity.warden.nearby_close} sound event.
     */
    public static final SoundEventDefinition ENTITY_WARDEN_NEARBY_CLOSE = of(SoundEventKeys.ENTITY_WARDEN_NEARBY_CLOSE);

    /**
     * The {@code minecraft:entity.warden.nearby_closer} sound event.
     */
    public static final SoundEventDefinition ENTITY_WARDEN_NEARBY_CLOSER = of(SoundEventKeys.ENTITY_WARDEN_NEARBY_CLOSER);

    /**
     * The {@code minecraft:entity.warden.nearby_closest} sound event.
     */
    public static final SoundEventDefinition ENTITY_WARDEN_NEARBY_CLOSEST = of(SoundEventKeys.ENTITY_WARDEN_NEARBY_CLOSEST);

    /**
     * The {@code minecraft:entity.warden.roar} sound event.
     */
    public static final SoundEventDefinition ENTITY_WARDEN_ROAR = of(SoundEventKeys.ENTITY_WARDEN_ROAR);

    /**
     * The {@code minecraft:entity.warden.sniff} sound event.
     */
    public static final SoundEventDefinition ENTITY_WARDEN_SNIFF = of(SoundEventKeys.ENTITY_WARDEN_SNIFF);

    /**
     * The {@code minecraft:entity.warden.sonic_boom} sound event.
     */
    public static final SoundEventDefinition ENTITY_WARDEN_SONIC_BOOM = of(SoundEventKeys.ENTITY_WARDEN_SONIC_BOOM);

    /**
     * The {@code minecraft:entity.warden.sonic_charge} sound event.
     */
    public static final SoundEventDefinition ENTITY_WARDEN_SONIC_CHARGE = of(SoundEventKeys.ENTITY_WARDEN_SONIC_CHARGE);

    /**
     * The {@code minecraft:entity.warden.step} sound event.
     */
    public static final SoundEventDefinition ENTITY_WARDEN_STEP = of(SoundEventKeys.ENTITY_WARDEN_STEP);

    /**
     * The {@code minecraft:entity.warden.tendril_clicks} sound event.
     */
    public static final SoundEventDefinition ENTITY_WARDEN_TENDRIL_CLICKS = of(SoundEventKeys.ENTITY_WARDEN_TENDRIL_CLICKS);

    /**
     * The {@code minecraft:entity.wind_charge.throw} sound event.
     */
    public static final SoundEventDefinition ENTITY_WIND_CHARGE_THROW = of(SoundEventKeys.ENTITY_WIND_CHARGE_THROW);

    /**
     * The {@code minecraft:entity.wind_charge.wind_burst} sound event.
     */
    public static final SoundEventDefinition ENTITY_WIND_CHARGE_WIND_BURST = of(SoundEventKeys.ENTITY_WIND_CHARGE_WIND_BURST);

    /**
     * The {@code minecraft:entity.witch.ambient} sound event.
     */
    public static final SoundEventDefinition ENTITY_WITCH_AMBIENT = of(SoundEventKeys.ENTITY_WITCH_AMBIENT);

    /**
     * The {@code minecraft:entity.witch.celebrate} sound event.
     */
    public static final SoundEventDefinition ENTITY_WITCH_CELEBRATE = of(SoundEventKeys.ENTITY_WITCH_CELEBRATE);

    /**
     * The {@code minecraft:entity.witch.death} sound event.
     */
    public static final SoundEventDefinition ENTITY_WITCH_DEATH = of(SoundEventKeys.ENTITY_WITCH_DEATH);

    /**
     * The {@code minecraft:entity.witch.drink} sound event.
     */
    public static final SoundEventDefinition ENTITY_WITCH_DRINK = of(SoundEventKeys.ENTITY_WITCH_DRINK);

    /**
     * The {@code minecraft:entity.witch.hurt} sound event.
     */
    public static final SoundEventDefinition ENTITY_WITCH_HURT = of(SoundEventKeys.ENTITY_WITCH_HURT);

    /**
     * The {@code minecraft:entity.witch.throw} sound event.
     */
    public static final SoundEventDefinition ENTITY_WITCH_THROW = of(SoundEventKeys.ENTITY_WITCH_THROW);

    /**
     * The {@code minecraft:entity.wither.ambient} sound event.
     */
    public static final SoundEventDefinition ENTITY_WITHER_AMBIENT = of(SoundEventKeys.ENTITY_WITHER_AMBIENT);

    /**
     * The {@code minecraft:entity.wither.break_block} sound event.
     */
    public static final SoundEventDefinition ENTITY_WITHER_BREAK_BLOCK = of(SoundEventKeys.ENTITY_WITHER_BREAK_BLOCK);

    /**
     * The {@code minecraft:entity.wither.death} sound event.
     */
    public static final SoundEventDefinition ENTITY_WITHER_DEATH = of(SoundEventKeys.ENTITY_WITHER_DEATH);

    /**
     * The {@code minecraft:entity.wither.hurt} sound event.
     */
    public static final SoundEventDefinition ENTITY_WITHER_HURT = of(SoundEventKeys.ENTITY_WITHER_HURT);

    /**
     * The {@code minecraft:entity.wither.shoot} sound event.
     */
    public static final SoundEventDefinition ENTITY_WITHER_SHOOT = of(SoundEventKeys.ENTITY_WITHER_SHOOT);

    /**
     * The {@code minecraft:entity.wither.spawn} sound event.
     */
    public static final SoundEventDefinition ENTITY_WITHER_SPAWN = of(SoundEventKeys.ENTITY_WITHER_SPAWN);

    /**
     * The {@code minecraft:entity.wither_skeleton.ambient} sound event.
     */
    public static final SoundEventDefinition ENTITY_WITHER_SKELETON_AMBIENT = of(SoundEventKeys.ENTITY_WITHER_SKELETON_AMBIENT);

    /**
     * The {@code minecraft:entity.wither_skeleton.death} sound event.
     */
    public static final SoundEventDefinition ENTITY_WITHER_SKELETON_DEATH = of(SoundEventKeys.ENTITY_WITHER_SKELETON_DEATH);

    /**
     * The {@code minecraft:entity.wither_skeleton.hurt} sound event.
     */
    public static final SoundEventDefinition ENTITY_WITHER_SKELETON_HURT = of(SoundEventKeys.ENTITY_WITHER_SKELETON_HURT);

    /**
     * The {@code minecraft:entity.wither_skeleton.step} sound event.
     */
    public static final SoundEventDefinition ENTITY_WITHER_SKELETON_STEP = of(SoundEventKeys.ENTITY_WITHER_SKELETON_STEP);

    /**
     * The {@code minecraft:entity.wolf.ambient} sound event.
     */
    public static final SoundEventDefinition ENTITY_WOLF_AMBIENT = of(SoundEventKeys.ENTITY_WOLF_AMBIENT);

    /**
     * The {@code minecraft:entity.wolf.death} sound event.
     */
    public static final SoundEventDefinition ENTITY_WOLF_DEATH = of(SoundEventKeys.ENTITY_WOLF_DEATH);

    /**
     * The {@code minecraft:entity.wolf.growl} sound event.
     */
    public static final SoundEventDefinition ENTITY_WOLF_GROWL = of(SoundEventKeys.ENTITY_WOLF_GROWL);

    /**
     * The {@code minecraft:entity.wolf.hurt} sound event.
     */
    public static final SoundEventDefinition ENTITY_WOLF_HURT = of(SoundEventKeys.ENTITY_WOLF_HURT);

    /**
     * The {@code minecraft:entity.wolf.pant} sound event.
     */
    public static final SoundEventDefinition ENTITY_WOLF_PANT = of(SoundEventKeys.ENTITY_WOLF_PANT);

    /**
     * The {@code minecraft:entity.wolf.shake} sound event.
     */
    public static final SoundEventDefinition ENTITY_WOLF_SHAKE = of(SoundEventKeys.ENTITY_WOLF_SHAKE);

    /**
     * The {@code minecraft:entity.wolf.step} sound event.
     */
    public static final SoundEventDefinition ENTITY_WOLF_STEP = of(SoundEventKeys.ENTITY_WOLF_STEP);

    /**
     * The {@code minecraft:entity.wolf.whine} sound event.
     */
    public static final SoundEventDefinition ENTITY_WOLF_WHINE = of(SoundEventKeys.ENTITY_WOLF_WHINE);

    /**
     * The {@code minecraft:entity.wolf_angry.ambient} sound event.
     */
    public static final SoundEventDefinition ENTITY_WOLF_ANGRY_AMBIENT = of(SoundEventKeys.ENTITY_WOLF_ANGRY_AMBIENT);

    /**
     * The {@code minecraft:entity.wolf_angry.death} sound event.
     */
    public static final SoundEventDefinition ENTITY_WOLF_ANGRY_DEATH = of(SoundEventKeys.ENTITY_WOLF_ANGRY_DEATH);

    /**
     * The {@code minecraft:entity.wolf_angry.growl} sound event.
     */
    public static final SoundEventDefinition ENTITY_WOLF_ANGRY_GROWL = of(SoundEventKeys.ENTITY_WOLF_ANGRY_GROWL);

    /**
     * The {@code minecraft:entity.wolf_angry.hurt} sound event.
     */
    public static final SoundEventDefinition ENTITY_WOLF_ANGRY_HURT = of(SoundEventKeys.ENTITY_WOLF_ANGRY_HURT);

    /**
     * The {@code minecraft:entity.wolf_angry.pant} sound event.
     */
    public static final SoundEventDefinition ENTITY_WOLF_ANGRY_PANT = of(SoundEventKeys.ENTITY_WOLF_ANGRY_PANT);

    /**
     * The {@code minecraft:entity.wolf_angry.whine} sound event.
     */
    public static final SoundEventDefinition ENTITY_WOLF_ANGRY_WHINE = of(SoundEventKeys.ENTITY_WOLF_ANGRY_WHINE);

    /**
     * The {@code minecraft:entity.wolf_big.ambient} sound event.
     */
    public static final SoundEventDefinition ENTITY_WOLF_BIG_AMBIENT = of(SoundEventKeys.ENTITY_WOLF_BIG_AMBIENT);

    /**
     * The {@code minecraft:entity.wolf_big.death} sound event.
     */
    public static final SoundEventDefinition ENTITY_WOLF_BIG_DEATH = of(SoundEventKeys.ENTITY_WOLF_BIG_DEATH);

    /**
     * The {@code minecraft:entity.wolf_big.growl} sound event.
     */
    public static final SoundEventDefinition ENTITY_WOLF_BIG_GROWL = of(SoundEventKeys.ENTITY_WOLF_BIG_GROWL);

    /**
     * The {@code minecraft:entity.wolf_big.hurt} sound event.
     */
    public static final SoundEventDefinition ENTITY_WOLF_BIG_HURT = of(SoundEventKeys.ENTITY_WOLF_BIG_HURT);

    /**
     * The {@code minecraft:entity.wolf_big.pant} sound event.
     */
    public static final SoundEventDefinition ENTITY_WOLF_BIG_PANT = of(SoundEventKeys.ENTITY_WOLF_BIG_PANT);

    /**
     * The {@code minecraft:entity.wolf_big.whine} sound event.
     */
    public static final SoundEventDefinition ENTITY_WOLF_BIG_WHINE = of(SoundEventKeys.ENTITY_WOLF_BIG_WHINE);

    /**
     * The {@code minecraft:entity.wolf_cute.ambient} sound event.
     */
    public static final SoundEventDefinition ENTITY_WOLF_CUTE_AMBIENT = of(SoundEventKeys.ENTITY_WOLF_CUTE_AMBIENT);

    /**
     * The {@code minecraft:entity.wolf_cute.death} sound event.
     */
    public static final SoundEventDefinition ENTITY_WOLF_CUTE_DEATH = of(SoundEventKeys.ENTITY_WOLF_CUTE_DEATH);

    /**
     * The {@code minecraft:entity.wolf_cute.growl} sound event.
     */
    public static final SoundEventDefinition ENTITY_WOLF_CUTE_GROWL = of(SoundEventKeys.ENTITY_WOLF_CUTE_GROWL);

    /**
     * The {@code minecraft:entity.wolf_cute.hurt} sound event.
     */
    public static final SoundEventDefinition ENTITY_WOLF_CUTE_HURT = of(SoundEventKeys.ENTITY_WOLF_CUTE_HURT);

    /**
     * The {@code minecraft:entity.wolf_cute.pant} sound event.
     */
    public static final SoundEventDefinition ENTITY_WOLF_CUTE_PANT = of(SoundEventKeys.ENTITY_WOLF_CUTE_PANT);

    /**
     * The {@code minecraft:entity.wolf_cute.whine} sound event.
     */
    public static final SoundEventDefinition ENTITY_WOLF_CUTE_WHINE = of(SoundEventKeys.ENTITY_WOLF_CUTE_WHINE);

    /**
     * The {@code minecraft:entity.wolf_grumpy.ambient} sound event.
     */
    public static final SoundEventDefinition ENTITY_WOLF_GRUMPY_AMBIENT = of(SoundEventKeys.ENTITY_WOLF_GRUMPY_AMBIENT);

    /**
     * The {@code minecraft:entity.wolf_grumpy.death} sound event.
     */
    public static final SoundEventDefinition ENTITY_WOLF_GRUMPY_DEATH = of(SoundEventKeys.ENTITY_WOLF_GRUMPY_DEATH);

    /**
     * The {@code minecraft:entity.wolf_grumpy.growl} sound event.
     */
    public static final SoundEventDefinition ENTITY_WOLF_GRUMPY_GROWL = of(SoundEventKeys.ENTITY_WOLF_GRUMPY_GROWL);

    /**
     * The {@code minecraft:entity.wolf_grumpy.hurt} sound event.
     */
    public static final SoundEventDefinition ENTITY_WOLF_GRUMPY_HURT = of(SoundEventKeys.ENTITY_WOLF_GRUMPY_HURT);

    /**
     * The {@code minecraft:entity.wolf_grumpy.pant} sound event.
     */
    public static final SoundEventDefinition ENTITY_WOLF_GRUMPY_PANT = of(SoundEventKeys.ENTITY_WOLF_GRUMPY_PANT);

    /**
     * The {@code minecraft:entity.wolf_grumpy.whine} sound event.
     */
    public static final SoundEventDefinition ENTITY_WOLF_GRUMPY_WHINE = of(SoundEventKeys.ENTITY_WOLF_GRUMPY_WHINE);

    /**
     * The {@code minecraft:entity.wolf_puglin.ambient} sound event.
     */
    public static final SoundEventDefinition ENTITY_WOLF_PUGLIN_AMBIENT = of(SoundEventKeys.ENTITY_WOLF_PUGLIN_AMBIENT);

    /**
     * The {@code minecraft:entity.wolf_puglin.death} sound event.
     */
    public static final SoundEventDefinition ENTITY_WOLF_PUGLIN_DEATH = of(SoundEventKeys.ENTITY_WOLF_PUGLIN_DEATH);

    /**
     * The {@code minecraft:entity.wolf_puglin.growl} sound event.
     */
    public static final SoundEventDefinition ENTITY_WOLF_PUGLIN_GROWL = of(SoundEventKeys.ENTITY_WOLF_PUGLIN_GROWL);

    /**
     * The {@code minecraft:entity.wolf_puglin.hurt} sound event.
     */
    public static final SoundEventDefinition ENTITY_WOLF_PUGLIN_HURT = of(SoundEventKeys.ENTITY_WOLF_PUGLIN_HURT);

    /**
     * The {@code minecraft:entity.wolf_puglin.pant} sound event.
     */
    public static final SoundEventDefinition ENTITY_WOLF_PUGLIN_PANT = of(SoundEventKeys.ENTITY_WOLF_PUGLIN_PANT);

    /**
     * The {@code minecraft:entity.wolf_puglin.whine} sound event.
     */
    public static final SoundEventDefinition ENTITY_WOLF_PUGLIN_WHINE = of(SoundEventKeys.ENTITY_WOLF_PUGLIN_WHINE);

    /**
     * The {@code minecraft:entity.wolf_sad.ambient} sound event.
     */
    public static final SoundEventDefinition ENTITY_WOLF_SAD_AMBIENT = of(SoundEventKeys.ENTITY_WOLF_SAD_AMBIENT);

    /**
     * The {@code minecraft:entity.wolf_sad.death} sound event.
     */
    public static final SoundEventDefinition ENTITY_WOLF_SAD_DEATH = of(SoundEventKeys.ENTITY_WOLF_SAD_DEATH);

    /**
     * The {@code minecraft:entity.wolf_sad.growl} sound event.
     */
    public static final SoundEventDefinition ENTITY_WOLF_SAD_GROWL = of(SoundEventKeys.ENTITY_WOLF_SAD_GROWL);

    /**
     * The {@code minecraft:entity.wolf_sad.hurt} sound event.
     */
    public static final SoundEventDefinition ENTITY_WOLF_SAD_HURT = of(SoundEventKeys.ENTITY_WOLF_SAD_HURT);

    /**
     * The {@code minecraft:entity.wolf_sad.pant} sound event.
     */
    public static final SoundEventDefinition ENTITY_WOLF_SAD_PANT = of(SoundEventKeys.ENTITY_WOLF_SAD_PANT);

    /**
     * The {@code minecraft:entity.wolf_sad.whine} sound event.
     */
    public static final SoundEventDefinition ENTITY_WOLF_SAD_WHINE = of(SoundEventKeys.ENTITY_WOLF_SAD_WHINE);

    /**
     * The {@code minecraft:entity.zoglin.ambient} sound event.
     */
    public static final SoundEventDefinition ENTITY_ZOGLIN_AMBIENT = of(SoundEventKeys.ENTITY_ZOGLIN_AMBIENT);

    /**
     * The {@code minecraft:entity.zoglin.angry} sound event.
     */
    public static final SoundEventDefinition ENTITY_ZOGLIN_ANGRY = of(SoundEventKeys.ENTITY_ZOGLIN_ANGRY);

    /**
     * The {@code minecraft:entity.zoglin.attack} sound event.
     */
    public static final SoundEventDefinition ENTITY_ZOGLIN_ATTACK = of(SoundEventKeys.ENTITY_ZOGLIN_ATTACK);

    /**
     * The {@code minecraft:entity.zoglin.death} sound event.
     */
    public static final SoundEventDefinition ENTITY_ZOGLIN_DEATH = of(SoundEventKeys.ENTITY_ZOGLIN_DEATH);

    /**
     * The {@code minecraft:entity.zoglin.hurt} sound event.
     */
    public static final SoundEventDefinition ENTITY_ZOGLIN_HURT = of(SoundEventKeys.ENTITY_ZOGLIN_HURT);

    /**
     * The {@code minecraft:entity.zoglin.step} sound event.
     */
    public static final SoundEventDefinition ENTITY_ZOGLIN_STEP = of(SoundEventKeys.ENTITY_ZOGLIN_STEP);

    /**
     * The {@code minecraft:entity.zombie.ambient} sound event.
     */
    public static final SoundEventDefinition ENTITY_ZOMBIE_AMBIENT = of(SoundEventKeys.ENTITY_ZOMBIE_AMBIENT);

    /**
     * The {@code minecraft:entity.zombie.attack_iron_door} sound event.
     */
    public static final SoundEventDefinition ENTITY_ZOMBIE_ATTACK_IRON_DOOR = of(SoundEventKeys.ENTITY_ZOMBIE_ATTACK_IRON_DOOR);

    /**
     * The {@code minecraft:entity.zombie.attack_wooden_door} sound event.
     */
    public static final SoundEventDefinition ENTITY_ZOMBIE_ATTACK_WOODEN_DOOR = of(SoundEventKeys.ENTITY_ZOMBIE_ATTACK_WOODEN_DOOR);

    /**
     * The {@code minecraft:entity.zombie.break_wooden_door} sound event.
     */
    public static final SoundEventDefinition ENTITY_ZOMBIE_BREAK_WOODEN_DOOR = of(SoundEventKeys.ENTITY_ZOMBIE_BREAK_WOODEN_DOOR);

    /**
     * The {@code minecraft:entity.zombie.converted_to_drowned} sound event.
     */
    public static final SoundEventDefinition ENTITY_ZOMBIE_CONVERTED_TO_DROWNED = of(SoundEventKeys.ENTITY_ZOMBIE_CONVERTED_TO_DROWNED);

    /**
     * The {@code minecraft:entity.zombie.converted_to_frostbite} sound event.
     */
    public static final SoundEventDefinition ENTITY_ZOMBIE_CONVERTED_TO_FROSTBITE = of(SoundEventKeys.ENTITY_ZOMBIE_CONVERTED_TO_FROSTBITE);

    /**
     * The {@code minecraft:entity.zombie.death} sound event.
     */
    public static final SoundEventDefinition ENTITY_ZOMBIE_DEATH = of(SoundEventKeys.ENTITY_ZOMBIE_DEATH);

    /**
     * The {@code minecraft:entity.zombie.destroy_egg} sound event.
     */
    public static final SoundEventDefinition ENTITY_ZOMBIE_DESTROY_EGG = of(SoundEventKeys.ENTITY_ZOMBIE_DESTROY_EGG);

    /**
     * The {@code minecraft:entity.zombie.hurt} sound event.
     */
    public static final SoundEventDefinition ENTITY_ZOMBIE_HURT = of(SoundEventKeys.ENTITY_ZOMBIE_HURT);

    /**
     * The {@code minecraft:entity.zombie.infect} sound event.
     */
    public static final SoundEventDefinition ENTITY_ZOMBIE_INFECT = of(SoundEventKeys.ENTITY_ZOMBIE_INFECT);

    /**
     * The {@code minecraft:entity.zombie.step} sound event.
     */
    public static final SoundEventDefinition ENTITY_ZOMBIE_STEP = of(SoundEventKeys.ENTITY_ZOMBIE_STEP);

    /**
     * The {@code minecraft:entity.zombie_horse.ambient} sound event.
     */
    public static final SoundEventDefinition ENTITY_ZOMBIE_HORSE_AMBIENT = of(SoundEventKeys.ENTITY_ZOMBIE_HORSE_AMBIENT);

    /**
     * The {@code minecraft:entity.zombie_horse.angry} sound event.
     */
    public static final SoundEventDefinition ENTITY_ZOMBIE_HORSE_ANGRY = of(SoundEventKeys.ENTITY_ZOMBIE_HORSE_ANGRY);

    /**
     * The {@code minecraft:entity.zombie_horse.death} sound event.
     */
    public static final SoundEventDefinition ENTITY_ZOMBIE_HORSE_DEATH = of(SoundEventKeys.ENTITY_ZOMBIE_HORSE_DEATH);

    /**
     * The {@code minecraft:entity.zombie_horse.eat} sound event.
     */
    public static final SoundEventDefinition ENTITY_ZOMBIE_HORSE_EAT = of(SoundEventKeys.ENTITY_ZOMBIE_HORSE_EAT);

    /**
     * The {@code minecraft:entity.zombie_horse.hurt} sound event.
     */
    public static final SoundEventDefinition ENTITY_ZOMBIE_HORSE_HURT = of(SoundEventKeys.ENTITY_ZOMBIE_HORSE_HURT);

    /**
     * The {@code minecraft:entity.zombie_nautilus.ambient} sound event.
     */
    public static final SoundEventDefinition ENTITY_ZOMBIE_NAUTILUS_AMBIENT = of(SoundEventKeys.ENTITY_ZOMBIE_NAUTILUS_AMBIENT);

    /**
     * The {@code minecraft:entity.zombie_nautilus.ambient_land} sound event.
     */
    public static final SoundEventDefinition ENTITY_ZOMBIE_NAUTILUS_AMBIENT_LAND = of(SoundEventKeys.ENTITY_ZOMBIE_NAUTILUS_AMBIENT_LAND);

    /**
     * The {@code minecraft:entity.zombie_nautilus.dash} sound event.
     */
    public static final SoundEventDefinition ENTITY_ZOMBIE_NAUTILUS_DASH = of(SoundEventKeys.ENTITY_ZOMBIE_NAUTILUS_DASH);

    /**
     * The {@code minecraft:entity.zombie_nautilus.dash_land} sound event.
     */
    public static final SoundEventDefinition ENTITY_ZOMBIE_NAUTILUS_DASH_LAND = of(SoundEventKeys.ENTITY_ZOMBIE_NAUTILUS_DASH_LAND);

    /**
     * The {@code minecraft:entity.zombie_nautilus.dash_ready} sound event.
     */
    public static final SoundEventDefinition ENTITY_ZOMBIE_NAUTILUS_DASH_READY = of(SoundEventKeys.ENTITY_ZOMBIE_NAUTILUS_DASH_READY);

    /**
     * The {@code minecraft:entity.zombie_nautilus.dash_ready_land} sound event.
     */
    public static final SoundEventDefinition ENTITY_ZOMBIE_NAUTILUS_DASH_READY_LAND = of(SoundEventKeys.ENTITY_ZOMBIE_NAUTILUS_DASH_READY_LAND);

    /**
     * The {@code minecraft:entity.zombie_nautilus.death} sound event.
     */
    public static final SoundEventDefinition ENTITY_ZOMBIE_NAUTILUS_DEATH = of(SoundEventKeys.ENTITY_ZOMBIE_NAUTILUS_DEATH);

    /**
     * The {@code minecraft:entity.zombie_nautilus.death_land} sound event.
     */
    public static final SoundEventDefinition ENTITY_ZOMBIE_NAUTILUS_DEATH_LAND = of(SoundEventKeys.ENTITY_ZOMBIE_NAUTILUS_DEATH_LAND);

    /**
     * The {@code minecraft:entity.zombie_nautilus.eat} sound event.
     */
    public static final SoundEventDefinition ENTITY_ZOMBIE_NAUTILUS_EAT = of(SoundEventKeys.ENTITY_ZOMBIE_NAUTILUS_EAT);

    /**
     * The {@code minecraft:entity.zombie_nautilus.hurt} sound event.
     */
    public static final SoundEventDefinition ENTITY_ZOMBIE_NAUTILUS_HURT = of(SoundEventKeys.ENTITY_ZOMBIE_NAUTILUS_HURT);

    /**
     * The {@code minecraft:entity.zombie_nautilus.hurt_land} sound event.
     */
    public static final SoundEventDefinition ENTITY_ZOMBIE_NAUTILUS_HURT_LAND = of(SoundEventKeys.ENTITY_ZOMBIE_NAUTILUS_HURT_LAND);

    /**
     * The {@code minecraft:entity.zombie_nautilus.riding} sound event.
     */
    public static final SoundEventDefinition ENTITY_ZOMBIE_NAUTILUS_RIDING = of(SoundEventKeys.ENTITY_ZOMBIE_NAUTILUS_RIDING);

    /**
     * The {@code minecraft:entity.zombie_nautilus.swim} sound event.
     */
    public static final SoundEventDefinition ENTITY_ZOMBIE_NAUTILUS_SWIM = of(SoundEventKeys.ENTITY_ZOMBIE_NAUTILUS_SWIM);

    /**
     * The {@code minecraft:entity.zombie_villager.ambient} sound event.
     */
    public static final SoundEventDefinition ENTITY_ZOMBIE_VILLAGER_AMBIENT = of(SoundEventKeys.ENTITY_ZOMBIE_VILLAGER_AMBIENT);

    /**
     * The {@code minecraft:entity.zombie_villager.converted} sound event.
     */
    public static final SoundEventDefinition ENTITY_ZOMBIE_VILLAGER_CONVERTED = of(SoundEventKeys.ENTITY_ZOMBIE_VILLAGER_CONVERTED);

    /**
     * The {@code minecraft:entity.zombie_villager.cure} sound event.
     */
    public static final SoundEventDefinition ENTITY_ZOMBIE_VILLAGER_CURE = of(SoundEventKeys.ENTITY_ZOMBIE_VILLAGER_CURE);

    /**
     * The {@code minecraft:entity.zombie_villager.death} sound event.
     */
    public static final SoundEventDefinition ENTITY_ZOMBIE_VILLAGER_DEATH = of(SoundEventKeys.ENTITY_ZOMBIE_VILLAGER_DEATH);

    /**
     * The {@code minecraft:entity.zombie_villager.hurt} sound event.
     */
    public static final SoundEventDefinition ENTITY_ZOMBIE_VILLAGER_HURT = of(SoundEventKeys.ENTITY_ZOMBIE_VILLAGER_HURT);

    /**
     * The {@code minecraft:entity.zombie_villager.step} sound event.
     */
    public static final SoundEventDefinition ENTITY_ZOMBIE_VILLAGER_STEP = of(SoundEventKeys.ENTITY_ZOMBIE_VILLAGER_STEP);

    /**
     * The {@code minecraft:entity.zombified_piglin.ambient} sound event.
     */
    public static final SoundEventDefinition ENTITY_ZOMBIFIED_PIGLIN_AMBIENT = of(SoundEventKeys.ENTITY_ZOMBIFIED_PIGLIN_AMBIENT);

    /**
     * The {@code minecraft:entity.zombified_piglin.angry} sound event.
     */
    public static final SoundEventDefinition ENTITY_ZOMBIFIED_PIGLIN_ANGRY = of(SoundEventKeys.ENTITY_ZOMBIFIED_PIGLIN_ANGRY);

    /**
     * The {@code minecraft:entity.zombified_piglin.death} sound event.
     */
    public static final SoundEventDefinition ENTITY_ZOMBIFIED_PIGLIN_DEATH = of(SoundEventKeys.ENTITY_ZOMBIFIED_PIGLIN_DEATH);

    /**
     * The {@code minecraft:entity.zombified_piglin.hurt} sound event.
     */
    public static final SoundEventDefinition ENTITY_ZOMBIFIED_PIGLIN_HURT = of(SoundEventKeys.ENTITY_ZOMBIFIED_PIGLIN_HURT);

    /**
     * The {@code minecraft:event.mob_effect.bad_omen} sound event.
     */
    public static final SoundEventDefinition EVENT_MOB_EFFECT_BAD_OMEN = of(SoundEventKeys.EVENT_MOB_EFFECT_BAD_OMEN);

    /**
     * The {@code minecraft:event.mob_effect.freezing} sound event.
     */
    public static final SoundEventDefinition EVENT_MOB_EFFECT_FREEZING = of(SoundEventKeys.EVENT_MOB_EFFECT_FREEZING);

    /**
     * The {@code minecraft:event.mob_effect.raid_omen} sound event.
     */
    public static final SoundEventDefinition EVENT_MOB_EFFECT_RAID_OMEN = of(SoundEventKeys.EVENT_MOB_EFFECT_RAID_OMEN);

    /**
     * The {@code minecraft:event.mob_effect.trial_omen} sound event.
     */
    public static final SoundEventDefinition EVENT_MOB_EFFECT_TRIAL_OMEN = of(SoundEventKeys.EVENT_MOB_EFFECT_TRIAL_OMEN);

    /**
     * The {@code minecraft:event.raid.horn} sound event.
     */
    public static final SoundEventDefinition EVENT_RAID_HORN = of(SoundEventKeys.EVENT_RAID_HORN);

    /**
     * The {@code minecraft:item.armor.equip_chain} sound event.
     */
    public static final SoundEventDefinition ITEM_ARMOR_EQUIP_CHAIN = of(SoundEventKeys.ITEM_ARMOR_EQUIP_CHAIN);

    /**
     * The {@code minecraft:item.armor.equip_copper} sound event.
     */
    public static final SoundEventDefinition ITEM_ARMOR_EQUIP_COPPER = of(SoundEventKeys.ITEM_ARMOR_EQUIP_COPPER);

    /**
     * The {@code minecraft:item.armor.equip_diamond} sound event.
     */
    public static final SoundEventDefinition ITEM_ARMOR_EQUIP_DIAMOND = of(SoundEventKeys.ITEM_ARMOR_EQUIP_DIAMOND);

    /**
     * The {@code minecraft:item.armor.equip_elytra} sound event.
     */
    public static final SoundEventDefinition ITEM_ARMOR_EQUIP_ELYTRA = of(SoundEventKeys.ITEM_ARMOR_EQUIP_ELYTRA);

    /**
     * The {@code minecraft:item.armor.equip_generic} sound event.
     */
    public static final SoundEventDefinition ITEM_ARMOR_EQUIP_GENERIC = of(SoundEventKeys.ITEM_ARMOR_EQUIP_GENERIC);

    /**
     * The {@code minecraft:item.armor.equip_gold} sound event.
     */
    public static final SoundEventDefinition ITEM_ARMOR_EQUIP_GOLD = of(SoundEventKeys.ITEM_ARMOR_EQUIP_GOLD);

    /**
     * The {@code minecraft:item.armor.equip_iron} sound event.
     */
    public static final SoundEventDefinition ITEM_ARMOR_EQUIP_IRON = of(SoundEventKeys.ITEM_ARMOR_EQUIP_IRON);

    /**
     * The {@code minecraft:item.armor.equip_leather} sound event.
     */
    public static final SoundEventDefinition ITEM_ARMOR_EQUIP_LEATHER = of(SoundEventKeys.ITEM_ARMOR_EQUIP_LEATHER);

    /**
     * The {@code minecraft:item.armor.equip_nautilus} sound event.
     */
    public static final SoundEventDefinition ITEM_ARMOR_EQUIP_NAUTILUS = of(SoundEventKeys.ITEM_ARMOR_EQUIP_NAUTILUS);

    /**
     * The {@code minecraft:item.armor.equip_netherite} sound event.
     */
    public static final SoundEventDefinition ITEM_ARMOR_EQUIP_NETHERITE = of(SoundEventKeys.ITEM_ARMOR_EQUIP_NETHERITE);

    /**
     * The {@code minecraft:item.armor.equip_turtle} sound event.
     */
    public static final SoundEventDefinition ITEM_ARMOR_EQUIP_TURTLE = of(SoundEventKeys.ITEM_ARMOR_EQUIP_TURTLE);

    /**
     * The {@code minecraft:item.armor.equip_wolf} sound event.
     */
    public static final SoundEventDefinition ITEM_ARMOR_EQUIP_WOLF = of(SoundEventKeys.ITEM_ARMOR_EQUIP_WOLF);

    /**
     * The {@code minecraft:item.armor.unequip_nautilus} sound event.
     */
    public static final SoundEventDefinition ITEM_ARMOR_UNEQUIP_NAUTILUS = of(SoundEventKeys.ITEM_ARMOR_UNEQUIP_NAUTILUS);

    /**
     * The {@code minecraft:item.armor.unequip_wolf} sound event.
     */
    public static final SoundEventDefinition ITEM_ARMOR_UNEQUIP_WOLF = of(SoundEventKeys.ITEM_ARMOR_UNEQUIP_WOLF);

    /**
     * The {@code minecraft:item.axe.scrape} sound event.
     */
    public static final SoundEventDefinition ITEM_AXE_SCRAPE = of(SoundEventKeys.ITEM_AXE_SCRAPE);

    /**
     * The {@code minecraft:item.axe.strip} sound event.
     */
    public static final SoundEventDefinition ITEM_AXE_STRIP = of(SoundEventKeys.ITEM_AXE_STRIP);

    /**
     * The {@code minecraft:item.axe.wax_off} sound event.
     */
    public static final SoundEventDefinition ITEM_AXE_WAX_OFF = of(SoundEventKeys.ITEM_AXE_WAX_OFF);

    /**
     * The {@code minecraft:item.bone_meal.use} sound event.
     */
    public static final SoundEventDefinition ITEM_BONE_MEAL_USE = of(SoundEventKeys.ITEM_BONE_MEAL_USE);

    /**
     * The {@code minecraft:item.book.page_turn} sound event.
     */
    public static final SoundEventDefinition ITEM_BOOK_PAGE_TURN = of(SoundEventKeys.ITEM_BOOK_PAGE_TURN);

    /**
     * The {@code minecraft:item.book.put} sound event.
     */
    public static final SoundEventDefinition ITEM_BOOK_PUT = of(SoundEventKeys.ITEM_BOOK_PUT);

    /**
     * The {@code minecraft:item.bottle.empty} sound event.
     */
    public static final SoundEventDefinition ITEM_BOTTLE_EMPTY = of(SoundEventKeys.ITEM_BOTTLE_EMPTY);

    /**
     * The {@code minecraft:item.bottle.fill} sound event.
     */
    public static final SoundEventDefinition ITEM_BOTTLE_FILL = of(SoundEventKeys.ITEM_BOTTLE_FILL);

    /**
     * The {@code minecraft:item.bottle.fill_dragonbreath} sound event.
     */
    public static final SoundEventDefinition ITEM_BOTTLE_FILL_DRAGONBREATH = of(SoundEventKeys.ITEM_BOTTLE_FILL_DRAGONBREATH);

    /**
     * The {@code minecraft:item.brush.brushing.generic} sound event.
     */
    public static final SoundEventDefinition ITEM_BRUSH_BRUSHING_GENERIC = of(SoundEventKeys.ITEM_BRUSH_BRUSHING_GENERIC);

    /**
     * The {@code minecraft:item.brush.brushing.gravel} sound event.
     */
    public static final SoundEventDefinition ITEM_BRUSH_BRUSHING_GRAVEL = of(SoundEventKeys.ITEM_BRUSH_BRUSHING_GRAVEL);

    /**
     * The {@code minecraft:item.brush.brushing.gravel.complete} sound event.
     */
    public static final SoundEventDefinition ITEM_BRUSH_BRUSHING_GRAVEL_COMPLETE = of(SoundEventKeys.ITEM_BRUSH_BRUSHING_GRAVEL_COMPLETE);

    /**
     * The {@code minecraft:item.brush.brushing.sand} sound event.
     */
    public static final SoundEventDefinition ITEM_BRUSH_BRUSHING_SAND = of(SoundEventKeys.ITEM_BRUSH_BRUSHING_SAND);

    /**
     * The {@code minecraft:item.brush.brushing.sand.complete} sound event.
     */
    public static final SoundEventDefinition ITEM_BRUSH_BRUSHING_SAND_COMPLETE = of(SoundEventKeys.ITEM_BRUSH_BRUSHING_SAND_COMPLETE);

    /**
     * The {@code minecraft:item.bucket.empty} sound event.
     */
    public static final SoundEventDefinition ITEM_BUCKET_EMPTY = of(SoundEventKeys.ITEM_BUCKET_EMPTY);

    /**
     * The {@code minecraft:item.bucket.empty_axolotl} sound event.
     */
    public static final SoundEventDefinition ITEM_BUCKET_EMPTY_AXOLOTL = of(SoundEventKeys.ITEM_BUCKET_EMPTY_AXOLOTL);

    /**
     * The {@code minecraft:item.bucket.empty_fish} sound event.
     */
    public static final SoundEventDefinition ITEM_BUCKET_EMPTY_FISH = of(SoundEventKeys.ITEM_BUCKET_EMPTY_FISH);

    /**
     * The {@code minecraft:item.bucket.empty_lava} sound event.
     */
    public static final SoundEventDefinition ITEM_BUCKET_EMPTY_LAVA = of(SoundEventKeys.ITEM_BUCKET_EMPTY_LAVA);

    /**
     * The {@code minecraft:item.bucket.empty_powder_snow} sound event.
     */
    public static final SoundEventDefinition ITEM_BUCKET_EMPTY_POWDER_SNOW = of(SoundEventKeys.ITEM_BUCKET_EMPTY_POWDER_SNOW);

    /**
     * The {@code minecraft:item.bucket.empty_sulfur_cube} sound event.
     */
    public static final SoundEventDefinition ITEM_BUCKET_EMPTY_SULFUR_CUBE = of(SoundEventKeys.ITEM_BUCKET_EMPTY_SULFUR_CUBE);

    /**
     * The {@code minecraft:item.bucket.empty_tadpole} sound event.
     */
    public static final SoundEventDefinition ITEM_BUCKET_EMPTY_TADPOLE = of(SoundEventKeys.ITEM_BUCKET_EMPTY_TADPOLE);

    /**
     * The {@code minecraft:item.bucket.fill} sound event.
     */
    public static final SoundEventDefinition ITEM_BUCKET_FILL = of(SoundEventKeys.ITEM_BUCKET_FILL);

    /**
     * The {@code minecraft:item.bucket.fill_axolotl} sound event.
     */
    public static final SoundEventDefinition ITEM_BUCKET_FILL_AXOLOTL = of(SoundEventKeys.ITEM_BUCKET_FILL_AXOLOTL);

    /**
     * The {@code minecraft:item.bucket.fill_fish} sound event.
     */
    public static final SoundEventDefinition ITEM_BUCKET_FILL_FISH = of(SoundEventKeys.ITEM_BUCKET_FILL_FISH);

    /**
     * The {@code minecraft:item.bucket.fill_lava} sound event.
     */
    public static final SoundEventDefinition ITEM_BUCKET_FILL_LAVA = of(SoundEventKeys.ITEM_BUCKET_FILL_LAVA);

    /**
     * The {@code minecraft:item.bucket.fill_powder_snow} sound event.
     */
    public static final SoundEventDefinition ITEM_BUCKET_FILL_POWDER_SNOW = of(SoundEventKeys.ITEM_BUCKET_FILL_POWDER_SNOW);

    /**
     * The {@code minecraft:item.bucket.fill_sulfur_cube} sound event.
     */
    public static final SoundEventDefinition ITEM_BUCKET_FILL_SULFUR_CUBE = of(SoundEventKeys.ITEM_BUCKET_FILL_SULFUR_CUBE);

    /**
     * The {@code minecraft:item.bucket.fill_tadpole} sound event.
     */
    public static final SoundEventDefinition ITEM_BUCKET_FILL_TADPOLE = of(SoundEventKeys.ITEM_BUCKET_FILL_TADPOLE);

    /**
     * The {@code minecraft:item.bundle.drop_contents} sound event.
     */
    public static final SoundEventDefinition ITEM_BUNDLE_DROP_CONTENTS = of(SoundEventKeys.ITEM_BUNDLE_DROP_CONTENTS);

    /**
     * The {@code minecraft:item.bundle.insert} sound event.
     */
    public static final SoundEventDefinition ITEM_BUNDLE_INSERT = of(SoundEventKeys.ITEM_BUNDLE_INSERT);

    /**
     * The {@code minecraft:item.bundle.insert_fail} sound event.
     */
    public static final SoundEventDefinition ITEM_BUNDLE_INSERT_FAIL = of(SoundEventKeys.ITEM_BUNDLE_INSERT_FAIL);

    /**
     * The {@code minecraft:item.bundle.remove_one} sound event.
     */
    public static final SoundEventDefinition ITEM_BUNDLE_REMOVE_ONE = of(SoundEventKeys.ITEM_BUNDLE_REMOVE_ONE);

    /**
     * The {@code minecraft:item.chorus_fruit.teleport} sound event.
     */
    public static final SoundEventDefinition ITEM_CHORUS_FRUIT_TELEPORT = of(SoundEventKeys.ITEM_CHORUS_FRUIT_TELEPORT);

    /**
     * The {@code minecraft:item.crop.plant} sound event.
     */
    public static final SoundEventDefinition ITEM_CROP_PLANT = of(SoundEventKeys.ITEM_CROP_PLANT);

    /**
     * The {@code minecraft:item.crossbow.hit} sound event.
     */
    public static final SoundEventDefinition ITEM_CROSSBOW_HIT = of(SoundEventKeys.ITEM_CROSSBOW_HIT);

    /**
     * The {@code minecraft:item.crossbow.loading_end} sound event.
     */
    public static final SoundEventDefinition ITEM_CROSSBOW_LOADING_END = of(SoundEventKeys.ITEM_CROSSBOW_LOADING_END);

    /**
     * The {@code minecraft:item.crossbow.loading_middle} sound event.
     */
    public static final SoundEventDefinition ITEM_CROSSBOW_LOADING_MIDDLE = of(SoundEventKeys.ITEM_CROSSBOW_LOADING_MIDDLE);

    /**
     * The {@code minecraft:item.crossbow.loading_start} sound event.
     */
    public static final SoundEventDefinition ITEM_CROSSBOW_LOADING_START = of(SoundEventKeys.ITEM_CROSSBOW_LOADING_START);

    /**
     * The {@code minecraft:item.crossbow.quick_charge_1} sound event.
     */
    public static final SoundEventDefinition ITEM_CROSSBOW_QUICK_CHARGE_1 = of(SoundEventKeys.ITEM_CROSSBOW_QUICK_CHARGE_1);

    /**
     * The {@code minecraft:item.crossbow.quick_charge_2} sound event.
     */
    public static final SoundEventDefinition ITEM_CROSSBOW_QUICK_CHARGE_2 = of(SoundEventKeys.ITEM_CROSSBOW_QUICK_CHARGE_2);

    /**
     * The {@code minecraft:item.crossbow.quick_charge_3} sound event.
     */
    public static final SoundEventDefinition ITEM_CROSSBOW_QUICK_CHARGE_3 = of(SoundEventKeys.ITEM_CROSSBOW_QUICK_CHARGE_3);

    /**
     * The {@code minecraft:item.crossbow.shoot} sound event.
     */
    public static final SoundEventDefinition ITEM_CROSSBOW_SHOOT = of(SoundEventKeys.ITEM_CROSSBOW_SHOOT);

    /**
     * The {@code minecraft:item.dye.use} sound event.
     */
    public static final SoundEventDefinition ITEM_DYE_USE = of(SoundEventKeys.ITEM_DYE_USE);

    /**
     * The {@code minecraft:item.elytra.flying} sound event.
     */
    public static final SoundEventDefinition ITEM_ELYTRA_FLYING = of(SoundEventKeys.ITEM_ELYTRA_FLYING);

    /**
     * The {@code minecraft:item.firecharge.use} sound event.
     */
    public static final SoundEventDefinition ITEM_FIRECHARGE_USE = of(SoundEventKeys.ITEM_FIRECHARGE_USE);

    /**
     * The {@code minecraft:item.flintandsteel.use} sound event.
     */
    public static final SoundEventDefinition ITEM_FLINTANDSTEEL_USE = of(SoundEventKeys.ITEM_FLINTANDSTEEL_USE);

    /**
     * The {@code minecraft:item.glow_ink_sac.use} sound event.
     */
    public static final SoundEventDefinition ITEM_GLOW_INK_SAC_USE = of(SoundEventKeys.ITEM_GLOW_INK_SAC_USE);

    /**
     * The {@code minecraft:item.goat_horn.sound.0} sound event.
     */
    public static final SoundEventDefinition ITEM_GOAT_HORN_SOUND_0 = of(SoundEventKeys.ITEM_GOAT_HORN_SOUND_0);

    /**
     * The {@code minecraft:item.goat_horn.sound.1} sound event.
     */
    public static final SoundEventDefinition ITEM_GOAT_HORN_SOUND_1 = of(SoundEventKeys.ITEM_GOAT_HORN_SOUND_1);

    /**
     * The {@code minecraft:item.goat_horn.sound.2} sound event.
     */
    public static final SoundEventDefinition ITEM_GOAT_HORN_SOUND_2 = of(SoundEventKeys.ITEM_GOAT_HORN_SOUND_2);

    /**
     * The {@code minecraft:item.goat_horn.sound.3} sound event.
     */
    public static final SoundEventDefinition ITEM_GOAT_HORN_SOUND_3 = of(SoundEventKeys.ITEM_GOAT_HORN_SOUND_3);

    /**
     * The {@code minecraft:item.goat_horn.sound.4} sound event.
     */
    public static final SoundEventDefinition ITEM_GOAT_HORN_SOUND_4 = of(SoundEventKeys.ITEM_GOAT_HORN_SOUND_4);

    /**
     * The {@code minecraft:item.goat_horn.sound.5} sound event.
     */
    public static final SoundEventDefinition ITEM_GOAT_HORN_SOUND_5 = of(SoundEventKeys.ITEM_GOAT_HORN_SOUND_5);

    /**
     * The {@code minecraft:item.goat_horn.sound.6} sound event.
     */
    public static final SoundEventDefinition ITEM_GOAT_HORN_SOUND_6 = of(SoundEventKeys.ITEM_GOAT_HORN_SOUND_6);

    /**
     * The {@code minecraft:item.goat_horn.sound.7} sound event.
     */
    public static final SoundEventDefinition ITEM_GOAT_HORN_SOUND_7 = of(SoundEventKeys.ITEM_GOAT_HORN_SOUND_7);

    /**
     * The {@code minecraft:item.golden_dandelion.unuse} sound event.
     */
    public static final SoundEventDefinition ITEM_GOLDEN_DANDELION_UNUSE = of(SoundEventKeys.ITEM_GOLDEN_DANDELION_UNUSE);

    /**
     * The {@code minecraft:item.golden_dandelion.use} sound event.
     */
    public static final SoundEventDefinition ITEM_GOLDEN_DANDELION_USE = of(SoundEventKeys.ITEM_GOLDEN_DANDELION_USE);

    /**
     * The {@code minecraft:item.hoe.till} sound event.
     */
    public static final SoundEventDefinition ITEM_HOE_TILL = of(SoundEventKeys.ITEM_HOE_TILL);

    /**
     * The {@code minecraft:item.honey_bottle.drink} sound event.
     */
    public static final SoundEventDefinition ITEM_HONEY_BOTTLE_DRINK = of(SoundEventKeys.ITEM_HONEY_BOTTLE_DRINK);

    /**
     * The {@code minecraft:item.honeycomb.wax_on} sound event.
     */
    public static final SoundEventDefinition ITEM_HONEYCOMB_WAX_ON = of(SoundEventKeys.ITEM_HONEYCOMB_WAX_ON);

    /**
     * The {@code minecraft:item.horse_armor.unequip} sound event.
     */
    public static final SoundEventDefinition ITEM_HORSE_ARMOR_UNEQUIP = of(SoundEventKeys.ITEM_HORSE_ARMOR_UNEQUIP);

    /**
     * The {@code minecraft:item.ink_sac.use} sound event.
     */
    public static final SoundEventDefinition ITEM_INK_SAC_USE = of(SoundEventKeys.ITEM_INK_SAC_USE);

    /**
     * The {@code minecraft:item.lead.break} sound event.
     */
    public static final SoundEventDefinition ITEM_LEAD_BREAK = of(SoundEventKeys.ITEM_LEAD_BREAK);

    /**
     * The {@code minecraft:item.lead.tied} sound event.
     */
    public static final SoundEventDefinition ITEM_LEAD_TIED = of(SoundEventKeys.ITEM_LEAD_TIED);

    /**
     * The {@code minecraft:item.lead.untied} sound event.
     */
    public static final SoundEventDefinition ITEM_LEAD_UNTIED = of(SoundEventKeys.ITEM_LEAD_UNTIED);

    /**
     * The {@code minecraft:item.llama_carpet.unequip} sound event.
     */
    public static final SoundEventDefinition ITEM_LLAMA_CARPET_UNEQUIP = of(SoundEventKeys.ITEM_LLAMA_CARPET_UNEQUIP);

    /**
     * The {@code minecraft:item.lodestone_compass.lock} sound event.
     */
    public static final SoundEventDefinition ITEM_LODESTONE_COMPASS_LOCK = of(SoundEventKeys.ITEM_LODESTONE_COMPASS_LOCK);

    /**
     * The {@code minecraft:item.mace.smash_air} sound event.
     */
    public static final SoundEventDefinition ITEM_MACE_SMASH_AIR = of(SoundEventKeys.ITEM_MACE_SMASH_AIR);

    /**
     * The {@code minecraft:item.mace.smash_ground} sound event.
     */
    public static final SoundEventDefinition ITEM_MACE_SMASH_GROUND = of(SoundEventKeys.ITEM_MACE_SMASH_GROUND);

    /**
     * The {@code minecraft:item.mace.smash_ground_heavy} sound event.
     */
    public static final SoundEventDefinition ITEM_MACE_SMASH_GROUND_HEAVY = of(SoundEventKeys.ITEM_MACE_SMASH_GROUND_HEAVY);

    /**
     * The {@code minecraft:item.nautilus_saddle_equip} sound event.
     */
    public static final SoundEventDefinition ITEM_NAUTILUS_SADDLE_EQUIP = of(SoundEventKeys.ITEM_NAUTILUS_SADDLE_EQUIP);

    /**
     * The {@code minecraft:item.nautilus_saddle_underwater_equip} sound event.
     */
    public static final SoundEventDefinition ITEM_NAUTILUS_SADDLE_UNDERWATER_EQUIP = of(SoundEventKeys.ITEM_NAUTILUS_SADDLE_UNDERWATER_EQUIP);

    /**
     * The {@code minecraft:item.nether_wart.plant} sound event.
     */
    public static final SoundEventDefinition ITEM_NETHER_WART_PLANT = of(SoundEventKeys.ITEM_NETHER_WART_PLANT);

    /**
     * The {@code minecraft:item.ominous_bottle.dispose} sound event.
     */
    public static final SoundEventDefinition ITEM_OMINOUS_BOTTLE_DISPOSE = of(SoundEventKeys.ITEM_OMINOUS_BOTTLE_DISPOSE);

    /**
     * The {@code minecraft:item.saddle.unequip} sound event.
     */
    public static final SoundEventDefinition ITEM_SADDLE_UNEQUIP = of(SoundEventKeys.ITEM_SADDLE_UNEQUIP);

    /**
     * The {@code minecraft:item.shears.snip} sound event.
     */
    public static final SoundEventDefinition ITEM_SHEARS_SNIP = of(SoundEventKeys.ITEM_SHEARS_SNIP);

    /**
     * The {@code minecraft:item.shield.block} sound event.
     */
    public static final SoundEventDefinition ITEM_SHIELD_BLOCK = of(SoundEventKeys.ITEM_SHIELD_BLOCK);

    /**
     * The {@code minecraft:item.shield.break} sound event.
     */
    public static final SoundEventDefinition ITEM_SHIELD_BREAK = of(SoundEventKeys.ITEM_SHIELD_BREAK);

    /**
     * The {@code minecraft:item.shovel.flatten} sound event.
     */
    public static final SoundEventDefinition ITEM_SHOVEL_FLATTEN = of(SoundEventKeys.ITEM_SHOVEL_FLATTEN);

    /**
     * The {@code minecraft:item.spear.attack} sound event.
     */
    public static final SoundEventDefinition ITEM_SPEAR_ATTACK = of(SoundEventKeys.ITEM_SPEAR_ATTACK);

    /**
     * The {@code minecraft:item.spear.hit} sound event.
     */
    public static final SoundEventDefinition ITEM_SPEAR_HIT = of(SoundEventKeys.ITEM_SPEAR_HIT);

    /**
     * The {@code minecraft:item.spear.lunge_1} sound event.
     */
    public static final SoundEventDefinition ITEM_SPEAR_LUNGE_1 = of(SoundEventKeys.ITEM_SPEAR_LUNGE_1);

    /**
     * The {@code minecraft:item.spear.lunge_2} sound event.
     */
    public static final SoundEventDefinition ITEM_SPEAR_LUNGE_2 = of(SoundEventKeys.ITEM_SPEAR_LUNGE_2);

    /**
     * The {@code minecraft:item.spear.lunge_3} sound event.
     */
    public static final SoundEventDefinition ITEM_SPEAR_LUNGE_3 = of(SoundEventKeys.ITEM_SPEAR_LUNGE_3);

    /**
     * The {@code minecraft:item.spear.use} sound event.
     */
    public static final SoundEventDefinition ITEM_SPEAR_USE = of(SoundEventKeys.ITEM_SPEAR_USE);

    /**
     * The {@code minecraft:item.spear_wood.attack} sound event.
     */
    public static final SoundEventDefinition ITEM_SPEAR_WOOD_ATTACK = of(SoundEventKeys.ITEM_SPEAR_WOOD_ATTACK);

    /**
     * The {@code minecraft:item.spear_wood.hit} sound event.
     */
    public static final SoundEventDefinition ITEM_SPEAR_WOOD_HIT = of(SoundEventKeys.ITEM_SPEAR_WOOD_HIT);

    /**
     * The {@code minecraft:item.spear_wood.use} sound event.
     */
    public static final SoundEventDefinition ITEM_SPEAR_WOOD_USE = of(SoundEventKeys.ITEM_SPEAR_WOOD_USE);

    /**
     * The {@code minecraft:item.spyglass.stop_using} sound event.
     */
    public static final SoundEventDefinition ITEM_SPYGLASS_STOP_USING = of(SoundEventKeys.ITEM_SPYGLASS_STOP_USING);

    /**
     * The {@code minecraft:item.spyglass.use} sound event.
     */
    public static final SoundEventDefinition ITEM_SPYGLASS_USE = of(SoundEventKeys.ITEM_SPYGLASS_USE);

    /**
     * The {@code minecraft:item.totem.use} sound event.
     */
    public static final SoundEventDefinition ITEM_TOTEM_USE = of(SoundEventKeys.ITEM_TOTEM_USE);

    /**
     * The {@code minecraft:item.trident.hit} sound event.
     */
    public static final SoundEventDefinition ITEM_TRIDENT_HIT = of(SoundEventKeys.ITEM_TRIDENT_HIT);

    /**
     * The {@code minecraft:item.trident.hit_ground} sound event.
     */
    public static final SoundEventDefinition ITEM_TRIDENT_HIT_GROUND = of(SoundEventKeys.ITEM_TRIDENT_HIT_GROUND);

    /**
     * The {@code minecraft:item.trident.return} sound event.
     */
    public static final SoundEventDefinition ITEM_TRIDENT_RETURN = of(SoundEventKeys.ITEM_TRIDENT_RETURN);

    /**
     * The {@code minecraft:item.trident.riptide_1} sound event.
     */
    public static final SoundEventDefinition ITEM_TRIDENT_RIPTIDE_1 = of(SoundEventKeys.ITEM_TRIDENT_RIPTIDE_1);

    /**
     * The {@code minecraft:item.trident.riptide_2} sound event.
     */
    public static final SoundEventDefinition ITEM_TRIDENT_RIPTIDE_2 = of(SoundEventKeys.ITEM_TRIDENT_RIPTIDE_2);

    /**
     * The {@code minecraft:item.trident.riptide_3} sound event.
     */
    public static final SoundEventDefinition ITEM_TRIDENT_RIPTIDE_3 = of(SoundEventKeys.ITEM_TRIDENT_RIPTIDE_3);

    /**
     * The {@code minecraft:item.trident.throw} sound event.
     */
    public static final SoundEventDefinition ITEM_TRIDENT_THROW = of(SoundEventKeys.ITEM_TRIDENT_THROW);

    /**
     * The {@code minecraft:item.trident.thunder} sound event.
     */
    public static final SoundEventDefinition ITEM_TRIDENT_THUNDER = of(SoundEventKeys.ITEM_TRIDENT_THUNDER);

    /**
     * The {@code minecraft:item.wolf_armor.break} sound event.
     */
    public static final SoundEventDefinition ITEM_WOLF_ARMOR_BREAK = of(SoundEventKeys.ITEM_WOLF_ARMOR_BREAK);

    /**
     * The {@code minecraft:item.wolf_armor.crack} sound event.
     */
    public static final SoundEventDefinition ITEM_WOLF_ARMOR_CRACK = of(SoundEventKeys.ITEM_WOLF_ARMOR_CRACK);

    /**
     * The {@code minecraft:item.wolf_armor.damage} sound event.
     */
    public static final SoundEventDefinition ITEM_WOLF_ARMOR_DAMAGE = of(SoundEventKeys.ITEM_WOLF_ARMOR_DAMAGE);

    /**
     * The {@code minecraft:item.wolf_armor.repair} sound event.
     */
    public static final SoundEventDefinition ITEM_WOLF_ARMOR_REPAIR = of(SoundEventKeys.ITEM_WOLF_ARMOR_REPAIR);

    /**
     * The {@code minecraft:music.creative} sound event.
     */
    public static final SoundEventDefinition MUSIC_CREATIVE = of(SoundEventKeys.MUSIC_CREATIVE);

    /**
     * The {@code minecraft:music.credits} sound event.
     */
    public static final SoundEventDefinition MUSIC_CREDITS = of(SoundEventKeys.MUSIC_CREDITS);

    /**
     * The {@code minecraft:music.dragon} sound event.
     */
    public static final SoundEventDefinition MUSIC_DRAGON = of(SoundEventKeys.MUSIC_DRAGON);

    /**
     * The {@code minecraft:music.end} sound event.
     */
    public static final SoundEventDefinition MUSIC_END = of(SoundEventKeys.MUSIC_END);

    /**
     * The {@code minecraft:music.game} sound event.
     */
    public static final SoundEventDefinition MUSIC_GAME = of(SoundEventKeys.MUSIC_GAME);

    /**
     * The {@code minecraft:music.menu} sound event.
     */
    public static final SoundEventDefinition MUSIC_MENU = of(SoundEventKeys.MUSIC_MENU);

    /**
     * The {@code minecraft:music.nether.basalt_deltas} sound event.
     */
    public static final SoundEventDefinition MUSIC_NETHER_BASALT_DELTAS = of(SoundEventKeys.MUSIC_NETHER_BASALT_DELTAS);

    /**
     * The {@code minecraft:music.nether.crimson_forest} sound event.
     */
    public static final SoundEventDefinition MUSIC_NETHER_CRIMSON_FOREST = of(SoundEventKeys.MUSIC_NETHER_CRIMSON_FOREST);

    /**
     * The {@code minecraft:music.nether.nether_wastes} sound event.
     */
    public static final SoundEventDefinition MUSIC_NETHER_NETHER_WASTES = of(SoundEventKeys.MUSIC_NETHER_NETHER_WASTES);

    /**
     * The {@code minecraft:music.nether.soul_sand_valley} sound event.
     */
    public static final SoundEventDefinition MUSIC_NETHER_SOUL_SAND_VALLEY = of(SoundEventKeys.MUSIC_NETHER_SOUL_SAND_VALLEY);

    /**
     * The {@code minecraft:music.nether.warped_forest} sound event.
     */
    public static final SoundEventDefinition MUSIC_NETHER_WARPED_FOREST = of(SoundEventKeys.MUSIC_NETHER_WARPED_FOREST);

    /**
     * The {@code minecraft:music.overworld.badlands} sound event.
     */
    public static final SoundEventDefinition MUSIC_OVERWORLD_BADLANDS = of(SoundEventKeys.MUSIC_OVERWORLD_BADLANDS);

    /**
     * The {@code minecraft:music.overworld.bamboo_jungle} sound event.
     */
    public static final SoundEventDefinition MUSIC_OVERWORLD_BAMBOO_JUNGLE = of(SoundEventKeys.MUSIC_OVERWORLD_BAMBOO_JUNGLE);

    /**
     * The {@code minecraft:music.overworld.cherry_grove} sound event.
     */
    public static final SoundEventDefinition MUSIC_OVERWORLD_CHERRY_GROVE = of(SoundEventKeys.MUSIC_OVERWORLD_CHERRY_GROVE);

    /**
     * The {@code minecraft:music.overworld.deep_dark} sound event.
     */
    public static final SoundEventDefinition MUSIC_OVERWORLD_DEEP_DARK = of(SoundEventKeys.MUSIC_OVERWORLD_DEEP_DARK);

    /**
     * The {@code minecraft:music.overworld.desert} sound event.
     */
    public static final SoundEventDefinition MUSIC_OVERWORLD_DESERT = of(SoundEventKeys.MUSIC_OVERWORLD_DESERT);

    /**
     * The {@code minecraft:music.overworld.dripstone_caves} sound event.
     */
    public static final SoundEventDefinition MUSIC_OVERWORLD_DRIPSTONE_CAVES = of(SoundEventKeys.MUSIC_OVERWORLD_DRIPSTONE_CAVES);

    /**
     * The {@code minecraft:music.overworld.flower_forest} sound event.
     */
    public static final SoundEventDefinition MUSIC_OVERWORLD_FLOWER_FOREST = of(SoundEventKeys.MUSIC_OVERWORLD_FLOWER_FOREST);

    /**
     * The {@code minecraft:music.overworld.forest} sound event.
     */
    public static final SoundEventDefinition MUSIC_OVERWORLD_FOREST = of(SoundEventKeys.MUSIC_OVERWORLD_FOREST);

    /**
     * The {@code minecraft:music.overworld.frozen_peaks} sound event.
     */
    public static final SoundEventDefinition MUSIC_OVERWORLD_FROZEN_PEAKS = of(SoundEventKeys.MUSIC_OVERWORLD_FROZEN_PEAKS);

    /**
     * The {@code minecraft:music.overworld.grove} sound event.
     */
    public static final SoundEventDefinition MUSIC_OVERWORLD_GROVE = of(SoundEventKeys.MUSIC_OVERWORLD_GROVE);

    /**
     * The {@code minecraft:music.overworld.jagged_peaks} sound event.
     */
    public static final SoundEventDefinition MUSIC_OVERWORLD_JAGGED_PEAKS = of(SoundEventKeys.MUSIC_OVERWORLD_JAGGED_PEAKS);

    /**
     * The {@code minecraft:music.overworld.jungle} sound event.
     */
    public static final SoundEventDefinition MUSIC_OVERWORLD_JUNGLE = of(SoundEventKeys.MUSIC_OVERWORLD_JUNGLE);

    /**
     * The {@code minecraft:music.overworld.lush_caves} sound event.
     */
    public static final SoundEventDefinition MUSIC_OVERWORLD_LUSH_CAVES = of(SoundEventKeys.MUSIC_OVERWORLD_LUSH_CAVES);

    /**
     * The {@code minecraft:music.overworld.meadow} sound event.
     */
    public static final SoundEventDefinition MUSIC_OVERWORLD_MEADOW = of(SoundEventKeys.MUSIC_OVERWORLD_MEADOW);

    /**
     * The {@code minecraft:music.overworld.old_growth_taiga} sound event.
     */
    public static final SoundEventDefinition MUSIC_OVERWORLD_OLD_GROWTH_TAIGA = of(SoundEventKeys.MUSIC_OVERWORLD_OLD_GROWTH_TAIGA);

    /**
     * The {@code minecraft:music.overworld.snowy_slopes} sound event.
     */
    public static final SoundEventDefinition MUSIC_OVERWORLD_SNOWY_SLOPES = of(SoundEventKeys.MUSIC_OVERWORLD_SNOWY_SLOPES);

    /**
     * The {@code minecraft:music.overworld.sparse_jungle} sound event.
     */
    public static final SoundEventDefinition MUSIC_OVERWORLD_SPARSE_JUNGLE = of(SoundEventKeys.MUSIC_OVERWORLD_SPARSE_JUNGLE);

    /**
     * The {@code minecraft:music.overworld.stony_peaks} sound event.
     */
    public static final SoundEventDefinition MUSIC_OVERWORLD_STONY_PEAKS = of(SoundEventKeys.MUSIC_OVERWORLD_STONY_PEAKS);

    /**
     * The {@code minecraft:music.overworld.sulfur_caves} sound event.
     */
    public static final SoundEventDefinition MUSIC_OVERWORLD_SULFUR_CAVES = of(SoundEventKeys.MUSIC_OVERWORLD_SULFUR_CAVES);

    /**
     * The {@code minecraft:music.overworld.swamp} sound event.
     */
    public static final SoundEventDefinition MUSIC_OVERWORLD_SWAMP = of(SoundEventKeys.MUSIC_OVERWORLD_SWAMP);

    /**
     * The {@code minecraft:music.under_water} sound event.
     */
    public static final SoundEventDefinition MUSIC_UNDER_WATER = of(SoundEventKeys.MUSIC_UNDER_WATER);

    /**
     * The {@code minecraft:music_disc.11} sound event.
     */
    public static final SoundEventDefinition MUSIC_DISC_11 = of(SoundEventKeys.MUSIC_DISC_11);

    /**
     * The {@code minecraft:music_disc.13} sound event.
     */
    public static final SoundEventDefinition MUSIC_DISC_13 = of(SoundEventKeys.MUSIC_DISC_13);

    /**
     * The {@code minecraft:music_disc.5} sound event.
     */
    public static final SoundEventDefinition MUSIC_DISC_5 = of(SoundEventKeys.MUSIC_DISC_5);

    /**
     * The {@code minecraft:music_disc.blocks} sound event.
     */
    public static final SoundEventDefinition MUSIC_DISC_BLOCKS = of(SoundEventKeys.MUSIC_DISC_BLOCKS);

    /**
     * The {@code minecraft:music_disc.bounce} sound event.
     */
    public static final SoundEventDefinition MUSIC_DISC_BOUNCE = of(SoundEventKeys.MUSIC_DISC_BOUNCE);

    /**
     * The {@code minecraft:music_disc.cat} sound event.
     */
    public static final SoundEventDefinition MUSIC_DISC_CAT = of(SoundEventKeys.MUSIC_DISC_CAT);

    /**
     * The {@code minecraft:music_disc.chirp} sound event.
     */
    public static final SoundEventDefinition MUSIC_DISC_CHIRP = of(SoundEventKeys.MUSIC_DISC_CHIRP);

    /**
     * The {@code minecraft:music_disc.creator} sound event.
     */
    public static final SoundEventDefinition MUSIC_DISC_CREATOR = of(SoundEventKeys.MUSIC_DISC_CREATOR);

    /**
     * The {@code minecraft:music_disc.creator_music_box} sound event.
     */
    public static final SoundEventDefinition MUSIC_DISC_CREATOR_MUSIC_BOX = of(SoundEventKeys.MUSIC_DISC_CREATOR_MUSIC_BOX);

    /**
     * The {@code minecraft:music_disc.far} sound event.
     */
    public static final SoundEventDefinition MUSIC_DISC_FAR = of(SoundEventKeys.MUSIC_DISC_FAR);

    /**
     * The {@code minecraft:music_disc.flurry} sound event.
     */
    public static final SoundEventDefinition MUSIC_DISC_FLURRY = of(SoundEventKeys.MUSIC_DISC_FLURRY);

    /**
     * The {@code minecraft:music_disc.lava_chicken} sound event.
     */
    public static final SoundEventDefinition MUSIC_DISC_LAVA_CHICKEN = of(SoundEventKeys.MUSIC_DISC_LAVA_CHICKEN);

    /**
     * The {@code minecraft:music_disc.mall} sound event.
     */
    public static final SoundEventDefinition MUSIC_DISC_MALL = of(SoundEventKeys.MUSIC_DISC_MALL);

    /**
     * The {@code minecraft:music_disc.mellohi} sound event.
     */
    public static final SoundEventDefinition MUSIC_DISC_MELLOHI = of(SoundEventKeys.MUSIC_DISC_MELLOHI);

    /**
     * The {@code minecraft:music_disc.otherside} sound event.
     */
    public static final SoundEventDefinition MUSIC_DISC_OTHERSIDE = of(SoundEventKeys.MUSIC_DISC_OTHERSIDE);

    /**
     * The {@code minecraft:music_disc.pigstep} sound event.
     */
    public static final SoundEventDefinition MUSIC_DISC_PIGSTEP = of(SoundEventKeys.MUSIC_DISC_PIGSTEP);

    /**
     * The {@code minecraft:music_disc.precipice} sound event.
     */
    public static final SoundEventDefinition MUSIC_DISC_PRECIPICE = of(SoundEventKeys.MUSIC_DISC_PRECIPICE);

    /**
     * The {@code minecraft:music_disc.relic} sound event.
     */
    public static final SoundEventDefinition MUSIC_DISC_RELIC = of(SoundEventKeys.MUSIC_DISC_RELIC);

    /**
     * The {@code minecraft:music_disc.stal} sound event.
     */
    public static final SoundEventDefinition MUSIC_DISC_STAL = of(SoundEventKeys.MUSIC_DISC_STAL);

    /**
     * The {@code minecraft:music_disc.strad} sound event.
     */
    public static final SoundEventDefinition MUSIC_DISC_STRAD = of(SoundEventKeys.MUSIC_DISC_STRAD);

    /**
     * The {@code minecraft:music_disc.tears} sound event.
     */
    public static final SoundEventDefinition MUSIC_DISC_TEARS = of(SoundEventKeys.MUSIC_DISC_TEARS);

    /**
     * The {@code minecraft:music_disc.wait} sound event.
     */
    public static final SoundEventDefinition MUSIC_DISC_WAIT = of(SoundEventKeys.MUSIC_DISC_WAIT);

    /**
     * The {@code minecraft:music_disc.ward} sound event.
     */
    public static final SoundEventDefinition MUSIC_DISC_WARD = of(SoundEventKeys.MUSIC_DISC_WARD);

    /**
     * The {@code minecraft:particle.soul_escape} sound event.
     */
    public static final SoundEventDefinition PARTICLE_SOUL_ESCAPE = of(SoundEventKeys.PARTICLE_SOUL_ESCAPE);

    /**
     * The {@code minecraft:ui.button.click} sound event.
     */
    public static final SoundEventDefinition UI_BUTTON_CLICK = of(SoundEventKeys.UI_BUTTON_CLICK);

    /**
     * The {@code minecraft:ui.cartography_table.take_result} sound event.
     */
    public static final SoundEventDefinition UI_CARTOGRAPHY_TABLE_TAKE_RESULT = of(SoundEventKeys.UI_CARTOGRAPHY_TABLE_TAKE_RESULT);

    /**
     * The {@code minecraft:ui.hud.bubble_pop} sound event.
     */
    public static final SoundEventDefinition UI_HUD_BUBBLE_POP = of(SoundEventKeys.UI_HUD_BUBBLE_POP);

    /**
     * The {@code minecraft:ui.loom.select_pattern} sound event.
     */
    public static final SoundEventDefinition UI_LOOM_SELECT_PATTERN = of(SoundEventKeys.UI_LOOM_SELECT_PATTERN);

    /**
     * The {@code minecraft:ui.loom.take_result} sound event.
     */
    public static final SoundEventDefinition UI_LOOM_TAKE_RESULT = of(SoundEventKeys.UI_LOOM_TAKE_RESULT);

    /**
     * The {@code minecraft:ui.stonecutter.select_recipe} sound event.
     */
    public static final SoundEventDefinition UI_STONECUTTER_SELECT_RECIPE = of(SoundEventKeys.UI_STONECUTTER_SELECT_RECIPE);

    /**
     * The {@code minecraft:ui.stonecutter.take_result} sound event.
     */
    public static final SoundEventDefinition UI_STONECUTTER_TAKE_RESULT = of(SoundEventKeys.UI_STONECUTTER_TAKE_RESULT);

    /**
     * The {@code minecraft:ui.toast.challenge_complete} sound event.
     */
    public static final SoundEventDefinition UI_TOAST_CHALLENGE_COMPLETE = of(SoundEventKeys.UI_TOAST_CHALLENGE_COMPLETE);

    /**
     * The {@code minecraft:ui.toast.in} sound event.
     */
    public static final SoundEventDefinition UI_TOAST_IN = of(SoundEventKeys.UI_TOAST_IN);

    /**
     * The {@code minecraft:ui.toast.out} sound event.
     */
    public static final SoundEventDefinition UI_TOAST_OUT = of(SoundEventKeys.UI_TOAST_OUT);

    /**
     * The {@code minecraft:weather.end_flash} sound event.
     */
    public static final SoundEventDefinition WEATHER_END_FLASH = of(SoundEventKeys.WEATHER_END_FLASH);

    /**
     * The {@code minecraft:weather.rain} sound event.
     */
    public static final SoundEventDefinition WEATHER_RAIN = of(SoundEventKeys.WEATHER_RAIN);

    /**
     * The {@code minecraft:weather.rain.above} sound event.
     */
    public static final SoundEventDefinition WEATHER_RAIN_ABOVE = of(SoundEventKeys.WEATHER_RAIN_ABOVE);

    private SoundEvents() {
        throw new UnsupportedOperationException("SoundEvents cannot be instantiated.");
    }

    /**
     * {@return the definition of a registered sound event: the sound of its own key, heard at a range that
     * depends on its volume}
     *
     * @param key the key of the sound event
     * @since 0.1.0
     */
    public static SoundEventDefinition of(final TypedKey<SoundEventDefinition> key) {
        return new SoundEventDefinition(key.key(), Optional.empty());
    }
}
