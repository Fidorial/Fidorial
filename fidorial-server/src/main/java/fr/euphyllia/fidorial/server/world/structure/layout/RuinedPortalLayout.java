package fr.euphyllia.fidorial.server.world.structure.layout;

import fr.euphyllia.fidorial.server.world.chunk.BlockState;
import fr.euphyllia.fidorial.server.world.generation.random.LegacyRandom;
import fr.euphyllia.fidorial.server.world.generation.random.Seeds;
import fr.euphyllia.fidorial.server.world.structure.BlockValidator;
import fr.euphyllia.fidorial.server.world.structure.StructureBlocks;
import fr.euphyllia.fidorial.server.world.structure.StructureRegistry;
import fr.euphyllia.fidorial.server.world.structure.gen.TerrainClassifier;
import fr.euphyllia.fidorial.server.world.structure.math.Box;
import fr.euphyllia.fidorial.server.world.structure.math.Direction;
import fr.euphyllia.fidorial.server.world.structure.place.BlockTarget;
import fr.euphyllia.fidorial.server.world.structure.processor.BlockEntityModifier;
import fr.euphyllia.fidorial.server.world.structure.processor.BlockReplacementTable;
import fr.euphyllia.fidorial.server.world.structure.processor.PosRuleTest;
import fr.euphyllia.fidorial.server.world.structure.processor.ProcessorList;
import fr.euphyllia.fidorial.server.world.structure.processor.Processors;
import fr.euphyllia.fidorial.server.world.structure.processor.RuleTest;
import fr.euphyllia.fidorial.server.world.structure.processor.StructureProcessor;
import fr.euphyllia.fidorial.server.world.structure.template.StructureTemplateImpl;
import fr.euphyllia.fidorial.server.world.structure.worldgen.TerrainView;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.registry.keys.BlockTypeKeys;
import fr.fidorial.registry.keys.BlockTypeTagKeys;
import fr.fidorial.world.block.BlockType;
import fr.fidorial.world.structure.StructureRotation;
import net.kyori.adventure.key.Key;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/**
 * {@code minecraft:ruined_portal}: a broken nether portal, its setup drawn from the {@code setups} of the structure.
 *
 * @param setups the ways the portal may be placed, each with its weight
 */
public record RuinedPortalLayout(List<Setup> setups) implements StructureLayout {

    private static final int GIANT_PORTALS = 3;
    private static final int PORTALS = 10;
    private static final float GIANT_CHANCE = 0.05F;
    private static final float COLD_TEMPERATURE = 0.15F;
    /**
     * How likely the ground is to turn to netherrack, by distance to the portal.
     */
    private static final float[] SPREAD = {1.0F, 1.0F, 1.0F, 1.0F, 1.0F, 1.0F, 1.0F, 0.9F, 0.9F, 0.8F, 0.7F, 0.6F, 0.4F, 0.2F};
    private static final long SPREAD_SALT = 0x5F3A1C2B9D4E6F71L;
    private static final long VINE_SALT = 0x2C6B9E1F4A7D3B58L;
    private static final long LEAF_SALT = 0x71E4A9C3D2B65F08L;
    private static final long AGE_SALT = 0x3D9F2A6C8E1B4705L;
    private static final long BLACKSTONE_SALT = 0x6A1E5C2D9B3F7084L;

    public RuinedPortalLayout {
        setups = List.copyOf(setups);
    }

    public enum Placement {
        ON_LAND_SURFACE,
        PARTLY_BURIED,
        ON_OCEAN_FLOOR,
        IN_MOUNTAIN,
        UNDERGROUND,
        IN_NETHER;

        public static Placement byName(final String name) {
            return valueOf(name.strip().toUpperCase(Locale.ROOT));
        }

        boolean onSurface() {
            return this == ON_LAND_SURFACE || this == ON_OCEAN_FLOOR;
        }
    }

