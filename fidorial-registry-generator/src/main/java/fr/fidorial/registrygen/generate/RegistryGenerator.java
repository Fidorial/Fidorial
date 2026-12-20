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

/// Coordinates source generation from Mojang's
/// `reports/registries.json` file.
///
/// @since 0.1.0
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

    /// Creates a registry generator using the standard parser and
    /// JavaPoet generators.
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

    /// Creates a registry generator with explicitly supplied components.
    ///
    /// This constructor is useful for testing or replacing individual
    /// generation stages.
    ///
    /// @param parser                      registry report parser
    /// @param tagReportParser             vanilla tag file parser
    /// @param datapackRegistryDiscoverer      scanner that discovers datapack-driven registries missing from the report
    /// @param dataGenerator               marker-interface generator
    /// @param keysGenerator               typed registry-entry key generator
    /// @param datasetGenerator            runtime registry dataset generator
    /// @param registryKeyGenerator        central registry-key generator
    /// @param protocolIdGenerator         raw protocol ID constant generator
    /// @param blockReportParser           blocks report parser
    /// @param prismarineBlockReportParser prismarine block report parser
    /// @param blockStateGenerator         block type registration generator
    /// @param dimensionTypesGenerator     the dimension types generator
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

        this.parser = Objects.requireNonNull(parser, "The parser of a registry generator must not be null");
        this.tagReportParser = Objects.requireNonNull(tagReportParser, "The tag report parser of a registry generator must not be null");
        this.datapackRegistryDiscoverer = Objects.requireNonNull(datapackRegistryDiscoverer, "The datapack registry discoverer of a registry generator must not be null");
        this.dataGenerator = Objects.requireNonNull(dataGenerator, "The data generator of a registry generator must not be null");
        this.keysGenerator = Objects.requireNonNull(keysGenerator, "The keys generator of a registry generator must not be null");
        this.datasetGenerator = Objects.requireNonNull(datasetGenerator, "The dataset generator of a registry generator must not be null");
        this.registryKeyGenerator = Objects.requireNonNull(registryKeyGenerator, "The registry key generator of a registry generator must not be null");
        this.protocolIdGenerator = Objects.requireNonNull(protocolIdGenerator, "The protocol ID generator of a registry generator must not be null");
        this.blockReportParser = Objects.requireNonNull(blockReportParser, "The block report parser of a registry generator must not be null");
        this.prismarineBlockReportParser = Objects.requireNonNull(prismarineBlockReportParser, "The Prismarine block report parser of a registry generator must not be null");
        this.blockStateGenerator = Objects.requireNonNull(blockStateGenerator, "The block state generator of a registry generator must not be null");
        this.dimensionTypesGenerator = Objects.requireNonNull(dimensionTypesGenerator, "The dimension types generator of a registry generator must not be null");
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

    /// Parses a Mojang registry report and generates all configured
    /// Fidorial registry source files.
    ///
    /// @param registriesJson       path to Mojang's `registries.json`
    /// @param vanillaDataDirectory root of the vanilla data dump produced by the
    ///                             `--server` data generator flag (the directory
    ///                             directly containing `minecraft/`), used to
    ///                             resolve each registry's tags. May be `null` or
    ///                             non-existent, in which case the dataset is written
    ///                             with empty tags.
    /// @param outputDirectory      generated Java source root
    /// @param datasetDirectory     directory receiving `registries_dynamic.json`, or `null` to skip it
    /// @param registryTypes        the registries to generate
    /// @param protocolIdRegistries identifiers of the registries emitted as raw protocol ID constants
    /// @param registryKeyClass     fully qualified name of the class holding the registry keys: the
    ///                             API's `RegistryKey` itself, or a holder of its constants
    /// @param apiRegistryPackage   package of the API's `RegistryKey`, `TypedKey` and `TagKey`
    /// @param dataPackage          the subpackage for generated registry marker interfaces
    /// @param keysPackage          the subpackage for generated registry keys
    /// @param generateRegistryKey  whether to generate the registry key class
    /// @throws IOException if parsing or source generation fails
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

        Objects.requireNonNull(registriesJson, "The registries JSON passed to RegistryGenerator.generate() must not be null");
        Objects.requireNonNull(outputDirectory, "The output directory passed to RegistryGenerator.generate() must not be null");
        Objects.requireNonNull(registryTypes, "The registry types passed to RegistryGenerator.generate() must not be null");
        Objects.requireNonNull(protocolIdRegistries, "The protocol ID registries passed to RegistryGenerator.generate() must not be null");
        Objects.requireNonNull(registryKeyClass, "The registry key class passed to RegistryGenerator.generate() must not be null");
        Objects.requireNonNull(apiRegistryPackage, "The API registry package passed to RegistryGenerator.generate() must not be null");
        Objects.requireNonNull(dataPackage, "The data package passed to RegistryGenerator.generate() must not be null");
        Objects.requireNonNull(keysPackage, "The keys package passed to RegistryGenerator.generate() must not be null");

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

    /// Generates `RegistryValues`, the server-side values of every supported registry
    /// without a bound API type, and present in this version's data.
    ///
    /// @param registriesJson       path to Mojang's `registries.json`
    /// @param vanillaDataDirectory root of the vanilla data dump, may be `null`
    /// @param outputDirectory      generated Java source root
    /// @param valuesPackage        package `RegistryValues` is written into
    /// @param apiRegistryPackage   package of the API's `RegistryKey`
    /// @throws IOException if parsing or source generation fails
    public void generateRegistryValues(final Path registriesJson,
                                       final Path vanillaDataDirectory,
                                       final Path outputDirectory,
                                       final String valuesPackage,
                                       final String apiRegistryPackage) throws IOException {

        Objects.requireNonNull(registriesJson, "The registries JSON passed to RegistryGenerator.generateRegistryValues() must not be null");
        Objects.requireNonNull(outputDirectory, "The output directory passed to RegistryGenerator.generateRegistryValues() must not be null");
        Objects.requireNonNull(valuesPackage, "The values package passed to RegistryGenerator.generateRegistryValues() must not be null");
        Objects.requireNonNull(apiRegistryPackage, "The API registry package passed to RegistryGenerator.generateRegistryValues() must not be null");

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

    /// {@return the definition of a registry, from the report or, for a datapack registry, the vanilla data}
    private Optional<RegistryDefinition> resolve(final RegistriesHolder registries,
                                                 final Path vanillaDataDirectory,
                                                 final RegistryTypeDefinition registryType) throws IOException {
        final Optional<RegistryDefinition> reported = registries.registry(registryType.identifier());
        return reported.isPresent() ? reported : datapackRegistryDiscoverer.scan(vanillaDataDirectory, registryType);
    }

    /// Parses a Mojang packets report and generates packet identifier
    /// catalog classes.
    ///
    /// @param packetsJson     path to `packets.json`
    /// @param outputDirectory generated Java source root
    /// @throws IOException if parsing or source generation fails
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

    /// Parses a Mojang blocks report (and, optionally, a Prismarine `minecraft-data` blocks
    /// report for light emission/opacity) and generates `BlockStateIds`/`BlockStateProperties`
    /// (and, when Prismarine data is supplied, `BlockStateLightProperties`).
    ///
    /// @param blocksJson           path to Mojang's `blocks.json`
    /// @param prismarineBlocksJson path to Prismarine's `blocks.json`, or `null` to skip lighting
    /// @param outputDirectory      generated Java source root
    /// @param blockPackage         package holding the `BlockType`, `BlockProperty`, and
    ///                             `BlockRegistry` classes
    /// @param registryDataPackage  package for `BlockStateIds`/`BlockStateProperties`/
    ///                             `BlockStateLightProperties`
    /// @param blockTypeKeysPackage package holding the typed `BlockType` keys class (e.g. `BlockTypeKeys`)
    /// @throws IOException if parsing or source generation fails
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

    /// Generates `BlockProperties` from Mojang's `blocks.json` report.
    ///
    /// @param blocksJson      path to Mojang's `blocks.json`
    /// @param outputDirectory generated Java source root
    /// @param blockPackage    package of `BlockProperty`, where the class is written
    /// @throws IOException if parsing or source generation fails
    public void generateBlockProperties(final Path blocksJson, final Path outputDirectory, final String blockPackage) throws IOException {
        final List<BlockReportDefinition> blocks = blockReportParser.parse(blocksJson);
        new BlockPropertiesGenerator().generate(BlockPropertyCatalog.of(blocks), blockPackage, outputDirectory);
    }

    /// Generates `ItemProperties` from Mojang's item registry and Prismarine's
    /// items report.
    ///
    /// @param registriesJson      path to Mojang's `registries.json`
    /// @param prismarineItemsJson path to Prismarine's `items.json`
    /// @param itemComponents      Mojang's item components report, for the equipment slots: the
    ///                            per-item directory or the legacy `items.json`;
    ///                            `null` or missing to generate none
    /// @param outputDirectory     generated Java source root
    /// @param registryDataPackage package the generated class is written into
    /// @param itemKeysPackage     package holding the generated `ItemKeys` class
    ///
    /// @throws IOException if parsing or source generation fails
    public void generateItemProperties(final Path registriesJson,
                                       final Path prismarineItemsJson,
                                       final Path itemComponents,
                                       final Path outputDirectory,
                                       final String registryDataPackage,
                                       final String itemKeysPackage) throws IOException {

        Objects.requireNonNull(registriesJson, "The registries JSON passed to RegistryGenerator.generateItemProperties() must not be null");
        Objects.requireNonNull(prismarineItemsJson, "The Prismarine items JSON passed to RegistryGenerator.generateItemProperties() must not be null");
        Objects.requireNonNull(outputDirectory, "The output directory passed to RegistryGenerator.generateItemProperties() must not be null");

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

    /// Generates the `BlockEntityTypeBlocks` class from Mojang's block and block entity
    /// type registries and Prismarine's block entities report.
    ///
    /// @param registriesJson             path to Mojang's `registries.json`
    /// @param prismarineBlockEntities    path to Prismarine's `blockEntities.json`
    /// @param outputDirectory            generated Java source root
    /// @param registryDataPackage        package the class is written into
    /// @param blockTypeKeysPackage       package holding `BlockTypeKeys`
    /// @param blockEntityTypeKeysPackage package holding `BlockEntityTypeKeys`
    ///
    /// @throws IOException if a report cannot be read or the class cannot be written
    public void generateBlockEntityTypeBlocks(final Path registriesJson,
                                              final Path prismarineBlockEntities,
                                              final Path outputDirectory,
                                              final String registryDataPackage,
                                              final String blockTypeKeysPackage,
                                              final String blockEntityTypeKeysPackage) throws IOException {

        Objects.requireNonNull(registriesJson, "The registries JSON passed to RegistryGenerator.generateBlockEntityTypeBlocks() must not be null");
        Objects.requireNonNull(prismarineBlockEntities, "The Prismarine block entities passed to RegistryGenerator.generateBlockEntityTypeBlocks() must not be null");
        Objects.requireNonNull(outputDirectory, "The output directory passed to RegistryGenerator.generateBlockEntityTypeBlocks() must not be null");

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

    /// Generates the `EntityTypes` class from Mojang's entity registry and
    /// Prismarine's entities report.
    ///
    /// @param registriesJson         path to Mojang's `registries.json`
    /// @param prismarineEntitiesJson path to Prismarine's `entities.json`
    /// @param outputDirectory        generated Java source root
    /// @param entityPackage          package the class is written into
    ///
    /// @throws IOException if parsing or source generation fails, or if the entity
    ///                     registry is absent from the report
    public void generateEntityTypes(final Path registriesJson,
                                    final Path prismarineEntitiesJson,
                                    final Path outputDirectory,
                                    final String entityPackage) throws IOException {

        Objects.requireNonNull(registriesJson, "The registries JSON passed to RegistryGenerator.generateEntityTypes() must not be null");
        Objects.requireNonNull(prismarineEntitiesJson, "The Prismarine entities JSON passed to RegistryGenerator.generateEntityTypes() must not be null");
        Objects.requireNonNull(outputDirectory, "The output directory passed to RegistryGenerator.generateEntityTypes() must not be null");
        Objects.requireNonNull(entityPackage, "The entity package passed to RegistryGenerator.generateEntityTypes() must not be null");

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

    /// Generates `EntityProperties` from Mojang's entity registry and Prismarine's
    /// entities report.
    ///
    /// @param registriesJson         path to Mojang's `registries.json`
    /// @param prismarineEntitiesJson path to Prismarine's `entities.json`
    /// @param outputDirectory        generated Java source root
    /// @param registryDataPackage    package the generated class is written into
    ///
    /// @throws IOException if parsing or source generation fails
    public void generateEntityProperties(final Path registriesJson,
                                         final Path prismarineEntitiesJson,
                                         final Path outputDirectory,
                                         final String registryDataPackage) throws IOException {

        Objects.requireNonNull(registriesJson, "The registries JSON passed to RegistryGenerator.generateEntityProperties() must not be null");
        Objects.requireNonNull(prismarineEntitiesJson, "The Prismarine entities JSON passed to RegistryGenerator.generateEntityProperties() must not be null");
        Objects.requireNonNull(outputDirectory, "The output directory passed to RegistryGenerator.generateEntityProperties() must not be null");
        Objects.requireNonNull(registryDataPackage, "The registry data package passed to RegistryGenerator.generateEntityProperties() must not be null");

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

    /// Generates `FrozenRegistries` from Mojang's registry report and tag files.
    ///
    /// Tags are resolved here rather than left to the runtime dataset: a frozen
    /// registry is never sent in `registry_data`, so `FrozenRegistries` is
    /// the only place the server can learn about it.
    ///
    /// @param registriesJson       path to Mojang's `registries.json`
    /// @param vanillaDataDirectory root of the vanilla data dump produced by the
    ///                             `--server` data generator flag (the directory
    ///                             directly containing `minecraft/`). May be
    ///                             `null` or non-existent, in which case every
    ///                             frozen registry is emitted with no tags.
    /// @param outputDirectory      generated Java source root
    /// @param registryDataPackage  package the class is written into
    /// @param frozenRegistries     namespaced identifiers of the registries to emit
    /// @throws IOException if a registry is missing, or if generation fails
    public void generateFrozenRegistries(final Path registriesJson,
                                         final Path vanillaDataDirectory,
                                         final Path outputDirectory,
                                         final String registryDataPackage,
                                         final List<String> frozenRegistries) throws IOException {

        Objects.requireNonNull(registriesJson, "The registries JSON passed to RegistryGenerator.generateFrozenRegistries() must not be null");
        Objects.requireNonNull(outputDirectory, "The output directory passed to RegistryGenerator.generateFrozenRegistries() must not be null");
        Objects.requireNonNull(registryDataPackage, "The registry data package passed to RegistryGenerator.generateFrozenRegistries() must not be null");
        Objects.requireNonNull(frozenRegistries, "The frozen registries passed to RegistryGenerator.generateFrozenRegistries() must not be null");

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

    /// Strips the namespace off a registry identifier, e.g. `minecraft:worldgen/biome`
    /// → `worldgen/biome`, which is how the tag directories are laid out.
    private static String registryPath(final String identifier) {
        final int separator = identifier.indexOf(':');
        return separator < 0 ? identifier : identifier.substring(separator + 1);
    }

    /// Expands a bare identifier into its explicit `minecraft` form.
    private static String namespaced(final String identifier) {
        return identifier.indexOf(':') < 0 ? "minecraft:" + identifier : identifier;
    }

    /// Verifies that the registry report exists and can be read.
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
