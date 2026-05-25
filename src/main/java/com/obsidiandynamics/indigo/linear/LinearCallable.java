package com.obsidiandynamics.indigo.linear;

import static com.obsidiandynamics.func.Functions.*;
import java.util.concurrent.*;

/**
 *  Combines {@link LinearTask} with {@link Callable}, defining an ordered
 *  task that may return a value or throw an exception.
 */
public interface LinearCallable<V> extends Callable<V>, LinearTask {

    /**
     *  A helper for decorating an existing {@link Callable} instance
     *  with a {@link LinearTask}, on the basis of the provided key.
     *
     *  @param <V> Return type.
     *  @param callable The callable to delegate to.
     *  @param key The key used for ordering.
     *  @return A {@link LinearCallable} instance.
     */
    static <V> LinearCallable<V> decorate(Callable<V> callable, String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
