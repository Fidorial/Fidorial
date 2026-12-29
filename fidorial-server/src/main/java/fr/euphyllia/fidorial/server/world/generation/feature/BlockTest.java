package fr.euphyllia.fidorial.server.world.generation.feature;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import fr.euphyllia.fidorial.server.codecs.BlockStateCodecs;
import fr.euphyllia.fidorial.server.codecs.CommonCodecs;
import fr.euphyllia.fidorial.server.codecs.DispatchCodecs;
import fr.euphyllia.fidorial.server.codecs.RecordCodec;
import fr.euphyllia.fidorial.server.codecs.ReferenceCodecs;
import fr.euphyllia.fidorial.server.registry.ServerRegistryKey;
import fr.euphyllia.fidorial.server.registry.keys.worldgen.BlockPredicateTypeKeys;
import fr.euphyllia.fidorial.server.world.chunk.Heightmap;
import fr.euphyllia.fidorial.server.world.generation.value.HeightAnchor;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.math.Position;
import fr.fidorial.registry.KeySet;
import fr.fidorial.registry.RegistryKey;
import fr.fidorial.registry.TagKey;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.registry.data.Fluid;
import fr.fidorial.world.BlockFace;
import fr.fidorial.world.biome.BiomeDefinition;
import fr.fidorial.world.block.BlockData;
import fr.fidorial.world.block.BlockType;

import java.util.List;
import java.util.Map;
import java.util.Set;

/// A question about the world around a block, such as "is it air" or "can a sapling grow here".
@FunctionalInterface
public interface BlockTest {

    BlockTest ALWAYS = (_, _, _, _) -> true;

    BlockTest NEVER = (_, _, _, _) -> false;

    boolean test(DecorationRegion region, int x, int y, int z);

    default BlockTest negate() {
        return (region, x, y, z) -> !test(region, x, y, z);
    }

    /// A block test as the data writes it, made into a [BlockTest] for the palette of a generator.
    sealed interface Definition {

        Codec<Definition> CODEC = Codec.lazyInitialized(() -> DispatchCodecs.byType(ServerRegistryKey.BLOCK_PREDICATE_TYPE, List.of(
                DispatchCodecs.Typed.of(BlockPredicateTypeKeys.TRUE, True.class, MapCodec.unit(True::new)),
                DispatchCodecs.Typed.of(BlockPredicateTypeKeys.UNOBSTRUCTED, Unobstructed.class, Unobstructed.CODEC),
                DispatchCodecs.Typed.of(BlockPredicateTypeKeys.NOT, Not.class, Not.CODEC),
                DispatchCodecs.Typed.of(BlockPredicateTypeKeys.ALL_OF, AllOf.class, AllOf.CODEC),
                DispatchCodecs.Typed.of(BlockPredicateTypeKeys.ANY_OF, AnyOf.class, AnyOf.CODEC),
                DispatchCodecs.Typed.of(BlockPredicateTypeKeys.MATCHING_BLOCKS, MatchingBlocks.class, MatchingBlocks.CODEC),
                DispatchCodecs.Typed.of(BlockPredicateTypeKeys.MATCHING_BLOCK_TAG, MatchingBlockTag.class, MatchingBlockTag.CODEC),
                DispatchCodecs.Typed.of(BlockPredicateTypeKeys.MATCHING_FLUIDS, MatchingFluids.class, MatchingFluids.CODEC),
                DispatchCodecs.Typed.of(BlockPredicateTypeKeys.REPLACEABLE, Replaceable.class, Replaceable.CODEC),
                DispatchCodecs.Typed.of(BlockPredicateTypeKeys.SOLID, Solid.class, Solid.CODEC),
                DispatchCodecs.Typed.of(BlockPredicateTypeKeys.INSIDE_WORLD_BOUNDS, InsideWorldBounds.class, InsideWorldBounds.CODEC),
                DispatchCodecs.Typed.of(BlockPredicateTypeKeys.HAS_STURDY_FACE, HasSturdyFace.class, HasSturdyFace.CODEC),
                DispatchCodecs.Typed.of(BlockPredicateTypeKeys.WOULD_SURVIVE, WouldSurvive.class, WouldSurvive.CODEC),
                DispatchCodecs.Typed.of(BlockPredicateTypeKeys.BELOW_HEIGHTMAP, BelowHeightmap.class, BelowHeightmap.CODEC),
                DispatchCodecs.Typed.of(BlockPredicateTypeKeys.HEIGHT_RANGE, HeightRange.class, HeightRange.CODEC),
                DispatchCodecs.Typed.of(BlockPredicateTypeKeys.MATCHING_BIOMES, MatchingBiomes.class, MatchingBiomes.CODEC),
                DispatchCodecs.Typed.of(BlockPredicateTypeKeys.VOLUME_MATCH, VolumeMatch.class, VolumeMatch.CODEC))));

