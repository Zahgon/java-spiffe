package io.spiffe.helper.keystore;

import java.security.Key;
import java.security.cert.X509Certificate;
import java.util.Arrays;
import java.util.Objects;

class PrivateKeyEntry {

    private final String alias;

    private final Key privateKey;

    private final String password;

    private final X509Certificate[] certificateChain;

    PrivateKeyEntry(final String alias, final Key privateKey, final String password, final X509Certificate... certificateChain) {
        this.alias = alias;
        this.privateKey = privateKey;
        this.password = password;
        this.certificateChain = certificateChain != null ? certificateChain.clone() : null;
    }

    public String getAlias() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Key getPrivateKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getPassword() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public X509Certificate[] getCertificateChain() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static final class Builder {

        private String alias;

        private Key privateKey;

        private String password;

        private X509Certificate[] certificateChain;

        public Builder alias(String alias) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder privateKey(Key privateKey) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder password(String password) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder certificateChain(X509Certificate... certificateChain) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public PrivateKeyEntry build() {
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
