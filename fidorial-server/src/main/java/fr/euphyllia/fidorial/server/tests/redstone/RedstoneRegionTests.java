package fr.euphyllia.fidorial.server.tests.redstone;

import fr.euphyllia.fidorial.server.entity.block.PrimedTntEntity;
import fr.euphyllia.fidorial.server.entity.item.ServerItemEntity;
import fr.euphyllia.fidorial.server.schedulers.ThreadedRegionRegionizer;
import fr.fidorial.item.ItemStack;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.registry.keys.BlockTypeKeys;
import fr.fidorial.registry.keys.ItemKeys;
import fr.fidorial.scheduler.ScheduledTask;
import fr.fidorial.testing.ScenarioTestHelper;
import fr.fidorial.testing.annotation.ScenarioTest;
import fr.fidorial.world.ChunkPos;
import fr.fidorial.world.block.BlockData;
import fr.fidorial.world.redstone.RedstoneBehaviour;
import fr.fidorial.world.redstone.RedstoneWorld;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

import static fr.euphyllia.fidorial.server.tests.BlockTestSupport.server;

/// Circuits where the server is not in one piece: in regions ticking apart that merge, in a section nobody is in, and
/// across the border of a chunk that is unloaded, then loaded again.
///
/// Nothing is known of a chunk that is not loaded. A circuit reaching into one stops at its border as it is, rather
/// than taking it for empty and going out, then goes on once that chunk is back.
///
/// The border is the one at `x = 0`, of two chunks and of two sections. The test stands east of it: nobody is in the
/// section west of it, whose chunks go and come back.
@SuppressWarnings("unused")
public final class RedstoneRegionTests {

    private RedstoneRegionTests() {
    }

    /// Two clocks ticked apart, each by the thread of its own region, do not miss a beat as what is loaded between them
    /// joins their regions.
    @ScenarioTest(timeoutTicks = 2000)
    public static void clocksKeepTimeAsTheirRegionsMerge(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        final ThreadedRegionRegionizer regions = server().workers().regionizer();
        final int step = regions.marginSections() * ThreadedRegionRegionizer.sectionSize();
        // past the margins of both, and a gap between them, whatever the size of the sections
        final ChunkPos away = new ChunkPos(2 * step + 4 * ThreadedRegionRegionizer.sectionSize(), 0);
        final List<ChunkPos> held = new ArrayList<>();
        final Beat here = new Beat(circuit, 4);
        final Beat there = new Beat(circuit, 4 + (away.x() << 4));
        final int[] merged = new int[1];
        helper.sequence()
                .execute(() -> {
                    here.start();
                    regions.execute(circuit.world().key(), away, there::start);
                })
                .waitUntil(() -> helper.assertTrue(here.count() > 30 && there.count() > 30, "Both clocks should run"))
                .execute(() -> {
                    helper.assertFalse(regions.inRegionOf(circuit.world().key(), away, 0, 0), "They should be in two regions");
                    for (int chunkX = step; chunkX < away.x(); chunkX += step) {
                        final ChunkPos between = new ChunkPos(chunkX, 0);
                        regions.addTicket(circuit.world().key(), between);
                        held.add(between);
                    }
                })
                .waitUntil(() -> helper.assertTrue(regions.inRegionOf(circuit.world().key(), away, 0, 0), "The regions should merge"))
                .execute(() -> merged[0] = Math.max(here.count(), there.count()))
                .waitUntil(() -> helper.assertTrue(here.count() > merged[0] + 30 && there.count() > merged[0] + 30, "Both clocks should run on"))
                .execute(() -> {
                    held.forEach(chunk -> regions.removeTicket(circuit.world().key(), chunk));
                    here.stop();
                    there.stop();
                })
                .build();
    }

    /// Two observers watching each other, looked at on every game tick of their region.
    private static final class Beat {

        /// How long they take to come back to the same state.
        private static final int PERIOD = 4;

