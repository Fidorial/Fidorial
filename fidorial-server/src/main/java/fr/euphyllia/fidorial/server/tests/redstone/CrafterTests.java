package fr.euphyllia.fidorial.server.tests.redstone;

import fr.euphyllia.fidorial.server.inventory.CrafterContainer;
import fr.euphyllia.fidorial.server.world.block.CrafterBlock;
import fr.fidorial.entity.ItemEntity;
import fr.fidorial.item.ItemStack;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.registry.keys.ItemKeys;
import fr.fidorial.testing.ScenarioTestHelper;
import fr.fidorial.testing.annotation.ScenarioTest;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.function.Consumer;

/// The crafter at work, against what the wiki tells of it.
///
/// Source: [Tutorial:Crafter](https://minecraft.wiki/w/Tutorial:Crafter).
@SuppressWarnings("unused")
public final class CrafterTests {

    private CrafterTests() {
    }

    private static CrafterContainer edit(final Circuit circuit, final BlockPosition position, final Consumer<CrafterContainer> change) {
        try {
            final CrafterContainer crafter = CrafterContainer.load(circuit.world().blockEntityData(position));
            change.accept(crafter);
            circuit.world().setBlockEntityData(position, crafter.save(circuit.world().blockEntityData(position)));
            return crafter;
        } catch (final IOException failure) {
            throw new UncheckedIOException(failure);
        }
    }

    private static int inWorld(final Circuit circuit) {
        return circuit.entities(ItemEntity.class).stream().mapToInt(item -> item.item().count()).sum();
    }

    /// On a signal, a crafter crafts once, four game ticks later, and throws the result out of its front; a second signal
    /// makes it craft again.
    @ScenarioTest(timeoutTicks = 60)
    public static void aCrafterCraftsOncePerSignal(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        circuit.at(0, () -> {
            circuit.set(0, 0, 0, "crafter[orientation=south_up]");
            edit(circuit, circuit.pos(0, 0, 0), crafter -> crafter.set(0, ItemStack.of(ItemKeys.OAK_LOG, 3)));
            circuit.set(1, 0, 0, "redstone_block").expect(0, 0, 0, "crafter[triggered=true,crafting=true]");
        }).at(3, () -> circuit.check(inWorld(circuit) == 0, "The crafter crafted too soon")).at(4, () -> {
            circuit.expect(0, 0, 0, "crafter[triggered=true,crafting=false]");
            circuit.check(inWorld(circuit) == 4, "The crafter threw " + inWorld(circuit) + " items");
            final ItemStack thrown = circuit.entities(ItemEntity.class).getFirst().item();
            circuit.check(thrown.id().equals(ItemKeys.OAK_PLANKS), "The crafter threw " + thrown);
        }).at(20, () -> {
            circuit.check(inWorld(circuit) == 4, "The crafter crafted again on the same signal");
            circuit.set(1, 0, 0, "air").expect(0, 0, 0, "crafter[triggered=false]").set(1, 0, 0, "redstone_block");
        }).at(24, () -> {
            circuit.check(inWorld(circuit) == 8, "The crafter threw " + inWorld(circuit) + " items");
            edit(circuit, circuit.pos(0, 0, 0), crafter -> circuit.check(crafter.get(0).count() == 1, crafter.get(0) + " left"));
        }).run();
    }

    /// The result goes into the container in front of the crafter, with what the ingredients leave.
    @ScenarioTest(timeoutTicks = 60)
    public static void aCrafterFillsAContainer(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        circuit.at(0, () -> {
            circuit.set(0, 0, 0, "crafter[orientation=east_up]").set(1, 0, 0, "barrel");
            edit(circuit, circuit.pos(0, 0, 0), crafter -> crafter.set(4, ItemStack.of(ItemKeys.HONEY_BLOCK, 1)));
            circuit.set(-1, 0, 0, "redstone_block");
        }).at(4, () -> {
            // honey takes bottles: nothing comes out of the block alone
            circuit.check(circuit.world().barrelAt(circuit.pos(1, 0, 0)).orElseThrow().isEmpty() && inWorld(circuit) == 0, "Crafted out of nothing");
            edit(circuit, circuit.pos(0, 0, 0), crafter -> crafter.set(4, ItemStack.of(ItemKeys.IRON_BLOCK, 1)));
            circuit.set(-1, 0, 0, "air").set(-1, 0, 0, "redstone_block");
        }).at(8, () -> {
            final ItemStack stored = circuit.world().barrelAt(circuit.pos(1, 0, 0)).orElseThrow().get(0);
            circuit.check(stored.id().equals(ItemKeys.IRON_INGOT) && stored.count() == 9 && inWorld(circuit) == 0, "The barrel holds " + stored);
        }).run();
    }

    /// A comparator reads how many slots are filled or disabled.
    @ScenarioTest(timeoutTicks = 60)
    public static void aComparatorReadsTheSlotsUsed(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        circuit.at(0, () -> {
            circuit.set(0, 0, 0, "crafter[orientation=north_up]").set(0, 0, 1, "comparator[facing=north]").dust(0, 0, 2);
            edit(circuit, circuit.pos(0, 0, 0), crafter -> {
                crafter.set(0, ItemStack.of(ItemKeys.STONE, 64));
                crafter.set(1, ItemStack.of(ItemKeys.STONE, 1));
                crafter.setSlotDisabled(8, true);
            });
            CrafterBlock.contentsChanged(circuit.world(), circuit.pos(0, 0, 0));
        }).at(3, () -> circuit.expectPower(0, 0, 2, 3)).run();
    }
}
