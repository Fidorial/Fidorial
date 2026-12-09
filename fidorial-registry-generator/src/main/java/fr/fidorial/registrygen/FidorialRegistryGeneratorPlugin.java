package fr.fidorial.registrygen;

import fr.fidorial.registrygen.task.DownloadPrismarineDataTask;
import fr.fidorial.registrygen.task.GenerateBlockCollisionTask;
import fr.fidorial.registrygen.task.GenerateBlockLightTask;
import fr.fidorial.registrygen.task.GenerateBlockEntityTypeBlocksTask;
import fr.fidorial.registrygen.task.DownloadServerJarTask;
import fr.fidorial.registrygen.task.GenerateBlockItemsTask;
import fr.fidorial.registrygen.task.GenerateBlockMiningTask;
import fr.fidorial.registrygen.task.GenerateBlockPropertiesTask;
import fr.fidorial.registrygen.task.GenerateItemCombatTask;
import fr.fidorial.registrygen.task.GenerateBlockStatesTask;
import fr.fidorial.registrygen.task.GenerateBlockSupportTask;
import fr.fidorial.registrygen.task.GenerateEntityPropertiesTask;
import fr.fidorial.registrygen.task.GenerateEntityTypesTask;
import fr.fidorial.registrygen.task.GenerateFrozenRegistriesTask;
import fr.fidorial.registrygen.task.GenerateItemDispenseTask;
import fr.fidorial.registrygen.task.GenerateItemPropertiesTask;
import fr.fidorial.registrygen.task.GenerateLootTablesTask;
import fr.fidorial.registrygen.task.GeneratePacketsTask;
import fr.fidorial.registrygen.task.GenerateRecipesTask;
import fr.fidorial.registrygen.task.GenerateRegistriesTask;
import fr.fidorial.registrygen.task.GenerateRegistryValuesTask;
import fr.fidorial.registrygen.model.RegistrySync;
import fr.fidorial.registrygen.model.RegistryTypeDefinition;
import fr.fidorial.registrygen.model.SupportedRegistries;
import fr.fidorial.registrygen.task.GenerateReportsTask;
import fr.fidorial.registrygen.task.GenerateWorldgenTask;
import org.gradle.api.Plugin;
import org.gradle.api.Project;
import org.gradle.api.file.Directory;
import org.gradle.api.plugins.JavaPluginExtension;
import org.gradle.api.provider.Provider;
import org.gradle.api.tasks.TaskProvider;
import org.gradle.jvm.toolchain.JavaLanguageVersion;
import org.gradle.jvm.toolchain.JavaLauncher;
import org.gradle.jvm.toolchain.JavaToolchainService;

import javax.inject.Inject;
import java.util.List;
import java.util.Map;

/**
 * Gradle plugin that downloads the Minecraft server, generates Mojang reports,
 * and generates typed registry source files.
 *
 * @since 0.1.0
 */
public final class FidorialRegistryGeneratorPlugin implements Plugin<Project> {

    public static final String DOWNLOAD_MANIFEST_URL = "https://piston-meta.mojang.com/mc/game/version_manifest_v2.json";

    public static final String EXTENSION_NAME = "fidorialRegistryGenerator";
    public static final String DOWNLOAD_TASK_NAME = "downloadMinecraftServer";
    public static final String REPORTS_TASK_NAME = "generateMinecraftReports";
    public static final String REGISTRIES_TASK_NAME = "generateRegistries";
    public static final String PACKET_CATALOGS_TASK_NAME = "generatePacketCatalogs";
    public static final String BLOCK_STATES_TASK_NAME = "generateBlockStates";
    public static final String BLOCK_PROPERTIES_TASK_NAME = "generateBlockProperties";
    public static final String ITEM_PROPERTIES_TASK_NAME = "generateItemProperties";
    public static final String ENTITY_TYPES_TASK_NAME = "generateEntityTypes";
    public static final String ENTITY_PROPERTIES_TASK_NAME = "generateEntityProperties";
    public static final String FROZEN_REGISTRIES_TASK_NAME = "generateFrozenRegistries";
    public static final String RECIPES_TASK_NAME = "generateRecipes";
    public static final String LOOT_TABLES_TASK_NAME = "generateLootTables";
    public static final String BLOCK_MINING_TASK_NAME = "generateBlockMining";
    public static final String ITEM_COMBAT_TASK_NAME = "generateItemCombat";
    public static final String ITEM_DISPENSE_TASK_NAME = "generateItemDispense";
    public static final String REGISTRY_VALUES_TASK_NAME = "generateRegistryValues";
    public static final String BLOCK_SUPPORT_TASK_NAME = "generateBlockSupport";
    public static final String BLOCK_COLLISION_TASK_NAME = "generateBlockCollision";
    public static final String BLOCK_LIGHT_TASK_NAME = "generateBlockLight";
    public static final String BLOCK_ITEMS_TASK_NAME = "generateBlockItems";
    public static final String BLOCK_ENTITY_TYPE_BLOCKS_TASK_NAME = "generateBlockEntityTypeBlocks";
    public static final String WORLDGEN_TASK_NAME = "generateWorldgen";

    private final JavaToolchainService javaToolchainService;

    @Inject
    public FidorialRegistryGeneratorPlugin(final JavaToolchainService javaToolchainService) {
        this.javaToolchainService = javaToolchainService;
    }

