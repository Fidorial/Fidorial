package fr.euphyllia.fidorial.server.world.portal;

import com.google.common.base.Preconditions;
import fr.euphyllia.fidorial.server.codecs.BlockStateCodecs;
import fr.euphyllia.fidorial.server.world.chunk.BlockState;
import fr.euphyllia.fidorial.server.world.chunk.Heightmap;
import fr.fidorial.entity.Entity;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.registry.TagKey;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.registry.data.Item;
import fr.fidorial.sound.SoundEventDefinition;
import fr.fidorial.world.World;
import fr.fidorial.world.block.BlockData;
import fr.fidorial.world.block.BlockType;
import fr.fidorial.world.block.PropertyValue;
import fr.fidorial.world.portal.PortalType;
import net.kyori.adventure.key.Key;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.BiPredicate;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.function.ToIntFunction;

/**
 * The server's {@link PortalType.Builder}: puts a {@link BuiltPortalType} together out of the shapes,
 * ignitions, fillings, links and exits of this package.
 *
 * <p>The sets of blocks and items keep their tags as tags, read whenever a block or an item is looked
 * at: what a data pack adds to a tag counts from the next look.</p>
 */
final class PortalTypeBuilder implements PortalType.Builder {

    private static final int NO_TICKS = 0;

    private final Key key;
    private final BiPredicate<TypedKey<Item>, TagKey<Item>> itemTags;
    private final BlockSet portalBlocks = new BlockSet();
    private final List<InsideBox> inside = new ArrayList<>();
    private final List<LinkBuilder> links = new ArrayList<>();
    private @Nullable BlockData closed;
    private @Nullable FrameBuilder frame;
    private @Nullable PatternBuilder pattern;
    private @Nullable IgnitionBuilder ignition;
    private @Nullable FillingBuilder filling;
    private @Nullable ExitBuilder exit;
    private ToIntFunction<Entity> waitTimes = _ -> NO_TICKS;
    private ToIntFunction<Entity> cooldowns = _ -> NO_TICKS;
    private @Nullable LevelEffect openEffect;
    private @Nullable LevelEffect arrivalEffect;
    private int arrivalTicket;

    /**
     * @param key      the key of the type
     * @param itemTags how to tell whether an item belongs to a tag
     */
    PortalTypeBuilder(final Key key, final BiPredicate<TypedKey<Item>, TagKey<Item>> itemTags) {
        this.key = key;
        this.itemTags = itemTags;
    }

    @Override
    public PortalType.Builder portalBlocks(final TagKey<BlockType> tag, final PropertyValue<?>... properties) {
        portalBlocks.add(tag, properties(properties, "properties passed to PortalType.Builder.portalBlocks()"),
                "PortalType.Builder.portalBlocks()");
        return this;
    }

    @Override
    public PortalType.Builder portalBlocks(final TypedKey<BlockType> block, final PropertyValue<?>... properties) {
        portalBlocks.add(block, properties(properties, "properties passed to PortalType.Builder.portalBlocks()"),
                "PortalType.Builder.portalBlocks()");
        return this;
    }

    @Override
    public PortalType.Builder closedBlock(final BlockData block) {
        Preconditions.checkArgument(block != null, "The block passed to PortalType.Builder.closedBlock() must not be null");
        this.closed = block;
        return this;
    }

    @Override
    public PortalType.Builder inside(final double minX, final double minY, final double minZ,
                                     final double maxX, final double maxY, final double maxZ, final PropertyValue<?>... when) {
        final Map<String, String> having = properties(when, "properties passed to PortalType.Builder.inside()");
        Preconditions.checkArgument(minX <= maxX && minY <= maxY && minZ <= maxZ,
                "The part passed to PortalType.Builder.inside() must not end before it starts");
        inside.add(new InsideBox(having, minX, minY, minZ, maxX, maxY, maxZ));
        return this;
    }

    @Override
    public PortalType.Builder frame(final Consumer<Frame> frame) {
        Preconditions.checkArgument(frame != null, "The frame passed to PortalType.Builder.frame() must not be null");
        final FrameBuilder built = new FrameBuilder();
        frame.accept(built);
        this.frame = built;
        this.pattern = null;
        return this;
    }

