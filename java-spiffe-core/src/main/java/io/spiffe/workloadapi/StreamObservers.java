package io.spiffe.workloadapi;

import io.grpc.Context;
import io.grpc.Status;
import io.grpc.stub.StreamObserver;
import io.spiffe.bundle.jwtbundle.JwtBundleSet;
import io.spiffe.bundle.x509bundle.X509BundleSet;
import io.spiffe.exception.JwtBundleException;
import io.spiffe.exception.X509BundleException;
import io.spiffe.exception.X509ContextException;
import io.spiffe.workloadapi.grpc.SpiffeWorkloadAPIGrpc;
import io.spiffe.workloadapi.grpc.Workload;
import io.spiffe.workloadapi.retry.RetryHandler;
import java.util.logging.Level;
import java.util.logging.Logger;

final class StreamObservers {

    private static final Logger log = Logger.getLogger(StreamObservers.class.getName());

    private static final String INVALID_ARGUMENT = "INVALID_ARGUMENT";

    private static final String STREAM_IS_COMPLETED = "Workload API stream is completed";

    private StreamObservers() {
    }

    static StreamObserver<Workload.X509SVIDResponse> getX509ContextStreamObserver(final Watcher<X509Context> watcher, final RetryHandler retryHandler, final Context.CancellableContext cancellableContext, final SpiffeWorkloadAPIGrpc.SpiffeWorkloadAPIStub workloadApiAsyncStub) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static StreamObserver<Workload.X509BundlesResponse> getX509BundlesStreamObserver(final Watcher<X509BundleSet> watcher, final RetryHandler retryHandler, final Context.CancellableContext cancellableContext, final SpiffeWorkloadAPIGrpc.SpiffeWorkloadAPIStub workloadApiAsyncStub) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static StreamObserver<Workload.JWTBundlesResponse> getJwtBundleStreamObserver(final Watcher<JwtBundleSet> watcher, final RetryHandler retryHandler, final Context.CancellableContext cancellableContext, final SpiffeWorkloadAPIGrpc.SpiffeWorkloadAPIStub workloadApiAsyncStub) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static boolean isErrorNotRetryable(Throwable t) {
        return INVALID_ARGUMENT.equals(Status.fromThrowable(t).getCode().name());
    }

    private static Workload.X509SVIDRequest newX509SvidRequest() {
        return Workload.X509SVIDRequest.newBuilder().build();
    }

    private static Workload.X509BundlesRequest newX509BundlesRequest() {
        return Workload.X509BundlesRequest.newBuilder().build();
    }

    private static Workload.JWTBundlesRequest newJwtBundlesRequest() {
        return Workload.JWTBundlesRequest.newBuilder().build();
    }
}
