package de.sconto.credentials;

/**
 * Login account data stays out of source control.
 * <p>
 * Resolution order for each value:
 * <ol>
 *   <li>environment variable ({@code SCONTO_EMAIL}, {@code SCONTO_PASSWORD}, {@code SCONTO_DISPLAY_NAME})</li>
 *   <li>system property with the same name ({@code -DSCONTO_EMAIL=...})</li>
 * </ol>
 * A missing or blank value fails the test. There is no built-in account.
 */
public final class TestCredentials {

    private static final String EMAIL_KEY = "SCONTO_EMAIL";
    private static final String PASSWORD_KEY = "SCONTO_PASSWORD";
    private static final String DISPLAY_NAME_KEY = "SCONTO_DISPLAY_NAME";

    private TestCredentials() {
    }

    public static String email() {
        String value = required(EMAIL_KEY);
        if (!value.matches("[^\\s@]+@[^\\s@]+\\.[^\\s@]+")) {
            throw new IllegalStateException(
                    EMAIL_KEY + " must be an email address. The value is not logged.");
        }
        return value;
    }

    public static String password() {
        return required(PASSWORD_KEY);
    }

    public static String displayName() {
        return required(DISPLAY_NAME_KEY);
    }

    /**
     * @param key environment variable and system property name
     * @return trimmed non-blank value; never a hardcoded account
     */
    static String required(String key) {
        String fromEnv = System.getenv(key);
        if (isPresent(fromEnv)) {
            return fromEnv.trim();
        }
        String fromProperty = System.getProperty(key);
        if (isPresent(fromProperty)) {
            return fromProperty.trim();
        }
        throw new IllegalStateException(
                key + " is not set. Export it or pass -D" + key
                        + "=... . No default account is built in.");
    }

    private static boolean isPresent(String value) {
        return value != null && !value.isBlank();
    }
}
