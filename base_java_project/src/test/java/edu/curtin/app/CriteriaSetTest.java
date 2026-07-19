package edu.curtin.app;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

// Test class for CriteriaSet

class CriteriaSetTest {
    @Test
    void testMatchesAny() {
        CriteriaSet set = new CriteriaSet();
        set.addCriterion(new Criterion(Criterion.Mode.INCLUDE, Criterion.Type.TEXT, "foo"));
        set.addCriterion(new Criterion(Criterion.Mode.INCLUDE, Criterion.Type.TEXT, "bar"));
        assertTrue(set.matches("foo baz"));
        assertTrue(set.matches("bar baz"));
        assertFalse(set.matches("baz qux"));
    }
}
