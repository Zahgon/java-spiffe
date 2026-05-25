package io.spiffe.provider;

import java.io.InputStream;
import java.io.OutputStream;
import java.security.Key;
import java.security.KeyStoreSpi;
import java.security.cert.Certificate;
import java.time.Instant;
import java.util.Collections;
import java.util.Date;
import java.util.Enumeration;
import java.util.Objects;
import static java.util.Collections.enumeration;
import static io.spiffe.provider.SpiffeProviderConstants.DEFAULT_ALIAS;

/**
 * This class is required by the Java Provider Architecture, but since this Provider
 * doesn't use certificates stored in a KeyStore, the only purpose of this class is
 * to return the ALIAS that is handled by this SPIFFE Provider implementation.
 */
public final class SpiffeKeyStore extends KeyStoreSpi {

    private static final int NUMBER_OF_ENTRIES = 1;

    @Override
    public Key engineGetKey(final String alias, final char[] password) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Certificate[] engineGetCertificateChain(final String alias) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Certificate engineGetCertificate(final String alias) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Date engineGetCreationDate(final String alias) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void engineSetKeyEntry(final String alias, final Key key, final char[] password, final Certificate[] chain) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void engineSetKeyEntry(final String alias, final byte[] key, final Certificate[] chain) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void engineSetCertificateEntry(final String alias, final Certificate cert) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void engineDeleteEntry(final String alias) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Enumeration<String> engineAliases() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean engineContainsAlias(final String alias) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int engineSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean engineIsKeyEntry(final String alias) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean engineIsCertificateEntry(final String alias) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String engineGetCertificateAlias(final Certificate cert) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void engineStore(final OutputStream stream, final char[] password) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void engineLoad(final InputStream stream, final char[] password) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
