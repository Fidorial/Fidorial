package fr.euphyllia.fidorial.server.world.structure.layout;

import fr.euphyllia.fidorial.server.registry.data.BlockStateLightProperties;
import fr.euphyllia.fidorial.server.world.block.BlockSupport;
import fr.euphyllia.fidorial.server.world.chunk.BlockState;
import fr.euphyllia.fidorial.server.world.generation.random.LegacyRandom;
import fr.euphyllia.fidorial.server.world.structure.BlockValidator;
import fr.euphyllia.fidorial.server.world.structure.StructureBlocks;
import fr.euphyllia.fidorial.server.world.structure.math.Box;
import fr.euphyllia.fidorial.server.world.structure.math.Direction;
import fr.euphyllia.fidorial.server.world.structure.place.BlockTarget;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.registry.keys.BlockTypeKeys;
import fr.fidorial.registry.keys.BlockTypeTagKeys;
import fr.fidorial.registry.keys.EntityTypeKeys;
import fr.fidorial.world.BlockFace;
import fr.fidorial.world.biome.BiomeDefinition;
import fr.fidorial.world.block.BlockType;
import fr.fidorial.world.redstone.SupportType;
import net.kyori.adventure.nbt.CompoundBinaryTag;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/**
 * The pieces of a mineshaft and how each one is dug: the room it starts from, the corridors, the crossings and the
 * stairs between them.
 *
 * <p>Each chunk digs its part of a piece once its terrain is generated, after the pieces before it. A piece with water
 * or lava along its sides, or in the deep dark, is left out of the chunk. The others replace anything but the wood of
 * the mineshaft, so that the tunnels dug later do not cut through the supports.</p>
 */
final class MineshaftPieces {

    /**
     * The tallest wooden pillar put under a floor, and the longest chain hung above it.
     */
    private static final int MAX_PILLAR = 20;
    private static final int MAX_CHAIN = 50;
    /**
     * The chance that a block of the top of a corridor is dug, and that a block of a corridor of spiders holds a web.
     */
    private static final float CEILING_CHANCE = 0.8F;
    private static final float SPIDER_WEB_CHANCE = 0.6F;
    /**
     * The chances of the webs next to a support: right next to it, and one block further.
     */
    private static final float NEAR_WEB_CHANCE = 0.1F;
    private static final float FAR_WEB_CHANCE = 0.05F;
    private static final float TORCH_CHANCE = 0.05F;
    /**
     * The chance of the rails on a block of a corridor: inside the ground, and where the ground is open above.
     */
    private static final float RAIL_CHANCE = 0.7F;
    private static final float OPEN_RAIL_CHANCE = 0.9F;
    private static final int CHEST_CHANCE = 100;
    /**
     * The blocks a fence does not join to, whole as their sides are.
     */
    private static final Set<TypedKey<BlockType>> NOT_JOINED = Set.of(BlockTypeKeys.BARRIER, BlockTypeKeys.PUMPKIN,
            BlockTypeKeys.CARVED_PUMPKIN, BlockTypeKeys.JACK_O_LANTERN, BlockTypeKeys.MELON);
    /**
     * The blocks that fall when nothing holds them: no chain hangs from them.
     */
    private static final Set<TypedKey<BlockType>> FALLING = Set.of(BlockTypeKeys.SAND, BlockTypeKeys.RED_SAND,
            BlockTypeKeys.GRAVEL);

    /**
     * Salts of the draws left to chance, one per kind of choice.
     */
    private static final long CEILING = 0x2B7E151628AED2A6L;
    private static final long WEBS = 0x3C6EF372FE94F82BL;
    private static final long SUPPORT = 0x510E527FADE682D1L;
    private static final long TORCHES = 0x1F83D9ABFB41BD6BL;
    private static final long CHESTS = 0x5BE0CD19137E2179L;
    private static final long RAILS = 0x6A09E667F3BCC908L;
    private static final long SPAWNER = 0x243F6A8885A308D3L;

    private MineshaftPieces() {
    }

    /**
     * A piece of a mineshaft.
     */
    sealed interface Shaft extends GrownPieces.Piece<Shaft> permits Room, Corridor, Crossing, Stairs {

        /**
         * {@return the way the piece leads, {@code null} for the room}
         */
        @Nullable Direction facing();

