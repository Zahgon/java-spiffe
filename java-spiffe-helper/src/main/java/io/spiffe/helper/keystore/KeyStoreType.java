package io.spiffe.helper.keystore;

/**
 * KeyStore types supported by the KeyStoreHelper.
 */
public enum KeyStoreType {

    JKS("jks"), PKCS12("pkcs12");

    private final String value;

    KeyStoreType(final String value) {
        this.value = value;
    }

    public String value() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static KeyStoreType getDefaultType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses an object to a KeyStoreType
     *
     * @param type an object representing a keystore type
     * @return an instance of a KeyStoreType
     * @throws IllegalArgumentException if the keystore type is unknown
     */
    public static KeyStoreType parse(final Object type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
