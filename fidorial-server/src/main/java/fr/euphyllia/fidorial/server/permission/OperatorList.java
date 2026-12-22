package fr.euphyllia.fidorial.server.permission;

import com.google.common.base.Preconditions;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import fr.euphyllia.fidorial.server.configuration.exception.InvalidConfigurationException;
import fr.euphyllia.fidorial.server.util.AtomicFiles;
import net.kyori.adventure.text.logger.slf4j.ComponentLogger;

import java.io.IOException;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class OperatorList {

    private static final ComponentLogger LOGGER = ComponentLogger.logger(OperatorList.class);
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();

    private final Path file;
    private final Map<UUID, Entry> operators = new ConcurrentHashMap<>();

    public OperatorList(final Path file) {
        Preconditions.checkArgument(file != null, "The file of the operators must not be null");
        this.file = file;
    }

    public void load() {
        if (!Files.exists(file)) {
            return;
        }
        try (final Reader reader = Files.newBufferedReader(file, StandardCharsets.UTF_8)) {
            final List<Entry> entries = GSON.fromJson(reader, new TypeToken<List<Entry>>() {}.getType());
            operators.clear();
            if (entries != null) {
                for (final Entry entry : entries) {
                    if (entry != null) { // left by a comma after the last one
                        Preconditions.checkArgument(entry.uuid() != null, "The operator %s has no uuid", entry.name());
                        operators.put(entry.uuid(), entry);
                    }
                }
            }
            LOGGER.debug("There are currently {} op", operators.size());
        } catch (final IOException | RuntimeException e) {
            throw InvalidConfigurationException.unreadable(file, e);
        }
    }

    public synchronized void save() {
        final String json = GSON.toJson(new ArrayList<>(operators.values()));
        try {
            AtomicFiles.write(file, json.getBytes(StandardCharsets.UTF_8));
        } catch (final IOException e) {
            LOGGER.error("Unable to save {}", file, e);
        }
    }

    public boolean isOp(final UUID uuid) {
        return operators.containsKey(uuid);
    }

    public boolean setOp(final UUID uuid, final String name, final boolean value) {
        Preconditions.checkArgument(uuid != null, "The UUID of an operator must not be null");
        final boolean changed;
        if (value) {
            changed = operators.putIfAbsent(uuid, new Entry(uuid, name)) == null;
        } else {
            changed = operators.remove(uuid) != null;
        }
        if (changed) {
            save();
        }
        return changed;
    }

    private record Entry(UUID uuid, String name) {
    }
}
