package fr.euphyllia.fidorial.server.moderation;

import com.google.common.base.Preconditions;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import fr.euphyllia.fidorial.server.configuration.exception.InvalidConfigurationException;
import fr.euphyllia.fidorial.server.util.AtomicFiles;
import fr.fidorial.entity.player.profile.PlayerProfile;
import fr.fidorial.moderation.WhitelistManager;
import net.kyori.adventure.text.logger.slf4j.ComponentLogger;
import org.jspecify.annotations.Nullable;

import java.io.IOException;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Stream;

public final class FidorialWhitelist implements WhitelistManager {

    private static final ComponentLogger LOGGER = ComponentLogger.logger(FidorialWhitelist.class);
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();

    private final Path file;
    private final Map<UUID, PlayerProfile> entries = new ConcurrentHashMap<>();
    private volatile boolean enabled;

    public FidorialWhitelist(final Path file) {
        Preconditions.checkArgument(file != null, "The file of the whitelist must not be null");
        this.file = file;
    }

    @Override
    public void load() {
        if (!Files.exists(file)) {
            return;
        }
        final Model model;
        final Map<UUID, PlayerProfile> read = new HashMap<>();
        try (final Reader reader = Files.newBufferedReader(file, StandardCharsets.UTF_8)) {
            model = GSON.fromJson(reader, Model.class);
            if (model != null && model.entries() != null) {
                for (final Entry entry : model.entries()) {
                    if (entry != null) { // left by a comma after the last one
                        final PlayerProfile profile = entry.profile();
                        read.put(profile.uuid(), profile);
                    }
                }
            }
        } catch (final IOException | RuntimeException e) {
            throw InvalidConfigurationException.unreadable(file, e);
        }
        if (model == null) {
            LOGGER.warn("{} is empty: nobody is listed, and the whitelist is {}", file, enabled ? "enabled" : "disabled");
        } else {
            this.enabled = model.enabled();
        }
        entries.clear();
        entries.putAll(read);
        LOGGER.debug("Whitelist {} with {} entries", enabled ? "enabled" : "disabled", entries.size());
    }

    public synchronized void save() {
        final String json = GSON.toJson(new Model(enabled, entries.values().stream().map(Entry::new).toList()));
        try {
            AtomicFiles.write(file, json.getBytes(StandardCharsets.UTF_8));
        } catch (final IOException e) {
            LOGGER.error("Unable to save {}", file, e);
        }
    }

    @Override
    public boolean enabled() {
        return enabled;
    }

    @Override
    public boolean enabled(final boolean enabled) {
        if (this.enabled == enabled) {
            return false;
        }
        this.enabled = enabled;
        save();
        return true;
    }

    @Override
    public boolean contains(final UUID uuid) {
        return entries.containsKey(uuid);
    }

    @Override
    public boolean add(final PlayerProfile profile) {
        Preconditions.checkArgument(profile != null, "The profile passed to WhitelistManager.add() must not be null");

        if (entries.putIfAbsent(profile.uuid(), profile) != null) {
            return false;
        }
        save();
        return true;
    }

    @Override
    public boolean remove(final UUID uuid) {
        Preconditions.checkArgument(uuid != null, "The UUID passed to WhitelistManager.remove() must not be null");
        if (entries.remove(uuid) == null) {
            return false;
        }
        save();
        return true;
    }

    @Override
    public Stream<PlayerProfile> entries() {
        return entries.values().stream()
                .sorted(Comparator.comparing(PlayerProfile::name, String.CASE_INSENSITIVE_ORDER));
    }

    @Override
    public int totalEntries() {
        return entries.size();
    }

    private record Model(boolean enabled, @Nullable List<Entry> entries) {
    }

    /// A player in the file. Whoever adds one by hand leaves its properties out.
    private record Entry(@Nullable UUID uuid, @Nullable String name, @Nullable List<PlayerProfile.Property> properties) {

        private Entry(final PlayerProfile profile) {
            this(profile.uuid(), profile.name(), profile.properties());
        }

        private PlayerProfile profile() {
            Preconditions.checkArgument(uuid != null, "The player %s has no uuid", name);
            Preconditions.checkArgument(name != null, "The player %s has no name", uuid);
            return new PlayerProfile(uuid, name, properties == null ? List.of() : properties);
        }
    }
}
