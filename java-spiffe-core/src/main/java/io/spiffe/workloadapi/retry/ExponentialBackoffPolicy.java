package io.spiffe.workloadapi.retry;

import java.time.Duration;
import java.util.Objects;
import java.util.function.UnaryOperator;

/**
 * Represents a backoff policy for performing retries using exponential increasing delays.
 */
public class ExponentialBackoffPolicy {

    public static final ExponentialBackoffPolicy DEFAULT = new ExponentialBackoffPolicy();

    // Retry indefinitely, default behavior.
    public static final int UNLIMITED_RETRIES = 0;

    private static final int BACKOFF_MULTIPLIER = 2;

    // The first backoff delay period.
    private Duration initialDelay = Duration.ofSeconds(1);

    // Max time of delay for the backoff period.
    private Duration maxDelay = Duration.ofSeconds(60);

    // Max number of retries, unlimited by default.
    private int maxRetries = UNLIMITED_RETRIES;

    private int backoffMultiplier = BACKOFF_MULTIPLIER;

    private UnaryOperator<Duration> backoffFunction = d -> d.multipliedBy(backoffMultiplier);

    public ExponentialBackoffPolicy(Duration initialDelay, Duration maxDelay, int maxRetries, int backoffMultiplier) {
        this.initialDelay = initialDelay != null ? initialDelay : Duration.ofSeconds(1);
        this.maxDelay = maxDelay != null ? maxDelay : Duration.ofSeconds(60);
        this.maxRetries = maxRetries != 0 ? maxRetries : UNLIMITED_RETRIES;
        this.backoffMultiplier = backoffMultiplier != 0 ? backoffMultiplier : BACKOFF_MULTIPLIER;
        this.backoffFunction = d -> d.multipliedBy(this.backoffMultiplier);
    }

    private ExponentialBackoffPolicy() {
    }

    public Duration getInitialDelay() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Duration getMaxDelay() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getMaxRetries() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getBackoffMultiplier() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public UnaryOperator<Duration> getBackoffFunction() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static final class Builder {

        private Duration initialDelay;

        private Duration maxDelay;

        private int maxRetries;

        private int backoffMultiplier;

        public Builder initialDelay(Duration initialDelay) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder maxDelay(Duration maxDelay) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder maxRetries(int maxRetries) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder backoffMultiplier(int backoffMultiplier) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public ExponentialBackoffPolicy build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Calculate the nextDelay based on a currentDelay, applying the backoff function
     * If the calculated delay is greater than maxDelay, it returns maxDelay.
     *
     * @param currentDelay a {@link Duration} representing the current delay
     * @return a {@link Duration} representing the next delay
     */
    public Duration nextDelay(final Duration currentDelay) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns false if the RetryPolicy is configured with UNLIMITED_RETRIES
     * or if the retriesCount param is lower than the maxRetries.
     *
     * @param retriesCount the current number of retries
     * @return true if the number of retries reached the max number of retries, false otherwise
     */
    public boolean reachedMaxRetries(final int retriesCount) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Duration calculateNextDelay(final Duration currentDelay) {
        Duration next = backoffFunction.apply(currentDelay);
        if (next.compareTo(maxDelay) > 0) {
            return maxDelay;
        }
        return next;
    }

    @Override
    public boolean equals(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
