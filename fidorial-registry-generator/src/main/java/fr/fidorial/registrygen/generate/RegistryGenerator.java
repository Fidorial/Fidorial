package fr.fidorial.registrygen.generate;

import com.palantir.javapoet.ClassName;
import fr.fidorial.registrygen.model.BlockPropertyCatalog;
import fr.fidorial.registrygen.model.BlockReportDefinition;
import fr.fidorial.registrygen.model.PacketCatalogs;
import fr.fidorial.registrygen.model.PrismarineBlockEntityDefinition;
import fr.fidorial.registrygen.model.PrismarineBlockLightPropertiesDefinition;
import fr.fidorial.registrygen.model.PrismarineEntityDefinition;
import fr.fidorial.registrygen.model.PrismarineItemDefinition;
import fr.fidorial.registrygen.model.ProtocolIdRegistries;
import fr.fidorial.registrygen.model.ProtocolIdTarget;
import fr.fidorial.registrygen.model.RegistriesHolder;
import fr.fidorial.registrygen.model.RegistryDefinition;
import fr.fidorial.registrygen.model.RegistryEntryDefinition;
import fr.fidorial.registrygen.model.RegistryTagDefinition;
import fr.fidorial.registrygen.model.RegistryTypeDefinition;
import fr.fidorial.registrygen.model.SupportedRegistries;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Coordinates source generation from Mojang's
 * {@code reports/registries.json} file.
 *
 * @since 0.1.0
 */
public final class RegistryGenerator {

    private final RegistryReportParser parser;
    private final RegistryTagReportParser tagReportParser;
    private final DatapackRegistryDiscoverer datapackRegistryDiscoverer;
    private final RegistryDataGenerator dataGenerator;
    private final RegistryKeysGenerator keysGenerator;
    private final RegistryDatasetGenerator datasetGenerator;
    private final RegistryKeyGenerator registryKeyGenerator;
    private final RegistryProtocolIdGenerator protocolIdGenerator;
    private final BlockReportParser blockReportParser;
    private final PrismarineBlockReportParser prismarineBlockReportParser;
    private final BlockStateGenerator blockStateGenerator;
    private final DimensionTypesGenerator dimensionTypesGenerator;
    private final PrismarineItemReportParser prismarineItemReportParser;
    private final ItemPropertiesGenerator itemPropertiesGenerator;
    private final PrismarineEntityReportParser prismarineEntityReportParser;
    private final EntityTypesGenerator entityTypesGenerator;
    private final EntityPropertiesGenerator entityPropertiesGenerator;
    private final FrozenRegistriesGenerator frozenRegistriesGenerator;
    private final RegistryTagKeysGenerator tagKeysGenerator;
    private final RegistryValuesGenerator registryValuesGenerator;
    private final SoundEventsGenerator soundEventsGenerator;
    private final PrismarineBlockEntityReportParser prismarineBlockEntityReportParser;
    private final BlockEntityTypeBlocksGenerator blockEntityTypeBlocksGenerator;

    /**
     * Creates a registry generator using the standard parser and
     * JavaPoet generators.
     */
    public RegistryGenerator() {

        this(new RegistryReportParser(),
                new RegistryTagReportParser(),
                new DatapackRegistryDiscoverer(),
                new RegistryDataGenerator(),
                new RegistryKeysGenerator(),
                new RegistryDatasetGenerator(),
                new RegistryKeyGenerator(),
                new RegistryProtocolIdGenerator(),
                new BlockReportParser(),
                new PrismarineBlockReportParser(),
                new BlockStateGenerator(),
                new DimensionTypesGenerator());
    }

