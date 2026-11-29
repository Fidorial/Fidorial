package fr.fidorial.annotation;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/// The data in classes marked with this annotation mirrors the data exposed by vanilla,
/// and is not guaranteed to remain stable. New data may be added and existing data may be
/// removed *(including the class itself)* in future Minecraft version updates
/// without notice or backward compatibility measures.
///
/// @since 0.1.0
@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
public @interface MinecraftData {
}
