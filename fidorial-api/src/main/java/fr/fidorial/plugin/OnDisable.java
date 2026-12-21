package fr.fidorial.plugin;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Marks the method of a component to call when the plugin is disabled.
 *
 * <p>The method is called once, before {@link Plugin#onDisable()} and before the same method of
 * every component it injects. It is also called when the plugin failed to load or to enable, so
 * the component may not have finished starting.</p>
 *
 * <p>The method is not static, returns {@code void} and takes no parameters; it may be private. A
 * component has at most one, inherited methods included. The main class of the plugin uses
 * {@link Plugin#onDisable()} instead.</p>
 *
 * @see OnLoad
 * @see OnEnable
 * @since 0.1.0
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
@Documented
public @interface OnDisable {
}
