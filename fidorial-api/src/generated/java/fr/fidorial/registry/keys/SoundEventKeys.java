package fr.fidorial.registry.keys;

import fr.fidorial.annotation.MinecraftData;
import fr.fidorial.registry.RegistryKey;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.sound.SoundEventDefinition;
import java.util.List;
import java.util.stream.Stream;
import net.kyori.adventure.key.KeyPattern;

/**
 * Typed keys for entries in the {@code minecraft:sound_event} registry.
 */
@MinecraftData
public final class SoundEventKeys {
    /**
     * Key for {@code minecraft:ambient.basalt_deltas.additions}.
     */
    public static final TypedKey<SoundEventDefinition> AMBIENT_BASALT_DELTAS_ADDITIONS = create("ambient.basalt_deltas.additions");

    /**
     * Key for {@code minecraft:ambient.basalt_deltas.loop}.
     */
    public static final TypedKey<SoundEventDefinition> AMBIENT_BASALT_DELTAS_LOOP = create("ambient.basalt_deltas.loop");

    /**
     * Key for {@code minecraft:ambient.basalt_deltas.mood}.
     */
    public static final TypedKey<SoundEventDefinition> AMBIENT_BASALT_DELTAS_MOOD = create("ambient.basalt_deltas.mood");

    /**
     * Key for {@code minecraft:ambient.cave}.
     */
    public static final TypedKey<SoundEventDefinition> AMBIENT_CAVE = create("ambient.cave");

    /**
     * Key for {@code minecraft:ambient.crimson_forest.additions}.
     */
    public static final TypedKey<SoundEventDefinition> AMBIENT_CRIMSON_FOREST_ADDITIONS = create("ambient.crimson_forest.additions");

    /**
     * Key for {@code minecraft:ambient.crimson_forest.loop}.
     */
    public static final TypedKey<SoundEventDefinition> AMBIENT_CRIMSON_FOREST_LOOP = create("ambient.crimson_forest.loop");

    /**
     * Key for {@code minecraft:ambient.crimson_forest.mood}.
     */
    public static final TypedKey<SoundEventDefinition> AMBIENT_CRIMSON_FOREST_MOOD = create("ambient.crimson_forest.mood");

    /**
     * Key for {@code minecraft:ambient.nether_wastes.additions}.
     */
    public static final TypedKey<SoundEventDefinition> AMBIENT_NETHER_WASTES_ADDITIONS = create("ambient.nether_wastes.additions");

    /**
     * Key for {@code minecraft:ambient.nether_wastes.loop}.
     */
    public static final TypedKey<SoundEventDefinition> AMBIENT_NETHER_WASTES_LOOP = create("ambient.nether_wastes.loop");

    /**
     * Key for {@code minecraft:ambient.nether_wastes.mood}.
     */
    public static final TypedKey<SoundEventDefinition> AMBIENT_NETHER_WASTES_MOOD = create("ambient.nether_wastes.mood");

    /**
     * Key for {@code minecraft:ambient.soul_sand_valley.additions}.
     */
    public static final TypedKey<SoundEventDefinition> AMBIENT_SOUL_SAND_VALLEY_ADDITIONS = create("ambient.soul_sand_valley.additions");

    /**
     * Key for {@code minecraft:ambient.soul_sand_valley.loop}.
     */
    public static final TypedKey<SoundEventDefinition> AMBIENT_SOUL_SAND_VALLEY_LOOP = create("ambient.soul_sand_valley.loop");

    /**
     * Key for {@code minecraft:ambient.soul_sand_valley.mood}.
     */
    public static final TypedKey<SoundEventDefinition> AMBIENT_SOUL_SAND_VALLEY_MOOD = create("ambient.soul_sand_valley.mood");

    /**
     * Key for {@code minecraft:ambient.underwater.enter}.
     */
    public static final TypedKey<SoundEventDefinition> AMBIENT_UNDERWATER_ENTER = create("ambient.underwater.enter");

    /**
     * Key for {@code minecraft:ambient.underwater.exit}.
     */
    public static final TypedKey<SoundEventDefinition> AMBIENT_UNDERWATER_EXIT = create("ambient.underwater.exit");

    /**
     * Key for {@code minecraft:ambient.underwater.loop}.
     */
    public static final TypedKey<SoundEventDefinition> AMBIENT_UNDERWATER_LOOP = create("ambient.underwater.loop");

    /**
     * Key for {@code minecraft:ambient.underwater.loop.additions}.
     */
    public static final TypedKey<SoundEventDefinition> AMBIENT_UNDERWATER_LOOP_ADDITIONS = create("ambient.underwater.loop.additions");

    /**
     * Key for {@code minecraft:ambient.underwater.loop.additions.rare}.
     */
    public static final TypedKey<SoundEventDefinition> AMBIENT_UNDERWATER_LOOP_ADDITIONS_RARE = create("ambient.underwater.loop.additions.rare");

    /**
     * Key for {@code minecraft:ambient.underwater.loop.additions.ultra_rare}.
     */
    public static final TypedKey<SoundEventDefinition> AMBIENT_UNDERWATER_LOOP_ADDITIONS_ULTRA_RARE = create("ambient.underwater.loop.additions.ultra_rare");

    /**
     * Key for {@code minecraft:ambient.warped_forest.additions}.
     */
    public static final TypedKey<SoundEventDefinition> AMBIENT_WARPED_FOREST_ADDITIONS = create("ambient.warped_forest.additions");

    /**
     * Key for {@code minecraft:ambient.warped_forest.loop}.
     */
    public static final TypedKey<SoundEventDefinition> AMBIENT_WARPED_FOREST_LOOP = create("ambient.warped_forest.loop");

    /**
     * Key for {@code minecraft:ambient.warped_forest.mood}.
     */
    public static final TypedKey<SoundEventDefinition> AMBIENT_WARPED_FOREST_MOOD = create("ambient.warped_forest.mood");

    /**
     * Key for {@code minecraft:block.amethyst_block.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_AMETHYST_BLOCK_BREAK = create("block.amethyst_block.break");

    /**
     * Key for {@code minecraft:block.amethyst_block.chime}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_AMETHYST_BLOCK_CHIME = create("block.amethyst_block.chime");

    /**
     * Key for {@code minecraft:block.amethyst_block.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_AMETHYST_BLOCK_FALL = create("block.amethyst_block.fall");

    /**
     * Key for {@code minecraft:block.amethyst_block.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_AMETHYST_BLOCK_HIT = create("block.amethyst_block.hit");

    /**
     * Key for {@code minecraft:block.amethyst_block.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_AMETHYST_BLOCK_PLACE = create("block.amethyst_block.place");

    /**
     * Key for {@code minecraft:block.amethyst_block.resonate}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_AMETHYST_BLOCK_RESONATE = create("block.amethyst_block.resonate");

    /**
     * Key for {@code minecraft:block.amethyst_block.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_AMETHYST_BLOCK_STEP = create("block.amethyst_block.step");

    /**
     * Key for {@code minecraft:block.amethyst_cluster.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_AMETHYST_CLUSTER_BREAK = create("block.amethyst_cluster.break");

    /**
     * Key for {@code minecraft:block.amethyst_cluster.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_AMETHYST_CLUSTER_FALL = create("block.amethyst_cluster.fall");

    /**
     * Key for {@code minecraft:block.amethyst_cluster.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_AMETHYST_CLUSTER_HIT = create("block.amethyst_cluster.hit");

    /**
     * Key for {@code minecraft:block.amethyst_cluster.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_AMETHYST_CLUSTER_PLACE = create("block.amethyst_cluster.place");

    /**
     * Key for {@code minecraft:block.amethyst_cluster.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_AMETHYST_CLUSTER_STEP = create("block.amethyst_cluster.step");

    /**
     * Key for {@code minecraft:block.ancient_debris.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_ANCIENT_DEBRIS_BREAK = create("block.ancient_debris.break");

    /**
     * Key for {@code minecraft:block.ancient_debris.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_ANCIENT_DEBRIS_FALL = create("block.ancient_debris.fall");

    /**
     * Key for {@code minecraft:block.ancient_debris.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_ANCIENT_DEBRIS_HIT = create("block.ancient_debris.hit");

    /**
     * Key for {@code minecraft:block.ancient_debris.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_ANCIENT_DEBRIS_PLACE = create("block.ancient_debris.place");

    /**
     * Key for {@code minecraft:block.ancient_debris.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_ANCIENT_DEBRIS_STEP = create("block.ancient_debris.step");

    /**
     * Key for {@code minecraft:block.anvil.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_ANVIL_BREAK = create("block.anvil.break");

    /**
     * Key for {@code minecraft:block.anvil.destroy}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_ANVIL_DESTROY = create("block.anvil.destroy");

    /**
     * Key for {@code minecraft:block.anvil.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_ANVIL_FALL = create("block.anvil.fall");

    /**
     * Key for {@code minecraft:block.anvil.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_ANVIL_HIT = create("block.anvil.hit");

    /**
     * Key for {@code minecraft:block.anvil.land}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_ANVIL_LAND = create("block.anvil.land");

    /**
     * Key for {@code minecraft:block.anvil.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_ANVIL_PLACE = create("block.anvil.place");

    /**
     * Key for {@code minecraft:block.anvil.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_ANVIL_STEP = create("block.anvil.step");

    /**
     * Key for {@code minecraft:block.anvil.use}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_ANVIL_USE = create("block.anvil.use");

    /**
     * Key for {@code minecraft:block.azalea.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_AZALEA_BREAK = create("block.azalea.break");

    /**
     * Key for {@code minecraft:block.azalea.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_AZALEA_FALL = create("block.azalea.fall");

    /**
     * Key for {@code minecraft:block.azalea.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_AZALEA_HIT = create("block.azalea.hit");

    /**
     * Key for {@code minecraft:block.azalea.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_AZALEA_PLACE = create("block.azalea.place");

    /**
     * Key for {@code minecraft:block.azalea.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_AZALEA_STEP = create("block.azalea.step");

    /**
     * Key for {@code minecraft:block.azalea_leaves.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_AZALEA_LEAVES_BREAK = create("block.azalea_leaves.break");

    /**
     * Key for {@code minecraft:block.azalea_leaves.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_AZALEA_LEAVES_FALL = create("block.azalea_leaves.fall");

    /**
     * Key for {@code minecraft:block.azalea_leaves.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_AZALEA_LEAVES_HIT = create("block.azalea_leaves.hit");

    /**
     * Key for {@code minecraft:block.azalea_leaves.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_AZALEA_LEAVES_PLACE = create("block.azalea_leaves.place");

    /**
     * Key for {@code minecraft:block.azalea_leaves.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_AZALEA_LEAVES_STEP = create("block.azalea_leaves.step");

    /**
     * Key for {@code minecraft:block.bamboo.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_BAMBOO_BREAK = create("block.bamboo.break");

    /**
     * Key for {@code minecraft:block.bamboo.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_BAMBOO_FALL = create("block.bamboo.fall");

    /**
     * Key for {@code minecraft:block.bamboo.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_BAMBOO_HIT = create("block.bamboo.hit");

    /**
     * Key for {@code minecraft:block.bamboo.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_BAMBOO_PLACE = create("block.bamboo.place");

    /**
     * Key for {@code minecraft:block.bamboo.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_BAMBOO_STEP = create("block.bamboo.step");

    /**
     * Key for {@code minecraft:block.bamboo_sapling.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_BAMBOO_SAPLING_BREAK = create("block.bamboo_sapling.break");

    /**
     * Key for {@code minecraft:block.bamboo_sapling.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_BAMBOO_SAPLING_HIT = create("block.bamboo_sapling.hit");

    /**
     * Key for {@code minecraft:block.bamboo_sapling.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_BAMBOO_SAPLING_PLACE = create("block.bamboo_sapling.place");

    /**
     * Key for {@code minecraft:block.bamboo_wood.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_BAMBOO_WOOD_BREAK = create("block.bamboo_wood.break");

    /**
     * Key for {@code minecraft:block.bamboo_wood.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_BAMBOO_WOOD_FALL = create("block.bamboo_wood.fall");

    /**
     * Key for {@code minecraft:block.bamboo_wood.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_BAMBOO_WOOD_HIT = create("block.bamboo_wood.hit");

    /**
     * Key for {@code minecraft:block.bamboo_wood.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_BAMBOO_WOOD_PLACE = create("block.bamboo_wood.place");

    /**
     * Key for {@code minecraft:block.bamboo_wood.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_BAMBOO_WOOD_STEP = create("block.bamboo_wood.step");

    /**
     * Key for {@code minecraft:block.bamboo_wood_button.click_off}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_BAMBOO_WOOD_BUTTON_CLICK_OFF = create("block.bamboo_wood_button.click_off");

    /**
     * Key for {@code minecraft:block.bamboo_wood_button.click_on}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_BAMBOO_WOOD_BUTTON_CLICK_ON = create("block.bamboo_wood_button.click_on");

    /**
     * Key for {@code minecraft:block.bamboo_wood_door.close}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_BAMBOO_WOOD_DOOR_CLOSE = create("block.bamboo_wood_door.close");

    /**
     * Key for {@code minecraft:block.bamboo_wood_door.open}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_BAMBOO_WOOD_DOOR_OPEN = create("block.bamboo_wood_door.open");

    /**
     * Key for {@code minecraft:block.bamboo_wood_fence_gate.close}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_BAMBOO_WOOD_FENCE_GATE_CLOSE = create("block.bamboo_wood_fence_gate.close");

    /**
     * Key for {@code minecraft:block.bamboo_wood_fence_gate.open}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_BAMBOO_WOOD_FENCE_GATE_OPEN = create("block.bamboo_wood_fence_gate.open");

    /**
     * Key for {@code minecraft:block.bamboo_wood_hanging_sign.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_BAMBOO_WOOD_HANGING_SIGN_BREAK = create("block.bamboo_wood_hanging_sign.break");

    /**
     * Key for {@code minecraft:block.bamboo_wood_hanging_sign.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_BAMBOO_WOOD_HANGING_SIGN_FALL = create("block.bamboo_wood_hanging_sign.fall");

    /**
     * Key for {@code minecraft:block.bamboo_wood_hanging_sign.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_BAMBOO_WOOD_HANGING_SIGN_HIT = create("block.bamboo_wood_hanging_sign.hit");

    /**
     * Key for {@code minecraft:block.bamboo_wood_hanging_sign.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_BAMBOO_WOOD_HANGING_SIGN_PLACE = create("block.bamboo_wood_hanging_sign.place");

    /**
     * Key for {@code minecraft:block.bamboo_wood_hanging_sign.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_BAMBOO_WOOD_HANGING_SIGN_STEP = create("block.bamboo_wood_hanging_sign.step");

    /**
     * Key for {@code minecraft:block.bamboo_wood_pressure_plate.click_off}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_BAMBOO_WOOD_PRESSURE_PLATE_CLICK_OFF = create("block.bamboo_wood_pressure_plate.click_off");

    /**
     * Key for {@code minecraft:block.bamboo_wood_pressure_plate.click_on}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_BAMBOO_WOOD_PRESSURE_PLATE_CLICK_ON = create("block.bamboo_wood_pressure_plate.click_on");

    /**
     * Key for {@code minecraft:block.bamboo_wood_trapdoor.close}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_BAMBOO_WOOD_TRAPDOOR_CLOSE = create("block.bamboo_wood_trapdoor.close");

    /**
     * Key for {@code minecraft:block.bamboo_wood_trapdoor.open}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_BAMBOO_WOOD_TRAPDOOR_OPEN = create("block.bamboo_wood_trapdoor.open");

    /**
     * Key for {@code minecraft:block.barrel.close}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_BARREL_CLOSE = create("block.barrel.close");

    /**
     * Key for {@code minecraft:block.barrel.open}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_BARREL_OPEN = create("block.barrel.open");

    /**
     * Key for {@code minecraft:block.basalt.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_BASALT_BREAK = create("block.basalt.break");

    /**
     * Key for {@code minecraft:block.basalt.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_BASALT_FALL = create("block.basalt.fall");

    /**
     * Key for {@code minecraft:block.basalt.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_BASALT_HIT = create("block.basalt.hit");

    /**
     * Key for {@code minecraft:block.basalt.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_BASALT_PLACE = create("block.basalt.place");

    /**
     * Key for {@code minecraft:block.basalt.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_BASALT_STEP = create("block.basalt.step");

    /**
     * Key for {@code minecraft:block.beacon.activate}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_BEACON_ACTIVATE = create("block.beacon.activate");

    /**
     * Key for {@code minecraft:block.beacon.ambient}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_BEACON_AMBIENT = create("block.beacon.ambient");

    /**
     * Key for {@code minecraft:block.beacon.deactivate}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_BEACON_DEACTIVATE = create("block.beacon.deactivate");

    /**
     * Key for {@code minecraft:block.beacon.power_select}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_BEACON_POWER_SELECT = create("block.beacon.power_select");

    /**
     * Key for {@code minecraft:block.beehive.drip}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_BEEHIVE_DRIP = create("block.beehive.drip");

    /**
     * Key for {@code minecraft:block.beehive.enter}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_BEEHIVE_ENTER = create("block.beehive.enter");

    /**
     * Key for {@code minecraft:block.beehive.exit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_BEEHIVE_EXIT = create("block.beehive.exit");

    /**
     * Key for {@code minecraft:block.beehive.shear}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_BEEHIVE_SHEAR = create("block.beehive.shear");

    /**
     * Key for {@code minecraft:block.beehive.work}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_BEEHIVE_WORK = create("block.beehive.work");

    /**
     * Key for {@code minecraft:block.bell.resonate}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_BELL_RESONATE = create("block.bell.resonate");

    /**
     * Key for {@code minecraft:block.bell.use}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_BELL_USE = create("block.bell.use");

    /**
     * Key for {@code minecraft:block.big_dripleaf.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_BIG_DRIPLEAF_BREAK = create("block.big_dripleaf.break");

    /**
     * Key for {@code minecraft:block.big_dripleaf.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_BIG_DRIPLEAF_FALL = create("block.big_dripleaf.fall");

    /**
     * Key for {@code minecraft:block.big_dripleaf.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_BIG_DRIPLEAF_HIT = create("block.big_dripleaf.hit");

    /**
     * Key for {@code minecraft:block.big_dripleaf.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_BIG_DRIPLEAF_PLACE = create("block.big_dripleaf.place");

    /**
     * Key for {@code minecraft:block.big_dripleaf.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_BIG_DRIPLEAF_STEP = create("block.big_dripleaf.step");

    /**
     * Key for {@code minecraft:block.big_dripleaf.tilt_down}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_BIG_DRIPLEAF_TILT_DOWN = create("block.big_dripleaf.tilt_down");

    /**
     * Key for {@code minecraft:block.big_dripleaf.tilt_up}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_BIG_DRIPLEAF_TILT_UP = create("block.big_dripleaf.tilt_up");

    /**
     * Key for {@code minecraft:block.blastfurnace.fire_crackle}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_BLASTFURNACE_FIRE_CRACKLE = create("block.blastfurnace.fire_crackle");

    /**
     * Key for {@code minecraft:block.blue_ice.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_BLUE_ICE_BREAK = create("block.blue_ice.break");

    /**
     * Key for {@code minecraft:block.blue_ice.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_BLUE_ICE_FALL = create("block.blue_ice.fall");

    /**
     * Key for {@code minecraft:block.blue_ice.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_BLUE_ICE_HIT = create("block.blue_ice.hit");

    /**
     * Key for {@code minecraft:block.blue_ice.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_BLUE_ICE_PLACE = create("block.blue_ice.place");

    /**
     * Key for {@code minecraft:block.blue_ice.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_BLUE_ICE_STEP = create("block.blue_ice.step");

    /**
     * Key for {@code minecraft:block.bone_block.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_BONE_BLOCK_BREAK = create("block.bone_block.break");

    /**
     * Key for {@code minecraft:block.bone_block.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_BONE_BLOCK_FALL = create("block.bone_block.fall");

    /**
     * Key for {@code minecraft:block.bone_block.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_BONE_BLOCK_HIT = create("block.bone_block.hit");

    /**
     * Key for {@code minecraft:block.bone_block.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_BONE_BLOCK_PLACE = create("block.bone_block.place");

    /**
     * Key for {@code minecraft:block.bone_block.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_BONE_BLOCK_STEP = create("block.bone_block.step");

    /**
     * Key for {@code minecraft:block.brewing_stand.brew}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_BREWING_STAND_BREW = create("block.brewing_stand.brew");

    /**
     * Key for {@code minecraft:block.brittle_ice.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_BRITTLE_ICE_BREAK = create("block.brittle_ice.break");

    /**
     * Key for {@code minecraft:block.brittle_ice.crack}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_BRITTLE_ICE_CRACK = create("block.brittle_ice.crack");

    /**
     * Key for {@code minecraft:block.brittle_ice.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_BRITTLE_ICE_FALL = create("block.brittle_ice.fall");

    /**
     * Key for {@code minecraft:block.brittle_ice.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_BRITTLE_ICE_HIT = create("block.brittle_ice.hit");

    /**
     * Key for {@code minecraft:block.brittle_ice.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_BRITTLE_ICE_PLACE = create("block.brittle_ice.place");

    /**
     * Key for {@code minecraft:block.brittle_ice.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_BRITTLE_ICE_STEP = create("block.brittle_ice.step");

    /**
     * Key for {@code minecraft:block.bubble_column.bubble_pop}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_BUBBLE_COLUMN_BUBBLE_POP = create("block.bubble_column.bubble_pop");

    /**
     * Key for {@code minecraft:block.bubble_column.upwards_ambient}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_BUBBLE_COLUMN_UPWARDS_AMBIENT = create("block.bubble_column.upwards_ambient");

    /**
     * Key for {@code minecraft:block.bubble_column.upwards_inside}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_BUBBLE_COLUMN_UPWARDS_INSIDE = create("block.bubble_column.upwards_inside");

    /**
     * Key for {@code minecraft:block.bubble_column.whirlpool_ambient}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_BUBBLE_COLUMN_WHIRLPOOL_AMBIENT = create("block.bubble_column.whirlpool_ambient");

    /**
     * Key for {@code minecraft:block.bubble_column.whirlpool_inside}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_BUBBLE_COLUMN_WHIRLPOOL_INSIDE = create("block.bubble_column.whirlpool_inside");

    /**
     * Key for {@code minecraft:block.cactus_flower.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_CACTUS_FLOWER_BREAK = create("block.cactus_flower.break");

    /**
     * Key for {@code minecraft:block.cactus_flower.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_CACTUS_FLOWER_PLACE = create("block.cactus_flower.place");

    /**
     * Key for {@code minecraft:block.cake.add_candle}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_CAKE_ADD_CANDLE = create("block.cake.add_candle");

    /**
     * Key for {@code minecraft:block.calcite.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_CALCITE_BREAK = create("block.calcite.break");

    /**
     * Key for {@code minecraft:block.calcite.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_CALCITE_FALL = create("block.calcite.fall");

    /**
     * Key for {@code minecraft:block.calcite.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_CALCITE_HIT = create("block.calcite.hit");

    /**
     * Key for {@code minecraft:block.calcite.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_CALCITE_PLACE = create("block.calcite.place");

    /**
     * Key for {@code minecraft:block.calcite.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_CALCITE_STEP = create("block.calcite.step");

    /**
     * Key for {@code minecraft:block.campfire.crackle}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_CAMPFIRE_CRACKLE = create("block.campfire.crackle");

    /**
     * Key for {@code minecraft:block.candle.ambient}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_CANDLE_AMBIENT = create("block.candle.ambient");

    /**
     * Key for {@code minecraft:block.candle.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_CANDLE_BREAK = create("block.candle.break");

    /**
     * Key for {@code minecraft:block.candle.extinguish}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_CANDLE_EXTINGUISH = create("block.candle.extinguish");

    /**
     * Key for {@code minecraft:block.candle.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_CANDLE_FALL = create("block.candle.fall");

    /**
     * Key for {@code minecraft:block.candle.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_CANDLE_HIT = create("block.candle.hit");

    /**
     * Key for {@code minecraft:block.candle.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_CANDLE_PLACE = create("block.candle.place");

    /**
     * Key for {@code minecraft:block.candle.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_CANDLE_STEP = create("block.candle.step");

    /**
     * Key for {@code minecraft:block.cave_vines.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_CAVE_VINES_BREAK = create("block.cave_vines.break");

    /**
     * Key for {@code minecraft:block.cave_vines.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_CAVE_VINES_FALL = create("block.cave_vines.fall");

    /**
     * Key for {@code minecraft:block.cave_vines.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_CAVE_VINES_HIT = create("block.cave_vines.hit");

    /**
     * Key for {@code minecraft:block.cave_vines.pick_berries}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_CAVE_VINES_PICK_BERRIES = create("block.cave_vines.pick_berries");

    /**
     * Key for {@code minecraft:block.cave_vines.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_CAVE_VINES_PLACE = create("block.cave_vines.place");

    /**
     * Key for {@code minecraft:block.cave_vines.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_CAVE_VINES_STEP = create("block.cave_vines.step");

    /**
     * Key for {@code minecraft:block.chain.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_CHAIN_BREAK = create("block.chain.break");

    /**
     * Key for {@code minecraft:block.chain.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_CHAIN_FALL = create("block.chain.fall");

    /**
     * Key for {@code minecraft:block.chain.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_CHAIN_HIT = create("block.chain.hit");

    /**
     * Key for {@code minecraft:block.chain.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_CHAIN_PLACE = create("block.chain.place");

    /**
     * Key for {@code minecraft:block.chain.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_CHAIN_STEP = create("block.chain.step");

    /**
     * Key for {@code minecraft:block.cherry_leaves.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_CHERRY_LEAVES_BREAK = create("block.cherry_leaves.break");

    /**
     * Key for {@code minecraft:block.cherry_leaves.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_CHERRY_LEAVES_FALL = create("block.cherry_leaves.fall");

    /**
     * Key for {@code minecraft:block.cherry_leaves.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_CHERRY_LEAVES_HIT = create("block.cherry_leaves.hit");

    /**
     * Key for {@code minecraft:block.cherry_leaves.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_CHERRY_LEAVES_PLACE = create("block.cherry_leaves.place");

    /**
     * Key for {@code minecraft:block.cherry_leaves.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_CHERRY_LEAVES_STEP = create("block.cherry_leaves.step");

    /**
     * Key for {@code minecraft:block.cherry_sapling.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_CHERRY_SAPLING_BREAK = create("block.cherry_sapling.break");

    /**
     * Key for {@code minecraft:block.cherry_sapling.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_CHERRY_SAPLING_FALL = create("block.cherry_sapling.fall");

    /**
     * Key for {@code minecraft:block.cherry_sapling.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_CHERRY_SAPLING_HIT = create("block.cherry_sapling.hit");

    /**
     * Key for {@code minecraft:block.cherry_sapling.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_CHERRY_SAPLING_PLACE = create("block.cherry_sapling.place");

    /**
     * Key for {@code minecraft:block.cherry_sapling.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_CHERRY_SAPLING_STEP = create("block.cherry_sapling.step");

    /**
     * Key for {@code minecraft:block.cherry_wood.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_CHERRY_WOOD_BREAK = create("block.cherry_wood.break");

    /**
     * Key for {@code minecraft:block.cherry_wood.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_CHERRY_WOOD_FALL = create("block.cherry_wood.fall");

    /**
     * Key for {@code minecraft:block.cherry_wood.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_CHERRY_WOOD_HIT = create("block.cherry_wood.hit");

    /**
     * Key for {@code minecraft:block.cherry_wood.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_CHERRY_WOOD_PLACE = create("block.cherry_wood.place");

    /**
     * Key for {@code minecraft:block.cherry_wood.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_CHERRY_WOOD_STEP = create("block.cherry_wood.step");

    /**
     * Key for {@code minecraft:block.cherry_wood_button.click_off}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_CHERRY_WOOD_BUTTON_CLICK_OFF = create("block.cherry_wood_button.click_off");

    /**
     * Key for {@code minecraft:block.cherry_wood_button.click_on}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_CHERRY_WOOD_BUTTON_CLICK_ON = create("block.cherry_wood_button.click_on");

    /**
     * Key for {@code minecraft:block.cherry_wood_door.close}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_CHERRY_WOOD_DOOR_CLOSE = create("block.cherry_wood_door.close");

    /**
     * Key for {@code minecraft:block.cherry_wood_door.open}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_CHERRY_WOOD_DOOR_OPEN = create("block.cherry_wood_door.open");

    /**
     * Key for {@code minecraft:block.cherry_wood_fence_gate.close}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_CHERRY_WOOD_FENCE_GATE_CLOSE = create("block.cherry_wood_fence_gate.close");

    /**
     * Key for {@code minecraft:block.cherry_wood_fence_gate.open}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_CHERRY_WOOD_FENCE_GATE_OPEN = create("block.cherry_wood_fence_gate.open");

    /**
     * Key for {@code minecraft:block.cherry_wood_hanging_sign.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_CHERRY_WOOD_HANGING_SIGN_BREAK = create("block.cherry_wood_hanging_sign.break");

    /**
     * Key for {@code minecraft:block.cherry_wood_hanging_sign.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_CHERRY_WOOD_HANGING_SIGN_FALL = create("block.cherry_wood_hanging_sign.fall");

    /**
     * Key for {@code minecraft:block.cherry_wood_hanging_sign.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_CHERRY_WOOD_HANGING_SIGN_HIT = create("block.cherry_wood_hanging_sign.hit");

    /**
     * Key for {@code minecraft:block.cherry_wood_hanging_sign.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_CHERRY_WOOD_HANGING_SIGN_PLACE = create("block.cherry_wood_hanging_sign.place");

    /**
     * Key for {@code minecraft:block.cherry_wood_hanging_sign.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_CHERRY_WOOD_HANGING_SIGN_STEP = create("block.cherry_wood_hanging_sign.step");

    /**
     * Key for {@code minecraft:block.cherry_wood_pressure_plate.click_off}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_CHERRY_WOOD_PRESSURE_PLATE_CLICK_OFF = create("block.cherry_wood_pressure_plate.click_off");

    /**
     * Key for {@code minecraft:block.cherry_wood_pressure_plate.click_on}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_CHERRY_WOOD_PRESSURE_PLATE_CLICK_ON = create("block.cherry_wood_pressure_plate.click_on");

    /**
     * Key for {@code minecraft:block.cherry_wood_trapdoor.close}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_CHERRY_WOOD_TRAPDOOR_CLOSE = create("block.cherry_wood_trapdoor.close");

    /**
     * Key for {@code minecraft:block.cherry_wood_trapdoor.open}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_CHERRY_WOOD_TRAPDOOR_OPEN = create("block.cherry_wood_trapdoor.open");

    /**
     * Key for {@code minecraft:block.chest.close}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_CHEST_CLOSE = create("block.chest.close");

    /**
     * Key for {@code minecraft:block.chest.locked}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_CHEST_LOCKED = create("block.chest.locked");

    /**
     * Key for {@code minecraft:block.chest.open}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_CHEST_OPEN = create("block.chest.open");

    /**
     * Key for {@code minecraft:block.chiseled_bookshelf.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_CHISELED_BOOKSHELF_BREAK = create("block.chiseled_bookshelf.break");

    /**
     * Key for {@code minecraft:block.chiseled_bookshelf.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_CHISELED_BOOKSHELF_FALL = create("block.chiseled_bookshelf.fall");

    /**
     * Key for {@code minecraft:block.chiseled_bookshelf.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_CHISELED_BOOKSHELF_HIT = create("block.chiseled_bookshelf.hit");

    /**
     * Key for {@code minecraft:block.chiseled_bookshelf.insert}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_CHISELED_BOOKSHELF_INSERT = create("block.chiseled_bookshelf.insert");

    /**
     * Key for {@code minecraft:block.chiseled_bookshelf.insert.enchanted}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_CHISELED_BOOKSHELF_INSERT_ENCHANTED = create("block.chiseled_bookshelf.insert.enchanted");

    /**
     * Key for {@code minecraft:block.chiseled_bookshelf.pickup}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_CHISELED_BOOKSHELF_PICKUP = create("block.chiseled_bookshelf.pickup");

    /**
     * Key for {@code minecraft:block.chiseled_bookshelf.pickup.enchanted}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_CHISELED_BOOKSHELF_PICKUP_ENCHANTED = create("block.chiseled_bookshelf.pickup.enchanted");

    /**
     * Key for {@code minecraft:block.chiseled_bookshelf.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_CHISELED_BOOKSHELF_PLACE = create("block.chiseled_bookshelf.place");

    /**
     * Key for {@code minecraft:block.chiseled_bookshelf.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_CHISELED_BOOKSHELF_STEP = create("block.chiseled_bookshelf.step");

    /**
     * Key for {@code minecraft:block.chiseled_soulshale.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_CHISELED_SOULSHALE_BREAK = create("block.chiseled_soulshale.break");

    /**
     * Key for {@code minecraft:block.chiseled_soulshale.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_CHISELED_SOULSHALE_FALL = create("block.chiseled_soulshale.fall");

    /**
     * Key for {@code minecraft:block.chiseled_soulshale.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_CHISELED_SOULSHALE_HIT = create("block.chiseled_soulshale.hit");

    /**
     * Key for {@code minecraft:block.chiseled_soulshale.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_CHISELED_SOULSHALE_PLACE = create("block.chiseled_soulshale.place");

    /**
     * Key for {@code minecraft:block.chiseled_soulshale.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_CHISELED_SOULSHALE_STEP = create("block.chiseled_soulshale.step");

    /**
     * Key for {@code minecraft:block.chorus_flower.death}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_CHORUS_FLOWER_DEATH = create("block.chorus_flower.death");

    /**
     * Key for {@code minecraft:block.chorus_flower.grow}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_CHORUS_FLOWER_GROW = create("block.chorus_flower.grow");

    /**
     * Key for {@code minecraft:block.cinnabar.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_CINNABAR_BREAK = create("block.cinnabar.break");

    /**
     * Key for {@code minecraft:block.cinnabar.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_CINNABAR_FALL = create("block.cinnabar.fall");

    /**
     * Key for {@code minecraft:block.cinnabar.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_CINNABAR_HIT = create("block.cinnabar.hit");

    /**
     * Key for {@code minecraft:block.cinnabar.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_CINNABAR_PLACE = create("block.cinnabar.place");

    /**
     * Key for {@code minecraft:block.cinnabar.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_CINNABAR_STEP = create("block.cinnabar.step");

    /**
     * Key for {@code minecraft:block.cobweb.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_COBWEB_BREAK = create("block.cobweb.break");

    /**
     * Key for {@code minecraft:block.cobweb.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_COBWEB_FALL = create("block.cobweb.fall");

    /**
     * Key for {@code minecraft:block.cobweb.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_COBWEB_HIT = create("block.cobweb.hit");

    /**
     * Key for {@code minecraft:block.cobweb.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_COBWEB_PLACE = create("block.cobweb.place");

    /**
     * Key for {@code minecraft:block.cobweb.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_COBWEB_STEP = create("block.cobweb.step");

    /**
     * Key for {@code minecraft:block.comparator.click}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_COMPARATOR_CLICK = create("block.comparator.click");

    /**
     * Key for {@code minecraft:block.composter.empty}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_COMPOSTER_EMPTY = create("block.composter.empty");

    /**
     * Key for {@code minecraft:block.composter.fill}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_COMPOSTER_FILL = create("block.composter.fill");

    /**
     * Key for {@code minecraft:block.composter.fill_success}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_COMPOSTER_FILL_SUCCESS = create("block.composter.fill_success");

    /**
     * Key for {@code minecraft:block.composter.ready}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_COMPOSTER_READY = create("block.composter.ready");

    /**
     * Key for {@code minecraft:block.conduit.activate}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_CONDUIT_ACTIVATE = create("block.conduit.activate");

    /**
     * Key for {@code minecraft:block.conduit.ambient}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_CONDUIT_AMBIENT = create("block.conduit.ambient");

    /**
     * Key for {@code minecraft:block.conduit.ambient.short}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_CONDUIT_AMBIENT_SHORT = create("block.conduit.ambient.short");

    /**
     * Key for {@code minecraft:block.conduit.attack.target}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_CONDUIT_ATTACK_TARGET = create("block.conduit.attack.target");

    /**
     * Key for {@code minecraft:block.conduit.deactivate}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_CONDUIT_DEACTIVATE = create("block.conduit.deactivate");

    /**
     * Key for {@code minecraft:block.copper.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_COPPER_BREAK = create("block.copper.break");

    /**
     * Key for {@code minecraft:block.copper.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_COPPER_FALL = create("block.copper.fall");

    /**
     * Key for {@code minecraft:block.copper.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_COPPER_HIT = create("block.copper.hit");

    /**
     * Key for {@code minecraft:block.copper.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_COPPER_PLACE = create("block.copper.place");

    /**
     * Key for {@code minecraft:block.copper.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_COPPER_STEP = create("block.copper.step");

    /**
     * Key for {@code minecraft:block.copper_bulb.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_COPPER_BULB_BREAK = create("block.copper_bulb.break");

    /**
     * Key for {@code minecraft:block.copper_bulb.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_COPPER_BULB_FALL = create("block.copper_bulb.fall");

    /**
     * Key for {@code minecraft:block.copper_bulb.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_COPPER_BULB_HIT = create("block.copper_bulb.hit");

    /**
     * Key for {@code minecraft:block.copper_bulb.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_COPPER_BULB_PLACE = create("block.copper_bulb.place");

    /**
     * Key for {@code minecraft:block.copper_bulb.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_COPPER_BULB_STEP = create("block.copper_bulb.step");

    /**
     * Key for {@code minecraft:block.copper_bulb.turn_off}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_COPPER_BULB_TURN_OFF = create("block.copper_bulb.turn_off");

    /**
     * Key for {@code minecraft:block.copper_bulb.turn_on}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_COPPER_BULB_TURN_ON = create("block.copper_bulb.turn_on");

    /**
     * Key for {@code minecraft:block.copper_chest.close}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_COPPER_CHEST_CLOSE = create("block.copper_chest.close");

    /**
     * Key for {@code minecraft:block.copper_chest.open}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_COPPER_CHEST_OPEN = create("block.copper_chest.open");

    /**
     * Key for {@code minecraft:block.copper_chest_oxidized.close}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_COPPER_CHEST_OXIDIZED_CLOSE = create("block.copper_chest_oxidized.close");

    /**
     * Key for {@code minecraft:block.copper_chest_oxidized.open}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_COPPER_CHEST_OXIDIZED_OPEN = create("block.copper_chest_oxidized.open");

    /**
     * Key for {@code minecraft:block.copper_chest_weathered.close}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_COPPER_CHEST_WEATHERED_CLOSE = create("block.copper_chest_weathered.close");

    /**
     * Key for {@code minecraft:block.copper_chest_weathered.open}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_COPPER_CHEST_WEATHERED_OPEN = create("block.copper_chest_weathered.open");

    /**
     * Key for {@code minecraft:block.copper_door.close}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_COPPER_DOOR_CLOSE = create("block.copper_door.close");

    /**
     * Key for {@code minecraft:block.copper_door.open}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_COPPER_DOOR_OPEN = create("block.copper_door.open");

    /**
     * Key for {@code minecraft:block.copper_golem_statue.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_COPPER_GOLEM_STATUE_BREAK = create("block.copper_golem_statue.break");

    /**
     * Key for {@code minecraft:block.copper_golem_statue.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_COPPER_GOLEM_STATUE_FALL = create("block.copper_golem_statue.fall");

    /**
     * Key for {@code minecraft:block.copper_golem_statue.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_COPPER_GOLEM_STATUE_HIT = create("block.copper_golem_statue.hit");

    /**
     * Key for {@code minecraft:block.copper_golem_statue.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_COPPER_GOLEM_STATUE_PLACE = create("block.copper_golem_statue.place");

    /**
     * Key for {@code minecraft:block.copper_golem_statue.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_COPPER_GOLEM_STATUE_STEP = create("block.copper_golem_statue.step");

    /**
     * Key for {@code minecraft:block.copper_grate.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_COPPER_GRATE_BREAK = create("block.copper_grate.break");

    /**
     * Key for {@code minecraft:block.copper_grate.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_COPPER_GRATE_FALL = create("block.copper_grate.fall");

    /**
     * Key for {@code minecraft:block.copper_grate.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_COPPER_GRATE_HIT = create("block.copper_grate.hit");

    /**
     * Key for {@code minecraft:block.copper_grate.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_COPPER_GRATE_PLACE = create("block.copper_grate.place");

    /**
     * Key for {@code minecraft:block.copper_grate.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_COPPER_GRATE_STEP = create("block.copper_grate.step");

    /**
     * Key for {@code minecraft:block.copper_trapdoor.close}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_COPPER_TRAPDOOR_CLOSE = create("block.copper_trapdoor.close");

    /**
     * Key for {@code minecraft:block.copper_trapdoor.open}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_COPPER_TRAPDOOR_OPEN = create("block.copper_trapdoor.open");

    /**
     * Key for {@code minecraft:block.coral_block.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_CORAL_BLOCK_BREAK = create("block.coral_block.break");

    /**
     * Key for {@code minecraft:block.coral_block.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_CORAL_BLOCK_FALL = create("block.coral_block.fall");

    /**
     * Key for {@code minecraft:block.coral_block.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_CORAL_BLOCK_HIT = create("block.coral_block.hit");

    /**
     * Key for {@code minecraft:block.coral_block.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_CORAL_BLOCK_PLACE = create("block.coral_block.place");

    /**
     * Key for {@code minecraft:block.coral_block.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_CORAL_BLOCK_STEP = create("block.coral_block.step");

    /**
     * Key for {@code minecraft:block.crafter.craft}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_CRAFTER_CRAFT = create("block.crafter.craft");

    /**
     * Key for {@code minecraft:block.crafter.fail}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_CRAFTER_FAIL = create("block.crafter.fail");

    /**
     * Key for {@code minecraft:block.creaking_heart.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_CREAKING_HEART_BREAK = create("block.creaking_heart.break");

    /**
     * Key for {@code minecraft:block.creaking_heart.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_CREAKING_HEART_FALL = create("block.creaking_heart.fall");

    /**
     * Key for {@code minecraft:block.creaking_heart.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_CREAKING_HEART_HIT = create("block.creaking_heart.hit");

    /**
     * Key for {@code minecraft:block.creaking_heart.hurt}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_CREAKING_HEART_HURT = create("block.creaking_heart.hurt");

    /**
     * Key for {@code minecraft:block.creaking_heart.idle}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_CREAKING_HEART_IDLE = create("block.creaking_heart.idle");

    /**
     * Key for {@code minecraft:block.creaking_heart.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_CREAKING_HEART_PLACE = create("block.creaking_heart.place");

    /**
     * Key for {@code minecraft:block.creaking_heart.spawn}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_CREAKING_HEART_SPAWN = create("block.creaking_heart.spawn");

    /**
     * Key for {@code minecraft:block.creaking_heart.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_CREAKING_HEART_STEP = create("block.creaking_heart.step");

    /**
     * Key for {@code minecraft:block.crop.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_CROP_BREAK = create("block.crop.break");

    /**
     * Key for {@code minecraft:block.deadbush.idle}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_DEADBUSH_IDLE = create("block.deadbush.idle");

    /**
     * Key for {@code minecraft:block.decorated_pot.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_DECORATED_POT_BREAK = create("block.decorated_pot.break");

    /**
     * Key for {@code minecraft:block.decorated_pot.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_DECORATED_POT_FALL = create("block.decorated_pot.fall");

    /**
     * Key for {@code minecraft:block.decorated_pot.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_DECORATED_POT_HIT = create("block.decorated_pot.hit");

    /**
     * Key for {@code minecraft:block.decorated_pot.insert}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_DECORATED_POT_INSERT = create("block.decorated_pot.insert");

    /**
     * Key for {@code minecraft:block.decorated_pot.insert_fail}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_DECORATED_POT_INSERT_FAIL = create("block.decorated_pot.insert_fail");

    /**
     * Key for {@code minecraft:block.decorated_pot.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_DECORATED_POT_PLACE = create("block.decorated_pot.place");

    /**
     * Key for {@code minecraft:block.decorated_pot.shatter}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_DECORATED_POT_SHATTER = create("block.decorated_pot.shatter");

    /**
     * Key for {@code minecraft:block.decorated_pot.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_DECORATED_POT_STEP = create("block.decorated_pot.step");

    /**
     * Key for {@code minecraft:block.deepslate.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_DEEPSLATE_BREAK = create("block.deepslate.break");

    /**
     * Key for {@code minecraft:block.deepslate.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_DEEPSLATE_FALL = create("block.deepslate.fall");

    /**
     * Key for {@code minecraft:block.deepslate.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_DEEPSLATE_HIT = create("block.deepslate.hit");

    /**
     * Key for {@code minecraft:block.deepslate.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_DEEPSLATE_PLACE = create("block.deepslate.place");

    /**
     * Key for {@code minecraft:block.deepslate.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_DEEPSLATE_STEP = create("block.deepslate.step");

    /**
     * Key for {@code minecraft:block.deepslate_bricks.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_DEEPSLATE_BRICKS_BREAK = create("block.deepslate_bricks.break");

    /**
     * Key for {@code minecraft:block.deepslate_bricks.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_DEEPSLATE_BRICKS_FALL = create("block.deepslate_bricks.fall");

    /**
     * Key for {@code minecraft:block.deepslate_bricks.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_DEEPSLATE_BRICKS_HIT = create("block.deepslate_bricks.hit");

    /**
     * Key for {@code minecraft:block.deepslate_bricks.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_DEEPSLATE_BRICKS_PLACE = create("block.deepslate_bricks.place");

    /**
     * Key for {@code minecraft:block.deepslate_bricks.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_DEEPSLATE_BRICKS_STEP = create("block.deepslate_bricks.step");

    /**
     * Key for {@code minecraft:block.deepslate_tiles.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_DEEPSLATE_TILES_BREAK = create("block.deepslate_tiles.break");

    /**
     * Key for {@code minecraft:block.deepslate_tiles.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_DEEPSLATE_TILES_FALL = create("block.deepslate_tiles.fall");

    /**
     * Key for {@code minecraft:block.deepslate_tiles.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_DEEPSLATE_TILES_HIT = create("block.deepslate_tiles.hit");

    /**
     * Key for {@code minecraft:block.deepslate_tiles.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_DEEPSLATE_TILES_PLACE = create("block.deepslate_tiles.place");

    /**
     * Key for {@code minecraft:block.deepslate_tiles.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_DEEPSLATE_TILES_STEP = create("block.deepslate_tiles.step");

    /**
     * Key for {@code minecraft:block.dispenser.dispense}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_DISPENSER_DISPENSE = create("block.dispenser.dispense");

    /**
     * Key for {@code minecraft:block.dispenser.fail}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_DISPENSER_FAIL = create("block.dispenser.fail");

    /**
     * Key for {@code minecraft:block.dispenser.launch}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_DISPENSER_LAUNCH = create("block.dispenser.launch");

    /**
     * Key for {@code minecraft:block.dried_ghast.ambient}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_DRIED_GHAST_AMBIENT = create("block.dried_ghast.ambient");

    /**
     * Key for {@code minecraft:block.dried_ghast.ambient_water}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_DRIED_GHAST_AMBIENT_WATER = create("block.dried_ghast.ambient_water");

    /**
     * Key for {@code minecraft:block.dried_ghast.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_DRIED_GHAST_BREAK = create("block.dried_ghast.break");

    /**
     * Key for {@code minecraft:block.dried_ghast.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_DRIED_GHAST_FALL = create("block.dried_ghast.fall");

    /**
     * Key for {@code minecraft:block.dried_ghast.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_DRIED_GHAST_PLACE = create("block.dried_ghast.place");

    /**
     * Key for {@code minecraft:block.dried_ghast.place_in_water}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_DRIED_GHAST_PLACE_IN_WATER = create("block.dried_ghast.place_in_water");

    /**
     * Key for {@code minecraft:block.dried_ghast.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_DRIED_GHAST_STEP = create("block.dried_ghast.step");

    /**
     * Key for {@code minecraft:block.dried_ghast.transition}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_DRIED_GHAST_TRANSITION = create("block.dried_ghast.transition");

    /**
     * Key for {@code minecraft:block.dripstone_block.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_DRIPSTONE_BLOCK_BREAK = create("block.dripstone_block.break");

    /**
     * Key for {@code minecraft:block.dripstone_block.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_DRIPSTONE_BLOCK_FALL = create("block.dripstone_block.fall");

    /**
     * Key for {@code minecraft:block.dripstone_block.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_DRIPSTONE_BLOCK_HIT = create("block.dripstone_block.hit");

    /**
     * Key for {@code minecraft:block.dripstone_block.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_DRIPSTONE_BLOCK_PLACE = create("block.dripstone_block.place");

    /**
     * Key for {@code minecraft:block.dripstone_block.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_DRIPSTONE_BLOCK_STEP = create("block.dripstone_block.step");

    /**
     * Key for {@code minecraft:block.dry_grass.ambient}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_DRY_GRASS_AMBIENT = create("block.dry_grass.ambient");

    /**
     * Key for {@code minecraft:block.enchantment_table.use}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_ENCHANTMENT_TABLE_USE = create("block.enchantment_table.use");

    /**
     * Key for {@code minecraft:block.end_gateway.spawn}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_END_GATEWAY_SPAWN = create("block.end_gateway.spawn");

    /**
     * Key for {@code minecraft:block.end_portal.spawn}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_END_PORTAL_SPAWN = create("block.end_portal.spawn");

    /**
     * Key for {@code minecraft:block.end_portal_frame.fill}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_END_PORTAL_FRAME_FILL = create("block.end_portal_frame.fill");

    /**
     * Key for {@code minecraft:block.ender_chest.close}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_ENDER_CHEST_CLOSE = create("block.ender_chest.close");

    /**
     * Key for {@code minecraft:block.ender_chest.open}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_ENDER_CHEST_OPEN = create("block.ender_chest.open");

    /**
     * Key for {@code minecraft:block.eyeblossom.close}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_EYEBLOSSOM_CLOSE = create("block.eyeblossom.close");

    /**
     * Key for {@code minecraft:block.eyeblossom.close_long}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_EYEBLOSSOM_CLOSE_LONG = create("block.eyeblossom.close_long");

    /**
     * Key for {@code minecraft:block.eyeblossom.idle}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_EYEBLOSSOM_IDLE = create("block.eyeblossom.idle");

    /**
     * Key for {@code minecraft:block.eyeblossom.open}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_EYEBLOSSOM_OPEN = create("block.eyeblossom.open");

    /**
     * Key for {@code minecraft:block.eyeblossom.open_long}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_EYEBLOSSOM_OPEN_LONG = create("block.eyeblossom.open_long");

    /**
     * Key for {@code minecraft:block.fence_gate.close}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_FENCE_GATE_CLOSE = create("block.fence_gate.close");

    /**
     * Key for {@code minecraft:block.fence_gate.open}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_FENCE_GATE_OPEN = create("block.fence_gate.open");

    /**
     * Key for {@code minecraft:block.fire.ambient}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_FIRE_AMBIENT = create("block.fire.ambient");

    /**
     * Key for {@code minecraft:block.fire.extinguish}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_FIRE_EXTINGUISH = create("block.fire.extinguish");

    /**
     * Key for {@code minecraft:block.firefly_bush.idle}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_FIREFLY_BUSH_IDLE = create("block.firefly_bush.idle");

    /**
     * Key for {@code minecraft:block.flowering_azalea.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_FLOWERING_AZALEA_BREAK = create("block.flowering_azalea.break");

    /**
     * Key for {@code minecraft:block.flowering_azalea.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_FLOWERING_AZALEA_FALL = create("block.flowering_azalea.fall");

    /**
     * Key for {@code minecraft:block.flowering_azalea.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_FLOWERING_AZALEA_HIT = create("block.flowering_azalea.hit");

    /**
     * Key for {@code minecraft:block.flowering_azalea.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_FLOWERING_AZALEA_PLACE = create("block.flowering_azalea.place");

    /**
     * Key for {@code minecraft:block.flowering_azalea.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_FLOWERING_AZALEA_STEP = create("block.flowering_azalea.step");

    /**
     * Key for {@code minecraft:block.froglight.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_FROGLIGHT_BREAK = create("block.froglight.break");

    /**
     * Key for {@code minecraft:block.froglight.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_FROGLIGHT_FALL = create("block.froglight.fall");

    /**
     * Key for {@code minecraft:block.froglight.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_FROGLIGHT_HIT = create("block.froglight.hit");

    /**
     * Key for {@code minecraft:block.froglight.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_FROGLIGHT_PLACE = create("block.froglight.place");

    /**
     * Key for {@code minecraft:block.froglight.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_FROGLIGHT_STEP = create("block.froglight.step");

    /**
     * Key for {@code minecraft:block.frogspawn.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_FROGSPAWN_BREAK = create("block.frogspawn.break");

    /**
     * Key for {@code minecraft:block.frogspawn.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_FROGSPAWN_FALL = create("block.frogspawn.fall");

    /**
     * Key for {@code minecraft:block.frogspawn.hatch}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_FROGSPAWN_HATCH = create("block.frogspawn.hatch");

    /**
     * Key for {@code minecraft:block.frogspawn.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_FROGSPAWN_HIT = create("block.frogspawn.hit");

    /**
     * Key for {@code minecraft:block.frogspawn.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_FROGSPAWN_PLACE = create("block.frogspawn.place");

    /**
     * Key for {@code minecraft:block.frogspawn.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_FROGSPAWN_STEP = create("block.frogspawn.step");

    /**
     * Key for {@code minecraft:block.frosted_ice.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_FROSTED_ICE_BREAK = create("block.frosted_ice.break");

    /**
     * Key for {@code minecraft:block.frosted_ice.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_FROSTED_ICE_FALL = create("block.frosted_ice.fall");

    /**
     * Key for {@code minecraft:block.frosted_ice.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_FROSTED_ICE_HIT = create("block.frosted_ice.hit");

    /**
     * Key for {@code minecraft:block.frosted_ice.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_FROSTED_ICE_PLACE = create("block.frosted_ice.place");

    /**
     * Key for {@code minecraft:block.frosted_ice.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_FROSTED_ICE_STEP = create("block.frosted_ice.step");

    /**
     * Key for {@code minecraft:block.fungus.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_FUNGUS_BREAK = create("block.fungus.break");

    /**
     * Key for {@code minecraft:block.fungus.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_FUNGUS_FALL = create("block.fungus.fall");

    /**
     * Key for {@code minecraft:block.fungus.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_FUNGUS_HIT = create("block.fungus.hit");

    /**
     * Key for {@code minecraft:block.fungus.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_FUNGUS_PLACE = create("block.fungus.place");

    /**
     * Key for {@code minecraft:block.fungus.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_FUNGUS_STEP = create("block.fungus.step");

    /**
     * Key for {@code minecraft:block.furnace.fire_crackle}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_FURNACE_FIRE_CRACKLE = create("block.furnace.fire_crackle");

    /**
     * Key for {@code minecraft:block.gilded_blackstone.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_GILDED_BLACKSTONE_BREAK = create("block.gilded_blackstone.break");

    /**
     * Key for {@code minecraft:block.gilded_blackstone.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_GILDED_BLACKSTONE_FALL = create("block.gilded_blackstone.fall");

    /**
     * Key for {@code minecraft:block.gilded_blackstone.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_GILDED_BLACKSTONE_HIT = create("block.gilded_blackstone.hit");

    /**
     * Key for {@code minecraft:block.gilded_blackstone.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_GILDED_BLACKSTONE_PLACE = create("block.gilded_blackstone.place");

    /**
     * Key for {@code minecraft:block.gilded_blackstone.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_GILDED_BLACKSTONE_STEP = create("block.gilded_blackstone.step");

    /**
     * Key for {@code minecraft:block.glass.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_GLASS_BREAK = create("block.glass.break");

    /**
     * Key for {@code minecraft:block.glass.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_GLASS_FALL = create("block.glass.fall");

    /**
     * Key for {@code minecraft:block.glass.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_GLASS_HIT = create("block.glass.hit");

    /**
     * Key for {@code minecraft:block.glass.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_GLASS_PLACE = create("block.glass.place");

    /**
     * Key for {@code minecraft:block.glass.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_GLASS_STEP = create("block.glass.step");

    /**
     * Key for {@code minecraft:block.grass.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_GRASS_BREAK = create("block.grass.break");

    /**
     * Key for {@code minecraft:block.grass.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_GRASS_FALL = create("block.grass.fall");

    /**
     * Key for {@code minecraft:block.grass.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_GRASS_HIT = create("block.grass.hit");

    /**
     * Key for {@code minecraft:block.grass.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_GRASS_PLACE = create("block.grass.place");

    /**
     * Key for {@code minecraft:block.grass.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_GRASS_STEP = create("block.grass.step");

    /**
     * Key for {@code minecraft:block.gravel.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_GRAVEL_BREAK = create("block.gravel.break");

    /**
     * Key for {@code minecraft:block.gravel.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_GRAVEL_FALL = create("block.gravel.fall");

    /**
     * Key for {@code minecraft:block.gravel.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_GRAVEL_HIT = create("block.gravel.hit");

    /**
     * Key for {@code minecraft:block.gravel.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_GRAVEL_PLACE = create("block.gravel.place");

    /**
     * Key for {@code minecraft:block.gravel.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_GRAVEL_STEP = create("block.gravel.step");

    /**
     * Key for {@code minecraft:block.grindstone.use}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_GRINDSTONE_USE = create("block.grindstone.use");

    /**
     * Key for {@code minecraft:block.growing_plant.crop}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_GROWING_PLANT_CROP = create("block.growing_plant.crop");

    /**
     * Key for {@code minecraft:block.hanging_roots.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_HANGING_ROOTS_BREAK = create("block.hanging_roots.break");

    /**
     * Key for {@code minecraft:block.hanging_roots.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_HANGING_ROOTS_FALL = create("block.hanging_roots.fall");

    /**
     * Key for {@code minecraft:block.hanging_roots.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_HANGING_ROOTS_HIT = create("block.hanging_roots.hit");

    /**
     * Key for {@code minecraft:block.hanging_roots.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_HANGING_ROOTS_PLACE = create("block.hanging_roots.place");

    /**
     * Key for {@code minecraft:block.hanging_roots.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_HANGING_ROOTS_STEP = create("block.hanging_roots.step");

    /**
     * Key for {@code minecraft:block.hanging_sign.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_HANGING_SIGN_BREAK = create("block.hanging_sign.break");

    /**
     * Key for {@code minecraft:block.hanging_sign.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_HANGING_SIGN_FALL = create("block.hanging_sign.fall");

    /**
     * Key for {@code minecraft:block.hanging_sign.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_HANGING_SIGN_HIT = create("block.hanging_sign.hit");

    /**
     * Key for {@code minecraft:block.hanging_sign.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_HANGING_SIGN_PLACE = create("block.hanging_sign.place");

    /**
     * Key for {@code minecraft:block.hanging_sign.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_HANGING_SIGN_STEP = create("block.hanging_sign.step");

    /**
     * Key for {@code minecraft:block.hanging_sign.waxed_interact_fail}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_HANGING_SIGN_WAXED_INTERACT_FAIL = create("block.hanging_sign.waxed_interact_fail");

    /**
     * Key for {@code minecraft:block.heavy_core.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_HEAVY_CORE_BREAK = create("block.heavy_core.break");

    /**
     * Key for {@code minecraft:block.heavy_core.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_HEAVY_CORE_FALL = create("block.heavy_core.fall");

    /**
     * Key for {@code minecraft:block.heavy_core.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_HEAVY_CORE_HIT = create("block.heavy_core.hit");

    /**
     * Key for {@code minecraft:block.heavy_core.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_HEAVY_CORE_PLACE = create("block.heavy_core.place");

    /**
     * Key for {@code minecraft:block.heavy_core.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_HEAVY_CORE_STEP = create("block.heavy_core.step");

    /**
     * Key for {@code minecraft:block.honey_block.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_HONEY_BLOCK_BREAK = create("block.honey_block.break");

    /**
     * Key for {@code minecraft:block.honey_block.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_HONEY_BLOCK_FALL = create("block.honey_block.fall");

    /**
     * Key for {@code minecraft:block.honey_block.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_HONEY_BLOCK_HIT = create("block.honey_block.hit");

    /**
     * Key for {@code minecraft:block.honey_block.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_HONEY_BLOCK_PLACE = create("block.honey_block.place");

    /**
     * Key for {@code minecraft:block.honey_block.slide}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_HONEY_BLOCK_SLIDE = create("block.honey_block.slide");

    /**
     * Key for {@code minecraft:block.honey_block.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_HONEY_BLOCK_STEP = create("block.honey_block.step");

    /**
     * Key for {@code minecraft:block.ice.ambient}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_ICE_AMBIENT = create("block.ice.ambient");

    /**
     * Key for {@code minecraft:block.ice.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_ICE_BREAK = create("block.ice.break");

    /**
     * Key for {@code minecraft:block.ice.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_ICE_FALL = create("block.ice.fall");

    /**
     * Key for {@code minecraft:block.ice.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_ICE_HIT = create("block.ice.hit");

    /**
     * Key for {@code minecraft:block.ice.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_ICE_PLACE = create("block.ice.place");

    /**
     * Key for {@code minecraft:block.ice.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_ICE_STEP = create("block.ice.step");

    /**
     * Key for {@code minecraft:block.ice_crystal.ambient}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_ICE_CRYSTAL_AMBIENT = create("block.ice_crystal.ambient");

    /**
     * Key for {@code minecraft:block.ice_crystal.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_ICE_CRYSTAL_BREAK = create("block.ice_crystal.break");

    /**
     * Key for {@code minecraft:block.ice_crystal.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_ICE_CRYSTAL_FALL = create("block.ice_crystal.fall");

    /**
     * Key for {@code minecraft:block.ice_crystal.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_ICE_CRYSTAL_HIT = create("block.ice_crystal.hit");

    /**
     * Key for {@code minecraft:block.ice_crystal.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_ICE_CRYSTAL_PLACE = create("block.ice_crystal.place");

    /**
     * Key for {@code minecraft:block.ice_crystal.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_ICE_CRYSTAL_STEP = create("block.ice_crystal.step");

    /**
     * Key for {@code minecraft:block.icicle.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_ICICLE_BREAK = create("block.icicle.break");

    /**
     * Key for {@code minecraft:block.icicle.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_ICICLE_FALL = create("block.icicle.fall");

    /**
     * Key for {@code minecraft:block.icicle.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_ICICLE_HIT = create("block.icicle.hit");

    /**
     * Key for {@code minecraft:block.icicle.land}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_ICICLE_LAND = create("block.icicle.land");

    /**
     * Key for {@code minecraft:block.icicle.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_ICICLE_PLACE = create("block.icicle.place");

    /**
     * Key for {@code minecraft:block.icicle.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_ICICLE_STEP = create("block.icicle.step");

    /**
     * Key for {@code minecraft:block.iron.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_IRON_BREAK = create("block.iron.break");

    /**
     * Key for {@code minecraft:block.iron.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_IRON_FALL = create("block.iron.fall");

    /**
     * Key for {@code minecraft:block.iron.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_IRON_HIT = create("block.iron.hit");

    /**
     * Key for {@code minecraft:block.iron.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_IRON_PLACE = create("block.iron.place");

    /**
     * Key for {@code minecraft:block.iron.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_IRON_STEP = create("block.iron.step");

    /**
     * Key for {@code minecraft:block.iron_door.close}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_IRON_DOOR_CLOSE = create("block.iron_door.close");

    /**
     * Key for {@code minecraft:block.iron_door.open}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_IRON_DOOR_OPEN = create("block.iron_door.open");

    /**
     * Key for {@code minecraft:block.iron_trapdoor.close}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_IRON_TRAPDOOR_CLOSE = create("block.iron_trapdoor.close");

    /**
     * Key for {@code minecraft:block.iron_trapdoor.open}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_IRON_TRAPDOOR_OPEN = create("block.iron_trapdoor.open");

    /**
     * Key for {@code minecraft:block.ladder.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_LADDER_BREAK = create("block.ladder.break");

    /**
     * Key for {@code minecraft:block.ladder.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_LADDER_FALL = create("block.ladder.fall");

    /**
     * Key for {@code minecraft:block.ladder.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_LADDER_HIT = create("block.ladder.hit");

    /**
     * Key for {@code minecraft:block.ladder.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_LADDER_PLACE = create("block.ladder.place");

    /**
     * Key for {@code minecraft:block.ladder.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_LADDER_STEP = create("block.ladder.step");

    /**
     * Key for {@code minecraft:block.lantern.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_LANTERN_BREAK = create("block.lantern.break");

    /**
     * Key for {@code minecraft:block.lantern.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_LANTERN_FALL = create("block.lantern.fall");

    /**
     * Key for {@code minecraft:block.lantern.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_LANTERN_HIT = create("block.lantern.hit");

    /**
     * Key for {@code minecraft:block.lantern.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_LANTERN_PLACE = create("block.lantern.place");

    /**
     * Key for {@code minecraft:block.lantern.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_LANTERN_STEP = create("block.lantern.step");

    /**
     * Key for {@code minecraft:block.large_amethyst_bud.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_LARGE_AMETHYST_BUD_BREAK = create("block.large_amethyst_bud.break");

    /**
     * Key for {@code minecraft:block.large_amethyst_bud.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_LARGE_AMETHYST_BUD_PLACE = create("block.large_amethyst_bud.place");

    /**
     * Key for {@code minecraft:block.lava.ambient}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_LAVA_AMBIENT = create("block.lava.ambient");

    /**
     * Key for {@code minecraft:block.lava.extinguish}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_LAVA_EXTINGUISH = create("block.lava.extinguish");

    /**
     * Key for {@code minecraft:block.lava.pop}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_LAVA_POP = create("block.lava.pop");

    /**
     * Key for {@code minecraft:block.leaf_litter.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_LEAF_LITTER_BREAK = create("block.leaf_litter.break");

    /**
     * Key for {@code minecraft:block.leaf_litter.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_LEAF_LITTER_FALL = create("block.leaf_litter.fall");

    /**
     * Key for {@code minecraft:block.leaf_litter.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_LEAF_LITTER_HIT = create("block.leaf_litter.hit");

    /**
     * Key for {@code minecraft:block.leaf_litter.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_LEAF_LITTER_PLACE = create("block.leaf_litter.place");

    /**
     * Key for {@code minecraft:block.leaf_litter.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_LEAF_LITTER_STEP = create("block.leaf_litter.step");

    /**
     * Key for {@code minecraft:block.lever.click}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_LEVER_CLICK = create("block.lever.click");

    /**
     * Key for {@code minecraft:block.lily_pad.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_LILY_PAD_PLACE = create("block.lily_pad.place");

    /**
     * Key for {@code minecraft:block.lodestone.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_LODESTONE_BREAK = create("block.lodestone.break");

    /**
     * Key for {@code minecraft:block.lodestone.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_LODESTONE_FALL = create("block.lodestone.fall");

    /**
     * Key for {@code minecraft:block.lodestone.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_LODESTONE_HIT = create("block.lodestone.hit");

    /**
     * Key for {@code minecraft:block.lodestone.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_LODESTONE_PLACE = create("block.lodestone.place");

    /**
     * Key for {@code minecraft:block.lodestone.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_LODESTONE_STEP = create("block.lodestone.step");

    /**
     * Key for {@code minecraft:block.mangrove_roots.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_MANGROVE_ROOTS_BREAK = create("block.mangrove_roots.break");

    /**
     * Key for {@code minecraft:block.mangrove_roots.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_MANGROVE_ROOTS_FALL = create("block.mangrove_roots.fall");

    /**
     * Key for {@code minecraft:block.mangrove_roots.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_MANGROVE_ROOTS_HIT = create("block.mangrove_roots.hit");

    /**
     * Key for {@code minecraft:block.mangrove_roots.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_MANGROVE_ROOTS_PLACE = create("block.mangrove_roots.place");

    /**
     * Key for {@code minecraft:block.mangrove_roots.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_MANGROVE_ROOTS_STEP = create("block.mangrove_roots.step");

    /**
     * Key for {@code minecraft:block.medium_amethyst_bud.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_MEDIUM_AMETHYST_BUD_BREAK = create("block.medium_amethyst_bud.break");

    /**
     * Key for {@code minecraft:block.medium_amethyst_bud.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_MEDIUM_AMETHYST_BUD_PLACE = create("block.medium_amethyst_bud.place");

    /**
     * Key for {@code minecraft:block.metal.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_METAL_BREAK = create("block.metal.break");

    /**
     * Key for {@code minecraft:block.metal.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_METAL_FALL = create("block.metal.fall");

    /**
     * Key for {@code minecraft:block.metal.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_METAL_HIT = create("block.metal.hit");

    /**
     * Key for {@code minecraft:block.metal.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_METAL_PLACE = create("block.metal.place");

    /**
     * Key for {@code minecraft:block.metal.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_METAL_STEP = create("block.metal.step");

    /**
     * Key for {@code minecraft:block.metal_pressure_plate.click_off}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_METAL_PRESSURE_PLATE_CLICK_OFF = create("block.metal_pressure_plate.click_off");

    /**
     * Key for {@code minecraft:block.metal_pressure_plate.click_on}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_METAL_PRESSURE_PLATE_CLICK_ON = create("block.metal_pressure_plate.click_on");

    /**
     * Key for {@code minecraft:block.moss.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_MOSS_BREAK = create("block.moss.break");

    /**
     * Key for {@code minecraft:block.moss.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_MOSS_FALL = create("block.moss.fall");

    /**
     * Key for {@code minecraft:block.moss.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_MOSS_HIT = create("block.moss.hit");

    /**
     * Key for {@code minecraft:block.moss.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_MOSS_PLACE = create("block.moss.place");

    /**
     * Key for {@code minecraft:block.moss.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_MOSS_STEP = create("block.moss.step");

    /**
     * Key for {@code minecraft:block.moss_carpet.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_MOSS_CARPET_BREAK = create("block.moss_carpet.break");

    /**
     * Key for {@code minecraft:block.moss_carpet.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_MOSS_CARPET_FALL = create("block.moss_carpet.fall");

    /**
     * Key for {@code minecraft:block.moss_carpet.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_MOSS_CARPET_HIT = create("block.moss_carpet.hit");

    /**
     * Key for {@code minecraft:block.moss_carpet.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_MOSS_CARPET_PLACE = create("block.moss_carpet.place");

    /**
     * Key for {@code minecraft:block.moss_carpet.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_MOSS_CARPET_STEP = create("block.moss_carpet.step");

    /**
     * Key for {@code minecraft:block.mud.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_MUD_BREAK = create("block.mud.break");

    /**
     * Key for {@code minecraft:block.mud.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_MUD_FALL = create("block.mud.fall");

    /**
     * Key for {@code minecraft:block.mud.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_MUD_HIT = create("block.mud.hit");

    /**
     * Key for {@code minecraft:block.mud.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_MUD_PLACE = create("block.mud.place");

    /**
     * Key for {@code minecraft:block.mud.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_MUD_STEP = create("block.mud.step");

    /**
     * Key for {@code minecraft:block.mud_bricks.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_MUD_BRICKS_BREAK = create("block.mud_bricks.break");

    /**
     * Key for {@code minecraft:block.mud_bricks.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_MUD_BRICKS_FALL = create("block.mud_bricks.fall");

    /**
     * Key for {@code minecraft:block.mud_bricks.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_MUD_BRICKS_HIT = create("block.mud_bricks.hit");

    /**
     * Key for {@code minecraft:block.mud_bricks.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_MUD_BRICKS_PLACE = create("block.mud_bricks.place");

    /**
     * Key for {@code minecraft:block.mud_bricks.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_MUD_BRICKS_STEP = create("block.mud_bricks.step");

    /**
     * Key for {@code minecraft:block.muddy_mangrove_roots.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_MUDDY_MANGROVE_ROOTS_BREAK = create("block.muddy_mangrove_roots.break");

    /**
     * Key for {@code minecraft:block.muddy_mangrove_roots.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_MUDDY_MANGROVE_ROOTS_FALL = create("block.muddy_mangrove_roots.fall");

    /**
     * Key for {@code minecraft:block.muddy_mangrove_roots.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_MUDDY_MANGROVE_ROOTS_HIT = create("block.muddy_mangrove_roots.hit");

    /**
     * Key for {@code minecraft:block.muddy_mangrove_roots.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_MUDDY_MANGROVE_ROOTS_PLACE = create("block.muddy_mangrove_roots.place");

    /**
     * Key for {@code minecraft:block.muddy_mangrove_roots.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_MUDDY_MANGROVE_ROOTS_STEP = create("block.muddy_mangrove_roots.step");

    /**
     * Key for {@code minecraft:block.nether_bricks.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_NETHER_BRICKS_BREAK = create("block.nether_bricks.break");

    /**
     * Key for {@code minecraft:block.nether_bricks.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_NETHER_BRICKS_FALL = create("block.nether_bricks.fall");

    /**
     * Key for {@code minecraft:block.nether_bricks.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_NETHER_BRICKS_HIT = create("block.nether_bricks.hit");

    /**
     * Key for {@code minecraft:block.nether_bricks.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_NETHER_BRICKS_PLACE = create("block.nether_bricks.place");

    /**
     * Key for {@code minecraft:block.nether_bricks.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_NETHER_BRICKS_STEP = create("block.nether_bricks.step");

    /**
     * Key for {@code minecraft:block.nether_gold_ore.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_NETHER_GOLD_ORE_BREAK = create("block.nether_gold_ore.break");

    /**
     * Key for {@code minecraft:block.nether_gold_ore.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_NETHER_GOLD_ORE_FALL = create("block.nether_gold_ore.fall");

    /**
     * Key for {@code minecraft:block.nether_gold_ore.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_NETHER_GOLD_ORE_HIT = create("block.nether_gold_ore.hit");

    /**
     * Key for {@code minecraft:block.nether_gold_ore.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_NETHER_GOLD_ORE_PLACE = create("block.nether_gold_ore.place");

    /**
     * Key for {@code minecraft:block.nether_gold_ore.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_NETHER_GOLD_ORE_STEP = create("block.nether_gold_ore.step");

    /**
     * Key for {@code minecraft:block.nether_ore.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_NETHER_ORE_BREAK = create("block.nether_ore.break");

    /**
     * Key for {@code minecraft:block.nether_ore.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_NETHER_ORE_FALL = create("block.nether_ore.fall");

    /**
     * Key for {@code minecraft:block.nether_ore.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_NETHER_ORE_HIT = create("block.nether_ore.hit");

    /**
     * Key for {@code minecraft:block.nether_ore.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_NETHER_ORE_PLACE = create("block.nether_ore.place");

    /**
     * Key for {@code minecraft:block.nether_ore.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_NETHER_ORE_STEP = create("block.nether_ore.step");

    /**
     * Key for {@code minecraft:block.nether_sprouts.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_NETHER_SPROUTS_BREAK = create("block.nether_sprouts.break");

    /**
     * Key for {@code minecraft:block.nether_sprouts.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_NETHER_SPROUTS_FALL = create("block.nether_sprouts.fall");

    /**
     * Key for {@code minecraft:block.nether_sprouts.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_NETHER_SPROUTS_HIT = create("block.nether_sprouts.hit");

    /**
     * Key for {@code minecraft:block.nether_sprouts.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_NETHER_SPROUTS_PLACE = create("block.nether_sprouts.place");

    /**
     * Key for {@code minecraft:block.nether_sprouts.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_NETHER_SPROUTS_STEP = create("block.nether_sprouts.step");

    /**
     * Key for {@code minecraft:block.nether_wart.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_NETHER_WART_BREAK = create("block.nether_wart.break");

    /**
     * Key for {@code minecraft:block.nether_wood.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_NETHER_WOOD_BREAK = create("block.nether_wood.break");

    /**
     * Key for {@code minecraft:block.nether_wood.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_NETHER_WOOD_FALL = create("block.nether_wood.fall");

    /**
     * Key for {@code minecraft:block.nether_wood.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_NETHER_WOOD_HIT = create("block.nether_wood.hit");

    /**
     * Key for {@code minecraft:block.nether_wood.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_NETHER_WOOD_PLACE = create("block.nether_wood.place");

    /**
     * Key for {@code minecraft:block.nether_wood.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_NETHER_WOOD_STEP = create("block.nether_wood.step");

    /**
     * Key for {@code minecraft:block.nether_wood_button.click_off}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_NETHER_WOOD_BUTTON_CLICK_OFF = create("block.nether_wood_button.click_off");

    /**
     * Key for {@code minecraft:block.nether_wood_button.click_on}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_NETHER_WOOD_BUTTON_CLICK_ON = create("block.nether_wood_button.click_on");

    /**
     * Key for {@code minecraft:block.nether_wood_door.close}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_NETHER_WOOD_DOOR_CLOSE = create("block.nether_wood_door.close");

    /**
     * Key for {@code minecraft:block.nether_wood_door.open}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_NETHER_WOOD_DOOR_OPEN = create("block.nether_wood_door.open");

    /**
     * Key for {@code minecraft:block.nether_wood_fence_gate.close}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_NETHER_WOOD_FENCE_GATE_CLOSE = create("block.nether_wood_fence_gate.close");

    /**
     * Key for {@code minecraft:block.nether_wood_fence_gate.open}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_NETHER_WOOD_FENCE_GATE_OPEN = create("block.nether_wood_fence_gate.open");

    /**
     * Key for {@code minecraft:block.nether_wood_hanging_sign.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_NETHER_WOOD_HANGING_SIGN_BREAK = create("block.nether_wood_hanging_sign.break");

    /**
     * Key for {@code minecraft:block.nether_wood_hanging_sign.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_NETHER_WOOD_HANGING_SIGN_FALL = create("block.nether_wood_hanging_sign.fall");

    /**
     * Key for {@code minecraft:block.nether_wood_hanging_sign.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_NETHER_WOOD_HANGING_SIGN_HIT = create("block.nether_wood_hanging_sign.hit");

    /**
     * Key for {@code minecraft:block.nether_wood_hanging_sign.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_NETHER_WOOD_HANGING_SIGN_PLACE = create("block.nether_wood_hanging_sign.place");

    /**
     * Key for {@code minecraft:block.nether_wood_hanging_sign.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_NETHER_WOOD_HANGING_SIGN_STEP = create("block.nether_wood_hanging_sign.step");

    /**
     * Key for {@code minecraft:block.nether_wood_pressure_plate.click_off}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_NETHER_WOOD_PRESSURE_PLATE_CLICK_OFF = create("block.nether_wood_pressure_plate.click_off");

    /**
     * Key for {@code minecraft:block.nether_wood_pressure_plate.click_on}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_NETHER_WOOD_PRESSURE_PLATE_CLICK_ON = create("block.nether_wood_pressure_plate.click_on");

    /**
     * Key for {@code minecraft:block.nether_wood_trapdoor.close}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_NETHER_WOOD_TRAPDOOR_CLOSE = create("block.nether_wood_trapdoor.close");

    /**
     * Key for {@code minecraft:block.nether_wood_trapdoor.open}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_NETHER_WOOD_TRAPDOOR_OPEN = create("block.nether_wood_trapdoor.open");

    /**
     * Key for {@code minecraft:block.netherite_block.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_NETHERITE_BLOCK_BREAK = create("block.netherite_block.break");

    /**
     * Key for {@code minecraft:block.netherite_block.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_NETHERITE_BLOCK_FALL = create("block.netherite_block.fall");

    /**
     * Key for {@code minecraft:block.netherite_block.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_NETHERITE_BLOCK_HIT = create("block.netherite_block.hit");

    /**
     * Key for {@code minecraft:block.netherite_block.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_NETHERITE_BLOCK_PLACE = create("block.netherite_block.place");

    /**
     * Key for {@code minecraft:block.netherite_block.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_NETHERITE_BLOCK_STEP = create("block.netherite_block.step");

    /**
     * Key for {@code minecraft:block.netherrack.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_NETHERRACK_BREAK = create("block.netherrack.break");

    /**
     * Key for {@code minecraft:block.netherrack.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_NETHERRACK_FALL = create("block.netherrack.fall");

    /**
     * Key for {@code minecraft:block.netherrack.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_NETHERRACK_HIT = create("block.netherrack.hit");

    /**
     * Key for {@code minecraft:block.netherrack.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_NETHERRACK_PLACE = create("block.netherrack.place");

    /**
     * Key for {@code minecraft:block.netherrack.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_NETHERRACK_STEP = create("block.netherrack.step");

    /**
     * Key for {@code minecraft:block.note_block.banjo}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_NOTE_BLOCK_BANJO = create("block.note_block.banjo");

    /**
     * Key for {@code minecraft:block.note_block.basedrum}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_NOTE_BLOCK_BASEDRUM = create("block.note_block.basedrum");

    /**
     * Key for {@code minecraft:block.note_block.bass}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_NOTE_BLOCK_BASS = create("block.note_block.bass");

    /**
     * Key for {@code minecraft:block.note_block.bell}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_NOTE_BLOCK_BELL = create("block.note_block.bell");

    /**
     * Key for {@code minecraft:block.note_block.bit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_NOTE_BLOCK_BIT = create("block.note_block.bit");

    /**
     * Key for {@code minecraft:block.note_block.chime}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_NOTE_BLOCK_CHIME = create("block.note_block.chime");

    /**
     * Key for {@code minecraft:block.note_block.cow_bell}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_NOTE_BLOCK_COW_BELL = create("block.note_block.cow_bell");

    /**
     * Key for {@code minecraft:block.note_block.didgeridoo}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_NOTE_BLOCK_DIDGERIDOO = create("block.note_block.didgeridoo");

    /**
     * Key for {@code minecraft:block.note_block.flute}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_NOTE_BLOCK_FLUTE = create("block.note_block.flute");

    /**
     * Key for {@code minecraft:block.note_block.guitar}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_NOTE_BLOCK_GUITAR = create("block.note_block.guitar");

    /**
     * Key for {@code minecraft:block.note_block.harp}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_NOTE_BLOCK_HARP = create("block.note_block.harp");

    /**
     * Key for {@code minecraft:block.note_block.hat}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_NOTE_BLOCK_HAT = create("block.note_block.hat");

    /**
     * Key for {@code minecraft:block.note_block.imitate.creeper}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_NOTE_BLOCK_IMITATE_CREEPER = create("block.note_block.imitate.creeper");

    /**
     * Key for {@code minecraft:block.note_block.imitate.ender_dragon}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_NOTE_BLOCK_IMITATE_ENDER_DRAGON = create("block.note_block.imitate.ender_dragon");

    /**
     * Key for {@code minecraft:block.note_block.imitate.piglin}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_NOTE_BLOCK_IMITATE_PIGLIN = create("block.note_block.imitate.piglin");

    /**
     * Key for {@code minecraft:block.note_block.imitate.skeleton}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_NOTE_BLOCK_IMITATE_SKELETON = create("block.note_block.imitate.skeleton");

    /**
     * Key for {@code minecraft:block.note_block.imitate.wither_skeleton}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_NOTE_BLOCK_IMITATE_WITHER_SKELETON = create("block.note_block.imitate.wither_skeleton");

    /**
     * Key for {@code minecraft:block.note_block.imitate.zombie}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_NOTE_BLOCK_IMITATE_ZOMBIE = create("block.note_block.imitate.zombie");

    /**
     * Key for {@code minecraft:block.note_block.iron_xylophone}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_NOTE_BLOCK_IRON_XYLOPHONE = create("block.note_block.iron_xylophone");

    /**
     * Key for {@code minecraft:block.note_block.pling}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_NOTE_BLOCK_PLING = create("block.note_block.pling");

    /**
     * Key for {@code minecraft:block.note_block.snare}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_NOTE_BLOCK_SNARE = create("block.note_block.snare");

    /**
     * Key for {@code minecraft:block.note_block.trumpet}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_NOTE_BLOCK_TRUMPET = create("block.note_block.trumpet");

    /**
     * Key for {@code minecraft:block.note_block.trumpet_exposed}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_NOTE_BLOCK_TRUMPET_EXPOSED = create("block.note_block.trumpet_exposed");

    /**
     * Key for {@code minecraft:block.note_block.trumpet_oxidized}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_NOTE_BLOCK_TRUMPET_OXIDIZED = create("block.note_block.trumpet_oxidized");

    /**
     * Key for {@code minecraft:block.note_block.trumpet_weathered}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_NOTE_BLOCK_TRUMPET_WEATHERED = create("block.note_block.trumpet_weathered");

    /**
     * Key for {@code minecraft:block.note_block.xylophone}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_NOTE_BLOCK_XYLOPHONE = create("block.note_block.xylophone");

    /**
     * Key for {@code minecraft:block.nylium.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_NYLIUM_BREAK = create("block.nylium.break");

    /**
     * Key for {@code minecraft:block.nylium.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_NYLIUM_FALL = create("block.nylium.fall");

    /**
     * Key for {@code minecraft:block.nylium.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_NYLIUM_HIT = create("block.nylium.hit");

    /**
     * Key for {@code minecraft:block.nylium.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_NYLIUM_PLACE = create("block.nylium.place");

    /**
     * Key for {@code minecraft:block.nylium.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_NYLIUM_STEP = create("block.nylium.step");

    /**
     * Key for {@code minecraft:block.packed_ice.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_PACKED_ICE_BREAK = create("block.packed_ice.break");

    /**
     * Key for {@code minecraft:block.packed_ice.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_PACKED_ICE_FALL = create("block.packed_ice.fall");

    /**
     * Key for {@code minecraft:block.packed_ice.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_PACKED_ICE_HIT = create("block.packed_ice.hit");

    /**
     * Key for {@code minecraft:block.packed_ice.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_PACKED_ICE_PLACE = create("block.packed_ice.place");

    /**
     * Key for {@code minecraft:block.packed_ice.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_PACKED_ICE_STEP = create("block.packed_ice.step");

    /**
     * Key for {@code minecraft:block.packed_mud.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_PACKED_MUD_BREAK = create("block.packed_mud.break");

    /**
     * Key for {@code minecraft:block.packed_mud.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_PACKED_MUD_FALL = create("block.packed_mud.fall");

    /**
     * Key for {@code minecraft:block.packed_mud.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_PACKED_MUD_HIT = create("block.packed_mud.hit");

    /**
     * Key for {@code minecraft:block.packed_mud.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_PACKED_MUD_PLACE = create("block.packed_mud.place");

    /**
     * Key for {@code minecraft:block.packed_mud.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_PACKED_MUD_STEP = create("block.packed_mud.step");

    /**
     * Key for {@code minecraft:block.pale_hanging_moss.idle}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_PALE_HANGING_MOSS_IDLE = create("block.pale_hanging_moss.idle");

    /**
     * Key for {@code minecraft:block.pink_petals.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_PINK_PETALS_BREAK = create("block.pink_petals.break");

    /**
     * Key for {@code minecraft:block.pink_petals.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_PINK_PETALS_FALL = create("block.pink_petals.fall");

    /**
     * Key for {@code minecraft:block.pink_petals.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_PINK_PETALS_HIT = create("block.pink_petals.hit");

    /**
     * Key for {@code minecraft:block.pink_petals.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_PINK_PETALS_PLACE = create("block.pink_petals.place");

    /**
     * Key for {@code minecraft:block.pink_petals.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_PINK_PETALS_STEP = create("block.pink_petals.step");

    /**
     * Key for {@code minecraft:block.piston.contract}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_PISTON_CONTRACT = create("block.piston.contract");

    /**
     * Key for {@code minecraft:block.piston.extend}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_PISTON_EXTEND = create("block.piston.extend");

    /**
     * Key for {@code minecraft:block.pointed_dripstone.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_POINTED_DRIPSTONE_BREAK = create("block.pointed_dripstone.break");

    /**
     * Key for {@code minecraft:block.pointed_dripstone.drip_lava}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_POINTED_DRIPSTONE_DRIP_LAVA = create("block.pointed_dripstone.drip_lava");

    /**
     * Key for {@code minecraft:block.pointed_dripstone.drip_lava_into_cauldron}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_POINTED_DRIPSTONE_DRIP_LAVA_INTO_CAULDRON = create("block.pointed_dripstone.drip_lava_into_cauldron");

    /**
     * Key for {@code minecraft:block.pointed_dripstone.drip_water}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_POINTED_DRIPSTONE_DRIP_WATER = create("block.pointed_dripstone.drip_water");

    /**
     * Key for {@code minecraft:block.pointed_dripstone.drip_water_into_cauldron}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_POINTED_DRIPSTONE_DRIP_WATER_INTO_CAULDRON = create("block.pointed_dripstone.drip_water_into_cauldron");

    /**
     * Key for {@code minecraft:block.pointed_dripstone.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_POINTED_DRIPSTONE_FALL = create("block.pointed_dripstone.fall");

    /**
     * Key for {@code minecraft:block.pointed_dripstone.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_POINTED_DRIPSTONE_HIT = create("block.pointed_dripstone.hit");

    /**
     * Key for {@code minecraft:block.pointed_dripstone.land}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_POINTED_DRIPSTONE_LAND = create("block.pointed_dripstone.land");

    /**
     * Key for {@code minecraft:block.pointed_dripstone.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_POINTED_DRIPSTONE_PLACE = create("block.pointed_dripstone.place");

    /**
     * Key for {@code minecraft:block.pointed_dripstone.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_POINTED_DRIPSTONE_STEP = create("block.pointed_dripstone.step");

    /**
     * Key for {@code minecraft:block.polished_deepslate.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_POLISHED_DEEPSLATE_BREAK = create("block.polished_deepslate.break");

    /**
     * Key for {@code minecraft:block.polished_deepslate.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_POLISHED_DEEPSLATE_FALL = create("block.polished_deepslate.fall");

    /**
     * Key for {@code minecraft:block.polished_deepslate.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_POLISHED_DEEPSLATE_HIT = create("block.polished_deepslate.hit");

    /**
     * Key for {@code minecraft:block.polished_deepslate.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_POLISHED_DEEPSLATE_PLACE = create("block.polished_deepslate.place");

    /**
     * Key for {@code minecraft:block.polished_deepslate.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_POLISHED_DEEPSLATE_STEP = create("block.polished_deepslate.step");

    /**
     * Key for {@code minecraft:block.polished_tuff.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_POLISHED_TUFF_BREAK = create("block.polished_tuff.break");

    /**
     * Key for {@code minecraft:block.polished_tuff.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_POLISHED_TUFF_FALL = create("block.polished_tuff.fall");

    /**
     * Key for {@code minecraft:block.polished_tuff.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_POLISHED_TUFF_HIT = create("block.polished_tuff.hit");

    /**
     * Key for {@code minecraft:block.polished_tuff.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_POLISHED_TUFF_PLACE = create("block.polished_tuff.place");

    /**
     * Key for {@code minecraft:block.polished_tuff.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_POLISHED_TUFF_STEP = create("block.polished_tuff.step");

    /**
     * Key for {@code minecraft:block.poplar_leaves.ambient}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_POPLAR_LEAVES_AMBIENT = create("block.poplar_leaves.ambient");

    /**
     * Key for {@code minecraft:block.poplar_leaves.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_POPLAR_LEAVES_BREAK = create("block.poplar_leaves.break");

    /**
     * Key for {@code minecraft:block.poplar_leaves.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_POPLAR_LEAVES_FALL = create("block.poplar_leaves.fall");

    /**
     * Key for {@code minecraft:block.poplar_leaves.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_POPLAR_LEAVES_HIT = create("block.poplar_leaves.hit");

    /**
     * Key for {@code minecraft:block.poplar_leaves.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_POPLAR_LEAVES_PLACE = create("block.poplar_leaves.place");

    /**
     * Key for {@code minecraft:block.poplar_leaves.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_POPLAR_LEAVES_STEP = create("block.poplar_leaves.step");

    /**
     * Key for {@code minecraft:block.portal.ambient}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_PORTAL_AMBIENT = create("block.portal.ambient");

    /**
     * Key for {@code minecraft:block.portal.travel}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_PORTAL_TRAVEL = create("block.portal.travel");

    /**
     * Key for {@code minecraft:block.portal.trigger}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_PORTAL_TRIGGER = create("block.portal.trigger");

    /**
     * Key for {@code minecraft:block.potent_sulfur.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_POTENT_SULFUR_BREAK = create("block.potent_sulfur.break");

    /**
     * Key for {@code minecraft:block.potent_sulfur.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_POTENT_SULFUR_FALL = create("block.potent_sulfur.fall");

    /**
     * Key for {@code minecraft:block.potent_sulfur.geyser_continuous_eruption}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_POTENT_SULFUR_GEYSER_CONTINUOUS_ERUPTION = create("block.potent_sulfur.geyser_continuous_eruption");

    /**
     * Key for {@code minecraft:block.potent_sulfur.geyser_continuous_eruption_active}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_POTENT_SULFUR_GEYSER_CONTINUOUS_ERUPTION_ACTIVE = create("block.potent_sulfur.geyser_continuous_eruption_active");

    /**
     * Key for {@code minecraft:block.potent_sulfur.geyser_eruption}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_POTENT_SULFUR_GEYSER_ERUPTION = create("block.potent_sulfur.geyser_eruption");

    /**
     * Key for {@code minecraft:block.potent_sulfur.geyser_eruption_active}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_POTENT_SULFUR_GEYSER_ERUPTION_ACTIVE = create("block.potent_sulfur.geyser_eruption_active");

    /**
     * Key for {@code minecraft:block.potent_sulfur.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_POTENT_SULFUR_HIT = create("block.potent_sulfur.hit");

    /**
     * Key for {@code minecraft:block.potent_sulfur.noxious_gas}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_POTENT_SULFUR_NOXIOUS_GAS = create("block.potent_sulfur.noxious_gas");

    /**
     * Key for {@code minecraft:block.potent_sulfur.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_POTENT_SULFUR_PLACE = create("block.potent_sulfur.place");

    /**
     * Key for {@code minecraft:block.potent_sulfur.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_POTENT_SULFUR_STEP = create("block.potent_sulfur.step");

    /**
     * Key for {@code minecraft:block.powder_snow.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_POWDER_SNOW_BREAK = create("block.powder_snow.break");

    /**
     * Key for {@code minecraft:block.powder_snow.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_POWDER_SNOW_FALL = create("block.powder_snow.fall");

    /**
     * Key for {@code minecraft:block.powder_snow.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_POWDER_SNOW_HIT = create("block.powder_snow.hit");

    /**
     * Key for {@code minecraft:block.powder_snow.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_POWDER_SNOW_PLACE = create("block.powder_snow.place");

    /**
     * Key for {@code minecraft:block.powder_snow.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_POWDER_SNOW_STEP = create("block.powder_snow.step");

    /**
     * Key for {@code minecraft:block.pumpkin.carve}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_PUMPKIN_CARVE = create("block.pumpkin.carve");

    /**
     * Key for {@code minecraft:block.red_shrub.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_RED_SHRUB_BREAK = create("block.red_shrub.break");

    /**
     * Key for {@code minecraft:block.red_shrub.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_RED_SHRUB_PLACE = create("block.red_shrub.place");

    /**
     * Key for {@code minecraft:block.redstone_torch.burnout}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_REDSTONE_TORCH_BURNOUT = create("block.redstone_torch.burnout");

    /**
     * Key for {@code minecraft:block.resin.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_RESIN_BREAK = create("block.resin.break");

    /**
     * Key for {@code minecraft:block.resin.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_RESIN_FALL = create("block.resin.fall");

    /**
     * Key for {@code minecraft:block.resin.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_RESIN_PLACE = create("block.resin.place");

    /**
     * Key for {@code minecraft:block.resin.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_RESIN_STEP = create("block.resin.step");

    /**
     * Key for {@code minecraft:block.resin_bricks.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_RESIN_BRICKS_BREAK = create("block.resin_bricks.break");

    /**
     * Key for {@code minecraft:block.resin_bricks.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_RESIN_BRICKS_FALL = create("block.resin_bricks.fall");

    /**
     * Key for {@code minecraft:block.resin_bricks.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_RESIN_BRICKS_HIT = create("block.resin_bricks.hit");

    /**
     * Key for {@code minecraft:block.resin_bricks.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_RESIN_BRICKS_PLACE = create("block.resin_bricks.place");

    /**
     * Key for {@code minecraft:block.resin_bricks.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_RESIN_BRICKS_STEP = create("block.resin_bricks.step");

    /**
     * Key for {@code minecraft:block.respawn_anchor.ambient}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_RESPAWN_ANCHOR_AMBIENT = create("block.respawn_anchor.ambient");

    /**
     * Key for {@code minecraft:block.respawn_anchor.charge}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_RESPAWN_ANCHOR_CHARGE = create("block.respawn_anchor.charge");

    /**
     * Key for {@code minecraft:block.respawn_anchor.deplete}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_RESPAWN_ANCHOR_DEPLETE = create("block.respawn_anchor.deplete");

    /**
     * Key for {@code minecraft:block.respawn_anchor.set_spawn}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_RESPAWN_ANCHOR_SET_SPAWN = create("block.respawn_anchor.set_spawn");

    /**
     * Key for {@code minecraft:block.rooted_dirt.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_ROOTED_DIRT_BREAK = create("block.rooted_dirt.break");

    /**
     * Key for {@code minecraft:block.rooted_dirt.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_ROOTED_DIRT_FALL = create("block.rooted_dirt.fall");

    /**
     * Key for {@code minecraft:block.rooted_dirt.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_ROOTED_DIRT_HIT = create("block.rooted_dirt.hit");

    /**
     * Key for {@code minecraft:block.rooted_dirt.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_ROOTED_DIRT_PLACE = create("block.rooted_dirt.place");

    /**
     * Key for {@code minecraft:block.rooted_dirt.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_ROOTED_DIRT_STEP = create("block.rooted_dirt.step");

    /**
     * Key for {@code minecraft:block.roots.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_ROOTS_BREAK = create("block.roots.break");

    /**
     * Key for {@code minecraft:block.roots.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_ROOTS_FALL = create("block.roots.fall");

    /**
     * Key for {@code minecraft:block.roots.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_ROOTS_HIT = create("block.roots.hit");

    /**
     * Key for {@code minecraft:block.roots.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_ROOTS_PLACE = create("block.roots.place");

    /**
     * Key for {@code minecraft:block.roots.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_ROOTS_STEP = create("block.roots.step");

    /**
     * Key for {@code minecraft:block.sand.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SAND_BREAK = create("block.sand.break");

    /**
     * Key for {@code minecraft:block.sand.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SAND_FALL = create("block.sand.fall");

    /**
     * Key for {@code minecraft:block.sand.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SAND_HIT = create("block.sand.hit");

    /**
     * Key for {@code minecraft:block.sand.idle}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SAND_IDLE = create("block.sand.idle");

    /**
     * Key for {@code minecraft:block.sand.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SAND_PLACE = create("block.sand.place");

    /**
     * Key for {@code minecraft:block.sand.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SAND_STEP = create("block.sand.step");

    /**
     * Key for {@code minecraft:block.scaffolding.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SCAFFOLDING_BREAK = create("block.scaffolding.break");

    /**
     * Key for {@code minecraft:block.scaffolding.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SCAFFOLDING_FALL = create("block.scaffolding.fall");

    /**
     * Key for {@code minecraft:block.scaffolding.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SCAFFOLDING_HIT = create("block.scaffolding.hit");

    /**
     * Key for {@code minecraft:block.scaffolding.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SCAFFOLDING_PLACE = create("block.scaffolding.place");

    /**
     * Key for {@code minecraft:block.scaffolding.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SCAFFOLDING_STEP = create("block.scaffolding.step");

    /**
     * Key for {@code minecraft:block.sculk.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SCULK_BREAK = create("block.sculk.break");

    /**
     * Key for {@code minecraft:block.sculk.charge}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SCULK_CHARGE = create("block.sculk.charge");

    /**
     * Key for {@code minecraft:block.sculk.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SCULK_FALL = create("block.sculk.fall");

    /**
     * Key for {@code minecraft:block.sculk.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SCULK_HIT = create("block.sculk.hit");

    /**
     * Key for {@code minecraft:block.sculk.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SCULK_PLACE = create("block.sculk.place");

    /**
     * Key for {@code minecraft:block.sculk.spread}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SCULK_SPREAD = create("block.sculk.spread");

    /**
     * Key for {@code minecraft:block.sculk.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SCULK_STEP = create("block.sculk.step");

    /**
     * Key for {@code minecraft:block.sculk_catalyst.bloom}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SCULK_CATALYST_BLOOM = create("block.sculk_catalyst.bloom");

    /**
     * Key for {@code minecraft:block.sculk_catalyst.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SCULK_CATALYST_BREAK = create("block.sculk_catalyst.break");

    /**
     * Key for {@code minecraft:block.sculk_catalyst.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SCULK_CATALYST_FALL = create("block.sculk_catalyst.fall");

    /**
     * Key for {@code minecraft:block.sculk_catalyst.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SCULK_CATALYST_HIT = create("block.sculk_catalyst.hit");

    /**
     * Key for {@code minecraft:block.sculk_catalyst.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SCULK_CATALYST_PLACE = create("block.sculk_catalyst.place");

    /**
     * Key for {@code minecraft:block.sculk_catalyst.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SCULK_CATALYST_STEP = create("block.sculk_catalyst.step");

    /**
     * Key for {@code minecraft:block.sculk_sensor.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SCULK_SENSOR_BREAK = create("block.sculk_sensor.break");

    /**
     * Key for {@code minecraft:block.sculk_sensor.clicking}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SCULK_SENSOR_CLICKING = create("block.sculk_sensor.clicking");

    /**
     * Key for {@code minecraft:block.sculk_sensor.clicking_stop}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SCULK_SENSOR_CLICKING_STOP = create("block.sculk_sensor.clicking_stop");

    /**
     * Key for {@code minecraft:block.sculk_sensor.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SCULK_SENSOR_FALL = create("block.sculk_sensor.fall");

    /**
     * Key for {@code minecraft:block.sculk_sensor.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SCULK_SENSOR_HIT = create("block.sculk_sensor.hit");

    /**
     * Key for {@code minecraft:block.sculk_sensor.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SCULK_SENSOR_PLACE = create("block.sculk_sensor.place");

    /**
     * Key for {@code minecraft:block.sculk_sensor.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SCULK_SENSOR_STEP = create("block.sculk_sensor.step");

    /**
     * Key for {@code minecraft:block.sculk_shrieker.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SCULK_SHRIEKER_BREAK = create("block.sculk_shrieker.break");

    /**
     * Key for {@code minecraft:block.sculk_shrieker.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SCULK_SHRIEKER_FALL = create("block.sculk_shrieker.fall");

    /**
     * Key for {@code minecraft:block.sculk_shrieker.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SCULK_SHRIEKER_HIT = create("block.sculk_shrieker.hit");

    /**
     * Key for {@code minecraft:block.sculk_shrieker.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SCULK_SHRIEKER_PLACE = create("block.sculk_shrieker.place");

    /**
     * Key for {@code minecraft:block.sculk_shrieker.shriek}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SCULK_SHRIEKER_SHRIEK = create("block.sculk_shrieker.shriek");

    /**
     * Key for {@code minecraft:block.sculk_shrieker.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SCULK_SHRIEKER_STEP = create("block.sculk_shrieker.step");

    /**
     * Key for {@code minecraft:block.sculk_vein.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SCULK_VEIN_BREAK = create("block.sculk_vein.break");

    /**
     * Key for {@code minecraft:block.sculk_vein.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SCULK_VEIN_FALL = create("block.sculk_vein.fall");

    /**
     * Key for {@code minecraft:block.sculk_vein.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SCULK_VEIN_HIT = create("block.sculk_vein.hit");

    /**
     * Key for {@code minecraft:block.sculk_vein.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SCULK_VEIN_PLACE = create("block.sculk_vein.place");

    /**
     * Key for {@code minecraft:block.sculk_vein.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SCULK_VEIN_STEP = create("block.sculk_vein.step");

    /**
     * Key for {@code minecraft:block.shelf.activate}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SHELF_ACTIVATE = create("block.shelf.activate");

    /**
     * Key for {@code minecraft:block.shelf.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SHELF_BREAK = create("block.shelf.break");

    /**
     * Key for {@code minecraft:block.shelf.deactivate}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SHELF_DEACTIVATE = create("block.shelf.deactivate");

    /**
     * Key for {@code minecraft:block.shelf.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SHELF_FALL = create("block.shelf.fall");

    /**
     * Key for {@code minecraft:block.shelf.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SHELF_HIT = create("block.shelf.hit");

    /**
     * Key for {@code minecraft:block.shelf.multi_swap}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SHELF_MULTI_SWAP = create("block.shelf.multi_swap");

    /**
     * Key for {@code minecraft:block.shelf.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SHELF_PLACE = create("block.shelf.place");

    /**
     * Key for {@code minecraft:block.shelf.place_item}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SHELF_PLACE_ITEM = create("block.shelf.place_item");

    /**
     * Key for {@code minecraft:block.shelf.single_swap}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SHELF_SINGLE_SWAP = create("block.shelf.single_swap");

    /**
     * Key for {@code minecraft:block.shelf.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SHELF_STEP = create("block.shelf.step");

    /**
     * Key for {@code minecraft:block.shelf.take_item}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SHELF_TAKE_ITEM = create("block.shelf.take_item");

    /**
     * Key for {@code minecraft:block.shelf_mushroom.bounce}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SHELF_MUSHROOM_BOUNCE = create("block.shelf_mushroom.bounce");

    /**
     * Key for {@code minecraft:block.shelf_mushroom.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SHELF_MUSHROOM_BREAK = create("block.shelf_mushroom.break");

    /**
     * Key for {@code minecraft:block.shelf_mushroom.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SHELF_MUSHROOM_FALL = create("block.shelf_mushroom.fall");

    /**
     * Key for {@code minecraft:block.shelf_mushroom.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SHELF_MUSHROOM_PLACE = create("block.shelf_mushroom.place");

    /**
     * Key for {@code minecraft:block.shelf_mushroom.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SHELF_MUSHROOM_STEP = create("block.shelf_mushroom.step");

    /**
     * Key for {@code minecraft:block.shroomlight.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SHROOMLIGHT_BREAK = create("block.shroomlight.break");

    /**
     * Key for {@code minecraft:block.shroomlight.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SHROOMLIGHT_FALL = create("block.shroomlight.fall");

    /**
     * Key for {@code minecraft:block.shroomlight.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SHROOMLIGHT_HIT = create("block.shroomlight.hit");

    /**
     * Key for {@code minecraft:block.shroomlight.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SHROOMLIGHT_PLACE = create("block.shroomlight.place");

    /**
     * Key for {@code minecraft:block.shroomlight.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SHROOMLIGHT_STEP = create("block.shroomlight.step");

    /**
     * Key for {@code minecraft:block.shulker_box.close}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SHULKER_BOX_CLOSE = create("block.shulker_box.close");

    /**
     * Key for {@code minecraft:block.shulker_box.open}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SHULKER_BOX_OPEN = create("block.shulker_box.open");

    /**
     * Key for {@code minecraft:block.sign.waxed_interact_fail}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SIGN_WAXED_INTERACT_FAIL = create("block.sign.waxed_interact_fail");

    /**
     * Key for {@code minecraft:block.slime_block.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SLIME_BLOCK_BREAK = create("block.slime_block.break");

    /**
     * Key for {@code minecraft:block.slime_block.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SLIME_BLOCK_FALL = create("block.slime_block.fall");

    /**
     * Key for {@code minecraft:block.slime_block.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SLIME_BLOCK_HIT = create("block.slime_block.hit");

    /**
     * Key for {@code minecraft:block.slime_block.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SLIME_BLOCK_PLACE = create("block.slime_block.place");

    /**
     * Key for {@code minecraft:block.slime_block.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SLIME_BLOCK_STEP = create("block.slime_block.step");

    /**
     * Key for {@code minecraft:block.small_amethyst_bud.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SMALL_AMETHYST_BUD_BREAK = create("block.small_amethyst_bud.break");

    /**
     * Key for {@code minecraft:block.small_amethyst_bud.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SMALL_AMETHYST_BUD_PLACE = create("block.small_amethyst_bud.place");

    /**
     * Key for {@code minecraft:block.small_dripleaf.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SMALL_DRIPLEAF_BREAK = create("block.small_dripleaf.break");

    /**
     * Key for {@code minecraft:block.small_dripleaf.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SMALL_DRIPLEAF_FALL = create("block.small_dripleaf.fall");

    /**
     * Key for {@code minecraft:block.small_dripleaf.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SMALL_DRIPLEAF_HIT = create("block.small_dripleaf.hit");

    /**
     * Key for {@code minecraft:block.small_dripleaf.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SMALL_DRIPLEAF_PLACE = create("block.small_dripleaf.place");

    /**
     * Key for {@code minecraft:block.small_dripleaf.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SMALL_DRIPLEAF_STEP = create("block.small_dripleaf.step");

    /**
     * Key for {@code minecraft:block.smithing_table.use}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SMITHING_TABLE_USE = create("block.smithing_table.use");

    /**
     * Key for {@code minecraft:block.smoker.smoke}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SMOKER_SMOKE = create("block.smoker.smoke");

    /**
     * Key for {@code minecraft:block.sniffer_egg.crack}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SNIFFER_EGG_CRACK = create("block.sniffer_egg.crack");

    /**
     * Key for {@code minecraft:block.sniffer_egg.hatch}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SNIFFER_EGG_HATCH = create("block.sniffer_egg.hatch");

    /**
     * Key for {@code minecraft:block.sniffer_egg.plop}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SNIFFER_EGG_PLOP = create("block.sniffer_egg.plop");

    /**
     * Key for {@code minecraft:block.snow.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SNOW_BREAK = create("block.snow.break");

    /**
     * Key for {@code minecraft:block.snow.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SNOW_FALL = create("block.snow.fall");

    /**
     * Key for {@code minecraft:block.snow.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SNOW_HIT = create("block.snow.hit");

    /**
     * Key for {@code minecraft:block.snow.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SNOW_PLACE = create("block.snow.place");

    /**
     * Key for {@code minecraft:block.snow.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SNOW_STEP = create("block.snow.step");

    /**
     * Key for {@code minecraft:block.soul_sand.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SOUL_SAND_BREAK = create("block.soul_sand.break");

    /**
     * Key for {@code minecraft:block.soul_sand.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SOUL_SAND_FALL = create("block.soul_sand.fall");

    /**
     * Key for {@code minecraft:block.soul_sand.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SOUL_SAND_HIT = create("block.soul_sand.hit");

    /**
     * Key for {@code minecraft:block.soul_sand.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SOUL_SAND_PLACE = create("block.soul_sand.place");

    /**
     * Key for {@code minecraft:block.soul_sand.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SOUL_SAND_STEP = create("block.soul_sand.step");

    /**
     * Key for {@code minecraft:block.soul_soil.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SOUL_SOIL_BREAK = create("block.soul_soil.break");

    /**
     * Key for {@code minecraft:block.soul_soil.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SOUL_SOIL_FALL = create("block.soul_soil.fall");

    /**
     * Key for {@code minecraft:block.soul_soil.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SOUL_SOIL_HIT = create("block.soul_soil.hit");

    /**
     * Key for {@code minecraft:block.soul_soil.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SOUL_SOIL_PLACE = create("block.soul_soil.place");

    /**
     * Key for {@code minecraft:block.soul_soil.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SOUL_SOIL_STEP = create("block.soul_soil.step");

    /**
     * Key for {@code minecraft:block.spawner.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SPAWNER_BREAK = create("block.spawner.break");

    /**
     * Key for {@code minecraft:block.spawner.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SPAWNER_FALL = create("block.spawner.fall");

    /**
     * Key for {@code minecraft:block.spawner.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SPAWNER_HIT = create("block.spawner.hit");

    /**
     * Key for {@code minecraft:block.spawner.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SPAWNER_PLACE = create("block.spawner.place");

    /**
     * Key for {@code minecraft:block.spawner.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SPAWNER_STEP = create("block.spawner.step");

    /**
     * Key for {@code minecraft:block.sponge.absorb}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SPONGE_ABSORB = create("block.sponge.absorb");

    /**
     * Key for {@code minecraft:block.sponge.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SPONGE_BREAK = create("block.sponge.break");

    /**
     * Key for {@code minecraft:block.sponge.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SPONGE_FALL = create("block.sponge.fall");

    /**
     * Key for {@code minecraft:block.sponge.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SPONGE_HIT = create("block.sponge.hit");

    /**
     * Key for {@code minecraft:block.sponge.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SPONGE_PLACE = create("block.sponge.place");

    /**
     * Key for {@code minecraft:block.sponge.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SPONGE_STEP = create("block.sponge.step");

    /**
     * Key for {@code minecraft:block.spore_blossom.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SPORE_BLOSSOM_BREAK = create("block.spore_blossom.break");

    /**
     * Key for {@code minecraft:block.spore_blossom.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SPORE_BLOSSOM_FALL = create("block.spore_blossom.fall");

    /**
     * Key for {@code minecraft:block.spore_blossom.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SPORE_BLOSSOM_HIT = create("block.spore_blossom.hit");

    /**
     * Key for {@code minecraft:block.spore_blossom.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SPORE_BLOSSOM_PLACE = create("block.spore_blossom.place");

    /**
     * Key for {@code minecraft:block.spore_blossom.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SPORE_BLOSSOM_STEP = create("block.spore_blossom.step");

    /**
     * Key for {@code minecraft:block.stem.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_STEM_BREAK = create("block.stem.break");

    /**
     * Key for {@code minecraft:block.stem.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_STEM_FALL = create("block.stem.fall");

    /**
     * Key for {@code minecraft:block.stem.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_STEM_HIT = create("block.stem.hit");

    /**
     * Key for {@code minecraft:block.stem.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_STEM_PLACE = create("block.stem.place");

    /**
     * Key for {@code minecraft:block.stem.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_STEM_STEP = create("block.stem.step");

    /**
     * Key for {@code minecraft:block.stone.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_STONE_BREAK = create("block.stone.break");

    /**
     * Key for {@code minecraft:block.stone.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_STONE_FALL = create("block.stone.fall");

    /**
     * Key for {@code minecraft:block.stone.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_STONE_HIT = create("block.stone.hit");

    /**
     * Key for {@code minecraft:block.stone.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_STONE_PLACE = create("block.stone.place");

    /**
     * Key for {@code minecraft:block.stone.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_STONE_STEP = create("block.stone.step");

    /**
     * Key for {@code minecraft:block.stone_button.click_off}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_STONE_BUTTON_CLICK_OFF = create("block.stone_button.click_off");

    /**
     * Key for {@code minecraft:block.stone_button.click_on}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_STONE_BUTTON_CLICK_ON = create("block.stone_button.click_on");

    /**
     * Key for {@code minecraft:block.stone_pressure_plate.click_off}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_STONE_PRESSURE_PLATE_CLICK_OFF = create("block.stone_pressure_plate.click_off");

    /**
     * Key for {@code minecraft:block.stone_pressure_plate.click_on}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_STONE_PRESSURE_PLATE_CLICK_ON = create("block.stone_pressure_plate.click_on");

    /**
     * Key for {@code minecraft:block.straw_bed.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_STRAW_BED_BREAK = create("block.straw_bed.break");

    /**
     * Key for {@code minecraft:block.straw_bed.break_leave}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_STRAW_BED_BREAK_LEAVE = create("block.straw_bed.break_leave");

    /**
     * Key for {@code minecraft:block.straw_bed.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_STRAW_BED_FALL = create("block.straw_bed.fall");

    /**
     * Key for {@code minecraft:block.straw_bed.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_STRAW_BED_HIT = create("block.straw_bed.hit");

    /**
     * Key for {@code minecraft:block.straw_bed.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_STRAW_BED_PLACE = create("block.straw_bed.place");

    /**
     * Key for {@code minecraft:block.straw_bed.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_STRAW_BED_STEP = create("block.straw_bed.step");

    /**
     * Key for {@code minecraft:block.sulfur.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SULFUR_BREAK = create("block.sulfur.break");

    /**
     * Key for {@code minecraft:block.sulfur.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SULFUR_FALL = create("block.sulfur.fall");

    /**
     * Key for {@code minecraft:block.sulfur.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SULFUR_HIT = create("block.sulfur.hit");

    /**
     * Key for {@code minecraft:block.sulfur.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SULFUR_PLACE = create("block.sulfur.place");

    /**
     * Key for {@code minecraft:block.sulfur.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SULFUR_STEP = create("block.sulfur.step");

    /**
     * Key for {@code minecraft:block.sulfur_spike.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SULFUR_SPIKE_BREAK = create("block.sulfur_spike.break");

    /**
     * Key for {@code minecraft:block.sulfur_spike.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SULFUR_SPIKE_FALL = create("block.sulfur_spike.fall");

    /**
     * Key for {@code minecraft:block.sulfur_spike.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SULFUR_SPIKE_HIT = create("block.sulfur_spike.hit");

    /**
     * Key for {@code minecraft:block.sulfur_spike.land}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SULFUR_SPIKE_LAND = create("block.sulfur_spike.land");

    /**
     * Key for {@code minecraft:block.sulfur_spike.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SULFUR_SPIKE_PLACE = create("block.sulfur_spike.place");

    /**
     * Key for {@code minecraft:block.sulfur_spike.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SULFUR_SPIKE_STEP = create("block.sulfur_spike.step");

    /**
     * Key for {@code minecraft:block.suspicious_gravel.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SUSPICIOUS_GRAVEL_BREAK = create("block.suspicious_gravel.break");

    /**
     * Key for {@code minecraft:block.suspicious_gravel.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SUSPICIOUS_GRAVEL_FALL = create("block.suspicious_gravel.fall");

    /**
     * Key for {@code minecraft:block.suspicious_gravel.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SUSPICIOUS_GRAVEL_HIT = create("block.suspicious_gravel.hit");

    /**
     * Key for {@code minecraft:block.suspicious_gravel.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SUSPICIOUS_GRAVEL_PLACE = create("block.suspicious_gravel.place");

    /**
     * Key for {@code minecraft:block.suspicious_gravel.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SUSPICIOUS_GRAVEL_STEP = create("block.suspicious_gravel.step");

    /**
     * Key for {@code minecraft:block.suspicious_sand.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SUSPICIOUS_SAND_BREAK = create("block.suspicious_sand.break");

    /**
     * Key for {@code minecraft:block.suspicious_sand.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SUSPICIOUS_SAND_FALL = create("block.suspicious_sand.fall");

    /**
     * Key for {@code minecraft:block.suspicious_sand.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SUSPICIOUS_SAND_HIT = create("block.suspicious_sand.hit");

    /**
     * Key for {@code minecraft:block.suspicious_sand.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SUSPICIOUS_SAND_PLACE = create("block.suspicious_sand.place");

    /**
     * Key for {@code minecraft:block.suspicious_sand.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SUSPICIOUS_SAND_STEP = create("block.suspicious_sand.step");

    /**
     * Key for {@code minecraft:block.sweet_berry_bush.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SWEET_BERRY_BUSH_BREAK = create("block.sweet_berry_bush.break");

    /**
     * Key for {@code minecraft:block.sweet_berry_bush.pick_berries}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SWEET_BERRY_BUSH_PICK_BERRIES = create("block.sweet_berry_bush.pick_berries");

    /**
     * Key for {@code minecraft:block.sweet_berry_bush.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_SWEET_BERRY_BUSH_PLACE = create("block.sweet_berry_bush.place");

    /**
     * Key for {@code minecraft:block.trial_spawner.about_to_spawn_item}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_TRIAL_SPAWNER_ABOUT_TO_SPAWN_ITEM = create("block.trial_spawner.about_to_spawn_item");

    /**
     * Key for {@code minecraft:block.trial_spawner.ambient}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_TRIAL_SPAWNER_AMBIENT = create("block.trial_spawner.ambient");

    /**
     * Key for {@code minecraft:block.trial_spawner.ambient_ominous}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_TRIAL_SPAWNER_AMBIENT_OMINOUS = create("block.trial_spawner.ambient_ominous");

    /**
     * Key for {@code minecraft:block.trial_spawner.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_TRIAL_SPAWNER_BREAK = create("block.trial_spawner.break");

    /**
     * Key for {@code minecraft:block.trial_spawner.close_shutter}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_TRIAL_SPAWNER_CLOSE_SHUTTER = create("block.trial_spawner.close_shutter");

    /**
     * Key for {@code minecraft:block.trial_spawner.detect_player}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_TRIAL_SPAWNER_DETECT_PLAYER = create("block.trial_spawner.detect_player");

    /**
     * Key for {@code minecraft:block.trial_spawner.eject_item}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_TRIAL_SPAWNER_EJECT_ITEM = create("block.trial_spawner.eject_item");

    /**
     * Key for {@code minecraft:block.trial_spawner.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_TRIAL_SPAWNER_FALL = create("block.trial_spawner.fall");

    /**
     * Key for {@code minecraft:block.trial_spawner.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_TRIAL_SPAWNER_HIT = create("block.trial_spawner.hit");

    /**
     * Key for {@code minecraft:block.trial_spawner.ominous_activate}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_TRIAL_SPAWNER_OMINOUS_ACTIVATE = create("block.trial_spawner.ominous_activate");

    /**
     * Key for {@code minecraft:block.trial_spawner.open_shutter}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_TRIAL_SPAWNER_OPEN_SHUTTER = create("block.trial_spawner.open_shutter");

    /**
     * Key for {@code minecraft:block.trial_spawner.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_TRIAL_SPAWNER_PLACE = create("block.trial_spawner.place");

    /**
     * Key for {@code minecraft:block.trial_spawner.spawn_item}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_TRIAL_SPAWNER_SPAWN_ITEM = create("block.trial_spawner.spawn_item");

    /**
     * Key for {@code minecraft:block.trial_spawner.spawn_item_begin}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_TRIAL_SPAWNER_SPAWN_ITEM_BEGIN = create("block.trial_spawner.spawn_item_begin");

    /**
     * Key for {@code minecraft:block.trial_spawner.spawn_mob}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_TRIAL_SPAWNER_SPAWN_MOB = create("block.trial_spawner.spawn_mob");

    /**
     * Key for {@code minecraft:block.trial_spawner.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_TRIAL_SPAWNER_STEP = create("block.trial_spawner.step");

    /**
     * Key for {@code minecraft:block.tripwire.attach}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_TRIPWIRE_ATTACH = create("block.tripwire.attach");

    /**
     * Key for {@code minecraft:block.tripwire.click_off}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_TRIPWIRE_CLICK_OFF = create("block.tripwire.click_off");

    /**
     * Key for {@code minecraft:block.tripwire.click_on}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_TRIPWIRE_CLICK_ON = create("block.tripwire.click_on");

    /**
     * Key for {@code minecraft:block.tripwire.detach}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_TRIPWIRE_DETACH = create("block.tripwire.detach");

    /**
     * Key for {@code minecraft:block.tuff.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_TUFF_BREAK = create("block.tuff.break");

    /**
     * Key for {@code minecraft:block.tuff.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_TUFF_FALL = create("block.tuff.fall");

    /**
     * Key for {@code minecraft:block.tuff.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_TUFF_HIT = create("block.tuff.hit");

    /**
     * Key for {@code minecraft:block.tuff.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_TUFF_PLACE = create("block.tuff.place");

    /**
     * Key for {@code minecraft:block.tuff.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_TUFF_STEP = create("block.tuff.step");

    /**
     * Key for {@code minecraft:block.tuff_bricks.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_TUFF_BRICKS_BREAK = create("block.tuff_bricks.break");

    /**
     * Key for {@code minecraft:block.tuff_bricks.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_TUFF_BRICKS_FALL = create("block.tuff_bricks.fall");

    /**
     * Key for {@code minecraft:block.tuff_bricks.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_TUFF_BRICKS_HIT = create("block.tuff_bricks.hit");

    /**
     * Key for {@code minecraft:block.tuff_bricks.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_TUFF_BRICKS_PLACE = create("block.tuff_bricks.place");

    /**
     * Key for {@code minecraft:block.tuff_bricks.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_TUFF_BRICKS_STEP = create("block.tuff_bricks.step");

    /**
     * Key for {@code minecraft:block.vault.activate}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_VAULT_ACTIVATE = create("block.vault.activate");

    /**
     * Key for {@code minecraft:block.vault.ambient}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_VAULT_AMBIENT = create("block.vault.ambient");

    /**
     * Key for {@code minecraft:block.vault.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_VAULT_BREAK = create("block.vault.break");

    /**
     * Key for {@code minecraft:block.vault.close_shutter}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_VAULT_CLOSE_SHUTTER = create("block.vault.close_shutter");

    /**
     * Key for {@code minecraft:block.vault.deactivate}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_VAULT_DEACTIVATE = create("block.vault.deactivate");

    /**
     * Key for {@code minecraft:block.vault.eject_item}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_VAULT_EJECT_ITEM = create("block.vault.eject_item");

    /**
     * Key for {@code minecraft:block.vault.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_VAULT_FALL = create("block.vault.fall");

    /**
     * Key for {@code minecraft:block.vault.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_VAULT_HIT = create("block.vault.hit");

    /**
     * Key for {@code minecraft:block.vault.insert_item}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_VAULT_INSERT_ITEM = create("block.vault.insert_item");

    /**
     * Key for {@code minecraft:block.vault.insert_item_fail}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_VAULT_INSERT_ITEM_FAIL = create("block.vault.insert_item_fail");

    /**
     * Key for {@code minecraft:block.vault.open_shutter}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_VAULT_OPEN_SHUTTER = create("block.vault.open_shutter");

    /**
     * Key for {@code minecraft:block.vault.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_VAULT_PLACE = create("block.vault.place");

    /**
     * Key for {@code minecraft:block.vault.reject_rewarded_player}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_VAULT_REJECT_REWARDED_PLAYER = create("block.vault.reject_rewarded_player");

    /**
     * Key for {@code minecraft:block.vault.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_VAULT_STEP = create("block.vault.step");

    /**
     * Key for {@code minecraft:block.vine.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_VINE_BREAK = create("block.vine.break");

    /**
     * Key for {@code minecraft:block.vine.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_VINE_FALL = create("block.vine.fall");

    /**
     * Key for {@code minecraft:block.vine.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_VINE_HIT = create("block.vine.hit");

    /**
     * Key for {@code minecraft:block.vine.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_VINE_PLACE = create("block.vine.place");

    /**
     * Key for {@code minecraft:block.vine.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_VINE_STEP = create("block.vine.step");

    /**
     * Key for {@code minecraft:block.wart_block.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_WART_BLOCK_BREAK = create("block.wart_block.break");

    /**
     * Key for {@code minecraft:block.wart_block.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_WART_BLOCK_FALL = create("block.wart_block.fall");

    /**
     * Key for {@code minecraft:block.wart_block.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_WART_BLOCK_HIT = create("block.wart_block.hit");

    /**
     * Key for {@code minecraft:block.wart_block.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_WART_BLOCK_PLACE = create("block.wart_block.place");

    /**
     * Key for {@code minecraft:block.wart_block.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_WART_BLOCK_STEP = create("block.wart_block.step");

    /**
     * Key for {@code minecraft:block.water.ambient}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_WATER_AMBIENT = create("block.water.ambient");

    /**
     * Key for {@code minecraft:block.weeping_vines.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_WEEPING_VINES_BREAK = create("block.weeping_vines.break");

    /**
     * Key for {@code minecraft:block.weeping_vines.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_WEEPING_VINES_FALL = create("block.weeping_vines.fall");

    /**
     * Key for {@code minecraft:block.weeping_vines.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_WEEPING_VINES_HIT = create("block.weeping_vines.hit");

    /**
     * Key for {@code minecraft:block.weeping_vines.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_WEEPING_VINES_PLACE = create("block.weeping_vines.place");

    /**
     * Key for {@code minecraft:block.weeping_vines.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_WEEPING_VINES_STEP = create("block.weeping_vines.step");

    /**
     * Key for {@code minecraft:block.wet_grass.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_WET_GRASS_BREAK = create("block.wet_grass.break");

    /**
     * Key for {@code minecraft:block.wet_grass.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_WET_GRASS_FALL = create("block.wet_grass.fall");

    /**
     * Key for {@code minecraft:block.wet_grass.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_WET_GRASS_HIT = create("block.wet_grass.hit");

    /**
     * Key for {@code minecraft:block.wet_grass.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_WET_GRASS_PLACE = create("block.wet_grass.place");

    /**
     * Key for {@code minecraft:block.wet_grass.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_WET_GRASS_STEP = create("block.wet_grass.step");

    /**
     * Key for {@code minecraft:block.wet_sponge.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_WET_SPONGE_BREAK = create("block.wet_sponge.break");

    /**
     * Key for {@code minecraft:block.wet_sponge.dries}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_WET_SPONGE_DRIES = create("block.wet_sponge.dries");

    /**
     * Key for {@code minecraft:block.wet_sponge.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_WET_SPONGE_FALL = create("block.wet_sponge.fall");

    /**
     * Key for {@code minecraft:block.wet_sponge.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_WET_SPONGE_HIT = create("block.wet_sponge.hit");

    /**
     * Key for {@code minecraft:block.wet_sponge.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_WET_SPONGE_PLACE = create("block.wet_sponge.place");

    /**
     * Key for {@code minecraft:block.wet_sponge.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_WET_SPONGE_STEP = create("block.wet_sponge.step");

    /**
     * Key for {@code minecraft:block.wood.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_WOOD_BREAK = create("block.wood.break");

    /**
     * Key for {@code minecraft:block.wood.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_WOOD_FALL = create("block.wood.fall");

    /**
     * Key for {@code minecraft:block.wood.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_WOOD_HIT = create("block.wood.hit");

    /**
     * Key for {@code minecraft:block.wood.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_WOOD_PLACE = create("block.wood.place");

    /**
     * Key for {@code minecraft:block.wood.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_WOOD_STEP = create("block.wood.step");

    /**
     * Key for {@code minecraft:block.wooden_button.click_off}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_WOODEN_BUTTON_CLICK_OFF = create("block.wooden_button.click_off");

    /**
     * Key for {@code minecraft:block.wooden_button.click_on}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_WOODEN_BUTTON_CLICK_ON = create("block.wooden_button.click_on");

    /**
     * Key for {@code minecraft:block.wooden_door.close}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_WOODEN_DOOR_CLOSE = create("block.wooden_door.close");

    /**
     * Key for {@code minecraft:block.wooden_door.open}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_WOODEN_DOOR_OPEN = create("block.wooden_door.open");

    /**
     * Key for {@code minecraft:block.wooden_pressure_plate.click_off}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_WOODEN_PRESSURE_PLATE_CLICK_OFF = create("block.wooden_pressure_plate.click_off");

    /**
     * Key for {@code minecraft:block.wooden_pressure_plate.click_on}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_WOODEN_PRESSURE_PLATE_CLICK_ON = create("block.wooden_pressure_plate.click_on");

    /**
     * Key for {@code minecraft:block.wooden_trapdoor.close}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_WOODEN_TRAPDOOR_CLOSE = create("block.wooden_trapdoor.close");

    /**
     * Key for {@code minecraft:block.wooden_trapdoor.open}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_WOODEN_TRAPDOOR_OPEN = create("block.wooden_trapdoor.open");

    /**
     * Key for {@code minecraft:block.wool.break}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_WOOL_BREAK = create("block.wool.break");

    /**
     * Key for {@code minecraft:block.wool.fall}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_WOOL_FALL = create("block.wool.fall");

    /**
     * Key for {@code minecraft:block.wool.hit}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_WOOL_HIT = create("block.wool.hit");

    /**
     * Key for {@code minecraft:block.wool.place}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_WOOL_PLACE = create("block.wool.place");

    /**
     * Key for {@code minecraft:block.wool.step}.
     */
    public static final TypedKey<SoundEventDefinition> BLOCK_WOOL_STEP = create("block.wool.step");

    /**
     * Key for {@code minecraft:enchant.thorns.hit}.
     */
    public static final TypedKey<SoundEventDefinition> ENCHANT_THORNS_HIT = create("enchant.thorns.hit");

    /**
     * Key for {@code minecraft:entity.allay.ambient_with_item}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ALLAY_AMBIENT_WITH_ITEM = create("entity.allay.ambient_with_item");

    /**
     * Key for {@code minecraft:entity.allay.ambient_without_item}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ALLAY_AMBIENT_WITHOUT_ITEM = create("entity.allay.ambient_without_item");

    /**
     * Key for {@code minecraft:entity.allay.death}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ALLAY_DEATH = create("entity.allay.death");

    /**
     * Key for {@code minecraft:entity.allay.hurt}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ALLAY_HURT = create("entity.allay.hurt");

    /**
     * Key for {@code minecraft:entity.allay.item_given}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ALLAY_ITEM_GIVEN = create("entity.allay.item_given");

    /**
     * Key for {@code minecraft:entity.allay.item_taken}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ALLAY_ITEM_TAKEN = create("entity.allay.item_taken");

    /**
     * Key for {@code minecraft:entity.allay.item_thrown}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ALLAY_ITEM_THROWN = create("entity.allay.item_thrown");

    /**
     * Key for {@code minecraft:entity.armadillo.ambient}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ARMADILLO_AMBIENT = create("entity.armadillo.ambient");

    /**
     * Key for {@code minecraft:entity.armadillo.brush}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ARMADILLO_BRUSH = create("entity.armadillo.brush");

    /**
     * Key for {@code minecraft:entity.armadillo.death}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ARMADILLO_DEATH = create("entity.armadillo.death");

    /**
     * Key for {@code minecraft:entity.armadillo.eat}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ARMADILLO_EAT = create("entity.armadillo.eat");

    /**
     * Key for {@code minecraft:entity.armadillo.hurt}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ARMADILLO_HURT = create("entity.armadillo.hurt");

    /**
     * Key for {@code minecraft:entity.armadillo.hurt_reduced}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ARMADILLO_HURT_REDUCED = create("entity.armadillo.hurt_reduced");

    /**
     * Key for {@code minecraft:entity.armadillo.land}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ARMADILLO_LAND = create("entity.armadillo.land");

    /**
     * Key for {@code minecraft:entity.armadillo.peek}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ARMADILLO_PEEK = create("entity.armadillo.peek");

    /**
     * Key for {@code minecraft:entity.armadillo.roll}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ARMADILLO_ROLL = create("entity.armadillo.roll");

    /**
     * Key for {@code minecraft:entity.armadillo.scute_drop}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ARMADILLO_SCUTE_DROP = create("entity.armadillo.scute_drop");

    /**
     * Key for {@code minecraft:entity.armadillo.step}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ARMADILLO_STEP = create("entity.armadillo.step");

    /**
     * Key for {@code minecraft:entity.armadillo.unroll_finish}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ARMADILLO_UNROLL_FINISH = create("entity.armadillo.unroll_finish");

    /**
     * Key for {@code minecraft:entity.armadillo.unroll_start}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ARMADILLO_UNROLL_START = create("entity.armadillo.unroll_start");

    /**
     * Key for {@code minecraft:entity.armor_stand.break}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ARMOR_STAND_BREAK = create("entity.armor_stand.break");

    /**
     * Key for {@code minecraft:entity.armor_stand.fall}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ARMOR_STAND_FALL = create("entity.armor_stand.fall");

    /**
     * Key for {@code minecraft:entity.armor_stand.hit}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ARMOR_STAND_HIT = create("entity.armor_stand.hit");

    /**
     * Key for {@code minecraft:entity.armor_stand.place}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ARMOR_STAND_PLACE = create("entity.armor_stand.place");

    /**
     * Key for {@code minecraft:entity.arrow.hit}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ARROW_HIT = create("entity.arrow.hit");

    /**
     * Key for {@code minecraft:entity.arrow.hit_player}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ARROW_HIT_PLAYER = create("entity.arrow.hit_player");

    /**
     * Key for {@code minecraft:entity.arrow.shoot}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ARROW_SHOOT = create("entity.arrow.shoot");

    /**
     * Key for {@code minecraft:entity.axolotl.attack}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_AXOLOTL_ATTACK = create("entity.axolotl.attack");

    /**
     * Key for {@code minecraft:entity.axolotl.death}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_AXOLOTL_DEATH = create("entity.axolotl.death");

    /**
     * Key for {@code minecraft:entity.axolotl.hurt}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_AXOLOTL_HURT = create("entity.axolotl.hurt");

    /**
     * Key for {@code minecraft:entity.axolotl.idle_air}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_AXOLOTL_IDLE_AIR = create("entity.axolotl.idle_air");

    /**
     * Key for {@code minecraft:entity.axolotl.idle_water}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_AXOLOTL_IDLE_WATER = create("entity.axolotl.idle_water");

    /**
     * Key for {@code minecraft:entity.axolotl.splash}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_AXOLOTL_SPLASH = create("entity.axolotl.splash");

    /**
     * Key for {@code minecraft:entity.axolotl.swim}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_AXOLOTL_SWIM = create("entity.axolotl.swim");

    /**
     * Key for {@code minecraft:entity.baby_cat.ambient}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_BABY_CAT_AMBIENT = create("entity.baby_cat.ambient");

    /**
     * Key for {@code minecraft:entity.baby_cat.beg_for_food}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_BABY_CAT_BEG_FOR_FOOD = create("entity.baby_cat.beg_for_food");

    /**
     * Key for {@code minecraft:entity.baby_cat.death}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_BABY_CAT_DEATH = create("entity.baby_cat.death");

    /**
     * Key for {@code minecraft:entity.baby_cat.eat}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_BABY_CAT_EAT = create("entity.baby_cat.eat");

    /**
     * Key for {@code minecraft:entity.baby_cat.hiss}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_BABY_CAT_HISS = create("entity.baby_cat.hiss");

    /**
     * Key for {@code minecraft:entity.baby_cat.hurt}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_BABY_CAT_HURT = create("entity.baby_cat.hurt");

    /**
     * Key for {@code minecraft:entity.baby_cat.purr}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_BABY_CAT_PURR = create("entity.baby_cat.purr");

    /**
     * Key for {@code minecraft:entity.baby_cat.purreow}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_BABY_CAT_PURREOW = create("entity.baby_cat.purreow");

    /**
     * Key for {@code minecraft:entity.baby_cat.stray_ambient}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_BABY_CAT_STRAY_AMBIENT = create("entity.baby_cat.stray_ambient");

    /**
     * Key for {@code minecraft:entity.baby_chicken.ambient}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_BABY_CHICKEN_AMBIENT = create("entity.baby_chicken.ambient");

    /**
     * Key for {@code minecraft:entity.baby_chicken.death}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_BABY_CHICKEN_DEATH = create("entity.baby_chicken.death");

    /**
     * Key for {@code minecraft:entity.baby_chicken.hurt}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_BABY_CHICKEN_HURT = create("entity.baby_chicken.hurt");

    /**
     * Key for {@code minecraft:entity.baby_chicken.step}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_BABY_CHICKEN_STEP = create("entity.baby_chicken.step");

    /**
     * Key for {@code minecraft:entity.baby_horse.ambient}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_BABY_HORSE_AMBIENT = create("entity.baby_horse.ambient");

    /**
     * Key for {@code minecraft:entity.baby_horse.angry}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_BABY_HORSE_ANGRY = create("entity.baby_horse.angry");

    /**
     * Key for {@code minecraft:entity.baby_horse.breathe}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_BABY_HORSE_BREATHE = create("entity.baby_horse.breathe");

    /**
     * Key for {@code minecraft:entity.baby_horse.death}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_BABY_HORSE_DEATH = create("entity.baby_horse.death");

    /**
     * Key for {@code minecraft:entity.baby_horse.eat}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_BABY_HORSE_EAT = create("entity.baby_horse.eat");

    /**
     * Key for {@code minecraft:entity.baby_horse.hurt}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_BABY_HORSE_HURT = create("entity.baby_horse.hurt");

    /**
     * Key for {@code minecraft:entity.baby_horse.land}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_BABY_HORSE_LAND = create("entity.baby_horse.land");

    /**
     * Key for {@code minecraft:entity.baby_horse.step}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_BABY_HORSE_STEP = create("entity.baby_horse.step");

    /**
     * Key for {@code minecraft:entity.baby_nautilus.ambient}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_BABY_NAUTILUS_AMBIENT = create("entity.baby_nautilus.ambient");

    /**
     * Key for {@code minecraft:entity.baby_nautilus.ambient_land}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_BABY_NAUTILUS_AMBIENT_LAND = create("entity.baby_nautilus.ambient_land");

    /**
     * Key for {@code minecraft:entity.baby_nautilus.death}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_BABY_NAUTILUS_DEATH = create("entity.baby_nautilus.death");

    /**
     * Key for {@code minecraft:entity.baby_nautilus.death_land}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_BABY_NAUTILUS_DEATH_LAND = create("entity.baby_nautilus.death_land");

    /**
     * Key for {@code minecraft:entity.baby_nautilus.eat}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_BABY_NAUTILUS_EAT = create("entity.baby_nautilus.eat");

    /**
     * Key for {@code minecraft:entity.baby_nautilus.hurt}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_BABY_NAUTILUS_HURT = create("entity.baby_nautilus.hurt");

    /**
     * Key for {@code minecraft:entity.baby_nautilus.hurt_land}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_BABY_NAUTILUS_HURT_LAND = create("entity.baby_nautilus.hurt_land");

    /**
     * Key for {@code minecraft:entity.baby_nautilus.swim}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_BABY_NAUTILUS_SWIM = create("entity.baby_nautilus.swim");

    /**
     * Key for {@code minecraft:entity.baby_pig.ambient}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_BABY_PIG_AMBIENT = create("entity.baby_pig.ambient");

    /**
     * Key for {@code minecraft:entity.baby_pig.death}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_BABY_PIG_DEATH = create("entity.baby_pig.death");

    /**
     * Key for {@code minecraft:entity.baby_pig.eat}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_BABY_PIG_EAT = create("entity.baby_pig.eat");

    /**
     * Key for {@code minecraft:entity.baby_pig.hurt}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_BABY_PIG_HURT = create("entity.baby_pig.hurt");

    /**
     * Key for {@code minecraft:entity.baby_pig.step}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_BABY_PIG_STEP = create("entity.baby_pig.step");

    /**
     * Key for {@code minecraft:entity.baby_wolf.ambient}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_BABY_WOLF_AMBIENT = create("entity.baby_wolf.ambient");

    /**
     * Key for {@code minecraft:entity.baby_wolf.death}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_BABY_WOLF_DEATH = create("entity.baby_wolf.death");

    /**
     * Key for {@code minecraft:entity.baby_wolf.growl}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_BABY_WOLF_GROWL = create("entity.baby_wolf.growl");

    /**
     * Key for {@code minecraft:entity.baby_wolf.hurt}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_BABY_WOLF_HURT = create("entity.baby_wolf.hurt");

    /**
     * Key for {@code minecraft:entity.baby_wolf.pant}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_BABY_WOLF_PANT = create("entity.baby_wolf.pant");

    /**
     * Key for {@code minecraft:entity.baby_wolf.step}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_BABY_WOLF_STEP = create("entity.baby_wolf.step");

    /**
     * Key for {@code minecraft:entity.baby_wolf.whine}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_BABY_WOLF_WHINE = create("entity.baby_wolf.whine");

    /**
     * Key for {@code minecraft:entity.bat.ambient}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_BAT_AMBIENT = create("entity.bat.ambient");

    /**
     * Key for {@code minecraft:entity.bat.death}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_BAT_DEATH = create("entity.bat.death");

    /**
     * Key for {@code minecraft:entity.bat.hurt}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_BAT_HURT = create("entity.bat.hurt");

    /**
     * Key for {@code minecraft:entity.bat.loop}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_BAT_LOOP = create("entity.bat.loop");

    /**
     * Key for {@code minecraft:entity.bat.takeoff}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_BAT_TAKEOFF = create("entity.bat.takeoff");

    /**
     * Key for {@code minecraft:entity.bee.death}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_BEE_DEATH = create("entity.bee.death");

    /**
     * Key for {@code minecraft:entity.bee.hurt}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_BEE_HURT = create("entity.bee.hurt");

    /**
     * Key for {@code minecraft:entity.bee.loop}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_BEE_LOOP = create("entity.bee.loop");

    /**
     * Key for {@code minecraft:entity.bee.loop_aggressive}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_BEE_LOOP_AGGRESSIVE = create("entity.bee.loop_aggressive");

    /**
     * Key for {@code minecraft:entity.bee.pollinate}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_BEE_POLLINATE = create("entity.bee.pollinate");

    /**
     * Key for {@code minecraft:entity.bee.sting}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_BEE_STING = create("entity.bee.sting");

    /**
     * Key for {@code minecraft:entity.blaze.ambient}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_BLAZE_AMBIENT = create("entity.blaze.ambient");

    /**
     * Key for {@code minecraft:entity.blaze.burn}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_BLAZE_BURN = create("entity.blaze.burn");

    /**
     * Key for {@code minecraft:entity.blaze.death}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_BLAZE_DEATH = create("entity.blaze.death");

    /**
     * Key for {@code minecraft:entity.blaze.hurt}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_BLAZE_HURT = create("entity.blaze.hurt");

    /**
     * Key for {@code minecraft:entity.blaze.shoot}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_BLAZE_SHOOT = create("entity.blaze.shoot");

    /**
     * Key for {@code minecraft:entity.boat.paddle_land}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_BOAT_PADDLE_LAND = create("entity.boat.paddle_land");

    /**
     * Key for {@code minecraft:entity.boat.paddle_water}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_BOAT_PADDLE_WATER = create("entity.boat.paddle_water");

    /**
     * Key for {@code minecraft:entity.bogged.ambient}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_BOGGED_AMBIENT = create("entity.bogged.ambient");

    /**
     * Key for {@code minecraft:entity.bogged.death}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_BOGGED_DEATH = create("entity.bogged.death");

    /**
     * Key for {@code minecraft:entity.bogged.hurt}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_BOGGED_HURT = create("entity.bogged.hurt");

    /**
     * Key for {@code minecraft:entity.bogged.shear}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_BOGGED_SHEAR = create("entity.bogged.shear");

    /**
     * Key for {@code minecraft:entity.bogged.step}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_BOGGED_STEP = create("entity.bogged.step");

    /**
     * Key for {@code minecraft:entity.breeze.charge}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_BREEZE_CHARGE = create("entity.breeze.charge");

    /**
     * Key for {@code minecraft:entity.breeze.death}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_BREEZE_DEATH = create("entity.breeze.death");

    /**
     * Key for {@code minecraft:entity.breeze.deflect}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_BREEZE_DEFLECT = create("entity.breeze.deflect");

    /**
     * Key for {@code minecraft:entity.breeze.hurt}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_BREEZE_HURT = create("entity.breeze.hurt");

    /**
     * Key for {@code minecraft:entity.breeze.idle_air}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_BREEZE_IDLE_AIR = create("entity.breeze.idle_air");

    /**
     * Key for {@code minecraft:entity.breeze.idle_ground}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_BREEZE_IDLE_GROUND = create("entity.breeze.idle_ground");

    /**
     * Key for {@code minecraft:entity.breeze.inhale}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_BREEZE_INHALE = create("entity.breeze.inhale");

    /**
     * Key for {@code minecraft:entity.breeze.jump}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_BREEZE_JUMP = create("entity.breeze.jump");

    /**
     * Key for {@code minecraft:entity.breeze.land}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_BREEZE_LAND = create("entity.breeze.land");

    /**
     * Key for {@code minecraft:entity.breeze.shoot}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_BREEZE_SHOOT = create("entity.breeze.shoot");

    /**
     * Key for {@code minecraft:entity.breeze.slide}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_BREEZE_SLIDE = create("entity.breeze.slide");

    /**
     * Key for {@code minecraft:entity.breeze.whirl}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_BREEZE_WHIRL = create("entity.breeze.whirl");

    /**
     * Key for {@code minecraft:entity.breeze.wind_burst}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_BREEZE_WIND_BURST = create("entity.breeze.wind_burst");

    /**
     * Key for {@code minecraft:entity.camel.ambient}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_CAMEL_AMBIENT = create("entity.camel.ambient");

    /**
     * Key for {@code minecraft:entity.camel.dash}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_CAMEL_DASH = create("entity.camel.dash");

    /**
     * Key for {@code minecraft:entity.camel.dash_ready}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_CAMEL_DASH_READY = create("entity.camel.dash_ready");

    /**
     * Key for {@code minecraft:entity.camel.death}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_CAMEL_DEATH = create("entity.camel.death");

    /**
     * Key for {@code minecraft:entity.camel.eat}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_CAMEL_EAT = create("entity.camel.eat");

    /**
     * Key for {@code minecraft:entity.camel.hurt}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_CAMEL_HURT = create("entity.camel.hurt");

    /**
     * Key for {@code minecraft:entity.camel.saddle}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_CAMEL_SADDLE = create("entity.camel.saddle");

    /**
     * Key for {@code minecraft:entity.camel.sit}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_CAMEL_SIT = create("entity.camel.sit");

    /**
     * Key for {@code minecraft:entity.camel.stand}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_CAMEL_STAND = create("entity.camel.stand");

    /**
     * Key for {@code minecraft:entity.camel.step}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_CAMEL_STEP = create("entity.camel.step");

    /**
     * Key for {@code minecraft:entity.camel.step_sand}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_CAMEL_STEP_SAND = create("entity.camel.step_sand");

    /**
     * Key for {@code minecraft:entity.camel_husk.ambient}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_CAMEL_HUSK_AMBIENT = create("entity.camel_husk.ambient");

    /**
     * Key for {@code minecraft:entity.camel_husk.dash}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_CAMEL_HUSK_DASH = create("entity.camel_husk.dash");

    /**
     * Key for {@code minecraft:entity.camel_husk.dash_ready}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_CAMEL_HUSK_DASH_READY = create("entity.camel_husk.dash_ready");

    /**
     * Key for {@code minecraft:entity.camel_husk.death}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_CAMEL_HUSK_DEATH = create("entity.camel_husk.death");

    /**
     * Key for {@code minecraft:entity.camel_husk.eat}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_CAMEL_HUSK_EAT = create("entity.camel_husk.eat");

    /**
     * Key for {@code minecraft:entity.camel_husk.hurt}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_CAMEL_HUSK_HURT = create("entity.camel_husk.hurt");

    /**
     * Key for {@code minecraft:entity.camel_husk.saddle}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_CAMEL_HUSK_SADDLE = create("entity.camel_husk.saddle");

    /**
     * Key for {@code minecraft:entity.camel_husk.sit}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_CAMEL_HUSK_SIT = create("entity.camel_husk.sit");

    /**
     * Key for {@code minecraft:entity.camel_husk.stand}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_CAMEL_HUSK_STAND = create("entity.camel_husk.stand");

    /**
     * Key for {@code minecraft:entity.camel_husk.step}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_CAMEL_HUSK_STEP = create("entity.camel_husk.step");

    /**
     * Key for {@code minecraft:entity.camel_husk.step_sand}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_CAMEL_HUSK_STEP_SAND = create("entity.camel_husk.step_sand");

    /**
     * Key for {@code minecraft:entity.cat.ambient}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_CAT_AMBIENT = create("entity.cat.ambient");

    /**
     * Key for {@code minecraft:entity.cat.beg_for_food}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_CAT_BEG_FOR_FOOD = create("entity.cat.beg_for_food");

    /**
     * Key for {@code minecraft:entity.cat.death}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_CAT_DEATH = create("entity.cat.death");

    /**
     * Key for {@code minecraft:entity.cat.eat}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_CAT_EAT = create("entity.cat.eat");

    /**
     * Key for {@code minecraft:entity.cat.hiss}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_CAT_HISS = create("entity.cat.hiss");

    /**
     * Key for {@code minecraft:entity.cat.hurt}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_CAT_HURT = create("entity.cat.hurt");

    /**
     * Key for {@code minecraft:entity.cat.purr}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_CAT_PURR = create("entity.cat.purr");

    /**
     * Key for {@code minecraft:entity.cat.purreow}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_CAT_PURREOW = create("entity.cat.purreow");

    /**
     * Key for {@code minecraft:entity.cat.stray_ambient}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_CAT_STRAY_AMBIENT = create("entity.cat.stray_ambient");

    /**
     * Key for {@code minecraft:entity.cat_royal.ambient}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_CAT_ROYAL_AMBIENT = create("entity.cat_royal.ambient");

    /**
     * Key for {@code minecraft:entity.cat_royal.beg_for_food}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_CAT_ROYAL_BEG_FOR_FOOD = create("entity.cat_royal.beg_for_food");

    /**
     * Key for {@code minecraft:entity.cat_royal.death}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_CAT_ROYAL_DEATH = create("entity.cat_royal.death");

    /**
     * Key for {@code minecraft:entity.cat_royal.eat}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_CAT_ROYAL_EAT = create("entity.cat_royal.eat");

    /**
     * Key for {@code minecraft:entity.cat_royal.hiss}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_CAT_ROYAL_HISS = create("entity.cat_royal.hiss");

    /**
     * Key for {@code minecraft:entity.cat_royal.hurt}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_CAT_ROYAL_HURT = create("entity.cat_royal.hurt");

    /**
     * Key for {@code minecraft:entity.cat_royal.purr}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_CAT_ROYAL_PURR = create("entity.cat_royal.purr");

    /**
     * Key for {@code minecraft:entity.cat_royal.purreow}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_CAT_ROYAL_PURREOW = create("entity.cat_royal.purreow");

    /**
     * Key for {@code minecraft:entity.cat_royal.stray_ambient}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_CAT_ROYAL_STRAY_AMBIENT = create("entity.cat_royal.stray_ambient");

    /**
     * Key for {@code minecraft:entity.chicken.ambient}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_CHICKEN_AMBIENT = create("entity.chicken.ambient");

    /**
     * Key for {@code minecraft:entity.chicken.death}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_CHICKEN_DEATH = create("entity.chicken.death");

    /**
     * Key for {@code minecraft:entity.chicken.egg}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_CHICKEN_EGG = create("entity.chicken.egg");

    /**
     * Key for {@code minecraft:entity.chicken.hurt}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_CHICKEN_HURT = create("entity.chicken.hurt");

    /**
     * Key for {@code minecraft:entity.chicken.step}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_CHICKEN_STEP = create("entity.chicken.step");

    /**
     * Key for {@code minecraft:entity.chicken_picky.ambient}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_CHICKEN_PICKY_AMBIENT = create("entity.chicken_picky.ambient");

    /**
     * Key for {@code minecraft:entity.chicken_picky.death}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_CHICKEN_PICKY_DEATH = create("entity.chicken_picky.death");

    /**
     * Key for {@code minecraft:entity.chicken_picky.hurt}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_CHICKEN_PICKY_HURT = create("entity.chicken_picky.hurt");

    /**
     * Key for {@code minecraft:entity.chicken_picky.step}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_CHICKEN_PICKY_STEP = create("entity.chicken_picky.step");

    /**
     * Key for {@code minecraft:entity.cod.ambient}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_COD_AMBIENT = create("entity.cod.ambient");

    /**
     * Key for {@code minecraft:entity.cod.death}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_COD_DEATH = create("entity.cod.death");

    /**
     * Key for {@code minecraft:entity.cod.flop}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_COD_FLOP = create("entity.cod.flop");

    /**
     * Key for {@code minecraft:entity.cod.hurt}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_COD_HURT = create("entity.cod.hurt");

    /**
     * Key for {@code minecraft:entity.copper_golem.death}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_COPPER_GOLEM_DEATH = create("entity.copper_golem.death");

    /**
     * Key for {@code minecraft:entity.copper_golem.hurt}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_COPPER_GOLEM_HURT = create("entity.copper_golem.hurt");

    /**
     * Key for {@code minecraft:entity.copper_golem.item_drop}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_COPPER_GOLEM_ITEM_DROP = create("entity.copper_golem.item_drop");

    /**
     * Key for {@code minecraft:entity.copper_golem.item_no_drop}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_COPPER_GOLEM_ITEM_NO_DROP = create("entity.copper_golem.item_no_drop");

    /**
     * Key for {@code minecraft:entity.copper_golem.no_item_get}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_COPPER_GOLEM_NO_ITEM_GET = create("entity.copper_golem.no_item_get");

    /**
     * Key for {@code minecraft:entity.copper_golem.no_item_no_get}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_COPPER_GOLEM_NO_ITEM_NO_GET = create("entity.copper_golem.no_item_no_get");

    /**
     * Key for {@code minecraft:entity.copper_golem.shear}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_COPPER_GOLEM_SHEAR = create("entity.copper_golem.shear");

    /**
     * Key for {@code minecraft:entity.copper_golem.spawn}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_COPPER_GOLEM_SPAWN = create("entity.copper_golem.spawn");

    /**
     * Key for {@code minecraft:entity.copper_golem.spin}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_COPPER_GOLEM_SPIN = create("entity.copper_golem.spin");

    /**
     * Key for {@code minecraft:entity.copper_golem.step}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_COPPER_GOLEM_STEP = create("entity.copper_golem.step");

    /**
     * Key for {@code minecraft:entity.copper_golem_become_statue}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_COPPER_GOLEM_BECOME_STATUE = create("entity.copper_golem_become_statue");

    /**
     * Key for {@code minecraft:entity.copper_golem_oxidized.death}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_COPPER_GOLEM_OXIDIZED_DEATH = create("entity.copper_golem_oxidized.death");

    /**
     * Key for {@code minecraft:entity.copper_golem_oxidized.hurt}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_COPPER_GOLEM_OXIDIZED_HURT = create("entity.copper_golem_oxidized.hurt");

    /**
     * Key for {@code minecraft:entity.copper_golem_oxidized.spin}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_COPPER_GOLEM_OXIDIZED_SPIN = create("entity.copper_golem_oxidized.spin");

    /**
     * Key for {@code minecraft:entity.copper_golem_oxidized.step}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_COPPER_GOLEM_OXIDIZED_STEP = create("entity.copper_golem_oxidized.step");

    /**
     * Key for {@code minecraft:entity.copper_golem_weathered.death}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_COPPER_GOLEM_WEATHERED_DEATH = create("entity.copper_golem_weathered.death");

    /**
     * Key for {@code minecraft:entity.copper_golem_weathered.hurt}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_COPPER_GOLEM_WEATHERED_HURT = create("entity.copper_golem_weathered.hurt");

    /**
     * Key for {@code minecraft:entity.copper_golem_weathered.spin}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_COPPER_GOLEM_WEATHERED_SPIN = create("entity.copper_golem_weathered.spin");

    /**
     * Key for {@code minecraft:entity.copper_golem_weathered.step}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_COPPER_GOLEM_WEATHERED_STEP = create("entity.copper_golem_weathered.step");

    /**
     * Key for {@code minecraft:entity.cow.ambient}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_COW_AMBIENT = create("entity.cow.ambient");

    /**
     * Key for {@code minecraft:entity.cow.death}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_COW_DEATH = create("entity.cow.death");

    /**
     * Key for {@code minecraft:entity.cow.hurt}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_COW_HURT = create("entity.cow.hurt");

    /**
     * Key for {@code minecraft:entity.cow.milk}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_COW_MILK = create("entity.cow.milk");

    /**
     * Key for {@code minecraft:entity.cow.step}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_COW_STEP = create("entity.cow.step");

    /**
     * Key for {@code minecraft:entity.cow_moody.ambient}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_COW_MOODY_AMBIENT = create("entity.cow_moody.ambient");

    /**
     * Key for {@code minecraft:entity.cow_moody.death}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_COW_MOODY_DEATH = create("entity.cow_moody.death");

    /**
     * Key for {@code minecraft:entity.cow_moody.hurt}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_COW_MOODY_HURT = create("entity.cow_moody.hurt");

    /**
     * Key for {@code minecraft:entity.cow_moody.step}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_COW_MOODY_STEP = create("entity.cow_moody.step");

    /**
     * Key for {@code minecraft:entity.creaking.activate}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_CREAKING_ACTIVATE = create("entity.creaking.activate");

    /**
     * Key for {@code minecraft:entity.creaking.ambient}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_CREAKING_AMBIENT = create("entity.creaking.ambient");

    /**
     * Key for {@code minecraft:entity.creaking.attack}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_CREAKING_ATTACK = create("entity.creaking.attack");

    /**
     * Key for {@code minecraft:entity.creaking.deactivate}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_CREAKING_DEACTIVATE = create("entity.creaking.deactivate");

    /**
     * Key for {@code minecraft:entity.creaking.death}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_CREAKING_DEATH = create("entity.creaking.death");

    /**
     * Key for {@code minecraft:entity.creaking.freeze}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_CREAKING_FREEZE = create("entity.creaking.freeze");

    /**
     * Key for {@code minecraft:entity.creaking.spawn}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_CREAKING_SPAWN = create("entity.creaking.spawn");

    /**
     * Key for {@code minecraft:entity.creaking.step}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_CREAKING_STEP = create("entity.creaking.step");

    /**
     * Key for {@code minecraft:entity.creaking.sway}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_CREAKING_SWAY = create("entity.creaking.sway");

    /**
     * Key for {@code minecraft:entity.creaking.twitch}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_CREAKING_TWITCH = create("entity.creaking.twitch");

    /**
     * Key for {@code minecraft:entity.creaking.unfreeze}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_CREAKING_UNFREEZE = create("entity.creaking.unfreeze");

    /**
     * Key for {@code minecraft:entity.creeper.death}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_CREEPER_DEATH = create("entity.creeper.death");

    /**
     * Key for {@code minecraft:entity.creeper.hurt}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_CREEPER_HURT = create("entity.creeper.hurt");

    /**
     * Key for {@code minecraft:entity.creeper.primed}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_CREEPER_PRIMED = create("entity.creeper.primed");

    /**
     * Key for {@code minecraft:entity.cushion.break}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_CUSHION_BREAK = create("entity.cushion.break");

    /**
     * Key for {@code minecraft:entity.cushion.get_up}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_CUSHION_GET_UP = create("entity.cushion.get_up");

    /**
     * Key for {@code minecraft:entity.cushion.place}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_CUSHION_PLACE = create("entity.cushion.place");

    /**
     * Key for {@code minecraft:entity.cushion.sit}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_CUSHION_SIT = create("entity.cushion.sit");

    /**
     * Key for {@code minecraft:entity.dolphin.ambient}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_DOLPHIN_AMBIENT = create("entity.dolphin.ambient");

    /**
     * Key for {@code minecraft:entity.dolphin.ambient_water}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_DOLPHIN_AMBIENT_WATER = create("entity.dolphin.ambient_water");

    /**
     * Key for {@code minecraft:entity.dolphin.attack}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_DOLPHIN_ATTACK = create("entity.dolphin.attack");

    /**
     * Key for {@code minecraft:entity.dolphin.death}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_DOLPHIN_DEATH = create("entity.dolphin.death");

    /**
     * Key for {@code minecraft:entity.dolphin.eat}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_DOLPHIN_EAT = create("entity.dolphin.eat");

    /**
     * Key for {@code minecraft:entity.dolphin.hurt}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_DOLPHIN_HURT = create("entity.dolphin.hurt");

    /**
     * Key for {@code minecraft:entity.dolphin.jump}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_DOLPHIN_JUMP = create("entity.dolphin.jump");

    /**
     * Key for {@code minecraft:entity.dolphin.play}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_DOLPHIN_PLAY = create("entity.dolphin.play");

    /**
     * Key for {@code minecraft:entity.dolphin.splash}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_DOLPHIN_SPLASH = create("entity.dolphin.splash");

    /**
     * Key for {@code minecraft:entity.dolphin.swim}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_DOLPHIN_SWIM = create("entity.dolphin.swim");

    /**
     * Key for {@code minecraft:entity.donkey.ambient}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_DONKEY_AMBIENT = create("entity.donkey.ambient");

    /**
     * Key for {@code minecraft:entity.donkey.angry}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_DONKEY_ANGRY = create("entity.donkey.angry");

    /**
     * Key for {@code minecraft:entity.donkey.chest}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_DONKEY_CHEST = create("entity.donkey.chest");

    /**
     * Key for {@code minecraft:entity.donkey.death}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_DONKEY_DEATH = create("entity.donkey.death");

    /**
     * Key for {@code minecraft:entity.donkey.eat}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_DONKEY_EAT = create("entity.donkey.eat");

    /**
     * Key for {@code minecraft:entity.donkey.hurt}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_DONKEY_HURT = create("entity.donkey.hurt");

    /**
     * Key for {@code minecraft:entity.donkey.jump}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_DONKEY_JUMP = create("entity.donkey.jump");

    /**
     * Key for {@code minecraft:entity.dragon_fireball.explode}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_DRAGON_FIREBALL_EXPLODE = create("entity.dragon_fireball.explode");

    /**
     * Key for {@code minecraft:entity.drowned.ambient}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_DROWNED_AMBIENT = create("entity.drowned.ambient");

    /**
     * Key for {@code minecraft:entity.drowned.ambient_water}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_DROWNED_AMBIENT_WATER = create("entity.drowned.ambient_water");

    /**
     * Key for {@code minecraft:entity.drowned.converted_to_zombie}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_DROWNED_CONVERTED_TO_ZOMBIE = create("entity.drowned.converted_to_zombie");

    /**
     * Key for {@code minecraft:entity.drowned.death}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_DROWNED_DEATH = create("entity.drowned.death");

    /**
     * Key for {@code minecraft:entity.drowned.death_water}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_DROWNED_DEATH_WATER = create("entity.drowned.death_water");

    /**
     * Key for {@code minecraft:entity.drowned.hurt}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_DROWNED_HURT = create("entity.drowned.hurt");

    /**
     * Key for {@code minecraft:entity.drowned.hurt_water}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_DROWNED_HURT_WATER = create("entity.drowned.hurt_water");

    /**
     * Key for {@code minecraft:entity.drowned.shoot}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_DROWNED_SHOOT = create("entity.drowned.shoot");

    /**
     * Key for {@code minecraft:entity.drowned.step}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_DROWNED_STEP = create("entity.drowned.step");

    /**
     * Key for {@code minecraft:entity.drowned.swim}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_DROWNED_SWIM = create("entity.drowned.swim");

    /**
     * Key for {@code minecraft:entity.egg.throw}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_EGG_THROW = create("entity.egg.throw");

    /**
     * Key for {@code minecraft:entity.elder_guardian.ambient}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ELDER_GUARDIAN_AMBIENT = create("entity.elder_guardian.ambient");

    /**
     * Key for {@code minecraft:entity.elder_guardian.ambient_land}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ELDER_GUARDIAN_AMBIENT_LAND = create("entity.elder_guardian.ambient_land");

    /**
     * Key for {@code minecraft:entity.elder_guardian.curse}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ELDER_GUARDIAN_CURSE = create("entity.elder_guardian.curse");

    /**
     * Key for {@code minecraft:entity.elder_guardian.death}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ELDER_GUARDIAN_DEATH = create("entity.elder_guardian.death");

    /**
     * Key for {@code minecraft:entity.elder_guardian.death_land}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ELDER_GUARDIAN_DEATH_LAND = create("entity.elder_guardian.death_land");

    /**
     * Key for {@code minecraft:entity.elder_guardian.flop}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ELDER_GUARDIAN_FLOP = create("entity.elder_guardian.flop");

    /**
     * Key for {@code minecraft:entity.elder_guardian.hurt}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ELDER_GUARDIAN_HURT = create("entity.elder_guardian.hurt");

    /**
     * Key for {@code minecraft:entity.elder_guardian.hurt_land}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ELDER_GUARDIAN_HURT_LAND = create("entity.elder_guardian.hurt_land");

    /**
     * Key for {@code minecraft:entity.ender_dragon.ambient}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ENDER_DRAGON_AMBIENT = create("entity.ender_dragon.ambient");

    /**
     * Key for {@code minecraft:entity.ender_dragon.death}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ENDER_DRAGON_DEATH = create("entity.ender_dragon.death");

    /**
     * Key for {@code minecraft:entity.ender_dragon.flap}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ENDER_DRAGON_FLAP = create("entity.ender_dragon.flap");

    /**
     * Key for {@code minecraft:entity.ender_dragon.growl}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ENDER_DRAGON_GROWL = create("entity.ender_dragon.growl");

    /**
     * Key for {@code minecraft:entity.ender_dragon.hurt}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ENDER_DRAGON_HURT = create("entity.ender_dragon.hurt");

    /**
     * Key for {@code minecraft:entity.ender_dragon.shoot}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ENDER_DRAGON_SHOOT = create("entity.ender_dragon.shoot");

    /**
     * Key for {@code minecraft:entity.ender_eye.death}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ENDER_EYE_DEATH = create("entity.ender_eye.death");

    /**
     * Key for {@code minecraft:entity.ender_eye.launch}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ENDER_EYE_LAUNCH = create("entity.ender_eye.launch");

    /**
     * Key for {@code minecraft:entity.ender_pearl.throw}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ENDER_PEARL_THROW = create("entity.ender_pearl.throw");

    /**
     * Key for {@code minecraft:entity.enderman.ambient}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ENDERMAN_AMBIENT = create("entity.enderman.ambient");

    /**
     * Key for {@code minecraft:entity.enderman.death}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ENDERMAN_DEATH = create("entity.enderman.death");

    /**
     * Key for {@code minecraft:entity.enderman.hurt}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ENDERMAN_HURT = create("entity.enderman.hurt");

    /**
     * Key for {@code minecraft:entity.enderman.scream}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ENDERMAN_SCREAM = create("entity.enderman.scream");

    /**
     * Key for {@code minecraft:entity.enderman.stare}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ENDERMAN_STARE = create("entity.enderman.stare");

    /**
     * Key for {@code minecraft:entity.enderman.teleport}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ENDERMAN_TELEPORT = create("entity.enderman.teleport");

    /**
     * Key for {@code minecraft:entity.endermite.ambient}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ENDERMITE_AMBIENT = create("entity.endermite.ambient");

    /**
     * Key for {@code minecraft:entity.endermite.death}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ENDERMITE_DEATH = create("entity.endermite.death");

    /**
     * Key for {@code minecraft:entity.endermite.hurt}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ENDERMITE_HURT = create("entity.endermite.hurt");

    /**
     * Key for {@code minecraft:entity.endermite.step}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ENDERMITE_STEP = create("entity.endermite.step");

    /**
     * Key for {@code minecraft:entity.evoker.ambient}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_EVOKER_AMBIENT = create("entity.evoker.ambient");

    /**
     * Key for {@code minecraft:entity.evoker.cast_spell}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_EVOKER_CAST_SPELL = create("entity.evoker.cast_spell");

    /**
     * Key for {@code minecraft:entity.evoker.celebrate}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_EVOKER_CELEBRATE = create("entity.evoker.celebrate");

    /**
     * Key for {@code minecraft:entity.evoker.death}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_EVOKER_DEATH = create("entity.evoker.death");

    /**
     * Key for {@code minecraft:entity.evoker.hurt}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_EVOKER_HURT = create("entity.evoker.hurt");

    /**
     * Key for {@code minecraft:entity.evoker.prepare_attack}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_EVOKER_PREPARE_ATTACK = create("entity.evoker.prepare_attack");

    /**
     * Key for {@code minecraft:entity.evoker.prepare_summon}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_EVOKER_PREPARE_SUMMON = create("entity.evoker.prepare_summon");

    /**
     * Key for {@code minecraft:entity.evoker.prepare_wololo}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_EVOKER_PREPARE_WOLOLO = create("entity.evoker.prepare_wololo");

    /**
     * Key for {@code minecraft:entity.evoker_fangs.attack}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_EVOKER_FANGS_ATTACK = create("entity.evoker_fangs.attack");

    /**
     * Key for {@code minecraft:entity.experience_bottle.throw}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_EXPERIENCE_BOTTLE_THROW = create("entity.experience_bottle.throw");

    /**
     * Key for {@code minecraft:entity.experience_orb.pickup}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_EXPERIENCE_ORB_PICKUP = create("entity.experience_orb.pickup");

    /**
     * Key for {@code minecraft:entity.firework_rocket.blast}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_FIREWORK_ROCKET_BLAST = create("entity.firework_rocket.blast");

    /**
     * Key for {@code minecraft:entity.firework_rocket.blast_far}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_FIREWORK_ROCKET_BLAST_FAR = create("entity.firework_rocket.blast_far");

    /**
     * Key for {@code minecraft:entity.firework_rocket.large_blast}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_FIREWORK_ROCKET_LARGE_BLAST = create("entity.firework_rocket.large_blast");

    /**
     * Key for {@code minecraft:entity.firework_rocket.large_blast_far}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_FIREWORK_ROCKET_LARGE_BLAST_FAR = create("entity.firework_rocket.large_blast_far");

    /**
     * Key for {@code minecraft:entity.firework_rocket.launch}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_FIREWORK_ROCKET_LAUNCH = create("entity.firework_rocket.launch");

    /**
     * Key for {@code minecraft:entity.firework_rocket.shoot}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_FIREWORK_ROCKET_SHOOT = create("entity.firework_rocket.shoot");

    /**
     * Key for {@code minecraft:entity.firework_rocket.twinkle}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_FIREWORK_ROCKET_TWINKLE = create("entity.firework_rocket.twinkle");

    /**
     * Key for {@code minecraft:entity.firework_rocket.twinkle_far}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_FIREWORK_ROCKET_TWINKLE_FAR = create("entity.firework_rocket.twinkle_far");

    /**
     * Key for {@code minecraft:entity.fish.swim}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_FISH_SWIM = create("entity.fish.swim");

    /**
     * Key for {@code minecraft:entity.fishing_bobber.retrieve}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_FISHING_BOBBER_RETRIEVE = create("entity.fishing_bobber.retrieve");

    /**
     * Key for {@code minecraft:entity.fishing_bobber.splash}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_FISHING_BOBBER_SPLASH = create("entity.fishing_bobber.splash");

    /**
     * Key for {@code minecraft:entity.fishing_bobber.throw}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_FISHING_BOBBER_THROW = create("entity.fishing_bobber.throw");

    /**
     * Key for {@code minecraft:entity.fox.aggro}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_FOX_AGGRO = create("entity.fox.aggro");

    /**
     * Key for {@code minecraft:entity.fox.ambient}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_FOX_AMBIENT = create("entity.fox.ambient");

    /**
     * Key for {@code minecraft:entity.fox.bite}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_FOX_BITE = create("entity.fox.bite");

    /**
     * Key for {@code minecraft:entity.fox.death}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_FOX_DEATH = create("entity.fox.death");

    /**
     * Key for {@code minecraft:entity.fox.eat}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_FOX_EAT = create("entity.fox.eat");

    /**
     * Key for {@code minecraft:entity.fox.hurt}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_FOX_HURT = create("entity.fox.hurt");

    /**
     * Key for {@code minecraft:entity.fox.screech}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_FOX_SCREECH = create("entity.fox.screech");

    /**
     * Key for {@code minecraft:entity.fox.sleep}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_FOX_SLEEP = create("entity.fox.sleep");

    /**
     * Key for {@code minecraft:entity.fox.sniff}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_FOX_SNIFF = create("entity.fox.sniff");

    /**
     * Key for {@code minecraft:entity.fox.spit}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_FOX_SPIT = create("entity.fox.spit");

    /**
     * Key for {@code minecraft:entity.fox.teleport}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_FOX_TELEPORT = create("entity.fox.teleport");

    /**
     * Key for {@code minecraft:entity.frog.ambient}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_FROG_AMBIENT = create("entity.frog.ambient");

    /**
     * Key for {@code minecraft:entity.frog.death}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_FROG_DEATH = create("entity.frog.death");

    /**
     * Key for {@code minecraft:entity.frog.eat}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_FROG_EAT = create("entity.frog.eat");

    /**
     * Key for {@code minecraft:entity.frog.hurt}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_FROG_HURT = create("entity.frog.hurt");

    /**
     * Key for {@code minecraft:entity.frog.lay_spawn}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_FROG_LAY_SPAWN = create("entity.frog.lay_spawn");

    /**
     * Key for {@code minecraft:entity.frog.long_jump}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_FROG_LONG_JUMP = create("entity.frog.long_jump");

    /**
     * Key for {@code minecraft:entity.frog.step}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_FROG_STEP = create("entity.frog.step");

    /**
     * Key for {@code minecraft:entity.frog.tongue}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_FROG_TONGUE = create("entity.frog.tongue");

    /**
     * Key for {@code minecraft:entity.frostbite.ambient}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_FROSTBITE_AMBIENT = create("entity.frostbite.ambient");

    /**
     * Key for {@code minecraft:entity.frostbite.converted_to_zombie}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_FROSTBITE_CONVERTED_TO_ZOMBIE = create("entity.frostbite.converted_to_zombie");

    /**
     * Key for {@code minecraft:entity.frostbite.death}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_FROSTBITE_DEATH = create("entity.frostbite.death");

    /**
     * Key for {@code minecraft:entity.frostbite.hurt}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_FROSTBITE_HURT = create("entity.frostbite.hurt");

    /**
     * Key for {@code minecraft:entity.frostbite.step}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_FROSTBITE_STEP = create("entity.frostbite.step");

    /**
     * Key for {@code minecraft:entity.frostbite.throw}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_FROSTBITE_THROW = create("entity.frostbite.throw");

    /**
     * Key for {@code minecraft:entity.generic.big_fall}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_GENERIC_BIG_FALL = create("entity.generic.big_fall");

    /**
     * Key for {@code minecraft:entity.generic.burn}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_GENERIC_BURN = create("entity.generic.burn");

    /**
     * Key for {@code minecraft:entity.generic.death}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_GENERIC_DEATH = create("entity.generic.death");

    /**
     * Key for {@code minecraft:entity.generic.drink}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_GENERIC_DRINK = create("entity.generic.drink");

    /**
     * Key for {@code minecraft:entity.generic.eat}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_GENERIC_EAT = create("entity.generic.eat");

    /**
     * Key for {@code minecraft:entity.generic.explode}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_GENERIC_EXPLODE = create("entity.generic.explode");

    /**
     * Key for {@code minecraft:entity.generic.extinguish_fire}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_GENERIC_EXTINGUISH_FIRE = create("entity.generic.extinguish_fire");

    /**
     * Key for {@code minecraft:entity.generic.hurt}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_GENERIC_HURT = create("entity.generic.hurt");

    /**
     * Key for {@code minecraft:entity.generic.small_fall}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_GENERIC_SMALL_FALL = create("entity.generic.small_fall");

    /**
     * Key for {@code minecraft:entity.generic.splash}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_GENERIC_SPLASH = create("entity.generic.splash");

    /**
     * Key for {@code minecraft:entity.generic.swim}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_GENERIC_SWIM = create("entity.generic.swim");

    /**
     * Key for {@code minecraft:entity.ghast.ambient}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_GHAST_AMBIENT = create("entity.ghast.ambient");

    /**
     * Key for {@code minecraft:entity.ghast.death}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_GHAST_DEATH = create("entity.ghast.death");

    /**
     * Key for {@code minecraft:entity.ghast.hurt}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_GHAST_HURT = create("entity.ghast.hurt");

    /**
     * Key for {@code minecraft:entity.ghast.scream}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_GHAST_SCREAM = create("entity.ghast.scream");

    /**
     * Key for {@code minecraft:entity.ghast.shoot}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_GHAST_SHOOT = create("entity.ghast.shoot");

    /**
     * Key for {@code minecraft:entity.ghast.warn}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_GHAST_WARN = create("entity.ghast.warn");

    /**
     * Key for {@code minecraft:entity.ghastling.ambient}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_GHASTLING_AMBIENT = create("entity.ghastling.ambient");

    /**
     * Key for {@code minecraft:entity.ghastling.death}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_GHASTLING_DEATH = create("entity.ghastling.death");

    /**
     * Key for {@code minecraft:entity.ghastling.hurt}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_GHASTLING_HURT = create("entity.ghastling.hurt");

    /**
     * Key for {@code minecraft:entity.ghastling.spawn}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_GHASTLING_SPAWN = create("entity.ghastling.spawn");

    /**
     * Key for {@code minecraft:entity.glow_item_frame.add_item}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_GLOW_ITEM_FRAME_ADD_ITEM = create("entity.glow_item_frame.add_item");

    /**
     * Key for {@code minecraft:entity.glow_item_frame.break}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_GLOW_ITEM_FRAME_BREAK = create("entity.glow_item_frame.break");

    /**
     * Key for {@code minecraft:entity.glow_item_frame.place}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_GLOW_ITEM_FRAME_PLACE = create("entity.glow_item_frame.place");

    /**
     * Key for {@code minecraft:entity.glow_item_frame.remove_item}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_GLOW_ITEM_FRAME_REMOVE_ITEM = create("entity.glow_item_frame.remove_item");

    /**
     * Key for {@code minecraft:entity.glow_item_frame.rotate_item}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_GLOW_ITEM_FRAME_ROTATE_ITEM = create("entity.glow_item_frame.rotate_item");

    /**
     * Key for {@code minecraft:entity.glow_squid.ambient}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_GLOW_SQUID_AMBIENT = create("entity.glow_squid.ambient");

    /**
     * Key for {@code minecraft:entity.glow_squid.death}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_GLOW_SQUID_DEATH = create("entity.glow_squid.death");

    /**
     * Key for {@code minecraft:entity.glow_squid.hurt}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_GLOW_SQUID_HURT = create("entity.glow_squid.hurt");

    /**
     * Key for {@code minecraft:entity.glow_squid.squirt}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_GLOW_SQUID_SQUIRT = create("entity.glow_squid.squirt");

    /**
     * Key for {@code minecraft:entity.goat.ambient}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_GOAT_AMBIENT = create("entity.goat.ambient");

    /**
     * Key for {@code minecraft:entity.goat.death}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_GOAT_DEATH = create("entity.goat.death");

    /**
     * Key for {@code minecraft:entity.goat.eat}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_GOAT_EAT = create("entity.goat.eat");

    /**
     * Key for {@code minecraft:entity.goat.horn_break}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_GOAT_HORN_BREAK = create("entity.goat.horn_break");

    /**
     * Key for {@code minecraft:entity.goat.hurt}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_GOAT_HURT = create("entity.goat.hurt");

    /**
     * Key for {@code minecraft:entity.goat.long_jump}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_GOAT_LONG_JUMP = create("entity.goat.long_jump");

    /**
     * Key for {@code minecraft:entity.goat.milk}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_GOAT_MILK = create("entity.goat.milk");

    /**
     * Key for {@code minecraft:entity.goat.prepare_ram}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_GOAT_PREPARE_RAM = create("entity.goat.prepare_ram");

    /**
     * Key for {@code minecraft:entity.goat.ram_impact}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_GOAT_RAM_IMPACT = create("entity.goat.ram_impact");

    /**
     * Key for {@code minecraft:entity.goat.screaming.ambient}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_GOAT_SCREAMING_AMBIENT = create("entity.goat.screaming.ambient");

    /**
     * Key for {@code minecraft:entity.goat.screaming.death}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_GOAT_SCREAMING_DEATH = create("entity.goat.screaming.death");

    /**
     * Key for {@code minecraft:entity.goat.screaming.eat}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_GOAT_SCREAMING_EAT = create("entity.goat.screaming.eat");

    /**
     * Key for {@code minecraft:entity.goat.screaming.hurt}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_GOAT_SCREAMING_HURT = create("entity.goat.screaming.hurt");

    /**
     * Key for {@code minecraft:entity.goat.screaming.long_jump}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_GOAT_SCREAMING_LONG_JUMP = create("entity.goat.screaming.long_jump");

    /**
     * Key for {@code minecraft:entity.goat.screaming.milk}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_GOAT_SCREAMING_MILK = create("entity.goat.screaming.milk");

    /**
     * Key for {@code minecraft:entity.goat.screaming.prepare_ram}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_GOAT_SCREAMING_PREPARE_RAM = create("entity.goat.screaming.prepare_ram");

    /**
     * Key for {@code minecraft:entity.goat.screaming.ram_impact}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_GOAT_SCREAMING_RAM_IMPACT = create("entity.goat.screaming.ram_impact");

    /**
     * Key for {@code minecraft:entity.goat.step}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_GOAT_STEP = create("entity.goat.step");

    /**
     * Key for {@code minecraft:entity.guardian.ambient}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_GUARDIAN_AMBIENT = create("entity.guardian.ambient");

    /**
     * Key for {@code minecraft:entity.guardian.ambient_land}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_GUARDIAN_AMBIENT_LAND = create("entity.guardian.ambient_land");

    /**
     * Key for {@code minecraft:entity.guardian.attack}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_GUARDIAN_ATTACK = create("entity.guardian.attack");

    /**
     * Key for {@code minecraft:entity.guardian.death}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_GUARDIAN_DEATH = create("entity.guardian.death");

    /**
     * Key for {@code minecraft:entity.guardian.death_land}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_GUARDIAN_DEATH_LAND = create("entity.guardian.death_land");

    /**
     * Key for {@code minecraft:entity.guardian.flop}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_GUARDIAN_FLOP = create("entity.guardian.flop");

    /**
     * Key for {@code minecraft:entity.guardian.hurt}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_GUARDIAN_HURT = create("entity.guardian.hurt");

    /**
     * Key for {@code minecraft:entity.guardian.hurt_land}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_GUARDIAN_HURT_LAND = create("entity.guardian.hurt_land");

    /**
     * Key for {@code minecraft:entity.happy_ghast.ambient}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_HAPPY_GHAST_AMBIENT = create("entity.happy_ghast.ambient");

    /**
     * Key for {@code minecraft:entity.happy_ghast.death}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_HAPPY_GHAST_DEATH = create("entity.happy_ghast.death");

    /**
     * Key for {@code minecraft:entity.happy_ghast.equip}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_HAPPY_GHAST_EQUIP = create("entity.happy_ghast.equip");

    /**
     * Key for {@code minecraft:entity.happy_ghast.harness_goggles_down}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_HAPPY_GHAST_HARNESS_GOGGLES_DOWN = create("entity.happy_ghast.harness_goggles_down");

    /**
     * Key for {@code minecraft:entity.happy_ghast.harness_goggles_up}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_HAPPY_GHAST_HARNESS_GOGGLES_UP = create("entity.happy_ghast.harness_goggles_up");

    /**
     * Key for {@code minecraft:entity.happy_ghast.hurt}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_HAPPY_GHAST_HURT = create("entity.happy_ghast.hurt");

    /**
     * Key for {@code minecraft:entity.happy_ghast.riding}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_HAPPY_GHAST_RIDING = create("entity.happy_ghast.riding");

    /**
     * Key for {@code minecraft:entity.happy_ghast.unequip}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_HAPPY_GHAST_UNEQUIP = create("entity.happy_ghast.unequip");

    /**
     * Key for {@code minecraft:entity.hoglin.ambient}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_HOGLIN_AMBIENT = create("entity.hoglin.ambient");

    /**
     * Key for {@code minecraft:entity.hoglin.angry}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_HOGLIN_ANGRY = create("entity.hoglin.angry");

    /**
     * Key for {@code minecraft:entity.hoglin.attack}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_HOGLIN_ATTACK = create("entity.hoglin.attack");

    /**
     * Key for {@code minecraft:entity.hoglin.converted_to_zombified}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_HOGLIN_CONVERTED_TO_ZOMBIFIED = create("entity.hoglin.converted_to_zombified");

    /**
     * Key for {@code minecraft:entity.hoglin.death}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_HOGLIN_DEATH = create("entity.hoglin.death");

    /**
     * Key for {@code minecraft:entity.hoglin.hurt}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_HOGLIN_HURT = create("entity.hoglin.hurt");

    /**
     * Key for {@code minecraft:entity.hoglin.retreat}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_HOGLIN_RETREAT = create("entity.hoglin.retreat");

    /**
     * Key for {@code minecraft:entity.hoglin.step}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_HOGLIN_STEP = create("entity.hoglin.step");

    /**
     * Key for {@code minecraft:entity.horse.ambient}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_HORSE_AMBIENT = create("entity.horse.ambient");

    /**
     * Key for {@code minecraft:entity.horse.angry}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_HORSE_ANGRY = create("entity.horse.angry");

    /**
     * Key for {@code minecraft:entity.horse.armor}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_HORSE_ARMOR = create("entity.horse.armor");

    /**
     * Key for {@code minecraft:entity.horse.breathe}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_HORSE_BREATHE = create("entity.horse.breathe");

    /**
     * Key for {@code minecraft:entity.horse.death}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_HORSE_DEATH = create("entity.horse.death");

    /**
     * Key for {@code minecraft:entity.horse.eat}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_HORSE_EAT = create("entity.horse.eat");

    /**
     * Key for {@code minecraft:entity.horse.gallop}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_HORSE_GALLOP = create("entity.horse.gallop");

    /**
     * Key for {@code minecraft:entity.horse.hurt}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_HORSE_HURT = create("entity.horse.hurt");

    /**
     * Key for {@code minecraft:entity.horse.jump}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_HORSE_JUMP = create("entity.horse.jump");

    /**
     * Key for {@code minecraft:entity.horse.land}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_HORSE_LAND = create("entity.horse.land");

    /**
     * Key for {@code minecraft:entity.horse.saddle}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_HORSE_SADDLE = create("entity.horse.saddle");

    /**
     * Key for {@code minecraft:entity.horse.step}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_HORSE_STEP = create("entity.horse.step");

    /**
     * Key for {@code minecraft:entity.horse.step_wood}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_HORSE_STEP_WOOD = create("entity.horse.step_wood");

    /**
     * Key for {@code minecraft:entity.hostile.big_fall}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_HOSTILE_BIG_FALL = create("entity.hostile.big_fall");

    /**
     * Key for {@code minecraft:entity.hostile.death}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_HOSTILE_DEATH = create("entity.hostile.death");

    /**
     * Key for {@code minecraft:entity.hostile.hurt}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_HOSTILE_HURT = create("entity.hostile.hurt");

    /**
     * Key for {@code minecraft:entity.hostile.small_fall}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_HOSTILE_SMALL_FALL = create("entity.hostile.small_fall");

    /**
     * Key for {@code minecraft:entity.hostile.splash}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_HOSTILE_SPLASH = create("entity.hostile.splash");

    /**
     * Key for {@code minecraft:entity.hostile.swim}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_HOSTILE_SWIM = create("entity.hostile.swim");

    /**
     * Key for {@code minecraft:entity.husk.ambient}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_HUSK_AMBIENT = create("entity.husk.ambient");

    /**
     * Key for {@code minecraft:entity.husk.converted_to_zombie}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_HUSK_CONVERTED_TO_ZOMBIE = create("entity.husk.converted_to_zombie");

    /**
     * Key for {@code minecraft:entity.husk.death}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_HUSK_DEATH = create("entity.husk.death");

    /**
     * Key for {@code minecraft:entity.husk.hurt}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_HUSK_HURT = create("entity.husk.hurt");

    /**
     * Key for {@code minecraft:entity.husk.step}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_HUSK_STEP = create("entity.husk.step");

    /**
     * Key for {@code minecraft:entity.ice_ball.break}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ICE_BALL_BREAK = create("entity.ice_ball.break");

    /**
     * Key for {@code minecraft:entity.ice_ball.throw}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ICE_BALL_THROW = create("entity.ice_ball.throw");

    /**
     * Key for {@code minecraft:entity.illusioner.ambient}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ILLUSIONER_AMBIENT = create("entity.illusioner.ambient");

    /**
     * Key for {@code minecraft:entity.illusioner.cast_spell}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ILLUSIONER_CAST_SPELL = create("entity.illusioner.cast_spell");

    /**
     * Key for {@code minecraft:entity.illusioner.death}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ILLUSIONER_DEATH = create("entity.illusioner.death");

    /**
     * Key for {@code minecraft:entity.illusioner.hurt}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ILLUSIONER_HURT = create("entity.illusioner.hurt");

    /**
     * Key for {@code minecraft:entity.illusioner.mirror_move}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ILLUSIONER_MIRROR_MOVE = create("entity.illusioner.mirror_move");

    /**
     * Key for {@code minecraft:entity.illusioner.prepare_blindness}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ILLUSIONER_PREPARE_BLINDNESS = create("entity.illusioner.prepare_blindness");

    /**
     * Key for {@code minecraft:entity.illusioner.prepare_mirror}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ILLUSIONER_PREPARE_MIRROR = create("entity.illusioner.prepare_mirror");

    /**
     * Key for {@code minecraft:entity.iron_golem.attack}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_IRON_GOLEM_ATTACK = create("entity.iron_golem.attack");

    /**
     * Key for {@code minecraft:entity.iron_golem.damage}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_IRON_GOLEM_DAMAGE = create("entity.iron_golem.damage");

    /**
     * Key for {@code minecraft:entity.iron_golem.death}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_IRON_GOLEM_DEATH = create("entity.iron_golem.death");

    /**
     * Key for {@code minecraft:entity.iron_golem.hurt}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_IRON_GOLEM_HURT = create("entity.iron_golem.hurt");

    /**
     * Key for {@code minecraft:entity.iron_golem.repair}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_IRON_GOLEM_REPAIR = create("entity.iron_golem.repair");

    /**
     * Key for {@code minecraft:entity.iron_golem.step}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_IRON_GOLEM_STEP = create("entity.iron_golem.step");

    /**
     * Key for {@code minecraft:entity.item.break}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ITEM_BREAK = create("entity.item.break");

    /**
     * Key for {@code minecraft:entity.item.pickup}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ITEM_PICKUP = create("entity.item.pickup");

    /**
     * Key for {@code minecraft:entity.item_frame.add_item}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ITEM_FRAME_ADD_ITEM = create("entity.item_frame.add_item");

    /**
     * Key for {@code minecraft:entity.item_frame.break}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ITEM_FRAME_BREAK = create("entity.item_frame.break");

    /**
     * Key for {@code minecraft:entity.item_frame.place}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ITEM_FRAME_PLACE = create("entity.item_frame.place");

    /**
     * Key for {@code minecraft:entity.item_frame.remove_item}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ITEM_FRAME_REMOVE_ITEM = create("entity.item_frame.remove_item");

    /**
     * Key for {@code minecraft:entity.item_frame.rotate_item}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ITEM_FRAME_ROTATE_ITEM = create("entity.item_frame.rotate_item");

    /**
     * Key for {@code minecraft:entity.lightning_bolt.impact}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_LIGHTNING_BOLT_IMPACT = create("entity.lightning_bolt.impact");

    /**
     * Key for {@code minecraft:entity.lightning_bolt.thunder}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_LIGHTNING_BOLT_THUNDER = create("entity.lightning_bolt.thunder");

    /**
     * Key for {@code minecraft:entity.lingering_potion.throw}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_LINGERING_POTION_THROW = create("entity.lingering_potion.throw");

    /**
     * Key for {@code minecraft:entity.llama.ambient}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_LLAMA_AMBIENT = create("entity.llama.ambient");

    /**
     * Key for {@code minecraft:entity.llama.angry}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_LLAMA_ANGRY = create("entity.llama.angry");

    /**
     * Key for {@code minecraft:entity.llama.chest}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_LLAMA_CHEST = create("entity.llama.chest");

    /**
     * Key for {@code minecraft:entity.llama.death}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_LLAMA_DEATH = create("entity.llama.death");

    /**
     * Key for {@code minecraft:entity.llama.eat}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_LLAMA_EAT = create("entity.llama.eat");

    /**
     * Key for {@code minecraft:entity.llama.hurt}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_LLAMA_HURT = create("entity.llama.hurt");

    /**
     * Key for {@code minecraft:entity.llama.spit}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_LLAMA_SPIT = create("entity.llama.spit");

    /**
     * Key for {@code minecraft:entity.llama.step}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_LLAMA_STEP = create("entity.llama.step");

    /**
     * Key for {@code minecraft:entity.llama.swag}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_LLAMA_SWAG = create("entity.llama.swag");

    /**
     * Key for {@code minecraft:entity.magma_cube.death}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_MAGMA_CUBE_DEATH = create("entity.magma_cube.death");

    /**
     * Key for {@code minecraft:entity.magma_cube.death_small}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_MAGMA_CUBE_DEATH_SMALL = create("entity.magma_cube.death_small");

    /**
     * Key for {@code minecraft:entity.magma_cube.hurt}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_MAGMA_CUBE_HURT = create("entity.magma_cube.hurt");

    /**
     * Key for {@code minecraft:entity.magma_cube.hurt_small}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_MAGMA_CUBE_HURT_SMALL = create("entity.magma_cube.hurt_small");

    /**
     * Key for {@code minecraft:entity.magma_cube.jump}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_MAGMA_CUBE_JUMP = create("entity.magma_cube.jump");

    /**
     * Key for {@code minecraft:entity.magma_cube.squish}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_MAGMA_CUBE_SQUISH = create("entity.magma_cube.squish");

    /**
     * Key for {@code minecraft:entity.magma_cube.squish_small}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_MAGMA_CUBE_SQUISH_SMALL = create("entity.magma_cube.squish_small");

    /**
     * Key for {@code minecraft:entity.minecart.inside}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_MINECART_INSIDE = create("entity.minecart.inside");

    /**
     * Key for {@code minecraft:entity.minecart.inside.underwater}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_MINECART_INSIDE_UNDERWATER = create("entity.minecart.inside.underwater");

    /**
     * Key for {@code minecraft:entity.minecart.riding}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_MINECART_RIDING = create("entity.minecart.riding");

    /**
     * Key for {@code minecraft:entity.mooshroom.convert}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_MOOSHROOM_CONVERT = create("entity.mooshroom.convert");

    /**
     * Key for {@code minecraft:entity.mooshroom.eat}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_MOOSHROOM_EAT = create("entity.mooshroom.eat");

    /**
     * Key for {@code minecraft:entity.mooshroom.milk}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_MOOSHROOM_MILK = create("entity.mooshroom.milk");

    /**
     * Key for {@code minecraft:entity.mooshroom.shear}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_MOOSHROOM_SHEAR = create("entity.mooshroom.shear");

    /**
     * Key for {@code minecraft:entity.mooshroom.suspicious_milk}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_MOOSHROOM_SUSPICIOUS_MILK = create("entity.mooshroom.suspicious_milk");

    /**
     * Key for {@code minecraft:entity.mule.ambient}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_MULE_AMBIENT = create("entity.mule.ambient");

    /**
     * Key for {@code minecraft:entity.mule.angry}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_MULE_ANGRY = create("entity.mule.angry");

    /**
     * Key for {@code minecraft:entity.mule.chest}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_MULE_CHEST = create("entity.mule.chest");

    /**
     * Key for {@code minecraft:entity.mule.death}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_MULE_DEATH = create("entity.mule.death");

    /**
     * Key for {@code minecraft:entity.mule.eat}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_MULE_EAT = create("entity.mule.eat");

    /**
     * Key for {@code minecraft:entity.mule.hurt}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_MULE_HURT = create("entity.mule.hurt");

    /**
     * Key for {@code minecraft:entity.mule.jump}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_MULE_JUMP = create("entity.mule.jump");

    /**
     * Key for {@code minecraft:entity.nautilus.ambient}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_NAUTILUS_AMBIENT = create("entity.nautilus.ambient");

    /**
     * Key for {@code minecraft:entity.nautilus.ambient_land}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_NAUTILUS_AMBIENT_LAND = create("entity.nautilus.ambient_land");

    /**
     * Key for {@code minecraft:entity.nautilus.dash}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_NAUTILUS_DASH = create("entity.nautilus.dash");

    /**
     * Key for {@code minecraft:entity.nautilus.dash_land}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_NAUTILUS_DASH_LAND = create("entity.nautilus.dash_land");

    /**
     * Key for {@code minecraft:entity.nautilus.dash_ready}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_NAUTILUS_DASH_READY = create("entity.nautilus.dash_ready");

    /**
     * Key for {@code minecraft:entity.nautilus.dash_ready_land}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_NAUTILUS_DASH_READY_LAND = create("entity.nautilus.dash_ready_land");

    /**
     * Key for {@code minecraft:entity.nautilus.death}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_NAUTILUS_DEATH = create("entity.nautilus.death");

    /**
     * Key for {@code minecraft:entity.nautilus.death_land}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_NAUTILUS_DEATH_LAND = create("entity.nautilus.death_land");

    /**
     * Key for {@code minecraft:entity.nautilus.eat}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_NAUTILUS_EAT = create("entity.nautilus.eat");

    /**
     * Key for {@code minecraft:entity.nautilus.hurt}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_NAUTILUS_HURT = create("entity.nautilus.hurt");

    /**
     * Key for {@code minecraft:entity.nautilus.hurt_land}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_NAUTILUS_HURT_LAND = create("entity.nautilus.hurt_land");

    /**
     * Key for {@code minecraft:entity.nautilus.riding}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_NAUTILUS_RIDING = create("entity.nautilus.riding");

    /**
     * Key for {@code minecraft:entity.nautilus.swim}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_NAUTILUS_SWIM = create("entity.nautilus.swim");

    /**
     * Key for {@code minecraft:entity.ocelot.ambient}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_OCELOT_AMBIENT = create("entity.ocelot.ambient");

    /**
     * Key for {@code minecraft:entity.ocelot.death}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_OCELOT_DEATH = create("entity.ocelot.death");

    /**
     * Key for {@code minecraft:entity.ocelot.hurt}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_OCELOT_HURT = create("entity.ocelot.hurt");

    /**
     * Key for {@code minecraft:entity.painting.break}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PAINTING_BREAK = create("entity.painting.break");

    /**
     * Key for {@code minecraft:entity.painting.place}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PAINTING_PLACE = create("entity.painting.place");

    /**
     * Key for {@code minecraft:entity.panda.aggressive_ambient}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PANDA_AGGRESSIVE_AMBIENT = create("entity.panda.aggressive_ambient");

    /**
     * Key for {@code minecraft:entity.panda.ambient}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PANDA_AMBIENT = create("entity.panda.ambient");

    /**
     * Key for {@code minecraft:entity.panda.bite}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PANDA_BITE = create("entity.panda.bite");

    /**
     * Key for {@code minecraft:entity.panda.cant_breed}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PANDA_CANT_BREED = create("entity.panda.cant_breed");

    /**
     * Key for {@code minecraft:entity.panda.death}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PANDA_DEATH = create("entity.panda.death");

    /**
     * Key for {@code minecraft:entity.panda.eat}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PANDA_EAT = create("entity.panda.eat");

    /**
     * Key for {@code minecraft:entity.panda.hurt}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PANDA_HURT = create("entity.panda.hurt");

    /**
     * Key for {@code minecraft:entity.panda.pre_sneeze}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PANDA_PRE_SNEEZE = create("entity.panda.pre_sneeze");

    /**
     * Key for {@code minecraft:entity.panda.sneeze}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PANDA_SNEEZE = create("entity.panda.sneeze");

    /**
     * Key for {@code minecraft:entity.panda.step}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PANDA_STEP = create("entity.panda.step");

    /**
     * Key for {@code minecraft:entity.panda.worried_ambient}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PANDA_WORRIED_AMBIENT = create("entity.panda.worried_ambient");

    /**
     * Key for {@code minecraft:entity.parched.ambient}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PARCHED_AMBIENT = create("entity.parched.ambient");

    /**
     * Key for {@code minecraft:entity.parched.death}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PARCHED_DEATH = create("entity.parched.death");

    /**
     * Key for {@code minecraft:entity.parched.hurt}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PARCHED_HURT = create("entity.parched.hurt");

    /**
     * Key for {@code minecraft:entity.parched.step}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PARCHED_STEP = create("entity.parched.step");

    /**
     * Key for {@code minecraft:entity.parrot.ambient}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PARROT_AMBIENT = create("entity.parrot.ambient");

    /**
     * Key for {@code minecraft:entity.parrot.death}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PARROT_DEATH = create("entity.parrot.death");

    /**
     * Key for {@code minecraft:entity.parrot.eat}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PARROT_EAT = create("entity.parrot.eat");

    /**
     * Key for {@code minecraft:entity.parrot.fly}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PARROT_FLY = create("entity.parrot.fly");

    /**
     * Key for {@code minecraft:entity.parrot.hurt}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PARROT_HURT = create("entity.parrot.hurt");

    /**
     * Key for {@code minecraft:entity.parrot.imitate.blaze}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PARROT_IMITATE_BLAZE = create("entity.parrot.imitate.blaze");

    /**
     * Key for {@code minecraft:entity.parrot.imitate.bogged}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PARROT_IMITATE_BOGGED = create("entity.parrot.imitate.bogged");

    /**
     * Key for {@code minecraft:entity.parrot.imitate.breeze}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PARROT_IMITATE_BREEZE = create("entity.parrot.imitate.breeze");

    /**
     * Key for {@code minecraft:entity.parrot.imitate.camel_husk}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PARROT_IMITATE_CAMEL_HUSK = create("entity.parrot.imitate.camel_husk");

    /**
     * Key for {@code minecraft:entity.parrot.imitate.creaking}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PARROT_IMITATE_CREAKING = create("entity.parrot.imitate.creaking");

    /**
     * Key for {@code minecraft:entity.parrot.imitate.creeper}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PARROT_IMITATE_CREEPER = create("entity.parrot.imitate.creeper");

    /**
     * Key for {@code minecraft:entity.parrot.imitate.drowned}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PARROT_IMITATE_DROWNED = create("entity.parrot.imitate.drowned");

    /**
     * Key for {@code minecraft:entity.parrot.imitate.elder_guardian}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PARROT_IMITATE_ELDER_GUARDIAN = create("entity.parrot.imitate.elder_guardian");

    /**
     * Key for {@code minecraft:entity.parrot.imitate.ender_dragon}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PARROT_IMITATE_ENDER_DRAGON = create("entity.parrot.imitate.ender_dragon");

    /**
     * Key for {@code minecraft:entity.parrot.imitate.endermite}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PARROT_IMITATE_ENDERMITE = create("entity.parrot.imitate.endermite");

    /**
     * Key for {@code minecraft:entity.parrot.imitate.evoker}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PARROT_IMITATE_EVOKER = create("entity.parrot.imitate.evoker");

    /**
     * Key for {@code minecraft:entity.parrot.imitate.frostbite}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PARROT_IMITATE_FROSTBITE = create("entity.parrot.imitate.frostbite");

    /**
     * Key for {@code minecraft:entity.parrot.imitate.ghast}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PARROT_IMITATE_GHAST = create("entity.parrot.imitate.ghast");

    /**
     * Key for {@code minecraft:entity.parrot.imitate.guardian}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PARROT_IMITATE_GUARDIAN = create("entity.parrot.imitate.guardian");

    /**
     * Key for {@code minecraft:entity.parrot.imitate.hoglin}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PARROT_IMITATE_HOGLIN = create("entity.parrot.imitate.hoglin");

    /**
     * Key for {@code minecraft:entity.parrot.imitate.husk}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PARROT_IMITATE_HUSK = create("entity.parrot.imitate.husk");

    /**
     * Key for {@code minecraft:entity.parrot.imitate.illusioner}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PARROT_IMITATE_ILLUSIONER = create("entity.parrot.imitate.illusioner");

    /**
     * Key for {@code minecraft:entity.parrot.imitate.magma_cube}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PARROT_IMITATE_MAGMA_CUBE = create("entity.parrot.imitate.magma_cube");

    /**
     * Key for {@code minecraft:entity.parrot.imitate.parched}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PARROT_IMITATE_PARCHED = create("entity.parrot.imitate.parched");

    /**
     * Key for {@code minecraft:entity.parrot.imitate.phantom}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PARROT_IMITATE_PHANTOM = create("entity.parrot.imitate.phantom");

    /**
     * Key for {@code minecraft:entity.parrot.imitate.piglin}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PARROT_IMITATE_PIGLIN = create("entity.parrot.imitate.piglin");

    /**
     * Key for {@code minecraft:entity.parrot.imitate.piglin_brute}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PARROT_IMITATE_PIGLIN_BRUTE = create("entity.parrot.imitate.piglin_brute");

    /**
     * Key for {@code minecraft:entity.parrot.imitate.pillager}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PARROT_IMITATE_PILLAGER = create("entity.parrot.imitate.pillager");

    /**
     * Key for {@code minecraft:entity.parrot.imitate.ravager}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PARROT_IMITATE_RAVAGER = create("entity.parrot.imitate.ravager");

    /**
     * Key for {@code minecraft:entity.parrot.imitate.shulker}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PARROT_IMITATE_SHULKER = create("entity.parrot.imitate.shulker");

    /**
     * Key for {@code minecraft:entity.parrot.imitate.silverfish}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PARROT_IMITATE_SILVERFISH = create("entity.parrot.imitate.silverfish");

    /**
     * Key for {@code minecraft:entity.parrot.imitate.skeleton}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PARROT_IMITATE_SKELETON = create("entity.parrot.imitate.skeleton");

    /**
     * Key for {@code minecraft:entity.parrot.imitate.slime}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PARROT_IMITATE_SLIME = create("entity.parrot.imitate.slime");

    /**
     * Key for {@code minecraft:entity.parrot.imitate.spider}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PARROT_IMITATE_SPIDER = create("entity.parrot.imitate.spider");

    /**
     * Key for {@code minecraft:entity.parrot.imitate.stray}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PARROT_IMITATE_STRAY = create("entity.parrot.imitate.stray");

    /**
     * Key for {@code minecraft:entity.parrot.imitate.vex}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PARROT_IMITATE_VEX = create("entity.parrot.imitate.vex");

    /**
     * Key for {@code minecraft:entity.parrot.imitate.vindicator}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PARROT_IMITATE_VINDICATOR = create("entity.parrot.imitate.vindicator");

    /**
     * Key for {@code minecraft:entity.parrot.imitate.warden}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PARROT_IMITATE_WARDEN = create("entity.parrot.imitate.warden");

    /**
     * Key for {@code minecraft:entity.parrot.imitate.witch}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PARROT_IMITATE_WITCH = create("entity.parrot.imitate.witch");

    /**
     * Key for {@code minecraft:entity.parrot.imitate.wither}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PARROT_IMITATE_WITHER = create("entity.parrot.imitate.wither");

    /**
     * Key for {@code minecraft:entity.parrot.imitate.wither_skeleton}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PARROT_IMITATE_WITHER_SKELETON = create("entity.parrot.imitate.wither_skeleton");

    /**
     * Key for {@code minecraft:entity.parrot.imitate.zoglin}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PARROT_IMITATE_ZOGLIN = create("entity.parrot.imitate.zoglin");

    /**
     * Key for {@code minecraft:entity.parrot.imitate.zombie}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PARROT_IMITATE_ZOMBIE = create("entity.parrot.imitate.zombie");

    /**
     * Key for {@code minecraft:entity.parrot.imitate.zombie_horse}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PARROT_IMITATE_ZOMBIE_HORSE = create("entity.parrot.imitate.zombie_horse");

    /**
     * Key for {@code minecraft:entity.parrot.imitate.zombie_nautilus}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PARROT_IMITATE_ZOMBIE_NAUTILUS = create("entity.parrot.imitate.zombie_nautilus");

    /**
     * Key for {@code minecraft:entity.parrot.imitate.zombie_villager}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PARROT_IMITATE_ZOMBIE_VILLAGER = create("entity.parrot.imitate.zombie_villager");

    /**
     * Key for {@code minecraft:entity.parrot.step}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PARROT_STEP = create("entity.parrot.step");

    /**
     * Key for {@code minecraft:entity.phantom.ambient}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PHANTOM_AMBIENT = create("entity.phantom.ambient");

    /**
     * Key for {@code minecraft:entity.phantom.bite}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PHANTOM_BITE = create("entity.phantom.bite");

    /**
     * Key for {@code minecraft:entity.phantom.death}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PHANTOM_DEATH = create("entity.phantom.death");

    /**
     * Key for {@code minecraft:entity.phantom.flap}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PHANTOM_FLAP = create("entity.phantom.flap");

    /**
     * Key for {@code minecraft:entity.phantom.hurt}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PHANTOM_HURT = create("entity.phantom.hurt");

    /**
     * Key for {@code minecraft:entity.phantom.swoop}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PHANTOM_SWOOP = create("entity.phantom.swoop");

    /**
     * Key for {@code minecraft:entity.pig.ambient}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PIG_AMBIENT = create("entity.pig.ambient");

    /**
     * Key for {@code minecraft:entity.pig.death}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PIG_DEATH = create("entity.pig.death");

    /**
     * Key for {@code minecraft:entity.pig.eat}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PIG_EAT = create("entity.pig.eat");

    /**
     * Key for {@code minecraft:entity.pig.hurt}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PIG_HURT = create("entity.pig.hurt");

    /**
     * Key for {@code minecraft:entity.pig.saddle}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PIG_SADDLE = create("entity.pig.saddle");

    /**
     * Key for {@code minecraft:entity.pig.step}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PIG_STEP = create("entity.pig.step");

    /**
     * Key for {@code minecraft:entity.pig_big.ambient}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PIG_BIG_AMBIENT = create("entity.pig_big.ambient");

    /**
     * Key for {@code minecraft:entity.pig_big.death}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PIG_BIG_DEATH = create("entity.pig_big.death");

    /**
     * Key for {@code minecraft:entity.pig_big.eat}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PIG_BIG_EAT = create("entity.pig_big.eat");

    /**
     * Key for {@code minecraft:entity.pig_big.hurt}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PIG_BIG_HURT = create("entity.pig_big.hurt");

    /**
     * Key for {@code minecraft:entity.pig_mini.ambient}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PIG_MINI_AMBIENT = create("entity.pig_mini.ambient");

    /**
     * Key for {@code minecraft:entity.pig_mini.death}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PIG_MINI_DEATH = create("entity.pig_mini.death");

    /**
     * Key for {@code minecraft:entity.pig_mini.eat}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PIG_MINI_EAT = create("entity.pig_mini.eat");

    /**
     * Key for {@code minecraft:entity.pig_mini.hurt}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PIG_MINI_HURT = create("entity.pig_mini.hurt");

    /**
     * Key for {@code minecraft:entity.piglin.admiring_item}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PIGLIN_ADMIRING_ITEM = create("entity.piglin.admiring_item");

    /**
     * Key for {@code minecraft:entity.piglin.ambient}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PIGLIN_AMBIENT = create("entity.piglin.ambient");

    /**
     * Key for {@code minecraft:entity.piglin.angry}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PIGLIN_ANGRY = create("entity.piglin.angry");

    /**
     * Key for {@code minecraft:entity.piglin.celebrate}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PIGLIN_CELEBRATE = create("entity.piglin.celebrate");

    /**
     * Key for {@code minecraft:entity.piglin.converted_to_zombified}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PIGLIN_CONVERTED_TO_ZOMBIFIED = create("entity.piglin.converted_to_zombified");

    /**
     * Key for {@code minecraft:entity.piglin.death}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PIGLIN_DEATH = create("entity.piglin.death");

    /**
     * Key for {@code minecraft:entity.piglin.hurt}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PIGLIN_HURT = create("entity.piglin.hurt");

    /**
     * Key for {@code minecraft:entity.piglin.jealous}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PIGLIN_JEALOUS = create("entity.piglin.jealous");

    /**
     * Key for {@code minecraft:entity.piglin.retreat}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PIGLIN_RETREAT = create("entity.piglin.retreat");

    /**
     * Key for {@code minecraft:entity.piglin.step}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PIGLIN_STEP = create("entity.piglin.step");

    /**
     * Key for {@code minecraft:entity.piglin_brute.ambient}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PIGLIN_BRUTE_AMBIENT = create("entity.piglin_brute.ambient");

    /**
     * Key for {@code minecraft:entity.piglin_brute.angry}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PIGLIN_BRUTE_ANGRY = create("entity.piglin_brute.angry");

    /**
     * Key for {@code minecraft:entity.piglin_brute.converted_to_zombified}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PIGLIN_BRUTE_CONVERTED_TO_ZOMBIFIED = create("entity.piglin_brute.converted_to_zombified");

    /**
     * Key for {@code minecraft:entity.piglin_brute.death}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PIGLIN_BRUTE_DEATH = create("entity.piglin_brute.death");

    /**
     * Key for {@code minecraft:entity.piglin_brute.hurt}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PIGLIN_BRUTE_HURT = create("entity.piglin_brute.hurt");

    /**
     * Key for {@code minecraft:entity.piglin_brute.step}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PIGLIN_BRUTE_STEP = create("entity.piglin_brute.step");

    /**
     * Key for {@code minecraft:entity.pillager.ambient}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PILLAGER_AMBIENT = create("entity.pillager.ambient");

    /**
     * Key for {@code minecraft:entity.pillager.celebrate}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PILLAGER_CELEBRATE = create("entity.pillager.celebrate");

    /**
     * Key for {@code minecraft:entity.pillager.death}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PILLAGER_DEATH = create("entity.pillager.death");

    /**
     * Key for {@code minecraft:entity.pillager.hurt}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PILLAGER_HURT = create("entity.pillager.hurt");

    /**
     * Key for {@code minecraft:entity.player.attack.crit}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PLAYER_ATTACK_CRIT = create("entity.player.attack.crit");

    /**
     * Key for {@code minecraft:entity.player.attack.knockback}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PLAYER_ATTACK_KNOCKBACK = create("entity.player.attack.knockback");

    /**
     * Key for {@code minecraft:entity.player.attack.nodamage}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PLAYER_ATTACK_NODAMAGE = create("entity.player.attack.nodamage");

    /**
     * Key for {@code minecraft:entity.player.attack.strong}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PLAYER_ATTACK_STRONG = create("entity.player.attack.strong");

    /**
     * Key for {@code minecraft:entity.player.attack.sweep}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PLAYER_ATTACK_SWEEP = create("entity.player.attack.sweep");

    /**
     * Key for {@code minecraft:entity.player.attack.weak}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PLAYER_ATTACK_WEAK = create("entity.player.attack.weak");

    /**
     * Key for {@code minecraft:entity.player.big_fall}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PLAYER_BIG_FALL = create("entity.player.big_fall");

    /**
     * Key for {@code minecraft:entity.player.breath}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PLAYER_BREATH = create("entity.player.breath");

    /**
     * Key for {@code minecraft:entity.player.burp}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PLAYER_BURP = create("entity.player.burp");

    /**
     * Key for {@code minecraft:entity.player.death}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PLAYER_DEATH = create("entity.player.death");

    /**
     * Key for {@code minecraft:entity.player.hurt}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PLAYER_HURT = create("entity.player.hurt");

    /**
     * Key for {@code minecraft:entity.player.hurt_drown}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PLAYER_HURT_DROWN = create("entity.player.hurt_drown");

    /**
     * Key for {@code minecraft:entity.player.hurt_freeze}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PLAYER_HURT_FREEZE = create("entity.player.hurt_freeze");

    /**
     * Key for {@code minecraft:entity.player.hurt_on_fire}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PLAYER_HURT_ON_FIRE = create("entity.player.hurt_on_fire");

    /**
     * Key for {@code minecraft:entity.player.hurt_sweet_berry_bush}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PLAYER_HURT_SWEET_BERRY_BUSH = create("entity.player.hurt_sweet_berry_bush");

    /**
     * Key for {@code minecraft:entity.player.levelup}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PLAYER_LEVELUP = create("entity.player.levelup");

    /**
     * Key for {@code minecraft:entity.player.small_fall}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PLAYER_SMALL_FALL = create("entity.player.small_fall");

    /**
     * Key for {@code minecraft:entity.player.splash}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PLAYER_SPLASH = create("entity.player.splash");

    /**
     * Key for {@code minecraft:entity.player.splash.high_speed}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PLAYER_SPLASH_HIGH_SPEED = create("entity.player.splash.high_speed");

    /**
     * Key for {@code minecraft:entity.player.swim}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PLAYER_SWIM = create("entity.player.swim");

    /**
     * Key for {@code minecraft:entity.player.teleport}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PLAYER_TELEPORT = create("entity.player.teleport");

    /**
     * Key for {@code minecraft:entity.polar_bear.ambient}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_POLAR_BEAR_AMBIENT = create("entity.polar_bear.ambient");

    /**
     * Key for {@code minecraft:entity.polar_bear.ambient_baby}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_POLAR_BEAR_AMBIENT_BABY = create("entity.polar_bear.ambient_baby");

    /**
     * Key for {@code minecraft:entity.polar_bear.death}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_POLAR_BEAR_DEATH = create("entity.polar_bear.death");

    /**
     * Key for {@code minecraft:entity.polar_bear.hurt}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_POLAR_BEAR_HURT = create("entity.polar_bear.hurt");

    /**
     * Key for {@code minecraft:entity.polar_bear.step}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_POLAR_BEAR_STEP = create("entity.polar_bear.step");

    /**
     * Key for {@code minecraft:entity.polar_bear.warning}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_POLAR_BEAR_WARNING = create("entity.polar_bear.warning");

    /**
     * Key for {@code minecraft:entity.puffer_fish.blow_out}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PUFFER_FISH_BLOW_OUT = create("entity.puffer_fish.blow_out");

    /**
     * Key for {@code minecraft:entity.puffer_fish.blow_up}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PUFFER_FISH_BLOW_UP = create("entity.puffer_fish.blow_up");

    /**
     * Key for {@code minecraft:entity.puffer_fish.death}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PUFFER_FISH_DEATH = create("entity.puffer_fish.death");

    /**
     * Key for {@code minecraft:entity.puffer_fish.flop}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PUFFER_FISH_FLOP = create("entity.puffer_fish.flop");

    /**
     * Key for {@code minecraft:entity.puffer_fish.hurt}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PUFFER_FISH_HURT = create("entity.puffer_fish.hurt");

    /**
     * Key for {@code minecraft:entity.puffer_fish.sting}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_PUFFER_FISH_STING = create("entity.puffer_fish.sting");

    /**
     * Key for {@code minecraft:entity.rabbit.ambient}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_RABBIT_AMBIENT = create("entity.rabbit.ambient");

    /**
     * Key for {@code minecraft:entity.rabbit.attack}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_RABBIT_ATTACK = create("entity.rabbit.attack");

    /**
     * Key for {@code minecraft:entity.rabbit.death}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_RABBIT_DEATH = create("entity.rabbit.death");

    /**
     * Key for {@code minecraft:entity.rabbit.hurt}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_RABBIT_HURT = create("entity.rabbit.hurt");

    /**
     * Key for {@code minecraft:entity.rabbit.jump}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_RABBIT_JUMP = create("entity.rabbit.jump");

    /**
     * Key for {@code minecraft:entity.ravager.ambient}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_RAVAGER_AMBIENT = create("entity.ravager.ambient");

    /**
     * Key for {@code minecraft:entity.ravager.attack}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_RAVAGER_ATTACK = create("entity.ravager.attack");

    /**
     * Key for {@code minecraft:entity.ravager.celebrate}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_RAVAGER_CELEBRATE = create("entity.ravager.celebrate");

    /**
     * Key for {@code minecraft:entity.ravager.death}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_RAVAGER_DEATH = create("entity.ravager.death");

    /**
     * Key for {@code minecraft:entity.ravager.hurt}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_RAVAGER_HURT = create("entity.ravager.hurt");

    /**
     * Key for {@code minecraft:entity.ravager.roar}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_RAVAGER_ROAR = create("entity.ravager.roar");

    /**
     * Key for {@code minecraft:entity.ravager.step}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_RAVAGER_STEP = create("entity.ravager.step");

    /**
     * Key for {@code minecraft:entity.ravager.stunned}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_RAVAGER_STUNNED = create("entity.ravager.stunned");

    /**
     * Key for {@code minecraft:entity.salmon.ambient}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_SALMON_AMBIENT = create("entity.salmon.ambient");

    /**
     * Key for {@code minecraft:entity.salmon.death}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_SALMON_DEATH = create("entity.salmon.death");

    /**
     * Key for {@code minecraft:entity.salmon.flop}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_SALMON_FLOP = create("entity.salmon.flop");

    /**
     * Key for {@code minecraft:entity.salmon.hurt}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_SALMON_HURT = create("entity.salmon.hurt");

    /**
     * Key for {@code minecraft:entity.sheep.ambient}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_SHEEP_AMBIENT = create("entity.sheep.ambient");

    /**
     * Key for {@code minecraft:entity.sheep.death}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_SHEEP_DEATH = create("entity.sheep.death");

    /**
     * Key for {@code minecraft:entity.sheep.hurt}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_SHEEP_HURT = create("entity.sheep.hurt");

    /**
     * Key for {@code minecraft:entity.sheep.shear}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_SHEEP_SHEAR = create("entity.sheep.shear");

    /**
     * Key for {@code minecraft:entity.sheep.step}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_SHEEP_STEP = create("entity.sheep.step");

    /**
     * Key for {@code minecraft:entity.shulker.ambient}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_SHULKER_AMBIENT = create("entity.shulker.ambient");

    /**
     * Key for {@code minecraft:entity.shulker.close}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_SHULKER_CLOSE = create("entity.shulker.close");

    /**
     * Key for {@code minecraft:entity.shulker.death}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_SHULKER_DEATH = create("entity.shulker.death");

    /**
     * Key for {@code minecraft:entity.shulker.hurt}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_SHULKER_HURT = create("entity.shulker.hurt");

    /**
     * Key for {@code minecraft:entity.shulker.hurt_closed}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_SHULKER_HURT_CLOSED = create("entity.shulker.hurt_closed");

    /**
     * Key for {@code minecraft:entity.shulker.open}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_SHULKER_OPEN = create("entity.shulker.open");

    /**
     * Key for {@code minecraft:entity.shulker.shoot}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_SHULKER_SHOOT = create("entity.shulker.shoot");

    /**
     * Key for {@code minecraft:entity.shulker.teleport}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_SHULKER_TELEPORT = create("entity.shulker.teleport");

    /**
     * Key for {@code minecraft:entity.shulker_bullet.hit}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_SHULKER_BULLET_HIT = create("entity.shulker_bullet.hit");

    /**
     * Key for {@code minecraft:entity.shulker_bullet.hurt}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_SHULKER_BULLET_HURT = create("entity.shulker_bullet.hurt");

    /**
     * Key for {@code minecraft:entity.silverfish.ambient}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_SILVERFISH_AMBIENT = create("entity.silverfish.ambient");

    /**
     * Key for {@code minecraft:entity.silverfish.death}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_SILVERFISH_DEATH = create("entity.silverfish.death");

    /**
     * Key for {@code minecraft:entity.silverfish.hurt}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_SILVERFISH_HURT = create("entity.silverfish.hurt");

    /**
     * Key for {@code minecraft:entity.silverfish.step}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_SILVERFISH_STEP = create("entity.silverfish.step");

    /**
     * Key for {@code minecraft:entity.skeleton.ambient}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_SKELETON_AMBIENT = create("entity.skeleton.ambient");

    /**
     * Key for {@code minecraft:entity.skeleton.converted_to_stray}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_SKELETON_CONVERTED_TO_STRAY = create("entity.skeleton.converted_to_stray");

    /**
     * Key for {@code minecraft:entity.skeleton.death}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_SKELETON_DEATH = create("entity.skeleton.death");

    /**
     * Key for {@code minecraft:entity.skeleton.hurt}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_SKELETON_HURT = create("entity.skeleton.hurt");

    /**
     * Key for {@code minecraft:entity.skeleton.shoot}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_SKELETON_SHOOT = create("entity.skeleton.shoot");

    /**
     * Key for {@code minecraft:entity.skeleton.step}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_SKELETON_STEP = create("entity.skeleton.step");

    /**
     * Key for {@code minecraft:entity.skeleton_horse.ambient}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_SKELETON_HORSE_AMBIENT = create("entity.skeleton_horse.ambient");

    /**
     * Key for {@code minecraft:entity.skeleton_horse.ambient_water}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_SKELETON_HORSE_AMBIENT_WATER = create("entity.skeleton_horse.ambient_water");

    /**
     * Key for {@code minecraft:entity.skeleton_horse.death}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_SKELETON_HORSE_DEATH = create("entity.skeleton_horse.death");

    /**
     * Key for {@code minecraft:entity.skeleton_horse.gallop_water}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_SKELETON_HORSE_GALLOP_WATER = create("entity.skeleton_horse.gallop_water");

    /**
     * Key for {@code minecraft:entity.skeleton_horse.hurt}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_SKELETON_HORSE_HURT = create("entity.skeleton_horse.hurt");

    /**
     * Key for {@code minecraft:entity.skeleton_horse.jump_water}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_SKELETON_HORSE_JUMP_WATER = create("entity.skeleton_horse.jump_water");

    /**
     * Key for {@code minecraft:entity.skeleton_horse.step_water}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_SKELETON_HORSE_STEP_WATER = create("entity.skeleton_horse.step_water");

    /**
     * Key for {@code minecraft:entity.skeleton_horse.swim}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_SKELETON_HORSE_SWIM = create("entity.skeleton_horse.swim");

    /**
     * Key for {@code minecraft:entity.slime.attack}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_SLIME_ATTACK = create("entity.slime.attack");

    /**
     * Key for {@code minecraft:entity.slime.death}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_SLIME_DEATH = create("entity.slime.death");

    /**
     * Key for {@code minecraft:entity.slime.death_small}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_SLIME_DEATH_SMALL = create("entity.slime.death_small");

    /**
     * Key for {@code minecraft:entity.slime.hurt}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_SLIME_HURT = create("entity.slime.hurt");

    /**
     * Key for {@code minecraft:entity.slime.hurt_small}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_SLIME_HURT_SMALL = create("entity.slime.hurt_small");

    /**
     * Key for {@code minecraft:entity.slime.jump}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_SLIME_JUMP = create("entity.slime.jump");

    /**
     * Key for {@code minecraft:entity.slime.jump_small}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_SLIME_JUMP_SMALL = create("entity.slime.jump_small");

    /**
     * Key for {@code minecraft:entity.slime.squish}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_SLIME_SQUISH = create("entity.slime.squish");

    /**
     * Key for {@code minecraft:entity.slime.squish_small}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_SLIME_SQUISH_SMALL = create("entity.slime.squish_small");

    /**
     * Key for {@code minecraft:entity.small_sulfur_cube.death}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_SMALL_SULFUR_CUBE_DEATH = create("entity.small_sulfur_cube.death");

    /**
     * Key for {@code minecraft:entity.small_sulfur_cube.eat}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_SMALL_SULFUR_CUBE_EAT = create("entity.small_sulfur_cube.eat");

    /**
     * Key for {@code minecraft:entity.small_sulfur_cube.hurt}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_SMALL_SULFUR_CUBE_HURT = create("entity.small_sulfur_cube.hurt");

    /**
     * Key for {@code minecraft:entity.small_sulfur_cube.jump}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_SMALL_SULFUR_CUBE_JUMP = create("entity.small_sulfur_cube.jump");

    /**
     * Key for {@code minecraft:entity.small_sulfur_cube.squish}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_SMALL_SULFUR_CUBE_SQUISH = create("entity.small_sulfur_cube.squish");

    /**
     * Key for {@code minecraft:entity.sniffer.death}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_SNIFFER_DEATH = create("entity.sniffer.death");

    /**
     * Key for {@code minecraft:entity.sniffer.digging}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_SNIFFER_DIGGING = create("entity.sniffer.digging");

    /**
     * Key for {@code minecraft:entity.sniffer.digging_stop}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_SNIFFER_DIGGING_STOP = create("entity.sniffer.digging_stop");

    /**
     * Key for {@code minecraft:entity.sniffer.drop_seed}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_SNIFFER_DROP_SEED = create("entity.sniffer.drop_seed");

    /**
     * Key for {@code minecraft:entity.sniffer.eat}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_SNIFFER_EAT = create("entity.sniffer.eat");

    /**
     * Key for {@code minecraft:entity.sniffer.happy}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_SNIFFER_HAPPY = create("entity.sniffer.happy");

    /**
     * Key for {@code minecraft:entity.sniffer.hurt}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_SNIFFER_HURT = create("entity.sniffer.hurt");

    /**
     * Key for {@code minecraft:entity.sniffer.idle}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_SNIFFER_IDLE = create("entity.sniffer.idle");

    /**
     * Key for {@code minecraft:entity.sniffer.scenting}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_SNIFFER_SCENTING = create("entity.sniffer.scenting");

    /**
     * Key for {@code minecraft:entity.sniffer.searching}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_SNIFFER_SEARCHING = create("entity.sniffer.searching");

    /**
     * Key for {@code minecraft:entity.sniffer.sniffing}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_SNIFFER_SNIFFING = create("entity.sniffer.sniffing");

    /**
     * Key for {@code minecraft:entity.sniffer.step}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_SNIFFER_STEP = create("entity.sniffer.step");

    /**
     * Key for {@code minecraft:entity.snow_golem.ambient}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_SNOW_GOLEM_AMBIENT = create("entity.snow_golem.ambient");

    /**
     * Key for {@code minecraft:entity.snow_golem.death}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_SNOW_GOLEM_DEATH = create("entity.snow_golem.death");

    /**
     * Key for {@code minecraft:entity.snow_golem.hurt}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_SNOW_GOLEM_HURT = create("entity.snow_golem.hurt");

    /**
     * Key for {@code minecraft:entity.snow_golem.shear}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_SNOW_GOLEM_SHEAR = create("entity.snow_golem.shear");

    /**
     * Key for {@code minecraft:entity.snow_golem.shoot}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_SNOW_GOLEM_SHOOT = create("entity.snow_golem.shoot");

    /**
     * Key for {@code minecraft:entity.snowball.throw}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_SNOWBALL_THROW = create("entity.snowball.throw");

    /**
     * Key for {@code minecraft:entity.spider.ambient}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_SPIDER_AMBIENT = create("entity.spider.ambient");

    /**
     * Key for {@code minecraft:entity.spider.death}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_SPIDER_DEATH = create("entity.spider.death");

    /**
     * Key for {@code minecraft:entity.spider.hurt}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_SPIDER_HURT = create("entity.spider.hurt");

    /**
     * Key for {@code minecraft:entity.spider.step}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_SPIDER_STEP = create("entity.spider.step");

    /**
     * Key for {@code minecraft:entity.splash_potion.break}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_SPLASH_POTION_BREAK = create("entity.splash_potion.break");

    /**
     * Key for {@code minecraft:entity.splash_potion.throw}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_SPLASH_POTION_THROW = create("entity.splash_potion.throw");

    /**
     * Key for {@code minecraft:entity.squid.ambient}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_SQUID_AMBIENT = create("entity.squid.ambient");

    /**
     * Key for {@code minecraft:entity.squid.death}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_SQUID_DEATH = create("entity.squid.death");

    /**
     * Key for {@code minecraft:entity.squid.hurt}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_SQUID_HURT = create("entity.squid.hurt");

    /**
     * Key for {@code minecraft:entity.squid.squirt}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_SQUID_SQUIRT = create("entity.squid.squirt");

    /**
     * Key for {@code minecraft:entity.stray.ambient}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_STRAY_AMBIENT = create("entity.stray.ambient");

    /**
     * Key for {@code minecraft:entity.stray.death}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_STRAY_DEATH = create("entity.stray.death");

    /**
     * Key for {@code minecraft:entity.stray.hurt}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_STRAY_HURT = create("entity.stray.hurt");

    /**
     * Key for {@code minecraft:entity.stray.step}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_STRAY_STEP = create("entity.stray.step");

    /**
     * Key for {@code minecraft:entity.strider.ambient}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_STRIDER_AMBIENT = create("entity.strider.ambient");

    /**
     * Key for {@code minecraft:entity.strider.death}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_STRIDER_DEATH = create("entity.strider.death");

    /**
     * Key for {@code minecraft:entity.strider.eat}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_STRIDER_EAT = create("entity.strider.eat");

    /**
     * Key for {@code minecraft:entity.strider.happy}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_STRIDER_HAPPY = create("entity.strider.happy");

    /**
     * Key for {@code minecraft:entity.strider.hurt}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_STRIDER_HURT = create("entity.strider.hurt");

    /**
     * Key for {@code minecraft:entity.strider.retreat}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_STRIDER_RETREAT = create("entity.strider.retreat");

    /**
     * Key for {@code minecraft:entity.strider.saddle}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_STRIDER_SADDLE = create("entity.strider.saddle");

    /**
     * Key for {@code minecraft:entity.strider.step}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_STRIDER_STEP = create("entity.strider.step");

    /**
     * Key for {@code minecraft:entity.strider.step_lava}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_STRIDER_STEP_LAVA = create("entity.strider.step_lava");

    /**
     * Key for {@code minecraft:entity.sulfur_cube.absorb}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_SULFUR_CUBE_ABSORB = create("entity.sulfur_cube.absorb");

    /**
     * Key for {@code minecraft:entity.sulfur_cube.bounce}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_SULFUR_CUBE_BOUNCE = create("entity.sulfur_cube.bounce");

    /**
     * Key for {@code minecraft:entity.sulfur_cube.bouncy.hit}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_SULFUR_CUBE_BOUNCY_HIT = create("entity.sulfur_cube.bouncy.hit");

    /**
     * Key for {@code minecraft:entity.sulfur_cube.bouncy.push}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_SULFUR_CUBE_BOUNCY_PUSH = create("entity.sulfur_cube.bouncy.push");

    /**
     * Key for {@code minecraft:entity.sulfur_cube.death}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_SULFUR_CUBE_DEATH = create("entity.sulfur_cube.death");

    /**
     * Key for {@code minecraft:entity.sulfur_cube.eject}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_SULFUR_CUBE_EJECT = create("entity.sulfur_cube.eject");

    /**
     * Key for {@code minecraft:entity.sulfur_cube.explosive.hit}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_SULFUR_CUBE_EXPLOSIVE_HIT = create("entity.sulfur_cube.explosive.hit");

    /**
     * Key for {@code minecraft:entity.sulfur_cube.explosive.push}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_SULFUR_CUBE_EXPLOSIVE_PUSH = create("entity.sulfur_cube.explosive.push");

    /**
     * Key for {@code minecraft:entity.sulfur_cube.fast_flat.hit}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_SULFUR_CUBE_FAST_FLAT_HIT = create("entity.sulfur_cube.fast_flat.hit");

    /**
     * Key for {@code minecraft:entity.sulfur_cube.fast_flat.push}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_SULFUR_CUBE_FAST_FLAT_PUSH = create("entity.sulfur_cube.fast_flat.push");

    /**
     * Key for {@code minecraft:entity.sulfur_cube.fast_sliding.hit}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_SULFUR_CUBE_FAST_SLIDING_HIT = create("entity.sulfur_cube.fast_sliding.hit");

    /**
     * Key for {@code minecraft:entity.sulfur_cube.fast_sliding.push}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_SULFUR_CUBE_FAST_SLIDING_PUSH = create("entity.sulfur_cube.fast_sliding.push");

    /**
     * Key for {@code minecraft:entity.sulfur_cube.high_resistance.hit}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_SULFUR_CUBE_HIGH_RESISTANCE_HIT = create("entity.sulfur_cube.high_resistance.hit");

    /**
     * Key for {@code minecraft:entity.sulfur_cube.high_resistance.push}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_SULFUR_CUBE_HIGH_RESISTANCE_PUSH = create("entity.sulfur_cube.high_resistance.push");

    /**
     * Key for {@code minecraft:entity.sulfur_cube.hot.hit}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_SULFUR_CUBE_HOT_HIT = create("entity.sulfur_cube.hot.hit");

    /**
     * Key for {@code minecraft:entity.sulfur_cube.hot.push}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_SULFUR_CUBE_HOT_PUSH = create("entity.sulfur_cube.hot.push");

    /**
     * Key for {@code minecraft:entity.sulfur_cube.hurt}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_SULFUR_CUBE_HURT = create("entity.sulfur_cube.hurt");

    /**
     * Key for {@code minecraft:entity.sulfur_cube.jump}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_SULFUR_CUBE_JUMP = create("entity.sulfur_cube.jump");

    /**
     * Key for {@code minecraft:entity.sulfur_cube.light.hit}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_SULFUR_CUBE_LIGHT_HIT = create("entity.sulfur_cube.light.hit");

    /**
     * Key for {@code minecraft:entity.sulfur_cube.light.push}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_SULFUR_CUBE_LIGHT_PUSH = create("entity.sulfur_cube.light.push");

    /**
     * Key for {@code minecraft:entity.sulfur_cube.regular.hit}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_SULFUR_CUBE_REGULAR_HIT = create("entity.sulfur_cube.regular.hit");

    /**
     * Key for {@code minecraft:entity.sulfur_cube.regular.push}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_SULFUR_CUBE_REGULAR_PUSH = create("entity.sulfur_cube.regular.push");

    /**
     * Key for {@code minecraft:entity.sulfur_cube.slow_bouncy.hit}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_SULFUR_CUBE_SLOW_BOUNCY_HIT = create("entity.sulfur_cube.slow_bouncy.hit");

    /**
     * Key for {@code minecraft:entity.sulfur_cube.slow_bouncy.push}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_SULFUR_CUBE_SLOW_BOUNCY_PUSH = create("entity.sulfur_cube.slow_bouncy.push");

    /**
     * Key for {@code minecraft:entity.sulfur_cube.slow_flat.hit}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_SULFUR_CUBE_SLOW_FLAT_HIT = create("entity.sulfur_cube.slow_flat.hit");

    /**
     * Key for {@code minecraft:entity.sulfur_cube.slow_flat.push}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_SULFUR_CUBE_SLOW_FLAT_PUSH = create("entity.sulfur_cube.slow_flat.push");

    /**
     * Key for {@code minecraft:entity.sulfur_cube.slow_sliding.hit}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_SULFUR_CUBE_SLOW_SLIDING_HIT = create("entity.sulfur_cube.slow_sliding.hit");

    /**
     * Key for {@code minecraft:entity.sulfur_cube.slow_sliding.push}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_SULFUR_CUBE_SLOW_SLIDING_PUSH = create("entity.sulfur_cube.slow_sliding.push");

    /**
     * Key for {@code minecraft:entity.sulfur_cube.squish}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_SULFUR_CUBE_SQUISH = create("entity.sulfur_cube.squish");

    /**
     * Key for {@code minecraft:entity.sulfur_cube.sticky.hit}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_SULFUR_CUBE_STICKY_HIT = create("entity.sulfur_cube.sticky.hit");

    /**
     * Key for {@code minecraft:entity.sulfur_cube.sticky.push}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_SULFUR_CUBE_STICKY_PUSH = create("entity.sulfur_cube.sticky.push");

    /**
     * Key for {@code minecraft:entity.tadpole.death}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_TADPOLE_DEATH = create("entity.tadpole.death");

    /**
     * Key for {@code minecraft:entity.tadpole.flop}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_TADPOLE_FLOP = create("entity.tadpole.flop");

    /**
     * Key for {@code minecraft:entity.tadpole.grow_up}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_TADPOLE_GROW_UP = create("entity.tadpole.grow_up");

    /**
     * Key for {@code minecraft:entity.tadpole.hurt}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_TADPOLE_HURT = create("entity.tadpole.hurt");

    /**
     * Key for {@code minecraft:entity.tnt.primed}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_TNT_PRIMED = create("entity.tnt.primed");

    /**
     * Key for {@code minecraft:entity.tropical_fish.ambient}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_TROPICAL_FISH_AMBIENT = create("entity.tropical_fish.ambient");

    /**
     * Key for {@code minecraft:entity.tropical_fish.death}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_TROPICAL_FISH_DEATH = create("entity.tropical_fish.death");

    /**
     * Key for {@code minecraft:entity.tropical_fish.flop}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_TROPICAL_FISH_FLOP = create("entity.tropical_fish.flop");

    /**
     * Key for {@code minecraft:entity.tropical_fish.hurt}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_TROPICAL_FISH_HURT = create("entity.tropical_fish.hurt");

    /**
     * Key for {@code minecraft:entity.turtle.ambient_land}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_TURTLE_AMBIENT_LAND = create("entity.turtle.ambient_land");

    /**
     * Key for {@code minecraft:entity.turtle.death}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_TURTLE_DEATH = create("entity.turtle.death");

    /**
     * Key for {@code minecraft:entity.turtle.death_baby}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_TURTLE_DEATH_BABY = create("entity.turtle.death_baby");

    /**
     * Key for {@code minecraft:entity.turtle.egg_break}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_TURTLE_EGG_BREAK = create("entity.turtle.egg_break");

    /**
     * Key for {@code minecraft:entity.turtle.egg_crack}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_TURTLE_EGG_CRACK = create("entity.turtle.egg_crack");

    /**
     * Key for {@code minecraft:entity.turtle.egg_hatch}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_TURTLE_EGG_HATCH = create("entity.turtle.egg_hatch");

    /**
     * Key for {@code minecraft:entity.turtle.hurt}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_TURTLE_HURT = create("entity.turtle.hurt");

    /**
     * Key for {@code minecraft:entity.turtle.hurt_baby}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_TURTLE_HURT_BABY = create("entity.turtle.hurt_baby");

    /**
     * Key for {@code minecraft:entity.turtle.lay_egg}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_TURTLE_LAY_EGG = create("entity.turtle.lay_egg");

    /**
     * Key for {@code minecraft:entity.turtle.shamble}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_TURTLE_SHAMBLE = create("entity.turtle.shamble");

    /**
     * Key for {@code minecraft:entity.turtle.shamble_baby}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_TURTLE_SHAMBLE_BABY = create("entity.turtle.shamble_baby");

    /**
     * Key for {@code minecraft:entity.turtle.swim}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_TURTLE_SWIM = create("entity.turtle.swim");

    /**
     * Key for {@code minecraft:entity.vex.ambient}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_VEX_AMBIENT = create("entity.vex.ambient");

    /**
     * Key for {@code minecraft:entity.vex.charge}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_VEX_CHARGE = create("entity.vex.charge");

    /**
     * Key for {@code minecraft:entity.vex.death}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_VEX_DEATH = create("entity.vex.death");

    /**
     * Key for {@code minecraft:entity.vex.hurt}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_VEX_HURT = create("entity.vex.hurt");

    /**
     * Key for {@code minecraft:entity.villager.ambient}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_VILLAGER_AMBIENT = create("entity.villager.ambient");

    /**
     * Key for {@code minecraft:entity.villager.celebrate}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_VILLAGER_CELEBRATE = create("entity.villager.celebrate");

    /**
     * Key for {@code minecraft:entity.villager.death}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_VILLAGER_DEATH = create("entity.villager.death");

    /**
     * Key for {@code minecraft:entity.villager.hurt}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_VILLAGER_HURT = create("entity.villager.hurt");

    /**
     * Key for {@code minecraft:entity.villager.no}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_VILLAGER_NO = create("entity.villager.no");

    /**
     * Key for {@code minecraft:entity.villager.trade}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_VILLAGER_TRADE = create("entity.villager.trade");

    /**
     * Key for {@code minecraft:entity.villager.work_armorer}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_VILLAGER_WORK_ARMORER = create("entity.villager.work_armorer");

    /**
     * Key for {@code minecraft:entity.villager.work_butcher}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_VILLAGER_WORK_BUTCHER = create("entity.villager.work_butcher");

    /**
     * Key for {@code minecraft:entity.villager.work_cartographer}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_VILLAGER_WORK_CARTOGRAPHER = create("entity.villager.work_cartographer");

    /**
     * Key for {@code minecraft:entity.villager.work_cleric}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_VILLAGER_WORK_CLERIC = create("entity.villager.work_cleric");

    /**
     * Key for {@code minecraft:entity.villager.work_farmer}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_VILLAGER_WORK_FARMER = create("entity.villager.work_farmer");

    /**
     * Key for {@code minecraft:entity.villager.work_fisherman}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_VILLAGER_WORK_FISHERMAN = create("entity.villager.work_fisherman");

    /**
     * Key for {@code minecraft:entity.villager.work_fletcher}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_VILLAGER_WORK_FLETCHER = create("entity.villager.work_fletcher");

    /**
     * Key for {@code minecraft:entity.villager.work_leatherworker}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_VILLAGER_WORK_LEATHERWORKER = create("entity.villager.work_leatherworker");

    /**
     * Key for {@code minecraft:entity.villager.work_librarian}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_VILLAGER_WORK_LIBRARIAN = create("entity.villager.work_librarian");

    /**
     * Key for {@code minecraft:entity.villager.work_mason}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_VILLAGER_WORK_MASON = create("entity.villager.work_mason");

    /**
     * Key for {@code minecraft:entity.villager.work_shepherd}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_VILLAGER_WORK_SHEPHERD = create("entity.villager.work_shepherd");

    /**
     * Key for {@code minecraft:entity.villager.work_toolsmith}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_VILLAGER_WORK_TOOLSMITH = create("entity.villager.work_toolsmith");

    /**
     * Key for {@code minecraft:entity.villager.work_weaponsmith}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_VILLAGER_WORK_WEAPONSMITH = create("entity.villager.work_weaponsmith");

    /**
     * Key for {@code minecraft:entity.villager.yes}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_VILLAGER_YES = create("entity.villager.yes");

    /**
     * Key for {@code minecraft:entity.vindicator.ambient}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_VINDICATOR_AMBIENT = create("entity.vindicator.ambient");

    /**
     * Key for {@code minecraft:entity.vindicator.celebrate}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_VINDICATOR_CELEBRATE = create("entity.vindicator.celebrate");

    /**
     * Key for {@code minecraft:entity.vindicator.death}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_VINDICATOR_DEATH = create("entity.vindicator.death");

    /**
     * Key for {@code minecraft:entity.vindicator.hurt}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_VINDICATOR_HURT = create("entity.vindicator.hurt");

    /**
     * Key for {@code minecraft:entity.wandering_trader.ambient}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_WANDERING_TRADER_AMBIENT = create("entity.wandering_trader.ambient");

    /**
     * Key for {@code minecraft:entity.wandering_trader.death}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_WANDERING_TRADER_DEATH = create("entity.wandering_trader.death");

    /**
     * Key for {@code minecraft:entity.wandering_trader.disappeared}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_WANDERING_TRADER_DISAPPEARED = create("entity.wandering_trader.disappeared");

    /**
     * Key for {@code minecraft:entity.wandering_trader.drink_milk}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_WANDERING_TRADER_DRINK_MILK = create("entity.wandering_trader.drink_milk");

    /**
     * Key for {@code minecraft:entity.wandering_trader.drink_potion}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_WANDERING_TRADER_DRINK_POTION = create("entity.wandering_trader.drink_potion");

    /**
     * Key for {@code minecraft:entity.wandering_trader.hurt}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_WANDERING_TRADER_HURT = create("entity.wandering_trader.hurt");

    /**
     * Key for {@code minecraft:entity.wandering_trader.no}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_WANDERING_TRADER_NO = create("entity.wandering_trader.no");

    /**
     * Key for {@code minecraft:entity.wandering_trader.reappeared}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_WANDERING_TRADER_REAPPEARED = create("entity.wandering_trader.reappeared");

    /**
     * Key for {@code minecraft:entity.wandering_trader.trade}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_WANDERING_TRADER_TRADE = create("entity.wandering_trader.trade");

    /**
     * Key for {@code minecraft:entity.wandering_trader.yes}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_WANDERING_TRADER_YES = create("entity.wandering_trader.yes");

    /**
     * Key for {@code minecraft:entity.warden.agitated}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_WARDEN_AGITATED = create("entity.warden.agitated");

    /**
     * Key for {@code minecraft:entity.warden.ambient}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_WARDEN_AMBIENT = create("entity.warden.ambient");

    /**
     * Key for {@code minecraft:entity.warden.angry}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_WARDEN_ANGRY = create("entity.warden.angry");

    /**
     * Key for {@code minecraft:entity.warden.attack_impact}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_WARDEN_ATTACK_IMPACT = create("entity.warden.attack_impact");

    /**
     * Key for {@code minecraft:entity.warden.death}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_WARDEN_DEATH = create("entity.warden.death");

    /**
     * Key for {@code minecraft:entity.warden.dig}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_WARDEN_DIG = create("entity.warden.dig");

    /**
     * Key for {@code minecraft:entity.warden.emerge}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_WARDEN_EMERGE = create("entity.warden.emerge");

    /**
     * Key for {@code minecraft:entity.warden.heartbeat}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_WARDEN_HEARTBEAT = create("entity.warden.heartbeat");

    /**
     * Key for {@code minecraft:entity.warden.hurt}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_WARDEN_HURT = create("entity.warden.hurt");

    /**
     * Key for {@code minecraft:entity.warden.listening}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_WARDEN_LISTENING = create("entity.warden.listening");

    /**
     * Key for {@code minecraft:entity.warden.listening_angry}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_WARDEN_LISTENING_ANGRY = create("entity.warden.listening_angry");

    /**
     * Key for {@code minecraft:entity.warden.nearby_close}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_WARDEN_NEARBY_CLOSE = create("entity.warden.nearby_close");

    /**
     * Key for {@code minecraft:entity.warden.nearby_closer}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_WARDEN_NEARBY_CLOSER = create("entity.warden.nearby_closer");

    /**
     * Key for {@code minecraft:entity.warden.nearby_closest}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_WARDEN_NEARBY_CLOSEST = create("entity.warden.nearby_closest");

    /**
     * Key for {@code minecraft:entity.warden.roar}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_WARDEN_ROAR = create("entity.warden.roar");

    /**
     * Key for {@code minecraft:entity.warden.sniff}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_WARDEN_SNIFF = create("entity.warden.sniff");

    /**
     * Key for {@code minecraft:entity.warden.sonic_boom}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_WARDEN_SONIC_BOOM = create("entity.warden.sonic_boom");

    /**
     * Key for {@code minecraft:entity.warden.sonic_charge}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_WARDEN_SONIC_CHARGE = create("entity.warden.sonic_charge");

    /**
     * Key for {@code minecraft:entity.warden.step}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_WARDEN_STEP = create("entity.warden.step");

    /**
     * Key for {@code minecraft:entity.warden.tendril_clicks}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_WARDEN_TENDRIL_CLICKS = create("entity.warden.tendril_clicks");

    /**
     * Key for {@code minecraft:entity.wind_charge.throw}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_WIND_CHARGE_THROW = create("entity.wind_charge.throw");

    /**
     * Key for {@code minecraft:entity.wind_charge.wind_burst}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_WIND_CHARGE_WIND_BURST = create("entity.wind_charge.wind_burst");

    /**
     * Key for {@code minecraft:entity.witch.ambient}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_WITCH_AMBIENT = create("entity.witch.ambient");

    /**
     * Key for {@code minecraft:entity.witch.celebrate}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_WITCH_CELEBRATE = create("entity.witch.celebrate");

    /**
     * Key for {@code minecraft:entity.witch.death}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_WITCH_DEATH = create("entity.witch.death");

    /**
     * Key for {@code minecraft:entity.witch.drink}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_WITCH_DRINK = create("entity.witch.drink");

    /**
     * Key for {@code minecraft:entity.witch.hurt}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_WITCH_HURT = create("entity.witch.hurt");

    /**
     * Key for {@code minecraft:entity.witch.throw}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_WITCH_THROW = create("entity.witch.throw");

    /**
     * Key for {@code minecraft:entity.wither.ambient}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_WITHER_AMBIENT = create("entity.wither.ambient");

    /**
     * Key for {@code minecraft:entity.wither.break_block}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_WITHER_BREAK_BLOCK = create("entity.wither.break_block");

    /**
     * Key for {@code minecraft:entity.wither.death}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_WITHER_DEATH = create("entity.wither.death");

    /**
     * Key for {@code minecraft:entity.wither.hurt}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_WITHER_HURT = create("entity.wither.hurt");

    /**
     * Key for {@code minecraft:entity.wither.shoot}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_WITHER_SHOOT = create("entity.wither.shoot");

    /**
     * Key for {@code minecraft:entity.wither.spawn}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_WITHER_SPAWN = create("entity.wither.spawn");

    /**
     * Key for {@code minecraft:entity.wither_skeleton.ambient}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_WITHER_SKELETON_AMBIENT = create("entity.wither_skeleton.ambient");

    /**
     * Key for {@code minecraft:entity.wither_skeleton.death}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_WITHER_SKELETON_DEATH = create("entity.wither_skeleton.death");

    /**
     * Key for {@code minecraft:entity.wither_skeleton.hurt}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_WITHER_SKELETON_HURT = create("entity.wither_skeleton.hurt");

    /**
     * Key for {@code minecraft:entity.wither_skeleton.step}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_WITHER_SKELETON_STEP = create("entity.wither_skeleton.step");

    /**
     * Key for {@code minecraft:entity.wolf.ambient}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_WOLF_AMBIENT = create("entity.wolf.ambient");

    /**
     * Key for {@code minecraft:entity.wolf.death}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_WOLF_DEATH = create("entity.wolf.death");

    /**
     * Key for {@code minecraft:entity.wolf.growl}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_WOLF_GROWL = create("entity.wolf.growl");

    /**
     * Key for {@code minecraft:entity.wolf.hurt}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_WOLF_HURT = create("entity.wolf.hurt");

    /**
     * Key for {@code minecraft:entity.wolf.pant}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_WOLF_PANT = create("entity.wolf.pant");

    /**
     * Key for {@code minecraft:entity.wolf.shake}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_WOLF_SHAKE = create("entity.wolf.shake");

    /**
     * Key for {@code minecraft:entity.wolf.step}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_WOLF_STEP = create("entity.wolf.step");

    /**
     * Key for {@code minecraft:entity.wolf.whine}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_WOLF_WHINE = create("entity.wolf.whine");

    /**
     * Key for {@code minecraft:entity.wolf_angry.ambient}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_WOLF_ANGRY_AMBIENT = create("entity.wolf_angry.ambient");

    /**
     * Key for {@code minecraft:entity.wolf_angry.death}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_WOLF_ANGRY_DEATH = create("entity.wolf_angry.death");

    /**
     * Key for {@code minecraft:entity.wolf_angry.growl}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_WOLF_ANGRY_GROWL = create("entity.wolf_angry.growl");

    /**
     * Key for {@code minecraft:entity.wolf_angry.hurt}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_WOLF_ANGRY_HURT = create("entity.wolf_angry.hurt");

    /**
     * Key for {@code minecraft:entity.wolf_angry.pant}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_WOLF_ANGRY_PANT = create("entity.wolf_angry.pant");

    /**
     * Key for {@code minecraft:entity.wolf_angry.whine}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_WOLF_ANGRY_WHINE = create("entity.wolf_angry.whine");

    /**
     * Key for {@code minecraft:entity.wolf_big.ambient}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_WOLF_BIG_AMBIENT = create("entity.wolf_big.ambient");

    /**
     * Key for {@code minecraft:entity.wolf_big.death}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_WOLF_BIG_DEATH = create("entity.wolf_big.death");

    /**
     * Key for {@code minecraft:entity.wolf_big.growl}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_WOLF_BIG_GROWL = create("entity.wolf_big.growl");

    /**
     * Key for {@code minecraft:entity.wolf_big.hurt}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_WOLF_BIG_HURT = create("entity.wolf_big.hurt");

    /**
     * Key for {@code minecraft:entity.wolf_big.pant}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_WOLF_BIG_PANT = create("entity.wolf_big.pant");

    /**
     * Key for {@code minecraft:entity.wolf_big.whine}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_WOLF_BIG_WHINE = create("entity.wolf_big.whine");

    /**
     * Key for {@code minecraft:entity.wolf_cute.ambient}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_WOLF_CUTE_AMBIENT = create("entity.wolf_cute.ambient");

    /**
     * Key for {@code minecraft:entity.wolf_cute.death}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_WOLF_CUTE_DEATH = create("entity.wolf_cute.death");

    /**
     * Key for {@code minecraft:entity.wolf_cute.growl}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_WOLF_CUTE_GROWL = create("entity.wolf_cute.growl");

    /**
     * Key for {@code minecraft:entity.wolf_cute.hurt}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_WOLF_CUTE_HURT = create("entity.wolf_cute.hurt");

    /**
     * Key for {@code minecraft:entity.wolf_cute.pant}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_WOLF_CUTE_PANT = create("entity.wolf_cute.pant");

    /**
     * Key for {@code minecraft:entity.wolf_cute.whine}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_WOLF_CUTE_WHINE = create("entity.wolf_cute.whine");

    /**
     * Key for {@code minecraft:entity.wolf_grumpy.ambient}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_WOLF_GRUMPY_AMBIENT = create("entity.wolf_grumpy.ambient");

    /**
     * Key for {@code minecraft:entity.wolf_grumpy.death}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_WOLF_GRUMPY_DEATH = create("entity.wolf_grumpy.death");

    /**
     * Key for {@code minecraft:entity.wolf_grumpy.growl}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_WOLF_GRUMPY_GROWL = create("entity.wolf_grumpy.growl");

    /**
     * Key for {@code minecraft:entity.wolf_grumpy.hurt}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_WOLF_GRUMPY_HURT = create("entity.wolf_grumpy.hurt");

    /**
     * Key for {@code minecraft:entity.wolf_grumpy.pant}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_WOLF_GRUMPY_PANT = create("entity.wolf_grumpy.pant");

    /**
     * Key for {@code minecraft:entity.wolf_grumpy.whine}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_WOLF_GRUMPY_WHINE = create("entity.wolf_grumpy.whine");

    /**
     * Key for {@code minecraft:entity.wolf_puglin.ambient}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_WOLF_PUGLIN_AMBIENT = create("entity.wolf_puglin.ambient");

    /**
     * Key for {@code minecraft:entity.wolf_puglin.death}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_WOLF_PUGLIN_DEATH = create("entity.wolf_puglin.death");

    /**
     * Key for {@code minecraft:entity.wolf_puglin.growl}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_WOLF_PUGLIN_GROWL = create("entity.wolf_puglin.growl");

    /**
     * Key for {@code minecraft:entity.wolf_puglin.hurt}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_WOLF_PUGLIN_HURT = create("entity.wolf_puglin.hurt");

    /**
     * Key for {@code minecraft:entity.wolf_puglin.pant}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_WOLF_PUGLIN_PANT = create("entity.wolf_puglin.pant");

    /**
     * Key for {@code minecraft:entity.wolf_puglin.whine}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_WOLF_PUGLIN_WHINE = create("entity.wolf_puglin.whine");

    /**
     * Key for {@code minecraft:entity.wolf_sad.ambient}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_WOLF_SAD_AMBIENT = create("entity.wolf_sad.ambient");

    /**
     * Key for {@code minecraft:entity.wolf_sad.death}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_WOLF_SAD_DEATH = create("entity.wolf_sad.death");

    /**
     * Key for {@code minecraft:entity.wolf_sad.growl}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_WOLF_SAD_GROWL = create("entity.wolf_sad.growl");

    /**
     * Key for {@code minecraft:entity.wolf_sad.hurt}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_WOLF_SAD_HURT = create("entity.wolf_sad.hurt");

    /**
     * Key for {@code minecraft:entity.wolf_sad.pant}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_WOLF_SAD_PANT = create("entity.wolf_sad.pant");

    /**
     * Key for {@code minecraft:entity.wolf_sad.whine}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_WOLF_SAD_WHINE = create("entity.wolf_sad.whine");

    /**
     * Key for {@code minecraft:entity.zoglin.ambient}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ZOGLIN_AMBIENT = create("entity.zoglin.ambient");

    /**
     * Key for {@code minecraft:entity.zoglin.angry}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ZOGLIN_ANGRY = create("entity.zoglin.angry");

    /**
     * Key for {@code minecraft:entity.zoglin.attack}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ZOGLIN_ATTACK = create("entity.zoglin.attack");

    /**
     * Key for {@code minecraft:entity.zoglin.death}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ZOGLIN_DEATH = create("entity.zoglin.death");

    /**
     * Key for {@code minecraft:entity.zoglin.hurt}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ZOGLIN_HURT = create("entity.zoglin.hurt");

    /**
     * Key for {@code minecraft:entity.zoglin.step}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ZOGLIN_STEP = create("entity.zoglin.step");

    /**
     * Key for {@code minecraft:entity.zombie.ambient}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ZOMBIE_AMBIENT = create("entity.zombie.ambient");

    /**
     * Key for {@code minecraft:entity.zombie.attack_iron_door}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ZOMBIE_ATTACK_IRON_DOOR = create("entity.zombie.attack_iron_door");

    /**
     * Key for {@code minecraft:entity.zombie.attack_wooden_door}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ZOMBIE_ATTACK_WOODEN_DOOR = create("entity.zombie.attack_wooden_door");

    /**
     * Key for {@code minecraft:entity.zombie.break_wooden_door}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ZOMBIE_BREAK_WOODEN_DOOR = create("entity.zombie.break_wooden_door");

    /**
     * Key for {@code minecraft:entity.zombie.converted_to_drowned}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ZOMBIE_CONVERTED_TO_DROWNED = create("entity.zombie.converted_to_drowned");

    /**
     * Key for {@code minecraft:entity.zombie.converted_to_frostbite}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ZOMBIE_CONVERTED_TO_FROSTBITE = create("entity.zombie.converted_to_frostbite");

    /**
     * Key for {@code minecraft:entity.zombie.death}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ZOMBIE_DEATH = create("entity.zombie.death");

    /**
     * Key for {@code minecraft:entity.zombie.destroy_egg}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ZOMBIE_DESTROY_EGG = create("entity.zombie.destroy_egg");

    /**
     * Key for {@code minecraft:entity.zombie.hurt}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ZOMBIE_HURT = create("entity.zombie.hurt");

    /**
     * Key for {@code minecraft:entity.zombie.infect}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ZOMBIE_INFECT = create("entity.zombie.infect");

    /**
     * Key for {@code minecraft:entity.zombie.step}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ZOMBIE_STEP = create("entity.zombie.step");

    /**
     * Key for {@code minecraft:entity.zombie_horse.ambient}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ZOMBIE_HORSE_AMBIENT = create("entity.zombie_horse.ambient");

    /**
     * Key for {@code minecraft:entity.zombie_horse.angry}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ZOMBIE_HORSE_ANGRY = create("entity.zombie_horse.angry");

    /**
     * Key for {@code minecraft:entity.zombie_horse.death}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ZOMBIE_HORSE_DEATH = create("entity.zombie_horse.death");

    /**
     * Key for {@code minecraft:entity.zombie_horse.eat}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ZOMBIE_HORSE_EAT = create("entity.zombie_horse.eat");

    /**
     * Key for {@code minecraft:entity.zombie_horse.hurt}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ZOMBIE_HORSE_HURT = create("entity.zombie_horse.hurt");

    /**
     * Key for {@code minecraft:entity.zombie_nautilus.ambient}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ZOMBIE_NAUTILUS_AMBIENT = create("entity.zombie_nautilus.ambient");

    /**
     * Key for {@code minecraft:entity.zombie_nautilus.ambient_land}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ZOMBIE_NAUTILUS_AMBIENT_LAND = create("entity.zombie_nautilus.ambient_land");

    /**
     * Key for {@code minecraft:entity.zombie_nautilus.dash}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ZOMBIE_NAUTILUS_DASH = create("entity.zombie_nautilus.dash");

    /**
     * Key for {@code minecraft:entity.zombie_nautilus.dash_land}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ZOMBIE_NAUTILUS_DASH_LAND = create("entity.zombie_nautilus.dash_land");

    /**
     * Key for {@code minecraft:entity.zombie_nautilus.dash_ready}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ZOMBIE_NAUTILUS_DASH_READY = create("entity.zombie_nautilus.dash_ready");

    /**
     * Key for {@code minecraft:entity.zombie_nautilus.dash_ready_land}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ZOMBIE_NAUTILUS_DASH_READY_LAND = create("entity.zombie_nautilus.dash_ready_land");

    /**
     * Key for {@code minecraft:entity.zombie_nautilus.death}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ZOMBIE_NAUTILUS_DEATH = create("entity.zombie_nautilus.death");

    /**
     * Key for {@code minecraft:entity.zombie_nautilus.death_land}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ZOMBIE_NAUTILUS_DEATH_LAND = create("entity.zombie_nautilus.death_land");

    /**
     * Key for {@code minecraft:entity.zombie_nautilus.eat}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ZOMBIE_NAUTILUS_EAT = create("entity.zombie_nautilus.eat");

    /**
     * Key for {@code minecraft:entity.zombie_nautilus.hurt}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ZOMBIE_NAUTILUS_HURT = create("entity.zombie_nautilus.hurt");

    /**
     * Key for {@code minecraft:entity.zombie_nautilus.hurt_land}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ZOMBIE_NAUTILUS_HURT_LAND = create("entity.zombie_nautilus.hurt_land");

    /**
     * Key for {@code minecraft:entity.zombie_nautilus.riding}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ZOMBIE_NAUTILUS_RIDING = create("entity.zombie_nautilus.riding");

    /**
     * Key for {@code minecraft:entity.zombie_nautilus.swim}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ZOMBIE_NAUTILUS_SWIM = create("entity.zombie_nautilus.swim");

    /**
     * Key for {@code minecraft:entity.zombie_villager.ambient}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ZOMBIE_VILLAGER_AMBIENT = create("entity.zombie_villager.ambient");

    /**
     * Key for {@code minecraft:entity.zombie_villager.converted}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ZOMBIE_VILLAGER_CONVERTED = create("entity.zombie_villager.converted");

    /**
     * Key for {@code minecraft:entity.zombie_villager.cure}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ZOMBIE_VILLAGER_CURE = create("entity.zombie_villager.cure");

    /**
     * Key for {@code minecraft:entity.zombie_villager.death}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ZOMBIE_VILLAGER_DEATH = create("entity.zombie_villager.death");

    /**
     * Key for {@code minecraft:entity.zombie_villager.hurt}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ZOMBIE_VILLAGER_HURT = create("entity.zombie_villager.hurt");

    /**
     * Key for {@code minecraft:entity.zombie_villager.step}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ZOMBIE_VILLAGER_STEP = create("entity.zombie_villager.step");

    /**
     * Key for {@code minecraft:entity.zombified_piglin.ambient}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ZOMBIFIED_PIGLIN_AMBIENT = create("entity.zombified_piglin.ambient");

    /**
     * Key for {@code minecraft:entity.zombified_piglin.angry}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ZOMBIFIED_PIGLIN_ANGRY = create("entity.zombified_piglin.angry");

    /**
     * Key for {@code minecraft:entity.zombified_piglin.death}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ZOMBIFIED_PIGLIN_DEATH = create("entity.zombified_piglin.death");

    /**
     * Key for {@code minecraft:entity.zombified_piglin.hurt}.
     */
    public static final TypedKey<SoundEventDefinition> ENTITY_ZOMBIFIED_PIGLIN_HURT = create("entity.zombified_piglin.hurt");

    /**
     * Key for {@code minecraft:event.mob_effect.bad_omen}.
     */
    public static final TypedKey<SoundEventDefinition> EVENT_MOB_EFFECT_BAD_OMEN = create("event.mob_effect.bad_omen");

    /**
     * Key for {@code minecraft:event.mob_effect.freezing}.
     */
    public static final TypedKey<SoundEventDefinition> EVENT_MOB_EFFECT_FREEZING = create("event.mob_effect.freezing");

    /**
     * Key for {@code minecraft:event.mob_effect.raid_omen}.
     */
    public static final TypedKey<SoundEventDefinition> EVENT_MOB_EFFECT_RAID_OMEN = create("event.mob_effect.raid_omen");

    /**
     * Key for {@code minecraft:event.mob_effect.trial_omen}.
     */
    public static final TypedKey<SoundEventDefinition> EVENT_MOB_EFFECT_TRIAL_OMEN = create("event.mob_effect.trial_omen");

    /**
     * Key for {@code minecraft:event.raid.horn}.
     */
    public static final TypedKey<SoundEventDefinition> EVENT_RAID_HORN = create("event.raid.horn");

    /**
     * Key for {@code minecraft:item.armor.equip_chain}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_ARMOR_EQUIP_CHAIN = create("item.armor.equip_chain");

    /**
     * Key for {@code minecraft:item.armor.equip_copper}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_ARMOR_EQUIP_COPPER = create("item.armor.equip_copper");

    /**
     * Key for {@code minecraft:item.armor.equip_diamond}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_ARMOR_EQUIP_DIAMOND = create("item.armor.equip_diamond");

    /**
     * Key for {@code minecraft:item.armor.equip_elytra}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_ARMOR_EQUIP_ELYTRA = create("item.armor.equip_elytra");

    /**
     * Key for {@code minecraft:item.armor.equip_generic}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_ARMOR_EQUIP_GENERIC = create("item.armor.equip_generic");

    /**
     * Key for {@code minecraft:item.armor.equip_gold}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_ARMOR_EQUIP_GOLD = create("item.armor.equip_gold");

    /**
     * Key for {@code minecraft:item.armor.equip_iron}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_ARMOR_EQUIP_IRON = create("item.armor.equip_iron");

    /**
     * Key for {@code minecraft:item.armor.equip_leather}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_ARMOR_EQUIP_LEATHER = create("item.armor.equip_leather");

    /**
     * Key for {@code minecraft:item.armor.equip_nautilus}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_ARMOR_EQUIP_NAUTILUS = create("item.armor.equip_nautilus");

    /**
     * Key for {@code minecraft:item.armor.equip_netherite}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_ARMOR_EQUIP_NETHERITE = create("item.armor.equip_netherite");

    /**
     * Key for {@code minecraft:item.armor.equip_turtle}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_ARMOR_EQUIP_TURTLE = create("item.armor.equip_turtle");

    /**
     * Key for {@code minecraft:item.armor.equip_wolf}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_ARMOR_EQUIP_WOLF = create("item.armor.equip_wolf");

    /**
     * Key for {@code minecraft:item.armor.unequip_nautilus}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_ARMOR_UNEQUIP_NAUTILUS = create("item.armor.unequip_nautilus");

    /**
     * Key for {@code minecraft:item.armor.unequip_wolf}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_ARMOR_UNEQUIP_WOLF = create("item.armor.unequip_wolf");

    /**
     * Key for {@code minecraft:item.axe.scrape}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_AXE_SCRAPE = create("item.axe.scrape");

    /**
     * Key for {@code minecraft:item.axe.strip}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_AXE_STRIP = create("item.axe.strip");

    /**
     * Key for {@code minecraft:item.axe.wax_off}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_AXE_WAX_OFF = create("item.axe.wax_off");

    /**
     * Key for {@code minecraft:item.bone_meal.use}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_BONE_MEAL_USE = create("item.bone_meal.use");

    /**
     * Key for {@code minecraft:item.book.page_turn}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_BOOK_PAGE_TURN = create("item.book.page_turn");

    /**
     * Key for {@code minecraft:item.book.put}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_BOOK_PUT = create("item.book.put");

    /**
     * Key for {@code minecraft:item.bottle.empty}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_BOTTLE_EMPTY = create("item.bottle.empty");

    /**
     * Key for {@code minecraft:item.bottle.fill}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_BOTTLE_FILL = create("item.bottle.fill");

    /**
     * Key for {@code minecraft:item.bottle.fill_dragonbreath}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_BOTTLE_FILL_DRAGONBREATH = create("item.bottle.fill_dragonbreath");

    /**
     * Key for {@code minecraft:item.brush.brushing.generic}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_BRUSH_BRUSHING_GENERIC = create("item.brush.brushing.generic");

    /**
     * Key for {@code minecraft:item.brush.brushing.gravel}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_BRUSH_BRUSHING_GRAVEL = create("item.brush.brushing.gravel");

    /**
     * Key for {@code minecraft:item.brush.brushing.gravel.complete}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_BRUSH_BRUSHING_GRAVEL_COMPLETE = create("item.brush.brushing.gravel.complete");

    /**
     * Key for {@code minecraft:item.brush.brushing.sand}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_BRUSH_BRUSHING_SAND = create("item.brush.brushing.sand");

    /**
     * Key for {@code minecraft:item.brush.brushing.sand.complete}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_BRUSH_BRUSHING_SAND_COMPLETE = create("item.brush.brushing.sand.complete");

    /**
     * Key for {@code minecraft:item.bucket.empty}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_BUCKET_EMPTY = create("item.bucket.empty");

    /**
     * Key for {@code minecraft:item.bucket.empty_axolotl}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_BUCKET_EMPTY_AXOLOTL = create("item.bucket.empty_axolotl");

    /**
     * Key for {@code minecraft:item.bucket.empty_fish}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_BUCKET_EMPTY_FISH = create("item.bucket.empty_fish");

    /**
     * Key for {@code minecraft:item.bucket.empty_lava}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_BUCKET_EMPTY_LAVA = create("item.bucket.empty_lava");

    /**
     * Key for {@code minecraft:item.bucket.empty_powder_snow}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_BUCKET_EMPTY_POWDER_SNOW = create("item.bucket.empty_powder_snow");

    /**
     * Key for {@code minecraft:item.bucket.empty_sulfur_cube}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_BUCKET_EMPTY_SULFUR_CUBE = create("item.bucket.empty_sulfur_cube");

    /**
     * Key for {@code minecraft:item.bucket.empty_tadpole}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_BUCKET_EMPTY_TADPOLE = create("item.bucket.empty_tadpole");

    /**
     * Key for {@code minecraft:item.bucket.fill}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_BUCKET_FILL = create("item.bucket.fill");

    /**
     * Key for {@code minecraft:item.bucket.fill_axolotl}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_BUCKET_FILL_AXOLOTL = create("item.bucket.fill_axolotl");

    /**
     * Key for {@code minecraft:item.bucket.fill_fish}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_BUCKET_FILL_FISH = create("item.bucket.fill_fish");

    /**
     * Key for {@code minecraft:item.bucket.fill_lava}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_BUCKET_FILL_LAVA = create("item.bucket.fill_lava");

    /**
     * Key for {@code minecraft:item.bucket.fill_powder_snow}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_BUCKET_FILL_POWDER_SNOW = create("item.bucket.fill_powder_snow");

    /**
     * Key for {@code minecraft:item.bucket.fill_sulfur_cube}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_BUCKET_FILL_SULFUR_CUBE = create("item.bucket.fill_sulfur_cube");

    /**
     * Key for {@code minecraft:item.bucket.fill_tadpole}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_BUCKET_FILL_TADPOLE = create("item.bucket.fill_tadpole");

    /**
     * Key for {@code minecraft:item.bundle.drop_contents}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_BUNDLE_DROP_CONTENTS = create("item.bundle.drop_contents");

    /**
     * Key for {@code minecraft:item.bundle.insert}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_BUNDLE_INSERT = create("item.bundle.insert");

    /**
     * Key for {@code minecraft:item.bundle.insert_fail}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_BUNDLE_INSERT_FAIL = create("item.bundle.insert_fail");

    /**
     * Key for {@code minecraft:item.bundle.remove_one}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_BUNDLE_REMOVE_ONE = create("item.bundle.remove_one");

    /**
     * Key for {@code minecraft:item.chorus_fruit.teleport}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_CHORUS_FRUIT_TELEPORT = create("item.chorus_fruit.teleport");

    /**
     * Key for {@code minecraft:item.crop.plant}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_CROP_PLANT = create("item.crop.plant");

    /**
     * Key for {@code minecraft:item.crossbow.hit}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_CROSSBOW_HIT = create("item.crossbow.hit");

    /**
     * Key for {@code minecraft:item.crossbow.loading_end}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_CROSSBOW_LOADING_END = create("item.crossbow.loading_end");

    /**
     * Key for {@code minecraft:item.crossbow.loading_middle}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_CROSSBOW_LOADING_MIDDLE = create("item.crossbow.loading_middle");

    /**
     * Key for {@code minecraft:item.crossbow.loading_start}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_CROSSBOW_LOADING_START = create("item.crossbow.loading_start");

    /**
     * Key for {@code minecraft:item.crossbow.quick_charge_1}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_CROSSBOW_QUICK_CHARGE_1 = create("item.crossbow.quick_charge_1");

    /**
     * Key for {@code minecraft:item.crossbow.quick_charge_2}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_CROSSBOW_QUICK_CHARGE_2 = create("item.crossbow.quick_charge_2");

    /**
     * Key for {@code minecraft:item.crossbow.quick_charge_3}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_CROSSBOW_QUICK_CHARGE_3 = create("item.crossbow.quick_charge_3");

    /**
     * Key for {@code minecraft:item.crossbow.shoot}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_CROSSBOW_SHOOT = create("item.crossbow.shoot");

    /**
     * Key for {@code minecraft:item.dye.use}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_DYE_USE = create("item.dye.use");

    /**
     * Key for {@code minecraft:item.elytra.flying}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_ELYTRA_FLYING = create("item.elytra.flying");

    /**
     * Key for {@code minecraft:item.firecharge.use}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_FIRECHARGE_USE = create("item.firecharge.use");

    /**
     * Key for {@code minecraft:item.flintandsteel.use}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_FLINTANDSTEEL_USE = create("item.flintandsteel.use");

    /**
     * Key for {@code minecraft:item.glow_ink_sac.use}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_GLOW_INK_SAC_USE = create("item.glow_ink_sac.use");

    /**
     * Key for {@code minecraft:item.goat_horn.sound.0}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_GOAT_HORN_SOUND_0 = create("item.goat_horn.sound.0");

    /**
     * Key for {@code minecraft:item.goat_horn.sound.1}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_GOAT_HORN_SOUND_1 = create("item.goat_horn.sound.1");

    /**
     * Key for {@code minecraft:item.goat_horn.sound.2}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_GOAT_HORN_SOUND_2 = create("item.goat_horn.sound.2");

    /**
     * Key for {@code minecraft:item.goat_horn.sound.3}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_GOAT_HORN_SOUND_3 = create("item.goat_horn.sound.3");

    /**
     * Key for {@code minecraft:item.goat_horn.sound.4}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_GOAT_HORN_SOUND_4 = create("item.goat_horn.sound.4");

    /**
     * Key for {@code minecraft:item.goat_horn.sound.5}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_GOAT_HORN_SOUND_5 = create("item.goat_horn.sound.5");

    /**
     * Key for {@code minecraft:item.goat_horn.sound.6}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_GOAT_HORN_SOUND_6 = create("item.goat_horn.sound.6");

    /**
     * Key for {@code minecraft:item.goat_horn.sound.7}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_GOAT_HORN_SOUND_7 = create("item.goat_horn.sound.7");

    /**
     * Key for {@code minecraft:item.golden_dandelion.unuse}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_GOLDEN_DANDELION_UNUSE = create("item.golden_dandelion.unuse");

    /**
     * Key for {@code minecraft:item.golden_dandelion.use}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_GOLDEN_DANDELION_USE = create("item.golden_dandelion.use");

    /**
     * Key for {@code minecraft:item.hoe.till}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_HOE_TILL = create("item.hoe.till");

    /**
     * Key for {@code minecraft:item.honey_bottle.drink}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_HONEY_BOTTLE_DRINK = create("item.honey_bottle.drink");

    /**
     * Key for {@code minecraft:item.honeycomb.wax_on}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_HONEYCOMB_WAX_ON = create("item.honeycomb.wax_on");

    /**
     * Key for {@code minecraft:item.horse_armor.unequip}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_HORSE_ARMOR_UNEQUIP = create("item.horse_armor.unequip");

    /**
     * Key for {@code minecraft:item.ink_sac.use}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_INK_SAC_USE = create("item.ink_sac.use");

    /**
     * Key for {@code minecraft:item.lead.break}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_LEAD_BREAK = create("item.lead.break");

    /**
     * Key for {@code minecraft:item.lead.tied}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_LEAD_TIED = create("item.lead.tied");

    /**
     * Key for {@code minecraft:item.lead.untied}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_LEAD_UNTIED = create("item.lead.untied");

    /**
     * Key for {@code minecraft:item.llama_carpet.unequip}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_LLAMA_CARPET_UNEQUIP = create("item.llama_carpet.unequip");

    /**
     * Key for {@code minecraft:item.lodestone_compass.lock}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_LODESTONE_COMPASS_LOCK = create("item.lodestone_compass.lock");

    /**
     * Key for {@code minecraft:item.mace.smash_air}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_MACE_SMASH_AIR = create("item.mace.smash_air");

    /**
     * Key for {@code minecraft:item.mace.smash_ground}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_MACE_SMASH_GROUND = create("item.mace.smash_ground");

    /**
     * Key for {@code minecraft:item.mace.smash_ground_heavy}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_MACE_SMASH_GROUND_HEAVY = create("item.mace.smash_ground_heavy");

    /**
     * Key for {@code minecraft:item.nautilus_saddle_equip}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_NAUTILUS_SADDLE_EQUIP = create("item.nautilus_saddle_equip");

    /**
     * Key for {@code minecraft:item.nautilus_saddle_underwater_equip}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_NAUTILUS_SADDLE_UNDERWATER_EQUIP = create("item.nautilus_saddle_underwater_equip");

    /**
     * Key for {@code minecraft:item.nether_wart.plant}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_NETHER_WART_PLANT = create("item.nether_wart.plant");

    /**
     * Key for {@code minecraft:item.ominous_bottle.dispose}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_OMINOUS_BOTTLE_DISPOSE = create("item.ominous_bottle.dispose");

    /**
     * Key for {@code minecraft:item.saddle.unequip}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_SADDLE_UNEQUIP = create("item.saddle.unequip");

    /**
     * Key for {@code minecraft:item.shears.snip}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_SHEARS_SNIP = create("item.shears.snip");

    /**
     * Key for {@code minecraft:item.shield.block}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_SHIELD_BLOCK = create("item.shield.block");

    /**
     * Key for {@code minecraft:item.shield.break}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_SHIELD_BREAK = create("item.shield.break");

    /**
     * Key for {@code minecraft:item.shovel.flatten}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_SHOVEL_FLATTEN = create("item.shovel.flatten");

    /**
     * Key for {@code minecraft:item.spear.attack}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_SPEAR_ATTACK = create("item.spear.attack");

    /**
     * Key for {@code minecraft:item.spear.hit}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_SPEAR_HIT = create("item.spear.hit");

    /**
     * Key for {@code minecraft:item.spear.lunge_1}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_SPEAR_LUNGE_1 = create("item.spear.lunge_1");

    /**
     * Key for {@code minecraft:item.spear.lunge_2}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_SPEAR_LUNGE_2 = create("item.spear.lunge_2");

    /**
     * Key for {@code minecraft:item.spear.lunge_3}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_SPEAR_LUNGE_3 = create("item.spear.lunge_3");

    /**
     * Key for {@code minecraft:item.spear.use}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_SPEAR_USE = create("item.spear.use");

    /**
     * Key for {@code minecraft:item.spear_wood.attack}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_SPEAR_WOOD_ATTACK = create("item.spear_wood.attack");

    /**
     * Key for {@code minecraft:item.spear_wood.hit}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_SPEAR_WOOD_HIT = create("item.spear_wood.hit");

    /**
     * Key for {@code minecraft:item.spear_wood.use}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_SPEAR_WOOD_USE = create("item.spear_wood.use");

    /**
     * Key for {@code minecraft:item.spyglass.stop_using}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_SPYGLASS_STOP_USING = create("item.spyglass.stop_using");

    /**
     * Key for {@code minecraft:item.spyglass.use}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_SPYGLASS_USE = create("item.spyglass.use");

    /**
     * Key for {@code minecraft:item.totem.use}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_TOTEM_USE = create("item.totem.use");

    /**
     * Key for {@code minecraft:item.trident.hit}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_TRIDENT_HIT = create("item.trident.hit");

    /**
     * Key for {@code minecraft:item.trident.hit_ground}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_TRIDENT_HIT_GROUND = create("item.trident.hit_ground");

    /**
     * Key for {@code minecraft:item.trident.return}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_TRIDENT_RETURN = create("item.trident.return");

    /**
     * Key for {@code minecraft:item.trident.riptide_1}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_TRIDENT_RIPTIDE_1 = create("item.trident.riptide_1");

    /**
     * Key for {@code minecraft:item.trident.riptide_2}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_TRIDENT_RIPTIDE_2 = create("item.trident.riptide_2");

    /**
     * Key for {@code minecraft:item.trident.riptide_3}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_TRIDENT_RIPTIDE_3 = create("item.trident.riptide_3");

    /**
     * Key for {@code minecraft:item.trident.throw}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_TRIDENT_THROW = create("item.trident.throw");

    /**
     * Key for {@code minecraft:item.trident.thunder}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_TRIDENT_THUNDER = create("item.trident.thunder");

    /**
     * Key for {@code minecraft:item.wolf_armor.break}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_WOLF_ARMOR_BREAK = create("item.wolf_armor.break");

    /**
     * Key for {@code minecraft:item.wolf_armor.crack}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_WOLF_ARMOR_CRACK = create("item.wolf_armor.crack");

    /**
     * Key for {@code minecraft:item.wolf_armor.damage}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_WOLF_ARMOR_DAMAGE = create("item.wolf_armor.damage");

    /**
     * Key for {@code minecraft:item.wolf_armor.repair}.
     */
    public static final TypedKey<SoundEventDefinition> ITEM_WOLF_ARMOR_REPAIR = create("item.wolf_armor.repair");

    /**
     * Key for {@code minecraft:music.creative}.
     */
    public static final TypedKey<SoundEventDefinition> MUSIC_CREATIVE = create("music.creative");

    /**
     * Key for {@code minecraft:music.credits}.
     */
    public static final TypedKey<SoundEventDefinition> MUSIC_CREDITS = create("music.credits");

    /**
     * Key for {@code minecraft:music.dragon}.
     */
    public static final TypedKey<SoundEventDefinition> MUSIC_DRAGON = create("music.dragon");

    /**
     * Key for {@code minecraft:music.end}.
     */
    public static final TypedKey<SoundEventDefinition> MUSIC_END = create("music.end");

    /**
     * Key for {@code minecraft:music.game}.
     */
    public static final TypedKey<SoundEventDefinition> MUSIC_GAME = create("music.game");

    /**
     * Key for {@code minecraft:music.menu}.
     */
    public static final TypedKey<SoundEventDefinition> MUSIC_MENU = create("music.menu");

    /**
     * Key for {@code minecraft:music.nether.basalt_deltas}.
     */
    public static final TypedKey<SoundEventDefinition> MUSIC_NETHER_BASALT_DELTAS = create("music.nether.basalt_deltas");

    /**
     * Key for {@code minecraft:music.nether.crimson_forest}.
     */
    public static final TypedKey<SoundEventDefinition> MUSIC_NETHER_CRIMSON_FOREST = create("music.nether.crimson_forest");

    /**
     * Key for {@code minecraft:music.nether.nether_wastes}.
     */
    public static final TypedKey<SoundEventDefinition> MUSIC_NETHER_NETHER_WASTES = create("music.nether.nether_wastes");

    /**
     * Key for {@code minecraft:music.nether.soul_sand_valley}.
     */
    public static final TypedKey<SoundEventDefinition> MUSIC_NETHER_SOUL_SAND_VALLEY = create("music.nether.soul_sand_valley");

    /**
     * Key for {@code minecraft:music.nether.warped_forest}.
     */
    public static final TypedKey<SoundEventDefinition> MUSIC_NETHER_WARPED_FOREST = create("music.nether.warped_forest");

    /**
     * Key for {@code minecraft:music.overworld.badlands}.
     */
    public static final TypedKey<SoundEventDefinition> MUSIC_OVERWORLD_BADLANDS = create("music.overworld.badlands");

    /**
     * Key for {@code minecraft:music.overworld.bamboo_jungle}.
     */
    public static final TypedKey<SoundEventDefinition> MUSIC_OVERWORLD_BAMBOO_JUNGLE = create("music.overworld.bamboo_jungle");

    /**
     * Key for {@code minecraft:music.overworld.cherry_grove}.
     */
    public static final TypedKey<SoundEventDefinition> MUSIC_OVERWORLD_CHERRY_GROVE = create("music.overworld.cherry_grove");

    /**
     * Key for {@code minecraft:music.overworld.deep_dark}.
     */
    public static final TypedKey<SoundEventDefinition> MUSIC_OVERWORLD_DEEP_DARK = create("music.overworld.deep_dark");

    /**
     * Key for {@code minecraft:music.overworld.desert}.
     */
    public static final TypedKey<SoundEventDefinition> MUSIC_OVERWORLD_DESERT = create("music.overworld.desert");

    /**
     * Key for {@code minecraft:music.overworld.dripstone_caves}.
     */
    public static final TypedKey<SoundEventDefinition> MUSIC_OVERWORLD_DRIPSTONE_CAVES = create("music.overworld.dripstone_caves");

    /**
     * Key for {@code minecraft:music.overworld.flower_forest}.
     */
    public static final TypedKey<SoundEventDefinition> MUSIC_OVERWORLD_FLOWER_FOREST = create("music.overworld.flower_forest");

    /**
     * Key for {@code minecraft:music.overworld.forest}.
     */
    public static final TypedKey<SoundEventDefinition> MUSIC_OVERWORLD_FOREST = create("music.overworld.forest");

    /**
     * Key for {@code minecraft:music.overworld.frozen_peaks}.
     */
    public static final TypedKey<SoundEventDefinition> MUSIC_OVERWORLD_FROZEN_PEAKS = create("music.overworld.frozen_peaks");

    /**
     * Key for {@code minecraft:music.overworld.grove}.
     */
    public static final TypedKey<SoundEventDefinition> MUSIC_OVERWORLD_GROVE = create("music.overworld.grove");

    /**
     * Key for {@code minecraft:music.overworld.jagged_peaks}.
     */
    public static final TypedKey<SoundEventDefinition> MUSIC_OVERWORLD_JAGGED_PEAKS = create("music.overworld.jagged_peaks");

    /**
     * Key for {@code minecraft:music.overworld.jungle}.
     */
    public static final TypedKey<SoundEventDefinition> MUSIC_OVERWORLD_JUNGLE = create("music.overworld.jungle");

    /**
     * Key for {@code minecraft:music.overworld.lush_caves}.
     */
    public static final TypedKey<SoundEventDefinition> MUSIC_OVERWORLD_LUSH_CAVES = create("music.overworld.lush_caves");

    /**
     * Key for {@code minecraft:music.overworld.meadow}.
     */
    public static final TypedKey<SoundEventDefinition> MUSIC_OVERWORLD_MEADOW = create("music.overworld.meadow");

    /**
     * Key for {@code minecraft:music.overworld.old_growth_taiga}.
     */
    public static final TypedKey<SoundEventDefinition> MUSIC_OVERWORLD_OLD_GROWTH_TAIGA = create("music.overworld.old_growth_taiga");

    /**
     * Key for {@code minecraft:music.overworld.snowy_slopes}.
     */
    public static final TypedKey<SoundEventDefinition> MUSIC_OVERWORLD_SNOWY_SLOPES = create("music.overworld.snowy_slopes");

    /**
     * Key for {@code minecraft:music.overworld.sparse_jungle}.
     */
    public static final TypedKey<SoundEventDefinition> MUSIC_OVERWORLD_SPARSE_JUNGLE = create("music.overworld.sparse_jungle");

    /**
     * Key for {@code minecraft:music.overworld.stony_peaks}.
     */
    public static final TypedKey<SoundEventDefinition> MUSIC_OVERWORLD_STONY_PEAKS = create("music.overworld.stony_peaks");

    /**
     * Key for {@code minecraft:music.overworld.sulfur_caves}.
     */
    public static final TypedKey<SoundEventDefinition> MUSIC_OVERWORLD_SULFUR_CAVES = create("music.overworld.sulfur_caves");

    /**
     * Key for {@code minecraft:music.overworld.swamp}.
     */
    public static final TypedKey<SoundEventDefinition> MUSIC_OVERWORLD_SWAMP = create("music.overworld.swamp");

    /**
     * Key for {@code minecraft:music.under_water}.
     */
    public static final TypedKey<SoundEventDefinition> MUSIC_UNDER_WATER = create("music.under_water");

    /**
     * Key for {@code minecraft:music_disc.11}.
     */
    public static final TypedKey<SoundEventDefinition> MUSIC_DISC_11 = create("music_disc.11");

    /**
     * Key for {@code minecraft:music_disc.13}.
     */
    public static final TypedKey<SoundEventDefinition> MUSIC_DISC_13 = create("music_disc.13");

    /**
     * Key for {@code minecraft:music_disc.5}.
     */
    public static final TypedKey<SoundEventDefinition> MUSIC_DISC_5 = create("music_disc.5");

    /**
     * Key for {@code minecraft:music_disc.blocks}.
     */
    public static final TypedKey<SoundEventDefinition> MUSIC_DISC_BLOCKS = create("music_disc.blocks");

    /**
     * Key for {@code minecraft:music_disc.bounce}.
     */
    public static final TypedKey<SoundEventDefinition> MUSIC_DISC_BOUNCE = create("music_disc.bounce");

    /**
     * Key for {@code minecraft:music_disc.cat}.
     */
    public static final TypedKey<SoundEventDefinition> MUSIC_DISC_CAT = create("music_disc.cat");

    /**
     * Key for {@code minecraft:music_disc.chirp}.
     */
    public static final TypedKey<SoundEventDefinition> MUSIC_DISC_CHIRP = create("music_disc.chirp");

    /**
     * Key for {@code minecraft:music_disc.creator}.
     */
    public static final TypedKey<SoundEventDefinition> MUSIC_DISC_CREATOR = create("music_disc.creator");

    /**
     * Key for {@code minecraft:music_disc.creator_music_box}.
     */
    public static final TypedKey<SoundEventDefinition> MUSIC_DISC_CREATOR_MUSIC_BOX = create("music_disc.creator_music_box");

    /**
     * Key for {@code minecraft:music_disc.far}.
     */
    public static final TypedKey<SoundEventDefinition> MUSIC_DISC_FAR = create("music_disc.far");

    /**
     * Key for {@code minecraft:music_disc.flurry}.
     */
    public static final TypedKey<SoundEventDefinition> MUSIC_DISC_FLURRY = create("music_disc.flurry");

    /**
     * Key for {@code minecraft:music_disc.lava_chicken}.
     */
    public static final TypedKey<SoundEventDefinition> MUSIC_DISC_LAVA_CHICKEN = create("music_disc.lava_chicken");

    /**
     * Key for {@code minecraft:music_disc.mall}.
     */
    public static final TypedKey<SoundEventDefinition> MUSIC_DISC_MALL = create("music_disc.mall");

    /**
     * Key for {@code minecraft:music_disc.mellohi}.
     */
    public static final TypedKey<SoundEventDefinition> MUSIC_DISC_MELLOHI = create("music_disc.mellohi");

    /**
     * Key for {@code minecraft:music_disc.otherside}.
     */
    public static final TypedKey<SoundEventDefinition> MUSIC_DISC_OTHERSIDE = create("music_disc.otherside");

    /**
     * Key for {@code minecraft:music_disc.pigstep}.
     */
    public static final TypedKey<SoundEventDefinition> MUSIC_DISC_PIGSTEP = create("music_disc.pigstep");

    /**
     * Key for {@code minecraft:music_disc.precipice}.
     */
    public static final TypedKey<SoundEventDefinition> MUSIC_DISC_PRECIPICE = create("music_disc.precipice");

    /**
     * Key for {@code minecraft:music_disc.relic}.
     */
    public static final TypedKey<SoundEventDefinition> MUSIC_DISC_RELIC = create("music_disc.relic");

    /**
     * Key for {@code minecraft:music_disc.stal}.
     */
    public static final TypedKey<SoundEventDefinition> MUSIC_DISC_STAL = create("music_disc.stal");

    /**
     * Key for {@code minecraft:music_disc.strad}.
     */
    public static final TypedKey<SoundEventDefinition> MUSIC_DISC_STRAD = create("music_disc.strad");

    /**
     * Key for {@code minecraft:music_disc.tears}.
     */
    public static final TypedKey<SoundEventDefinition> MUSIC_DISC_TEARS = create("music_disc.tears");

    /**
     * Key for {@code minecraft:music_disc.wait}.
     */
    public static final TypedKey<SoundEventDefinition> MUSIC_DISC_WAIT = create("music_disc.wait");

    /**
     * Key for {@code minecraft:music_disc.ward}.
     */
    public static final TypedKey<SoundEventDefinition> MUSIC_DISC_WARD = create("music_disc.ward");

    /**
     * Key for {@code minecraft:particle.soul_escape}.
     */
    public static final TypedKey<SoundEventDefinition> PARTICLE_SOUL_ESCAPE = create("particle.soul_escape");

    /**
     * Key for {@code minecraft:ui.button.click}.
     */
    public static final TypedKey<SoundEventDefinition> UI_BUTTON_CLICK = create("ui.button.click");

    /**
     * Key for {@code minecraft:ui.cartography_table.take_result}.
     */
    public static final TypedKey<SoundEventDefinition> UI_CARTOGRAPHY_TABLE_TAKE_RESULT = create("ui.cartography_table.take_result");

    /**
     * Key for {@code minecraft:ui.hud.bubble_pop}.
     */
    public static final TypedKey<SoundEventDefinition> UI_HUD_BUBBLE_POP = create("ui.hud.bubble_pop");

    /**
     * Key for {@code minecraft:ui.loom.select_pattern}.
     */
    public static final TypedKey<SoundEventDefinition> UI_LOOM_SELECT_PATTERN = create("ui.loom.select_pattern");

    /**
     * Key for {@code minecraft:ui.loom.take_result}.
     */
    public static final TypedKey<SoundEventDefinition> UI_LOOM_TAKE_RESULT = create("ui.loom.take_result");

    /**
     * Key for {@code minecraft:ui.stonecutter.select_recipe}.
     */
    public static final TypedKey<SoundEventDefinition> UI_STONECUTTER_SELECT_RECIPE = create("ui.stonecutter.select_recipe");

    /**
     * Key for {@code minecraft:ui.stonecutter.take_result}.
     */
    public static final TypedKey<SoundEventDefinition> UI_STONECUTTER_TAKE_RESULT = create("ui.stonecutter.take_result");

    /**
     * Key for {@code minecraft:ui.toast.challenge_complete}.
     */
    public static final TypedKey<SoundEventDefinition> UI_TOAST_CHALLENGE_COMPLETE = create("ui.toast.challenge_complete");

    /**
     * Key for {@code minecraft:ui.toast.in}.
     */
    public static final TypedKey<SoundEventDefinition> UI_TOAST_IN = create("ui.toast.in");

    /**
     * Key for {@code minecraft:ui.toast.out}.
     */
    public static final TypedKey<SoundEventDefinition> UI_TOAST_OUT = create("ui.toast.out");

    /**
     * Key for {@code minecraft:weather.end_flash}.
     */
    public static final TypedKey<SoundEventDefinition> WEATHER_END_FLASH = create("weather.end_flash");

    /**
     * Key for {@code minecraft:weather.rain}.
     */
    public static final TypedKey<SoundEventDefinition> WEATHER_RAIN = create("weather.rain");

    /**
     * Key for {@code minecraft:weather.rain.above}.
     */
    public static final TypedKey<SoundEventDefinition> WEATHER_RAIN_ABOVE = create("weather.rain.above");

    private static final List<TypedKey<SoundEventDefinition>> VALUES = List.of(
        AMBIENT_BASALT_DELTAS_ADDITIONS,
        AMBIENT_BASALT_DELTAS_LOOP,
        AMBIENT_BASALT_DELTAS_MOOD,
        AMBIENT_CAVE,
        AMBIENT_CRIMSON_FOREST_ADDITIONS,
        AMBIENT_CRIMSON_FOREST_LOOP,
        AMBIENT_CRIMSON_FOREST_MOOD,
        AMBIENT_NETHER_WASTES_ADDITIONS,
        AMBIENT_NETHER_WASTES_LOOP,
        AMBIENT_NETHER_WASTES_MOOD,
        AMBIENT_SOUL_SAND_VALLEY_ADDITIONS,
        AMBIENT_SOUL_SAND_VALLEY_LOOP,
        AMBIENT_SOUL_SAND_VALLEY_MOOD,
        AMBIENT_UNDERWATER_ENTER,
        AMBIENT_UNDERWATER_EXIT,
        AMBIENT_UNDERWATER_LOOP,
        AMBIENT_UNDERWATER_LOOP_ADDITIONS,
        AMBIENT_UNDERWATER_LOOP_ADDITIONS_RARE,
        AMBIENT_UNDERWATER_LOOP_ADDITIONS_ULTRA_RARE,
        AMBIENT_WARPED_FOREST_ADDITIONS,
        AMBIENT_WARPED_FOREST_LOOP,
        AMBIENT_WARPED_FOREST_MOOD,
        BLOCK_AMETHYST_BLOCK_BREAK,
        BLOCK_AMETHYST_BLOCK_CHIME,
        BLOCK_AMETHYST_BLOCK_FALL,
        BLOCK_AMETHYST_BLOCK_HIT,
        BLOCK_AMETHYST_BLOCK_PLACE,
        BLOCK_AMETHYST_BLOCK_RESONATE,
        BLOCK_AMETHYST_BLOCK_STEP,
        BLOCK_AMETHYST_CLUSTER_BREAK,
        BLOCK_AMETHYST_CLUSTER_FALL,
        BLOCK_AMETHYST_CLUSTER_HIT,
        BLOCK_AMETHYST_CLUSTER_PLACE,
        BLOCK_AMETHYST_CLUSTER_STEP,
        BLOCK_ANCIENT_DEBRIS_BREAK,
        BLOCK_ANCIENT_DEBRIS_FALL,
        BLOCK_ANCIENT_DEBRIS_HIT,
        BLOCK_ANCIENT_DEBRIS_PLACE,
        BLOCK_ANCIENT_DEBRIS_STEP,
        BLOCK_ANVIL_BREAK,
        BLOCK_ANVIL_DESTROY,
        BLOCK_ANVIL_FALL,
        BLOCK_ANVIL_HIT,
        BLOCK_ANVIL_LAND,
        BLOCK_ANVIL_PLACE,
        BLOCK_ANVIL_STEP,
        BLOCK_ANVIL_USE,
        BLOCK_AZALEA_BREAK,
        BLOCK_AZALEA_FALL,
        BLOCK_AZALEA_HIT,
        BLOCK_AZALEA_PLACE,
        BLOCK_AZALEA_STEP,
        BLOCK_AZALEA_LEAVES_BREAK,
        BLOCK_AZALEA_LEAVES_FALL,
        BLOCK_AZALEA_LEAVES_HIT,
        BLOCK_AZALEA_LEAVES_PLACE,
        BLOCK_AZALEA_LEAVES_STEP,
        BLOCK_BAMBOO_BREAK,
        BLOCK_BAMBOO_FALL,
        BLOCK_BAMBOO_HIT,
        BLOCK_BAMBOO_PLACE,
        BLOCK_BAMBOO_STEP,
        BLOCK_BAMBOO_SAPLING_BREAK,
        BLOCK_BAMBOO_SAPLING_HIT,
        BLOCK_BAMBOO_SAPLING_PLACE,
        BLOCK_BAMBOO_WOOD_BREAK,
        BLOCK_BAMBOO_WOOD_FALL,
        BLOCK_BAMBOO_WOOD_HIT,
        BLOCK_BAMBOO_WOOD_PLACE,
        BLOCK_BAMBOO_WOOD_STEP,
        BLOCK_BAMBOO_WOOD_BUTTON_CLICK_OFF,
        BLOCK_BAMBOO_WOOD_BUTTON_CLICK_ON,
        BLOCK_BAMBOO_WOOD_DOOR_CLOSE,
        BLOCK_BAMBOO_WOOD_DOOR_OPEN,
        BLOCK_BAMBOO_WOOD_FENCE_GATE_CLOSE,
        BLOCK_BAMBOO_WOOD_FENCE_GATE_OPEN,
        BLOCK_BAMBOO_WOOD_HANGING_SIGN_BREAK,
        BLOCK_BAMBOO_WOOD_HANGING_SIGN_FALL,
        BLOCK_BAMBOO_WOOD_HANGING_SIGN_HIT,
        BLOCK_BAMBOO_WOOD_HANGING_SIGN_PLACE,
        BLOCK_BAMBOO_WOOD_HANGING_SIGN_STEP,
        BLOCK_BAMBOO_WOOD_PRESSURE_PLATE_CLICK_OFF,
        BLOCK_BAMBOO_WOOD_PRESSURE_PLATE_CLICK_ON,
        BLOCK_BAMBOO_WOOD_TRAPDOOR_CLOSE,
        BLOCK_BAMBOO_WOOD_TRAPDOOR_OPEN,
        BLOCK_BARREL_CLOSE,
        BLOCK_BARREL_OPEN,
        BLOCK_BASALT_BREAK,
        BLOCK_BASALT_FALL,
        BLOCK_BASALT_HIT,
        BLOCK_BASALT_PLACE,
        BLOCK_BASALT_STEP,
        BLOCK_BEACON_ACTIVATE,
        BLOCK_BEACON_AMBIENT,
        BLOCK_BEACON_DEACTIVATE,
        BLOCK_BEACON_POWER_SELECT,
        BLOCK_BEEHIVE_DRIP,
        BLOCK_BEEHIVE_ENTER,
        BLOCK_BEEHIVE_EXIT,
        BLOCK_BEEHIVE_SHEAR,
        BLOCK_BEEHIVE_WORK,
        BLOCK_BELL_RESONATE,
        BLOCK_BELL_USE,
        BLOCK_BIG_DRIPLEAF_BREAK,
        BLOCK_BIG_DRIPLEAF_FALL,
        BLOCK_BIG_DRIPLEAF_HIT,
        BLOCK_BIG_DRIPLEAF_PLACE,
        BLOCK_BIG_DRIPLEAF_STEP,
        BLOCK_BIG_DRIPLEAF_TILT_DOWN,
        BLOCK_BIG_DRIPLEAF_TILT_UP,
        BLOCK_BLASTFURNACE_FIRE_CRACKLE,
        BLOCK_BLUE_ICE_BREAK,
        BLOCK_BLUE_ICE_FALL,
        BLOCK_BLUE_ICE_HIT,
        BLOCK_BLUE_ICE_PLACE,
        BLOCK_BLUE_ICE_STEP,
        BLOCK_BONE_BLOCK_BREAK,
        BLOCK_BONE_BLOCK_FALL,
        BLOCK_BONE_BLOCK_HIT,
        BLOCK_BONE_BLOCK_PLACE,
        BLOCK_BONE_BLOCK_STEP,
        BLOCK_BREWING_STAND_BREW,
        BLOCK_BRITTLE_ICE_BREAK,
        BLOCK_BRITTLE_ICE_CRACK,
        BLOCK_BRITTLE_ICE_FALL,
        BLOCK_BRITTLE_ICE_HIT,
        BLOCK_BRITTLE_ICE_PLACE,
        BLOCK_BRITTLE_ICE_STEP,
        BLOCK_BUBBLE_COLUMN_BUBBLE_POP,
        BLOCK_BUBBLE_COLUMN_UPWARDS_AMBIENT,
        BLOCK_BUBBLE_COLUMN_UPWARDS_INSIDE,
        BLOCK_BUBBLE_COLUMN_WHIRLPOOL_AMBIENT,
        BLOCK_BUBBLE_COLUMN_WHIRLPOOL_INSIDE,
        BLOCK_CACTUS_FLOWER_BREAK,
        BLOCK_CACTUS_FLOWER_PLACE,
        BLOCK_CAKE_ADD_CANDLE,
        BLOCK_CALCITE_BREAK,
        BLOCK_CALCITE_FALL,
        BLOCK_CALCITE_HIT,
        BLOCK_CALCITE_PLACE,
        BLOCK_CALCITE_STEP,
        BLOCK_CAMPFIRE_CRACKLE,
        BLOCK_CANDLE_AMBIENT,
        BLOCK_CANDLE_BREAK,
        BLOCK_CANDLE_EXTINGUISH,
        BLOCK_CANDLE_FALL,
        BLOCK_CANDLE_HIT,
        BLOCK_CANDLE_PLACE,
        BLOCK_CANDLE_STEP,
        BLOCK_CAVE_VINES_BREAK,
        BLOCK_CAVE_VINES_FALL,
        BLOCK_CAVE_VINES_HIT,
        BLOCK_CAVE_VINES_PICK_BERRIES,
        BLOCK_CAVE_VINES_PLACE,
        BLOCK_CAVE_VINES_STEP,
        BLOCK_CHAIN_BREAK,
        BLOCK_CHAIN_FALL,
        BLOCK_CHAIN_HIT,
        BLOCK_CHAIN_PLACE,
        BLOCK_CHAIN_STEP,
        BLOCK_CHERRY_LEAVES_BREAK,
        BLOCK_CHERRY_LEAVES_FALL,
        BLOCK_CHERRY_LEAVES_HIT,
        BLOCK_CHERRY_LEAVES_PLACE,
        BLOCK_CHERRY_LEAVES_STEP,
        BLOCK_CHERRY_SAPLING_BREAK,
        BLOCK_CHERRY_SAPLING_FALL,
        BLOCK_CHERRY_SAPLING_HIT,
        BLOCK_CHERRY_SAPLING_PLACE,
        BLOCK_CHERRY_SAPLING_STEP,
        BLOCK_CHERRY_WOOD_BREAK,
        BLOCK_CHERRY_WOOD_FALL,
        BLOCK_CHERRY_WOOD_HIT,
        BLOCK_CHERRY_WOOD_PLACE,
        BLOCK_CHERRY_WOOD_STEP,
        BLOCK_CHERRY_WOOD_BUTTON_CLICK_OFF,
        BLOCK_CHERRY_WOOD_BUTTON_CLICK_ON,
        BLOCK_CHERRY_WOOD_DOOR_CLOSE,
        BLOCK_CHERRY_WOOD_DOOR_OPEN,
        BLOCK_CHERRY_WOOD_FENCE_GATE_CLOSE,
        BLOCK_CHERRY_WOOD_FENCE_GATE_OPEN,
        BLOCK_CHERRY_WOOD_HANGING_SIGN_BREAK,
        BLOCK_CHERRY_WOOD_HANGING_SIGN_FALL,
        BLOCK_CHERRY_WOOD_HANGING_SIGN_HIT,
        BLOCK_CHERRY_WOOD_HANGING_SIGN_PLACE,
        BLOCK_CHERRY_WOOD_HANGING_SIGN_STEP,
        BLOCK_CHERRY_WOOD_PRESSURE_PLATE_CLICK_OFF,
        BLOCK_CHERRY_WOOD_PRESSURE_PLATE_CLICK_ON,
        BLOCK_CHERRY_WOOD_TRAPDOOR_CLOSE,
        BLOCK_CHERRY_WOOD_TRAPDOOR_OPEN,
        BLOCK_CHEST_CLOSE,
        BLOCK_CHEST_LOCKED,
        BLOCK_CHEST_OPEN,
        BLOCK_CHISELED_BOOKSHELF_BREAK,
        BLOCK_CHISELED_BOOKSHELF_FALL,
        BLOCK_CHISELED_BOOKSHELF_HIT,
        BLOCK_CHISELED_BOOKSHELF_INSERT,
        BLOCK_CHISELED_BOOKSHELF_INSERT_ENCHANTED,
        BLOCK_CHISELED_BOOKSHELF_PICKUP,
        BLOCK_CHISELED_BOOKSHELF_PICKUP_ENCHANTED,
        BLOCK_CHISELED_BOOKSHELF_PLACE,
        BLOCK_CHISELED_BOOKSHELF_STEP,
        BLOCK_CHISELED_SOULSHALE_BREAK,
        BLOCK_CHISELED_SOULSHALE_FALL,
        BLOCK_CHISELED_SOULSHALE_HIT,
        BLOCK_CHISELED_SOULSHALE_PLACE,
        BLOCK_CHISELED_SOULSHALE_STEP,
        BLOCK_CHORUS_FLOWER_DEATH,
        BLOCK_CHORUS_FLOWER_GROW,
        BLOCK_CINNABAR_BREAK,
        BLOCK_CINNABAR_FALL,
        BLOCK_CINNABAR_HIT,
        BLOCK_CINNABAR_PLACE,
        BLOCK_CINNABAR_STEP,
        BLOCK_COBWEB_BREAK,
        BLOCK_COBWEB_FALL,
        BLOCK_COBWEB_HIT,
        BLOCK_COBWEB_PLACE,
        BLOCK_COBWEB_STEP,
        BLOCK_COMPARATOR_CLICK,
        BLOCK_COMPOSTER_EMPTY,
        BLOCK_COMPOSTER_FILL,
        BLOCK_COMPOSTER_FILL_SUCCESS,
        BLOCK_COMPOSTER_READY,
        BLOCK_CONDUIT_ACTIVATE,
        BLOCK_CONDUIT_AMBIENT,
        BLOCK_CONDUIT_AMBIENT_SHORT,
        BLOCK_CONDUIT_ATTACK_TARGET,
        BLOCK_CONDUIT_DEACTIVATE,
        BLOCK_COPPER_BREAK,
        BLOCK_COPPER_FALL,
        BLOCK_COPPER_HIT,
        BLOCK_COPPER_PLACE,
        BLOCK_COPPER_STEP,
        BLOCK_COPPER_BULB_BREAK,
        BLOCK_COPPER_BULB_FALL,
        BLOCK_COPPER_BULB_HIT,
        BLOCK_COPPER_BULB_PLACE,
        BLOCK_COPPER_BULB_STEP,
        BLOCK_COPPER_BULB_TURN_OFF,
        BLOCK_COPPER_BULB_TURN_ON,
        BLOCK_COPPER_CHEST_CLOSE,
        BLOCK_COPPER_CHEST_OPEN,
        BLOCK_COPPER_CHEST_OXIDIZED_CLOSE,
        BLOCK_COPPER_CHEST_OXIDIZED_OPEN,
        BLOCK_COPPER_CHEST_WEATHERED_CLOSE,
        BLOCK_COPPER_CHEST_WEATHERED_OPEN,
        BLOCK_COPPER_DOOR_CLOSE,
        BLOCK_COPPER_DOOR_OPEN,
        BLOCK_COPPER_GOLEM_STATUE_BREAK,
        BLOCK_COPPER_GOLEM_STATUE_FALL,
        BLOCK_COPPER_GOLEM_STATUE_HIT,
        BLOCK_COPPER_GOLEM_STATUE_PLACE,
        BLOCK_COPPER_GOLEM_STATUE_STEP,
        BLOCK_COPPER_GRATE_BREAK,
        BLOCK_COPPER_GRATE_FALL,
        BLOCK_COPPER_GRATE_HIT,
        BLOCK_COPPER_GRATE_PLACE,
        BLOCK_COPPER_GRATE_STEP,
        BLOCK_COPPER_TRAPDOOR_CLOSE,
        BLOCK_COPPER_TRAPDOOR_OPEN,
        BLOCK_CORAL_BLOCK_BREAK,
        BLOCK_CORAL_BLOCK_FALL,
        BLOCK_CORAL_BLOCK_HIT,
        BLOCK_CORAL_BLOCK_PLACE,
        BLOCK_CORAL_BLOCK_STEP,
        BLOCK_CRAFTER_CRAFT,
        BLOCK_CRAFTER_FAIL,
        BLOCK_CREAKING_HEART_BREAK,
        BLOCK_CREAKING_HEART_FALL,
        BLOCK_CREAKING_HEART_HIT,
        BLOCK_CREAKING_HEART_HURT,
        BLOCK_CREAKING_HEART_IDLE,
        BLOCK_CREAKING_HEART_PLACE,
        BLOCK_CREAKING_HEART_SPAWN,
        BLOCK_CREAKING_HEART_STEP,
        BLOCK_CROP_BREAK,
        BLOCK_DEADBUSH_IDLE,
        BLOCK_DECORATED_POT_BREAK,
        BLOCK_DECORATED_POT_FALL,
        BLOCK_DECORATED_POT_HIT,
        BLOCK_DECORATED_POT_INSERT,
        BLOCK_DECORATED_POT_INSERT_FAIL,
        BLOCK_DECORATED_POT_PLACE,
        BLOCK_DECORATED_POT_SHATTER,
        BLOCK_DECORATED_POT_STEP,
        BLOCK_DEEPSLATE_BREAK,
        BLOCK_DEEPSLATE_FALL,
        BLOCK_DEEPSLATE_HIT,
        BLOCK_DEEPSLATE_PLACE,
        BLOCK_DEEPSLATE_STEP,
        BLOCK_DEEPSLATE_BRICKS_BREAK,
        BLOCK_DEEPSLATE_BRICKS_FALL,
        BLOCK_DEEPSLATE_BRICKS_HIT,
        BLOCK_DEEPSLATE_BRICKS_PLACE,
        BLOCK_DEEPSLATE_BRICKS_STEP,
        BLOCK_DEEPSLATE_TILES_BREAK,
        BLOCK_DEEPSLATE_TILES_FALL,
        BLOCK_DEEPSLATE_TILES_HIT,
        BLOCK_DEEPSLATE_TILES_PLACE,
        BLOCK_DEEPSLATE_TILES_STEP,
        BLOCK_DISPENSER_DISPENSE,
        BLOCK_DISPENSER_FAIL,
        BLOCK_DISPENSER_LAUNCH,
        BLOCK_DRIED_GHAST_AMBIENT,
        BLOCK_DRIED_GHAST_AMBIENT_WATER,
        BLOCK_DRIED_GHAST_BREAK,
        BLOCK_DRIED_GHAST_FALL,
        BLOCK_DRIED_GHAST_PLACE,
        BLOCK_DRIED_GHAST_PLACE_IN_WATER,
        BLOCK_DRIED_GHAST_STEP,
        BLOCK_DRIED_GHAST_TRANSITION,
        BLOCK_DRIPSTONE_BLOCK_BREAK,
        BLOCK_DRIPSTONE_BLOCK_FALL,
        BLOCK_DRIPSTONE_BLOCK_HIT,
        BLOCK_DRIPSTONE_BLOCK_PLACE,
        BLOCK_DRIPSTONE_BLOCK_STEP,
        BLOCK_DRY_GRASS_AMBIENT,
        BLOCK_ENCHANTMENT_TABLE_USE,
        BLOCK_END_GATEWAY_SPAWN,
        BLOCK_END_PORTAL_SPAWN,
        BLOCK_END_PORTAL_FRAME_FILL,
        BLOCK_ENDER_CHEST_CLOSE,
        BLOCK_ENDER_CHEST_OPEN,
        BLOCK_EYEBLOSSOM_CLOSE,
        BLOCK_EYEBLOSSOM_CLOSE_LONG,
        BLOCK_EYEBLOSSOM_IDLE,
        BLOCK_EYEBLOSSOM_OPEN,
        BLOCK_EYEBLOSSOM_OPEN_LONG,
        BLOCK_FENCE_GATE_CLOSE,
        BLOCK_FENCE_GATE_OPEN,
        BLOCK_FIRE_AMBIENT,
        BLOCK_FIRE_EXTINGUISH,
        BLOCK_FIREFLY_BUSH_IDLE,
        BLOCK_FLOWERING_AZALEA_BREAK,
        BLOCK_FLOWERING_AZALEA_FALL,
        BLOCK_FLOWERING_AZALEA_HIT,
        BLOCK_FLOWERING_AZALEA_PLACE,
        BLOCK_FLOWERING_AZALEA_STEP,
        BLOCK_FROGLIGHT_BREAK,
        BLOCK_FROGLIGHT_FALL,
        BLOCK_FROGLIGHT_HIT,
        BLOCK_FROGLIGHT_PLACE,
        BLOCK_FROGLIGHT_STEP,
        BLOCK_FROGSPAWN_BREAK,
        BLOCK_FROGSPAWN_FALL,
        BLOCK_FROGSPAWN_HATCH,
        BLOCK_FROGSPAWN_HIT,
        BLOCK_FROGSPAWN_PLACE,
        BLOCK_FROGSPAWN_STEP,
        BLOCK_FROSTED_ICE_BREAK,
        BLOCK_FROSTED_ICE_FALL,
        BLOCK_FROSTED_ICE_HIT,
        BLOCK_FROSTED_ICE_PLACE,
        BLOCK_FROSTED_ICE_STEP,
        BLOCK_FUNGUS_BREAK,
        BLOCK_FUNGUS_FALL,
        BLOCK_FUNGUS_HIT,
        BLOCK_FUNGUS_PLACE,
        BLOCK_FUNGUS_STEP,
        BLOCK_FURNACE_FIRE_CRACKLE,
        BLOCK_GILDED_BLACKSTONE_BREAK,
        BLOCK_GILDED_BLACKSTONE_FALL,
        BLOCK_GILDED_BLACKSTONE_HIT,
        BLOCK_GILDED_BLACKSTONE_PLACE,
        BLOCK_GILDED_BLACKSTONE_STEP,
        BLOCK_GLASS_BREAK,
        BLOCK_GLASS_FALL,
        BLOCK_GLASS_HIT,
        BLOCK_GLASS_PLACE,
        BLOCK_GLASS_STEP,
        BLOCK_GRASS_BREAK,
        BLOCK_GRASS_FALL,
        BLOCK_GRASS_HIT,
        BLOCK_GRASS_PLACE,
        BLOCK_GRASS_STEP,
        BLOCK_GRAVEL_BREAK,
        BLOCK_GRAVEL_FALL,
        BLOCK_GRAVEL_HIT,
        BLOCK_GRAVEL_PLACE,
        BLOCK_GRAVEL_STEP,
        BLOCK_GRINDSTONE_USE,
        BLOCK_GROWING_PLANT_CROP,
        BLOCK_HANGING_ROOTS_BREAK,
        BLOCK_HANGING_ROOTS_FALL,
        BLOCK_HANGING_ROOTS_HIT,
        BLOCK_HANGING_ROOTS_PLACE,
        BLOCK_HANGING_ROOTS_STEP,
        BLOCK_HANGING_SIGN_BREAK,
        BLOCK_HANGING_SIGN_FALL,
        BLOCK_HANGING_SIGN_HIT,
        BLOCK_HANGING_SIGN_PLACE,
        BLOCK_HANGING_SIGN_STEP,
        BLOCK_HANGING_SIGN_WAXED_INTERACT_FAIL,
        BLOCK_HEAVY_CORE_BREAK,
        BLOCK_HEAVY_CORE_FALL,
        BLOCK_HEAVY_CORE_HIT,
        BLOCK_HEAVY_CORE_PLACE,
        BLOCK_HEAVY_CORE_STEP,
        BLOCK_HONEY_BLOCK_BREAK,
        BLOCK_HONEY_BLOCK_FALL,
        BLOCK_HONEY_BLOCK_HIT,
        BLOCK_HONEY_BLOCK_PLACE,
        BLOCK_HONEY_BLOCK_SLIDE,
        BLOCK_HONEY_BLOCK_STEP,
        BLOCK_ICE_AMBIENT,
        BLOCK_ICE_BREAK,
        BLOCK_ICE_FALL,
        BLOCK_ICE_HIT,
        BLOCK_ICE_PLACE,
        BLOCK_ICE_STEP,
        BLOCK_ICE_CRYSTAL_AMBIENT,
        BLOCK_ICE_CRYSTAL_BREAK,
        BLOCK_ICE_CRYSTAL_FALL,
        BLOCK_ICE_CRYSTAL_HIT,
        BLOCK_ICE_CRYSTAL_PLACE,
        BLOCK_ICE_CRYSTAL_STEP,
        BLOCK_ICICLE_BREAK,
        BLOCK_ICICLE_FALL,
        BLOCK_ICICLE_HIT,
        BLOCK_ICICLE_LAND,
        BLOCK_ICICLE_PLACE,
        BLOCK_ICICLE_STEP,
        BLOCK_IRON_BREAK,
        BLOCK_IRON_FALL,
        BLOCK_IRON_HIT,
        BLOCK_IRON_PLACE,
        BLOCK_IRON_STEP,
        BLOCK_IRON_DOOR_CLOSE,
        BLOCK_IRON_DOOR_OPEN,
        BLOCK_IRON_TRAPDOOR_CLOSE,
        BLOCK_IRON_TRAPDOOR_OPEN,
        BLOCK_LADDER_BREAK,
        BLOCK_LADDER_FALL,
        BLOCK_LADDER_HIT,
        BLOCK_LADDER_PLACE,
        BLOCK_LADDER_STEP,
        BLOCK_LANTERN_BREAK,
        BLOCK_LANTERN_FALL,
        BLOCK_LANTERN_HIT,
        BLOCK_LANTERN_PLACE,
        BLOCK_LANTERN_STEP,
        BLOCK_LARGE_AMETHYST_BUD_BREAK,
        BLOCK_LARGE_AMETHYST_BUD_PLACE,
        BLOCK_LAVA_AMBIENT,
        BLOCK_LAVA_EXTINGUISH,
        BLOCK_LAVA_POP,
        BLOCK_LEAF_LITTER_BREAK,
        BLOCK_LEAF_LITTER_FALL,
        BLOCK_LEAF_LITTER_HIT,
        BLOCK_LEAF_LITTER_PLACE,
        BLOCK_LEAF_LITTER_STEP,
        BLOCK_LEVER_CLICK,
        BLOCK_LILY_PAD_PLACE,
        BLOCK_LODESTONE_BREAK,
        BLOCK_LODESTONE_FALL,
        BLOCK_LODESTONE_HIT,
        BLOCK_LODESTONE_PLACE,
        BLOCK_LODESTONE_STEP,
        BLOCK_MANGROVE_ROOTS_BREAK,
        BLOCK_MANGROVE_ROOTS_FALL,
        BLOCK_MANGROVE_ROOTS_HIT,
        BLOCK_MANGROVE_ROOTS_PLACE,
        BLOCK_MANGROVE_ROOTS_STEP,
        BLOCK_MEDIUM_AMETHYST_BUD_BREAK,
        BLOCK_MEDIUM_AMETHYST_BUD_PLACE,
        BLOCK_METAL_BREAK,
        BLOCK_METAL_FALL,
        BLOCK_METAL_HIT,
        BLOCK_METAL_PLACE,
        BLOCK_METAL_STEP,
        BLOCK_METAL_PRESSURE_PLATE_CLICK_OFF,
        BLOCK_METAL_PRESSURE_PLATE_CLICK_ON,
        BLOCK_MOSS_BREAK,
        BLOCK_MOSS_FALL,
        BLOCK_MOSS_HIT,
        BLOCK_MOSS_PLACE,
        BLOCK_MOSS_STEP,
        BLOCK_MOSS_CARPET_BREAK,
        BLOCK_MOSS_CARPET_FALL,
        BLOCK_MOSS_CARPET_HIT,
        BLOCK_MOSS_CARPET_PLACE,
        BLOCK_MOSS_CARPET_STEP,
        BLOCK_MUD_BREAK,
        BLOCK_MUD_FALL,
        BLOCK_MUD_HIT,
        BLOCK_MUD_PLACE,
        BLOCK_MUD_STEP,
        BLOCK_MUD_BRICKS_BREAK,
        BLOCK_MUD_BRICKS_FALL,
        BLOCK_MUD_BRICKS_HIT,
        BLOCK_MUD_BRICKS_PLACE,
        BLOCK_MUD_BRICKS_STEP,
        BLOCK_MUDDY_MANGROVE_ROOTS_BREAK,
        BLOCK_MUDDY_MANGROVE_ROOTS_FALL,
        BLOCK_MUDDY_MANGROVE_ROOTS_HIT,
        BLOCK_MUDDY_MANGROVE_ROOTS_PLACE,
        BLOCK_MUDDY_MANGROVE_ROOTS_STEP,
        BLOCK_NETHER_BRICKS_BREAK,
        BLOCK_NETHER_BRICKS_FALL,
        BLOCK_NETHER_BRICKS_HIT,
        BLOCK_NETHER_BRICKS_PLACE,
        BLOCK_NETHER_BRICKS_STEP,
        BLOCK_NETHER_GOLD_ORE_BREAK,
        BLOCK_NETHER_GOLD_ORE_FALL,
        BLOCK_NETHER_GOLD_ORE_HIT,
        BLOCK_NETHER_GOLD_ORE_PLACE,
        BLOCK_NETHER_GOLD_ORE_STEP,
        BLOCK_NETHER_ORE_BREAK,
        BLOCK_NETHER_ORE_FALL,
        BLOCK_NETHER_ORE_HIT,
        BLOCK_NETHER_ORE_PLACE,
        BLOCK_NETHER_ORE_STEP,
        BLOCK_NETHER_SPROUTS_BREAK,
        BLOCK_NETHER_SPROUTS_FALL,
        BLOCK_NETHER_SPROUTS_HIT,
        BLOCK_NETHER_SPROUTS_PLACE,
        BLOCK_NETHER_SPROUTS_STEP,
        BLOCK_NETHER_WART_BREAK,
        BLOCK_NETHER_WOOD_BREAK,
        BLOCK_NETHER_WOOD_FALL,
        BLOCK_NETHER_WOOD_HIT,
        BLOCK_NETHER_WOOD_PLACE,
        BLOCK_NETHER_WOOD_STEP,
        BLOCK_NETHER_WOOD_BUTTON_CLICK_OFF,
        BLOCK_NETHER_WOOD_BUTTON_CLICK_ON,
        BLOCK_NETHER_WOOD_DOOR_CLOSE,
        BLOCK_NETHER_WOOD_DOOR_OPEN,
        BLOCK_NETHER_WOOD_FENCE_GATE_CLOSE,
        BLOCK_NETHER_WOOD_FENCE_GATE_OPEN,
        BLOCK_NETHER_WOOD_HANGING_SIGN_BREAK,
        BLOCK_NETHER_WOOD_HANGING_SIGN_FALL,
        BLOCK_NETHER_WOOD_HANGING_SIGN_HIT,
        BLOCK_NETHER_WOOD_HANGING_SIGN_PLACE,
        BLOCK_NETHER_WOOD_HANGING_SIGN_STEP,
        BLOCK_NETHER_WOOD_PRESSURE_PLATE_CLICK_OFF,
        BLOCK_NETHER_WOOD_PRESSURE_PLATE_CLICK_ON,
        BLOCK_NETHER_WOOD_TRAPDOOR_CLOSE,
        BLOCK_NETHER_WOOD_TRAPDOOR_OPEN,
        BLOCK_NETHERITE_BLOCK_BREAK,
        BLOCK_NETHERITE_BLOCK_FALL,
        BLOCK_NETHERITE_BLOCK_HIT,
        BLOCK_NETHERITE_BLOCK_PLACE,
        BLOCK_NETHERITE_BLOCK_STEP,
        BLOCK_NETHERRACK_BREAK,
        BLOCK_NETHERRACK_FALL,
        BLOCK_NETHERRACK_HIT,
        BLOCK_NETHERRACK_PLACE,
        BLOCK_NETHERRACK_STEP,
        BLOCK_NOTE_BLOCK_BANJO,
        BLOCK_NOTE_BLOCK_BASEDRUM,
        BLOCK_NOTE_BLOCK_BASS,
        BLOCK_NOTE_BLOCK_BELL,
        BLOCK_NOTE_BLOCK_BIT,
        BLOCK_NOTE_BLOCK_CHIME,
        BLOCK_NOTE_BLOCK_COW_BELL,
        BLOCK_NOTE_BLOCK_DIDGERIDOO,
        BLOCK_NOTE_BLOCK_FLUTE,
        BLOCK_NOTE_BLOCK_GUITAR,
        BLOCK_NOTE_BLOCK_HARP,
        BLOCK_NOTE_BLOCK_HAT,
        BLOCK_NOTE_BLOCK_IMITATE_CREEPER,
        BLOCK_NOTE_BLOCK_IMITATE_ENDER_DRAGON,
        BLOCK_NOTE_BLOCK_IMITATE_PIGLIN,
        BLOCK_NOTE_BLOCK_IMITATE_SKELETON,
        BLOCK_NOTE_BLOCK_IMITATE_WITHER_SKELETON,
        BLOCK_NOTE_BLOCK_IMITATE_ZOMBIE,
        BLOCK_NOTE_BLOCK_IRON_XYLOPHONE,
        BLOCK_NOTE_BLOCK_PLING,
        BLOCK_NOTE_BLOCK_SNARE,
        BLOCK_NOTE_BLOCK_TRUMPET,
        BLOCK_NOTE_BLOCK_TRUMPET_EXPOSED,
        BLOCK_NOTE_BLOCK_TRUMPET_OXIDIZED,
        BLOCK_NOTE_BLOCK_TRUMPET_WEATHERED,
        BLOCK_NOTE_BLOCK_XYLOPHONE,
        BLOCK_NYLIUM_BREAK,
        BLOCK_NYLIUM_FALL,
        BLOCK_NYLIUM_HIT,
        BLOCK_NYLIUM_PLACE,
        BLOCK_NYLIUM_STEP,
        BLOCK_PACKED_ICE_BREAK,
        BLOCK_PACKED_ICE_FALL,
        BLOCK_PACKED_ICE_HIT,
        BLOCK_PACKED_ICE_PLACE,
        BLOCK_PACKED_ICE_STEP,
        BLOCK_PACKED_MUD_BREAK,
        BLOCK_PACKED_MUD_FALL,
        BLOCK_PACKED_MUD_HIT,
        BLOCK_PACKED_MUD_PLACE,
        BLOCK_PACKED_MUD_STEP,
        BLOCK_PALE_HANGING_MOSS_IDLE,
        BLOCK_PINK_PETALS_BREAK,
        BLOCK_PINK_PETALS_FALL,
        BLOCK_PINK_PETALS_HIT,
        BLOCK_PINK_PETALS_PLACE,
        BLOCK_PINK_PETALS_STEP,
        BLOCK_PISTON_CONTRACT,
        BLOCK_PISTON_EXTEND,
        BLOCK_POINTED_DRIPSTONE_BREAK,
        BLOCK_POINTED_DRIPSTONE_DRIP_LAVA,
        BLOCK_POINTED_DRIPSTONE_DRIP_LAVA_INTO_CAULDRON,
        BLOCK_POINTED_DRIPSTONE_DRIP_WATER,
        BLOCK_POINTED_DRIPSTONE_DRIP_WATER_INTO_CAULDRON,
        BLOCK_POINTED_DRIPSTONE_FALL,
        BLOCK_POINTED_DRIPSTONE_HIT,
        BLOCK_POINTED_DRIPSTONE_LAND,
        BLOCK_POINTED_DRIPSTONE_PLACE,
        BLOCK_POINTED_DRIPSTONE_STEP,
        BLOCK_POLISHED_DEEPSLATE_BREAK,
        BLOCK_POLISHED_DEEPSLATE_FALL,
        BLOCK_POLISHED_DEEPSLATE_HIT,
        BLOCK_POLISHED_DEEPSLATE_PLACE,
        BLOCK_POLISHED_DEEPSLATE_STEP,
        BLOCK_POLISHED_TUFF_BREAK,
        BLOCK_POLISHED_TUFF_FALL,
        BLOCK_POLISHED_TUFF_HIT,
        BLOCK_POLISHED_TUFF_PLACE,
        BLOCK_POLISHED_TUFF_STEP,
        BLOCK_POPLAR_LEAVES_AMBIENT,
        BLOCK_POPLAR_LEAVES_BREAK,
        BLOCK_POPLAR_LEAVES_FALL,
        BLOCK_POPLAR_LEAVES_HIT,
        BLOCK_POPLAR_LEAVES_PLACE,
        BLOCK_POPLAR_LEAVES_STEP,
        BLOCK_PORTAL_AMBIENT,
        BLOCK_PORTAL_TRAVEL,
        BLOCK_PORTAL_TRIGGER,
        BLOCK_POTENT_SULFUR_BREAK,
        BLOCK_POTENT_SULFUR_FALL,
        BLOCK_POTENT_SULFUR_GEYSER_CONTINUOUS_ERUPTION,
        BLOCK_POTENT_SULFUR_GEYSER_CONTINUOUS_ERUPTION_ACTIVE,
        BLOCK_POTENT_SULFUR_GEYSER_ERUPTION,
        BLOCK_POTENT_SULFUR_GEYSER_ERUPTION_ACTIVE,
        BLOCK_POTENT_SULFUR_HIT,
        BLOCK_POTENT_SULFUR_NOXIOUS_GAS,
        BLOCK_POTENT_SULFUR_PLACE,
        BLOCK_POTENT_SULFUR_STEP,
        BLOCK_POWDER_SNOW_BREAK,
        BLOCK_POWDER_SNOW_FALL,
        BLOCK_POWDER_SNOW_HIT,
        BLOCK_POWDER_SNOW_PLACE,
        BLOCK_POWDER_SNOW_STEP,
        BLOCK_PUMPKIN_CARVE,
        BLOCK_RED_SHRUB_BREAK,
        BLOCK_RED_SHRUB_PLACE,
        BLOCK_REDSTONE_TORCH_BURNOUT,
        BLOCK_RESIN_BREAK,
        BLOCK_RESIN_FALL,
        BLOCK_RESIN_PLACE,
        BLOCK_RESIN_STEP,
        BLOCK_RESIN_BRICKS_BREAK,
        BLOCK_RESIN_BRICKS_FALL,
        BLOCK_RESIN_BRICKS_HIT,
        BLOCK_RESIN_BRICKS_PLACE,
        BLOCK_RESIN_BRICKS_STEP,
        BLOCK_RESPAWN_ANCHOR_AMBIENT,
        BLOCK_RESPAWN_ANCHOR_CHARGE,
        BLOCK_RESPAWN_ANCHOR_DEPLETE,
        BLOCK_RESPAWN_ANCHOR_SET_SPAWN,
        BLOCK_ROOTED_DIRT_BREAK,
        BLOCK_ROOTED_DIRT_FALL,
        BLOCK_ROOTED_DIRT_HIT,
        BLOCK_ROOTED_DIRT_PLACE,
        BLOCK_ROOTED_DIRT_STEP,
        BLOCK_ROOTS_BREAK,
        BLOCK_ROOTS_FALL,
        BLOCK_ROOTS_HIT,
        BLOCK_ROOTS_PLACE,
        BLOCK_ROOTS_STEP,
        BLOCK_SAND_BREAK,
        BLOCK_SAND_FALL,
        BLOCK_SAND_HIT,
        BLOCK_SAND_IDLE,
        BLOCK_SAND_PLACE,
        BLOCK_SAND_STEP,
        BLOCK_SCAFFOLDING_BREAK,
        BLOCK_SCAFFOLDING_FALL,
        BLOCK_SCAFFOLDING_HIT,
        BLOCK_SCAFFOLDING_PLACE,
        BLOCK_SCAFFOLDING_STEP,
        BLOCK_SCULK_BREAK,
        BLOCK_SCULK_CHARGE,
        BLOCK_SCULK_FALL,
        BLOCK_SCULK_HIT,
        BLOCK_SCULK_PLACE,
        BLOCK_SCULK_SPREAD,
        BLOCK_SCULK_STEP,
        BLOCK_SCULK_CATALYST_BLOOM,
        BLOCK_SCULK_CATALYST_BREAK,
        BLOCK_SCULK_CATALYST_FALL,
        BLOCK_SCULK_CATALYST_HIT,
        BLOCK_SCULK_CATALYST_PLACE,
        BLOCK_SCULK_CATALYST_STEP,
        BLOCK_SCULK_SENSOR_BREAK,
        BLOCK_SCULK_SENSOR_CLICKING,
        BLOCK_SCULK_SENSOR_CLICKING_STOP,
        BLOCK_SCULK_SENSOR_FALL,
        BLOCK_SCULK_SENSOR_HIT,
        BLOCK_SCULK_SENSOR_PLACE,
        BLOCK_SCULK_SENSOR_STEP,
        BLOCK_SCULK_SHRIEKER_BREAK,
        BLOCK_SCULK_SHRIEKER_FALL,
        BLOCK_SCULK_SHRIEKER_HIT,
        BLOCK_SCULK_SHRIEKER_PLACE,
        BLOCK_SCULK_SHRIEKER_SHRIEK,
        BLOCK_SCULK_SHRIEKER_STEP,
        BLOCK_SCULK_VEIN_BREAK,
        BLOCK_SCULK_VEIN_FALL,
        BLOCK_SCULK_VEIN_HIT,
        BLOCK_SCULK_VEIN_PLACE,
        BLOCK_SCULK_VEIN_STEP,
        BLOCK_SHELF_ACTIVATE,
        BLOCK_SHELF_BREAK,
        BLOCK_SHELF_DEACTIVATE,
        BLOCK_SHELF_FALL,
        BLOCK_SHELF_HIT,
        BLOCK_SHELF_MULTI_SWAP,
        BLOCK_SHELF_PLACE,
        BLOCK_SHELF_PLACE_ITEM,
        BLOCK_SHELF_SINGLE_SWAP,
        BLOCK_SHELF_STEP,
        BLOCK_SHELF_TAKE_ITEM,
        BLOCK_SHELF_MUSHROOM_BOUNCE,
        BLOCK_SHELF_MUSHROOM_BREAK,
        BLOCK_SHELF_MUSHROOM_FALL,
        BLOCK_SHELF_MUSHROOM_PLACE,
        BLOCK_SHELF_MUSHROOM_STEP,
        BLOCK_SHROOMLIGHT_BREAK,
        BLOCK_SHROOMLIGHT_FALL,
        BLOCK_SHROOMLIGHT_HIT,
        BLOCK_SHROOMLIGHT_PLACE,
        BLOCK_SHROOMLIGHT_STEP,
        BLOCK_SHULKER_BOX_CLOSE,
        BLOCK_SHULKER_BOX_OPEN,
        BLOCK_SIGN_WAXED_INTERACT_FAIL,
        BLOCK_SLIME_BLOCK_BREAK,
        BLOCK_SLIME_BLOCK_FALL,
        BLOCK_SLIME_BLOCK_HIT,
        BLOCK_SLIME_BLOCK_PLACE,
        BLOCK_SLIME_BLOCK_STEP,
        BLOCK_SMALL_AMETHYST_BUD_BREAK,
        BLOCK_SMALL_AMETHYST_BUD_PLACE,
        BLOCK_SMALL_DRIPLEAF_BREAK,
        BLOCK_SMALL_DRIPLEAF_FALL,
        BLOCK_SMALL_DRIPLEAF_HIT,
        BLOCK_SMALL_DRIPLEAF_PLACE,
        BLOCK_SMALL_DRIPLEAF_STEP,
        BLOCK_SMITHING_TABLE_USE,
        BLOCK_SMOKER_SMOKE,
        BLOCK_SNIFFER_EGG_CRACK,
        BLOCK_SNIFFER_EGG_HATCH,
        BLOCK_SNIFFER_EGG_PLOP,
        BLOCK_SNOW_BREAK,
        BLOCK_SNOW_FALL,
        BLOCK_SNOW_HIT,
        BLOCK_SNOW_PLACE,
        BLOCK_SNOW_STEP,
        BLOCK_SOUL_SAND_BREAK,
        BLOCK_SOUL_SAND_FALL,
        BLOCK_SOUL_SAND_HIT,
        BLOCK_SOUL_SAND_PLACE,
        BLOCK_SOUL_SAND_STEP,
        BLOCK_SOUL_SOIL_BREAK,
        BLOCK_SOUL_SOIL_FALL,
        BLOCK_SOUL_SOIL_HIT,
        BLOCK_SOUL_SOIL_PLACE,
        BLOCK_SOUL_SOIL_STEP,
        BLOCK_SPAWNER_BREAK,
        BLOCK_SPAWNER_FALL,
        BLOCK_SPAWNER_HIT,
        BLOCK_SPAWNER_PLACE,
        BLOCK_SPAWNER_STEP,
        BLOCK_SPONGE_ABSORB,
        BLOCK_SPONGE_BREAK,
        BLOCK_SPONGE_FALL,
        BLOCK_SPONGE_HIT,
        BLOCK_SPONGE_PLACE,
        BLOCK_SPONGE_STEP,
        BLOCK_SPORE_BLOSSOM_BREAK,
        BLOCK_SPORE_BLOSSOM_FALL,
        BLOCK_SPORE_BLOSSOM_HIT,
        BLOCK_SPORE_BLOSSOM_PLACE,
        BLOCK_SPORE_BLOSSOM_STEP,
        BLOCK_STEM_BREAK,
        BLOCK_STEM_FALL,
        BLOCK_STEM_HIT,
        BLOCK_STEM_PLACE,
        BLOCK_STEM_STEP,
        BLOCK_STONE_BREAK,
        BLOCK_STONE_FALL,
        BLOCK_STONE_HIT,
        BLOCK_STONE_PLACE,
        BLOCK_STONE_STEP,
        BLOCK_STONE_BUTTON_CLICK_OFF,
        BLOCK_STONE_BUTTON_CLICK_ON,
        BLOCK_STONE_PRESSURE_PLATE_CLICK_OFF,
        BLOCK_STONE_PRESSURE_PLATE_CLICK_ON,
        BLOCK_STRAW_BED_BREAK,
        BLOCK_STRAW_BED_BREAK_LEAVE,
        BLOCK_STRAW_BED_FALL,
        BLOCK_STRAW_BED_HIT,
        BLOCK_STRAW_BED_PLACE,
        BLOCK_STRAW_BED_STEP,
        BLOCK_SULFUR_BREAK,
        BLOCK_SULFUR_FALL,
        BLOCK_SULFUR_HIT,
        BLOCK_SULFUR_PLACE,
        BLOCK_SULFUR_STEP,
        BLOCK_SULFUR_SPIKE_BREAK,
        BLOCK_SULFUR_SPIKE_FALL,
        BLOCK_SULFUR_SPIKE_HIT,
        BLOCK_SULFUR_SPIKE_LAND,
        BLOCK_SULFUR_SPIKE_PLACE,
        BLOCK_SULFUR_SPIKE_STEP,
        BLOCK_SUSPICIOUS_GRAVEL_BREAK,
        BLOCK_SUSPICIOUS_GRAVEL_FALL,
        BLOCK_SUSPICIOUS_GRAVEL_HIT,
        BLOCK_SUSPICIOUS_GRAVEL_PLACE,
        BLOCK_SUSPICIOUS_GRAVEL_STEP,
        BLOCK_SUSPICIOUS_SAND_BREAK,
        BLOCK_SUSPICIOUS_SAND_FALL,
        BLOCK_SUSPICIOUS_SAND_HIT,
        BLOCK_SUSPICIOUS_SAND_PLACE,
        BLOCK_SUSPICIOUS_SAND_STEP,
        BLOCK_SWEET_BERRY_BUSH_BREAK,
        BLOCK_SWEET_BERRY_BUSH_PICK_BERRIES,
        BLOCK_SWEET_BERRY_BUSH_PLACE,
        BLOCK_TRIAL_SPAWNER_ABOUT_TO_SPAWN_ITEM,
        BLOCK_TRIAL_SPAWNER_AMBIENT,
        BLOCK_TRIAL_SPAWNER_AMBIENT_OMINOUS,
        BLOCK_TRIAL_SPAWNER_BREAK,
        BLOCK_TRIAL_SPAWNER_CLOSE_SHUTTER,
        BLOCK_TRIAL_SPAWNER_DETECT_PLAYER,
        BLOCK_TRIAL_SPAWNER_EJECT_ITEM,
        BLOCK_TRIAL_SPAWNER_FALL,
        BLOCK_TRIAL_SPAWNER_HIT,
        BLOCK_TRIAL_SPAWNER_OMINOUS_ACTIVATE,
        BLOCK_TRIAL_SPAWNER_OPEN_SHUTTER,
        BLOCK_TRIAL_SPAWNER_PLACE,
        BLOCK_TRIAL_SPAWNER_SPAWN_ITEM,
        BLOCK_TRIAL_SPAWNER_SPAWN_ITEM_BEGIN,
        BLOCK_TRIAL_SPAWNER_SPAWN_MOB,
        BLOCK_TRIAL_SPAWNER_STEP,
        BLOCK_TRIPWIRE_ATTACH,
        BLOCK_TRIPWIRE_CLICK_OFF,
        BLOCK_TRIPWIRE_CLICK_ON,
        BLOCK_TRIPWIRE_DETACH,
        BLOCK_TUFF_BREAK,
        BLOCK_TUFF_FALL,
        BLOCK_TUFF_HIT,
        BLOCK_TUFF_PLACE,
        BLOCK_TUFF_STEP,
        BLOCK_TUFF_BRICKS_BREAK,
        BLOCK_TUFF_BRICKS_FALL,
        BLOCK_TUFF_BRICKS_HIT,
        BLOCK_TUFF_BRICKS_PLACE,
        BLOCK_TUFF_BRICKS_STEP,
        BLOCK_VAULT_ACTIVATE,
        BLOCK_VAULT_AMBIENT,
        BLOCK_VAULT_BREAK,
        BLOCK_VAULT_CLOSE_SHUTTER,
        BLOCK_VAULT_DEACTIVATE,
        BLOCK_VAULT_EJECT_ITEM,
        BLOCK_VAULT_FALL,
        BLOCK_VAULT_HIT,
        BLOCK_VAULT_INSERT_ITEM,
        BLOCK_VAULT_INSERT_ITEM_FAIL,
        BLOCK_VAULT_OPEN_SHUTTER,
        BLOCK_VAULT_PLACE,
        BLOCK_VAULT_REJECT_REWARDED_PLAYER,
        BLOCK_VAULT_STEP,
        BLOCK_VINE_BREAK,
        BLOCK_VINE_FALL,
        BLOCK_VINE_HIT,
        BLOCK_VINE_PLACE,
        BLOCK_VINE_STEP,
        BLOCK_WART_BLOCK_BREAK,
        BLOCK_WART_BLOCK_FALL,
        BLOCK_WART_BLOCK_HIT,
        BLOCK_WART_BLOCK_PLACE,
        BLOCK_WART_BLOCK_STEP,
        BLOCK_WATER_AMBIENT,
        BLOCK_WEEPING_VINES_BREAK,
        BLOCK_WEEPING_VINES_FALL,
        BLOCK_WEEPING_VINES_HIT,
        BLOCK_WEEPING_VINES_PLACE,
        BLOCK_WEEPING_VINES_STEP,
        BLOCK_WET_GRASS_BREAK,
        BLOCK_WET_GRASS_FALL,
        BLOCK_WET_GRASS_HIT,
        BLOCK_WET_GRASS_PLACE,
        BLOCK_WET_GRASS_STEP,
        BLOCK_WET_SPONGE_BREAK,
        BLOCK_WET_SPONGE_DRIES,
        BLOCK_WET_SPONGE_FALL,
        BLOCK_WET_SPONGE_HIT,
        BLOCK_WET_SPONGE_PLACE,
        BLOCK_WET_SPONGE_STEP,
        BLOCK_WOOD_BREAK,
        BLOCK_WOOD_FALL,
        BLOCK_WOOD_HIT,
        BLOCK_WOOD_PLACE,
        BLOCK_WOOD_STEP,
        BLOCK_WOODEN_BUTTON_CLICK_OFF,
        BLOCK_WOODEN_BUTTON_CLICK_ON,
        BLOCK_WOODEN_DOOR_CLOSE,
        BLOCK_WOODEN_DOOR_OPEN,
        BLOCK_WOODEN_PRESSURE_PLATE_CLICK_OFF,
        BLOCK_WOODEN_PRESSURE_PLATE_CLICK_ON,
        BLOCK_WOODEN_TRAPDOOR_CLOSE,
        BLOCK_WOODEN_TRAPDOOR_OPEN,
        BLOCK_WOOL_BREAK,
        BLOCK_WOOL_FALL,
        BLOCK_WOOL_HIT,
        BLOCK_WOOL_PLACE,
        BLOCK_WOOL_STEP,
        ENCHANT_THORNS_HIT,
        ENTITY_ALLAY_AMBIENT_WITH_ITEM,
        ENTITY_ALLAY_AMBIENT_WITHOUT_ITEM,
        ENTITY_ALLAY_DEATH,
        ENTITY_ALLAY_HURT,
        ENTITY_ALLAY_ITEM_GIVEN,
        ENTITY_ALLAY_ITEM_TAKEN,
        ENTITY_ALLAY_ITEM_THROWN,
        ENTITY_ARMADILLO_AMBIENT,
        ENTITY_ARMADILLO_BRUSH,
        ENTITY_ARMADILLO_DEATH,
        ENTITY_ARMADILLO_EAT,
        ENTITY_ARMADILLO_HURT,
        ENTITY_ARMADILLO_HURT_REDUCED,
        ENTITY_ARMADILLO_LAND,
        ENTITY_ARMADILLO_PEEK,
        ENTITY_ARMADILLO_ROLL,
        ENTITY_ARMADILLO_SCUTE_DROP,
        ENTITY_ARMADILLO_STEP,
        ENTITY_ARMADILLO_UNROLL_FINISH,
        ENTITY_ARMADILLO_UNROLL_START,
        ENTITY_ARMOR_STAND_BREAK,
        ENTITY_ARMOR_STAND_FALL,
        ENTITY_ARMOR_STAND_HIT,
        ENTITY_ARMOR_STAND_PLACE,
        ENTITY_ARROW_HIT,
        ENTITY_ARROW_HIT_PLAYER,
        ENTITY_ARROW_SHOOT,
        ENTITY_AXOLOTL_ATTACK,
        ENTITY_AXOLOTL_DEATH,
        ENTITY_AXOLOTL_HURT,
        ENTITY_AXOLOTL_IDLE_AIR,
        ENTITY_AXOLOTL_IDLE_WATER,
        ENTITY_AXOLOTL_SPLASH,
        ENTITY_AXOLOTL_SWIM,
        ENTITY_BABY_CAT_AMBIENT,
        ENTITY_BABY_CAT_BEG_FOR_FOOD,
        ENTITY_BABY_CAT_DEATH,
        ENTITY_BABY_CAT_EAT,
        ENTITY_BABY_CAT_HISS,
        ENTITY_BABY_CAT_HURT,
        ENTITY_BABY_CAT_PURR,
        ENTITY_BABY_CAT_PURREOW,
        ENTITY_BABY_CAT_STRAY_AMBIENT,
        ENTITY_BABY_CHICKEN_AMBIENT,
        ENTITY_BABY_CHICKEN_DEATH,
        ENTITY_BABY_CHICKEN_HURT,
        ENTITY_BABY_CHICKEN_STEP,
        ENTITY_BABY_HORSE_AMBIENT,
        ENTITY_BABY_HORSE_ANGRY,
        ENTITY_BABY_HORSE_BREATHE,
        ENTITY_BABY_HORSE_DEATH,
        ENTITY_BABY_HORSE_EAT,
        ENTITY_BABY_HORSE_HURT,
        ENTITY_BABY_HORSE_LAND,
        ENTITY_BABY_HORSE_STEP,
        ENTITY_BABY_NAUTILUS_AMBIENT,
        ENTITY_BABY_NAUTILUS_AMBIENT_LAND,
        ENTITY_BABY_NAUTILUS_DEATH,
        ENTITY_BABY_NAUTILUS_DEATH_LAND,
        ENTITY_BABY_NAUTILUS_EAT,
        ENTITY_BABY_NAUTILUS_HURT,
        ENTITY_BABY_NAUTILUS_HURT_LAND,
        ENTITY_BABY_NAUTILUS_SWIM,
        ENTITY_BABY_PIG_AMBIENT,
        ENTITY_BABY_PIG_DEATH,
        ENTITY_BABY_PIG_EAT,
        ENTITY_BABY_PIG_HURT,
        ENTITY_BABY_PIG_STEP,
        ENTITY_BABY_WOLF_AMBIENT,
        ENTITY_BABY_WOLF_DEATH,
        ENTITY_BABY_WOLF_GROWL,
        ENTITY_BABY_WOLF_HURT,
        ENTITY_BABY_WOLF_PANT,
        ENTITY_BABY_WOLF_STEP,
        ENTITY_BABY_WOLF_WHINE,
        ENTITY_BAT_AMBIENT,
        ENTITY_BAT_DEATH,
        ENTITY_BAT_HURT,
        ENTITY_BAT_LOOP,
        ENTITY_BAT_TAKEOFF,
        ENTITY_BEE_DEATH,
        ENTITY_BEE_HURT,
        ENTITY_BEE_LOOP,
        ENTITY_BEE_LOOP_AGGRESSIVE,
        ENTITY_BEE_POLLINATE,
        ENTITY_BEE_STING,
        ENTITY_BLAZE_AMBIENT,
        ENTITY_BLAZE_BURN,
        ENTITY_BLAZE_DEATH,
        ENTITY_BLAZE_HURT,
        ENTITY_BLAZE_SHOOT,
        ENTITY_BOAT_PADDLE_LAND,
        ENTITY_BOAT_PADDLE_WATER,
        ENTITY_BOGGED_AMBIENT,
        ENTITY_BOGGED_DEATH,
        ENTITY_BOGGED_HURT,
        ENTITY_BOGGED_SHEAR,
        ENTITY_BOGGED_STEP,
        ENTITY_BREEZE_CHARGE,
        ENTITY_BREEZE_DEATH,
        ENTITY_BREEZE_DEFLECT,
        ENTITY_BREEZE_HURT,
        ENTITY_BREEZE_IDLE_AIR,
        ENTITY_BREEZE_IDLE_GROUND,
        ENTITY_BREEZE_INHALE,
        ENTITY_BREEZE_JUMP,
        ENTITY_BREEZE_LAND,
        ENTITY_BREEZE_SHOOT,
        ENTITY_BREEZE_SLIDE,
        ENTITY_BREEZE_WHIRL,
        ENTITY_BREEZE_WIND_BURST,
        ENTITY_CAMEL_AMBIENT,
        ENTITY_CAMEL_DASH,
        ENTITY_CAMEL_DASH_READY,
        ENTITY_CAMEL_DEATH,
        ENTITY_CAMEL_EAT,
        ENTITY_CAMEL_HURT,
        ENTITY_CAMEL_SADDLE,
        ENTITY_CAMEL_SIT,
        ENTITY_CAMEL_STAND,
        ENTITY_CAMEL_STEP,
        ENTITY_CAMEL_STEP_SAND,
        ENTITY_CAMEL_HUSK_AMBIENT,
        ENTITY_CAMEL_HUSK_DASH,
        ENTITY_CAMEL_HUSK_DASH_READY,
        ENTITY_CAMEL_HUSK_DEATH,
        ENTITY_CAMEL_HUSK_EAT,
        ENTITY_CAMEL_HUSK_HURT,
        ENTITY_CAMEL_HUSK_SADDLE,
        ENTITY_CAMEL_HUSK_SIT,
        ENTITY_CAMEL_HUSK_STAND,
        ENTITY_CAMEL_HUSK_STEP,
        ENTITY_CAMEL_HUSK_STEP_SAND,
        ENTITY_CAT_AMBIENT,
        ENTITY_CAT_BEG_FOR_FOOD,
        ENTITY_CAT_DEATH,
        ENTITY_CAT_EAT,
        ENTITY_CAT_HISS,
        ENTITY_CAT_HURT,
        ENTITY_CAT_PURR,
        ENTITY_CAT_PURREOW,
        ENTITY_CAT_STRAY_AMBIENT,
        ENTITY_CAT_ROYAL_AMBIENT,
        ENTITY_CAT_ROYAL_BEG_FOR_FOOD,
        ENTITY_CAT_ROYAL_DEATH,
        ENTITY_CAT_ROYAL_EAT,
        ENTITY_CAT_ROYAL_HISS,
        ENTITY_CAT_ROYAL_HURT,
        ENTITY_CAT_ROYAL_PURR,
        ENTITY_CAT_ROYAL_PURREOW,
        ENTITY_CAT_ROYAL_STRAY_AMBIENT,
        ENTITY_CHICKEN_AMBIENT,
        ENTITY_CHICKEN_DEATH,
        ENTITY_CHICKEN_EGG,
        ENTITY_CHICKEN_HURT,
        ENTITY_CHICKEN_STEP,
        ENTITY_CHICKEN_PICKY_AMBIENT,
        ENTITY_CHICKEN_PICKY_DEATH,
        ENTITY_CHICKEN_PICKY_HURT,
        ENTITY_CHICKEN_PICKY_STEP,
        ENTITY_COD_AMBIENT,
        ENTITY_COD_DEATH,
        ENTITY_COD_FLOP,
        ENTITY_COD_HURT,
        ENTITY_COPPER_GOLEM_DEATH,
        ENTITY_COPPER_GOLEM_HURT,
        ENTITY_COPPER_GOLEM_ITEM_DROP,
        ENTITY_COPPER_GOLEM_ITEM_NO_DROP,
        ENTITY_COPPER_GOLEM_NO_ITEM_GET,
        ENTITY_COPPER_GOLEM_NO_ITEM_NO_GET,
        ENTITY_COPPER_GOLEM_SHEAR,
        ENTITY_COPPER_GOLEM_SPAWN,
        ENTITY_COPPER_GOLEM_SPIN,
        ENTITY_COPPER_GOLEM_STEP,
        ENTITY_COPPER_GOLEM_BECOME_STATUE,
        ENTITY_COPPER_GOLEM_OXIDIZED_DEATH,
        ENTITY_COPPER_GOLEM_OXIDIZED_HURT,
        ENTITY_COPPER_GOLEM_OXIDIZED_SPIN,
        ENTITY_COPPER_GOLEM_OXIDIZED_STEP,
        ENTITY_COPPER_GOLEM_WEATHERED_DEATH,
        ENTITY_COPPER_GOLEM_WEATHERED_HURT,
        ENTITY_COPPER_GOLEM_WEATHERED_SPIN,
        ENTITY_COPPER_GOLEM_WEATHERED_STEP,
        ENTITY_COW_AMBIENT,
        ENTITY_COW_DEATH,
        ENTITY_COW_HURT,
        ENTITY_COW_MILK,
        ENTITY_COW_STEP,
        ENTITY_COW_MOODY_AMBIENT,
        ENTITY_COW_MOODY_DEATH,
        ENTITY_COW_MOODY_HURT,
        ENTITY_COW_MOODY_STEP,
        ENTITY_CREAKING_ACTIVATE,
        ENTITY_CREAKING_AMBIENT,
        ENTITY_CREAKING_ATTACK,
        ENTITY_CREAKING_DEACTIVATE,
        ENTITY_CREAKING_DEATH,
        ENTITY_CREAKING_FREEZE,
        ENTITY_CREAKING_SPAWN,
        ENTITY_CREAKING_STEP,
        ENTITY_CREAKING_SWAY,
        ENTITY_CREAKING_TWITCH,
        ENTITY_CREAKING_UNFREEZE,
        ENTITY_CREEPER_DEATH,
        ENTITY_CREEPER_HURT,
        ENTITY_CREEPER_PRIMED,
        ENTITY_CUSHION_BREAK,
        ENTITY_CUSHION_GET_UP,
        ENTITY_CUSHION_PLACE,
        ENTITY_CUSHION_SIT,
        ENTITY_DOLPHIN_AMBIENT,
        ENTITY_DOLPHIN_AMBIENT_WATER,
        ENTITY_DOLPHIN_ATTACK,
        ENTITY_DOLPHIN_DEATH,
        ENTITY_DOLPHIN_EAT,
        ENTITY_DOLPHIN_HURT,
        ENTITY_DOLPHIN_JUMP,
        ENTITY_DOLPHIN_PLAY,
        ENTITY_DOLPHIN_SPLASH,
        ENTITY_DOLPHIN_SWIM,
        ENTITY_DONKEY_AMBIENT,
        ENTITY_DONKEY_ANGRY,
        ENTITY_DONKEY_CHEST,
        ENTITY_DONKEY_DEATH,
        ENTITY_DONKEY_EAT,
        ENTITY_DONKEY_HURT,
        ENTITY_DONKEY_JUMP,
        ENTITY_DRAGON_FIREBALL_EXPLODE,
        ENTITY_DROWNED_AMBIENT,
        ENTITY_DROWNED_AMBIENT_WATER,
        ENTITY_DROWNED_CONVERTED_TO_ZOMBIE,
        ENTITY_DROWNED_DEATH,
        ENTITY_DROWNED_DEATH_WATER,
        ENTITY_DROWNED_HURT,
        ENTITY_DROWNED_HURT_WATER,
        ENTITY_DROWNED_SHOOT,
        ENTITY_DROWNED_STEP,
        ENTITY_DROWNED_SWIM,
        ENTITY_EGG_THROW,
        ENTITY_ELDER_GUARDIAN_AMBIENT,
        ENTITY_ELDER_GUARDIAN_AMBIENT_LAND,
        ENTITY_ELDER_GUARDIAN_CURSE,
        ENTITY_ELDER_GUARDIAN_DEATH,
        ENTITY_ELDER_GUARDIAN_DEATH_LAND,
        ENTITY_ELDER_GUARDIAN_FLOP,
        ENTITY_ELDER_GUARDIAN_HURT,
        ENTITY_ELDER_GUARDIAN_HURT_LAND,
        ENTITY_ENDER_DRAGON_AMBIENT,
        ENTITY_ENDER_DRAGON_DEATH,
        ENTITY_ENDER_DRAGON_FLAP,
        ENTITY_ENDER_DRAGON_GROWL,
        ENTITY_ENDER_DRAGON_HURT,
        ENTITY_ENDER_DRAGON_SHOOT,
        ENTITY_ENDER_EYE_DEATH,
        ENTITY_ENDER_EYE_LAUNCH,
        ENTITY_ENDER_PEARL_THROW,
        ENTITY_ENDERMAN_AMBIENT,
        ENTITY_ENDERMAN_DEATH,
        ENTITY_ENDERMAN_HURT,
        ENTITY_ENDERMAN_SCREAM,
        ENTITY_ENDERMAN_STARE,
        ENTITY_ENDERMAN_TELEPORT,
        ENTITY_ENDERMITE_AMBIENT,
        ENTITY_ENDERMITE_DEATH,
        ENTITY_ENDERMITE_HURT,
        ENTITY_ENDERMITE_STEP,
        ENTITY_EVOKER_AMBIENT,
        ENTITY_EVOKER_CAST_SPELL,
        ENTITY_EVOKER_CELEBRATE,
        ENTITY_EVOKER_DEATH,
        ENTITY_EVOKER_HURT,
        ENTITY_EVOKER_PREPARE_ATTACK,
        ENTITY_EVOKER_PREPARE_SUMMON,
        ENTITY_EVOKER_PREPARE_WOLOLO,
        ENTITY_EVOKER_FANGS_ATTACK,
        ENTITY_EXPERIENCE_BOTTLE_THROW,
        ENTITY_EXPERIENCE_ORB_PICKUP,
        ENTITY_FIREWORK_ROCKET_BLAST,
        ENTITY_FIREWORK_ROCKET_BLAST_FAR,
        ENTITY_FIREWORK_ROCKET_LARGE_BLAST,
        ENTITY_FIREWORK_ROCKET_LARGE_BLAST_FAR,
        ENTITY_FIREWORK_ROCKET_LAUNCH,
        ENTITY_FIREWORK_ROCKET_SHOOT,
        ENTITY_FIREWORK_ROCKET_TWINKLE,
        ENTITY_FIREWORK_ROCKET_TWINKLE_FAR,
        ENTITY_FISH_SWIM,
        ENTITY_FISHING_BOBBER_RETRIEVE,
        ENTITY_FISHING_BOBBER_SPLASH,
        ENTITY_FISHING_BOBBER_THROW,
        ENTITY_FOX_AGGRO,
        ENTITY_FOX_AMBIENT,
        ENTITY_FOX_BITE,
        ENTITY_FOX_DEATH,
        ENTITY_FOX_EAT,
        ENTITY_FOX_HURT,
        ENTITY_FOX_SCREECH,
        ENTITY_FOX_SLEEP,
        ENTITY_FOX_SNIFF,
        ENTITY_FOX_SPIT,
        ENTITY_FOX_TELEPORT,
        ENTITY_FROG_AMBIENT,
        ENTITY_FROG_DEATH,
        ENTITY_FROG_EAT,
        ENTITY_FROG_HURT,
        ENTITY_FROG_LAY_SPAWN,
        ENTITY_FROG_LONG_JUMP,
        ENTITY_FROG_STEP,
        ENTITY_FROG_TONGUE,
        ENTITY_FROSTBITE_AMBIENT,
        ENTITY_FROSTBITE_CONVERTED_TO_ZOMBIE,
        ENTITY_FROSTBITE_DEATH,
        ENTITY_FROSTBITE_HURT,
        ENTITY_FROSTBITE_STEP,
        ENTITY_FROSTBITE_THROW,
        ENTITY_GENERIC_BIG_FALL,
        ENTITY_GENERIC_BURN,
        ENTITY_GENERIC_DEATH,
        ENTITY_GENERIC_DRINK,
        ENTITY_GENERIC_EAT,
        ENTITY_GENERIC_EXPLODE,
        ENTITY_GENERIC_EXTINGUISH_FIRE,
        ENTITY_GENERIC_HURT,
        ENTITY_GENERIC_SMALL_FALL,
        ENTITY_GENERIC_SPLASH,
        ENTITY_GENERIC_SWIM,
        ENTITY_GHAST_AMBIENT,
        ENTITY_GHAST_DEATH,
        ENTITY_GHAST_HURT,
        ENTITY_GHAST_SCREAM,
        ENTITY_GHAST_SHOOT,
        ENTITY_GHAST_WARN,
        ENTITY_GHASTLING_AMBIENT,
        ENTITY_GHASTLING_DEATH,
        ENTITY_GHASTLING_HURT,
        ENTITY_GHASTLING_SPAWN,
        ENTITY_GLOW_ITEM_FRAME_ADD_ITEM,
        ENTITY_GLOW_ITEM_FRAME_BREAK,
        ENTITY_GLOW_ITEM_FRAME_PLACE,
        ENTITY_GLOW_ITEM_FRAME_REMOVE_ITEM,
        ENTITY_GLOW_ITEM_FRAME_ROTATE_ITEM,
        ENTITY_GLOW_SQUID_AMBIENT,
        ENTITY_GLOW_SQUID_DEATH,
        ENTITY_GLOW_SQUID_HURT,
        ENTITY_GLOW_SQUID_SQUIRT,
        ENTITY_GOAT_AMBIENT,
        ENTITY_GOAT_DEATH,
        ENTITY_GOAT_EAT,
        ENTITY_GOAT_HORN_BREAK,
        ENTITY_GOAT_HURT,
        ENTITY_GOAT_LONG_JUMP,
        ENTITY_GOAT_MILK,
        ENTITY_GOAT_PREPARE_RAM,
        ENTITY_GOAT_RAM_IMPACT,
        ENTITY_GOAT_SCREAMING_AMBIENT,
        ENTITY_GOAT_SCREAMING_DEATH,
        ENTITY_GOAT_SCREAMING_EAT,
        ENTITY_GOAT_SCREAMING_HURT,
        ENTITY_GOAT_SCREAMING_LONG_JUMP,
        ENTITY_GOAT_SCREAMING_MILK,
        ENTITY_GOAT_SCREAMING_PREPARE_RAM,
        ENTITY_GOAT_SCREAMING_RAM_IMPACT,
        ENTITY_GOAT_STEP,
        ENTITY_GUARDIAN_AMBIENT,
        ENTITY_GUARDIAN_AMBIENT_LAND,
        ENTITY_GUARDIAN_ATTACK,
        ENTITY_GUARDIAN_DEATH,
        ENTITY_GUARDIAN_DEATH_LAND,
        ENTITY_GUARDIAN_FLOP,
        ENTITY_GUARDIAN_HURT,
        ENTITY_GUARDIAN_HURT_LAND,
        ENTITY_HAPPY_GHAST_AMBIENT,
        ENTITY_HAPPY_GHAST_DEATH,
        ENTITY_HAPPY_GHAST_EQUIP,
        ENTITY_HAPPY_GHAST_HARNESS_GOGGLES_DOWN,
        ENTITY_HAPPY_GHAST_HARNESS_GOGGLES_UP,
        ENTITY_HAPPY_GHAST_HURT,
        ENTITY_HAPPY_GHAST_RIDING,
        ENTITY_HAPPY_GHAST_UNEQUIP,
        ENTITY_HOGLIN_AMBIENT,
        ENTITY_HOGLIN_ANGRY,
        ENTITY_HOGLIN_ATTACK,
        ENTITY_HOGLIN_CONVERTED_TO_ZOMBIFIED,
        ENTITY_HOGLIN_DEATH,
        ENTITY_HOGLIN_HURT,
        ENTITY_HOGLIN_RETREAT,
        ENTITY_HOGLIN_STEP,
        ENTITY_HORSE_AMBIENT,
        ENTITY_HORSE_ANGRY,
        ENTITY_HORSE_ARMOR,
        ENTITY_HORSE_BREATHE,
        ENTITY_HORSE_DEATH,
        ENTITY_HORSE_EAT,
        ENTITY_HORSE_GALLOP,
        ENTITY_HORSE_HURT,
        ENTITY_HORSE_JUMP,
        ENTITY_HORSE_LAND,
        ENTITY_HORSE_SADDLE,
        ENTITY_HORSE_STEP,
        ENTITY_HORSE_STEP_WOOD,
        ENTITY_HOSTILE_BIG_FALL,
        ENTITY_HOSTILE_DEATH,
        ENTITY_HOSTILE_HURT,
        ENTITY_HOSTILE_SMALL_FALL,
        ENTITY_HOSTILE_SPLASH,
        ENTITY_HOSTILE_SWIM,
        ENTITY_HUSK_AMBIENT,
        ENTITY_HUSK_CONVERTED_TO_ZOMBIE,
        ENTITY_HUSK_DEATH,
        ENTITY_HUSK_HURT,
        ENTITY_HUSK_STEP,
        ENTITY_ICE_BALL_BREAK,
        ENTITY_ICE_BALL_THROW,
        ENTITY_ILLUSIONER_AMBIENT,
        ENTITY_ILLUSIONER_CAST_SPELL,
        ENTITY_ILLUSIONER_DEATH,
        ENTITY_ILLUSIONER_HURT,
        ENTITY_ILLUSIONER_MIRROR_MOVE,
        ENTITY_ILLUSIONER_PREPARE_BLINDNESS,
        ENTITY_ILLUSIONER_PREPARE_MIRROR,
        ENTITY_IRON_GOLEM_ATTACK,
        ENTITY_IRON_GOLEM_DAMAGE,
        ENTITY_IRON_GOLEM_DEATH,
        ENTITY_IRON_GOLEM_HURT,
        ENTITY_IRON_GOLEM_REPAIR,
        ENTITY_IRON_GOLEM_STEP,
        ENTITY_ITEM_BREAK,
        ENTITY_ITEM_PICKUP,
        ENTITY_ITEM_FRAME_ADD_ITEM,
        ENTITY_ITEM_FRAME_BREAK,
        ENTITY_ITEM_FRAME_PLACE,
        ENTITY_ITEM_FRAME_REMOVE_ITEM,
        ENTITY_ITEM_FRAME_ROTATE_ITEM,
        ENTITY_LIGHTNING_BOLT_IMPACT,
        ENTITY_LIGHTNING_BOLT_THUNDER,
        ENTITY_LINGERING_POTION_THROW,
        ENTITY_LLAMA_AMBIENT,
        ENTITY_LLAMA_ANGRY,
        ENTITY_LLAMA_CHEST,
        ENTITY_LLAMA_DEATH,
        ENTITY_LLAMA_EAT,
        ENTITY_LLAMA_HURT,
        ENTITY_LLAMA_SPIT,
        ENTITY_LLAMA_STEP,
        ENTITY_LLAMA_SWAG,
        ENTITY_MAGMA_CUBE_DEATH,
        ENTITY_MAGMA_CUBE_DEATH_SMALL,
        ENTITY_MAGMA_CUBE_HURT,
        ENTITY_MAGMA_CUBE_HURT_SMALL,
        ENTITY_MAGMA_CUBE_JUMP,
        ENTITY_MAGMA_CUBE_SQUISH,
        ENTITY_MAGMA_CUBE_SQUISH_SMALL,
        ENTITY_MINECART_INSIDE,
        ENTITY_MINECART_INSIDE_UNDERWATER,
        ENTITY_MINECART_RIDING,
        ENTITY_MOOSHROOM_CONVERT,
        ENTITY_MOOSHROOM_EAT,
        ENTITY_MOOSHROOM_MILK,
        ENTITY_MOOSHROOM_SHEAR,
        ENTITY_MOOSHROOM_SUSPICIOUS_MILK,
        ENTITY_MULE_AMBIENT,
        ENTITY_MULE_ANGRY,
        ENTITY_MULE_CHEST,
        ENTITY_MULE_DEATH,
        ENTITY_MULE_EAT,
        ENTITY_MULE_HURT,
        ENTITY_MULE_JUMP,
        ENTITY_NAUTILUS_AMBIENT,
        ENTITY_NAUTILUS_AMBIENT_LAND,
        ENTITY_NAUTILUS_DASH,
        ENTITY_NAUTILUS_DASH_LAND,
        ENTITY_NAUTILUS_DASH_READY,
        ENTITY_NAUTILUS_DASH_READY_LAND,
        ENTITY_NAUTILUS_DEATH,
        ENTITY_NAUTILUS_DEATH_LAND,
        ENTITY_NAUTILUS_EAT,
        ENTITY_NAUTILUS_HURT,
        ENTITY_NAUTILUS_HURT_LAND,
        ENTITY_NAUTILUS_RIDING,
        ENTITY_NAUTILUS_SWIM,
        ENTITY_OCELOT_AMBIENT,
        ENTITY_OCELOT_DEATH,
        ENTITY_OCELOT_HURT,
        ENTITY_PAINTING_BREAK,
        ENTITY_PAINTING_PLACE,
        ENTITY_PANDA_AGGRESSIVE_AMBIENT,
        ENTITY_PANDA_AMBIENT,
        ENTITY_PANDA_BITE,
        ENTITY_PANDA_CANT_BREED,
        ENTITY_PANDA_DEATH,
        ENTITY_PANDA_EAT,
        ENTITY_PANDA_HURT,
        ENTITY_PANDA_PRE_SNEEZE,
        ENTITY_PANDA_SNEEZE,
        ENTITY_PANDA_STEP,
        ENTITY_PANDA_WORRIED_AMBIENT,
        ENTITY_PARCHED_AMBIENT,
        ENTITY_PARCHED_DEATH,
        ENTITY_PARCHED_HURT,
        ENTITY_PARCHED_STEP,
        ENTITY_PARROT_AMBIENT,
        ENTITY_PARROT_DEATH,
        ENTITY_PARROT_EAT,
        ENTITY_PARROT_FLY,
        ENTITY_PARROT_HURT,
        ENTITY_PARROT_IMITATE_BLAZE,
        ENTITY_PARROT_IMITATE_BOGGED,
        ENTITY_PARROT_IMITATE_BREEZE,
        ENTITY_PARROT_IMITATE_CAMEL_HUSK,
        ENTITY_PARROT_IMITATE_CREAKING,
        ENTITY_PARROT_IMITATE_CREEPER,
        ENTITY_PARROT_IMITATE_DROWNED,
        ENTITY_PARROT_IMITATE_ELDER_GUARDIAN,
        ENTITY_PARROT_IMITATE_ENDER_DRAGON,
        ENTITY_PARROT_IMITATE_ENDERMITE,
        ENTITY_PARROT_IMITATE_EVOKER,
        ENTITY_PARROT_IMITATE_FROSTBITE,
        ENTITY_PARROT_IMITATE_GHAST,
        ENTITY_PARROT_IMITATE_GUARDIAN,
        ENTITY_PARROT_IMITATE_HOGLIN,
        ENTITY_PARROT_IMITATE_HUSK,
        ENTITY_PARROT_IMITATE_ILLUSIONER,
        ENTITY_PARROT_IMITATE_MAGMA_CUBE,
        ENTITY_PARROT_IMITATE_PARCHED,
        ENTITY_PARROT_IMITATE_PHANTOM,
        ENTITY_PARROT_IMITATE_PIGLIN,
        ENTITY_PARROT_IMITATE_PIGLIN_BRUTE,
        ENTITY_PARROT_IMITATE_PILLAGER,
        ENTITY_PARROT_IMITATE_RAVAGER,
        ENTITY_PARROT_IMITATE_SHULKER,
        ENTITY_PARROT_IMITATE_SILVERFISH,
        ENTITY_PARROT_IMITATE_SKELETON,
        ENTITY_PARROT_IMITATE_SLIME,
        ENTITY_PARROT_IMITATE_SPIDER,
        ENTITY_PARROT_IMITATE_STRAY,
        ENTITY_PARROT_IMITATE_VEX,
        ENTITY_PARROT_IMITATE_VINDICATOR,
        ENTITY_PARROT_IMITATE_WARDEN,
        ENTITY_PARROT_IMITATE_WITCH,
        ENTITY_PARROT_IMITATE_WITHER,
        ENTITY_PARROT_IMITATE_WITHER_SKELETON,
        ENTITY_PARROT_IMITATE_ZOGLIN,
        ENTITY_PARROT_IMITATE_ZOMBIE,
        ENTITY_PARROT_IMITATE_ZOMBIE_HORSE,
        ENTITY_PARROT_IMITATE_ZOMBIE_NAUTILUS,
        ENTITY_PARROT_IMITATE_ZOMBIE_VILLAGER,
        ENTITY_PARROT_STEP,
        ENTITY_PHANTOM_AMBIENT,
        ENTITY_PHANTOM_BITE,
        ENTITY_PHANTOM_DEATH,
        ENTITY_PHANTOM_FLAP,
        ENTITY_PHANTOM_HURT,
        ENTITY_PHANTOM_SWOOP,
        ENTITY_PIG_AMBIENT,
        ENTITY_PIG_DEATH,
        ENTITY_PIG_EAT,
        ENTITY_PIG_HURT,
        ENTITY_PIG_SADDLE,
        ENTITY_PIG_STEP,
        ENTITY_PIG_BIG_AMBIENT,
        ENTITY_PIG_BIG_DEATH,
        ENTITY_PIG_BIG_EAT,
        ENTITY_PIG_BIG_HURT,
        ENTITY_PIG_MINI_AMBIENT,
        ENTITY_PIG_MINI_DEATH,
        ENTITY_PIG_MINI_EAT,
        ENTITY_PIG_MINI_HURT,
        ENTITY_PIGLIN_ADMIRING_ITEM,
        ENTITY_PIGLIN_AMBIENT,
        ENTITY_PIGLIN_ANGRY,
        ENTITY_PIGLIN_CELEBRATE,
        ENTITY_PIGLIN_CONVERTED_TO_ZOMBIFIED,
        ENTITY_PIGLIN_DEATH,
        ENTITY_PIGLIN_HURT,
        ENTITY_PIGLIN_JEALOUS,
        ENTITY_PIGLIN_RETREAT,
        ENTITY_PIGLIN_STEP,
        ENTITY_PIGLIN_BRUTE_AMBIENT,
        ENTITY_PIGLIN_BRUTE_ANGRY,
        ENTITY_PIGLIN_BRUTE_CONVERTED_TO_ZOMBIFIED,
        ENTITY_PIGLIN_BRUTE_DEATH,
        ENTITY_PIGLIN_BRUTE_HURT,
        ENTITY_PIGLIN_BRUTE_STEP,
        ENTITY_PILLAGER_AMBIENT,
        ENTITY_PILLAGER_CELEBRATE,
        ENTITY_PILLAGER_DEATH,
        ENTITY_PILLAGER_HURT,
        ENTITY_PLAYER_ATTACK_CRIT,
        ENTITY_PLAYER_ATTACK_KNOCKBACK,
        ENTITY_PLAYER_ATTACK_NODAMAGE,
        ENTITY_PLAYER_ATTACK_STRONG,
        ENTITY_PLAYER_ATTACK_SWEEP,
        ENTITY_PLAYER_ATTACK_WEAK,
        ENTITY_PLAYER_BIG_FALL,
        ENTITY_PLAYER_BREATH,
        ENTITY_PLAYER_BURP,
        ENTITY_PLAYER_DEATH,
        ENTITY_PLAYER_HURT,
        ENTITY_PLAYER_HURT_DROWN,
        ENTITY_PLAYER_HURT_FREEZE,
        ENTITY_PLAYER_HURT_ON_FIRE,
        ENTITY_PLAYER_HURT_SWEET_BERRY_BUSH,
        ENTITY_PLAYER_LEVELUP,
        ENTITY_PLAYER_SMALL_FALL,
        ENTITY_PLAYER_SPLASH,
        ENTITY_PLAYER_SPLASH_HIGH_SPEED,
        ENTITY_PLAYER_SWIM,
        ENTITY_PLAYER_TELEPORT,
        ENTITY_POLAR_BEAR_AMBIENT,
        ENTITY_POLAR_BEAR_AMBIENT_BABY,
        ENTITY_POLAR_BEAR_DEATH,
        ENTITY_POLAR_BEAR_HURT,
        ENTITY_POLAR_BEAR_STEP,
        ENTITY_POLAR_BEAR_WARNING,
        ENTITY_PUFFER_FISH_BLOW_OUT,
        ENTITY_PUFFER_FISH_BLOW_UP,
        ENTITY_PUFFER_FISH_DEATH,
        ENTITY_PUFFER_FISH_FLOP,
        ENTITY_PUFFER_FISH_HURT,
        ENTITY_PUFFER_FISH_STING,
        ENTITY_RABBIT_AMBIENT,
        ENTITY_RABBIT_ATTACK,
        ENTITY_RABBIT_DEATH,
        ENTITY_RABBIT_HURT,
        ENTITY_RABBIT_JUMP,
        ENTITY_RAVAGER_AMBIENT,
        ENTITY_RAVAGER_ATTACK,
        ENTITY_RAVAGER_CELEBRATE,
        ENTITY_RAVAGER_DEATH,
        ENTITY_RAVAGER_HURT,
        ENTITY_RAVAGER_ROAR,
        ENTITY_RAVAGER_STEP,
        ENTITY_RAVAGER_STUNNED,
        ENTITY_SALMON_AMBIENT,
        ENTITY_SALMON_DEATH,
        ENTITY_SALMON_FLOP,
        ENTITY_SALMON_HURT,
        ENTITY_SHEEP_AMBIENT,
        ENTITY_SHEEP_DEATH,
        ENTITY_SHEEP_HURT,
        ENTITY_SHEEP_SHEAR,
        ENTITY_SHEEP_STEP,
        ENTITY_SHULKER_AMBIENT,
        ENTITY_SHULKER_CLOSE,
        ENTITY_SHULKER_DEATH,
        ENTITY_SHULKER_HURT,
        ENTITY_SHULKER_HURT_CLOSED,
        ENTITY_SHULKER_OPEN,
        ENTITY_SHULKER_SHOOT,
        ENTITY_SHULKER_TELEPORT,
        ENTITY_SHULKER_BULLET_HIT,
        ENTITY_SHULKER_BULLET_HURT,
        ENTITY_SILVERFISH_AMBIENT,
        ENTITY_SILVERFISH_DEATH,
        ENTITY_SILVERFISH_HURT,
        ENTITY_SILVERFISH_STEP,
        ENTITY_SKELETON_AMBIENT,
        ENTITY_SKELETON_CONVERTED_TO_STRAY,
        ENTITY_SKELETON_DEATH,
        ENTITY_SKELETON_HURT,
        ENTITY_SKELETON_SHOOT,
        ENTITY_SKELETON_STEP,
        ENTITY_SKELETON_HORSE_AMBIENT,
        ENTITY_SKELETON_HORSE_AMBIENT_WATER,
        ENTITY_SKELETON_HORSE_DEATH,
        ENTITY_SKELETON_HORSE_GALLOP_WATER,
        ENTITY_SKELETON_HORSE_HURT,
        ENTITY_SKELETON_HORSE_JUMP_WATER,
        ENTITY_SKELETON_HORSE_STEP_WATER,
        ENTITY_SKELETON_HORSE_SWIM,
        ENTITY_SLIME_ATTACK,
        ENTITY_SLIME_DEATH,
        ENTITY_SLIME_DEATH_SMALL,
        ENTITY_SLIME_HURT,
        ENTITY_SLIME_HURT_SMALL,
        ENTITY_SLIME_JUMP,
        ENTITY_SLIME_JUMP_SMALL,
        ENTITY_SLIME_SQUISH,
        ENTITY_SLIME_SQUISH_SMALL,
        ENTITY_SMALL_SULFUR_CUBE_DEATH,
        ENTITY_SMALL_SULFUR_CUBE_EAT,
        ENTITY_SMALL_SULFUR_CUBE_HURT,
        ENTITY_SMALL_SULFUR_CUBE_JUMP,
        ENTITY_SMALL_SULFUR_CUBE_SQUISH,
        ENTITY_SNIFFER_DEATH,
        ENTITY_SNIFFER_DIGGING,
        ENTITY_SNIFFER_DIGGING_STOP,
        ENTITY_SNIFFER_DROP_SEED,
        ENTITY_SNIFFER_EAT,
        ENTITY_SNIFFER_HAPPY,
        ENTITY_SNIFFER_HURT,
        ENTITY_SNIFFER_IDLE,
        ENTITY_SNIFFER_SCENTING,
        ENTITY_SNIFFER_SEARCHING,
        ENTITY_SNIFFER_SNIFFING,
        ENTITY_SNIFFER_STEP,
        ENTITY_SNOW_GOLEM_AMBIENT,
        ENTITY_SNOW_GOLEM_DEATH,
        ENTITY_SNOW_GOLEM_HURT,
        ENTITY_SNOW_GOLEM_SHEAR,
        ENTITY_SNOW_GOLEM_SHOOT,
        ENTITY_SNOWBALL_THROW,
        ENTITY_SPIDER_AMBIENT,
        ENTITY_SPIDER_DEATH,
        ENTITY_SPIDER_HURT,
        ENTITY_SPIDER_STEP,
        ENTITY_SPLASH_POTION_BREAK,
        ENTITY_SPLASH_POTION_THROW,
        ENTITY_SQUID_AMBIENT,
        ENTITY_SQUID_DEATH,
        ENTITY_SQUID_HURT,
        ENTITY_SQUID_SQUIRT,
        ENTITY_STRAY_AMBIENT,
        ENTITY_STRAY_DEATH,
        ENTITY_STRAY_HURT,
        ENTITY_STRAY_STEP,
        ENTITY_STRIDER_AMBIENT,
        ENTITY_STRIDER_DEATH,
        ENTITY_STRIDER_EAT,
        ENTITY_STRIDER_HAPPY,
        ENTITY_STRIDER_HURT,
        ENTITY_STRIDER_RETREAT,
        ENTITY_STRIDER_SADDLE,
        ENTITY_STRIDER_STEP,
        ENTITY_STRIDER_STEP_LAVA,
        ENTITY_SULFUR_CUBE_ABSORB,
        ENTITY_SULFUR_CUBE_BOUNCE,
        ENTITY_SULFUR_CUBE_BOUNCY_HIT,
        ENTITY_SULFUR_CUBE_BOUNCY_PUSH,
        ENTITY_SULFUR_CUBE_DEATH,
        ENTITY_SULFUR_CUBE_EJECT,
        ENTITY_SULFUR_CUBE_EXPLOSIVE_HIT,
        ENTITY_SULFUR_CUBE_EXPLOSIVE_PUSH,
        ENTITY_SULFUR_CUBE_FAST_FLAT_HIT,
        ENTITY_SULFUR_CUBE_FAST_FLAT_PUSH,
        ENTITY_SULFUR_CUBE_FAST_SLIDING_HIT,
        ENTITY_SULFUR_CUBE_FAST_SLIDING_PUSH,
        ENTITY_SULFUR_CUBE_HIGH_RESISTANCE_HIT,
        ENTITY_SULFUR_CUBE_HIGH_RESISTANCE_PUSH,
        ENTITY_SULFUR_CUBE_HOT_HIT,
        ENTITY_SULFUR_CUBE_HOT_PUSH,
        ENTITY_SULFUR_CUBE_HURT,
        ENTITY_SULFUR_CUBE_JUMP,
        ENTITY_SULFUR_CUBE_LIGHT_HIT,
        ENTITY_SULFUR_CUBE_LIGHT_PUSH,
        ENTITY_SULFUR_CUBE_REGULAR_HIT,
        ENTITY_SULFUR_CUBE_REGULAR_PUSH,
        ENTITY_SULFUR_CUBE_SLOW_BOUNCY_HIT,
        ENTITY_SULFUR_CUBE_SLOW_BOUNCY_PUSH,
        ENTITY_SULFUR_CUBE_SLOW_FLAT_HIT,
        ENTITY_SULFUR_CUBE_SLOW_FLAT_PUSH,
        ENTITY_SULFUR_CUBE_SLOW_SLIDING_HIT,
        ENTITY_SULFUR_CUBE_SLOW_SLIDING_PUSH,
        ENTITY_SULFUR_CUBE_SQUISH,
        ENTITY_SULFUR_CUBE_STICKY_HIT,
        ENTITY_SULFUR_CUBE_STICKY_PUSH,
        ENTITY_TADPOLE_DEATH,
        ENTITY_TADPOLE_FLOP,
        ENTITY_TADPOLE_GROW_UP,
        ENTITY_TADPOLE_HURT,
        ENTITY_TNT_PRIMED,
        ENTITY_TROPICAL_FISH_AMBIENT,
        ENTITY_TROPICAL_FISH_DEATH,
        ENTITY_TROPICAL_FISH_FLOP,
        ENTITY_TROPICAL_FISH_HURT,
        ENTITY_TURTLE_AMBIENT_LAND,
        ENTITY_TURTLE_DEATH,
        ENTITY_TURTLE_DEATH_BABY,
        ENTITY_TURTLE_EGG_BREAK,
        ENTITY_TURTLE_EGG_CRACK,
        ENTITY_TURTLE_EGG_HATCH,
        ENTITY_TURTLE_HURT,
        ENTITY_TURTLE_HURT_BABY,
        ENTITY_TURTLE_LAY_EGG,
        ENTITY_TURTLE_SHAMBLE,
        ENTITY_TURTLE_SHAMBLE_BABY,
        ENTITY_TURTLE_SWIM,
        ENTITY_VEX_AMBIENT,
        ENTITY_VEX_CHARGE,
        ENTITY_VEX_DEATH,
        ENTITY_VEX_HURT,
        ENTITY_VILLAGER_AMBIENT,
        ENTITY_VILLAGER_CELEBRATE,
        ENTITY_VILLAGER_DEATH,
        ENTITY_VILLAGER_HURT,
        ENTITY_VILLAGER_NO,
        ENTITY_VILLAGER_TRADE,
        ENTITY_VILLAGER_WORK_ARMORER,
        ENTITY_VILLAGER_WORK_BUTCHER,
        ENTITY_VILLAGER_WORK_CARTOGRAPHER,
        ENTITY_VILLAGER_WORK_CLERIC,
        ENTITY_VILLAGER_WORK_FARMER,
        ENTITY_VILLAGER_WORK_FISHERMAN,
        ENTITY_VILLAGER_WORK_FLETCHER,
        ENTITY_VILLAGER_WORK_LEATHERWORKER,
        ENTITY_VILLAGER_WORK_LIBRARIAN,
        ENTITY_VILLAGER_WORK_MASON,
        ENTITY_VILLAGER_WORK_SHEPHERD,
        ENTITY_VILLAGER_WORK_TOOLSMITH,
        ENTITY_VILLAGER_WORK_WEAPONSMITH,
        ENTITY_VILLAGER_YES,
        ENTITY_VINDICATOR_AMBIENT,
        ENTITY_VINDICATOR_CELEBRATE,
        ENTITY_VINDICATOR_DEATH,
        ENTITY_VINDICATOR_HURT,
        ENTITY_WANDERING_TRADER_AMBIENT,
        ENTITY_WANDERING_TRADER_DEATH,
        ENTITY_WANDERING_TRADER_DISAPPEARED,
        ENTITY_WANDERING_TRADER_DRINK_MILK,
        ENTITY_WANDERING_TRADER_DRINK_POTION,
        ENTITY_WANDERING_TRADER_HURT,
        ENTITY_WANDERING_TRADER_NO,
        ENTITY_WANDERING_TRADER_REAPPEARED,
        ENTITY_WANDERING_TRADER_TRADE,
        ENTITY_WANDERING_TRADER_YES,
        ENTITY_WARDEN_AGITATED,
        ENTITY_WARDEN_AMBIENT,
        ENTITY_WARDEN_ANGRY,
        ENTITY_WARDEN_ATTACK_IMPACT,
        ENTITY_WARDEN_DEATH,
        ENTITY_WARDEN_DIG,
        ENTITY_WARDEN_EMERGE,
        ENTITY_WARDEN_HEARTBEAT,
        ENTITY_WARDEN_HURT,
        ENTITY_WARDEN_LISTENING,
        ENTITY_WARDEN_LISTENING_ANGRY,
        ENTITY_WARDEN_NEARBY_CLOSE,
        ENTITY_WARDEN_NEARBY_CLOSER,
        ENTITY_WARDEN_NEARBY_CLOSEST,
        ENTITY_WARDEN_ROAR,
        ENTITY_WARDEN_SNIFF,
        ENTITY_WARDEN_SONIC_BOOM,
        ENTITY_WARDEN_SONIC_CHARGE,
        ENTITY_WARDEN_STEP,
        ENTITY_WARDEN_TENDRIL_CLICKS,
        ENTITY_WIND_CHARGE_THROW,
        ENTITY_WIND_CHARGE_WIND_BURST,
        ENTITY_WITCH_AMBIENT,
        ENTITY_WITCH_CELEBRATE,
        ENTITY_WITCH_DEATH,
        ENTITY_WITCH_DRINK,
        ENTITY_WITCH_HURT,
        ENTITY_WITCH_THROW,
        ENTITY_WITHER_AMBIENT,
        ENTITY_WITHER_BREAK_BLOCK,
        ENTITY_WITHER_DEATH,
        ENTITY_WITHER_HURT,
        ENTITY_WITHER_SHOOT,
        ENTITY_WITHER_SPAWN,
        ENTITY_WITHER_SKELETON_AMBIENT,
        ENTITY_WITHER_SKELETON_DEATH,
        ENTITY_WITHER_SKELETON_HURT,
        ENTITY_WITHER_SKELETON_STEP,
        ENTITY_WOLF_AMBIENT,
        ENTITY_WOLF_DEATH,
        ENTITY_WOLF_GROWL,
        ENTITY_WOLF_HURT,
        ENTITY_WOLF_PANT,
        ENTITY_WOLF_SHAKE,
        ENTITY_WOLF_STEP,
        ENTITY_WOLF_WHINE,
        ENTITY_WOLF_ANGRY_AMBIENT,
        ENTITY_WOLF_ANGRY_DEATH,
        ENTITY_WOLF_ANGRY_GROWL,
        ENTITY_WOLF_ANGRY_HURT,
        ENTITY_WOLF_ANGRY_PANT,
        ENTITY_WOLF_ANGRY_WHINE,
        ENTITY_WOLF_BIG_AMBIENT,
        ENTITY_WOLF_BIG_DEATH,
        ENTITY_WOLF_BIG_GROWL,
        ENTITY_WOLF_BIG_HURT,
        ENTITY_WOLF_BIG_PANT,
        ENTITY_WOLF_BIG_WHINE,
        ENTITY_WOLF_CUTE_AMBIENT,
        ENTITY_WOLF_CUTE_DEATH,
        ENTITY_WOLF_CUTE_GROWL,
        ENTITY_WOLF_CUTE_HURT,
        ENTITY_WOLF_CUTE_PANT,
        ENTITY_WOLF_CUTE_WHINE,
        ENTITY_WOLF_GRUMPY_AMBIENT,
        ENTITY_WOLF_GRUMPY_DEATH,
        ENTITY_WOLF_GRUMPY_GROWL,
        ENTITY_WOLF_GRUMPY_HURT,
        ENTITY_WOLF_GRUMPY_PANT,
        ENTITY_WOLF_GRUMPY_WHINE,
        ENTITY_WOLF_PUGLIN_AMBIENT,
        ENTITY_WOLF_PUGLIN_DEATH,
        ENTITY_WOLF_PUGLIN_GROWL,
        ENTITY_WOLF_PUGLIN_HURT,
        ENTITY_WOLF_PUGLIN_PANT,
        ENTITY_WOLF_PUGLIN_WHINE,
        ENTITY_WOLF_SAD_AMBIENT,
        ENTITY_WOLF_SAD_DEATH,
        ENTITY_WOLF_SAD_GROWL,
        ENTITY_WOLF_SAD_HURT,
        ENTITY_WOLF_SAD_PANT,
        ENTITY_WOLF_SAD_WHINE,
        ENTITY_ZOGLIN_AMBIENT,
        ENTITY_ZOGLIN_ANGRY,
        ENTITY_ZOGLIN_ATTACK,
        ENTITY_ZOGLIN_DEATH,
        ENTITY_ZOGLIN_HURT,
        ENTITY_ZOGLIN_STEP,
        ENTITY_ZOMBIE_AMBIENT,
        ENTITY_ZOMBIE_ATTACK_IRON_DOOR,
        ENTITY_ZOMBIE_ATTACK_WOODEN_DOOR,
        ENTITY_ZOMBIE_BREAK_WOODEN_DOOR,
        ENTITY_ZOMBIE_CONVERTED_TO_DROWNED,
        ENTITY_ZOMBIE_CONVERTED_TO_FROSTBITE,
        ENTITY_ZOMBIE_DEATH,
        ENTITY_ZOMBIE_DESTROY_EGG,
        ENTITY_ZOMBIE_HURT,
        ENTITY_ZOMBIE_INFECT,
        ENTITY_ZOMBIE_STEP,
        ENTITY_ZOMBIE_HORSE_AMBIENT,
        ENTITY_ZOMBIE_HORSE_ANGRY,
        ENTITY_ZOMBIE_HORSE_DEATH,
        ENTITY_ZOMBIE_HORSE_EAT,
        ENTITY_ZOMBIE_HORSE_HURT,
        ENTITY_ZOMBIE_NAUTILUS_AMBIENT,
        ENTITY_ZOMBIE_NAUTILUS_AMBIENT_LAND,
        ENTITY_ZOMBIE_NAUTILUS_DASH,
        ENTITY_ZOMBIE_NAUTILUS_DASH_LAND,
        ENTITY_ZOMBIE_NAUTILUS_DASH_READY,
        ENTITY_ZOMBIE_NAUTILUS_DASH_READY_LAND,
        ENTITY_ZOMBIE_NAUTILUS_DEATH,
        ENTITY_ZOMBIE_NAUTILUS_DEATH_LAND,
        ENTITY_ZOMBIE_NAUTILUS_EAT,
        ENTITY_ZOMBIE_NAUTILUS_HURT,
        ENTITY_ZOMBIE_NAUTILUS_HURT_LAND,
        ENTITY_ZOMBIE_NAUTILUS_RIDING,
        ENTITY_ZOMBIE_NAUTILUS_SWIM,
        ENTITY_ZOMBIE_VILLAGER_AMBIENT,
        ENTITY_ZOMBIE_VILLAGER_CONVERTED,
        ENTITY_ZOMBIE_VILLAGER_CURE,
        ENTITY_ZOMBIE_VILLAGER_DEATH,
        ENTITY_ZOMBIE_VILLAGER_HURT,
        ENTITY_ZOMBIE_VILLAGER_STEP,
        ENTITY_ZOMBIFIED_PIGLIN_AMBIENT,
        ENTITY_ZOMBIFIED_PIGLIN_ANGRY,
        ENTITY_ZOMBIFIED_PIGLIN_DEATH,
        ENTITY_ZOMBIFIED_PIGLIN_HURT,
        EVENT_MOB_EFFECT_BAD_OMEN,
        EVENT_MOB_EFFECT_FREEZING,
        EVENT_MOB_EFFECT_RAID_OMEN,
        EVENT_MOB_EFFECT_TRIAL_OMEN,
        EVENT_RAID_HORN,
        ITEM_ARMOR_EQUIP_CHAIN,
        ITEM_ARMOR_EQUIP_COPPER,
        ITEM_ARMOR_EQUIP_DIAMOND,
        ITEM_ARMOR_EQUIP_ELYTRA,
        ITEM_ARMOR_EQUIP_GENERIC,
        ITEM_ARMOR_EQUIP_GOLD,
        ITEM_ARMOR_EQUIP_IRON,
        ITEM_ARMOR_EQUIP_LEATHER,
        ITEM_ARMOR_EQUIP_NAUTILUS,
        ITEM_ARMOR_EQUIP_NETHERITE,
        ITEM_ARMOR_EQUIP_TURTLE,
        ITEM_ARMOR_EQUIP_WOLF,
        ITEM_ARMOR_UNEQUIP_NAUTILUS,
        ITEM_ARMOR_UNEQUIP_WOLF,
        ITEM_AXE_SCRAPE,
        ITEM_AXE_STRIP,
        ITEM_AXE_WAX_OFF,
        ITEM_BONE_MEAL_USE,
        ITEM_BOOK_PAGE_TURN,
        ITEM_BOOK_PUT,
        ITEM_BOTTLE_EMPTY,
        ITEM_BOTTLE_FILL,
        ITEM_BOTTLE_FILL_DRAGONBREATH,
        ITEM_BRUSH_BRUSHING_GENERIC,
        ITEM_BRUSH_BRUSHING_GRAVEL,
        ITEM_BRUSH_BRUSHING_GRAVEL_COMPLETE,
        ITEM_BRUSH_BRUSHING_SAND,
        ITEM_BRUSH_BRUSHING_SAND_COMPLETE,
        ITEM_BUCKET_EMPTY,
        ITEM_BUCKET_EMPTY_AXOLOTL,
        ITEM_BUCKET_EMPTY_FISH,
        ITEM_BUCKET_EMPTY_LAVA,
        ITEM_BUCKET_EMPTY_POWDER_SNOW,
        ITEM_BUCKET_EMPTY_SULFUR_CUBE,
        ITEM_BUCKET_EMPTY_TADPOLE,
        ITEM_BUCKET_FILL,
        ITEM_BUCKET_FILL_AXOLOTL,
        ITEM_BUCKET_FILL_FISH,
        ITEM_BUCKET_FILL_LAVA,
        ITEM_BUCKET_FILL_POWDER_SNOW,
        ITEM_BUCKET_FILL_SULFUR_CUBE,
        ITEM_BUCKET_FILL_TADPOLE,
        ITEM_BUNDLE_DROP_CONTENTS,
        ITEM_BUNDLE_INSERT,
        ITEM_BUNDLE_INSERT_FAIL,
        ITEM_BUNDLE_REMOVE_ONE,
        ITEM_CHORUS_FRUIT_TELEPORT,
        ITEM_CROP_PLANT,
        ITEM_CROSSBOW_HIT,
        ITEM_CROSSBOW_LOADING_END,
        ITEM_CROSSBOW_LOADING_MIDDLE,
        ITEM_CROSSBOW_LOADING_START,
        ITEM_CROSSBOW_QUICK_CHARGE_1,
        ITEM_CROSSBOW_QUICK_CHARGE_2,
        ITEM_CROSSBOW_QUICK_CHARGE_3,
        ITEM_CROSSBOW_SHOOT,
        ITEM_DYE_USE,
        ITEM_ELYTRA_FLYING,
        ITEM_FIRECHARGE_USE,
        ITEM_FLINTANDSTEEL_USE,
        ITEM_GLOW_INK_SAC_USE,
        ITEM_GOAT_HORN_SOUND_0,
        ITEM_GOAT_HORN_SOUND_1,
        ITEM_GOAT_HORN_SOUND_2,
        ITEM_GOAT_HORN_SOUND_3,
        ITEM_GOAT_HORN_SOUND_4,
        ITEM_GOAT_HORN_SOUND_5,
        ITEM_GOAT_HORN_SOUND_6,
        ITEM_GOAT_HORN_SOUND_7,
        ITEM_GOLDEN_DANDELION_UNUSE,
        ITEM_GOLDEN_DANDELION_USE,
        ITEM_HOE_TILL,
        ITEM_HONEY_BOTTLE_DRINK,
        ITEM_HONEYCOMB_WAX_ON,
        ITEM_HORSE_ARMOR_UNEQUIP,
        ITEM_INK_SAC_USE,
        ITEM_LEAD_BREAK,
        ITEM_LEAD_TIED,
        ITEM_LEAD_UNTIED,
        ITEM_LLAMA_CARPET_UNEQUIP,
        ITEM_LODESTONE_COMPASS_LOCK,
        ITEM_MACE_SMASH_AIR,
        ITEM_MACE_SMASH_GROUND,
        ITEM_MACE_SMASH_GROUND_HEAVY,
        ITEM_NAUTILUS_SADDLE_EQUIP,
        ITEM_NAUTILUS_SADDLE_UNDERWATER_EQUIP,
        ITEM_NETHER_WART_PLANT,
        ITEM_OMINOUS_BOTTLE_DISPOSE,
        ITEM_SADDLE_UNEQUIP,
        ITEM_SHEARS_SNIP,
        ITEM_SHIELD_BLOCK,
        ITEM_SHIELD_BREAK,
        ITEM_SHOVEL_FLATTEN,
        ITEM_SPEAR_ATTACK,
        ITEM_SPEAR_HIT,
        ITEM_SPEAR_LUNGE_1,
        ITEM_SPEAR_LUNGE_2,
        ITEM_SPEAR_LUNGE_3,
        ITEM_SPEAR_USE,
        ITEM_SPEAR_WOOD_ATTACK,
        ITEM_SPEAR_WOOD_HIT,
        ITEM_SPEAR_WOOD_USE,
        ITEM_SPYGLASS_STOP_USING,
        ITEM_SPYGLASS_USE,
        ITEM_TOTEM_USE,
        ITEM_TRIDENT_HIT,
        ITEM_TRIDENT_HIT_GROUND,
        ITEM_TRIDENT_RETURN,
        ITEM_TRIDENT_RIPTIDE_1,
        ITEM_TRIDENT_RIPTIDE_2,
        ITEM_TRIDENT_RIPTIDE_3,
        ITEM_TRIDENT_THROW,
        ITEM_TRIDENT_THUNDER,
        ITEM_WOLF_ARMOR_BREAK,
        ITEM_WOLF_ARMOR_CRACK,
        ITEM_WOLF_ARMOR_DAMAGE,
        ITEM_WOLF_ARMOR_REPAIR,
        MUSIC_CREATIVE,
        MUSIC_CREDITS,
        MUSIC_DRAGON,
        MUSIC_END,
        MUSIC_GAME,
        MUSIC_MENU,
        MUSIC_NETHER_BASALT_DELTAS,
        MUSIC_NETHER_CRIMSON_FOREST,
        MUSIC_NETHER_NETHER_WASTES,
        MUSIC_NETHER_SOUL_SAND_VALLEY,
        MUSIC_NETHER_WARPED_FOREST,
        MUSIC_OVERWORLD_BADLANDS,
        MUSIC_OVERWORLD_BAMBOO_JUNGLE,
        MUSIC_OVERWORLD_CHERRY_GROVE,
        MUSIC_OVERWORLD_DEEP_DARK,
        MUSIC_OVERWORLD_DESERT,
        MUSIC_OVERWORLD_DRIPSTONE_CAVES,
        MUSIC_OVERWORLD_FLOWER_FOREST,
        MUSIC_OVERWORLD_FOREST,
        MUSIC_OVERWORLD_FROZEN_PEAKS,
        MUSIC_OVERWORLD_GROVE,
        MUSIC_OVERWORLD_JAGGED_PEAKS,
        MUSIC_OVERWORLD_JUNGLE,
        MUSIC_OVERWORLD_LUSH_CAVES,
        MUSIC_OVERWORLD_MEADOW,
        MUSIC_OVERWORLD_OLD_GROWTH_TAIGA,
        MUSIC_OVERWORLD_SNOWY_SLOPES,
        MUSIC_OVERWORLD_SPARSE_JUNGLE,
        MUSIC_OVERWORLD_STONY_PEAKS,
        MUSIC_OVERWORLD_SULFUR_CAVES,
        MUSIC_OVERWORLD_SWAMP,
        MUSIC_UNDER_WATER,
        MUSIC_DISC_11,
        MUSIC_DISC_13,
        MUSIC_DISC_5,
        MUSIC_DISC_BLOCKS,
        MUSIC_DISC_BOUNCE,
        MUSIC_DISC_CAT,
        MUSIC_DISC_CHIRP,
        MUSIC_DISC_CREATOR,
        MUSIC_DISC_CREATOR_MUSIC_BOX,
        MUSIC_DISC_FAR,
        MUSIC_DISC_FLURRY,
        MUSIC_DISC_LAVA_CHICKEN,
        MUSIC_DISC_MALL,
        MUSIC_DISC_MELLOHI,
        MUSIC_DISC_OTHERSIDE,
        MUSIC_DISC_PIGSTEP,
        MUSIC_DISC_PRECIPICE,
        MUSIC_DISC_RELIC,
        MUSIC_DISC_STAL,
        MUSIC_DISC_STRAD,
        MUSIC_DISC_TEARS,
        MUSIC_DISC_WAIT,
        MUSIC_DISC_WARD,
        PARTICLE_SOUL_ESCAPE,
        UI_BUTTON_CLICK,
        UI_CARTOGRAPHY_TABLE_TAKE_RESULT,
        UI_HUD_BUBBLE_POP,
        UI_LOOM_SELECT_PATTERN,
        UI_LOOM_TAKE_RESULT,
        UI_STONECUTTER_SELECT_RECIPE,
        UI_STONECUTTER_TAKE_RESULT,
        UI_TOAST_CHALLENGE_COMPLETE,
        UI_TOAST_IN,
        UI_TOAST_OUT,
        WEATHER_END_FLASH,
        WEATHER_RAIN,
        WEATHER_RAIN_ABOVE
    );

    private SoundEventKeys() {
        throw new UnsupportedOperationException("SoundEventKeys cannot be instantiated.");
    }

    private static TypedKey<SoundEventDefinition> create(@KeyPattern final String value) {
        return TypedKey.withRegistry(RegistryKey.SOUND_EVENT, value);
    }

    /**
     * Returns a stream containing all keys declared by this class.
     *
     * @return a stream of registry keys
     */
    public static Stream<TypedKey<SoundEventDefinition>> values() {
        return VALUES.stream();
    }
}
