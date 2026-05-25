package io.spiffe.internal;

public enum AsymmetricKeyAlgorithm {

    RSA("RSA"), EC("EC");

    private final String value;

    AsymmetricKeyAlgorithm(final String value) {
        this.value = value;
    }

    public String value() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static AsymmetricKeyAlgorithm parse(String a) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
