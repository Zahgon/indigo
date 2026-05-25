package com.obsidiandynamics.indigo;

import java.util.function.*;

final class PendingRequest {

    private final Consumer<Message> onResponse;

    private final Runnable onTimeout;

    private final Consumer<Fault> onFault;

    private TimeoutTask timeoutTask;

    PendingRequest(Consumer<Message> onResponse, Runnable onTimeout, Consumer<Fault> onFault) {
        this.onResponse = onResponse;
        this.onTimeout = onTimeout;
        this.onFault = onFault;
    }

    Consumer<Message> getOnResponse() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Runnable getOnTimeout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Consumer<Fault> getOnFault() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    TimeoutTask getTimeoutTask() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void setTimeoutTask(TimeoutTask timeoutTask) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
