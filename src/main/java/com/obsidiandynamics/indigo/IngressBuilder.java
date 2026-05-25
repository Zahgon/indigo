package com.obsidiandynamics.indigo;

import java.util.function.*;

public final class IngressBuilder {

    private final ActorSystem system;

    private int iterations = 1;

    IngressBuilder(ActorSystem system) {
        this.system = system;
    }

    public IngressBuilder times(int iterations) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ActorSystem act(Consumer<Activation> act) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ActorSystem act(BiConsumer<Activation, Integer> act) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
