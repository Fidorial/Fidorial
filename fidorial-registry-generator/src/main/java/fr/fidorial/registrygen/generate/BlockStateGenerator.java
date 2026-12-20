package fr.fidorial.registrygen.generate;

import com.palantir.javapoet.ClassName;
import com.palantir.javapoet.CodeBlock;
import com.palantir.javapoet.FieldSpec;
import com.palantir.javapoet.JavaFile;
import com.palantir.javapoet.MethodSpec;
import com.palantir.javapoet.ParameterSpec;
import com.palantir.javapoet.ParameterizedTypeName;
import com.palantir.javapoet.TypeName;
import com.palantir.javapoet.TypeSpec;
import fr.fidorial.registrygen.GenerationUtils;
import fr.fidorial.registrygen.model.BlockPropertyCatalog;
import fr.fidorial.registrygen.model.BlockPropertyDefinition;
import fr.fidorial.registrygen.model.BlockReportDefinition;
import fr.fidorial.registrygen.model.PrismarineBlockLightPropertiesDefinition;
import fr.fidorial.registrygen.model.SupportedRegistries;

import javax.lang.model.element.Modifier;
import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.stream.IntStream;
import java.util.stream.Stream;

/// Generates block state files from Mojang's `reports/blocks.json`.
///
/// @since 0.1.0
public final class BlockStateGenerator {

    private static final String PROTOCOL_IDS_CLASS_NAME = "BlockStateIds";
    private static final String LIGHT_PROPERTIES_CLASS_NAME = "BlockStateLightProperties";

    private static final int NETWORK_BLOCKS_PER_METHOD = 150; // 64kb limit

    private static final int DEFAULT_EMISSION = 0;
    private static final int DEFAULT_OPACITY = 15; // fully opaque fallback for unmatched blocks

    private static final ClassName LIST = ClassName.get(List.class);
    private static final ClassName OBJECT_2_INT_OPEN_HASH_MAP =
            ClassName.get("it.unimi.dsi.fastutil.objects", "Object2IntOpenHashMap");
    private static final ClassName STREAM = ClassName.get(Stream.class);
    private static final ClassName CONSUMER = ClassName.get(Consumer.class);

    /// Generates `BlockStateIds`, and — when Prismarine lighting data is supplied —
    /// `BlockStateLightProperties`.
    ///
    /// @param blocks               parsed Mojang block definitions
    /// @param lighting             Prismarine light emission/opacity, keyed by plain block name;
    ///                             pass [Map#of()] to skip `BlockStateLightProperties` generation
    /// @param blockPackage         package holding the `BlockType`, `BlockProperty`, and
    ///                             `BlockRegistry` classes
    /// @param registryDataPackage  package for `BlockStateIds`/`BlockStateLightProperties`
    /// @param blockTypeKeysPackage package holding the typed `BlockType` keys class (e.g. `BlockTypeKeys`)
    /// @param outputDirectory      generated Java source root
    /// @throws IOException if a generated file cannot be written
    public void generate(final List<BlockReportDefinition> blocks,
                         final Map<String, PrismarineBlockLightPropertiesDefinition> lighting,
                         final String blockPackage,
                         final String registryDataPackage,
                         final String blockTypeKeysPackage,
                         final Path outputDirectory) throws IOException {

        Objects.requireNonNull(blocks, "The blocks passed to BlockStateGenerator.generate() must not be null");
        Objects.requireNonNull(lighting, "The lighting passed to BlockStateGenerator.generate() must not be null");
        Objects.requireNonNull(blockPackage, "The block package passed to BlockStateGenerator.generate() must not be null");
        Objects.requireNonNull(registryDataPackage, "The registry data package passed to BlockStateGenerator.generate() must not be null");
        Objects.requireNonNull(blockTypeKeysPackage, "The block type keys package passed to BlockStateGenerator.generate() must not be null");
        Objects.requireNonNull(outputDirectory, "The output directory passed to BlockStateGenerator.generate() must not be null");

        final Packages pkgs = new Packages(blockPackage, registryDataPackage, blockTypeKeysPackage);

        generateProtocolIds(blocks, BlockPropertyCatalog.of(blocks), pkgs, outputDirectory);

        if (!lighting.isEmpty()) {
            generateLightProperties(blocks, lighting, pkgs, outputDirectory);
        }
    }

