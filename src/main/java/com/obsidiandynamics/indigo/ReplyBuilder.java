package com.obsidiandynamics.indigo;

public final class ReplyBuilder {

    private final Activation activation;

    private final Message message;

    ReplyBuilder(Activation activation, Message message) {
        this.activation = activation;
        this.message = message;
    }

    public void tell() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void tell(Object responseBody) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
