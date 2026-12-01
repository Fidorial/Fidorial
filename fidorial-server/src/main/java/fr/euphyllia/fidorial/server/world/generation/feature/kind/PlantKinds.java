package fr.euphyllia.fidorial.server.world.generation.feature.kind;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import fr.euphyllia.fidorial.server.codecs.CommonCodecs;
import fr.euphyllia.fidorial.server.codecs.DispatchCodecs;
import fr.euphyllia.fidorial.server.codecs.RecordCodec;
import fr.euphyllia.fidorial.server.codecs.ReferenceCodecs;
import fr.euphyllia.fidorial.server.codecs.api.world.IntProviderCodecs;
import fr.euphyllia.fidorial.server.registry.data.worldgen.FeatureType;
import fr.euphyllia.fidorial.server.registry.keys.worldgen.FeatureTypeKeys;
import fr.euphyllia.fidorial.server.world.chunk.Heightmap;
import fr.euphyllia.fidorial.server.world.generation.feature.BlockTest;
import fr.euphyllia.fidorial.server.world.generation.feature.DecorationRegion;
import fr.euphyllia.fidorial.server.world.generation.feature.Feature;
import fr.euphyllia.fidorial.server.world.generation.feature.FeatureLibrary;
import fr.euphyllia.fidorial.server.world.generation.feature.PlacedFeature;
import fr.euphyllia.fidorial.server.world.generation.feature.PlacedReference;
import fr.euphyllia.fidorial.server.world.generation.feature.StateFlags;
import fr.euphyllia.fidorial.server.world.generation.feature.StateSource;
import fr.euphyllia.fidorial.server.world.generation.random.BitRandom;
import fr.euphyllia.fidorial.server.world.generation.value.IntSource;
import fr.fidorial.registry.KeySet;
import fr.fidorial.registry.RegistryKey;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.registry.keys.BlockTypeKeys;
import fr.fidorial.registry.keys.BlockTypeTagKeys;
import fr.fidorial.world.BlockFace;
import fr.fidorial.world.block.BlockProperties;
import fr.fidorial.world.block.BlockType;
import fr.fidorial.world.block.property.BambooFoliage;
import fr.fidorial.world.dimension.IntProvider;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/**
 * The features that grow plants over an area: patches of moss or clay with plants on them, rooted azaleas,
 * bamboo, vines, and the lichens and veins that cover cave walls.
 */
final class PlantKinds {

    private PlantKinds() {
    }

    enum Surface {
        FLOOR, CEILING;

        static final Codec<Surface> CODEC = CommonCodecs.byId(values(), surface -> surface.name().toLowerCase(Locale.ROOT), "surface");
    }

    /**
     * A vegetation patch, as the data describes it, either kind.
     */
    record PatchConfig(KeySet<BlockType> replaceable, StateSource.Definition groundState, PlacedReference vegetationFeature, Surface surface,
                       IntProvider depth, float extraBottomBlockChance, int verticalRange, float vegetationChance, IntProvider xzRadius,
                       float extraEdgeColumnChance, boolean waterlogged) implements Feature.Definition {
        static final MapCodec<PatchConfig> DRY = codec(false);
        static final MapCodec<PatchConfig> WATERLOGGED = codec(true);

        private static MapCodec<PatchConfig> codec(final boolean waterlogged) {
            return RecordCodec.builder(PatchConfig.class)
                    .required("replaceable", PatchConfig::replaceable, ReferenceCodecs.keySet(RegistryKey.BLOCK))
                    .required("ground_state", PatchConfig::groundState, StateSource.Definition.CODEC)
                    .required("vegetation_feature", PatchConfig::vegetationFeature, FeatureKinds.PLACED)
                    .required("surface", PatchConfig::surface, Surface.CODEC)
                    .required("depth", PatchConfig::depth, IntSource.codec(1, 128))
                    .required("extra_bottom_block_chance", PatchConfig::extraBottomBlockChance, Codec.floatRange(0.0F, 1.0F))
                    .required("vertical_range", PatchConfig::verticalRange, Codec.intRange(1, 256))
                    .required("vegetation_chance", PatchConfig::vegetationChance, Codec.floatRange(0.0F, 1.0F))
                    .required("xz_radius", PatchConfig::xzRadius, IntProviderCodecs.INT_PROVIDER)
                    .required("extra_edge_column_chance", PatchConfig::extraEdgeColumnChance, Codec.floatRange(0.0F, 1.0F))
                    .given(waterlogged)
                    .buildMap();
        }

        @Override
        public Feature compile(final FeatureLibrary library) {
            return new Patch(library, this);
        }
    }

