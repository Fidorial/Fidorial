package fr.euphyllia.fidorial.testplugin.injection;

import com.google.inject.Inject;
import fr.fidorial.plugin.OnEnable;
import fr.fidorial.plugin.PluginContext;

/**
 * A component injecting another one.
 */
public final class GreetingService {

    private final PluginContext context;
    private final GreetingRepository repository;

    @Inject
    public GreetingService(final PluginContext context, final GreetingRepository repository) {
        this.context = context;
        this.repository = repository;
    }

    public String greet(final String name) {
        return repository.greeting(name);
    }

    @OnEnable
    private void enable() {
        this.context.logger().info("[TestPlugin][injection] GreetingService enabled: {}", this.greet("world"));
    }
}