    @Override
    public void apply(final Project project) {
        final FidorialRegistryGeneratorExtension extension = project.getExtensions().create(EXTENSION_NAME,
                FidorialRegistryGeneratorExtension.class);

        configureDefaults(project, extension);

        final Provider<JavaLauncher> javaLauncher = configureJavaLauncher(project, javaToolchainService);

        final TaskProvider<DownloadServerJarTask> downloadTask = registerDownloadTask(project, extension);
        final TaskProvider<DownloadPrismarineDataTask> prismarineTask = registerPrismarineDataTask(project, extension);
        final TaskProvider<GenerateReportsTask> reportsTask = registerReportsTask(project, extension, downloadTask, javaLauncher);
        final TaskProvider<GenerateRegistriesTask> registriesTask = registerRegistriesTask(project, extension, reportsTask);
        final TaskProvider<GeneratePacketsTask> packetsTask = registerPacketsTask(project, extension, reportsTask);
        final TaskProvider<GenerateBlockStatesTask> blockStatesTask = registerBlockStatesTask(project, extension, reportsTask, prismarineTask);

        final TaskProvider<GenerateItemPropertiesTask> itemPropertiesTask = registerItemPropertiesTask(project, extension, reportsTask, prismarineTask);
        final TaskProvider<GenerateEntityTypesTask> entityTypesTask = registerEntityTypesTask(project, extension, reportsTask, prismarineTask);
        final TaskProvider<GenerateEntityPropertiesTask> entityPropertiesTask = registerEntityPropertiesTask(project, extension, reportsTask, prismarineTask);
        final TaskProvider<GenerateFrozenRegistriesTask> frozenRegistriesTask = registerFrozenRegistriesTask(project, extension, reportsTask);
        final TaskProvider<GenerateRecipesTask> recipesTask = registerRecipesTask(project, extension, reportsTask);
        final TaskProvider<GenerateLootTablesTask> lootTablesTask = registerLootTablesTask(project, extension, reportsTask);
        final TaskProvider<GenerateBlockMiningTask> blockMiningTask = registerBlockMiningTask(project, extension, reportsTask, prismarineTask);
        final TaskProvider<GenerateItemCombatTask> itemCombatTask = registerItemCombatTask(project, extension, reportsTask);
        final TaskProvider<GenerateItemDispenseTask> itemDispenseTask = registerItemDispenseTask(project, extension, reportsTask);
        final TaskProvider<GenerateRegistryValuesTask> registryValuesTask = registerRegistryValuesTask(project, extension, reportsTask);
        final TaskProvider<GenerateBlockSupportTask> blockSupportTask =
                registerBlockSupportTask(project, extension, reportsTask, prismarineTask);
        final TaskProvider<GenerateBlockCollisionTask> blockCollisionTask = registerBlockCollisionTask(project, extension, prismarineTask);
        final TaskProvider<GenerateBlockItemsTask> blockItemsTask = registerBlockItemsTask(project, extension, reportsTask);
        final TaskProvider<GenerateBlockEntityTypeBlocksTask> blockEntityTypeBlocksTask =
                registerBlockEntityTypeBlocksTask(project, extension, reportsTask, prismarineTask);
        final TaskProvider<GenerateWorldgenTask> worldgenTask = registerWorldgenTask(project, extension, reportsTask);

        registerLifecycleTask(project, registriesTask, packetsTask, blockStatesTask, itemPropertiesTask,
                entityTypesTask, entityPropertiesTask, frozenRegistriesTask, recipesTask, lootTablesTask,
                blockMiningTask, registryValuesTask, blockSupportTask, blockCollisionTask, blockItemsTask,
                blockEntityTypeBlocksTask, itemCombatTask, itemDispenseTask, worldgenTask);

        final TaskProvider<GenerateBlockPropertiesTask> blockPropertiesTask = registerBlockPropertiesTask(project, extension, reportsTask);
        final TaskProvider<GenerateBlockLightTask> blockLightTask = registerBlockLightTask(project, extension, prismarineTask);
        project.getTasks().named("generateAll").configure(task -> task.dependsOn(blockPropertiesTask, blockLightTask));
    }

    private static TaskProvider<GenerateBlockPropertiesTask> registerBlockPropertiesTask(final Project project,
                                                                                         final FidorialRegistryGeneratorExtension extension,
                                                                                         final TaskProvider<GenerateReportsTask> reportsTask) {

        return project.getTasks().register(BLOCK_PROPERTIES_TASK_NAME, GenerateBlockPropertiesTask.class, task -> {
            task.setGroup("fidorial registry generation");
            task.setDescription("Generates the BlockProperties constants from Mojang's blocks report.");
            task.dependsOn(reportsTask);

            task.onlyIf(_ -> extension.getGenerateBlockProperties().getOrElse(false));

            task.getBlocksReport().set(reportsTask.flatMap(GenerateReportsTask::getDataDirectory)
                    .map(dir -> dir.file("generated/reports/blocks.json")));
            task.getBlockPackage().convention("fr.fidorial.world.block");
            task.getGeneratedSourcesDirectory().set(extension.getGeneratedSourcesDirectory());
        });
    }