    @Override
    public PortalType.Builder pattern(final Consumer<Pattern> pattern) {
        Preconditions.checkArgument(pattern != null, "The pattern passed to PortalType.Builder.pattern() must not be null");
        final PatternBuilder built = new PatternBuilder();
        pattern.accept(built);
        this.pattern = built;
        this.frame = null;
        return this;
    }

    @Override
    public PortalType.Builder ignition(final Consumer<Ignition> ignition) {
        Preconditions.checkArgument(ignition != null, "The ignition passed to PortalType.Builder.ignition() must not be null");
        final IgnitionBuilder built = new IgnitionBuilder();
        ignition.accept(built);
        this.ignition = built;
        return this;
    }

    @Override
    public PortalType.Builder filling(final Consumer<Filling> filling) {
        Preconditions.checkArgument(filling != null, "The filling passed to PortalType.Builder.filling() must not be null");
        final FillingBuilder built = new FillingBuilder();
        filling.accept(built);
        this.filling = built;
        return this;
    }

    @Override
    public PortalType.Builder link(final Consumer<Link> link) {
        Preconditions.checkArgument(link != null, "The link passed to PortalType.Builder.link() must not be null");
        final LinkBuilder built = new LinkBuilder();
        link.accept(built);
        links.add(built);
        return this;
    }

    @Override
    public PortalType.Builder exit(final Consumer<Exit> exit) {
        Preconditions.checkArgument(exit != null, "The exit passed to PortalType.Builder.exit() must not be null");
        this.exit = ExitBuilder.of(exit);
        return this;
    }

    @Override
    public PortalType.Builder transitionTime(final ToIntFunction<Entity> ticks) {
        Preconditions.checkArgument(ticks != null, "The ticks passed to PortalType.Builder.transitionTime() must not be null");
        this.waitTimes = ticks;
        return this;
    }

    @Override
    public PortalType.Builder cooldown(final ToIntFunction<Entity> ticks) {
        Preconditions.checkArgument(ticks != null, "The ticks passed to PortalType.Builder.cooldown() must not be null");
        this.cooldowns = ticks;
        return this;
    }

    @Override
    public PortalType.Builder openEffect(final int levelEvent, final int data, final Predicate<World> everyone) {
        Preconditions.checkArgument(everyone != null, "The predicate passed to PortalType.Builder.openEffect() must not be null");
        this.openEffect = new LevelEffect(levelEvent, data, everyone);
        return this;
    }

    @Override
    public PortalType.Builder arrivalEffect(final int levelEvent, final int data) {
        this.arrivalEffect = new LevelEffect(levelEvent, data, null);
        return this;
    }

    @Override
    public PortalType.Builder arrivalTicket(final int ticks) {
        Preconditions.checkArgument(ticks >= 0, "The ticks passed to PortalType.Builder.arrivalTicket() must not be negative, got %s", ticks);
        this.arrivalTicket = ticks;
        return this;
    }

    @Override
    public PortalType build() {
        Preconditions.checkState(!portalBlocks.isEmpty(), "The portal %s has no portal block", key.asString());
        Preconditions.checkState(closed != null, "The portal %s leaves no block behind once it closes", key.asString());
        final Predicate<BlockState> portals = portalBlocks.matcher();
        final PortalShape shape;
        if (frame != null) {
            shape = frame.build(portals);
        } else if (pattern != null) {
            shape = pattern.build(portals);
        } else {
            throw new IllegalStateException("The portal " + key.asString() + " has no frame");
        }
        final List<PortalLink> builtLinks = new ArrayList<>(links.size());
        for (final LinkBuilder link : links) {
            builtLinks.add(link.build(shape));
        }
        return new BuiltPortalType(key, portals, inside, closed, shape,
                ignition == null ? null : ignition.build(), filling == null ? null : filling.build(), builtLinks,
                exit == null ? null : exit.build(shape), waitTimes, cooldowns, openEffect,
                new BuiltPortalType.Arrival(arrivalEffect, arrivalTicket));
    }

