package fr.euphyllia.fidorial.server.entity.ai.goal;

import fr.euphyllia.fidorial.server.FidorialServer;
import fr.euphyllia.fidorial.server.entity.ai.BlockView;
import fr.euphyllia.fidorial.server.entity.mob.AbstractPathfinderMob;
import fr.euphyllia.fidorial.server.events.mob.MobBlockChanges;
import fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.play.ClientboundBlockDestructionPacket;
import fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.play.ClientboundLevelEventPacket;
import fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.play.ClientboundSoundPacket;
import fr.euphyllia.fidorial.server.network.protocol.packet.util.PositionData;
import fr.euphyllia.fidorial.server.world.ServerWorld;
import fr.euphyllia.fidorial.server.world.chunk.BlockState;
import fr.fidorial.entity.ai.Goal;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.math.Location;
import fr.fidorial.math.Position;
import fr.fidorial.registry.Reference;
import fr.fidorial.registry.keys.BlockTypeKeys;
import fr.fidorial.registry.keys.BlockTypeTagKeys;
import fr.fidorial.registry.keys.GameRuleKeys;
import fr.fidorial.registry.keys.SoundEventKeys;
import fr.fidorial.sound.SoundEventDefinition;
import fr.fidorial.world.block.BlockData;
import fr.fidorial.world.block.BlockProperties;
import fr.fidorial.world.block.data.Bisected;
import net.kyori.adventure.sound.Sound;
import org.jspecify.annotations.Nullable;

import java.util.concurrent.ThreadLocalRandom;
import java.util.function.BooleanSupplier;

public final class BreakDoorGoal implements Goal {

    private static final int BREAK_TICKS = 240;

    /**
     * The mob hits the door one tick out of this many on average, as in Vanilla.
     */
    private static final int SHAKE_INTERVAL = 20;

    private static final int SEARCH_RADIUS = 2;

    private static final int HARD_DIFFICULTY = 3;

    private static final int NO_DESTROY_STAGE = -1;

    private static final int DESTROY_STAGES = 10;

    private final AbstractPathfinderMob mob;
    private final int priority;
    private final BooleanSupplier allowed;

    private @Nullable BlockPosition door;
    private int progress;
    private int sentStage = NO_DESTROY_STAGE;

    /**
     * @param mob      the mob breaking doors
     * @param priority the priority of the goal
     * @param allowed  whether the settings of the world of the mob let it break doors, on top of the
     *                 {@code mob_griefing} game rule
     */
    public BreakDoorGoal(final AbstractPathfinderMob mob, final int priority, final BooleanSupplier allowed) {
        this.mob = mob;
        this.priority = priority;
        this.allowed = allowed;
    }

    private boolean mayBreakDoors(final ServerWorld world) {
        return world.gameRuleValues().getBoolean(GameRuleKeys.MOB_GRIEFING) && allowed.getAsBoolean();
    }

    public static boolean isBreakableDoor(final BlockState state) {
        return state.isTagged(BlockTypeTagKeys.MOB_INTERACTABLE_DOORS);
    }

    private static boolean isHardDifficulty() {
        return FidorialServer.getInstance().worlds().manager().levelData().difficulty == HARD_DIFFICULTY;
    }

    private static boolean isClosed(final BlockState state) {
        return !state.getOrDefault(BlockProperties.OPEN, false);
    }

    private static boolean isUpperHalf(final BlockState state) {
        return state.getOrDefault(BlockProperties.DOUBLE_BLOCK_HALF, Bisected.Half.LOWER) == Bisected.Half.UPPER;
    }

    @Override
    public int priority() {
        return priority;
    }

    @Override
    public boolean canStart() {
        if (mob.target() == null || !isHardDifficulty()) {
            return false;
        }
        if (!(mob.world() instanceof final ServerWorld world) || !mayBreakDoors(world)) {
            return false;
        }
        final BlockPosition found = findDoor();
        if (found == null) {
            return false;
        }
        this.door = found;
        return true;
    }

    @Override
    public boolean shouldContinue() {
        final BlockPosition pos = this.door;
        if (mob.target() == null || pos == null || !(mob.world() instanceof final ServerWorld world)) {
            return false;
        }
        if (!mayBreakDoors(world) || !isHardDifficulty()) {
            return false;
        }
        final BlockState state = BlockView.blockAt(world, pos.blockX(), pos.blockY(), pos.blockZ());
        return state != null && isBreakableDoor(state) && isClosed(state) && progress < BREAK_TICKS;
    }

    @Override
    public void start() {
        progress = 0;
        sentStage = NO_DESTROY_STAGE;
    }

    @Override
    public void stop() {
        clearDestroyStage();
        door = null;
        progress = 0;
        mob.navigation().stop();
    }