    /**
     * Creates a registry generator with explicitly supplied components.
     *
     * <p>This constructor is useful for testing or replacing individual
     * generation stages.</p>
     *
     * @param parser                      registry report parser
     * @param tagReportParser             vanilla tag file parser
     * @param datapackRegistryDiscoverer      scanner that discovers datapack-driven registries missing from the report
     * @param dataGenerator               marker-interface generator
     * @param keysGenerator               typed registry-entry key generator
     * @param datasetGenerator            runtime registry dataset generator
     * @param registryKeyGenerator        central registry-key generator
     * @param protocolIdGenerator         raw protocol ID constant generator
     * @param blockReportParser           blocks report parser
     * @param prismarineBlockReportParser prismarine block report parser
     * @param blockStateGenerator         block type registration generator
     * @param dimensionTypesGenerator     the dimension types generator
     */
    public RegistryGenerator(final RegistryReportParser parser,
                             final RegistryTagReportParser tagReportParser,
                             final DatapackRegistryDiscoverer datapackRegistryDiscoverer,
                             final RegistryDataGenerator dataGenerator,
                             final RegistryKeysGenerator keysGenerator,
                             final RegistryDatasetGenerator datasetGenerator,
                             final RegistryKeyGenerator registryKeyGenerator,
                             final RegistryProtocolIdGenerator protocolIdGenerator,
                             final BlockReportParser blockReportParser,
                             final PrismarineBlockReportParser prismarineBlockReportParser,
                             final BlockStateGenerator blockStateGenerator,
                             final DimensionTypesGenerator dimensionTypesGenerator) {

        this.parser = Objects.requireNonNull(parser, "parser");
        this.tagReportParser = Objects.requireNonNull(tagReportParser, "tagReportParser");
        this.datapackRegistryDiscoverer = Objects.requireNonNull(datapackRegistryDiscoverer, "dynamicRegistryScanner");
        this.dataGenerator = Objects.requireNonNull(dataGenerator, "dataGenerator");
        this.keysGenerator = Objects.requireNonNull(keysGenerator, "keysGenerator");
        this.datasetGenerator = Objects.requireNonNull(datasetGenerator, "datasetGenerator");
        this.registryKeyGenerator = Objects.requireNonNull(registryKeyGenerator, "registryKeyGenerator");
        this.protocolIdGenerator = Objects.requireNonNull(protocolIdGenerator, "protocolIdGenerator");
        this.blockReportParser = Objects.requireNonNull(blockReportParser, "blockReportParser");
        this.prismarineBlockReportParser = Objects.requireNonNull(prismarineBlockReportParser, "prismarineBlockReportParser");
        this.blockStateGenerator = Objects.requireNonNull(blockStateGenerator, "blockStateGenerator");
        this.dimensionTypesGenerator = Objects.requireNonNull(dimensionTypesGenerator, "dimensionTypesGenerator");
        this.prismarineItemReportParser = new PrismarineItemReportParser();
        this.itemPropertiesGenerator = new ItemPropertiesGenerator();
        this.prismarineEntityReportParser = new PrismarineEntityReportParser();
        this.entityTypesGenerator = new EntityTypesGenerator();
        this.entityPropertiesGenerator = new EntityPropertiesGenerator();
        this.frozenRegistriesGenerator = new FrozenRegistriesGenerator();
        this.tagKeysGenerator = new RegistryTagKeysGenerator();
        this.registryValuesGenerator = new RegistryValuesGenerator();
        this.soundEventsGenerator = new SoundEventsGenerator();
        this.prismarineBlockEntityReportParser = new PrismarineBlockEntityReportParser();
        this.blockEntityTypeBlocksGenerator = new BlockEntityTypeBlocksGenerator();
    }