        BlockTest compile(FeatureLibrary library);

        record True() implements Definition {
            @Override
            public BlockTest compile(final FeatureLibrary library) {
                return ALWAYS;
            }
        }

        record Unobstructed(BlockPosition offset) implements Definition {
            static final MapCodec<Unobstructed> CODEC = RecordCodec.builder()
                    .optional("offset", Unobstructed::offset, CommonCodecs.BLOCK_POSITION, Position.block(0, 0, 0))
                    .buildMap(Unobstructed::new);

            @Override
            public BlockTest compile(final FeatureLibrary library) {
                return ALWAYS;
            }
        }

        record Not(Definition predicate) implements Definition {
            static final MapCodec<Not> CODEC = RecordCodec.builder()
                    .required("predicate", Not::predicate, Definition.CODEC)
                    .buildMap(Not::new);

            @Override
            public BlockTest compile(final FeatureLibrary library) {
                return predicate.compile(library).negate();
            }
        }

        record AllOf(List<Definition> predicates) implements Definition {
            static final MapCodec<AllOf> CODEC = RecordCodec.builder()
                    .required("predicates", AllOf::predicates, Definition.CODEC.listOf())
                    .buildMap(AllOf::new);

            @Override
            public BlockTest compile(final FeatureLibrary library) {
                final BlockTest[] parts = compileAll(library, predicates);
                return (region, x, y, z) -> {
                    for (final BlockTest part : parts) {
                        if (!part.test(region, x, y, z)) {
                            return false;
                        }
                    }
                    return true;
                };
            }
        }

        record AnyOf(List<Definition> predicates) implements Definition {
            static final MapCodec<AnyOf> CODEC = RecordCodec.builder()
                    .required("predicates", AnyOf::predicates, Definition.CODEC.listOf())
                    .buildMap(AnyOf::new);

            @Override
            public BlockTest compile(final FeatureLibrary library) {
                final BlockTest[] parts = compileAll(library, predicates);
                return (region, x, y, z) -> {
                    for (final BlockTest part : parts) {
                        if (part.test(region, x, y, z)) {
                            return true;
                        }
                    }
                    return false;
                };
            }
        }

        record MatchingBlocks(BlockPosition offset, KeySet<BlockType> blocks) implements Definition {
            static final MapCodec<MatchingBlocks> CODEC = RecordCodec.builder()
                    .optional("offset", MatchingBlocks::offset, offsetCodec(), Position.block(0, 0, 0))
                    .required("blocks", MatchingBlocks::blocks, ReferenceCodecs.keySet(RegistryKey.BLOCK))
                    .buildMap(MatchingBlocks::new);

            @Override
            public BlockTest compile(final FeatureLibrary library) {
                final StateFlags.Membership members = library.blockSet(blocks);
                final int ox = offset.blockX();
                final int oy = offset.blockY();
                final int oz = offset.blockZ();
                return (region, x, y, z) -> members.test(region.id(x + ox, y + oy, z + oz));
            }
        }

        record MatchingBlockTag(BlockPosition offset, TagKey<BlockType> tag) implements Definition {
            static final MapCodec<MatchingBlockTag> CODEC = RecordCodec.builder()
                    .optional("offset", MatchingBlockTag::offset, offsetCodec(), Position.block(0, 0, 0))
                    .required("tag", MatchingBlockTag::tag, ReferenceCodecs.tagId(RegistryKey.BLOCK))
                    .buildMap(MatchingBlockTag::new);

            @Override
            public BlockTest compile(final FeatureLibrary library) {
                final StateFlags.Membership members = library.context().states().membership(tag);
                final int ox = offset.blockX();
                final int oy = offset.blockY();
                final int oz = offset.blockZ();
                return (region, x, y, z) -> members.test(region.id(x + ox, y + oy, z + oz));
            }
        }

