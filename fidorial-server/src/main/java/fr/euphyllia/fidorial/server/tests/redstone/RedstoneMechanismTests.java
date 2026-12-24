package fr.euphyllia.fidorial.server.tests.redstone;

import fr.euphyllia.fidorial.server.entity.block.PrimedTntEntity;
import fr.euphyllia.fidorial.server.entity.projectile.ArrowEntity;
import fr.euphyllia.fidorial.server.world.block.redstone.LightningRodBlock;
import fr.fidorial.entity.ItemEntity;
import fr.fidorial.item.ItemStack;
import fr.fidorial.registry.keys.GameRuleKeys;
import fr.fidorial.registry.keys.ItemKeys;
import fr.fidorial.testing.ScenarioTestHelper;
import fr.fidorial.testing.annotation.ScenarioTest;
import fr.fidorial.world.BlockFace;
import fr.fidorial.world.weather.Weather;

import java.util.Map;

import static fr.euphyllia.fidorial.server.tests.BlockTestSupport.server;

/// What a signal works, against what the wiki tells of it: lamps, bulbs, doors, note blocks, bells, TNT,
/// dispensers, and what tells the time of the day.
///
/// Source: [Redstone components](https://minecraft.wiki/w/Redstone_components) and the page of each block.
@SuppressWarnings("unused")
public final class RedstoneMechanismTests {

