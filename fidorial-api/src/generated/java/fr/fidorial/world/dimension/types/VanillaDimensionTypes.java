package fr.fidorial.world.dimension.types;

import fr.fidorial.annotation.MinecraftData;
import fr.fidorial.registry.keys.DimensionTypeKeys;
import fr.fidorial.world.dimension.DimensionTypeDefinition;

/**
 * Provides the built-in Minecraft dimension type definitions.
 * <p>
 * These definitions correspond to the vanilla dimension types registered
 * by Minecraft and can be used when constructing or referencing vanilla
 * dimensions.
 *
 * @since 0.1.0
 */
@MinecraftData
public final class VanillaDimensionTypes {
    /**
     * The {@code minecraft:overworld} dimension type.
     *
     * @since 0.1.0
     */
    public static final DimensionTypeDefinition OVERWORLD = DimensionTypeDefinition.builder(DimensionTypeKeys.OVERWORLD).build();

    /**
     * The {@code minecraft:overworld_caves} dimension type.
     *
     * @since 0.1.0
     */
    public static final DimensionTypeDefinition OVERWORLD_CAVES = DimensionTypeDefinition.builder(DimensionTypeKeys.OVERWORLD_CAVES).build();

    /**
     * The {@code minecraft:the_end} dimension type.
     *
     * @since 0.1.0
     */
    public static final DimensionTypeDefinition THE_END = DimensionTypeDefinition.builder(DimensionTypeKeys.THE_END).build();

    /**
     * The {@code minecraft:the_nether} dimension type.
     *
     * @since 0.1.0
     */
    public static final DimensionTypeDefinition THE_NETHER = DimensionTypeDefinition.builder(DimensionTypeKeys.THE_NETHER).build();
}