    /**
     * A root system, as the data describes it.
     */
    record RootSystemConfig(PlacedReference feature, int requiredVerticalSpaceForTree, int levelTestDistance, int maxLevelDeviation,
                            int rootRadius, KeySet<BlockType> rootReplaceable, StateSource.Definition rootStateProvider, int rootPlacementAttempts,
                            int rootColumnMaxHeight, int hangingRootRadius, int hangingRootsVerticalSpan, StateSource.Definition hangingRootStateProvider,
                            int hangingRootPlacementAttempts, int allowedVerticalWaterForTree, BlockTest.Definition allowedTreePosition)
            implements Feature.Definition {
        static final MapCodec<RootSystemConfig> CODEC = RecordCodec.builder(RootSystemConfig.class)
                .required("feature", RootSystemConfig::feature, FeatureKinds.PLACED)
                .required("required_vertical_space_for_tree", RootSystemConfig::requiredVerticalSpaceForTree, Codec.intRange(1, 64))
                .required("level_test_distance", RootSystemConfig::levelTestDistance, Codec.intRange(0, 16))
                .required("max_level_deviation", RootSystemConfig::maxLevelDeviation, Codec.intRange(0, 64))
                .required("root_radius", RootSystemConfig::rootRadius, Codec.intRange(1, 64))
                .required("root_replaceable", RootSystemConfig::rootReplaceable, ReferenceCodecs.keySet(RegistryKey.BLOCK))
                .required("root_state_provider", RootSystemConfig::rootStateProvider, StateSource.Definition.CODEC)
                .required("root_placement_attempts", RootSystemConfig::rootPlacementAttempts, Codec.intRange(1, 256))
                .required("root_column_max_height", RootSystemConfig::rootColumnMaxHeight, Codec.intRange(1, 4096))
                .required("hanging_root_radius", RootSystemConfig::hangingRootRadius, Codec.intRange(1, 64))
                .required("hanging_roots_vertical_span", RootSystemConfig::hangingRootsVerticalSpan, Codec.intRange(1, 16))
                .required("hanging_root_state_provider", RootSystemConfig::hangingRootStateProvider, StateSource.Definition.CODEC)
                .required("hanging_root_placement_attempts", RootSystemConfig::hangingRootPlacementAttempts, Codec.intRange(1, 256))
                .required("allowed_vertical_water_for_tree", RootSystemConfig::allowedVerticalWaterForTree, Codec.intRange(1, 64))
                .required("allowed_tree_position", RootSystemConfig::allowedTreePosition, BlockTest.Definition.CODEC)
                .buildMap();

        @Override
        public Feature compile(final FeatureLibrary library) {
            return rootSystem(library, this);
        }
    }

    record BambooConfig(float probability) implements Feature.Definition {
        static final MapCodec<BambooConfig> CODEC = RecordCodec.builder(BambooConfig.class)
                .required("probability", BambooConfig::probability, Codec.floatRange(0.0F, 1.0F))
                .buildMap();

        @Override
        public Feature compile(final FeatureLibrary library) {
            return bamboo(probability);
        }
    }

    record VinesConfig() implements Feature.Definition {
        @Override
        public Feature compile(final FeatureLibrary library) {
            return PlantKinds::vines;
        }
    }

    /**
     * A multiface growth, as the data describes it.
     */
    record MultifaceConfig(TypedKey<BlockType> block, int searchRange, boolean canPlaceOnFloor, boolean canPlaceOnCeiling,
                           boolean canPlaceOnWall, float chanceOfSpreading, KeySet<BlockType> canBePlacedOn) implements Feature.Definition {
        static final MapCodec<MultifaceConfig> CODEC = RecordCodec.builder(MultifaceConfig.class)
                .required("block", MultifaceConfig::block, ReferenceCodecs.key(RegistryKey.BLOCK))
                .field("search_range", MultifaceConfig::searchRange, Codec.intRange(1, 64), 10)
                .field("can_place_on_floor", MultifaceConfig::canPlaceOnFloor, Codec.BOOL, false)
                .field("can_place_on_ceiling", MultifaceConfig::canPlaceOnCeiling, Codec.BOOL, false)
                .field("can_place_on_wall", MultifaceConfig::canPlaceOnWall, Codec.BOOL, false)
                .field("chance_of_spreading", MultifaceConfig::chanceOfSpreading, Codec.floatRange(0.0F, 1.0F), 0.5F)
                .required("can_be_placed_on", MultifaceConfig::canBePlacedOn, ReferenceCodecs.keySet(RegistryKey.BLOCK))
                .buildMap();

        @Override
        public Feature compile(final FeatureLibrary library) {
            return multifaceGrowth(library, this);
        }
    }

