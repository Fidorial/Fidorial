package fr.euphyllia.fidorial.gradle.libraries

import org.gradle.api.artifacts.ArtifactCollection
import org.gradle.api.artifacts.component.ComponentArtifactIdentifier
import org.gradle.api.file.ConfigurableFileCollection
import org.gradle.api.model.ObjectFactory
import org.gradle.api.provider.MapProperty
import org.gradle.api.provider.Provider
import org.gradle.api.tasks.Classpath
import org.gradle.api.tasks.Input
import org.gradle.api.tasks.Internal
import java.io.File
import javax.inject.Inject

abstract class ResolvedLibrariesList @Inject constructor(
    objects: ObjectFactory,
) {

    @get:Internal
    abstract val filesByIdentifier: MapProperty<ComponentArtifactIdentifier, File>

    @get:Classpath
    val contents: ConfigurableFileCollection = objects.fileCollection()

    @get:Input
    val identifiers: Provider<List<String>> =
        filesByIdentifier.map { files -> files.keys.map { it.displayName }.sorted() }

    fun setFrom(artifacts: Provider<ArtifactCollection>) {
        contents.setFrom(artifacts.map { it.artifactFiles })

        filesByIdentifier.set(
            artifacts.flatMap { collection ->
                collection.resolvedArtifacts.map { resolvedArtifacts ->
                    resolvedArtifacts.associate { result ->
                        result.id to result.file
                    }
                }
            },
        )
    }

    fun artifacts(): List<Artifact> {
        return filesByIdentifier.get()
            .toSortedMap(compareBy { it.displayName })
            .map { (identifier, file) ->
                Artifact(identifier, file)
            }
    }

    data class Artifact(
        val identifier: ComponentArtifactIdentifier,
        val file: File,
    )
}
