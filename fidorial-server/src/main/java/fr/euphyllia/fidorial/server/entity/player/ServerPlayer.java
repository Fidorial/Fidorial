package fr.euphyllia.fidorial.server.entity.player;

import com.google.common.base.Preconditions;
import fr.euphyllia.fidorial.server.combat.CombatAttributes;
import fr.euphyllia.fidorial.server.combat.DamageSourceFactoryImpl;
import fr.euphyllia.fidorial.server.combat.ItemUse;
import fr.euphyllia.fidorial.server.combat.UseCooldowns;
import fr.euphyllia.fidorial.server.debug.DebugSubscriptionState;
import fr.euphyllia.fidorial.server.entity.AbstractLivingEntity;
import fr.euphyllia.fidorial.server.entity.EntityTypes;
import fr.euphyllia.fidorial.server.entity.physics.BlockCollider;
import fr.euphyllia.fidorial.server.events.player.PlayerCloseInventoryEventImpl;
import fr.euphyllia.fidorial.server.events.player.PlayerOpenInventoryEventImpl;
import fr.euphyllia.fidorial.server.inventory.ContainerMenu;
import fr.euphyllia.fidorial.server.inventory.EnderChestRows;
import fr.euphyllia.fidorial.server.inventory.InventoryMenu;
import fr.euphyllia.fidorial.server.inventory.InventoryWindows;
import fr.euphyllia.fidorial.server.item.enchantment.EquipmentEnchantments;
import fr.euphyllia.fidorial.server.network.connection.ClientConnection;
import fr.euphyllia.fidorial.server.network.messaging.PluginChannelRegistry;
import fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.play.ClientboundAddEntityMotionPacket;
import fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.play.ClientboundAddEntityPacket;
import fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.play.ClientboundBossEventPacket;
import fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.play.ClientboundClearTitlesPacket;
import fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.play.ClientboundContainerClosePacket;
import fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.play.ClientboundCooldownPacket;
import fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.play.ClientboundDisguisedChatPacket;
import fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.play.ClientboundEntityEventPacket;
import fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.play.ClientboundGameEventPacket;
import fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.play.ClientboundOpenBookPacket;
import fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.play.ClientboundOpenScreenPacket;
import fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.play.ClientboundPlayerAbilitiesPacket;
import fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.play.ClientboundPlayerInfoGameModePacket;
import fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.play.ClientboundPlayerInfoRemovePacket;
import fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.play.ClientboundPlayerInfoUpdatePacket;
import fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.play.ClientboundRemoveEntitiesPacket;
import fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.play.ClientboundRemoveMobEffectPacket;
import fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.play.ClientboundRotateHeadPacket;
import fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.play.ClientboundSetActionBarTextPacket;
import fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.play.ClientboundSetEntityMetadataPacket;
import fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.play.ClientboundSetEntityMotionPacket;
import fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.play.ClientboundSetEquipmentPacket;
import fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.play.ClientboundSetExperiencePacket;
import fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.play.ClientboundSetHealthPacket;
import fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.play.ClientboundSetHeldSlotPacket;
import fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.play.ClientboundSetPlayerInventoryPacket;
import fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.play.ClientboundSetSubtitleTextPacket;
import fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.play.ClientboundSetTitleTextPacket;
import fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.play.ClientboundSetTitlesAnimationPacket;
import fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.play.ClientboundSoundEntityPacket;
import fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.play.ClientboundSoundPacket;
import fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.play.ClientboundStopSoundPacket;
import fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.play.ClientboundSystemChatPacket;
import fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.play.ClientboundTabListPacket;
import fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.play.ClientboundUpdateAttributesPacket;
import fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.play.ClientboundUpdateMobEffectPacket;
import fr.euphyllia.fidorial.server.network.protocol.packet.util.LocationPositionData;
import fr.euphyllia.fidorial.server.network.protocol.packet.util.PositionData;
import fr.euphyllia.fidorial.server.network.serialization.util.nbt.ComponentResolver;
import fr.euphyllia.fidorial.server.util.annotations.NeedsToBeRevisited;
import fr.euphyllia.fidorial.server.util.threading.ThreadContexts;
import fr.euphyllia.fidorial.server.world.ServerWorld;
import fr.euphyllia.fidorial.server.world.block.BlockStepping;
import fr.euphyllia.fidorial.server.world.border.ServerWorldBorder;
import fr.fidorial.attribute.AttributeModifier;
import fr.fidorial.entity.Entity;
import fr.fidorial.entity.GameMode;
import fr.fidorial.entity.RespawnPoint;
import fr.fidorial.entity.TeleportCause;
import fr.fidorial.entity.effect.MobEffectInstance;
import fr.fidorial.entity.player.Player;
import fr.fidorial.entity.player.PlayerAbilities;
import fr.fidorial.entity.player.PlayerInput;
import fr.fidorial.entity.player.profile.PlayerProfile;
import fr.fidorial.event.player.PlayerCloseInventoryEvent;
import fr.fidorial.event.player.PlayerOpenInventoryEvent;
import fr.fidorial.event.player.PlayerPostEffectsModifyEvent;
import fr.fidorial.event.player.PlayerRespawnEvent;
import fr.fidorial.inventory.Container;
import fr.fidorial.inventory.EnderChestInventory;
import fr.fidorial.inventory.EquipmentSlot;
import fr.fidorial.inventory.PlayerInventory;
import fr.fidorial.item.ItemStack;
import fr.fidorial.item.component.WrittenBookContent;
import fr.fidorial.item.data.DataComponentTypes;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.math.Location;
import fr.fidorial.messaging.PluginMessenger;
import fr.fidorial.permission.PermissionResolver;
import fr.fidorial.permission.PermissionState;
import fr.fidorial.permission.PermissionStateHolder;
import fr.fidorial.registry.RegistryKey;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.registry.data.Attribute;
import fr.fidorial.registry.data.GameEvent;
import fr.fidorial.registry.keys.AttributeKeys;
import fr.fidorial.registry.keys.GameEventKeys;
import fr.fidorial.registry.keys.GameRuleKeys;
import fr.fidorial.registry.keys.ItemKeys;
import fr.fidorial.registry.keys.SoundEventKeys;
import fr.fidorial.sound.SoundEvents;
import fr.fidorial.world.border.WorldBorder;
import net.kyori.adventure.bossbar.BossBar;
import net.kyori.adventure.chat.ChatType;
import net.kyori.adventure.chat.SignedMessage;
import net.kyori.adventure.dialog.DialogLike;
import net.kyori.adventure.identity.Identity;
import net.kyori.adventure.inventory.Book;
import net.kyori.adventure.key.Key;
import net.kyori.adventure.permission.PermissionChecker;
import net.kyori.adventure.pointer.Pointers;
import net.kyori.adventure.pointer.PointersSupplier;
import net.kyori.adventure.resource.ResourcePackRequest;
import net.kyori.adventure.sound.Sound;
import net.kyori.adventure.sound.SoundStop;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.object.ObjectContents;
import net.kyori.adventure.title.Title;
import net.kyori.adventure.title.TitlePart;
import net.kyori.adventure.translation.GlobalTranslator;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.UnmodifiableView;
import org.jspecify.annotations.Nullable;

import java.net.InetAddress;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.SequencedCollection;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.UnaryOperator;
import java.util.stream.Stream;

public final class ServerPlayer extends AbstractLivingEntity implements Player, PermissionStateHolder {

    public static final float MAX_HEALTH = 20f;

    // https://minecraft.wiki/w/Java_Edition_protocol/Entity_metadata#Avatar

    public static final int MAX_AIR_SUPPLY = 300;
    public static final int MD_MAIN_HAND = 15; // Main hand (0: left, 1: right)
    /**
     * The hand states of a living entity: whether it uses an item, and with which hand.
     */
    public static final int MD_LIVING_FLAGS = 8;
    /**
     * The yellow hearts of a player.
     */
    public static final int MD_ABSORPTION = 17;
    private static final EquipmentSlot[] SYNCED_EQUIPMENT = {
            EquipmentSlot.MAIN_HAND, EquipmentSlot.OFF_HAND,
            EquipmentSlot.FEET, EquipmentSlot.LEGS, EquipmentSlot.CHEST, EquipmentSlot.HEAD
    };
    public static final int MD_DISPLAYED_SKIN_PARTS =
            16; // The Displayed Skin Parts bit mask that is sent in Client Information
    private static final int MAX_TRACKED_ATTACK_TICKS = 100;
    private static final double EYE_HEIGHT = 1.62;
    private static final double SNEAKING_EYE_HEIGHT = 1.27;
    private static final double HALF_WIDTH = 0.3;
    private static final double HEIGHT = 1.8;
    private static final double SNEAKING_HEIGHT = 1.5;
    private static final int VOID_MARGIN = 64;
    /**
     * A player takes one orb every other tick.
     */
    private static final int TAKE_EXPERIENCE_DELAY_TICKS = 2;
    /**
     * The level-up sound rings at most once every five seconds.
     */
    private static final int LEVEL_UP_SOUND_INTERVAL_TICKS = 100;
    private static final int LEVEL_UP_SOUND_EVERY = 5;
    /**
     * A dead player leaves 7 points per level, 100 at most.
     */
    private static final int DEATH_EXPERIENCE_PER_LEVEL = 7;
    private static final int MAX_DEATH_EXPERIENCE = 100;
    private static final float VOID_DAMAGE = 4.0f;
    private static final byte FLAG_SNEAKING = 0x02;
    private static final byte FLAG_SPRINTING = 0x08;

