package fr.fidorial.registrygen.generate;

import com.palantir.javapoet.ClassName;
import com.palantir.javapoet.FieldSpec;
import com.palantir.javapoet.JavaFile;
import com.palantir.javapoet.MethodSpec;
import com.palantir.javapoet.ParameterSpec;
import com.palantir.javapoet.ParameterizedTypeName;
import com.palantir.javapoet.TypeSpec;
import fr.fidorial.registrygen.GenerationUtils;
import fr.fidorial.registrygen.model.RegistryDefinition;
import fr.fidorial.registrygen.model.RegistryEntryDefinition;
import fr.fidorial.registrygen.model.RegistryTypeDefinition;

import javax.lang.model.element.Modifier;
import java.io.IOException;
import java.nio.file.Path;
import java.util.Optional;

/**
 * Generates {@code SoundEvents}: the definition of every vanilla sound event, each built from its key.
 *
 * @since 0.1.0
 */
public final class SoundEventsGenerator {

    private static final String PACKAGE = "fr.fidorial.sound";
    private static final ClassName SOUND_EVENT_DEFINITION = ClassName.get(PACKAGE, "SoundEventDefinition");

    public void generate(final RegistryTypeDefinition registryType, final RegistryDefinition registry,
                         final String apiRegistryPackage, final String registryKeysPackage,
                         final Path outputDirectory) throws IOException {
        final ClassName registryKeysClass = ClassName.get(registryKeysPackage, registryType.keysClassName());
        final ParameterizedTypeName typedKey = ParameterizedTypeName.get(ClassName.get(apiRegistryPackage, "TypedKey"), SOUND_EVENT_DEFINITION);

        final TypeSpec.Builder type = TypeSpec.classBuilder("SoundEvents")
                .addModifiers(Modifier.PUBLIC, Modifier.FINAL)
                .addAnnotation(GenerationUtils.MINECRAFT_DATA)
                .addJavadoc("""
                        The vanilla sound events, which can be played through Adventure.
                        <p>
                        For their registry keys, see {@link $T}.

                        @since 0.1.0
                        """, registryKeysClass);

        for (final RegistryEntryDefinition entry : registry.entries()) {
            final String fieldName = GenerationUtils.constantName(entry.identifier());
            type.addField(FieldSpec.builder(SOUND_EVENT_DEFINITION, fieldName, Modifier.PUBLIC, Modifier.STATIC, Modifier.FINAL)
                    .initializer("of($T.$N)", registryKeysClass, fieldName)
                    .addJavadoc("The {@code $L} sound event.\n", entry.identifier())
                    .build());
        }

        type.addMethod(MethodSpec.constructorBuilder()
                .addModifiers(Modifier.PRIVATE)
                .addStatement("throw new $T($S)", UnsupportedOperationException.class, "SoundEvents cannot be instantiated.")
                .build());

        type.addMethod(MethodSpec.methodBuilder("of")
                .addModifiers(Modifier.PUBLIC, Modifier.STATIC)
                .returns(SOUND_EVENT_DEFINITION)
                .addParameter(ParameterSpec.builder(typedKey, "key", Modifier.FINAL).build())
                .addJavadoc("""
                        {@return the definition of a registered sound event: the sound of its own key, heard at a range that
                        depends on its volume}

                        @param key the key of the sound event
                        @since 0.1.0
                        """)
                .addStatement("return new $T(key.key(), $T.empty())", SOUND_EVENT_DEFINITION, Optional.class)
                .build());

        JavaFile.builder(PACKAGE, type.build())
                .indent("    ")
                .skipJavaLangImports(true)
                .build()
                .writeTo(outputDirectory);
    }
}
