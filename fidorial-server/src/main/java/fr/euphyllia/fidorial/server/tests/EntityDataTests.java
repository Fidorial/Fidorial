package fr.euphyllia.fidorial.server.tests;

import fr.euphyllia.fidorial.server.entity.AbstractEntity;
import fr.euphyllia.fidorial.server.entity.EntityTypes;
import fr.euphyllia.fidorial.server.entity.mob.AbstractMob;
import fr.euphyllia.fidorial.server.entity.mob.creature.cow.MooshroomEntity;
import fr.euphyllia.fidorial.server.world.entity.AnvilEntitySerializer;
import fr.euphyllia.fidorial.server.world.storage.util.BinaryTags;
import fr.fidorial.math.Position;
import fr.fidorial.testing.ScenarioTestHelper;
import fr.fidorial.testing.annotation.ScenarioTest;
import fr.fidorial.world.World;
import net.kyori.adventure.nbt.BinaryTag;
import net.kyori.adventure.nbt.CompoundBinaryTag;
import net.kyori.adventure.nbt.ListBinaryTag;
import net.kyori.adventure.nbt.StringBinaryTag;

import java.util.List;

import static fr.euphyllia.fidorial.server.tests.BlockTestSupport.Y;
import static fr.euphyllia.fidorial.server.tests.BlockTestSupport.load;
import static fr.euphyllia.fidorial.server.tests.BlockTestSupport.server;

/// What the data of an entity holds that the server does not manage, such as the name of a mob: it is saved again as
/// it was, so that a world does not lose it.
@SuppressWarnings("unused")
public final class EntityDataTests {

    private static final AnvilEntitySerializer SERIALIZER = new AnvilEntitySerializer();
    private static final String NAME = "CustomName";

    private EntityDataTests() {
    }

    @ScenarioTest
    public static void whatIsNotManagedIsSavedAsItWas(final ScenarioTestHelper helper) {
        final CompoundBinaryTag villager = entity("minecraft:villager")
                .putString(NAME, "Marguerite")
                .put("Offers", CompoundBinaryTag.builder().put("Recipes", ListBinaryTag.builder().add(item("minecraft:bread")).build()).build())
                .put("Passengers", ListBinaryTag.builder().add(entity("minecraft:chicken")).build());
        final CompoundBinaryTag saved = SERIALIZER.toNbt(read(helper, villager));
        for (final String name : List.of(NAME, "Offers", "Passengers")) {
            helper.assertTrue(villager.get(name).equals(saved.get(name)), name + " should be saved as it was, not as " + saved.get(name));
        }
    }

    /// The server manages only some of the attributes of a mob, and some slots of its equipment.
    @ScenarioTest
    public static void whatIsManagedInPartKeepsTheRest(final ScenarioTestHelper helper) {
        final CompoundBinaryTag helmet = item("minecraft:iron_helmet");
        final CompoundBinaryTag scale = attribute("minecraft:scale", 3.0);
        final CompoundBinaryTag frostbite = entity("minecraft:frostbite")
                .put("equipment", CompoundBinaryTag.builder().put("mainhand", item("minecraft:ice_ball")).put("head", helmet).build())
                .put("attributes", ListBinaryTag.builder().add(attribute("minecraft:follow_range", 20.0)).add(scale).build());
        final CompoundBinaryTag saved = SERIALIZER.toNbt(read(helper, frostbite));

        final CompoundBinaryTag equipment = saved.getCompound("equipment");
        helper.assertTrue(helmet.equals(equipment.get("head")) && equipment.contains("mainhand"),
                "The helmet should be saved with the ice ball, got " + equipment.keySet());
        final List<BinaryTag> attributes = saved.getList("attributes").stream().toList();
        helper.assertTrue(attributes.contains(scale), "The attribute the server does not manage should be saved, got " + attributes);
        helper.assertTrue(attributes.stream().filter(attribute -> id(attribute).equals("minecraft:follow_range")).count() == 1,
                "The attribute the server manages should be saved once, got " + attributes);
    }

    /// The data an entity was read from does not bring back what it no longer has.
    @ScenarioTest
    public static void whatIsManagedDoesNotComeBack(final ScenarioTestHelper helper) {
        final AbstractMob cow = (AbstractMob) read(helper, entity("minecraft:cow")
                .putBoolean("PersistenceRequired", true)
                .putDouble("fall_distance", 20.0));
        helper.assertTrue(SERIALIZER.toNbt(cow).getBoolean("PersistenceRequired"), "The cow should be saved as it is, persistent");
        cow.setPersistenceRequired(false);
        final CompoundBinaryTag saved = SERIALIZER.toNbt(cow);
        helper.assertFalse(saved.contains("PersistenceRequired"), "The cow should no longer be saved as persistent");
        helper.assertTrue(saved.getDouble("fall_distance") == 0.0, "The cow should no longer be saved as falling");
    }

    @ScenarioTest(timeoutTicks = 100)
    public static void aMobTurningIntoAnotherKeepsWhatIsNotManaged(final ScenarioTestHelper helper) {
        final World world = helper.world();
        load(world, Position.block(0, Y, 0));
        final MooshroomEntity mooshroom = (MooshroomEntity) read(helper, entity("minecraft:mooshroom").putString(NAME, "Marguerite"));
        helper.sequence()
                .execute(() -> {
                    server().entities().spawn(mooshroom);
                    mooshroom.shear();
                })
                .waitUntil(() -> world.entities().stream().anyMatch(entity -> entity.type() == EntityTypes.COW
                                && SERIALIZER.toNbt((AbstractEntity) entity).getString(NAME).equals("Marguerite")),
                        "The cow a mooshroom is sheared into should keep its name")
                .build();
    }

    private static AbstractEntity read(final ScenarioTestHelper helper, final CompoundBinaryTag data) {
        final AbstractEntity entity = SERIALIZER.fromNbt(data, helper.world(), server().entities().ids()::allocate);
        if (entity == null) throw new IllegalStateException("The server does not have the entity " + id(data));
        return entity;
    }

    private static CompoundBinaryTag entity(final String id) {
        return CompoundBinaryTag.builder().putString("id", id).put("Pos", BinaryTags.doubleList(8.5, Y, 8.5)).build();
    }

    private static CompoundBinaryTag item(final String id) {
        return CompoundBinaryTag.builder().putString("id", id).putInt("count", 1).build();
    }

    private static CompoundBinaryTag attribute(final String id, final double base) {
        return CompoundBinaryTag.builder().putString("id", id).putDouble("base", base).build();
    }

    private static String id(final BinaryTag tag) {
        return tag instanceof final CompoundBinaryTag compound && compound.get("id") instanceof final StringBinaryTag id ? id.value() : "";
    }
}