    /**
     * Parses a Mojang registry report and generates all configured
     * Fidorial registry source files.
     *
     * @param registriesJson       path to Mojang's {@code registries.json}
     * @param vanillaDataDirectory root of the vanilla data dump produced by the
     *                             {@code --server} data generator flag (the directory
     *                             directly containing {@code minecraft/}), used to
     *                             resolve each registry's tags. May be {@code null} or
     *                             non-existent, in which case the dataset is written
     *                             with empty tags.
     * @param outputDirectory      generated Java source root
     * @param datasetDirectory     directory receiving {@code registries_dynamic.json}, or {@code null} to skip it
     * @param registryTypes        the registries to generate
     * @param protocolIdRegistries identifiers of the registries emitted as raw protocol ID constants
     * @param registryKeyClass     fully qualified name of the class holding the registry keys: the
     *                             API's {@code RegistryKey} itself, or a holder of its constants
     * @param apiRegistryPackage   package of the API's {@code RegistryKey}, {@code TypedKey} and {@code TagKey}
     * @param dataPackage          the subpackage for generated registry marker interfaces
     * @param keysPackage          the subpackage for generated registry keys
     * @param generateRegistryKey  whether to generate the registry key class
     * @throws IOException if parsing or source generation fails
     */
    public void generate(final Path registriesJson,
                         final Path vanillaDataDirectory,
                         final Path outputDirectory,
                         final Path datasetDirectory,
                         final List<RegistryTypeDefinition> registryTypes,
                         final Set<String> protocolIdRegistries,
                         final String registryKeyClass,
                         final String apiRegistryPackage,
                         final String dataPackage,
                         final String keysPackage,
                         final boolean generateRegistryKey) throws IOException {

        Objects.requireNonNull(registriesJson, "registriesJson");
        Objects.requireNonNull(outputDirectory, "outputDirectory");
        Objects.requireNonNull(registryTypes, "registryTypes");
        Objects.requireNonNull(protocolIdRegistries, "protocolIdRegistries");
        Objects.requireNonNull(registryKeyClass, "registryKeyClass");
        Objects.requireNonNull(apiRegistryPackage, "apiRegistryPackage");
        Objects.requireNonNull(dataPackage, "dataPackage");
        Objects.requireNonNull(keysPackage, "keysPackage");

        validateInput(registriesJson);

        Files.createDirectories(outputDirectory);

        final RegistriesHolder registries = parser.parse(registriesJson);
        final ClassName apiRegistryKey = ClassName.get(apiRegistryPackage, "RegistryKey");
        final ClassName registryKey = ClassName.bestGuess(registryKeyClass);

        final Map<String, RegistryDefinition> generatedRegistries = new LinkedHashMap<>();
        final Map<String, List<RegistryTagDefinition>> resolvedTags = new LinkedHashMap<>();
        final List<RegistryTypeDefinition> keyedRegistryTypes = new ArrayList<>();

        for (final RegistryTypeDefinition registryType : registryTypes) {

            final Optional<RegistryDefinition> registryDefinition = resolve(registries, vanillaDataDirectory, registryType);

            if (registryDefinition.isEmpty()) {
                System.out.println("Registry missing from report: " + registryType.identifier());
                continue;
            }

            /*
             * Registries that only ever travel over the wire as a VarInt are
             * emitted as plain int constants instead of typed keys.
             */
            if (protocolIdRegistries.contains(registryType.identifier())) {
                final ProtocolIdTarget target = ProtocolIdRegistries.byIdentifier(registryType.identifier())
                        .orElseThrow(() -> new IOException("No protocol ID target for " + registryType.identifier()));
                protocolIdGenerator.generate(registryDefinition.get(), target, outputDirectory);
                continue;
            }

            generatedRegistries.put(registryType.identifier(), registryDefinition.get());
            keyedRegistryTypes.add(registryType);

            final Set<String> knownEntryIdentifiers = registryDefinition.get().entries().stream()
                    .map(RegistryEntryDefinition::identifier)
                    .collect(Collectors.toUnmodifiableSet());

            final List<RegistryTagDefinition> tags =
                    tagReportParser.parse(vanillaDataDirectory, registryType.path(), knownEntryIdentifiers);
            resolvedTags.put(registryType.identifier(), tags);

            final String valueType = registryType.valueType(dataPackage);

            if (!registryType.isBound()) {
                dataGenerator.generate(registryType, registryType.dataPackage(dataPackage), outputDirectory);
            }
            keysGenerator.generate(
                    registryType, registryDefinition.get(),
                    registryKey, apiRegistryPackage, valueType,
                    registryType.keysPackage(keysPackage), outputDirectory
            );
            if (!tags.isEmpty()) {
                tagKeysGenerator.generate(registryType, tags, registryKey, apiRegistryPackage, valueType,
                        registryType.keysPackage(keysPackage), outputDirectory);
            }

            if (registryType.identifier().equals(SupportedRegistries.DIMENSION_TYPE.identifier())) {
                dimensionTypesGenerator.generate(registryType, registryDefinition.get(), registryType.keysPackage(keysPackage), outputDirectory);
            }
            if (registryType.identifier().equals(SupportedRegistries.SOUND_EVENT.identifier())) {
                soundEventsGenerator.generate(registryType, registryDefinition.get(), apiRegistryPackage,
                        registryType.keysPackage(keysPackage), outputDirectory);
            }
        }

        /*
         * Entries and tags ship as data rather than as bytecode: inlining them into the
         * generated *Keys classes overflows the JVM's 64 KiB per-method limit on large
         * registries, and it is the server, not the API, that needs them at runtime.
         */
        if (datasetDirectory != null) {
            datasetGenerator.generate(generatedRegistries, resolvedTags, keyedRegistryTypes, vanillaDataDirectory, datasetDirectory);
        }

        if (!generateRegistryKey) {
            return;
        }

        // Only the registries generated above: the others have no value type to point at.
        if (registryKey.equals(apiRegistryKey)) {
            registryKeyGenerator.generate(keyedRegistryTypes, registryKey.packageName(), dataPackage, outputDirectory);
        } else {
            registryKeyGenerator.generateHolder(keyedRegistryTypes, registryKey, apiRegistryKey, dataPackage, outputDirectory);
        }
    }

