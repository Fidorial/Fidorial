package fr.euphyllia.fidorial.server.world.generation.feature.kind;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import fr.euphyllia.fidorial.server.codecs.CommonCodecs;
import fr.euphyllia.fidorial.server.codecs.DispatchCodecs;
import fr.euphyllia.fidorial.server.codecs.RecordCodec;
import fr.euphyllia.fidorial.server.codecs.ReferenceCodecs;
import fr.euphyllia.fidorial.server.codecs.api.world.IntProviderCodecs;
import fr.euphyllia.fidorial.server.registry.ServerRegistryKey;
import fr.euphyllia.fidorial.server.registry.keys.worldgen.TrunkPlacerTypeKeys;
import fr.euphyllia.fidorial.server.world.generation.feature.FeatureLibrary;
import fr.euphyllia.fidorial.server.world.generation.feature.StateFlags;
import fr.euphyllia.fidorial.server.world.generation.random.BitRandom;
import fr.euphyllia.fidorial.server.world.generation.value.IntSource;
import fr.euphyllia.fidorial.server.world.generation.value.Trig;
import fr.fidorial.registry.KeySet;
import fr.fidorial.registry.RegistryKey;
import fr.fidorial.world.block.BlockType;
import fr.fidorial.world.block.data.Orientable;
import fr.fidorial.world.dimension.IntProvider;

import java.util.ArrayList;
import java.util.List;

/**
 * The trunks of the trees: straight, leaning, forked, two by two, with branches, bent; each returns the points
 * where crowns grow.
 */
final class TrunkShapes {

    private TrunkShapes() {
    }

    /**
     * How tall a trunk grows: a base height plus two random parts.
     */
    record Height(int baseHeight, int heightRandA, int heightRandB) {
        static final MapCodec<Height> CODEC = RecordCodec.builder(Height.class)
                .required("base_height", Height::baseHeight, Codec.intRange(0, 32))
                .required("height_rand_a", Height::heightRandA, Codec.intRange(0, 24))
                .required("height_rand_b", Height::heightRandB, Codec.intRange(0, 24))
                .buildMap();

        int sample(final BitRandom random) {
            return baseHeight + random.nextInt(heightRandA + 1) + random.nextInt(heightRandB + 1);
        }
    }

    /**
     * A trunk, as the data describes it.
     */
    sealed interface Definition {

        Codec<Definition> CODEC = Codec.lazyInitialized(() -> DispatchCodecs.byType(ServerRegistryKey.TRUNK_PLACER_TYPE, List.of(
                DispatchCodecs.Typed.of(TrunkPlacerTypeKeys.STRAIGHT_TRUNK_PLACER, Straight.class, Straight.CODEC),
                DispatchCodecs.Typed.of(TrunkPlacerTypeKeys.FORKING_TRUNK_PLACER, Forking.class, Forking.CODEC),
                DispatchCodecs.Typed.of(TrunkPlacerTypeKeys.GIANT_TRUNK_PLACER, Giant.class, Giant.CODEC),
                DispatchCodecs.Typed.of(TrunkPlacerTypeKeys.MEGA_JUNGLE_TRUNK_PLACER, MegaJungle.class, MegaJungle.CODEC),
                DispatchCodecs.Typed.of(TrunkPlacerTypeKeys.DARK_OAK_TRUNK_PLACER, DarkOak.class, DarkOak.CODEC),
                DispatchCodecs.Typed.of(TrunkPlacerTypeKeys.FANCY_TRUNK_PLACER, Fancy.class, Fancy.CODEC),
                DispatchCodecs.Typed.of(TrunkPlacerTypeKeys.BENDING_TRUNK_PLACER, Bending.class, Bending.CODEC),
                DispatchCodecs.Typed.of(TrunkPlacerTypeKeys.UPWARDS_BRANCHING_TRUNK_PLACER, UpwardsBranching.class, UpwardsBranching.CODEC),
                DispatchCodecs.Typed.of(TrunkPlacerTypeKeys.CHERRY_TRUNK_PLACER, Cherry.class, Cherry.CODEC),
                DispatchCodecs.Typed.of(TrunkPlacerTypeKeys.POPLAR_TRUNK_PLACER, Poplar.class, Poplar.CODEC))));