    /**
     * Blocks given as tags or one at a time, in any state or in the states having some properties
     * only; the tags read whenever a block is looked at.
     */
    private static final class BlockSet {

        private final List<TagKey<BlockType>> tags = new ArrayList<>();
        private final Set<TypedKey<BlockType>> blocks = new HashSet<>();
        private final List<SomeStates> someStates = new ArrayList<>();

        /**
         * Blocks counting in the states having some properties only.
         *
         * @param blocks     the blocks
         * @param properties the properties they must have, by name
         */
        private record SomeStates(Predicate<BlockState> blocks, Map<String, String> properties) {

            boolean test(final BlockState state) {
                return blocks.test(state) && BlockStateCodecs.holds(state.data(), properties);
            }
        }

        void add(final @Nullable TagKey<BlockType> tag, final String method) {
            Preconditions.checkArgument(tag != null, "The tag passed to %s must not be null", method);
            tags.add(tag);
        }

        void add(final @Nullable TypedKey<BlockType> block, final String method) {
            Preconditions.checkArgument(block != null, "The block passed to %s must not be null", method);
            blocks.add(block);
        }

        void add(final @Nullable TagKey<BlockType> tag, final Map<String, String> having, final String method) {
            if (having.isEmpty()) {
                add(tag, method);
                return;
            }
            Preconditions.checkArgument(tag != null, "The tag passed to %s must not be null", method);
            someStates.add(new SomeStates(state -> state.isTagged(tag), having));
        }

        void add(final @Nullable TypedKey<BlockType> block, final Map<String, String> having, final String method) {
            if (having.isEmpty()) {
                add(block, method);
                return;
            }
            Preconditions.checkArgument(block != null, "The block passed to %s must not be null", method);
            someStates.add(new SomeStates(state -> state.name().equals(block), having));
        }

        boolean isEmpty() {
            return tags.isEmpty() && blocks.isEmpty() && someStates.isEmpty();
        }

        Predicate<BlockState> matcher() {
            final List<TagKey<BlockType>> inTags = List.copyOf(tags);
            final Set<TypedKey<BlockType>> named = Set.copyOf(blocks);
            final List<SomeStates> partly = List.copyOf(someStates);
            return state -> {
                if (named.contains(state.name())) {
                    return true;
                }
                for (final TagKey<BlockType> tag : inTags) {
                    if (state.isTagged(tag)) {
                        return true;
                    }
                }
                for (final SomeStates states : partly) {
                    if (states.test(state)) {
                        return true;
                    }
                }
                return false;
            };
        }
    }

    /**
     * Items given as tags or one at a time; the tags read whenever an item is looked at.
     */
    private final class ItemSet {

        private final List<TagKey<Item>> tags = new ArrayList<>();
        private final Set<TypedKey<Item>> items = new HashSet<>();

        void add(final @Nullable TagKey<Item> tag, final String method) {
            Preconditions.checkArgument(tag != null, "The tag passed to %s must not be null", method);
            tags.add(tag);
        }

        void add(final @Nullable TypedKey<Item> item, final String method) {
            Preconditions.checkArgument(item != null, "The item passed to %s must not be null", method);
            items.add(item);
        }

        boolean isEmpty() {
            return tags.isEmpty() && items.isEmpty();
        }

        Predicate<TypedKey<Item>> matcher() {
            final List<TagKey<Item>> inTags = List.copyOf(tags);
            final Set<TypedKey<Item>> named = Set.copyOf(items);
            final BiPredicate<TypedKey<Item>, TagKey<Item>> lookup = itemTags;
            return item -> {
                if (named.contains(item)) {
                    return true;
                }
                for (final TagKey<Item> tag : inTags) {
                    if (lookup.test(item, tag)) {
                        return true;
                    }
                }
                return false;
            };
        }
    }

    private static Map<String, String> properties(final PropertyValue<?>[] values, final String what) {
        Preconditions.checkArgument(values != null, "The %s must not be null", what);
        return properties(Arrays.asList(values), what);
    }

