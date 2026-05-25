package io.spiffe.bundle.jwtbundle;

import io.spiffe.bundle.BundleSource;
import io.spiffe.exception.BundleNotFoundException;
import io.spiffe.spiffeid.TrustDomain;
import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Represents a set of JWT bundles keyed by trust domain.
 */
public final class JwtBundleSet implements BundleSource<JwtBundle> {

    private final Map<TrustDomain, JwtBundle> bundles;

    private JwtBundleSet(final Map<TrustDomain, JwtBundle> bundles) {
        this.bundles = new ConcurrentHashMap<>(bundles);
    }

    private JwtBundleSet() {
        this.bundles = new ConcurrentHashMap<>();
    }

    /**
     * Creates a JWT bundle set from the list of JWT bundles.
     *
     * @param bundles Collection of {@link JwtBundle}
     * @return a {@link JwtBundleSet}
     */
    public static JwtBundleSet of(Collection<JwtBundle> bundles) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a JWT bundle set empty.
     *
     * @return a {@link JwtBundleSet}
     */
    public static JwtBundleSet emptySet() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets the JWT bundle associated to a trust domain.
     *
     * @param trustDomain an instance of a {@link TrustDomain}
     * @return a {@link JwtBundle} associated to the given trust domain
     * @throws BundleNotFoundException if no bundle could be found for the given trust domain
     */
    @Override
    public JwtBundle getBundleForTrustDomain(TrustDomain trustDomain) throws BundleNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the map of JWT bundles keyed by trust domain.
     *
     * @return the map of JWT bundles keyed by trust domain
     */
    public Map<TrustDomain, JwtBundle> getBundles() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Adds JWT bundle to this set, if the trust domain already exists
     * replace the bundle.
     *
     * @param jwtBundle an instance of a JwtBundle.
     */
    public void put(JwtBundle jwtBundle) {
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
