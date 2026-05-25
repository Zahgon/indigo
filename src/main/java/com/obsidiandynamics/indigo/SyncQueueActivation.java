package com.obsidiandynamics.indigo;

import static com.obsidiandynamics.indigo.ActivationState.*;
import java.util.*;
import java.util.concurrent.*;
import com.obsidiandynamics.indigo.util.*;

final class SyncQueueActivation extends Activation {

    private final Queue<Message> backlog = new ArrayDeque<>(1);

    private boolean on;

    private boolean disposed;

    SyncQueueActivation(long id, ActorRef ref, ActorSystem system, ActorConfig actorConfig, Actor actor, Executor executor) {
        super(id, ref, system, actorConfig, actor, executor);
    }

    @Override
    boolean enqueue(Message m) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void run() {
        assert diagnostics().traceMacro("SQA.run: ref=%s", ref);
        final Message[] messages;
        final int backlogSize;
        synchronized (backlog) {
            if (on)
                throw new FrameworkError("Actor " + ref + " was already entered");
            backlogSize = backlog.size();
            messages = new Message[Math.min(actorConfig.bias, backlogSize)];
            for (int i = 0; i < messages.length; i++) {
                messages[i] = backlog.remove();
            }
            on = true;
        }
        int processed = 0;
        for (; processed < messages.length; processed++) {
            processMessage(messages[processed]);
        }
        if (processed == backlogSize) {
            passivateIfScheduled();
        }
        final boolean noBacklog;
        final boolean noPending;
        synchronized (backlog) {
            if (!on)
                throw new FrameworkError("Actor " + ref + " was already cleared");
            on = false;
            noBacklog = backlog.isEmpty();
            noPending = pending.isEmpty();
            if (noBacklog && getState() == PASSIVATED) {
                assert diagnostics().traceMacro("SQA.run: disposing ref=%s", ref);
                system.dispose(ref);
                disposed = true;
            }
        }
        if (noBacklog) {
            if (noPending) {
                system.decBusyActors();
            }
        } else {
            assert diagnostics().traceMacro("SQA.run: scheduling, ref=%s", ref);
            dispatch(this::run);
        }
    }

    private boolean shouldThrottle() {
        synchronized (backlog) {
            return backlog.size() >= actorConfig.backlogThrottleCapacity;
        }
    }
}
