package io.spiffe.helper.keystore;

import java.security.cert.X509Certificate;

class AuthorityEntry {

    String alias;

    X509Certificate certificate;

    AuthorityEntry(final String alias, final X509Certificate certificate) {
        this.alias = alias;
        this.certificate = certificate;
    }

    public String getAlias() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public X509Certificate getCertificate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class Builder {

        private String alias;

        private X509Certificate certificate;

        public Builder alias(String alias) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder certificate(X509Certificate certificate) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public AuthorityEntry build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