    /// Bundles every [ClassName]/[ParameterizedTypeName] the private generation
    /// helpers need, resolved once per [#generate] call from the configured packages.
    private record Packages(ParameterizedTypeName key, ClassName blockType, ClassName blockProperties, ClassName blockRegistry,
                            ClassName blockTypeKeys, String dataPackage, ParameterizedTypeName lightMapType) {

        Packages(final String blockPackage, final String registryDataPackage, final String blockTypeKeysPackage) {
            this(
                    ParameterizedTypeName.get(ClassName.get("fr.fidorial.registry", "TypedKey"), ClassName.get(blockPackage, "BlockType")),
                    ClassName.get(blockPackage, "BlockType"),
                    ClassName.get(blockPackage, BlockPropertiesGenerator.CLASS_NAME),
                    ClassName.get(blockPackage, "BlockRegistry"),
                    ClassName.get(SupportedRegistries.BLOCK.keysPackage(blockTypeKeysPackage), SupportedRegistries.BLOCK.keysClassName()),
                    registryDataPackage,
                    ParameterizedTypeName.get(OBJECT_2_INT_OPEN_HASH_MAP,
                            ParameterizedTypeName.get(ClassName.get("fr.fidorial.registry", "TypedKey"), ClassName.get(blockPackage, "BlockType")))
            );
        }
    }

    /// Generates `BlockStateIds`, registering every block type and its
    /// full network state table with a `BlockRegistry`.
    private void generateProtocolIds(final List<BlockReportDefinition> blocks, final BlockPropertyCatalog catalog, final Packages pkgs,
                                     final Path outputDirectory) throws IOException {

        final TypeSpec.Builder protocolIds = TypeSpec.classBuilder(PROTOCOL_IDS_CLASS_NAME)
                .addModifiers(Modifier.PUBLIC, Modifier.FINAL)
                .addAnnotation(GenerationUtils.MINECRAFT_DATA)
                .addJavadoc("Registers every block type and its full network state table.\n\n")
                .addJavadoc("Generated from Mojang's registry report; do not edit.\n")
                .addMethod(createPrivateConstructor(PROTOCOL_IDS_CLASS_NAME));

        final int stateCount = blocks.stream()
                .flatMapToInt(block -> IntStream.of(block.stateIdsInOrder()))
                .max()
                .orElse(-1) + 1;

        protocolIds.addField(FieldSpec.builder(TypeName.INT, "STATE_COUNT", Modifier.PUBLIC, Modifier.STATIC, Modifier.FINAL)
                .addJavadoc("Total number of block states.\n")
                .initializer("$L", stateCount)
                .build());

        protocolIds.addField(FieldSpec.builder(TypeName.INT, "BLOCK_COUNT", Modifier.PUBLIC, Modifier.STATIC, Modifier.FINAL)
                .addJavadoc("Total number of block types.\n")
                .initializer("$L", blocks.size())
                .build());

        addProtocolIdRegistrationMethods(protocolIds, blocks, catalog, pkgs);

        GenerationUtils.write(JavaFile.builder(pkgs.dataPackage(), protocolIds.build()).indent("    ").skipJavaLangImports(true).build(), outputDirectory);
    }