        Height height();

        record Straight(Height height, IntProvider trunkWidth) implements Definition {
            static final MapCodec<Straight> CODEC = RecordCodec.builder(Straight.class)
                    .inline(Straight::height, Height.CODEC)
                    .field("trunk_width", Straight::trunkWidth, IntSource.codec(1, Integer.MAX_VALUE), new IntProvider.Constant(1))
                    .buildMap();
        }

        record Forking(Height height) implements Definition {
            static final MapCodec<Forking> CODEC = RecordCodec.builder(Forking.class).inline(Forking::height, Height.CODEC).buildMap();
        }

        record Giant(Height height) implements Definition {
            static final MapCodec<Giant> CODEC = RecordCodec.builder(Giant.class).inline(Giant::height, Height.CODEC).buildMap();
        }

        record MegaJungle(Height height) implements Definition {
            static final MapCodec<MegaJungle> CODEC = RecordCodec.builder(MegaJungle.class).inline(MegaJungle::height, Height.CODEC).buildMap();
        }

        record DarkOak(Height height) implements Definition {
            static final MapCodec<DarkOak> CODEC = RecordCodec.builder(DarkOak.class).inline(DarkOak::height, Height.CODEC).buildMap();
        }

        record Fancy(Height height) implements Definition {
            static final MapCodec<Fancy> CODEC = RecordCodec.builder(Fancy.class).inline(Fancy::height, Height.CODEC).buildMap();
        }

        record Bending(Height height, int minHeightForLeaves, IntProvider bendLength) implements Definition {
            static final MapCodec<Bending> CODEC = RecordCodec.builder(Bending.class)
                    .inline(Bending::height, Height.CODEC)
                    .field("min_height_for_leaves", Bending::minHeightForLeaves, CommonCodecs.POSITIVE_INT, 1)
                    .required("bend_length", Bending::bendLength, IntSource.codec(1, 64))
                    .buildMap();
        }

        record UpwardsBranching(Height height, IntProvider extraBranchSteps, float placeBranchPerLogProbability,
                                IntProvider extraBranchLength, KeySet<BlockType> canGrowThrough) implements Definition {
            static final MapCodec<UpwardsBranching> CODEC = RecordCodec.builder(UpwardsBranching.class)
                    .inline(UpwardsBranching::height, Height.CODEC)
                    .required("extra_branch_steps", UpwardsBranching::extraBranchSteps, IntSource.codec(1, Integer.MAX_VALUE))
                    .required("place_branch_per_log_probability", UpwardsBranching::placeBranchPerLogProbability, Codec.floatRange(0.0F, 1.0F))
                    .required("extra_branch_length", UpwardsBranching::extraBranchLength, IntSource.codec(0, Integer.MAX_VALUE))
                    .required("can_grow_through", UpwardsBranching::canGrowThrough, ReferenceCodecs.keySet(RegistryKey.BLOCK))
                    .buildMap();
        }

        record Cherry(Height height, IntProvider branchCount, IntProvider branchHorizontalLength, IntProvider.Uniform branchStartOffsetFromTop,
                      IntProvider branchEndOffsetFromTop) implements Definition {
            private static final Codec<IntProvider.Uniform> BRANCH_START = IntProviderCodecs.UNIFORM.codec().validate(CommonCodecs.check(
                    start -> start.minInclusive() >= -16 && start.maxInclusive() <= 0 && start.maxInclusive() > start.minInclusive(),
                    start -> "Expected a range of at least 2 values within [-16, 0], got " + start));

            static final MapCodec<Cherry> CODEC = RecordCodec.builder(Cherry.class)
                    .inline(Cherry::height, Height.CODEC)
                    .required("branch_count", Cherry::branchCount, IntSource.codec(1, 3))
                    .required("branch_horizontal_length", Cherry::branchHorizontalLength, IntSource.codec(2, 16))
                    .required("branch_start_offset_from_top", Cherry::branchStartOffsetFromTop, BRANCH_START)
                    .required("branch_end_offset_from_top", Cherry::branchEndOffsetFromTop, IntSource.codec(-16, 16))
                    .buildMap();
        }

