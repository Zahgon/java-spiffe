package io.spiffe.spiffeid;

import io.spiffe.exception.InvalidSpiffeIdException;
import org.apache.commons.lang3.StringUtils;
import java.util.Objects;
import static io.spiffe.spiffeid.TrustDomain.isValidTrustDomainChar;

/**
 * Represents a SPIFFE ID as defined in the SPIFFE standard.
 * <p>
 * @see <a href="https://github.com/spiffe/spiffe/blob/master/standards/SPIFFE-ID.md">https://github.com/spiffe/spiffe/blob/master/standards/SPIFFE-ID.md</a>
 */
public final class SpiffeId {

    static final String SPIFFE_SCHEME = "spiffe";

    static final String SCHEME_PREFIX = SPIFFE_SCHEME + "://";

    static final String EMPTY = "Cannot be empty";

    static final String MISSING_TRUST_DOMAIN = "Trust domain is missing";

    static final String WRONG_SCHEME = "Scheme is missing or invalid";

    static final String BAD_TRUST_DOMAIN_CHAR = "Trust domain characters are limited to lowercase letters, numbers, dots, dashes, and underscores";

    static final String BAD_PATH_SEGMENT_CHAR = "Path segment characters are limited to letters, numbers, dots, dashes, and underscores";

    static final String DOT_SEGMENT = "Path cannot contain dot segments";

    static final String EMPTY_SEGMENT = "Path cannot contain empty segments";

    static final String TRAILING_SLASH = "Path cannot have a trailing slash";

    static final String MISSING_LEADING_SLASH = "Path must start with '/'";

    private final TrustDomain trustDomain;

    private final String path;

    private SpiffeId(TrustDomain trustDomain, String path) {
        this.trustDomain = Objects.requireNonNull(trustDomain, "trustDomain must not be null");
        this.path = path;
    }

    /**
     * Returns a new SPIFFE ID in the given trust domain with joined
     * path segments. The path segments must be valid according to the SPIFFE
     * specification and must not contain path separators.
     * See https://github.com/spiffe/spiffe/blob/main/standards/SPIFFE-ID.md#22-path
     *
     * @param trustDomain an instance of a {@link TrustDomain}
     * @param segments    a list of string path segments
     * @return a {@link SpiffeId}
     * @throws InvalidSpiffeIdException if a given path segment contains an invalid char or empty or dot segment
     */
    public static SpiffeId fromSegments(TrustDomain trustDomain, String... segments) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses a SPIFFE ID from a string (e.g. spiffe://example.org/test).
     *
     * @param id a String representing a SPIFFE ID
     * @return A {@link SpiffeId}
     * @throws IllegalArgumentException if the given string is empty
     * @throws InvalidSpiffeIdException if the given string id contain an invalid scheme, invalid char or empty or dot segment
     */
    public static SpiffeId parse(final String id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns true if the trust domain of this SPIFFE ID is the same as trust domain given as parameter.
     *
     * @param trustDomain an instance of a {@link TrustDomain}
     * @return <code>true</code> if the given trust domain equals the trust domain of this object,
     * <code>false</code> otherwise
     */
    public boolean memberOf(final TrustDomain trustDomain) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the string representation of the SPIFFE ID, concatenating schema, trust domain,
     * and path segments (e.g. 'spiffe://example.org/path1/path2')
     */
    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     *  Validates that a path string is a conformant path for a SPIFFE ID.
     *  See https://github.com/spiffe/spiffe/blob/main/standards/SPIFFE-ID.md#22-path
     */
    public static void validatePath(String path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static void validatePathSegment(String segment) {
        if (StringUtils.isEmpty(segment)) {
            throw new InvalidSpiffeIdException(EMPTY);
        }
        if (".".equals(segment) || "..".equals(segment)) {
            throw new InvalidSpiffeIdException(DOT_SEGMENT);
        }
        for (char c : segment.toCharArray()) {
            if (!isValidPathSegmentChar(c)) {
                throw new InvalidSpiffeIdException(BAD_PATH_SEGMENT_CHAR);
            }
        }
    }

    private static boolean isValidPathSegmentChar(char c) {
        if (c >= 'a' && c <= 'z')
            return true;
        if (c >= 'A' && c <= 'Z')
            return true;
        if (c >= '0' && c <= '9')
            return true;
        return c == '-' || c == '.' || c == '_';
    }

    public TrustDomain getTrustDomain() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getPath() {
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
}
