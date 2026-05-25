package io.spiffe.workloadapi;

import java.time.Duration;
import java.util.Objects;

/**
 * Options to configure a {@link JwtSource}.
 * <p>
 * <code>spiffeSocketPath</code> Address to the Workload API, if it is not set, the default address will be used.
 * <p>
 * <code>initTimeout</code> Timeout for initializing the instance. If it is not defined, the timeout is read
 * from the System property `spiffe.newJwtSource.timeout'. If this is also not defined, no default timeout is applied.
 * <p>
 * <code>workloadApiClient</code> A custom instance of a {@link WorkloadApiClient}, if it is not set,
 * a new client will be created.
 */
public class JwtSourceOptions {

    private String spiffeSocketPath;

    private Duration initTimeout;

    private WorkloadApiClient workloadApiClient;

    public JwtSourceOptions(String spiffeSocketPath, WorkloadApiClient workloadApiClient, Duration initTimeout) {
        this.spiffeSocketPath = spiffeSocketPath;
        this.workloadApiClient = workloadApiClient;
        this.initTimeout = initTimeout;
    }

    public String getSpiffeSocketPath() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Duration getInitTimeout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public WorkloadApiClient getWorkloadApiClient() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSpiffeSocketPath(String spiffeSocketPath) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setInitTimeout(Duration initTimeout) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setWorkloadApiClient(WorkloadApiClient workloadApiClient) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static final class Builder {

        private String spiffeSocketPath;

        private Duration initTimeout;

        private WorkloadApiClient workloadApiClient;

        public Builder spiffeSocketPath(String spiffeSocketPath) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder initTimeout(Duration initTimeout) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder workloadApiClient(WorkloadApiClient workloadApiClient) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public JwtSourceOptions build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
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
