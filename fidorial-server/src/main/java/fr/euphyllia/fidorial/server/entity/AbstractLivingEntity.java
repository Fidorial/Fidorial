package fr.euphyllia.fidorial.server.entity;

import fr.euphyllia.fidorial.server.combat.CombatAttributes;
import fr.euphyllia.fidorial.server.combat.CombatEffects;
import fr.euphyllia.fidorial.server.combat.DamageSourceFactoryImpl;
import fr.euphyllia.fidorial.server.entity.effect.FidorialMobEffectRegistry;
import fr.euphyllia.fidorial.server.entity.effect.MobEffectInstanceImpl;
import fr.euphyllia.fidorial.server.network.connection.ClientConnection;
import fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.play.ClientboundSetEntityMetadataPacket;
import fr.euphyllia.fidorial.server.util.threading.ThreadContexts;
import fr.fidorial.combat.CombatService;
import fr.fidorial.combat.DamageSource;
import fr.fidorial.entity.Entity;
import fr.fidorial.entity.EntityType;
import fr.fidorial.entity.LivingEntity;
import fr.fidorial.entity.effect.MobEffectBehaviour;
import fr.fidorial.entity.effect.MobEffectInstance;
import fr.fidorial.event.entity.EntityEffectEvent;
import fr.fidorial.inventory.EquipmentSlot;
import fr.fidorial.item.ItemStack;
import fr.fidorial.math.Location;
import fr.fidorial.registry.RegistryKey;
import fr.fidorial.registry.TagKey;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.registry.data.Attribute;
import fr.fidorial.registry.data.MobEffect;
import fr.fidorial.registry.keys.AttributeKeys;
import fr.fidorial.registry.keys.EntityTypeTagKeys;
import fr.fidorial.registry.keys.MobEffectKeys;
import org.jspecify.annotations.Nullable;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

public abstract class AbstractLivingEntity extends AbstractEntity implements LivingEntity {

    private static final Map<TypedKey<MobEffect>, TagKey<EntityType>> EFFECT_IMMUNITY_TAGS = Map.of(
            MobEffectKeys.INFESTED, EntityTypeTagKeys.IMMUNE_TO_INFESTED,
            MobEffectKeys.FREEZING, EntityTypeTagKeys.IMMUNE_TO_FREEZING,
            MobEffectKeys.OOZING, EntityTypeTagKeys.IMMUNE_TO_OOZING,
            MobEffectKeys.REGENERATION, EntityTypeTagKeys.IMMUNE_TO_REGENERATION,
            MobEffectKeys.POISON, EntityTypeTagKeys.IMMUNE_TO_POISON,
            MobEffectKeys.WITHER, EntityTypeTagKeys.IMMUNE_TO_WITHER,
            MobEffectKeys.WEAKNESS, EntityTypeTagKeys.IMMUNE_TO_WEAKNESS);

    public static final int DEATH_TICKS = 20;
    public static final int INVULNERABILITY_TICKS = 20;
    public static final int INVULNERABILITY_OVERRIDE_THRESHOLD = 10;

    private static final int BURN_INTERVAL_TICKS = 20;
    private static final float BURN_DAMAGE = 1.0f;
    private static final int MD_SHARED_FLAGS = 0;
    private static final byte FLAG_ON_FIRE = 0x01;

    private volatile float maxHealth;
    private volatile float health;
    private volatile float absorption;
    private volatile float lastDamage;
    private volatile int fireTicks;
    private volatile float headYaw;
    private volatile boolean sentBurning;
    private final AtomicInteger invulnerableTicks = new AtomicInteger();
    private final AtomicInteger deathTicks = new AtomicInteger(-1);
    private long livingTicks;
    private final Map<TypedKey<MobEffect>, MobEffectInstanceImpl> effects = new ConcurrentHashMap<>();

    protected AbstractLivingEntity(
            final int entityId,
            final UUID uuid,
            final EntityType type,
            final Location location,
            final float maxHealth) {
        super(entityId, uuid, type, location);
        this.maxHealth = maxHealth;
        this.health = maxHealth;
    }

    @Override
    public final float health() {
        return health;
    }

