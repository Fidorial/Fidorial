package fr.euphyllia.fidorial.server.plugin;

import com.google.inject.AbstractModule;
import com.google.inject.CreationException;
import com.google.inject.Guice;
import com.google.inject.matcher.Matchers;
import com.google.inject.util.Providers;
import fr.fidorial.plugin.Plugin;
import fr.fidorial.plugin.PluginContext;

import java.util.List;

final class PluginInjectionModule extends AbstractModule {

    static {
        GuiceSettings.apply();
    }

    private final Plugin plugin;
    private final List<ComponentType> components;
    private final PluginContext context;
    private final ComponentLifecycle lifecycle;

    PluginInjectionModule(
            final Plugin plugin,
            final List<ComponentType> components,
            final PluginContext context,
            final ComponentLifecycle lifecycle
    ) {
        this.plugin = plugin;
        this.components = List.copyOf(components);
        this.context = context;
        this.lifecycle = lifecycle;
    }

    static void createObjects(
            final Plugin plugin,
            final List<ComponentType> components,
            final PluginContext context,
            final ComponentLifecycle lifecycle
    ) throws CreationException {
        GuiceSettings.apply();
        Guice.createInjector(new PluginInjectionModule(plugin, components, context, lifecycle));
    }

    @Override
    protected void configure() {
        this.binder().requireExplicitBindings();
        this.binder().disableCircularProxies();

        this.bindListener(Matchers.any(), lifecycle);

        // providers, not toInstance: Guice must not inject the members of the context or the plugin
        this.bind(PluginContext.class).toProvider(Providers.of(context));
        this.bindMainClass(plugin);
        this.bind(Plugin.class).toProvider(Providers.of(plugin));

        for (final ComponentType component : components) {
            this.bind(component.type()).asEagerSingleton();
        }
    }

    @SuppressWarnings("unchecked")
    private <T extends Plugin> void bindMainClass(final T instance) {
        this.bind((Class<T>) instance.getClass()).toProvider(Providers.of(instance));
    }
}
