package fr.fidorial.registrygen.task;

import fr.fidorial.registrygen.generate.BlockLightDatasetGenerator;
import org.gradle.api.DefaultTask;
import org.gradle.api.file.ConfigurableFileCollection;
import org.gradle.api.file.RegularFileProperty;
import org.gradle.api.tasks.CacheableTask;
import org.gradle.api.tasks.InputFile;
import org.gradle.api.tasks.InputFiles;
import org.gradle.api.tasks.OutputFile;
import org.gradle.api.tasks.PathSensitive;
import org.gradle.api.tasks.PathSensitivity;
import org.gradle.api.tasks.TaskAction;

import java.io.File;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Path;

/**
 * Writes how much light every block state emits and stops, from PrismarineJS's light properties. See
 * {@link BlockLightDatasetGenerator}.
 *
 * @since 0.1.0
 */
@CacheableTask
public abstract class GenerateBlockLightTask extends DefaultTask {

    /**
     * Prismarine's {@code lightProperties.json}, which older data versions do not have: the light of
     * each block then comes from the default state in {@link #getPrismarineBlocksReport()}.
     */
    @InputFiles
    @PathSensitive(PathSensitivity.NONE)
    public abstract ConfigurableFileCollection getPrismarineLightProperties();

    @InputFile
    @PathSensitive(PathSensitivity.NONE)
    public abstract RegularFileProperty getPrismarineBlocksReport();

    @OutputFile
    public abstract RegularFileProperty getBlockLightDataset();

    @TaskAction
    public void generate() {
        final Path lightProperties = getPrismarineLightProperties().getFiles().stream()
                .filter(File::isFile)
                .map(File::toPath)
                .findFirst()
                .orElse(null);
        if (lightProperties == null) {
            getLogger().warn("No lightProperties.json in this data version: every state of a block gets the light of its default state");
        }
        try {
            final int count = new BlockLightDatasetGenerator().generate(
                    lightProperties,
                    getPrismarineBlocksReport().get().getAsFile().toPath(),
                    getBlockLightDataset().get().getAsFile().toPath());
            getLogger().lifecycle("Wrote the light of {} blocks to {}", count, getBlockLightDataset().get().getAsFile());
        } catch (final IOException exception) {
            throw new UncheckedIOException("Failed to generate the block light dataset", exception);
        }
    }
}
