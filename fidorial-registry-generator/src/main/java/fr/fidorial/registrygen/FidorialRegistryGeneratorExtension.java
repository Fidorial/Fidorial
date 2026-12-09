package fr.fidorial.registrygen;

import org.gradle.api.file.DirectoryProperty;
import org.gradle.api.file.RegularFileProperty;
import org.gradle.api.provider.ListProperty;
import org.gradle.api.provider.MapProperty;
import org.gradle.api.provider.Property;

/**
 * Configuration exposed by the plugin.
 *
 * @since 0.1.0
 */
public abstract class FidorialRegistryGeneratorExtension {

    /**
     * Minecraft version to resolve from Mojang's official version manifest.
     */
    public abstract Property<String> getMinecraftVersion();

    /**
     * Persistent workspace root. Defaults to {@code build/working}.
     */
    public abstract DirectoryProperty getWorkingDirectory();

    /**
     * Final generated Java source root.
     */
    public abstract DirectoryProperty getGeneratedSourcesDirectory();

    /**
     * Package used for generated classes.
     */
    public abstract Property<String> getGeneratedPackage();

    /**
     * Subpackage used for generated registry keys.
     */
    public abstract Property<String> getRegistryKeysPackage();

    /**
     * Subpackage used for generated registry data.
     */
    public abstract Property<String> getRegistryDataPackage();

    /**
     * Registries whose network IDs the client hard-codes, emitted as {@code FrozenRegistries}
     * in {@code protocol_id} order.
     */
    public abstract ListProperty<String> getFrozenRegistries();

    /**
     * Registry identifier to generated class name.
     * Example: {@code minecraft:entity_type -> EntityTypes}.
     */
    public abstract MapProperty<String, String> getRegistries();

    /**
     * Registries emitted as raw protocol ID constants instead of typed keys, such as
     * {@code minecraft:entity_type -> EntityTypeIds}. Defaults to none.
     */
    public abstract ListProperty<String> getProtocolIdRegistries();

    /**
     * Package of the API's {@code RegistryKey}; marker interfaces live in its {@code .data}
     * subpackage. Defaults to {@code fr.fidorial.registry}.
     */
    public abstract Property<String> getApiRegistryPackage();

    /**
     * Package receiving {@code RegistryValues}, the server-side values of every registry that
     * has no bound API type. Leave unset to skip it.
     */
    public abstract Property<String> getRegistryValuesPackage();

    /**
     * Directory receiving the runtime registry dataset: {@code registries_frozen.json}
     * and {@code registries_dynamic.json}, holding the protocol-ordered entries and the
     * tags of every registry that reaches the client.
     */
    public abstract DirectoryProperty getRegistriesDatasetDirectory();

    /**
     * Whether the {@code generatePacketCatalogs} task should be registered.
     */
    public abstract Property<Boolean> getGeneratePacketCatalogs();

    /**
     * Whether the {@code generateBlockStates} task should be registered.
     */
    public abstract Property<Boolean> getGenerateBlockStates();

    /**
     * Whether the {@code generateBlockProperties} task should be registered.
     */
    public abstract Property<Boolean> getGenerateBlockProperties();

    /**
     * Where the {@code generateRecipes} task writes the vanilla recipe dataset. The task only
     * runs when this is set, and needs {@code "--server"} among the data generator arguments.
     */
    public abstract RegularFileProperty getRecipesDataset();

    /**
     * Where the {@code generateBlockCollision} task writes the collision shape of every block
     * state. The task only runs when this and {@link #getPrismarineMinecraftData()} are set.
     */
    public abstract RegularFileProperty getBlockCollisionDataset();

    /**
     * Where the {@code generateBlockLight} task writes how much light every block state emits and
     * stops. The task only runs when this and {@link #getPrismarineMinecraftData()} are set.
     */
    public abstract RegularFileProperty getBlockLightDataset();

