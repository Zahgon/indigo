package com.obsidiandynamics.indigo;

import java.util.*;
import java.util.function.*;

public final class Message {

    private final ActorRef from;

    private final ActorRef to;

    private final Object body;

    private final UUID requestId;

    private final boolean response;

    Message(ActorRef from, ActorRef to, Object body, UUID requestId, boolean response) {
        this.from = from;
        this.to = to;
        this.body = body;
        this.requestId = requestId;
        this.response = response;
    }

    public ActorRef from() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ActorRef to() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public UUID requestId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isResponse() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    boolean isFault() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public <T> T body() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static final class MessageBuilder {

        private ActorRef from, to;

        private Object body;

        public MessageBuilder from(ActorRef from) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public MessageBuilder to(ActorRef to) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public MessageBuilder body(Object body) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Message build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static MessageBuilder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final class SelectBuilder {

        private boolean consumed;

        public final class ThenAction<B> {

            private final Class<B> bodyClass;

            ThenAction(Class<B> bodyClass) {
                this.bodyClass = bodyClass;
            }

            public SelectBuilder then(Consumer<B> bodyConsumer) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }

        public SelectBuilder whenNull(Consumer<?> nullBodyConsumer) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public SelectBuilder whenNull(Runnable action) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public <B> ThenAction<B> when(Class<B> bodyClass) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public <B> void otherwise(Consumer<B> bodyConsumer) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public SelectBuilder select() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