    @Override
    public void setHealth(final float health) {
        ThreadContexts.checkEntityChange(this, "setting the health of an entity");
        this.health = Math.clamp(health, 0f, maxHealth);
    }

    @Override
    public final float maxHealth() {
        return maxHealth;
    }

    public void setMaxHealth(final float maxHealth) {
        this.maxHealth = Math.max(1f, maxHealth);
        setHealth(health);
    }

    @Override
    public final float absorptionAmount() {
        return absorption;
    }

    @Override
    public void setAbsorptionAmount(final float absorption) {
        ThreadContexts.checkEntityChange(this, "setting the absorption of an entity");
        this.absorption = Math.max(0f, absorption);
    }

    @Override
    public final float headYaw() {
        return headYaw;
    }

    @Override
    public final void setHeadYaw(final float headYaw) {
        ThreadContexts.checkEntityChange(this, "turning the head of an entity");
        this.headYaw = headYaw;
    }

    @Override
    public final int fireTicks() {
        return fireTicks;
    }

    @Override
    public void setFireTicks(final int ticks) {
        ThreadContexts.checkEntityChange(this, "setting the burning time of an entity");
        this.fireTicks = Math.max(0, ticks);
    }

    /**
     * Sets the entity on fire for at least {@code ticks}, as vanilla's {@code igniteForTicks}: a longer
     * fire already burning is kept.
     *
     * @param ticks the burning ticks
     */
    public void igniteForTicks(final int ticks) {
        if (ticks > fireTicks && !isFireImmune()) {
            setFireTicks(ticks);
        }
    }

    /**
     * {@return {@code true} if fire does not burn this entity; the fire-immune mobs override it}
     */
    public boolean isFireImmune() {
        return false;
    }

    /**
     * {@return {@code true} if the entity calls {@link #tickBurning()} itself, {@code false} to let
     * {@link #tickLiving(long)} call it}
     */
    protected boolean ticksOwnFire() {
        return false;
    }

    /**
     * Counts down the {@linkplain #fireTicks() fire}, {@linkplain #burn() burns} the entity once per
     * second and shows the flames to the viewers.
     */
    protected final void tickBurning() {
        if (fireTicks <= 0) {
            if (sentBurning) {
                sendBurning(false);
            }
            return;
        }
        if (!sentBurning) {
            sendBurning(true);
        }
        if (fireTicks % BURN_INTERVAL_TICKS == 0) {
            burn();
        }
        setFireTicks(fireTicks - 1);
    }

    /**
     * Deals the damage of one second of burning.
     */
    protected void burn() {
        damage(DamageSourceFactoryImpl.INSTANCE.onFire(), BURN_DAMAGE);
    }

    /**
     * {@return the shared flags sent along the on-fire flag; the bits not set here are cleared on the
     * client}
     *
     * @param onFire whether the entity is shown burning
     */
    protected byte sharedFlags(final boolean onFire) {
        return onFire ? FLAG_ON_FIRE : (byte) 0;
    }

    /**
     * Sends the shared flags to the viewers.
     *
     * @param packet the metadata packet holding the shared flags
     */
    protected void sendSharedFlags(final ClientboundSetEntityMetadataPacket packet) {
        sendToTrackers(packet);
    }

    /**
     * Shows the flames to a new viewer, if the entity is burning.
     *
     * @param viewer the connection of the viewer
     */
    protected final void sendBurningTo(final ClientConnection viewer) {
        if (sharedFlags(sentBurning) != 0) {
            viewer.send(sharedFlagsPacket(sentBurning));
        }
    }

    /**
     * Sends the shared flags to the viewers again, after one of those a subclass adds in
     * {@link #sharedFlags(boolean)} changed.
     */
    protected final void refreshSharedFlags() {
        sendSharedFlags(sharedFlagsPacket(sentBurning));
    }

    @Override
    public void sendSpawnPackets(final ClientConnection connection) {
        super.sendSpawnPackets(connection);
        sendBurningTo(connection);
    }

    private void sendBurning(final boolean burning) {
        sentBurning = burning;
        sendSharedFlags(sharedFlagsPacket(burning));
    }