    private static final int REGENERATION_INTERVAL_TICKS = 80;
    private static final float REGENERATION_AMOUNT = 1.0f;
    private static final double SAFE_FALL_DISTANCE = 3.0;
    private static final float SMALL_FALL_THRESHOLD = 4.0f;
    private static final PointersSupplier<ServerPlayer> pointers = PointersSupplier.<ServerPlayer>builder()
            .resolving(Identity.DISPLAY_NAME, ServerPlayer::displayName)
            .resolving(Identity.NAME, ServerPlayer::name)
            .resolving(Identity.UUID, ServerPlayer::uuid)
            .resolving(Identity.LOCALE, ServerPlayer::locale)
            .resolving(PermissionChecker.POINTER, player -> player::permissionState)
            .build();
    private volatile PlayerProfile profile;
    private final PlayerInventory inventory;
    private final EnderChestInventory enderChest;
    private final ClientConnection connection;
    private final PermissionState permissions;
    private final Map<BossBar, BossBarEntry> activeBossBars = new ConcurrentHashMap<>();
    private volatile GameMode gameMode;
    private volatile int selectedSlot;
    private volatile PlayerInput input = PlayerInput.NONE;
    private final Map<TypedKey<Attribute>, Double> attributeBases = new ConcurrentHashMap<>();
    private final Map<TypedKey<Attribute>, Map<Key, AttributeModifier>> attributeModifiers = new ConcurrentHashMap<>();
    private final EquipmentEnchantments equipmentEnchantments = new EquipmentEnchantments(this);
    private volatile boolean sprinting;
    private volatile boolean sneaking;
    private volatile boolean falling;
    private volatile boolean awaitingRespawn;
    private volatile boolean seenCredits;
    /**
     * Whether the credits roll for this player: they stay out of the game meanwhile.
     */
    private volatile boolean watchingCredits;
    private final AtomicInteger experienceLevel = new AtomicInteger(0);
    private final AtomicReference<Float> experienceProgress = new AtomicReference<>(0.0f);
    private final AtomicInteger totalExperience = new AtomicInteger(0);
    private volatile boolean experienceDirty = true;
    private int takeExperienceDelay;
    private long ticksLived;
    private long lastLevelUpTick = -LEVEL_UP_SOUND_INTERVAL_TICKS;
    private volatile double fallDistance;
    private volatile double knownSpeed;
    /**
     * The last move of this player, as its client told it, or the velocity a plugin last gave it.
     */
    private volatile double knownMovementX;
    private volatile double knownMovementY;
    private volatile double knownMovementZ;
    private final AtomicInteger ticksSinceLastAttack = new AtomicInteger(MAX_TRACKED_ATTACK_TICKS);
    private volatile int airSupply = MAX_AIR_SUPPLY;
    private volatile int lastTeleportId;
    private volatile int awaitingTeleportId;
    private volatile boolean onGround;
    private final AtomicReference<PlayerAbilities> abilities;
    private final InventoryMenu inventoryMenu;
    private volatile ContainerMenu containerMenu;
    /**
     * Whether the window closed as the player is leaving: no window opens for them any more.
     */
    private volatile boolean leaving;
    private volatile @Nullable RespawnPoint respawnPoint;
    /**
     * The border a plugin shows this player in place of the one of their world.
     */
    private final AtomicReference<@Nullable ServerWorldBorder> personalBorder = new AtomicReference<>();
    private int nextWindowId = 1;
    private Locale locale;
    private final AtomicReference<DebugSubscriptionState> debugSubscriptions = new AtomicReference<>(DebugSubscriptionState.EMPTY);
    private final ItemUse itemUse = new ItemUse();
    private final UseCooldowns useCooldowns = new UseCooldowns();
    private final Map<EquipmentSlot, ItemStack> sentEquipment = new EnumMap<>(EquipmentSlot.class);
    private byte sentLivingFlags;
    private ItemStack lastMainHand = ItemStack.EMPTY;
    private double impulseX;
    private double impulseY;
    private double impulseZ;

    public ServerPlayer(
            final int entityId,
            final PlayerProfile profile,
            final PlayerInventory inventory,
            final EnderChestInventory enderChest,
            final GameMode gameMode,
            final ClientConnection connection,
            final Location location,
            final PlayerAbilities abilities
    ) {
        super(entityId, profile.uuid(), EntityTypes.PLAYER, location, MAX_HEALTH);
        this.profile = profile;
        this.inventory = inventory;
        this.enderChest = enderChest;
        this.gameMode = gameMode;
        this.connection = connection;
        this.locale = connection.locale();
        this.permissions = new PermissionState(
                this,
                connection.server().registries().permissions(),
                () -> connection.server()
                        .services()
                        .find(PermissionResolver.class)
                        .map(List::of)
                        .orElseGet(List::of));

        this.inventoryMenu = new InventoryMenu(this);
        this.containerMenu = inventoryMenu;
        this.abilities = new AtomicReference<>(abilities);
        if (abilities.walkSpeed() != PlayerAbilities.DEFAULT.walkSpeed()) {
            attributeBases.put(AttributeKeys.MOVEMENT_SPEED, (double) abilities.walkSpeed());
        }
    }

    private static int encodeFlags(final Set<BossBar.Flag> flags) {
        int result = 0;
        if (flags.contains(BossBar.Flag.DARKEN_SCREEN)) result |= 1;
        if (flags.contains(BossBar.Flag.PLAY_BOSS_MUSIC)) result |= 2;
        if (flags.contains(BossBar.Flag.CREATE_WORLD_FOG)) result |= 4;
        return result;
    }

    @Override
    public PermissionState permissions() {
        return permissions;
    }

    @Override
    public boolean isOperator() {
        return connection.server().moderation().operators().isOp(profile.uuid());
    }

    @Override
    public void setOperator(final boolean operator) {
        connection.server().moderation().operators().setOp(profile.uuid(), profile.name(), operator);
        invalidatePermissions();
    }

    @Override
    public Component displayName() {
        return Component.text(profile().name());
    }

    @Override
    public void invalidatePermissions() {
        permissions.invalidate();
        updateClientPermissionLevel();
        refreshCommands();
        connection.server().debug().subscribers().refresh(this);
    }

    private void updateClientPermissionLevel() {
        final int level = isOperator() ? 4 : 0;
        connection.send(new ClientboundEntityEventPacket(entityId(), (byte) (24 + level)));
    }

    @Override
    public void refreshCommands() {
        connection.sendCommands(this.commandSource());
    }

    @Override
    public PlayerProfile profile() {
        return profile;
    }

    @Override
    public void setProfileProperties(final List<PlayerProfile.Property> properties) {
        Preconditions.checkArgument(properties != null, "The properties of a profile must not be null");
        Preconditions.checkArgument(properties.stream().allMatch(Objects::nonNull), "The properties of a profile must not contain null");
        final PlayerProfile current = this.profile;
        final PlayerProfile updated = new PlayerProfile(current.uuid(), current.name(), properties);
        this.profile = updated;
        // The player is recreated from the profile of its connection after a configuration phase.
        connection.setProfile(updated);
        execute(this::showProfileChange);
    }

    /**
     * Shows the other players the new profile of this one: their client only reads the skin of a player
     * when it is added to the player list, and draws it when the player is spawned.
     */
    private void showProfileChange() {
        if (isRemoved()) {
            return;
        }
        final ClientConnection[] viewers = connection.server().entities().tracker().viewers(this);
        for (final ClientConnection viewer : viewers) {
            viewer.send(new ClientboundRemoveEntitiesPacket(entityId()));
        }
        final PlayerProfile current = this.profile;
        for (final ServerPlayer other : connection.server().players().online()) {
            if (other == this) {
                continue;
            }
            other.connection().send(new ClientboundPlayerInfoRemovePacket(current.uuid()));
            other.connection().send(new ClientboundPlayerInfoUpdatePacket(
                    current, connection.chatSession(), gameMode().id(), ping()));
        }
        for (final ClientConnection viewer : viewers) {
            sendSpawnPackets(viewer);
        }
    }

    @Override
    public PlayerInventory inventory() {
        return inventory;
    }

    @Override
    public EnderChestInventory enderChest() {
        return enderChest;
    }

    @Override
    public int enderChestRows() {
        return EnderChestRows.of(this, connection.server().config().enderChest().defaultRows());
    }

    /**
     * Window 0: the player inventory, with its 2x2 crafting grid. Always there, even while another
     * window is open.
     */
    public InventoryMenu inventoryMenu() {
        return inventoryMenu;
    }

    /**
     * {@return the window the client has open: the {@linkplain #inventoryMenu() inventory} when it
     * has no other, as vanilla's {@code containerMenu}}
     */
    public ContainerMenu containerMenu() {
        return containerMenu;
    }

    /**
     * Allocates the next Window ID. IDs stay within 1..99: beyond that, several protocol packets
     * still encode the window on a single byte.
     */
    public int allocateWindowId() {
        final int id = nextWindowId;
        nextWindowId = id >= 99 ? 1 : id + 1;
        return id;
    }