        private final Circuit circuit;
        private final int x;
        private final List<Boolean> seen = new CopyOnWriteArrayList<>();
        private final AtomicReference<ScheduledTask> watch = new AtomicReference<>();

        Beat(final Circuit circuit, final int x) {
            this.circuit = circuit;
            this.x = x;
        }

        /// Called on the thread of the region they are in.
        void start() {
            circuit.set(x + 1, 0, 8, "observer[facing=west]").set(x, 0, 8, "observer[facing=east]");
            watch.set(server().workers().regionizer().executeRepeating(circuit.world().key(), new ChunkPos(x >> 4, 0),
                    _ -> seen.add(circuit.is(x, 0, 8, "observer[powered=true]")), 10, 1).orElseThrow());
        }

        int count() {
            return seen.size();
        }

        void stop() {
            watch.get().cancel();
            for (int tick = PERIOD; tick < seen.size(); tick++) {
                circuit.check(seen.get(tick).equals(seen.get(tick - PERIOD)), "The clock at " + x + " slipped on game tick " + tick + " of " + seen);
            }
        }
    }

    /// What a piston pushes over the border comes to rest there.
    @ScenarioTest(timeoutTicks = 30)
    public static void aPistonPushesWhereNobodyIs(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        circuit.at(0, () -> circuit.fill(-1, 0, 4, 1, 0, 4, "stone").set(2, 0, 4, "piston[facing=west]").set(3, 0, 4, "redstone_block"))
                .at(4, () -> {
                    for (int x = -2; x <= 0; x++) {
                        circuit.expect(x, 0, 4, "stone");
                    }
                    circuit.expect(1, 0, 4, "piston_head");
                }).run();
    }

    /// TNT lit there explodes.
    @ScenarioTest(timeoutTicks = 100)
    public static void tntExplodesWhereNobodyIs(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        circuit.at(0, () -> {
                    circuit.set(-20, 0, 4, "tnt").set(-19, 0, 4, "redstone_block").set(-21, 0, 4, "glass");
                    circuit.check(circuit.entities(PrimedTntEntity.class).size() == 1, "The TNT should be lit");
                }).at(75, () -> circuit.expect(-21, 0, 4, "glass"))
                .at(85, () -> {
                    circuit.expect(-21, 0, 4, "air");
                    circuit.check(circuit.entities(PrimedTntEntity.class).isEmpty(), "The TNT should be gone");
                }).run();
    }

    /// An item dropped there falls on a pressure plate, which feels it.
    @ScenarioTest(timeoutTicks = 60)
    public static void anItemFallsWhereNobodyIs(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        circuit.at(0, () -> circuit.set(-20, 0, 4, "light_weighted_pressure_plate")).at(1, () -> circuit.item(-20, 2.0, 4, ItemKeys.STICK))
                .at(20, () -> circuit.expect(-20, 0, 4, "light_weighted_pressure_plate[power=1]")).run();
    }

    /// The blocks that act on every game tick do so there: a hopper passes on what it holds.
    @ScenarioTest(timeoutTicks = 60)
    public static void aHopperWorksWhereNobodyIs(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        circuit.at(0, () -> {
            circuit.set(-20, 1, 4, "hopper[facing=down]").set(-20, 0, 4, "barrel");
            circuit.world().hopperAt(circuit.pos(-20, 1, 4)).orElseThrow().set(0, ItemStack.of(ItemKeys.STICK));
        }).at(20, () -> circuit.check(circuit.world().hopperAt(circuit.pos(-20, 1, 4)).orElseThrow().isEmpty()
                && !circuit.world().barrelAt(circuit.pos(-20, 0, 4)).orElseThrow().isEmpty(), "The stick should be in the barrel")).run();
    }

    private static void unload(final Circuit circuit, final int chunkX) {
        circuit.world().unloadChunk(chunkX, 0);
        circuit.check(circuit.world().loadedColumn(chunkX, 0) == null, "The chunk " + chunkX + " should be unloaded");
    }

    private static void load(final Circuit circuit, final int chunkX) {
        circuit.pos(chunkX << 4, 0, 0);
    }