    static final List<DispatchCodecs.Typed<FeatureType, Feature.Definition>> TYPES = List.of(
            DispatchCodecs.Typed.of(FeatureTypeKeys.VEGETATION_PATCH, PatchConfig.class, config -> !config.waterlogged(), PatchConfig.DRY),
            DispatchCodecs.Typed.of(FeatureTypeKeys.WATERLOGGED_VEGETATION_PATCH, PatchConfig.class, PatchConfig::waterlogged,
                    PatchConfig.WATERLOGGED),
            DispatchCodecs.Typed.of(FeatureTypeKeys.ROOT_SYSTEM, RootSystemConfig.class, RootSystemConfig.CODEC),
            DispatchCodecs.Typed.of(FeatureTypeKeys.BAMBOO, BambooConfig.class, BambooConfig.CODEC),
            DispatchCodecs.Typed.of(FeatureTypeKeys.VINES, VinesConfig.class, MapCodec.unit(VinesConfig::new)),
            DispatchCodecs.Typed.of(FeatureTypeKeys.MULTIFACE_GROWTH, MultifaceConfig.class, MultifaceConfig.CODEC));

    /**
     * A block position whose hash spreads positions the same way across a hash set as the rest of the
     * generation expects, so that walking a set of them draws the stream in the same order.
     */
    record Spot(int x, int y, int z) {

        @Override
        public int hashCode() {
            return (y + z * 31) * 31 + x;
        }

        @Override
        public boolean equals(final Object other) {
            return other instanceof final Spot spot && spot.x == x && spot.y == y && spot.z == z;
        }
    }

    /**
     * A patch of ground blocks laid over the floor or the ceiling, with a feature planted on some of them; the
     * waterlogged kind fills the enclosed ground blocks with water instead.
     */
    private static final class Patch implements Feature {

        private final StateFlags.Membership replaceable;
        private final StateSource ground;
        private final PlacedFeature vegetation;
        private final boolean ceiling;
        private final IntSource depth;
        private final float extraBottomChance;
        private final int verticalRange;
        private final float vegetationChance;
        private final IntSource radius;
        private final float extraEdgeChance;
        private final boolean waterlogged;

        Patch(final FeatureLibrary library, final PatchConfig config) {
            this.replaceable = library.blockSet(config.replaceable());
            this.ground = config.groundState().compile(library);
            this.vegetation = library.placed(config.vegetationFeature());
            this.ceiling = config.surface() == Surface.CEILING;
            this.depth = IntSource.of(config.depth());
            this.extraBottomChance = config.extraBottomBlockChance();
            this.verticalRange = config.verticalRange();
            this.vegetationChance = config.vegetationChance();
            this.radius = IntSource.of(config.xzRadius());
            this.extraEdgeChance = config.extraEdgeColumnChance();
            this.waterlogged = config.waterlogged();
        }

        @Override
        public boolean place(final DecorationRegion region, final BitRandom random, final int x, final int y, final int z) {
            final int xRadius = radius.sample(random) + 1;
            final int zRadius = radius.sample(random) + 1;
            Set<Spot> surface = groundPatch(region, random, x, y, z, xRadius, zRadius);
            if (waterlogged) {
                final Set<Spot> enclosed = new HashSet<>();
                for (final Spot spot : surface) {
                    if (!exposed(region, spot)) {
                        enclosed.add(spot);
                    }
                }
                for (final Spot spot : enclosed) {
                    region.set(spot.x(), spot.y(), spot.z(), region.blocks().water);
                }
                surface = enclosed;
            }
            for (final Spot spot : surface) {
                if (vegetationChance > 0.0F && random.nextFloat() < vegetationChance) {
                    plant(region, random, spot);
                }
            }
            return !surface.isEmpty();
        }