    /**
     * Generates {@code RegistryValues}, the server-side values of every supported registry
     * without a bound API type, and present in this version's data.
     *
     * @param registriesJson       path to Mojang's {@code registries.json}
     * @param vanillaDataDirectory root of the vanilla data dump, may be {@code null}
     * @param outputDirectory      generated Java source root
     * @param valuesPackage        package {@code RegistryValues} is written into
     * @param apiRegistryPackage   package of the API's {@code RegistryKey}
     * @throws IOException if parsing or source generation fails
     */
    public void generateRegistryValues(final Path registriesJson,
                                       final Path vanillaDataDirectory,
                                       final Path outputDirectory,
                                       final String valuesPackage,
                                       final String apiRegistryPackage) throws IOException {

        Objects.requireNonNull(registriesJson, "registriesJson");
        Objects.requireNonNull(outputDirectory, "outputDirectory");
        Objects.requireNonNull(valuesPackage, "valuesPackage");
        Objects.requireNonNull(apiRegistryPackage, "apiRegistryPackage");

        validateInput(registriesJson);

        final RegistriesHolder registries = parser.parse(registriesJson);
        final List<RegistryTypeDefinition> types = new ArrayList<>();
        for (final RegistryTypeDefinition type : SupportedRegistries.ALL) {
            if (!type.isBound() && resolve(registries, vanillaDataDirectory, type).isPresent()) {
                types.add(type);
            }
        }

        Files.createDirectories(outputDirectory);
        registryValuesGenerator.generate(types, valuesPackage, apiRegistryPackage, outputDirectory);
    }

    /**
     * {@return the definition of a registry, from the report or, for a datapack registry, the vanilla data}
     */
    private Optional<RegistryDefinition> resolve(final RegistriesHolder registries,
                                                 final Path vanillaDataDirectory,
                                                 final RegistryTypeDefinition registryType) throws IOException {
        final Optional<RegistryDefinition> reported = registries.registry(registryType.identifier());
        return reported.isPresent() ? reported : datapackRegistryDiscoverer.scan(vanillaDataDirectory, registryType);
    }

    /**
     * Parses a Mojang packets report and generates packet identifier
     * catalog classes.
     *
     * @param packetsJson     path to {@code packets.json}
     * @param outputDirectory generated Java source root
     * @throws IOException if parsing or source generation fails
     */
    public void generatePackets(final Path packetsJson, final Path outputDirectory) throws IOException {

        final List<RegistryDefinition> packetCatalogs = new PacketReportParser().parse(packetsJson);

        for (final RegistryDefinition catalog : packetCatalogs) {
            final List<ProtocolIdTarget> targets = PacketCatalogs.byIdentifier(catalog.identifier());
            if (targets.isEmpty()) {
                System.out.println("No PacketCatalogs target configured for: " + catalog.identifier());
                continue;
            }
            for (final ProtocolIdTarget target : targets) {
                protocolIdGenerator.generate(catalog, target, outputDirectory);
            }
        }
    }

