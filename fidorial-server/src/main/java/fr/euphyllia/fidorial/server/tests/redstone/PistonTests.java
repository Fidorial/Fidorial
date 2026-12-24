package fr.euphyllia.fidorial.server.tests.redstone;

import fr.euphyllia.fidorial.server.entity.EntityTypes;
import fr.euphyllia.fidorial.server.entity.item.ServerItemEntity;
import fr.euphyllia.fidorial.server.entity.mob.AbstractMovingMob;
import fr.fidorial.registry.keys.ItemKeys;
import fr.fidorial.testing.ScenarioTestHelper;
import fr.fidorial.testing.annotation.ScenarioTest;
import fr.fidorial.world.BlockFace;
import net.kyori.adventure.nbt.CompoundBinaryTag;

import java.util.Objects;

import static fr.euphyllia.fidorial.server.tests.BlockTestSupport.Y;

/// Pistons against what the wiki tells of them: how long they take, what powers them, what they push,
/// pull and break, and what short pulses, slime and honey do.
///
/// Sources: [Piston](https://minecraft.wiki/w/Piston), [Slime Block](https://minecraft.wiki/w/Slime_Block),
/// [Honey Block](https://minecraft.wiki/w/Honey_Block).
@SuppressWarnings("unused")
public final class PistonTests {

    private PistonTests() {
    }

    /// A piston moves in two game ticks, out as in; a player's lever counts from the next game tick.
    @ScenarioTest(timeoutTicks = 60)
    public static void aPistonTakesTwoGameTicks(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        circuit.at(0, () -> {
            circuit.set(0, 0, 0, "piston[facing=east]").set(1, 0, 0, "stone").set(-1, 0, 0, "redstone_block");
            circuit.expect(0, 0, 0, "piston[extended=false]").expect(1, 0, 0, "stone");
        }).during(1, 2, tick -> circuit.expect(0, 0, 0, "piston[extended=true]").expect(1, 0, 0, "moving_piston")
                .expect(2, 0, 0, "moving_piston")).at(3, () -> {
            circuit.expect(1, 0, 0, "piston_head[facing=east,type=normal]").expect(2, 0, 0, "stone");
        }).at(10, () -> circuit.set(-1, 0, 0, "air")).during(11, 12, tick -> {
            circuit.expect(0, 0, 0, "moving_piston").expect(1, 0, 0, "air").expect(2, 0, 0, "stone");
        }).at(13, () -> circuit.expect(0, 0, 0, "piston[extended=false,facing=east]").expect(1, 0, 0, "air").expect(2, 0, 0, "stone")).run();
    }

    /// Powered by a repeater, a piston starts within the game tick the repeater turns on.
    @ScenarioTest(timeoutTicks = 60)
    public static void aPistonStartsAtOnceAfterARepeater(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        circuit.at(0, () -> circuit.set(0, 0, 0, "piston[facing=east]").set(-1, 0, 0, "repeater[facing=west]").set(-2, 0, 0, "redstone_block"))
                .at(1, () -> circuit.expect(0, 0, 0, "piston[extended=false]"))
                .during(2, 3, tick -> circuit.expect(-1, 0, 0, "repeater[powered=true]").expect(1, 0, 0, "moving_piston"))
                .at(4, () -> circuit.expect(1, 0, 0, "piston_head")).run();
    }

    /// What a piston moves powers the next one three game ticks after it started.
    @ScenarioTest(timeoutTicks = 60)
    public static void pistonsFollowEachOtherEveryThreeGameTicks(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        circuit.at(0, () -> {
                    // each pushes a block of redstone beside the next one
                    circuit.set(0, 0, 0, "piston[facing=east]").set(1, 0, 0, "redstone_block").set(2, 0, -1, "piston[facing=north]")
                            .set(0, 1, 0, "redstone_block");
                }).at(1, () -> circuit.expect(0, 0, 0, "piston[extended=true]").expect(2, 0, -1, "piston[extended=false]"))
                .at(3, () -> circuit.expect(2, 0, 0, "redstone_block").expect(2, 0, -1, "piston[extended=false]"))
                .at(4, () -> circuit.expect(2, 0, -1, "piston[extended=true]")).run();
    }

