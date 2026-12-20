package fr.fidorial.registrygen;

import com.palantir.javapoet.AnnotationSpec;
import com.palantir.javapoet.ClassName;
import com.palantir.javapoet.JavaFile;
import com.palantir.javapoet.ParameterizedTypeName;
import com.palantir.javapoet.TypeName;
import com.palantir.javapoet.WildcardTypeName;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Locale;
import java.util.Objects;

/// Utilities utilized during the generation of the actual class files.
///
/// @since 0.1.0
public final class GenerationUtils {

    /// The annotation of a generated type holding Minecraft data.
    public static final AnnotationSpec MINECRAFT_DATA = AnnotationSpec.builder(ClassName.get("fr.fidorial.annotation", "MinecraftData")).build();

    /// The Guava class the generated sources check their arguments with.
    public static final ClassName PRECONDITIONS = ClassName.get("com.google.common.base", "Preconditions");

    private GenerationUtils() {
        throw new UnsupportedOperationException();
    }

    /// Converts a Minecraft identifier into a Java constant name.
    ///
    /// minecraft:attack_damage -> ATTACK_DAMAGE
    /// minecraft:oak_log -> OAK_LOG
    public static String constantName(final String identifier) {

        final String path = path(identifier);

        String result = path.replace('/', '_')
                .replace('-', '_')
                .replace('.', '_')
                .replace(':', '_')
                .toUpperCase(Locale.ROOT);

        result = result.replaceAll("[^A-Z0-9_]", "_");
        result = result.replaceAll("_+", "_");

        if (!result.isEmpty() && Character.isDigit(result.charAt(0))) {
            result = "_" + result;
        }

        return result;
    }

    public static String constantName(final String identifier, final boolean stripSlash) {
        String path = path(identifier);
        if (stripSlash) {

            final String[] parts = path.split("/");
            path = parts[parts.length - 1];
        }
        return constantName(path);
    }

    /// Converts a Minecraft identifier into PascalCase.
    ///
    /// minecraft:attack_damage -> AttackDamage
    /// minecraft:oak_log -> OakLog
    public static String className(final String identifier) {

        final String path = path(identifier);

        final StringBuilder builder = new StringBuilder();

        boolean capitalize = true;

        for (final char c : path.toCharArray()) {

            if (c == '_' || c == '-' || c == '/' || c == '.') {
                capitalize = true;
                continue;
            }

            builder.append((capitalize) ? Character.toUpperCase(c) : c);

            capitalize = false;
        }

        return builder.toString();
    }

    /// Returns the path portion of a Minecraft identifier.
    ///
    /// minecraft:oak_log -> oak_log
    public static String path(final String identifier) {

        final int colon = identifier.indexOf(':');

        return (colon >= 0) ? identifier.substring(colon + 1) : identifier;
    }

    /// Converts a qualified type name into a type, where a trailing `<?>` makes it a wildcard parameterization.
    ///
    /// fr.fidorial.item.data.DataComponentType<?> -> DataComponentType<?>
    public static TypeName typeName(final String qualifiedName) {
        if (qualifiedName.endsWith("<?>")) {
            final ClassName raw = ClassName.bestGuess(qualifiedName.substring(0, qualifiedName.length() - 3));
            return ParameterizedTypeName.get(raw, WildcardTypeName.subtypeOf(Object.class));
        }
        return ClassName.bestGuess(qualifiedName);
    }

    /// Writes a generated source file under `outputDirectory`, as [JavaFile#writeTo(Path)] does, with its
    /// documentation comments written as Markdown (`///`) rather than `/** */`.
    ///
    /// JavaPoet only writes `/** */` comments, so they are rewritten line by line: the text given to
    /// `addJavadoc` is expected to be Markdown already.
    ///
    /// @param file            the source file
    /// @param outputDirectory the root of the source tree
    /// @throws IOException if the file cannot be written
    public static void write(final JavaFile file, final Path outputDirectory) throws IOException {
        Objects.requireNonNull(file, "The file passed to GenerationUtils.write() must not be null");
        Objects.requireNonNull(outputDirectory, "The output directory passed to GenerationUtils.write() must not be null");
        final Path directory = file.packageName().isEmpty()
                ? outputDirectory
                : outputDirectory.resolve(file.packageName().replace('.', File.separatorChar));
        Files.createDirectories(directory);
        Files.writeString(directory.resolve(file.typeSpec().name() + ".java"), markdownDocComments(file.toString()),
                StandardCharsets.UTF_8);
    }

    /// {@return the source with each `/** */` comment JavaPoet wrote turned into `///` lines}
    ///
    /// @param source a source file written by JavaPoet
    static String markdownDocComments(final String source) {
        final StringBuilder out = new StringBuilder(source.length());
        String indent = null;
        for (final String line : source.split("\n", -1)) {
            final String trimmed = line.strip();
            if (indent == null && trimmed.equals("/**")) {
                indent = line.substring(0, line.indexOf('/'));
                continue;
            }
            if (indent != null) {
                if (trimmed.equals("*/")) {
                    indent = null;
                    continue;
                }
                final String text = trimmed.startsWith("* ") ? line.substring(line.indexOf('*') + 2) : "";
                out.append(indent).append("///").append(text.isEmpty() ? "" : " " + text).append('\n');
                continue;
            }
            out.append(line).append('\n');
        }
        return out.substring(0, out.length() - 1);
    }
}