    /// {@return property values by the names they are written with}, as the shapes compare them with
    /// the blocks
    private static Map<String, String> properties(final List<? extends PropertyValue<?>> values, final String what) {
        Preconditions.checkArgument(values != null, "The %s must not be null", what);
        final Map<String, String> names = new HashMap<>();
        for (final PropertyValue<?> value : values) {
            Preconditions.checkArgument(value != null, "The %s must not be null", what);
            final String previous = names.putIfAbsent(value.property().name(), value.valueName());
            Preconditions.checkArgument(previous == null || previous.equals(value.valueName()),
                    "The %s give two values to '%s'", what, value.property().name());
        }
        return Map.copyOf(names);
    }

    private static final class FrameBuilder implements PortalType.Builder.Frame {

        private final BlockSet blocks = new BlockSet();
        private final BlockSet replaceable = new BlockSet();
        private int minWidth;
        private int maxWidth;
        private int minHeight;
        private int maxHeight;
        private FrameShape.@Nullable Fill fill;
        private boolean closesWithFrame;

        @Override
        public Frame blocks(final TagKey<BlockType> tag) {
            blocks.add(tag, "Frame.blocks()");
            return this;
        }

        @Override
        public Frame blocks(final TypedKey<BlockType> block) {
            blocks.add(block, "Frame.blocks()");
            return this;
        }

        @Override
        public Frame replaceable(final TagKey<BlockType> tag) {
            replaceable.add(tag, "Frame.replaceable()");
            return this;
        }

        @Override
        public Frame replaceable(final TypedKey<BlockType> block) {
            replaceable.add(block, "Frame.replaceable()");
            return this;
        }

        @Override
        public Frame width(final int min, final int max) {
            Preconditions.checkArgument(min >= 1 && max >= min, "A frame is at least 1 wide, up to at least its narrowest, got [%s, %s]", min, max);
            this.minWidth = min;
            this.maxWidth = max;
            return this;
        }

        @Override
        public Frame height(final int min, final int max) {
            Preconditions.checkArgument(min >= 1 && max >= min, "A frame is at least 1 high, up to at least its lowest, got [%s, %s]", min, max);
            this.minHeight = min;
            this.maxHeight = max;
            return this;
        }

        @Override
        public Frame portal(final BlockData block) {
            Preconditions.checkArgument(block != null, "The block passed to Frame.portal() must not be null");
            this.fill = FrameShape.Fill.of(block, block);
            return this;
        }

        @Override
        public Frame portal(final BlockData alongX, final BlockData alongZ) {
            Preconditions.checkArgument(alongX != null, "The block along X passed to Frame.portal() must not be null");
            Preconditions.checkArgument(alongZ != null, "The block along Z passed to Frame.portal() must not be null");
            this.fill = FrameShape.Fill.of(alongX, alongZ);
            return this;
        }

        @Override
        public Frame closesWithFrame(final boolean closes) {
            this.closesWithFrame = closes;
            return this;
        }

        FrameShape build(final Predicate<BlockState> portalBlocks) {
            Preconditions.checkState(!blocks.isEmpty(), "A frame has no frame block");
            Preconditions.checkState(!replaceable.isEmpty(), "A frame holds no replaceable block");
            Preconditions.checkState(minWidth > 0 && minHeight > 0, "A frame has no size");
            Preconditions.checkState(fill != null, "A frame puts no portal block inside");
            return new FrameShape(blocks.matcher(), replaceable.matcher(), portalBlocks, minWidth, maxWidth, minHeight, maxHeight,
                    fill, closesWithFrame);
        }
    }

    private static final class PatternBuilder implements PortalType.Builder.Pattern {

        private final List<String> rows = new ArrayList<>();
        private final Map<Character, PatternShape.Cell> key = new HashMap<>();
        private boolean upright;
        private boolean rotates;
        private @Nullable BlockData portal;
        private boolean closesWithFrame;

        @Override
        public Pattern rows(final String... rows) {
            Preconditions.checkArgument(rows != null && rows.length > 0, "A pattern has at least one row");
            this.rows.clear();
            for (final String row : rows) {
                Preconditions.checkArgument(row != null, "A row of a pattern must not be null");
                this.rows.add(row);
            }
            return this;
        }

