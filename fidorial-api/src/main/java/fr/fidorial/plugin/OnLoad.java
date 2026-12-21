package fr.fidorial.plugin;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Marks the method of a component to call when the plugin is loaded.
 *
 * <p>A component is a class listed under {@code components} in the {@code fidorial.json} of a
 * plugin. Its method is called once, after {@link Plugin#onLoad(PluginContext)} and after the same
 * method of every component it injects. Subscriptions made from it are released when the plugin is
 * disabled.</p>
 *
 * <p>The method is not static, returns {@code void} and takes no parameters; it may be private. A
 * component has at most one, inherited methods included. The main class of the plugin uses
 * {@link Plugin#onLoad(PluginContext)} instead.</p>
 *
 * @see OnEnable
 * @see OnDisable
 * @since 0.1.0
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
@Documented
public @interface OnLoad {
}