    private ClientboundSetEntityMetadataPacket sharedFlagsPacket(final boolean burning) {
        return ClientboundSetEntityMetadataPacket.of(entityId(),
                ClientboundSetEntityMetadataPacket.Entry.ofByte(MD_SHARED_FLAGS, sharedFlags(burning)));
    }

    public final float lastDamage() {
        return lastDamage;
    }

    public final void setLastDamage(final float lastDamage) {
        this.lastDamage = lastDamage;
    }

    public final int invulnerableTicks() {
        return invulnerableTicks.get();
    }

    public final void setInvulnerableTicks(final int ticks) {
        this.invulnerableTicks.set(Math.max(0, ticks));
    }


    /**
     * {@return the base value of an attribute of this entity, before any modifier}; {@code 0}
     * unless a subclass knows better
     *
     * @param attribute the attribute
     */
    protected double baseAttribute(final TypedKey<Attribute> attribute) {
        return 0.0;
    }

    @Override
    public double attributeValue(final TypedKey<Attribute> attribute) {
        return CombatAttributes.value(attribute, baseAttribute(attribute), this, Map.of());
    }

    @Override
    public double armor() {
        return attributeValue(AttributeKeys.ARMOR);
    }

    @Override
    public double armorToughness() {
        return attributeValue(AttributeKeys.ARMOR_TOUGHNESS);
    }

    @Override
    public double knockbackResistance() {
        return attributeValue(AttributeKeys.KNOCKBACK_RESISTANCE);
    }

    @Override
    public ItemStack equipment(final EquipmentSlot slot) {
        return ItemStack.EMPTY;
    }

    @Override
    public boolean damage(final DamageSource source, final float amount) {
        return server().services()
                .find(CombatService.class)
                .map(combat -> combat.damage(this, source, amount))
                .orElse(false);
    }

    @Override
    public void kill(final @Nullable Entity killer) {
        server().services().find(CombatService.class).ifPresent(combat -> combat.kill(this, killer));
    }

    @Override
    public void heal(final float amount) {
        ThreadContexts.checkEntityChange(this, "healing an entity");
        if (amount <= 0f || isDead()) {
            return;
        }
        setHealth(Math.min(maxHealth(), health() + amount));
    }

    @Override
    public boolean isDead() {
        return health <= 0f;
    }

    @Override
    public boolean isAlive() {
        return !isDead() && !isRemoved();
    }

    /**
     * {@return {@code true} if a portal may take this entity}: a living entity must be alive
     */
    @Override
    public boolean canUsePortal() {
        return isAlive();
    }

    public final boolean isDying() {
        return deathTicks.get() >= 0;
    }

    public final void startDeathAnimation() {
        if (deathTicks.get() < 0) {
            deathTicks.set(DEATH_TICKS);
        }
    }

    protected void tickLiving(final long currentTick) {
        livingTicks++;
        invulnerableTicks.updateAndGet(ticks -> ticks > 0 ? ticks - 1 : 0);
        if (deathTicks.get() > 0 && deathTicks.decrementAndGet() == 0) {
            onDeathAnimationFinished();
        }
        if (!isRemoved() && !isDead()) {
            tickEffects();
            if (!ticksOwnFire() && !isRemoved() && !isDead()) {
                tickBurning();
            }
        }
    }

    @Override
    public final boolean addEffect(final MobEffectInstance effect) {
        ThreadContexts.checkEntityChange(this, "giving an effect to an entity");
        if (!server().registries().effects().isEffect(effect.type())) {
            throw new IllegalArgumentException("Unknown effect " + effect.type());
        }
        if (isRemoved() || isDead() || !canBeAffected(effect)) {
            return false;
        }
        final MobEffectInstanceImpl incoming = MobEffectInstanceImpl.of(effect);
        final MobEffectInstanceImpl previous = effects.get(incoming.type());
        final MobEffectInstanceImpl merged = previous == null ? incoming : previous.merge(incoming);
        if (merged.equals(previous)) {
            return false;
        }
        final EntityEffectEvent event = server().events().post(new EntityEffectEvent(this,
                previous == null ? EntityEffectEvent.Action.ADDED : EntityEffectEvent.Action.CHANGED,
                previous, merged));
        if (event.isCancelled() || event.effect() == null) {
            return false;
        }
        final MobEffectInstanceImpl applied = MobEffectInstanceImpl.of(event.effect());
        effects.put(applied.type(), applied);
        onEffectUpdated(applied);
        CombatEffects.onApplied(this, applied);
        dispatch(applied, MobEffectBehaviour::onApplied, "onApplied");
        return true;
    }