    /// What is powered from a chunk that goes stays powered, whatever happens beside it meanwhile, and still follows
    /// once that chunk is back.
    @ScenarioTest(timeoutTicks = 80)
    public static void whatIsPoweredFromAMissingChunkStaysSo(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        circuit.at(0, () -> {
                    circuit.set(-3, 0, 4, "redstone_block").dustLine(-2, 3, 0, 4).set(4, 0, 4, "redstone_lamp");
                    // right against the border
                    circuit.set(-1, 0, 8, "redstone_block").set(0, 0, 8, "copper_bulb").set(0, 1, 8, "oak_trapdoor");
                    circuit.set(-1, 1, 8, "redstone_block").set(-1, 0, 10, "redstone_block").set(0, 0, 10, "piston[facing=up]");
                    // a dot of dust tied to the west only through its shape
                    circuit.set(-1, 0, 12, "redstone_block").dust(0, 0, 12).dust(0, 0, 13);
                }).at(6, () -> unload(circuit, -1)).at(8, () -> {
                    for (final int z : new int[]{3, 5, 9, 11, 14}) {
                        circuit.set(0, 0, z, "stone").set(0, 0, z, "air");
                    }
                }).during(6, 40, tick -> {
                    if (tick == 20) {
                        load(circuit, -1);
                    }
                    circuit.expectPower(0, 0, 4, 13).expectPower(3, 0, 4, 10).expect(4, 0, 4, "redstone_lamp[lit=true]");
                    circuit.expect(0, 0, 8, "copper_bulb[lit=true,powered=true]").expect(0, 1, 8, "oak_trapdoor[open=true]");
                    circuit.expect(0, 0, 10, "piston[extended=true]").expect(0, 0, 12, "redstone_wire[west=side,south=side,power=15]");
                }).at(41, () -> circuit.set(-3, 0, 4, "air").set(-1, 0, 8, "air").set(-1, 1, 8, "air").set(-1, 0, 10, "air").set(-1, 0, 12, "air"))
                .at(46, () -> {
                    circuit.expectPower(0, 0, 4, 0).expect(4, 0, 4, "redstone_lamp[lit=false]");
                    circuit.expect(0, 0, 8, "copper_bulb[lit=true,powered=false]").expect(0, 1, 8, "oak_trapdoor[open=false]");
                    circuit.expect(0, 0, 10, "piston[extended=false]").expectPower(0, 0, 12, 0);
                }).run();
    }

    /// Nobody knows what feeds dust from a chunk that went: near it, dust keeps the power it has when it loses another
    /// source, and the line does not go out. Once the chunk is back, it carries what it gets from there.
    @ScenarioTest(timeoutTicks = 60)
    public static void dustNearAMissingChunkKeepsItsPower(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        circuit.at(0, () -> {
                    circuit.set(-3, 0, 4, "redstone_block").dustLine(-2, 5, 0, 4).set(6, 0, 4, "redstone_lamp");
                    circuit.expectPower(0, 0, 4, 13).expectPower(1, 0, 4, 12).expectPower(5, 0, 4, 8);
                }).at(4, () -> unload(circuit, -1)).at(6, () -> {
                    circuit.set(3, 0, 5, "redstone_block").expectPower(1, 0, 4, 13).expectPower(5, 0, 4, 13);
                    circuit.set(3, 0, 5, "air");
                }).during(6, 20, _ -> circuit.expectPower(0, 0, 4, 13).expectPower(1, 0, 4, 13).expectPower(5, 0, 4, 9)
                        .expect(6, 0, 4, "redstone_lamp[lit=true]"))
                .at(20, () -> load(circuit, -1))
                .at(24, () -> circuit.expectPower(0, 0, 4, 13).expectPower(1, 0, 4, 12).expectPower(5, 0, 4, 8)
                        .expect(6, 0, 4, "redstone_lamp[lit=true]")).run();
    }