    private static void configureDefaults(final Project project, final FidorialRegistryGeneratorExtension extension) {

        extension.getWorkingDirectory().convention(project.getLayout().getBuildDirectory().dir("working"));

        extension.getGeneratedSourcesDirectory().convention(project.getLayout()
                .getBuildDirectory()
                .dir("generated/sources/fidorialRegistries/"));

        extension.getGeneratedPackage().convention("fr.fidorial.registry");
        extension.getRegistryDataPackage().convention(extension.getGeneratedPackage().map(p -> p + ".data"));
        extension.getRegistryKeysPackage().convention(extension.getGeneratedPackage().map(p -> p + ".keys"));
        extension.getRegistries().convention(Map.of());

        extension.getFrozenRegistries().convention(SupportedRegistries.ALL.stream()
                .filter(type -> type.sync() == RegistrySync.FROZEN)
                .map(RegistryTypeDefinition::identifier)
                .sorted()
                .toList());
        extension.getProtocolIdRegistries().convention(List.of());
        extension.getApiRegistryPackage().convention("fr.fidorial.registry");
        extension.getRegistryKeyClass().convention(extension.getGeneratedPackage().map(p -> p + ".RegistryKey"));
        extension.getServerOnlyRegistries().convention(false);

        extension.getDataGeneratorArguments().convention(List.of("--reports"));
        extension.getPrismarineDataRepository().convention("PrismarineJS/minecraft-data");
        extension.getPrismarineDataRef().convention("master");
    }

    private static Provider<JavaLauncher> configureJavaLauncher(final Project project, final JavaToolchainService javaToolchainService) {
        final JavaPluginExtension javaExtension = project.getExtensions().findByType(JavaPluginExtension.class);
        if (javaExtension == null) {
            return javaToolchainService.launcherFor(spec -> spec.getLanguageVersion().set(JavaLanguageVersion.of(25)));
        } else {
            return javaToolchainService.launcherFor(javaExtension.getToolchain());
        }
    }

    private static TaskProvider<DownloadServerJarTask> registerDownloadTask(final Project project,
                                                                            final FidorialRegistryGeneratorExtension extension) {

        return project.getTasks().register(DOWNLOAD_TASK_NAME, DownloadServerJarTask.class, task -> {
            task.setGroup("fidorial registry generation");
            task.setDescription("Downloads the official Minecraft server JAR.");

            task.getMinecraftVersion().set(extension.getMinecraftVersion());
            task.getServerJar().set(extension.getWorkingDirectory()
                    .file(extension.getMinecraftVersion().map(version -> "minecraft/" + version + "/jar/server.jar")));
        });
    }

    private static TaskProvider<DownloadPrismarineDataTask> registerPrismarineDataTask(final Project project,
                                                                                       final FidorialRegistryGeneratorExtension extension) {

        return project.getTasks().register("downloadPrismarineData", DownloadPrismarineDataTask.class, task -> {
            task.setGroup("fidorial registry generation");
            task.setDescription("Downloads PrismarineJS minecraft-data's full pc/<version> data directory.");

            task.onlyIf(_ -> extension.getPrismarineMinecraftData().isPresent());

            task.getPrismarineMinecraftData().set(extension.getPrismarineMinecraftData());
            task.getRepository().set(extension.getPrismarineDataRepository());
            task.getRef().set(extension.getPrismarineDataRef());
            task.getDataDirectory().set(extension.getWorkingDirectory()
                    .dir(extension.getPrismarineMinecraftData().map(version -> "prismarine/" + version)));
        });
    }

    private static TaskProvider<GenerateReportsTask> registerReportsTask(final Project project,
                                                                         final FidorialRegistryGeneratorExtension extension,
                                                                         final TaskProvider<DownloadServerJarTask> downloadTask,
                                                                         final Provider<JavaLauncher> javaLauncher) {

        return project.getTasks().register(REPORTS_TASK_NAME, GenerateReportsTask.class, task -> {
            task.setGroup("fidorial registry generation");
            task.setDescription("Runs Mojang's data generator.");
            task.dependsOn(downloadTask);

            task.getMinecraftVersion().set(extension.getMinecraftVersion());

            task.getJavaLauncher().convention(javaLauncher);

            task.getDataGeneratorArguments().set(extension.getDataGeneratorArguments());
            task.getServerJar().set(downloadTask.flatMap(DownloadServerJarTask::getServerJar));

            task.getDataDirectory().set(extension.getWorkingDirectory().dir(extension.getMinecraftVersion()
                    .map(version -> "minecraft/" + version + "/data")));
        });
    }

    private static TaskProvider<GenerateRegistriesTask> registerRegistriesTask(final Project project,
                                                                               final FidorialRegistryGeneratorExtension extension,
                                                                               final TaskProvider<GenerateReportsTask> reportsTask) {

        return project.getTasks().register(REGISTRIES_TASK_NAME, GenerateRegistriesTask.class, task -> {
            task.setGroup("fidorial registry generation");
            task.setDescription("Generates typed registry Java sources.");
            task.dependsOn(reportsTask);

            task.getMinecraftVersion().set(extension.getMinecraftVersion());
            task.getGeneratedPackage().set(extension.getGeneratedPackage());
            task.getRegistryDataPackage().set(extension.getRegistryDataPackage());
            task.getRegistryKeysPackage().set(extension.getRegistryKeysPackage());
            task.getRegistries().set(extension.getRegistries());
            task.getGenerateRegistryKey().set(extension.getGenerateRegistryKey().orElse(true));
            task.getRegistryKeyClass().set(extension.getRegistryKeyClass());
            task.getApiRegistryPackage().set(extension.getApiRegistryPackage());
            task.getServerOnlyRegistries().set(extension.getServerOnlyRegistries());
            task.getProtocolIdRegistries().set(extension.getProtocolIdRegistries());

            task.getReportsDirectory().set(reportsTask.flatMap(GenerateReportsTask::getDataDirectory)
                    .map(directory -> directory.dir("generated/reports")));

            task.getVanillaDataDirectory().set(reportsTask.flatMap(GenerateReportsTask::getDataDirectory)
                    .map(directory -> directory.dir("generated/data")));

            task.getGeneratedSourcesDirectory().set(extension.getGeneratedSourcesDirectory());
            task.getRegistriesDatasetDirectory().set(extension.getRegistriesDatasetDirectory());
        });
    }

