package fr.euphyllia.fidorial.server.events.entity;

import com.google.common.base.Preconditions;
import fr.fidorial.entity.Entity;
import fr.fidorial.event.entity.EntityExplodeEvent;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.math.Location;

import java.util.ArrayList;
import java.util.List;

public final class EntityExplodeEventImpl implements EntityExplodeEvent {

    private final Entity entity;
    private final Location center;
    private final float power;
    private final List<BlockPosition> blocks;

    /**
     * @param blocks the blocks the explosion reaches, copied into a list listeners may change
     */
    public EntityExplodeEventImpl(final Entity entity, final Location center, final float power,
                                  final List<BlockPosition> blocks) {
        Preconditions.checkArgument(entity != null, "The entity causing the explosion must not be null");
        Preconditions.checkArgument(center != null, "The centre of the explosion must not be null");
        Preconditions.checkArgument(blocks != null, "The blocks about to break must not be null");
        this.entity = entity;
        this.center = center;
        this.power = power;
        this.blocks = new ArrayList<>(blocks);
    }

    @Override
    public Entity entity() {
        return entity;
    }

    @Override
    public Location center() {
        return center;
    }

    @Override
    public float power() {
        return power;
    }

    @Override
    public List<BlockPosition> blocks() {
        return blocks;
    }
}