    private static void addProtocolIdRegistrationMethods(final TypeSpec.Builder protocolIds,
                                                         final List<BlockReportDefinition> blocks,
                                                         final BlockPropertyCatalog catalog,
                                                         final Packages pkgs) {

        final ParameterSpec registryParameter = ParameterSpec.builder(pkgs.blockRegistry(), "registry", Modifier.FINAL).build();
        final ClassName protocolIdsClassName = ClassName.get(pkgs.dataPackage(), PROTOCOL_IDS_CLASS_NAME);

        final List<String> chunkMethodNames = new ArrayList<>();
        int chunkIndex = 0;
        for (int start = 0; start < blocks.size(); start += NETWORK_BLOCKS_PER_METHOD) {

            final int end = Math.min(start + NETWORK_BLOCKS_PER_METHOD, blocks.size());
            final String chunkMethodName = "register" + chunkIndex;

            protocolIds.addMethod(createRegistrationChunkMethod(chunkMethodName, registryParameter, blocks.subList(start, end), catalog, pkgs));
            chunkMethodNames.add(chunkMethodName);

            chunkIndex++;
        }

        protocolIds.addMethod(createRegisterAllMethod(registryParameter, chunkMethodNames, protocolIdsClassName, pkgs));
    }

    private static MethodSpec createRegisterAllMethod(final ParameterSpec registryParameter,
                                                      final List<String> chunkMethodNames,
                                                      final ClassName protocolIdsClassName,
                                                      final Packages pkgs) {

        final MethodSpec.Builder registerAll = MethodSpec.methodBuilder("registerAll")
                .addModifiers(Modifier.PUBLIC, Modifier.STATIC)
                .addParameter(registryParameter)
                .addJavadoc("Registers every generated block type with the given registry.\n\n")
                .addJavadoc("@param registry the registry to populate\n");

        if (chunkMethodNames.size() <= 1) {
            for (final String chunkMethodName : chunkMethodNames) {
                registerAll.addStatement("$N($N)", chunkMethodName, registryParameter);
            }
            return registerAll.build();
        }

        final ParameterizedTypeName consumerType = ParameterizedTypeName.get(CONSUMER, pkgs.blockRegistry());

        final CodeBlock.Builder body = CodeBlock.builder();
        body.add("$T.of(\n", STREAM).indent();
        for (int i = 0; i < chunkMethodNames.size(); i++) {
            final String chunkMethodName = chunkMethodNames.get(i);
            if (i == 0) {
                body.add("($T) $T::$N", consumerType, protocolIdsClassName, chunkMethodName);
            } else {
                body.add("$T::$N", protocolIdsClassName, chunkMethodName);
            }
            body.add(i < chunkMethodNames.size() - 1 ? ",\n" : "\n");
        }
        body.unindent().add(")\n");
        body.add(".parallel()\n");
        body.add(".forEach($N -> $N.accept($N));\n", "fn", "fn", registryParameter);

        return registerAll.addCode(body.build()).build();
    }

    private static MethodSpec createRegistrationChunkMethod(final String methodName,
                                                            final ParameterSpec registryParameter,
                                                            final List<BlockReportDefinition> blocks,
                                                            final BlockPropertyCatalog catalog,
                                                            final Packages pkgs) {

        final MethodSpec.Builder chunkMethod = MethodSpec.methodBuilder(methodName)
                .addModifiers(Modifier.PRIVATE, Modifier.STATIC)
                .addParameter(registryParameter);

        for (final BlockReportDefinition block : blocks) {
            chunkMethod.addStatement("$N.register($L)", registryParameter, createBlockTypeInitializer(block, catalog, pkgs));
        }

        return chunkMethod.build();
    }

    private static CodeBlock createBlockTypeInitializer(final BlockReportDefinition block, final BlockPropertyCatalog catalog,
                                                        final Packages pkgs) {

        final int[] stateIds = block.stateIdsInOrder();
        return CodeBlock.of("$T.of($T.$N, $L, $L, $L)",
                pkgs.blockType(),
                pkgs.blockTypeKeys(),
                keysFieldName(block.identifier()),
                createPropertiesInitializer(block.properties(), catalog, pkgs),
                consecutive(stateIds) ? CodeBlock.of("$L", stateIds[0]) : createStateIdsInitializer(stateIds),
                block.defaultOrdinal());
    }