    /// Which instrument the client gives a note block put by hand on a block: the exceptions, and a few blocks of each
    /// family.
    private static final Map<String, String> INSTRUMENTS = Map.ofEntries(
            Map.entry("harp", "activator_rail amethyst_block amethyst_cluster ancient_debris anvil bamboo bell big_dripleaf "
                    + "big_dripleaf_stem blue_ice brewing_stand budding_amethyst cactus carved_pumpkin cauldron "
                    + "chipped_anvil chiseled_soulshale chorus_flower chorus_plant cocoa copper_bars copper_bulb "
                    + "copper_chain copper_chest copper_door copper_golem_statue copper_grate copper_lantern "
                    + "copper_trapdoor crafter damaged_anvil detector_rail diamond_block dirt dried_kelp_block glow_lichen "
                    + "grass_block grindstone heavy_weighted_pressure_plate honey_block hopper ice "
                    + "infested_chiseled_stone_bricks infested_cobblestone infested_cracked_stone_bricks infested_deepslate "
                    + "infested_mossy_stone_bricks infested_stone infested_stone_bricks iron_bars iron_chain iron_door "
                    + "iron_trapdoor jack_o_lantern ladder lantern lapis_block large_amethyst_bud lava_cauldron "
                    + "light_weighted_pressure_plate lightning_rod lodestone medium_amethyst_bud melon moss_block "
                    + "nether_wart_block netherite_block oak_button oak_leaves oak_sapling ochre_froglight packed_mud "
                    + "piston piston_head polished_blackstone_button powder_snow_cauldron powered_rail rail red_shulker_box "
                    + "redstone_block redstone_lamp sculk short_grass shroomlight shulker_box slime_block "
                    + "small_amethyst_bud snow_block soul_fire soul_lantern soul_soil sponge sticky_piston stone_button "
                    + "target tnt torch vine water water_cauldron"),
            Map.entry("basedrum", "andesite basalt bedrock blackstone blast_furnace bricks calcite calcite_pillar chiseled_deepslate "
                    + "cinnabar cinnabar_bricks coal_block coal_ore cobbled_deepslate cobblestone copper_ore creaking_heart "
                    + "crying_obsidian dark_prismarine dead_fire_coral dead_fire_coral_block dead_fire_coral_fan "
                    + "dead_fire_coral_wall_fan deepslate deepslate_iron_ore diamond_ore diorite dispenser dripstone_block "
                    + "dropper emerald_ore enchanting_table end_portal_frame end_stone end_stone_bricks ender_chest "
                    + "fire_coral_block furnace gilded_blackstone gold_ore granite iron_ore lapis_ore magma_block "
                    + "mud_bricks nether_brick_fence nether_bricks nether_gold_ore nether_quartz_ore netherrack observer "
                    + "obsidian pointed_dripstone polished_blackstone_pressure_plate potent_sulfur prismarine "
                    + "prismarine_bricks purpur_block purpur_pillar quartz_block quartz_bricks quartz_pillar "
                    + "raw_copper_block raw_gold_block raw_iron_block red_concrete red_glazed_terracotta red_nether_bricks "
                    + "red_sandstone red_terracotta redstone_ore reinforced_deepslate resin_block resin_bricks "
                    + "respawn_anchor sandstone smoker smooth_stone spawner stone stone_bricks stone_pressure_plate "
                    + "stonecutter sulfur sulfur_bricks sulfur_spike terracotta trial_spawner tuff tuff_bricks tuff_slab "
                    + "tuff_stairs tuff_wall vault warped_nylium"),
            Map.entry("snare", "gravel heavy_core red_concrete_powder red_sand sand suspicious_gravel suspicious_sand"),
            Map.entry("hat", "beacon conduit glass glass_pane red_stained_glass red_stained_glass_pane sea_lantern tinted_glass"),
            Map.entry("bass", "bamboo_block bamboo_mosaic bamboo_mosaic_slab bamboo_mosaic_stairs barrel bee_nest beehive bookshelf "
                    + "brown_mushroom_block campfire cartography_table chest chiseled_bookshelf composter crafting_table "
                    + "daylight_detector fletching_table jukebox lectern loom mangrove_roots mushroom_stem note_block "
                    + "oak_door oak_fence oak_fence_gate oak_hanging_sign oak_log oak_planks oak_pressure_plate oak_shelf "
                    + "oak_sign oak_slab oak_stairs oak_trapdoor oak_wall_hanging_sign oak_wall_sign oak_wood red_banner "
                    + "red_mushroom_block red_wall_banner smithing_table soul_campfire stripped_bamboo_block "
                    + "stripped_oak_log stripped_oak_wood stripped_warped_hyphae stripped_warped_stem trapped_chest "
                    + "warped_hyphae warped_stem"),
            Map.entry("flute", "clay"),
            Map.entry("bell", "gold_block"),
            Map.entry("guitar", "red_wool red_wool_slab red_wool_stairs"),
            Map.entry("chime", "brittle_ice chiseled_packed_ice ice_crystal icicle packed_ice packed_ice_brick_slab "
                    + "packed_ice_brick_stairs packed_ice_brick_wall packed_ice_bricks"),
            Map.entry("xylophone", "bone_block"),
            Map.entry("iron_xylophone", "iron_block"),
            Map.entry("cow_bell", "soul_sand"),
            Map.entry("didgeridoo", "pumpkin"),
            Map.entry("bit", "emerald_block"),
            Map.entry("banjo", "hay_block"),
            Map.entry("pling", "glowstone"),
            Map.entry("trumpet", "chiseled_copper copper_block cut_copper cut_copper_slab cut_copper_stairs"),
            Map.entry("trumpet_exposed", "exposed_chiseled_copper exposed_copper exposed_cut_copper exposed_cut_copper_slab "
                    + "exposed_cut_copper_stairs"),
            Map.entry("trumpet_weathered", "weathered_chiseled_copper weathered_copper weathered_cut_copper weathered_cut_copper_slab "
                    + "weathered_cut_copper_stairs"),
            Map.entry("trumpet_oxidized", "oxidized_chiseled_copper oxidized_copper oxidized_cut_copper oxidized_cut_copper_slab "
                    + "oxidized_cut_copper_stairs"));

    private RedstoneMechanismTests() {
    }