    /// A piston pushes twelve blocks and not thirteen.
    @ScenarioTest(timeoutTicks = 60)
    public static void aPistonPushesTwelveBlocks(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        circuit.at(0, () -> {
            circuit.set(-7, 0, 0, "piston[facing=east]").fill(-6, 0, 0, 5, 0, 0, "stone").set(-8, 0, 0, "redstone_block");
            circuit.set(-7, 0, 2, "piston[facing=east]").fill(-6, 0, 2, 6, 0, 2, "stone").set(-8, 0, 2, "redstone_block");
        }).at(4, () -> {
            circuit.expect(-7, 0, 0, "piston[extended=true]").expect(-6, 0, 0, "piston_head").expect(6, 0, 0, "stone");
            circuit.expect(-7, 0, 2, "piston[extended=false]").expect(-6, 0, 2, "stone").expect(7, 0, 2, "air");
            // one block less, and an update
            circuit.set(6, 0, 2, "air");
        }).at(8, () -> {
            circuit.expect(-7, 0, 2, "piston[extended=false]").set(-7, 1, 2, "stone");
        }).at(12, () -> circuit.expect(-7, 0, 2, "piston[extended=true]").expect(6, 0, 2, "stone")).run();
    }

    /// Blocks that never move stop a piston; those that need support break in its way, and give their item.
    @ScenarioTest(timeoutTicks = 60)
    public static void whatStopsAPistonAndWhatBreaks(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        final String[] still = {"obsidian", "chest", "bedrock", "piston[extended=true,facing=up]", "furnace", "enchanting_table", "respawn_anchor"};
        circuit.at(0, () -> {
            for (int index = 0; index < still.length; index++) {
                circuit.set(0, 0, index, "piston[facing=east]").set(1, 0, index, "stone").set(2, 0, index, still[index])
                        .set(-1, 0, index, "redstone_block");
            }
            circuit.set(0, 0, -2, "piston[facing=east]").set(1, 0, -2, "stone").set(2, 0, -2, "torch").set(-1, 0, -2, "redstone_block");
            circuit.set(0, 0, -3, "piston[facing=east]").set(1, 0, -3, "poppy").set(-1, 0, -3, "redstone_block");
            circuit.set(-3, 0, -2, "piston[facing=west]").set(-4, 0, -2, "water").set(-2, 0, -2, "redstone_block");
        }).at(4, () -> {
            for (int index = 0; index < still.length; index++) {
                circuit.expect(0, 0, index, "piston[extended=false]").expect(1, 0, index, "stone");
            }
            circuit.expect(1, 0, -2, "piston_head").expect(2, 0, -2, "stone").expect(1, 0, -3, "piston_head").expect(-4, 0, -2, "piston_head");
            circuit.check(circuit.dropped(ItemKeys.TORCH) == 1 && circuit.dropped(ItemKeys.POPPY) == 1, "The torch and the poppy dropped nothing");
        }).run();
    }