        record Poplar(Height height, IntProvider trunkHeightAboveBranches, IntProvider branchAmount) implements Definition {
            static final MapCodec<Poplar> CODEC = RecordCodec.builder(Poplar.class)
                    .inline(Poplar::height, Height.CODEC)
                    .required("trunk_height_above_branches", Poplar::trunkHeightAboveBranches, IntSource.codec(0, 8))
                    .required("branch_amount", Poplar::branchAmount, IntSource.codec(1, 4))
                    .buildMap();
        }
    }

    /**
     * A kind of trunk.
     */
    abstract static class Shape {

        private final Height height;

        Shape(final Height height) {
            this.height = height;
        }

        int height(final BitRandom random) {
            return height.sample(random);
        }

        abstract List<Trees.Attachment> place(Trees.Build build, int treeHeight, int x, int y, int z);

        boolean validPos(final Trees.Build build, final int x, final int y, final int z) {
            return build.validTreePos(x, y, z);
        }

        boolean isFree(final Trees.Build build, final int x, final int y, final int z) {
            return validPos(build, x, y, z) || build.isLog(x, y, z);
        }

        void placeLogIfFree(final Trees.Build build, final int x, final int y, final int z) {
            if (isFree(build, x, y, z)) {
                build.placeLog(x, y, z);
            }
        }
    }

    static Shape of(final Definition definition, final FeatureLibrary library) {
        return switch (definition) {
            case Definition.Straight(final Height height, final IntProvider width) -> new Straight(height, IntSource.of(width));
            case Definition.Forking(final Height height) -> new Forking(height);
            case Definition.Giant(final Height height) -> new Giant(height);
            case Definition.MegaJungle(final Height height) -> new MegaJungle(height);
            case Definition.DarkOak(final Height height) -> new DarkOak(height);
            case Definition.Fancy(final Height height) -> new Fancy(height);
            case Definition.Bending(final Height height, final int minHeightForLeaves, final IntProvider bendLength) ->
                    new Bending(height, minHeightForLeaves, IntSource.of(bendLength));
            case final Definition.UpwardsBranching branching -> new UpwardsBranching(branching, library.blockSet(branching.canGrowThrough()));
            case final Definition.Cherry cherry -> new Cherry(cherry);
            case Definition.Poplar(final Height height, final IntProvider aboveBranches, final IntProvider branchAmount) ->
                    new Poplar(height, IntSource.of(aboveBranches), IntSource.of(branchAmount));
        };
    }

    private static final class Straight extends Shape {

        private final IntSource width;

        Straight(final Height height, final IntSource width) {
            super(height);
            this.width = width;
        }

        @Override
        List<Trees.Attachment> place(final Trees.Build build, final int treeHeight, final int x, final int y, final int z) {
            final int trunkWidth = width.sample(build.random);
            final int toNorthWest = (trunkWidth - 1) / 2;
            final int toSouthEast = trunkWidth / 2;
            final int minX = x - toNorthWest;
            final int minZ = z - toNorthWest;
            final int maxX = x + toSouthEast;
            final int maxZ = z + toSouthEast;
            for (int pz = minZ; pz <= maxZ; pz++) {
                for (int px = minX; px <= maxX; px++) {
                    build.placeBelowTrunk(px, y - 1, pz);
                }
            }
            for (int dy = 0; dy < treeHeight; dy++) {
                for (int pz = minZ; pz <= maxZ; pz++) {
                    for (int px = minX; px <= maxX; px++) {
                        build.placeLog(px, y + dy, pz);
                    }
                }
            }
            return List.of(new Trees.Attachment(minX, y + treeHeight, minZ, 0, 0, trunkWidth, trunkWidth));
        }
    }

    private static final class Forking extends Shape {

        Forking(final Height height) {
            super(height);
        }