        record MatchingFluids(BlockPosition offset, KeySet<Fluid> fluids, Map<String, String> state) implements Definition {
            static final MapCodec<MatchingFluids> CODEC = RecordCodec.builder()
                    .optional("offset", MatchingFluids::offset, offsetCodec(), Position.block(0, 0, 0))
                    .required("fluids", MatchingFluids::fluids, ReferenceCodecs.keySet(RegistryKey.FLUID))
                    .optional("state", MatchingFluids::state, Codec.unboundedMap(Codec.STRING, Codec.STRING), Map.of())
                    .buildMap(MatchingFluids::new);

            @Override
            public BlockTest compile(final FeatureLibrary library) {
                if (fluids.isTag()) {
                    throw new IllegalArgumentException("fluid tags are not supported");
                }
                final Set<TypedKey<Fluid>> accepted = fluids.keys();
                final String source = state.get("source");
                final int sourceRule = source == null ? 0 : Boolean.parseBoolean(source) ? 1 : -1;
                final StateFlags states = library.context().states();
                final int ox = offset.blockX();
                final int oy = offset.blockY();
                final int oz = offset.blockZ();
                return (region, x, y, z) -> {
                    final char id = region.id(x + ox, y + oy, z + oz);
                    if (!accepted.contains(states.fluid(id))) {
                        return false;
                    }
                    return sourceRule == 0 || (sourceRule > 0) == states.has(id, StateFlags.WATER_SOURCE | StateFlags.LAVA_SOURCE);
                };
            }
        }

        record Replaceable(BlockPosition offset) implements Definition {
            static final MapCodec<Replaceable> CODEC = RecordCodec.builder()
                    .optional("offset", Replaceable::offset, offsetCodec(), Position.block(0, 0, 0))
                    .buildMap(Replaceable::new);

            @Override
            public BlockTest compile(final FeatureLibrary library) {
                final int ox = offset.blockX();
                final int oy = offset.blockY();
                final int oz = offset.blockZ();
                return (region, x, y, z) -> region.has(x + ox, y + oy, z + oz, StateFlags.REPLACEABLE);
            }
        }

        record Solid(BlockPosition offset) implements Definition {
            static final MapCodec<Solid> CODEC = RecordCodec.builder()
                    .optional("offset", Solid::offset, offsetCodec(), Position.block(0, 0, 0))
                    .buildMap(Solid::new);

            @Override
            public BlockTest compile(final FeatureLibrary library) {
                final int ox = offset.blockX();
                final int oy = offset.blockY();
                final int oz = offset.blockZ();
                return (region, x, y, z) -> region.has(x + ox, y + oy, z + oz, StateFlags.SOLID);
            }
        }

        record InsideWorldBounds(BlockPosition offset) implements Definition {
            static final MapCodec<InsideWorldBounds> CODEC = RecordCodec.builder()
                    .optional("offset", InsideWorldBounds::offset, offsetCodec(), Position.block(0, 0, 0))
                    .buildMap(InsideWorldBounds::new);

            @Override
            public BlockTest compile(final FeatureLibrary library) {
                final int oy = offset.blockY();
                return (region, _, y, _) -> !region.isOutsideHeight(y + oy);
            }
        }

        record HasSturdyFace(BlockPosition offset, BlockFace direction) implements Definition {
            static final MapCodec<HasSturdyFace> CODEC = RecordCodec.builder()
                    .optional("offset", HasSturdyFace::offset, offsetCodec(), Position.block(0, 0, 0))
                    .required("direction", HasSturdyFace::direction, CommonCodecs.BLOCK_FACE)
                    .buildMap(HasSturdyFace::new);

            @Override
            public BlockTest compile(final FeatureLibrary library) {
                final StateFlags states = library.context().states();
                final int ox = offset.blockX();
                final int oy = offset.blockY();
                final int oz = offset.blockZ();
                return (region, x, y, z) -> states.sturdy(region.id(x + ox, y + oy, z + oz), direction);
            }
        }