    /// Which blocks move, break or stay: what the client of the game makes of each of them when a piston extends.
    @ScenarioTest(timeoutTicks = 60)
    public static void whatAPistonDoesWithEachBlock(final ScenarioTestHelper helper) {
        final String[][] outcomes = {
                {"sniffer_egg", "end_rod", "iron_chain", "lightning_rod", "iron_bars", "powder_snow", "rail", "white_carpet", "ice",
                        "mangrove_roots", "heavy_core", "dried_ghast", "copper_bulb", "copper_grate", "observer", "target", "note_block",
                        "redstone_lamp", "stonecutter", "loom", "composter", "cauldron", "bookshelf", "sticky_piston", "farmland", "tnt",
                        "brown_mushroom_block", "oak_trapdoor", "oak_fence", "glass_pane", "sand", "dead_brain_coral[waterlogged=false]",
                        "white_glazed_terracotta", "crafting_table", "redstone_block", "copper_chain"},
                {"melon", "pumpkin", "carved_pumpkin", "jack_o_lantern", "bell", "decorated_pot", "flower_pot", "cake", "candle", "ladder",
                        "sea_pickle[waterlogged=false]", "turtle_egg", "lily_pad", "azalea", "amethyst_cluster", "lantern", "copper_lantern",
                        "white_bed", "creeper_head", "shulker_box", "comparator", "lever[face=floor]", "suspicious_sand", "dragon_egg",
                        "snow", "cobweb", "moss_carpet", "moss_block", "oak_leaves", "vine", "cactus", "copper_golem_statue",
                        "budding_amethyst", "ice_crystal", "brown_mushroom"},
                {"oak_sign", "white_banner", "oak_hanging_sign", "conduit", "campfire", "barrier", "light", "anvil", "creaking_heart",
                        "potent_sulfur", "grindstone", "lodestone", "lectern", "jukebox", "respawn_anchor", "crying_obsidian",
                        "end_portal_frame", "enchanting_table", "daylight_detector", "beacon", "spawner", "chiseled_bookshelf", "barrel",
                        "beehive", "hopper", "crafter", "furnace", "bedrock", "ender_chest", "reinforced_deepslate"}};
        final Circuit circuit = new Circuit(helper);
        circuit.at(0, () -> {
            for (int column = 0; column < outcomes.length; column++) {
                for (int index = 0; index < outcomes[column].length; index++) {
                    final int x = 9 * column - 12;
                    final int z = index - 18;
                    circuit.set(x, 0, z, "piston[facing=east]").set(x + 1, 0, z, outcomes[column][index]).set(x - 1, 0, z, "redstone_block");
                }
            }
        }).at(3, () -> {
            for (int column = 0; column < outcomes.length; column++) {
                for (int index = 0; index < outcomes[column].length; index++) {
                    final int x = 9 * column - 12;
                    final int z = index - 18;
                    final String block = outcomes[column][index].replaceFirst("\\[.*", "");
                    final boolean there = circuit.is(x + 1, 0, z, block);
                    final boolean moved = circuit.is(x + 2, 0, z, block);
                    circuit.check(there == (column == 2) && moved == (column == 0) && circuit.is(x + 1, 0, z, "piston_head") == !there,
                            block + (moved ? " moved" : there ? " stayed" : " broke"));
                }
            }
        }).run();
    }

    /// A sticky piston pulls the block in front of its head back; a normal one leaves it, and glazed terracotta stays.
    @ScenarioTest(timeoutTicks = 60)
    public static void aStickyPistonPulls(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        circuit.at(0, () -> {
            circuit.set(0, 0, 0, "sticky_piston[facing=east]").set(1, 0, 0, "stone").set(-1, 0, 0, "redstone_block");
            circuit.set(0, 0, 2, "piston[facing=east]").set(1, 0, 2, "stone").set(-1, 0, 2, "redstone_block");
            circuit.set(0, 0, 4, "sticky_piston[facing=east]").set(1, 0, 4, "white_glazed_terracotta").set(-1, 0, 4, "redstone_block");
        }).at(5, () -> {
            circuit.expect(2, 0, 0, "stone").expect(2, 0, 2, "stone").expect(2, 0, 4, "white_glazed_terracotta")
                    .expect(1, 0, 0, "piston_head[type=sticky]");
            circuit.set(-1, 0, 0, "air").set(-1, 0, 2, "air").set(-1, 0, 4, "air");
        }).during(6, 7, tick -> circuit.expect(1, 0, 0, "moving_piston").expect(2, 0, 0, "air")).at(8, () -> {
            circuit.expect(0, 0, 0, "sticky_piston[extended=false]").expect(1, 0, 0, "stone").expect(2, 0, 0, "air");
            circuit.expect(1, 0, 2, "air").expect(2, 0, 2, "stone").expect(1, 0, 4, "air").expect(2, 0, 4, "white_glazed_terracotta");
        }).run();
    }

