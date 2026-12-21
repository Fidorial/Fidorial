package fr.fidorial.plugin;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Marks the method of a component to call when the plugin is enabled.
 *
 * <p>The method is called once, after {@link Plugin#onEnable()} and after the same method of every
 * component it injects. Subscriptions made from it are released when the plugin is disabled.</p>
 *
 * <p>The method is not static, returns {@code void} and takes no parameters; it may be private. A
 * component has at most one, inherited methods included. The main class of the plugin uses
 * {@link Plugin#onEnable()} instead.</p>
 *
 * @see OnLoad
 * @see OnDisable
 * @since 0.1.0
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
@Documented
public @interface OnEnable {
}
