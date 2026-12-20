package fr.fidorial.registrygen;

import org.gradle.api.file.DirectoryProperty;
import org.gradle.api.file.RegularFileProperty;
import org.gradle.api.provider.ListProperty;
import org.gradle.api.provider.MapProperty;
import org.gradle.api.provider.Property;

/// Configuration exposed by the plugin.
///
/// @since 0.1.0
public abstract class FidorialRegistryGeneratorExtension {

    /// Minecraft version to resolve from Mojang's official version manifest.
    public abstract Property<String> getMinecraftVersion();

    /// Persistent workspace root. Defaults to `build/working`.
    public abstract DirectoryProperty getWorkingDirectory();

    /// Final generated Java source root.
    public abstract DirectoryProperty getGeneratedSourcesDirectory();

    /// Package used for generated classes.
    public abstract Property<String> getGeneratedPackage();

    /// Subpackage used for generated registry keys.
    public abstract Property<String> getRegistryKeysPackage();

    /// Subpackage used for generated registry data.
    public abstract Property<String> getRegistryDataPackage();

    /// Registries whose network IDs the client hard-codes, emitted as `FrozenRegistries`
    /// in `protocol_id` order.
    public abstract ListProperty<String> getFrozenRegistries();

    /// Registry identifier to generated class name.
    /// Example: `minecraft:entity_type -> EntityTypes`.
    public abstract MapProperty<String, String> getRegistries();

    /// Registries emitted as raw protocol ID constants instead of typed keys, such as
    /// `minecraft:entity_type -> EntityTypeIds`. Defaults to none.
    public abstract ListProperty<String> getProtocolIdRegistries();

    /// Package of the API's `RegistryKey`; marker interfaces live in its `.data`
    /// subpackage. Defaults to `fr.fidorial.registry`.
    public abstract Property<String> getApiRegistryPackage();

    /// Package receiving `RegistryValues`, the server-side values of every registry that
    /// has no bound API type. Leave unset to skip it.
    public abstract Property<String> getRegistryValuesPackage();

    /// Directory receiving the runtime registry dataset: `registries_frozen.json`
    /// and `registries_dynamic.json`, holding the protocol-ordered entries and the
    /// tags of every registry that reaches the client.
    public abstract DirectoryProperty getRegistriesDatasetDirectory();

    /// Whether the `generatePacketCatalogs` task should be registered.
    public abstract Property<Boolean> getGeneratePacketCatalogs();

    /// Whether the `generateBlockStates` task should be registered.
    public abstract Property<Boolean> getGenerateBlockStates();

    /// Whether the `generateBlockProperties` task should be registered.
    public abstract Property<Boolean> getGenerateBlockProperties();

    /// Where the `generateRecipes` task writes the vanilla recipe dataset. The task only
    /// runs when this is set, and needs `"--server"` among the data generator arguments.
    public abstract RegularFileProperty getRecipesDataset();

    /// Where the `generateBlockCollision` task writes the collision shape of every block
    /// state. The task only runs when this and [#getPrismarineMinecraftData()] are set.
    public abstract RegularFileProperty getBlockCollisionDataset();

    /// Where the `generateBlockLight` task writes how much light every block state emits and
    /// stops. The task only runs when this and [#getPrismarineMinecraftData()] are set.
    public abstract RegularFileProperty getBlockLightDataset();

    /// Where the `generateLootTables` task writes the vanilla loot table dataset. The task
    /// only runs when this is set, and needs `"--server"` among the data generator arguments.
    public abstract RegularFileProperty getLootTablesDataset();

    /// Where the `generateWorldgen` task writes the world generation dataset: noises, density functions,
    /// noise settings, material rules, carvers, features and biome parameters. The task only runs when this is
    /// set, and needs both `"--server"` and `"--reports"` among the data generator arguments.
    public abstract RegularFileProperty getWorldgenDataset();

    /// Where the `generateBlockMining` task writes block hardness and tool rules. The task
    /// only runs when this and [#getPrismarineMinecraftData()] are set.
    public abstract RegularFileProperty getBlockMiningDataset();

    /// Where the `generateItemCombat` task writes the default combat components of every
    /// item. The task only runs when this is set, and needs `"--reports"` among the data
    /// generator arguments.
    public abstract RegularFileProperty getItemCombatDataset();

    /// Where the `generateItemDispense` task writes the default dispense behaviour of every
    /// item. The task only runs when this is set, and needs `"--reports"` among the data
    /// generator arguments.
    public abstract RegularFileProperty getItemDispenseDataset();

    /// Where the `generateBlockSupport` task writes, for each block state, whether it conducts
    /// redstone power and which faces hold other blocks. The task only runs when this and
    /// [#getPrismarineMinecraftData()] are set, and needs `"--server"` among the data
    /// generator arguments for the block tags.
    public abstract RegularFileProperty getBlockSupportDataset();

    /// Where the `generateBlockItems` task writes which block each item places. The task only
    /// runs when this is set, and needs `"--reports"` and `"--server"` among the data
    /// generator arguments.
    public abstract RegularFileProperty getBlockItemsDataset();

    /// Additional arguments passed to Mojang's data generator.
    public abstract ListProperty<String> getDataGeneratorArguments();

    /// Whether to generate the central `RegistryKey` class.
    ///
    /// Defaults to `true`. Set this to `false` if you supply
    /// your own `RegistryKey` type, or only generate protocol-ID-only
    /// registries that don't need typed keys.
    public abstract Property<Boolean> getGenerateRegistryKey();

    /// Fully qualified name of the generated registry key class. Defaults to
    /// `<generatedPackage>.RegistryKey`, the API's own record; any other name generates a
    /// class holding `RegistryKey` constants instead, such as the server's
    /// `ServerRegistryKey`.
    public abstract Property<String> getRegistryKeyClass();

    /// Whether to also generate the keys of the [server-only registries][fr.fidorial.registrygen.model.SupportedRegistries#SERVER_ONLY]. Defaults to `false`.
    public abstract Property<Boolean> getServerOnlyRegistries();

    /// Optional PrismarineJS `minecraft-data` version directory (e.g. `"26.1"`),
    /// used to source data that Mojang's own reports don't expose.
    ///
    /// Leave unset to skip Prismarine enrichment entirely
    public abstract Property<String> getPrismarineMinecraftData();

    /// Repository hosting `minecraft-data`, as `owner/name`. Set this to
    /// a fork when a version isn't available upstream yet.
    ///
    /// Defaults to `"PrismarineJS/minecraft-data"`.
    public abstract Property<String> getPrismarineDataRepository();

    /// Git ref (branch, tag or commit SHA) of [#getPrismarineDataRepository()] to pull
    /// [#getPrismarineMinecraftData()] from. Defaults to `"master"`.
    public abstract Property<String> getPrismarineDataRef();
}
