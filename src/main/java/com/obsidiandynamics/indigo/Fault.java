package com.obsidiandynamics.indigo;

public final class Fault implements Signal {

    private final FaultType type;

    private final Message originalMessage;

    private final Object reason;

    Fault(FaultType type, Message originalMessage, Object reason) {
        this.type = type;
        this.originalMessage = originalMessage;
        this.reason = reason;
    }

    public FaultType getType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Message getOriginalMessage() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public <T> T getReason() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
