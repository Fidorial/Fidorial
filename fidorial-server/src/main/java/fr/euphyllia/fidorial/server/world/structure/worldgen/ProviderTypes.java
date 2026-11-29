package fr.euphyllia.fidorial.server.world.structure.worldgen;

import net.kyori.adventure.key.Key;

/**
 * The types of the {@link IntProvider int} and {@link HeightProvider height} providers of the data packs.
 */
final class ProviderTypes {

    static final Key CONSTANT = Key.key("constant");
    static final Key UNIFORM = Key.key("uniform");
    static final Key BIASED_TO_BOTTOM = Key.key("biased_to_bottom");
    static final Key VERY_BIASED_TO_BOTTOM = Key.key("very_biased_to_bottom");
    static final Key TRAPEZOID = Key.key("trapezoid");
    static final Key CLAMPED = Key.key("clamped");
    static final Key CLAMPED_NORMAL = Key.key("clamped_normal");
    static final Key WEIGHTED_LIST = Key.key("weighted_list");

    private ProviderTypes() {
    }
}
