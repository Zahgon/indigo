package com.obsidiandynamics.indigo;

import java.util.concurrent.*;
import java.util.function.*;

public final class ActorBuilder {

    private final ActorSystem system;

    private final String role;

    private ActorConfig actorConfig;

    ActorBuilder(ActorSystem system, String role) {
        this.system = system;
        this.role = role;
        actorConfig = system.getConfig().defaultActorConfig;
    }

    public ActorBuilder withConfig(ActorConfig actorConfig) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ActorSystem cue(BiConsumer<Activation, Message> act) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <S> ActorSystem cue(Supplier<S> stateFactory, TriConsumer<Activation, Message, S> act) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <S> ActorSystem cue(Function<Activation, S> stateFactory, TriConsumer<Activation, Message, S> act) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <S> ActorSystem cueAsync(Function<Activation, CompletableFuture<S>> futureStateFactory, TriConsumer<Activation, Message, S> act) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ActorSystem cue(Supplier<? extends Actor> factory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