    /**
     * Opens a window on the client and keeps it as the current window, unless a
     * {@link PlayerOpenInventoryEvent} listener cancels it. Any previously open window is cleanly
     * closed beforehand.
     *
     * @return {@code true} when the window opened, {@code false} when a listener cancelled it or,
     * closing the previous window, opened another one instead, or when the player is leaving
     */
    public boolean openMenu(final ContainerMenu menu) {
        if (leaving) {
            return false;
        }
        final PlayerOpenInventoryEvent event = connection.server().events().post(new PlayerOpenInventoryEventImpl(
                this, menu.menuType(), menu.windowTitle(), menu.blockPosition(), menu.container()));
        if (event.isCancelled()) {
            return false;
        }
        if (containerMenu != inventoryMenu) {
            closeContainer(PlayerCloseInventoryEvent.Reason.OPEN_NEW);
            if (containerMenu != inventoryMenu) {
                // A listener of the close event opened a window of its own: it stays.
                return false;
            }
        }
        this.containerMenu = menu;
        connection.send(new ClientboundOpenScreenPacket(menu.windowId(), menu.menuType(), menu.windowTitle()));
        menu.sendAllDataToRemote();
        menu.onOpened();
        emitContainerEvent(GameEventKeys.CONTAINER_OPEN, menu);
        return true;
    }

    /**
     * Like vanilla, every tick: the client hears of what changed in its window, then a window that
     * is no longer valid (its block gone, or out of reach) closes.
     */
    private void tickMenu() {
        final ContainerMenu menu = containerMenu;
        menu.broadcastChanges();
        if (!menu.stillValid()) {
            closeContainer(PlayerCloseInventoryEvent.Reason.CANNOT_USE);
        }
    }

    /**
     * Vanilla's reach check: whether the block at {@code pos} is within this player's block
     * interaction range, plus {@code buffer}, from their eyes.
     */
    public boolean isWithinBlockInteractionRange(final BlockPosition pos, final double buffer) {
        final double range = attributeBase(AttributeKeys.BLOCK_INTERACTION_RANGE)
                .orElse(PlayerAttributeDefaults.base(AttributeKeys.BLOCK_INTERACTION_RANGE)) + buffer;
        final Location at = location();
        final double eyeY = at.y() + eyeHeight();
        final double dx = Math.max(Math.max(pos.blockX() - at.x(), at.x() - (pos.blockX() + 1)), 0.0);
        final double dy = Math.max(Math.max(pos.blockY() - eyeY, eyeY - (pos.blockY() + 1)), 0.0);
        final double dz = Math.max(Math.max(pos.blockZ() - at.z(), at.z() - (pos.blockZ() + 1)), 0.0);
        return dx * dx + dy * dy + dz * dz < range * range;
    }

    /**
     * Closes the current window from the server side, for a plugin.
     *
     * @see #closeContainer(PlayerCloseInventoryEvent.Reason)
     */
    public void closeContainer() {
        closeContainer(PlayerCloseInventoryEvent.Reason.PLUGIN);
    }

    /**
     * Closes the current window from the server side: tells the client, then
     * {@linkplain #doCloseContainer(PlayerCloseInventoryEvent.Reason) closes it}.
     *
     * @param reason why the window closes, for the {@link PlayerCloseInventoryEvent}
     */
    public void closeContainer(final PlayerCloseInventoryEvent.Reason reason) {
        connection.send(new ClientboundContainerClosePacket(containerMenu.windowId()));
        doCloseContainer(reason);
    }

    /**
     * Closes the current window as the client closing it does.
     *
     * @see #doCloseContainer(PlayerCloseInventoryEvent.Reason)
     */
    public void doCloseContainer() {
        doCloseContainer(PlayerCloseInventoryEvent.Reason.PLAYER);
    }

    /**
     * Vanilla's {@code doCloseContainer}, also what the client closing its window does: the window
     * is {@linkplain ContainerMenu#removed() removed}, then the inventory takes over what the client
     * knows of the slots both show and becomes the current window again, before a
     * {@link PlayerCloseInventoryEvent} tells why. Closing the inventory itself gives back its
     * cursor and its 2x2 grid, and fires nothing. Once closed for a player leaving, no window opens
     * for them any more.
     *
     * @param reason why the window closes
     */
    public void doCloseContainer(final PlayerCloseInventoryEvent.Reason reason) {
        if (reason == PlayerCloseInventoryEvent.Reason.DISCONNECT) {
            leaving = true;
        }
        final ContainerMenu menu = containerMenu;
        menu.removed();
        if (menu == inventoryMenu) {
            return;
        }
        inventoryMenu.transferState(menu);
        containerMenu = inventoryMenu;
        emitContainerEvent(GameEventKeys.CONTAINER_CLOSE, menu);
        connection.server().events().post(new PlayerCloseInventoryEventImpl(
                this, menu.menuType(), menu.windowTitle(), menu.blockPosition(), menu.container(), reason));
    }

    private void emitContainerEvent(final TypedKey<GameEvent> event, final ContainerMenu menu) {
        final var events = connection.server().debug().gameEvents();
        final BlockPosition block = menu.blockPosition();
        if (block != null) {
            events.emit(world(), event, block);
        } else {
            events.emit(world(), event, location());
        }
    }

    public ClientConnection connection() {
        return connection;
    }

    @NeedsToBeRevisited("This currently relies fully on the bits the client sends; without any server-side validation")
    public boolean onGround() {
        // FIXME: This currently relies fully on the bits the client sends; without any server-side validation.
        // Needs to be revisited in the future.
        return this.onGround;
    }

    public void setOnGround(final boolean onGround) {
        this.onGround = onGround;
    }

    public static PlayerAbilities withGameModeDefaults(final GameMode mode, final PlayerAbilities abilities) {
        return switch (mode) {
            case CREATIVE -> abilities.withFlightAllowed(true);
            case SPECTATOR -> abilities.withFlightAllowed(true).withFlying(true);
            case SURVIVAL, ADVENTURE -> abilities.withFlightAllowed(false);
        };
    }

    @Override
    public PlayerAbilities abilities() {
        return abilities.get();
    }

    @Override
    public CompletableFuture<Boolean> setAbilities(final PlayerAbilities abilities) {
        final CompletableFuture<Boolean> result = new CompletableFuture<>();
        final boolean scheduled = execute(() -> {
            try {
                if (isRemoved()) {
                    result.complete(false);
                    return;
                }
                final PlayerAbilities previous = this.abilities.getAndSet(abilities);
                if (previous.walkSpeed() != abilities.walkSpeed()) {
                    if (abilities.walkSpeed() == PlayerAbilities.DEFAULT.walkSpeed()) {
                        resetAttributeBase(AttributeKeys.MOVEMENT_SPEED);
                    } else {
                        setAttributeBase(AttributeKeys.MOVEMENT_SPEED, abilities.walkSpeed());
                    }
                }
                connection.send(abilitiesPacket());
                result.complete(true);
            } catch (final Throwable t) {
                result.completeExceptionally(t);
            }
        });
        if (!scheduled) {
            result.complete(false);
        }
        return result;
    }

    public boolean isFlying() {
        return abilities.get().flying();
    }

    // ignored unless flight is allowed.
    public void setFlying(final boolean flying) {
        abilities.updateAndGet(current -> current.withFlying(flying));
    }

    public ClientboundPlayerAbilitiesPacket abilitiesPacket() {
        return ClientboundPlayerAbilitiesPacket.abilities(gameMode, abilities.get());
    }

    public boolean buildingAllowed() {
        return gameMode != GameMode.ADVENTURE && gameMode != GameMode.SPECTATOR;
    }

    public void setLocale(final String language) {
        this.locale = Locale.forLanguageTag(language.replace('_', '-'));
    }

    public void setLocale(final Locale locale) {
        this.locale = locale;
    }

    public Locale locale() {
        return this.locale;
    }

    @Override
    public ItemStack heldItem() {
        return inventory.get(selectedSlot);
    }

    @Override
    public ItemStack equipment(final EquipmentSlot slot) {
        if (slot == EquipmentSlot.MAIN_HAND) {
            return heldItem();
        }
        final int index = PlayerInventory.slotOf(slot);
        return index < 0 || index >= inventory.size() ? ItemStack.EMPTY : inventory.get(index);
    }

    public boolean isSprinting() {
        return sprinting;
    }

    public void setSprinting(final boolean sprinting) {
        this.sprinting = sprinting;
    }

    public boolean isSneaking() {
        return sneaking;
    }

    public void setSneaking(final boolean sneaking) {
        this.sneaking = sneaking;
    }

    /**
     * {@return {@code true} if a portal may take this player}: alive, not waiting to respawn and not
     * watching the credits; a spectator goes through portal blocks without touching them
     */
    @Override
    public boolean canUsePortal() {
        return super.canUsePortal() && !awaitingRespawn && !watchingCredits && gameMode != GameMode.SPECTATOR;
    }

    @Override
    public double hitboxWidth() {
        return HALF_WIDTH * 2.0;
    }

