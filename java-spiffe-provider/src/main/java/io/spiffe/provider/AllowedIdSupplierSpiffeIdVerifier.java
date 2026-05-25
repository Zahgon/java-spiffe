package io.spiffe.provider;

import io.spiffe.spiffeid.SpiffeId;
import java.security.cert.X509Certificate;
import java.util.Set;
import java.util.function.Supplier;

public class AllowedIdSupplierSpiffeIdVerifier implements SpiffeIdVerifier {

    private final Supplier<Set<SpiffeId>> allowedSpiffeIdsSupplier;

    public AllowedIdSupplierSpiffeIdVerifier(Supplier<Set<SpiffeId>> allowedSpiffeIdsSupplier) {
        this.allowedSpiffeIdsSupplier = allowedSpiffeIdsSupplier;
    }

    @Override
    public void verify(SpiffeId spiffeId, X509Certificate[] verifiedChain) throws SpiffeVerificationException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
