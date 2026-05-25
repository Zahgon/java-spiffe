package io.spiffe.helper.keystore;

import io.spiffe.bundle.x509bundle.X509Bundle;
import io.spiffe.exception.SocketEndpointAddressException;
import io.spiffe.exception.WatcherException;
import io.spiffe.helper.exception.KeyStoreHelperException;
import io.spiffe.spiffeid.TrustDomain;
import io.spiffe.workloadapi.DefaultWorkloadApiClient;
import io.spiffe.workloadapi.Watcher;
import io.spiffe.workloadapi.WorkloadApiClient;
import io.spiffe.workloadapi.X509Context;
import org.apache.commons.lang3.StringUtils;
import java.io.Closeable;
import java.io.IOException;
import java.nio.file.Path;
import java.security.KeyStoreException;
import java.security.cert.X509Certificate;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CountDownLatch;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Helper for storing X.509 SVIDs and bundles that are automatically fetched and rotated via the Workload API,
 * in a Java KeyStore and a TrustStore in files in disk.
 * <p>
 * It stores the Private Key along with the chain of X.509 certificates in a KeyStore, and the
 * trusted bundles in a separate KeyStore (TrustStore).
 * <p>
 * The underlying workload api client uses a backoff retry policy to reconnect to the Workload API
 * when the connection is lost.
 */
public class KeyStoreHelper implements Closeable {

    private static final Logger log = Logger.getLogger(KeyStoreHelper.class.getName());

    // case insensitive private key default alias
    static final String DEFAULT_ALIAS = "spiffe";

    // stores private key and chain of certificates
    private final KeyStore keyStore;

    // stores trusted bundles
    private final KeyStore trustStore;

    // password that protects the private key
    private final String keyPass;

    // alias of the private key entry (case-insensitive)
    private final String keyAlias;

    private final WorkloadApiClient workloadApiClient;

    private volatile boolean closed;

    private volatile CountDownLatch countDownLatch;

    /**
     * Creates an instance of a KeyStoreHelper for fetching X.509 SVIDs and bundles
     * from a Workload API and store them in a binary Java KeyStore in disk.
     *
     * @param options an instance of {@link KeyStoreOptions}
     * @return an instance of a KeyStoreHelper
     * @throws SocketEndpointAddressException if the socket endpoint address is not valid
     * @throws KeyStoreHelperException        if the KeyStoreHelper cannot be created
     * @throws KeyStoreException if the underlying java KeyStore and TrustStore cannot be created
     */
    public static KeyStoreHelper create(KeyStoreOptions options) throws SocketEndpointAddressException, KeyStoreHelperException, KeyStoreException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets the instance to run fetching and storing the X.509 SVIDs and Bundles.
     *
     * @param keepRunning if true, the process will block receiving and storing updates, otherwise it blocks only until
     *                    the first X.509 context is received and stored.
     * @throws KeyStoreHelperException if there is an error fetching or storing the X.509 SVIDs and Bundles
     */
    public void run(boolean keepRunning) throws KeyStoreHelperException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Closes the KeyStoreHelper instance.
     */
    @Override
    public void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void countDown() {
        if (countDownLatch != null) {
            countDownLatch.countDown();
        }
    }

    private KeyStoreHelper(KeyStore keyStore, KeyStore trustStore, String keyPass, String keyAlias, WorkloadApiClient workloadApiClient) {
        this.keyStore = keyStore;
        this.trustStore = trustStore;
        this.keyPass = keyPass;
        this.keyAlias = keyAlias;
        this.workloadApiClient = workloadApiClient;
    }

    private static KeyStore createKeyStore(KeyStoreOptions options, Path keyStorePath, String keyStorePass) throws KeyStoreException {
        return KeyStore.builder().keyStoreFilePath(keyStorePath).keyStoreType(options.keyStoreType).keyStorePassword(keyStorePass).build();
    }

    private static WorkloadApiClient createNewClient(final String spiffeSocketPath) throws SocketEndpointAddressException {
        final DefaultWorkloadApiClient.ClientOptions clientOptions = DefaultWorkloadApiClient.ClientOptions.builder().spiffeSocketPath(spiffeSocketPath).build();
        return DefaultWorkloadApiClient.newClient(clientOptions);
    }

    private void setX509ContextWatcher(boolean keepRunning) {
        countDownLatch = new CountDownLatch(1);
        workloadApiClient.watchX509Context(new Watcher<X509Context>() {

            @Override
            public void onUpdate(X509Context update) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public void onError(Throwable e) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        });
        await(countDownLatch);
    }

    private void storeX509ContextUpdate(final X509Context update) throws KeyStoreException {
        final PrivateKeyEntry privateKeyEntry = PrivateKeyEntry.builder().alias(keyAlias).password(keyPass).privateKey(update.getDefaultSvid().getPrivateKey()).certificateChain(update.getDefaultSvid().getChainArray()).build();
        keyStore.storePrivateKeyEntry(privateKeyEntry);
        for (final Map.Entry<TrustDomain, X509Bundle> entry : update.getX509BundleSet().getBundles().entrySet()) {
            TrustDomain trustDomain = entry.getKey();
            X509Bundle bundle = entry.getValue();
            storeBundle(trustDomain, bundle);
        }
        log.log(Level.INFO, "Stored X.509 context update in Java KeyStore");
    }

