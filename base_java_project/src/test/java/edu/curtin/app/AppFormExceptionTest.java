package edu.curtin.app;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

// Test class for AppFormException

class AppFormExceptionTest {
    @Test
    void testExceptionMessage() {
        AppFormException ex = new AppFormException("Test error!");
        assertEquals("Test error!", ex.getMessage());
    }

    @Test
    void testExceptionCause() {
        Throwable cause = new RuntimeException("Cause error");
        AppFormException ex = new AppFormException("Test error!", cause);
        assertEquals("Test error!", ex.getMessage());
        assertEquals(cause, ex.getCause());
    }

    @Test
    void testThrowAndCatch() {
        try {
            throw new AppFormException("Thrown error");
        } catch (AppFormException ex) {
            assertEquals("Thrown error", ex.getMessage());
        }
    }
}