    private static TaskProvider<GeneratePacketsTask> registerPacketsTask(final Project project,
                                                                         final FidorialRegistryGeneratorExtension extension,
                                                                         final TaskProvider<GenerateReportsTask> reportsTask) {

        return project.getTasks().register(PACKET_CATALOGS_TASK_NAME, GeneratePacketsTask.class, task -> {
            task.setGroup("fidorial registry generation");
            task.setDescription("Generates packet identifier catalog classes.");
            task.dependsOn(reportsTask);

            task.onlyIf(_ -> extension.getGeneratePacketCatalogs().getOrElse(false));

            task.getPacketsReport().set(reportsTask.flatMap(GenerateReportsTask::getDataDirectory)
                    .map(dir -> dir.file("generated/reports/packets.json")));

            task.getGeneratedSourcesDirectory().set(extension.getGeneratedSourcesDirectory());
        });
    }

    private static TaskProvider<GenerateBlockStatesTask> registerBlockStatesTask(final Project project,
                                                                                 final FidorialRegistryGeneratorExtension extension,
                                                                                 final TaskProvider<GenerateReportsTask> reportsTask,
                                                                                 final TaskProvider<DownloadPrismarineDataTask> prismarineTask) {

        return project.getTasks().register(BLOCK_STATES_TASK_NAME, GenerateBlockStatesTask.class, task -> {
            task.setGroup("fidorial registry generation");
            task.setDescription("Generates BlockType registrations from Mojang's blocks report.");
            task.dependsOn(reportsTask, prismarineTask);

            task.onlyIf(_ -> extension.getGenerateBlockStates().getOrElse(false));

            task.getBlocksReport().set(reportsTask.flatMap(GenerateReportsTask::getDataDirectory)
                    .map(dir -> dir.file("generated/reports/blocks.json")));

            task.getPrismarineBlocksReport().set(extension.getPrismarineMinecraftData()
                    .flatMap(_ -> prismarineTask.flatMap(DownloadPrismarineDataTask::getDataDirectory))
                    .map(dir -> dir.file("blocks.json")));

            task.getRegistryDataPackage().set(extension.getRegistryDataPackage());
            task.getBlockTypeKeysPackage().convention(extension.getRegistryKeysPackage());
            task.getBlockPackage().convention(extension.getGeneratedPackage().map(p -> p + ".world.block"));

            task.getGeneratedSourcesDirectory().set(extension.getGeneratedSourcesDirectory());
        });
    }

    private static TaskProvider<GenerateItemPropertiesTask> registerItemPropertiesTask(final Project project,
                                                                                       final FidorialRegistryGeneratorExtension extension,
                                                                                       final TaskProvider<GenerateReportsTask> reportsTask,
                                                                                       final TaskProvider<DownloadPrismarineDataTask> prismarineTask) {

        return project.getTasks().register(ITEM_PROPERTIES_TASK_NAME, GenerateItemPropertiesTask.class, task -> {
            task.setGroup("fidorial registry generation");
            task.setDescription("Generates ItemProperties from Mojang's item registry and Prismarine's items report.");
            task.dependsOn(reportsTask, prismarineTask);

            task.onlyIf(_ -> extension.getPrismarineMinecraftData().isPresent());

            task.getRegistriesReport().set(reportsTask.flatMap(GenerateReportsTask::getDataDirectory)
                    .map(dir -> dir.file("generated/reports/registries.json")));

            task.getPrismarineItemsReport().set(extension.getPrismarineMinecraftData()
                    .flatMap(_ -> prismarineTask.flatMap(DownloadPrismarineDataTask::getDataDirectory))
                    .map(dir -> dir.file("items.json")));

            // Newer versions write one file per item, older ones a single items.json.
            task.getItemComponentsReports().from(
                    reportsTask.flatMap(GenerateReportsTask::getDataDirectory)
                            .map(dir -> dir.dir("generated/reports/minecraft/components/item")),
                    reportsTask.flatMap(GenerateReportsTask::getDataDirectory)
                            .map(dir -> dir.file("generated/reports/items.json")));

            task.getRegistryDataPackage().set(extension.getRegistryDataPackage());
            task.getItemKeysPackage().convention(extension.getRegistryKeysPackage());

            task.getGeneratedSourcesDirectory().set(extension.getGeneratedSourcesDirectory());
        });
    }

