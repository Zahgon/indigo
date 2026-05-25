package com.obsidiandynamics.indigo;

import java.util.*;
import java.util.concurrent.*;
import com.obsidiandynamics.indigo.task.*;
import com.obsidiandynamics.indigo.util.*;

final class Reaper {

    private final ActorSystem system;

    private final Set<Activation> activations = new CopyOnWriteArraySet<>();

    private final Object reaperLock = new Object();

    private boolean running = true;

    Reaper(ActorSystem system) {
        this.system = system;
    }

    void init() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void stop() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void register(Activation activation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void deregister(Activation activation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    boolean isReapingEnabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void scheduleNext() {
        if (isReapingEnabled() && !system.isShuttingDown()) {
            final long nextReap = System.nanoTime() + system.getConfig().reaperPeriodMillis * 1_000_000L;
            system.getBackgroundScheduler().schedule(new Task<Long>(nextReap, Crypto.machineRandom()) {

                @Override
                protected void execute() {
                    throw new UnsupportedOperationException("STUB: not implemented");
                }
            });
        }
    }

    private void reapAndReschedule() {
        reap();
        scheduleNext();
    }

    void reap() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
