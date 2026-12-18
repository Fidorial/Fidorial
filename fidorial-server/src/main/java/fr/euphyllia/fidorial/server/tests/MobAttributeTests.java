package fr.euphyllia.fidorial.server.tests;

import fr.euphyllia.fidorial.server.entity.mob.MobAttribute;
import fr.fidorial.testing.ScenarioTestHelper;
import fr.fidorial.testing.annotation.ScenarioTest;
import net.kyori.adventure.key.Key;
import net.kyori.adventure.nbt.CompoundBinaryTag;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/**
 * The attributes of mobs, as other threads read them.
 */
@SuppressWarnings("unused")
public final class MobAttributeTests {

    private static final long READ_NANOS = TimeUnit.MILLISECONDS.toNanos(200);

    private MobAttributeTests() {
    }

    @ScenarioTest(timeoutTicks = 40)
    public static void anAttributeIsReadWhileItsModifiersChange(final ScenarioTestHelper helper) {
        final MobAttribute attribute = new MobAttribute(Key.key("follow_range"), 16.0);
        final Key[] modifiers = new Key[8];
        for (int index = 0; index < modifiers.length; index++) {
            modifiers[index] = Key.key("fidorial", "test_" + index);
        }
        helper.sequence()
                .execute(() -> {
                    final AtomicBoolean done = new AtomicBoolean();
                    // the thread owning the mob adds and removes modifiers while saving reads them
                    final Thread owner = Thread.ofPlatform().start(() -> {
                        for (int turn = 0; !done.get(); turn++) {
                            attribute.put(modifiers[turn & 7], 1.0, MobAttribute.Operation.ADD_VALUE);
                            attribute.remove(modifiers[(turn + 4) & 7]);
                        }
                    });
                    RuntimeException failure = null;
                    final long until = System.nanoTime() + READ_NANOS;
                    try {
                        while (failure == null && System.nanoTime() < until) {
                            try {
                                MobAttribute.save(CompoundBinaryTag.builder(), attribute);
                                attribute.value();
                            } catch (final RuntimeException exception) {
                                failure = exception;
                            }
                        }
                    } finally {
                        done.set(true);
                        try {
                            owner.join();
                        } catch (final InterruptedException exception) {
                            Thread.currentThread().interrupt();
                        }
                    }
                    helper.assertTrue(failure == null, "Reading an attribute while its modifiers change should not fail, got " + failure);
                })
                .build();
    }
}
