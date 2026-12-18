package de.sconto.credentials;

import org.junit.After;
import org.junit.Assume;
import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

public class TestCredentialsTest {

    private static final String UNUSED_KEY = "SCONTO_TEST_UNUSED_KEY";

    @After
    public void clearProperties() {
        System.clearProperty(UNUSED_KEY);
        System.clearProperty("SCONTO_EMAIL");
        System.clearProperty("SCONTO_PASSWORD");
        System.clearProperty("SCONTO_DISPLAY_NAME");
    }

    @Test
    public void readsSystemPropertyWhenEnvironmentVariableIsUnset() {
        System.setProperty(UNUSED_KEY, "user@example.com");
        assertEquals("user@example.com", TestCredentials.required(UNUSED_KEY));
    }

    @Test
    public void rejectsMissingValueWithoutEmbeddingASecret() {
        System.clearProperty(UNUSED_KEY);
        try {
            TestCredentials.required(UNUSED_KEY);
            fail("expected IllegalStateException");
        } catch (IllegalStateException ex) {
            assertTrue(ex.getMessage().contains(UNUSED_KEY));
            assertFalse(ex.getMessage().contains("@"));
        }
    }

    @Test
    public void rejectsBlankSystemProperty() {
        System.setProperty(UNUSED_KEY, "   ");
        try {
            TestCredentials.required(UNUSED_KEY);
            fail("expected IllegalStateException");
        } catch (IllegalStateException ex) {
            assertTrue(ex.getMessage().contains(UNUSED_KEY));
        }
    }

    @Test
    public void emailAcceptsNonPersonalSystemProperty() {
        assumeEnvUnset("SCONTO_EMAIL");
        System.setProperty("SCONTO_EMAIL", "user@example.com");
        assertEquals("user@example.com", TestCredentials.email());
    }

    @Test
    public void emailRejectsMalformedValueWithoutLoggingIt() {
        assumeEnvUnset("SCONTO_EMAIL");
        System.setProperty("SCONTO_EMAIL", "not-an-email");
        try {
            TestCredentials.email();
            fail("expected IllegalStateException");
        } catch (IllegalStateException ex) {
            assertTrue(ex.getMessage().contains("SCONTO_EMAIL"));
            assertFalse(ex.getMessage().contains("not-an-email"));
        }
    }

    @Test
    public void passwordAndDisplayNameComeFromSystemProperties() {
        assumeEnvUnset("SCONTO_PASSWORD");
        assumeEnvUnset("SCONTO_DISPLAY_NAME");
        System.setProperty("SCONTO_PASSWORD", "example-password");
        System.setProperty("SCONTO_DISPLAY_NAME", "Example User");
        assertEquals("example-password", TestCredentials.password());
        assertEquals("Example User", TestCredentials.displayName());
    }

    private static void assumeEnvUnset(String key) {
        String value = System.getenv(key);
        Assume.assumeTrue(value == null || value.isBlank());
    }
}