        /**
         * {@return how many pieces lead from the room to this one, 0 for the room}
         */
        int depth();

        /**
         * Digs the part of the piece in a chunk.
         */
        void dig(PieceCanvas canvas, Blocks blocks);
    }

    /**
     * The room the mineshaft starts from: the ground as its floor under a vault, with an opening where each piece
     * around it starts.
     *
     * @param entrances the openings, in the world
     */
    record Room(Box box, List<Box> entrances) implements Shaft {

        static Room drawn(final LegacyRandom random, final int x, final int y, final int z) {
            final int maxX = x + 7 + random.nextInt(6);
            final int maxY = y + 4 + random.nextInt(6);
            final int maxZ = z + 7 + random.nextInt(6);
            return new Room(new Box(x, y, z, maxX, maxY, maxZ), new ArrayList<>());
        }

        @Override
        public Room moved(final int dy) {
            final List<Box> movedEntrances = new ArrayList<>(entrances.size());
            for (final Box entrance : entrances) {
                movedEntrances.add(entrance.moved(0, dy, 0));
            }
            return new Room(box.moved(0, dy, 0), List.copyOf(movedEntrances));
        }

        @Override
        public @Nullable Direction facing() {
            return null;
        }

        @Override
        public int depth() {
            return 0;
        }

        @Override
        public void dig(final PieceCanvas canvas, final Blocks blocks) {
            if (blocked(canvas, blocks)) {
                return;
            }
            final int width = box.maxX() - box.minX();
            final int height = box.maxY() - box.minY();
            final int depth = box.maxZ() - box.minZ();
            canvas.fill(0, 1, 0, width, Math.min(3, height), depth, blocks.air());
            for (final Box entrance : entrances) {
                canvas.fill(entrance.minX() - box.minX(), entrance.maxY() - 2 - box.minY(),
                        entrance.minZ() - box.minZ(), entrance.maxX() - box.minX(), entrance.maxY() - box.minY(),
                        entrance.maxZ() - box.minZ(), blocks.air());
            }
            canvas.fillUpperHalfSphere(0, 4, 0, width, height, depth, blocks.air());
        }
    }