        @Override
        public Pattern upright(final boolean upright) {
            this.upright = upright;
            return this;
        }

        @Override
        public Pattern rotates(final boolean rotates) {
            this.rotates = rotates;
            return this;
        }

        @Override
        public Pattern frameCell(final char symbol, final TagKey<BlockType> tag, final List<? extends PropertyValue<?>> properties,
                                 final List<? extends PropertyValue<?>> complete) {
            final BlockSet blocks = new BlockSet();
            blocks.add(tag, "Pattern.frameCell()");
            return frameCell(symbol, blocks, properties, complete);
        }

        @Override
        public Pattern frameCell(final char symbol, final TypedKey<BlockType> block, final List<? extends PropertyValue<?>> properties,
                                 final List<? extends PropertyValue<?>> complete) {
            final BlockSet blocks = new BlockSet();
            blocks.add(block, "Pattern.frameCell()");
            return frameCell(symbol, blocks, properties, complete);
        }

        private Pattern frameCell(final char symbol, final BlockSet blocks, final List<? extends PropertyValue<?>> properties,
                                  final List<? extends PropertyValue<?>> complete) {
            Preconditions.checkArgument(symbol != ' ', "A space stands for any block");
            key.put(symbol, new PatternShape.Cell(blocks.matcher(), properties(properties, "properties of a frame cell"),
                    properties(complete, "complete properties of a frame cell")));
            return this;
        }

        @Override
        public Pattern portalCell(final char symbol) {
            Preconditions.checkArgument(symbol != ' ', "A space stands for any block");
            key.put(symbol, new PatternShape.Cell(null, Map.of(), Map.of()));
            return this;
        }

        @Override
        public Pattern portal(final BlockData block) {
            Preconditions.checkArgument(block != null, "The block passed to Pattern.portal() must not be null");
            this.portal = block;
            return this;
        }

        @Override
        public Pattern closesWithFrame(final boolean closes) {
            this.closesWithFrame = closes;
            return this;
        }

        PatternShape build(final Predicate<BlockState> portalBlocks) {
            Preconditions.checkState(!rows.isEmpty(), "A pattern has no row");
            Preconditions.checkState(portal != null, "A pattern puts no portal block in its portal cells");
            boolean hasPortal = false;
            boolean hasFrame = false;
            for (final String row : rows) {
                for (int i = 0; i < row.length(); i++) {
                    final char character = row.charAt(i);
                    if (character == ' ') {
                        continue;
                    }
                    final PatternShape.Cell cell = key.get(character);
                    Preconditions.checkState(cell != null, "The character '%s' of the pattern stands for nothing", character);
                    hasPortal |= cell.isPortal();
                    hasFrame |= !cell.isPortal();
                }
            }
            Preconditions.checkState(hasPortal && hasFrame, "A pattern holds at least one cell of the portal and one of the frame");
            return new PatternShape(rows, key, upright, rotates, portal, portalBlocks, closesWithFrame);
        }
    }

    private final class IgnitionBuilder implements PortalType.Builder.Ignition {

        private final Set<Key> worlds = new HashSet<>();
        private final BlockSet blocks = new BlockSet();
        private final List<IgniterBuilder> igniters = new ArrayList<>();

        private record IgniterBuilder(Predicate<TypedKey<Item>> items, @Nullable TypedKey<SoundEventDefinition> sound,
                                      float minPitch,
                                      float maxPitch, boolean predicted) {
        }

        @Override
        public Ignition worlds(final Key... worlds) {
            Preconditions.checkArgument(worlds != null, "The worlds passed to Ignition.worlds() must not be null");
            this.worlds.clear();
            for (final Key world : worlds) {
                Preconditions.checkArgument(world != null, "A world passed to Ignition.worlds() must not be null");
                this.worlds.add(world);
            }
            return this;
        }

        @Override
        public Ignition blocks(final TagKey<BlockType> tag) {
            blocks.add(tag, "Ignition.blocks()");
            return this;
        }