    @Override
    public final Optional<MobEffectInstance> effect(final TypedKey<MobEffect> type) {
        return Optional.ofNullable(effects.get(type));
    }

    @Override
    public final boolean hasEffect(final TypedKey<MobEffect> type) {
        return effects.containsKey(type);
    }

    @Override
    public final Collection<MobEffectInstance> activeEffects() {
        return List.copyOf(effects.values());
    }

    @Override
    public final boolean clearEffects() {
        ThreadContexts.checkEntityChange(this, "clearing the effects of an entity");
        boolean removed = false;
        for (final MobEffectInstanceImpl effect : effects.values()) {
            removed |= removeEffect(effect.type(), EntityEffectEvent.Action.REMOVED);
        }
        return removed;
    }

    @Override
    public final boolean removeEffect(final TypedKey<MobEffect> type) {
        ThreadContexts.checkEntityChange(this, "removing an effect from an entity");
        return removeEffect(type, EntityEffectEvent.Action.REMOVED);
    }

    private boolean removeEffect(final TypedKey<MobEffect> type, final EntityEffectEvent.Action action) {
        final MobEffectInstanceImpl current = effects.get(type);
        if (current == null) {
            return false;
        }
        final EntityEffectEvent event = server().events().post(new EntityEffectEvent(this, action, current, null));
        if (event.isCancelled() && action != EntityEffectEvent.Action.EXPIRED) {
            return false;
        }
        if (!effects.remove(type, current)) {
            return false;
        }
        onEffectRemoved(current);
        CombatEffects.onRemoved(this, current);
        dispatch(current, MobEffectBehaviour::onRemoved, "onRemoved");
        return true;
    }

    protected final void clearEffectsSilently() {
        effects.clear();
    }

    protected boolean canBeAffected(final MobEffectInstance effect) {
        final TagKey<EntityType> immunityTag = EFFECT_IMMUNITY_TAGS.get(effect.type());
        return immunityTag == null
                || !server().registries().registry(RegistryKey.ENTITY_TYPE).isTagged(type().key(), immunityTag);
    }

    protected void onEffectUpdated(final MobEffectInstance effect) {
    }

    protected void onEffectRemoved(final MobEffectInstance effect) {
    }

    private void dispatch(final MobEffectInstance effect, final BehaviourHook hook, final String name) {
        for (final MobEffectBehaviour behaviour : server().registries().effects().behaviours(effect.type())) {
            try {
                hook.call(behaviour, this, effect);
            } catch (final Throwable throwable) {
                LOGGER.error("Error in the {} of {} for {} on {}",
                        name, behaviour.getClass().getName(), effect.type(), this, throwable);
            }
        }
    }

    @FunctionalInterface
    private interface BehaviourHook {
        void call(MobEffectBehaviour behaviour, LivingEntity entity, MobEffectInstance effect);
    }

    @SuppressWarnings("ModifyCollectionInEnhancedForLoop") // concurrent map
    private void tickEffects() {
        if (effects.isEmpty()) {
            return;
        }
        final FidorialMobEffectRegistry registry = server().registries().effects();
        for (final MobEffectInstanceImpl effect : effects.values()) {
            if (!registry.isEffect(effect.type())) {
                removeEffect(effect.type(), EntityEffectEvent.Action.REMOVED);
                continue;
            }
            CombatEffects.onTick(this, effect, livingTicks);
            if (isRemoved() || isDead()) {
                return;
            }
            dispatch(effect, MobEffectBehaviour::onTick, "onTick");
            if (isRemoved() || isDead()) {
                return;
            }
            final MobEffectInstanceImpl next = effect.tickDown();
            if (next.hasExpired()) {
                removeEffect(effect.type(), EntityEffectEvent.Action.EXPIRED);
            } else if (next != effect) {
                effects.replace(effect.type(), effect, next);
            }
        }
    }

    protected void onDeathAnimationFinished() {
        remove();
    }
}
