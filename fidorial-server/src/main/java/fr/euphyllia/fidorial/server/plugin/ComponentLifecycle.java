package fr.euphyllia.fidorial.server.plugin;

import com.google.inject.spi.ProvisionListener;
import net.kyori.adventure.text.logger.slf4j.ComponentLogger;
import org.jspecify.annotations.Nullable;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * The components of one plugin, in the order they were constructed.
 *
 * <p>Load and enable follow that order and stop at the first failure; disable follows the reverse
 * order and never throws.</p>
 */
final class ComponentLifecycle implements ProvisionListener {

    private static final ComponentLogger LOGGER = ComponentLogger.logger(ComponentLifecycle.class);

    private final String pluginId;
    private final Map<Class<?>, ComponentType> components = new IdentityHashMap<>();

    private final List<Object> instances = new ArrayList<>();
    private final Set<Object> recorded = Collections.newSetFromMap(new IdentityHashMap<>());

    ComponentLifecycle(final String pluginId, final List<ComponentType> components) {
        this.pluginId = pluginId;
        for (final ComponentType component : components) {
            this.components.put(component.type(), component);
        }
    }

    private static String describe(final Method method) {
        return method.getDeclaringClass().getName() + "#" + method.getName();
    }

    @SuppressWarnings("unchecked")
    private static <E extends Throwable> void rethrow(final Throwable error) throws E {
        throw (E) error;
    }

    @Override
    @SuppressWarnings("ConstantValue")
    public <T> void onProvision(final ProvisionInvocation<T> invocation) {
        final T instance = invocation.provision();
        if (instance != null) {
            track(instance);
        }
    }

    private void track(final Object instance) {
        if (this.components.containsKey(instance.getClass()) && recorded.add(instance)) {
            this.instances.add(instance);
        }
    }

    void load() {
        for (final Object instance : List.copyOf(this.instances)) {
            this.invoke(instance, type(instance).onLoad(), "@OnLoad");
        }
    }

    void enable() {
        for (final Object instance : List.copyOf(this.instances)) {
            this.invoke(instance, type(instance).onEnable(), "@OnEnable");
        }
    }

    void disable() {
        final List<Object> snapshot = List.copyOf(this.instances);
        for (int i = snapshot.size() - 1; i >= 0; i--) {
            final Object instance = snapshot.get(i);
            try {
                this.invoke(instance, type(instance).onDisable(), "@OnDisable");
            } catch (final Throwable t) {
                LOGGER.error("Error while disabling {} of plugin {}; resources may have leaked",
                        instance.getClass().getName(), pluginId, t);
            }
        }
    }

    private ComponentType type(final Object instance) {
        return this.components.get(instance.getClass());
    }

    private void invoke(final Object instance, final @Nullable Method method, final String annotation) {
        if (method == null) {
            return;
        }
        try {
            method.invoke(instance);
        } catch (final InvocationTargetException e) {
            final Throwable cause = e.getCause();
            ComponentLifecycle.rethrow(cause != null ? cause : e);
        } catch (final IllegalAccessException | IllegalArgumentException e) {
            throw new ComponentDeclarationException("Cannot call " + annotation + " method " + describe(method)
                    + ": lifecycle methods must be non-static, return void and take no parameters", e);
        }
    }
}