        @Override
        List<Trees.Attachment> place(final Trees.Build build, final int treeHeight, final int x, final int y, final int z) {
            final BitRandom random = build.random;
            build.placeBelowTrunk(x, y - 1, z);
            final List<Trees.Attachment> attachments = new ArrayList<>();
            final int lean = Facing.randomHorizontal(random);
            final int leanHeight = treeHeight - random.nextInt(4) - 1;
            int leanSteps = 3 - random.nextInt(3);
            int tx = x;
            int tz = z;
            int top = Integer.MIN_VALUE;
            for (int dy = 0; dy < treeHeight; dy++) {
                final int py = y + dy;
                if (dy >= leanHeight && leanSteps > 0) {
                    tx += Facing.DX[lean];
                    tz += Facing.DZ[lean];
                    leanSteps--;
                }
                if (build.placeLog(tx, py, tz)) {
                    top = py + 1;
                }
            }
            if (top != Integer.MIN_VALUE) {
                attachments.add(Trees.Attachment.of(tx, top, tz, 1, false));
            }
            tx = x;
            tz = z;
            final int branch = Facing.randomHorizontal(random);
            if (branch != lean) {
                final int branchStart = leanHeight - random.nextInt(2) - 1;
                int branchSteps = 1 + random.nextInt(3);
                top = Integer.MIN_VALUE;
                for (int dy = branchStart; dy < treeHeight && branchSteps > 0; branchSteps--) {
                    if (dy >= 1) {
                        final int py = y + dy;
                        tx += Facing.DX[branch];
                        tz += Facing.DZ[branch];
                        if (build.placeLog(tx, py, tz)) {
                            top = py + 1;
                        }
                    }
                    dy++;
                }
                if (top != Integer.MIN_VALUE) {
                    attachments.add(Trees.Attachment.of(tx, top, tz, 0, false));
                }
            }
            return attachments;
        }
    }

    private static class Giant extends Shape {

        Giant(final Height height) {
            super(height);
        }

        @Override
        List<Trees.Attachment> place(final Trees.Build build, final int treeHeight, final int x, final int y, final int z) {
            build.placeBelowTrunk(x, y - 1, z);
            build.placeBelowTrunk(x + 1, y - 1, z);
            build.placeBelowTrunk(x, y - 1, z + 1);
            build.placeBelowTrunk(x + 1, y - 1, z + 1);
            for (int dy = 0; dy < treeHeight; dy++) {
                placeLogIfFree(build, x, y + dy, z);
                if (dy < treeHeight - 1) {
                    placeLogIfFree(build, x + 1, y + dy, z);
                    placeLogIfFree(build, x + 1, y + dy, z + 1);
                    placeLogIfFree(build, x, y + dy, z + 1);
                }
            }
            return new ArrayList<>(List.of(Trees.Attachment.of(x, y + treeHeight, z, 0, true)));
        }
    }

    private static final class MegaJungle extends Giant {

        MegaJungle(final Height height) {
            super(height);
        }

        @Override
        List<Trees.Attachment> place(final Trees.Build build, final int treeHeight, final int x, final int y, final int z) {
            final List<Trees.Attachment> attachments = super.place(build, treeHeight, x, y, z);
            final BitRandom random = build.random;
            for (int branchHeight = treeHeight - 2 - random.nextInt(4); branchHeight > treeHeight / 2;
                 branchHeight -= 2 + random.nextInt(4)) {
                final float angle = random.nextFloat() * (float) (Math.PI * 2);
                int bx = 0;
                int bz = 0;
                for (int b = 0; b < 5; b++) {
                    bx = (int) (1.5F + Trig.cos(angle) * b);
                    bz = (int) (1.5F + Trig.sin(angle) * b);
                    build.placeLog(x + bx, y + branchHeight - 3 + b / 2, z + bz);
                }
                attachments.add(Trees.Attachment.of(x + bx, y + branchHeight, z + bz, -2, false));
            }
            return attachments;
        }
    }

    private static final class DarkOak extends Shape {

        DarkOak(final Height height) {
            super(height);
        }

