package fr.euphyllia.fidorial.server.events;

import fr.fidorial.event.Cancellable;
import fr.fidorial.event.Event;
import fr.fidorial.event.EventBus;
import fr.fidorial.event.EventHandler;
import fr.fidorial.event.EventPriority;
import fr.fidorial.event.Listener;
import fr.fidorial.event.Subscription;

import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.UndeclaredThrowableException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.Consumer;

/**
 * Turns the {@link EventHandler} methods of a {@link Listener} into subscriptions of an
 * {@link EventBus}, backing {@link SimpleEventBus#register(Listener)}.
 *
 * <p>The methods are found by reflection once, at registration, then called through a
 * {@link MethodHandle}: posting an event costs no reflection.</p>
 */
final class ListenerMethods {

    private static final MethodHandles.Lookup LOOKUP = MethodHandles.lookup();
    private static final MethodType HANDLER_TYPE = MethodType.methodType(void.class, Event.class);
    private static final Comparator<Method> ORDER =
            Comparator.comparing(Method::getName).thenComparing(m -> Arrays.toString(m.getParameterTypes()));

    private ListenerMethods() {
    }

    static Subscription register(final EventBus bus, final Listener listener) {
        // every method is checked before the first subscription, so a bad one registers nothing
        final List<Handler> handlers = scan(listener);
        final List<Subscription> subscriptions = new ArrayList<>(handlers.size());
        try {
            for (final Handler handler : handlers) {
                subscriptions.add(subscribe(bus, handler.type(), handler.priority(), handler.invoker()));
            }
        } catch (final RuntimeException | Error e) {
            subscriptions.forEach(Subscription::unsubscribe);
            throw e;
        }
        return new Group(listener.getClass().getName(), List.copyOf(subscriptions));
    }

    private static List<Handler> scan(final Listener listener) {
        final List<Handler> handlers = new ArrayList<>();
        final Set<String> overridden = new HashSet<>();
        for (Class<?> type = listener.getClass(); type != null && type != Object.class; type = type.getSuperclass()) {
            final Method[] declared = type.getDeclaredMethods();
            Arrays.sort(declared, ORDER);
            for (final Method method : declared) {
                if (method.isBridge() || method.isSynthetic()) {
                    continue;
                }
                // the most derived declaration decides: an override without the annotation is no handler
                if (!Modifier.isPrivate(method.getModifiers()) && !overridden.add(signature(method))) {
                    continue;
                }
                final EventHandler annotation = method.getAnnotation(EventHandler.class);
                if (annotation != null) {
                    handlers.add(handler(listener, method, annotation));
                }
            }
        }
        if (handlers.isEmpty()) {
            throw new IllegalArgumentException(listener.getClass().getName()
                    + " has no method annotated with @" + EventHandler.class.getSimpleName());
        }
        return handlers;
    }

    private static Handler handler(final Listener listener, final Method method, final EventHandler annotation) {
        final String description = describe(method);
        final Class<?>[] parameters = method.getParameterTypes();
        if (parameters.length != 1 || !Event.class.isAssignableFrom(parameters[0])) {
            throw new IllegalArgumentException(
                    "@EventHandler " + description + " must take exactly one parameter, the event to observe");
        }
        if (method.getReturnType() != void.class) {
            throw new IllegalArgumentException("@EventHandler " + description + " must return void");
        }
        if (!method.trySetAccessible()) {
            throw new IllegalArgumentException("@EventHandler " + description
                    + " cannot be reached by the server: open its package to the module "
                    + ListenerMethods.class.getModule().getName());
        }
        final MethodHandle target;
        try {
            target = LOOKUP.unreflect(method);
        } catch (final IllegalAccessException e) {
            throw new IllegalArgumentException("@EventHandler " + description + " cannot be called", e);
        }
        final MethodHandle bound = Modifier.isStatic(method.getModifiers()) ? target : target.bindTo(listener);

        @SuppressWarnings("unchecked")
        final Class<? extends Event> type = (Class<? extends Event>) parameters[0];
        return new Handler(type, annotation.priority(),
                new Invoker(bound.asType(HANDLER_TYPE), annotation.ignoreCancelled(), description));
    }

    @SuppressWarnings("unchecked")
    private static <E extends Event> Subscription subscribe(
            final EventBus bus, final Class<E> type, final EventPriority priority, final Consumer<? super E> invoker) {
        return bus.subscribe(type, priority, (Consumer<E>) invoker);
    }

    private static String signature(final Method method) {
        return method.getName() + Arrays.toString(method.getParameterTypes());
    }

    private static String describe(final Method method) {
        final StringBuilder out = new StringBuilder(method.getDeclaringClass().getName())
                .append('#')
                .append(method.getName())
                .append('(');
        final Class<?>[] parameters = method.getParameterTypes();
        for (int i = 0; i < parameters.length; i++) {
            if (i > 0) {
                out.append(", ");
            }
            out.append(parameters[i].getSimpleName());
        }
        return out.append(')').toString();
    }

    private record Handler(Class<? extends Event> type, EventPriority priority, Invoker invoker) {
    }

    /**
     * Calls one handler method, skipping cancelled events when it asked to.
     */
    private static final class Invoker implements Consumer<Event> {

        private final MethodHandle handle;
        private final boolean ignoreCancelled;
        private final String description;

        Invoker(final MethodHandle handle, final boolean ignoreCancelled, final String description) {
            this.handle = handle;
            this.ignoreCancelled = ignoreCancelled;
            this.description = description;
        }

        @Override
        public void accept(final Event event) {
            if (ignoreCancelled && event instanceof final Cancellable cancellable && cancellable.isCancelled()) {
                return;
            }
            try {
                handle.invokeExact(event);
            } catch (final RuntimeException | Error e) {
                throw e;
            } catch (final Throwable t) {
                throw new UndeclaredThrowableException(t, description + " threw a checked exception");
            }
        }

        @Override
        public String toString() {
            return description;
        }
    }

    /**
     * The subscriptions of every handler of one listener, released together.
     */
    private record Group(String listener, List<Subscription> parts) implements Subscription {

        @Override
        public boolean isActive() {
            for (final Subscription part : parts) {
                if (part.isActive()) {
                    return true;
                }
            }
            return false;
        }

        @Override
        public void unsubscribe() {
            parts.forEach(Subscription::unsubscribe);
        }

        @Override
        public String toString() {
            return "ListenerSubscription{" + listener + ", " + parts.size() + " handler(s)}";
        }
    }
}
