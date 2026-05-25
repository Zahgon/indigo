package com.obsidiandynamics.indigo.util;

import java.util.concurrent.atomic.*;

public final class AwaitableAtomicReference<T> extends AtomicReference<T> {

    private static final long serialVersionUID = 1L;

    public T awaitThenGet() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
