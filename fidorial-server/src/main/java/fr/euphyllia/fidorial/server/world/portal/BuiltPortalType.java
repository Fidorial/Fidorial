package fr.euphyllia.fidorial.server.world.portal;

import fr.euphyllia.fidorial.server.FidorialServer;
import fr.euphyllia.fidorial.server.combat.ItemWear;
import fr.euphyllia.fidorial.server.entity.AbstractEntity;
import fr.euphyllia.fidorial.server.entity.player.ServerPlayer;
import fr.euphyllia.fidorial.server.inventory.PlayerInventories;
import fr.euphyllia.fidorial.server.world.ServerWorld;
import fr.euphyllia.fidorial.server.world.ServerWorldManager;
import fr.euphyllia.fidorial.server.world.chunk.BlockState;
import fr.fidorial.entity.Entity;
import fr.fidorial.entity.GameMode;
import fr.fidorial.entity.RespawnPoint;
import fr.fidorial.entity.player.Player;
import fr.fidorial.item.ItemDefaults;
import fr.fidorial.item.ItemStack;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.math.Location;
import fr.fidorial.math.Position;
import fr.fidorial.registry.keys.GameEventKeys;
import fr.fidorial.world.BlockFace;
import fr.fidorial.world.World;
import fr.fidorial.world.block.BlockData;
import fr.fidorial.world.portal.PortalExit;
import fr.fidorial.world.portal.PortalFrame;
import fr.fidorial.world.portal.PortalRegistry;
import fr.fidorial.world.portal.PortalType;
import net.kyori.adventure.key.Key;
import org.jspecify.annotations.Nullable;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.Predicate;
import java.util.function.ToIntFunction;

/**
 * A type put together with the {@linkplain PortalRegistry#builder builder}: see
 * {@link PortalTypeBuilder}.
 *
 * @param key          the key of the type
 * @param portalBlocks the blocks an entity stands in to travel
 * @param inside       the part of a portal block an entity must touch, the first matching the block
 *                     applying; the whole block when none does
 * @param closed       the block a portal block leaves behind once its portal closes
 * @param shape        how the frame is built
 * @param ignition     what opens an empty frame, {@code null} for nothing
 * @param filling      what completes the blocks of a frame, {@code null} for nothing
 * @param links        where the portal leads from which world, the first matching applying
 * @param exitRule     where a traveller comes out when its link tells nowhere, {@code null} for nowhere
 * @param waitTimes    how many game ticks an entity stands in the portal before it travels
 * @param cooldowns    how many game ticks an entity waits before a portal takes it again
 * @param openEffect   the effect of a frame opening, {@code null} for none
 * @param arrival      what follows an arrival
 */
