package fr.euphyllia.fidorial.server.events.mob;

import com.google.common.base.Preconditions;
import fr.fidorial.entity.mob.Mob;
import fr.fidorial.event.mob.MobSpawnEvent;

public final class MobSpawnEventImpl implements MobSpawnEvent {

    private final Mob mob;
    private final Reason reason;
    private boolean cancelled;

    public MobSpawnEventImpl(final Mob mob, final Reason reason) {
        Preconditions.checkArgument(mob != null, "The mob must not be null");
        Preconditions.checkArgument(reason != null, "The reason a mob spawns must not be null");
        this.mob = mob;
        this.reason = reason;
    }

    @Override
    public Mob mob() {
        return mob;
    }

    @Override
    public Reason reason() {
        return reason;
    }

    @Override
    public boolean isCancelled() {
        return cancelled;
    }

    @Override
    public void setCancelled(final boolean cancelled) {
        this.cancelled = cancelled;
    }
}
