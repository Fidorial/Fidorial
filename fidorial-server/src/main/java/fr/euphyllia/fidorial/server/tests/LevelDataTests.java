package fr.euphyllia.fidorial.server.tests;

import fr.euphyllia.fidorial.server.world.storage.LevelData;
import fr.fidorial.testing.ScenarioTestHelper;
import fr.fidorial.testing.annotation.ScenarioTest;
import net.kyori.adventure.bossbar.BossBar;
import net.kyori.adventure.key.Key;
import net.kyori.adventure.text.Component;
import org.jspecify.annotations.Nullable;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Stream;

/// How the data of a level is saved.
@SuppressWarnings("unused")
public final class LevelDataTests {

    private static final int WRITERS = 4;
    private static final int ROUNDS = 40;

    private LevelDataTests() {
    }

    @ScenarioTest(timeoutTicks = 200)
    public static void levelDataIsWrittenBySeveralThreadsAtOnce(final ScenarioTestHelper helper) {
        helper.sequence()
                .execute(() -> {
                    final Path directory;
                    try {
                        directory = Files.createTempDirectory("fidorial-level-data");
                    } catch (final IOException exception) {
                        throw new UncheckedIOException(exception);
                    }
                    final Path levelDat = directory.resolve("level.dat");
                    final LevelData data = new LevelData();
                    final AtomicReference<@Nullable Throwable> failure = new AtomicReference<>();
                    final List<Thread> writers = new ArrayList<>();
                    for (int writer = 0; writer < WRITERS; writer++) {
                        final Key dimension = Key.key("fidorial", "dimension_" + writer);
                        writers.add(Thread.ofPlatform().start(() -> {
                            try {
                                for (int round = 0; round < ROUNDS; round++) {
                                    data.setWorldTime(dimension, round, round, true);
                                    data.putBossBar(Key.key("fidorial", dimension.value() + "_" + round), new LevelData.BossBarData(
                                            Component.text(round), round, ROUNDS, BossBar.Color.RED, BossBar.Overlay.PROGRESS,
                                            Set.of(), true, Set.of()));
                                    data.write(directory, levelDat);
                                }
                            } catch (final IOException | RuntimeException exception) {
                                failure.compareAndSet(null, exception);
                            }
                        }));
                    }
                    for (final Thread writer : writers) {
                        try {
                            writer.join();
                        } catch (final InterruptedException exception) {
                            Thread.currentThread().interrupt();
                        }
                    }
                    helper.assertTrue(failure.get() == null, "Writing the level data from several threads should not fail, got " + failure.get());
                    final LevelData read;
                    try {
                        read = LevelData.read(directory, levelDat);
                    } catch (final IOException exception) {
                        helper.fail("The level data written from several threads should read back, got " + exception);
                        return;
                    }
                    helper.assertTrue(read.versionHistory.size() == 1, "Each version should be in the history once, got " + read.versionHistory);
                    for (int writer = 0; writer < WRITERS; writer++) {
                        final LevelData.@Nullable WorldTime time = read.worldTime(Key.key("fidorial", "dimension_" + writer));
                        helper.assertTrue(time != null && time.worldAge() == ROUNDS - 1,
                                "The last time of each dimension should be saved, got " + time);
                    }
                    helper.assertTrue(read.bossBars().size() == WRITERS * ROUNDS,
                            "Every boss bar should be saved, got " + read.bossBars().size());
                })
                .build();
    }

    /// A world does not open with one of its files cut short, as a crash or a full disk leaves a file that is
    /// written over.
    @ScenarioTest
    public static void aSaveLeavesThePreviousFilesAlone(final ScenarioTestHelper helper) throws IOException {
        final Path directory = Files.createTempDirectory("fidorial-level-data");
        final Path levelDat = directory.resolve("level.dat");
        final LevelData data = new LevelData();
        data.write(directory, levelDat);
        final List<Path> files;
        try (final Stream<Path> written = Files.walk(directory)) {
            files = written.filter(Files::isRegularFile).toList();
        }
        helper.assertTrue(files.contains(levelDat) && files.contains(directory.resolve(LevelData.WORLD_GEN_SETTINGS_PATH)),
                "The level data and the seed should be written, got " + files);
        for (final Path file : files) {
            // a second name for the file as it is: both stay the same file if it is written over
            Files.createLink(previous(file), file);
        }
        data.write(directory, levelDat);
        for (final Path file : files) {
            helper.assertFalse(Files.isSameFile(previous(file), file), file.getFileName() + " should be replaced, not written over");
        }
    }

    private static Path previous(final Path file) {
        return file.resolveSibling(file.getFileName() + ".previous");
    }
}