    /**
     * {@return the height of this player}, lower while they sneak
     */
    @Override
    public double hitboxHeight() {
        return sneaking ? SNEAKING_HEIGHT : HEIGHT;
    }

    @Override
    public double fallDistance() {
        return fallDistance;
    }

    /**
     * {@return how far this player went with its last move, in blocks}, as its client told it; a
     * move that only turns it counts for nothing
     */
    public double knownSpeed() {
        return knownSpeed;
    }

    /**
     * Records the last move of this player, as its client told it.
     */
    public void setKnownMovement(final double dx, final double dy, final double dz) {
        knownMovementX = dx;
        knownMovementY = dy;
        knownMovementZ = dz;
        knownSpeed = Math.sqrt(dx * dx + dy * dy + dz * dz);
    }

    @Override
    public double velocityX() {
        return knownMovementX;
    }

    @Override
    public double velocityY() {
        return knownMovementY;
    }

    @Override
    public double velocityZ() {
        return knownMovementZ;
    }

    /**
     * {@inheritDoc}
     *
     * <p>Sent to the client of this player, which moves it along the velocity; until its next move,
     * the velocity of the player is the one given.</p>
     */
    @Override
    public void setVelocity(final double x, final double y, final double z) {
        checkVelocity(x, y, z);
        push(x, y, z);
        setKnownMovement(x, y, z);
    }

    @Override
    public void setFallDistance(final double fallDistance) {
        Preconditions.checkArgument(Double.isFinite(fallDistance), "The fall distance of a player must be finite, got %s", fallDistance);
        ThreadContexts.checkEntityChange(this, "setting the fall distance of a player");
        this.fallDistance = Math.max(0.0, fallDistance);
    }

    public void updateFallDistance(final Location from, final Location to) {
        setFallDistance(FallDistanceModifiers.afterMovement((ServerWorld) world(), from, to, fallDistance));
    }

    public boolean isFalling() {
        return falling;
    }

    public void setFalling(final boolean falling) {
        this.falling = falling;
    }

    public int ticksSinceLastAttack() {
        return ticksSinceLastAttack.get();
    }

    public void resetAttackCooldown() {
        this.ticksSinceLastAttack.set(0);
    }

    public int airSupply() {
        return airSupply;
    }

    public void setAirSupply(final int airSupply) {
        this.airSupply = Math.clamp(airSupply, 0, MAX_AIR_SUPPLY);
    }

    @Override
    public boolean isAwaitingRespawn() {
        return awaitingRespawn;
    }

    public void setAwaitingRespawn(final boolean awaitingRespawn) {
        this.awaitingRespawn = awaitingRespawn;
    }

    @Override
    public boolean hasSeenCredits() {
        return seenCredits;
    }

    @Override
    public void setSeenCredits(final boolean seen) {
        ThreadContexts.checkEntityChange(this, "marking the credits as seen by a player");
        this.seenCredits = seen;
    }

    @Override
    public boolean isWatchingCredits() {
        return watchingCredits;
    }

    /**
     * Starts or ends the credits of this player: while they roll, the player stays out of the game,
     * neither ticking nor hurt.
     *
     * @param watching {@code true} once the credits roll, {@code false} once they are closed
     */
    public void setWatchingCredits(final boolean watching) {
        this.watchingCredits = watching;
    }

    @Override
    public @Nullable RespawnPoint respawnPoint() {
        return respawnPoint;
    }

    @Override
    public void setRespawnPoint(final @Nullable RespawnPoint point) {
        ThreadContexts.checkEntityChange(this, "setting the respawn point of a player");
        this.respawnPoint = point;
    }