    /// A signal that changed while the chunk it goes to was away reaches it as soon as it is back.
    @ScenarioTest(timeoutTicks = 60)
    public static void aSignalReachesAChunkOnceItIsBack(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        circuit.at(0, () -> {
                    // one goes out, the other lights up
                    circuit.set(6, 0, 4, "redstone_block").dustLine(-3, 5, 0, 4).set(-4, 0, 4, "redstone_lamp");
                    circuit.dustLine(-3, 5, 0, 8).set(-4, 0, 8, "redstone_lamp");
                    // and a repeater gives its signal right through the border
                    circuit.set(0, 0, 12, "repeater[facing=east]").set(-1, 0, 12, "stone").set(-2, 0, 12, "redstone_lamp");
                    circuit.expect(-4, 0, 4, "redstone_lamp[lit=true]").expect(-4, 0, 8, "redstone_lamp[lit=false]");
                }).at(4, () -> unload(circuit, -1))
                .at(6, () -> circuit.set(6, 0, 4, "air").set(6, 0, 8, "redstone_block").set(1, 0, 12, "redstone_block"))
                .at(12, () -> circuit.expect(0, 0, 12, "repeater[powered=false]"))
                .at(16, () -> load(circuit, -1))
                .at(23, () -> {
                    circuit.expectPower(5, 0, 4, 0).expectPower(0, 0, 4, 0).expectPower(-3, 0, 4, 0).expect(-4, 0, 4, "redstone_lamp[lit=false]");
                    circuit.expectPower(0, 0, 8, 10).expectPower(-3, 0, 8, 7).expect(-4, 0, 8, "redstone_lamp[lit=true]");
                    circuit.expect(0, 0, 12, "repeater[powered=true]").expect(-2, 0, 12, "redstone_lamp[lit=true]");
                }).run();
    }

    /// Dust turns to what came beside it while its chunk was away, and from what went.
    @ScenarioTest(timeoutTicks = 60)
    public static void dustTurnsOnceItsChunkIsBack(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        circuit.at(0, () -> {
                    circuit.set(0, 0, 4, "redstone_block").dust(-1, 0, 4).dust(-1, 0, 8);
                    circuit.expect(-1, 0, 4, "redstone_wire[north=none,east=side,south=none,west=side,power=15]");
                    circuit.expect(-1, 0, 8, "redstone_wire[north=side,east=side,south=side,west=side,power=0]");
                    unload(circuit, -1);
                }).at(2, () -> circuit.set(0, 0, 4, "air").set(0, 0, 8, "redstone_block"))
                .at(4, () -> load(circuit, -1))
                .at(6, () -> {
                    circuit.expect(-1, 0, 4, "redstone_wire[north=side,east=side,south=side,west=side,power=0]");
                    circuit.expect(-1, 0, 8, "redstone_wire[north=none,east=side,south=none,west=side,power=15]");
                }).run();
    }

    /// Whatever happens at the border is known beyond it in the end: a block that carried a signal there or held something
    /// up is gone, a container has more in it.
    @ScenarioTest(timeoutTicks = 60)
    public static void aChunkLearnsWhatItMissed(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        circuit.at(0, () -> {
                    circuit.set(2, 0, 4, "redstone_block").set(1, 0, 4, "repeater[facing=east]").set(0, 0, 4, "stone").dust(-1, 0, 4);
                    circuit.set(0, 0, 8, "stone").set(-1, 0, 8, "lever[face=wall,facing=west]");
                    circuit.set(0, 0, 12, "barrel").set(-1, 0, 12, "comparator[facing=east]").dust(-2, 0, 12);
                }).at(6, () -> {
                    circuit.expectPower(-1, 0, 4, 15).expectPower(-2, 0, 12, 0);
                    unload(circuit, -1);
                    circuit.set(0, 0, 4, "air").set(0, 0, 8, "air");
                    circuit.world().barrelAt(circuit.pos(0, 0, 12)).orElseThrow().set(0, ItemStack.of(ItemKeys.STICK));
                }).at(8, () -> load(circuit, -1))
                .at(14, () -> circuit.expectPower(-1, 0, 4, 0).expect(-1, 0, 8, "air").expectPower(-2, 0, 12, 1)).run();
    }

