package com.obsidiandynamics.indigo;

import java.util.*;
import java.util.function.*;

public class MessageBuilder {

    @FunctionalInterface
    interface MessageTarget {

        void send(Object body, UUID requestId);
    }

    protected final Activation activation;

    protected MessageTarget target;

    private int copies = 1;

    private Object requestBody;

    private long timeoutMillis;

    private Runnable onTimeout;

    private Consumer<Fault> onFault;

    private TimeoutTask timeoutTask;

    MessageBuilder(Activation activation) {
        this.activation = activation;
    }

    final MessageBuilder target(MessageTarget target) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final MessageBuilder times(int copies) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final void tell(Object body) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final MessageBuilder ask(Object requestBody) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final MessageBuilder ask() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final MessageBuilder await(long timeoutMillis) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final MessageBuilder onTimeout(Runnable onTimeout) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final MessageBuilder onFault(Consumer<Fault> onFault) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final void onResponse(Consumer<Message> onResponse) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    final TimeoutTask getTimeoutTask() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final void tell() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