        @Override
        List<Trees.Attachment> place(final Trees.Build build, final int treeHeight, final int x, final int y, final int z) {
            final BitRandom random = build.random;
            final List<Trees.Attachment> attachments = new ArrayList<>();
            build.placeBelowTrunk(x, y - 1, z);
            build.placeBelowTrunk(x + 1, y - 1, z);
            build.placeBelowTrunk(x, y - 1, z + 1);
            build.placeBelowTrunk(x + 1, y - 1, z + 1);
            final int lean = Facing.randomHorizontal(random);
            final int leanHeight = treeHeight - random.nextInt(4);
            int leanSteps = 2 - random.nextInt(3);
            int tx = x;
            int tz = z;
            final int top = y + treeHeight - 1;
            for (int dy = 0; dy < treeHeight; dy++) {
                if (dy >= leanHeight && leanSteps > 0) {
                    tx += Facing.DX[lean];
                    tz += Facing.DZ[lean];
                    leanSteps--;
                }
                final int py = y + dy;
                if (build.airOrLeaves(tx, py, tz)) {
                    build.placeLog(tx, py, tz);
                    build.placeLog(tx + 1, py, tz);
                    build.placeLog(tx, py, tz + 1);
                    build.placeLog(tx + 1, py, tz + 1);
                }
            }
            attachments.add(Trees.Attachment.of(tx, top, tz, 0, true));
            for (int ox = -1; ox <= 2; ox++) {
                for (int oz = -1; oz <= 2; oz++) {
                    if ((ox < 0 || ox > 1 || oz < 0 || oz > 1) && random.nextInt(3) <= 0) {
                        final int length = random.nextInt(3) + 2;
                        for (int b = 0; b < length; b++) {
                            build.placeLog(x + ox, top - b - 1, z + oz);
                        }
                        attachments.add(Trees.Attachment.of(x + ox, top, z + oz, 0, false));
                    }
                }
            }
            return attachments;
        }
    }

    /**
     * The large oak: a tall trunk with limbs reaching out to clusters of leaves around it.
     */
    private static final class Fancy extends Shape {

        private record Cluster(int x, int y, int z, int branchBase) {
        }

        Fancy(final Height height) {
            super(height);
        }

        @Override
        List<Trees.Attachment> place(final Trees.Build build, final int treeHeight, final int x, final int y, final int z) {
            final BitRandom random = build.random;
            final int height = treeHeight + 2;
            final int trunkHeight = (int) Math.floor(height * 0.618);
            build.placeBelowTrunk(x, y - 1, z);
            final int clustersPerY = Math.min(1, (int) Math.floor(1.382 + Math.pow(1.0 * height / 13.0, 2.0)));
            final int trunkTop = y + trunkHeight;
            int relativeY = height - 5;
            final List<Cluster> clusters = new ArrayList<>();
            clusters.add(new Cluster(x, y + relativeY, z, trunkTop));
            for (; relativeY >= 0; relativeY--) {
                final float shape = treeShape(height, relativeY);
                if (shape < 0.0F) {
                    continue;
                }
                for (int i = 0; i < clustersPerY; i++) {
                    final double radius = 1.0 * shape * (random.nextFloat() + 0.328);
                    final double angle = random.nextFloat() * 2.0F * Math.PI;
                    final double cx = radius * Math.sin(angle) + 0.5;
                    final double cz = radius * Math.cos(angle) + 0.5;
                    final int startX = x + (int) Math.floor(cx);
                    final int startY = y + relativeY - 1;
                    final int startZ = z + (int) Math.floor(cz);
                    if (limb(build, startX, startY, startZ, startX, startY + 5, startZ, false)) {
                        final int dx = x - startX;
                        final int dz = z - startZ;
                        final double branchHeight = startY - Math.sqrt(dx * dx + dz * dz) * 0.381;
                        final int branchTop = branchHeight > trunkTop ? trunkTop : (int) branchHeight;
                        if (limb(build, x, branchTop, z, startX, startY, startZ, false)) {
                            clusters.add(new Cluster(startX, startY, startZ, branchTop));
                        }
                    }
                }
            }
            limb(build, x, y, z, x, y + trunkHeight, z, true);
            for (final Cluster cluster : clusters) {
                final boolean atTrunk = cluster.x() == x && cluster.y() == cluster.branchBase() && cluster.z() == z;
                if (!atTrunk && keepsBranch(height, cluster.branchBase() - y)) {
                    limb(build, x, cluster.branchBase(), z, cluster.x(), cluster.y(), cluster.z(), true);
                }
            }
            final List<Trees.Attachment> attachments = new ArrayList<>();
            for (final Cluster cluster : clusters) {
                if (keepsBranch(height, cluster.branchBase() - y)) {
                    attachments.add(Trees.Attachment.of(cluster.x(), cluster.y(), cluster.z(), 0, false));
                }
            }
            return attachments;
        }

