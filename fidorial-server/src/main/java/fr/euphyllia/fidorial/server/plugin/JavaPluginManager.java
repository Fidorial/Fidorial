package fr.euphyllia.fidorial.server.plugin;

import com.google.common.base.Preconditions;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.inject.CreationException;
import fr.euphyllia.fidorial.bootstrap.Artifact;
import fr.euphyllia.fidorial.bootstrap.BootstrapException;
import fr.euphyllia.fidorial.server.events.SimpleEventBus;
import fr.euphyllia.fidorial.server.network.messaging.PluginChannelRegistry;
import fr.euphyllia.fidorial.server.registry.RegistryModule;
import fr.fidorial.Server;
import fr.fidorial.permission.PermissionDefinition;
import fr.fidorial.permission.PermissionNode;
import fr.fidorial.permission.PermissionRegistry;
import fr.fidorial.plugin.Plugin;
import fr.fidorial.plugin.PluginManager;
import fr.fidorial.plugin.PluginMeta;
import fr.fidorial.service.ServiceRegistry;
import net.kyori.adventure.text.logger.slf4j.ComponentLogger;
import org.jspecify.annotations.Nullable;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URL;
import java.net.URLClassLoader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.jar.JarFile;
import java.util.stream.Stream;
import java.util.zip.ZipEntry;

public final class JavaPluginManager implements PluginManager, AutoCloseable {

    private static final ComponentLogger LOGGER = ComponentLogger.logger(JavaPluginManager.class);
    private static final String DESCRIPTOR = "fidorial.json";
    private static final Gson GSON = new Gson();

    private final Server server;
    private final SimpleEventBus events;
    private final ServiceRegistry services;
    private final PluginChannelRegistry messaging;
    private final Path pluginsFolder;

    private final Map<String, Loaded> plugins = new LinkedHashMap<>();
    private final List<PluginFailure.Status> failed = new CopyOnWriteArrayList<>();

    private final RegistryModule registries;
    private final PermissionRegistry permissions;
    private final Map<String, List<PermissionNode>> declaredByPlugin = new ConcurrentHashMap<>();

    public JavaPluginManager(
            final Server server,
            final SimpleEventBus events,
            final ServiceRegistry services,
            final RegistryModule registries,
            final PluginChannelRegistry messaging,
            final Path pluginsFolder
    ) {
        this.server = server;
        this.events = events;
        this.services = services;
        this.messaging = messaging;
        this.registries = registries;
        this.permissions = registries.permissions();
        this.pluginsFolder = pluginsFolder;
    }

    private static void closeQuietly(@Nullable final URLClassLoader classLoader) {
        if (classLoader == null) {
            return;
        }
        try {
            classLoader.close();
        } catch (final IOException ignored) {
            // nothing to do: this plugin was being discarded anyway
        }
    }

    public void loadAll() throws IOException {
        Files.createDirectories(pluginsFolder);
        final List<Candidate> candidates = new ArrayList<>();
        try (final Stream<Path> jars = Files.list(pluginsFolder)) {
            for (final Path jar : jars.filter(p -> p.toString().endsWith(".jar")).toList()) {
                readCandidate(jar).ifPresent(candidates::add);
            }
        }
        for (final Candidate candidate : sortByDependencies(candidates)) {
            instantiate(candidate);
        }
        LOGGER.info("{} plugin(s) loaded", plugins.size());
    }

    public void enableAll() {
        final Iterator<Loaded> it = plugins.values().iterator();
        while (it.hasNext()) {
            final Loaded loaded = it.next();
            try {
                events.withOwner(loaded.plugin, () -> {
                    loaded.plugin.onEnable();
                    loaded.lifecycle.enable();
                });
                loaded.enabled = true;
                LOGGER.info("Plugin enabled: {} v{}", loaded.meta.name(), loaded.meta.version());
            } catch (final Throwable t) {
                LOGGER.error("Could not enable {}, rolling it back", loaded.meta.id(), t);
                recordFailure(loaded.meta, PluginFailure.of(PluginFailure.Phase.ENABLE, t));

                teardown(loaded.plugin, loaded.meta.id(), loaded.lifecycle, loaded.context);
                it.remove();
                closeQuietly(loaded.classLoader);
            }
        }
    }

    public void disableAll() {
        final List<Loaded> reversed = new ArrayList<>(plugins.values());
        for (int i = reversed.size() - 1; i >= 0; i--) {
            final Loaded loaded = reversed.get(i);
            if (!loaded.enabled) {
                continue;
            }
            try {
                loaded.lifecycle.disable();
                loaded.plugin.onDisable();
            } catch (final Throwable t) {
                LOGGER.error("Error during onDisable of {}", loaded.meta.id(), t);
            } finally {
                loaded.enabled = false;
                events.unsubscribeAll(loaded.plugin);
                services.unregisterAll(loaded.plugin);
                messaging.unregisterAll(loaded.plugin);
                registries.unregisterAll(loaded.plugin);
                removePluginPermissions(loaded.meta.id());
            }
        }
    }

