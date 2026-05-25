package com.obsidiandynamics.indigo.linear;

import static com.obsidiandynamics.func.Functions.*;
import java.util.concurrent.*;

/**
 *  Encapsulation of a task that is scheduled to be executed within a {@link ActorExecutor}. <p>
 *
 *  This task should only be instantiated by the {@link ActorExecutor} instance, but is
 *  subsequently made available to the application so that it can be interrogated directly.
 *
 *  @param <V> Result type.
 */
public final class LinearFutureTask<V> implements RunnableFuture<V>, LinearTask {

    private final ActorExecutor executor;

    private final FutureTask<V> delegateTask;

    private final String key;

    LinearFutureTask(ActorExecutor executor, FutureTask<V> delegateTask, String key) {
        mustExist(key, "Key cannot be null");
        this.executor = executor;
        this.delegateTask = delegateTask;
        this.key = key;
    }

    @Override
    public boolean cancel(boolean mayInterruptIfRunning) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isCancelled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isDone() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     *  Determines whether the task has completed successfully, such that a result can now
     *  be obtained using {@link Future#get()} without blocking.
     *
     *  @return True if the task has completed successfully.
     */
    public boolean isCompletedSuccessfully() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     *  Determines whether this task has completed exceptionally, in any way. Possible causes include
     *  cancellations and execution errors.
     *
     *  @return True if the task has completed exceptionally.
     */
    public boolean isCompletedExceptionally() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean canGetSuccessfully() {
        try {
            delegateTask.get();
            return true;
        } catch (Throwable e) {
            return false;
        }
    }

    /**
     *  Awaits the completion of the task, bounded by the specified timeout. This method returns the status
     *  upon completion, as per the {@link #isCompletedSuccessfully()} method.
     *
     *  @param timeout The time to wait.
     *  @param unit The time unit.
     *  @return True if the task has completed successfully.
     *  @throws InterruptedException If the thread was interrupted.
     *  @throws TimeoutException If the wait operation timed out.
     */
    public boolean awaitDone(long timeout, TimeUnit unit) throws InterruptedException, TimeoutException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public V get() throws InterruptedException, ExecutionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public V get(long timeout, TimeUnit unit) throws InterruptedException, ExecutionException, TimeoutException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void run() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
