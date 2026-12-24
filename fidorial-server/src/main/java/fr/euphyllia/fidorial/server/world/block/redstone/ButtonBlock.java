package fr.euphyllia.fidorial.server.world.block.redstone;

import fr.euphyllia.fidorial.server.entity.AbstractEntity;
import fr.euphyllia.fidorial.server.entity.projectile.ArrowProjectileEntity;
import fr.euphyllia.fidorial.server.world.block.BlockEffects;
import fr.fidorial.entity.player.Player;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.world.BlockFace;
import fr.fidorial.world.block.BlockData;
import fr.fidorial.world.block.BlockType;
import fr.fidorial.world.block.data.type.Switch;
import fr.fidorial.world.redstone.RedstoneWorld;
import org.jspecify.annotations.Nullable;

/// A button: a player using it turns it on, and it pops back out by itself, a stone one after twenty game
/// ticks, a wooden one after thirty. An arrow or a trident stuck in a wooden button holds it pressed.
///
/// Source: [Redstone components](https://minecraft.wiki/w/Redstone_components).
public final class ButtonBlock extends HangingSwitchBlock implements TouchedBlock {

    private static final int STONE_TICKS = 20;
    private static final int WOOD_TICKS = 30;

    /// How far from the middle of the face it hangs on a button reaches, along the face, and how far it
    /// sticks out of it.
    private static final double HALF_WIDTH = 3.0 / 16.0;
    private static final double HALF_HEIGHT = 2.0 / 16.0;
    private static final double DEPTH = 2.0 / 16.0;

    private final BlockMaterial material;

    ButtonBlock(final TypedKey<BlockType> key, final BlockMaterial material) {
        super(key);
        this.material = material;
    }

    private int pressedTicks() {
        return material.isWooden() ? WOOD_TICKS : STONE_TICKS;
    }

    @Override
    public boolean use(final Player player, final BlockPosition position, final BlockData data) {
        if (!(data instanceof final Switch button)) {
            return false;
        }
        if (!button.isPowered()) {
            press(redstone(player.world()), position, button, player);
        }
        return true;
    }

    /// Pushes the button in.
    ///
    /// @param by the player who did it, whose client already played the click, `null` for an arrow
    private void press(final RedstoneWorld world, final BlockPosition position, final Switch button, final @Nullable Player by) {
        if (turn(world, position, button, true)) {
            world.scheduleTick(position, key(), pressedTicks());
            BlockEffects.sound(world.world(), position, material.buttonClick(true), 0.4f, 1.0f, by);
        }
    }

    /// Pops the button back out, or holds it for as long again while an arrow is stuck in it.
    @Override
    public void tick(final RedstoneWorld world, final BlockPosition position, final BlockData state) {
        if (!(state instanceof final Switch button) || !button.isPowered()) {
            return;
        }
        final boolean held = material.isWooden() && !Contacts.entities(world, position, touchedBox(button), ButtonBlock::holds).isEmpty();
        if (held || !turn(world, position, button, false)) {
            world.scheduleTick(position, key(), pressedTicks());
            return;
        }
        BlockEffects.sound(world.world(), position, material.buttonClick(false), 0.4f, 1.0f);
    }

    private static boolean holds(final AbstractEntity entity) {
        return entity instanceof ArrowProjectileEntity;
    }

    @Override
    public void touched(final RedstoneWorld world, final BlockPosition position, final BlockData state, final AbstractEntity entity) {
        if (material.isWooden() && state instanceof final Switch button && !button.isPowered() && holds(entity)
                && Contacts.touches(entity, position, touchedBox(button))) {
            press(world, position, button, null);
        }
    }

    /// {@return the room the button takes in its block}
    private static Contacts.Zone touchedBox(final Switch button) {
        final BlockFace side = button.getSupportSide();
        final boolean alongX = button.getFacing() == BlockFace.NORTH || button.getFacing() == BlockFace.SOUTH;
        return switch (side) {
            case DOWN -> flat(alongX, 0.0, DEPTH);
            case UP -> flat(alongX, 1.0 - DEPTH, 1.0);
            case NORTH -> new Contacts.Zone(0.5 - HALF_WIDTH, 0.5 - HALF_HEIGHT, 0.0, 0.5 + HALF_WIDTH, 0.5 + HALF_HEIGHT, DEPTH);
            case SOUTH -> new Contacts.Zone(0.5 - HALF_WIDTH, 0.5 - HALF_HEIGHT, 1.0 - DEPTH, 0.5 + HALF_WIDTH, 0.5 + HALF_HEIGHT, 1.0);
            case WEST -> new Contacts.Zone(0.0, 0.5 - HALF_HEIGHT, 0.5 - HALF_WIDTH, DEPTH, 0.5 + HALF_HEIGHT, 0.5 + HALF_WIDTH);
            case EAST -> new Contacts.Zone(1.0 - DEPTH, 0.5 - HALF_HEIGHT, 0.5 - HALF_WIDTH, 1.0, 0.5 + HALF_HEIGHT, 0.5 + HALF_WIDTH);
        };
    }

    private static Contacts.Zone flat(final boolean alongX, final double bottom, final double top) {
        final double halfX = alongX ? HALF_WIDTH : HALF_HEIGHT;
        final double halfZ = alongX ? HALF_HEIGHT : HALF_WIDTH;
        return new Contacts.Zone(0.5 - halfX, bottom, 0.5 - halfZ, 0.5 + halfX, top, 0.5 + halfZ);
    }
}
