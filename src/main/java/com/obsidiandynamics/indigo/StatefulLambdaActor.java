package com.obsidiandynamics.indigo;

import java.util.concurrent.*;
import java.util.function.*;

public final class StatefulLambdaActor<S> implements Actor {

    private final TriConsumer<Activation, Message, S> onAct;

    private final Function<Activation, CompletableFuture<S>> onActivated;

    private final BiConsumer<Activation, S> onPassivated;

    private S state;

    StatefulLambdaActor(TriConsumer<Activation, Message, S> onAct, Function<Activation, CompletableFuture<S>> onActivated, BiConsumer<Activation, S> onPassivated) {
        this.onAct = onAct;
        this.onActivated = onActivated;
        this.onPassivated = onPassivated;
    }

    @Override
    public void act(Activation a, Message m) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void activated(Activation a) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void passivated(Activation a) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static final class Builder<S> implements Supplier<Actor> {

        private TriConsumer<Activation, Message, S> onAct;

        private Function<Activation, CompletableFuture<S>> onActivated;

        private BiConsumer<Activation, S> onPassivated;

        public Builder<S> act(TriConsumer<Activation, Message, S> onAct) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder<S> activated(Function<Activation, CompletableFuture<S>> onActivated) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder<S> passivated(BiConsumer<Activation, S> onPassivated) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public StatefulLambdaActor<S> build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public StatefulLambdaActor<S> get() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static <S> Builder<S> builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