    /**
     * Parses a Mojang blocks report (and, optionally, a Prismarine {@code minecraft-data} blocks
     * report for light emission/opacity) and generates {@code BlockStateIds}/{@code BlockStateProperties}
     * (and, when Prismarine data is supplied, {@code BlockStateLightProperties}).
     *
     * @param blocksJson           path to Mojang's {@code blocks.json}
     * @param prismarineBlocksJson path to Prismarine's {@code blocks.json}, or {@code null} to skip lighting
     * @param outputDirectory      generated Java source root
     * @param blockPackage         package holding the {@code BlockType}, {@code BlockProperty}, and
     *                             {@code BlockRegistry} classes
     * @param registryDataPackage  package for {@code BlockStateIds}/{@code BlockStateProperties}/
     *                             {@code BlockStateLightProperties}
     * @param blockTypeKeysPackage package holding the typed {@code BlockType} keys class (e.g. {@code BlockTypeKeys})
     * @throws IOException if parsing or source generation fails
     */
    public void generateBlockStates(final Path blocksJson,
                                    final Path prismarineBlocksJson,
                                    final Path outputDirectory,
                                    final String blockPackage,
                                    final String registryDataPackage,
                                    final String blockTypeKeysPackage) throws IOException {

        final List<BlockReportDefinition> blocks = blockReportParser.parse(blocksJson);

        final Map<String, PrismarineBlockLightPropertiesDefinition> lighting = (prismarineBlocksJson != null)
                ? prismarineBlockReportParser.parse(prismarineBlocksJson)
                : Map.of();

        blockStateGenerator.generate(blocks, lighting, blockPackage, registryDataPackage, blockTypeKeysPackage, outputDirectory);
    }

    /**
     * Generates {@code BlockProperties} from Mojang's {@code blocks.json} report.
     *
     * @param blocksJson      path to Mojang's {@code blocks.json}
     * @param outputDirectory generated Java source root
     * @param blockPackage    package of {@code BlockProperty}, where the class is written
     * @throws IOException if parsing or source generation fails
     */
    public void generateBlockProperties(final Path blocksJson, final Path outputDirectory, final String blockPackage) throws IOException {
        final List<BlockReportDefinition> blocks = blockReportParser.parse(blocksJson);
        new BlockPropertiesGenerator().generate(BlockPropertyCatalog.of(blocks), blockPackage, outputDirectory);
    }

    /**
     * Generates {@code ItemProperties} from Mojang's item registry and Prismarine's
     * items report.
     *
     * @param registriesJson      path to Mojang's {@code registries.json}
     * @param prismarineItemsJson path to Prismarine's {@code items.json}
     * @param itemComponents      Mojang's item components report, for the equipment slots: the
     *                            per-item directory or the legacy {@code items.json};
     *                            {@code null} or missing to generate none
     * @param outputDirectory     generated Java source root
     * @param registryDataPackage package the generated class is written into
     * @param itemKeysPackage     package holding the generated {@code ItemKeys} class
     *
     * @throws IOException if parsing or source generation fails
     */
    public void generateItemProperties(final Path registriesJson,
                                       final Path prismarineItemsJson,
                                       final Path itemComponents,
                                       final Path outputDirectory,
                                       final String registryDataPackage,
                                       final String itemKeysPackage) throws IOException {

        Objects.requireNonNull(registriesJson, "registriesJson");
        Objects.requireNonNull(prismarineItemsJson, "prismarineItemsJson");
        Objects.requireNonNull(outputDirectory, "outputDirectory");

        validateInput(registriesJson);

        final RegistriesHolder registries = parser.parse(registriesJson);
        final Optional<RegistryDefinition> items = registries.registry(SupportedRegistries.ITEM.identifier());

        if (items.isEmpty()) {
            System.out.println("Registry missing from report: " + SupportedRegistries.ITEM.identifier());
            return;
        }

        final Map<String, PrismarineItemDefinition> prismarineItems =
                prismarineItemReportParser.parse(prismarineItemsJson);

        final Map<String, String> equipmentSlots = itemComponents != null
                ? new ItemComponentsReportParser().parseEquipmentSlots(itemComponents)
                : Map.of();

        Files.createDirectories(outputDirectory);

        itemPropertiesGenerator.generate(
                items.get().entries(),
                prismarineItems,
                equipmentSlots,
                registryDataPackage,
                itemKeysPackage,
                outputDirectory);
    }

