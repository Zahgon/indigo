package com.obsidiandynamics.indigo.linear;

public final class NopAgentListener implements AgentListener {

    static final NopAgentListener INSTANCE = new NopAgentListener();

    static NopAgentListener getInstance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void agentActivated(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void agentPassivated(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
