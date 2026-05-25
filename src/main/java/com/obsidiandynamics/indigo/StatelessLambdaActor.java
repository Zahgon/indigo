package com.obsidiandynamics.indigo;

import java.util.function.*;

public final class StatelessLambdaActor implements Actor {

    private final BiConsumer<Activation, Message> onAct;

    private final Consumer<Activation> onActivated;

    private final Consumer<Activation> onPassivated;

    private StatelessLambdaActor(BiConsumer<Activation, Message> onAct, Consumer<Activation> onActivated, Consumer<Activation> onPassivated) {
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

    public static final class Builder implements Supplier<Actor> {

        private BiConsumer<Activation, Message> onAct;

        private Consumer<Activation> onActivated;

        private Consumer<Activation> onPassivated;

        public Builder act(BiConsumer<Activation, Message> onAct) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder activated(Consumer<Activation> onActivated) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder passivated(Consumer<Activation> onPassivated) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public StatelessLambdaActor build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public StatelessLambdaActor get() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void agent(Activation a, Message m) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