    @Override
    public void tick() {
        final BlockPosition target = this.door;
        if (target == null) {
            return;
        }

        mob.navigation().stop();
        mob.setMoveSpeed(0.0);
        mob.lookAt(target.x() + 0.5, target.y() + 0.5, target.z() + 0.5);

        progress++;

        if (ThreadLocalRandom.current().nextInt(SHAKE_INTERVAL) == 0) {
            playSound(SoundEventKeys.ENTITY_ZOMBIE_ATTACK_WOODEN_DOOR, 2.0f);
            mob.swingMainHand();
        }

        final int stage = Math.min(DESTROY_STAGES - 1, progress * DESTROY_STAGES / BREAK_TICKS);
        if (stage != sentStage) {
            sendDestroyStage(target, stage);
        }

        if (progress >= BREAK_TICKS) {
            breakDoor(target);
        }
    }

    private void breakDoor(final BlockPosition pos) {
        if (!(mob.world() instanceof final ServerWorld world)) {
            return;
        }
        final FidorialServer server = FidorialServer.getInstance();
        final BlockState state = BlockView.blockAt(world, pos.blockX(), pos.blockY(), pos.blockZ());
        if (state == null) {
            return;
        }

        clearDestroyStage();
        if (!MobBlockChanges.allowed(mob, pos, state, BlockState.defaultOf(BlockTypeKeys.AIR))) {
            // the door holds: the mob starts over
            progress = 0;
            return;
        }
        final BlockData data = state.data();

        final BlockPosition other = isUpperHalf(state) ? pos.offset(0, -1, 0) : pos.offset(0, 1, 0);
        server.worlds().blockEdits().set(world, pos, BlockState.defaultOf(BlockTypeKeys.AIR), true);
        server.worlds().blockEdits().set(world, other, BlockState.defaultOf(BlockTypeKeys.AIR), true);

        server.players().broadcastNear(world, pos.x() + 0.5, pos.y() + 0.5, pos.z() + 0.5,
                new ClientboundLevelEventPacket(ClientboundLevelEventPacket.BLOCK_BREAK, pos,
                        data == null ? 0 : data.networkId(), false), null);
        playSound(SoundEventKeys.ENTITY_ZOMBIE_BREAK_WOODEN_DOOR, 2.0f);

        door = null;
        progress = 0;
    }

    private @Nullable BlockPosition  findDoor() {
        if (!(mob.world() instanceof final ServerWorld world)) {
            return null;
        }
        final Location loc = mob.location();
        final int baseX = (int) Math.floor(loc.x());
        final int baseY = (int) Math.floor(loc.y());
        final int baseZ = (int) Math.floor(loc.z());

        BlockPosition best = null;
        double bestDistSq = Double.MAX_VALUE;

        for (int dx = -SEARCH_RADIUS; dx <= SEARCH_RADIUS; dx++) {
            for (int dz = -SEARCH_RADIUS; dz <= SEARCH_RADIUS; dz++) {
                for (int dy = 0; dy <= 2; dy++) {
                    final int x = baseX + dx;
                    final int y = baseY + dy;
                    final int z = baseZ + dz;
                    final BlockState state = BlockView.blockAt(world, x, y, z);
                    if (state == null || !isBreakableDoor(state)
                            || !isClosed(state) || !isUpperHalf(state)) {
                        continue;
                    }
                    final double distSq = dx * dx + dy * dy + dz * dz;
                    if (distSq < bestDistSq) {
                        bestDistSq = distSq;
                        best = Position.block(x, y, z);
                    }
                }
            }
        }
        return best;
    }

    private void sendDestroyStage(final BlockPosition pos, final int stage) {
        sentStage = stage;
        mob.sendToTrackers(new ClientboundBlockDestructionPacket(mob.entityId(), pos, stage));
    }

    private void clearDestroyStage() {
        final BlockPosition pos = this.door;
        final boolean needsClear = sentStage != NO_DESTROY_STAGE;
        sentStage = NO_DESTROY_STAGE;
        if (pos != null && needsClear) {
            mob.sendToTrackers(new ClientboundBlockDestructionPacket(mob.entityId(), pos, NO_DESTROY_STAGE));
        }
    }

    private void playSound(final Reference<SoundEventDefinition> sound, final float volume) {
        final BlockPosition pos = this.door;
        if (pos == null) {
            return;
        }
        final ThreadLocalRandom random = ThreadLocalRandom.current();
        final float first = random.nextFloat();
        final float second = random.nextFloat();
        final float pitch = (first - second) * 0.2f + 1.0f;
        mob.sendToTrackers(new ClientboundSoundPacket(
                sound, Sound.Source.HOSTILE,
                new PositionData.Vec3D(pos.x() + 0.5, pos.y() + 0.5, pos.z() + 0.5), volume, pitch));
    }
}