    /**
     * One entry of the {@code setups} of a ruined portal.
     */
    public record Setup(
            Placement placement,
            float airPocketProbability,
            float mossiness,
            boolean overgrown,
            boolean vines,
            boolean canBeCold,
            boolean replaceWithBlackstone,
            float weight
    ) {
    }

    @Override
    public @Nullable Plan plan(final LayoutContext context, final int chunkX, final int chunkZ) {
        if (setups.isEmpty()) {
            return null;
        }
        final LegacyRandom random = context.random();
        final Setup setup = pickSetup(random);
        final boolean airPocket = random.nextFloat() < setup.airPocketProbability();
        final Key name = random.nextFloat() < GIANT_CHANCE
                ? Key.key("ruined_portal/giant_portal_" + (random.nextInt(GIANT_PORTALS) + 1))
                : Key.key("ruined_portal/portal_" + (random.nextInt(PORTALS) + 1));
        final StructureTemplateImpl template = Layouts.load(context, name);
        if (template == null) {
            return null;
        }
        final StructureRotation rotation = Layouts.rotation(random);
        final int[] origin = Layouts.originForMin(template, rotation, chunkX << 4, chunkZ << 4);
        final Box footprint = TemplatePiece.templateBox(template, origin[0], 0, origin[1], rotation);
        final int centerX = footprint.centerX();
        final int centerZ = footprint.centerZ();
        if (!context.mayStandAt(centerX, centerZ)) {
            return null;
        }

        final TerrainView terrain = context.terrain();
        final Placement placement = setup.placement();
        final int surface = surface(terrain, placement, centerX, centerZ);
        final int y = suitableY(random, terrain, placement, airPocket, surface, template.sizeY(), footprint);
        if (!context.accepts(centerX, y, centerZ)) {
            return null;
        }
        final boolean cold = setup.canBeCold() && terrain.temperature(centerX, y, centerZ) < COLD_TEMPERATURE;

        final BlockValidator validator = context.validator();
        final TemplatePiece piece = new TemplatePiece(template, origin[0], y, origin[1], rotation,
                processors(context.registry(), setup, cold), airPocket, null);
        final Box built = piece.box();
        final Box reach = built
                .union(new Box(centerX - SPREAD.length, built.minY() - 12, centerZ - SPREAD.length,
                        centerX + SPREAD.length, built.maxY() + 1, centerZ + SPREAD.length));
        final Surroundings surroundings = new Surroundings(validator, built, placement, setup, cold, random.nextLong());
        return new Plan(centerX, y, centerZ, List.of(piece.withDecorator(reach, surroundings::decorate)));
    }

    private Setup pickSetup(final LegacyRandom random) {
        float total = 0.0F;
        for (final Setup setup : setups) {
            total += Math.max(0.0F, setup.weight());
        }
        if (total <= 0.0F) {
            return setups.getFirst();
        }
        float roll = random.nextFloat() * total;
        for (final Setup setup : setups) {
            roll -= Math.max(0.0F, setup.weight());
            if (roll < 0.0F) {
                return setup;
            }
        }
        return setups.getLast();
    }

    private static int surface(final TerrainView terrain, final Placement placement, final int x, final int z) {
        return (placement == Placement.ON_OCEAN_FLOOR ? terrain.oceanFloor(x, z) : terrain.worldSurface(x, z)) - 1;
    }

