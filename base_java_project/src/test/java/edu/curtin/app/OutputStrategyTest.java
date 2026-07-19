package edu.curtin.app;

import java.util.Arrays;

import org.junit.jupiter.api.Test;

// Test class for OutputStrategy

class OutputStrategyTest {
    @Test
    void testCountOutputStrategy() throws AppFormException {
        FileNode file = new FileNode("file.txt", Arrays.asList("foo", "bar", "foo bar"), 0);
        CriteriaSet set = new CriteriaSet();
        set.addCriterion(new Criterion(Criterion.Mode.INCLUDE, Criterion.Type.TEXT, "foo"));
        LineCountStrategy strategy = new LineCountStrategy();
        strategy.output(file, set);
    }

    @Test
    void testShowOutputStrategy() throws AppFormException {
        FileNode file = new FileNode("file.txt", Arrays.asList("foo", "bar", "foo bar"), 0);
        CriteriaSet set = new CriteriaSet();
        set.addCriterion(new Criterion(Criterion.Mode.INCLUDE, Criterion.Type.TEXT, "bar"));
        LinePrintStrategy strategy = new LinePrintStrategy();
        strategy.output(file, set);
    }
}