        @Override
        public Ignition blocks(final TypedKey<BlockType> block) {
            blocks.add(block, "Ignition.blocks()");
            return this;
        }

        @Override
        public Ignition item(final TagKey<Item> tag, final @Nullable TypedKey<SoundEventDefinition> sound, final float minPitch,
                             final float maxPitch, final boolean predicted) {
            final ItemSet items = new ItemSet();
            items.add(tag, "Ignition.item()");
            return item(items, sound, minPitch, maxPitch, predicted);
        }

        @Override
        public Ignition item(final TypedKey<Item> item, final @Nullable TypedKey<SoundEventDefinition> sound, final float minPitch,
                             final float maxPitch, final boolean predicted) {
            final ItemSet items = new ItemSet();
            items.add(item, "Ignition.item()");
            return item(items, sound, minPitch, maxPitch, predicted);
        }

        private Ignition item(final ItemSet items, final @Nullable TypedKey<SoundEventDefinition> sound, final float minPitch,
                              final float maxPitch, final boolean predicted) {
            Preconditions.checkArgument(minPitch <= maxPitch, "The lowest pitch must not be above the highest, got [%s, %s]", minPitch, maxPitch);
            igniters.add(new IgniterBuilder(items.matcher(), sound, minPitch, maxPitch, predicted));
            return this;
        }

        fr.euphyllia.fidorial.server.world.portal.Ignition build() {
            Preconditions.checkState(!igniters.isEmpty() || !blocks.isEmpty(), "An ignition opens frames with items, blocks, or both");
            final List<fr.euphyllia.fidorial.server.world.portal.Ignition.Igniter> built = new ArrayList<>(igniters.size());
            for (final IgniterBuilder igniter : igniters) {
                built.add(new fr.euphyllia.fidorial.server.world.portal.Ignition.Igniter(igniter.items(), igniter.sound(),
                        igniter.minPitch(), igniter.maxPitch(), igniter.predicted()));
            }
            return new fr.euphyllia.fidorial.server.world.portal.Ignition(worlds, blocks.isEmpty() ? null : blocks.matcher(), built);
        }
    }

    private final class FillingBuilder implements PortalType.Builder.Filling {

        private final ItemSet items = new ItemSet();
        private final BlockSet blocks = new BlockSet();
        private final Map<String, String> properties = new LinkedHashMap<>();
        private @Nullable LevelEffect effect;

        @Override
        public Filling items(final TagKey<Item> tag) {
            items.add(tag, "Filling.items()");
            return this;
        }

        @Override
        public Filling items(final TypedKey<Item> item) {
            items.add(item, "Filling.items()");
            return this;
        }

        @Override
        public Filling blocks(final TagKey<BlockType> tag) {
            blocks.add(tag, "Filling.blocks()");
            return this;
        }

        @Override
        public Filling blocks(final TypedKey<BlockType> block) {
            blocks.add(block, "Filling.blocks()");
            return this;
        }

        @Override
        public Filling property(final PropertyValue<?> value) {
            Preconditions.checkArgument(value != null, "The property value passed to Filling.property() must not be null");
            final String previous = properties.putIfAbsent(value.property().name(), value.valueName());
            Preconditions.checkArgument(previous == null || previous.equals(value.valueName()),
                    "The property values passed to Filling.property() give two values to '%s'", value.property().name());
            return this;
        }

        @Override
        public Filling effect(final int levelEvent, final int data) {
            this.effect = new LevelEffect(levelEvent, data, null);
            return this;
        }

        fr.euphyllia.fidorial.server.world.portal.Filling build() {
            Preconditions.checkState(!items.isEmpty(), "A filling has no item");
            Preconditions.checkState(!blocks.isEmpty(), "A filling completes no block");
            Preconditions.checkState(!properties.isEmpty(), "A filling gives no property");
            return new fr.euphyllia.fidorial.server.world.portal.Filling(items.matcher(), blocks.matcher(), properties, effect);
        }
    }


    private static final class LinkBuilder implements PortalType.Builder.Link {

