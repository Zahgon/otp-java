package com.bastiaanjansen.otp;

import com.bastiaanjansen.otp.helpers.URIHelper;
import org.apache.commons.codec.binary.Base32;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.ByteBuffer;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import static java.nio.charset.StandardCharsets.UTF_8;

public final class HOTPGenerator {

    private static final String URL_SCHEME = "otpauth";

    private static final int DEFAULT_PASSWORD_LENGTH = 6;

    private static final HMACAlgorithm DEFAULT_HMAC_ALGORITHM = HMACAlgorithm.SHA1;

    private static final String OTP_TYPE = "hotp";

    private final int passwordLength;

    private final HMACAlgorithm algorithm;

    private final byte[] secret;

    private HOTPGenerator(final Builder builder) {
        this.passwordLength = builder.passwordLength;
        this.algorithm = builder.algorithm;
        this.secret = builder.secret;
    }

    public static HOTPGenerator fromURI(final URI uri) throws URISyntaxException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static HOTPGenerator withDefaultValues(final byte[] secret) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public URI getURI(final int counter, final String issuer) throws URISyntaxException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public URI getURI(final int counter, final String issuer, final String account) throws URISyntaxException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getPasswordLength() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HMACAlgorithm getAlgorithm() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean verify(final String code, final long counter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean verify(final String code, final long counter, final int delayWindow) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String generate(final long counter) throws IllegalStateException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public URI getURI(final String type, final String issuer, final String account, final Map<String, String> query) throws URISyntaxException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Decode a base32 value to bytes array
     *
     * @param value base32 value
     * @return bytes array
     */
    private byte[] decodeBase32(final byte[] value) {
        Base32 codec = new Base32();
        return codec.decode(value);
    }

    private byte[] longToBytes(final long value) {
        return ByteBuffer.allocate(Long.BYTES).putLong(value).array();
    }

    private byte[] generateHash(final byte[] secret, final byte[] data) throws InvalidKeyException, NoSuchAlgorithmException {
        // Create a secret key with correct SHA algorithm
        SecretKeySpec signKey = new SecretKeySpec(secret, "RAW");
        // Mac is 'message authentication code' algorithm (RFC 2104)
        Mac mac = Mac.getInstance(algorithm.getHMACName());
        mac.init(signKey);
        // Hash data with generated sign key
        return mac.doFinal(data);
    }

    private String getCodeFromHash(final byte[] hash) {
        /* Find mask to get last 4 digits:
        1. Set all bits to 1: ~0 -> 11111111 -> 255 decimal -> 0xFF
        2. Shift n (in this case 4, because we want the last 4 bits) bits to left with <<
        3. Negate the result: 1111 1100 -> 0000 0011
         */
        int mask = ~(~0 << 4);
        /* Get last 4 bits of hash as offset:
        Use the bitwise AND (&) operator to select last 4 bits
        Mask should be 00001111 = 15 = 0xF
        Last byte of hash & 0xF = last 4 bits:
        Example:
        Input: decimal 219 as binary: 11011011 &
        Mask: decimal 15 as binary:   00001111
        -----------------------------------------
        Output: decimal 11 as binary: 00001011
         */
        byte lastByte = hash[hash.length - 1];
        int offset = lastByte & mask;
        // Get 4 bytes from hash from offset to offset + 3
        byte[] truncatedHashInBytes = { hash[offset], hash[offset + 1], hash[offset + 2], hash[offset + 3] };
        // Wrap in ByteBuffer to convert bytes to long
        ByteBuffer byteBuffer = ByteBuffer.wrap(truncatedHashInBytes);
        long truncatedHash = byteBuffer.getInt();
        // Mask most significant bit
        truncatedHash &= 0x7FFFFFFF;
        // Modulo (%) truncatedHash by 10^passwordLength
        truncatedHash %= Math.pow(10, passwordLength);
        // Left pad with 0s for an n-digit code
        return String.format("%0" + passwordLength + "d", truncatedHash);
    }

    public static final class Builder {

        private int passwordLength;

        private HMACAlgorithm algorithm;

        /**
         * Base32 encoded secret
         */
        private final byte[] secret;

        /**
         * Creates a new builder.
         * <p>
         * Use {@link SecretGenerator#generate()} to create a secret.
         * <p>
         * If you are using a shared secret from another generator, you would likely need to encode it using
         * {@link org.apache.commons.codec.binary.Base32#encode(byte[])}}
         *
         * @param secret Base32 encoded secret
         */
        public Builder(final byte[] secret) {
            if (secret.length == 0)
                throw new IllegalArgumentException("Secret must not be empty");
            this.secret = secret;
            this.passwordLength = DEFAULT_PASSWORD_LENGTH;
            this.algorithm = DEFAULT_HMAC_ALGORITHM;
        }

        /**
         * @param secret Base32 encoded secret
         */
        public Builder(String secret) {
            this(secret.getBytes(UTF_8));
        }

        public Builder withPasswordLength(final int passwordLength) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withAlgorithm(final HMACAlgorithm algorithm) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public HOTPGenerator build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private boolean passwordLengthIsValid(final int passwordLength) {
            return passwordLength >= 6 && passwordLength <= 8;
        }
    }
}
