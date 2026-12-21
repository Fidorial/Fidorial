package fr.euphyllia.fidorial.server.plugin;

import org.jspecify.annotations.Nullable;

import java.lang.reflect.Method;

/**
 * A class listed under {@code components} in the {@code fidorial.json} of a plugin, with the
 * lifecycle methods {@link ComponentValidator} found on it.
 *
 * @param type      the component class
 * @param onLoad    the method carrying {@link fr.fidorial.plugin.OnLoad}, if any
 * @param onEnable  the method carrying {@link fr.fidorial.plugin.OnEnable}, if any
 * @param onDisable the method carrying {@link fr.fidorial.plugin.OnDisable}, if any
 */
record ComponentType(
        Class<?> type,
        @Nullable Method onLoad,
        @Nullable Method onEnable,
        @Nullable Method onDisable
) {
}