    /**
     * {@return the height of the bottom of the portal}: a first guess for its placement, then lowered until three
     * corners out of four stand on something
     */
    private static int suitableY(final LegacyRandom random, final TerrainView terrain, final Placement placement,
                                 final boolean airPocket, final int surface, final int ySpan, final Box footprint) {
        final int bottom = terrain.minY() + 15;
        int y = switch (placement) {
            case IN_NETHER -> {
                if (airPocket) {
                    yield random.nextIntBetweenInclusive(32, 100);
                }
                yield random.nextFloat() < 0.5F
                        ? random.nextIntBetweenInclusive(27, 29)
                        : random.nextIntBetweenInclusive(29, 100);
            }
            case IN_MOUNTAIN -> within(random, 70, surface - ySpan);
            case UNDERGROUND -> within(random, bottom, surface - ySpan);
            case PARTLY_BURIED -> surface - ySpan + random.nextIntBetweenInclusive(2, 8);
            default -> surface;
        };
        final List<TerrainView.Column> corners = List.of(
                terrain.column(footprint.minX(), footprint.minZ()),
                terrain.column(footprint.minX(), footprint.maxZ()),
                terrain.column(footprint.maxX(), footprint.minZ()),
                terrain.column(footprint.maxX(), footprint.maxZ()));
        final boolean groundOnly = placement == Placement.ON_OCEAN_FLOOR;
        for (; y > bottom; y--) {
            int standing = 0;
            for (final TerrainView.Column corner : corners) {
                final BlockState state = corner.get(y);
                if (groundOnly ? TerrainClassifier.isGround(state) : !state.isAir() && !state.isWater()) {
                    standing++;
                }
            }
            if (standing >= 3) {
                return y;
            }
        }
        return y;
    }

    private static int within(final LegacyRandom random, final int min, final int max) {
        return min < max ? random.nextIntBetweenInclusive(min, max) : max;
    }

    private static ProcessorList processors(final StructureRegistry registry, final Setup setup, final boolean cold) {
        final BlockValidator validator = registry.validator();
        final List<Processors.Rule> rules = new ArrayList<>();
        replace(validator, rules, BlockTypeKeys.GOLD_BLOCK, 0.3F, BlockTypeKeys.AIR);
        if (setup.placement() == Placement.ON_OCEAN_FLOOR) {
            replace(validator, rules, BlockTypeKeys.LAVA, 1.0F, BlockTypeKeys.MAGMA_BLOCK);
        } else if (cold) {
            replace(validator, rules, BlockTypeKeys.LAVA, 1.0F, BlockTypeKeys.NETHERRACK);
        } else {
            replace(validator, rules, BlockTypeKeys.LAVA, 0.2F, BlockTypeKeys.MAGMA_BLOCK);
        }
        if (!cold) {
            replace(validator, rules, BlockTypeKeys.NETHERRACK, 0.07F, BlockTypeKeys.MAGMA_BLOCK);
        }
        final List<StructureProcessor> processors = new ArrayList<>();
        processors.add(Processors.rule(rules));
        final BlockReplacementTable aging = registry.blockReplacement(BlockReplacementTable.BLOCK_AGE);
        if (aging != null) {
            processors.add(aging.processor(validator, setup.mossiness(), AGE_SALT));
        }
        processors.add((context, lx, ly, lz, current) -> context.existing(current.x(), current.y(), current.z())
                .isTagged(BlockTypeTagKeys.FEATURES_CANNOT_REPLACE) ? null : current);
        processors.add(Processors.lavaSubmerged(validator));
        final BlockReplacementTable blackstone = setup.replaceWithBlackstone()
                ? registry.blockReplacement(BlockReplacementTable.BLACKSTONE) : null;
        if (blackstone != null) {
            processors.add(blackstone.processor(validator, 0.0F, BLACKSTONE_SALT));
        }
        return new ProcessorList(processors);
    }

    private static void replace(final BlockValidator validator, final List<Processors.Rule> rules,
                                final TypedKey<BlockType> input,
                                final float probability, final TypedKey<BlockType> output) {
        final BlockState state = StructureBlocks.resolve(validator, output, Map.of());
        if (state == null) {
            return;
        }
        final RuleTest test = probability >= 1.0F ? RuleTest.block(input) : RuleTest.randomBlock(input, probability);
        rules.add(new Processors.Rule(test, RuleTest.ALWAYS_TRUE, PosRuleTest.ALWAYS_TRUE, state, BlockEntityModifier.PASSTHROUGH));
    }

