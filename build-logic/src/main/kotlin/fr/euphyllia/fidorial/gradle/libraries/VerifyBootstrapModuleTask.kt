package fr.euphyllia.fidorial.gradle.libraries

import org.gradle.api.DefaultTask
import org.gradle.api.GradleException
import org.gradle.api.file.ConfigurableFileCollection
import org.gradle.api.file.FileCollection
import org.gradle.api.file.ProjectLayout
import org.gradle.api.file.RegularFileProperty
import org.gradle.api.tasks.CacheableTask
import org.gradle.api.tasks.Classpath
import org.gradle.api.tasks.OutputFile
import org.gradle.api.tasks.TaskAction
import java.lang.module.Configuration
import java.lang.module.ModuleDescriptor
import java.lang.module.ModuleFinder
import javax.inject.Inject

/**
 * Verifies that the bootstrap's `module-info` contains the required JDK modules for the server to boot.
 * Does not take into account libraries using automatic modules, as they don't declare any `requires`.
 */
@CacheableTask
abstract class VerifyBootstrapModuleTask : DefaultTask() {

    @get:Inject
    abstract val layout: ProjectLayout

    @get:Classpath
    abstract val layer: ConfigurableFileCollection

    @get:Classpath
    abstract val bootstrap: ConfigurableFileCollection

    @get:OutputFile
    abstract val report: RegularFileProperty

    init {
        report.convention(layout.buildDirectory.file("reports/verify-bootstrap.txt"))
    }

    @TaskAction
    fun verify() {
        val system = ModuleFinder.ofSystem()
        val bootstrapModule = descriptors(bootstrap).single()
        val bootLayer = Configuration.empty()
            .resolveAndBind(system, ModuleFinder.of(), jdkRequires(bootstrapModule, system))
            .modules()
            .map { it.name() }
            .toSortedSet()

        val missing = sortedMapOf<String, MutableList<String>>()
        for (module in descriptors(layer)) {
            for (required in jdkRequires(module, system)) {
                if (required !in bootLayer) {
                    missing.getOrPut(required) { mutableListOf() } += module.name()
                }
            }
        }

        if (missing.isNotEmpty()) {
            val lines = missing.map { (required, users) -> "    requires $required; (needed by ${users.joinToString()})" }
            throw GradleException("${bootstrapModule.name()} is missing JDK modules the server layer needs:\n" + lines.joinToString("\n"))
        }

        report.get().asFile.writeText(bootLayer.joinToString("\n", postfix = "\n"))
    }

    private fun descriptors(files: FileCollection): List<ModuleDescriptor> =
        ModuleFinder.of(*files.map { it.toPath() }.toTypedArray()).findAll().map { it.descriptor() }

    private fun jdkRequires(module: ModuleDescriptor, system: ModuleFinder): List<String> =
        module.requires()
            .filter { ModuleDescriptor.Requires.Modifier.STATIC !in it.modifiers() }
            .map { it.name() }
            .filter { system.find(it).isPresent }
}