    /**
     * A corridor three blocks wide and high, held up every five blocks by a support of wood, sometimes with rails or,
     * where there are no rails, sometimes full of webs around a spawner of cave spiders.
     *
     * @param sections the number of five blocks long sections, each with its support in the middle
     */
    record Corridor(Box box, Direction facing, int depth, boolean rails, boolean spiders, int sections)
            implements Shaft {

        @Override
        public Corridor moved(final int dy) {
            return new Corridor(box.moved(0, dy, 0), facing, depth, rails, spiders, sections);
        }

        @Override
        public void dig(final PieceCanvas canvas, final Blocks blocks) {
            if (blocked(canvas, blocks)) {
                return;
            }
            final int end = sections * 5 - 1;
            canvas.fill(0, 0, 0, 2, 1, end, blocks.air());
            canvas.fillSome(CEILING_CHANCE, 0, 2, 0, 2, 2, end, blocks.air(), false, CEILING);
            if (spiders) {
                canvas.fillSome(SPIDER_WEB_CHANCE, 0, 0, 0, 2, 1, end, blocks.cobweb(), true, WEBS);
            }
            for (int section = 0; section < sections; section++) {
                final int z = 2 + section * 5;
                support(canvas, blocks, z);
                for (final int x : new int[]{0, 2}) {
                    web(canvas, blocks, NEAR_WEB_CHANCE, x, z - 1);
                    web(canvas, blocks, NEAR_WEB_CHANCE, x, z + 1);
                    web(canvas, blocks, FAR_WEB_CHANCE, x, z - 2);
                    web(canvas, blocks, FAR_WEB_CHANCE, x, z + 2);
                }
                if (canvas.random(2, 0, z - 1, CHESTS).nextInt(CHEST_CHANCE) == 0) {
                    chest(canvas, blocks, 2, z - 1);
                }
                if (canvas.random(0, 0, z + 1, CHESTS).nextInt(CHEST_CHANCE) == 0) {
                    chest(canvas, blocks, 0, z + 1);
                }
            }
            if (spiders) {
                spawner(canvas, blocks);
            }
            for (int x = 0; x <= 2; x++) {
                for (int z = 0; z <= end; z++) {
                    floor(canvas, blocks, x, -1, z);
                }
            }
            pillars(canvas, blocks, 2);
            if (sections > 1) {
                pillars(canvas, blocks, end - 2);
            }
            if (rails) {
                final BlockState rail = canvas.alongX() ? blocks.railEastWest() : blocks.railNorthSouth();
                for (int z = 0; z <= end; z++) {
                    final BlockState below = canvas.get(1, -1, z);
                    if (below.isAir() || BlockStateLightProperties.opacity(below.name()) < 15) {
                        continue;
                    }
                    final float chance = canvas.interior(1, 0, z) ? RAIL_CHANCE : OPEN_RAIL_CHANCE;
                    if (canvas.inChunk(1, 0, z) && canvas.random(1, 0, z, RAILS).nextFloat() < chance) {
                        canvas.set(1, 0, z, rail);
                    }
                }
            }
        }

        /**
         * {@return the posts of the supports of the corridor in the world, {@code x, y, z} and the side they lean
         * against when nothing else holds them}
         */
        List<Post> posts() {
            final List<Post> posts = new ArrayList<>();
            final PieceFrame frame = new PieceFrame(box, facing);
            for (int section = 0; section < sections; section++) {
                final int z = 2 + section * 5;
                for (int y = 0; y <= 1; y++) {
                    posts.add(new Post(frame.worldX(0, z), frame.worldY(y), frame.worldZ(0, z),
                            frame.side(Direction.WEST)));
                    posts.add(new Post(frame.worldX(2, z), frame.worldY(y), frame.worldZ(2, z),
                            frame.side(Direction.EAST)));
                }
            }
            return posts;
        }

        /**
         * Puts up the support of a section where the ground holds above it: two posts of fence and a beam of planks,
         * or only the tops of the posts, sometimes with a torch on either side of the beam.
         */
        private static void support(final PieceCanvas canvas, final Blocks blocks, final int z) {
            for (int x = 0; x <= 2; x++) {
                if (canvas.get(x, 3, z).isAir()) {
                    return;
                }
            }
            canvas.fill(0, 0, z, 0, 1, z, blocks.fence(canvas.side(Direction.WEST)));
            canvas.fill(2, 0, z, 2, 1, z, blocks.fence(canvas.side(Direction.EAST)));
            final LegacyRandom random = canvas.random(1, 2, z, SUPPORT);
            if (random.nextInt(4) == 0) {
                canvas.set(0, 2, z, blocks.planks());
                canvas.set(2, 2, z, blocks.planks());
                return;
            }
            canvas.fill(0, 2, z, 2, 2, z, blocks.planks());
            if (canvas.random(1, 2, z - 1, TORCHES).nextFloat() < TORCH_CHANCE) {
                canvas.set(1, 2, z - 1, blocks.torch(canvas.side(Direction.SOUTH)));
            }
            if (canvas.random(1, 2, z + 1, TORCHES).nextFloat() < TORCH_CHANCE) {
                canvas.set(1, 2, z + 1, blocks.torch(canvas.side(Direction.NORTH)));
            }
        }

        /**
         * Hangs a web in a corner under the top of the corridor, where two of the blocks around hold it.
         */
        private static void web(final PieceCanvas canvas, final Blocks blocks, final float chance, final int x,
                                final int z) {
            if (!canvas.interior(x, 2, z) || canvas.random(x, 2, z, WEBS).nextFloat() >= chance) {
                return;
            }
            int holding = 0;
            for (final Direction side : Direction.values()) {
                final int nx = canvas.worldX(x, z) + side.stepX();
                final int ny = canvas.worldY(2) + side.stepY();
                final int nz = canvas.worldZ(x, z) + side.stepZ();
                if (sturdy(canvas, nx, ny, nz, face(side.opposite())) && ++holding >= 2) {
                    canvas.set(x, 2, z, blocks.cobweb());
                    return;
                }
            }
        }

        /**
         * Lays a rail where a minecart with a chest stood, on a floor that holds it.
         *
         * <p>The minecart itself is an entity, which the generation of the chunks does not add yet.</p>
         */
        private static void chest(final PieceCanvas canvas, final Blocks blocks, final int x, final int z) {
            if (!canvas.inChunk(x, 0, z) || !canvas.get(x, 0, z).isAir() || canvas.get(x, -1, z).isAir()) {
                return;
            }
            final boolean across = canvas.random(x, 0, z, CHESTS).nextBoolean();
            canvas.set(x, 0, z, across != canvas.alongX() ? blocks.railEastWest() : blocks.railNorthSouth());
        }

        /**
         * Puts the spawner of the corridor in the middle of its floor, near the support of the first section where
         * the ground is above it.
         */
        private void spawner(final PieceCanvas canvas, final Blocks blocks) {
            for (int section = 0; section < sections; section++) {
                final int z = 1 + section * 5 + canvas.random(1, 0, 2 + section * 5, SPAWNER).nextInt(3);
                if (underground(canvas, 1, 0, z)) {
                    if (canvas.inChunk(1, 0, z)) {
                        canvas.overwrite(1, 0, z, blocks.spawner(), blocks.spawnerData());
                    }
                    return;
                }
            }
        }

        /**
         * {@return whether a block of the piece is under the floor of the oceans, whatever chunk it is in}: unlike
         * {@link PieceCanvas#interior}, every chunk answers the same
         */
        private static boolean underground(final PieceCanvas canvas, final int x, final int y, final int z) {
            final int wx = canvas.worldX(x, z);
            final int wz = canvas.worldZ(x, z);
            return canvas.worldY(y + 1) < canvas.terrain().oceanFloor(wx, wz);
        }

        /**
         * Holds up the floor at both posts of a support, where the floor was laid over a hole.
         */
        private static void pillars(final PieceCanvas canvas, final Blocks blocks, final int z) {
            for (final int x : new int[]{0, 2}) {
                if (canvas.get(x, -1, z).name().equals(blocks.planks().name())) {
                    pillar(canvas, blocks, x, -1, z);
                }
            }
        }
    }