    /// A lamp lights up at once, and goes out four game ticks after it lost its power, unless it came back.
    @ScenarioTest(timeoutTicks = 60)
    public static void aLampGoesOutLater(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        circuit.at(0, () -> circuit.set(0, 0, 0, "redstone_lamp").set(1, 0, 0, "redstone_block").expect(0, 0, 0, "redstone_lamp[lit=true]"))
                .at(5, () -> circuit.set(1, 0, 0, "air"))
                .during(5, 8, tick -> circuit.expect(0, 0, 0, "redstone_lamp[lit=true]"))
                .at(9, () -> circuit.expect(0, 0, 0, "redstone_lamp[lit=false]").set(1, 0, 0, "redstone_block"))
                .at(12, () -> circuit.set(1, 0, 0, "air"))
                .at(14, () -> circuit.set(1, 0, 0, "redstone_block"))
                .during(14, 24, tick -> circuit.expect(0, 0, 0, "redstone_lamp[lit=true]")).run();
    }

    /// A copper bulb switches each time it gets a signal, and a comparator reads whether it is lit.
    @ScenarioTest(timeoutTicks = 60)
    public static void aCopperBulbRemembers(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        circuit.at(0, () -> {
            circuit.set(0, 0, 0, "waxed_exposed_copper_bulb").set(0, 0, 1, "comparator[facing=north]").dust(0, 0, 2);
            circuit.set(1, 0, 0, "redstone_block").expect(0, 0, 0, "waxed_exposed_copper_bulb[lit=true,powered=true]");
        }).at(2, () -> circuit.expectPower(0, 0, 2, 15).set(1, 0, 0, "air")).at(4, () -> {
            circuit.expect(0, 0, 0, "waxed_exposed_copper_bulb[lit=true,powered=false]").expectPower(0, 0, 2, 15);
            circuit.set(1, 0, 0, "redstone_block").expect(0, 0, 0, "waxed_exposed_copper_bulb[lit=false,powered=true]");
        }).at(6, () -> circuit.expectPower(0, 0, 2, 0)).run();
    }

    /// A signal reaching either half of a door opens both; a hand opens a wooden door or a copper one, not an iron one.
    @ScenarioTest(timeoutTicks = 60)
    public static void doorsOpen(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        circuit.at(0, () -> {
            final String[] doors = {"iron_door", "oak_door", "copper_door"};
            for (int index = 0; index < doors.length; index++) {
                final int x = 3 * index;
                final String door = doors[index];
                circuit.place(x, 0, 0, door, BlockFace.UP, 0f, 0f);
                circuit.expect(x, 0, 0, door + "[half=lower,open=false,facing=south]").expect(x, 1, 0, door + "[half=upper,open=false]");
                circuit.set(x, 1, 1, "redstone_block");
                circuit.expect(x, 0, 0, door + "[open=true,powered=true]").expect(x, 1, 0, door + "[open=true,powered=true]");
                circuit.set(x, 1, 1, "air");
                circuit.expect(x, 0, 0, door + "[open=false,powered=false]").expect(x, 1, 0, door + "[open=false,powered=false]");
                final boolean byHand = !door.equals("iron_door");
                circuit.check(circuit.use(x, 1, 0) == byHand, door + " used by hand: not " + byHand);
                circuit.expect(x, 0, 0, door + "[open=" + byHand + "]").expect(x, 1, 0, door + "[open=" + byHand + "]");
            }
        }).run();
    }

    /// A door goes whole, with either half or the block under it, and gives one item.
    @ScenarioTest(timeoutTicks = 60)
    public static void aDoorBreaksWhole(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        circuit.at(0, () -> {
            circuit.set(0, 0, 0, "stone").place(0, 1, 0, "oak_door", BlockFace.UP, 0f, 0f);
            circuit.set(0, 0, 0, "air").expect(0, 1, 0, "air").expect(0, 2, 0, "air");
            circuit.check(circuit.dropped(ItemKeys.OAK_DOOR) == 1, "The door dropped " + circuit.dropped(ItemKeys.OAK_DOOR) + " doors");
        }).run();
    }

