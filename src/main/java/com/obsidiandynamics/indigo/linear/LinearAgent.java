package com.obsidiandynamics.indigo.linear;

import com.obsidiandynamics.indigo.*;

final class LinearAgent implements Actor {

    static final String ROLE = "agent";

    private final ActorExecutor executor;

    LinearAgent(ActorExecutor executor) {
        this.executor = executor;
    }

    @Override
    public void activated(Activation a) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void passivated(Activation a) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void act(Activation a, Message m) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
