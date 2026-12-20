package fr.fidorial.registrygen.model;

import java.util.Objects;

/// Represents the definition for a specific type of registry.
/// A registry type is described using an identifier, a type name,
/// the name of the class responsible for handling keys associated with the registry,
/// how the registry reaches the client, and optionally an existing API type its values use.
///
/// @param boundType fully qualified API type of the values, or empty to generate a marker interface
/// @since 0.1.0
public record RegistryTypeDefinition(String identifier, String typeName, String keysClassName, String packageSuffix,
                                     RegistrySync sync, String boundType) {

    public RegistryTypeDefinition {
        Objects.requireNonNull(identifier, "The identifier of a registry type definition must not be null");
        Objects.requireNonNull(typeName, "The type name of a registry type definition must not be null");
        Objects.requireNonNull(keysClassName, "The keys class name of a registry type definition must not be null");
        Objects.requireNonNull(packageSuffix, "The package suffix of a registry type definition must not be null");
        Objects.requireNonNull(sync, "The sync of a registry type definition must not be null");
        Objects.requireNonNull(boundType, "The bound type of a registry type definition must not be null");
    }

    public RegistryTypeDefinition(final String identifier, final String typeName, final String keysClassName) {
        this(identifier, typeName, keysClassName, "", RegistrySync.NONE, "");
    }

    public static RegistryTypeDefinition parse(final String identifier, final String qualifiedTypeName) {
        return parse(identifier, qualifiedTypeName, RegistrySync.NONE);
    }

    public static RegistryTypeDefinition parse(final String identifier,
                                               final String qualifiedTypeName,
                                               final RegistrySync sync) {

        Objects.requireNonNull(identifier, "The identifier passed to RegistryTypeDefinition.parse() must not be null");
        Objects.requireNonNull(qualifiedTypeName, "The qualified type name passed to RegistryTypeDefinition.parse() must not be null");
        Objects.requireNonNull(sync, "The sync passed to RegistryTypeDefinition.parse() must not be null");

        final int lastDot = qualifiedTypeName.lastIndexOf('.');
        final String typeName = lastDot < 0 ? qualifiedTypeName : qualifiedTypeName.substring(lastDot + 1);
        final String packageSuffix = lastDot < 0 ? "" : qualifiedTypeName.substring(0, lastDot);

        return new RegistryTypeDefinition(identifier, typeName, typeName + "Keys", packageSuffix, sync, "");
    }

    /// {@return a copy whose values use `type` instead of a generated marker interface}
    ///
    /// @param type fully qualified name of an existing API type
    public RegistryTypeDefinition bind(final String type) {
        Objects.requireNonNull(type, "The type passed to RegistryTypeDefinition.bind() must not be null");
        return new RegistryTypeDefinition(identifier, typeName, keysClassName, packageSuffix, sync, type);
    }

    public boolean isBound() {
        return !boundType.isEmpty();
    }

    /// {@return the fully qualified type of the registry values: the bound type, or the marker interface}
    ///
    /// @param baseDataPackage base package of the generated marker interfaces
    public String valueType(final String baseDataPackage) {
        return isBound() ? boundType : dataPackage(baseDataPackage) + "." + typeName;
    }

    /// {@return the name of the generated tag keys class, such as `BiomeTagKeys`}
    public String tagKeysClassName() {
        return typeName + "TagKeys";
    }

    public String path() {
        final int separator = identifier.indexOf(':');
        return separator >= 0 ? identifier.substring(separator + 1) : identifier;
    }

    public String dataPackage(final String baseDataPackage) {
        return packageSuffix.isEmpty() ? baseDataPackage : baseDataPackage + "." + packageSuffix;
    }

    public String keysPackage(final String baseKeysPackage) {
        return packageSuffix.isEmpty() ? baseKeysPackage : baseKeysPackage + "." + packageSuffix;
    }
}
