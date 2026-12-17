package fr.euphyllia.fidorial.server.world.storage.datafixers.registry;

import ca.spottedleaf.converter.types.ListType;
import ca.spottedleaf.converter.types.MapType;
import fr.euphyllia.fidorial.server.world.storage.datafixers.DataFixer;
import fr.euphyllia.fidorial.server.world.storage.datafixers.DataFixerType;
import fr.euphyllia.fidorial.server.world.storage.datafixers.util.nbt.NbtMapType;
import net.kyori.adventure.nbt.CompoundBinaryTag;
import net.kyori.adventure.text.logger.slf4j.ComponentLogger;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.function.Supplier;

public final class DataFixersRegistry {

    private static final ComponentLogger LOGGER = ComponentLogger.logger(DataFixersRegistry.class);
    private static final ExecutorService BOOTSTRAP_POOL = Executors.newThreadPerTaskExecutor(Thread.ofVirtual().name("fidorial-datafixer-builder-", 0).factory());

    private static final List<CompletableFuture<DataFixer>> CHAIN = new ArrayList<>();

    private DataFixersRegistry() {
        throw new UnsupportedOperationException("DataFixersRegistry cannot be instantiated.");
    }

    /**
     * Builds all datafixers in order to remove the init overhead during actual world upgrades.
     */
    public static void bootstrap() {
        register("1.21.11", fr.euphyllia.fidorial.server.world.storage.datafixers.minecraft.V1_21_11.DataFixers::buildDataFixers); // for our gamerule API
        register("26.3", fr.euphyllia.fidorial.server.world.storage.datafixers.minecraft.V26_3.DataFixers::buildDataFixers);
        register("fidorial-26.3", fr.euphyllia.fidorial.server.world.storage.datafixers.fidorial.V26_3.DataFixers::buildDataFixers);
        register("26.4", fr.euphyllia.fidorial.server.world.storage.datafixers.minecraft.V26_4.DataFixers::buildDataFixers);
        register("fidorial-26.4", fr.euphyllia.fidorial.server.world.storage.datafixers.fidorial.V26_4.DataFixers::buildDataFixers);
        register("26.4.1", fr.euphyllia.fidorial.server.world.storage.datafixers.minecraft.V26_4_1.DataFixers::buildDataFixers);
    }

    public static int latestDataFixerVersion() {
        int max = 0;
        for (final CompletableFuture<DataFixer> future : CHAIN) {
            max = Math.max(max, future.join().targetDataVersion());
        }
        return max;
    }

    public static @Nullable MapType update(final DataFixerType type, final @Nullable MapType data, final int sourceDataVersion) {
        if (data == null) {
            return null;
        }
        MapType current = data;
        for (final CompletableFuture<DataFixer> future : CHAIN) {
            current = future.join().update(type, current, sourceDataVersion);
        }
        return current;
    }

    public static void updateList(final DataFixerType type, final @Nullable ListType list, final int sourceDataVersion) {
        if (list == null) {
            return;
        }
        for (int i = 0, len = list.size(); i < len; ++i) {
            final MapType element = list.getMap(i, null);
            if (element != null) {
                final MapType updated = update(type, element, sourceDataVersion);
                if (updated != null) {
                    list.setMap(i, updated);
                }
            }
        }
    }

    /**
     * Upgrades a compound carrying its own {@code DataVersion}.
     *
     * @param stamp whether to stamp the updated data with the current {@code DataVersion}
     * @return the upgraded compound, or {@code tag} if already current
     */
    public static CompoundBinaryTag update(final DataFixerType type, final CompoundBinaryTag tag, final boolean stamp) {
        final int source = tag.getInt("DataVersion");
        final int latest = latestDataFixerVersion();
        if (source >= latest || !(update(type, NbtMapType.of(tag), source) instanceof final NbtMapType fixed)) {
            return tag;
        }
        final CompoundBinaryTag result = fixed.toCompound();
        return stamp ? result.putInt("DataVersion", latest) : result;
    }

    private static void register(final String name, final Supplier<DataFixer> builder) {
        final CompletableFuture<DataFixer> future = CompletableFuture.supplyAsync(() -> {
            final long start = System.nanoTime();
            final DataFixer fixer = builder.get();
            LOGGER.debug("{} datafixers built in {}ms (target DataVersion {})",
                    name, (System.nanoTime() - start) / 1_000_000, fixer.targetDataVersion());
            return fixer;
        }, BOOTSTRAP_POOL);
        CHAIN.add(future);
    }
}