    private static TaskProvider<GenerateBlockEntityTypeBlocksTask> registerBlockEntityTypeBlocksTask(final Project project,
                                                                                                     final FidorialRegistryGeneratorExtension extension,
                                                                                                     final TaskProvider<GenerateReportsTask> reportsTask,
                                                                                                     final TaskProvider<DownloadPrismarineDataTask> prismarineTask) {

        return project.getTasks().register(BLOCK_ENTITY_TYPE_BLOCKS_TASK_NAME, GenerateBlockEntityTypeBlocksTask.class, task -> {
            task.setGroup("fidorial registry generation");
            task.setDescription("Generates BlockEntityTypeBlocks from Mojang's registries and Prismarine's block entities report.");
            task.dependsOn(reportsTask, prismarineTask);

            task.onlyIf(_ -> extension.getPrismarineMinecraftData().isPresent());

            task.getRegistriesReport().set(reportsTask.flatMap(GenerateReportsTask::getDataDirectory)
                    .map(dir -> dir.file("generated/reports/registries.json")));

            task.getPrismarineBlockEntitiesReport().set(extension.getPrismarineMinecraftData()
                    .flatMap(_ -> prismarineTask.flatMap(DownloadPrismarineDataTask::getDataDirectory))
                    .map(dir -> dir.file("blockEntities.json")));

            task.getRegistryDataPackage().set(extension.getRegistryDataPackage());
            task.getBlockTypeKeysPackage().convention(extension.getRegistryKeysPackage());
            task.getBlockEntityTypeKeysPackage().convention(extension.getRegistryKeysPackage());

            task.getGeneratedSourcesDirectory().set(extension.getGeneratedSourcesDirectory());
        });
    }

    private static TaskProvider<GenerateEntityTypesTask> registerEntityTypesTask(final Project project,
                                                                                 final FidorialRegistryGeneratorExtension extension,
                                                                                 final TaskProvider<GenerateReportsTask> reportsTask,
                                                                                 final TaskProvider<DownloadPrismarineDataTask> prismarineTask) {

        return project.getTasks().register(ENTITY_TYPES_TASK_NAME, GenerateEntityTypesTask.class, task -> {
            task.setGroup("fidorial registry generation");
            task.setDescription("Generates EntityTypes from Mojang's entity registry and Prismarine's entities report.");
            task.dependsOn(reportsTask, prismarineTask);

            task.onlyIf(_ -> extension.getPrismarineMinecraftData().isPresent());

            task.getRegistriesReport().set(reportsTask.flatMap(GenerateReportsTask::getDataDirectory)
                    .map(dir -> dir.file("generated/reports/registries.json")));

            task.getPrismarineEntitiesReport().set(extension.getPrismarineMinecraftData()
                    .flatMap(_ -> prismarineTask.flatMap(DownloadPrismarineDataTask::getDataDirectory))
                    .map(dir -> dir.file("entities.json")));

            task.getEntityPackage().convention("fr.euphyllia.fidorial.server.entity");

            task.getGeneratedSourcesDirectory().set(extension.getGeneratedSourcesDirectory());
        });
    }

    private static TaskProvider<GenerateEntityPropertiesTask> registerEntityPropertiesTask(final Project project,
                                                                                           final FidorialRegistryGeneratorExtension extension,
                                                                                           final TaskProvider<GenerateReportsTask> reportsTask,
                                                                                           final TaskProvider<DownloadPrismarineDataTask> prismarineTask) {

        return project.getTasks().register(ENTITY_PROPERTIES_TASK_NAME, GenerateEntityPropertiesTask.class, task -> {
            task.setGroup("fidorial registry generation");
            task.setDescription("Generates EntityProperties from Mojang's entity registry and Prismarine's entities report.");
            task.dependsOn(reportsTask, prismarineTask);

            task.onlyIf(_ -> extension.getPrismarineMinecraftData().isPresent());

            task.getRegistriesReport().set(reportsTask.flatMap(GenerateReportsTask::getDataDirectory)
                    .map(dir -> dir.file("generated/reports/registries.json")));

            task.getPrismarineEntitiesReport().set(extension.getPrismarineMinecraftData()
                    .flatMap(_ -> prismarineTask.flatMap(DownloadPrismarineDataTask::getDataDirectory))
                    .map(dir -> dir.file("entities.json")));

            task.getRegistryDataPackage().set(extension.getRegistryDataPackage());

            task.getGeneratedSourcesDirectory().set(extension.getGeneratedSourcesDirectory());
        });
    }

    private static TaskProvider<GenerateFrozenRegistriesTask> registerFrozenRegistriesTask(final Project project,
                                                                                           final FidorialRegistryGeneratorExtension extension,
                                                                                           final TaskProvider<GenerateReportsTask> reportsTask) {

        return project.getTasks().register(FROZEN_REGISTRIES_TASK_NAME, GenerateFrozenRegistriesTask.class, task -> {
            task.setGroup("fidorial registry generation");
            task.setDescription("Generates the registries whose network IDs the client hard-codes.");
            task.dependsOn(reportsTask);

            task.onlyIf(_ -> !extension.getFrozenRegistries().getOrElse(List.of()).isEmpty());

            task.getRegistriesReport().set(reportsTask.flatMap(GenerateReportsTask::getDataDirectory)
                    .map(dir -> dir.file("generated/reports/registries.json")));

            task.getVanillaDataDirectory().set(reportsTask.flatMap(GenerateReportsTask::getDataDirectory)
                    .map(directory -> directory.dir("generated/data")));

            task.getFrozenRegistries().set(extension.getFrozenRegistries());
            task.getRegistryDataPackage().set(extension.getRegistryDataPackage());

            task.getGeneratedSourcesDirectory().set(extension.getGeneratedSourcesDirectory());
        });
    }