record BuiltPortalType(Key key, Predicate<BlockState> portalBlocks, List<InsideBox> inside, BlockData closed,
                       PortalShape shape,
                       @Nullable Ignition ignition, @Nullable Filling filling, List<PortalLink> links,
                       @Nullable ExitRule exitRule, ToIntFunction<Entity> waitTimes, ToIntFunction<Entity> cooldowns,
                       @Nullable LevelEffect openEffect, Arrival arrival) implements PortalType {

    BuiltPortalType {
        inside = List.copyOf(inside);
        links = List.copyOf(links);
    }

    /**
     * What follows an arrival.
     *
     * @param effect the effect played to a player arriving, {@code null} for none
     * @param ticket how many game ticks the region around the arrival keeps ticking
     */
    record Arrival(@Nullable LevelEffect effect, int ticket) {
    }

    /**
     * {@return {@code true} if a block is a portal block of this type}
     */
    boolean isPortal(final BlockState state) {
        return portalBlocks.test(state);
    }

    @Override
    public boolean isPortalBlock(final BlockData block) {
        return portalBlocks.test(BlockState.of(block));
    }

    @Override
    public boolean touches(final BlockData block, final double minX, final double minY, final double minZ, final double maxX,
                           final double maxY, final double maxZ) {
        for (final InsideBox box : inside) {
            if (box.appliesTo(block)) {
                return box.touches(minX, minY, minZ, maxX, maxY, maxZ);
            }
        }
        return minX < 1.0 && maxX > 0.0 && minY < 1.0 && maxY > 0.0 && minZ < 1.0 && maxZ > 0.0;
    }

    @Override
    public Optional<PortalFrame> findFrame(final World world, final BlockPosition position) {
        if (!(world instanceof final ServerWorld serverWorld)) {
            return Optional.empty();
        }
        return Optional.ofNullable(shape.find(this, serverWorld, position));
    }

    @Override
    public BlockData portalBlock(final PortalFrame frame, final BlockPosition position) {
        return shape.portalBlock(frame, position);
    }

    @Override
    public BlockData closedBlock(final BlockData block) {
        return closed;
    }

    @Override
    public void opened(final PortalFrame frame, final @Nullable Entity opener) {
        if (openEffect != null && frame.world() instanceof final ServerWorld world && !frame.interior().isEmpty()) {
            openEffect.play(world, middleOf(frame.interior()));
        }
    }

    /**
     * {@return the block in the middle of the box some blocks fill}
     */
    private static BlockPosition middleOf(final List<BlockPosition> blocks) {
        int minX = Integer.MAX_VALUE;
        int minY = Integer.MAX_VALUE;
        int minZ = Integer.MAX_VALUE;
        int maxX = Integer.MIN_VALUE;
        int maxY = Integer.MIN_VALUE;
        int maxZ = Integer.MIN_VALUE;
        for (final BlockPosition block : blocks) {
            minX = Math.min(minX, block.blockX());
            minY = Math.min(minY, block.blockY());
            minZ = Math.min(minZ, block.blockZ());
            maxX = Math.max(maxX, block.blockX());
            maxY = Math.max(maxY, block.blockY());
            maxZ = Math.max(maxZ, block.blockZ());
        }
        return Position.block(Math.floorDiv(minX + maxX, 2), Math.floorDiv(minY + maxY, 2), Math.floorDiv(minZ + maxZ, 2));
    }


    @Override
    public boolean useItem(final Player player, final int slot, final BlockPosition position, final BlockFace face) {
        if (!(player instanceof final ServerPlayer user) || !(user.world() instanceof final ServerWorld world)) {
            return false;
        }
        final ItemStack held = player.inventory().get(slot);
        if (held.isEmpty()) {
            return false;
        }
        if (filling != null && filling.items().test(held.id()) && fill(world, position, player)) {
            if (player.gameMode() != GameMode.CREATIVE) {
                PlayerInventories.takeOne(player.inventory(), slot);
            }
            return true;
        }
        final Ignition.Igniter igniter = ignition == null ? null : ignition.igniter(held.id());
        return igniter != null && ignite(world, user, slot, held, igniter, position.relative(face));
    }

    /**
     * Completes a block of a frame, then opens the frame once it is complete.
     */
    private boolean fill(final ServerWorld world, final BlockPosition position, final @Nullable Entity entity) {
        final Filling completing = filling;
        final FidorialPortalEngine builtIn = FidorialPortalEngine.builtIn();
        final BlockState state = FidorialPortalEngine.blockAt(world, position);
        if (completing == null || builtIn == null || state == null || !completing.blocks().test(state)
                || completing.isFilled(state.data()) || !builtIn.owns(world, position)
                || !PortalEvents.fillFrame(world, this, position, entity)) {
            return false;
        }
        final BlockState filled = BlockState.of(completing.filled(state.data()));
        builtIn.liftOnto(world, position, state, filled);
        // the block may tell comparators how full it is: the blocks around are told
        if (!builtIn.setBlock(world, position, filled.data(), true)) {
            return false;
        }
        if (completing.effect() != null) {
            completing.effect().play(world, position);
        }
        final PortalFrame frame = shape.find(this, world, position);
        if (frame != null && frame.isComplete() && !frame.isOpen()) {
            FidorialPortalEngine.inEffect().open(frame, entity);
        }
        return true;
    }

    /**
     * Opens the frame around a block with an item, the block being empty and next to a block of the
     * frame; the item wears, or is used up, once it did.
     */
    private boolean ignite(final ServerWorld world, final ServerPlayer player, final int slot, final ItemStack held,
                           final Ignition.Igniter igniter, final BlockPosition at) {
        final Ignition opening = ignition;
        final FidorialPortalEngine builtIn = FidorialPortalEngine.builtIn();
        final BlockState there = FidorialPortalEngine.blockAt(world, at);
        if (opening == null || builtIn == null || !opening.allows(world.key()) || there == null || !there.isAir()
                || !builtIn.owns(world, at) || !touchesFrame(world, at)) {
            return false;
        }
        final PortalFrame frame = shape.findOpenable(this, world, at);
        if (frame == null || !FidorialPortalEngine.inEffect().open(frame, player)) {
            return false;
        }
        if (igniter.sound() != null) {
            final float pitch = igniter.minPitch() + ThreadLocalRandom.current().nextFloat() * (igniter.maxPitch() - igniter.minPitch());
            FidorialPortalEngine.playSound(world, at, igniter.sound(), pitch, igniter.predicted() ? player : null);
        }
        FidorialPortalEngine.gameEvent(world, GameEventKeys.BLOCK_PLACE, at);
        if (ItemDefaults.maxDamage(held.id(), held) > 0) {
            ItemWear.hurt(player, ItemWear.handOf(slot), 1);
        } else if (player.gameMode() != GameMode.CREATIVE) {
            PlayerInventories.takeOne(player.inventory(), slot);
        }
        return true;
    }

    private boolean touchesFrame(final ServerWorld world, final BlockPosition position) {
        for (final BlockFace face : BlockFace.values()) {
            final BlockState state = FidorialPortalEngine.blockAt(world, position.relative(face));
            if (state != null && shape.isFrameBlock(state)) {
                return true;
            }
        }
        return false;
    }

    /**
     * A block of the {@linkplain Ignition#blocks() ignition} appearing inside a frame opens it; any
     * other change next to a portal block of this type closes its portal once its frame no longer
     * stands, as the shape tells.
     */
    @Override
    public void blockChanged(final World world, final BlockPosition position, final BlockData previous, final BlockData current) {
        final FidorialPortalEngine builtIn = FidorialPortalEngine.builtIn();
        if (builtIn == null || !(world instanceof final ServerWorld serverWorld)) {
            return;
        }
        final BlockState now = BlockState.of(current);
        final Ignition opening = ignition;
        if (opening != null && opening.blocks() != null && !previous.key().equals(current.key()) && opening.blocks().test(now)
                && opening.allows(world.key())) {
            final PortalFrame frame = shape.findOpenable(this, serverWorld, position);
            if (frame != null && FidorialPortalEngine.inEffect().open(frame, null)) {
                return;
            }
        }
        if (isPortal(now)) {
            return; // a portal block appearing never closes the portal around it
        }
        if (shape.isFrameBlock(BlockState.of(previous))) {
            for (final BlockPosition portal : shape.portalsHeldBy(this, serverWorld, position)) {
                if (builtIn.owns(serverWorld, portal)) {
                    neighborChanged(serverWorld, portal, null, position);
                } else {
                    builtIn.handOver(serverWorld, portal, () -> neighborChanged(serverWorld, portal, null, position));
                }
            }
        }
        for (final BlockFace face : BlockFace.values()) {
            final BlockPosition neighbor = position.relative(face);
            final BlockState state = FidorialPortalEngine.blockAt(serverWorld, neighbor);
            if (state == null || !isPortal(state)) {
                continue;
            }
            // the neighbour sees this block on its opposite side
            final BlockFace side = face.opposite();
            if (builtIn.owns(serverWorld, neighbor)) {
                neighborChanged(serverWorld, neighbor, side, position);
            } else {
                builtIn.handOver(serverWorld, neighbor, () -> neighborChanged(serverWorld, neighbor, side, position));
            }
        }
    }

    private void neighborChanged(final ServerWorld world, final BlockPosition portal, final @Nullable BlockFace side,
                                 final BlockPosition changed) {
        final BlockState state = FidorialPortalEngine.blockAt(world, portal);
        if (state != null && isPortal(state) && shape.closes(this, world, portal, state, side, changed)) {
            FidorialPortalEngine.inEffect().close(world, portal, changed);
        }
    }

    /**
     * {@return the link applying to a portal standing in a world}, {@code null} for none
     */
    private @Nullable PortalLink linkFrom(final Key world) {
        for (final PortalLink link : links) {
            if (link.appliesFrom(world)) {
                return link;
            }
        }
        return null;
    }

    @Override
    public Optional<World> destination(final Entity entity, final World from) {
        final PortalLink link = linkFrom(from.key());
        if (link == null || !FidorialServer.isInitialized()) {
            return Optional.empty();
        }
        if (link.allowed() != null && !link.allowed().test(from)) {
            return Optional.empty();
        }
        final ServerWorldManager worlds = FidorialServer.getInstance().worlds().manager();
        if (!link.respawn()) {
            return link.to() == null ? Optional.empty() : Optional.ofNullable(worlds.world(link.to()));
        }
        if (entity instanceof final ServerPlayer player) {
            final RespawnPoint point = player.respawnPoint();
            final ServerWorld respawn = point == null ? null : worlds.world(point.world().key());
            if (respawn != null) {
                return Optional.of(respawn);
            }
        }
        return worlds.defaultWorld().map(World.class::cast);
    }

    @Override
    public int transitionTime(final Entity entity) {
        return waitTimes.applyAsInt(entity);
    }

    @Override
    public int cooldown(final Entity entity) {
        return cooldowns.applyAsInt(entity);
    }

    @Override
    public boolean rollsCredits(final Player player, final World from) {
        final PortalLink link = linkFrom(from.key());
        return link != null && link.credits();
    }

    @Override
    public CompletableFuture<Optional<PortalExit>> exit(final Entity entity, final World from, final BlockPosition entry, final World to,
                                                        final boolean create) {
        final PortalLink link = linkFrom(from.key());
        final ExitRule rule = link != null && link.exit() != null ? link.exit() : exitRule;
        final FidorialPortalEngine builtIn = FidorialPortalEngine.builtIn();
        if (rule == null || builtIn == null || !(entity instanceof final AbstractEntity traveller)
                || !(from instanceof final ServerWorld fromWorld) || !(to instanceof final ServerWorld toWorld)) {
            return CompletableFuture.completedFuture(Optional.empty());
        }
        return rule.exit(new ExitRule.Request(this, builtIn, traveller, fromWorld, entry, toWorld, create));
    }

    @Override
    public void arrived(final Entity entity, final Location origin, final Location destination) {
        if (arrival.effect() != null && entity instanceof final ServerPlayer player) {
            arrival.effect().playTo(player);
        }
        final FidorialPortalEngine builtIn = FidorialPortalEngine.builtIn();
        if (arrival.ticket() > 0 && builtIn != null) {
            builtIn.holdTicket(destination.world(), destination.chunk(), arrival.ticket());
        }
    }

    @Override
    public String toString() {
        return "BuiltPortalType[" + key.asString() + "]";
    }
}
