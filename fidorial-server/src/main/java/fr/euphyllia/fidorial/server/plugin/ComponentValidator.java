package fr.euphyllia.fidorial.server.plugin;

import com.google.inject.Provides;
import fr.fidorial.plugin.OnDisable;
import fr.fidorial.plugin.OnEnable;
import fr.fidorial.plugin.OnLoad;
import fr.fidorial.plugin.Plugin;
import fr.fidorial.plugin.PluginMeta;
import org.jspecify.annotations.Nullable;

import java.lang.annotation.Annotation;
import java.lang.reflect.InaccessibleObjectException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.StringJoiner;

final class ComponentValidator {

    private static final List<Class<? extends Annotation>> LIFECYCLE_ANNOTATIONS =
            List.of(OnLoad.class, OnEnable.class, OnDisable.class);

    private ComponentValidator() {
    }

    /**
     * Resolves and checks the components declared in {@code meta}.
     *
     * @param meta   the descriptor
     * @param loader the class loader
     * @return the components in declared order, empty if the plugin declares none
     * @throws ComponentDeclarationException if a declaration is not acceptable
     */
    static List<ComponentType> validate(final PluginMeta meta, final ClassLoader loader) {
        if (meta.components().isEmpty()) {
            return List.of();
        }
        final Set<Class<?>> seen = new HashSet<>();
        final List<ComponentType> components = new ArrayList<>(meta.components().size());
        for (final String name : meta.components()) {
            final Class<?> type = load(name, loader);
            try {
                ComponentValidator.checkOwner(type, loader);
                if (!seen.add(type)) {
                    throw new ComponentDeclarationException("Component " + name + " is listed more than once");
                }
                components.add(inspect(type));
            } catch (final LinkageError | TypeNotPresentException e) {
                throw new ComponentDeclarationException(
                        "Component " + name + " refers to a class that cannot be loaded: " + e, e);
            }
        }
        return List.copyOf(components);
    }

    private static Class<?> load(final String name, final ClassLoader loader) {
        try {
            return Class.forName(name, false, loader);
        } catch (final ClassNotFoundException e) {
            throw new ComponentDeclarationException("Component " + name + " was not found in plugin", e);
        } catch (final LinkageError e) {
            throw new ComponentDeclarationException("Component " + name + " cannot be loaded: " + e, e);
        }
    }

    private static void checkOwner(final Class<?> type, final ClassLoader loader) {
        final String name = type.getName();
        if (type.getClassLoader() != loader) {
            throw new ComponentDeclarationException("Component " + name + " does not belong to this plugin:"
                    + " it is provided by the server or by another plugin, and only the plugin's own classes"
                    + " can be components");
        }
        if (Plugin.class.isAssignableFrom(type)) {
            throw new ComponentDeclarationException("Component " + name + " implements " + Plugin.class.getName()
                    + ": only the main class may, and it is not listed under components");
        }
    }

    /**
     * Collects the lifecycle methods of a component, superclasses included. A method overriding an
     * annotated one keeps its role.
     */
    private static ComponentType inspect(final Class<?> type) {
        final Map<Signature, Method> overridable = new HashMap<>();
        final Map<Class<? extends Annotation>, Set<Method>> annotated = new LinkedHashMap<>();
        for (final Class<? extends Annotation> annotation : LIFECYCLE_ANNOTATIONS) {
            annotated.put(annotation, new LinkedHashSet<>());
        }

        for (Class<?> current = type; current != null && current != Object.class; current = current.getSuperclass()) {
            for (final Method method : current.getDeclaredMethods()) {
                if (method.isSynthetic()) {
                    continue; // bridge methods repeat the annotations of the method they forward to
                }
                if (method.isAnnotationPresent(Provides.class)) {
                    throw new ComponentDeclarationException("Component " + type.getName() + " has @Provides on "
                            + describe(method) + ": provider methods are reserved for a future version and are"
                            + " not supported yet");
                }
                final Method effective = ComponentValidator.effectiveDeclaration(method, overridable);
                for (final Map.Entry<Class<? extends Annotation>, Set<Method>> entry : annotated.entrySet()) {
                    if (method.isAnnotationPresent(entry.getKey())) {
                        entry.getValue().add(effective);
                    }
                }
            }
        }

        return new ComponentType(
                type,
                ComponentValidator.single(type, OnLoad.class, annotated),
                ComponentValidator.single(type, OnEnable.class, annotated),
                ComponentValidator.single(type, OnDisable.class, annotated)
        );
    }

    /**
     * {@return the method overriding {@code method} in a subclass, or {@code method} itself}
     */
    private static Method effectiveDeclaration(final Method method, final Map<Signature, Method> overridable) {
        final int modifiers = method.getModifiers();
        if (Modifier.isPrivate(modifiers) || Modifier.isStatic(modifiers)) {
            return method;
        }
        final Signature signature = new Signature(method.getName(), List.of(method.getParameterTypes()));
        final Method below = overridable.putIfAbsent(signature, method);
        if (below == null) {
            return method;
        }
        final boolean inherited = Modifier.isPublic(modifiers) || Modifier.isProtected(modifiers)
                || ComponentValidator.samePackage(method.getDeclaringClass(), below.getDeclaringClass());
        return inherited ? below : method;
    }

    private static boolean samePackage(final Class<?> first, final Class<?> second) {
        return first.getClassLoader() == second.getClassLoader()
                && first.getPackageName().equals(second.getPackageName());
    }

    private static @Nullable Method single(
            final Class<?> type,
            final Class<? extends Annotation> annotation,
            final Map<Class<? extends Annotation>, Set<Method>> annotated
    ) {
        final Set<Method> methods = annotated.get(annotation);
        if (methods == null || methods.isEmpty()) {
            return null;
        }
        if (methods.size() > 1) {
            final StringJoiner names = new StringJoiner(", ");
            for (final Method method : methods) {
                names.add(describe(method));
            }
            throw new ComponentDeclarationException("Component " + type.getName() + " has " + methods.size()
                    + " methods annotated with @" + annotation.getSimpleName() + " (" + names + "): at most one is"
                    + " allowed, inherited methods included");
        }
        final Method method = methods.iterator().next();
        try {
            method.setAccessible(true);
        } catch (final InaccessibleObjectException | SecurityException e) {
            throw new ComponentDeclarationException("The @" + annotation.getSimpleName() + " method "
                    + ComponentValidator.describe(method) + " of component " + type.getName() + " cannot be made accessible", e);
        }
        return method;
    }

    private static String describe(final Method method) {
        return method.getDeclaringClass().getName() + "#" + method.getName();
    }

    private record Signature(String name, List<Class<?>> parameters) {
    }

}
