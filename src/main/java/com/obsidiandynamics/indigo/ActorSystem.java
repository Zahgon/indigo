package com.obsidiandynamics.indigo;

import static com.obsidiandynamics.func.Functions.*;
import static com.obsidiandynamics.indigo.ActorRef.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.*;
import java.util.function.*;
import com.obsidiandynamics.func.*;
import com.obsidiandynamics.indigo.task.*;
import com.obsidiandynamics.indigo.util.*;

public final class ActorSystem implements Endpoint {

    public static final String COMMON_EXECUTOR_NAME = "common";

    /**
     * When draining, the maximum number of yields before putting the thread to sleep.
     */
    private static final int DRAIN_MAX_YIELDS = 10_000;

    /**
     * When draining, the number of milliseconds to sleep between checks.
     */
    private static final long DRAIN_SLEEP_MILLIS = 1;

    /**
     * A symbol for a task that's been cancelled.
     */
    private static final TimeoutTask CANCELLED = new TimeoutTask(0, new UUID(0, 0), null, null);

    private final long id = Crypto.machineRandom();

    private final ActorSystemConfig config;

    private final ExecutorService globalExecutor;

    private final Map<ActorRef, Activation> activations;

    private final Map<String, ActorSetup> setupRegistry = new HashMap<>();

    private final Integral64 busyActors;

    private final TaskScheduler timeoutScheduler;

    private final TaskScheduler backgroundScheduler;

    private final Reaper reaper = new Reaper(this);

    private final BlockingQueue<Throwable> errors = new LinkedBlockingQueue<>();

    private final BlockingQueue<Fault> deadLetterQueue = new LinkedBlockingQueue<>();

    private final Map<String, Executor> localExecutors = new HashMap<>();

    private final ActorRef[] ingressRefs;

    private long nextActivationId = Crypto.machineRandom();

    private volatile boolean shuttingDown;

    private volatile boolean running = true;

    private volatile boolean forciblyTerminated;

    private static final class ActorSetup {

        final Supplier<? extends Actor> factory;

        final ActorConfig actorConfig;

        ActorSetup(Supplier<? extends Actor> factory, ActorConfig actorConfig) {
            this.factory = factory;
            this.actorConfig = actorConfig;
        }
    }

    private ActorSystem(ActorSystemConfig config) {
        config.init();
        this.config = config;
        timeoutScheduler = config.enableTimeoutScheduler ? new TaskScheduler("TimeoutScheduler-" + getIdAsHex()) : null;
        backgroundScheduler = config.enableBackgroundScheduler ? new TaskScheduler("BackgroundScheduler-" + getIdAsHex()) : null;
        busyActors = config.integral64Provider.get();
        globalExecutor = config.executor.apply(new ExecutorParams(config.getParallelism(), new JvmVersionProvider.DefaultProvider().get()));
        ingressRefs = createIngressRefs(config.getIngressCount());
        activations = new ConcurrentHashMap<>(16, .75f, config.getParallelism());
        registerStandardActors();
        registerStandardExecutors();
        ifSet(timeoutScheduler, TaskScheduler::start);
        ifSet(backgroundScheduler, TaskScheduler::start);
        reaper.init();
    }

    private void registerStandardActors() {
        on(INGRESS).cue(StatelessLambdaActor::agent);
        on(EGRESS).withConfig(new ActorConfig() {

            {
                ephemeral = true;
            }
        }).cue(StatelessLambdaActor::agent);
    }

    private void registerStandardExecutors() {
        addExecutor(ForkJoinPool.commonPool()).named(COMMON_EXECUTOR_NAME);
    }

    String getIdAsHex() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static ActorRef[] createIngressRefs(int ingressCount) {
        final ActorRef[] refs = new ActorRef[ingressCount];
        for (int i = 0; i < ingressCount; i++) {
            refs[i] = ActorRef.of(INGRESS, String.valueOf(i));
        }
        return refs;
    }