    /// An observer notices once that what it watches changed while its chunk was away, and nothing when it did not.
    @ScenarioTest(timeoutTicks = 60)
    public static void anObserverSeesWhatItMissed(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        circuit.at(0, () -> {
                    circuit.set(0, 0, 10, "redstone_lamp").dust(0, 0, 14);
                    for (int z = 2; z <= 14; z += 4) {
                        circuit.set(-1, 0, z, "observer[facing=east]").set(-2, 0, z, "copper_bulb");
                    }
                }).at(6, () -> {
                    unload(circuit, -1);
                    circuit.set(0, 0, 2, "stone").dust(0, 0, 6);
                    // told of something, without changing
                    circuit.set(0, 1, 10, "stone").set(1, 0, 14, "stone").set(1, 0, 14, "air");
                }).at(8, () -> load(circuit, -1))
                .at(20, () -> {
                    circuit.expect(-2, 0, 2, "copper_bulb[lit=true]").expect(-2, 0, 6, "copper_bulb[lit=true]");
                    circuit.expect(-2, 0, 10, "copper_bulb[lit=false]").expect(-2, 0, 14, "copper_bulb[lit=false]");
                }).run();
    }

    /// It does not see it again, once what it watches was unloaded and loaded in turn.
    @ScenarioTest(timeoutTicks = 60)
    public static void anObserverSeesWhatItMissedOnce(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        circuit.at(0, () -> circuit.set(-1, 0, 2, "observer[facing=east]").set(-2, 0, 2, "copper_bulb"))
                .at(6, () -> {
                    unload(circuit, -1);
                    circuit.set(0, 0, 2, "stone");
                    circuit.world().saveDirty().join();
                })
                .at(8, () -> load(circuit, -1))
                .at(20, () -> {
                    circuit.expect(-2, 0, 2, "copper_bulb[lit=true]");
                    unload(circuit, 0);
                })
                .at(22, () -> load(circuit, 0))
                .at(34, () -> circuit.expect(-2, 0, 2, "copper_bulb[lit=true]")).run();
    }

    /// A piston told to move as its chunk goes does so once it is back.
    @ScenarioTest(timeoutTicks = 60)
    public static void aPistonAboutToMoveWaitsForItsChunk(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        circuit.at(0, () -> circuit.set(-4, 0, 4, "piston[facing=up]").set(-4, 0, 8, "piston[facing=up]").set(-5, 0, 8, "redstone_block"))
                .at(6, () -> {
                    circuit.expect(-4, 0, 4, "piston[extended=false]").expect(-4, 0, 8, "piston[extended=true]");
                    circuit.set(-5, 0, 4, "redstone_block").set(-5, 0, 8, "air");
                    unload(circuit, -1);
                })
                .at(10, () -> load(circuit, -1))
                .at(16, () -> {
                    circuit.expect(-4, 0, 4, "piston[extended=true]").expect(-4, 1, 4, "piston_head");
                    circuit.expect(-4, 0, 8, "piston[extended=false]").expect(-4, 1, 8, "air");
                }).run();
    }

    /// A block waits for its tick as long as if its chunk had stayed, the time it was away left out: neither more for
    /// having been saved well before it went, nor less for being due meanwhile.
    @ScenarioTest(timeoutTicks = 80)
    public static void aTickIsDueWhenItWasOnceItsChunkIsBack(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        circuit.at(0, () -> {
                    circuit.set(-4, 0, 4, "stone_button[face=floor]").use(-4, 0, 4);
                    circuit.expect(-4, 0, 4, "stone_button[powered=true]");
                })
                .at(1, () -> circuit.world().saveDirty().join())
                .at(15, () -> unload(circuit, -1))
                .at(40, () -> load(circuit, -1))
                .at(44, () -> circuit.expect(-4, 0, 4, "stone_button[powered=true]"))
                .at(47, () -> circuit.expect(-4, 0, 4, "stone_button[powered=false]")).run();
    }