        /**
         * Walks a straight line between two blocks: checks it is free, or sets logs along it.
         */
        private boolean limb(final Trees.Build build, final int sx, final int sy, final int sz, final int ex, final int ey,
                             final int ez, final boolean place) {
            if (!place && sx == ex && sy == ey && sz == ez) {
                return true;
            }
            final int ddx = ex - sx;
            final int ddy = ey - sy;
            final int ddz = ez - sz;
            final int steps = Math.max(Math.abs(ddx), Math.max(Math.abs(ddy), Math.abs(ddz)));
            final float stepX = (float) ddx / steps;
            final float stepY = (float) ddy / steps;
            final float stepZ = (float) ddz / steps;
            for (int i = 0; i <= steps; i++) {
                final int px = sx + (int) Math.floor(0.5F + i * stepX);
                final int py = sy + (int) Math.floor(0.5F + i * stepY);
                final int pz = sz + (int) Math.floor(0.5F + i * stepZ);
                if (place) {
                    build.placeLog(px, py, pz, build.axis(logAxis(sx, sz, px, pz)));
                } else if (!isFree(build, px, py, pz)) {
                    return false;
                }
            }
            return true;
        }

        private static Orientable.Axis logAxis(final int sx, final int sz, final int px, final int pz) {
            final int xDiff = Math.abs(px - sx);
            final int zDiff = Math.abs(pz - sz);
            final int most = Math.max(xDiff, zDiff);
            if (most > 0) {
                return xDiff == most ? Orientable.Axis.X : Orientable.Axis.Z;
            }
            return Orientable.Axis.Y;
        }

        private static boolean keepsBranch(final int height, final int localY) {
            return localY >= height * 0.2;
        }

        private static float treeShape(final int height, final int y) {
            if (y < height * 0.3F) {
                return -1.0F;
            }
            final float radius = height / 2.0F;
            final float adjacent = radius - y;
            float distance = (float) Math.sqrt(radius * radius - adjacent * adjacent);
            if (adjacent == 0.0F) {
                distance = radius;
            } else if (Math.abs(adjacent) >= radius) {
                return 0.0F;
            }
            return distance * 0.5F;
        }
    }

    private static final class Bending extends Shape {

        private final int minHeightForLeaves;
        private final IntSource bendLength;

        Bending(final Height height, final int minHeightForLeaves, final IntSource bendLength) {
            super(height);
            this.minHeightForLeaves = minHeightForLeaves;
            this.bendLength = bendLength;
        }

        @Override
        List<Trees.Attachment> place(final Trees.Build build, final int treeHeight, final int x, final int y, final int z) {
            final BitRandom random = build.random;
            final int direction = Facing.randomHorizontal(random);
            final int logHeight = treeHeight - 1;
            int px = x;
            int py = y;
            int pz = z;
            build.placeBelowTrunk(x, y - 1, z);
            final List<Trees.Attachment> points = new ArrayList<>();
            for (int i = 0; i <= logHeight; i++) {
                if (i + 1 >= logHeight + random.nextInt(2)) {
                    px += Facing.DX[direction];
                    pz += Facing.DZ[direction];
                }
                if (build.validTreePos(px, py, pz)) {
                    build.placeLog(px, py, pz);
                }
                if (i >= minHeightForLeaves) {
                    points.add(Trees.Attachment.of(px, py, pz, 0, false));
                }
                py++;
            }
            final int length = bendLength.sample(random);
            for (int i = 0; i <= length; i++) {
                if (build.validTreePos(px, py, pz)) {
                    build.placeLog(px, py, pz);
                }
                points.add(Trees.Attachment.of(px, py, pz, 0, false));
                px += Facing.DX[direction];
                pz += Facing.DZ[direction];
            }
            return points;
        }
    }