        private final Set<Key> from = new HashSet<>();
        private @Nullable Key to;
        private boolean respawn;
        private @Nullable Predicate<World> allowed;
        private boolean credits;
        private @Nullable ExitBuilder exit;

        @Override
        public Link from(final Key... worlds) {
            Preconditions.checkArgument(worlds != null, "The worlds passed to Link.from() must not be null");
            from.clear();
            for (final Key world : worlds) {
                Preconditions.checkArgument(world != null, "A world passed to Link.from() must not be null");
                from.add(world);
            }
            return this;
        }

        @Override
        public Link to(final Key world) {
            Preconditions.checkArgument(world != null, "The world passed to Link.to() must not be null");
            this.to = world;
            this.respawn = false;
            return this;
        }

        @Override
        public Link toRespawn() {
            this.to = null;
            this.respawn = true;
            return this;
        }

        @Override
        public Link allowedWhen(final Predicate<World> allowed) {
            Preconditions.checkArgument(allowed != null, "The predicate passed to Link.allowedWhen() must not be null");
            this.allowed = allowed;
            return this;
        }

        @Override
        public Link rollsCredits(final boolean credits) {
            this.credits = credits;
            return this;
        }

        @Override
        public Link exit(final Consumer<Exit> exit) {
            Preconditions.checkArgument(exit != null, "The exit passed to Link.exit() must not be null");
            this.exit = ExitBuilder.of(exit);
            return this;
        }

        PortalLink build(final PortalShape shape) {
            Preconditions.checkState(to != null || respawn, "A link leads to a world, or where the traveller respawns");
            return new PortalLink(from, to, respawn, allowed, credits, exit == null ? null : exit.build(shape));
        }
    }

    /**
     * The exit picked, built once the shape of the type is known.
     */
    private static final class ExitBuilder implements PortalType.Builder.Exit {

        private @Nullable LinkedPortalBuilder linked;
        private @Nullable FixedPointBuilder fixed;
        private boolean spawn;

        static ExitBuilder of(final Consumer<Exit> exit) {
            final ExitBuilder built = new ExitBuilder();
            exit.accept(built);
            Preconditions.checkArgument(built.linked != null || built.fixed != null || built.spawn, "No exit was picked");
            return built;
        }

        @Override
        public void linkedPortal(final Consumer<LinkedPortal> portal) {
            Preconditions.checkArgument(portal != null, "The portal passed to Exit.linkedPortal() must not be null");
            final LinkedPortalBuilder built = new LinkedPortalBuilder();
            portal.accept(built);
            pick(built, null, false);
        }

        @Override
        public void fixedPoint(final Consumer<FixedPoint> point) {
            Preconditions.checkArgument(point != null, "The point passed to Exit.fixedPoint() must not be null");
            final FixedPointBuilder built = new FixedPointBuilder();
            point.accept(built);
            pick(null, built, false);
        }

        @Override
        public void spawn() {
            pick(null, null, true);
        }

        private void pick(final @Nullable LinkedPortalBuilder linked, final @Nullable FixedPointBuilder fixed, final boolean spawn) {
            this.linked = linked;
            this.fixed = fixed;
            this.spawn = spawn;
        }

        ExitRule build(final PortalShape shape) {
            if (linked != null) {
                return linked.build(shape);
            }
            if (fixed != null) {
                return fixed.build();
            }
            // the ground of a column, leaves left out: where an entity stands
            return new SpawnExit(Heightmap.MOTION_BLOCKING_NO_LEAVES);
        }
    }

    private static final class LinkedPortalBuilder implements PortalType.Builder.LinkedPortal {

        private final BlockSet replaceable = new BlockSet();
        private @Nullable Key poi;
        private int searchRadius = -1;
        private @Nullable BlockData frame;
        private @Nullable BlockData floor;
        private @Nullable BlockData room;
        private int width;
        private int height;
        private int radius;
        private int lowestFloor = Integer.MIN_VALUE;
        private int headroom;

        @Override
        public LinkedPortal poi(final Key poi) {
            Preconditions.checkArgument(poi != null, "The name passed to LinkedPortal.poi() must not be null");
            this.poi = poi;
            return this;
        }