        record WouldSurvive(BlockPosition offset, BlockData state) implements Definition {
            static final MapCodec<WouldSurvive> CODEC = RecordCodec.builder()
                    .optional("offset", WouldSurvive::offset, offsetCodec(), Position.block(0, 0, 0))
                    .required("state", WouldSurvive::state, BlockStateCodecs.STATE)
                    .buildMap(WouldSurvive::new);

            @Override
            public BlockTest compile(final FeatureLibrary library) {
                final char id = library.state(state);
                final int ox = offset.blockX();
                final int oy = offset.blockY();
                final int oz = offset.blockZ();
                return (region, x, y, z) -> region.canSurvive(id, x + ox, y + oy, z + oz);
            }
        }

        record BelowHeightmap(Heightmap heightmap) implements Definition {
            static final MapCodec<BelowHeightmap> CODEC = RecordCodec.builder()
                    .required("heightmap", BelowHeightmap::heightmap, Heightmap.CODEC.data())
                    .buildMap(BelowHeightmap::new);

            @Override
            public BlockTest compile(final FeatureLibrary library) {
                return (region, x, y, z) -> y < region.height(heightmap, x, z);
            }
        }

        record HeightRange(HeightAnchor minInclusive, HeightAnchor maxInclusive) implements Definition {
            static final MapCodec<HeightRange> CODEC = RecordCodec.builder()
                    .required("min_inclusive", HeightRange::minInclusive, HeightAnchor.CODEC)
                    .required("max_inclusive", HeightRange::maxInclusive, HeightAnchor.CODEC)
                    .buildMap(HeightRange::new);

            @Override
            public BlockTest compile(final FeatureLibrary library) {
                return (region, _, y, _) -> y >= minInclusive.resolve(region.heights()) && y <= maxInclusive.resolve(region.heights());
            }
        }

        record MatchingBiomes(KeySet<BiomeDefinition> biomes) implements Definition {
            static final MapCodec<MatchingBiomes> CODEC = RecordCodec.builder()
                    .required("biomes", MatchingBiomes::biomes, ReferenceCodecs.keySet(RegistryKey.BIOME))
                    .buildMap(MatchingBiomes::new);

            @Override
            public BlockTest compile(final FeatureLibrary library) {
                final Set<TypedKey<BiomeDefinition>> accepted = library.biomes(biomes);
                return (region, x, y, z) -> accepted.contains(region.biome(x, y, z).key());
            }
        }

        record VolumeMatch(BlockPosition min, BlockPosition max, Definition match) implements Definition {
            static final MapCodec<VolumeMatch> CODEC = RecordCodec.builder()
                    .required("min", VolumeMatch::min, offsetCodec())
                    .required("max", VolumeMatch::max, offsetCodec())
                    .required("match", VolumeMatch::match, Definition.CODEC)
                    .buildMap(VolumeMatch::new)
                    .validate(CommonCodecs.check(volume -> volume.min().blockX() <= volume.max().blockX()
                            && volume.min().blockY() <= volume.max().blockY()
                            && volume.min().blockZ() <= volume.max().blockZ(), volume -> "Expected min to be at most max on every axis, got " + volume.min() + " and " + volume.max()));

            @Override
            public BlockTest compile(final FeatureLibrary library) {
                final BlockTest test = match.compile(library);
                return (region, x, y, z) -> {
                    for (int dx = min.blockX(); dx <= max.blockX(); dx++) {
                        for (int dz = min.blockZ(); dz <= max.blockZ(); dz++) {
                            for (int dy = min.blockY(); dy <= max.blockY(); dy++) {
                                if (!test.test(region, x + dx, y + dy, z + dz)) {
                                    return false;
                                }
                            }
                        }
                    }
                    return true;
                };
            }
        }

        private static BlockTest[] compileAll(final FeatureLibrary library, final List<Definition> definitions) {
            final BlockTest[] tests = new BlockTest[definitions.size()];
            for (int i = 0; i < tests.length; i++) {
                tests[i] = definitions.get(i).compile(library);
            }
            return tests;
        }

        private static Codec<BlockPosition> offsetCodec() {
            return CommonCodecs.BLOCK_POSITION.validate(CommonCodecs.check(
                    offset -> Math.abs(offset.blockX()) <= 16 && Math.abs(offset.blockY()) <= 16 && Math.abs(offset.blockZ()) <= 16,
                    offset -> "Offset out of range, expected at most 16: " + offset));
        }
    }
}
