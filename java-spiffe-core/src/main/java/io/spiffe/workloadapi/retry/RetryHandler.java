package io.spiffe.workloadapi.retry;

import java.time.Duration;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/**
 * Provides methods to schedule the execution of retries based on a backoff policy.
 */
public class RetryHandler {

    private final ScheduledExecutorService executor;

    private final ExponentialBackoffPolicy exponentialBackoffPolicy;

    private Duration nextDelay;

    private int retryCount;

    public RetryHandler(final ExponentialBackoffPolicy exponentialBackoffPolicy, final ScheduledExecutorService executor) {
        this.nextDelay = exponentialBackoffPolicy.getInitialDelay();
        this.exponentialBackoffPolicy = exponentialBackoffPolicy;
        this.executor = executor;
    }

    /**
     * Schedule to execute a Runnable, based on the backoff policy
     * Updates the next delay and retries count.
     *
     * @param runnable the task to be scheduled for execution
     */
    public void scheduleRetry(final Runnable runnable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns true is a new retry should be performs, according the the Retry Policy.
     * @return true is a new retry should be performs, according the the Retry Policy
     */
    public boolean shouldRetry() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Reset state of RetryHandle to initial values.
     */
    public void reset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Duration getNextDelay() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getRetryCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