    private static TaskProvider<GenerateRegistryValuesTask> registerRegistryValuesTask(final Project project,
                                                                                       final FidorialRegistryGeneratorExtension extension,
                                                                                       final TaskProvider<GenerateReportsTask> reportsTask) {

        return project.getTasks().register(REGISTRY_VALUES_TASK_NAME, GenerateRegistryValuesTask.class, task -> {
            task.setGroup("fidorial registry generation");
            task.setDescription("Generates the server-side values of the registries without a bound API type.");
            task.dependsOn(reportsTask);

            task.onlyIf("fidorialRegistryGenerator.registryValuesPackage is set", _ -> extension.getRegistryValuesPackage().isPresent());

            task.getRegistriesReport().set(reportsTask.flatMap(GenerateReportsTask::getDataDirectory)
                    .map(dir -> dir.file("generated/reports/registries.json")));

            task.getVanillaDataDirectory().set(reportsTask.flatMap(GenerateReportsTask::getDataDirectory)
                    .map(directory -> directory.dir("generated/data")));

            task.getRegistryValuesPackage().set(extension.getRegistryValuesPackage());
            task.getApiRegistryPackage().set(extension.getApiRegistryPackage());

            task.getGeneratedSourcesDirectory().set(extension.getGeneratedSourcesDirectory());
        });
    }

    private static TaskProvider<GenerateRecipesTask> registerRecipesTask(final Project project,
                                                                         final FidorialRegistryGeneratorExtension extension,
                                                                         final TaskProvider<GenerateReportsTask> reportsTask) {

        return project.getTasks().register(RECIPES_TASK_NAME, GenerateRecipesTask.class, task -> {
            task.setGroup("fidorial registry generation");
            task.setDescription("Bundles the vanilla recipes into the dataset the server loads.");
            task.dependsOn(reportsTask);

            task.onlyIf("fidorialRegistryGenerator.recipesDataset is set", _ -> extension.getRecipesDataset().isPresent());

            task.getVanillaDataDirectory().set(reportsTask.flatMap(GenerateReportsTask::getDataDirectory)
                    .map(directory -> directory.dir("generated/data")));

            task.getRecipesDataset().set(extension.getRecipesDataset());
        });
    }

    private static void registerLifecycleTask(final Project project,
                                              final TaskProvider<GenerateRegistriesTask> registriesTask,
                                              final TaskProvider<GeneratePacketsTask> packetsTask,
                                              final TaskProvider<GenerateBlockStatesTask> blockStatesTask,
                                              final TaskProvider<GenerateItemPropertiesTask> itemPropertiesTask,
                                              final TaskProvider<GenerateEntityTypesTask> entityTypesTask,
                                              final TaskProvider<GenerateEntityPropertiesTask> entityPropertiesTask,
                                              final TaskProvider<GenerateFrozenRegistriesTask> frozenRegistriesTask,
                                              final TaskProvider<GenerateRecipesTask> recipesTask,
                                              final TaskProvider<GenerateLootTablesTask> lootTablesTask,
                                              final TaskProvider<GenerateBlockMiningTask> blockMiningTask,
                                              final TaskProvider<GenerateRegistryValuesTask> registryValuesTask,
                                              final TaskProvider<GenerateBlockSupportTask> blockSupportTask,
                                              final TaskProvider<GenerateBlockCollisionTask> blockCollisionTask,
                                              final TaskProvider<GenerateBlockItemsTask> blockItemsTask,
                                              final TaskProvider<GenerateBlockEntityTypeBlocksTask> blockEntityTypeBlocksTask,
                                              final TaskProvider<GenerateItemCombatTask> itemCombatTask,
                                              final TaskProvider<GenerateItemDispenseTask> itemDispenseTask,
                                              final TaskProvider<GenerateWorldgenTask> worldgenTask) {

        project.getTasks().register("generateAll", task -> {
            task.setGroup("fidorial registry generation");
            task.setDescription("Runs the complete generation pipeline.");
            task.dependsOn(registriesTask, packetsTask, blockStatesTask, itemPropertiesTask,
                    entityTypesTask, entityPropertiesTask, frozenRegistriesTask, recipesTask,
                    lootTablesTask, blockMiningTask, registryValuesTask, blockSupportTask,
                    blockCollisionTask, blockItemsTask, blockEntityTypeBlocksTask, itemCombatTask,
                    itemDispenseTask, worldgenTask);
        });
    }

    private static TaskProvider<GenerateWorldgenTask> registerWorldgenTask(final Project project,
                                                                           final FidorialRegistryGeneratorExtension extension,
                                                                           final TaskProvider<GenerateReportsTask> reportsTask) {

        return project.getTasks().register(WORLDGEN_TASK_NAME, GenerateWorldgenTask.class, task -> {
            task.setGroup("fidorial registry generation");
            task.setDescription("Bundles the world generation data of the game into the dataset the server loads.");
            task.dependsOn(reportsTask);

            task.onlyIf("fidorialRegistryGenerator.worldgenDataset is set", _ -> extension.getWorldgenDataset().isPresent());

            task.getGameDataDirectory().set(reportsTask.flatMap(GenerateReportsTask::getDataDirectory)
                    .map(directory -> directory.dir("generated/data")));
            task.getReportsDirectory().set(reportsTask.flatMap(GenerateReportsTask::getDataDirectory)
                    .map(directory -> directory.dir("generated/reports")));

            task.getWorldgenDataset().set(extension.getWorldgenDataset());
        });
    }

