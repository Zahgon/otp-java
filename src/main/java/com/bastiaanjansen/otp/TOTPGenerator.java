package com.bastiaanjansen.otp;

import com.bastiaanjansen.otp.helpers.URIHelper;
import java.net.URI;
import java.net.URISyntaxException;
import java.time.*;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;
import static java.nio.charset.StandardCharsets.UTF_8;

public final class TOTPGenerator {

    private static final String OTP_TYPE = "totp";

    private static final Duration DEFAULT_PERIOD = Duration.ofSeconds(30);

    private static final Clock DEFAULT_CLOCK = Clock.system(ZoneId.systemDefault());

    private final Duration period;

    private final Clock clock;

    private final HOTPGenerator hotpGenerator;

    private TOTPGenerator(final Builder builder) {
        this.period = builder.period;
        this.clock = builder.clock;
        this.hotpGenerator = builder.hotpBuilder.build();
    }

    public static TOTPGenerator fromURI(URI uri) throws URISyntaxException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static TOTPGenerator withDefaultValues(final byte[] secret) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String now() throws IllegalStateException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String now(Clock clock) throws IllegalStateException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String at(final Instant instant) throws IllegalStateException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String at(final Date date) throws IllegalStateException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String at(final LocalDate date) throws IllegalStateException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String at(final long secondsPast1970) throws IllegalArgumentException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean verify(final String code) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks whether a code is valid for a specific counter taking a delay window into account
     *
     * @param code an OTP code
     * @param delayWindow window in which a code can still be deemed valid
     * @return a boolean, true if code is valid, otherwise false
     */
    public boolean verify(final String code, final int delayWindow) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public URI getURI(final String issuer) throws URISyntaxException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public URI getURI(final String issuer, final String account) throws URISyntaxException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Calculates time until next time window will be reached and a new totp should be generated
     *
     * @return a duration object with duration until next time window
     */
    public Duration durationUntilNextTimeWindow() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Duration durationUntilNextTimeWindow(Clock clock) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Duration getPeriod() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Clock getClock() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HMACAlgorithm getAlgorithm() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getPasswordLength() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private long calculateCounter(final long secondsPast1970, final Duration period) {
        return TimeUnit.SECONDS.toMillis(secondsPast1970) / period.toMillis();
    }

    private long calculateCounter(final Clock clock, final Duration period) {
        return clock.millis() / period.toMillis();
    }

    private boolean validateTime(final long time) {
        return time > 0;
    }

    public static final class Builder {

        private Duration period;

        private Clock clock;

        private final HOTPGenerator.Builder hotpBuilder;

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
        public Builder(byte[] secret) {
            this.period = DEFAULT_PERIOD;
            this.clock = DEFAULT_CLOCK;
            this.hotpBuilder = new HOTPGenerator.Builder(secret);
        }

        /**
         * @param secret Base32 encoded secret
         */
        public Builder(String secret) {
            this(secret.getBytes(UTF_8));
        }

        public Builder withHOTPGenerator(Consumer<HOTPGenerator.Builder> builder) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withClock(Clock clock) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withPeriod(Duration period) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public TOTPGenerator build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
