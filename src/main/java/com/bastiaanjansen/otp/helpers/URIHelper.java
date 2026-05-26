package com.bastiaanjansen.otp.helpers;

import java.io.UnsupportedEncodingException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * A URI utility class with helper methods
 *
 * @author Bastiaan Jansen
 */
public class URIHelper {

    public static final String DIGITS = "digits";

    public static final String SECRET = "secret";

    public static final String ALGORITHM = "algorithm";

    public static final String PERIOD = "period";

    public static final String COUNTER = "counter";

    public static final String ISSUER = "issuer";

    private URIHelper() {
    }

    /**
     * Get a map of query items from URI
     *
     * @param uri to get query items from
     * @return map of query items from URI
     */
    public static Map<String, String> queryItems(URI uri) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Create a URI based on a scheme, host, path and query items
     *
     * @param scheme of URI
     * @param host of URI
     * @param path of URI
     * @param query of URI
     * @return created URI
     * @throws URISyntaxException when URI cannot be created
     */
    public static URI createURI(String scheme, String host, String path, Map<String, String> query) throws URISyntaxException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String encode(String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
