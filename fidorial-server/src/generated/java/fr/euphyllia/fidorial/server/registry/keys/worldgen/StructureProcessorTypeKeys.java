package fr.euphyllia.fidorial.server.registry.keys.worldgen;

import fr.euphyllia.fidorial.server.registry.ServerRegistryKey;
import fr.euphyllia.fidorial.server.registry.data.worldgen.StructureProcessorType;
import fr.fidorial.annotation.MinecraftData;
import fr.fidorial.registry.TypedKey;
import java.util.List;
import java.util.stream.Stream;
import net.kyori.adventure.key.KeyPattern;

/**
 * Typed keys for entries in the {@code minecraft:worldgen/structure_processor} registry.
 */
@MinecraftData
public final class StructureProcessorTypeKeys {
    /**
     * Key for {@code minecraft:blackstone_replace}.
     */
    public static final TypedKey<StructureProcessorType> BLACKSTONE_REPLACE = create("blackstone_replace");

    /**
     * Key for {@code minecraft:block_age}.
     */
    public static final TypedKey<StructureProcessorType> BLOCK_AGE = create("block_age");

    /**
     * Key for {@code minecraft:block_ignore}.
     */
    public static final TypedKey<StructureProcessorType> BLOCK_IGNORE = create("block_ignore");

    /**
     * Key for {@code minecraft:block_rot}.
     */
    public static final TypedKey<StructureProcessorType> BLOCK_ROT = create("block_rot");

    /**
     * Key for {@code minecraft:capped}.
     */
    public static final TypedKey<StructureProcessorType> CAPPED = create("capped");

    /**
     * Key for {@code minecraft:gravity}.
     */
    public static final TypedKey<StructureProcessorType> GRAVITY = create("gravity");

    /**
     * Key for {@code minecraft:jigsaw_replacement}.
     */
    public static final TypedKey<StructureProcessorType> JIGSAW_REPLACEMENT = create("jigsaw_replacement");

    /**
     * Key for {@code minecraft:lava_submerged_block}.
     */
    public static final TypedKey<StructureProcessorType> LAVA_SUBMERGED_BLOCK = create("lava_submerged_block");

    /**
     * Key for {@code minecraft:nop}.
     */
    public static final TypedKey<StructureProcessorType> NOP = create("nop");

    /**
     * Key for {@code minecraft:protected_blocks}.
     */
    public static final TypedKey<StructureProcessorType> PROTECTED_BLOCKS = create("protected_blocks");

    /**
     * Key for {@code minecraft:rule}.
     */
    public static final TypedKey<StructureProcessorType> RULE = create("rule");

    private static final List<TypedKey<StructureProcessorType>> VALUES = List.of(
        BLACKSTONE_REPLACE,
        BLOCK_AGE,
        BLOCK_IGNORE,
        BLOCK_ROT,
        CAPPED,
        GRAVITY,
        JIGSAW_REPLACEMENT,
        LAVA_SUBMERGED_BLOCK,
        NOP,
        PROTECTED_BLOCKS,
        RULE
    );

    private StructureProcessorTypeKeys() {
        throw new UnsupportedOperationException("StructureProcessorTypeKeys cannot be instantiated.");
    }

    private static TypedKey<StructureProcessorType> create(@KeyPattern final String value) {
        return TypedKey.withRegistry(ServerRegistryKey.STRUCTURE_PROCESSOR, value);
    }

    /**
     * Returns a stream containing all keys declared by this class.
     *
     * @return a stream of registry keys
     */
    public static Stream<TypedKey<StructureProcessorType>> values() {
        return VALUES.stream();
    }
}