    @Override
    public Collection<PluginMeta> loaded() {
        final List<PluginMeta> list = new ArrayList<>();
        for (final Loaded l : plugins.values()) {
            final PluginMeta meta = l.meta;
            list.add(meta);
        }
        return list;
    }

    @Override
    public Optional<Plugin> plugin(final String id) {
        final Loaded loaded = plugins.get(id);
        return loaded == null ? Optional.empty() : Optional.of(loaded.plugin);
    }

    @Override
    public boolean isEnabled(final String id) {
        final Loaded loaded = plugins.get(id);
        return loaded != null && loaded.enabled;
    }

    /**
     * {@return every plugin found at startup, enabled or not, with the reason of each failure, sorted by name}
     */
    public List<PluginFailure.Status> statuses() {
        final List<PluginFailure.Status> statuses = new ArrayList<>();
        for (final Loaded loaded : new ArrayList<>(plugins.values())) {
            final PluginMeta meta = loaded.meta;
            statuses.add(new PluginFailure.Status(
                    meta.id(), meta.name(), meta.version(), meta.authors(), loaded.enabled, null));
        }
        statuses.addAll(failed);
        statuses.sort(Comparator.comparing(PluginFailure.Status::name, String.CASE_INSENSITIVE_ORDER));
        return statuses;
    }

    private void recordFailure(final PluginMeta meta, final PluginFailure failure) {
        failed.add(new PluginFailure.Status(meta.id(), meta.name(), meta.version(), meta.authors(), false, failure));
    }

    private void recordFailure(final Path jar, final PluginFailure failure) {
        final String file = String.valueOf(jar.getFileName());
        failed.add(new PluginFailure.Status(file, file, null, List.of(), false, failure));
    }

    @Override
    public void close() {
        disableAll();
        for (final Loaded loaded : plugins.values()) {
            try {
                loaded.context.close();
            } catch (final Exception e) {
                LOGGER.warn("Unable to close the plugin context for {}", loaded.meta.id(), e);
            }
            try {
                loaded.classLoader.close();
            } catch (final IOException e) {
                LOGGER.warn("Unable to close the classloader for {}", loaded.meta.id(), e);
            }
        }
        plugins.clear();
    }

    private void registerDescriptorPermissions(final PluginMeta meta) {
        if (meta.permissions().isEmpty()) {
            return;
        }
        final List<PermissionDefinition> definitions = new ArrayList<>();
        final List<PermissionNode> nodes = new ArrayList<>();
        for (final Map.Entry<String, PluginMeta.PermissionEntry> entry : meta.permissions().entrySet()) {
            try {
                final PermissionNode node = PermissionNode.of(entry.getKey());
                final PluginMeta.PermissionEntry declaration = entry.getValue();
                definitions.add(new PermissionDefinition(
                        node,
                        declaration.description(),
                        declaration.regular(),
                        declaration.operator()));
                nodes.add(node);
            } catch (final IllegalArgumentException e) {
                LOGGER.error("Invalid permission '{}' declared by plugin {}", entry.getKey(), meta.id(), e);
            }
        }
        if (!definitions.isEmpty()) {
            permissions.defineAll(definitions);
            declaredByPlugin.put(meta.id(), List.copyOf(nodes));
        }
    }

    private void removePluginPermissions(final String pluginId) {
        final List<PermissionNode> nodes = declaredByPlugin.remove(pluginId);
        if (nodes != null) {
            nodes.forEach(permissions::undefine);
        }
    }

