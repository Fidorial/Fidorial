package fr.euphyllia.fidorial.server.world.entity;

import fr.euphyllia.fidorial.server.VersionConstants;
import fr.euphyllia.fidorial.server.codecs.container.ContainerCodecs;
import fr.euphyllia.fidorial.server.entity.AbstractEntity;
import fr.euphyllia.fidorial.server.entity.EntityTypes;
import fr.euphyllia.fidorial.server.entity.item.ServerExperienceOrb;
import fr.euphyllia.fidorial.server.entity.item.ServerItemEntity;
import fr.euphyllia.fidorial.server.entity.mob.AbstractMob;
import fr.euphyllia.fidorial.server.entity.mob.AbstractPathfinderMob;
import fr.euphyllia.fidorial.server.entity.mob.MobFactories;
import fr.euphyllia.fidorial.server.entity.mob.PluginMob;
import fr.fidorial.entity.EntityType;
import fr.fidorial.entity.LivingEntity;
import fr.fidorial.item.ItemStack;
import fr.fidorial.math.Location;
import fr.fidorial.registry.RegistryKey;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.world.World;
import net.kyori.adventure.nbt.BinaryTag;
import net.kyori.adventure.nbt.CompoundBinaryTag;
import net.kyori.adventure.nbt.ListBinaryTag;
import net.kyori.adventure.text.logger.slf4j.ComponentLogger;
import org.jspecify.annotations.Nullable;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.UUID;
import java.util.function.IntSupplier;

import static fr.euphyllia.fidorial.server.world.storage.util.BinaryTags.doubleAt;
import static fr.euphyllia.fidorial.server.world.storage.util.BinaryTags.doubleList;
import static fr.euphyllia.fidorial.server.world.storage.util.BinaryTags.floatAt;
import static fr.euphyllia.fidorial.server.world.storage.util.BinaryTags.floatList;

public class AnvilEntitySerializer {

    private static final ComponentLogger LOGGER = ComponentLogger.logger(AnvilEntitySerializer.class);

    /// The age vanilla saves for an item that never despawns.
    private static final short UNLIMITED_ITEM_AGE = Short.MIN_VALUE;

    /// How many game ticks the entity still waits before a portal takes it.
    private static final String PORTAL_COOLDOWN = "PortalCooldown";

    /// The name of the fall distance before 1.21.5, under which the server used to save it.
    private static final String OLD_FALL_DISTANCE = "FallDistance";

    private final int dataVersion;

    public AnvilEntitySerializer() {
        this(VersionConstants.DATA_VERSION);
    }

    public AnvilEntitySerializer(final int dataVersion) {
        this.dataVersion = dataVersion;
    }

    public static boolean isPersistable(final AbstractEntity entity) {
        if (entity instanceof ServerItemEntity || entity instanceof ServerExperienceOrb) {
            return !entity.isRemoved();
        }
        if (!(entity instanceof AbstractMob) || entity.isRemoved()) {
            return false;
        }
        return !(entity instanceof final PluginMob plugin) || plugin.isPersistent();
    }

    private static void writeItemEntity(final CompoundBinaryTag.Builder c, final ServerItemEntity item) {
        try {
            c.put("Item", ContainerCodecs.writeItem(item.item()));
        } catch (final IOException exception) {
            LOGGER.warn("Unable to save the stack {} of the item entity {}", item.item(), item.uuid(), exception);
        }
        c.putShort("Age", item.hasUnlimitedLifetime() ? UNLIMITED_ITEM_AGE : (short) Math.min(item.age(), Short.MAX_VALUE));
        c.putShort("PickupDelay", (short) item.pickupDelay());
        c.putShort("Health", (short) 5);
        final UUID owner = item.owner();
        if (owner != null) {
            c.putIntArray("Owner", uuidToInts(owner));
        }
        final UUID thrower = item.thrower();
        if (thrower != null) {
            c.putIntArray("Thrower", uuidToInts(thrower));
        }
    }

    private static @Nullable ServerItemEntity readItemEntity(final CompoundBinaryTag c, final Location location,
                                                             final IntSupplier idAllocator) {
        final BinaryTag itemTag = c.get("Item");
        if (itemTag == null) {
            return null;
        }
        final ItemStack stack = ContainerCodecs.readItem(itemTag).orElse(ItemStack.EMPTY);
        if (stack.isEmpty()) {
            return null;
        }
        final int[] uuid = c.getIntArray("UUID");
        final ServerItemEntity item = uuid.length == 4
                ? new ServerItemEntity(idAllocator.getAsInt(), uuidFromInts(uuid), location, stack)
                : new ServerItemEntity(idAllocator.getAsInt(), location, stack);

        final short age = c.getShort("Age");
        if (age == UNLIMITED_ITEM_AGE) {
            item.setUnlimitedLifetime(true);
        } else {
            item.setAge(age);
        }
        item.setPickupDelay(c.getShort("PickupDelay"));
        final int[] owner = c.getIntArray("Owner");
        if (owner.length == 4) {
            item.setOwner(uuidFromInts(owner));
        }
        final int[] thrower = c.getIntArray("Thrower");
        if (thrower.length == 4) {
            item.setThrower(uuidFromInts(thrower));
        }
        final ListBinaryTag motion = c.getList("Motion");
        if (motion.size() == 3) {
            item.setVelocity(doubleAt(motion, 0), doubleAt(motion, 1), doubleAt(motion, 2));
        }
        item.setOnGround(c.getBoolean("OnGround"));
        return item;
    }

