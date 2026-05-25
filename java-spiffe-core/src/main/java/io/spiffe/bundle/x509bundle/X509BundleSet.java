package io.spiffe.bundle.x509bundle;

import io.spiffe.bundle.BundleSource;
import io.spiffe.exception.BundleNotFoundException;
import io.spiffe.spiffeid.TrustDomain;
import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Represents a set of X.509 bundles keyed by trust domain.
 */
public final class X509BundleSet implements BundleSource<X509Bundle> {

    private final Map<TrustDomain, X509Bundle> bundles;

    private X509BundleSet(Map<TrustDomain, X509Bundle> bundles) {
        this.bundles = new ConcurrentHashMap<>(bundles);
    }

    private X509BundleSet() {
        this.bundles = new ConcurrentHashMap<>();
    }

    /**
     * Creates a new X.509 bundle set from a list of X.509 bundles.
     *
     * @param bundles Collection of {@link X509Bundle}
     * @return a {@link X509BundleSet} initialized with the list of bundles
     */
    public static X509BundleSet of(Collection<X509Bundle> bundles) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a new X.509 bundle empty.
     *
     * @return a {@link X509BundleSet}
     */
    public static X509BundleSet emptySet() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Adds an X.509 bundle to this Set, if the trust domain already exists,
     * replaces the bundle.
     *
     * @param x509Bundle a {@link X509Bundle}
     */
    public void put(X509Bundle x509Bundle) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the X.509 bundle associated to the trust domain.
     *
     * @param trustDomain an instance of a {@link TrustDomain}
     * @return the {@link X509Bundle} associated to the given trust domain
     * @throws BundleNotFoundException if no bundle could be found for the given trust domain
     */
    @Override
    public X509Bundle getBundleForTrustDomain(TrustDomain trustDomain) throws BundleNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the X.509 bundles of this X.509 Bundle Set.
     *
     * @return the X.509 bundles of this X.509 Bundle Set
     */
    public Map<TrustDomain, X509Bundle> getBundles() {
        throw new UnsupportedOperationException("STUB: not implemented");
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