    private static TaskProvider<GenerateLootTablesTask> registerLootTablesTask(final Project project,
                                                                               final FidorialRegistryGeneratorExtension extension,
                                                                               final TaskProvider<GenerateReportsTask> reportsTask) {

        return project.getTasks().register(LOOT_TABLES_TASK_NAME, GenerateLootTablesTask.class, task -> {
            task.setGroup("fidorial registry generation");
            task.setDescription("Bundles the vanilla loot tables into the dataset the server loads.");
            task.dependsOn(reportsTask);

            task.onlyIf("fidorialRegistryGenerator.lootTablesDataset is set", _ -> extension.getLootTablesDataset().isPresent());

            task.getVanillaDataDirectory().set(reportsTask.flatMap(GenerateReportsTask::getDataDirectory)
                    .map(directory -> directory.dir("generated/data")));

            task.getLootTablesDataset().set(extension.getLootTablesDataset());
        });
    }

    private static TaskProvider<GenerateBlockMiningTask> registerBlockMiningTask(final Project project,
                                                                                 final FidorialRegistryGeneratorExtension extension,
                                                                                 final TaskProvider<GenerateReportsTask> reportsTask,
                                                                                 final TaskProvider<DownloadPrismarineDataTask> prismarineTask) {

        return project.getTasks().register(BLOCK_MINING_TASK_NAME, GenerateBlockMiningTask.class, task -> {
            task.setGroup("fidorial registry generation");
            task.setDescription("Writes block hardness and tool rules into the dataset the server mines with.");
            task.dependsOn(reportsTask, prismarineTask);

            task.onlyIf("fidorialRegistryGenerator.blockMiningDataset is set",
                    _ -> extension.getBlockMiningDataset().isPresent() && extension.getPrismarineMinecraftData().isPresent());

            task.getPrismarineBlocksReport().set(extension.getPrismarineMinecraftData()
                    .flatMap(_ -> prismarineTask.flatMap(DownloadPrismarineDataTask::getDataDirectory))
                    .map(dir -> dir.file("blocks.json")));

            task.getItemComponentsReports().from(
                    reportsTask.flatMap(GenerateReportsTask::getDataDirectory)
                            .map(dir -> dir.dir("generated/reports/minecraft/components/item")),
                    reportsTask.flatMap(GenerateReportsTask::getDataDirectory)
                            .map(dir -> dir.file("generated/reports/items.json")));

            task.getBlockMiningDataset().set(extension.getBlockMiningDataset());
        });
    }

    private static TaskProvider<GenerateItemCombatTask> registerItemCombatTask(final Project project,
                                                                               final FidorialRegistryGeneratorExtension extension,
                                                                               final TaskProvider<GenerateReportsTask> reportsTask) {

        return project.getTasks().register(ITEM_COMBAT_TASK_NAME, GenerateItemCombatTask.class, task -> {
            task.setGroup("fidorial registry generation");
            task.setDescription("Writes the default combat components of every item into the dataset the server fights with.");
            task.dependsOn(reportsTask);

            task.onlyIf("fidorialRegistryGenerator.itemCombatDataset is set", _ -> extension.getItemCombatDataset().isPresent());

            task.getItemComponentsReports().from(
                    reportsTask.flatMap(GenerateReportsTask::getDataDirectory)
                            .map(dir -> dir.dir("generated/reports/minecraft/components/item")),
                    reportsTask.flatMap(GenerateReportsTask::getDataDirectory)
                            .map(dir -> dir.file("generated/reports/items.json")));

            task.getItemCombatDataset().set(extension.getItemCombatDataset());
        });
    }

    private static TaskProvider<GenerateItemDispenseTask> registerItemDispenseTask(final Project project,
                                                                                   final FidorialRegistryGeneratorExtension extension,
                                                                                   final TaskProvider<GenerateReportsTask> reportsTask) {

        return project.getTasks().register(ITEM_DISPENSE_TASK_NAME, GenerateItemDispenseTask.class, task -> {
            task.setGroup("fidorial registry generation");
            task.setDescription("Writes the default dispense behaviour of every item into the dataset dispensers read.");
            task.dependsOn(reportsTask);

            task.onlyIf("fidorialRegistryGenerator.itemDispenseDataset is set", _ -> extension.getItemDispenseDataset().isPresent());

            task.getItemComponentsReports().from(
                    reportsTask.flatMap(GenerateReportsTask::getDataDirectory)
                            .map(dir -> dir.dir("generated/reports/minecraft/components/item")),
                    reportsTask.flatMap(GenerateReportsTask::getDataDirectory)
                            .map(dir -> dir.file("generated/reports/items.json")));

            task.getItemDispenseDataset().set(extension.getItemDispenseDataset());
        });
    }