        private void plant(final DecorationRegion region, final BitRandom random, final Spot spot) {
            final int outwards = ceiling ? -1 : 1;
            if (!waterlogged) {
                vegetation.place(region, random, spot.x(), spot.y() + outwards, spot.z(), false);
                return;
            }
            // the plant goes into the water, one block lower than on dry ground
            if (vegetation.place(region, random, spot.x(), spot.y() + outwards - 1, spot.z(), false)) {
                final StateFlags states = region.states();
                final char placed = region.id(spot.x(), spot.y(), spot.z());
                if (Boolean.FALSE.equals(states.get(placed, BlockProperties.WATERLOGGED))) {
                    region.set(spot.x(), spot.y(), spot.z(), states.with(placed, BlockProperties.WATERLOGGED, true));
                }
            }
        }

        private static boolean exposed(final DecorationRegion region, final Spot spot) {
            final StateFlags states = region.states();
            final int[] sides = {Facing.NORTH, Facing.EAST, Facing.SOUTH, Facing.WEST, Facing.DOWN};
            for (final int side : sides) {
                final char neighbour = region.id(spot.x() + Facing.DX[side], spot.y() + Facing.DY[side], spot.z() + Facing.DZ[side]);
                if (!states.sturdy(neighbour, face(Facing.OPPOSITE[side]))) {
                    return true;
                }
            }
            return false;
        }

        private Set<Spot> groundPatch(final DecorationRegion region, final BitRandom random, final int x, final int y, final int z,
                                      final int xRadius, final int zRadius) {
            final int inwards = ceiling ? 1 : -1;
            final BlockFace towardsPatch = ceiling ? BlockFace.DOWN : BlockFace.UP;
            final Set<Spot> surface = new HashSet<>();
            for (int dx = -xRadius; dx <= xRadius; dx++) {
                final boolean xEdge = dx == -xRadius || dx == xRadius;
                for (int dz = -zRadius; dz <= zRadius; dz++) {
                    final boolean zEdge = dz == -zRadius || dz == zRadius;
                    final boolean corner = xEdge && zEdge;
                    final boolean edgeOnly = (xEdge || zEdge) && !corner;
                    if (corner || edgeOnly && (extraEdgeChance == 0.0F || random.nextFloat() > extraEdgeChance)) {
                        continue;
                    }
                    final int px = x + dx;
                    final int pz = z + dz;
                    int py = y;
                    for (int step = 0; region.isAir(px, py, pz) && step < verticalRange; step++) {
                        py += inwards;
                    }
                    for (int step = 0; !region.isAir(px, py, pz) && step < verticalRange; step++) {
                        py -= inwards;
                    }
                    final int groundY = py + inwards;
                    if (region.isAir(px, py, pz) && region.states().sturdy(region.id(px, groundY, pz), towardsPatch)) {
                        final int layers = depth.sample(random)
                                + (extraBottomChance > 0.0F && random.nextFloat() < extraBottomChance ? 1 : 0);
                        if (layGround(region, random, px, groundY, pz, layers, inwards)) {
                            surface.add(new Spot(px, groundY, pz));
                        }
                    }
                }
            }
            return surface;
        }

        private boolean layGround(final DecorationRegion region, final BitRandom random, final int x, final int startY, final int z,
                                  final int layers, final int inwards) {
            final StateFlags states = region.states();
            int y = startY;
            for (int i = 0; i < layers; i++) {
                final char state = ground.pickOrKeep(region, random, x, y, z);
                final char current = region.id(x, y, z);
                if (!sameBlock(states, state, current)) {
                    if (!replaceable.test(current)) {
                        return i != 0;
                    }
                    region.set(x, y, z, state);
                    y += inwards;
                }
            }
            return true;
        }
    }

    static boolean sameBlock(final StateFlags states, final char a, final char b) {
        return states.palette().state(a).name().equals(states.palette().state(b).name());
    }

    static BlockFace face(final int direction) {
        return switch (direction) {
            case Facing.DOWN -> BlockFace.DOWN;
            case Facing.UP -> BlockFace.UP;
            case Facing.NORTH -> BlockFace.NORTH;
            case Facing.SOUTH -> BlockFace.SOUTH;
            case Facing.WEST -> BlockFace.WEST;
            default -> BlockFace.EAST;
        };
    }