    /// Trapdoors and fence gates follow the signal, and a hand but for the iron trapdoor.
    @ScenarioTest(timeoutTicks = 60)
    public static void trapdoorsAndGatesOpen(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        circuit.at(0, () -> {
            for (final String block : new String[]{"oak_trapdoor", "iron_trapdoor", "waxed_oxidized_copper_trapdoor", "oak_fence_gate"}) {
                circuit.set(0, 0, 0, block).set(1, 0, 0, "redstone_block").expect(0, 0, 0, block + "[open=true,powered=true]");
                circuit.set(1, 0, 0, "air").expect(0, 0, 0, block + "[open=false,powered=false]");
                final boolean byHand = !block.startsWith("iron");
                circuit.check(circuit.use(0, 0, 0) == byHand, block + " used by hand: not " + byHand);
                circuit.expect(0, 0, 0, block + "[open=" + byHand + "]");
                // opened by hand, it stays so when the signal comes, and shuts when it goes
                circuit.set(1, 0, 0, "redstone_block").expect(0, 0, 0, block + "[open=true]");
                circuit.set(1, 0, 0, "air").expect(0, 0, 0, block + "[open=false]");
            }
        }).run();
    }

    /// The block under a note block gives its instrument, a mob head above its voice; using it raises its note, back to the
    /// lowest after the highest.
    @ScenarioTest(timeoutTicks = 60)
    public static void aNoteBlockIsTuned(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        circuit.at(0, () -> {
            final String[] below = {"oak_planks", "sand", "glass", "gold_block", "packed_ice", "white_wool", "dirt"};
            final String[] instruments = {"bass", "snare", "hat", "bell", "chime", "guitar", "harp"};
            for (int index = 0; index < below.length; index++) {
                circuit.set(0, 0, 0, below[index]).set(0, 1, 0, "note_block");
                circuit.set(0, 0, 0, "air").set(0, 0, 0, below[index]);
                circuit.expect(0, 1, 0, "note_block[instrument=" + instruments[index] + "]");
            }
            circuit.set(0, 2, 0, "creeper_head").expect(0, 1, 0, "note_block[instrument=creeper]");
            circuit.set(0, 2, 0, "air").expect(0, 1, 0, "note_block[instrument=harp,note=0]");
            for (int note = 1; note <= 25; note++) {
                circuit.use(0, 1, 0);
                circuit.expect(0, 1, 0, "note_block[note=" + note % 25 + "]");
            }
            circuit.set(1, 1, 0, "redstone_block").expect(0, 1, 0, "note_block[powered=true]");
            circuit.set(1, 1, 0, "air").expect(0, 1, 0, "note_block[powered=false]");
        }).run();
    }

    /// The block under a note block gives the instrument the client expects, and each head but those hung on a wall its
    /// voice.
    @ScenarioTest(timeoutTicks = 60)
    public static void aNoteBlockPlaysWhatIsUnderIt(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        circuit.at(0, () -> {
            circuit.set(0, 1, 0, "note_block");
            INSTRUMENTS.forEach((instrument, blocks) -> {
                for (final String block : blocks.split(" ")) {
                    circuit.set(0, 0, 0, block).place(0, 1, 0, "note_block", BlockFace.UP, 0f, 90f);
                    circuit.expect(0, 1, 0, "note_block[instrument=" + instrument + "]");
                }
            });
            circuit.set(0, 0, 0, "stone");
            for (final String head : new String[]{"zombie_head", "skeleton_skull", "creeper_head", "dragon_head", "wither_skeleton_skull",
                    "piglin_head", "player_head", "zombie_wall_head"}) {
                circuit.set(0, 2, 0, head);
                final String voice = head.equals("player_head") ? "custom_head" : head.replace("_head", "").replace("_skull", "");
                circuit.expect(0, 1, 0, "note_block[instrument=" + (head.contains("_wall") ? "basedrum" : voice) + "]");
            }
        }).run();
    }