    /**
     * What surrounds a ruined portal: netherrack spreading on the ground around it and dripping below it, then vines
     * and leaves for the setups that ask for them.
     */
    private static final class Surroundings {

        private final Box built;
        private final Placement placement;
        private final Setup setup;
        private final boolean cold;
        private final long seed;
        private final int spreadOffset;
        private final @Nullable BlockState netherrack;
        private final @Nullable BlockState magma;
        private final @Nullable BlockState leaves;
        private final Map<Direction, BlockState> vines;

        Surroundings(final BlockValidator validator, final Box built, final Placement placement, final Setup setup,
                     final boolean cold, final long seed) {
            this.built = built;
            this.placement = placement;
            this.setup = setup;
            this.cold = cold;
            this.seed = seed;
            final int radius = ((built.maxX() - built.minX() + 1) + (built.maxZ() - built.minZ() + 1)) / 2;
            this.spreadOffset = new LegacyRandom(seed).nextInt(Math.max(1, 8 - radius / 2));
            this.netherrack = StructureBlocks.resolve(validator, BlockTypeKeys.NETHERRACK, Map.of());
            this.magma = StructureBlocks.resolve(validator, BlockTypeKeys.MAGMA_BLOCK, Map.of());
            this.leaves = StructureBlocks.resolve(validator, BlockTypeKeys.JUNGLE_LEAVES, Map.of("persistent", "true"));
            final Map<Direction, BlockState> faces = new EnumMap<>(Direction.class);
            for (final Direction face : Direction.HORIZONTAL) {
                final BlockState vine = StructureBlocks.resolve(validator, BlockTypeKeys.VINE,
                        Map.of(face.serializedName(), "true"));
                if (vine != null) {
                    faces.put(face, vine);
                }
            }
            this.vines = Map.copyOf(faces);
        }

        private LegacyRandom random(final int x, final int y, final int z, final long salt) {
            return new LegacyRandom(seed ^ salt ^ Seeds.ofPosition(x, y, z));
        }

        void decorate(final BlockTarget target, final TerrainView terrain) {
            if (netherrack == null) {
                return;
            }
            spreadNetherrack(target, terrain);
            dripBelowPortal(target);
            if (setup.vines() || setup.overgrown()) {
                final int minX = Math.max(built.minX(), target.minX());
                final int maxX = Math.min(built.maxX(), target.maxX());
                final int minZ = Math.max(built.minZ(), target.minZ());
                final int maxZ = Math.min(built.maxZ(), target.maxZ());
                for (int x = minX; x <= maxX; x++) {
                    for (int z = minZ; z <= maxZ; z++) {
                        for (int y = built.minY(); y <= built.maxY(); y++) {
                            if (setup.vines()) {
                                maybeAddVine(target, x, y, z);
                            }
                            if (setup.overgrown()) {
                                maybeAddLeavesAbove(target, x, y, z);
                            }
                        }
                    }
                }
            }
        }

        private void spreadNetherrack(final BlockTarget target, final TerrainView terrain) {
            final int centerX = built.centerX();
            final int centerZ = built.centerZ();
            final int reach = SPREAD.length;
            final int minX = Math.max(centerX - reach, target.minX());
            final int maxX = Math.min(centerX + reach, target.maxX());
            final int minZ = Math.max(centerZ - reach, target.minZ());
            final int maxZ = Math.min(centerZ + reach, target.maxZ());
            for (int x = minX; x <= maxX; x++) {
                for (int z = minZ; z <= maxZ; z++) {
                    final int distance = Math.abs(x - centerX) + Math.abs(z - centerZ) + spreadOffset;
                    if (distance >= reach) {
                        continue;
                    }
                    final LegacyRandom random = random(x, 0, z, SPREAD_SALT);
                    if (random.nextDouble() >= SPREAD[distance]) {
                        continue;
                    }
                    final int surface = surface(terrain, placement, x, z);
                    final int y = placement.onSurface() ? surface : Math.min(built.minY(), surface);
                    if (Math.abs(y - built.minY()) > 3 || !replaceable(target.get(x, y, z))) {
                        continue;
                    }
                    placeNetherrackOrMagma(target, random, x, y, z);
                    if (setup.overgrown()) {
                        maybeAddLeavesAbove(target, x, y, z);
                    }
                    drip(target, random, x, y - 1, z);
                }
            }
        }