    private static Feature rootSystem(final FeatureLibrary library, final RootSystemConfig config) {
        final PlacedFeature tree = library.placed(config.feature());
        final int space = config.requiredVerticalSpaceForTree();
        final int levelDistance = config.levelTestDistance();
        final int levelDeviation = config.maxLevelDeviation();
        final int rootRadius = config.rootRadius();
        final StateFlags.Membership rootReplaceable = library.blockSet(config.rootReplaceable());
        final StateSource rootState = config.rootStateProvider().compile(library);
        final int rootAttempts = config.rootPlacementAttempts();
        final int columnMax = config.rootColumnMaxHeight();
        final int hangingRadius = config.hangingRootRadius();
        final int hangingSpan = config.hangingRootsVerticalSpan();
        final StateSource hangingState = config.hangingRootStateProvider().compile(library);
        final int hangingAttempts = config.hangingRootPlacementAttempts();
        final int waterAllowed = config.allowedVerticalWaterForTree();
        final BlockTest treeAllowed = config.allowedTreePosition().compile(library);
        return (region, random, x, y, z) -> {
            if (!region.isAir(x, y, z)) {
                return false;
            }
            final StateFlags states = region.states();
            boolean grown = false;
            for (int dy = 0; dy < columnMax; dy++) {
                final int ty = y + dy + 1;
                if (region.height(Heightmap.WORLD_SURFACE, x, z) < ty) {
                    break;
                }
                if (treeAllowed.test(region, x, ty, z) && roomForTree(region, x, ty, z, space, waterAllowed, levelDistance, levelDeviation)) {
                    final char below = region.id(x, ty - 1, z);
                    if (states.has(below, StateFlags.LAVA) || !states.has(below, StateFlags.SOLID)) {
                        break;
                    }
                    if (tree.place(region, random, x, ty, z, false)) {
                        for (int py = y; py < y + dy; py++) {
                            for (int i = 0; i < rootAttempts; i++) {
                                final int px = x + random.nextInt(rootRadius) - random.nextInt(rootRadius);
                                final int pz = z + random.nextInt(rootRadius) - random.nextInt(rootRadius);
                                if (rootReplaceable.test(region.id(px, py, pz))) {
                                    region.set(px, py, pz, rootState.pickOrKeep(region, random, px, py, pz));
                                }
                            }
                        }
                        grown = true;
                        break;
                    }
                }
            }
            if (grown) {
                for (int i = 0; i < hangingAttempts; i++) {
                    final int px = x + random.nextInt(hangingRadius) - random.nextInt(hangingRadius);
                    final int py = y + random.nextInt(hangingSpan) - random.nextInt(hangingSpan);
                    final int pz = z + random.nextInt(hangingRadius) - random.nextInt(hangingRadius);
                    if (region.isAir(px, py, pz)) {
                        final char state = hangingState.pickOrKeep(region, random, px, py, pz);
                        if (region.canSurvive(state, px, py, pz) && states.sturdy(region.id(px, py + 1, pz), BlockFace.DOWN)) {
                            region.set(px, py, pz, state);
                        }
                    }
                }
            }
            return true;
        };
    }

    private static boolean roomForTree(final DecorationRegion region, final int x, final int y, final int z, final int space,
                                       final int waterAllowed, final int levelDistance, final int levelDeviation) {
        final StateFlags states = region.states();
        for (int i = 1; i <= space; i++) {
            final char state = region.id(x, y + i, z);
            if (!states.isAir(state) && !(i + 1 <= waterAllowed && states.has(state, StateFlags.WATER))) {
                return false;
            }
        }
        if (levelDistance > 0) {
            // south, west, north, east: the order of the horizontal directions by their 2D index
            final int[][] corners = {{0, 1}, {-1, 0}, {0, -1}, {1, 0}};
            for (final int[] corner : corners) {
                final int cx = x + corner[0] * levelDistance;
                final int cz = z + corner[1] * levelDistance;
                if (region.isAir(cx, y - levelDeviation, cz) || !region.isAir(cx, y + levelDeviation, cz)) {
                    return false;
                }
            }
        }
        return true;
    }