    public ActorSystemConfig getConfig() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ActorSystem ingress(Consumer<Activation> act) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public IngressBuilder ingress() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void registerActor(String role, Supplier<? extends Actor> factory, ActorConfig actorConfig) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final class LocalExecutorBuilder {

        private final Executor executor;

        LocalExecutorBuilder(Executor executor) {
            this.executor = executor;
        }

        public ActorSystem named(String name) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public LocalExecutorBuilder addExecutor(Executor executor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ActorBuilder on(String role) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void send(Message message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void send(Message message, String preferredExecutorName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Executor getNamedExecutor(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void tell(ActorRef ref) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void tell(ActorRef ref, Object body) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T> CompletableFuture<T> ask(ActorRef ref) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     *  Asks an actor for a given request, returning a future. This method is intended to be called
     *  from outside the actor system.<p>
     *
     *  Although the consumer of the future is free to set their own timeout when calling <code>get()</code>,
     *  the actor system will impose a default upper bound on the timeout, after which a
     *  <code>TimeoutException</code> is thrown. To override this limit, call the overloaded
     *  <code>ask()</code> that takes a <code>timeoutMillisUpperBound</code> argument.
     *
     *  @param <T> The future's type.
     *  @param ref The target actor.
     *  @param requestBody The request body.
     *  @return A future.
     */
    public <T> CompletableFuture<T> ask(ActorRef ref, Object requestBody) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     *  Asks an actor for a given request, returning a future. This method is intended to be called
     *  from outside the actor system.<p>
     *
     *  This method provides the ability to override the default upper bound on the timeout that is
     *  set in <code>ActorSystemConfig</code>.
     *
     *  @param <T> The future's type.
     *  @param ref The target actor.
     *  @param timeoutMillisUpperBound The upper bound on the timeout. Beyond this time, the future
     *                                 will yield a <code>TimeoutException</code>.
     *  @param requestBody The request body.
     *  @return A future.
     */
    public <T> CompletableFuture<T> ask(ActorRef ref, long timeoutMillisUpperBound, Object requestBody) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void addToDeadLetterQueue(Fault fault) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Fault> getDeadLetterQueue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void incBusyActors() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void decBusyActors() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void addError(Throwable t) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     *  Determines whether this actor system is in the process of being shut down.
     *
     *  @return True if shutdown is in progress.
     */
    public boolean isShuttingDown() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     *  Determines whether the actor system is operational.
     *
     *  @return True if the system is operational; false if it has been shut down.
     */
    public boolean isRunning() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     *  Forces the timeout of any in-flight request-response style messages, as well as any future
     *  messages enqueued after this call.
     */
    public void forceTimeout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     *  Waits until all actors have completely drained their mailbox backlog, returning an approximation
     *  of the number of backlogged actors. If the actor system was forcibly terminated (if an error was
     *  caught internally), then this method will return {@code 0} without waiting for the actors to drain.
     *
     *  @param timeoutMillis The maximum amount of time to wait, or 0 for indefinite.
     *  @return The approximate number of backlogged actors remaining, in the range of 0 to the number of activated actors.
     *  @throws InterruptedException If the thread is interrupted.
     *  @throws UnhandledMultiException If any unhandled exceptions were accumulated.
     */
    public long drain(long timeoutMillis) throws InterruptedException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void checkUncaughtExceptions() {
        if (!errors.isEmpty()) {
            final List<Throwable> errorsReturn = new ArrayList<>(errors.size());
            for (; ; ) {
                final Throwable error = errors.poll();
                if (error != null) {
                    errorsReturn.add(error);
                } else {
                    break;
                }
            }
            throw new UnhandledMultiException(errorsReturn.toArray(new Throwable[0]));
        }
    }

    private Activation activate(ActorRef ref, Executor preferredExecutor) {
        final Activation cached = ref.getCachedActivation();
        if (cached != null) {
            return cached;
        }
        final Activation existing = activations.get(ref);
        if (existing != null) {
            ref.setCachedActivation(existing);
            return existing;
        } else {
            synchronized (activations) {
                final Activation existing2 = activations.get(ref);
                if (existing2 != null) {
                    ref.setCachedActivation(existing2);
                    return existing2;
                } else {
                    final Activation created = createActivation(ref, preferredExecutor != null ? preferredExecutor : globalExecutor);
                    activations.put(ref, created);
                    ref.setCachedActivation(created);
                    return created;
                }
            }
        }
    }

    void dispose(ActorRef ref) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    TaskScheduler getTimeoutScheduler() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    TaskScheduler getBackgroundScheduler() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Reaper getReaper() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void reap() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Activation createActivation(ActorRef ref, Executor executor) {
        final ActorSetup setup = setupRegistry.get(ref.role());
        if (setup == null)
            throw new NoSuchRoleException("No setup for actor of role " + ref.role());
        final Actor actor = setup.factory.get();
        final Activation activation = setup.actorConfig.activationFactory.create(nextActivationId++, ref, this, setup.actorConfig, actor, executor);
        return activation;
    }

    /**
     *  Drains the actor system of any pending tasks and terminates it.<p>
     *
     *  This method suppresses an <code>InterruptedException</code> and will re-assert the interrupt
     *  prior to returning.
     */
    public void shutdownSilently() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     *  Shuts down the actor system with the option of draining it of any pending tasks.<p>
     *
     *  This method suppresses an <code>InterruptedException</code> and will re-assert the interrupt
     *  prior to returning.
     *
     *  @param drain If set, will block until the actor system is drained of pending tasks.
     */
    public void shutdownSilently(boolean drain) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static <T, X extends Throwable> void ifSet(T value, CheckedConsumer<? super T, ? extends X> operation) throws X {
        if (value != null)
            operation.accept(value);
    }

    void terminate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     *  Drains the actor system of any pending tasks and terminates it.
     *
     *  @throws InterruptedException If the thread was interrupted.
     */
    public void shutdown() throws InterruptedException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     *  Shuts down the actor system with the option of draining it of any pending tasks.
     *
     *  @param drain If set, will block until the actor system is drained of pending tasks.
     *  @throws InterruptedException If the thread was interrupted.
     */
    public void shutdown(boolean drain) throws InterruptedException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ActorSystem create() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ActorSystem create(ActorSystemConfig config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
