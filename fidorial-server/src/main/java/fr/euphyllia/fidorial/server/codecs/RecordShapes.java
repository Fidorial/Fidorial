package fr.euphyllia.fidorial.server.codecs;

import com.google.common.base.Preconditions;

import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.Constructor;
import java.lang.reflect.RecordComponent;
import java.util.Arrays;

public final class RecordShapes {

    private RecordShapes() {
        throw new UnsupportedOperationException("RecordShapes cannot be instantiated.");
    }

    /**
     * @param fields how many fields were declared, which must be the number of components
     */
    public static MethodHandle canonicalConstructor(final Class<? extends Record> type, final int fields) {
        final RecordComponent[] components = type.getRecordComponents();
        Preconditions.checkArgument(components != null, "%s is not a record", type);
        Preconditions.checkState(components.length == fields, "%s has %s components but %s fields were declared",
                type.getName(), components.length, fields);
        final Class<?>[] parameters = Arrays.stream(components)
                .map(RecordComponent::getType)
                .toArray(Class<?>[]::new);
        try {
            final Constructor<? extends Record> constructor = type.getDeclaredConstructor(parameters);
            constructor.trySetAccessible();
            return MethodHandles.lookup().unreflectConstructor(constructor);
        } catch (final ReflectiveOperationException e) {
            throw new IllegalStateException("Cannot access the canonical constructor of " + type.getName(), e);
        }
    }
}