    /// A signal lights TNT, which falls and explodes eighty game ticks later, lighting the TNT it reaches.
    @ScenarioTest(timeoutTicks = 200)
    public static void tntExplodesAndChains(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        circuit.at(0, () -> {
                    circuit.fill(3, 0, 0, 3, 0, 0, "tnt");
                    circuit.set(0, 0, 0, "tnt").set(-1, 0, 0, "redstone_block").expect(0, 0, 0, "air");
                    circuit.check(circuit.entities(PrimedTntEntity.class).size() == 1, "The TNT is not lit");
                }).at(79, () -> circuit.check(circuit.entities(PrimedTntEntity.class).size() == 1, "The TNT exploded too soon").expect(3, 0, 0, "tnt"))
                .at(80, () -> {
                    circuit.expect(3, 0, 0, "air");
                    final int fuse = circuit.entities(PrimedTntEntity.class).getFirst().fuse();
                    circuit.check(fuse >= 10 && fuse <= 30, "The TNT caught in the explosion has a fuse of " + fuse);
                })
                .at(112, () -> circuit.check(circuit.entities(PrimedTntEntity.class).isEmpty(), "The second TNT did not explode")).run();
    }

    /// Nothing lights TNT while the game rule forbids it, and a burning arrow does otherwise.
    @ScenarioTest(timeoutTicks = 60)
    public static void whatLightsTnt(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        circuit.at(0, () -> {
            circuit.world().gameRules().set(GameRuleKeys.TNT_EXPLODES, "false");
            circuit.set(0, 0, 0, "tnt").set(-1, 0, 0, "redstone_block").expect(0, 0, 0, "tnt");
            circuit.world().gameRules().set(GameRuleKeys.TNT_EXPLODES, "true");
            circuit.set(4, 0, 0, "tnt").set(4, 0, 2, "tnt");
            final ArrowEntity burning = circuit.arrow(2.0, 0.5, 0.5, 1.0, 0.0, 0.0);
            burning.igniteForTicks(100);
            circuit.arrow(2.0, 0.5, 2.5, 1.0, 0.0, 0.0);
        }).at(5, () -> circuit.expect(4, 0, 0, "air").expect(4, 0, 2, "tnt")).run();
    }

    /// A dispenser throws its item out four game ticks after it got a signal, once per signal, also through the block above it.
    @ScenarioTest(timeoutTicks = 60)
    public static void aDispenserFiresOnASignal(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        circuit.at(0, () -> {
                    circuit.set(0, 0, 0, "dropper[facing=south]");
                    circuit.world().dispenserAt(circuit.pos(0, 0, 0)).orElseThrow().set(0, ItemStack.of(ItemKeys.STONE, 5));
                    // powers the space above the dropper, not the dropper itself: it takes an update to notice
                    circuit.set(0, 2, 0, "redstone_block").expect(0, 0, 0, "dropper[triggered=false]");
                    circuit.set(1, 0, 0, "stone").expect(0, 0, 0, "dropper[triggered=true]");
                }).at(3, () -> circuit.check(circuit.entities(ItemEntity.class).isEmpty(), "The dropper threw its item too soon"))
                .at(4, () -> circuit.check(circuit.entities(ItemEntity.class).size() == 1, "The dropper threw nothing"))
                .at(20, () -> {
                    circuit.check(circuit.entities(ItemEntity.class).size() == 1, "The dropper threw more than one item");
                    circuit.set(0, 2, 0, "air").set(1, 0, 0, "air").expect(0, 0, 0, "dropper[triggered=false]");
                }).run();
    }

    /// A signal locks a hopper.
    @ScenarioTest(timeoutTicks = 60)
    public static void aSignalLocksAHopper(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        circuit.at(0, () -> {
            circuit.set(0, 0, 0, "barrel").set(0, 1, 0, "hopper[facing=down]").set(1, 1, 0, "redstone_block");
            circuit.expect(0, 1, 0, "hopper[enabled=false]");
            circuit.world().hopperAt(circuit.pos(0, 1, 0)).orElseThrow().set(0, ItemStack.of(ItemKeys.STONE, 1));
        }).at(20, () -> {
            circuit.check(circuit.world().barrelAt(circuit.pos(0, 0, 0)).orElseThrow().isEmpty(), "The locked hopper pushed its item");
            circuit.set(1, 1, 0, "air").expect(0, 1, 0, "hopper[enabled=true]");
        }).at(30, () -> circuit.check(!circuit.world().barrelAt(circuit.pos(0, 0, 0)).orElseThrow().isEmpty(),
                "The hopper unlocked pushed nothing")).run();
    }

