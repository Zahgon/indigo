package com.obsidiandynamics.indigo;

import java.lang.ref.*;

public final class ActorRef {

    public static final String INGRESS = "_ingress";

    public static final String EGRESS = "_egress";

    private final String role;

    private final String key;

    private volatile Reference<Activation> cachedActivation;

    private ActorRef(String role, String key) {
        this.role = role;
        this.key = key;
    }

    public String role() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String key() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isIngress() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String encode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static String encode(String str) {
        return str.replace(":", "\\:");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Activation getCachedActivation() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void setCachedActivation(Activation cachedActivation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ActorRef of(String role) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ActorRef of(String role, String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
