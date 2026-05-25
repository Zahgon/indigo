package com.obsidiandynamics.indigo.task;

import java.util.*;
import com.obsidiandynamics.func.*;

public abstract class Task<I extends Comparable<I>> implements Comparable<Task<I>> {

    /**
     * The scheduled execution time, in absolute nanoseconds. See {@link System#nanoTime()}.
     */
    private final long time;

    private final I id;

    public Task(long time, I id) {
        this.time = time;
        this.id = id;
    }

    protected final long getTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected final I getId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected abstract void execute();

    @Override
    public final int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean equals(Object obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final int compareTo(Task<I> o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static <I extends Comparable<I>> int byTimeThenId(Task<I> t1, Task<I> t2) {
        final int timeComp = Long.compare(t1.time, t2.time);
        return timeComp != 0 ? timeComp : t1.id.compareTo(t2.id);
    }
}