    @Override
    public CompletableFuture<Boolean> respawn() {
        if (isRemoved() || (!isDead() && !awaitingRespawn)) {
            return CompletableFuture.completedFuture(false);
        }
        return connection.respawn(PlayerRespawnEvent.Cause.API);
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

    /**
     * Puts a stack in a slot this player wears or holds; their client learns of it with the next
     * changes of their inventory.
     *
     * @param slot  the slot; {@link EquipmentSlot#BODY} and {@link EquipmentSlot#SADDLE} are ignored
     * @param stack the stack
     */
    public void setEquipment(final EquipmentSlot slot, final ItemStack stack) {
        final int index = slot == EquipmentSlot.MAIN_HAND ? selectedSlot : PlayerInventory.slotOf(slot);
        if (index < 0 || index >= inventory.size()) {
            return;
        }
        inventory.set(index, stack);
    }

    @Override
    public void setAbsorptionAmount(final float absorption) {
        final float before = absorptionAmount();
        super.setAbsorptionAmount(absorption);
        if (Float.compare(before, absorptionAmount()) != 0) {
            final ClientboundSetEntityMetadataPacket packet = ClientboundSetEntityMetadataPacket.of(entityId(),
                    ClientboundSetEntityMetadataPacket.Entry.ofFloat(MD_ABSORPTION, absorptionAmount()));
            sendToTrackers(packet);
            connection.send(packet);
        }
    }

    /**
     * {@return the item this player is using: a raised shield, a drawn bow...}
     */
    public ItemUse itemUse() {
        return itemUse;
    }

    /**
     * {@return {@code true} while the items of a cooldown group cannot be used}
     *
     * @param group the cooldown group, the id of the item for most items
     */
    public boolean isCoolingDown(final Key group) {
        return useCooldowns.isCoolingDown(group, ticksLived);
    }

    /**
     * Keeps this player from using the items of a cooldown group for a while.
     *
     * @param group the cooldown group, the id of the item for most items
     * @param ticks how long
     */
    public void startCooldown(final Key group, final int ticks) {
        if (ticks <= 0) {
            return;
        }
        useCooldowns.start(group, ticks, ticksLived);
        connection.send(new ClientboundCooldownPacket(group, ticks));
    }

    /**
     * {@return the ticks this player has lived}
     */
    public long ticksLived() {
        return ticksLived;
    }

    /**
     * Tells the viewers whether this player uses an item, and with which hand, if that changed.
     */
    public void syncLivingFlags() {
        final byte flags = itemUse.flags();
        if (flags != sentLivingFlags) {
            sentLivingFlags = flags;
            sendToTrackers(ClientboundSetEntityMetadataPacket.of(entityId(),
                    ClientboundSetEntityMetadataPacket.Entry.ofByte(MD_LIVING_FLAGS, flags)));
        }
    }

    /**
     * {@return the velocity the server last gave this player along the x axis, by a knockback this tick}
     */
    public double impulseX() {
        return impulseX;
    }

    /**
     * {@return the velocity the server last gave this player along the y axis, by a knockback this tick}
     */
    public double impulseY() {
        return impulseY;
    }

    /**
     * {@return the velocity the server last gave this player along the z axis, by a knockback this tick}
     */
    public double impulseZ() {
        return impulseZ;
    }

    /**
     * Adds to the velocity of this player, as an explosion or a smash attack throws them; their
     * client moves them itself.
     */
    public void addImpulse(final double x, final double y, final double z) {
        this.impulseX += x;
        this.impulseY += y;
        this.impulseZ += z;
        connection.send(new ClientboundAddEntityMotionPacket(entityId(), new PositionData.VelocityVec3D(x, y, z)));
    }

    /**
     * Sends the health of this player to their client.
     */
    public void sendHealth() {
        connection.send(new ClientboundSetHealthPacket(health(), 20, 5.0f));
    }

    /**
     * Gives this player a velocity, which their client takes over.
     */
    public void push(final double x, final double y, final double z) {
        this.impulseX = x;
        this.impulseY = y;
        this.impulseZ = z;
        connection.send(new ClientboundSetEntityMotionPacket(entityId(), new PositionData.VelocityVec3D(x, y, z)));
    }

    public boolean isInvulnerableToDamage() {
        return gameMode == GameMode.CREATIVE || gameMode == GameMode.SPECTATOR;
    }

    @Override
    public int experienceLevel() {
        return experienceLevel.get();
    }

    @Override
    public float experienceProgress() {
        return experienceProgress.get();
    }

    @Override
    public int totalExperience() {
        return totalExperience.get();
    }

    @Override
    public int experienceForNextLevel() {
        return experienceForNextLevel(experienceLevel.get());
    }

    /**
     * {@return how many experience points take a player from a level to the next}, as in Vanilla
     */
    public static int experienceForNextLevel(final int level) {
        if (level >= 30) {
            return 112 + (level - 30) * 9;
        }
        return level >= 15 ? 37 + (level - 15) * 5 : 7 + level * 2;
    }

    @Override
    public void giveExperience(final int points) {
        ThreadContexts.checkEntityChange(this, "giving experience to a player");
        float progress = experienceProgress.get() + (float) points / experienceForNextLevel(experienceLevel.get());
        totalExperience.set((int) Math.clamp((long) totalExperience.get() + points, 0L, Integer.MAX_VALUE));

        while (progress < 0.0f) {
            final float missing = progress * experienceForNextLevel(experienceLevel.get());
            if (experienceLevel.get() > 0) {
                addLevels(-1);
                progress = 1.0f + missing / experienceForNextLevel(experienceLevel.get());
            } else {
                addLevels(-1);
                progress = 0.0f;
            }
        }
        while (progress >= 1.0f) {
            progress = (progress - 1.0f) * experienceForNextLevel(experienceLevel.get());
            addLevels(1);
            progress /= experienceForNextLevel(experienceLevel.get());
        }
        experienceProgress.set(progress);
        experienceDirty = true;
    }

    @Override
    public void giveExperienceLevels(final int levels) {
        ThreadContexts.checkEntityChange(this, "giving experience to a player");
        if (levels == 0) {
            return;
        }
        addLevels(levels);
        experienceDirty = true;
    }

    /**
     * Below zero the player loses everything, and every fifth
     * level reached rings, louder up to level 30.
     */
    private void addLevels(final int levels) {
        final long sum = (long) experienceLevel.get() + levels;
        int level = (int) Math.clamp(sum, Integer.MIN_VALUE, (long) Integer.MAX_VALUE);
        if (level < 0) {
            level = 0;
            experienceProgress.set(0.0f);
            totalExperience.set(0);
        }
        experienceLevel.set(level);

        if (levels > 0 && level % LEVEL_UP_SOUND_EVERY == 0
                && lastLevelUpTick < ticksLived - LEVEL_UP_SOUND_INTERVAL_TICKS) {
            final float volume = level > 30 ? 1.0f : level / 30.0f;
            final Location at = location();
            final ClientboundSoundPacket sound = new ClientboundSoundPacket(
                    SoundEventKeys.ENTITY_PLAYER_LEVELUP, Sound.Source.PLAYER,
                    LocationPositionData.vec3(at), volume * 0.75f, 1.0f);
            connection.send(sound);
            sendToTrackers(sound);
            lastLevelUpTick = ticksLived;
        }
    }

    @Override
    public void setExperience(final int level, final float progress) {
        ThreadContexts.checkEntityChange(this, "setting the experience of a player");
        if (level < 0) {
            throw new IllegalArgumentException("An experience level cannot be negative, got " + level);
        }
        experienceLevel.set(level);
        // the bar stops one point short of the next level
        final float needed = experienceForNextLevel(level);
        experienceProgress.set(Float.isNaN(progress) ? 0.0f : Math.clamp(progress, 0.0f, (needed - 1.0f) / needed));
        experienceDirty = true;
    }

    /**
     * Gives back the experience a player had when they left.
     */
    public void restoreExperience(final int level, final float progress, final int total) {
        experienceLevel.set(Math.max(0, level));
        experienceProgress.set(Float.isNaN(progress) ? 0.0f : Math.clamp(progress, 0.0f, 1.0f));
        totalExperience.set(Math.max(0, total));
        experienceDirty = true;
    }

    /**
     * {@return how much experience this player leaves when they die}: as in Vanilla,
     * {@value #DEATH_EXPERIENCE_PER_LEVEL} points per level, {@value #MAX_DEATH_EXPERIENCE} at most
     */
    public int deathExperience() {
        return gameMode == GameMode.SPECTATOR
                ? 0
                : (int) Math.min((long) experienceLevel.get() * DEATH_EXPERIENCE_PER_LEVEL, MAX_DEATH_EXPERIENCE);
    }

    /**
     * Takes away all the experience of this player, as when they die without keeping their inventory.
     */
    public void clearExperience() {
        restoreExperience(0, 0.0f, 0);
    }

    /**
     * {@return {@code true} if this player may take an orb now}; as in Vanilla they then wait
     * {@value #TAKE_EXPERIENCE_DELAY_TICKS} ticks before the next one. Called by the region thread
     * that ticks this player.
     */
    public boolean startTakingExperience() {
        if (takeExperienceDelay > 0) {
            return false;
        }
        takeExperienceDelay = TAKE_EXPERIENCE_DELAY_TICKS;
        return true;
    }

    private void syncExperience() {
        if (!experienceDirty) {
            return;
        }
        experienceDirty = false;
        final ClientboundSetExperiencePacket packet = new ClientboundSetExperiencePacket(experienceProgress.get(), experienceLevel.get(), totalExperience.get());
        connection.send(packet);
    }

    /**
     * Makes the next tick send the experience bar again, as after a respawn, which empties it on
     * the client.
     */
    public void resendExperience() {
        experienceDirty = true;
    }

    /**
     * Vanilla's {@code sendAllPlayerInfo} and {@code sendActivePlayerEffects}: a respawn packet, sent
     * for a death or for a change of world, gives the client a new player, which keeps none of the
     * inventory, the slot held, the experience or the effects of the old one; they are sent again. A
     * window still open on this side is closed, the client having none any more.
     */
    public void resendAfterRespawn() {
        if (containerMenu != inventoryMenu) {
            doCloseContainer(PlayerCloseInventoryEvent.Reason.CHANGE_WORLD);
        }
        inventoryMenu.sendAllDataToRemote();
        connection.send(new ClientboundSetHeldSlotPacket(selectedSlot));
        resendExperience();
        for (final MobEffectInstance effect : activeEffects()) {
            sendEffect(effect);
        }
    }

    public void resetOnRespawn() {
        setHealth(maxHealth());
        setAbsorptionAmount(0f);
        setFireTicks(0);
        setLastDamage(0f);
        setInvulnerableTicks(0);
        setAirSupply(MAX_AIR_SUPPLY);
        setFallDistance(0.0);
        setFlying(this.gameMode == GameMode.SPECTATOR);
        setAwaitingRespawn(false);
        resendExperience();
        clearEffectsSilently();
        this.ticksSinceLastAttack.set(MAX_TRACKED_ATTACK_TICKS);
        itemUse.stop();
        useCooldowns.clear();
    }

    @Override
    protected void onEffectUpdated(final MobEffectInstance effect) {
        sendEffect(effect);
    }

    private void sendEffect(final MobEffectInstance effect) {
        final int id = effectNetworkId(effect);
        if (id >= 0) {
            connection.send(ClientboundUpdateMobEffectPacket.of(entityId(), id, effect));
        }
    }

    @Override
    protected void onEffectRemoved(final MobEffectInstance effect) {
        final int id = effectNetworkId(effect);
        if (id < 0) {
            return;
        }
        for (final MobEffectInstance other : activeEffects()) {
            if (effectNetworkId(other) == id) {
                connection.send(ClientboundUpdateMobEffectPacket.of(entityId(), id, other));
                return;
            }
        }
        connection.send(new ClientboundRemoveMobEffectPacket(entityId(), id));
    }

    private int effectNetworkId(final MobEffectInstance effect) {
        return connection.server().registries().effects().clientNetworkId(this, effect.type());
    }

    @Override
    public void tick(final long currentTick) {
        if (isRemoved()) {
            return;
        }
        ticksLived++;
        if (takeExperienceDelay > 0) {
            takeExperienceDelay--;
        }
        syncExperience();
        tickMenu();
        impulseX = 0.0;
        impulseY = 0.0;
        impulseZ = 0.0;
        tickHeldItem();
        tickLiving(currentTick);
        equipmentEnchantments.tick(!isDead() && !awaitingRespawn);
        if (ticksSinceLastAttack.get() < MAX_TRACKED_ATTACK_TICKS) {
            ticksSinceLastAttack.incrementAndGet();
        }
        syncEquipment();
        if (isDead() || awaitingRespawn || watchingCredits) {
            if (itemUse.isUsing()) {
                itemUse.stop();
            }
            syncLivingFlags();
            return;
        }
        connection.server().entities().combat().items().tickUse(this);
        syncLivingFlags();
        if (onGround && gameMode != GameMode.SPECTATOR && world() instanceof final ServerWorld serverWorld) {
            final Location at = location();
            BlockStepping.walkedOn(serverWorld, this, BlockCollider.Shapes.DEFAULT, at.x(), at.y(), at.z(), HALF_WIDTH, HEIGHT);
        }
        if (isInvulnerableToDamage()) {
            return;
        }
        tickVoid();
        tickWorldBorder();
        tickBurning();
        tickRegeneration(currentTick);
        connection.server().maps().tickPlayer(this);
    }

    public float landAfterFall() {
        final double distance = fallDistance;
        setFallDistance(0.0);
        setFalling(false);
        if (distance > 0.0) {
            connection.server().debug().gameEvents().emit(world(), GameEventKeys.HIT_GROUND, location());
        }
        if (distance <= SAFE_FALL_DISTANCE || isInvulnerableToDamage() || abilities.get().flightAllowed()) {
            return 0f;
        }
        final float damage = (float) Math.floor(distance - SAFE_FALL_DISTANCE);
        if (damage <= 0f) {
            return 0f;
        }
        playSound(Sound.sound(
                damage > SMALL_FALL_THRESHOLD ? SoundEvents.ENTITY_PLAYER_BIG_FALL : SoundEvents.ENTITY_PLAYER_SMALL_FALL,
                Sound.Source.PLAYER, 1.0f, 1.0f));
        damage(DamageSourceFactoryImpl.INSTANCE.fall(), damage);
        return damage;
    }

    @Override
    public Pointers pointers() {
        return pointers.view(this);
    }

    @Override
    public void sendMessage(final Component message) {
        connection.send(new ClientboundSystemChatPacket(prepareMessageForSend(message), false));
    }

    @Override
    public void sendMessage(final Component message, final ChatType.Bound chatType) {
        connection.send(new ClientboundDisguisedChatPacket(prepareMessageForSend(message), chatType, this));
    }

    @Override
    public void sendMessage(final SignedMessage signedMessage, final ChatType.Bound chatType) {
        connection.sendSignedMessage(signedMessage, chatType);
    }

    @Override
    public void deleteMessage(final SignedMessage.Signature signature) {
        connection.deleteSignedMessage(signature);
    }

    @Override
    public void sendActionBar(final Component message) {
        connection.send(new ClientboundSetActionBarTextPacket(prepareMessageForSend(message)));
    }

    @Override
    public void sendPlayerListHeaderAndFooter(final Component header, final Component footer) {
        connection.send(new ClientboundTabListPacket(header, footer));
    }

    @Override
    public void showTitle(final Title title) {
        final Title.Times titleTimes = title.times();
        if (titleTimes != null) connection.send(new ClientboundSetTitlesAnimationPacket(
                convertDurationToTicks(titleTimes.fadeIn()),
                convertDurationToTicks(titleTimes.stay()),
                convertDurationToTicks(titleTimes.fadeOut())));
        connection.send(new ClientboundSetTitleTextPacket(prepareMessageForSend(title.title())));
        connection.send(new ClientboundSetSubtitleTextPacket(prepareMessageForSend(title.subtitle())));
    }

    @Override
    public <T> void sendTitlePart(final TitlePart<T> titlePart, final T value) {
        switch (value) {
            case final Component message -> connection.send(titlePart == TitlePart.TITLE
                    ? new ClientboundSetTitleTextPacket(prepareMessageForSend(message))
                    : new ClientboundSetSubtitleTextPacket(prepareMessageForSend(message)));
            case final Title.Times times -> connection.send(new ClientboundSetTitlesAnimationPacket(
                    convertDurationToTicks(times.fadeIn()),
                    convertDurationToTicks(times.stay()),
                    convertDurationToTicks(times.fadeOut())));
            default -> throw new IllegalStateException("Unexpected value: " + value);
        }
    }

    @Override
    public void clearTitle() {
        connection.send(new ClientboundClearTitlesPacket(false));
    }

    @Override
    public void resetTitle() {
        connection.send(new ClientboundClearTitlesPacket(true));
    }

    private int convertDurationToTicks(final Duration duration) {
        return (int) (duration.toMillis() / 50L);
    }

    @Override
    public void playSound(final Sound sound) {
        final Location loc = location();
        connection.send(new ClientboundSoundPacket(sound, LocationPositionData.vec3(loc)));
    }

    @Override
    public void playSound(final Sound sound, final double x, final double y, final double z) {
        connection.send(new ClientboundSoundPacket(sound, new PositionData.Vec3D(x, y, z)));
    }

    @Override
    public void playSound(final Sound sound, final Sound.Emitter emitter) {
        if (emitter == Sound.Emitter.self()) {
            connection.send(new ClientboundSoundEntityPacket(sound, entityId()));
        } else if (emitter instanceof final Entity entity) {
            connection.send(new ClientboundSoundEntityPacket(sound, entity.entityId()));
        } else {
            throw new IllegalArgumentException("Sound emitter must be an Entity or self(), but was: " + emitter);
        }
    }

    @Override
    public void stopSound(final SoundStop stop) {
        connection.send(new ClientboundStopSoundPacket(stop.source(), stop.sound()));
    }

    @Override
    public Sound.Source soundSource() {
        return Sound.Source.PLAYER;
    }

    @Override
    public void openBook(final Book book) {
        final int slot = selectedSlot;
        final ItemStack written = ItemStack.of(ItemKeys.WRITTEN_BOOK)
                .with(DataComponentTypes.WRITTEN_BOOK_CONTENT, WrittenBookContent.of(book));
        connection.send(new ClientboundSetPlayerInventoryPacket(slot, written));
        connection.send(new ClientboundOpenBookPacket(false));
        connection.send(new ClientboundSetPlayerInventoryPacket(slot, inventory.get(slot)));
    }

    @Override
    public void showBossBar(final BossBar bar) {
        if (activeBossBars.containsKey(bar)) return;
        final UUID id = UUID.randomUUID();
        final BossBar.Listener listener = new BossBar.Listener() {
            @Override
            public void bossBarProgressChanged(final BossBar bar, final float old, final float now) {
                connection.send(new ClientboundBossEventPacket.UpdateProgress(now, id));
            }

            @Override
            public void bossBarNameChanged(final BossBar bar, final Component old, final Component now) {
                connection.send(new ClientboundBossEventPacket.UpdateName(now, id));
            }

            @Override
            public void bossBarColorChanged(final BossBar bar, final BossBar.Color old, final BossBar.Color now) {
                connection.send(new ClientboundBossEventPacket.UpdateStyle(now, bar.overlay(), id));
            }

            @Override
            public void bossBarOverlayChanged(final BossBar bar, final BossBar.Overlay old, final BossBar.Overlay now) {
                connection.send(new ClientboundBossEventPacket.UpdateStyle(bar.color(), now, id));
            }

            @Override
            public void bossBarFlagsChanged(final BossBar ba, final Set<BossBar.Flag> added, final Set<BossBar.Flag> removed) {
                connection.send(new ClientboundBossEventPacket.UpdateProperties(encodeFlags(ba.flags()), id));
            }
        };
        activeBossBars.put(bar, new BossBarEntry(id, listener));
        bar.addListener(listener);
        connection.send(new ClientboundBossEventPacket.Add(bar.name(), bar.progress(), bar.color(),
                bar.overlay(), encodeFlags(bar.flags()), id));
    }

    @Override
    public void hideBossBar(final BossBar bar) {
        final BossBarEntry entry = activeBossBars.remove(bar);
        if (entry == null) return;
        bar.removeListener(entry.listener());
        connection.send(new ClientboundBossEventPacket.Remove(entry.id()));
    }

    public void clearActiveBossBars() {
        for (final Map.Entry<BossBar, BossBarEntry> entry : activeBossBars.entrySet()) {
            entry.getKey().removeListener(entry.getValue().listener());
        }
        activeBossBars.clear();
    }

    @Override
    public InetAddress address() {
        return connection.remoteInetAddress();
    }

    @Override
    public int ping() {
        return connection.ping();
    }

    @Override
    public void sendResourcePacks(final ResourcePackRequest request) {
        connection.sendResourcePacks(request);
    }

    @Override
    public void removeResourcePacks(final UUID id, final UUID... others) {
        connection.removeResourcePacks(id, others);
    }

    @Override
    public void clearResourcePacks() {
        connection.clearResourcePacks();
    }

    @Override
    public void showDialog(final DialogLike dialog) {
        connection.showDialog(dialog);
    }

    @Override
    public void closeDialog() {
        connection.closeDialog();
    }

    @Override
    public void kick(final Component reason) {
        connection.disconnect(reason);
    }

    @Override
    public void transfer(final String host, final int port) {
        Preconditions.checkArgument(host != null, "The host to transfer a player to must not be null");
        Preconditions.checkArgument(port >= 1 && port <= 65535, "The port to transfer a player to must be between 1 and 65535, got %s", port);
        connection.transfer(host, port);
    }

    @Override
    public boolean isTransferred() {
        return connection.transferred();
    }

    @Override
    public void storeCookie(final Key key, final byte[] payload) {
        Preconditions.checkArgument(key != null, "The key of a cookie must not be null");
        Preconditions.checkArgument(payload != null, "The payload of a cookie must not be null");
        Preconditions.checkArgument(payload.length <= MAX_COOKIE_SIZE,
                "A cookie holds at most %s bytes, got %s", MAX_COOKIE_SIZE, payload.length);
        connection.storeCookie(key, payload.clone());
    }

    @Override
    public CompletableFuture<Optional<byte[]>> retrieveCookie(final Key key) {
        Preconditions.checkArgument(key != null, "The key of a cookie must not be null");
        return connection.requestCookie(key);
    }

    @Override
    public void sendPluginMessage(final Key channel, final byte[] data) {
        Preconditions.checkArgument(channel != null, "The channel of a plugin message must not be null");
        Preconditions.checkArgument(data != null, "The data of a plugin message must not be null");
        Preconditions.checkArgument(data.length <= PluginMessenger.MAX_SENT_SIZE,
                "A plugin message holds at most %s bytes, got %s", PluginMessenger.MAX_SENT_SIZE, data.length);
        Preconditions.checkArgument(!PluginChannelRegistry.isReserved(channel),
                "The channel %s is handled by the server", channel.asString());
        connection.sendPluginMessage(channel, data.clone());
    }

    @Override
    public Set<Key> pluginChannels() {
        return connection.pluginChannels();
    }

    @Override
    public Optional<String> clientBrand() {
        return connection.clientBrand();
    }

    @Override
    public GameMode gameMode() {
        return gameMode;
    }

    @Override
    public void setGameMode(final GameMode gameMode) {
        ThreadContexts.checkEntityChange(this, "changing the game mode of a player");
        if (gameMode == this.gameMode) {
            return;
        }
        this.gameMode = gameMode;
        abilities.updateAndGet(current -> withGameModeDefaults(gameMode, current));
        connection.send(new ClientboundGameEventPacket(ClientboundGameEventPacket.CHANGE_GAME_MODE, gameMode.id()));
        connection.send(abilitiesPacket());
        connection.server().players().broadcast(new ClientboundPlayerInfoGameModePacket(uuid(), gameMode.id()));
    }

    @Override
    public @UnmodifiableView Iterable<? extends BossBar> activeBossBars() {
        return Collections.unmodifiableSet(activeBossBars.keySet());
    }

    @Override
    public int selectedSlot() {
        return selectedSlot;
    }

    @Override
    public void setSelectedSlot(final int selectedSlot) {
        ThreadContexts.checkEntityChange(this, "selecting a slot for a player");
        acceptSelectedSlot(selectedSlot);
        connection.send(new ClientboundSetHeldSlotPacket(selectedSlot));
    }

    public void acceptSelectedSlot(final int selectedSlot) {
        if (selectedSlot < 0 || selectedSlot > 8) {
            throw new IllegalArgumentException("slot de hotbar invalide : " + selectedSlot);
        }
        this.selectedSlot = selectedSlot;
    }

    @Override
    public PlayerInput input() {
        return input;
    }

    @Override
    public double eyeHeight() {
        return isSneaking() ? SNEAKING_EYE_HEIGHT : EYE_HEIGHT;
    }

    @Override
    public void setAttributeBase(final TypedKey<Attribute> attribute, final double base) {
        ThreadContexts.checkEntityChange(this, "changing an attribute of a player");
        final int id = attributeId(attribute);
        if (!Double.isFinite(base)) {
            throw new IllegalArgumentException("Attribute base value must be finite: " + base);
        }
        attributeBases.put(attribute, base);
        connection.send(new ClientboundUpdateAttributesPacket(entityId(), List.of(attributeSnapshot(attribute, id))));
    }

    @Override
    public void resetAttributeBase(final TypedKey<Attribute> attribute) {
        ThreadContexts.checkEntityChange(this, "changing an attribute of a player");
        final int id = attributeId(attribute);
        if (attributeBases.remove(attribute) != null) {
            connection.send(new ClientboundUpdateAttributesPacket(entityId(), List.of(attributeSnapshot(attribute, id))));
        }
    }

    @Override
    public OptionalDouble attributeBase(final TypedKey<Attribute> attribute) {
        final Double base = attributeBases.get(attribute);
        return base == null ? OptionalDouble.empty() : OptionalDouble.of(base);
    }

    public void resendAttributeBases() {
        final Set<TypedKey<Attribute>> attributes = new LinkedHashSet<>(attributeBases.keySet());
        attributes.addAll(attributeModifiers.keySet());
        final List<ClientboundUpdateAttributesPacket.Value> values = new ArrayList<>(attributes.size());
        for (final TypedKey<Attribute> attribute : attributes) {
            values.add(attributeSnapshot(attribute, attributeId(attribute)));
        }
        if (!values.isEmpty()) {
            connection.send(new ClientboundUpdateAttributesPacket(entityId(), values));
        }
    }

    private ClientboundUpdateAttributesPacket.Value attributeSnapshot(final TypedKey<Attribute> attribute, final int id) {
        final Map<Key, AttributeModifier> modifiers = attributeModifiers.getOrDefault(attribute, Map.of());
        return ClientboundUpdateAttributesPacket.Value.of(id, baseValue(attribute), modifiers.values());
    }

    private double baseValue(final TypedKey<Attribute> attribute) {
        final Double base = attributeBases.get(attribute);
        return base == null ? PlayerAttributeDefaults.base(attribute) : base;
    }

    /**
     * {@return the value of an attribute: its base, vanilla's default unless a plugin set it, with the
     * modifiers of what the player wears and holds, of their effects and of the equipped enchantments
     * applied the vanilla way}
     *
     * @param attribute the attribute
     */
    @Override
    public double attributeValue(final TypedKey<Attribute> attribute) {
        final Map<Key, AttributeModifier> enchantments = attributeModifiers.get(attribute);
        return CombatAttributes.value(attribute, baseValue(attribute), this, enchantments == null ? Map.of() : enchantments);
    }

    /**
     * {@return the attribute modifiers the equipped enchantments give, by attribute}
     */
    public Map<TypedKey<Attribute>, Map<Key, AttributeModifier>> attributeModifiers() {
        return Map.copyOf(attributeModifiers);
    }

    /**
     * Replaces the attribute modifiers the equipped enchantments give, and tells the client about the
     * attributes that changed.
     *
     * @param modifiers the new modifiers, by attribute
     */
    public void setEnchantmentModifiers(final Map<TypedKey<Attribute>, Map<Key, AttributeModifier>> modifiers) {
        final Set<TypedKey<Attribute>> touched = new LinkedHashSet<>(attributeModifiers.keySet());
        touched.addAll(modifiers.keySet());
        final List<ClientboundUpdateAttributesPacket.Value> values = new ArrayList<>();
        for (final TypedKey<Attribute> attribute : touched) {
            final Map<Key, AttributeModifier> next = modifiers.getOrDefault(attribute, Map.of());
            final Map<Key, AttributeModifier> previous = attributeModifiers.getOrDefault(attribute, Map.of());
            if (next.equals(previous)) {
                continue;
            }
            if (next.isEmpty()) {
                attributeModifiers.remove(attribute);
            } else {
                attributeModifiers.put(attribute, Map.copyOf(next));
            }
            final int id = attributeNetworkId(attribute);
            if (id < 0) {
                LOGGER.debug("Not sending the unknown attribute {} to {}", attribute, name());
                continue;
            }
            values.add(attributeSnapshot(attribute, id));
        }
        if (!values.isEmpty()) {
            connection.send(new ClientboundUpdateAttributesPacket(entityId(), values));
        }
    }

    private int attributeId(final TypedKey<Attribute> attribute) {
        final int id = attributeNetworkId(attribute);
        if (id < 0) {
            throw new IllegalArgumentException("Unknown attribute: " + attribute);
        }
        return id;
    }

    private int attributeNetworkId(final TypedKey<Attribute> attribute) {
        return connection.server().registries().registry(RegistryKey.ATTRIBUTE).networkId(attribute);
    }

    public void setInput(final PlayerInput input) {
        this.input = input;
    }

    @Override
    public void sendSpawnPackets(final ClientConnection viewer) {
        viewer.send(new ClientboundPlayerInfoUpdatePacket(profile(), gameMode().id(), ping()));
        viewer.send(ClientboundAddEntityPacket.of(this));
        viewer.send(new ClientboundRotateHeadPacket(entityId(), location().yaw()));
        viewer.send(ClientboundSetEntityMetadataPacket.of(
                entityId(),
                ClientboundSetEntityMetadataPacket.Entry.ofByte(MD_DISPLAYED_SKIN_PARTS, connection().displayedSkinParts()),
                ClientboundSetEntityMetadataPacket.Entry.ofByte(MD_LIVING_FLAGS, itemUse.flags()),
                ClientboundSetEntityMetadataPacket.Entry.ofFloat(MD_ABSORPTION, absorptionAmount())));
        final Map<EquipmentSlot, ItemStack> worn = new EnumMap<>(EquipmentSlot.class);
        for (final EquipmentSlot slot : SYNCED_EQUIPMENT) {
            final ItemStack stack = equipment(slot);
            if (!stack.isEmpty()) {
                worn.put(slot, stack);
            }
        }
        if (!worn.isEmpty()) {
            viewer.send(new ClientboundSetEquipmentPacket(entityId(), worn));
        }
        sendBurningTo(viewer);
    }

    /**
     * Shows the viewers what this player now wears and holds, if that changed.
     */
    private void syncEquipment() {
        Map<EquipmentSlot, ItemStack> changed = null;
        for (final EquipmentSlot slot : SYNCED_EQUIPMENT) {
            final ItemStack stack = equipment(slot);
            final ItemStack sent = sentEquipment.getOrDefault(slot, ItemStack.EMPTY);
            if (!stack.equals(sent)) {
                if (changed == null) {
                    changed = new EnumMap<>(EquipmentSlot.class);
                }
                changed.put(slot, stack);
                sentEquipment.put(slot, stack);
            }
        }
        if (changed != null) {
            sendToTrackers(new ClientboundSetEquipmentPacket(entityId(), changed));
        }
    }

    /**
     * Restarts the attack cooldown when another item comes into the main hand, and stops using an
     * item that left its hand.
     */
    private void tickHeldItem() {
        final ItemStack held = heldItem();
        if (!held.id().equals(lastMainHand.id())) {
            resetAttackCooldown();
        }
        lastMainHand = held;
        final EquipmentSlot hand = itemUse.hand();
        if (hand != null && !equipment(hand).id().equals(itemUse.item().id())) {
            itemUse.stop();
        }
    }

    @Override
    public CompletableFuture<Boolean> enterConfigurationPhase() {
        return connection.enterConfiguration();
    }

    @Override
    public void updateInventory() {
        containerMenu.sendAllDataToRemote();
    }

    @Override
    public void closeInventory() {
        ThreadContexts.checkEntityChange(this, "closing the window of a player");
        closeContainer(PlayerCloseInventoryEvent.Reason.PLUGIN);
    }

    @Override
    public boolean openInventory(final Container inventory) {
        return openInventoryWindow(inventory, null);
    }

    @Override
    public boolean openInventory(final Container inventory, final Component title) {
        Preconditions.checkArgument(title != null, "The title of the window must not be null");
        return openInventoryWindow(inventory, title);
    }

    /**
     * @param title the title of the window, {@code null} for the usual one
     */
    private boolean openInventoryWindow(final Container inventory, final @Nullable Component title) {
        Preconditions.checkArgument(inventory != null, "The inventory to open must not be null");
        ThreadContexts.checkEntityChange(this, "opening a window for a player");
        return openMenu(InventoryWindows.of(this, inventory, title));
    }

    @Override
    public Optional<Container> openedInventory() {
        final ContainerMenu menu = containerMenu;
        return menu == inventoryMenu ? Optional.empty() : Optional.of(menu.container());
    }

    @Override
    public List<Key> activePostEffects() {
        return connection.postEffects();
    }

    @Override
    public CompletableFuture<Boolean> setActivePostEffects(final SequencedCollection<Key> effects) {
        final List<Key> requested = List.copyOf(effects);
        return modifyPostEffects(PlayerPostEffectsModifyEvent.Cause.API, _ -> requested);
    }

    @Override
    public CompletableFuture<Boolean> activatePostEffect(final Key effect) {
        Objects.requireNonNull(effect, "effect");
        return modifyPostEffects(PlayerPostEffectsModifyEvent.Cause.API,
                current -> Stream.concat(current.stream(), Stream.of(effect)).toList());
    }

    @Override
    public CompletableFuture<Boolean> deactivatePostEffect(final Key effect) {
        Objects.requireNonNull(effect, "effect");
        return modifyPostEffects(PlayerPostEffectsModifyEvent.Cause.API,
                current -> current.stream().filter(active -> !active.equals(effect)).toList());
    }

    @Override
    public CompletableFuture<Boolean> clearActivePostEffects() {
        return modifyPostEffects(PlayerPostEffectsModifyEvent.Cause.API, _ -> List.of());
    }

    public CompletableFuture<Boolean> modifyPostEffects(final PlayerPostEffectsModifyEvent.Cause cause, final UnaryOperator<List<Key>> change) {
        final CompletableFuture<Boolean> result = new CompletableFuture<>();
        final boolean scheduled = execute(() -> {
            try {
                if (isRemoved()) {
                    result.complete(false);
                    return;
                }
                final List<Key> current = connection.postEffects();
                final List<Key> next = List.copyOf(new LinkedHashSet<>(change.apply(current)));
                if (next.equals(current)) {
                    result.complete(false);
                    return;
                }
                final PlayerPostEffectsModifyEvent event = connection.server().events().post(new PlayerPostEffectsModifyEvent(this, cause, current, next));
                if (event.isCancelled()) {
                    result.complete(false);
                    return;
                }
                connection.updatePostEffects(next);
                result.complete(true);
            } catch (final Throwable t) {
                result.completeExceptionally(t);
            }
        });
        if (!scheduled) {
            result.complete(false);
        }
        return result;
    }

    public int nextTeleportId() {
        final int id = lastTeleportId + 1;
        lastTeleportId = id;
        awaitingTeleportId = id;
        return id;
    }

    @Override
    public CompletableFuture<Boolean> teleport(final Location location, final TeleportCause cause) {
        Preconditions.checkArgument(cause != null, "The cause of a teleport must not be null");
        if (isRemoved()) {
            return CompletableFuture.completedFuture(false);
        }
        return connection.teleport(location, cause);
    }

    @Override
    public CompletableFuture<Boolean> relocate(final Location location) {
        if (isRemoved()) {
            return CompletableFuture.completedFuture(false);
        }
        return connection.teleport(location, null);
    }

    public void acceptTeleport(final int id) {
        if (awaitingTeleportId == id) {
            awaitingTeleportId = 0;
        }
    }

    public boolean isAwaitingTeleport() {
        return awaitingTeleportId != 0;
    }

    public DebugSubscriptionState debugSubscriptions() {
        return debugSubscriptions.get();
    }

    public DebugSubscriptionState.Transition updateDebugSubscriptions(final UnaryOperator<DebugSubscriptionState> update) {
        while (true) {
            final DebugSubscriptionState previous = debugSubscriptions.get();
            final DebugSubscriptionState current = update.apply(previous);
            if (debugSubscriptions.compareAndSet(previous, current)) {
                return new DebugSubscriptionState.Transition(previous, current);
            }
        }
    }

    private void tickVoid() {
        final int floor = world() instanceof final ServerWorld serverWorld
                ? serverWorld.minY() - VOID_MARGIN
                : -VOID_MARGIN;
        if (location().y() < floor) {
            damage(DamageSourceFactoryImpl.INSTANCE.outOfWorld(), VOID_DAMAGE);
        }
    }

    /**
     * Past the safe zone of the border of their world, a player takes
     * the damage of the border for each block they stand farther. The border a plugin shows them in
     * its place hurts no one.
     */
    private void tickWorldBorder() {
        if (!(world() instanceof final ServerWorld serverWorld)) {
            return;
        }
        final ServerWorldBorder border = serverWorld.worldBorder();
        final Location at = location();
        final double inside = border.distanceToEdge(at.x(), at.z()) + border.safeZone();
        if (inside >= 0.0) {
            return;
        }
        final double damagePerBlock = border.damagePerBlock();
        if (damagePerBlock > 0.0) {
            damage(DamageSourceFactoryImpl.INSTANCE.outsideBorder(), Math.max(1, (int) Math.floor(-inside * damagePerBlock)));
        }
    }

    /**
     * The server does not otherwise send the shared flags of a player, so the bits it knows of are
     * sent along with the on-fire flag.
     */
    @Override
    protected byte sharedFlags(final boolean onFire) {
        return (byte) (super.sharedFlags(onFire)
                | (isSneaking() ? FLAG_SNEAKING : 0)
                | (isSprinting() ? FLAG_SPRINTING : 0));
    }

    @Override
    protected void sendSharedFlags(final ClientboundSetEntityMetadataPacket packet) {
        super.sendSharedFlags(packet);
        connection.send(packet);
    }

    /**
     * The {@code minecraft:burning_time} attribute, which Fire Protection lowers, scales
     * how long the player burns.
     */
    @Override
    public void igniteForTicks(final int ticks) {
        super.igniteForTicks((int) Math.round(ticks * Math.max(0.0, attributeValue(AttributeKeys.BURNING_TIME))));
    }

    @Override
    protected boolean ticksOwnFire() {
        return true;
    }

    @Override
    protected void onRemoved() {
        super.onRemoved();
        equipmentEnchantments.clear();
        final ServerWorldBorder border = personalBorder.get();
        if (border != null) {
            border.removeViewer(this);
        }
    }

    @Override
    public Optional<WorldBorder> worldBorder() {
        return Optional.ofNullable(personalBorder.get());
    }

    /**
     * {@return the border a plugin shows this player in place of the one of their world}, {@code null}
     * when they see the border of their world
     */
    public @Nullable ServerWorldBorder personalWorldBorder() {
        return personalBorder.get();
    }

    @Override
    public void setWorldBorder(final @Nullable WorldBorder border) {
        final ServerWorldBorder next;
        if (border == null) {
            next = null;
        } else {
            Preconditions.checkArgument(border instanceof final ServerWorldBorder made && !made.isWorldBorder(),
                    "Only a border from WorldManager#createWorldBorder() can be shown to %s in place of the one of their world, not %s",
                    name(), border);
            next = (ServerWorldBorder) border;
        }
        final ServerWorldBorder previous = personalBorder.getAndSet(next);
        if (previous == next) {
            return;
        }
        if (previous != null) {
            previous.removeViewer(this);
        }
        if (next != null) {
            next.addViewer(this);
        }
        if (!isRemoved()) {
            sendWorldBorder();
        }
    }

    /**
     * Sends this player the whole of the border they see: on joining, after a change of world or a
     * respawn, which give the client a border of its own, and when a plugin shows them another one.
     */
    public void sendWorldBorder() {
        final ServerWorldBorder personal = personalBorder.get();
        final ServerWorldBorder seen = personal != null ? personal : ((ServerWorld) world()).worldBorder();
        connection.send(seen.initializePacket());
    }

    private void tickRegeneration(final long currentTick) {
        if (health() >= maxHealth() || currentTick % REGENERATION_INTERVAL_TICKS != 0) {
            return;
        }
        if (!(world() instanceof final ServerWorld serverWorld)
                || !serverWorld.gameRuleValues().getBoolean(GameRuleKeys.NATURAL_HEALTH_REGENERATION)) {
            return;
        }
        heal(REGENERATION_AMOUNT);
    }

    @Override
    public void heal(final float amount) {
        final float before = health();
        super.heal(amount);
        if (health() != before) {
            sendHealth();
        }
    }

    @Override
    public ObjectContents asObjectContents() {
        return this.profile().asObjectContents();
    }

    @Contract("null -> null; !null -> !null")
    public @Nullable Component prepareMessageForSend(final @Nullable Component message) {
        if (message == null) {
            return null;
        }
        final Component resolved = ComponentResolver.resolve(message, this.commandSource());
        return GlobalTranslator.render(resolved, locale());
    }

    private record BossBarEntry(UUID id, BossBar.Listener listener) {
    }

}