        @Override
        public LinkedPortal searchRadius(final int blocks) {
            Preconditions.checkArgument(blocks >= 0, "The search radius must not be negative, got %s", blocks);
            this.searchRadius = blocks;
            return this;
        }

        @Override
        public LinkedPortal create(final BlockData frame, final BlockData floor, final BlockData room, final int width,
                                   final int height, final int radius) {
            Preconditions.checkArgument(frame != null && floor != null && room != null, "The blocks passed to LinkedPortal.create() must not be null");
            Preconditions.checkArgument(width >= 1 && height >= 1, "A portal built is at least 1 by 1, got %s by %s", width, height);
            Preconditions.checkArgument(radius >= 0, "The radius must not be negative, got %s", radius);
            this.frame = frame;
            this.floor = floor;
            this.room = room;
            this.width = width;
            this.height = height;
            this.radius = radius;
            return this;
        }

        @Override
        public LinkedPortal replaceable(final TagKey<BlockType> tag) {
            replaceable.add(tag, "LinkedPortal.replaceable()");
            return this;
        }

        @Override
        public LinkedPortal replaceable(final TypedKey<BlockType> block) {
            replaceable.add(block, "LinkedPortal.replaceable()");
            return this;
        }

        @Override
        public LinkedPortal floorBounds(final int lowest, final int headroom) {
            Preconditions.checkArgument(headroom >= 0, "The headroom must not be negative, got %s", headroom);
            this.lowestFloor = lowest;
            this.headroom = headroom;
            return this;
        }

        LinkedPortalExit build(final PortalShape shape) {
            Preconditions.checkState(shape instanceof FrameShape, "An exit out of a linked portal needs frames that are rectangles");
            Preconditions.checkState(poi != null, "A linked portal is recorded under no name");
            Preconditions.checkState(searchRadius >= 0, "A linked portal has no search radius");
            if (frame == null) {
                return new LinkedPortalExit(poi.asString(), searchRadius, null);
            }
            final FrameShape rectangle = (FrameShape) shape;
            Preconditions.checkState(width >= rectangle.minWidth() && width <= rectangle.maxWidth()
                            && height >= rectangle.minHeight() && height <= rectangle.maxHeight(),
                    "The portal built, %s by %s, is of a size the frames do not allow", width, height);
            Preconditions.checkState(!replaceable.isEmpty(), "A portal built takes the place of no block");
            Preconditions.checkState(floor != null && room != null, "A portal built has no floor");
            return new LinkedPortalExit(poi.asString(), searchRadius, new LinkedPortalExit.Create(frame, floor, room, replaceable.matcher(),
                    width, height, radius, lowestFloor, headroom));
        }
    }

    private static final class FixedPointBuilder implements PortalType.Builder.FixedPoint {

        private double @Nullable [] point;
        private double @Nullable [] playerPoint;
        private float yaw;
        private @Nullable Platform platform;

        @Override
        public FixedPoint at(final double x, final double y, final double z) {
            this.point = new double[]{x, y, z};
            return this;
        }

        @Override
        public FixedPoint playersAt(final double x, final double y, final double z) {
            this.playerPoint = new double[]{x, y, z};
            return this;
        }

        @Override
        public FixedPoint yaw(final float yaw) {
            this.yaw = yaw;
            return this;
        }

        @Override
        public FixedPoint platform(final BlockData floor, final BlockData room, final BlockPosition center, final int radius,
                                   final int height) {
            Preconditions.checkArgument(floor != null && room != null && center != null, "The platform must not miss a part");
            Preconditions.checkArgument(radius >= 0 && height >= 0, "A platform spreads and rises by at least 0, got %s and %s", radius, height);
            this.platform = new Platform(floor, room, center, radius, height);
            return this;
        }

        FixedPointExit build() {
            Preconditions.checkState(point != null, "A fixed point has no point");
            final double[] players = playerPoint != null ? playerPoint : point;
            return new FixedPointExit(point[0], point[1], point[2], players[0], players[1], players[2], yaw, platform);
        }
    }
}
