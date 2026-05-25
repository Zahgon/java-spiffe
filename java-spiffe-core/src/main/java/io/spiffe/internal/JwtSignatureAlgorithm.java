package io.spiffe.internal;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/**
 * Represents JWT Signature Supported Algorithms.
 */
public enum JwtSignatureAlgorithm {

    /**
     * ECDSA algorithm using SHA-256 hash algorithm.
     */
    ES256("ES256"),
    /**
     * ECDSA algorithm using SHA-384 hash algorithm.
     */
    ES384("ES384"),
    /**
     * ECDSA algorithm using SHA-512 hash algorithm.
     */
    ES512("ES512"),
    /**
     * RSASSA-PKCS1-v1_5 algorithm using SHA-256 hash algorithm.
     */
    RS256("RS256"),
    /**
     * RSASSA-PKCS1-v1_5 signature algorithm using SHA-384 hash algorithm.
     */
    RS384("RS384"),
    /**
     * RSASSA-PKCS1-v1_5 signature algorithm using SHA-512 hash algorithm.
     */
    RS512("RS512"),
    /**
     * RSASSA-PSS signature using SHA-256 and MGF1 padding with SHA-256.
     */
    PS256("PS256"),
    /**
     * RSASSA-PSS using SHA-384 and MGF1 padding with SHA-384.
     */
    PS384("PS384"),
    /**
     * RSASSA-PSS using SHA-512 and MGF1 padding with SHA-512.
     */
    PS512("PS512");

    private final String name;

    JwtSignatureAlgorithm(final String name) {
        this.name = name;
    }

    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Represents families of algorithms.
     */
    public enum Family {

        RSA("RSA", RS256, RS384, RS512, PS256, PS384, PS512), EC("EC", ES256, ES384, ES512);

        private final String name;

        private final Set<JwtSignatureAlgorithm> algorithms;

        Family(final String name, final JwtSignatureAlgorithm... algs) {
            this.name = name;
            algorithms = new HashSet<>();
            Collections.addAll(algorithms, algs);
        }

        public String getName() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public boolean contains(final JwtSignatureAlgorithm a) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static Family parse(final String s) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static JwtSignatureAlgorithm parse(String s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
