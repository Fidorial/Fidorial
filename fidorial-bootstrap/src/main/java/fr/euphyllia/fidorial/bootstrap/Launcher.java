package fr.euphyllia.fidorial.bootstrap;

import java.lang.module.Configuration;
import java.lang.module.FindException;
import java.lang.module.ModuleDescriptor;
import java.lang.module.ModuleFinder;
import java.lang.module.ModuleReference;
import java.lang.module.ResolutionException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

final class Launcher {

    private Launcher() {
    }

    static void launch(final List<Path> modulePath, final String mainModule, final Set<String> readAutomatic, final String[] args) throws Exception {
        for (final Path entry : modulePath) {
            if (!Files.isRegularFile(entry)) {
                throw new BootstrapException("module path entry vanished: " + entry);
            }
        }

        final ModuleLayer parent = ModuleLayer.boot();
        final ModuleFinder finder = ModuleFinder.of(modulePath.toArray(Path[]::new));
        final Configuration configuration;
        try {
            final Set<String> roots = finder.findAll().stream()
                    .map(ModuleReference::descriptor)
                    .map(ModuleDescriptor::name)
                    .collect(Collectors.toSet());
            configuration = Configuration.resolve(ModuleFinder.of(), List.of(parent.configuration()), finder, roots);
        } catch (final FindException | ResolutionException e) {
            throw new BootstrapException("cannot resolve the server modules", e);
        }

        final ModuleLayer.Controller controller = ModuleLayer.defineModulesWithOneLoader(
                configuration, List.of(parent), ClassLoader.getPlatformClassLoader());
        final ModuleLayer layer = controller.layer();

        final Module server = layer.findModule(mainModule)
                .orElseThrow(() -> new BootstrapException("the server module " + mainModule + " is missing"));

        final List<Module> automatic = layer.modules().stream()
                .filter(module -> module.getDescriptor().isAutomatic())
                .toList();
        for (final String name : readAutomatic) {
            layer.findModule(name).ifPresent(reader -> automatic.forEach(target -> controller.addReads(reader, target)));
        }
        layer.modules().forEach(controller::enableNativeAccess);

        final ClassLoader loader = server.getClassLoader();
        Thread.currentThread().setContextClassLoader(loader);

        final String mainClass = server.getDescriptor().mainClass()
                .orElseThrow(() -> new BootstrapException(mainModule + " declares no main class"));
        final Class<?> type = Class.forName(mainClass, true, loader);
        controller.addOpens(server, type.getPackageName(), Launcher.class.getModule());

        final Method main = type.getDeclaredMethod("main", String[].class);
        main.setAccessible(true);
        try {
            main.invoke(null, (Object) args);
        } catch (final InvocationTargetException e) {
            final Throwable cause = e.getCause();
            if (cause instanceof final Exception exception) {
                throw exception;
            }
            throw new BootstrapException("the server failed to start", cause);
        }
    }
}
