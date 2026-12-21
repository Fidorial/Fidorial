package fr.euphyllia.fidorial.testplugin.injection;

import com.google.inject.Inject;
import fr.fidorial.plugin.OnDisable;
import fr.fidorial.plugin.OnLoad;
import fr.fidorial.plugin.PluginContext;

/**
 * A component injecting the plugin context.
 */
public final class GreetingRepository {

    private final PluginContext context;

    @Inject
    public GreetingRepository(final PluginContext context) {
        this.context = context;
    }

    public String greeting(final String name) {
        return "Hello " + name + " from " + this.context.meta().id();
    }

    @OnLoad
    private void load() {
        this.context.logger().info("[TestPlugin][injection] GreetingRepository loaded");
    }

    @OnDisable
    private void disable() {
        this.context.logger().info("[TestPlugin][injection] GreetingRepository disabled");
    }
}