    private static Feature bamboo(final float probability) {
        return (region, random, x, y, z) -> {
            final StateFlags states = region.states();
            if (!region.isAir(x, y, z)) {
                return false;
            }
            final char plain = region.id(region.blocks().state(BlockTypeKeys.BAMBOO));
            if (region.canSurvive(plain, x, y, z)) {
                final int height = random.nextInt(12) + 5;
                if (random.nextFloat() < probability) {
                    final int r = random.nextInt(4) + 1;
                    final StateFlags.Membership podzolGround = states.membership(BlockTypeTagKeys.BENEATH_BAMBOO_PODZOL_REPLACEABLE);
                    final char podzol = region.id(region.blocks().state(BlockTypeKeys.PODZOL));
                    for (int px = x - r; px <= x + r; px++) {
                        for (int pz = z - r; pz <= z + r; pz++) {
                            final int dx = px - x;
                            final int dz = pz - z;
                            if (dx * dx + dz * dz <= r * r) {
                                final int py = region.height(Heightmap.WORLD_SURFACE, px, pz) - 1;
                                if (podzolGround.test(region.id(px, py, pz))) {
                                    region.set(px, py, pz, podzol);
                                }
                            }
                        }
                    }
                }
                final char trunk = states.with(states.with(states.with(plain, BlockProperties.AGE_0_1, 1), BlockProperties.LEAVES, BambooFoliage.NONE), BlockProperties.STAGE, 0);
                int py = y;
                for (int i = 0; i < height && region.isAir(x, py, z); i++) {
                    region.set(x, py, z, trunk);
                    py++;
                }
                if (py - y >= 3) {
                    region.set(x, py, z, states.with(states.with(trunk, BlockProperties.LEAVES, BambooFoliage.LARGE), BlockProperties.STAGE, 1));
                    region.set(x, py - 1, z, states.with(trunk, BlockProperties.LEAVES, BambooFoliage.LARGE));
                    region.set(x, py - 2, z, states.with(trunk, BlockProperties.LEAVES, BambooFoliage.SMALL));
                }
            }
            return true;
        };
    }

    private static boolean vines(final DecorationRegion region, final BitRandom random, final int x, final int y, final int z) {
        if (!region.isAir(x, y, z)) {
            return false;
        }
        final StateFlags states = region.states();
        for (final int direction : Facing.ALL) {
            if (direction == Facing.DOWN) {
                continue;
            }
            final char neighbour = region.id(x + Facing.DX[direction], y + Facing.DY[direction], z + Facing.DZ[direction]);
            if (states.sturdy(neighbour, face(Facing.OPPOSITE[direction]))) {
                final char vine = region.id(region.blocks().state(BlockTypeKeys.VINE));
                region.set(x, y, z, states.with(vine, Facing.FLAGS[direction], true));
                return true;
            }
        }
        return false;
    }

    private static Feature multifaceGrowth(final FeatureLibrary library, final MultifaceConfig config) {
        final char block = library.state(config.block());
        final int searchRange = config.searchRange();
        final boolean floor = config.canPlaceOnFloor();
        final boolean ceiling = config.canPlaceOnCeiling();
        final boolean wall = config.canPlaceOnWall();
        final float spreadChance = config.chanceOfSpreading();
        final StateFlags.Membership placedOn = library.blockSet(config.canBePlacedOn());
        final List<Integer> valid = new ArrayList<>();
        if (ceiling) {
            valid.add(Facing.UP);
        }
        if (floor) {
            valid.add(Facing.DOWN);
        }
        if (wall) {
            for (final int direction : Facing.HORIZONTAL) {
                valid.add(direction);
            }
        }
        final int[] directions = valid.stream().mapToInt(Integer::intValue).toArray();
        return (region, random, x, y, z) -> {
            final Multiface growth = new Multiface(region, block);
            if (!growth.airOrWater(region.id(x, y, z))) {
                return false;
            }
            final int[] searchOrder = Facing.shuffled(directions, random);
            if (growth.placeIfPossible(placedOn, x, y, z, region.id(x, y, z), random, searchOrder, spreadChance)) {
                return true;
            }
            for (final int search : searchOrder) {
                int count = 0;
                for (final int direction : directions) {
                    if (direction != Facing.OPPOSITE[search]) {
                        count++;
                    }
                }
                final int[] others = new int[count];
                int index = 0;
                for (final int direction : directions) {
                    if (direction != Facing.OPPOSITE[search]) {
                        others[index++] = direction;
                    }
                }
                final int[] placement = Facing.shuffled(others, random);
                final int px = x + Facing.DX[search];
                final int py = y + Facing.DY[search];
                final int pz = z + Facing.DZ[search];
                for (int i = 0; i < searchRange; i++) {
                    final char state = region.id(px, py, pz);
                    if (!growth.airOrWater(state) && !sameBlock(region.states(), state, block)) {
                        break;
                    }
                    if (growth.placeIfPossible(placedOn, px, py, pz, state, random, placement, spreadChance)) {
                        return true;
                    }
                }
            }
            return false;
        };
    }

