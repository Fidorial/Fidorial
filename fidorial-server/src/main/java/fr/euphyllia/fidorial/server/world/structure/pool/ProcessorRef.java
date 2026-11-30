package fr.euphyllia.fidorial.server.world.structure.pool;

import fr.euphyllia.fidorial.server.world.structure.processor.ProcessorList;
import fr.fidorial.registry.TypedKey;
import org.jspecify.annotations.Nullable;

public record ProcessorRef(@Nullable TypedKey<ProcessorList> id, @Nullable ProcessorList inline) {

    public static final ProcessorRef EMPTY = new ProcessorRef(null, ProcessorList.EMPTY);
}