    private static boolean consecutive(final int[] stateIds) {
        for (int index = 1; index < stateIds.length; index++) {
            if (stateIds[index] != stateIds[0] + index) {
                return false;
            }
        }
        return true;
    }

    /// Generates `BlockStateLightProperties`, registering per-block light emission/opacity
    /// sourced from PrismarineJS's `minecraft-data` (Mojang's own report doesn't expose this).
    private void generateLightProperties(final List<BlockReportDefinition> blocks,
                                         final Map<String, PrismarineBlockLightPropertiesDefinition> lighting,
                                         final Packages pkgs,
                                         final Path outputDirectory) throws IOException {

        final TypeSpec.Builder lightProperties = TypeSpec.classBuilder(LIGHT_PROPERTIES_CLASS_NAME)
                .addModifiers(Modifier.PUBLIC, Modifier.FINAL)
                .addAnnotation(GenerationUtils.MINECRAFT_DATA)
                .addJavadoc("Per-block light emission/opacity, sourced from PrismarineJS's `minecraft-data`.\n\n")
                .addJavadoc("Generated from Prismarine's blocks report; do not edit.\n")
                .addField(createLightMapField("EMISSION", pkgs, blocks.size()))
                .addField(createLightMapField("OPACITY", pkgs, blocks.size()))
                .addStaticBlock(createLightDefaultsInitializer())
                .addMethod(createPrivateConstructor(LIGHT_PROPERTIES_CLASS_NAME))
                .addMethod(createLightAccessor("emission", "EMISSION", DEFAULT_EMISSION, pkgs))
                .addMethod(createLightAccessor("opacity", "OPACITY", DEFAULT_OPACITY, pkgs))
                .addMethod(createLightRegisterHelper(pkgs));

        addLightRegistrationMethods(lightProperties, blocks, lighting, pkgs);

        GenerationUtils.write(JavaFile.builder(pkgs.dataPackage(), lightProperties.build()).indent("    ").skipJavaLangImports(true).build(), outputDirectory);
    }

    private static FieldSpec createLightMapField(final String name, final Packages pkgs, final int size) {
        return FieldSpec.builder(pkgs.lightMapType(), name, Modifier.PRIVATE, Modifier.STATIC, Modifier.FINAL)
                .initializer("new $T<>($L)", OBJECT_2_INT_OPEN_HASH_MAP, size)
                .build();
    }

    private static CodeBlock createLightDefaultsInitializer() {
        return CodeBlock.builder()
                .addStatement("OPACITY.defaultReturnValue($L)", DEFAULT_OPACITY)
                .build();
    }

    private static MethodSpec createLightAccessor(final String methodName, final String mapFieldName, final int defaultValue, final Packages pkgs) {

        final ParameterSpec keyParameter = ParameterSpec.builder(pkgs.key(), "key", Modifier.FINAL).build();

        return MethodSpec.methodBuilder(methodName)
                .addModifiers(Modifier.PUBLIC, Modifier.STATIC)
                .returns(TypeName.INT)
                .addParameter(keyParameter)
                .addJavadoc("@param key the block\n")
                .addJavadoc("@return `" + defaultValue + "` if the block has no recorded data\n")
                .addStatement("return $N.getInt($N)", mapFieldName, "key")
                .build();
    }

    private static MethodSpec createLightRegisterHelper(final Packages pkgs) {

        final ParameterSpec keyParameter = ParameterSpec.builder(pkgs.key(), "key", Modifier.FINAL).build();
        final ParameterSpec emissionParameter = ParameterSpec.builder(int.class, "emission", Modifier.FINAL).build();
        final ParameterSpec opacityParameter = ParameterSpec.builder(int.class, "opacity", Modifier.FINAL).build();

        return MethodSpec.methodBuilder("register")
                .addModifiers(Modifier.PRIVATE, Modifier.STATIC)
                .addParameter(keyParameter)
                .addParameter(emissionParameter)
                .addParameter(opacityParameter)
                .addStatement("EMISSION.put($N, $N)", "key", "emission")
                .addStatement("OPACITY.put($N, $N)", "key", "opacity")
                .build();
    }