    /// Nor does it tick twice when its chunk is loaded again in the very game tick it was due in.
    @ScenarioTest(timeoutTicks = 80)
    public static void aTickRunsOnceWhenItsChunkComesBack(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        final AtomicInteger ran = new AtomicInteger();
        // a block nothing else has a behaviour for
        server().registries().redstone().attachVanilla(BlockTypeKeys.LODESTONE, new RedstoneBehaviour() {
            @Override
            public void tick(final RedstoneWorld world, final BlockPosition position, final BlockData state) {
                ran.incrementAndGet();
            }
        });
        circuit.at(0, () -> {
                    circuit.set(-4, 0, 4, "lodestone");
                    circuit.redstone().scheduleTick(circuit.pos(-4, 0, 4), BlockTypeKeys.LODESTONE, 10);
                }).at(5, () -> {
                    unload(circuit, -1);
                    // at the start of game tick 10, before anything ticks
                    server().workers().regionizer().executeDelayed(circuit.world().key(), new ChunkPos(-1, 0), () -> load(circuit, -1), 4);
                }).at(9, () -> circuit.check(circuit.world().loadedColumn(-1, 0) == null, "The chunk should be away still"))
                .at(10, () -> circuit.check(circuit.world().loadedColumn(-1, 0) != null, "The chunk should be back"))
                .at(30, () -> circuit.check(ran.get() == 1, "The block ticked " + ran.get() + " times")).run();
    }

    /// A signal reaches it as well when the chunk it comes from went meanwhile, whichever comes back first.
    @ScenarioTest(timeoutTicks = 60)
    public static void aSignalWaitsInItsChunk(final ScenarioTestHelper helper) {
        waitsInItsChunk(helper, 0, -1);
    }

    @ScenarioTest(timeoutTicks = 60)
    public static void aSignalWaitsInItsChunkComingBackLast(final ScenarioTestHelper helper) {
        waitsInItsChunk(helper, -1, 0);
    }

    private static void waitsInItsChunk(final ScenarioTestHelper helper, final int first, final int last) {
        final Circuit circuit = new Circuit(helper);
        circuit.at(0, () -> circuit.set(6, 0, 4, "redstone_block").dustLine(-3, 5, 0, 4).set(-4, 0, 4, "redstone_lamp")
                        .set(0, 0, 8, "stone_button[face=floor]"))
                .at(4, () -> unload(circuit, -1))
                .at(6, () -> circuit.set(6, 0, 4, "air").use(0, 0, 8))
                .at(8, () -> unload(circuit, 0))
                .at(12, () -> load(circuit, first))
                .at(16, () -> load(circuit, last))
                .at(23, () -> {
                    for (int x = -3; x <= 5; x++) {
                        circuit.expectPower(x, 0, 4, 0);
                    }
                    circuit.expect(-4, 0, 4, "redstone_lamp[lit=false]").expect(0, 0, 8, "stone_button[powered=true]");
                }).at(45, () -> circuit.expect(0, 0, 8, "stone_button[powered=false]")).run();
    }

