package com.obsidiandynamics.indigo.linear;

import java.util.concurrent.*;
import java.util.function.*;

/**
 *  Options for configuring a new {@link ActorExecutor} instance.
 */
public final class ExecutorOptions {

    private static final int PROCESSOR_COUNT = Runtime.getRuntime().availableProcessors();

    private int parallelism = PROCESSOR_COUNT;

    private Function<Integer, ExecutorService> executorFactory = Executors::newWorkStealingPool;

    private int actorBias = 1;

    private AgentListener agentListener = NopAgentListener.getInstance();

    private boolean allowNonLinearTasks = true;

    public int getParallelism() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setParallelism(int parallelism) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ExecutorOptions withParallelism(int parallelism) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Function<Integer, ExecutorService> getExecutorFactory() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setExecutorFactory(Function<Integer, ExecutorService> executorFactory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ExecutorOptions withExecutorFactory(Function<Integer, ExecutorService> executorFactory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getActorBias() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setActorBias(int actorBias) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ExecutorOptions withActorBias(int actorBias) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public AgentListener getAgentListener() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setAgentListener(AgentListener agentListener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ExecutorOptions withAgentListener(AgentListener agentListener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isAllowNonLinearTasks() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setAllowNonLinearTasks(boolean allowNonLinearTasks) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ExecutorOptions withAllowNonLinearTasks(boolean allowNonLinearTasks) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