    /**
     * Where the tunnels cross, on one floor, or on two around a well between them.
     *
     * @param direction the way the crossing was entered
     */
    record Crossing(Box box, Direction direction, int depth) implements Shaft {

        boolean twoFloors() {
            return box.ySpan() > 3;
        }

        @Override
        public Crossing moved(final int dy) {
            return new Crossing(box.moved(0, dy, 0), direction, depth);
        }

        @Override
        public @Nullable Direction facing() {
            return null;
        }

        @Override
        public void dig(final PieceCanvas canvas, final Blocks blocks) {
            if (blocked(canvas, blocks)) {
                return;
            }
            final int width = box.maxX() - box.minX();
            final int height = box.maxY() - box.minY();
            final int depth = box.maxZ() - box.minZ();
            if (twoFloors()) {
                canvas.fill(1, 0, 0, width - 1, 2, depth, blocks.air());
                canvas.fill(0, 0, 1, width, 2, depth - 1, blocks.air());
                canvas.fill(1, height - 2, 0, width - 1, height, depth, blocks.air());
                canvas.fill(0, height - 2, 1, width, height, depth - 1, blocks.air());
                canvas.fill(1, 3, 1, width - 1, 3, depth - 1, blocks.air());
            } else {
                canvas.fill(1, 0, 0, width - 1, height, depth, blocks.air());
                canvas.fill(0, 0, 1, width, height, depth - 1, blocks.air());
            }
            for (final int x : new int[]{1, width - 1}) {
                for (final int z : new int[]{1, depth - 1}) {
                    if (!canvas.get(x, height + 1, z).isAir()) {
                        canvas.fill(x, 0, z, x, height, z, blocks.planks());
                    }
                }
            }
            for (int x = 0; x <= width; x++) {
                for (int z = 0; z <= depth; z++) {
                    floor(canvas, blocks, x, -1, z);
                }
            }
        }
    }

    /**
     * A tunnel going down five blocks along its length, without steps.
     */
    record Stairs(Box box, Direction facing, int depth) implements Shaft {

        @Override
        public Stairs moved(final int dy) {
            return new Stairs(box.moved(0, dy, 0), facing, depth);
        }