    private static ServerExperienceOrb readExperienceOrb(final CompoundBinaryTag c, final Location location,
                                                         final IntSupplier idAllocator) {
        final int[] uuid = c.getIntArray("UUID");
        final int value = Math.max(0, c.getShort("Value", (short) 0));
        final ServerExperienceOrb orb = uuid.length == 4
                ? new ServerExperienceOrb(idAllocator.getAsInt(), uuidFromInts(uuid), location, value)
                : new ServerExperienceOrb(idAllocator.getAsInt(), location, value);
        orb.setHealth(c.getShort("Health", (short) 5));
        orb.setAge(c.getShort("Age", (short) 0));
        orb.setCount(c.getInt("Count", 1));
        final ListBinaryTag motion = c.getList("Motion");
        if (motion.size() == 3) {
            orb.setVelocity(doubleAt(motion, 0), doubleAt(motion, 1), doubleAt(motion, 2));
        }
        orb.setOnGround(c.getBoolean("OnGround"));
        return orb;
    }

    public static int[] uuidToInts(final UUID uuid) {
        final long msb = uuid.getMostSignificantBits();
        final long lsb = uuid.getLeastSignificantBits();
        return new int[]{(int) (msb >> 32), (int) msb, (int) (lsb >> 32), (int) lsb};
    }

    public static UUID uuidFromInts(final int[] ints) {
        final long msb = ((long) ints[0] << 32) | (ints[1] & 0xFFFFFFFFL);
        final long lsb = ((long) ints[2] << 32) | (ints[3] & 0xFFFFFFFFL);
        return new UUID(msb, lsb);
    }

    /// {@return the data of the entities of a chunk}
    ///
    /// @param unread the data of those that could not be read, see [ChunkEntities]
    public CompoundBinaryTag toChunkNbt(final int chunkX, final int chunkZ, final Collection<? extends AbstractEntity> entities,
                                        final Collection<CompoundBinaryTag> unread) {
        final CompoundBinaryTag.Builder root = CompoundBinaryTag.builder();
        root.putInt("DataVersion", dataVersion);
        root.putIntArray("Position", new int[]{chunkX, chunkZ});

        final ListBinaryTag.Builder<BinaryTag> entitiesTag = ListBinaryTag.builder();
        for (final AbstractEntity entity : entities) {
            if (isPersistable(entity)) {
                final CompoundBinaryTag nbt = toNbt(entity);
                if (entity instanceof ServerItemEntity && !nbt.keySet().contains("Item")) {
                    continue; // its stack could not be written: better lost than saved broken
                }
                entitiesTag.add(nbt);
            }
        }
        entitiesTag.add(unread);
        root.put("Entities", entitiesTag.build());
        return root.build();
    }

    public CompoundBinaryTag toNbt(final AbstractEntity entity) {
        return UnmanagedData.merge(entity.unmanagedData(), managedData(entity));
    }

    private CompoundBinaryTag managedData(final AbstractEntity entity) {
        final CompoundBinaryTag.Builder c = CompoundBinaryTag.builder();
        c.putString("id", entity.type().key().key().asString());
        c.putIntArray("UUID", uuidToInts(entity.uuid()));

        final Location loc = entity.location();
        c.put("Pos", doubleList(loc.x(), loc.y(), loc.z()));

        switch (entity) {
            case final AbstractPathfinderMob mob -> {
                c.put("Motion", doubleList(mob.velocityX(), mob.velocityY(), mob.velocityZ()));
                c.putBoolean("OnGround", mob.onGround());
            }
            case final ServerItemEntity item -> {
                c.put("Motion", doubleList(item.velocityX(), item.velocityY(), item.velocityZ()));
                c.putBoolean("OnGround", item.onGround());
            }
            case final ServerExperienceOrb orb -> {
                c.put("Motion", doubleList(orb.velocityX(), orb.velocityY(), orb.velocityZ()));
                c.putBoolean("OnGround", orb.onGround());
            }
            default -> {
                c.put("Motion", doubleList(0.0, 0.0, 0.0));
                c.putBoolean("OnGround", false);
            }
        }
        c.put("Rotation", floatList(loc.yaw(), loc.pitch()));

        c.putDouble("fall_distance", 0.0);
        c.putShort("Fire", (short) -20);
        c.putShort("Air", (short) 300);
        c.putInt(PORTAL_COOLDOWN, entity.portalCooldown());

        if (entity instanceof final LivingEntity living) {
            c.putFloat("Health", living.health());
        }
        if (entity instanceof final ServerItemEntity item) {
            writeItemEntity(c, item);
        }
        if (entity instanceof final ServerExperienceOrb orb) {
            c.putShort("Health", (short) orb.health());
            c.putShort("Age", (short) orb.age());
            c.putShort("Value", (short) orb.value());
            c.putInt("Count", orb.count());
        }
        if (entity instanceof final AbstractMob mob) {
            mob.saveAdditional(c);
        }
        return c.build();
    }