    /// A pulse going around across the border is not lost, wherever it is as one side goes.
    @ScenarioTest(timeoutTicks = 260)
    public static void aClockAcrossTheBorderGoesOn(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        final int[] rows = {0, 4, 8, 12};
        final int[] beats = new int[rows.length];
        final boolean[] last = new boolean[rows.length];
        circuit.at(0, () -> {
            for (final int z : rows) {
                for (int x = -3; x <= 3; x += 2) {
                    circuit.set(x, 0, z, "repeater[facing=west,delay=2]").set(x, 0, z + 2, "repeater[facing=east,delay=2]");
                }
                circuit.dust(-2, 0, z).dust(0, 0, z).dust(2, 0, z).dust(-2, 0, z + 2).dust(0, 0, z + 2).dust(2, 0, z + 2);
                circuit.dust(-4, 0, z).dust(-4, 0, z + 1).dust(-4, 0, z + 2).dust(4, 0, z).dust(4, 0, z + 1).dust(4, 0, z + 2);
            }
        });
        // a round takes thirty-two game ticks: each pulse is a quarter of it behind the one before
        for (int row = 0; row < rows.length; row++) {
            final int z = rows[row] + 1;
            circuit.at(1 + 8 * row, () -> circuit.set(-5, 0, z, "redstone_block")).at(5 + 8 * row, () -> circuit.set(-5, 0, z, "air"));
        }
        circuit.at(70, () -> unload(circuit, -1)).at(110, () -> load(circuit, -1)).during(150, 249, tick -> {
            for (int row = 0; row < rows.length; row++) {
                final boolean on = circuit.is(1, 0, rows[row], "repeater[powered=true]");
                if (on && !last[row]) {
                    beats[row]++;
                }
                last[row] = on;
            }
        }).at(250, () -> {
            for (int row = 0; row < rows.length; row++) {
                circuit.check(beats[row] == 3 || beats[row] == 4, "The clock of row " + row + " beat " + beats[row] + " times");
            }
        }).run();
    }

    /// A chunk kept loaded on purpose does not wait for its neighbours, which may never be: it goes on as if nothing were
    /// there. They still get what they missed.
    @ScenarioTest(timeoutTicks = 60)
    public static void aForcedChunkGoesOnAlone(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        circuit.at(0, () -> {
                    circuit.world().setChunkForceLoaded(0, 0, true);
                    circuit.set(0, -1, 4, "redstone_lamp").dustLine(-3, 3, 0, 4).set(-4, 0, 4, "redstone_lamp").set(0, 0, 8, "repeater[facing=east]");
                }).at(2, () -> unload(circuit, -1)).at(4, () -> circuit.set(4, 0, 4, "redstone_block").set(1, 0, 8, "redstone_block"))
                .at(8, () -> circuit.expectPower(0, 0, 4, 12).expect(0, -1, 4, "redstone_lamp[lit=true]").expect(0, 0, 8, "repeater[powered=true]"))
                .at(10, () -> circuit.set(4, 0, 4, "air").set(1, 0, 8, "air"))
                .at(18, () -> circuit.expectPower(0, 0, 4, 0).expect(0, -1, 4, "redstone_lamp[lit=false]").expect(0, 0, 8, "repeater[powered=false]"))
                .at(20, () -> circuit.set(4, 0, 4, "redstone_block"))
                .at(24, () -> load(circuit, -1))
                .at(28, () -> {
                    circuit.expectPower(-3, 0, 4, 9).expect(-4, 0, 4, "redstone_lamp[lit=true]");
                    circuit.world().setChunkForceLoaded(0, 0, false);
                }).run();
    }

    /// Slime never tears apart what it holds across the border, nor pushes into what is not there: the piston waits,
    /// then moves it all.
    @ScenarioTest(timeoutTicks = 60)
    public static void aPistonWaitsForWhatItMoves(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        circuit.at(0, () -> {
                    // along the border, holding a block beyond it
                    circuit.fill(0, 8, 4, 4, 8, 4, "slime_block").set(-1, 8, 4, "gold_block").set(4, 8, 3, "piston[facing=south]");
                    // across it
                    circuit.fill(0, 0, 10, 4, 0, 10, "iron_block").set(5, 0, 10, "piston[facing=west]");
                    // and back
                    circuit.fill(0, 4, 4, 3, 4, 4, "slime_block").set(-1, 4, 4, "gold_block").set(5, 4, 4, "sticky_piston[facing=west]")
                            .set(6, 4, 4, "redstone_block").set(4, 4, 4, "slime_block");
                }).at(6, () -> {
                    circuit.expect(5, 4, 4, "sticky_piston[extended=true]").expect(-2, 4, 4, "gold_block");
                    unload(circuit, -1);
                }).at(8, () -> circuit.set(4, 8, 2, "redstone_block").set(6, 0, 10, "redstone_block").set(6, 4, 4, "air"))
                .at(20, () -> {
                    circuit.expect(4, 8, 3, "piston[extended=false]").expect(0, 8, 4, "slime_block");
                    circuit.expect(5, 0, 10, "piston[extended=false]").expect(0, 0, 10, "iron_block");
                    circuit.expect(5, 4, 4, "sticky_piston[extended=true]").expect(3, 4, 4, "slime_block");
                    load(circuit, -1);
                }).at(27, () -> {
                    circuit.expect(4, 8, 3, "piston[extended=true]").expect(0, 8, 5, "slime_block").expect(-1, 8, 5, "gold_block");
                    circuit.expect(5, 0, 10, "piston[extended=true]").expect(-1, 0, 10, "iron_block").expect(4, 0, 10, "piston_head");
                    circuit.expect(5, 4, 4, "sticky_piston[extended=false]").expect(-1, 4, 4, "gold_block").expect(4, 4, 4, "slime_block");
                }).run();
    }