    /// A pulse shorter than three game ticks makes a sticky piston leave its block, and the next one take it back.
    @ScenarioTest(timeoutTicks = 60)
    public static void aShortPulseLeavesTheBlock(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        circuit.at(0, () -> circuit.set(0, 0, 0, "sticky_piston[facing=east]").set(1, 0, 0, "stone").set(-1, 0, 0, "redstone_block"))
                .at(2, () -> circuit.set(-1, 0, 0, "air"))
                .at(3, () -> circuit.expect(0, 0, 0, "moving_piston").expect(1, 0, 0, "air").expect(2, 0, 0, "stone"))
                .at(6, () -> circuit.expect(0, 0, 0, "sticky_piston[extended=false]").expect(2, 0, 0, "stone").set(-1, 0, 0, "redstone_block"))
                .at(8, () -> circuit.expect(0, 0, 0, "sticky_piston[extended=true]").set(-1, 0, 0, "air"))
                .at(12, () -> circuit.expect(0, 0, 0, "sticky_piston[extended=false]").expect(1, 0, 0, "stone").expect(2, 0, 0, "air"))
                .run();
    }

    /// A pulse of three game ticks is long enough to push and pull.
    @ScenarioTest(timeoutTicks = 60)
    public static void aPulseOfThreeGameTicksTakesTheBlockBack(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        circuit.at(0, () -> circuit.set(0, 0, 0, "sticky_piston[facing=east]").set(1, 0, 0, "stone").set(-1, 0, 0, "redstone_block"))
                .at(3, () -> circuit.expect(2, 0, 0, "stone").set(-1, 0, 0, "air"))
                .at(6, () -> circuit.expect(0, 0, 0, "sticky_piston[extended=false]").expect(1, 0, 0, "stone").expect(2, 0, 0, "air"))
                .run();
    }

    /// What would power the block above a piston powers the piston, once something updates it.
    @ScenarioTest(timeoutTicks = 60)
    public static void quasiConnectivity(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        circuit.at(0, () -> {
            circuit.set(0, 0, 0, "piston[facing=east]").set(0, 2, 0, "redstone_block");
            circuit.set(0, 0, 3, "piston[facing=east]").set(1, 1, 3, "redstone_block");
        }).at(4, () -> {
            // nothing told them
            circuit.expect(0, 0, 0, "piston[extended=false]").expect(0, 0, 3, "piston[extended=false]");
            circuit.set(0, 0, 1, "stone").set(0, 0, 4, "stone");
        }).at(8, () -> {
            circuit.expect(0, 0, 0, "piston[extended=true]").expect(0, 0, 3, "piston[extended=true]");
            circuit.set(0, 2, 0, "air").set(1, 1, 3, "air");
        }).at(12, () -> {
            circuit.expect(0, 0, 0, "piston[extended=true]").set(0, 0, 1, "air").set(0, 0, 4, "air");
        }).at(16, () -> circuit.expect(0, 0, 0, "piston[extended=false]").expect(0, 0, 3, "piston[extended=false]")).run();
    }

    /// Nothing powers a piston through its head.
    @ScenarioTest(timeoutTicks = 60)
    public static void aPistonIsNotPoweredByItsHead(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        circuit.at(0, () -> circuit.set(0, 0, 0, "piston[facing=east]").set(1, 0, 0, "redstone_block"))
                .at(4, () -> circuit.expect(0, 0, 0, "piston[extended=false]").expect(1, 0, 0, "redstone_block")).run();
    }

    /// Slime and honey blocks carry along what touches them, but slide along each other; what never moves stays behind.
    @ScenarioTest(timeoutTicks = 60)
    public static void slimeAndHoneyCarryBlocksAlong(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        circuit.at(0, () -> {
            circuit.set(0, 1, 0, "sticky_piston[facing=east]").set(1, 1, 0, "slime_block").set(1, 2, 0, "stone").set(1, 1, 1, "oak_planks")
                    .set(1, 1, 2, "dirt").set(1, 1, -1, "honey_block").set(1, 0, 0, "obsidian").set(-1, 1, 0, "redstone_block");
        }).at(4, () -> {
            circuit.expect(2, 1, 0, "slime_block").expect(2, 2, 0, "stone").expect(2, 1, 1, "oak_planks").expect(1, 1, 2, "dirt")
                    .expect(1, 1, -1, "honey_block").expect(1, 0, 0, "obsidian").expect(1, 2, 0, "air");
            circuit.set(-1, 1, 0, "air");
        }).at(8, () -> circuit.expect(1, 1, 0, "slime_block").expect(1, 2, 0, "stone").expect(1, 1, 1, "oak_planks")
                .expect(2, 1, 0, "air").expect(2, 2, 0, "air")).run();
    }

