package com.obsidiandynamics.indigo;

import static com.obsidiandynamics.indigo.util.PropertyUtils.*;
import java.io.*;
import java.util.concurrent.*;
import com.obsidiandynamics.assertion.*;

public class Diagnostics {

    public static final class Key {

        public static final String TRACE_ENABLED = "indigo.diagnostics.traceEnabled";

        public static final String LOG_SIZE = "indigo.diagnostics.logSize";

        private Key() {
        }
    }

    /**
     * Whether tracing should be enabled.
     */
    public boolean traceEnabled = get(Key.TRACE_ENABLED, Boolean::parseBoolean, false);

    /**
     * The upper bound on the size of the trace log. Beyond this, truncation from the head (least recent) occurs.
     */
    public int logSize = get(Key.LOG_SIZE, Integer::parseInt, 100_000);

    private final BlockingQueue<LogEntry> log = new LinkedBlockingQueue<>();

    final void init() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static final class LogEntry {

        private final String format;

        private final Object[] args;

        LogEntry(String format, Object... args) {
            this.format = format;
            this.args = args;
        }

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public boolean traceMacro(String format, Object... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void trace(String format, Object... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public LogEntry[] getLog() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void print(PrintStream out) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