        @Override
        public void dig(final PieceCanvas canvas, final Blocks blocks) {
            if (blocked(canvas, blocks)) {
                return;
            }
            canvas.fill(0, 5, 0, 2, 7, 1, blocks.air());
            canvas.fill(0, 0, 7, 2, 2, 8, blocks.air());
            for (int step = 0; step < 5; step++) {
                canvas.fill(0, 5 - step - (step < 4 ? 1 : 0), 2 + step, 2, 7 - step, 2 + step, blocks.air());
            }
        }
    }

    /**
     * A post of a support, in the world.
     *
     * @param leans the side it leans against when nothing else holds it
     */
    record Post(int x, int y, int z, Direction leans) {
    }

    /**
     * Joins the posts of the supports to the blocks around them that a fence leans on, once every piece is dug in
     * the chunk: those whose side toward the post is whole, and the wooden fences. A side outside the chunk is joined
     * if it is the one the post leans against.
     */
    static void joinPosts(final List<Post> posts, final BlockTarget target, final Blocks blocks) {
        for (final Post post : posts) {
            if (!target.contains(post.x(), post.y(), post.z())
                    || !target.get(post.x(), post.y(), post.z()).name().equals(blocks.fence().name())) {
                continue;
            }
            final Set<Direction> joined = EnumSet.noneOf(Direction.class);
            for (final Direction side : Direction.HORIZONTAL) {
                final int x = post.x() + side.stepX();
                final int z = post.z() + side.stepZ();
                if (!target.contains(x, post.y(), z)) {
                    if (side == post.leans()) {
                        joined.add(side);
                    }
                    continue;
                }
                final BlockState next = target.get(x, post.y(), z);
                final boolean whole = !next.isTagged(BlockTypeTagKeys.LEAVES) && !NOT_JOINED.contains(next.name())
                        && BlockSupport.isFaceSturdy(next.data(), face(side.opposite()), SupportType.FULL);
                if (whole || next.isTagged(BlockTypeTagKeys.WOODEN_FENCES)) {
                    joined.add(side);
                }
            }
            target.set(post.x(), post.y(), post.z(), blocks.fence(joined), null);
        }
    }

