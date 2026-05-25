package com.obsidiandynamics.indigo.linear;

import static com.obsidiandynamics.func.Functions.*;

/**
 *  Combines {@link LinearTask} with {@link Runnable}, defining an ordered
 *  task that doesn't return a value or throw an exception.
 */
public interface LinearRunnable extends Runnable, LinearTask {

    /**
     *  A helper for decorating an existing {@link Runnable} instance
     *  with a {@link LinearTask}, on the basis of the provided key.
     *
     *  @param runnable The runnable to delegate to.
     *  @param key The key used for ordering.
     *  @return A {@link LinearRunnable} instance.
     */
    static LinearRunnable decorate(Runnable runnable, String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
