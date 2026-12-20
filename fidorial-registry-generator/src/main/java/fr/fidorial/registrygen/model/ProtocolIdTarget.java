package fr.fidorial.registrygen.model;

import java.util.Objects;

/// Describes a registry whose entries must be exposed as raw network
/// (protocol) identifiers instead of, or in addition to, typed keys.
///
/// Some registries are never manipulated as `TypedKey` instances by the
/// server: they only ever appear on the wire as a `VarInt`. The
/// `minecraft:command_argument_type` registry is one such case, and
/// `minecraft:block_entity_type` is another — the
/// `level_chunk_with_light` packet writes the block entity type as a bare
/// protocol ID.
///
/// @param registryIdentifier  namespaced registry identifier, e.g. `minecraft:block_entity_type`
/// @param packageName         package of the generated constant holder
/// @param className           simple name of the generated constant holder
/// @param constantSuffix      suffix appended to every generated constant name
/// @param valueKind           the type of the protocol value
/// @param classJavadoc        the javadoc for the generated class
/// @param registryDescription the registry description
/// @since 0.1.0
public record ProtocolIdTarget(String registryIdentifier,
                               String packageName,
                               String className,
                               String constantSuffix,
                               ProtocolIdValueKind valueKind,
                               String classJavadoc,
                               String registryDescription) {

    public ProtocolIdTarget {

        Objects.requireNonNull(registryIdentifier, "The registry identifier of a protocol ID target must not be null");
        Objects.requireNonNull(packageName, "The package name of a protocol ID target must not be null");
        Objects.requireNonNull(className, "The class name of a protocol ID target must not be null");
        Objects.requireNonNull(constantSuffix, "The constant suffix of a protocol ID target must not be null");
        Objects.requireNonNull(valueKind, "The value kind of a protocol ID target must not be null");

        if (registryIdentifier.isBlank()) {
            throw new IllegalArgumentException("Protocol ID target registry identifier cannot be blank.");
        }

        if (packageName.isBlank()) {
            throw new IllegalArgumentException("Protocol ID target package cannot be blank.");
        }

        if (className.isBlank()) {
            throw new IllegalArgumentException("Protocol ID target class name cannot be blank.");
        }
    }
}
