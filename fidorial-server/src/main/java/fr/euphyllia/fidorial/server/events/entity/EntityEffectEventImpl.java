package fr.euphyllia.fidorial.server.events.entity;

import com.google.common.base.Preconditions;
import fr.fidorial.entity.LivingEntity;
import fr.fidorial.entity.effect.MobEffectInstance;
import fr.fidorial.event.entity.EntityEffectEvent;
import org.jspecify.annotations.Nullable;

public final class EntityEffectEventImpl implements EntityEffectEvent {

    private final LivingEntity entity;

    private final Action action;

    private final @Nullable MobEffectInstance previous;

    private @Nullable MobEffectInstance effect;

    private boolean cancelled;

    public EntityEffectEventImpl(final LivingEntity entity, final Action action,
                                 final @Nullable MobEffectInstance previous, final @Nullable MobEffectInstance effect) {
        this.entity = entity;
        this.action = action;
        this.previous = previous;
        this.effect = effect;
    }

    @Override
    public LivingEntity entity() {
        return entity;
    }

    @Override
    public Action action() {
        return action;
    }

    @Override
    public @Nullable MobEffectInstance previous() {
        return previous;
    }

    @Override
    public @Nullable MobEffectInstance effect() {
        return effect;
    }

    @Override
    public void setEffect(final MobEffectInstance effect) {
        Preconditions.checkState(this.effect != null, "The effect is being removed (%s)", action);
        if (!this.effect.type().equals(effect.type())) {
            throw new IllegalArgumentException("Cannot replace " + this.effect.type() + " by " + effect.type());
        }
        this.effect = effect;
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