        private void dripBelowPortal(final BlockTarget target) {
            final int minX = Math.max(built.minX(), target.minX());
            final int maxX = Math.min(built.maxX(), target.maxX());
            final int minZ = Math.max(built.minZ(), target.minZ());
            final int maxZ = Math.min(built.maxZ(), target.maxZ());
            for (int x = minX; x <= maxX; x++) {
                for (int z = minZ; z <= maxZ; z++) {
                    if (target.get(x, built.minY(), z).name().equals(BlockTypeKeys.NETHERRACK)) {
                        drip(target, random(x, built.minY(), z, SPREAD_SALT), x, built.minY() - 1, z);
                    }
                }
            }
        }

        private void drip(final BlockTarget target, final LegacyRandom random, final int x, final int top, final int z) {
            int y = top;
            for (int left = 8; left >= 0; left--) {
                if (!target.contains(x, y, z) || !replaceable(target.get(x, y, z))) {
                    return;
                }
                placeNetherrackOrMagma(target, random, x, y, z);
                if (random.nextFloat() >= 0.5F) {
                    return;
                }
                y--;
            }
        }

        private void placeNetherrackOrMagma(final BlockTarget target, final LegacyRandom random, final int x, final int y,
                                            final int z) {
            final BlockState state = !cold && magma != null && random.nextFloat() < 0.07F ? magma : netherrack;
            if (state != null) {
                target.set(x, y, z, state, null);
            }
        }

        private boolean replaceable(final BlockState state) {
            return !state.isAir()
                    && !state.name().equals(BlockTypeKeys.OBSIDIAN)
                    && !state.isTagged(BlockTypeTagKeys.FEATURES_CANNOT_REPLACE)
                    && (placement == Placement.IN_NETHER || !state.isLava());
        }

        private void maybeAddLeavesAbove(final BlockTarget target, final int x, final int y, final int z) {
            if (leaves == null || !target.contains(x, y + 1, z)) {
                return;
            }
            if (random(x, y, z, LEAF_SALT).nextFloat() < 0.5F
                    && target.get(x, y, z).name().equals(BlockTypeKeys.NETHERRACK)
                    && target.get(x, y + 1, z).isAir()) {
                target.set(x, y + 1, z, leaves, null);
            }
        }

        private void maybeAddVine(final BlockTarget target, final int x, final int y, final int z) {
            final BlockState state = target.get(x, y, z);
            if (state.isAir() || state.name().equals(BlockTypeKeys.VINE) || !TerrainClassifier.isGround(state)) {
                return;
            }
            final LegacyRandom random = random(x, y, z, VINE_SALT);
            if (random.nextFloat() >= 0.2F) {
                return;
            }
            final int side = random.nextInt(4);
            final int dx = side == 1 ? 1 : side == 3 ? -1 : 0;
            final int dz = side == 2 ? 1 : side == 0 ? -1 : 0;
            if (!target.contains(x + dx, y, z + dz) || !target.get(x + dx, y, z + dz).isAir()) {
                return;
            }
            // the vine hangs on the face of the block it grows from, the side opposite to where it is
            final Direction face = switch (side) {
                case 0 -> Direction.SOUTH;
                case 1 -> Direction.WEST;
                case 2 -> Direction.NORTH;
                default -> Direction.EAST;
            };
            final BlockState vine = vines.get(face);
            if (vine != null) {
                target.set(x + dx, y, z + dz, vine, null);
            }
        }
    }
}