    private Optional<Candidate> readCandidate(final Path jar) {
        PluginClassLoader classLoader = null;
        try (final JarFile archive = new JarFile(jar.toFile())) {
            final ZipEntry descriptor = archive.getEntry(DESCRIPTOR);
            if (descriptor == null) {
                LOGGER.warn("{} ignored: no {} at the root", jar.getFileName(), DESCRIPTOR);
                return Optional.empty();
            }

            final PluginMeta meta;
            try (final InputStream in = archive.getInputStream(descriptor)) {
                Preconditions.checkState(in != null, "%s lists %s but cannot read it", jar, DESCRIPTOR);
                meta = GSON.fromJson(new InputStreamReader(in, StandardCharsets.UTF_8), PluginMeta.class);
            }
            if (meta == null) {
                throw new JsonSyntaxException(DESCRIPTOR + " is empty");
            }

            final List<Artifact> libraries = PluginLibraries.declared(archive);
            final List<Path> resolved = PluginLibraries.resolve(meta.id(), libraries, meta.repositories());

            final List<URL> urls = new ArrayList<>(resolved.size() + 1);
            urls.add(jar.toUri().toURL());
            for (final Path library : resolved) {
                urls.add(library.toUri().toURL());
            }

            final ClassLoader parent = getClass().getClassLoader();
            Preconditions.checkState(parent != null, "The server must not be loaded by the bootstrap class loader");
            classLoader = new PluginClassLoader(
                    meta.id(),
                    urls.toArray(new URL[0]),
                    parent,
                    ApiPackages.get());
            return Optional.of(new Candidate(meta, jar, classLoader));
        } catch (final JsonSyntaxException | NullPointerException | IllegalArgumentException e) {
            LOGGER.error("{} ignored: invalid {}", jar.getFileName(), DESCRIPTOR, e);
            recordFailure(jar, PluginFailure.of(PluginFailure.Phase.DESCRIPTOR, e));
        } catch (final BootstrapException e) {
            LOGGER.error("{} ignored: {}", jar.getFileName(), e.getMessage());
            recordFailure(jar, PluginFailure.of(PluginFailure.Phase.LIBRARIES, e));
        } catch (final IOException e) {
            LOGGER.error("{} is unreadable", jar.getFileName(), e);
            recordFailure(jar, PluginFailure.of(PluginFailure.Phase.DESCRIPTOR, e));
        }
        closeQuietly(classLoader);
        return Optional.empty();
    }

    private void instantiate(final Candidate candidate) {
        final PluginMeta meta = candidate.meta;
        SimplePluginContext context = null;
        Plugin plugin = null;
        ComponentLifecycle lifecycle = null;
        try {
            linkDependencies(candidate);
            final Class<?> mainClass = Class.forName(meta.main(), true, candidate.classLoader);
            if (!Plugin.class.isAssignableFrom(mainClass)) {
                LOGGER.error("{} ignored: {} does not implement Plugin", meta.id(), meta.main());
                recordFailure(meta, PluginFailure.of(PluginFailure.Phase.LOAD,
                        meta.main() + " does not implement " + Plugin.class.getName()));
                candidate.classLoader.close();
                return;
            }
            final List<ComponentType> components = ComponentValidator.validate(meta, candidate.classLoader);
            plugin = (Plugin) mainClass.getDeclaredConstructor().newInstance();
            context = new SimplePluginContext(
                    meta, server, events, services, messaging.scopedTo(plugin),
                    pluginsFolder.resolve(meta.id()), candidate.jarPath());
            registerDescriptorPermissions(meta);
            lifecycle = new ComponentLifecycle(meta.id(), components);

            final Plugin finalPlugin = plugin;
            final SimplePluginContext finalContext = context;
            final ComponentLifecycle finalLifecycle = lifecycle;
            events.withOwner(plugin, () -> {
                finalPlugin.onLoad(finalContext);
                if (!components.isEmpty()) {
                    PluginInjectionModule.createObjects(finalPlugin, components, finalContext, finalLifecycle);
                }
                finalLifecycle.load();
            });

            plugins.put(meta.id(), new Loaded(meta, plugin, lifecycle, context, candidate.classLoader));
            return;
        } catch (final CreationException e) {
            LOGGER.error("Unable to load {}: failed to create its components", meta.id(), e);
            recordFailure(meta, PluginFailure.ofInjection(PluginFailure.Phase.COMPONENTS, e));
        } catch (final ComponentDeclarationException e) {
            LOGGER.error("Unable to load {}: {}", meta.id(), e.getMessage());
            recordFailure(meta, PluginFailure.of(PluginFailure.Phase.COMPONENTS, e));
        } catch (final Throwable t) {
            LOGGER.error("Unable to load {}", meta.id(), t);
            recordFailure(meta, PluginFailure.of(PluginFailure.Phase.LOAD, t));
        }

        if (plugin != null) {
            teardown(plugin, meta.id(), lifecycle, context);
        } else {
            removePluginPermissions(meta.id());
            if (context != null) {
                context.close();
            }
        }
        closeQuietly(candidate.classLoader);
    }

    /**
     * Gives a plugin access to the classes of the plugins it depends on. They are instantiated before
     * it, since {@link #sortByDependencies(List)} orders every plugin after its dependencies.
     */
    private void linkDependencies(final Candidate candidate) {
        if (!(candidate.classLoader instanceof final PluginClassLoader loader)) {
            return;
        }
        for (final String dependency : candidate.meta.depends()) {
            final Loaded loaded = plugins.get(dependency);
            if (loaded == null) {
                LOGGER.warn("{} depends on '{}', which failed to load: its classes will not be visible",
                        candidate.meta.id(), dependency);
            } else if (loaded.classLoader instanceof final PluginClassLoader dependencyLoader) {
                loader.addDependency(dependencyLoader);
            }
        }
    }