    /**
     * A block made of faces that cling to the blocks around, such as glow lichen, and how it spreads.
     */
    static final class Multiface {

        private final DecorationRegion region;
        private final StateFlags states;
        private final char block;

        Multiface(final DecorationRegion region, final char block) {
            this.region = region;
            this.states = region.states();
            this.block = block;
        }

        boolean airOrWater(final char state) {
            return states.isAir(state) || states.isWaterBlock(state);
        }

        private boolean isBlock(final char state) {
            return sameBlock(states, state, block);
        }

        private boolean hasFace(final char state, final int direction) {
            return isBlock(state) && Boolean.TRUE.equals(states.get(state, Facing.FLAGS[direction]));
        }

        private boolean validForPlacement(final char existing, final int x, final int y, final int z, final int direction) {
            if (isBlock(existing) && hasFace(existing, direction)) {
                return false;
            }
            final char neighbour = region.id(x + Facing.DX[direction], y + Facing.DY[direction], z + Facing.DZ[direction]);
            return states.sturdy(neighbour, face(Facing.OPPOSITE[direction]));
        }

        /**
         * {@return the state with one more face, {@link StateSource#NONE} when the face cannot hold there}
         */
        char withFace(final char existing, final int x, final int y, final int z, final int direction) {
            if (!validForPlacement(existing, x, y, z, direction)) {
                return StateSource.NONE;
            }
            final char state;
            if (isBlock(existing)) {
                state = existing;
            } else if (states.has(existing, StateFlags.WATER_SOURCE)) {
                state = states.with(block, BlockProperties.WATERLOGGED, true);
            } else {
                state = block;
            }
            return states.with(state, Facing.FLAGS[direction], true);
        }

        boolean placeIfPossible(final StateFlags.Membership placedOn, final int x, final int y, final int z, final char existing,
                                final BitRandom random, final int[] directions, final float spreadChance) {
            for (final int direction : directions) {
                final char neighbour = region.id(x + Facing.DX[direction], y + Facing.DY[direction], z + Facing.DZ[direction]);
                if (!placedOn.test(neighbour)) {
                    continue;
                }
                final char placed = withFace(existing, x, y, z, direction);
                if (placed == StateSource.NONE) {
                    return false;
                }
                region.set(x, y, z, placed);
                if (random.nextFloat() < spreadChance) {
                    spread(placed, x, y, z, direction, random);
                }
                return true;
            }
            return false;
        }

        /**
         * Spreads a face to a neighbouring spot, toward the first direction that works in a random order: on the
         * same block, onto the next block of the same wall, or around the edge of the wall.
         */
        void spread(final char state, final int x, final int y, final int z, final int fromFace, final BitRandom random) {
            final int[] order = Facing.shuffled(Facing.ALL, random);
            for (final int direction : order) {
                if (Facing.axis(direction) == Facing.axis(fromFace)) {
                    continue;
                }
                if (!hasFace(state, fromFace) || hasFace(state, direction)) {
                    continue;
                }
                final int[][] candidates = {
                        {x, y, z, direction},
                        {x + Facing.DX[direction], y + Facing.DY[direction], z + Facing.DZ[direction], fromFace},
                        {x + Facing.DX[direction] + Facing.DX[fromFace], y + Facing.DY[direction] + Facing.DY[fromFace],
                                z + Facing.DZ[direction] + Facing.DZ[fromFace], Facing.OPPOSITE[direction]}
                };
                for (final int[] candidate : candidates) {
                    final char existing = region.id(candidate[0], candidate[1], candidate[2]);
                    final boolean replaceable = states.isAir(existing) || isBlock(existing)
                            || states.isWaterBlock(existing) && states.has(existing, StateFlags.WATER_SOURCE);
                    if (replaceable && validForPlacement(existing, candidate[0], candidate[1], candidate[2], candidate[3])) {
                        final char placed = withFace(existing, candidate[0], candidate[1], candidate[2], candidate[3]);
                        if (placed != StateSource.NONE && region.set(candidate[0], candidate[1], candidate[2], placed)) {
                            region.markUpdate(candidate[0], candidate[1], candidate[2]);
                            return;
                        }
                        break;
                    }
                }
            }
        }
    }
}