    /// What slime carries counts towards the twelve blocks, and stops it all when it cannot go on.
    @ScenarioTest(timeoutTicks = 60)
    public static void slimeCountsAndGetsStuck(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        circuit.at(0, () -> {
            circuit.set(0, 1, 0, "piston[facing=east]").set(1, 1, 0, "slime_block").set(1, 2, 0, "stone").set(2, 2, 0, "obsidian")
                    .set(-1, 1, 0, "redstone_block");
        }).at(4, () -> {
            circuit.expect(0, 1, 0, "piston[extended=false]").expect(1, 2, 0, "stone");
            circuit.set(2, 2, 0, "air").set(0, 0, 0, "stone");
        }).at(8, () -> circuit.expect(0, 1, 0, "piston[extended=true]").expect(2, 1, 0, "slime_block").expect(2, 2, 0, "stone")).run();
    }

    /// A piston goes whole, whichever half is broken, and gives itself back once.
    @ScenarioTest(timeoutTicks = 60)
    public static void aPistonBreaksWhole(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        circuit.at(0, () -> {
            circuit.set(0, 0, 0, "piston[facing=east]").set(-1, 0, 0, "redstone_block");
            circuit.set(0, 0, 2, "sticky_piston[facing=east]").set(-1, 0, 2, "redstone_block");
        }).at(4, () -> {
            circuit.set(1, 0, 0, "air").set(0, 0, 2, "air");
            circuit.expect(0, 0, 0, "air").expect(1, 0, 0, "air").expect(0, 0, 2, "air").expect(1, 0, 2, "air");
            circuit.check(circuit.dropped(ItemKeys.PISTON) == 1, "The base dropped " + circuit.dropped(ItemKeys.PISTON) + " pistons");
            circuit.check(circuit.dropped(ItemKeys.STICKY_PISTON) == 0, "The head dropped something");
        }).run();
    }

    /// Placed by a player, a piston faces them.
    @ScenarioTest(timeoutTicks = 40)
    public static void aPistonFacesThePlayer(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        circuit.at(0, () -> {
            circuit.place(0, 0, 0, "piston", BlockFace.UP, 180f, 0f).expect(0, 0, 0, "piston[facing=south]");
            circuit.place(1, 0, 0, "sticky_piston", BlockFace.UP, 0f, 90f).expect(1, 0, 0, "sticky_piston[facing=up]");
            circuit.place(2, 0, 0, "piston", BlockFace.UP, 0f, -90f).expect(2, 0, 0, "piston[facing=down]");
        }).run();
    }

    /// Pistons push what stands in their way, and slime throws it.
    @ScenarioTest(timeoutTicks = 80)
    public static void pistonsPushEntities(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        final ServerItemEntity[] items = new ServerItemEntity[1];
        final AbstractMovingMob[] pigs = new AbstractMovingMob[2];
        circuit.at(0, () -> {
            circuit.set(0, 0, 0, "piston[facing=east]").set(0, 0, 3, "piston[facing=up]").set(6, 0, 3, "piston[facing=up]")
                    .set(6, 1, 3, "slime_block");
            items[0] = circuit.item(1, 0.0, 0, ItemKeys.STONE);
            pigs[0] = circuit.mob(0, 1.0, 3, EntityTypes.PIG);
            pigs[1] = circuit.mob(6, 2.0, 3, EntityTypes.PIG);
        }).at(10, () -> circuit.set(-1, 0, 0, "redstone_block").set(-1, 0, 3, "redstone_block").set(5, 0, 3, "redstone_block")).at(14, () -> {
            circuit.check(items[0].location().x() > 2.1, "The item is still at " + items[0].location());
            circuit.check(pigs[0].location().y() >= Y + 1.9, "The pig is still at " + pigs[0].location());
        }).at(16, () -> circuit.check(pigs[1].location().y() > Y + 3.5, "The slime threw the pig to " + pigs[1].location().y())).run();
    }