    private static final class UpwardsBranching extends Shape {

        private final IntSource extraSteps;
        private final float branchChance;
        private final IntSource extraLength;
        private final StateFlags.Membership growThrough;

        UpwardsBranching(final Definition.UpwardsBranching definition, final StateFlags.Membership growThrough) {
            super(definition.height());
            this.extraSteps = IntSource.of(definition.extraBranchSteps());
            this.branchChance = definition.placeBranchPerLogProbability();
            this.extraLength = IntSource.of(definition.extraBranchLength());
            this.growThrough = growThrough;
        }

        @Override
        boolean validPos(final Trees.Build build, final int x, final int y, final int z) {
            return super.validPos(build, x, y, z) || growThrough.test(build.region.id(x, y, z));
        }

        @Override
        List<Trees.Attachment> place(final Trees.Build build, final int treeHeight, final int x, final int y, final int z) {
            final BitRandom random = build.random;
            final List<Trees.Attachment> attachments = new ArrayList<>();
            for (int dy = 0; dy < treeHeight; dy++) {
                final int py = y + dy;
                if (build.placeLog(x, py, z) && dy < treeHeight - 1 && random.nextFloat() < branchChance) {
                    final int direction = Facing.randomHorizontal(random);
                    final int length = extraLength.sample(random);
                    final int start = Math.max(0, length - extraLength.sample(random) - 1);
                    final int steps = extraSteps.sample(random);
                    branch(build, treeHeight, attachments, x, py, z, direction, start, steps);
                }
                if (dy == treeHeight - 1) {
                    attachments.add(Trees.Attachment.of(x, py + 1, z, 0, false));
                }
            }
            return attachments;
        }

        private void branch(final Trees.Build build, final int treeHeight, final List<Trees.Attachment> attachments,
                            final int x, final int currentY, final int z, final int direction, final int start, int steps) {
            int topY = currentY + start;
            int bx = x;
            int bz = z;
            for (int index = start; index < treeHeight && steps > 0; index++, steps--) {
                if (index >= 1) {
                    final int py = currentY + index;
                    bx += Facing.DX[direction];
                    bz += Facing.DZ[direction];
                    topY = py;
                    if (build.placeLog(bx, py, bz)) {
                        topY = py + 1;
                    }
                    attachments.add(Trees.Attachment.of(bx, py, bz, 0, false));
                }
            }
            if (topY - currentY > 1) {
                attachments.add(Trees.Attachment.of(bx, topY, bz, 0, false));
                attachments.add(Trees.Attachment.of(bx, topY - 2, bz, 0, false));
            }
        }
    }

    private static final class Cherry extends Shape {

        private final IntSource branchCount;
        private final IntSource branchLength;
        private final int startMin;
        private final int startMax;
        private final IntSource branchEnd;

        Cherry(final Definition.Cherry definition) {
            super(definition.height());
            this.branchCount = IntSource.of(definition.branchCount());
            this.branchLength = IntSource.of(definition.branchHorizontalLength());
            this.startMin = definition.branchStartOffsetFromTop().minInclusive();
            this.startMax = definition.branchStartOffsetFromTop().maxInclusive();
            this.branchEnd = IntSource.of(definition.branchEndOffsetFromTop());
        }

