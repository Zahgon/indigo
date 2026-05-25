package com.obsidiandynamics.indigo;

public final class ForwardBuilder {

    private final Activation activation;

    private final Message message;

    ForwardBuilder(Activation activation, Message message) {
        this.activation = activation;
        this.message = message;
    }

    public void to(ActorRef to) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