    /// The fuse of TNT stops burning while its chunk is away.
    @ScenarioTest(timeoutTicks = 200)
    public static void litTntWaitsForItsChunk(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        circuit.at(0, () -> circuit.set(-8, 0, 4, "tnt").set(-7, 0, 4, "redstone_block").set(-9, 0, 4, "glass"))
                .at(10, () -> unload(circuit, -1))
                .at(100, () -> {
                    circuit.check(circuit.entities(PrimedTntEntity.class).size() == 1, "The TNT should be there still");
                    load(circuit, -1);
                    circuit.expect(-9, 0, 4, "glass");
                }).at(175, () -> {
                    circuit.expect(-9, 0, 4, "air");
                    circuit.check(circuit.entities(PrimedTntEntity.class).isEmpty(), "The TNT should be gone");
                }).run();
    }

    /// What reaches farther than two blocks waits too: a track powered from the other side, and a tripwire tied there.
    @ScenarioTest(timeoutTicks = 80)
    public static void railsAndTripwiresWait(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        final AtomicReference<ServerItemEntity> item = new AtomicReference<>();
        circuit.at(0, () -> {
            circuit.fill(-6, 0, 2, 4, 0, 2, "powered_rail[shape=east_west]").set(-6, 0, 1, "redstone_block");
            circuit.set(-7, 0, 6, "stone").set(7, 0, 6, "stone").set(-6, 0, 6, "tripwire_hook[facing=east]").set(6, 0, 6, "tripwire_hook[facing=west]");
            circuit.fill(-5, 0, 6, 5, 0, 6, "tripwire");
            circuit.expect(2, 0, 2, "powered_rail[powered=true]").expect(3, 0, 2, "powered_rail[powered=false]");
            circuit.expect(6, 0, 6, "tripwire_hook[attached=true,powered=false]");
            unload(circuit, -1);
        }).at(2, () -> {
            circuit.set(2, 0, 3, "stone").set(2, 0, 3, "air");
            item.set(circuit.item(4, 0, 6, ItemKeys.STICK));
        }).at(10, () -> {
            circuit.expect(2, 0, 2, "powered_rail[powered=true]");
            circuit.expect(4, 0, 6, "tripwire[powered=true]").expect(6, 0, 6, "tripwire_hook[attached=true,powered=false]");
            load(circuit, -1);
        }).at(13, () -> {
            circuit.expect(2, 0, 2, "powered_rail[powered=true]");
            circuit.expect(6, 0, 6, "tripwire_hook[powered=true]").expect(-6, 0, 6, "tripwire_hook[powered=true]");
            circuit.set(-6, 0, 1, "air");
            server().entities().despawn(item.get());
        }).at(40, () -> {
            circuit.expect(2, 0, 2, "powered_rail[powered=false]").expect(-6, 0, 2, "powered_rail[powered=false]");
            circuit.expect(6, 0, 6, "tripwire_hook[powered=false]").expect(-6, 0, 6, "tripwire_hook[powered=false]");
        }).run();
    }
}