    /// A daylight detector follows the sun, the weather too, and the opposite of it once used.
    @ScenarioTest(timeoutTicks = 200)
    public static void aDaylightDetectorTellsTheTime(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        circuit.at(0, () -> {
            circuit.world().dayNightCycle().setDoDaylightCycle(false);
            circuit.world().dayNightCycle().setTime(6000);
            circuit.set(0, 0, 0, "daylight_detector").dust(1, 0, 0);
        }).at(22, () -> {
            circuit.expect(0, 0, 0, "daylight_detector[power=15]").expectPower(1, 0, 0, 15);
            circuit.world().dayNightCycle().setTime(12500);
        }).at(44, () -> {
            circuit.expect(0, 0, 0, "daylight_detector[power=4]").expectPower(1, 0, 0, 4);
            circuit.world().dayNightCycle().setTime(18000);
        }).at(66, () -> {
            circuit.expect(0, 0, 0, "daylight_detector[power=0]").expectPower(1, 0, 0, 0);
            circuit.check(circuit.use(0, 0, 0), "The daylight detector ignored the player");
            circuit.expect(0, 0, 0, "daylight_detector[inverted=true]");
            circuit.check(circuit.power(1, 0, 0) > 8, "Inverted, it gives " + circuit.power(1, 0, 0) + " at midnight");
            circuit.world().dayNightCycle().setTime(6000);
        }).at(88, () -> {
            circuit.expect(0, 0, 0, "daylight_detector[power=0]");
            circuit.use(0, 0, 0);
            circuit.expect(0, 0, 0, "daylight_detector[inverted=false,power=15]");
            circuit.world().weather().setWeather(Weather.THUNDER, 1000);
        }).at(110, () -> circuit.expect(0, 0, 0, "daylight_detector[power=10]")).run();
    }

    /// A lightning rod struck gives a full signal for eight game ticks, through the block it stands on too.
    @ScenarioTest(timeoutTicks = 60)
    public static void aLightningRodSignals(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        circuit.at(0, () -> {
                    circuit.set(0, 0, 0, "stone").set(0, 1, 0, "lightning_rod[facing=up]").dust(1, 0, 0);
                    final LightningRodBlock rod = (LightningRodBlock) server().registries().blocks().behaviour(Circuit.key("lightning_rod")).orElseThrow();
                    rod.strike(circuit.redstone(), circuit.pos(0, 1, 0), circuit.state(0, 1, 0));
                    circuit.expect(0, 1, 0, "lightning_rod[powered=true]").expectPower(1, 0, 0, 15);
                }).at(7, () -> circuit.expectPower(1, 0, 0, 15)).at(8, () -> circuit.expect(0, 1, 0, "lightning_rod[powered=false]").expectPower(1, 0, 0, 0))
                .run();
    }

    /// The bell notes the signal it rang on, and piglin and dragon heads move while they have one.
    @ScenarioTest(timeoutTicks = 60)
    public static void bellsAndHeadsFollowTheSignal(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        circuit.at(0, () -> {
            for (final String block : new String[]{"bell[attachment=floor]", "piglin_head", "dragon_head"}) {
                final String type = block.contains("[") ? block.substring(0, block.indexOf('[')) : block;
                circuit.set(0, 0, 0, block).set(1, 0, 0, "redstone_block").expect(0, 0, 0, type + "[powered=true]");
                circuit.set(1, 0, 0, "air").expect(0, 0, 0, type + "[powered=false]");
            }
        }).run();
    }
}
