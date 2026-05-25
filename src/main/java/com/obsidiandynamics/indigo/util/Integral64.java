package com.obsidiandynamics.indigo.util;

import java.util.concurrent.atomic.*;

public interface Integral64 {

    final class Sum {

        private long value;

        private boolean certain;

        public long get() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void set(long value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public boolean isCertain() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setCertain(boolean certain) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Sum certain(long value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Sum uncertain(long value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    void add(long amount);

    Sum sum(Sum sum);

    default Sum sumCertain(Sum sum) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default long sumCertain() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    final class TripleStriped implements Integral64 {

        private final LongAdder intents = new LongAdder();

        private final LongAdder completes = new LongAdder();

        private final LongAdder value = new LongAdder();

        @Override
        public void add(long amount) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Sum sum(Sum sum) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    final class Atomic implements Integral64 {

        private final AtomicLong value = new AtomicLong();

        @Override
        public void add(long amount) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Sum sum(Sum sum) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public long sumCertain() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
