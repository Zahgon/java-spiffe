package io.spiffe.workloadapi.internal;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

public final class ThreadUtils {

    private ThreadUtils() {
    }

    public static void await(CountDownLatch latch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean await(CountDownLatch latch, long timeout, TimeUnit unit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