    /**
     * Generates the {@code BlockEntityTypeBlocks} class from Mojang's block and block entity
     * type registries and Prismarine's block entities report.
     *
     * @param registriesJson             path to Mojang's {@code registries.json}
     * @param prismarineBlockEntities    path to Prismarine's {@code blockEntities.json}
     * @param outputDirectory            generated Java source root
     * @param registryDataPackage        package the class is written into
     * @param blockTypeKeysPackage       package holding {@code BlockTypeKeys}
     * @param blockEntityTypeKeysPackage package holding {@code BlockEntityTypeKeys}
     *
     * @throws IOException if a report cannot be read or the class cannot be written
     */
    public void generateBlockEntityTypeBlocks(final Path registriesJson,
                                              final Path prismarineBlockEntities,
                                              final Path outputDirectory,
                                              final String registryDataPackage,
                                              final String blockTypeKeysPackage,
                                              final String blockEntityTypeKeysPackage) throws IOException {

        Objects.requireNonNull(registriesJson, "registriesJson");
        Objects.requireNonNull(prismarineBlockEntities, "prismarineBlockEntities");
        Objects.requireNonNull(outputDirectory, "outputDirectory");

        validateInput(registriesJson);

        final RegistriesHolder registries = parser.parse(registriesJson);
        final Optional<RegistryDefinition> blocks = registries.registry(SupportedRegistries.BLOCK.identifier());
        final Optional<RegistryDefinition> blockEntityTypes = registries.registry("minecraft:block_entity_type");

        if (blocks.isEmpty() || blockEntityTypes.isEmpty()) {
            System.out.println("Registry missing from report: minecraft:block or minecraft:block_entity_type");
            return;
        }

        final List<PrismarineBlockEntityDefinition> prismarine =
                prismarineBlockEntityReportParser.parse(prismarineBlockEntities);

        Files.createDirectories(outputDirectory);

        blockEntityTypeBlocksGenerator.generate(
                blocks.get().entries(),
                blockEntityTypes.get().entries(),
                prismarine,
                registryDataPackage,
                blockTypeKeysPackage,
                blockEntityTypeKeysPackage,
                outputDirectory);
    }

    /**
     * Generates the {@code EntityTypes} class from Mojang's entity registry and
     * Prismarine's entities report.
     *
     * @param registriesJson         path to Mojang's {@code registries.json}
     * @param prismarineEntitiesJson path to Prismarine's {@code entities.json}
     * @param outputDirectory        generated Java source root
     * @param entityPackage          package the class is written into
     *
     * @throws IOException if parsing or source generation fails, or if the entity
     *                     registry is absent from the report
     */
    public void generateEntityTypes(final Path registriesJson,
                                    final Path prismarineEntitiesJson,
                                    final Path outputDirectory,
                                    final String entityPackage) throws IOException {

        Objects.requireNonNull(registriesJson, "registriesJson");
        Objects.requireNonNull(prismarineEntitiesJson, "prismarineEntitiesJson");
        Objects.requireNonNull(outputDirectory, "outputDirectory");
        Objects.requireNonNull(entityPackage, "entityPackage");

        validateInput(registriesJson);

        final RegistriesHolder registries = parser.parse(registriesJson);
        final Optional<RegistryDefinition> entities =
                registries.registry(SupportedRegistries.ENTITY_TYPE.identifier());

        if (entities.isEmpty()) {
            throw new IOException("Registry '" + SupportedRegistries.ENTITY_TYPE.identifier()
                    + "' is absent from " + registriesJson + "; EntityTypes cannot be generated.");
        }

        final Map<String, PrismarineEntityDefinition> prismarineEntities =
                prismarineEntityReportParser.parse(prismarineEntitiesJson);

        Files.createDirectories(outputDirectory);

        entityTypesGenerator.generate(entities.get().entries(), prismarineEntities, entityPackage, outputDirectory);
    }

    /**
     * Generates {@code EntityProperties} from Mojang's entity registry and Prismarine's
     * entities report.
     *
     * @param registriesJson         path to Mojang's {@code registries.json}
     * @param prismarineEntitiesJson path to Prismarine's {@code entities.json}
     * @param outputDirectory        generated Java source root
     * @param registryDataPackage    package the generated class is written into
     *
     * @throws IOException if parsing or source generation fails
     */
    public void generateEntityProperties(final Path registriesJson,
                                         final Path prismarineEntitiesJson,
                                         final Path outputDirectory,
                                         final String registryDataPackage) throws IOException {

        Objects.requireNonNull(registriesJson, "registriesJson");
        Objects.requireNonNull(prismarineEntitiesJson, "prismarineEntitiesJson");
        Objects.requireNonNull(outputDirectory, "outputDirectory");
        Objects.requireNonNull(registryDataPackage, "registryDataPackage");

        validateInput(registriesJson);

        final RegistriesHolder registries = parser.parse(registriesJson);
        final Optional<RegistryDefinition> entities =
                registries.registry(SupportedRegistries.ENTITY_TYPE.identifier());

        if (entities.isEmpty()) {
            System.out.println("Registry missing from report: " + SupportedRegistries.ENTITY_TYPE.identifier());
            return;
        }

        final Map<String, PrismarineEntityDefinition> prismarineEntities =
                prismarineEntityReportParser.parse(prismarineEntitiesJson);

        Files.createDirectories(outputDirectory);

        entityPropertiesGenerator.generate(
                entities.get().entries(),
                prismarineEntities,
                registryDataPackage,
                outputDirectory);
    }

