package com.obsidiandynamics.indigo;

import java.util.*;
import com.obsidiandynamics.indigo.task.*;

final class TimeoutTask extends Task<UUID> {

    private final ActorRef actorRef;

    private final Endpoint endpoint;

    TimeoutTask(long expiresAt, UUID requestId, ActorRef actorRef, Endpoint endpoint) {
        super(expiresAt, requestId);
        this.actorRef = actorRef;
        this.endpoint = endpoint;
    }

    @Override
    protected void execute() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