    private static void addLightRegistrationMethods(final TypeSpec.Builder lightProperties,
                                                    final List<BlockReportDefinition> blocks,
                                                    final Map<String, PrismarineBlockLightPropertiesDefinition> lighting,
                                                    final Packages pkgs) {

        final List<BlockReportDefinition> known = new ArrayList<>();
        for (final BlockReportDefinition block : blocks) {
            if (lighting.containsKey(GenerationUtils.path(block.identifier()))) {
                known.add(block);
            } else {
                System.out.println("No Prismarine lighting data for: " + block.identifier());
            }
        }

        final MethodSpec.Builder bootstrap = MethodSpec.methodBuilder("bootstrap")
                .addModifiers(Modifier.PUBLIC, Modifier.STATIC);

        int chunkIndex = 0;
        for (int start = 0; start < known.size(); start += NETWORK_BLOCKS_PER_METHOD) {

            final int end = Math.min(start + NETWORK_BLOCKS_PER_METHOD, known.size());
            final String chunkMethodName = "registerLight" + chunkIndex;

            lightProperties.addMethod(createLightChunkMethod(chunkMethodName, known.subList(start, end), lighting, pkgs));
            bootstrap.addStatement("$N()", chunkMethodName);

            chunkIndex++;
        }

        lightProperties.addMethod(bootstrap.build());
    }

    private static MethodSpec createLightChunkMethod(final String methodName,
                                                     final List<BlockReportDefinition> blocks,
                                                     final Map<String, PrismarineBlockLightPropertiesDefinition> lighting,
                                                     final Packages pkgs) {

        final MethodSpec.Builder chunkMethod = MethodSpec.methodBuilder(methodName)
                .addModifiers(Modifier.PRIVATE, Modifier.STATIC);

        for (final BlockReportDefinition block : blocks) {
            final PrismarineBlockLightPropertiesDefinition entry = lighting.get(GenerationUtils.path(block.identifier()));
            chunkMethod.addStatement("register($T.$N, $L, $L)",
                    pkgs.blockTypeKeys(), keysFieldName(block.identifier()), entry.emitLight(), entry.filterLight());
        }

        return chunkMethod.build();
    }

    private static String keysFieldName(final String identifier) {
        return GenerationUtils.constantName(identifier);
    }

    private static MethodSpec createPrivateConstructor(final String className) {
        return MethodSpec.constructorBuilder()
                .addModifiers(Modifier.PRIVATE)
                .addStatement("throw new $T($S)", UnsupportedOperationException.class, className + " cannot be instantiated.")
                .build();
    }

    private static CodeBlock createPropertiesInitializer(final List<BlockPropertyDefinition> properties, final BlockPropertyCatalog catalog,
                                                         final Packages pkgs) {

        if (properties.isEmpty()) {
            return CodeBlock.of("$T.of()", LIST);
        }

        final CodeBlock.Builder initializer = CodeBlock.builder().add("$T.of(\n", LIST).indent();

        for (int index = 0; index < properties.size(); index++) {

            final BlockPropertyDefinition property = properties.get(index);
            initializer.add("$T.$N", pkgs.blockProperties(), catalog.entry(property).constant());

            initializer.add(index < properties.size() - 1 ? ",\n" : "\n");
        }

        return initializer.unindent().add(")").build();
    }

    private static CodeBlock createStateIdsInitializer(final int[] stateIds) {

        final CodeBlock.Builder initializer = CodeBlock.builder().add("new int[] {");

        for (int index = 0; index < stateIds.length; index++) {
            initializer.add("$L", stateIds[index]);
            if (index < stateIds.length - 1) {
                initializer.add(", ");
            }
        }

        return initializer.add("}").build();
    }
}