    /**
     * Generates {@code FrozenRegistries} from Mojang's registry report and tag files.
     *
     * <p>Tags are resolved here rather than left to the runtime dataset: a frozen
     * registry is never sent in {@code registry_data}, so {@code FrozenRegistries} is
     * the only place the server can learn about it.</p>
     *
     * @param registriesJson       path to Mojang's {@code registries.json}
     * @param vanillaDataDirectory root of the vanilla data dump produced by the
     *                             {@code --server} data generator flag (the directory
     *                             directly containing {@code minecraft/}). May be
     *                             {@code null} or non-existent, in which case every
     *                             frozen registry is emitted with no tags.
     * @param outputDirectory      generated Java source root
     * @param registryDataPackage  package the class is written into
     * @param frozenRegistries     namespaced identifiers of the registries to emit
     * @throws IOException if a registry is missing, or if generation fails
     */
    public void generateFrozenRegistries(final Path registriesJson,
                                         final Path vanillaDataDirectory,
                                         final Path outputDirectory,
                                         final String registryDataPackage,
                                         final List<String> frozenRegistries) throws IOException {

        Objects.requireNonNull(registriesJson, "registriesJson");
        Objects.requireNonNull(outputDirectory, "outputDirectory");
        Objects.requireNonNull(registryDataPackage, "registryDataPackage");
        Objects.requireNonNull(frozenRegistries, "frozenRegistries");

        validateInput(registriesJson);

        final RegistriesHolder registries = parser.parse(registriesJson);
        final List<RegistryDefinition> resolved = new ArrayList<>();
        final Map<String, List<RegistryTagDefinition>> tags = new LinkedHashMap<>();

        for (final String identifier : frozenRegistries) {

            final RegistryDefinition registry = registries.registry(identifier).orElseThrow(() -> new IOException(
                    "Registry '" + identifier + "' is absent from " + registriesJson
                            + "; it cannot be emitted as a frozen registry."));

            resolved.add(registry);

            final Set<String> knownEntryIdentifiers = registry.entries().stream()
                    .map(RegistryEntryDefinition::identifier)
                    .map(RegistryGenerator::namespaced)
                    .collect(Collectors.toUnmodifiableSet());

            tags.put(identifier, tagReportParser.parse(vanillaDataDirectory, registryPath(identifier), knownEntryIdentifiers));
        }

        Files.createDirectories(outputDirectory);

        frozenRegistriesGenerator.generate(resolved, tags, registryDataPackage, outputDirectory);
    }

    /**
     * Strips the namespace off a registry identifier, e.g. {@code minecraft:worldgen/biome}
     * &rarr; {@code worldgen/biome}, which is how the tag directories are laid out.
     */
    private static String registryPath(final String identifier) {
        final int separator = identifier.indexOf(':');
        return separator < 0 ? identifier : identifier.substring(separator + 1);
    }

    /**
     * Expands a bare identifier into its explicit {@code minecraft} form.
     */
    private static String namespaced(final String identifier) {
        return identifier.indexOf(':') < 0 ? "minecraft:" + identifier : identifier;
    }

    /**
     * Verifies that the registry report exists and can be read.
     */
    private static void validateInput(final Path registriesJson) throws IOException {

        if (!Files.exists(registriesJson)) {
            throw new IOException("Mojang registry report does not exist: " + registriesJson);
        }

        if (!Files.isRegularFile(registriesJson)) {
            throw new IOException("Mojang registry report is not a regular file: " + registriesJson);
        }

        if (!Files.isReadable(registriesJson)) {
            throw new IOException("Mojang registry report is not readable: " + registriesJson);
        }
    }
}