        @Override
        List<Trees.Attachment> place(final Trees.Build build, final int treeHeight, final int x, final int y, final int z) {
            final BitRandom random = build.random;
            build.placeBelowTrunk(x, y - 1, z);
            final int first = Math.max(0, treeHeight - 1 + random.nextIntBetweenInclusive(startMin, startMax));
            int second = Math.max(0, treeHeight - 1 + random.nextIntBetweenInclusive(startMin, startMax - 1));
            if (second >= first) {
                second++;
            }
            final int count = branchCount.sample(random);
            final boolean middle = count == 3;
            final boolean bothSides = count >= 2;
            final int trunkHeight;
            if (middle) {
                trunkHeight = treeHeight;
            } else if (bothSides) {
                trunkHeight = Math.max(first, second) + 1;
            } else {
                trunkHeight = first + 1;
            }
            for (int dy = 0; dy < trunkHeight; dy++) {
                build.placeLog(x, y + dy, z);
            }
            final List<Trees.Attachment> attachments = new ArrayList<>();
            if (middle) {
                attachments.add(Trees.Attachment.of(x, y + trunkHeight, z, 0, false));
            }
            final int direction = Facing.randomHorizontal(random);
            final Orientable.Axis axis = Facing.axis(direction);
            attachments.add(branch(build, treeHeight, x, y, z, axis, direction, first, first < trunkHeight - 1));
            if (bothSides) {
                attachments.add(branch(build, treeHeight, x, y, z, axis, Facing.OPPOSITE[direction], second, second < trunkHeight - 1));
            }
            return attachments;
        }

        private Trees.Attachment branch(final Trees.Build build, final int treeHeight, final int x, final int y, final int z,
                                        final Orientable.Axis axis, final int direction, final int offset, final boolean middleContinues) {
            final BitRandom random = build.random;
            int px = x;
            int py = y + offset;
            int pz = z;
            final int endOffset = treeHeight - 1 + branchEnd.sample(random);
            final boolean extend = middleContinues || endOffset < offset;
            final int distance = branchLength.sample(random) + (extend ? 1 : 0);
            final int endX = x + Facing.DX[direction] * distance;
            final int endY = y + endOffset;
            final int endZ = z + Facing.DZ[direction] * distance;
            final int sideways = extend ? 2 : 1;
            for (int i = 0; i < sideways; i++) {
                px += Facing.DX[direction];
                pz += Facing.DZ[direction];
                build.placeLog(px, py, pz, build.axis(axis));
            }
            final int vertical = endY > py ? 1 : -1;
            while (true) {
                final int remaining = Math.abs(endX - px) + Math.abs(endY - py) + Math.abs(endZ - pz);
                if (remaining == 0) {
                    return Trees.Attachment.of(endX, endY + 1, endZ, 0, false);
                }
                final float chance = (float) Math.abs(endY - py) / remaining;
                final boolean up = random.nextFloat() < chance;
                if (up) {
                    py += vertical;
                    build.placeLog(px, py, pz);
                } else {
                    px += Facing.DX[direction];
                    pz += Facing.DZ[direction];
                    build.placeLog(px, py, pz, build.axis(axis));
                }
            }
        }
    }

    private static final class Poplar extends Shape {

        private final IntSource aboveBranches;
        private final IntSource branchAmount;

        Poplar(final Height height, final IntSource aboveBranches, final IntSource branchAmount) {
            super(height);
            this.aboveBranches = aboveBranches;
            this.branchAmount = branchAmount;
        }

        @Override
        List<Trees.Attachment> place(final Trees.Build build, final int treeHeight, final int x, final int y, final int z) {
            final BitRandom random = build.random;
            build.placeBelowTrunk(x, y - 1, z);
            final int upToBranches = treeHeight - aboveBranches.sample(random);
            for (int dy = 0; dy < treeHeight; dy++) {
                build.placeLog(x, y + dy, z);
                final int[] shuffled = Facing.shuffled(Facing.ALL, random);
                if (upToBranches - 1 == dy) {
                    final int branches = branchAmount.sample(random);
                    int placed = 0;
                    for (final int direction : shuffled) {
                        if (!Facing.isHorizontal(direction)) {
                            continue;
                        }
                        if (placed++ >= branches) {
                            break;
                        }
                        build.placeLog(x + Facing.DX[direction], y + dy, z + Facing.DZ[direction], build.axis(Facing.axis(direction)));
                    }
                }
            }
            return List.of(Trees.Attachment.of(x, y + upToBranches, z, 0, false));
        }
    }
}
