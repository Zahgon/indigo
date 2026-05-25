package com.obsidiandynamics.indigo;

@FunctionalInterface
public interface Actor {

    default void activated(Activation a) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void passivated(Activation a) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void act(Activation a, Message m);
}