    /// Rails and carpets move, and break once nothing holds them; a lamp reacts to where it lands.
    @ScenarioTest(timeoutTicks = 60)
    public static void movedBlocksFollowWhereTheyLand(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        circuit.at(0, () -> {
            circuit.set(0, 1, 0, "piston[facing=east]").set(1, 0, 0, "stone").set(1, 1, 0, "rail").set(-1, 1, 0, "redstone_block");
            circuit.set(0, 0, 3, "piston[facing=east]").set(1, 0, 3, "redstone_lamp").set(2, 0, 4, "redstone_block").set(-1, 0, 3, "redstone_block");
            circuit.set(0, 0, 6, "piston[facing=east]").set(1, 0, 6, "redstone_block").set(2, 0, 7, "redstone_lamp").set(-1, 0, 6, "redstone_block");
        }).at(4, () -> {
            circuit.expect(2, 1, 0, "air").check(circuit.dropped(ItemKeys.RAIL) == 1, "The rail over the void dropped nothing");
            circuit.expect(2, 0, 3, "redstone_lamp[lit=true]").expect(2, 0, 7, "redstone_lamp[lit=true]");
        }).run();
    }

    /// An observer a piston moved gives a pulse where it lands.
    @ScenarioTest(timeoutTicks = 60)
    public static void aMovedObserverPulses(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        circuit.at(0, () -> circuit.set(0, 0, 5, "piston[facing=east]").set(1, 0, 5, "observer[facing=north]"))
                .at(6, () -> circuit.set(-1, 0, 5, "redstone_block"))
                .at(9, () -> circuit.expect(2, 0, 5, "observer[powered=false]"))
                .during(11, 12, tick -> circuit.expect(2, 0, 5, "observer[powered=true]"))
                .at(13, () -> circuit.expect(2, 0, 5, "observer[powered=false]")).run();
    }

    /// Nothing leaves the world: not over its top, not under its bottom.
    @ScenarioTest(timeoutTicks = 60)
    public static void pistonsStayInTheWorld(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        circuit.at(0, () -> {
            final int top = circuit.world().minY() + circuit.world().height() - 1 - Y;
            circuit.set(0, top - 1, 0, "piston[facing=up]").set(0, top, 0, "stone").set(1, top - 1, 0, "redstone_block");
            circuit.set(4, top - 1, 0, "piston[facing=up]").set(5, top - 1, 0, "redstone_block");
        }).at(4, () -> {
            final int top = circuit.world().minY() + circuit.world().height() - 1 - Y;
            circuit.expect(0, top - 1, 0, "piston[extended=false]").expect(0, top, 0, "stone");
            circuit.expect(4, top - 1, 0, "piston[extended=true]").expect(4, top, 0, "piston_head");
        }).run();
    }

    /// What moves is saved with its chunk, and lands wherever the chunk is loaded back; a moving block nothing is known
    /// of goes.
    @ScenarioTest(timeoutTicks = 60)
    public static void aMovingBlockIsSavedWhole(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        circuit.at(0, () -> circuit.set(0, 0, 0, "piston[facing=east]").set(1, 0, 0, "oak_stairs[facing=south,half=top]").set(-1, 0, 0, "redstone_block"))
                .at(1, () -> {
                    final CompoundBinaryTag saved = Objects.requireNonNull(circuit.world().blockEntityData(circuit.pos(2, 0, 0)));
                    circuit.set(4, 0, 4, "moving_piston[facing=east]").set(6, 0, 4, "moving_piston[facing=east]");
                    circuit.world().setBlockEntityData(circuit.pos(4, 0, 4), saved);
                })
                .at(4, () -> circuit.expect(4, 0, 4, "oak_stairs[facing=south,half=top]").expect(6, 0, 4, "air")).run();
    }
}