    /// The entities of a chunk.
    ///
    /// @param read   those that can be read
    /// @param unread the data of the others, not valid or of a type the server does not have: saved again as it is, so
    ///               that they are not lost
    public record ChunkEntities(List<AbstractEntity> read, List<CompoundBinaryTag> unread) {
    }

    /// Reads the entities of a chunk, each on its own: one that cannot be read does not cost the others.
    public ChunkEntities fromChunkNbt(final CompoundBinaryTag root, final World world, final IntSupplier idAllocator) {
        final List<AbstractEntity> read = new ArrayList<>();
        final List<CompoundBinaryTag> unread = new ArrayList<>();
        for (final BinaryTag tag : root.getList("Entities")) {
            if (tag instanceof final CompoundBinaryTag entry) {
                final AbstractEntity entity = fromNbtOrNull(entry, world, idAllocator);
                if (entity != null) {
                    read.add(entity);
                } else {
                    unread.add(entry);
                }
            }
        }
        return new ChunkEntities(read, List.copyOf(unread));
    }

    private @Nullable AbstractEntity fromNbtOrNull(final CompoundBinaryTag c, final World world, final IntSupplier idAllocator) {
        try {
            return fromNbt(c, world, idAllocator);
        } catch (final RuntimeException invalid) {
            final ListBinaryTag pos = c.getList("Pos");
            LOGGER.error("Failed to load the entity {} at {}, {}, {} in {}: it is left out, its data stays saved",
                    c.getString("id"), doubleAt(pos, 0), doubleAt(pos, 1), doubleAt(pos, 2), world.key(), invalid);
            return null;
        }
    }

    @SuppressWarnings("PatternValidation")
    public @Nullable AbstractEntity fromNbt(final CompoundBinaryTag c, final World world, final IntSupplier idAllocator) {
        final String id = c.getString("id");
        if (id.isEmpty()) {
            return null;
        }

        final EntityType type = EntityTypes.get(TypedKey.withRegistry(RegistryKey.ENTITY_TYPE, id));
        if (type == null
                || (type != EntityTypes.ITEM && type != EntityTypes.EXPERIENCE_ORB && !MobFactories.isMob(type))) {
            return null;
        }

        final ListBinaryTag pos = c.getList("Pos");
        final ListBinaryTag rot = c.getList("Rotation");
        final double x = doubleAt(pos, 0);
        final double y = doubleAt(pos, 1);
        final double z = doubleAt(pos, 2);
        final float yaw = floatAt(rot, 0);
        final float pitch = floatAt(rot, 1);
        final Location location = Location.of(world, x, y, z, yaw, pitch);

        final AbstractEntity entity;
        if (type == EntityTypes.ITEM) {
            entity = readItemEntity(c, location, idAllocator);
        } else if (type == EntityTypes.EXPERIENCE_ORB) {
            entity = readExperienceOrb(c, location, idAllocator);
        } else {
            entity = readMob(c, type, location, idAllocator);
        }
        if (entity != null) {
            entity.setPortalCooldown(Math.max(0, c.getInt(PORTAL_COOLDOWN, 0)));
            entity.setUnmanagedData(UnmanagedData.of(c.remove(OLD_FALL_DISTANCE), managedData(entity)));
        }
        return entity;
    }

    private static AbstractMob readMob(final CompoundBinaryTag c, final EntityType type, final Location location,
                                       final IntSupplier idAllocator) {
        final AbstractMob mob = MobFactories.create(type, idAllocator.getAsInt(), location);

        final int[] uuid = c.getIntArray("UUID");
        if (uuid.length == 4) {
            mob.restoreUuid(uuidFromInts(uuid));
        }

        if (c.contains("Health")) {
            final float health = c.getFloat("Health");
            if (health > 0f) {
                mob.setHealth(health);
            }
        }

        if (mob instanceof final AbstractPathfinderMob pathfinder) {
            final ListBinaryTag motion = c.getList("Motion");
            if (motion.size() == 3) {
                pathfinder.setVelocity(doubleAt(motion, 0), doubleAt(motion, 1), doubleAt(motion, 2));
            }
            if (c.contains("OnGround")) {
                pathfinder.setOnGround(c.getBoolean("OnGround"));
            }
        }
        mob.loadAdditional(c);
        return mob;
    }
}