    /**
     * The blocks a mineshaft is made of, its wood depending on its kind.
     *
     * @param joinedFences the fences by the sides they join
     * @param spawnerData  what the spawner of a corridor of spiders spawns
     * @param wood         the blocks of the mineshaft no later piece replaces: its planks, logs, fences and chains
     * @param blocking     the biomes no piece is dug in
     */
    record Blocks(
            BlockState air,
            BlockState planks,
            BlockState log,
            BlockState fence,
            Map<Set<Direction>, BlockState> joinedFences,
            BlockState chain,
            BlockState railNorthSouth,
            BlockState railEastWest,
            BlockState cobweb,
            Map<Direction, BlockState> torches,
            BlockState spawner,
            CompoundBinaryTag spawnerData,
            Set<TypedKey<BlockType>> wood,
            Set<TypedKey<BiomeDefinition>> blocking
    ) {

        /**
         * {@return the blocks of a mineshaft, {@code null} if one of them is unknown}
         */
        static @Nullable Blocks resolve(final BlockValidator validator, final MineshaftLayout.Kind kind,
                                        final Set<TypedKey<BiomeDefinition>> blocking) {
            final BlockState air = validator.resolve(BlockTypeKeys.CAVE_AIR, Map.of());
            final BlockState planks = validator.resolve(kind.planks(), Map.of());
            final BlockState log = validator.resolve(kind.log(), Map.of());
            final BlockState fence = validator.resolve(kind.fence(), Map.of());
            final BlockState chain = validator.resolve(BlockTypeKeys.IRON_CHAIN, Map.of());
            final BlockState railNorthSouth = StructureBlocks.resolve(validator, BlockTypeKeys.RAIL,
                    Map.of("shape", "north_south"));
            final BlockState railEastWest = StructureBlocks.resolve(validator, BlockTypeKeys.RAIL,
                    Map.of("shape", "east_west"));
            final BlockState cobweb = validator.resolve(BlockTypeKeys.COBWEB, Map.of());
            final BlockState spawner = validator.resolve(BlockTypeKeys.SPAWNER, Map.of());
            if (air == null || planks == null || log == null || fence == null || chain == null
                    || railNorthSouth == null || railEastWest == null || cobweb == null || spawner == null) {
                return null;
            }
            final Map<Set<Direction>, BlockState> joinedFences = new HashMap<>();
            for (int mask = 0; mask < 16; mask++) {
                final Set<Direction> sides = EnumSet.noneOf(Direction.class);
                final Map<String, String> properties = new HashMap<>();
                for (int i = 0; i < 4; i++) {
                    final Direction side = Direction.HORIZONTAL.get(i);
                    final boolean joined = (mask & 1 << i) != 0;
                    if (joined) {
                        sides.add(side);
                    }
                    properties.put(side.serializedName(), Boolean.toString(joined));
                }
                final BlockState joinedFence = StructureBlocks.resolve(validator, kind.fence(), properties);
                if (joinedFence == null) {
                    return null;
                }
                joinedFences.put(Set.copyOf(sides), joinedFence);
            }
            final Map<Direction, BlockState> torches = new EnumMap<>(Direction.class);
            for (final Direction side : Direction.HORIZONTAL) {
                final BlockState torch = StructureBlocks.resolve(validator, BlockTypeKeys.WALL_TORCH,
                        Map.of("facing", side.serializedName()));
                if (torch == null) {
                    return null;
                }
                torches.put(side, torch);
            }
            return new Blocks(air, planks, log, fence, Map.copyOf(joinedFences), chain, railNorthSouth, railEastWest,
                    cobweb, torches, spawner, caveSpiderSpawner(),
                    Set.of(kind.planks(), kind.log(), kind.fence(), BlockTypeKeys.IRON_CHAIN), blocking);
        }

        /**
         * {@return a fence joined toward one side}
         */
        BlockState fence(final Direction side) {
            return fence(Set.of(side));
        }

        /**
         * {@return a fence joined toward the given sides}
         */
        BlockState fence(final Set<Direction> sides) {
            return Objects.requireNonNull(joinedFences.get(Set.copyOf(sides)), "fence");
        }

        /**
         * {@return a torch on a wall, facing away from it}
         */
        BlockState torch(final Direction facing) {
            return Objects.requireNonNull(torches.get(facing), "torch");
        }

        boolean isWood(final BlockState state) {
            return wood.contains(state.name());
        }

        private static CompoundBinaryTag caveSpiderSpawner() {
            return CompoundBinaryTag.builder()
                    .put("SpawnData", CompoundBinaryTag.builder()
                            .put("entity", CompoundBinaryTag.builder()
                                    .putString("id", EntityTypeKeys.CAVE_SPIDER.key().asString())
                                    .build())
                            .build())
                    .putShort("Delay", (short) 20)
                    .putShort("MinSpawnDelay", (short) 200)
                    .putShort("MaxSpawnDelay", (short) 800)
                    .putShort("SpawnCount", (short) 4)
                    .putShort("MaxNearbyEntities", (short) 6)
                    .putShort("RequiredPlayerRange", (short) 16)
                    .putShort("SpawnRange", (short) 4)
                    .build();
        }
    }