    private void teardown(
            final Plugin plugin,
            final String pluginId,
            final @Nullable ComponentLifecycle lifecycle,
            final @Nullable SimplePluginContext context
    ) {
        if (lifecycle != null) {
            try {
                lifecycle.disable();
            } catch (final Throwable t) {
                LOGGER.error("Error while disabling components of {}; resources may have leaked", pluginId, t);
            }
        }
        try {
            plugin.onDisable();
        } catch (final Throwable t) {
            LOGGER.error("Error during rollback onDisable of {}; resources may have leaked", pluginId, t);
        }
        events.unsubscribeAll(plugin);
        services.unregisterAll(plugin);
        messaging.unregisterAll(plugin);
        registries.unregisterAll(plugin);
        removePluginPermissions(pluginId);
        if (context != null) {
            try {
                context.close();
            } catch (final Exception e) {
                LOGGER.warn("Unable to close the plugin context for {}", pluginId, e);
            }
        }
    }

    private List<Candidate> sortByDependencies(final List<Candidate> candidates) {
        final Map<String, Candidate> byId = new HashMap<>();
        for (final Candidate candidate : candidates) {
            if (byId.putIfAbsent(candidate.meta.id(), candidate) != null) {
                LOGGER.error("Two plugins declare the ID '{}'; the second one is ignored.", candidate.meta.id());
                recordFailure(candidate.jarPath(), PluginFailure.of(PluginFailure.Phase.DEPENDENCY,
                        "The ID '" + candidate.meta.id() + "' is already used by "
                                + byId.get(candidate.meta.id()).jarPath().getFileName()));
                closeQuietly(candidate.classLoader);
            }
        }

        final List<Candidate> ordered = new ArrayList<>();
        final Set<String> done = new HashSet<>();
        final Set<String> visiting = new HashSet<>();
        final Set<String> rejected = new HashSet<>();
        for (final Candidate candidate : byId.values()) {
            visit(candidate, byId, done, visiting, rejected, ordered);
        }

        final Set<String> kept = new HashSet<>();
        for (final Candidate candidate : ordered) {
            kept.add(candidate.meta().id());
        }
        for (final Candidate candidate : byId.values()) {
            if (!kept.contains(candidate.meta().id())) {
                closeQuietly(candidate.classLoader());
            }
        }

        return ordered;
    }

    /**
     * Orders a plugin after its dependencies.
     *
     * @return {@code true} if the plugin was kept, {@code false} if it was rejected
     */
    private boolean visit(
            final Candidate candidate,
            final Map<String, Candidate> byId,
            final Set<String> done,
            final Set<String> visiting,
            final Set<String> rejected,
            final List<Candidate> ordered
    ) {
        final String id = candidate.meta.id();
        if (done.contains(id)) {
            return true;
        }
        if (rejected.contains(id)) {
            return false;
        }
        if (!visiting.add(id)) {
            LOGGER.error("Cyclic dependency detected around '{}', plugin ignored", id);
            return false;
        }
        for (final String dependency : candidate.meta.depends()) {
            final Candidate resolved = byId.get(dependency);
            final String reason;
            if (resolved == null) {
                LOGGER.error("{} ignored: dependency '{}' not found", id, dependency);
                reason = "Dependency '" + dependency + "' not found";
            } else if (!visit(resolved, byId, done, visiting, rejected, ordered)) {
                LOGGER.error("{} ignored: dependency '{}' could not be loaded", id, dependency);
                reason = visiting.contains(dependency)
                        ? "Cyclic dependency with '" + dependency + "'"
                        : "Dependency '" + dependency + "' could not be loaded";
            } else {
                continue;
            }
            visiting.remove(id);
            rejected.add(id);
            recordFailure(candidate.meta, PluginFailure.of(PluginFailure.Phase.DEPENDENCY, reason));
            return false;
        }
        visiting.remove(id);
        if (done.add(id)) {
            ordered.add(candidate);
        }
        return true;
    }

    private record Candidate(PluginMeta meta, Path jarPath, URLClassLoader classLoader) {
    }

    private static final class Loaded {
        final PluginMeta meta;
        final Plugin plugin;
        final ComponentLifecycle lifecycle;
        final SimplePluginContext context;
        final URLClassLoader classLoader;
        boolean enabled;

        Loaded(
                final PluginMeta meta,
                final Plugin plugin,
                final ComponentLifecycle lifecycle,
                final SimplePluginContext context,
                final URLClassLoader classLoader
        ) {
            this.meta = meta;
            this.plugin = plugin;
            this.lifecycle = lifecycle;
            this.context = context;
            this.classLoader = classLoader;
        }
    }
}