    private static TaskProvider<GenerateBlockSupportTask> registerBlockSupportTask(final Project project,
                                                                                   final FidorialRegistryGeneratorExtension extension,
                                                                                   final TaskProvider<GenerateReportsTask> reportsTask,
                                                                                   final TaskProvider<DownloadPrismarineDataTask> prismarineTask) {

        return project.getTasks().register(BLOCK_SUPPORT_TASK_NAME, GenerateBlockSupportTask.class, task -> {
            task.setGroup("fidorial registry generation");
            task.setDescription("Writes which block states conduct redstone and which faces hold other blocks.");
            task.dependsOn(reportsTask, prismarineTask);

            task.onlyIf("fidorialRegistryGenerator.blockSupportDataset is set",
                    _ -> extension.getBlockSupportDataset().isPresent() && extension.getPrismarineMinecraftData().isPresent());

            task.getPrismarineCollisionShapes().set(extension.getPrismarineMinecraftData()
                    .flatMap(_ -> prismarineTask.flatMap(DownloadPrismarineDataTask::getDataDirectory))
                    .map(dir -> dir.file("blockCollisionShapes.json")));
            task.getPrismarineBlocksReport().set(extension.getPrismarineMinecraftData()
                    .flatMap(_ -> prismarineTask.flatMap(DownloadPrismarineDataTask::getDataDirectory))
                    .map(dir -> dir.file("blocks.json")));
            task.getBlockTags().set(reportsTask.flatMap(GenerateReportsTask::getDataDirectory)
                    .map(directory -> directory.dir("generated/data/minecraft/tags/block")));
            task.getBlockSupportDataset().set(extension.getBlockSupportDataset());
        });
    }
    private static TaskProvider<GenerateBlockCollisionTask> registerBlockCollisionTask(final Project project,
                                                                                       final FidorialRegistryGeneratorExtension extension,
                                                                                       final TaskProvider<DownloadPrismarineDataTask> prismarineTask) {

        return project.getTasks().register(BLOCK_COLLISION_TASK_NAME, GenerateBlockCollisionTask.class, task -> {
            task.setGroup("fidorial registry generation");
            task.setDescription("Writes the collision shape of every block state.");
            task.dependsOn(prismarineTask);

            task.onlyIf("fidorialRegistryGenerator.blockCollisionDataset is set",
                    _ -> extension.getBlockCollisionDataset().isPresent() && extension.getPrismarineMinecraftData().isPresent());

            task.getPrismarineCollisionShapes().set(extension.getPrismarineMinecraftData()
                    .flatMap(_ -> prismarineTask.flatMap(DownloadPrismarineDataTask::getDataDirectory))
                    .map(dir -> dir.file("blockCollisionShapes.json")));
            task.getPrismarineBlocksReport().set(extension.getPrismarineMinecraftData()
                    .flatMap(_ -> prismarineTask.flatMap(DownloadPrismarineDataTask::getDataDirectory))
                    .map(dir -> dir.file("blocks.json")));
            task.getBlockCollisionDataset().set(extension.getBlockCollisionDataset());
        });
    }

    private static TaskProvider<GenerateBlockLightTask> registerBlockLightTask(final Project project,
                                                                               final FidorialRegistryGeneratorExtension extension,
                                                                               final TaskProvider<DownloadPrismarineDataTask> prismarineTask) {

        return project.getTasks().register(BLOCK_LIGHT_TASK_NAME, GenerateBlockLightTask.class, task -> {
            task.setGroup("fidorial registry generation");
            task.setDescription("Writes how much light every block state emits and stops.");
            task.dependsOn(prismarineTask);

            task.onlyIf("fidorialRegistryGenerator.blockLightDataset is set",
                    _ -> extension.getBlockLightDataset().isPresent() && extension.getPrismarineMinecraftData().isPresent());

            // older data versions have no lightProperties.json: the task then reads the blocks report alone.
            // A file collection resolves its providers with the task graph, onlyIf or not: none without data.
            task.getPrismarineLightProperties().from(extension.getPrismarineMinecraftData()
                    .flatMap(_ -> prismarineTask.flatMap(DownloadPrismarineDataTask::getDataDirectory))
                    .map(dir -> List.of(dir.file("lightProperties.json")))
                    .orElse(List.of()));
            task.getPrismarineBlocksReport().set(extension.getPrismarineMinecraftData()
                    .flatMap(_ -> prismarineTask.flatMap(DownloadPrismarineDataTask::getDataDirectory))
                    .map(dir -> dir.file("blocks.json")));
            task.getBlockLightDataset().set(extension.getBlockLightDataset());
        });
    }

    private static TaskProvider<GenerateBlockItemsTask> registerBlockItemsTask(final Project project,
                                                                               final FidorialRegistryGeneratorExtension extension,
                                                                               final TaskProvider<GenerateReportsTask> reportsTask) {

        return project.getTasks().register(BLOCK_ITEMS_TASK_NAME, GenerateBlockItemsTask.class, task -> {
            task.setGroup("fidorial registry generation");
            task.setDescription("Writes which block each item places, from Mojang's reports, loot tables and tags.");
            task.dependsOn(reportsTask);

            task.onlyIf("fidorialRegistryGenerator.blockItemsDataset is set", _ -> extension.getBlockItemsDataset().isPresent());

            final Provider<Directory> data = reportsTask.flatMap(GenerateReportsTask::getDataDirectory);
            task.getBlocksReport().set(data.map(directory -> directory.file("generated/reports/blocks.json")));
            task.getItemComponentsReports().set(data.map(directory -> directory.dir("generated/reports/minecraft/components/item")));
            task.getBlockLootTables().set(data.map(directory -> directory.dir("generated/data/minecraft/loot_table/blocks")));
            task.getBlockTags().set(data.map(directory -> directory.dir("generated/data/minecraft/tags/block")));
            task.getBlockItemsDataset().set(extension.getBlockItemsDataset());
        });
    }
}