    /**
     * {@return whether a piece is left out of the chunk}: the deep dark is at the middle of its part of the chunk, or
     * water or lava touches the sides of its box
     */
    private static boolean blocked(final PieceCanvas canvas, final Blocks blocks) {
        final Box area = canvas.chunkPart(1);
        if (area == null) {
            return true;
        }
        final int middleX = (area.minX() + area.maxX()) / 2;
        final int middleY = (area.minY() + area.maxY()) / 2;
        final int middleZ = (area.minZ() + area.maxZ()) / 2;
        if (blocks.blocking().contains(canvas.terrain().sourceBiome(middleX, middleY, middleZ))) {
            return true;
        }
        for (int x = area.minX(); x <= area.maxX(); x++) {
            for (int z = area.minZ(); z <= area.maxZ(); z++) {
                if (liquid(canvas, x, area.minY(), z) || liquid(canvas, x, area.maxY(), z)) {
                    return true;
                }
            }
        }
        for (int x = area.minX(); x <= area.maxX(); x++) {
            for (int y = area.minY(); y <= area.maxY(); y++) {
                if (liquid(canvas, x, y, area.minZ()) || liquid(canvas, x, y, area.maxZ())) {
                    return true;
                }
            }
        }
        for (int z = area.minZ(); z <= area.maxZ(); z++) {
            for (int y = area.minY(); y <= area.maxY(); y++) {
                if (liquid(canvas, area.minX(), y, z) || liquid(canvas, area.maxX(), y, z)) {
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * {@return whether a block of the world, read in the chunk being dug, holds what leans on one of its faces}
     */
    private static boolean sturdy(final PieceCanvas canvas, final int x, final int y, final int z,
                                  final BlockFace face) {
        final BlockState state = canvas.world(x, y, z);
        return state != null && BlockSupport.isFaceSturdy(state.data(), face, SupportType.FULL);
    }

    private static boolean liquid(final PieceCanvas canvas, final int x, final int y, final int z) {
        final BlockState state = canvas.world(x, y, z);
        return state != null && (state.name().equals(BlockTypeKeys.WATER) || state.name().equals(BlockTypeKeys.LAVA));
    }

    /**
     * Lays a plank where a block of the floor does not hold what stands on it, inside the ground.
     */
    private static void floor(final PieceCanvas canvas, final Blocks blocks, final int x, final int y, final int z) {
        if (!canvas.interior(x, y, z)) {
            return;
        }
        final BlockState state = canvas.get(x, y, z);
        if (!BlockSupport.isFaceSturdy(state.data(), BlockFace.UP, SupportType.FULL)) {
            canvas.overwrite(x, y, z, blocks.planks(), null);
        }
    }

    /**
     * Holds up a plank of a floor: with a pillar of logs down to the first block that holds it, if there is one
     * close enough, or else with a chain hung from the first block above that holds it, a fence between the chain
     * and the plank. Whichever is the closer wins.
     */
    private static void pillar(final PieceCanvas canvas, final Blocks blocks, final int x, final int y, final int z) {
        if (!canvas.inChunk(x, y, z)) {
            return;
        }
        final int wx = canvas.worldX(x, z);
        final int wy = canvas.worldY(y);
        final int wz = canvas.worldZ(x, z);
        final int minY = canvas.terrain().minY();
        final int maxY = canvas.terrain().maxY();
        boolean down = true;
        boolean up = true;
        for (int distance = 1; down || up; distance++) {
            if (down) {
                final BlockState below = canvas.worldOrAir(wx, wy - distance, wz);
                final boolean open = replaceable(below) && !below.name().equals(BlockTypeKeys.LAVA);
                if (!open && BlockSupport.isFaceSturdy(below.data(), BlockFace.UP, SupportType.FULL)) {
                    for (int fill = wy - distance + 1; fill < wy; fill++) {
                        canvas.overwriteWorld(wx, fill, wz, blocks.log());
                    }
                    return;
                }
                down = distance <= MAX_PILLAR && open && wy - distance > minY + 1;
            }
            if (up) {
                final BlockState above = canvas.worldOrAir(wx, wy + distance, wz);
                final boolean open = replaceable(above);
                if (!open && BlockSupport.isFaceSturdy(above.data(), BlockFace.DOWN, SupportType.CENTER)
                        && !FALLING.contains(above.name())) {
                    canvas.overwriteWorld(wx, wy + 1, wz, blocks.fence());
                    for (int fill = wy + 2; fill < wy + distance; fill++) {
                        canvas.overwriteWorld(wx, fill, wz, blocks.chain());
                    }
                    return;
                }
                up = distance <= MAX_CHAIN && open && wy + distance < maxY;
            }
        }
    }

    /**
     * {@return whether a structure may take the place of a block}: air, a fluid, or the glow lichen and the seagrass
     * that grow in them
     */
    private static boolean replaceable(final BlockState state) {
        return state.isAir() || state.name().equals(BlockTypeKeys.WATER) || state.name().equals(BlockTypeKeys.LAVA)
                || state.name().equals(BlockTypeKeys.GLOW_LICHEN) || state.name().equals(BlockTypeKeys.SEAGRASS)
                || state.name().equals(BlockTypeKeys.TALL_SEAGRASS);
    }

    private static BlockFace face(final Direction direction) {
        return switch (direction) {
            case DOWN -> BlockFace.DOWN;
            case UP -> BlockFace.UP;
            case NORTH -> BlockFace.NORTH;
            case SOUTH -> BlockFace.SOUTH;
            case WEST -> BlockFace.WEST;
            case EAST -> BlockFace.EAST;
        };
    }
}