    /**
     * Where the {@code generateLootTables} task writes the vanilla loot table dataset. The task
     * only runs when this is set, and needs {@code "--server"} among the data generator arguments.
     */
    public abstract RegularFileProperty getLootTablesDataset();

    /**
     * Where the {@code generateWorldgen} task writes the world generation dataset: noises, density functions,
     * noise settings, material rules, carvers, features and biome parameters. The task only runs when this is
     * set, and needs both {@code "--server"} and {@code "--reports"} among the data generator arguments.
     */
    public abstract RegularFileProperty getWorldgenDataset();

    /**
     * Where the {@code generateBlockMining} task writes block hardness and tool rules. The task
     * only runs when this and {@link #getPrismarineMinecraftData()} are set.
     */
    public abstract RegularFileProperty getBlockMiningDataset();

    /**
     * Where the {@code generateItemCombat} task writes the default combat components of every
     * item. The task only runs when this is set, and needs {@code "--reports"} among the data
     * generator arguments.
     */
    public abstract RegularFileProperty getItemCombatDataset();

    /**
     * Where the {@code generateItemDispense} task writes the default dispense behaviour of every
     * item. The task only runs when this is set, and needs {@code "--reports"} among the data
     * generator arguments.
     */
    public abstract RegularFileProperty getItemDispenseDataset();

    /**
     * Where the {@code generateBlockSupport} task writes, for each block state, whether it conducts
     * redstone power and which faces hold other blocks. The task only runs when this and
     * {@link #getPrismarineMinecraftData()} are set, and needs {@code "--server"} among the data
     * generator arguments for the block tags.
     */
    public abstract RegularFileProperty getBlockSupportDataset();

    /**
     * Where the {@code generateBlockItems} task writes which block each item places. The task only
     * runs when this is set, and needs {@code "--reports"} and {@code "--server"} among the data
     * generator arguments.
     */
    public abstract RegularFileProperty getBlockItemsDataset();

    /**
     * Additional arguments passed to Mojang's data generator.
     */
    public abstract ListProperty<String> getDataGeneratorArguments();

    /**
     * Whether to generate the central {@code RegistryKey} class.
     *
     * <p>Defaults to {@code true}. Set this to {@code false} if you supply
     * your own {@code RegistryKey} type, or only generate protocol-ID-only
     * registries that don't need typed keys.</p>
     */
    public abstract Property<Boolean> getGenerateRegistryKey();

    /**
     * Fully qualified name of the generated registry key class. Defaults to
     * {@code <generatedPackage>.RegistryKey}, the API's own record; any other name generates a
     * class holding {@code RegistryKey} constants instead, such as the server's
     * {@code ServerRegistryKey}.
     */
    public abstract Property<String> getRegistryKeyClass();

    /**
     * Whether to also generate the keys of the {@linkplain fr.fidorial.registrygen.model.SupportedRegistries#SERVER_ONLY
     * server-only registries}. Defaults to {@code false}.
     */
    public abstract Property<Boolean> getServerOnlyRegistries();

    /**
     * Optional PrismarineJS {@code minecraft-data} version directory (e.g. {@code "26.1"}),
     * used to source data that Mojang's own reports don't expose.
     *
     * <p>Leave unset to skip Prismarine enrichment entirely
     */
    public abstract Property<String> getPrismarineMinecraftData();

    /**
     * Repository hosting {@code minecraft-data}, as {@code owner/name}. Set this to
     * a fork when a version isn't available upstream yet.
     *
     * <p>Defaults to {@code "PrismarineJS/minecraft-data"}.</p>
     */
    public abstract Property<String> getPrismarineDataRepository();

    /**
     * Git ref (branch, tag or commit SHA) of {@link #getPrismarineDataRepository()} to pull
     * {@link #getPrismarineMinecraftData()} from. Defaults to {@code "master"}.
     */
    public abstract Property<String> getPrismarineDataRef();
}