    private void storeBundle(TrustDomain trustDomain, X509Bundle bundle) throws KeyStoreException {
        int index = 0;
        for (X509Certificate certificate : bundle.getX509Authorities()) {
            final AuthorityEntry authorityEntry = AuthorityEntry.builder().alias(generateAlias(trustDomain, index)).certificate(certificate).build();
            trustStore.storeAuthorityEntry(authorityEntry);
        }
    }

    private String generateAlias(final TrustDomain trustDomain, int index) {
        return trustDomain.getName().concat(".").concat(String.valueOf(index));
    }

    private boolean isClosed() {
        synchronized (this) {
            return closed;
        }
    }

    private void await(final CountDownLatch latch) {
        try {
            latch.await();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    /**
     * Options for creating a {@link KeyStoreHelper}.
     * <p>
     * <code>keyStorePath</code> Absolute path to File storing the Key Store. must not be null.
     * <p>
     * <code>trustStorePath</code> Absolute path to File storing the Trust Store. must not be null.
     * <p>
     * <code>keyStoreType</code>
     * The type of keystore. Only JKS and PKCS12 are supported. If it's not provided, PKCS12 is used
     * See the KeyStore section in the <a href=
     * "https://docs.oracle.com/javase/8/docs/technotes/guides/security/StandardNames.html#KeyStore">
     * Java Cryptography Architecture Standard Algorithm Name Documentation</a>
     * for information about standard keystore types.
     * <p>
     * The same type is used for both the KeyStore and the TrustStore.
     * <p>
     * Optional. Default is PKCS12.
     * <p>
     * <code>keyStorePass</code> The password to generate the keystore integrity check.
     * <p>
     * <code>trustStorePass</code> The password to generate the truststore integrity check.
     * <p>
     * <code>keyPass</code> The password to protect the key.
     * <p>
     * <code>keyAlias</code> Alias of the keyEntry. Default: spiffe
     * Note: java keystore aliases are case-insensitive.
     * <p>
     * <code>spiffeSocketPath</code> Optional SPIFFE Endpoint Socket address,
     * if absent, SPIFFE_ENDPOINT_SOCKET env variable is used.
     * <p>
     * <code>client</code> Optional. The a {@link WorkloadApiClient} to fetch the X.509 materials from the Workload API.
     */
    public static class KeyStoreOptions {

        private Path keyStorePath;

        private Path trustStorePath;

        private KeyStoreType keyStoreType;

        private String keyStorePass;

        private String trustStorePass;

        private String keyPass;

        private String keyAlias;

        private String spiffeSocketPath;

        private WorkloadApiClient workloadApiClient;

        public KeyStoreOptions(Path keyStorePath, Path trustStorePath, String keyStorePass, String trustStorePass, String keyPass, KeyStoreType keyStoreType, String keyAlias, WorkloadApiClient workloadApiClient, String spiffeSocketPath) {
            this.keyStorePath = Objects.requireNonNull(keyStorePath, "keyStorePath must not be null");
            this.trustStorePath = Objects.requireNonNull(trustStorePath, "trustStorePath must not be null");
            this.keyStorePass = Objects.requireNonNull(keyStorePass, "keyStorePass must not be null");
            this.trustStorePass = Objects.requireNonNull(trustStorePass, "trustStorePass must not be null");
            this.keyPass = Objects.requireNonNull(keyPass, "keyPass must not be null");
            this.keyStoreType = keyStoreType;
            this.keyAlias = keyAlias;
            this.workloadApiClient = workloadApiClient;
            this.spiffeSocketPath = spiffeSocketPath;
        }

        public static Builder builder() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static final class Builder {

            private Path keyStorePath;

            private Path trustStorePath;

            private KeyStoreType keyStoreType;

            private String keyStorePass;

            private String trustStorePass;

            private String keyPass;

            private String keyAlias;

            private String spiffeSocketPath;

            private WorkloadApiClient workloadApiClient;

            public Builder keyStorePath(Path keyStorePath) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            public Builder trustStorePath(Path trustStorePath) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            public Builder keyStorePass(String keyStorePass) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            public Builder trustStorePass(String trustStorePass) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            public Builder keyPass(String keyPass) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            public Builder keyStoreType(KeyStoreType keyStoreType) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            public Builder keyAlias(String keyAlias) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            public Builder workloadApiClient(WorkloadApiClient workloadApiClient) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            public Builder spiffeSocketPath(String spiffeSocketPath) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            public KeyStoreOptions build() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }

        public Path getKeyStorePath() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Path getTrustStorePath() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public KeyStoreType getKeyStoreType() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public String getKeyStorePass() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public String getTrustStorePass() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public String getKeyPass() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public String getKeyAlias() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public String getSpiffeSocketPath() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public WorkloadApiClient getWorkloadApiClient() {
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
}
