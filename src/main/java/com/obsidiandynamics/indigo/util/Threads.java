package com.obsidiandynamics.indigo.util;

import java.util.concurrent.*;
import java.util.concurrent.ForkJoinPool.*;
import java.util.function.*;
import com.obsidiandynamics.indigo.util.JvmVersionProvider.*;

public final class Threads {

    private Threads() {
    }

    public static void throttle(BooleanSupplier test, int tries, long penaltyMillis) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ThreadPoolExecutor prestartedFixedThreadPool(int numThreads) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ForkJoinPool cappedForkJoinPool(int parallelism, JvmVersion version) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ExecutorService autoPool(int parallelism, JvmVersion version) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Thread asyncDaemon(Runnable r, String threadName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
